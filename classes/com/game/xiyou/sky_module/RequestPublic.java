 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.Commentary;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.HeadBean;
 import com.game.xiyou.bean.MateMemBean;
 import com.game.xiyou.bean.MyBagBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.Role;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.TitleBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.User_Arming_Profile_Bean;
 import com.game.xiyou.db.GoodsDAO;
 import com.game.xiyou.db.SanGuoDAO;
 import com.game.xiyou.fight.FightLogic;
 import com.game.xiyou.fight.FightSessionManager;
 import com.game.xiyou.logic.AccomplishmentLogic;
 import com.game.xiyou.logic.ArmingLogic;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.CommentaryLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.MateLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.SchoolLogic;
 import com.game.xiyou.logic.SiteLogic;
 import com.game.xiyou.logic.StrangerMessLogic;
 import com.game.xiyou.logic.TeamSession;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.TitleLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.UserHeadInfo;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_List_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_TAB;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.skymobi.keyword.KeywordFilter;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class RequestPublic
 {
   public static int send_commentary(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int userid = req.getP1();
     int aa = req.getP2();
 
     boolean flag1 = true;
 
     gpPack.setPage_id(2001);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("性格");
 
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
 
     int type = req.getP3();
     if ((type < 1) || (type > 2)) {
       type = 1;
     }
     if (type != 0) {
       gpPack.setPage_tab(type);
     }
 
     ArrayList list = CommentaryLogic.getCommentaries(userid);
 
     gpPack.list = RequestTab.commentary(req, rps, ses, list);
 
     if (aa == 1) {
       gpPack.setRtn_act_id(1000);
     } else {
       gpPack.setRtn_act_id(780);
       gpPack.setRtn_p1(userid);
     }
 
     if (flag1) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_inputcommentary(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int userid = req.getP1();
     int aa = req.getP2();
     int msg = req.getP3();
     int bb = req.getP4();
 
     boolean flag = true;
 
     gpPack.setPage_id(1008);
 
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
 
     String user_name = RoleLogic.getRoleName(userid);
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(user_name + "(ID" + userid + ")性格特点");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     int balance = TempLogic.getUserGold(ses.getRoleid());
     if (userid == 1000) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "不允许对系统进行评价,请返回");
     }
     else if ((balance < 10) || (msg == 2)) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "对不起,您的账户余额不足10金砖,无法发表评价,请返回");
     } else if (((msg == 3) || (!SanGuoLogic.isMyFriend(ses.getRoleid(), userid))) && (userid != ses.getRoleid())) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "对不起," + user_name + "不是您的好友,您无权对其进行评价");
     }
     else {
       if (msg == 1) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的评价超过限定长度");
       } else if (msg == 4) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "请输入您的评价");
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请输入您的评价(长度6字内):");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(30);
       gpibean.setContent("");
       gpibean.setP1(6);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("确定");
       gpibean.setAct_id(1046);
       gpibean.setP1(userid);
       gpibean.setP2(aa);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("评价说明:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("1.好友之间可以互相进行评价，建立新评价需要支付10金砖，删除某评价也需要支付10金砖");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("2.其他玩家可以赞同某评价，无需费用，赞同越多的评价越靠前");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (bb == 1) {
       gpPack.setRtn_act_id(780);
       gpPack.setRtn_p1(userid);
     } else if (aa == 1) {
       gpPack.setRtn_act_id(1000);
     } else {
       gpPack.setRtn_act_id(2001);
       gpPack.setRtn_p1(userid);
       gpPack.setRtn_p2(aa);
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_commentaryvoters(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int userid = req.getP1();
     int id = req.getP2();
     int aa = req.getP3();
 
     boolean flag = true;
 
     gpPack.setPage_id(2002);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(2001);
 
     gpPack.setRtn_p1(userid);
     gpPack.setRtn_p2(aa);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     String user_name = RoleLogic.getRoleName(userid);
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("赞同" + user_name + "(ID" + userid + ")性格特点:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(CommentaryLogic.getthisCommentary(id).getCommentary());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     ArrayList list = CommentaryLogic.getCommentaryVoters(id);
 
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
       gpibean.setAct_id(2002);
       gpibean.setP1(userid);
       gpibean.setP2(id);
       gpibean.setP3(aa);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int PAGE_COUNT = 100;
     int start = PAGE_COUNT * pageid;
     for (int i = start; (i < start + PAGE_COUNT) && (i < list.size()); i++)
     {
       UserRole ur = TempLogic.getUserRoleBuf(((Integer)list.get(i)).intValue());
       if (ur != null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(i + 1 + ".");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(ur.getName());
         gpibean.setAct_id(780);
         gpibean.setP1(((Integer)list.get(i)).intValue());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_commentaryvote(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int userid = req.getP1();
     int id = req.getP2();
     int aa = req.getP3();
 
     gpPack.setPage_id(2003);
 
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
 
     if (!CommentaryLogic.isVote(id, ses.getRoleid())) {
       CommentaryLogic.insertCommentaryVote(id, ses.getRoleid(), userid);
       if (ses.getRoleid() != userid) {
         ChatLogic.addSystemMessage(userid, RoleLogic.getRoleName(ses.getRoleid()) + "顶了您的性格！");
       }
     }
     req.setP1(userid);
     req.setP2(aa);
     req.setP3(0);
     return 2;
   }
 
   public static int send_commentaryremove(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int userid = req.getP1();
     int id = req.getP2();
     int aa = req.getP3();
     int msg = req.getP4();
     boolean flag = true;
 
     gpPack.setPage_id(2004);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1008);
 
     gpPack.setRtn_p1(userid);
     gpPack.setRtn_p2(aa);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     String user_name = RoleLogic.getRoleName(userid);
 
     flag = false;
     String str = user_name + "(ID" + ses.getRoleid() + ")确定删除该条评价?";
 
     if (userid != ses.getRoleid()) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "对不起,您不是被评价本人,不能删除评价");
     } else {
       int balance = TempLogic.getUserGold(ses.getRoleid());
       if ((balance < 10) || (msg == 2)) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "对不起,您的账户余额不足10金砖,无法删除评价");
       } else {
         RequestProcess.sendMsgBox_Sel(rps, str, "确定", 2005, userid, id, aa, 0, 0);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_commentaryhandle(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int userid = req.getP1();
     int aa = req.getP2();
     String commentary = req.getP_str1();
     if ((RequestProcess.filter.containKeyword(commentary)) || (SanGuoUtil.checkFilter(commentary)) || (RequestProcess.findStrSensitiveWord(commentary))) {
       RequestProcess.sendMsgBox(rps, "输入内容不合法，请重新输入");
       return 1;
     }
     if (userid == 1000) {
       req.setP1(userid);
       req.setP2(aa);
       req.setP_str1("");
       return 3;
     }
 
     gpPack.setPage_id(1046);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if ((commentary == null) || (commentary.trim().length() > 6) || (commentary.trim().length() <= 0))
     {
       req.setP1(userid);
       req.setP3(1);
       req.setP2(aa);
       req.setP_str1("");
       return 2;
     }
     if ((!SanGuoLogic.isMyFriend(ses.getRoleid(), userid)) && (userid != ses.getRoleid()))
     {
       req.setP1(userid);
       req.setP3(3);
       req.setP2(aa);
       req.setP_str1("");
       return 2;
     }
     int balance = TempLogic.getUserGold(ses.getRoleid());
     if (balance < 10)
     {
       req.setP1(userid);
       req.setP3(2);
       req.setP2(aa);
       req.setP_str1("");
       return 2;
     }
 
     if (userid == ses.getRoleid())
       CommentaryLogic.insertCommentary(ses.getRoleid(), commentary, ses.getRoleid());
     else if (SanGuoLogic.isMyFriend(ses.getRoleid(), userid)) {
       CommentaryLogic.insertCommentary(userid, commentary, ses.getRoleid());
     }
     req.setP1(userid);
     req.setP2(aa);
     req.setP_str1("");
     return 3;
   }
 
   public static int send_commentaryremovehandle(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int userid = req.getP1();
     int id = req.getP2();
     int aa = req.getP3();
 
     gpPack.setPage_id(2005);
 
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
 
     int balance = TempLogic.getUserGold(ses.getRoleid());
     if (balance < 10)
     {
       req.setP1(userid);
       req.setP3(2);
       req.setP2(aa);
       req.setP_str1("");
       return 2;
     }
     if (userid == ses.getRoleid()) {
       CommentaryLogic.removeCommentary(id, userid);
     }
     req.setP1(userid);
     req.setP2(aa);
     return 3;
   }
 
   public static int send_playerbag(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1010);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1000);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyBagBean mbb = Goods_Logic.getMyBag(ses.getRoleid());
     if(mbb.get_Wei_Lvxing_Big() > 0) {
    	 gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("旅行者的背包效果:+" + mbb.get_Wei_Lvxing_Big());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
         
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("剩余时间:" + mbb.getLvXingBagTime());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
    }
     if(mbb.get_Wei_Bag() > 0) {
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("乾坤袋效果:+" + mbb.get_Wei_Bag());
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("剩余时间:" + mbb.getBagTime());
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);

    }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_addfriend(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int userid = req.getP1();
     int backtype = req.getP2();
     int type = req.getP3();
     boolean flag = true;
 
     gpPack.setPage_id(1024);
 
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
 
     if (!StrangerMessLogic.isAllowFriendAdd(userid)) {
       RequestProcess.sendMsgBox(rps, "对方暂时拒绝任何人加为好友");
       return 1;
     }
 
     if (userid == ses.getRoleid()) {
       RequestProcess.sendMsgBox(rps, "您不能对自己发好友请求.");
     } else {
       String name = TempLogic.getUserRoleBuf(userid).getName();
       String myname = User.getUserRole(ses.getSid()).getName();
       if ((name.indexOf("西游新手") != -1) || (name.equals("西游新手"))) {
         RequestProcess.sendMsgBox(rps, "对方还没有起名，收不到您的加好友申请.");
       } else if ((myname.indexOf("西游新手") != -1) || (myname.equals("西游新手"))) {
         RequestProcess.sendMsgBox(rps, "您还没有起名，无法发送好友申请.");
       } else {
         SanGuoLogic.applyAddFriend(ses.getSid(), userid);
         flag = false;
         RequestProcess.sendMsgBox(rps, "已提交加好友请求,请等待对方通过你的请求.");
       }
     }
     if (backtype == 1) {
       req.setP1(userid);
       req.setP2(req.getAct_id());
       req.setP3(type);
       return 2;
     }
     if (backtype == 2) {
       req.setP1(userid);
       req.setP2(0);
       req.setP3(0);
       return 3;
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_addblack(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int userid = req.getP1();
 
     int type = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1026);
 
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
     String ss = "";
     if (type == 0)
       ss = "加黑";
     else {
       ss = "解黑";
     }
     if (userid != 0) {
       String name = "";
       try {
         name = TempLogic.getUserName(userid);
       } catch (Exception localException) {
       }
       if (name.equals("西游新手")) {
         RequestProcess.sendMsgBox(rps, "对方还没起名，您不能" + ss + "对方");
         return 1;
       }
     }
 
     if (type == 0) {
       RoleLogic.insertUserBlack(ses.getRoleid(), userid);
       flag = false;
       RequestProcess.sendMsgBox(rps, "已加ID:" + userid + "到黑名单.");
     } else {
       RoleLogic.deleteUserBlack(ses.getRoleid(), userid);
       flag = false;
       RequestProcess.sendMsgBox(rps, "已将ID:" + userid + "从黑名单去除.");
     }
     req.setP1(userid);
     req.setP2(0);
     RequestProcess.other_user_info(req, rps, ses);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_pkinfo(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int n = req.getP1();
 
     int lvl = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1030);
 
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
 
     flag = false;
     RequestProcess.sendMsgBox(rps, "此时被pk会损失" + FightLogic.getPkLoseExp(n, lvl) + "经验值");
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_user_rate(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int userid = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(1031);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("个人榜");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(780);
 
     gpPack.setRtn_p1(userid);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     UserRole user = User.loadUserRole(userid);
     TitleBean tb = TitleLogic.getUserRate(userid, user);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(user.getName() + "(ID" + user.getId() + ")");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("职业:" + user.getLvl() + "级" + RoleLogic.getRoleType(user.getRoletype()).getName());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("高手榜:第" + tb.getLevelrate());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("富豪榜:第" + tb.getMoneyrate());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("赌鬼榜:第" + tb.getGamblerate());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (user.getSex() == 0)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("美女榜:第" + tb.getHydrate());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_playerinfo_gx(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int userid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1042);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("社会关系");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(6);
 
     gpPack.setRtn_act_id(780);
 
     gpPack.setRtn_p1(userid);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("结拜:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     MateMemBean mmb = MateLogic.getMateMemBeanByUserID(userid);
     if (mmb != null)
     {
       ArrayList<MateMemBean> list = MateLogic.getMateMemList(mmb.getMate_id());
       if (list.size() == 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("无");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       } else {
         boolean show_Mate = true;
         for (MateMemBean l_b : list)
         {
           if ((l_b != null) && (l_b.getUser_id() > 0) && (l_b.getUser_name() != null))
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(l_b.getUser_name());
             gpibean.setAct_id(780);
             gpibean.setP1(l_b.getUser_id());
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             show_Mate = false;
           }
         }
         if (show_Mate) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("无");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
       }
 
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("无");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("徒弟:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     ArrayList<UserRole> list = SchoolLogic.getUserList_By_T(userid);
     if (list.size() == 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("无");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     } else {
       boolean show_r_b = true;
       for (UserRole r_b : list)
       {
         if ((r_b != null) && (r_b.getId() > 0) && (r_b.getName() != null))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(r_b.getName());
           gpibean.setAct_id(780);
           gpibean.setP1(r_b.getId());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           show_r_b = false;
         }
       }
 
       if (show_r_b) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("无");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_user_arming_profile(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1045);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("装备");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(6);
 
     gpPack.setRtn_act_id(780);
 
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     User_Arming_Profile_Bean uab = ArmingLogic.getUserProfile(id);
     Arming_Bean ab = null;
     if (uab != null)
     {
       if (uab.getHead() > 0)
       {
         ab = ArmingLogic.getArmingBeanByID(uab.getHead(), id);
         if (ab == null) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("头盔:无");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("头盔:");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(ab.getName());
           gpibean.setAct_id(2006);
           gpibean.setP1(id);
           gpibean.setP2(ab.getId());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("头盔:无");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (uab.getNeck() > 0)
       {
         ab = ArmingLogic.getArmingBeanByID(uab.getNeck(), id);
         if (ab == null) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("项饰:无");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("项饰:");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(ab.getName());
           gpibean.setAct_id(2006);
           gpibean.setP1(id);
           gpibean.setP2(ab.getId());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("项饰:无");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (uab.getRight_hand() > 0)
       {
         ab = ArmingLogic.getArmingBeanByID(uab.getRight_hand(), id);
         if (ab == null) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("武器:无");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("武器:");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(ab.getName());
           gpibean.setAct_id(2006);
           gpibean.setP1(id);
           gpibean.setP2(ab.getId());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("武器:无");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (uab.getLeft_hand() > 0)
       {
         ab = ArmingLogic.getArmingBeanByID(uab.getLeft_hand(), id);
         if (ab == null) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("护腕:无");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("护腕:");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(ab.getName());
           gpibean.setAct_id(2006);
           gpibean.setP1(id);
           gpibean.setP2(ab.getId());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("护腕:无");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (uab.getBody() > 0)
       {
         ab = ArmingLogic.getArmingBeanByID(uab.getBody(), id);
         if (ab == null) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("铠甲:无");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("铠甲:");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(ab.getName());
           gpibean.setAct_id(2006);
           gpibean.setP1(id);
           gpibean.setP2(ab.getId());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("铠甲:无");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (uab.getFoot() > 0)
       {
         ab = ArmingLogic.getArmingBeanByID(uab.getFoot(), id);
         if (ab == null) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("战靴:无");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("战靴:");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(ab.getName());
           gpibean.setAct_id(2006);
           gpibean.setP1(id);
           gpibean.setP2(ab.getId());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("战靴:无");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_user_arming_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int userid = req.getP1();
     int aid = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(2006);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(6);
 
     gpPack.setRtn_act_id(1045);
 
     gpPack.setRtn_p1(userid);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     Arming_Bean ab = ArmingLogic.getArmingBeanByID(aid);
 
     if (ab != null)
     {
       gpPack.setTitle(ab.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("名称:" + ab.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("等级:" + ab.getLevel());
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
         gpibean.setContent("效果:" + ab.getXG());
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
 
       if (ab.getXq_count() > 0) {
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
 
       int s_bsk = 3 - ab.getXq_count();
       if (s_bsk == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("宝石孔:已满");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("剩余宝石孔:" + s_bsk);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (ab.getC_user() != 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("制作人:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(TempLogic.getUserName(ab.getC_user()));
         gpibean.setAct_id(780);
         gpibean.setP1(ab.getC_user());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_kxsm(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1131);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("抗性");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1006);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("金刚原始具有抗物理20;抗玄击5;抗舍生10");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("仙人原始具有抗定身10;抗乱魂10;抗封印10");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("妖魔原始具有抗飞砂10;抗真火10;抗雷霆10;抗万毒10");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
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
 
   public static int send_redistribution(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
 
     int cid = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(2037);
 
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
 
     String desc = null;
     String cname = null;
     int limit_value = 0;
     int current_value = 0;
     if (cid == 0) {
       limit_value = User.getLvl(ses.getSid());
       int max_lvl = RoleLogic.playerMaxUpgradeLvl(ses.getRoleid());
 
       if (max_lvl > limit_value)
       {
         limit_value = max_lvl;
       }
 
       switch (gid) {
       case 242:
         desc = "体质";
         current_value = User.getInitHp_p(ses.getSid());
         break;
       case 243:
         desc = "慧根";
         current_value = User.getInitMp_p(ses.getSid());
         break;
       case 244:
         desc = "力量";
         current_value = User.getInitAp_p(ses.getSid());
         break;
       case 245:
         desc = "敏捷";
         current_value = User.getInitSp_p(ses.getSid());
         break;
       default:
         break;
       }
     } else {
       CortegeBean bean = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
       limit_value = bean.getLvl();
       cname = bean.getName();
       switch (gid) {
       case 242:
         desc = "体质";
         current_value = bean.getHp_p();
         break;
       case 243:
         desc = "慧根";
         current_value = bean.getMp_p();
         break;
       case 244:
         desc = "力量";
         current_value = bean.getAp_p();
         break;
       case 245:
         desc = "敏捷";
         current_value = bean.getSp_p();
         break;
       }
 
     }
 
     int value = current_value - 10 > limit_value ? current_value - 10 : limit_value;
     int free_value = current_value - value;
     if (cid == 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("我当前" + desc + ":" + current_value);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(cname + "当前" + desc + ":" + current_value);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("使用后" + desc + ":" + value);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("增加可支配点数:" + free_value);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (free_value <= 0)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("现在不需要使用经书洗点.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpPack.setRtn_act_id(2036);
 
       gpPack.setRtn_p1(gid);
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("确定");
       gpibean.setAct_id(2039);
       gpibean.setP1(gid);
       gpibean.setP2(cid);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpPack.setRtn_act_id(2036);
 
       gpPack.setRtn_p1(gid);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_redistributionhandle(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int gid = req.getP1();
     int cid = req.getP2();
 
     gpPack.setPage_id(2039);
 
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
 
     int roleid = ses.getRoleid();
 
     User.redistribution(roleid, gid, ses.getSid(), cid);
     req.setP1(gid);
     req.setP2(cid);
     return 2;
   }
 
   public static int send_redistributionresult(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
 
     int cid = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(2040);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1058);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     String desc = null;
     String cname = null;
     int limit_value = 0;
     int att = 0;
     int current_value = 0;
     if (cid == 0) {
       limit_value = User.getLvl(ses.getSid());
 
       int max_lvl = RoleLogic.playerMaxUpgradeLvl(ses.getRoleid());
 
       if (max_lvl > limit_value)
       {
         limit_value = max_lvl;
       }
       switch (gid) {
       case 242:
         desc = "体质";
         current_value = User.getInitHp_p(ses.getSid());
 
         break;
       case 243:
         desc = "慧根";
         current_value = User.getInitMp_p(ses.getSid());
         break;
       case 244:
         desc = "力量";
         current_value = User.getInitAp_p(ses.getSid());
         break;
       case 245:
         desc = "敏捷";
         current_value = User.getInitSp_p(ses.getSid());
         break;
       }
 
       att = User.getAttPoint(ses.getSid());
     } else {
       CortegeBean bean = CortegeLogic.getMyCortege(ses.getRoleid(), 
         cid);
       limit_value = bean.getLvl();
       cname = bean.getName();
       switch (gid) {
       case 242:
         desc = "体质";
         current_value = bean.getHp_p();
         break;
       case 243:
         desc = "慧根";
         current_value = bean.getMp_p();
         break;
       case 244:
         desc = "力量";
         current_value = bean.getAp_p();
         break;
       case 245:
         desc = "敏捷";
         current_value = bean.getSp_p();
         break;
       }
 
       att = bean.getAttpoint();
     }
     if (cid == 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("我洗点成功");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(cname + "洗点成功!");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("当前" + desc + ":" + current_value);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("目前可支配属性点:" + att);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (cid == 0)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("分配");
       gpibean.setAct_id(720);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("分配");
       gpibean.setAct_id(720);
       gpibean.setP1(cid);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("回到物品列表");
     gpibean.setAct_id(1058);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_bj_select_user(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int pageid = req.getP5();
     int gid = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(2038);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     ArrayList list = SiteLogic.getSiteUser(ses.getRoleid(), pageid, 100);
 
     if (list.size() == 50) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(2038);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (pageid > 0) {
       if ((list.size() < 50) && (list.size() > 0)) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更多");
         gpibean.setAct_id(2038);
         gpibean.setP5(0);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (list.size() == 0) {
         req.setP5(0);
         return 2;
       }
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("选择玩家PK:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     TeamSession chatTeam = null;
     for (int i = 0; i < list.size(); i++) {
       String[] info = (String[])list.get(i);
       if (!info[0].equals(String.valueOf(ses.getRoleid()))) {
         if (((chatTeam = TeamSession.getMyTeam(Integer.valueOf(info[0]).intValue())) == null) || (chatTeam.getCaptainId() == Integer.valueOf(info[0]).intValue()))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(info[1]);
           gpibean.setAct_id(780);
           gpibean.setP1(Integer.valueOf(info[0]).intValue());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("选择");
           gpibean.setAct_id(1413);
           gpibean.setP1(Integer.valueOf(info[0]).intValue());
           gpibean.setP2(1);
           gpibean.setP3(gid);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("      暂无PK对象!");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_friend1(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int userid = req.getP1();
     int typeid = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(710);
 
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
 
     UserHeadInfo.cleearInfo(ses.getRoleid());
     if (userid > 0) {
       if (typeid == 1) {
         boolean oper_mk = SanGuoLogic.agreeAddFriend(ses.getSid(), userid);
 
         if (oper_mk) {
           SanGuoDAO.insertIntoFriend(ses.getRoleid(), userid);
           SanGuoDAO.updateFriendState(ses.getRoleid(), userid);
           SanGuoLogic.terminateMyAllFriendCache(ses.getRoleid());
 
           flag = false;
           RequestProcess.sendMsgBox(rps, "已同意ID" + userid + "(" + TempLogic.getUserName(userid) + ")加你为好友!");
           AccomplishmentLogic.updateAccomplishment(ses.getRoleid(), 8, 0, 0);
         }
       }
       else if (typeid == 2) {
         SanGuoLogic.refuseAddFriend(ses.getSid(), userid);
         flag = false;
         RequestProcess.sendMsgBox(rps, "已拒绝ID" + userid + "(" + TempLogic.getUserName(userid) + ")加你为好友!");
         UserHeadInfo.addHeadInfo_Type1(userid, "对方玩家拒绝和您加为好友，不要伤心啊！");
       }
 
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "操作失败，请重新操作.");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_sg_site_user_list(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_TAB tab = new GLN_TAB();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
     ArrayList tablist = new ArrayList();
 
     int pageid = req.getP5();
     boolean flag = true;
 
     gpPack.setPage_id(717);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("此地玩家");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     ArrayList list2 = SiteLogic.getSiteUser(ses.getRoleid(), pageid, 100);
 
     ArrayList list_r = TitleLogic.getUserRateList(3);
 
     ArrayList list = new ArrayList();
     ArrayList list_f = new ArrayList();
 
     ArrayList<UserRole> mylist = new ArrayList();
 
     mylist.add(User.getUserRole(ses.getSid()));
 
     if ((User.getUserRole(ses.getSid()).getSpouse() > 0) && 
       (SiteLogic.getUserWhere(User.getUserRole(ses.getSid()).getSpouse()) != null) && 
       (SiteLogic.getUserWhere(User.getUserRole(ses.getSid()).getSpouse()).getId() == User.getUserCurSiteId(ses.getSid()))) {
       UserRole role = TempLogic.getUserRoleBuf(User.getUserRole(ses.getSid()).getSpouse());
       mylist.add(role);
     }
 
     int shiFuID = SchoolLogic.getUserTeacher(ses.getRoleid());
     if ((shiFuID > 0) && 
       (SiteLogic.getUserWhere(shiFuID) != null) && 
       (SiteLogic.getUserWhere(shiFuID).getId() == User.getUserCurSiteId(ses.getSid()))) {
       UserRole role = TempLogic.getUserRoleBuf(shiFuID);
       mylist.add(role);
     }
 
     MateMemBean mbean = MateLogic.getMateMemBeanByUserID(ses.getRoleid());
     if (mbean != null) {
       ArrayList<MateMemBean> mlist = MateLogic.getMateMemList(mbean.getMate_id());
       for (MateMemBean mem : mlist) {
         if ((SiteLogic.getUserWhere(mem.getUser_id()) != null) && 
           (SiteLogic.getUserWhere(mem.getUser_id()).getId() == User.getUserCurSiteId(ses.getSid()))) {
           UserRole role = TempLogic.getUserRoleBuf(mem.getUser_id());
           mylist.add(role);
         }
       }
     }
 
     ArrayList<UserRole> tudilist = SchoolLogic.getUserList_By_T(ses.getRoleid());
     if (tudilist != null) {
       for (UserRole user : tudilist) {
         if ((SiteLogic.getUserWhere(user.getId()) != null) && 
           (SiteLogic.getUserWhere(user.getId()).getId() == User.getUserCurSiteId(ses.getSid()))) {
           UserRole role = TempLogic.getUserRoleBuf(user.getId());
           mylist.add(role);
         }
 
       }
 
     }
 
     int tj_index_max = 0;
 
     for (int i = 0; i < list2.size(); i++) { String[] bean = (String[])list2.get(i);
       boolean has_add = false;
       boolean ff;
       try { int r_id = Integer.valueOf(bean[0]).intValue();
         for (int j = 0; j < list_r.size(); j++)
         {
           if (((UserRole)list_r.get(j)).getId() == r_id)
           {
             ff = true;
             for (UserRole user : mylist) {
               if (user.getId() == ((UserRole)list_r.get(j)).getId()) {
                 ff = false;
               }
             }
             if (ff) {
               if (list.size() > 0) {
                 for (int k = 0; k < list.size(); k++) {
                   String[] base = (String[])list.get(k);
                   if (base[0] != bean[0]) {
                     list.add(bean);
                     has_add = true;
 
                     tj_index_max++;
                   }
                 }
               } else {
                 list.add(bean);
                 has_add = true;
 
                 tj_index_max++;
               }
             }
           }
         }
 
       }
       catch (Exception localException)
       {
       }
 
       if (!has_add)
       {
          ff = true;
         for (UserRole user : mylist) {
           if (user.getId() == Integer.valueOf(bean[0]).intValue()) {
             ff = false;
           }
         }
         if (ff) {
           list_f.add(bean);
         }
 
       }
 
     }
 
     for (int i = 0; i < list_f.size(); i++)
     {
       if (list.size() > 0) {
         for (int k = 0; k < list.size(); k++) {
           String[] base = (String[])list.get(k);
           if (base[0] != ((String[])list_f.get(i))[0])
             list.add((String[])list_f.get(i));
         }
       }
       else {
         list.add((String[])list_f.get(i));
       }
 
     }
 
     ArrayList mlist = new ArrayList();
     for (int i = 0; i < mylist.size(); i++) {
       int cc = 0;
       UserRole user = (UserRole)mylist.get(i);
       if (mlist.size() > 0) {
         boolean can = true;
         for (int k = 0; k < mlist.size(); k++) {
           if (((UserRole)mlist.get(k)).getId() == user.getId()) {
             can = false;
           }
         }
         if (can)
           mlist.add(user);
       }
       else {
         mlist.add(user);
       }
     }
 
     ArrayList baselist = new ArrayList();
     for (int i = 0; i < list.size(); i++) {
       int cc = 0;
       String[] user = (String[])list.get(i);
       if (baselist.size() > 0) {
         boolean can = true;
         for (int k = 0; k < baselist.size(); k++) {
           if (((String[])baselist.get(k))[0].equals(user[0])) {
             can = false;
           }
         }
         for (int k = 0; k < mlist.size(); k++) {
           if (((UserRole)mlist.get(k)).getId() == Integer.valueOf(user[0]).intValue()) {
             can = false;
           }
         }
         if (can)
           baselist.add(user);
       }
       else {
         baselist.add(user);
       }
 
     }
 
     tab = new GLN_TAB();
     tab.setPage_type(2);
     tab.setPage_style(3);
     if (baselist.size() + mlist.size() >= 100)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       gpibean2.setContent("更多");
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
 
       if (pageid > 0) {
         if ((baselist.size() + mlist.size() < 100) && (baselist.size() + mlist.size() > 0)) {
           act = new GLN_List_Page_Item_Bean();
           act.setName("更多");
           act.setAct_id(717);
           act.setP5(0);
           gpibean.button.add(act);
         } else if (baselist.size() + mlist.size() >= 100) {
           act = new GLN_List_Page_Item_Bean();
           act.setName("更多");
           act.setAct_id(717);
           act.setP5(pageid + 1);
           gpibean.button.add(act);
         }
         if (baselist.size() + mlist.size() == 0) {
           req.setP5(0);
           return 2;
         }
       } else {
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(717);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
       }
 
       tab.list.add(gpibean);
     }
 
     TeamSession chatTeam = null;
     for (int i = 0; i < mlist.size(); i++)
     {
       UserRole info = (UserRole)mlist.get(i);
       if (((chatTeam = TeamSession.getMyTeam(Integer.valueOf(info.getId()).intValue())) == null) || (chatTeam.getCaptainId() == Integer.valueOf(info.getId()).intValue())) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         String str = "";
         String typename = "";
         if (Integer.valueOf(info.getRoletype() % 10).intValue() == 1) {
           if (info.getRoletype() > 10)
             typename = "转职金刚";
           else {
             typename = "金刚";
           }
         }
         else if (Integer.valueOf(info.getRoletype() % 10).intValue() == 2) {
           if (info.getRoletype() > 10)
             typename = "转职仙人";
           else
             typename = "仙人";
         }
         else if (Integer.valueOf(info.getRoletype() % 10).intValue() == 3)
         {
           if (info.getRoletype() > 10)
             typename = "转职妖魔";
           else {
             typename = "妖魔";
           }
         }
         if (FightSessionManager.getPlayerFightKey(Integer.valueOf(info.getId()).intValue()).length() > 0) {
           str = "(战斗中)";
         }
         if (chatTeam != null) {
           boolean ff = false;
           for (int j = 0; j < list_r.size(); j++) {
             if (((UserRole)list_r.get(j)).getId() == info.getId()) {
               ff = true;
             }
           }
           if (ff)
           {
             gpibean2.setType(16);
           }
           else
           {
             gpibean2.setType(15);
           }
           gpibean2.setContent(TempLogic.getUserName(info.getId()) + "(" + Integer.valueOf(info.getLvl()) + "级" + typename + ")" + str);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(780);
           act.setP1(Integer.valueOf(info.getId()).intValue());
           act.setP2(717);
           gpibean.button.add(act);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("组队");
           act.setAct_id(4199);
           gpibean.button.add(act);
         }
         else {
           boolean ff = false;
           for (int j = 0; j < list_r.size(); j++) {
             if (((UserRole)list_r.get(j)).getId() == info.getId()) {
               ff = true;
             }
           }
           String ss = "";
           if (info.getRoletype() > 10) {
             ss = "转.";
           }
           if (ff)
           {
             gpibean2.setType(16);
           }
           else if (info.getRoletype() > 100)
             gpibean2.setType(12);
           else {
             gpibean2.setType(15);
           }
 
           gpibean2.setContent(ss + info.getName() + "(" + Integer.valueOf(info.getLvl()) + "级" + typename + ")" + str);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(780);
           act.setP1(Integer.valueOf(info.getId()).intValue());
           act.setP2(717);
           gpibean.button.add(act);
         }
 
         if (Integer.valueOf(info.getId()).intValue() != ses.getRoleid())
         {
           act = new GLN_List_Page_Item_Bean();
           act.setName("聊");
           act.setAct_id(1023);
           act.setP1(Integer.valueOf(info.getId()).intValue());
 
           act.setP2(req.getAct_id());
 
           gpibean.button.add(act);
         }
 
       }
 
       tab.list.add(gpibean);
     }
 
     for (int i = 0; i < baselist.size(); i++)
     {
       String[] info = (String[])baselist.get(i);
       if (((chatTeam = TeamSession.getMyTeam(Integer.valueOf(info[0]).intValue())) == null) || (chatTeam.getCaptainId() == Integer.valueOf(info[0]).intValue())) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         String str = "";
         String typename = "";
         if (Integer.valueOf(info[4]).intValue() % 10 == 1) {
           if (Integer.valueOf(info[4]).intValue() > 10)
             typename = "转职金刚";
           else
             typename = "金刚";
         }
         else if (Integer.valueOf(info[4]).intValue() % 10 == 2) {
           if (Integer.valueOf(info[4]).intValue() > 10)
             typename = "转职仙人";
           else
             typename = "仙人";
         }
         else if (Integer.valueOf(info[4]).intValue() % 10 == 3) {
           if (Integer.valueOf(info[4]).intValue() > 10)
             typename = "转职妖魔";
           else {
             typename = "妖魔";
           }
         }
         if (FightSessionManager.getPlayerFightKey(Integer.valueOf(info[0]).intValue()).length() > 0) {
           str = "(战斗中)";
         }
         if (chatTeam != null) {
           if (i < tj_index_max)
           {
             gpibean2.setType(16);
           }
           else
           {
             gpibean2.setType(18);
           }
           gpibean2.setContent(TempLogic.getUserName(Integer.valueOf(info[0]).intValue()) + "(" + Integer.valueOf(info[2]) + "级" + typename + ")" + str);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(780);
           act.setP1(Integer.valueOf(info[0]).intValue());
           act.setP2(717);
           gpibean.button.add(act);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("组队");
           act.setAct_id(4199);
           gpibean.button.add(act);
         }
         else {
           if (i < tj_index_max)
           {
             gpibean2.setType(16);
           }
           else if (Integer.valueOf(info[4]).intValue() > 10)
             gpibean2.setType(14);
           else {
             gpibean2.setType(18);
           }
 
           String ss = "";
           if (Integer.valueOf(info[4]).intValue() > 10) {
             ss = "转.";
           }
           gpibean2.setContent(ss + info[1] + "(" + Integer.valueOf(info[2]) + "级" + typename + ")" + str);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(780);
           act.setP1(Integer.valueOf(info[0]).intValue());
           act.setP2(717);
           gpibean.button.add(act);
         }
 
         if (Integer.valueOf(info[0]).intValue() != ses.getRoleid())
         {
           act = new GLN_List_Page_Item_Bean();
           act.setName("聊");
           act.setAct_id(1023);
           act.setP1(Integer.valueOf(info[0]).intValue());
 
           act.setP2(req.getAct_id());
 
           gpibean.button.add(act);
         }
 
       }
 
       tab.list.add(gpibean);
     }
 
     tablist.add(tab);
     gpPack.list = tablist;
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     RequestProcess.send_Site_MoreUser_List(req, rps, ses, site);
     return 1;
   }
 
   public static int send_face_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int type = req.getP2();
     int N = req.getP3();
     boolean flag = true;
 
     gpPack.setPage_id(2059);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("更换头像");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(2058);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (type == 1) {
       if (N == 1)
       {
         String userImg = "ws1.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认1");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(2071);
         gpibean.setP1(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 2) {
         String userImg = "ws2.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认2");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(2071);
         gpibean.setP1(2);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 3) {
         String userImg = "ws3.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认3");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(2071);
         gpibean.setP1(3);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 4) {
         String userImg = "ws4.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认1");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(2071);
         gpibean.setP1(4);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 5) {
         String userImg = "ws5.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认2");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(2071);
         gpibean.setP1(5);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 6) {
         String userImg = "ws6.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认3");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(2071);
         gpibean.setP1(6);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 7) {
         String userImg = "wr1.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认1");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(2071);
         gpibean.setP1(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 8) {
         String userImg = "wr2.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认2");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(2071);
         gpibean.setP1(2);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 9) {
         String userImg = "wr3.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认3");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(2071);
         gpibean.setP1(3);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 10) {
         String userImg = "wr4.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认1");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(2071);
         gpibean.setP1(4);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 11) {
         String userImg = "wr5.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认2");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(2071);
         gpibean.setP1(5);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 12) {
         String userImg = "wr6.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认3");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(2071);
         gpibean.setP1(6);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 13) {
         String userImg = "yr1.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认1");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(2071);
         gpibean.setP1(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 14) {
         String userImg = "yr2.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认2");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(2071);
         gpibean.setP1(2);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 15) {
         String userImg = "yr3.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认3");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(2071);
         gpibean.setP1(3);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 16) {
         String userImg = "yr4.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认1");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(2071);
         gpibean.setP1(4);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 17) {
         String userImg = "yr5.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认2");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(2071);
         gpibean.setP1(5);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 18) {
         String userImg = "yr6.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认3");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(2071);
         gpibean.setP1(6);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     } else {
       HeadBean hb = Goods_Logic.getHeadsByID(id);
 
       if (hb != null)
       {
         String userImg = hb.getPic();
         if (userImg.indexOf("/") > -1)
         {
           userImg = userImg.replaceAll("/", "_");
         }
 
         userImg = userImg.replaceAll(".jpg", ".sgp");
 
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if ((hb.getDescr().equals("")) || (hb.getDescr().equals(null)))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(" 无");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(" " + hb.getDescr());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(2070);
         gpibean.setP1(id);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("所选头像不存在");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_change_face_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int id = req.getP1();
 
     return 1;
   }
 
   public static int send_change_face0_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int id = req.getP1();
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 420);
 
     if (User.getSex(ses.getSid()) == 1)
     {
       if ((id < 101) || (id > 150))
       {
         id = 101;
       }
 
     }
     else if ((id < 501) || (id > 1000))
     {
       id = 501;
     }
 
     if (mgb != null)
     {
       String pic = "";
 
       pic = pic + id;
 
       GoodsDAO.change_head(ses.getRoleid(), pic);
 
       if (mgb != null)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 420, -1, 2);
       }
 
       User.reloadUserRole(ses.getSid());
       RequestProcess.sendMsgBox(rps, "头像更换成功");
       RequestProcess.sendUserInfo(req, rps, ses);
       RequestProcess.sendUserStateInfo(req, rps, ses);
       return 2;
     }
 
     RequestProcess.sendMsgBox(rps, "您现在没有七十二变,无法更换头像,可在vip奖励中获取");
 
     return 1;
   }
 
   public static int send_help_fight_player_list(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int userid = req.getP1();
 
     boolean flag1 = true;
 
     gpPack.setPage_id(6103);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("助战");
 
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
 
     if (userid > 0) {
       ses.setAttribute("zhuzhan", Integer.valueOf(userid));
       RequestProcess.sendMsgBox(rps, "您选择了一位玩家帮助您出战解决下一场战斗");
       RequestProcess.sendCancelQRTN(rps);
       flag1 = false;
     } else {
       gpPack.list = RequestTab.help_fight_player_list(req, rps);
     }
 
     if (flag1) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestPublic
 * JD-Core Version:    0.6.2
 */