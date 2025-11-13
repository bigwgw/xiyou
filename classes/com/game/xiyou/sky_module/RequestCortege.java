 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.CortegeCimelia;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.NPCBean;
 import com.game.xiyou.bean.NpcSort;
 import com.game.xiyou.bean.Role;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.db.CortegeDAO;
 import com.game.xiyou.fight.SkillEffect;
 import com.game.xiyou.logic.CortegeArmingLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.Formulary;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.SkillLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_List_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.ReqListBean;
 import com.game.xiyou.pay.PayDAO;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.game.xiyou.sky_module.pack.ResourceIsHave_Pack;
 import com.game.xiyou.sky_module.pack.Special_Other_User_Info;
 import com.mag8.cache.engine.FluctuantCache;
 import com.sjgo5.forum.bean.UserBean;
 import java.io.PrintStream;
 import java.util.ArrayList;
 import java.util.HashMap;
 import java.util.Map;
 import java.util.Random;
 
 public class RequestCortege
 {
   private static Random rnd = new Random();
 
   public static int send_cortege_cortegeinfo(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     Special_Other_User_Info pack = new Special_Other_User_Info();
     int cid = req.getP1();
 
     int userid = req.getP2();
 
     int type = req.getP3();
 
     boolean flag = true;
 
     CortegeBean cortege = null;
     if (type == 1)
       cortege = CortegeLogic.getMyCortege(userid, cid);
     else {
       cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
     }
     if (cortege != null)
     {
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
       pack.setStyle(6);
       pack.setWood(cortege.getWood());
 
       pack.setP1(cortege.getRoleid());
       pack.setRtn_act(780);
 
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
 
       ArrayList cortegeSkillList = SkillLogic.getCortegeAllSkill(cortege.getId());
       if ((cortegeSkillList != null) && (cortegeSkillList.size() > 0)) {
         int i = 0;
         for (UserSkill bean : cortegeSkillList) {
           content = new ReqListBean();
           content.setType(0);
           if (bean.getEffecttype() == SkillEffect.EFFECTTYPE_HUAJING)
             content.setContent("技能" + ++i + ":(化境" + bean.getGrade() + ")" + bean.getName());
           else {
             content.setContent("技能" + ++i + ":(" + bean.getGrade() + "级)" + bean.getName());
           }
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
 
   public static int send_cortege_effectinfo(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int userid = req.getP1();
     int cid = req.getP2();
     int backtype = req.getP3();
     int backstr = req.getP4();
     int backstr2 = req.getP5();
     boolean flag = true;
 
     gpPack.setPage_id(1065);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("抗性");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (backtype == 5) {
       gpPack.setRtn_act_id(1312);
       gpPack.setRtn_p1(userid);
       gpPack.setRtn_p2(cid);
       gpPack.setRtn_p3(backstr);
     } else if (backtype == 4) {
       gpPack.setRtn_act_id(1060);
       gpPack.setRtn_p1(userid);
       gpPack.setRtn_p2(backstr);
       gpPack.setRtn_p3(cid);
       gpPack.setRtn_p4(backstr2);
     } else if (backtype == 3) {
       gpPack.setRtn_act_id(1043);
       gpPack.setRtn_p1(cid);
       gpPack.setRtn_p2(userid);
       gpPack.setRtn_p3(backstr);
     } else if (backtype == 2) {
       gpPack.setRtn_act_id(1107);
       gpPack.setRtn_p1(cid);
       gpPack.setRtn_p2(backstr);
     } else if (backtype != 1)
     {
       gpPack.setRtn_act_id(1043);
 
       gpPack.setRtn_p1(cid);
       gpPack.setRtn_p2(userid);
       gpPack.setRtn_p3(backstr);
     }
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("1.抗物理：可抵抗直接物理攻击,此抗性提高可降低玩家所受到的伤害.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("2.抗玄击：可抵抗如来神掌和佛光普照的效果,此抗性提高可降低玩家所受到的伤害.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("3.抗定身：可抵抗定身咒技能效果,此抗性提高可降低玩家中计几率.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("4.抗乱魂：可抵抗乱魂咒技能效果,此抗性提高可降低玩家中计几率.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("5.抗封印：可抵抗封印咒技能效果,此抗性提高可降低玩家中计几率.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("6.抗飞砂：可抵抗飞砂走石技能效果,此抗性提高可降低玩家受到技能打击时的伤害.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("7.抗真火：可抵抗三昧真火技能效果,此抗性提高可降低玩家受到技能打击时的伤害.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("8.抗雷霆：可抵抗雷霆万钧技能效果,此抗性提高可降低玩家受到技能打击时的伤害.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("9.抗万毒：可抵抗万毒攻心技能效果,此抗性提高可降低玩家受到技能打击时的伤害.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("10.抗舍生：可抵抗舍生取义技能效果,此抗性提高可降低玩家受到技能打击时的伤害.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_cortege_othercortegebook(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int cid = req.getP1();
     int loc_id = req.getP2();
     int userid = req.getP3();
     int backtype = req.getP4();
     int backstr = req.getP5();
 
     boolean flag = true;
 
     gpPack.setPage_id(1321);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (backtype == 1) {
       gpPack.setRtn_act_id(1043);
 
       gpPack.setRtn_p1(cid);
       gpPack.setRtn_p2(userid);
       gpPack.setRtn_p3(backstr);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
     }
     if (backtype == 2) {
       gpPack.setRtn_act_id(1310);
 
       gpPack.setRtn_p1(cid);
       gpPack.setRtn_p2(userid);
       gpPack.setRtn_p3(backstr);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
     }
 
     int goodsid = 0;
     ArrayList list = CortegeLogic.getCortegeBooks(cid, loc_id);
     CortegeCimelia bean = (CortegeCimelia)list.get(0);
     int book_id = bean.getBook_id();
     int current_chapter = bean.getCurrent_chapter();
     int limit_chapter = bean.getLimit_chapter();
     int current_value = bean.getCurrent_value();
     int limit_value = bean.getLimit_value();
 
     Map map = CortegeLogic.reverseCortegeBookUtil(book_id, limit_chapter);
     String bookname = (String)map.get("bookname");
     String chaptername = (String)map.get("chaptername");
     String effect = (String)map.get("effect");
     String description = (String)map.get("description");
     goodsid = ((Integer)map.get("goodsid")).intValue();
     Goods_Bean mgb = Goods_Logic.getGoodsInfo(goodsid);
 
     if (mgb != null) {
       gpPack.setTitle("宝物:" + bookname);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("章节:" + current_chapter + "章");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("抗性:增加" + effect + current_chapter * 3);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("介绍:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("  " + description);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_shanhaijing(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     GLN_List_Page_Item_Bean bean = new GLN_List_Page_Item_Bean();
 
     int type = req.getP1();
 
     gpPack.setPage_id(6200);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("山海经");
 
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
     if (type == 0) {
       type = 1;
     }
 
     if (type != 0) {
       gpPack.setPage_tab(type);
     }
 
     gpPack.list = RequestTab.shanhaijing(req, rps, ses);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_resource_is_have(SanguoRequest req, SanguoResponse rps, Session ses) {
     ResourceIsHave_Pack pack = new ResourceIsHave_Pack();
     pack.setName("2200224.xya");
     pack.setAct_id(702);
 
     rps.bufHT.put(Integer.valueOf(706), pack);
     return 1;
   }
 
   public static int send_shanhaijing_npc_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     GLN_List_Page_Item_Bean bean = new GLN_List_Page_Item_Bean();
 
     int type = req.getP1();
     int re_pageid = req.getP5();
     int sort = req.getP4();
     int back = 0;
     if (sort == 4)
       back = 2;
     else if (sort == 3) {
       back = 3;
     }
 
     gpPack.setPage_id(6201);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("山海经");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
     gpPack.setPage_tab(1);
     gpPack.setPage_action(1);
 
     gpPack.setRtn_act_id(6200);
 
     gpPack.setRtn_p1(back);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(re_pageid);
     if (type == 0) {
       type = 1;
     }
 
     if (type != 0) {
       gpPack.setPage_tab(type);
     }
 
     gpPack.list = RequestTab.shj_cortege_info(req, rps, ses);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     send_resource_is_have(req, rps, ses);
 
     return 1;
   }
 
   public static void send_shj_get_prize(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int type = req.getP1();
     int state = req.getP5();
     int count = 0;
     int count2 = 0;
     int sort = 0;
     if (type == 1)
       sort = 5;
     else if (type == 2)
       sort = 4;
     else if (type == 3) {
       sort = 3;
     }
     if (sort == 0) {
       return;
     }
     if ((state < 0) || (state > 2)) {
       return;
     }
     if (state == 2) {
       RequestProcess.sendMsgBox(rps, "您已经取消领取奖励");
       return;
     }
     ArrayList lists = CortegeLogic.getshanhaijing(ses.getRoleid(), sort);
     for (int i = 0; i < lists.size(); i++)
     {
       CortegeBean bean = (CortegeBean)lists.get(i);
       if (bean.getUntake() == 0)
         count++;
       else {
         count2++;
       }
 
     }
 
     String str = "";
     ArrayList list = null;
     ArrayList roleshj = null;
     ArrayList shjlist = null;
     ArrayList newlist = new ArrayList();
     int pid = CortegeLogic.getPrizeType(ses.getRoleid(), type);
     if (type == 1) {
       if ((count >= 10) && (pid == 0)) {
         str = "恭喜您得到收妖银葫1个";
         Goods_Logic.userAddGoods(ses.getRoleid(), 153, 1, 4);
         CortegeDAO.insertSHJprize(ses.getRoleid(), type);
         FluctuantCache.getInstance().terminateCacheObject("getRoleSHJnpcidForSort|" + ses.getRoleid() + "|" + 5);
       } else if ((count >= 15) && (pid == 1)) {
         str = "恭喜您得到收妖银葫1个";
         Goods_Logic.userAddGoods(ses.getRoleid(), 153, 1, 4);
         CortegeDAO.insertSHJprize(ses.getRoleid(), type);
         FluctuantCache.getInstance().terminateCacheObject("getRoleSHJnpcidForSort|" + ses.getRoleid() + "|" + 5);
       } else if ((count >= 20) && (pid == 2)) {
         if (User.getLvl(ses.getSid()) >= 25) {
           list = NPCLogic.getNpcinfo(4);
           int id = rnd.nextInt(list.size());
           NPCBean bean = (NPCBean)list.get(id);
           str = "恭喜您得到散仙" + bean.getName();
           CortegeLogic.insertCortege(ses.getRoleid(), bean.getNpcid(), 4);
           CortegeDAO.insertSHJprize(ses.getRoleid(), type);
           FluctuantCache.getInstance().terminateCacheObject("getRoleSHJnpcidForSort|" + ses.getRoleid() + "|" + 5);
         } else {
           str = "您还未到25级，无法领取，请您加油升级~";
         }
       } else if ((count >= 25) && (pid == 3)) {
         str = "恭喜您得到收妖银葫1个";
         Goods_Logic.userAddGoods(ses.getRoleid(), 153, 1, 4);
         CortegeDAO.insertSHJprize(ses.getRoleid(), type);
         FluctuantCache.getInstance().terminateCacheObject("getRoleSHJnpcidForSort|" + ses.getRoleid() + "|" + 5);
       } else if ((count >= 30) && (pid == 4)) {
         if (User.getLvl(ses.getSid()) >= 30) {
           list = NPCLogic.getNpcinfo(4);
           int id = rnd.nextInt(list.size());
           NPCBean bean = (NPCBean)list.get(id);
           str = "恭喜您得到散仙" + bean.getName();
           CortegeLogic.insertCortege(ses.getRoleid(), bean.getNpcid(), 4);
           CortegeDAO.insertSHJprize(ses.getRoleid(), type);
           FluctuantCache.getInstance().terminateCacheObject("getRoleSHJnpcidForSort|" + ses.getRoleid() + "|" + 5);
         } else {
           str = "您还未到30级，无法领取，请您加油升级~";
         }
       } else if ((count >= 35) && (pid == 5)) {
         str = "恭喜您得到收妖银葫1个";
         Goods_Logic.userAddGoods(ses.getRoleid(), 153, 1, 4);
         CortegeDAO.insertSHJprize(ses.getRoleid(), type);
         FluctuantCache.getInstance().terminateCacheObject("getRoleSHJnpcidForSort|" + ses.getRoleid() + "|" + 5);
       } else if ((count >= 40) && (pid == 6)) {
         if (User.getLvl(ses.getSid()) >= 35) {
           list = NPCLogic.getNpcinfo(4);
           int id = rnd.nextInt(list.size());
           NPCBean bean = (NPCBean)list.get(id);
           str = "恭喜您得到散仙" + bean.getName();
           CortegeLogic.insertCortege(ses.getRoleid(), bean.getNpcid(), 4);
           CortegeDAO.insertSHJprize(ses.getRoleid(), type);
           FluctuantCache.getInstance().terminateCacheObject("getRoleSHJnpcidForSort|" + ses.getRoleid() + "|" + 5);
         } else {
           str = "您还未到35级，无法领取，请您加油升级~";
         }
       } else if ((count >= 50) && (pid == 7)) {
         str = "恭喜您得到收妖银葫1个";
         Goods_Logic.userAddGoods(ses.getRoleid(), 153, 1, 4);
         CortegeDAO.insertSHJprize(ses.getRoleid(), type);
         FluctuantCache.getInstance().terminateCacheObject("getRoleSHJnpcidForSort|" + ses.getRoleid() + "|" + 5);
       } else if ((count >= 60) && (pid == 8)) {
         if (User.getLvl(ses.getSid()) >= 40) {
           list = NPCLogic.getNpcinfo(4);
           int id = rnd.nextInt(list.size());
           NPCBean bean = (NPCBean)list.get(id);
           str = "恭喜您得到散仙" + bean.getName();
           CortegeLogic.insertCortege(ses.getRoleid(), bean.getNpcid(), 4);
           CortegeDAO.insertSHJprize(ses.getRoleid(), type);
           FluctuantCache.getInstance().terminateCacheObject("getRoleSHJnpcidForSort|" + ses.getRoleid() + "|" + 5);
         } else {
           str = "您还未到40级，无法领取，请您加油升级~";
         }
       } else if ((count >= 70) && (pid == 9)) {
         str = "恭喜您得到收仙金葫1个";
         Goods_Logic.userAddGoods(ses.getRoleid(), 69, 1, 4);
         CortegeDAO.insertSHJprize(ses.getRoleid(), type);
         FluctuantCache.getInstance().terminateCacheObject("getRoleSHJnpcidForSort|" + ses.getRoleid() + "|" + 5);
       } else if ((count >= 80) && (pid == 10)) {
         if (User.getLvl(ses.getSid()) >= 45) {
           list = NPCLogic.getNpcinfo(4);
           int id = rnd.nextInt(list.size());
           NPCBean bean = (NPCBean)list.get(id);
           str = "恭喜您得到散仙" + bean.getName();
           CortegeLogic.insertCortege(ses.getRoleid(), bean.getNpcid(), 4);
           CortegeDAO.insertSHJprize(ses.getRoleid(), type);
           FluctuantCache.getInstance().terminateCacheObject("getRoleSHJnpcidForSort|" + ses.getRoleid() + "|" + 5);
         } else {
           str = "您还未到45级，无法领取，请您加油升级~";
         }
       } else if ((count >= 90) && (pid == 11)) {
         str = "恭喜您得到收仙金葫1个";
         Goods_Logic.userAddGoods(ses.getRoleid(), 69, 1, 4);
         CortegeDAO.insertSHJprize(ses.getRoleid(), type);
         FluctuantCache.getInstance().terminateCacheObject("getRoleSHJnpcidForSort|" + ses.getRoleid() + "|" + 5);
       } else if ((count >= 100) && (pid == 12)) {
         if (User.getLvl(ses.getSid()) >= 50) {
           list = NPCLogic.getNpcinfo(4);
           int id = rnd.nextInt(list.size());
           NPCBean bean = (NPCBean)list.get(id);
           str = "恭喜您得到散仙" + bean.getName();
           CortegeLogic.insertCortege(ses.getRoleid(), bean.getNpcid(), 4);
           CortegeDAO.insertSHJprize(ses.getRoleid(), type);
           FluctuantCache.getInstance().terminateCacheObject("getRoleSHJnpcidForSort|" + ses.getRoleid() + "|" + 5);
         } else {
           str = "您还未到50级，无法领取，请您加油升级~";
         }
       } else {
         str = "您还没有可领取的奖励";
       }
     } else if (type == 2) {
       boolean israndom = false;
       if (pid == 0) {
         israndom = true;
       }
       else if (pid % 2 == 0) {
         israndom = true;
       }
 
       if ((count == count2) && (state == 0) && (israndom)) {
         RequestProcess.sendMsgBox_Sel_Type3(rps, "您已经将散仙图鉴收录完整，不存在未得到的散仙，领取奖励可在当前已经收录的散仙中随机抽取一个", 
           "确定", 6204, type, 0, 0, 0, 1, "取消", 6204, type, 0, 0, 0, 2);
         return;
       }
       if ((count >= 5) && (pid == 0)) {
         roleshj = NPCLogic.getRoleSHJnpcidForSort(4, ses.getRoleid());
         shjlist = NPCLogic.getSHJnpcid(4);
         newlist = new ArrayList();
         if (shjlist != null) {
           for (int i = 0; i < shjlist.size(); i++) {
             boolean flag = true;
             NPCBean getid = (NPCBean)shjlist.get(i);
             if (roleshj != null) {
               for (int k = 0; k < roleshj.size(); k++) {
                 if (getid.getBase_npc_id() == ((Integer)roleshj.get(k)).intValue()) {
                   flag = false;
                   break;
                 }
               }
             }
             if (flag) {
               newlist.add(getid);
             }
           }
         }
         else {
           newlist = new ArrayList(shjlist);
         }
         if (newlist.size() == 0) {
           newlist = new ArrayList(shjlist);
         }
         int id = rnd.nextInt(newlist.size());
         NPCBean bean = NPCLogic.getNpcInfo(((NPCBean)newlist.get(id)).getNpcid());
         if (bean != null)
         {
           str = "恭喜您得到散仙" + bean.getName();
           CortegeLogic.insertCortege(ses.getRoleid(), bean.getNpcid(), 4);
           CortegeDAO.insertSHJprize(ses.getRoleid(), type);
           FluctuantCache.getInstance().terminateCacheObject("getRoleSHJnpcidForSort|" + ses.getRoleid() + "|" + 4);
         }
         else
         {
           str = "系统错误，请返回重新领取";
         }
       } else if ((count >= 10) && (pid == 1)) {
         shjlist = NPCLogic.getSHJnpcid(3);
         int id = rnd.nextInt(shjlist.size());
         NPCBean bean = NPCLogic.getNpcInfo(((NPCBean)shjlist.get(id)).getNpcid());
         if (bean != null) {
           if (User.getLvl(ses.getSid()) >= 60) {
             str = "恭喜您得到随机金仙1个";
             CortegeLogic.insertCortege(ses.getRoleid(), bean.getNpcid(), 4);
             CortegeDAO.insertSHJprize(ses.getRoleid(), type);
             FluctuantCache.getInstance().terminateCacheObject("getRoleSHJnpcidForSort|" + ses.getRoleid() + "|" + 4);
           } else {
             str = "您还未到60级，无法领取，请您加油升级~";
           }
         }
         else str = "系统错误，请返回重新领取";
       }
       else if ((count >= 15) && (pid == 2)) {
         roleshj = NPCLogic.getRoleSHJnpcidForSort(4, ses.getRoleid());
         shjlist = NPCLogic.getSHJnpcid(4);
         if (shjlist != null) {
           for (int i = 0; i < shjlist.size(); i++) {
             boolean flag = true;
             NPCBean getid = (NPCBean)shjlist.get(i);
             if (roleshj != null) {
               for (int k = 0; k < roleshj.size(); k++) {
                 if (getid.getBase_npc_id() == ((Integer)roleshj.get(k)).intValue()) {
                   flag = false;
                   break;
                 }
               }
             }
             if (flag) {
               newlist.add(getid);
             }
           }
         }
         else {
           newlist = new ArrayList(shjlist);
         }
         if (newlist.size() == 0) {
           newlist = new ArrayList(shjlist);
         }
         int id = rnd.nextInt(newlist.size());
         NPCBean bean = NPCLogic.getNpcInfo(((NPCBean)newlist.get(id)).getNpcid());
         if (bean != null) {
           str = "恭喜您得到散仙" + bean.getName();
           CortegeLogic.insertCortege(ses.getRoleid(), bean.getNpcid(), 4);
           CortegeDAO.insertSHJprize(ses.getRoleid(), type);
           FluctuantCache.getInstance().terminateCacheObject("getRoleSHJnpcidForSort|" + ses.getRoleid() + "|" + 4);
         } else {
           str = "系统错误，请返回重新领取";
         }
       } else if ((count >= 20) && (pid == 3)) {
         shjlist = NPCLogic.getSHJnpcid(3);
         int id = rnd.nextInt(shjlist.size());
         NPCBean bean = NPCLogic.getNpcInfo(((NPCBean)shjlist.get(id)).getNpcid());
         if (bean != null) {
           if (User.getLvl(ses.getSid()) >= 70) {
             str = "恭喜您得到随机金仙1个";
             CortegeLogic.insertCortege(ses.getRoleid(), bean.getNpcid(), 4);
             CortegeDAO.insertSHJprize(ses.getRoleid(), type);
             FluctuantCache.getInstance().terminateCacheObject("getRoleSHJnpcidForSort|" + ses.getRoleid() + "|" + 4);
           } else {
             str = "您还未到70级，无法领取，请您加油升级~";
           }
         }
         else str = "系统错误，请返回重新领取"; 
       }
       else
       {
         str = "您还没有可领取的奖励";
       }
     } else {
       boolean israndom = false;
       if (pid == 0) {
         israndom = true;
       }
       else if (pid % 2 == 0) {
         israndom = true;
       }
 
       if ((count == count2) && (state == 0) && (israndom)) {
         RequestProcess.sendMsgBox_Sel_Type3(rps, "您已经将金仙图鉴收录完整，不存在未得到的金仙，领取奖励可在当前已经收录的金仙中随机抽取一个", 
           "确定", 6204, type, 0, 0, 0, 1, "取消", 6204, type, 0, 0, 0, 2);
         return;
       }
       if ((count >= 3) && (pid == 0)) {
         roleshj = NPCLogic.getRoleSHJnpcidForSort(3, ses.getRoleid());
         shjlist = NPCLogic.getSHJnpcid(3);
         if (shjlist != null) {
           for (int i = 0; i < shjlist.size(); i++) {
             boolean flag = true;
             NPCBean getid = (NPCBean)shjlist.get(i);
             if (roleshj != null) {
               for (int k = 0; k < roleshj.size(); k++) {
                 if (getid.getBase_npc_id() == ((Integer)roleshj.get(k)).intValue()) {
                   flag = false;
                   break;
                 }
               }
             }
             if (flag)
               newlist.add(getid);
           }
         }
         else {
           newlist = new ArrayList(shjlist);
         }
         if (newlist.size() == 0) {
           newlist = new ArrayList(shjlist);
         }
         int id = rnd.nextInt(newlist.size());
         NPCBean bean = NPCLogic.getNpcInfo(((NPCBean)newlist.get(id)).getNpcid());
         if (bean != null) {
           if ((User.getLvl(ses.getSid()) >= 80) || (User.getTransformTimes(User.getRoleType(ses.getSid())) > 0)) {
             str = "恭喜您得到金仙" + bean.getName();
             CortegeLogic.insertCortege(ses.getRoleid(), bean.getNpcid(), 4);
             CortegeDAO.insertSHJprize(ses.getRoleid(), type);
             FluctuantCache.getInstance().terminateCacheObject("getRoleSHJnpcidForSort|" + ses.getRoleid() + "|" + 3);
           } else {
             str = "您还未到80级，无法领取，请您加油升级~";
           }
         }
         else str = "系统错误，请返回重新领取";
       }
       else if ((count >= 6) && (pid == 1)) {
         roleshj = NPCLogic.getRoleSHJnpcidForSort(3, ses.getRoleid());
         shjlist = NPCLogic.getSHJnpcid(3);
         if (shjlist != null) {
           for (int i = 0; i < shjlist.size(); i++) {
             boolean flag = true;
             NPCBean getid = (NPCBean)shjlist.get(i);
             if (roleshj != null) {
               for (int k = 0; k < roleshj.size(); k++) {
                 if (getid.getBase_npc_id() == ((Integer)roleshj.get(k)).intValue()) {
                   flag = false;
                   break;
                 }
               }
             }
             if (flag)
               newlist.add(getid);
           }
         }
         else {
           newlist = new ArrayList(shjlist);
         }
         if (newlist.size() == 0) {
           newlist = new ArrayList(shjlist);
         }
         int id = rnd.nextInt(newlist.size());
         NPCBean bean = NPCLogic.getNpcInfo(((NPCBean)newlist.get(id)).getNpcid());
         if (bean != null) {
           if ((User.getLvl(ses.getSid()) >= 80) || (User.getTransformTimes(User.getRoleType(ses.getSid())) > 0)) {
             str = "恭喜您得到金仙" + bean.getName();
             CortegeLogic.insertCortege(ses.getRoleid(), bean.getNpcid(), 4);
             CortegeDAO.insertSHJprize(ses.getRoleid(), type);
             FluctuantCache.getInstance().terminateCacheObject("getRoleSHJnpcidForSort|" + ses.getRoleid() + "|" + 3);
           } else {
             str = "您还未到80级，无法领取，请您加油升级~";
           }
         }
         else str = "系统错误，请返回重新领取";
       }
       else if ((count >= 9) && (pid == 2)) {
         roleshj = NPCLogic.getRoleSHJnpcidForSort(3, ses.getRoleid());
         shjlist = NPCLogic.getSHJnpcid(3);
         if (shjlist != null) {
           for (int i = 0; i < shjlist.size(); i++) {
             boolean flag = true;
             NPCBean getid = (NPCBean)shjlist.get(i);
             if (roleshj != null) {
               for (int k = 0; k < roleshj.size(); k++) {
                 if (getid.getBase_npc_id() == ((Integer)roleshj.get(k)).intValue()) {
                   flag = false;
                   break;
                 }
               }
             }
             if (flag)
               newlist.add(getid);
           }
         }
         else {
           newlist = new ArrayList(shjlist);
         }
         if (newlist.size() == 0) {
           newlist = new ArrayList(shjlist);
         }
         int id = rnd.nextInt(newlist.size());
         NPCBean bean = NPCLogic.getNpcInfo(((NPCBean)newlist.get(id)).getNpcid());
         if (bean != null) {
           if ((User.getLvl(ses.getSid()) >= 80) || (User.getTransformTimes(User.getRoleType(ses.getSid())) > 0)) {
             str = "恭喜您得到金仙" + bean.getName();
             CortegeLogic.insertCortege(ses.getRoleid(), bean.getNpcid(), 4);
             CortegeDAO.insertSHJprize(ses.getRoleid(), type);
             FluctuantCache.getInstance().terminateCacheObject("getRoleSHJnpcidForSort|" + ses.getRoleid() + "|" + 3);
           } else {
             str = "您还未到80级，无法领取，请您加油升级~";
           }
         }
         else str = "系统错误，请返回重新领取";
       }
       else if ((count >= 12) && (pid == 3)) {
         roleshj = NPCLogic.getRoleSHJnpcidForSort(3, ses.getRoleid());
         shjlist = NPCLogic.getSHJnpcid(3);
         if (shjlist != null) {
           for (int i = 0; i < shjlist.size(); i++) {
             boolean flag = true;
             NPCBean getid = (NPCBean)shjlist.get(i);
             if (roleshj != null) {
               for (int k = 0; k < roleshj.size(); k++) {
                 if (getid.getBase_npc_id() == ((Integer)roleshj.get(k)).intValue()) {
                   flag = false;
                   break;
                 }
               }
             }
             if (flag)
               newlist.add(getid);
           }
         }
         else {
           newlist = new ArrayList(shjlist);
         }
         if (newlist.size() == 0) {
           newlist = new ArrayList(shjlist);
         }
         int id = rnd.nextInt(newlist.size());
         NPCBean bean = NPCLogic.getNpcInfo(((NPCBean)newlist.get(id)).getNpcid());
         if (bean != null) {
           if ((User.getLvl(ses.getSid()) >= 80) || (User.getTransformTimes(User.getRoleType(ses.getSid())) > 0)) {
             str = "恭喜您得到金仙" + bean.getName();
             CortegeLogic.insertCortege(ses.getRoleid(), bean.getNpcid(), 4);
             CortegeDAO.insertSHJprize(ses.getRoleid(), type);
             FluctuantCache.getInstance().terminateCacheObject("getRoleSHJnpcidForSort|" + ses.getRoleid() + "|" + 3);
           } else {
             str = "您还未到80级，无法领取，请您加油升级~";
           }
         }
         else str = "系统错误，请返回重新领取";
       }
       else if ((count >= 15) && (pid == 4))
       {
         roleshj = NPCLogic.getRoleSHJnpcidForSort(3, ses.getRoleid());
         shjlist = NPCLogic.getSHJnpcid(3);
         if (shjlist != null) {
           for (int i = 0; i < shjlist.size(); i++) {
             boolean flag = true;
             NPCBean getid = (NPCBean)shjlist.get(i);
             if (roleshj != null) {
               for (int k = 0; k < roleshj.size(); k++) {
                 if (getid.getBase_npc_id() == ((Integer)roleshj.get(k)).intValue()) {
                   flag = false;
                   break;
                 }
               }
             }
             if (flag)
               newlist.add(getid);
           }
         }
         else {
           newlist = new ArrayList(shjlist);
         }
         if (newlist.size() == 0) {
           newlist = new ArrayList(shjlist);
         }
         int id = rnd.nextInt(newlist.size());
         NPCBean bean = NPCLogic.getNpcInfo(((NPCBean)newlist.get(id)).getNpcid());
         if (bean != null) {
           if ((User.getLvl(ses.getSid()) >= 80) || (User.getTransformTimes(User.getRoleType(ses.getSid())) > 0)) {
             str = "恭喜您得到金仙" + bean.getName();
             CortegeLogic.insertCortege(ses.getRoleid(), bean.getNpcid(), 4);
             CortegeDAO.insertSHJprize(ses.getRoleid(), type);
             FluctuantCache.getInstance().terminateCacheObject("getRoleSHJnpcidForSort|" + ses.getRoleid() + "|" + 3);
           } else {
             str = "您还未到80级，无法领取，请您加油升级~";
           }
         }
         else str = "系统错误，请返回重新领取";
 
       }
       else if ((count >= 18) && (pid == 5))
       {
         roleshj = NPCLogic.getRoleSHJnpcidForSort(3, ses.getRoleid());
         shjlist = NPCLogic.getSHJnpcid(3);
         if (shjlist != null) {
           for (int i = 0; i < shjlist.size(); i++) {
             boolean flag = true;
             NPCBean getid = (NPCBean)shjlist.get(i);
             if (roleshj != null) {
               for (int k = 0; k < roleshj.size(); k++) {
                 if (getid.getBase_npc_id() == ((Integer)roleshj.get(k)).intValue()) {
                   flag = false;
                   break;
                 }
               }
             }
             if (flag)
               newlist.add(getid);
           }
         }
         else {
           newlist = new ArrayList(shjlist);
         }
         if (newlist.size() == 0) {
           newlist = new ArrayList(shjlist);
         }
         int id = rnd.nextInt(newlist.size());
         NPCBean bean = NPCLogic.getNpcInfo(((NPCBean)newlist.get(id)).getNpcid());
         if (bean != null) {
           if ((User.getLvl(ses.getSid()) >= 80) || (User.getTransformTimes(User.getRoleType(ses.getSid())) > 0)) {
             str = "恭喜您得到金仙" + bean.getName();
             CortegeLogic.insertCortege(ses.getRoleid(), bean.getNpcid(), 4);
             CortegeDAO.insertSHJprize(ses.getRoleid(), type);
             FluctuantCache.getInstance().terminateCacheObject("getRoleSHJnpcidForSort|" + ses.getRoleid() + "|" + 3);
           } else {
             str = "您还未到80级，无法领取，请您加油升级~";
           }
         }
         else str = "系统错误，请返回重新领取";
       }
       else
       {
         str = "您还没有可领取的奖励";
       }
     }
     if (str.length() > 0)
       RequestProcess.sendMsgBox(rps, str);
   }
 
   public static void take_cortege_to_shj(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int cid = req.getP1();
     int take = req.getP2();
     CortegeBean bean = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
     if (bean != null) {
       bean.setName(bean.getName().replaceAll("(真-)", ""));
       if (take == 0) {
         RequestProcess.sendMsgBox_Sel_Type3(rps, "您确定要收录(" + bean.getName() + ")", "确定", 6202, cid, 1, 0, 0, 0, "取消", 6203, 0, 0, 0, 0, 0);
       } else if (take == 1) {
         int id = CortegeLogic.addSHJroleCortege(ses.getRoleid(), bean.getNpc_base_id(), bean.getSort());
         if (id == 1) {
           RequestProcess.sendMsgBox(rps, "恭喜您收录" + bean.getName() + "成功");
           CortegeLogic.deleteCortege(ses.getRoleid(), bean.getId());
           FluctuantCache.getInstance().terminateCacheObject(
             "isAllreadyAdd|" + ses.getRoleid() + "|" + bean.getNpc_base_id());
           FluctuantCache.getInstance().terminateCacheObject(
             "getshanhaijing|" + ses.getRoleid() + "|" + bean.getSort() + "|" + 0);
           FluctuantCache.getInstance().terminateCacheObject(
             "getshanhaijing|" + ses.getRoleid() + "|" + bean.getSort() + "|" + 1);
           FluctuantCache.getInstance().terminateCacheObject(
             "getshanhaijing|" + ses.getRoleid() + "|" + bean.getSort() + "|" + 2);
           FluctuantCache.getInstance().terminateCacheObject(
             "getshanhaijing|" + ses.getRoleid() + "|" + bean.getSort() + "|" + 3);
           FluctuantCache.getInstance().terminateCacheObject(
             "getshanhaijing|" + ses.getRoleid() + "|" + bean.getSort());
           FluctuantCache.getInstance().terminateCacheObject(
             "getRoleSHJnpcidForSort|" + ses.getRoleid() + "|" + bean.getSort());
         } else if (id == -1) {
           RequestProcess.sendMsgBox(rps, "您已经收录过" + bean.getName());
         } else if (id == -2) {
           RequestProcess.sendMsgBox(rps, "收录" + bean.getName() + "出错,请稍后再试");
         } else if (id == 0) {
           RequestProcess.sendMsgBox(rps, "收录" + bean.getName() + "出错,请稍后再试");
         } else if (id == -3) {
           RequestProcess.sendMsgBox(rps, "您所选择收录的仙宠不在山海经收录内容当中");
         }
       }
       req.setP1(0);
       req.setP2(0);
       req.setP3(0);
       req.setP4(0);
       req.setP5(0);
       choose_cortege_to_shj(req, rps, ses);
     }
     else {
       RequestProcess.sendMsgBox(rps, "您没有此仙宠");
       req.setP1(0);
       req.setP2(0);
       req.setP3(0);
       req.setP4(0);
       req.setP5(0);
       choose_cortege_to_shj(req, rps, ses);
     }
   }
 
   public static void choose_cortege_to_shj(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     gpPack.setPage_id(6203);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("仙宠");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(6200);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpPack.list = RequestTab.choose_cortege_list(req, rps, ses);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_shj_prize(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(6205);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("山海经奖励列表");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(6200);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("收集奖励：");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("完成10种普通仙宠图鉴的收集奖励：收妖银葫1个");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("完成15种普通仙宠图鉴的收集奖励：收妖银葫1个");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("完成20种普通仙宠图鉴的收集奖励：随机奖励1个散仙(25级可领)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("完成25种普通仙宠图鉴的收集奖励：收妖银葫1个");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("完成30种普通仙宠图鉴的收集奖励：随机奖励1个散仙(30级可领)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("完成35种普通仙宠图鉴的收集奖励：收妖银葫1个");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("完成40种普通仙宠图鉴的收集奖励：随机奖励1个散仙(35级可领)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("完成50种普通仙宠图鉴的收集奖励：收妖银葫1个");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("完成60种普通仙宠图鉴的收集奖励：随机奖励1个散仙(40级可领)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("完成70种普通仙宠图鉴的收集奖励：收仙金葫1个");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("完成80种普通仙宠图鉴的收集奖励：随机奖励1个散仙(45级可领)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("完成90种普通仙宠图鉴的收集奖励：收仙金葫1个");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("完成100种普通仙宠图鉴的收集奖励：随机奖励1个散仙(50级可领)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("完成5种散仙图鉴的收集奖励：奖励图鉴所不具备的随机1个散仙");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("完成10种散仙图鉴的收集奖励：随机奖励1个金仙(60级可领)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("完成15种散仙图鉴的收集奖励：奖励图鉴所不具备的随机1个散仙");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("完成20种散仙图鉴的收集奖励：随机奖励1个金仙(70级可领)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("每完成3种金仙图鉴的收集奖励：奖励其图鉴所不具备的随机1个金仙(80级可领，上限领取6次)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static int send_cortege_CZ_PRIZE(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(6021);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(6009);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("1月1号当日充值满30000金砖的角色,可领取随机金仙一个");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("同一个冒泡账号只能领取一次");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("领取金仙");
     gpibean.setIs_NewLine(1);
     gpibean.setAct_id(6022);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int take_CZ_PRIZE(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     UserRole user = User.loadUserRole(ses.getRoleid());
     if (SanGuoUtil.is_yd())
     {
       if (user.getLvl() >= 50) {
         if ((ses != null) && (ses.getUserBean().getMerchant_user() != null)) {
           int count = PayDAO.getGoldCountDay(ses.getRoleid());
           count += PayDAO.getEXCountDay(ses.getRoleid());
           if (PayDAO.isSendCortegeBySkyid(ses.getUserBean().getMerchant_user()) != 1) {
             if ((count >= 30000) && (PayDAO.isSendCortegeBySkyid(ses.getUserBean().getMerchant_user(), ses.getRoleid()) != -1))
             {
               if (PayDAO.isSendCortegeBySkyid(ses.getUserBean().getMerchant_user(), ses.getRoleid()) != 1)
               {
                 ArrayList list = new ArrayList();
                 list = NPCLogic.getSHJnpcid(3);
                 int id = rnd.nextInt(list.size());
                 NPCBean bean = NPCLogic.getNpcInfo(((NPCBean)list.get(id)).getNpcid());
                 if (bean != null) {
                   if (CortegeLogic.insertCortege(ses.getRoleid(), bean.getNpcid(), 5) > 0) {
                     RequestProcess.sendMsgBox(rps, "恭喜您领取了新年奖励，获得随机金仙-" + bean.getName());
                     PayDAO.updateSendCortege(ses.getUserBean().getMerchant_user(), ses.getRoleid());
                   } else {
                     RequestProcess.sendMsgBox(rps, "系统忙，请稍后再点击领取");
                   }
                 }
                 else RequestProcess.sendMsgBox(rps, "系统错误，请返回重新领取"); 
               }
               else
               {
                 RequestProcess.sendMsgBox(rps, "您已经领取过奖励了,同一个冒泡账号只能领取一次奖励,请牢记");
               }
             }
             else if (count < 30000)
               RequestProcess.sendMsgBox(rps, "您今天的充值未达到30000金砖,还差" + (30000 - count) + "金砖就可以领取到一个随机金仙哦");
             else {
               RequestProcess.sendMsgBox(rps, "系统错误，请稍后再次尝试");
             }
 
           }
           else if (PayDAO.isSendCortegeBySkyid(ses.getUserBean().getMerchant_user()) == 1)
             RequestProcess.sendMsgBox(rps, "您的账号中有角色已经领取过奖励了,同一个冒泡账号只能领取一次奖励,请牢记");
           else
             RequestProcess.sendMsgBox(rps, "系统错误，请稍后再次尝试");
         }
         else
         {
           RequestProcess.sendMsgBox(rps, "系统错误，请重新登录");
         }
       }
       else RequestProcess.sendMsgBox(rps, "很可惜您的等级未达到50级，不能领取奖励");
     }
     else {
       RequestProcess.sendMsgBox(rps, "活动已经结束,请等待下一次的活动开启");
     }
 
     return 1;
   }
 
   public static void choose_cortege_to_transform(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     gpPack.setPage_id(10000);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("仙宠转职");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpPack.list = RequestTab.choose_cortege_list_to_transform(req, rps, ses);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestCortege
 * JD-Core Version:    0.6.2
 */