 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.CortegeCimelia;
 import com.game.xiyou.bean.NpcSort;
 import com.game.xiyou.bean.Role;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.fight.SkillEffect;
 import com.game.xiyou.logic.CortegeArmingLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.Formulary;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.SkillLogic;
 import com.game.xiyou.logic.TitleLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_List_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_TAB;
 import com.game.xiyou.mtk.bean.ReqListBean;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.Special_Other_User_Info;
 import java.io.PrintStream;
 import java.util.ArrayList;
 import java.util.HashMap;
 import java.util.Map;
 
 public class RequestRanking_list
 {
   public static int send_xiyou_rate(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
 
     int pAGE_COUNT = 50;
 
     gpPack.setPage_id(1192);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("排行榜");
 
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
     if ((type < 1) || (type > 6)) {
       type = 1;
     }
     if ((!SanGuoUtil.can_fightpower) && (type == 6)) {
       type = 1;
     }
     if (type != 0) {
       gpPack.setPage_tab(type);
     }
 
     gpPack.list = RequestTab.player_rate(req, rps, ses);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_religion_top_rate(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
 
     gpPack.setPage_id(1193);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("排行榜");
 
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
     if ((type < 1) || (type > 3)) {
       type = 1;
     }
     if (type != 0) {
       gpPack.setPage_tab(type);
     }
 
     gpPack.list = RequestTab.religion_top_rate(req, rps, ses);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_other_rate(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_TAB tab = new GLN_TAB();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
     ArrayList tablist = new ArrayList();
 
     int type = req.getP1();
 
     gpPack.setPage_id(1194);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("排行榜");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     ArrayList list = null;
 
     tab = new GLN_TAB();
     tab.setPage_type(2);
     tab.setPage_style(3);
 
     CortegeBean mybean = TitleLogic.getUserCortegeRatePos(ses.getRoleid());
     if (mybean == null) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       gpibean2.setContent("您还没有仙宠哦!赶快捕获一个吧!");
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
       tab.list.add(gpibean);
     }
     else {
       list = TitleLogic.getUserCortegeRate(1);
       int count = 0;
       for (int j = 0; j < list.size(); j++) {
         CortegeBean bean2 = (CortegeBean)list.get(j);
         if (bean2.getLvl() > mybean.getLvl()) {
           count++;
         }
         if (bean2.getRoleid() == ses.getRoleid()) {
           mybean.setName(bean2.getName());
         }
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       gpibean2.setContent("您主力仙宠" + mybean.getLvl() + "级" + mybean.getName() + "排名第" + (count + 1));
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
       tab.list.add(gpibean);
     }
 
     list = TitleLogic.getUserCortegeRate(1);
 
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
       gpibean2.setType(10);
       gpibean2.setContent("更多");
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
 
       act = new GLN_List_Page_Item_Bean();
       act.setName("更多");
       act.setAct_id(1194);
       act.setP1(type);
       act.setP5(pageid + 1);
       gpibean.button.add(act);
 
       tab.list.add(gpibean);
     }
 
     int pAGE_COUNT = 50;
     int start = pAGE_COUNT * pageid;
 
     for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
     {
       CortegeBean bean = (CortegeBean)list.get(i);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
 
       if (bean.getRoletype() > 10) {
         gpibean2.setType(15);
         gpibean2.setContent(i + 1 + ".(转)" + bean.getLvl() + "级" + bean.getName());
       } else {
         gpibean2.setType(10);
         gpibean2.setContent(i + 1 + "." + bean.getLvl() + "级" + bean.getName());
       }
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
 
       act = new GLN_List_Page_Item_Bean();
       act.setName("详细");
       act.setAct_id(2043);
       act.setP1(bean.getId());
       act.setP5(req.getAct_id());
       gpibean.button.add(act);
 
       act = new GLN_List_Page_Item_Bean();
       act.setName("主公");
       act.setAct_id(780);
       act.setP1(bean.getRoleid());
       act.setP2(req.getAct_id());
       gpibean.button.add(act);
 
       tab.list.add(gpibean);
     }
 
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       gpibean2.setContent("更多");
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
 
       act = new GLN_List_Page_Item_Bean();
       act.setName("更多");
       act.setAct_id(780);
       act.setP1(type);
       act.setP5(pageid + 1);
 
       tab.list.add(gpibean);
     }
     tablist.add(tab);
     gpPack.list = tablist;
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_other_rate_k(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
 
     gpPack.setPage_id(1195);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("排行榜");
 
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
     if ((type < 1) || 
       (type != 0)) {
       gpPack.setPage_tab(type);
     }
 
     gpPack.list = RequestTab.other_rate_k(req, rps, ses);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_rate_cortegeinfo(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     Special_Other_User_Info pack = new Special_Other_User_Info();
     int cid = req.getP1();
     int type = req.getP2();
     int lastpage = req.getP5();
     boolean flag = true;
 
     CortegeBean cortege = null;
     if (type == 1)
       cortege = CortegeLogic.getCortege(cid);
     else {
       cortege = CortegeLogic.getCortege(cid);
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
       pack.setRtn_act(lastpage);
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
 
       content = new ReqListBean();
       content.setType(12);
       content.setContent("初值与分点情况");
       conlist.add(content);
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("气血:" + cortege.getHp_ini());
       conlist.add(content);
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("法力:" + cortege.getMp_ini());
       conlist.add(content);
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("攻击:" + cortege.getAp_ini());
       conlist.add(content);
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("速度:" + cortege.getSp_ini());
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
       RequestProcess.sendMsgBox(rps, "没有该副将");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(780), pack);
     }
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestRanking_list
 * JD-Core Version:    0.6.2
 */