 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.ChatRecord;
 import com.game.xiyou.bean.GM_Deal_Msg;
 import com.game.xiyou.bean.GM_Msg;
 import com.game.xiyou.bean.GM_Msg_Case;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.StrangerMessLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.mag8.cache.engine.FluctuantCache;
 import com.skymobi.keyword.KeywordFilter;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.HashMap;
 
 public class RequestChat
 {
   public static int send_chat_private(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int peeruserid = req.getP1();
     int lastpage = req.getP2();
     int state = req.getP3();
     int act1 = req.getP4();
     String content = req.getP_str1();
 
     gpPack.setPage_id(1023);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (peeruserid != 0) {
       String name = "";
       try {
         name = TempLogic.getUserName(peeruserid);
       } catch (Exception localException) {
       }
       if (name.equals("西游新手")) {
         RequestProcess.sendMsgBox(rps, "对方还没起名，您不能发信息");
         return 1;
       }
       if (User.getUserName(ses.getSid()).equals("西游新手")) {
         RequestProcess.sendMsgBox(rps, "您还没有起名,无法发送信息");
         return 1;
       }
     }
 
     switch (lastpage)
     {
     case 717:
     case 780:
     case 1023:
     case 1160:
     case 4199:
       if (state == 1) {
         gpPack.setRtn_act_id(1160);
         gpPack.setRtn_p1(2);
       } else {
         gpPack.setRtn_act_id(lastpage);
         gpPack.setRtn_p1(peeruserid);
       }
       break;
     }
 
     if ((act1 == 1) && (content != null) && (content.length() > 0))
     {
       if (SanGuoLogic.isMyFriend(ses.getRoleid(), peeruserid)) {
         if (!StrangerMessLogic.isAllowRecvFriendMess(peeruserid)) {
           RequestProcess.sendMsgBox(rps, "对方开启了信息过滤，无法发送信息给对方");
           return 1;
         }
       }
       else if (!StrangerMessLogic.isAllowRecvStrangerMess(peeruserid)) {
         RequestProcess.sendMsgBox(rps, "对方开启了信息过滤，无法发送信息给对方");
         return 1;
       }
 
       if (!RoleLogic.allowChat(ses.getRoleid())) {
         RequestProcess.sendMsgBox(rps, "您因言语不当被禁言");
         return 1;
       }
 
       if (RoleLogic.isMyBlackList(peeruserid, ses.getRoleid())) {
         RequestProcess.sendMsgBox(rps, "你已被对方加黑,不能向他发信息");
         return 1;
       }
 
       if (RoleLogic.isMyBlackList(ses.getRoleid(), peeruserid)) {
         RequestProcess.sendMsgBox(rps, "对方在你的黑名单中,不能向他发信息");
         return 1;
       }
 
       if ((!User.isAllowRecvStrangerMess(peeruserid)) && (SanGuoLogic.isMyFriend(peeruserid, ses.getRoleid()))) {
         RequestProcess.sendMsgBox(rps, "对方不接收陌生人消息");
         return 1;
       }
 
       String user_name = RoleLogic.getRoleName(peeruserid);
       content = RequestProcess.filter.filterText(content);
       content = SanGuoUtil.doFilter(content);
       content = RequestProcess.formatSensitiveWord(content);
       ChatLogic.addPrivateChat(ses.getRoleid(), User.getUserName(ses.getSid()), peeruserid, user_name, content);
       content = "";
     }
 
     SanGuoLogic.updateRecentContacts(ses, peeruserid);
 
     ArrayList list = ChatLogic.getPrivateChat(ses.getRoleid(), peeruserid);
     if ((list == null) || (list.size() == 0)) {
       ChatLogic.initPrivateMessage(ses.getRoleid(), peeruserid, User.getRoleName(ses.getSid()));
       list = ChatLogic.getPrivateChat(ses.getRoleid(), peeruserid);
     }
     if (peeruserid == 1008) {
       gpPack.setTitle("朋友圈");
     }
     else if (peeruserid == 1000) {
       gpPack.setTitle("系统消息");
     } else {
       if (peeruserid == 1001) {
         gpPack.setTitle("[客服]私聊");
       } else {
         String user_name = RoleLogic.getRoleName(peeruserid);
         if ((user_name.indexOf("西游新手") != -1) || (user_name.equals("西游新手"))) {
           FluctuantCache.getInstance().terminateCacheObject("MTKgetRoleName|" + peeruserid);
         }
         if ((user_name != null) && (user_name.length() > 0))
         {
           gpPack.setTitle("[" + user_name + "]私聊");
         }
 
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(30);
       gpibean.setContent("");
       gpibean.setP1(50);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("发送");
       gpibean.setAct_id(1023);
       gpibean.setP1(peeruserid);
       gpibean.setP2(lastpage);
       gpibean.setP4(1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("刷新");
       gpibean.setAct_id(1023);
       gpibean.setP1(peeruserid);
       gpibean.setP2(lastpage);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       if ((!SanGuoLogic.isMyFriend(ses.getRoleid(), peeruserid)) && (peeruserid != 1001)) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("加好友");
         gpibean.setAct_id(1024);
         gpibean.setP1(peeruserid);
         gpibean.setP2(lastpage);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
 
     if (list != null) {
       for (int i = list.size() - 1; i >= 0; i--) {
         ChatRecord chat = (ChatRecord)list.get(i);
         if (chat.getTuserid() == 1008) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(chat.getDate() + ")");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(chat.getFname());
           gpibean.setAct_id(1740);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(":" + MTK_Logic.strFilter(chat.getContent(), ""));
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         else if (chat.getFuserid() == ses.getRoleid()) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(chat.getDate() + ")" + "我:" + chat.getContent());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(chat.getDate() + ")" + chat.getFname() + ":" + MTK_Logic.strFilter(chat.getContent(), ""));
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
     }
     else if (peeruserid == 1000) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("没有系统信息");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int chat_my_quest_list(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int isFromFriendList = req.getP1();
 
     gpPack.setPage_id(1011);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("问题列表");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(7);
 
     gpPack.setRtn_act_id(1160);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList myUndealList = SanGuoLogic.getMyUndealList(ses.getRoleid());
     ArrayList myCaseList = SanGuoLogic.getMyCaseList(ses.getRoleid());
 
     if ((myCaseList.size() == 0) && (myUndealList.size() == 0)) {
       if (isFromFriendList == 0)
       {
         req.setP1(1);
         RequestFriend.send_friend(req, rps, ses);
       } else {
         req.setP1(6);
         RequestFriend.send_friend(req, rps, ses);
       }
       return 1;
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("我要提问");
     gpibean.setAct_id(1021);
     gpibean.setP4(1);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     int i = 1;
     int lengthLimit = 7;
     if (myCaseList.size() > 0) {
       for (GM_Msg_Case myCase : myCaseList) {
         if ((myCase.getState() == 1) && (myCase.getHas_new() != 1)) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           if (myCase.getContent().length() > 6)
             gpibean.setContent(i + "." + myCase.getContent().substring(0, 6) + "...(已回复)");
           else
             gpibean.setContent(i + "." + myCase.getContent() + "(已回复)");
           gpibean.setP4(myCase.getId());
           gpibean.setP5(1);
           gpibean.setAct_id(1017);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           i++;
         }
       }
 
       for (GM_Msg_Case mycase : myCaseList) {
         if ((mycase.getState() == 1) && (mycase.getHas_new() == 1)) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           try {
             if (mycase.getContent().length() > 6)
               gpibean.setContent(i + "." + mycase.getContent().substring(0, 6) + "...(客服处理中)");
             else
               gpibean.setContent(i + "." + mycase.getContent() + "(客服处理中)");
           } catch (Exception e) {
             gpibean.setContent(i + "." + mycase.getContent() + "(客服处理中)");
           }
           gpibean.setP4(mycase.getId());
           gpibean.setP5(1);
           gpibean.setAct_id(1017);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           i++;
         }
       }
 
       for (GM_Msg_Case myCase : myCaseList) {
         if ((myCase.getState() == 0) && (myCase.getScore() == 0)) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           try {
             if (myCase.getContent().length() > 6)
               gpibean.setContent(i + "." + myCase.getContent().substring(0, 6) + "...(待评价)");
             else
               gpibean.setContent(i + "." + myCase.getContent() + "(待评价)");
           } catch (Exception e) {
             gpibean.setContent(i + "." + myCase.getContent() + "(待评价)");
           }
           gpibean.setP4(myCase.getId());
           gpibean.setP5(1);
           gpibean.setAct_id(1017);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
           i++;
         }
 
       }
 
     }
 
     if (myUndealList.size() > 0)
     {
       for (GM_Deal_Msg undealMsg : myUndealList) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         try {
           if (SanGuoLogic.newQuestNoSyn(undealMsg.getID()))
             gpibean.setContent(i + "." + undealMsg.getMessage().substring(0, 6) + "...(排队中)");
           else
             gpibean.setContent(i + "." + undealMsg.getMessage().substring(0, 6) + "...(客服处理中)");
         }
         catch (Exception e) {
           if (SanGuoLogic.newQuestNoSyn(undealMsg.getID()))
             gpibean.setContent(i + "." + undealMsg.getMessage() + "...(排队中)");
           else {
             gpibean.setContent(i + "." + undealMsg.getMessage() + "...(客服处理中)");
           }
         }
         gpibean.setP4(undealMsg.getID());
         gpibean.setP5(2);
         gpibean.setAct_id(1017);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
         i++;
       }
 
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("提问历史:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     int ii = 1;
     if (myCaseList.size() > 0) {
       for (GM_Msg_Case mycase : myCaseList) {
         if ((mycase.getState() == 0) && (mycase.getScore() != 0)) {
           if (i <= lengthLimit) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             try {
               if (mycase.getContent().length() > 6)
                 gpibean.setContent(ii + "." + mycase.getContent().substring(0, 6) + "...(已结束)");
               else
                 gpibean.setContent(ii + "." + mycase.getContent() + "(已结束)");
             } catch (Exception e) {
               gpibean.setContent(ii + "." + mycase.getContent() + "(已结束)");
             }
             gpibean.setP4(mycase.getId());
             gpibean.setP5(1);
             gpibean.setAct_id(1017);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
             i++;
             ii++;
           } else {
             SanGuoLogic.delMyDealQuest(mycase.getId());
           }
         }
       }
 
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(13);
     gpibean.setContent("温馨提示:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(13);
     gpibean.setContent("1.最多可同时提交三个问题.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(13);
     gpibean.setContent("2.提新问题时间需间隔1小时.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(13);
     gpibean.setContent("3.点击问题可查看客服回复.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int chat_send_my_quest_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     ArrayList myUndealList = SanGuoLogic.getMyUndealList(ses.getRoleid());
     ArrayList myDealingCaseList = SanGuoLogic.getMyDealingCaseList(ses.getRoleid());
     if (myUndealList.size() > 0) {
       long miniSecond = new Date().getTime() - ((GM_Deal_Msg)myUndealList.get(0)).getCreationDate().getTime();
       int min = (int)((3600000L - miniSecond) / 60000L);
       if (min > 0) {
         RequestProcess.sendMsgBox(rps, "请勿频繁提交问题,如果是同一问题，可以修改刚才提问或者" + min + "分钟以后再提交新问题。");
         chat_my_quest_list(req, rps, ses);
         return 1;
       }
     }
     if (myDealingCaseList.size() + myUndealList.size() >= 3) {
       RequestProcess.sendMsgBox(rps, "您暂时不能提交新的问题，您已经提交了3个问题，客服正在为您解答，请稍候…");
       chat_my_quest_list(req, rps, ses);
       return 1;
     }
 
     String message = req.getP_str1().trim();
     String fromUserName = RoleLogic.getRoleName(ses.getRoleid());
     if ((message != null) && (message.length() >= 10)) {
       if (SanGuoLogic.addMyQuestToUndeal(ses.getRoleid(), fromUserName, message)) {
         RequestProcess.sendMsgBox(rps, "问题已发送成功，客服正在为您解答，请稍候…");
         chat_my_quest_list(req, rps, ses);
       } else {
         RequestProcess.sendMsgBox(rps, "提交失败?请稍后重试!");
       }
     }
     else RequestProcess.sendMsgBox(rps, "您好,请郑重发问,最少10字!");
 
     return 1;
   }
 
   public static int new_chat_send(SanguoRequest req, SanguoResponse rps, Session ses) {
     int state = req.getP4();
     ArrayList myUndealList = SanGuoLogic.getMyUndealList(ses.getRoleid());
     ArrayList myDealingCaseList = SanGuoLogic.getMyDealingCaseList(ses.getRoleid());
     if (state == 1) {
       if (myUndealList.size() > 0) {
         long miniSecond = new Date().getTime() - ((GM_Deal_Msg)myUndealList.get(0)).getCreationDate().getTime();
         int min = (int)((3600000L - miniSecond) / 60000L);
         if (min > 0) {
           RequestProcess.sendMsgBox(rps, "您暂时不能提问，可以修改刚才提问或者" + min + "分钟以后再提交新问题。");
           chat_my_quest_list(req, rps, ses);
           return 1;
         }if (min <= 0) {
           req.setP1(6);
           req.setP2(0);
           req.setP3(0);
           req.setP4(1);
           req.setP5(0);
           RequestFriend.send_friend(req, rps, ses);
           return 1;
         }
       } else {
         req.setP1(6);
         req.setP2(0);
         req.setP3(0);
         req.setP4(1);
         req.setP5(0);
         RequestFriend.send_friend(req, rps, ses);
         return 1;
       }
       if (myDealingCaseList.size() + myUndealList.size() >= 3) {
         RequestProcess.sendMsgBox(rps, "您暂时不能继续提问,您已经提交了3个问题，客服正在为您解答，请稍候…");
         chat_my_quest_list(req, rps, ses);
         return 1;
       }
       req.setP1(6);
       req.setP2(0);
       req.setP3(0);
       req.setP4(1);
       req.setP5(0);
       RequestFriend.send_friend(req, rps, ses);
       return 1;
     }
 
     return 1;
   }
 
   public static int chat_reply_quest_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int caseId = req.getP4();
     String message = req.getP_str1().trim();
 
     if ((message != null) && (!message.equals(""))) {
       if (SanGuoLogic.addMoreDealQuest(caseId, message)) {
         RequestProcess.sendMsgBox(rps, "问题已发送成功，客服正在为您解答，请稍候…");
         chat_view_my_quest(req, rps, ses);
         SanGuoLogic.updateHasNew(caseId);
       } else {
         RequestProcess.sendMsgBox(rps, "添加失败!");
       }
     }
     else RequestProcess.sendMsgBox(rps, "请详细填写!");
 
     return 1;
   }
 
   public static int chat_del_my_quest_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int case_id = req.getP4();
     int type = req.getP5();
     if (type == 1) {
       if (SanGuoLogic.delMyDealQuest(case_id)) {
         RequestProcess.sendMsgBox(rps, "删除成功!祝游戏愉快!");
         req.setP4(0);
         chat_my_quest_list(req, rps, ses);
       } else {
         RequestProcess.sendMsgBox(rps, "删除失败!");
       }
     }
     else if (SanGuoLogic.delMyUndealQuestById(case_id)) {
       RequestProcess.sendMsgBox(rps, "删除成功!祝游戏愉快!");
       req.setP4(0);
       chat_my_quest_list(req, rps, ses);
     } else {
       RequestProcess.sendMsgBox(rps, "删除失败!");
     }
 
     return 1;
   }
 
   public static int chat_view_my_quest(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP5();
     int caseId = req.getP4();
     int roleId = ses.getRoleid();
     boolean flag = false;
     ArrayList caseRecords = SanGuoLogic.getMyCaseDetails(caseId);
     ArrayList myUndealList = SanGuoLogic.getMyUndealList(roleId);
 
     if (type == 1) {
       if ((caseRecords == null) || (caseRecords.size() == 0)) {
         RequestProcess.sendMsgBox(rps, "该问题不存在!");
         req.setP1(1);
         chat_my_quest_list(req, rps, ses);
         return 1;
       }
     } else if (type == 2) {
       if ((myUndealList == null) || (myUndealList.size() == 0)) {
         RequestProcess.sendMsgBox(rps, "客服已处理您的问题,请重试!");
         req.setP1(1);
         chat_my_quest_list(req, rps, ses);
         return 1;
       }
       for (GM_Deal_Msg record : myUndealList) {
         if (record.getID() == caseId)
           flag = true;
       }
       if (!flag) {
         RequestProcess.sendMsgBox(rps, "客服已处理您的问题,请重试!");
         req.setP1(1);
         chat_my_quest_list(req, rps, ses);
         return 1;
       }
 
     }
 
     gpPack.setPage_id(1017);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("查看问题");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(7);
 
     gpPack.setRtn_act_id(1011);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     int i;
     if (type == 1) {
       GM_Msg_Case myCase = SanGuoLogic.getMyCase(caseId);
 
       if ((myCase != null) && (myCase.getState() != 0)) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent(" 继续提问 ");
         gpibean.setAct_id(1014);
         gpibean.setP4(caseId);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (myCase.getScore() == 0) {
         RequestProcess.sendMsgBox(rps, "请您对我的本次服务评价!");
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(13);
         gpibean.setContent("请您对我的本次服务评价,感谢您对汉风游戏的支持!");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("满 意");
         gpibean.setAct_id(1022);
         gpibean.setP4(caseId);
         gpibean.setP3(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("一 般");
         gpibean.setAct_id(1022);
         gpibean.setP4(caseId);
         gpibean.setP3(2);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("不满意");
         gpibean.setAct_id(1022);
         gpibean.setP4(caseId);
         gpibean.setP3(3);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("删 除");
         gpibean.setAct_id(1016);
         gpibean.setP4(caseId);
         gpibean.setP5(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       for (i = 0; i < caseRecords.size(); i++) {
         GM_Msg record = (GM_Msg)caseRecords.get(i);
         if (record.getIsSend() == 1)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(13);
           gpibean.setContent("客服(" + record.getCreationDate() + ")");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(13);
           gpibean.setContent("内容:" + record.getMessage());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(ses.getUserRole().getName() + "(" + record.getCreationDate() + ")");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("内容:" + record.getMessage());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
     } else {
       if (SanGuoLogic.newQuestNoSyn(caseId))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(13);
         gpibean.setContent("您的问题提交成功，请耐心等待。为了客服快速处理您的问题，请勿反复提交相同问题,谢谢支持!");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent(" 修改提问 ");
         gpibean.setAct_id(1018);
         gpibean.setP4(caseId);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent(" 删除  ");
         gpibean.setAct_id(1016);
         gpibean.setP4(caseId);
         gpibean.setP5(2);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(13);
         gpibean.setContent("您的问题正在处理中,请耐心等待.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       for (GM_Deal_Msg undealMsg : myUndealList) {
         if (undealMsg.getID() == caseId) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(ses.getUserRole().getName() + "(" + undealMsg.getCreationTime() + ")");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("内容:" + undealMsg.getMessage());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int chat_edit_quest(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int edit_id = req.getP4();
     boolean flag = false;
 
     gpPack.setPage_id(1018);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("修改问题");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(7);
 
     gpPack.setRtn_act_id(1017);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(edit_id);
     gpPack.setRtn_p5(2);
 
     ArrayList<GM_Deal_Msg> myUndealList = SanGuoLogic.getMyUndealList(ses.getRoleid());
 
     for (GM_Deal_Msg undealMsg : myUndealList) {
       if (undealMsg.getID() == edit_id) {
         flag = true;
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(13);
         gpibean.setContent("可在此详细描述您遇到的问题(50字以内)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         ses.setAttribute("undealMsg", undealMsg.getMessage());
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(30);
         gpibean.setContent(undealMsg.getMessage());
         gpibean.setP1(50);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("收到您的问题后,客服将在24小时内给予答复,答复后会有系统通知,请您及时关注.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent(" 修改 ");
         gpibean.setAct_id(1019);
         gpibean.setP4(edit_id);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
     if (!flag) {
       RequestProcess.sendMsgBox(rps, "客服已处理您的问题,请重试!");
       req.setP1(1);
       chat_my_quest_list(req, rps, ses);
       return 1;
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int chat_edit_quest_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     String message = req.getP_str1().trim();
     int editId = req.getP4();
 
     if (SanGuoUtil.getAppname().equals("HYTC")) {
       if (message.equals(""))
       {
         if (ses.getAttribute("undealMsg") != null)
         {
           message = String.valueOf(ses.getAttribute("undealMsg"));
         }
         else message = null;
       }
       else
         message = message.trim();
     }
     else {
       message = message.trim();
     }
 
     if (message == null) {
       RequestProcess.sendMsgBox(rps, "修改失败,请稍后重试!");
       return 1;
     }if (message.equals("")) {
       RequestProcess.sendMsgBox(rps, "修改失败,请稍后重试!");
       return 1;
     }
 
     String fromUserName = RoleLogic.getRoleName(ses.getRoleid());
 
     if (SanGuoLogic.delMyUndealQuestById(editId))
     {
       if (SanGuoLogic.addMyQuestToUndeal(ses.getRoleid(), fromUserName, message)) {
         RequestProcess.sendMsgBox(rps, "修改成功!");
         ses.removeAttribute("undealMsg");
         chat_my_quest_list(req, rps, ses);
       } else {
         RequestProcess.sendMsgBox(rps, "修改失败,请稍后重试!");
       }
     } else {
       RequestProcess.sendMsgBox(rps, "您的问题已被客服处理!");
       req.setP4(0);
       chat_my_quest_list(req, rps, ses);
     }
     return 1;
   }
 
   public static int chat_quest_comment_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int case_id = req.getP4();
     int comment_level = req.getP3();
 
     if (SanGuoLogic.commentMyQuest(case_id, comment_level)) {
       RequestProcess.sendMsgBox(rps, "评价成功!祝您游戏愉快!");
       req.setP3(0);
       req.setP4(0);
       chat_my_quest_list(req, rps, ses);
     } else {
       RequestProcess.sendMsgBox(rps, "评价失败!");
     }
     return 1;
   }
 
   public static int chat_reply_quest(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int case_id = req.getP4();
 
     int finished = SanGuoLogic.getFinishState(case_id);
     if (finished != 1) {
       RequestProcess.sendMsgBox(rps, "问题已结束,如有问题请重新提交!");
       return 1;
     }
 
     gpPack.setPage_id(1014);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("继续提问");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(7);
 
     gpPack.setRtn_act_id(1017);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(case_id);
     gpPack.setRtn_p5(1);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(13);
     gpibean.setContent("可在此详细描述您遇到的问题(50字以内)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(30);
     gpibean.setContent("");
     gpibean.setP1(50);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("收到您的问题后,客服将在24小时内给予答复,答复后会有系统通知,请您及时关注.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent(" 发 送 ");
     gpibean.setAct_id(1015);
     gpibean.setP4(case_id);
     gpibean.setP5(1);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestChat
 * JD-Core Version:    0.6.2
 */