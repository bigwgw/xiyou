 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.bean.Contacts;
 import com.game.xiyou.bean.MateMemBean;
 import com.game.xiyou.bean.Official_Bean;
 import com.game.xiyou.bean.UserInfo;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.MateLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.SchoolLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.YamenLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class RequestFriend
 {
   public static int send_friend(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1160);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("好友");
 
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
 
     if ((type > 8) || (type < 1)) {
       type = 1;
     }
 
     if (type != 0) {
       gpPack.setPage_tab(type);
     }
     if (RequestTab.friend_tab(req, rps, ses) != null)
       gpPack.list = RequestTab.friend_tab(req, rps, ses);
     else {
       return 1;
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_recent(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1162);
 
     gpPack.setPage_type(2);
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = SanGuoLogic.getMyAllFriend(ses.getRoleid());
     ArrayList onlinelist = SanGuoLogic.getMyAllOnlinFriend(ses.getRoleid());
     ArrayList recent = SanGuoLogic.getRecentContacts(ses);
 
     gpPack.setTitle("好友(" + onlinelist.size() + "/" + list.size() + ")");
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("好友");
     gpibean.setAct_id(1160);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("最近");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("亲人");
     gpibean.setAct_id(1163);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("仇人");
     gpibean.setAct_id(1164);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     Official_Bean ob = YamenLogic.getUserOfficial(ses.getRoleid());
     if ((ob != null) && (ob.getParent() > 0))
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("官府使者.");
       gpibean.setAct_id(780);
       gpibean.setP1(ob.getParent());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("信");
       gpibean.setAct_id(1023);
       gpibean.setP1(ob.getParent());
       gpibean.setP2(req.getAct_id());
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("系统");
     gpibean.setAct_id(1023);
     gpibean.setP1(1000);
     gpibean.setP2(req.getAct_id());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("客服");
     gpibean.setAct_id(1023);
     gpibean.setP1(1001);
     gpibean.setP2(req.getAct_id());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (recent.size() > 0)
     {
       int N = 0;
       if (recent.size() % 100 > 0)
       {
         N = recent.size() / 100;
         N++;
       } else {
         N = recent.size() / 100;
       }
 
       int pageid = req.getP5();
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(66);
         gpibean.setContent("更多");
         gpibean.setAct_id(1162);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       int pAGE_COUNT = 100;
       int start = pAGE_COUNT * pageid;
       for (int i = start; (i < start + pAGE_COUNT) && (i < recent.size()); i++) {
         Contacts contact = (Contacts)recent.get(i);
         if ((contact.getId() != 1000) && (contact.getId() != 2028)) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(RoleLogic.getRoleName(contact.getId()) + ".");
           gpibean.setAct_id(780);
           gpibean.setP1(contact.getId());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent("信");
           gpibean.setAct_id(1023);
           gpibean.setP1(contact.getId());
           gpibean.setP2(req.getAct_id());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("昵称:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(30);
     gpibean.setContent("");
     gpibean.setP1(6);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(66);
     gpibean.setContent("搜索");
     gpibean.setAct_id(1165);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("ID:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
     gpibean.setContent("");
     gpibean.setP1(8);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(66);
     gpibean.setContent("搜索");
     gpibean.setAct_id(780);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_intimate(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1163);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("好友");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = SanGuoLogic.getMyAllFriend(ses.getRoleid());
     ArrayList onlinelist = SanGuoLogic.getMyAllOnlinFriend(ses.getRoleid());
 
     gpPack.setTitle("好友(" + onlinelist.size() + "/" + list.size() + ")");
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("好友");
     gpibean.setAct_id(1160);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("最近");
     gpibean.setAct_id(1162);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("亲人");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("仇人");
     gpibean.setAct_id(1164);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     boolean aaa = false;
 
     if (User.getRoleSpouse(ses.getSid()) > 0) {
       aaa = true;
       String name = RoleLogic.getRoleName(User.getRoleSpouse(ses.getSid()));
       if (User.getSex(ses.getSid()) == 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("(夫)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("(妻)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent(name + ".");
       gpibean.setAct_id(780);
       gpibean.setP1(User.getRoleSpouse(ses.getSid()));
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("信");
       gpibean.setAct_id(1023);
       gpibean.setP1(User.getRoleSpouse(ses.getSid()));
 
       gpibean.setP2(req.getAct_id());
 
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     MateMemBean bean = MateLogic.getMateMemBeanByUserID(ses.getRoleid());
     if ((bean != null) && (bean.getMate_id() > 0)) {
       aaa = true;
       ArrayList mateMelist = MateLogic.getMateMemList(bean.getMate_id());
       for (MateMemBean mateMemBean : mateMelist) {
         if (mateMemBean.getUser_id() != ses.getRoleid())
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(义)");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(mateMemBean.getUser_name() + ".");
           gpibean.setAct_id(780);
           gpibean.setP1(mateMemBean.getUser_id());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent("信");
           gpibean.setAct_id(1023);
           gpibean.setP1(mateMemBean.getUser_id());
 
           gpibean.setP2(req.getAct_id());
 
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
     }
 
     int shiFuID = SchoolLogic.getUserTeacher(ses.getRoleid());
     if (shiFuID > 0) {
       aaa = true;
       String name = RoleLogic.getRoleName(shiFuID);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("(师)");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent(name + ".");
       gpibean.setAct_id(780);
       gpibean.setP1(shiFuID);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("信");
       gpibean.setAct_id(1023);
       gpibean.setP1(shiFuID);
 
       gpibean.setP2(req.getAct_id());
 
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     ArrayList tudilist = SchoolLogic.getUserList_By_T(ses.getRoleid());
     if (tudilist.size() > 0) {
       aaa = true;
     }
     for (UserRole userRole : tudilist)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("(徒)");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent(userRole.getName() + ".");
       gpibean.setAct_id(780);
       gpibean.setP1(userRole.getId());
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("信");
       gpibean.setAct_id(1023);
       gpibean.setP1(userRole.getId());
 
       gpibean.setP2(req.getAct_id());
 
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     if (!aaa) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("无亲友");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("昵称:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(30);
     gpibean.setContent("");
     gpibean.setP1(6);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(66);
     gpibean.setContent("搜索");
     gpibean.setAct_id(1165);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("ID:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
     gpibean.setContent("");
     gpibean.setP1(8);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(66);
     gpibean.setContent("搜索");
     gpibean.setAct_id(780);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_enmity(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1164);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("好友");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = SanGuoLogic.getMyAllFriend(ses.getRoleid());
     ArrayList onlinelist = SanGuoLogic.getMyAllOnlinFriend(ses.getRoleid());
     ArrayList enmitylist = SanGuoLogic.getMyAllEnmity(ses.getRoleid());
 
     gpPack.setTitle("好友(" + onlinelist.size() + "/" + list.size() + ")");
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("好友");
     gpibean.setAct_id(1160);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("最近");
     gpibean.setAct_id(1162);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("亲人");
     gpibean.setAct_id(1163);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("仇人");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     if (enmitylist.size() > 0) {
       int N = 0;
       if (enmitylist.size() % 100 > 0)
       {
         N = enmitylist.size() / 100;
         N++;
       } else {
         N = enmitylist.size() / 100;
       }
 
       int pageid = req.getP5();
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(66);
         gpibean.setContent("更多");
         gpibean.setAct_id(1164);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       int pAGE_COUNT = 100;
       int start = pAGE_COUNT * pageid;
       int i = start;
       do { UserInfo bean = (UserInfo)enmitylist.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getName());
         gpibean.setAct_id(780);
         gpibean.setP1(bean.getId());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("(" + bean.getGrade() + ")级");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         i++; if (i >= start + pAGE_COUNT) break;  } while (i < enmitylist.size());
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("没有仇人");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("昵称:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(30);
     gpibean.setContent("");
     gpibean.setP1(6);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(66);
     gpibean.setContent("搜索");
     gpibean.setAct_id(1165);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("ID:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
     gpibean.setContent("");
     gpibean.setP1(8);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(66);
     gpibean.setContent("搜索");
     gpibean.setAct_id(780);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_search(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     String searchkey = req.getP_str1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1165);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("搜索结果");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1160);
 
     gpPack.setRtn_p1(5);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = SanGuoLogic.searchFrienByName(searchkey, 0, 30);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("搜索" + searchkey + "结果");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if ((list != null) && (list.size() > 0)) {
       int i = 0;
       int k = 0;
       do { UserInfo bean = (UserInfo)list.get(k);
         if (bean.getName().indexOf(searchkey) != -1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(++i + ".");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName());
           gpibean.setAct_id(780);
           gpibean.setP1(bean.getId());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         k++; if (k >= list.size()) break;  } while (k < 30);
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "没有你想搜索的昵称");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_deletefriend(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int friendid = req.getP1();
     int act1 = req.getP2();
     String act = "";
     if (act1 == 1) {
       act = "delete";
     }
     boolean flag = true;
 
     gpPack.setPage_id(1038);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(780);
 
     gpPack.setRtn_p1(friendid);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (act == null) {
       String str = "你确定要断交好友关系?";
       RequestProcess.sendMsgBox_Sel(rps, str, "确定", 1038, friendid, 1, 0, 0, 0);
     } else {
       SanGuoLogic.deleteFriend(ses.getRoleid(), friendid);
       SanGuoLogic.deleteFriend(friendid, ses.getRoleid());
       flag = false;
       RequestProcess.sendMsgBox(rps, "已断交好友关系");
 
       UserRole ur = User.getUserManagerCache(req.getSid()).getUserRole();
       ChatLogic.addSystemMessage(friendid, ur.getName() + "主动与您断交了好友关系");
       req.setP1(friendid);
       req.setP5(req.getAct_id());
       return 2;
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestFriend
 * JD-Core Version:    0.6.2
 */