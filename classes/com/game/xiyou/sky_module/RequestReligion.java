 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.Constant;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.ChatRecord;
 import com.game.xiyou.bean.MyReligion_Bean;
 import com.game.xiyou.bean.Official_Bean;
 import com.game.xiyou.bean.ReligionInviteLog;
 import com.game.xiyou.bean.ReligionInviteMinssion;
 import com.game.xiyou.bean.Religion_Bean;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.BankDAO;
 import com.game.xiyou.db.GoodsDAO;
 import com.game.xiyou.db.ReligionDAO;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.ReligionLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SiteLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.UserHeadInfo;
 import com.game.xiyou.logic.YamenLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.game.xiyou.mtk.logic.MTK_Util;
 import com.game.xiyou.pay.PayDAO;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.skymobi.keyword.KeywordFilter;
 import java.text.ParseException;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.Date;
 import java.util.HashMap;
 
 public class RequestReligion
 {
   public static int send_religion_top(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
 
     gpPack.setPage_id(1210);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("教派");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setPage_tab(1);
 
     gpPack.setRtn_act_id(0);
 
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
 
     gpPack.list = RequestTab.religion(req, rps, ses);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_religion_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int retype = req.getP2();
     int backtype = req.getP3();
     int backstr = req.getP4();
 
     gpPack.setPage_id(1196);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (retype == 6) {
       gpPack.setRtn_act_id(1193);
       gpPack.setRtn_p1(backtype);
     }
     else if (retype == 5) {
       gpPack.setRtn_act_id(1530);
       gpPack.setRtn_p1(backtype);
     }
     else if (retype == 4) {
       gpPack.setRtn_act_id(1526);
       gpPack.setRtn_p1(backtype);
     }
     else if (retype == 3) {
       gpPack.setRtn_act_id(1524);
     }
     else if (retype == 2) {
       gpPack.setRtn_act_id(1522);
     }
     else if (retype == 1) {
       gpPack.setRtn_act_id(1210);
     }
     else {
       gpPack.setRtn_act_id(0);
     }
 
     if (backstr == 1) {
       MyReligion_Bean myreligion_chat = ReligionLogic.getUserReligion(ses.getRoleid());
       id = myreligion_chat.getId();
     }
 
     Religion_Bean bean = ReligionLogic.getReligionInfo(id);
     MyReligion_Bean rb = ReligionLogic.getUserReligion(ses.getRoleid());
 
     boolean mem = false;
     boolean zhun_mem = false;
 
     if (bean != null)
     {
       boolean manager = false;
       boolean master = false;
 
       if (ReligionLogic.hasMemSq(ses.getRoleid(), id)) zhun_mem = true;
 
       if (rb != null)
       {
         if ((rb.getId() == id) && (rb.getStatus() > 0)) mem = true;
         if ((rb.getStatus() > 1) && (rb.getStatus() < 5) && (rb.getId() == id))
         {
           manager = true;
           if (rb.getStatus() == 2) master = true;
         }
 
       }
 
       if (master)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(13);
         gpibean.setContent("您是帮派首领,要常来哦!连续七天不登陆的话,您会被自动撤职!");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (manager)
       {
         ArrayList z_list = ReligionLogic.getZhunMemNew(id);
 
         if ((z_list != null) && (z_list.size() > 0))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent("入教申请(" + z_list.size() + "条)");
           gpibean.setAct_id(1211);
           gpibean.setP1(id);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
 
       gpPack.setTitle(bean.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("教派:" + bean.getName() + "(");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("教派榜");
       gpibean.setAct_id(1210);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(")");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
       int show_but = 0;
       if (mem)
       {
         if (master)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("教内群发");
           gpibean.setAct_id(1214);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("入教限制");
           gpibean.setAct_id(1215);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           show_but = 1;
         }
         else if (manager)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("教内群发");
           gpibean.setAct_id(1214);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           show_but = 2;
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("教派群聊");
         gpibean.setAct_id(1213);
         gpibean.setP1(id);
         if ((show_but == 1) || (show_but == 0))
           gpibean.setIs_NewLine(1);
         else if (show_but == 2) {
           gpibean.setIs_NewLine(0);
         }
 
         gpPack.list.add(gpibean);
       }
 
       if (master) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("修改教义");
         gpibean.setAct_id(1216);
         gpibean.setP1(id);
         if ((show_but == 1) || (show_but == 0))
           gpibean.setIs_NewLine(0);
         else if (show_but == 2) {
           gpibean.setIs_NewLine(1);
         }
         gpPack.list.add(gpibean);
       }
 
       if ((SanGuoUtil.religion_invite) && (master)) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("入教邀请");
         gpibean.setAct_id(6140);
         gpibean.setP1(1);
         gpibean.setP2(id);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("教派教义:" + bean.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (mem)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("银两:" + bean.getMoney() + "两");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       ArrayList list = ReligionLogic.getMemList(id, 0);
       if (list != null) {
         for (int j = 0; j < list.size(); j++)
         {
           MyReligion_Bean mrb = (MyReligion_Bean)list.get(j);
           if (mrb.getStatus() == 2)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(mrb.getLeadTit() + ":");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(mrb.getUser_name());
             gpibean.setAct_id(780);
             gpibean.setP1(mrb.getUser_id());
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
             break;
           }
         }
       }
       int count = 0;
       try {
         count = list.size();
       }
       catch (Exception localException)
       {
       }
       if (manager)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("成员数量:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(count);
         gpibean.setAct_id(1217);
         gpibean.setP1(id);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("成员数量:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(count);
         gpibean.setAct_id(1218);
         gpibean.setP1(id);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       if ((!mem) || (master))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("入教等级要求:" + bean.getMin_lvl() + "级");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       ArrayList l = ReligionLogic.getMemList(id, 0);
       int a = 0;
       int b = 0;
       int c = 0;
       if (l != null) {
         for (MyReligion_Bean bb : l) {
           switch (bb.getDistinction()) {
           case 1:
             a++;
             break;
           case 2:
             b++;
             break;
           case 3:
             c++;
           }
 
         }
 
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("名将:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (a > 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("一等玄仙");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(a);
         gpibean.setAct_id(1219);
         gpibean.setP1(id);
         gpibean.setP2(1);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(";");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("一等玄仙" + a + ";");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (b > 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("二等上仙");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(b);
         gpibean.setAct_id(1219);
         gpibean.setP1(id);
         gpibean.setP2(2);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(";");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("二等上仙" + b + ";");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (c > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("三等散仙");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(c);
         gpibean.setAct_id(1219);
         gpibean.setP1(id);
         gpibean.setP2(3);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(";");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("三等散仙" + c + ";");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (bean.getState() != 1)
       {
         if (manager)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("声望:" + bean.getCredit());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
           if (master)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("级别:" + bean.getLevel() + "(可容纳" + ReligionLogic.MEM_LIMIT[bean.getLevel()] + "人)");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("升级");
             gpibean.setAct_id(1220);
             gpibean.setP1(id);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
           else
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("级别:" + bean.getLevel() + "(可容纳" + ReligionLogic.MEM_LIMIT[bean.getLevel()] + "人)");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("声望:" + bean.getCredit());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("级别:" + bean.getLevel());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
 
       if (mem)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("教派能力:" + rb.getMem_Kang_Str());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (bean.getState() != 1)
       {
         if (mem)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("重新设置");
           gpibean.setAct_id(1221);
           gpibean.setP1(id);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("教派历史");
         gpibean.setAct_id(1222);
         gpibean.setP1(id);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (mem)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您目前贡献度是" + rb.getPresent() + ",享受主" + rb.getKang1_Point() + "%,次" + rb.getKang2_Point() + "%的教派能力");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           if (rb.getR_money() > 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("未领工资:" + rb.getR_money());
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("领取");
             gpibean.setAct_id(1223);
             gpibean.setP1(id);
             gpibean.setP2(9);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
 
           if (master)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("我要贡献");
             gpibean.setAct_id(1224);
             gpibean.setP1(id);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("退位让贤");
             gpibean.setAct_id(1225);
             gpibean.setP1(id);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
             if (rb.getMem_count() < 2)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("解散教派");
               gpibean.setAct_id(1226);
               gpibean.setP1(id);
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
           }
           else
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("我要贡献");
             gpibean.setAct_id(1224);
             gpibean.setP1(id);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("叛教出走");
             gpibean.setAct_id(1225);
             gpibean.setP1(id);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
 
         }
         else if (zhun_mem)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("撤销申请");
           gpibean.setAct_id(1197);
           gpibean.setP1(id);
           gpibean.setP2(-9);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("申请加入");
           gpibean.setAct_id(1197);
           gpibean.setP1(id);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("状态：成立中…");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
         if (mem)
         {
           if (!master)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("退出教派");
             gpibean.setAct_id(1225);
             gpibean.setP1(id);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
         }
 
         if (!mem)
         {
           if (zhun_mem)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("撤销申请");
             gpibean.setAct_id(1197);
             gpibean.setP1(id);
             gpibean.setP2(-9);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           else
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("申请加入");
             gpibean.setAct_id(1197);
             gpibean.setP1(id);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
         }
 
       }
 
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("教派不存在");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_religion_log(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1222);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("教派历史");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1196);
 
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     Religion_Bean bean = ReligionLogic.getReligionInfo(id);
 
     if (bean != null)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("教派名称:" + bean.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       ArrayList list = ReligionLogic.get_Logs(id);
       if (list != null)
       {
         if (list.size() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("暂无教派历史");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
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
             gpibean.setType(62);
             gpibean.setContent("更多");
             gpibean.setAct_id(1222);
             gpibean.setP1(id);
             gpibean.setP5(pageid + 1);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
           int pAGE_COUNT = 100;
           int start = pAGE_COUNT * pageid;
 
           int i = start;
           do {
             String str = (String)list.get(i);
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(str);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
         }
 
       }
 
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "教派不存在");
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_mem_add(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int type = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1197);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("教派历史");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1196);
 
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     int lvl = ses.getUserRole().getLvl();
     if (lvl < 15) {
       RequestProcess.sendMsgBox(rps, "您还未到15级不能加入教派，请加油升级吧");
     }
 
     Religion_Bean bean = ReligionLogic.getReligionInfo(id);
     MyReligion_Bean rb = ReligionLogic.getUserReligion(ses.getRoleid());
 
     if (type == -9)
     {
       int r = ReligionLogic.cancelMemSQ_New(ses.getRoleid(), bean.getId());
       if (r == 1)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您已撤消了此教派的加入申请");
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
       }
 
     }
     else if (rb != null)
     {
       if (rb.getStatus() == -1)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "离开教派后3天内不能申请加入教派");
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您现在已是其他教派成员,请退出其他教派后再来申请加入");
       }
     }
     else if (bean.getMem_count() >= ReligionLogic.MEM_LIMIT[bean.getLevel()])
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, bean.getName() + "成员数量已满,请选择加入其他教派");
     }
     else if ((bean.getMin_lvl() > 0) && (bean.getMin_lvl() > User.getLvl(ses.getSid())) && (User.getRoleType(ses.getSid()) < 10))
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您目前的等级不足,申请加入" + bean.getName() + "需达到" + bean.getMin_lvl() + "级");
     }
     else
     {
       int dist = 0;
       if (YamenLogic.getUserOfficial(ses.getRoleid()) != null)
       {
         dist = YamenLogic.getDistBySite(YamenLogic.getUserOfficial(ses.getRoleid()).getSite_id());
       }
 
       if (dist == 0)
       {
         dist = 1;
       }
 
       int r = ReligionLogic.addMemSQ_new(ses.getRoleid(), id, dist);
       ArrayList religionList = ReligionLogic.getReligionMasterinfo(id);
       if (r == 1)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您已经成功申请加入" + bean.getName() + ",您的申请需要" + bean.getLeadTit() + ",左右护法来批准,请耐心等候!");
 
         if ((religionList != null) && (religionList.size() > 0))
         {
           UserRole user = User.loadUserRole(ses.getRoleid());
 
           for (MyReligion_Bean myReligionBean : religionList) {
             ChatLogic.addSystemMessage(myReligionBean.getUser_id(), user.getName() + "申请加入贵派，如不想错过，请点教派功能查看申请并处理");
           }
 
         }
 
       }
       else if (r == -3)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您还没有定居地,要加入教派需要先定居");
       }
       else if (r == -66)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您已经成功申请加入" + bean.getName() + ",您的申请需要" + bean.getLeadTit() + ",左右护法来批准,请耐心等候!");
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
       }
 
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_mem_list(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int dist = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(1218);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("教派成员");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1227);
 
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     Religion_Bean rb = ReligionLogic.getReligionInfo(id);
     if (rb == null)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "教派不存在!");
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("教派名称:" + rb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (dist > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(ReligionLogic.getDisName(dist) + "分舵");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       ArrayList list = ReligionLogic.getMemList(id, dist);
 
       if (list != null)
       {
         if (list.size() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("教派成员数量:0");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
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
             gpibean.setType(62);
             gpibean.setContent("更多");
             gpibean.setAct_id(1218);
             gpibean.setP1(id);
             gpibean.setP2(dist);
             gpibean.setP5(pageid + 1);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
           int pAGE_COUNT = 100;
           int start = pAGE_COUNT * pageid;
 
           for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             MyReligion_Bean bean = (MyReligion_Bean)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
 
             SiteBean siteBean = SiteLogic.getUserWhere(bean.getUser_id());
             if (siteBean == null)
               gpibean.setType(70);
             else {
               gpibean.setType(76);
             }
 
             gpibean.setContent(bean.getUser_name());
             gpibean.setAct_id(780);
             gpibean.setP1(bean.getUser_id());
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             String tmpStr = "";
             switch (bean.getStatus())
             {
             case 2:
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(bean.getLeadTit());
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
               break;
             case 3:
               tmpStr = "左护法";
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(tmpStr);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
               break;
             case 4:
               tmpStr = "右护法";
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(tmpStr);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
               break;
             case 5:
               if (dist > 0)
               {
                 tmpStr = "舵主";
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent(tmpStr);
                 gpibean.setIs_NewLine(0);
                 gpPack.list.add(gpibean);
               }
               else
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(76);
                 gpibean.setContent(ReligionLogic.getDisName(bean.getDistrict()) + "舵主");
                 gpibean.setAct_id(1218);
                 gpibean.setP1(id);
                 gpibean.setP2(bean.getDistrict());
                 gpibean.setIs_NewLine(0);
                 gpPack.list.add(gpibean);
               }
               break;
             case 6:
               tmpStr = "精英";
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(tmpStr);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
               break;
             default:
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("(" + bean.getUser_level() + "级;" + bean.getHyd() + "活力)");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
           }
         }
       }
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_mem_list_distinction(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int type = req.getP2();
     int dist = req.getP3();
     boolean flag = true;
 
     gpPack.setPage_id(1219);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1196);
 
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     Religion_Bean rb = ReligionLogic.getReligionInfo(id);
     if (rb == null)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "教派不存在");
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("教派名称:" + rb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (type == 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("一等玄仙成员");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else if (type == 2) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("二等上仙成员");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else if (type == 3) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("三等散仙成员");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (dist > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(ReligionLogic.getDisName(dist) + "分舵");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       ArrayList list = ReligionLogic.getMemListDistinction(id, type);
 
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
         gpibean.setType(62);
         gpibean.setContent("更多");
         gpibean.setAct_id(1219);
         gpibean.setP1(id);
         gpibean.setP2(type);
         gpibean.setP3(dist);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       int pAGE_COUNT = 100;
       int start = pAGE_COUNT * pageid;
 
       if (list != null)
       {
         if (list.size() != 0)
         {
           for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             MyReligion_Bean bean = (MyReligion_Bean)list.get(i);
 
             String tmpStr = "";
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getUser_name());
             gpibean.setAct_id(780);
             gpibean.setP1(bean.getUser_id());
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             switch (bean.getStatus())
             {
             case 2:
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(bean.getLeadTit());
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
               break;
             case 3:
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("左护法");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
               break;
             case 4:
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("右护法");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
               break;
             case 5:
               if (dist > 0)
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("舵主");
                 gpibean.setIs_NewLine(0);
                 gpPack.list.add(gpibean);
               }
               else
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(76);
                 gpibean.setContent(ReligionLogic.getDisName(bean.getDistrict()) + "舵主");
                 gpibean.setAct_id(1218);
                 gpibean.setP1(id);
                 gpibean.setP2(bean.getDistrict());
                 gpibean.setIs_NewLine(0);
                 gpPack.list.add(gpibean);
               }
               break;
             case 6:
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("精英");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
               break;
             default:
               tmpStr = "(" + bean.getUser_level() + "级;" + bean.getHyd() + "活力)";
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(tmpStr);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
           }
         }
       }
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_mem_sp(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int uid = req.getP2();
     int type = req.getP3();
 
     boolean flag = true;
 
     gpPack.setPage_id(1211);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("入教申请");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1196);
 
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     Religion_Bean bean = ReligionLogic.getReligionInfo(id);
     MyReligion_Bean rb = ReligionLogic.getUserReligion(ses.getRoleid());
 
     boolean manager = false;
     if (bean != null)
     {
       if (rb != null)
       {
         if ((rb.getStatus() > 1) && (rb.getStatus() < 5) && (rb.getId() == id))
         {
           manager = true;
         }
       }
     }
 
     int r = 0;
     if (manager)
     {
       if ((uid != 0) && (type == 9))
       {
         if (bean.getMem_count() >= ReligionLogic.MEM_LIMIT[bean.getLevel()])
         {
           r = -88;
         }
         else if (req.getP4() > 0)
           r = ReligionLogic.do_invite_mem_new_master(uid, rb.getId(), req.getP4(), ses.getRoleid());
         else {
           r = ReligionLogic.do_add_mem_new(uid, rb.getId(), ses.getRoleid());
         }
 
       }
       else if ((uid != 0) && (type == -7))
       {
         ReligionLogic.cancelMemSQ_New(uid, rb.getId());
         ChatLogic.addPrivateChat(1000, "系统", uid, "", rb.getName() + "拒绝了您的加入申请,您可继续像其他教派申请");
       }
 
     }
 
     if (bean != null)
     {
       if (!manager)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您没有管理教派的权限");
       }
       else
       {
         if (r == -88)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您的教派成员已满,不能再批准新成员加入");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         } else if (r == -77) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("此申请已经过期");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         ArrayList list = ReligionLogic.getZhunMemNew(id);
 
         if (list != null)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("入教申请(" + list.size() + "条)");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           if (list.size() != 0)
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
               gpibean.setAct_id(1211);
               gpibean.setP1(id);
               gpibean.setP2(uid);
               gpibean.setP3(type);
               gpibean.setP5(pageid + 1);
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
 
             int pAGE_COUNT = 80;
             int start = pAGE_COUNT * pageid;
             int i = start;
             do {
               UserRole urb = (UserRole)list.get(i);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent(urb.getName());
               gpibean.setAct_id(780);
               gpibean.setP1(urb.getId());
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("批准");
               gpibean.setAct_id(1211);
               gpibean.setP1(id);
               gpibean.setP2(urb.getId());
               gpibean.setP3(9);
               gpibean.setP4(urb.getSq_type());
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("拒绝");
               gpibean.setAct_id(1211);
               gpibean.setP1(id);
               gpibean.setP2(urb.getId());
               gpibean.setP3(-7);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
 
               i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
           }
 
         }
 
       }
 
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "教派不存在");
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_chat_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int id = req.getP1();
     int pageid = req.getP5();
     boolean flag = true;
 
     gpPack.setPage_id(1213);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("教派群聊");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1196);
 
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(1);
     gpPack.setRtn_p5(0);
 
     MyReligion_Bean myreligion_chat = ReligionLogic.getUserReligion(ses.getRoleid());
     if (myreligion_chat == null)
     {
       req.setP1(0);
       req.setP5(0);
       return 2;
     }
 
     if (myreligion_chat.getStatus() == 0)
     {
       req.setP1(0);
       req.setP5(0);
       return 2;
     }
     boolean master = false;
     if (myreligion_chat.getStatus() == 2)
     {
       master = true;
     }
 
     User.setReligionchatlast(ses.getSid());
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("发言");
     gpibean.setAct_id(1228);
     gpibean.setP2(id);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("刷新");
     gpibean.setAct_id(1213);
     gpibean.setP1(id);
     gpibean.setP5(pageid);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     if ((myreligion_chat != null) && (myreligion_chat.getStatus() >= 1)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("教派信息");
       gpibean.setAct_id(1196);
       gpibean.setP1(myreligion_chat.getId());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       if (master)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("成员列表");
         gpibean.setAct_id(1217);
         gpibean.setP1(myreligion_chat.getId());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("成员列表");
         gpibean.setAct_id(1218);
         gpibean.setP1(myreligion_chat.getId());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       ArrayList list = ChatLogic.getReligionChat(myreligion_chat.getId(), pageid, 10);
       if (list != null) {
         for (ChatRecord chat : list)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(" + chat.getDate() + ")");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           if (chat.getFuserid() == ses.getRoleid()) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(chat.getFname());
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(chat.getFname());
             gpibean.setAct_id(1023);
             gpibean.setP1(chat.getFuserid());
 
             gpibean.setP2(req.getAct_id());
 
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(28);
           gpibean.setContent(":" + MTK_Logic.strFilter(chat.getContent(), ""));
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
 
       if ((pageid > 0) && 
         (list.size() == 0)) {
         pageid = 0;
         req.setP1(id);
         req.setP5(pageid);
         return 3;
       }
 
       pageid = list.size() < 10 ? 0 : pageid + 1;
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(1213);
       gpibean.setP1(id);
       gpibean.setP5(pageid);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("其他教派");
       gpibean.setAct_id(1210);
       gpibean.setP2(pageid);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您还没有加入任何教派");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_qf(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int qr = req.getP2();
 
     String content = req.getP_str1();
     if ((RequestProcess.filter.containKeyword(content)) || (SanGuoUtil.checkFilter(content))) {
       RequestProcess.sendMsgBox(rps, "输入内容不合法，请重新输入");
       return 1;
     }
     boolean flag = true;
 
     gpPack.setPage_id(1214);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("教内群发");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1196);
 
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyReligion_Bean rbean = ReligionLogic.getUserReligion(ses.getRoleid());
     boolean manager = false;
     String tit_name = "";
     if (rbean != null)
     {
       id = rbean.getId();
       gpPack.setRtn_p1(id);
       if ((rbean.getStatus() > 1) && (rbean.getStatus() < 5) && (rbean.getId() == id))
       {
         manager = true;
         switch (rbean.getStatus())
         {
         case 2:
           tit_name = "教主";
           break;
         case 3:
           tit_name = "左护法";
           break;
         case 4:
           tit_name = "右护法";
         }
       }
     }
 
     int r = 0;
     if ((qr == 9) && (manager))
     {
       if ((content != null) && (!content.trim().equals("")))
       {
         ArrayList list = ReligionLogic.getMemList(id, 0);
 
         if (list != null)
         {
           for (int i = 0; i < list.size(); i++)
           {
             MyReligion_Bean bean = (MyReligion_Bean)list.get(i);
             if (ses.getRoleid() != bean.getUser_id())
             {
               RequestProcess.sendMsgBox(rps, "群发消息成功");
               ChatLogic.addPrivateChat(1000, "教派消息(" + tit_name + ")", bean.getUser_id(), "", content);
             }
           }
 
         }
 
         req.setP1(id);
         req.setP2(0);
         req.setP_str1("");
         return 2;
       }
 
       r = -5;
     }
 
     Religion_Bean rb = ReligionLogic.getReligionInfo(id);
     if ((rb == null) || (!manager))
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有此权限!");
     }
     else
     {
       if (r == -5)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("输入信息不合法,请重新输入.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("教派名称:" + rb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("发言:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(30);
       gpibean.setContent("");
       gpibean.setP1(57);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("确定");
       gpibean.setAct_id(1214);
       gpibean.setP2(9);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_set_min_lvl(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int qr = req.getP1();
     int lvl = 0;
     try {
       lvl = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException) {
     }
     boolean flag = true;
 
     gpPack.setPage_id(1215);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("入教限制");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1196);
 
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyReligion_Bean rbean = ReligionLogic.getUserReligion(ses.getRoleid());
     boolean master = false;
     int id = 0;
     if (rbean != null)
     {
       id = rbean.getId();
 
       gpPack.setRtn_p1(id);
 
       if (rbean.getStatus() == 2)
       {
         master = true;
       }
     }
     int r = 0;
     if ((qr == 9) && (master))
     {
       if ((lvl >= 0) && (lvl < 100))
       {
         ReligionLogic.setMin_lvl(id, lvl);
         RequestProcess.sendMsgBox(rps, "限制成功");
 
         req.setP1(id);
         req.setP_str1("");
         return 2;
       }
 
       r = -5;
     }
 
     Religion_Bean rb = ReligionLogic.getReligionInfo(id);
     if ((rb == null) || (!master))
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有此权限");
     }
     else
     {
       if (r == -5)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("输入等级不合法,请重新输入.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("教派名称:" + rb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("当前入教等级:" + rb.getMin_lvl());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("设置入教申请所需的最小等级");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent(String.valueOf(rb.getMin_lvl()));
       gpibean.setP1(2);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("级");
       gpibean.setP1(2);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("提交");
       gpibean.setAct_id(1215);
       gpibean.setP1(9);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_edit(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
 
     int qr = req.getP2();
 
     String jy = req.getP_str1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1216);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1196);
 
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyReligion_Bean rb = ReligionLogic.getUserReligion(ses.getRoleid());
     int rr = 0;
     if ((qr == 9) && (rb != null))
     {
       if ((rb.getStatus() != 2) || (rb.getId() != id))
       {
         rr = -1;
       }
       if (jy == null)
       {
         rr = -2;
       } else {
         boolean contain = false;
         if (RequestProcess.filter != null) {
           contain = RequestProcess.filter.containKeyword(jy);
           if (!contain) {
             contain = SanGuoUtil.checkFilter(jy);
           }
         }
         if (!contain) {
           contain = RequestProcess.findStrSensitiveWord(jy);
         }
         if (contain) {
           rr = -2;
         }
       }
       if (rr == 0) {
         rr = ReligionLogic.updateJiaoYi(id, ses.getRoleid(), jy);
       }
     }
     if (qr == 9)
     {
       switch (rr)
       {
       case 1:
         RequestProcess.sendMsgBox(rps, "修改教义成功");
 
         req.setP1(id);
         req.setP2(0);
         req.setP_str1("");
         return 2;
       case -1:
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的没有修改教义的权力");
         break;
       case -2:
         flag = false;
         RequestProcess.sendMsgBox(rps, "新教义不合法");
         break;
       case -9:
         flag = false;
         RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
       default:
         break;
       }
 
     }
     else if ((rb.getStatus() != 2) || (rb.getId() != id))
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您的没有修改教义的权力");
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("教派名称:" + rb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("原教义:" + rb.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("新教义");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(30);
       gpibean.setContent("");
       gpibean.setP1(57);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("确定");
       gpibean.setAct_id(1216);
       gpibean.setP1(id);
       gpibean.setP2(9);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_manager_list(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int dist = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(1217);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1227);
 
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyReligion_Bean rbean = ReligionLogic.getUserReligion(ses.getRoleid());
     boolean manager = false;
 
     if (rbean != null)
     {
       if ((rbean.getStatus() > 1) && (rbean.getStatus() < 5) && (rbean.getId() == id))
       {
         manager = true;
       }
     }
     Religion_Bean rb = ReligionLogic.getReligionInfo(id);
     if (rb == null)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "教派不存在!");
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("教派名称:" + rb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (dist > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(ReligionLogic.getDisName(dist) + "分舵");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       ArrayList list = ReligionLogic.getMemList(id, dist);
       if (list != null)
       {
         if (list.size() != 0)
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
             gpibean.setType(62);
             gpibean.setContent("更多");
             gpibean.setAct_id(1217);
             gpibean.setP1(id);
             gpibean.setP2(dist);
             gpibean.setP5(pageid + 1);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
           int pAGE_COUNT = 100;
           int start = pAGE_COUNT * pageid;
 
           for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             MyReligion_Bean bean = (MyReligion_Bean)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
 
             SiteBean siteBean = SiteLogic.getUserWhere(bean.getUser_id());
             if (siteBean == null)
               gpibean.setType(70);
             else {
               gpibean.setType(76);
             }
 
             gpibean.setContent(bean.getUser_name());
             gpibean.setAct_id(1229);
             gpibean.setP1(bean.getUser_id());
             gpibean.setP2(id);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             switch (bean.getStatus())
             {
             case 2:
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("<" + bean.getLeadTit() + ">");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
               break;
             case 3:
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("左护法");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
               break;
             case 4:
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("右护法");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
               break;
             case 5:
               if (dist > 0)
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("舵主");
                 gpibean.setIs_NewLine(0);
                 gpPack.list.add(gpibean);
               }
               else
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(76);
                 gpibean.setContent(ReligionLogic.getDisName(bean.getDistrict()) + "舵主");
                 gpibean.setAct_id(1217);
                 gpibean.setP1(id);
                 gpibean.setP2(bean.getDistrict());
                 gpibean.setIs_NewLine(0);
                 gpPack.list.add(gpibean);
               }
 
               break;
             case 6:
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("精英");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
               break;
             default:
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("(" + bean.getUser_level() + "级;" + bean.getHyd() + "活力)");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
           }
         }
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_up_level(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int qr = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1220);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1196);
 
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     boolean manager = false;
     boolean master = false;
 
     Religion_Bean bean = ReligionLogic.getReligionInfo(id);
     MyReligion_Bean rb = ReligionLogic.getUserReligion(ses.getRoleid());
 
     if (rb != null)
     {
       if ((rb.getStatus() > 1) && (rb.getStatus() < 5) && (rb.getId() == id))
       {
         manager = true;
         if (rb.getStatus() == 2) master = true;
       }
     }
 
     int r = 0;
     if ((master) && (bean.getId() == rb.getId()) && (bean.getLevel() < 5) && (qr == 9))
     {
       if (bean.getMoney() < ReligionLogic.LEVEL_UP_NEED_MONEY[(bean.getLevel() + 1)] * 2)
       {
         r = -2;
       }
       else if (bean.getCredit() < ReligionLogic.LEVEL_UP_NEED_CREDIT[(bean.getLevel() + 1)])
       {
         r = -3;
       }
       else
       {
         r = ReligionLogic.do_level_up(bean);
       }
 
     }
 
     if ((master) && (bean.getId() == rb.getId()))
     {
       if (bean.getLevel() == 5)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的教派已到达5级,不需要升级");
       }
       else if (qr == 9)
       {
         if (r == 1)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您的教派已成功升到" + (bean.getLevel() + 1) + "级,花费了" + ReligionLogic.LEVEL_UP_NEED_MONEY[(bean.getLevel() + 1)] + "两教派资金");
           req.setP1(id);
           return 2;
         }
         if (r == -2)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您的教派资金不足无法升级,要想将教派升级至" + (bean.getLevel() + 1) + "级,需要花费" + ReligionLogic.LEVEL_UP_NEED_MONEY[(bean.getLevel() + 1)] + "两的教派资金,并且教派资金必须达到" + ReligionLogic.LEVEL_UP_NEED_MONEY[(bean.getLevel() + 1)] * 2 + "两");
         }
         else if (r == -3)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您的教派声望不足无法升级,要想将教派升级至" + (bean.getLevel() + 1) + "级,需要声望达到" + ReligionLogic.LEVEL_UP_NEED_CREDIT[(bean.getLevel() + 1)]);
         }
         else
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
         }
 
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("升级教派至" + (bean.getLevel() + 1) + "级,需要声望达到" + ReligionLogic.LEVEL_UP_NEED_CREDIT[(bean.getLevel() + 1)] + ",资金达到" + ReligionLogic.LEVEL_UP_NEED_MONEY[(bean.getLevel() + 1)] * 2 + "两,并花费" + ReligionLogic.LEVEL_UP_NEED_MONEY[(bean.getLevel() + 1)] + "两的教派资金,是否确认升级?");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确定");
         gpibean.setAct_id(1220);
         gpibean.setP1(id);
         gpibean.setP2(9);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("取消");
         gpibean.setAct_id(1196);
         gpibean.setP1(id);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您不能升级教派");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_set_k(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1221);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("抗性设定");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1196);
 
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyReligion_Bean rbean = ReligionLogic.getUserReligion(ses.getRoleid());
     boolean manager = false;
     boolean master = false;
     if (rbean != null)
     {
       if ((rbean.getStatus() > 1) && (rbean.getStatus() < 5) && (rbean.getId() == id))
       {
         manager = true;
         if (rbean.getStatus() == 2) master = true;
       }
     }
     if (id == 0) id = rbean.getId();
     MyReligion_Bean bean = ReligionLogic.getUserReligion(ses.getRoleid());
     if (bean != null)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("教派抗性设定");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("主抗性:" + ReligionLogic.KANG_NAMES[bean.getKang1()] + ReligionLogic.KANG_1[bean.getLevel()] + "%");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("修改");
       gpibean.setAct_id(1230);
       gpibean.setP1(id);
       gpibean.setP2(1);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("次抗性:" + ReligionLogic.KANG_NAMES[bean.getKang2()] + ReligionLogic.KANG_2[bean.getLevel()] + "%");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("修改");
       gpibean.setAct_id(1230);
       gpibean.setP1(id);
       gpibean.setP2(2);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     else {
       flag = false;
       RequestProcess.sendMsgBox(rps, "教派不存在");
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_mem_lqgz(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int qr = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1223);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1196);
 
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyReligion_Bean rb = ReligionLogic.getUserReligion(ses.getRoleid());
     if ((rb != null) && (rb.getStatus() > 0))
     {
       if (qr == 9)
       {
         if (rb.getR_money() > 0)
         {
           if ((SanGuoUtil.MONEY_CHECK) && 
             (BankDAO.getUserAllMoneyInfo(ses.getRoleid()).getSilver() + rb.getR_money() > Constant.getsilverlimit(ses.getRoleid()))) {
             RequestProcess.sendMsgBox(rps, "您今天的银两操作量已达到上限，无法再进行该操作.");
             return 1;
           }
 
           int r = ReligionLogic.do_lqgz(ses.getRoleid());
 
           if (r > 0)
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "您已成功领取本月工资" + r + "两");
             req.setP1(id);
             return 2;
           }
 
           flag = false;
           RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
         }
         else
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您的本周工资已领");
         }
       }
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您不属于此教派");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_gx(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int type = req.getP2();
     int money = 0;
     try {
       money = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException) {
     }
     boolean flag = true;
 
     gpPack.setPage_id(1224);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("教派贡献");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1196);
 
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     MyReligion_Bean rb = ReligionLogic.getUserReligion(ses.getRoleid());
     if (rb == null)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您不属于此教派");
     }
     else if (type == -9)
     {
       if (money < 1)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "贡献银两数目不合法,请重新输入");
       }
       else if (TempLogic.getUserMoney(ses.getRoleid()) < money)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您现有的银两不足,请重新输入");
       }
       else
       {
         int r = ReligionLogic.do_gx(ses.getRoleid(), rb.getId(), money, User.getUserName(ses.getSid()));
         if (r == -1)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您现有的银两不足,请重新输入");
         }
         else if (r == -9)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
         }
         else
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您成功为您所在的教派贡献了" + money + "两资金");
           req.setP1(id);
           req.setP2(0);
           return 2;
         }
       }
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("携带银两:" + TempLogic.getUserMoney(ses.getRoleid()));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("教派名称:" + rb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("教派贡献");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("贡献度上限15000,向教派捐献100两可增加增加1贡献度,贡献度每周衰减1%");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请输入贡献银两");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("");
       gpibean.setP1(8);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("确定贡献");
       gpibean.setAct_id(1224);
       gpibean.setP1(id);
       gpibean.setP2(-9);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_leave(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int type = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(1225);
 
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
 
     MyReligion_Bean rb = ReligionLogic.getUserReligion(ses.getRoleid());
 
     if (type == -9)
     {
       if (rb == null)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您不属于此教派");
       }
       else
       {
         Calendar calendar = Calendar.getInstance();
         int day = calendar.get(7);
 
         if ((day == 7) || (day == 1))
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "周末教派大战期间,不允许叛教出走.");
         }
         else
         {
           int r = ReligionLogic.do_leave(ses.getRoleid(), rb.getId());
 
           if (r == -9)
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
           }
           else if (rb.getStatus() == 2)
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "您已成功退位");
             ChatLogic.addReligionChat(rb.getId(), 1000, "系统", rb.getUser_name() + "已成功退位.");
           }
           else
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "您已叛逃出教派" + rb.getName());
             ChatLogic.addReligionChat(rb.getId(), 1000, "系统", rb.getUser_name() + "已叛逃出教派");
           }
 
         }
 
         req.setP1(0);
         req.setP2(0);
         return 2;
       }
 
     }
     else if (rb == null)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您不属于此教派");
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("教派名称:" + rb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (rb.getStatus() == 2)
       {
         flag = false;
         String str = "您是当前教派所有者,是否确定退位让贤" + rb.getName();
         RequestProcess.sendMsgBox_Sel(rps, str, "确定", 1231, id, 0, 0, 0, 0);
       }
       else
       {
         flag = false;
         String str = "叛教出走将损失贡献度,是否确定叛逃出教派" + rb.getName();
         RequestProcess.sendMsgBox_Sel(rps, str, "确定", 1225, id, -9, 0, 0, 0);
       }
 
       req.setP1(rb.getId());
       req.setP2(0);
       return 3;
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_del(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
 
     int type = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1226);
 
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
 
     MyReligion_Bean rb = ReligionLogic.getUserReligion(ses.getRoleid());
 
     if (type == -9)
     {
       if ((rb == null) || (rb.getStatus() != 2) || (rb.getMem_count() > 2))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您不能解散此教派");
       }
       else
       {
         ReligionDAO.del_Rel(rb.getId());
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您已成功解散教派");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpPack.setRtn_act_id(1210);
       }
 
     }
     else if (rb == null)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您不属于此教派");
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("教派名称:" + rb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (rb.getStatus() == 2)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您是当前教派所有者,是否确定解散教派" + rb.getName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确定");
         gpibean.setAct_id(1226);
         gpibean.setP1(id);
         gpibean.setP2(-9);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("取消");
       gpibean.setAct_id(1196);
       gpibean.setP1(rb.getId());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     MyReligion_Bean myreligion_chat = ReligionLogic.getUserReligion(ses.getRoleid());
 
     if (myreligion_chat == null)
     {
       req.setP1(0);
       return 2;
     }
 
     if (myreligion_chat.getStatus() < 1)
     {
       req.setP1(0);
       return 2;
     }
 
     if (myreligion_chat != null)
     {
       req.setP1(myreligion_chat.getId());
 
       return 3;
     }
 
     return 1;
   }
 
   public static int send_religion_chat(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     String act = null;
     int act1 = req.getP1();
     int id = req.getP2();
     if (act1 == 1)
     {
       act = "addchat";
     }
     String content = req.getP_str1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1228);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1213);
 
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyReligion_Bean myreligion_chat = ReligionLogic.getUserReligion(ses.getRoleid());
 
     if ((act != null) && (myreligion_chat != null)) {
       content = RequestProcess.formatSensitiveWord(content);
       ChatLogic.addReligionChat(myreligion_chat.getId(), ses.getRoleid(), User.getUserName(ses.getSid()), MTK_Util.filterString(content));
       req.setP1(id);
       req.setP_str1("");
       return 2;
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("发言");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(30);
     gpibean.setContent("");
     gpibean.setP1(50);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("确定");
     gpibean.setAct_id(1228);
     gpibean.setP1(1);
     gpibean.setP2(id);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_mem_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int userid = req.getP1();
     int id = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1229);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1217);
 
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyReligion_Bean rbean = ReligionLogic.getUserReligion(ses.getRoleid());
     boolean manager = false;
     boolean master = false;
     if (rbean != null)
     {
       if ((rbean.getStatus() > 1) && (rbean.getStatus() < 5) && (rbean.getId() == id))
       {
         manager = true;
         if (rbean.getStatus() == 2) master = true;
       }
     }
     MyReligion_Bean ub = ReligionLogic.getUserReligion(userid);
     if (id == 0) id = ub.getId();
     if ((ub != null) && (ub.getId() == rbean.getId()))
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("教派名称:" + ub.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent(ub.getUser_name());
       gpibean.setAct_id(780);
       gpibean.setP1(ub.getUser_id());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String tmpStr = "";
       switch (ub.getStatus())
       {
       case 2:
         tmpStr = "<" + ub.getLeadTit() + ">";
         break;
       case 3:
         tmpStr = "<左护法>";
         break;
       case 4:
         tmpStr = "<右护法>";
         break;
       case 5:
         tmpStr = "<" + ReligionLogic.getDisName(ub.getDistrict()) + "舵主>";
         break;
       case 6:
         tmpStr = "<精英>";
         break;
       default:
         tmpStr = "<无>";
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("职位:" + tmpStr);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("贡献:" + ub.getPresent());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       int Show_flag = 0;
 
       if ((master) && (ub.getStatus() != 2))
       {
         Show_flag = 1;
       }
       if ((master) && (ub.getStatus() > 2))
       {
         Show_flag = 2;
       }
 
       if (Show_flag == 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("任命");
         gpibean.setAct_id(1232);
         gpibean.setP1(userid);
         gpibean.setP2(id);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else if (Show_flag == 2) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("免职");
         gpibean.setAct_id(1233);
         gpibean.setP1(userid);
         gpibean.setP2(id);
         gpibean.setP3(9);
         gpibean.setP4(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if ((ub.getStatus() == 1) && (manager) && (ub.getStatus() == 1))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("开除");
         gpibean.setAct_id(1234);
         gpibean.setP1(userid);
         gpibean.setP2(id);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_set_k2(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int type = req.getP2();
     int kang = req.getP3();
 
     boolean flag = true;
 
     gpPack.setPage_id(1230);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("抗性设定");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1221);
 
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyReligion_Bean rbean = ReligionLogic.getUserReligion(ses.getRoleid());
     boolean manager = false;
     boolean master = false;
     if (rbean != null)
     {
       if ((rbean.getStatus() > 1) && (rbean.getStatus() < 5) && (rbean.getId() == id))
       {
         manager = true;
         if (rbean.getStatus() == 2) master = true;
       }
     }
     if ((master) && (kang > 0))
     {
       ReligionLogic.set_kang(id, type, kang);
     }
 
     if (kang > 0)
     {
       ReligionLogic.set_mem_kang(ses.getRoleid(), type, kang);
     }
 
     if (id == 0) id = rbean.getId();
     MyReligion_Bean rb = ReligionLogic.getUserReligion(ses.getRoleid());
     if (rb != null)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("个人教派抗性设定");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       if (type == 1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("主抗性:" + ReligionLogic.KANG_NAMES[rb.getKang1()]);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("=选择主抗性=");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         type = 2;
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("次抗性:" + ReligionLogic.KANG_NAMES[rb.getKang2()]);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("=选择次抗性=");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       for (int i = 1; i < ReligionLogic.KANG_NAMES.length; i++)
       {
         if ((i != rb.getKang1()) && (i != rb.getKang2()) && (i != 2))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(ReligionLogic.KANG_NAMES[i]);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("选择");
           gpibean.setAct_id(1230);
           gpibean.setP1(id);
           gpibean.setP2(type);
           gpibean.setP3(i);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有管理权限");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_master_leave(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int type = req.getP2();
     int uid = req.getP3();
     boolean flag = true;
 
     gpPack.setPage_id(1231);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1196);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     MyReligion_Bean rb = ReligionLogic.getUserReligion(ses.getRoleid());
     gpPack.setRtn_p1(rb.getId());
     if ((rb != null) && (rb.getStatus() == 2))
     {
       if (type == -9)
       {
         MyReligion_Bean ubb = ReligionLogic.getUserReligion(uid);
         if ((ubb != null) && (ubb.getId() == rb.getId()) && (ubb.getStatus() > 1))
         {
           int r = ReligionLogic.do_master_leave(ses.getRoleid(), rb.getId(), ubb.getUser_id());
           if (r == -9)
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
           }
           else
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "您已成功传位");
           }
 
           req.setP1(id);
           req.setP2(0);
           req.setP3(0);
           return 2;
         }
 
         flag = false;
         RequestProcess.sendMsgBox(rps, "您选择的用户不能继位");
 
         req.setP1(id);
         req.setP2(0);
         req.setP3(0);
         return 2;
       }
 
       ArrayList list2 = ReligionLogic.getMemList(rb.getId(), 0);
       ArrayList list = new ArrayList();
       for (int i = 0; i < list2.size(); i++)
       {
         MyReligion_Bean bean = (MyReligion_Bean)list2.get(i);
         if ((bean.getStatus() > 1) && (bean.getStatus() < 6))
         {
           list.add(bean);
         }
       }
 
       if (list.size() > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("请选择传位对象");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
         for (int i = 0; i < list.size(); i++)
         {
           MyReligion_Bean bean = (MyReligion_Bean)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(bean.getUser_name() + "[" + bean.getLeadTit() + "]");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("选择");
           gpibean.setAct_id(1231);
           gpibean.setP1(rb.getId());
           gpibean.setP2(-9);
           gpibean.setP3(bean.getUser_id());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("目前您的教派没有拥有官职的候选人,请先任命护法或舵主再传位.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您不属于此教派");
       req.setP1(id);
       req.setP2(0);
       req.setP3(0);
       return 2;
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_mem_rm(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int userid = req.getP1();
     int id = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1232);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyReligion_Bean rbean = ReligionLogic.getUserReligion(ses.getRoleid());
     boolean manager = false;
     boolean master = false;
     if (rbean != null)
     {
       if ((rbean.getStatus() > 1) && (rbean.getStatus() < 5) && (rbean.getId() == id))
       {
         manager = true;
         if (rbean.getStatus() == 2) master = true;
       }
     }
 
     MyReligion_Bean ub = ReligionLogic.getUserReligion(userid);
 
     if (id == 0) id = ub.getId();
 
     if (master)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("教派名称:" + ub.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (ub.getStatus() > 2)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(ub.getLeadTit());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("任命");
         gpibean.setAct_id(1233);
         gpibean.setP1(userid);
         gpibean.setP2(id);
         gpibean.setP4(2);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       if (ub.getStatus() != 3)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("左护法");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("任命");
         gpibean.setAct_id(1233);
         gpibean.setP1(userid);
         gpibean.setP2(id);
         gpibean.setP4(3);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       if (ub.getStatus() != 4)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("右护法");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("任命");
         gpibean.setAct_id(1233);
         gpibean.setP1(userid);
         gpibean.setP2(id);
         gpibean.setP4(4);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       if (ub.getStatus() != 5)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(ReligionLogic.getDisName(1) + "舵主");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("任命");
         gpibean.setAct_id(1233);
         gpibean.setP1(userid);
         gpibean.setP2(id);
         gpibean.setP4(5);
         gpibean.setP5(1);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(ReligionLogic.getDisName(11) + "舵主");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("任命");
         gpibean.setAct_id(1233);
         gpibean.setP1(userid);
         gpibean.setP2(id);
         gpibean.setP4(5);
         gpibean.setP5(11);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(ReligionLogic.getDisName(12) + "舵主");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("任命");
         gpibean.setAct_id(1233);
         gpibean.setP1(userid);
         gpibean.setP2(id);
         gpibean.setP4(5);
         gpibean.setP5(12);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(ReligionLogic.getDisName(13) + "舵主");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("任命");
         gpibean.setAct_id(1233);
         gpibean.setP1(userid);
         gpibean.setP2(id);
         gpibean.setP4(5);
         gpibean.setP5(13);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(ReligionLogic.getDisName(14) + "舵主");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("任命");
         gpibean.setAct_id(1233);
         gpibean.setP1(userid);
         gpibean.setP2(id);
         gpibean.setP4(5);
         gpibean.setP5(14);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(ReligionLogic.getDisName(4) + "舵主");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("任命");
         gpibean.setAct_id(1233);
         gpibean.setP1(userid);
         gpibean.setP2(id);
         gpibean.setP4(5);
         gpibean.setP5(4);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       if ((ub.getStatus() != 6) && (ReligionLogic.getJY_Count(id) < 10))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("精英");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("任命");
         gpibean.setAct_id(1233);
         gpibean.setP1(userid);
         gpibean.setP2(id);
         gpibean.setP4(6);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有管理权限");
     }
 
     gpPack.setRtn_act_id(1229);
 
     gpPack.setRtn_p1(userid);
     gpPack.setRtn_p2(id);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_mem_rm_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int userid = req.getP1();
     int status = req.getP4();
     int id = req.getP2();
     int qr = req.getP3();
     int dist = req.getP5();
 
     boolean flag = true;
 
     gpPack.setPage_id(1233);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1229);
 
     gpPack.setRtn_p1(userid);
     gpPack.setRtn_p2(id);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyReligion_Bean rbean = ReligionLogic.getUserReligion(ses.getRoleid());
     boolean manager = false;
     boolean master = false;
     if (rbean != null)
     {
       if ((rbean.getStatus() > 1) && (rbean.getStatus() < 5) && (rbean.getId() == id))
       {
         manager = true;
         if (rbean.getStatus() == 2) master = true;
       }
     }
     if ((master) && (userid > 0) && (qr == 9))
     {
       ReligionLogic.do_rm(userid, status, id, ses.getRoleid(), dist);
 
       req.setP1(userid);
       req.setP2(id);
       req.setP3(0);
       req.setP4(0);
       req.setP5(0);
       return 2;
     }
 
     MyReligion_Bean ub = ReligionLogic.getUserReligion(userid);
 
     if (id == 0) id = ub.getId();
 
     if ((ub != null) && (ub.getId() == rbean.getId()) && (master))
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("教派名称:" + ub.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (status == 2)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您任命");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(ub.getUser_name());
         gpibean.setAct_id(780);
         gpibean.setP1(ub.getUser_id());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("为" + ub.getLeadTit() + ",您将解除" + ub.getLeadTit() + "职位,否执行");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确认");
         gpibean.setAct_id(1233);
         gpibean.setP1(userid);
         gpibean.setP2(id);
         gpibean.setP3(9);
         gpibean.setP4(status);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("取消");
         gpibean.setAct_id(1229);
         gpibean.setP1(userid);
         gpibean.setP2(id);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else if (status == 3)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您任命");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(ub.getUser_name());
         gpibean.setAct_id(780);
         gpibean.setP1(ub.getUser_id());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("为左护法,是否执行");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确认");
         gpibean.setAct_id(1233);
         gpibean.setP1(userid);
         gpibean.setP2(id);
         gpibean.setP3(9);
         gpibean.setP4(status);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("取消");
         gpibean.setAct_id(1229);
         gpibean.setP1(userid);
         gpibean.setP2(id);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else if (status == 4)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您任命");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(ub.getUser_name());
         gpibean.setAct_id(780);
         gpibean.setP1(ub.getUser_id());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("为右护法,是否执行");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确认");
         gpibean.setAct_id(1233);
         gpibean.setP1(userid);
         gpibean.setP2(id);
         gpibean.setP3(9);
         gpibean.setP4(status);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("取消");
         gpibean.setAct_id(1229);
         gpibean.setP1(userid);
         gpibean.setP2(id);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else if (status == 5)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您任命");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(ub.getUser_name());
         gpibean.setAct_id(780);
         gpibean.setP1(ub.getUser_id());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("为" + ReligionLogic.getDisName(dist) + "舵主,是否执行");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确认");
         gpibean.setAct_id(1233);
         gpibean.setP1(userid);
         gpibean.setP2(id);
         gpibean.setP3(9);
         gpibean.setP4(status);
         gpibean.setP5(dist);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("取消");
         gpibean.setAct_id(1229);
         gpibean.setP1(userid);
         gpibean.setP2(id);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else if (status == 6)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您任命");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(ub.getUser_name());
         gpibean.setAct_id(780);
         gpibean.setP1(ub.getUser_id());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("为精英,是否执行");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确认");
         gpibean.setAct_id(1233);
         gpibean.setP1(userid);
         gpibean.setP2(id);
         gpibean.setP3(9);
         gpibean.setP4(status);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("取消");
         gpibean.setAct_id(1229);
         gpibean.setP1(userid);
         gpibean.setP2(id);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_mem_kick_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int userid = req.getP1();
     int id = req.getP2();
     int qr = req.getP3();
 
     boolean flag = true;
 
     gpPack.setPage_id(1234);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1229);
 
     gpPack.setRtn_p1(userid);
     gpPack.setRtn_p2(id);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyReligion_Bean rbean = ReligionLogic.getUserReligion(ses.getRoleid());
 
     MyReligion_Bean ub = ReligionLogic.getUserReligion(userid);
 
     boolean manager = false;
 
     int r = 0;
 
     if (rbean != null)
     {
       if ((rbean.getStatus() > 1) && (rbean.getStatus() < 5) && (rbean.getId() == id))
       {
         manager = true;
       }
     }
     if ((manager) && (userid > 0) && (qr == 9) && (ub != null) && (ub.getStatus() != 2))
     {
       Calendar calendar = Calendar.getInstance();
       int day = calendar.get(7);
       if ((day == 7) || (day == 1))
       {
         r = -6;
       }
       else
       {
         r = ReligionLogic.do_kick(userid, id, User.getRoleName(ses.getSid()));
         req.setP1(id);
         req.setP2(0);
         req.setP3(0);
         return 2;
       }
     }
 
     if (id == 0) id = ub.getId();
 
     if (qr == 9)
     {
       if (r == 1)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您已将" + ub.getUser_name() + "开除出本教");
       }
       else if (r == -1)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, ub.getUser_name() + "不属于本教成员");
       }
       else if (r == -6)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "周末教派大战期间,不允许开除教众.");
       }
       else if (r == -9)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
       }
 
     }
     else if ((ub != null) && (ub.getId() == rbean.getId()) && (manager))
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("教派名称:" + rbean.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您将把");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent(ub.getUser_name());
       gpibean.setAct_id(780);
       gpibean.setP1(ub.getUser_id());
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("开除出教派,是否执行?");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("确认");
       gpibean.setAct_id(1234);
       gpibean.setP1(userid);
       gpibean.setP2(id);
       gpibean.setP3(9);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("取消");
       gpibean.setAct_id(1229);
       gpibean.setP1(userid);
       gpibean.setP2(id);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_create_descr(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int pageid = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(1379);
 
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
 
     if (User.getLvl(ses.getSid()) < 15) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "对不起，想要成立教派必须达到15级，请您加油升级吧~");
     }
 
     if ((pageid < 1) || (pageid > 2))
     {
       pageid = 1;
     }
 
     if (pageid == 1)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("教派创建后,24小时内加入人数达到10人以上,教派自动成立.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("下一步");
       gpibean.setAct_id(1379);
       gpibean.setP1(2);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("创建教派需交纳50万两原始资金教派成立之后自动作为教派活动资金教派人数24小时内不足10人,教派创建失败,资金自动退回.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("下一步");
       gpibean.setAct_id(1235);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpPack.setRtn_act_id(1379);
 
       gpPack.setRtn_p1(1);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_create_religion(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1235);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("创建教派");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1379);
 
     gpPack.setRtn_p1(2);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("教派名称:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(30);
     gpibean.setContent("");
     gpibean.setP1(2);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("请输入教派类型代号:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
     gpibean.setContent("1");
     gpibean.setP1(2);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("(1:派,2:教,3:门,4:宫,5:楼)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("(6:阁,7:军,8:组,9:社,10:族)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("注:教派代号如果大于10，都将以10(族)定义");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("教派教义:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(30);
     gpibean.setContent("");
     gpibean.setP1(57);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("创建");
     gpibean.setAct_id(1236);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("取消");
     gpibean.setAct_id(1346);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_create_religion_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     String name = req.getP_str1();
     int ntype = Integer.parseInt(req.getP_str2().trim());
     String jy = req.getP_str3();
 
     boolean flag = true;
 
     boolean contain = false;
     boolean contain1 = false;
     if (RequestProcess.filter != null) {
       contain = RequestProcess.filter.containKeyword(name);
       if (!contain) {
         contain = SanGuoUtil.checkFilter(name);
       }
       contain1 = RequestProcess.filter.containKeyword(jy);
       if (!contain1) {
         contain1 = SanGuoUtil.checkFilter(jy);
       }
     }
     name = name.trim();
     jy = jy.trim();
     if (!contain) {
       contain = RequestProcess.findStrSensitiveWord(name);
     }
     if (!contain1) {
       contain = RequestProcess.findStrSensitiveWord(jy);
     }
 
     SiteBean site = User.getUserCurSite(ses.getSid());
     if ((name.equals(null)) || (name.equals(""))) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "帮派名为空,请重新输入");
       return 1;
     }if (name.length() > 2) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "帮派名最长不能超过2个字，请重新命名");
       return 1;
     }
     if (contain) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "帮派名输入不合法,请重新输入");
       return 1;
     }
     if (contain1) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "帮派教义输入不合法,请重新输入");
       return 1;
     }
 
     switch (ntype)
     {
     case 1:
       name = name + "派";
       break;
     case 2:
       name = name + "教";
       break;
     case 3:
       name = name + "门";
       break;
     case 4:
       name = name + "宫";
       break;
     case 5:
       name = name + "楼";
       break;
     case 6:
       name = name + "阁";
       break;
     case 7:
       name = name + "军";
       break;
     case 8:
       name = name + "组";
       break;
     case 9:
       name = name + "社";
       break;
     default:
       name = name + "族";
     }
 
     int r = ReligionLogic.create_religion(ses.getRoleid(), name, jy);
 
     if (r > 0)
     {
       req.setP1(r);
       req.setP2(0);
       req.setP3(0);
       req.setP4(0);
       req.setP5(0);
       return 2;
     }
 
     switch (r)
     {
     case 0:
       flag = false;
       RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
       break;
     case -1:
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有祭坛,不能创建教派,请找云游商人购买祭坛后再来创建教派");
       break;
     case -2:
       flag = false;
       RequestProcess.sendMsgBox(rps, "您已加入其他教派,如果要创建教派,请先退出现有教派");
       break;
     case -3:
       flag = false;
       String str = "您的资金不足,无法创建教派,您可以去充值金砖后兑换成银两";
       RequestProcess.sendMsgBox_Sel(rps, str, "去商城", 1120, 3, 0, 0, 0, 0);
       break;
     case -5:
       flag = false;
       RequestProcess.sendMsgBox(rps, "您的教派名称已经被使用,请重新创建");
       return 3;
     case -6:
       flag = false;
       RequestProcess.sendMsgBox(rps, "您还没有在城市中定居,无法创建教派,请到周边城市的官府申请定居,或者接受城市管理者的邀请!");
       break;
     case -33:
       flag = false;
       RequestProcess.sendMsgBox(rps, "对不起,要加入教派需要先有定居地");
       break;
     case -34:
       flag = false;
       RequestProcess.sendMsgBox(rps, "对不起,您还有加入教派申请，不能创建教派");
     }
 
     return 4;
   }
 
   public static int get_religion_token_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int pageid = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(1238);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("教派令");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int amounts = 0;
     amounts = ReligionDAO.getTokenCounts();
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("教派令说明：");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(12);
     gpibean.setContent("全区前10名达到15级的玩家可以在教派守护处领取教派令一枚,拥有此令可以免费创建教派一个");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (amounts == 10) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("很遗憾,教派令已全部赠送");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("教派令只免费发放10枚,目前剩余" + (10 - amounts) + 
         "枚,心动不如行动,快去升级吧");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(12);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("领取");
     gpibean.setAct_id(1237);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int get_religion_token(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int pageid = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(1237);
 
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
 
     MyReligion_Bean myreligion_chat = ReligionLogic.getUserReligion(ses
       .getRoleid());
 
     if (User.getLvl(ses.getSid()) < 15) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "对不起，15级以后才能领取教派令，请您加油升级吧~");
     } else if (myreligion_chat != null) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "对不起，您已经加入其他教派不能再领取教派令");
     } else if (!GoodsDAO.check_religion_token_by_user(ses.getRoleid())) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "对不起，您已经领取过教派令，不能再重复领取");
     } else if (!GoodsDAO.check_religion_token()) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "对不起，教派令已全部赠送，谢谢您对我们游戏的大力支持");
     } else {
       PayDAO.insertPresentLogs(ses.getRoleid(), "", 9);
       Goods_Logic.userAddGoods(ses.getRoleid(), 400, 1, 139);
 
       flag = false;
       RequestProcess.sendMsgBox(rps, "恭喜您成功领取教派令,拥有此令可以免费创建教派一个");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_religion_invite_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int pay_type = req.getP1();
     int r_id = req.getP2();
     int act = req.getP3();
     String lvlStr = req.getP_str1();
     String moneyStr = req.getP_str2();
     String numStr = req.getP_str3();
 
     gpPack.setPage_id(6140);
 
     gpPack.setPage_type(1);
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setTitle("入教邀请");
 
     gpPack.setRtn_act_id(1227);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (!SanGuoUtil.religion_invite) {
       RequestProcess.sendMsgBox(rps, "教派邀请功能暂未开启,敬请期待.");
       return 1;
     }
 
     ReligionInviteMinssion bean = ReligionLogic.getReligionInviteMinssion(r_id);
     Religion_Bean religion = ReligionLogic.getReligionInfo(r_id);
     if (religion == null) {
       RequestProcess.sendMsgBox(rps, "获取教派信息失败");
       return 1;
     }
 
     if (act == 99)
     {
       MyReligion_Bean my_religion = ReligionLogic.getUserReligion(ses.getRoleid());
       if ((my_religion == null) || (my_religion.getStatus() != 2) || (my_religion.getId() != r_id)) {
         RequestProcess.sendMsgBox(rps, "参数错误,请规范游戏");
         return 1;
       }
 
       if ((pay_type != 1) && (pay_type != 2)) {
         RequestProcess.sendMsgBox(rps, "参数错误,请规范游戏");
         req.setP1(1);
         req.setP2(r_id);
         req.setP3(0);
         return send_religion_invite_index(req, rps, ses);
       }
 
       if ((lvlStr == null) || (moneyStr == null) || (numStr == null) || (lvlStr.length() == 0) || (moneyStr.length() == 0) || (numStr.length() == 0)) {
         RequestProcess.sendMsgBox(rps, "请完善任务信息后重试!");
         req.setP1(1);
         req.setP2(r_id);
         req.setP3(0);
         return send_religion_invite_index(req, rps, ses);
       }
 
       int lvl = Integer.parseInt(lvlStr);
       int money = Integer.parseInt(moneyStr);
       int num = Integer.parseInt(numStr);
 
       if (lvl < 15) {
         RequestProcess.sendMsgBox(rps, "邀请级别必须在15级以上.");
         req.setP1(1);
         req.setP2(r_id);
         req.setP3(0);
         return send_religion_invite_index(req, rps, ses);
       }
 
       if (lvl > 89) {
         RequestProcess.sendMsgBox(rps, "超过级别上限,请重新输入.");
         req.setP1(1);
         req.setP2(r_id);
         req.setP3(0);
         return send_religion_invite_index(req, rps, ses);
       }
 
       if (lvl < religion.getMin_lvl()) {
         RequestProcess.sendMsgBox(rps, "邀请级别不能低于教派的入教等级要求!");
         req.setP1(1);
         req.setP2(r_id);
         req.setP3(0);
         return send_religion_invite_index(req, rps, ses);
       }
 
       if ((pay_type == 1) && (money > 1000)) {
         RequestProcess.sendMsgBox(rps, "最高奖励不能超过1000金砖");
         req.setP1(1);
         req.setP2(r_id);
         req.setP3(0);
         return send_religion_invite_index(req, rps, ses);
       }
 
       if ((pay_type == 2) && (money > 10000)) {
         RequestProcess.sendMsgBox(rps, "最高奖励不能超过10000银两");
         req.setP1(1);
         req.setP2(r_id);
         req.setP3(0);
         return send_religion_invite_index(req, rps, ses);
       }
 
       if (num <= 0) {
         RequestProcess.sendMsgBox(rps, "邀请人数必须大于0,请重新输入");
         req.setP1(1);
         req.setP2(r_id);
         req.setP3(0);
         return send_religion_invite_index(req, rps, ses);
       }
 
       if (money < 0) {
         RequestProcess.sendMsgBox(rps, "奖励金额不能小于0,请重新输入");
         req.setP1(1);
         req.setP2(r_id);
         req.setP3(0);
         return send_religion_invite_index(req, rps, ses);
       }
 
       if (num > 50) {
         RequestProcess.sendMsgBox(rps, "邀请人数不能超过50人,请重新输入");
         req.setP1(1);
         req.setP2(r_id);
         req.setP3(0);
         return send_religion_invite_index(req, rps, ses);
       }
 
       if (money * num < 0) {
         RequestProcess.sendMsgBox(rps, "获取参数失败,请您重新输入");
         req.setP1(1);
         req.setP2(r_id);
         req.setP3(0);
         return send_religion_invite_index(req, rps, ses);
       }
 
       if ((pay_type == 1) && (TempLogic.getUserGold(ses.getRoleid()) < money * num))
       {
         RequestProcess.sendMsgBox(rps, "金砖不足,请充值后重试");
         req.setP1(1);
         req.setP2(r_id);
         req.setP3(0);
         return send_religion_invite_index(req, rps, ses);
       }
 
       if ((pay_type == 2) && (TempLogic.getUserMoney(ses.getRoleid()) < money * num)) {
         RequestProcess.sendMsgBox(rps, "银两不足");
         req.setP1(1);
         req.setP2(r_id);
         req.setP3(0);
         return send_religion_invite_index(req, rps, ses);
       }
 
       if (bean != null) {
         bean.setLeader_id(ses.getRoleid());
         bean.setMin_lvl(lvl);
         bean.setMoney(money);
         bean.setPay_type(pay_type);
         bean.setTotal_num(num);
         bean.setState(1);
         bean.setNum(0);
         bean.setReligion_id(r_id);
         if (ReligionLogic.do_fb(bean, 1) == 1) {
           RequestProcess.sendMsgBox(rps, "恭喜您发布邀请任务成功");
           req.setP1(1);
           req.setP2(r_id);
           req.setP3(0);
           return send_religion_invite_index(req, rps, ses);
         }
         req.setP1(1);
         req.setP2(r_id);
         req.setP3(0);
         RequestProcess.sendMsgBox(rps, "发布邀请任务失败,请重试");
         return send_religion_invite_index(req, rps, ses);
       }
 
       bean = new ReligionInviteMinssion();
       bean.setMin_lvl(lvl);
       bean.setMoney(money);
       bean.setPay_type(pay_type);
       bean.setTotal_num(num);
       bean.setState(1);
       bean.setReligion_id(r_id);
       bean.setLeader_id(ses.getRoleid());
       if (ReligionLogic.do_fb(bean, 0) == 1) {
         RequestProcess.sendMsgBox(rps, "恭喜您发布邀请任务成功");
         req.setP1(1);
         req.setP2(r_id);
         req.setP3(0);
         return send_religion_invite_index(req, rps, ses);
       }
       req.setP1(1);
       req.setP2(r_id);
       req.setP3(0);
       RequestProcess.sendMsgBox(rps, "发布邀请任务失败,请重试");
       return send_religion_invite_index(req, rps, ses);
     }
 
     if (act == 77)
     {
       MyReligion_Bean my_religion = ReligionLogic.getUserReligion(ses.getRoleid());
       if ((my_religion == null) || (my_religion.getStatus() != 2) || (my_religion.getId() != r_id)) {
         RequestProcess.sendMsgBox(rps, "参数错误,请规范游戏");
         return 1;
       }
 
       SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
       Date date = null;
       try {
         date = sdf.parse(bean.getCreation_date());
       } catch (ParseException e) {
         e.printStackTrace();
       }
 
       long time = 600000L + date.getTime() - System.currentTimeMillis();
       String str = "";
       if (time > 0L) {
         long day = time / 86400000L;
         long hour = time / 3600000L - day * 24L;
         long min = time / 60000L - day * 24L * 60L - hour * 60L;
         if (hour > 0L)
           str = hour + "小时" + min + "分";
         else {
           str = min + "分钟";
         }
         RequestProcess.sendMsgBox(rps, str + "后才可撤销邀请任务");
         req.setP1(1);
         req.setP2(r_id);
         req.setP3(0);
         return send_religion_invite_index(req, rps, ses);
       }
 
       bean.setState(2);
       if (ReligionLogic.do_cx(bean) == 1) {
         RequestProcess.sendMsgBox(rps, "撤销任务成功");
         req.setP1(1);
         req.setP2(r_id);
         req.setP3(0);
         return send_religion_invite_index(req, rps, ses);
       }
       req.setP1(1);
       req.setP2(r_id);
       req.setP3(0);
       RequestProcess.sendMsgBox(rps, "撤销任务失败,请重新再试");
       return send_religion_invite_index(req, rps, ses);
     }
 
     if ((bean != null) && (bean.getState() == 1)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("邀请级别:" + bean.getMin_lvl());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String str = "";
       if (bean.getPay_type() == 1)
         str = "金砖";
       else if (bean.getPay_type() == 2) {
         str = "两";
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("奖励金额:" + bean.getMoney() + str + "/人");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("邀请人数:" + bean.getNum() + "/" + bean.getTotal_num());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("撤销任务");
       gpibean.setAct_id(6140);
       gpibean.setP1(pay_type);
       gpibean.setP2(r_id);
       gpibean.setP3(77);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("设定邀请级别:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent(lvlStr);
       gpibean.setP1(12);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("注：设定等级需大于15级");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(99);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("奖励类型:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (pay_type == 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(12);
         gpibean.setContent("金砖");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(63);
         gpibean.setContent("银两");
         gpibean.setAct_id(6140);
         gpibean.setP1(2);
         gpibean.setP2(r_id);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else if (pay_type == 2) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(63);
         gpibean.setContent("金砖");
         gpibean.setAct_id(6140);
         gpibean.setP1(1);
         gpibean.setP2(r_id);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(12);
         gpibean.setContent("银两");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(99);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("邀请成功奖励:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent(moneyStr);
       gpibean.setP1(8);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("设定邀请人数:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent(numStr);
       gpibean.setP1(2);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("注:10分钟后可撤销任务,剩余奖励自动返还");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("发布任务");
       gpibean.setAct_id(6140);
       gpibean.setP1(pay_type);
       gpibean.setP2(r_id);
       gpibean.setP3(99);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     RequestProcess.sendCancelQRTN(rps);
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int manager_user_invite(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int roleid = req.getP1();
     MyReligion_Bean rb = ReligionLogic.getUserReligion(ses.getRoleid());
     if (rb == null) {
       RequestProcess.sendMsgBox(rps, "获取教派信息失败");
       return 1;
     }
 
     ReligionInviteLog log = ReligionDAO.getRoleLastLog(ses.getRoleid(), roleid);
     if (log != null) {
       SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
       Date date = null;
       try {
         date = sdf.parse(log.getCreation_date());
       } catch (ParseException e) {
         e.printStackTrace();
       }
 
       long time = 300000L + date.getTime() - System.currentTimeMillis();
       String str = "";
       if (time > 0L) {
         long day = time / 86400000L;
         long hour = time / 3600000L - day * 24L;
         long min = time / 60000L - day * 24L * 60L - hour * 60L;
         if (hour > 0L)
           str = hour + "小时" + min + "分";
         else {
           str = min + "分钟";
         }
         RequestProcess.sendMsgBox(rps, str + "后才可再次发出邀请.先去邀请其他玩家吧");
         return 1;
       }
 
     }
 
     ReligionInviteMinssion bean = ReligionLogic.getReligionInviteMinssion(rb.getId());
     if ((bean != null) && (bean.getState() == 1))
     {
       ReligionLogic.do_yq(roleid, ses.getRoleid(), bean.getMoney(), rb.getId(), User.getUserName(ses.getSid()), rb.getName());
       String content = User.getUserName(ses.getSid()) + "邀请您加入教派" + "'" + rb.getName() + "'" + ",教义:" + rb.getDescr();
       UserHeadInfo.addHeadInfo_Type2(roleid, content, "查看详情", 6142, 0, 0, 0, 0, 0);
 
       String s = "";
       if (bean.getPay_type() == 1)
         s = "金砖";
       else {
         s = "银两";
       }
 
       boolean manager = false;
       if ((rb.getStatus() > 1) && (rb.getStatus() < 5))
       {
         manager = true;
       }
       if (manager) {
         if (bean.getMoney() > 0)
           RequestProcess.sendMsgBox(rps, "您已成功向" + RoleLogic.getRoleName(roleid) + "发起加入本教派的邀请,若玩家同意，您可获得" + bean.getMoney() + s + "的奖励");
         else {
           RequestProcess.sendMsgBox(rps, "您已成功向" + RoleLogic.getRoleName(roleid) + "发起加入本教派的邀请,感谢您对教派作出的贡献");
         }
       }
       else if (bean.getMoney() > 0)
         RequestProcess.sendMsgBox(rps, "您已成功向" + RoleLogic.getRoleName(roleid) + "发起加入本教派的邀请,若教主批准，您可获得" + bean.getMoney() + 
           s + "的奖励");
       else {
         RequestProcess.sendMsgBox(rps, "您已成功向" + RoleLogic.getRoleName(roleid) + 
           "发起加入本教派的邀请,感谢您对教派作出的贡献");
       }
 
       return 1;
     }
     RequestProcess.sendMsgBox(rps, "教主已经取消了此次邀请任务");
     return 1;
   }
 
   public static int send_invite_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int act = req.getP1();
     int r_id = req.getP2();
     int invite_id = req.getP3();
     int log_id = req.getP4();
 
     gpPack.setPage_id(6142);
 
     gpPack.setPage_type(2);
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setTitle("受邀记录");
 
     gpPack.setRtn_act_id(1227);
 
     gpPack.setRtn_p1(1);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (!SanGuoUtil.religion_invite) {
       RequestProcess.sendMsgBox(rps, "教派邀请功能暂未开启,敬请期待.");
       return 1;
     }
 
     if (act == 1) {
       Religion_Bean bean = ReligionLogic.getReligionInfo(r_id);
       if (bean == null) {
         req.setP1(0);
         req.setP2(0);
         req.setP3(0);
         RequestProcess.sendMsgBox(rps, "获取教派信息失败");
         return send_invite_info(req, rps, ses);
       }
 
       MyReligion_Bean my_rb = ReligionLogic.getUserReligion(ses.getRoleid());
       if (my_rb != null) {
         req.setP1(0);
         req.setP2(0);
         req.setP3(0);
         RequestProcess.sendMsgBox(rps, "离开教派三天后才能同意新的教派邀请.");
         return send_invite_info(req, rps, ses);
       }
 
       MyReligion_Bean rb = ReligionLogic.getUserReligion(invite_id);
       ReligionInviteMinssion m = ReligionLogic.getReligionInviteMinssion(r_id);
 
       if ((m != null) && (m.getState() == 1)) {
         if ((rb == null) || (rb.getId() != r_id)) {
           req.setP1(r_id);
           req.setP2(0);
           send_religion_mem_add(req, rps, ses);
           ReligionLogic.updateInviteState(log_id, ses.getRoleid(), 2);
           ReligionLogic.updateSqType(log_id, r_id, ses.getRoleid());
         } else {
           boolean manager = false;
           if ((rb.getStatus() > 1) && (rb.getStatus() < 5))
           {
             manager = true;
           }
           if (manager)
           {
             if (bean.getMem_count() >= ReligionLogic.MEM_LIMIT[bean.getLevel()])
             {
               req.setP1(0);
               req.setP2(0);
               req.setP3(0);
               RequestProcess.sendMsgBox(rps, "该教派成员已满");
               return send_invite_info(req, rps, ses);
             }
 
             ReligionLogic.updateInviteState(log_id, ses.getRoleid(), 2);
             ReligionLogic.do_invite_mem_new_master(ses.getRoleid(), rb.getId(), log_id, invite_id);
             req.setP1(r_id);
             req.setP2(0);
             req.setP3(0);
             req.setP4(0);
             return send_religion_info(req, rps, ses);
           }
 
           req.setP1(r_id);
           req.setP2(0);
           send_religion_mem_add(req, rps, ses);
           ReligionLogic.updateInviteState(log_id, ses.getRoleid(), 2);
           ReligionLogic.updateSqType(log_id, r_id, ses.getRoleid());
         }
       }
       else
       {
         req.setP1(0);
         req.setP2(0);
         req.setP3(0);
         RequestProcess.sendMsgBox(rps, "该邀请信息已过期");
         return send_invite_info(req, rps, ses);
       }
     }
     else if (act == 2) {
       ReligionLogic.updateInviteState(log_id, ses.getRoleid(), 3);
       RequestProcess.sendMsgBox(rps, "您已拒绝该邀请,该邀请将不再出现在受邀信息中");
     } else if (act == 3) {
       ReligionLogic.do_jj(ses.getRoleid());
       RequestProcess.sendMsgBox(rps, "您已设置拒绝邀请,此后3天内将不会收到任何邀请信息,3天后自动取消");
     } else if (act == 4) {
       ReligionLogic.do_qxjj(ses.getRoleid());
       RequestProcess.sendMsgBox(rps, "您已取消拒绝邀请.");
     }
 
     ArrayList list = ReligionLogic.getInviteLogByRoleid(ses.getRoleid());
 
     if (list.size() > 0) {
       int N = 0;
       if (list.size() % 80 > 0) {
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
         gpibean.setType(57);
         gpibean.setContent("更多");
         gpibean.setAct_id(6123);
         gpibean.setP1(1);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       int pAGE_COUNT = 80;
       int start = pAGE_COUNT * pageid;
 
       int i = start;
       do { ReligionInviteLog bean = (ReligionInviteLog)list.get(i);
 
         Religion_Bean r = ReligionLogic.getReligionInfo(bean.getReligion_id());
         ReligionInviteMinssion m = ReligionLogic.getReligionInviteMinssion(bean.getReligion_id());
 
         if ((r.getMem_count() >= ReligionLogic.MEM_LIMIT[r.getLevel()]) || (m == null) || (m.getState() != 1)) {
           ReligionLogic.deleteInviteInfo(bean.getId(), ses.getRoleid());
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent(bean.getInvite_name());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("邀请您加入教派:");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent(bean.getReligion_name());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("同意");
           gpibean.setAct_id(6142);
           gpibean.setP1(1);
           gpibean.setP2(bean.getReligion_id());
           gpibean.setP3(bean.getInvite_id());
           gpibean.setP4(bean.getId());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("拒绝");
           gpibean.setAct_id(6142);
           gpibean.setP1(2);
           gpibean.setP4(bean.getId());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("教派详情");
           gpibean.setAct_id(1196);
           gpibean.setP1(bean.getReligion_id());
           gpibean.setP2(8);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您暂时没有受邀记录");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (ReligionLogic.getSetting(ses.getRoleid()) == 1)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("您已设定了拒绝邀请,3天内将不会收到邀请信息");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(55);
       gpibean.setContent("取消");
       gpibean.setAct_id(6142);
       gpibean.setP1(4);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(55);
       gpibean.setContent("拒绝邀请");
       gpibean.setAct_id(6142);
       gpibean.setP1(3);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     RequestProcess.sendCancelQRTN(rps);
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestReligion
 * JD-Core Version:    0.6.2
 */