 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.bean.DialogAction;
 import com.game.xiyou.bean.MissionBean;
 import com.game.xiyou.bean.NpcDialog;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.logic.Mission;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_List_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class RequestMission
 {
   public static int send_mission_paohuan5(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1240);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("跑五环任务");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (User.getLvl(ses.getSid()) >= 15) {
       RequestProcess.sendMsgBox(rps, Mission.createPaohuan5(ses.getRoleid()));
       SiteBean site = User.getUserCurSite(ses.getSid());
       RequestProcess.sendCancelQRTN(rps);
       RequestProcess.send_Site_Npc_List(req, rps, ses, site);
       RequestProcess.getMissionHelpTXT(req, rps, ses);
     } else {
       RequestProcess.sendMsgBox(rps, "您还没有达到15级，无法接取5环任务");
     }
     return 1;
   }
 
   public static int send_mission_paohuan10(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1240);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("跑十环任务");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (User.getLvl(ses.getSid()) >= 15) {
       RequestProcess.sendMsgBox(rps, Mission.createPaohuan10(ses.getRoleid()));
       SiteBean site = User.getUserCurSite(ses.getSid());
       RequestProcess.sendCancelQRTN(rps);
       RequestProcess.send_Site_Npc_List(req, rps, ses, site);
       RequestProcess.getMissionHelpTXT(req, rps, ses);
     } else {
       RequestProcess.sendMsgBox(rps, "您还没有达到15级，无法接取10环任务");
     }
     return 1;
   }
 
   public static int send_mission_paohuan30(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1240);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("跑三十环任务");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (User.getLvl(ses.getSid()) >= 25) {
       RequestProcess.sendMsgBox(rps, Mission.createPaohuan30(ses.getRoleid()));
       SiteBean site = User.getUserCurSite(ses.getSid());
       RequestProcess.sendCancelQRTN(rps);
       RequestProcess.send_Site_Npc_List(req, rps, ses, site);
       RequestProcess.getMissionHelpTXT(req, rps, ses);
     } else {
       RequestProcess.sendMsgBox(rps, "您还没有达到25级，无法接取30环任务");
     }
     return 1;
   }
 
   public static int send_mission_delete_paohuan(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1240);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("放弃当前跑环任务");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     RequestProcess.sendMsgBox(rps, Mission.deletePaohuan(ses.getRoleid()));
     SiteBean site = User.getUserCurSite(ses.getSid());
     RequestProcess.sendCancelQRTN(rps);
     RequestProcess.send_Site_Npc_List(req, rps, ses, site);
     RequestProcess.getMissionHelpTXT(req, rps, ses);
     return 1;
   }
 
   public static int send_user_mission(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     GLN_List_Page_Item_Bean bean = new GLN_List_Page_Item_Bean();
 
     int tabid = req.getP4();
 
     boolean flag = true;
 
     gpPack.setPage_id(1150);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("任务");
 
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
 
     if (tabid != 0) {
       gpPack.setPage_tab(tabid);
     }
 
     gpPack.list = RequestTab.mission_tab(req, rps, ses);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_mission_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int missionid = req.getP1();
     int tab = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(1152);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("任务");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1150);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(tab);
     gpPack.setRtn_p5(0);
 
     MissionBean bean = Mission.getMissionInfo(missionid);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("任务:" + bean.getName());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     String ts = ""; String yq = "";
 
     NpcDialog dialog = Mission.getMissionDescr(ses.getRoleid(), missionid);
     if (dialog != null) {
       DialogAction dialogAction = new DialogAction();
       ts = dialog.getDescr();
       if (missionid == 34)
         dialogAction = Mission.getDialogAction1(dialog.getId(), ses.getRoleid());
       else {
         dialogAction = Mission.getDialogAction(dialog.getId());
       }
       if ((dialogAction != null) && (dialogAction.getNextState() > 0))
         yq = Mission.finishDialogCon(ses.getRoleid(), dialog.getId());
     }
     else {
       dialog = Mission.getSiteMissionDescr(ses.getRoleid(), missionid);
       if (dialog != null) {
         ts = dialog.getDescr();
         if (dialog.getNext_state_id() > 0) {
           yq = Mission.finishSiteDialogCon(ses.getRoleid(), dialog.getId());
         }
       }
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("任务提示:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     boolean show_ts = false;
 
     String siteid = ts;
 
     String a = "siteid=";
     String b = "&";
     String c = "]";
     int index = 0;
     int end = 0;
     String tmp = siteid;
     if ((siteid != null) && (siteid.indexOf(a) >= 0)) {
       index = siteid.indexOf(a);
       end = siteid.indexOf(b, index);
       if (end > 0) {
         if ((index >= 0) && (end > index))
           tmp = siteid.substring(index, end);
       }
       else
       {
         end = siteid.indexOf(c, index);
         if ((index >= 0) && (end > index)) {
           tmp = siteid.substring(index, end);
         }
       }
       tmp = tmp.replaceAll("siteid=", "");
       siteid = tmp;
     } else {
       show_ts = true;
     }
 
     if (!show_ts)
     {
       String str = ts;
       String tmp1 = "";
       String tmp2 = "";
       String tmp3 = "";
       String temp = "";
 
        a = "【[url=";
        b = "[/url]";
        index = 0;
        end = 0;
 
       if ((str != null) && (str.indexOf(a) >= 0)) {
         index = str.indexOf(a);
         end = str.indexOf(b, index);
 
         if ((index >= 0) && (end > index))
         {
           tmp1 = str.substring(0, index);
           tmp2 = str.substring(end + b.length());
           temp = str.substring(index, end);
         }
 
       }
 
        a = "]";
        index = 0;
       if ((temp != null) && (temp.indexOf(a) >= 0)) {
         index = temp.indexOf(a);
         tmp3 = temp.substring(index + a.length());
       }
 
       if ((tmp1.length() > 0) || (tmp3.length() > 0) || (tmp2.length() > 0))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(tmp1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("【");
         if (tmp1.length() >= 9)
           gpibean.setIs_NewLine(1);
         else {
           gpibean.setIs_NewLine(0);
         }
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(tmp3);
         gpibean.setAct_id(2000);
         gpibean.setP1(Integer.parseInt(siteid));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(tmp2);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("无");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
     }
     else if (ts.length() > 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(ts);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("无");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("任务要求:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     if (yq.length() > 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(yq);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("无");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_monan_mission_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int missionid = req.getP1();
     int tab = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(1153);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("磨难任务");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1150);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(tab);
     gpPack.setRtn_p5(0);
 
     MissionBean bean = Mission.getMissionInfo(missionid);
 
     gpPack.setTitle(bean.getName());
 
     if (bean.getPic() > 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(82);
       gpibean.setContent(880000 + bean.getPic());
       gpibean.setP4(100);
       gpibean.setP5(50);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(bean.getStory());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(80);
     gpibean.setContent(110000 + bean.getBoss());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("奖励：" + bean.getBonus());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestMission
 * JD-Core Version:    0.6.2
 */