 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.bean.FightVideoTapeBean;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.db.FightDAO;
 import com.game.xiyou.logic.FightVideoTapeLogic;
 import com.game.xiyou.logic.MovieLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class RequestMovie
 {
   public static int send_movie_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(11111);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("观看录像");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1525);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int roleid = req.getP1();
     int site_type = req.getP2();
     int fight_index_id = req.getP3();
     int re_act_id = req.getP4();
 
     if (re_act_id == 2074) {
       gpPack.setRtn_act_id(re_act_id);
       gpPack.setRtn_p1(fight_index_id);
     }
     if (re_act_id == 1525) {
       gpPack.setRtn_act_id(re_act_id);
     }
     if (re_act_id == 1547) {
       gpPack.setRtn_act_id(re_act_id);
       gpPack.setRtn_p1(fight_index_id);
     }
 
     ses.setAttribute("reroleid", Integer.valueOf(roleid));
     ses.setAttribute("site_type", Integer.valueOf(site_type));
     ses.setAttribute("MOV_FIT_IND_ID", Integer.valueOf(fight_index_id));
     ses.setAttribute("re_act_id", Integer.valueOf(re_act_id));
     ses.setAttribute("reback", Integer.valueOf(11111));
 
     ArrayList list = null;
     SiteBean site = User.getUserCurSite(ses.getSid());
     if (fight_index_id > 0) {
       list = FightDAO.selectUserActivityMovie(roleid, site_type, fight_index_id);
     }
 
     if ((list != null) && (list.size() > 0)) {
       for (int i = 0; i < list.size(); i++) {
         FightVideoTapeBean str = new FightVideoTapeBean();
         str = (FightVideoTapeBean)list.get(i);
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(str.getLeadplayer1_name() + " " + "vs" + " " + str.getLeadplayer2_name());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (roleid == ses.getRoleid()) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("看");
           gpibean.setAct_id(4652);
           gpibean.setP1(str.getFightid());
           gpibean.setP2(0);
           gpibean.setP3(roleid);
           gpibean.setP4(re_act_id);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("看");
           gpibean.setAct_id(4652);
           gpibean.setP1(str.getFightid());
           gpibean.setP2(1);
           gpibean.setP3(roleid);
           gpibean.setP4(re_act_id);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂无战斗录像");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     RequestProcess.sendCancelQRTN(rps);
     return 1;
   }
 
   public static int send_movie_index2(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int roleid = req.getP1();
     int site_type = req.getP2();
     int sectid = req.getP3();
     int year = req.getP4();
     int month = req.getP5();
 
     gpPack.setPage_id(11113);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("观看录像");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1581);
 
     gpPack.setRtn_p1(sectid);
     gpPack.setRtn_p2(year);
     gpPack.setRtn_p3(month);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ses.setAttribute("reroleid", Integer.valueOf(roleid));
     ses.setAttribute("site_type", Integer.valueOf(site_type));
     ses.setAttribute("sectid", Integer.valueOf(sectid));
     ses.setAttribute("year", Integer.valueOf(year));
     ses.setAttribute("month", Integer.valueOf(month));
     ses.setAttribute("reback", Integer.valueOf(11113));
     ArrayList list = null;
     if (year > 0) {
       list = FightDAO.selectUserActivityMovieByYearMonth(roleid, site_type, year, month);
     }
     if ((list != null) && (list.size() > 0)) {
       for (int i = 0; i < list.size(); i++) {
         FightVideoTapeBean str = new FightVideoTapeBean();
         str = (FightVideoTapeBean)list.get(i);
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(str.getLeadplayer1_name() + " " + "vs" + " " + str.getLeadplayer2_name());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (roleid == ses.getRoleid()) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("看");
           gpibean.setAct_id(4652);
           gpibean.setP1(str.getFightid());
           gpibean.setP2(0);
           gpibean.setP3(roleid);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("看");
           gpibean.setAct_id(4652);
           gpibean.setP1(str.getFightid());
           gpibean.setP2(1);
           gpibean.setP3(roleid);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
     }
     else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂无战斗录像");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     RequestProcess.sendCancelQRTN(rps);
     return 1;
   }
 
   public static int send_movie_index3(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int roleid = req.getP1();
     int site_type = req.getP2();
     int fight_index_id = req.getP3();
     int sectid = req.getP4();
     int ranking = req.getP5();
 
     gpPack.setPage_id(11114);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("观看录像");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1539);
 
     gpPack.setRtn_p1(sectid);
     gpPack.setRtn_p2(ranking);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ses.setAttribute("reroleid", Integer.valueOf(roleid));
     ses.setAttribute("site_type", Integer.valueOf(site_type));
     ses.setAttribute("MOV_FIT_IND_ID", Integer.valueOf(fight_index_id));
     ses.setAttribute("sectid", Integer.valueOf(sectid));
     ses.setAttribute("ranking", Integer.valueOf(ranking));
     ses.setAttribute("reback", Integer.valueOf(11114));
 
     ArrayList list = null;
     if (fight_index_id > 0) {
       list = FightDAO.selectUserActivityMovie(roleid, site_type, fight_index_id);
     }
 
     if ((list != null) && (list.size() > 0)) {
       for (int i = 0; i < list.size(); i++) {
         FightVideoTapeBean str = new FightVideoTapeBean();
         str = (FightVideoTapeBean)list.get(i);
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(str.getLeadplayer1_name() + " " + "vs" + " " + str.getLeadplayer2_name());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (roleid == ses.getRoleid()) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("看");
           gpibean.setAct_id(4652);
           gpibean.setP1(str.getFightid());
           gpibean.setP2(0);
           gpibean.setP3(roleid);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("看");
           gpibean.setAct_id(4652);
           gpibean.setP1(str.getFightid());
           gpibean.setP2(1);
           gpibean.setP3(roleid);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂无战斗录像");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     RequestProcess.sendCancelQRTN(rps);
     return 1;
   }
 
   public static int send_movie_index4(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int roleid = req.getP1();
     int site_type = req.getP2();
     int fight_index_id = req.getP3();
     int par4 = req.getP4();
     int par5 = req.getP5();
 
     gpPack.setPage_id(11115);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("观看录像");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1540);
 
     gpPack.setRtn_p1(par4);
     gpPack.setRtn_p2(par5);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ses.setAttribute("reroleid", Integer.valueOf(roleid));
     ses.setAttribute("site_type", Integer.valueOf(site_type));
     ses.setAttribute("MOV_FIT_IND_ID", Integer.valueOf(fight_index_id));
     ses.setAttribute("par4", Integer.valueOf(par4));
     ses.setAttribute("par5", Integer.valueOf(par5));
     ses.setAttribute("reback", Integer.valueOf(11115));
 
     ArrayList list = null;
     if (fight_index_id > 0) {
       list = FightDAO.selectUserActivityMovie(roleid, site_type, fight_index_id);
     }
 
     if ((list != null) && (list.size() > 0)) {
       for (int i = 0; i < list.size(); i++) {
         FightVideoTapeBean str = new FightVideoTapeBean();
         str = (FightVideoTapeBean)list.get(i);
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(str.getLeadplayer1_name() + " " + "vs" + " " + str.getLeadplayer2_name());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (roleid == ses.getRoleid()) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("看");
           gpibean.setAct_id(4652);
           gpibean.setP1(str.getFightid());
           gpibean.setP2(0);
           gpibean.setP3(roleid);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("看");
           gpibean.setAct_id(4652);
           gpibean.setP1(str.getFightid());
           gpibean.setP2(1);
           gpibean.setP3(roleid);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂无战斗录像");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     RequestProcess.sendCancelQRTN(rps);
     return 1;
   }
 
   public static int send_movie_index5(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int roleid = req.getP1();
     int site_type = req.getP2();
     int fight_index_id = req.getP3();
     int par4 = req.getP4();
     int par5 = req.getP5();
 
     gpPack.setPage_id(11116);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("观看录像");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1546);
 
     gpPack.setRtn_p1(par4);
     gpPack.setRtn_p2(par5);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ses.setAttribute("reroleid", Integer.valueOf(roleid));
     ses.setAttribute("site_type", Integer.valueOf(site_type));
     ses.setAttribute("MOV_FIT_IND_ID", Integer.valueOf(fight_index_id));
     ses.setAttribute("par4", Integer.valueOf(par4));
     ses.setAttribute("par5", Integer.valueOf(par5));
     ses.setAttribute("reback", Integer.valueOf(11116));
 
     ArrayList list = null;
     if (fight_index_id > 0) {
       list = FightDAO.selectUserActivityMovie(roleid, site_type, fight_index_id);
     }
 
     if ((list != null) && (list.size() > 0)) {
       for (int i = 0; i < list.size(); i++) {
         FightVideoTapeBean str = new FightVideoTapeBean();
         str = (FightVideoTapeBean)list.get(i);
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(str.getLeadplayer1_name() + " " + "vs" + " " + str.getLeadplayer2_name());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (roleid == ses.getRoleid()) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("看");
           gpibean.setAct_id(4652);
           gpibean.setP1(str.getFightid());
           gpibean.setP2(0);
           gpibean.setP3(roleid);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("看");
           gpibean.setAct_id(4652);
           gpibean.setP1(str.getFightid());
           gpibean.setP2(1);
           gpibean.setP3(roleid);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂无战斗录像");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     RequestProcess.sendCancelQRTN(rps);
     return 1;
   }
 
   public static int send_look_movie(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int fightid = req.getP1();
     int backpageid = req.getP2();
     int parm1 = req.getP3();
     int parm2 = req.getP4();
     if (backpageid == 4650)
     {
       ses.setAttribute("reback", Integer.valueOf(4650));
       ses.setAttribute("replay_parm1", Integer.valueOf(fightid));
       ses.setAttribute("replay_parm2", Integer.valueOf(parm1));
     }
     if (backpageid == 4652) {
       ses.setAttribute("reback", Integer.valueOf(4652));
       ses.setAttribute("replay_parm1", Integer.valueOf(fightid));
       ses.setAttribute("replay_parm2", Integer.valueOf(parm1));
       ses.setAttribute("replay_parm3", Integer.valueOf(parm2));
     }
 
     MovieLogic.send_init_fight_info(req, rps, ses, fightid);
 
     return 1;
   }
 
   public static int insertIsVideotape(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int roleid = req.getP1();
     int state = req.getP2();
     boolean flag = false;
     flag = FightDAO.insertIsVideotape(roleid, state);
     FightVideoTapeLogic.terminateSELECT_FightVideo_IS_Opne(ses.getRoleid());
     if (flag) {
       if (state == 1) {
         RequestProcess.sendMsgBox(rps, "您现在开启了录像功能,系统将录制下一场您与其他玩家的战斗!");
         return RequestProcess.send_user_status1(req, rps, ses);
       }
       RequestProcess.sendMsgBox(rps, "您关闭了录像功能！");
       return RequestProcess.send_user_status1(req, rps, ses);
     }
 
     if (state == 1) {
       RequestProcess.sendMsgBox(rps, "开启录像功能失败！");
       return RequestProcess.send_user_status1(req, rps, ses);
     }
     RequestProcess.sendMsgBox(rps, "关闭录像功能失败！");
     return RequestProcess.send_user_status1(req, rps, ses);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestMovie
 * JD-Core Version:    0.6.2
 */