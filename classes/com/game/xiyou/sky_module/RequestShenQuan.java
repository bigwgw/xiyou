 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.bean.ShenQuanBean;
 import com.game.xiyou.bean.ShenQuanLogBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.ShenQuanDAO;
 import com.game.xiyou.fight.ShenQuanManager;
 import com.game.xiyou.logic.ShenQuanLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 import java.util.HashMap;
 import java.util.HashSet;
 import java.util.Iterator;
 import java.util.Set;
 
 public class RequestShenQuan
 {
   public static int send_shenquan_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int id = ShenQuanManager.getId();
 
     ArrayList list = null;
 
     ses.removeAttribute("w");
 
     UserRole user = TempLogic.getUserRoleBuf(ses.getRoleid());
     if ((User.getLvl(ses.getSid()) < 30) && (User.getTransformTimes(user.getRoletype()) == 0)) {
       RequestProcess.sendMsgBox(rps, "您的等级未达到30级,请尽快提升等级再来参加。");
       RequestProcess.sendCancelQRTN(rps);
       return 1;
     }
 
     if (!ShenQuanManager.isOpen()) {
       id--;
     }
     else {
       list = ShenQuanLogic.selectUserInfo(id, ses.getRoleid());
       if (list == null) {
         list = new ArrayList();
       }
 
       if (list.size() == 0) {
         ShenQuanLogic.insertUserInfo(id, ses.getRoleid(), User.getRoleName(ses.getSid()));
         list = ShenQuanLogic.selectUserInfo(id, ses.getRoleid());
       }
 
     }
 
     ArrayList users = ShenQuanLogic.selectUserSort(id);
     if (users == null) {
       users = new ArrayList();
     }
 
     int c = req.getP4();
     if (c == 4) {
       FluctuantCache.getInstance().terminateCacheObject("shenquan|user|" + ses.getRoleid());
       FluctuantCache.getInstance().terminateCacheObject("shenquan|sort");
     }
 
     int pageIndex = req.getP5();
     int count = users.size() / 7;
     if (users.size() % 7 > 0) {
       count++;
     }
 
     if (pageIndex >= count) {
       pageIndex = count - 1;
     }
 
     if (pageIndex < 0) {
       pageIndex = 0;
     }
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1700);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("妙手神拳");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (ShenQuanManager.isOpen())
     {
       ShenQuanBean sq = (ShenQuanBean)list.get(0);
 
       int money = sq.getMoney();
 
       String sort = ShenQuanManager.sorts.get(Integer.valueOf(ses.getRoleid()));
 
       if (sort.equals("null")) {
         ShenQuanDAO.selectUserSort(id);
         sort = ShenQuanManager.sorts.get(Integer.valueOf(ses.getRoleid()));
         if (sort.equals("null")) {
           sort = "0";
         }
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("第" + id + "届妙手神拳大战进行中，您现在有" + money + "筹码，排名第" + sort + "名");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       long t = ShenQuanManager.getEndTime() - System.currentTimeMillis();
       int m = (int)(t % 3600000L / 60000L);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("距本次活动结束还有:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(m + "分钟");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     else {
       long t = ShenQuanManager.getBeginTime() - System.currentTimeMillis();
       int d = (int)(t / 86400000L);
       int h = (int)(t % 86400000L / 3600000L);
       int m = (int)(t % 3600000L / 60000L);
       int s = (int)(t % 60000L / 1000L);
       if (t < 0L) {
         d = 0;
         h = 0;
         m = 0;
         s = 0;
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("距离下次开始还有:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("    ");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(d + "天" + h + "时" + m + "分" + s + "秒");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     if (ShenQuanManager.isOpen()) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("下注");
       gpibean.setAct_id(1702);
       gpibean.setP1(id);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("挑战");
       gpibean.setAct_id(1703);
       gpibean.setP1(id);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       ArrayList unloads = ShenQuanLogic.selectUnloadCount(id, ses.getRoleid());
       if (unloads == null) {
         unloads = new ArrayList();
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("我的下注");
       if (unloads.size() > 0) {
         gpibean.setType(53);
         gpibean.setContent("我的下注(新)");
       }
       gpibean.setAct_id(1706);
       gpibean.setP1(id);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("规则奖励");
       gpibean.setAct_id(1701);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("当前排名");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("刷新");
       gpibean.setAct_id(1700);
       gpibean.setP4(4);
       gpibean.setP5(pageIndex);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("我的下注");
       gpibean.setAct_id(1706);
       gpibean.setP1(id);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("奖励规则");
       gpibean.setAct_id(1701);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("上期排名");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       users = ShenQuanLogic.selectUserSortClose2(id);
     }
 
     for (int i = pageIndex * 7; i < pageIndex * 7 + 7; i++) {
       if (i == users.size())
       {
         break;
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(i + 1 + ".");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent(((ShenQuanBean)users.get(i)).getRolename());
       gpibean.setAct_id(780);
       gpibean.setP1(((ShenQuanBean)users.get(i)).getRoleid());
       gpibean.setP3(pageIndex);
       gpibean.setP5(1700);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("," + ((ShenQuanBean)users.get(i)).getMoney() + "筹码,胜" + ((ShenQuanBean)users.get(i)).getWin() + "场");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     if (pageIndex > 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("上一页");
       gpibean.setAct_id(1700);
       gpibean.setP5(pageIndex - 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if ((pageIndex < count - 1) && (count != 1)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("下一页");
       gpibean.setAct_id(1700);
       gpibean.setP5(pageIndex + 1);
       gpibean.setIs_NewLine(0);
       if (pageIndex == 0) {
         gpibean.setIs_NewLine(1);
       }
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_shenquan_gz(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1701);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("妙手神拳");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1700);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("比赛规则：");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("奖励说明");
     gpibean.setAct_id(1704);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("1.每周四举办妙手神拳，晚上21点-22点之间30级以上玩家可到擂台点选妙手神拳进场参赛。");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("2.每个玩家进场后默认为5000筹码，获胜不满三局的下注或挑战固定为500筹码，获胜三局以后每获胜一次下注上限增加1000。");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("3.不能向比自己胜利次数低的对手挑战，每2分钟可挑战一次，下注则没有局数和时间限制。");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("4.有效参赛者：比赛过程中参与了10次以上的猜拳者判定为有效玩家，比赛结束后，即使没有获得名次的有效玩家也可以得到剩余筹码等额的经验值奖励。");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("5.至22点，按活动中玩家积分排名确定前50名，筹码相同者以先获得分数者为优先以比赛过程中即时刷新的排名顺序为准。");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_shenquan_jlsm(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1701);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("妙手神拳");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1700);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("奖品说明：");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("活动规则");
     gpibean.setAct_id(1701);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("第一名：100万两");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("第二名：80万两");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("第三名：50万两");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("第4-20名：每人20万两");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("第21-50名：每人5万两");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("50名以外的有效参赛者，获奖为剩余筹码等量的经验值");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("注：有效参赛者为比赛过程中参与了10次以上的下注者判定为有效玩家");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_shenquan_xz(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int id = req.getP1();
     int jj = req.getP2();
 
     ArrayList list = ShenQuanLogic.selectUserInfo(id, ses.getRoleid());
     if (list == null) {
       list = new ArrayList();
     }
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     if (!ShenQuanManager.isOpen()) {
       RequestProcess.sendMsgBox(rps, "妙手神拳还未开始,请稍后再试");
       return 1;
     }
 
     gpPack.setPage_id(1702);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("妙手神拳");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1700);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您现在拥有:" + ((ShenQuanBean)list.get(0)).getMoney() + "筹码");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     int win = ((ShenQuanBean)list.get(0)).getWin();
     int lose = ((ShenQuanBean)list.get(0)).getLose();
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您现在的胜率为:" + win + "胜/" + (lose + win + ((ShenQuanBean)list.get(0)).getDraw()) + "场");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("下注");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     int w = jj * 500 + 500;
     if (w < 500) {
       w = 500;
     }
     if (jj < 0) {
       jj = 0;
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent(w);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
     ses.setAttribute("w", w);
 
     int wager = 500;
     if (win > 2) {
       wager = (win - 2) * 1000 + 500;
     }
 
     if ((jj + 1) * 500 + 500 <= wager)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(56);
       gpibean.setContent("加");
       gpibean.setIs_NewLine(0);
       gpibean.setP1(id);
       gpibean.setP2(jj + 1);
       gpibean.setAct_id(1702);
       gpPack.list.add(gpibean);
     }
 
     if ((jj - 1) * 500 + 500 != 0)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(56);
       gpibean.setContent("减");
       gpibean.setIs_NewLine(0);
       gpibean.setP1(id);
       gpibean.setP2(jj - 1);
       gpibean.setAct_id(1702);
       gpPack.list.add(gpibean);
     }
 
     if (win < 3) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("目前下注上限500筹码");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("目前下注上限" + wager + "筹码");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("出拳");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("石头");
     gpibean.setIs_NewLine(1);
     gpibean.setP1(id);
     gpibean.setP2(wager);
     gpibean.setP3(1);
     gpibean.setP4(((ShenQuanBean)list.get(0)).getMoney());
     gpibean.setP5(win);
     gpibean.setAct_id(1707);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("剪子");
     gpibean.setIs_NewLine(0);
     gpibean.setP1(id);
     gpibean.setP2(wager);
     gpibean.setP3(2);
     gpibean.setP4(((ShenQuanBean)list.get(0)).getMoney());
     gpibean.setP5(win);
     gpibean.setAct_id(1707);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("布 ");
     gpibean.setIs_NewLine(0);
     gpibean.setP1(id);
     gpibean.setP2(wager);
     gpibean.setP3(3);
     gpibean.setP4(((ShenQuanBean)list.get(0)).getMoney());
     gpibean.setP5(win);
     gpibean.setAct_id(1707);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("提示: 获胜不满三局的下注或挑战固定为500筹码,获胜三局以后每获胜一次下注上限增加1000,下注最低下限为500,下注数量须为500的倍数,例:500,1000,1500");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_shenquan_xz_sure(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int wager = 500;
     try {
       wager = Integer.parseInt(ses.getAttribute("w"));
     } catch (Exception e) {
       wager = 500;
     }
     ses.removeAttribute("w");
 
     int id = req.getP1();
     int upper = req.getP2();
     int type = req.getP3();
     int money = req.getP4();
     int win = req.getP5();
     if (id != ShenQuanManager.getId()) {
       RequestProcess.sendMsgBox(rps, "由于违规操作,将回收所有筹码作为惩罚!");
       ShenQuanLogic.updateUserInfo(ShenQuanManager.getId(), ses.getRoleid(), 0, 0, -50000, 0);
       return 1;
     }
     if (!ShenQuanManager.isOpen()) {
       RequestProcess.sendMsgBox(rps, "妙手神拳还未开始,请稍后再试");
       return 1;
     }
     ArrayList list = ShenQuanLogic.selectUserInfo(ShenQuanManager.getId(), ses.getRoleid());
     if (list == null) {
       list = new ArrayList();
     }
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1707);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("妙手神拳");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1702);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (money < wager) {
       RequestProcess.sendMsgBox(rps, "筹码数量不足，请重新输入");
       return 1;
     }
     if (wager < 500) {
       RequestProcess.sendMsgBox(rps, "最低投注不得低于500,请重新输入");
       return 1;
     }
     if (wager > upper) {
       RequestProcess.sendMsgBox(rps, "您的投注超出了上限,请重新输入");
       return 1;
     }
 
     if (wager % 500 != 0) {
       RequestProcess.sendMsgBox(rps, "您的投注金额错误,请重新输入");
       return 1;
     }
 
     if (!ShenQuanManager.isOpen()) {
       RequestProcess.sendMsgBox(rps, "活动已结束");
       return 3;
     }
 
     ShenQuanLogic.insertLog(id, wager, ses.getRoleid(), type);
 
     ShenQuanLogic.updateUserInfo(id, ses.getRoleid(), 0, 0, -wager, 0);
 
     RequestProcess.sendMsgBox(rps, "您投注了" + wager + "筹码，可在我的下注中查看，也可再次下注。");
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 2;
   }
 
   public static int send_shenquan_challenge(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     ses.removeAttribute("sqtz");
     int id = req.getP1();
     int pageindex = req.getP5();
 
     if (id == 0) {
       try {
         id = Integer.parseInt(ses.getAttribute("sqi"));
         pageindex = 0;
         ses.removeAttribute("sqi");
       }
       catch (Exception e) {
         pageindex = 0;
         id = 0;
       }
 
     }
 
     ArrayList list = ShenQuanLogic.selectUserInfo(id, ses.getRoleid());
     if (list == null) {
       list = new ArrayList();
     }
 
     Set set = new HashSet();
 
     ArrayList logList = ShenQuanLogic.selectChallenge(((ShenQuanBean)list.get(0)).getWin(), ses.getRoleid(), id);
     if (logList == null) {
       logList = new ArrayList();
     }
 
     ArrayList li = new ArrayList();
     if (logList.size() > 5) {
       do
         set.add(Integer.valueOf((int)(Math.random() * logList.size())));
       while (set.size() != 5);
 
       for (Iterator localIterator1 = set.iterator(); localIterator1.hasNext(); ) { int s = ((Integer)localIterator1.next()).intValue();
         li.add((ShenQuanLogBean)logList.get(s)); }
     }
     else {
       li = logList;
     }
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1703);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("妙手神拳");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1700);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您现在拥有:" + ((ShenQuanBean)list.get(0)).getMoney() + "筹码");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您现在的胜率为:" + ((ShenQuanBean)list.get(0)).getWin() + "胜/" + (((ShenQuanBean)list.get(0)).getLose() + ((ShenQuanBean)list.get(0)).getWin() + ((ShenQuanBean)list.get(0)).getDraw()) + "场");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     String l = ShenQuanManager.challenge.get(Integer.valueOf(ses.getRoleid()));
     if (l.equals("null")) {
       l = "0";
     }
     long t = Long.parseLong(l) + 120000L - System.currentTimeMillis();
 
     if (t < 0L) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您现在可以发起挑战:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("刷新");
       gpibean.setAct_id(1703);
       gpibean.setP1(id);
       gpibean.setP5(pageindex);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     if (t > 0L) {
       int m = (int)(t / 60000L);
       int s = (int)(t / 1000L % 60L);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("两次挑战间需间隔2分钟,");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("目前还剩" + m + "分" + s + "秒");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("刷新");
       gpibean.setAct_id(1703);
       gpibean.setP1(id);
       gpibean.setP5(pageindex);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     if (li.size() == 0)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂无可挑战信息，您可以先进行下注操作。");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int i = 0;
     for (ShenQuanLogBean sq : li)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(i + 1 + "." + sq.getRolename() + ",下注" + sq.getWager() + "筹码,");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(sq.getWin() + "胜" + sq.getLose() + "负");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("挑战");
       gpibean.setAct_id(1708);
       gpibean.setP1(id);
       gpibean.setP2(sq.getLogid());
       gpibean.setP3(sq.getRoleid());
       gpibean.setP4(sq.getWager());
       gpibean.setP5(sq.getRtype());
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       i++;
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_shenquan_challenge_sure(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int id = req.getP1();
     int logid = req.getP2();
     int otherid = req.getP3();
     int wager = req.getP4();
     int rtype = req.getP5();
 
     if (!ShenQuanManager.isOpen()) {
       RequestProcess.sendMsgBox(rps, "活动已结束");
       return 5;
     }
 
     String l = ShenQuanManager.challenge.get(Integer.valueOf(ses.getRoleid()));
     if (l.equals("null")) {
       l = "0";
     }
     long t = Long.parseLong(l) + 120000L - System.currentTimeMillis();
     if (t > 0L) {
       int m = (int)(t / 60000L);
       int s = (int)(t / 1000L % 60L);
       RequestProcess.sendMsgBox(rps, "两次挑战之间需间隔2分钟，目前还剩" + m + "分" + s + "秒");
       ses.setAttribute("sqi", Integer.valueOf(id));
       return 4;
     }
 
     ArrayList mylist = ShenQuanLogic.selectUserInfo(id, ses.getRoleid());
     if (mylist == null) {
       mylist = new ArrayList();
     }
 
     ArrayList otherlist = ShenQuanLogic.selectUserInfo(id, otherid);
     if (otherlist == null) {
       otherlist = new ArrayList();
     }
 
     if (((ShenQuanBean)mylist.get(0)).getMoney() < wager) {
       RequestProcess.sendMsgBox(rps, "您的筹码不足，不能挑战此对手。");
       ses.setAttribute("sqi", Integer.valueOf(id));
       return 4;
     }
 
     HashMap map = new HashMap();
     map.put("id", Integer.valueOf(id));
     map.put("logid", Integer.valueOf(logid));
     map.put("otherid", Integer.valueOf(otherid));
     map.put("wager", Integer.valueOf(wager));
     map.put("type", Integer.valueOf(rtype));
     map.put("win1", Integer.valueOf(((ShenQuanBean)mylist.get(0)).getWin()));
     map.put("win2", Integer.valueOf(((ShenQuanBean)otherlist.get(0)).getWin()));
     ses.setAttribute("sqtz", map);
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1708);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("妙手神拳");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1703);
     gpPack.setRtn_p1(id);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您现在拥有:" + ((ShenQuanBean)mylist.get(0)).getMoney() + "筹码");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您现在胜率为:" + ((ShenQuanBean)mylist.get(0)).getWin() + "胜" + ((ShenQuanBean)mylist.get(0)).getLose() + "负");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     UserRole user = TempLogic.getUserRoleBuf(otherid);
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(user.getName());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("(" + ((ShenQuanBean)otherlist.get(0)).getWin() + "胜" + ((ShenQuanBean)otherlist.get(0)).getLose() + "负)");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("此次下注" + wager + "筹码");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("出拳： ？");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("请选择：");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("石头");
     gpibean.setAct_id(1709);
     gpibean.setP1(1);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("剪子");
     gpibean.setAct_id(1709);
     gpibean.setP1(2);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("布 ");
     gpibean.setAct_id(1709);
     gpibean.setP1(3);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_shenquan_result(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     if (!ShenQuanManager.isOpen()) {
       RequestProcess.sendMsgBox(rps, "活动已结束");
       return 2;
     }
 
     int dtype = req.getP1();
     if ((dtype < 1) || (dtype > 3)) {
       RequestProcess.sendMsgBox(rps, "您的ID已加入黑名单,请正常游戏.如有下次将直接封号!");
       return 1;
     }
 
     HashMap map = (HashMap)ses.getAttribute("sqtz");
     if (map == null) {
       return -1;
     }
 
     int rtype = 2;
     try {
       rtype = Integer.parseInt(map.get("type"));
     }
     catch (Exception localException1) {
     }
     int result = ShenQuanLogic.cq(rtype, dtype);
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1709);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("妙手神拳");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1700);
     try
     {
       int win1 = Integer.parseInt(map.get("win1"));
       int win2 = Integer.parseInt(map.get("win2"));
       int logid = Integer.parseInt(map.get("logid"));
       int wager = Integer.parseInt(map.get("wager"));
       int id = Integer.parseInt(map.get("id"));
       int otherid = Integer.parseInt(map.get("otherid"));
       gpPack.setRtn_p1(id);
 
       int re = ShenQuanLogic.updateLog(ses.getRoleid(), dtype, 1, logid, otherid);
 
       if (re == 0) {
         RequestProcess.sendMsgBox(rps, "此下注信息已被其他人挑战，请重新选择");
         req.setP1(id);
         req.setP5(0);
         return 4;
       }
 
       switch (result) {
       case 0:
         ShenQuanLogic.updateUserInfo(id, otherid, 1, 0, wager * 2, 0);
         ShenQuanLogic.updateUserInfo(id, ses.getRoleid(), 0, 1, -wager, 0);
         break;
       case 1:
         ShenQuanLogic.updateUserInfo(id, otherid, 0, 1, 0, 0);
         ShenQuanLogic.updateUserInfo(id, ses.getRoleid(), 1, 0, wager, 0);
         break;
       case 2:
         ShenQuanLogic.updateUserInfo(id, otherid, 0, 0, wager, 1);
         ShenQuanLogic.updateUserInfo(id, ses.getRoleid(), 0, 0, 0, 1);
       }
 
       ShenQuanManager.challenge.put(Integer.valueOf(ses.getRoleid()), Long.valueOf(System.currentTimeMillis()));
 
       ArrayList mylist = ShenQuanLogic.selectUserInfo(id, ses.getRoleid());
       if (mylist == null) {
         mylist = new ArrayList();
       }
 
       ArrayList otherlist = ShenQuanLogic.selectUserInfo(id, otherid);
       if (otherlist == null) {
         otherlist = new ArrayList();
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您现在拥有:" + ((ShenQuanBean)mylist.get(0)).getMoney() + "筹码");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您现在胜率为:" + ((ShenQuanBean)mylist.get(0)).getWin() + "胜" + ((ShenQuanBean)mylist.get(0)).getLose() + "负");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       UserRole user = TempLogic.getUserRoleBuf(otherid);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(user.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("(" + ((ShenQuanBean)otherlist.get(0)).getWin() + "胜" + ((ShenQuanBean)otherlist.get(0)).getLose() + "负)");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("此次下注" + wager + "筹码");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String str1 = "";
       if (rtype == 1) {
         str1 = "石头";
       }
       if (rtype == 2) {
         str1 = "剪子";
       }
       if (rtype == 3) {
         str1 = "布 ";
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("出拳：" + str1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您的选择");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String str2 = "";
       if (dtype == 1) {
         str2 = "石头";
       }
       if (dtype == 2) {
         str2 = "剪子";
       }
       if (dtype == 3) {
         str2 = "布 ";
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("出拳：" + str2);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String str3 = "";
       if (result == 0) {
         str3 = "挑战失败,输掉筹码" + wager;
       }
       if (result == 1) {
         str3 = "挑战成功,赢得筹码" + wager;
       }
       if (result == 2) {
         str3 = "平局，退还下注筹码" + wager;
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(str3);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } catch (Exception e) {
       e.printStackTrace();
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_shenquan_jl(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int id = req.getP1();
     int pageindex = req.getP5();
 
     ArrayList list = ShenQuanLogic.selectMyjl(ses.getRoleid(), id);
     if (list == null) {
       list = new ArrayList();
     }
 
     ArrayList mylist = ShenQuanLogic.selectUserInfo(id, ses.getRoleid());
     if (mylist == null) {
       mylist = new ArrayList();
     }
 
     int count = list.size() / 10;
     if (list.size() % 10 > 0) {
       count++;
     }
 
     if (pageindex >= count) {
       pageindex = count - 1;
     }
     if (pageindex < 0) {
       pageindex = 0;
     }
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1705);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("妙手神拳");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1706);
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您现在拥有:" + ((ShenQuanBean)mylist.get(0)).getMoney() + "筹码");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您现在胜率为:" + ((ShenQuanBean)mylist.get(0)).getWin() + "胜" + ((ShenQuanBean)mylist.get(0)).getLose() + "负");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (list.size() == 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您还没有胜负记录");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     for (int i = pageindex * 10; i < pageindex * 10 + 10; i++)
     {
       if (i == list.size()) {
         break;
       }
       String time = ((ShenQuanLogBean)list.get(i)).getUpdatetime();
       time = time.split(" ")[1];
       time = time.substring(0, time.lastIndexOf(":"));
 
       int rtype = ((ShenQuanLogBean)list.get(i)).getRtype();
       int dtype = ((ShenQuanLogBean)list.get(i)).getDtype();
       int result = -1;
       String other = "";
       UserRole user = null;
       if (((ShenQuanLogBean)list.get(i)).getRoleid() == ses.getRoleid()) {
         user = TempLogic.getUserRoleBuf(((ShenQuanLogBean)list.get(i)).getDefierid());
         result = ShenQuanLogic.cq(dtype, rtype);
       } else {
         user = TempLogic.getUserRoleBuf(((ShenQuanLogBean)list.get(i)).getRoleid());
         result = ShenQuanLogic.cq(rtype, dtype);
       }
       String str = "";
       if (result == 0) {
         str = "输给" + user.getName() + " " + ((ShenQuanLogBean)list.get(i)).getWager() + "筹码";
       }
       if (result == 1) {
         str = "赢取" + user.getName() + " " + ((ShenQuanLogBean)list.get(i)).getWager() + "筹码";
       }
       if (result == 2) {
         str = "战平" + user.getName() + " " + "，返还下注" + ((ShenQuanLogBean)list.get(i)).getWager() + "筹码";
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(i + 1 + ".在" + time + str);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (pageindex > 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("上一页");
       gpibean.setAct_id(1705);
       gpibean.setP1(id);
       gpibean.setP5(pageindex - 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if ((pageindex < count - 1) && (count != 1)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("下一页");
       gpibean.setAct_id(1705);
       gpibean.setP1(id);
       gpibean.setP5(pageindex + 1);
       gpibean.setIs_NewLine(0);
       if (pageindex == 0) {
         gpibean.setIs_NewLine(1);
       }
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_shenquan_myxz(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int id = req.getP1();
     int pageindex = req.getP5();
 
     ArrayList list = ShenQuanLogic.selectMyxz(ses.getRoleid(), id);
     if (list == null) {
       list = new ArrayList();
     }
 
     ArrayList mylist = ShenQuanLogic.selectUserInfo(id, ses.getRoleid());
     if (mylist == null) {
       mylist = new ArrayList();
     }
 
     int count = list.size() / 10;
     if (list.size() % 10 > 0) {
       count++;
     }
 
     if (pageindex >= count) {
       pageindex = count - 1;
     }
     if (pageindex < 0) {
       pageindex = 0;
     }
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1706);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("妙手神拳");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1700);
 
     if (list.size() != 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您现在拥有:" + ((ShenQuanBean)mylist.get(0)).getMoney() + "筹码");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您现在胜率为:" + ((ShenQuanBean)mylist.get(0)).getWin() + "胜" + ((ShenQuanBean)mylist.get(0)).getLose() + "负");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("我的记录");
     gpibean.setAct_id(1705);
     gpibean.setP1(id);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (list.size() == 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您还没有胜负记录");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     ArrayList unloads = ShenQuanLogic.selectUnloadCount(id, ses.getRoleid());
 
     for (int i = pageindex * 10; i < pageindex * 10 + 10; i++)
     {
       if (i == list.size()) {
         break;
       }
       String time = ((ShenQuanLogBean)list.get(i)).getUpdatetime();
       time = time.split(" ")[1];
       time = time.substring(0, time.lastIndexOf(":"));
 
       String str = " 投注" + ((ShenQuanLogBean)list.get(i)).getWager() + "筹码";
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(time + str);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       if (((ShenQuanLogBean)list.get(i)).getState() == 0) {
         gpibean.setType(57);
         gpibean.setContent("撤销");
       } else {
         if (unloads.contains(Integer.valueOf(((ShenQuanLogBean)list.get(i)).getLogid())))
           gpibean.setType(53);
         else {
           gpibean.setType(56);
         }
         gpibean.setContent("查看");
       }
       gpibean.setAct_id(1710);
       gpibean.setP1(id);
       gpibean.setP2(((ShenQuanLogBean)list.get(i)).getLogid());
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     if (pageindex > 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("上一页");
       gpibean.setAct_id(1706);
       gpibean.setP1(id);
       gpibean.setP5(pageindex - 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if ((pageindex < count - 1) && (count != 1)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("下一页");
       gpibean.setAct_id(1706);
       gpibean.setP1(id);
       gpibean.setP5(pageindex + 1);
       gpibean.setIs_NewLine(0);
       if (pageindex == 0) {
         gpibean.setIs_NewLine(1);
       }
       gpPack.list.add(gpibean);
     }
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_shenquan_myxzxx(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int id = req.getP1();
     int logid = req.getP2();
 
     ArrayList mylist = ShenQuanLogic.selectUserInfo(id, ses.getRoleid());
     if (mylist == null) {
       mylist = new ArrayList();
     }
 
     ArrayList list = ShenQuanLogic.selectLogByLogid(logid);
     if (list == null) {
       list = new ArrayList();
     }
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1710);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("妙手神拳");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1706);
     gpPack.setRtn_p1(id);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您现在拥有:" + ((ShenQuanBean)mylist.get(0)).getMoney() + "筹码");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您现在胜率为:" + ((ShenQuanBean)mylist.get(0)).getWin() + "胜" + ((ShenQuanBean)mylist.get(0)).getLose() + "负");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("此次下注:" + ((ShenQuanLogBean)list.get(0)).getWager() + "筹码");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     int rtype = ((ShenQuanLogBean)list.get(0)).getRtype();
     String str1 = "";
     if (rtype == 1) {
       str1 = "石头";
     }
     if (rtype == 2) {
       str1 = "剪子";
     }
     if (rtype == 3) {
       str1 = "布 ";
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("我的出拳:" + str1);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (((ShenQuanLogBean)list.get(0)).getState() == 1)
     {
       ShenQuanLogic.updateLoaded(logid, ses.getRoleid());
 
       ArrayList otherlist = ShenQuanLogic.selectUserInfo(id, ((ShenQuanLogBean)list.get(0)).getDefierid());
       if (otherlist == null) {
         otherlist = new ArrayList();
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("挑战者:" + ((ShenQuanBean)otherlist.get(0)).getRolename() + "(" + ((ShenQuanBean)otherlist.get(0)).getWin() + "胜" + ((ShenQuanBean)otherlist.get(0)).getLose() + "负)");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       int dtype = ((ShenQuanLogBean)list.get(0)).getDtype();
       String str2 = "";
       if (dtype == 1) {
         str2 = "石头";
       }
       if (dtype == 2) {
         str2 = "剪子";
       }
       if (dtype == 3) {
         str2 = "布 ";
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("对方出拳:" + str2);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       int result = ShenQuanLogic.cq(dtype, rtype);
       String str = "";
       String str3 = "";
       if (result == 0) {
         str = "失败";
         str3 = "损失" + ((ShenQuanLogBean)list.get(0)).getWager() + "筹码";
       }
       if (result == 1) {
         str = "获胜";
         str3 = "赢得" + ((ShenQuanLogBean)list.get(0)).getWager() + "筹码";
       }
       if (result == 2) {
         str = "平局";
         str3 = "返还下注筹码" + ((ShenQuanLogBean)list.get(0)).getWager();
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("下注结果:" + str);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(str3);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("确定撤销");
       gpibean.setAct_id(1711);
       gpibean.setP1(id);
       gpibean.setP2(logid);
       gpibean.setP3(((ShenQuanLogBean)list.get(0)).getWager());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_shenquan_cx(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int id = req.getP1();
     int logid = req.getP2();
     int wager = req.getP3();
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1711);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("妙手神拳");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1706);
 
     ShenQuanLogBean sq = null;
     ArrayList list = ShenQuanLogic.selectLogByLogid(logid);
     if (list.size() < 1) {
       return 1;
     }
     sq = (ShenQuanLogBean)list.get(0);
     if (sq.getState() != 0) {
       RequestProcess.sendMsgBox(rps, "此猜拳已经被挑战,无法撤销.");
       return 1;
     }
     if (wager != sq.getWager()) {
       RequestProcess.sendMsgBox(rps, "请正常游戏,您的ID已经加入黑名单.如继续使用外挂将会封号处理");
     }
     if ((sq.getId() != ShenQuanManager.getId()) || (id != ShenQuanManager.getId())) {
       RequestProcess.sendMsgBox(rps, "由于违规操作,将回收所有筹码作为惩罚!");
       ShenQuanLogic.updateUserInfo(ShenQuanManager.getId(), ses.getRoleid(), 0, 0, -50000, 0);
       return 1;
     }
     if (ses.getRoleid() != sq.getRoleid()) {
       return 1;
     }
 
     ShenQuanLogic.updateLog(0, 0, 2, logid, ses.getRoleid());
 
     ShenQuanLogic.updateUserInfo(id, ses.getRoleid(), 0, 0, sq.getWager(), 0);
     req.setP1(id);
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestShenQuan
 * JD-Core Version:    0.6.2
 */