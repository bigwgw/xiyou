 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.bean.FightVideoTapeBean;
 import com.game.xiyou.bean.UserInfo;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.FightDAO;
 import com.game.xiyou.db.FightVideoTapeDAO;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.FightVideoTapeLogic;
 import com.game.xiyou.logic.MovieLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.SchoolLogic;
 import com.game.xiyou.logic.SiteLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import java.text.ParseException;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.HashMap;
 import java.util.Hashtable;
 
 public class RequestFightVideotape
 {
   private static Hashtable<String, Long> userLastReview = new Hashtable();
 
   public static int send_FightVideotape_recommend(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     int fightid = req.getP1();
 
     gpPack.setPage_id(560);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("战斗录像推荐");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     boolean rtn = FightVideoTapeDAO.is_Recommend(ses.getRoleid(), fightid);
     if (!rtn) {
       FightVideoTapeDAO.Insert_FightVideoTape_Recommendlogs(ses.getRoleid(), fightid);
       FightVideoTapeDAO.UPDATE_FightVideoTape_Recommend(ses.getRoleid(), fightid);
 
       FightVideoTapeLogic.terminateSELECT_Recommend(fightid);
       FightVideoTapeLogic.terminateSELECT_FightVideoTape_RecommendList();
       int FightVideo_Count = FightVideoTapeLogic.SELECT_Recommend(fightid);
       RequestProcess.sendMsgBox(rps, "推荐成功,本战斗录像目前共获得" + FightVideo_Count + "票");
     } else {
       RequestProcess.sendMsgBox(rps, "这场战斗录像您已经推荐过了");
     }
     return 1;
   }
 
   public static int send_FightVideotape_share(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int fightid = req.getP1();
     int Share_to_userid = req.getP2();
 
     gpPack.setPage_id(561);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("战斗录像");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     int ff = 0;
     FightVideoTapeBean bean1 = null;
     if ((fightid != 0) && (Share_to_userid != 0)) {
       if ((bean1 = MovieLogic.SelectUserColByRoleidFightid(fightid, Share_to_userid)) != null) {
         RequestProcess.sendMsgBox(rps, "您的好友已经有此录像!");
         return 1;
       }
       ff = MovieLogic.insertUserMovie(Share_to_userid, fightid, 2, ses.getRoleid());
       if (ff == 1) {
         ChatLogic.addSystemMessage(Share_to_userid, "你的好友" + User.loadUserRole(ses.getRoleid()).getName() + "给你分享了战斗录像,快去你的收藏里面查看!");
         RequestProcess.sendMsgBox(rps, "分享成功!");
         return 1;
       }if (ff == 2) {
         RequestProcess.sendMsgBox(rps, "您的好友保存录像数以达到最大,不能在保存您分享的录像.");
         return 1;
       }
 
     }
 
     ArrayList list = SanGuoLogic.getMyAllFriend(ses.getRoleid());
 
     gpPack.setTitle("好友(" + list.size() + ")");
 
     int shiFuID = 0;
     if (shiFuID == 0) {
       shiFuID = SchoolLogic.getUserTeacher(ses.getRoleid());
     }
     if ((shiFuID > 0) && (SiteLogic.getUserWhere(shiFuID) != null)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(RoleLogic.getRoleName(shiFuID));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("分享");
       gpibean.setAct_id(561);
       gpibean.setP1(fightid);
       gpibean.setP2(shiFuID);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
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
       gpibean.setType(57);
       gpibean.setContent("更多");
       gpibean.setAct_id(561);
       gpibean.setP5(pageid + 1);
       gpibean.setP1(fightid);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 100;
     int start = pAGE_COUNT * pageid;
 
     for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++) {
       UserInfo bean = (UserInfo)list.get(i);
       if ((shiFuID == 0) || (bean.getId() != shiFuID))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(bean.getName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("分享");
         gpibean.setAct_id(561);
         gpibean.setP1(fightid);
         gpibean.setP2(bean.getId());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_FightVideotape_Review(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int fightid = req.getP1();
     int act = req.getP2();
 
     String nr = req.getP_str1();
 
     gpPack.setPage_id(562);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("战斗录像");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = new ArrayList();
 
     boolean flag = false;
 
     if (act == 1) {
       if (fightid != 0) {
         if ((nr.equals("")) || (nr.equals(null))) {
           RequestProcess.sendMsgBox(rps, "请输入评论内容!");
         }
         else
         {
           long time;
           long time;
           if (userLastReview.get("Reviewinfo|" + ses.getRoleid() + "|" + fightid) != null)
             time = ((Long)userLastReview.get("Reviewinfo|" + ses.getRoleid() + "|" + fightid)).longValue();
           else {
             time = 0L;
           }
           if (System.currentTimeMillis() - time > 30000L) {
             flag = FightDAO.insertComment(ses.getRoleid(), ses.getUserRole().getName(), fightid, nr);
             userLastReview.put("Reviewinfo|" + ses.getRoleid() + "|" + fightid, Long.valueOf(System.currentTimeMillis()));
             if (flag)
               RequestProcess.sendMsgBox(rps, "评论成功");
           }
           else {
             RequestProcess.sendMsgBox(rps, "请不要评论太快");
             return 1;
           }
         }
       }
       else RequestProcess.sendMsgBox(rps, "评论失败");
 
     }
 
     list = FightDAO.selectComment(fightid);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(30);
     gpibean.setContent("");
     gpibean.setP1(50);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("确定");
     gpibean.setAct_id(562);
     gpibean.setP1(fightid);
     gpibean.setP2(1);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("刷新");
     gpibean.setAct_id(562);
     gpibean.setP1(fightid);
     gpibean.setP2(0);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     for (String[] str : list)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(str[0] + ":" + str[1]);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_FightVideotape_Collect(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     int fightid = req.getP1();
 
     gpPack.setPage_id(563);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("战斗录像");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     FightVideoTapeBean bean = null;
     int flag = 0;
     if (fightid != 0) {
       if ((bean = MovieLogic.SelectUserColByRoleidFightid(fightid, ses.getRoleid())) != null) {
         RequestProcess.sendMsgBox(rps, "您已经收藏过此录像!");
       } else {
         flag = MovieLogic.insertUserMovie(ses.getRoleid(), fightid, 1, ses.getRoleid());
         if (flag == 1) {
           RequestProcess.sendMsgBox(rps, "您已成功收藏");
         } else if (flag == 2) {
           int num = 20;
           if ((User.getLvl(ses.getRoleid()) > 50) || (User.loadUserRole(ses.getRoleid()).getRoletype() > 10)) {
             num = 30;
           }
           RequestProcess.sendMsgBox(rps, "您最爱录像已经达到" + num + "场,不能在收藏了.");
         }
       }
     }
     else
     {
       RequestProcess.sendMsgBox(rps, "您所看的录像已经战斗结束不能在进行此次操作!");
     }
 
     return 1;
   }
 
   public static int send_Update_FightVideo_intro(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int fightid = req.getP1();
     int backactid = req.getP2();
     int parm1 = req.getP3();
     int parm2 = req.getP4();
 
     String intro = req.getP_str1();
 
     gpPack.setPage_id(4651);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("录像详细");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(backactid);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (backactid == 4650) {
       gpPack.setRtn_p1(fightid);
       gpPack.setRtn_p2(parm1);
     }
     if (backactid == 4652) {
       gpPack.setRtn_p1(fightid);
       gpPack.setRtn_p2(parm1);
       gpPack.setRtn_p3(parm2);
     }
 
     int r = FightVideoTapeDAO.Update_FightVideoTape_INTRO(ses.getRoleid(), fightid, intro);
     FightVideoTapeLogic.terminateSELECT_FIGHTVIDEOTAPE_INTRO(ses.getRoleid(), fightid);
 
     if (r == 1) {
       RequestProcess.sendMsgBox(rps, "修改简介成功");
 
       if (backactid == 4650) {
         req.setP1(fightid);
         req.setP2(parm1);
         send_FightvideoTape_info(req, rps, ses);
       }
       if (backactid == 4652) {
         req.setP1(fightid);
         req.setP2(parm1);
         req.setP3(parm2);
         send_FightvideoTapeInfo_playerinfo(req, rps, ses);
       }
     }
     else
     {
       RequestProcess.sendMsgBox(rps, "修改简介失败");
     }
 
     return 1;
   }
 
   public static int send_DELETE_FightVideoTap(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int fightid = req.getP1();
     int backactid = req.getP2();
     int parm1 = req.getP3();
     int parm2 = req.getP4();
 
     gpPack.setPage_id(4658);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("录像详细");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(backactid);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (backactid == 4650) {
       gpPack.setRtn_p1(fightid);
       gpPack.setRtn_p2(parm1);
     } else if (backactid == 4656) {
       gpPack.setRtn_p1(parm1);
     }
     if (parm2 == 1) {
       int r = MovieLogic.DeleteUserCol(ses.getRoleid(), fightid);
 
       if (r == 1) {
         RequestProcess.sendMsgBox(rps, "删除成功!");
         req.setP1(parm1);
         send_FightVideotape_User(req, rps, ses);
       } else {
         RequestProcess.sendMsgBox(rps, "删除失败");
       }
     } else {
       RequestProcess.sendMsgBox_Sel(rps, "确定删除?", "确定", 4658, fightid, backactid, parm1, 1, 0);
     }
     return 1;
   }
 
   public static int send_DELETE_FightVideoTap_all(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int q = req.getP1();
 
     gpPack.setPage_id(4659);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("录像详细");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (q == 1) {
       RequestProcess.sendMsgBox_Sel(rps, "确定全部删除?", "确定", 4659, 2, 0, 0, 0, 0);
     } else {
       int r = MovieLogic.DeleteUserColList(ses.getRoleid());
 
       if (r == 1)
         RequestProcess.sendMsgBox(rps, "删除成功!");
       else {
         RequestProcess.sendMsgBox(rps, "删除失败");
       }
       req.setP1(0);
       send_FightVideotape_User(req, rps, ses);
     }
 
     return 1;
   }
 
   public static int send_FightvideoTape_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int fightid = req.getP1();
     int parm1 = req.getP2();
     int act = req.getP3();
 
     gpPack.setPage_id(4650);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("录像详细");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(4656);
 
     gpPack.setRtn_p1(parm1);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if ((act == 1) || (act == 2))
     {
       if (act == 2) {
         FightDAO.SetUserFav(ses.getRoleid(), fightid);
       }
       if (act == 1) {
         FightDAO.CancleUserFav(ses.getRoleid(), fightid);
       }
       MovieLogic.clearUserColByRoleidFightid(ses.getRoleid(), fightid);
       MovieLogic.clearUserCollist(ses.getRoleid());
     }
 
     FightVideoTapeBean bean = FightVideoTapeLogic.SELECT_FIGHTVIDEOTAPE_INFO(fightid);
     FightVideoTapeBean myfavbean = MovieLogic.SelectUserColByRoleidFightid(fightid, ses.getRoleid());
 
     String myfavstr = "";
     if ((myfavbean != null) && 
       (myfavbean.getFav() == 1)) {
       myfavstr = "(注:此录像为我的最爱)";
     }
 
     if (bean != null)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent(bean.getLeadplayer1_name());
       gpibean.setAct_id(1020);
       gpibean.setP1(bean.getLeadplayer1());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("VS");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent(bean.getLeadplayer2_name());
       gpibean.setAct_id(1020);
       gpibean.setP1(bean.getLeadplayer2());
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       if (!myfavstr.equals("")) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent(myfavstr);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(55);
         gpibean.setContent("取消");
         gpibean.setAct_id(4650);
         gpibean.setP1(fightid);
         gpibean.setP2(parm1);
         gpibean.setP3(1);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(55);
       gpibean.setContent("观看");
       gpibean.setAct_id(11112);
       gpibean.setP1(fightid);
       gpibean.setP2(4650);
       gpibean.setP3(parm1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(55);
       gpibean.setContent("评论");
       gpibean.setAct_id(4655);
       gpibean.setP1(fightid);
       gpibean.setP2(0);
       gpibean.setP3(4650);
       gpibean.setP4(parm1);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       if (myfavbean != null) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(55);
         gpibean.setContent("删除");
         gpibean.setAct_id(4658);
         gpibean.setP1(fightid);
         gpibean.setP2(4650);
         gpibean.setP3(parm1);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         if (myfavbean.getFav() == 0) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(55);
           gpibean.setContent("设最爱");
           gpibean.setAct_id(4650);
           gpibean.setP1(fightid);
           gpibean.setP2(parm1);
           gpibean.setP3(2);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
       }
 
       int FightVideo_Count = FightVideoTapeLogic.SELECT_Recommend(fightid);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("推荐票数:" + FightVideo_Count);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       FightVideoTapeBean introBean1 = FightVideoTapeLogic.SELECT_FIGHTVIDEOTAPE_INTRO(bean.getLeadplayer1(), fightid);
       FightVideoTapeBean introBean2 = FightVideoTapeLogic.SELECT_FIGHTVIDEOTAPE_INTRO(bean.getLeadplayer2(), fightid);
 
       if (introBean1 != null) {
         String info1 = introBean1.getIntro();
         if ((info1.equals("")) || (info1.equals(null))) {
           info1 = "无";
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(bean.getLeadplayer1_name() + "的录像简介:" + info1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (introBean2 != null) {
         String info2 = introBean2.getIntro();
         if ((info2.equals("")) || (info2.equals(null))) {
           info2 = "无";
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(bean.getLeadplayer2_name() + "的录像简介:" + info2);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       int line = 0;
 
       if ((bean.getLeadplayer1() == ses.getRoleid()) || (bean.getLeadplayer2() == ses.getRoleid())) {
         line = 0;
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(30);
         gpibean.setContent("");
         gpibean.setP1(50);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(55);
         gpibean.setContent("修改简介");
         gpibean.setAct_id(4651);
         gpibean.setP1(fightid);
         gpibean.setP2(4650);
         gpibean.setP3(parm1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent(" ------玩家评论------");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       ArrayList list = new ArrayList();
       list = FightDAO.selectComment(fightid);
 
       int i = 0;
       do { String[] str = (String[])list.get(i);
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(str[0] + ":" + str[1]);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         i++; if (i >= list.size()) break;  } while (i < 100);
     }
     else
     {
       RequestProcess.sendMsgBox(rps, "战斗录像不存在!");
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_FightvideoTapeInfo_playerinfo(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int fightid = req.getP1();
     int parm1 = req.getP2();
     int parm2 = req.getP3();
     int re_act_id = req.getP4();
 
     int reback = 0;
     try {
       reback = ((Integer)ses.getAttribute("reback")).intValue();
     } catch (Exception e) {
       reback = 0;
     }
 
     gpPack.setPage_id(4652);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("录像详细");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(4657);
 
     gpPack.setRtn_p1(parm1);
     gpPack.setRtn_p2(parm2);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (reback == 11111) {
       gpPack.setRtn_act_id(11111);
       gpPack.setRtn_p1(((Integer)ses.getAttribute("reroleid")).intValue());
       gpPack.setRtn_p2(((Integer)ses.getAttribute("site_type")).intValue());
       gpPack.setRtn_p3(((Integer)ses.getAttribute("MOV_FIT_IND_ID")).intValue());
       gpPack.setRtn_p4(re_act_id);
     }
     else if (reback == 11113) {
       gpPack.setRtn_act_id(11113);
       gpPack.setRtn_p1(((Integer)ses.getAttribute("reroleid")).intValue());
       gpPack.setRtn_p2(((Integer)ses.getAttribute("site_type")).intValue());
       gpPack.setRtn_p3(((Integer)ses.getAttribute("sectid")).intValue());
       gpPack.setRtn_p4(((Integer)ses.getAttribute("year")).intValue());
       gpPack.setRtn_p5(((Integer)ses.getAttribute("month")).intValue());
     }
     else if (reback == 11114) {
       gpPack.setRtn_act_id(11114);
       gpPack.setRtn_p1(((Integer)ses.getAttribute("reroleid")).intValue());
       gpPack.setRtn_p2(((Integer)ses.getAttribute("site_type")).intValue());
       gpPack.setRtn_p3(((Integer)ses.getAttribute("MOV_FIT_IND_ID")).intValue());
       gpPack.setRtn_p4(((Integer)ses.getAttribute("sectid")).intValue());
       gpPack.setRtn_p5(((Integer)ses.getAttribute("ranking")).intValue());
     }
     else if ((reback == 11115) || (reback == 11116)) {
       gpPack.setRtn_act_id(reback);
       gpPack.setRtn_p1(((Integer)ses.getAttribute("reroleid")).intValue());
       gpPack.setRtn_p2(((Integer)ses.getAttribute("site_type")).intValue());
       gpPack.setRtn_p3(((Integer)ses.getAttribute("MOV_FIT_IND_ID")).intValue());
       gpPack.setRtn_p4(((Integer)ses.getAttribute("par4")).intValue());
       gpPack.setRtn_p5(((Integer)ses.getAttribute("par5")).intValue());
     }
 
     FightVideoTapeBean bean = FightVideoTapeLogic.SELECT_FIGHTVIDEOTAPE_INFO(fightid);
 
     if (bean != null)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent(bean.getLeadplayer1_name());
       gpibean.setAct_id(1020);
       gpibean.setP1(bean.getLeadplayer1());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("VS");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent(bean.getLeadplayer2_name());
       gpibean.setAct_id(1020);
       gpibean.setP1(bean.getLeadplayer2());
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(55);
       gpibean.setContent("观看");
       gpibean.setAct_id(11112);
       gpibean.setP1(fightid);
       gpibean.setP2(4652);
       gpibean.setP3(parm1);
       gpibean.setP4(parm2);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(55);
       gpibean.setContent("评论");
       gpibean.setAct_id(4655);
       gpibean.setP1(fightid);
       gpibean.setP2(0);
       gpibean.setP3(4652);
       gpibean.setP4(parm1);
       gpibean.setP5(parm2);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       int FightVideo_Count = FightVideoTapeLogic.SELECT_Recommend(fightid);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("推荐票数:" + FightVideo_Count);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       FightVideoTapeBean introBean1 = FightVideoTapeLogic.SELECT_FIGHTVIDEOTAPE_INTRO(bean.getLeadplayer1(), fightid);
       FightVideoTapeBean introBean2 = FightVideoTapeLogic.SELECT_FIGHTVIDEOTAPE_INTRO(bean.getLeadplayer2(), fightid);
 
       if (introBean1 != null) {
         String info1 = introBean1.getIntro();
         if ((info1.equals("")) || (info1.equals(null))) {
           info1 = "无";
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(bean.getLeadplayer1_name() + "的录像简介:" + info1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (introBean2 != null) {
         String info2 = introBean2.getIntro();
         if ((info2.equals("")) || (info2.equals(null))) {
           info2 = "无";
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(bean.getLeadplayer2_name() + "的录像简介:" + info2);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if ((bean.getLeadplayer1() == ses.getRoleid()) || (bean.getLeadplayer2() == ses.getRoleid()))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(30);
         gpibean.setContent("");
         gpibean.setP1(50);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(55);
         gpibean.setContent("修改简介");
         gpibean.setAct_id(4651);
         gpibean.setP1(fightid);
         gpibean.setP2(4652);
         gpibean.setP3(parm1);
         gpibean.setP4(parm2);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent(" ------玩家评论------");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       ArrayList list = new ArrayList();
       list = FightDAO.selectComment(fightid);
       if ((list != null) && (list.size() > 0)) {
         int i = 0;
         do { String[] str = (String[])list.get(i);
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(str[0] + ":" + str[1]);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           i++; if (i >= list.size()) break;  } while (i < 100);
       }
 
     }
     else
     {
       RequestProcess.sendMsgBox(rps, "战斗录像不存在!");
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_FightVideotape_User(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int button = req.getP1();
 
     gpPack.setPage_id(4656);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("战斗录像");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1000);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int roleid = ses.getRoleid();
 
     ArrayList list = new ArrayList();
     if (button == 1)
       list = FightDAO.selectVideotape();
     else {
       list = MovieLogic.selectUserCollist(roleid);
     }
 
     if (button == 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(55);
       gpibean.setContent("我的收藏");
       gpibean.setAct_id(4656);
       gpibean.setP1(0);
       gpibean.setP2(roleid);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("精彩录像");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("我的收藏");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(55);
       gpibean.setContent("精彩录像");
       gpibean.setAct_id(4656);
       gpibean.setP1(1);
       gpibean.setP2(roleid);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     if (list != null)
     {
       if (list.size() > 0)
       {
         if (button == 0) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(55);
           gpibean.setContent("删除我的全部收藏录像");
           gpibean.setAct_id(4659);
           gpibean.setP1(1);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         int N = 0;
         if (list.size() % 30 > 0)
         {
           N = list.size() / 30;
           N++;
         } else {
           N = list.size() / 30;
         }
 
         int pageid = req.getP5();
         if (pageid >= N) {
           pageid = 0;
         }
         if (N > 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("更多");
           gpibean.setAct_id(4656);
           gpibean.setP1(button);
           gpibean.setP5(pageid + 1);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         int pAGE_COUNT = 30;
         int start = pAGE_COUNT * pageid;
 
         for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           FightVideoTapeBean bean = (FightVideoTapeBean)list.get(i);
 
           String date = "";
           if ((button == 0) && 
             (bean.getCreation_date() != null)) {
             SimpleDateFormat sdf = new SimpleDateFormat("M月d日");
             SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
             Date now = null;
             try {
               now = df.parse(bean.getCreation_date());
               date = sdf.format(now);
             } catch (ParseException e) {
               e.printStackTrace();
             }
 
           }
 
           if (button == 1)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getLeadplayer1_name());
             gpibean.setAct_id(1020);
             gpibean.setP1(bean.getLeadplayer1());
             gpibean.setP3(button);
             gpibean.setP5(4656);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("-");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getLeadplayer2_name());
             gpibean.setAct_id(1020);
             gpibean.setP1(bean.getLeadplayer2());
             gpibean.setP3(button);
             gpibean.setP5(4656);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent(bean.getCount());
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("       ");
             gpibean.setIs_NewLine(2);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(55);
             gpibean.setContent("看");
             gpibean.setAct_id(4650);
             gpibean.setP1(bean.getFightid());
             gpibean.setP2(button);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
           else
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(bean.getFav() == 1 ? 76 : 78);
             gpibean.setContent(bean.getLeadplayer1_name());
             gpibean.setAct_id(1020);
             gpibean.setP1(bean.getLeadplayer1());
             gpibean.setP3(button);
             gpibean.setP5(4656);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(bean.getFav() == 1 ? 15 : 10);
             gpibean.setContent("-");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(bean.getFav() == 1 ? 76 : 78);
             gpibean.setContent(bean.getLeadplayer2_name());
             gpibean.setAct_id(1020);
             gpibean.setP1(bean.getLeadplayer2());
             gpibean.setP3(button);
             gpibean.setP5(4656);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("      ");
             gpibean.setIs_NewLine(2);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(57);
             gpibean.setContent("看");
             gpibean.setAct_id(4650);
             gpibean.setP1(bean.getFightid());
             gpibean.setP2(button);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(57);
             gpibean.setContent("删");
             gpibean.setAct_id(4658);
             gpibean.setP1(bean.getFightid());
             gpibean.setP2(4656);
             gpibean.setP3(button);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
 
         }
 
         if (N > 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("更多");
           gpibean.setAct_id(4656);
           gpibean.setP1(button);
           gpibean.setP5(pageid + 1);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
       else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("暂无您自己的战斗录像");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
     else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂无您自己的战斗录像");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_FightVideotape_playerinfo(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int button = req.getP1();
     int roleid = req.getP2();
 
     gpPack.setPage_id(4657);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("战斗录像");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1020);
 
     gpPack.setRtn_p1(roleid);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = new ArrayList();
     if (button == 1)
       list = FightDAO.selectVideotape();
     else {
       list = MovieLogic.selectUserCollist(roleid);
     }
 
     if (button == 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(55);
       gpibean.setContent("他的收藏");
       gpibean.setAct_id(4657);
       gpibean.setP1(0);
       gpibean.setP2(roleid);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("精彩录像");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("他的收藏");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(55);
       gpibean.setContent("精彩录像");
       gpibean.setAct_id(4657);
       gpibean.setP1(1);
       gpibean.setP2(roleid);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     if (list != null) {
       if (list.size() > 0)
       {
         for (int i = 0; i < list.size(); i++) {
           FightVideoTapeBean bean = (FightVideoTapeBean)list.get(i);
 
           String date = "";
           if ((button == 0) && 
             (bean.getCreation_date() != null)) {
             SimpleDateFormat sdf = new SimpleDateFormat("M月d日");
             SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
             Date now = null;
             try {
               now = df.parse(bean.getCreation_date());
               date = sdf.format(now);
             } catch (ParseException e) {
               e.printStackTrace();
             }
 
           }
 
           if (button == 1)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getLeadplayer1_name());
             gpibean.setAct_id(1020);
             gpibean.setP1(bean.getLeadplayer1());
             gpibean.setP3(button);
             gpibean.setP4(roleid);
             gpibean.setP5(4657);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("VS");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getLeadplayer2_name());
             gpibean.setAct_id(1020);
             gpibean.setP1(bean.getLeadplayer2());
             gpibean.setP3(button);
             gpibean.setP4(roleid);
             gpibean.setP5(4657);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent(bean.getCount());
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
           else
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getLeadplayer1_name());
             gpibean.setAct_id(1020);
             gpibean.setP1(bean.getLeadplayer1());
             gpibean.setP3(button);
             gpibean.setP4(roleid);
             gpibean.setP5(4657);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("VS");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getLeadplayer2_name());
             gpibean.setAct_id(1020);
             gpibean.setP1(bean.getLeadplayer2());
             gpibean.setP3(button);
             gpibean.setP4(roleid);
             gpibean.setP5(4657);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("        ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(55);
           gpibean.setContent("看");
           gpibean.setAct_id(4652);
           gpibean.setP1(bean.getFightid());
           gpibean.setP2(button);
           gpibean.setP3(roleid);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("他暂无自己的战斗录像");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_Review(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int fightid = req.getP1();
     int act = req.getP2();
     int backactid = req.getP3();
     int parm1 = req.getP4();
     int parm2 = req.getP5();
 
     String nr = req.getP_str1();
 
     gpPack.setPage_id(4655);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("战斗录像");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (backactid == 4650) {
       gpPack.setRtn_act_id(backactid);
 
       gpPack.setRtn_p1(fightid);
       gpPack.setRtn_p2(parm1);
     } else if (backactid == 4652) {
       gpPack.setRtn_act_id(backactid);
 
       gpPack.setRtn_p1(fightid);
       gpPack.setRtn_p2(parm1);
       gpPack.setRtn_p3(parm2);
     } else {
       gpPack.setRtn_act_id(4657);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(ses.getRoleid());
     }
 
     ArrayList list = new ArrayList();
 
     boolean flag = false;
 
     if (act == 1) {
       if (fightid != 0) {
         if ((nr.equals("")) || (nr.equals(null))) {
           RequestProcess.sendMsgBox(rps, "请输入评论内容!");
         }
         else
         {
           long time;
           long time;
           if (userLastReview.get("Reviewinfo|" + ses.getRoleid() + "|" + fightid) != null)
             time = ((Long)userLastReview.get("Reviewinfo|" + ses.getRoleid() + "|" + fightid)).longValue();
           else {
             time = 0L;
           }
 
           if (System.currentTimeMillis() - time > 30000L) {
             flag = FightDAO.insertComment(ses.getRoleid(), ses.getUserRole().getName(), fightid, nr);
             userLastReview.put("Reviewinfo|" + ses.getRoleid() + "|" + fightid, Long.valueOf(System.currentTimeMillis()));
             if (flag)
               RequestProcess.sendMsgBox(rps, "评论成功");
           }
           else
           {
             RequestProcess.sendMsgBox(rps, "请不要评论太快");
           }
         }
       }
       else
       {
         RequestProcess.sendMsgBox(rps, "评论失败");
       }
       if (backactid == 4650) {
         req.setP1(fightid);
         req.setP2(parm1);
         send_FightvideoTape_info(req, rps, ses);
         return 1;
       }
       if (backactid == 4652) {
         req.setP1(fightid);
         req.setP2(parm1);
         req.setP3(parm2);
         send_FightvideoTapeInfo_playerinfo(req, rps, ses);
         return 1;
       }
 
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(30);
     gpibean.setContent("");
     gpibean.setP1(50);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("确定");
     gpibean.setAct_id(4655);
     gpibean.setP1(fightid);
     gpibean.setP2(1);
     gpibean.setP3(backactid);
     gpibean.setP4(parm1);
     gpibean.setP5(parm2);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestFightVideotape
 * JD-Core Version:    0.6.2
 */