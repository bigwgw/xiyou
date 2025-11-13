 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.TitleBean;
 import com.game.xiyou.bean.TransformTQBean;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.CortegeDAO;
 import com.game.xiyou.db.HelpDAO;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.db.SanGuoDAO;
 import com.game.xiyou.db.TransformDAO;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.HistoryBean;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.TitleLogic;
 import com.game.xiyou.logic.TransformLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.UserHeadInfo;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_List_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.game.xiyou.sky_module.pack.User_Add_Point_Pack;
 import com.mag8.cache.engine.FluctuantCache;
 import com.mag8.cache.engine.PermanentCache;
 import com.mag8.chatroom.Util;
 import com.sjgo5.forum.bean.UserBean;
 import com.skymobi.keyword.KeywordFilter;
 import java.io.PrintStream;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.Enumeration;
 import java.util.HashMap;
 
 public class RequestUserInfo
 {
   private static byte[] add_exp = new byte[1];
 
   public static int send_user_title(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int tid = req.getP1();
     int action = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1001);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("更改称号");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     UserRole ur = User.getUserManagerCache(req.getSid()).getUserRole();
     if (action == 1)
     {
       TitleLogic.emptyUserTitle(ses.getRoleid(), tid);
     }
     if (action == 2)
     {
       TitleLogic.changeUserTitle(ses.getRoleid(), tid);
     }
     if (ur.getSinew_button() == 1)
     {
       User.setCloes_Sinew_Button(ses);
     }
 
     ArrayList list = TitleLogic.getUserTitleList(ses.getRoleid());
 
     if (list.size() == 0)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您还没有获得任何称号!");
     }
     else
     {
       for (int i = 0; (i < 200) && (i < list.size()); i++)
       {
         TitleBean bean = (TitleBean)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(bean.getTitlename());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (bean.getStatus() == 2)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("不使用");
           gpibean.setIs_NewLine(2);
           gpibean.setAct_id(1001);
           gpibean.setP1(bean.getId());
           gpibean.setP2(1);
           gpPack.list.add(gpibean);
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("使用");
           gpibean.setIs_NewLine(2);
           gpibean.setAct_id(1001);
           gpibean.setP1(bean.getId());
           gpibean.setP2(2);
           gpPack.list.add(gpibean);
         }
       }
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static void save_user_name(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
     int rush = req.getP1();
     String name = req.getP_str1();
     if (SanGuoUtil.getAppname().equals("HYTC")) {
       if (name.equals(""))
       {
         if (ses.getAttribute("xiyou_ChangRoleName") != null)
         {
           name = String.valueOf(ses.getAttribute("xiyou_ChangRoleName"));
         }
         else name = null;
       }
       else
         name = name.trim();
     }
     else {
       name = name.trim();
     }
 
     int rtn = 0;
     String message = "";
     if ((rush == 0) && 
       (name != null) && (name.length() >= 0))
     {
       if (name.length() > 5) {
         message = "请重新填写昵称，不能大于5个字符!";
         rtn = -1;
       } else if (name.length() < 2) {
         message = "请重新填写昵称，不能小于2个字符!";
         rtn = -1;
       } else if ((name.indexOf("西游新手") != -1) || (name.equals("西游新手"))) {
         message = "不能使用此昵称";
         rtn = -1;
       }
       else if ((RequestProcess.filter.containKeyword(name)) || (SanGuoUtil.checkFilter(name)) || (RequestProcess.findStrSensitiveWord(name))) {
         message = "不允许使用该昵称!";
         rtn = -2;
       } else if (!SanGuoLogic.allowName(name)) {
         message = "不允许使用该昵称!";
         rtn = -2;
       } else if (name.length() <= 0) {
         message = "请重新填写昵称，最少1个字符";
         rtn = -2;
       } else if ((name.indexOf(" ") != -1) || (name.indexOf("_") != -1)) {
         message = "昵称中不得含有空格或下划线";
         rtn = -1;
       } else if ((req.getCid() > 979) && (req.getCid() < 990) && 
         (RequestProcess.wxCheckContext(req, rps, ses, name) != 0)) {
         message = "不允许使用该昵称!";
         rtn = -2;
       } else if (SanGuoLogic.existUserName(name)) {
         message = "该角色昵称已被使用,请用其它昵称!";
         rtn = -3;
       } else {
         if (User.getUserName(ses.getSid()).equals("西游新手"))
           rtn = RoleDAO.update_user_name(ses.getRoleid(), name);
         else {
           rtn = -9;
         }
         if (SanGuoUtil.getAppname().equals("HYTC")) {
           ses.removeAttribute("xiyou_ChangRoleName");
         }
         if (rtn == -9) {
           message = "更改昵称失败，请重新尝试!";
         } else {
           if ((RoleDAO.getRoleSearchName(ses.getRoleid()) != null) && (RoleDAO.getRoleSearchName(ses.getRoleid()).equals("西游新手"))) {
             RoleDAO.update_user_name_for_search(ses.getRoleid(), name);
           }
           message = "更改昵称成功!";
           String key = "SGgetUserRoleBuf|" + ses.getRoleid();
           FluctuantCache.getInstance().terminateCacheObject(key);
           RequestProcess.send_SHOW(req, rps, ses);
           if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC")))
             try {
               HelpDAO.update_ff_state2for1(ses.getUserId());
               RoleLogic.update186UserffState2for1(Integer.valueOf(ses.getUserBean().getMerchant_user()).intValue());
             }
             catch (Exception localException) {
             }
           else HelpDAO.update_ff_state0for1_for_sky(ses.getUserId());
 
         }
 
       }
 
       RequestProcess.sendMsgBox(rps, message);
     }
 
     if (rtn != 1)
     {
       gpPack.setPage_id(5400);
 
       gpPack.setPage_type(2);
 
       gpPack.setTitle("设置名称");
 
       gpPack.setImgId(0);
 
       gpPack.setPage_style(2);
 
       gpPack.setRtn_act_id(0);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请填写昵称:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(30);
       gpibean.setContent("");
       gpibean.setP1(5);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请注意，昵称不能大于5个字符！");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请在这里起昵称，让自己的昵称变的独一无二。");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("确定起名");
       gpibean.setAct_id(5400);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     else
     {
       try {
         ses.removeAttribute("savename");
       }
       catch (Exception localException1)
       {
       }
       User.setUserName(ses.getSid(), name);
       RequestProcess.sendSiteInfo(req, rps, ses);
       RequestProcess.sendUserInfo(req, rps, ses);
       RequestProcess.sendUserStateInfo(req, rps, ses);
       SiteBean site = User.getUserCurSite(ses.getSid());
 
       req.setP1(171);
       MTK_Logic.process_mission_NPC(req, rps, ses, site);
     }
   }
 
   public static int send_transfer_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     GLN_List_Page_Item_Bean bean = new GLN_List_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1002);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("选择转职职业");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int type = req.getP1();
     if ((type > 3) || (type < 1)) {
       type = 1;
     }
     gpPack.setPage_tab(type);
     gpPack.list = RequestTab.user_transfer_index(req, rps, ses);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_hyd_help(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
 
     gpPack.setPage_id(1004);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("活力值");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     if (type == 1) {
       gpPack.setRtn_act_id(1000);
     }
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("活力值说明:每个玩家默认活力值为30,玩家每天上线达到1小时的可以获得10活力值,当天登陆过,但是不足1小时,活力值不变,活力值上限为100.1天未登陆降低5活力值,每10活力值对应1%升级经验值加成,上限10%.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_Sns_Push_s1(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     if (ses.getAttribute("sns_push") != null) {
       long time = ((Long)ses.getAttribute("sns_push")).longValue();
 
       if ((time > 20000L) && (System.currentTimeMillis() - time > 10000L))
       {
         int sex = User.getSex(ses.getSid());
         boolean has_push = false;
 
         for (Enumeration e = Session.getSessions(); e.hasMoreElements(); ) {
           Session ses2 = (Session)e.nextElement();
 
           if ((User.getLvl(ses2.getSid()) > 15) && 
             (User.getSex(ses2.getSid()) != sex) && 
             (PermanentCache.getInstance().getCacheObject(
             "sns_ed" + ses2.getRoleid()) == null))
           {
             RequestProcess.sendMsgBox_Sel(rps, (sex == 0 ? "玩家'" : "女玩家") + 
               User.getUserName(ses2.getSid()) + "'在关注您的资料." + (
               sex == 0 ? "是否和他打声招呼" : "是否赠送她一朵鲜花") + 
               "(系统提供)?", sex == 0 ? "打招呼" : "赠送鲜花", 4801, 
               User.getRoleId(ses2.getSid()), 0, 0, 0, 0);
 
             ses.setAttribute("sns_push", new Long(2L));
 
             PermanentCache.getInstance().putCacheObject(
               "sns_ed" + ses2.getRoleid(), "1");
 
             ses.setAttribute("sns_push_sid", ses2.getSid());
             has_push = true;
             break;
           }
 
         }
 
         if (!has_push)
         {
           ses.setAttribute("sns_push", new Long(
             System.currentTimeMillis()));
           for (Enumeration e = Session.getSessions(); e
             .hasMoreElements(); )
           {
             Session ses2 = (Session)e.nextElement();
             PermanentCache.getInstance().terminateCacheObject(
               "sns_ed" + ses2.getRoleid());
           }
 
         }
 
       }
 
     }
 
     return 1;
   }
 
   public static int send_Sns_Push_Msgbox_1(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int role_old_id = req.getP1();
     if ((role_old_id > 0) && (ses.getAttribute("sns_push") != null)) {
       int sex = User.getSex(ses.getSid());
       String osid = (String)ses.getAttribute("sns_push_sid");
 
       SanGuoDAO.insertIntoFriendQuick(ses.getRoleid(), role_old_id);
       SanGuoLogic.increateHyd(ses.getRoleid(), role_old_id, 1);
       String str = "";
       String oname = "其他玩家";
 
       if (osid != null) {
         oname = User.getRoleName(osid);
       }
       if (sex == 1)
       {
         str = "玩家" + User.getUserName(ses.getSid()) + 
           "赠送了您一朵鲜花,为您提高了魅力值,是否对他表示感谢？";
 
         RequestProcess.sendMsgBox(rps, "恭喜您成功向'" + oname + 
           "'赠出一朵鲜花,多和其他玩家交流能更快的融入西游的世界中哦!");
       }
       else
       {
         str = "女玩家" + User.getUserName(ses.getSid()) + 
           "赠送了您酒菜,是否对她表示感谢？";
 
         RequestProcess.sendMsgBox(rps, "祝贺您成功的向'" + oname + 
           "'打了招呼,多和其他玩家交流能更快的融入西游的世界中哦!");
       }
 
       UserHeadInfo.addHeadInfo_Type3(role_old_id, str, "发起私聊", 1023, ses
         .getRoleid(), 0, 0, 0, 0, "谢谢关闭", 0, 0, 0, 
         0, 0, 0);
 
       ses.removeAttribute("sns_push_sid");
       ses.removeAttribute("sns_push");
     }
 
     return 1;
   }
 
   public static int send_Sns_Push_Msgbox_old_close(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int old_sex = User.getSex(ses.getSid());
     int new_role_id = req.getP1();
     if (old_sex == 1)
       ChatLogic.addPrivateChat_s(ses.getRoleid(), User.getUserName(ses
         .getSid()), new_role_id, "", "你好啊", Util.formatTime(
         new Date().getTime(), "HH:mm"));
     else {
       ChatLogic.addPrivateChat_s(ses.getRoleid(), User.getUserName(ses
         .getSid()), new_role_id, "", "谢谢你啊", Util.formatTime(
         new Date().getTime(), "HH:mm"));
     }
     RequestProcess.sendMsgBox(rps, "您");
     return 1;
   }
 
   public static int send_user_arming(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1006);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("战斗能力说明");
     gpPack.setPage_tab(1);
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1000);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int type = req.getP1();
     if ((type > 3) || (type < 1)) {
       type = 1;
     }
     gpPack.setPage_tab(type);
     gpPack.list = RequestTab.user_arming(req, rps, ses);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_playerhistory(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int type = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1007);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("生平");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     if (type == 1) {
       gpPack.setRtn_act_id(1000);
       gpPack.setRtn_p1(0);
     } else {
       gpPack.setRtn_act_id(780);
       gpPack.setRtn_p1(id);
     }
 
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = TitleLogic.getUserHistoryList(id);
 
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
       gpibean.setAct_id(1007);
       gpibean.setP1(id);
       gpibean.setP2(type);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     int PAGE_COUNT = 100;
     int start = PAGE_COUNT * pageid;
 
     if (list.size() == 0)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "该玩家没有生平资料!");
     }
     else
     {
       for (int i = start; (i < start + PAGE_COUNT) && (i < list.size()); i++)
       {
         HistoryBean bean = (HistoryBean)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(bean.getCreation_date().substring(5, 7) + "月" + bean.getCreation_date().substring(8, 10) + "日" + bean.getDescr());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_user_addpoint(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int is_user = req.getP1();
     int add_hp = req.getP2();
     int add_ap = req.getP3();
     int add_mp = req.getP4();
     int add_sp = req.getP5();
     int sparepoint = 0;
     CortegeBean cortege = null;
     boolean isCortege = false;
     UserRole att = User.getUserManagerCache(ses.getSid()).getUserRole();
     String sid = ses.getSid();
     if (User.isFight(ses.getSid())) {
       RequestProcess.sendMsgBox(rps, "战斗中无法分配属性");
     } else {
       if (is_user != 0) {
         cortege = CortegeLogic.getMyCortege(ses.getRoleid(), is_user);
         if (cortege != null)
           sparepoint = cortege.getAttpoint();
         else {
           return 1;
         }
         isCortege = true;
       } else {
         sparepoint = att.getAttpoint();
       }
 
       if ((add_hp < 0) || (add_ap < 0) || (add_mp < 0) || (add_sp < 0))
       {
         RequestProcess.sendMsgBox(rps, "系统忙，请稍后再试");
         return 1;
       }
 
       int all_addpoint = add_hp + add_ap + add_mp + add_sp;
       if (sparepoint > 0) {
         if (all_addpoint <= sparepoint) {
           try {
             if (!isCortege) {
               RoleLogic.insertPointLogs(ses.getRoleid(), 
                 User.getAttPoint(sid), att.getAttpoint(), all_addpoint);
               RoleLogic.addRoleAttPoint(ses.getRoleid(), all_addpoint, add_ap, add_sp, add_hp, add_mp);
               RequestProcess.sendMsgBox(rps, "恭喜您分配成功");
               int mp_p = User.getMp_p(ses.getSid());
               if (mp_p >= 320) {
                 RequestProcess.sendMsgBox(rps, "慧根加成已到最大限度，再加法力点也将不在增加慧根加成");
               }
               return send_user_point(req, rps, ses);
             }
             CortegeDAO.addCortegeAttPoint(cortege.getId(), all_addpoint, add_ap, add_sp, add_hp, add_mp);
             RequestProcess.sendMsgBox(rps, "恭喜您的仙宠的属性点分配成功");
             int mp_p = User.getMp_p(ses.getSid());
             if (mp_p >= 320) {
               RequestProcess.sendMsgBox(rps, "慧根加成已到最大限度，再加法力点也将不在增加慧根加成");
             }
             return send_user_point(req, rps, ses);
           }
           catch (Exception e) {
             RequestProcess.sendMsgBox(rps, "系统忙，请稍后再试");
           }
         }
         else
           RequestProcess.sendMsgBox(rps, "点数不足,请重新分配");
       }
       else {
         RequestProcess.sendMsgBox(rps, "您没有点数可分配");
       }
     }
 
     return 1;
   }
 
   public static int send_charm_help(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
 
     gpPack.setPage_id(1004);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("魅力值");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     if (type == 1) {
       gpPack.setRtn_act_id(1000);
     }
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("魅力值说明:收到异性送胭脂的友好度总和.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("美女榜说明:活力值越高排名越高.活力值相同魅力值越高排名越高.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_user_point(SanguoRequest req, SanguoResponse rps, Session ses) {
     User_Add_Point_Pack uapack = new User_Add_Point_Pack();
     int is_user = req.getP1();
 
     CortegeBean cortege = null;
     UserRole role = null;
     uapack.setIs_user(is_user);
     String str = "";
     if (is_user != 0) {
       cortege = CortegeLogic.getMyCortege(ses.getRoleid(), is_user);
       if (cortege == null) {
         RequestProcess.sendMsgBox(rps, "系统忙，请稍后再试");
         return 1;
       }
     } else {
       role = User.getUserManagerCache(req.getSid()).getUserRole();
     }
     int[] ppa = (int[])null;
     int lvl = 0;
     int aa = 0;
     if (is_user != 0) {
       ppa = new int[] { cortege.getHp_p(), cortege.getMp_p(), cortege.getAp_p(), cortege.getSp_p() };
       aa = cortege.getLvl() * 5;
       lvl = cortege.getLvl();
     } else {
       ppa = new int[] { role.getHp_p(), role.getMp_p(), role.getAp_p(), role.getSp_p() };
       aa = role.getLvl() * 5;
       lvl = RoleLogic.playerMaxUpgradeLvl(role.getId());
     }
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
 
     if ((ppa[0] == aa) || ((ppa[0] > lvl) && (ppa[1] == lvl)));
     switch (ppa_t[0])
     {
     case 0:
       str = "气血型";
       break;
     case 1:
       str = "法力型";
       break;
     case 2:
       str = "攻击型";
       break;
     case 3:
       str = "速度型";
     default:
       break;
 
       if (ppa_t[0] == lvl) {
         str = "无";
       } else {
         String[] t_name = { "血", "法", "攻", "速" };
         str = t_name[ppa_t[0]] + t_name[ppa_t[1]] + "型";
       }break;
     }
     if (is_user != 0) {
       cortege.setPoint_type(str);
       uapack.setCortege(cortege);
       uapack.setRtn_act(1009);
       uapack.setP1(cortege.getId());
     } else {
       role.setId(ses.getRoleid());
       role.setMax_hp(User.getMaxHp(ses.getSid()));
       role.setMax_mp(User.getMaxMp(ses.getSid()));
       role.setAp(User.getAp(req.getSid()));
       role.setDf(User.getDf(req.getSid()));
       role.setSp(User.getSp(req.getSid()));
       role.setMax_weight(User.getMaxWeight(req.getSid()));
       role.setPoint_type(str);
       role.setWood(0);
       uapack.setUser(role);
       uapack.setRtn_act(1000);
     }
     rps.bufHT.put(Integer.valueOf(720), uapack);
     return 1;
   }
 
   public static int send_user_cortege_test(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int tid = req.getP1();
     int action = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1001);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("更改称号");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1000);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("测试");
     gpibean.setIs_NewLine(1);
     gpibean.setAct_id(10501);
     gpibean.setP1(651);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static void send_user_cortege_test2(SanguoRequest req, SanguoResponse rps, Session ses) {
     ArrayList fileName = RoleDAO.getFamilyNameTest();
     ArrayList firstName0 = RoleDAO.getNameTest(0);
     ArrayList firstName1 = RoleDAO.getNameTest(1);
     for (int i = 0; i < fileName.size(); i++) {
       System.out.println("  ming   =   " + (String)fileName.get(i));
     }
     for (int i = 0; i < firstName0.size(); i++) {
       System.out.println("  xing 0   =   " + (String)firstName0.get(i));
     }
     for (int i = 0; i < firstName1.size(); i++)
       System.out.println("  xing 1   =   " + (String)firstName1.get(i));
   }
 
   public static int send_transfer_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     GLN_List_Page_Item_Bean bean = new GLN_List_Page_Item_Bean();
 
     boolean flag = true;
 
     int roletype = req.getP1();
     int index = req.getP2();
     int act = req.getP3();
 
     int sure = req.getP4();
 
     gpPack.setPage_id(10001);
 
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
     int type = 1;
     if (roletype % 10 == 1)
       type = 1;
     else if (roletype % 10 == 2)
       type = 3;
     else if (roletype % 10 == 3) {
       type = 2;
     }
 
     if (act == 1)
     {
       RequestProcess.sendMsgBox_Sel_Type3(rps, "确定转职为该职业", "确定", 10001, req.getP1(), req.getP2(), 2, 0, 0, "重选", 1002, type, 0, 0, 0, 0);
     }
     else if (act == 2) {
       if ((SanGuoUtil.TRANSFORM_TQ) && (User.getLvl(ses.getRoleid()) < User.getPlayerLvlLimit(ses.getRoleid(), User.getRoleType(ses.getSid())))) {
         if (sure == 0) {
           RequestProcess.sendMsgBox_Sel_Type3(rps, "提前转职需要花费5888金砖,确定转职吗", "确定", 10001, req.getP1(), req.getP2(), 2, 1, 0, "取消", 1000, 0, 0, 0, 0, 0);
         } else {
           if (TempLogic.getUserGold(ses.getRoleid()) >= 5888) {
             flag = false;
             RequestProcess.sendMsgBox(rps, TransformLogic.playerTransformLogic(ses.getSid(), roletype, index));
             RequestProcess.sendUserInfo(req, rps, ses);
             RequestProcess.sendUserStateInfo(req, rps, ses);
             RequestProcess.send_user_status1(req, rps, ses);
             return 1;
           }
           flag = false;
           RequestProcess.sendMsgBox(rps, "您没有足够的金砖进行提前转职.");
           return 1;
         }
       }
       else {
         flag = false;
         RequestProcess.sendMsgBox(rps, TransformLogic.playerTransformLogic(ses.getSid(), roletype, index));
         RequestProcess.sendUserInfo(req, rps, ses);
         RequestProcess.sendUserStateInfo(req, rps, ses);
         RequestProcess.send_user_status1(req, rps, ses);
         return 1;
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static void send_binding_silver_introduction(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(10002);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("绑定银说明");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1000);
 
     gpPack.setRtn_p1(6);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("1.0-49级玩家升级可获得绑定银");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("2.40-49级玩家自动开启绑定银功能(绑定银功能开启后,玩家可使用绑定银消费)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("3.绑定银功能会在50级自动关闭,届时绑定银余额消失");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("4.用绑定银购买的商城物品、药品、装备为绑定状态，不能进行邮寄交易等操作");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("5.玩家开启绑定银功能后,治疗、童子、奖赏仙宠将优先使用绑定银");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_transform_tq_readme(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int type = req.getP1();
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(6410);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("提前转职说明");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1000);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (type == 1) {
       gpPack.setRtn_act_id(6411);
       gpPack.setRtn_p1(1);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("1.降低转职级别之后玩家可以90级即可1转,110级即可2转");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("2.转职以后,玩家自己信息界面增加显示:提前转职信息");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("3.点击(提前转职信息)链接可以进入新界面,里面显示完整的提前转职时间,级别,以及目前还欠的级别经验,玩家可以再此界面操作注入现在的经验值去补充以前所亏欠的");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("4.如一直没有补充,则1转玩家达到109级,2转玩家到129级则级别封顶,多余经验自动补充至此亏欠项.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("5.提前转职需要花费一定数额的金砖:5888");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (type != 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(65);
       gpibean.setContent("确定提前转职");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(1002);
 
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static int send_transform_tq_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int type = req.getP1();
     int rid = req.getP3();
     int back4 = req.getP4();
     int back5 = req.getP5();
     UserRole ur = null;
     if (type <= 0) {
       type = 1;
     }
     if (type == 1)
       ur = User.getUserRole(ses.getSid());
     else if ((type == 2) || (type == 3)) {
       ur = RoleDAO.getUserRole(rid);
     }
 
     if (ur == null) {
       RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试");
       return 1;
     }
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(6411);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("提前转职信息");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1000);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (type == 2) {
       gpPack.setRtn_act_id(6005);
       gpPack.setRtn_p1(rid);
       gpPack.setRtn_p2(back4);
       gpPack.setRtn_p3(back5);
       gpPack.setRtn_p5(6020);
     } else if (type == 3) {
       gpPack.setRtn_act_id(6005);
       gpPack.setRtn_p1(rid);
       gpPack.setRtn_p2(back4);
       gpPack.setRtn_p3(back5);
       gpPack.setRtn_p5(6004);
     }
     if (type == 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("提前转职说明");
       gpibean.setAct_id(6410);
       gpibean.setP1(1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     TransformTQBean ttq = TransformDAO.getTransformTQUser(ur.getId(), User.getTransformTimes(ur.getRoletype()), 2);
     if (ttq != null) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       String zz = "";
       if (ur.getRoletype() > 100)
         zz = "(二转)";
       else if (ur.getRoletype() > 10) {
         zz = "(转)";
       }
 
       gpibean.setContent("当前级别: " + zz + ur.getLvl() + "级");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("所欠级别:" + TransformLogic.getUserNeedTransformLvl(ur.getId(), ttq.getZztimes(), ttq.getNowlvl()));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("所欠经验:" + TransformLogic.getUserNeedTranformExp(ur.getId(), ttq.getZztimes(), ttq.getNowlvl(), ttq.getNowexp()));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (type == 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(56);
         gpibean.setContent("注入经验");
         gpibean.setAct_id(6412);
         gpibean.setP1(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("提前转职级别:" + ttq.getLastlvl() + "级");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日");
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("提前转职时间:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent(sdf.format(ttq.getCreation_date()));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if ((SanGuoUtil.TRANSFORM_TQ) && (ur.getLvl() >= User.getPlayerLvlLimit(ur.getId(), ur.getRoletype()))) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(12);
         gpibean.setContent("您目前已经达到级别上限,所获得的经验将会自动注入所欠经验中");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
     else {
       RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试");
       return 1;
     }
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_transform_tq_add_exp(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     synchronized (add_exp)
     {
       UserRole ur = User.getUserRole(ses.getSid());
       if (ur == null) {
         RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试");
         return 1;
       }
       int act = req.getP1();
 
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       gpPack.setPage_id(6412);
 
       gpPack.setPage_type(2);
 
       gpPack.setTitle("注入经验");
 
       gpPack.setImgId(0);
 
       gpPack.setPage_style(2);
 
       gpPack.setRtn_act_id(6411);
 
       gpPack.setRtn_p1(1);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       int avilableExp = ur.getExp() - SanGuoLogic.getCurLvlNeedExpCount(ur.getLvl()) - 50;
       if (avilableExp < 0) {
         avilableExp = 0;
       }
       TransformTQBean ttq = TransformDAO.getTransformTQUser(ses.getRoleid(), User.getTransformTimes(ur.getRoletype()), 2);
       int needExp = TransformLogic.getUserNeedTranformExp(ses.getRoleid(), ttq.getZztimes(), ttq.getNowlvl(), ttq.getNowexp());
       if (avilableExp > needExp) {
         avilableExp = needExp;
       }
 
       if (ttq != null)
       {
         if (act == 1)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您当前可用的经验值为:");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent(avilableExp + "点");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(56);
           gpibean.setContent("确定注入");
           gpibean.setAct_id(6412);
           gpibean.setP1(2);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(12);
           gpibean.setContent("按下确定后当前经验值将会注入到转职所欠经验中");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else if (act == 2) {
           if (avilableExp > 0) {
             if (User.increateRoleExp(ses.getRoleid(), -avilableExp)) {
               ur = User.reloadUserRole(ses.getRoleid());
               int flag = TransformLogic.addTransformTQExpDo(ses.getRoleid(), ttq.getZztimes(), avilableExp, ttq.getNowexp(), ttq.getNowlvl(), 2);
               if (flag == 1) {
                 RequestProcess.sendMsgBox(rps, "注入成功"); } else {
                 if (flag == 99) {
                   RequestProcess.sendMsgBox(rps, "注入成功,恭喜您所欠经验已全部补全,恢复正常转职状态.");
                   return RequestProcess.send_user_status1(req, rps, ses);
                 }
                 RequestProcess.sendMsgBox(rps, "注入异常,请联系客服解决");
               }
             } else {
               RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试");
             }
           }
           else RequestProcess.sendMsgBox(rps, "注入失败,可用经验必须大于0");
 
           req.setP1(1);
           return send_transform_tq_info(req, rps, ses);
         }
       } else {
         RequestProcess.sendMsgBox(rps, "注入失败,可用经验必须大于0");
         req.setP1(1);
         return send_transform_tq_info(req, rps, ses);
       }
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       return 1;
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestUserInfo
 * JD-Core Version:    0.6.2
 */