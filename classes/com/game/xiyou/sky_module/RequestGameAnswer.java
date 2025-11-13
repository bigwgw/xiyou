 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.GameAnswer;
 import com.game.xiyou.bean.GameAnswerQuestion;
 import com.game.xiyou.bean.GameAnswerUser;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class RequestGameAnswer
 {
   public static int send_arena_index(SanguoRequest req, Session ses, GLN_Page_Pack gpPack)
   {
     if (!SanGuoUtil.has_question)
     {
       return 0;
     }
 
     if (System.currentTimeMillis() > GameAnswer.getStartTime() - 691200000L)
     {
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("进入文曲星活动");
       gpibean.setAct_id(1567);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (GameAnswer.isMatchStart())
       {
         return 2;
       }
 
       if (GameAnswer.isStartDate())
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(GameAnswer.getStartLeavingTime());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("每周四21:00-21:30活动");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       return 1;
     }
 
     return 0;
   }
 
   public static void send_main(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int roleId = ses.getRoleid();
 
     gpPack.setPage_id(1567);
     gpPack.setPage_type(2);
     gpPack.setTitle("文曲星");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int pageId = 0;
     String showStr = new String();
 
     if (GameAnswer.isMatchStart())
     {
       if (User.getLvl(ses.getSid()) < 30)
       {
         RequestProcess.sendMsgBox(rps, "对不起，您的等级未到30级，暂时不能参加'文曲星'活动");
         return;
       }
 
       GameAnswerUser user = GameAnswer.getUser(roleId);
       if (user == null)
       {
         user = GameAnswer.addUser(roleId);
       }
 
       int answerdCount = user.getAnsweredCount();
 
       if (answerdCount < 50)
       {
         if (answerdCount == 0)
         {
           showStr = "开始";
         }
         else
         {
           showStr = "继续";
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent(showStr + "答题(" + (answerdCount + 1) + ")");
         gpibean.setAct_id(1568);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您已回答" + answerdCount + "题，得" + user.getPoint() + "分");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpPack.setRtn_act_id(0);
       }
 
       showStr = "当前";
       pageId = 1572;
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(GameAnswer.getStartLeavingTime());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       showStr = "上届";
       pageId = 1573;
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("奖励说明");
     gpibean.setAct_id(1571);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("比赛规则");
     gpibean.setAct_id(1570);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent(showStr + "排名");
     gpibean.setAct_id(pageId);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("刷新");
     gpibean.setAct_id(1567);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static int send_Answer(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int refreshFlag = req.getP1();
     int num = 0;
 
     gpPack.setPage_id(1568);
     gpPack.setPage_type(2);
     gpPack.setTitle("答题");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(1567);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (!GameAnswer.isMatchRunning())
     {
       RequestProcess.sendMsgBox(rps, "活动结束");
       return 0;
     }
 
     GameAnswerUser user = GameAnswer.getUser(ses.getRoleid());
     if (user == null)
     {
       return 0;
     }
 
     if (1 != refreshFlag)
     {
       user.addAnsweredCount();
     }
 
     GameAnswerQuestion question = user.getUserQuestion();
     if (question == null)
     {
       return 0;
     }
 
     if (question.getQuestionState() == 0)
     {
       question.setStartTime(System.currentTimeMillis());
       question.setQuestionState(1);
     }
 
     long questionLeftTime = question.getQuestionleftTime();
     if (0L == questionLeftTime)
     {
       return 1;
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("第" + question.getQuestionNum() + "题,倒计时" + (int)(questionLeftTime / 1000L));
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(question.getTitle());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     ArrayList list = question.getAnswerList();
 
     for (int i = 0; i < 4; i++)
     {
       int rand = (int)((4 - i) * Math.random());
       String showStr = (String)list.get(rand);
       list.remove(rand);
 
       if (showStr.matches(question.getAnswer(0)))
       {
         question.setRight(i + 1);
       }
 
       question.insertRndAnser(i, showStr);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent(showStr);
       gpibean.setAct_id(1569);
       gpibean.setIs_NewLine(1);
       gpibean.setP1(i + 1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("刷新");
     gpibean.setAct_id(1568);
     gpibean.setIs_NewLine(1);
     gpibean.setP1(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 0;
   }
 
   public static void send_result(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int choice = req.getP1();
     int actId = 0;
     String strChoice = null;
     String strResult = null;
     String strNext = null;
 
     gpPack.setPage_id(1569);
     gpPack.setPage_type(2);
     gpPack.setTitle("答案");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (!GameAnswer.isMatchRunning())
     {
       RequestProcess.sendMsgBox(rps, "活动结束");
       return;
     }
 
     GameAnswerUser user = GameAnswer.getUser(ses.getRoleid());
     if (user == null)
     {
       return;
     }
 
     GameAnswerQuestion question = user.getUserQuestion();
     if (question == null)
     {
       return;
     }
 
     if (0L != question.getQuestionleftTime())
     {
       strChoice = "您的答案:" + question.getRndAnswer(choice - 1);
       if (choice != question.getRight())
       {
         strResult = "裁判:错误";
       }
       else
       {
         strResult = "裁判:正确";
         user.addUserPoint(1);
       }
     }
     else
     {
       strChoice = "您超过30秒没有回答";
       strResult = "裁判:错误";
     }
 
     if (user.getAnsweredCount() >= 50)
     {
       strNext = "结束";
       actId = 1567;
     }
     else
     {
       strNext = "下一题";
       actId = 1568;
     }
 
     question.setQuestionCurPoint(user.getPoint());
     question.setEndTime(System.currentTimeMillis());
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("第" + question.getQuestionNum() + "题");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(question.getTitle());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(strChoice);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(strResult);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("得分:" + user.getPoint());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent(strNext);
     gpibean.setAct_id(actId);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("比赛规则");
     gpibean.setAct_id(1570);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("奖励说明");
     gpibean.setAct_id(1571);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("当前排名");
     gpibean.setAct_id(1572);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_comments(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1570);
     gpPack.setPage_type(1);
     gpPack.setTitle("'文曲星'活动规则");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(1567);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("1.每周四晚21:00-21:30进行文曲星活动.共半小时答题时间，限30级以上玩家参加");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("2. 每个玩家最多可以回答50道题，每答对一题增加1分，分数相同者以先到者为胜");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("3. 答题时间为30分钟，期间领取新题目前可随时中断答题，再进入可以继续。");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("4. 提取某题以后即开始计时，30秒内不进行回答则判定此题为弃权按错误处理。");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("5. 答完某题可以退出，如已经看到某道题目内容时退出则判定为此题弃权按错误处理。");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_bonuseComments(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1571);
     gpPack.setPage_type(1);
     gpPack.setTitle("文曲星奖励说明");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(1567);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("1.第一名：80万两、第二名：50万两、第三名：30万两、第4-13名：每人10万两、14-33名:每人5万银两");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("2.其它参与比赛的玩家，比赛结束后按答对的题数发放奖励，每答对1题奖励100两。");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_ranking(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int pAGE_COUNT = 50;
 
     gpPack.setPage_id(1572);
     gpPack.setPage_type(1);
     gpPack.setTitle("当前排名");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(1567);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = GameAnswer.getCurRankingList();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您现在排名第" + GameAnswer.getUserRanking(ses.getRoleid()));
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     int N = 0;
     if (list.size() % pAGE_COUNT > 0)
     {
       N = list.size() / pAGE_COUNT;
       N++;
     }
     else
     {
       N = list.size() / pAGE_COUNT;
     }
 
     int pageid = req.getP5();
     if (pageid >= N)
     {
       pageid = 0;
     }
     if (N > 1)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(1572);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int start = pAGE_COUNT * pageid;
 
     if (list.size() == 0)
     {
       RequestProcess.sendMsgBox(rps, "暂时没有排名");
       return;
     }
 
     for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
     {
       GameAnswerUser user = (GameAnswerUser)list.get(i);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent(Integer.toString(i + 1) + ":" + TempLogic.getUserName(user.getRoleId()));
       gpibean.setAct_id(780);
       gpibean.setP1(user.getRoleId());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(user.getPoint() + "分");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_last_record(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     gpPack.setPage_id(1573);
     gpPack.setPage_type(1);
     gpPack.setTitle("上届排名");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(1567);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = GameAnswer.getGameAnswerRankingRecord();
     if (list.size() == 0)
     {
       RequestProcess.sendMsgBox(rps, "暂时没有排名");
       return;
     }
 
     int N = 0;
     if (list.size() % 100 > 0)
     {
       N = list.size() / 100;
       N++;
     }
     else
     {
       N = list.size() / 100;
     }
 
     int pageid = req.getP5();
     if (pageid >= N)
     {
       pageid = 0;
     }
     if (N > 1)
     {
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(1563);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 100;
     int start = pAGE_COUNT * pageid;
 
     for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
     {
       GameAnswerUser user = (GameAnswerUser)list.get(i);
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent(TempLogic.getUserName(user.getRoleId()));
       gpibean.setAct_id(780);
       gpibean.setP1(user.getRoleId());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(user.getPoint() + "分");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static int send_npc_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1574);
     gpPack.setPage_type(1);
     gpPack.setTitle("");
     gpPack.setImgId(0);
     String npcImg = "n_363.sgp";
     gpPack.setImgPath(npcImg);
 
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(0);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpPack.setTitle("文曲星");
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("级别:未知");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("技能:无");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("介绍:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(20);
     gpibean.setContent("'文曲星'活动的考官");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestGameAnswer
 * JD-Core Version:    0.6.2
 */