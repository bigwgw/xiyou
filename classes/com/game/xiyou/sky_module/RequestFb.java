 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.DialogFinishCon;
 import com.game.xiyou.bean.FbCacheBean;
 import com.game.xiyou.bean.FbCaseBean;
 import com.game.xiyou.bean.FbCasePlayerBean;
 import com.game.xiyou.bean.FbDoorBean;
 import com.game.xiyou.bean.FbFinishBean;
 import com.game.xiyou.bean.FbJoinConBean;
 import com.game.xiyou.bean.FbLostBloodBean;
 import com.game.xiyou.bean.FbMainBean;
 import com.game.xiyou.bean.FbMissionBean;
 import com.game.xiyou.bean.FbStealBean;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.MapPosBean;
 import com.game.xiyou.bean.MissionBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.NPCBean;
 import com.game.xiyou.bean.NpcDialog;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.UserInfo;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.FbDAO;
 import com.game.xiyou.db.FbLogDAO;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.db.SanGuoDAO;
 import com.game.xiyou.fight.FbManager;
 import com.game.xiyou.fight.FightBase;
 import com.game.xiyou.fight.FightLogic;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.FbAchievementLogic;
 import com.game.xiyou.logic.FbDoorLogic;
 import com.game.xiyou.logic.FbLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.Mission;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.SiteLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 import java.util.HashMap;
 import java.util.Iterator;
 import java.util.Random;
 import java.util.Set;
 
 public class RequestFb
 {
   public static int send_fb_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     ses.removeAttribute("door");
     int b = req.getP5();
     SiteBean siteb = User.getUserCurSite(ses.getSid());
     if ((siteb.getArea_id() == 9) && (b != 99)) {
       RequestProcess.sendMsgBox(rps, "您已经在副本场景，请完成副本或者退出副本后再点击.");
       return 1;
     }
     int num;
     if (b == 99) {
       try
       {
         int siteid = User.getUserCurSiteId(ses.getSid());
         ChatLogic.addAreaChat(siteid, ses.getRoleid(), "系统", User.getRoleName(ses.getSid()) + "离开了副本!");
         int site = FbLogic.selectFbCasePlayerByRid(ses.getRoleid(), 0).getSite_id();
         SanGuoDAO.updateRoleSite(ses.getRoleid(), site, site, 0);
 
         SiteLogic.setUserCurSite(ses.getSid(), site);
 
         MapPosBean posbean = SanGuoDAO.getRandPosBySiteid(site);
         int[] tpos = new int[2];
         tpos[0] = posbean.getX();
         tpos[1] = posbean.getY();
         User.setRolePosition(ses.getSid(), tpos);
 
         req.setP1(0);
         req.setP2(0);
         req.setP3(0);
         req.setP4(0);
         req.setP5(0);
         RequestProcess.send_to_site(req, rps, ses, new SiteBean());
         int cid = 0;
         if (FbManager.usermap.containsKey(Integer.valueOf(ses.getRoleid()))) {
           cid = ((FbCacheBean)FbManager.usermap.get(Integer.valueOf(ses.getRoleid()))).getCid();
         }
         int fid = 0;
         if (FbManager.usermap.containsKey(Integer.valueOf(ses.getRoleid()))) {
           fid = ((FbCacheBean)FbManager.usermap.get(Integer.valueOf(ses.getRoleid()))).getFbid();
         }
         FbManager.usermap.remove(Integer.valueOf(ses.getRoleid()));
 
         FbLogic.updatePlayerCase(ses.getRoleid(), 2, fid);
         FluctuantCache.getInstance().terminateCacheObject("selectFbCaseGoon|" + ses.getRoleid() + "|" + fid);
         FluctuantCache.getInstance().terminateCacheObject("selectRuningFb|" + ses.getRoleid());
 
         num = FbLogic.selectFbCasePlayerByCid(cid).size();
         if (num == 0) {
           FbLogic.updateFbCaseEnd(cid, 3, "", fid);
           FbManager.msg.remove(Integer.valueOf(cid));
           FbManager.msgdoor.remove(Integer.valueOf(cid));
         }
       } catch (Exception e) {
         e.printStackTrace();
       }
     }
     try
     {
       FbDAO.deleteFbCasePlayer2(ses.getRoleid());
       if (ses.getAttribute("fbsesout") != null) {
         int fbid = 0;
         if (FbManager.usermap.get(Integer.valueOf(ses.getRoleid())) != null) {
           fbid = ((FbCacheBean)FbManager.usermap.get(Integer.valueOf(ses.getRoleid()))).getFbid();
         }
         FluctuantCache.getInstance().terminateCacheObject("FbCasePlayerBean|" + ses.getAttribute("fbsesout"));
         FluctuantCache.getInstance().terminateCacheObject("selectFbCase|" + fbid);
         FluctuantCache.getInstance().terminateCacheObject("selectFbCaseGoon|" + ses.getRoleid() + "|" + fbid);
         FbManager.usermap.remove(Integer.valueOf(ses.getRoleid()));
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     }
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1800);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("副本");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setAct_id(1808);
     gpibean.setContent("副本规则");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     ArrayList list = FbLogic.selectFbPrize(ses.getRoleid());
     if (list.size() != 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setAct_id(1813);
       gpibean.setContent("领取副本奖励");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("副本开启时间:9:00-24:00");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     ArrayList fblist = FbLogic.selectFbMain();
 
     int fbid = FbLogic.selectRuningFb(ses.getRoleid());
     for (FbMainBean fb : fblist)
     {
       String fbType = FbLogic.selectFbType(fb.getType());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       if (fbid == fb.getId()) {
         gpibean.setType(75);
       }
       gpibean.setAct_id(1807);
       gpibean.setContent(fb.getLvl() + "级 " + fb.getTitle() + " " + fbType);
       gpibean.setIs_NewLine(1);
       gpibean.setP1(fb.getId());
       gpibean.setP3(fb.getPlayers_limit());
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_fb_gz(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1808);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("副本规则");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1800);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("1 进入副本要达到一定等级，每次进入要消耗体力值或一个虎符。");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("2 通过做任务和击败敌人可以累积战功，战功越高通关后奖励越好。");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("3 在副本中死掉会退出副本，可以再次花费体力或虎符重新进入。");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("4 超过限制时间后挑战副本会失败，所以开始努力闯关吧！");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("5 副本开启时间为每天9:00-24:00");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("6 每人每天可进入3次副本");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_fb_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int fbid = req.getP1();
     int b = req.getP4();
     int xh = req.getP5();
     int fbnum = 0;
     ses.removeAttribute("fbd");
 
     if (b == -9) {
       FbLogic.updateFbPrize(ses.getRoleid());
       req.setP4(0);
     }
     if (fbid == 2) {
       fbnum = FbLogic.selectFightNumByFbid(1, ses.getRoleid());
       if (fbnum < 3) {
         RequestProcess.sendMsgBox(rps, "进入白骨夫人副本需完成黄风阻怪副本3次");
         return 2;
       }
     }
 
     if (fbid == 3) {
       fbnum = FbLogic.selectFightNumByFbid(2, ses.getRoleid());
       if (fbnum < 3) {
         RequestProcess.sendMsgBox(rps, "进入黑熊精副本需完成白骨夫人副本3次");
         return 2;
       }
     }
 
     if (fbid == 4) {
       fbnum = FbLogic.selectFightNumByFbid(3, ses.getRoleid());
       if (fbnum < 3) {
         RequestProcess.sendMsgBox(rps, "进入金角银角副本需完成黑熊精副本3次");
         return 2;
       }
     }
 
     if (fbid == 5) {
       fbnum = FbLogic.selectFightNumByFbid(4, ses.getRoleid());
       if (fbnum < 3) {
         RequestProcess.sendMsgBox(rps, "进入圣婴大王副本需完成金角银角副本3次");
         return 2;
       }
     }
 
     int num = FbLogic.selectFbJoinNumToday(ses.getRoleid());
     FbCaseBean fbc = FbLogic.selectFbCaseGoon(ses.getRoleid(), -1);
     if ((num >= 3) && (fbc == null)) {
       RequestProcess.sendMsgBox(rps, "今日已经进入3次副本,不能再进入");
       return 2;
     }
 
     ArrayList li = FbLogic.selectFbPrize(ses.getRoleid());
     if (li.size() != 0) {
       RequestProcess.sendMsgBox_Sel_Type3(rps, "您有奖励未领，是否放弃奖励进入队伍列表?", "进入", 1807, fbid, 0, 0, -9, xh, 
         "返回", 1800, 0, 0, 0, 0, 0);
     }
 
     FbMainBean fb = FbLogic.selectFbMainByFbid(fbid);
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1807);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("副本:" + fb.getTitle());
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1800);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     FbJoinConBean fbjc = FbLogic.selectFbJoinCon(fbid);
 
     if ((num < 3) && (SanGuoUtil.HOUR >= 9)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setAct_id(1801);
       gpibean.setContent("队伍列表");
       gpibean.setIs_NewLine(1);
       gpibean.setP1(fbid);
       gpibean.setP4(xh);
       gpPack.list.add(gpibean);
     }
     if ((fbc != null) && (fbc.getFbid() == fbid)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setAct_id(1811);
       gpibean.setContent("继续副本");
       gpibean.setIs_NewLine(0);
       gpibean.setP1(fbid);
       gpibean.setP2(fbc.getCid());
       gpibean.setP4(xh);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setAct_id(1807);
     if (xh == 0)
       gpibean.setContent("优先消耗体力");
     else {
       gpibean.setContent("优先消耗虎符");
     }
     gpibean.setIs_NewLine(1);
     gpibean.setP1(fbid);
     if (xh == 0)
       gpibean.setP5(1);
     else {
       gpibean.setP5(0);
     }
     gpPack.list.add(gpibean);
 
     if (fbjc.getContype() == 2) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("需求:" + fb.getLvl() + "级以上，消耗" + fbjc.getCon_num() + "体力或虎符1个");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("副本人数:1~" + fb.getPlayers_limit() + "人");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     FbFinishBean ff = FbLogic.selectFbBossList(fbid);
     String names = ff.getName();
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("BOSS:" + names);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("限制时间:" + fb.getTime_limit() + "分钟");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     ArrayList list = FbLogic.selectAllFbPrizeType(fbid);
     int[][] prize_type = new int[3][2];
     for (int i = 0; i < list.size(); i++) {
       int p_mix = 0;
       int p_max = 0;
       if (((FbFinishBean)list.get(i)).getPrize_goods_num().split("-").length == 2) {
         p_mix = Integer.parseInt(((FbFinishBean)list.get(i)).getPrize_goods_num().split("-")[0]);
         p_max = Integer.parseInt(((FbFinishBean)list.get(i)).getPrize_goods_num().split("-")[1]);
       } else {
         p_mix = Integer.parseInt(((FbFinishBean)list.get(i)).getPrize_goods_num());
         p_max = p_mix;
       }
 
       if ((prize_type[(((FbFinishBean)list.get(i)).getLvl() - 1)][0] > p_mix) || 
         (prize_type[(((FbFinishBean)list.get(i)).getLvl() - 1)][0] == 0)) {
         prize_type[(((FbFinishBean)list.get(i)).getLvl() - 1)][0] = p_mix;
       }
       if (prize_type[(((FbFinishBean)list.get(i)).getLvl() - 1)][1] < p_max) {
         prize_type[(((FbFinishBean)list.get(i)).getLvl() - 1)][1] = p_max;
       }
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("副本奖励");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     for (int i = 0; i < 3; i++) {
       String str = "第" + (i + 1) + "名奖励" + (prize_type[i][0] == prize_type[i][1] ? Integer.valueOf(prize_type[i][0]) : new StringBuilder(String.valueOf(prize_type[i][0])).append("-").append(prize_type[i][1]).toString());
 
       switch (((FbFinishBean)list.get(i)).getType()) {
       case 1:
         str = str + "银两";
         break;
       case 2:
         str = str + "金砖";
         break;
       case 3:
         str = str + "倍经验";
         break;
       case 4:
         str = str + "级矿石";
         break;
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(str);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_fb_room(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     ses.removeAttribute("fbsx");
     ses.removeAttribute("fbd");
     int fbid = req.getP1();
     int cid = req.getP2();
     int xh = req.getP4();
     int pageindex = req.getP5();
 
     if (pageindex < 0) {
       pageindex = 0;
     }
 
     if (cid != 0) {
       FbLogic.deleteFbCasePlayer(cid, ses.getRoleid());
       FluctuantCache.getInstance().terminateCacheObject("selectRuningFb|" + ses.getRoleid());
       FluctuantCache.getInstance().terminateCacheObject("FbCasePlayerBean|" + cid);
       FluctuantCache.getInstance().terminateCacheObject("selectFbCase|" + fbid);
       FluctuantCache.getInstance().terminateCacheObject("selectFbCPList|" + cid);
       int num = FbLogic.selectFbCasePlayer(cid).size();
       if (num == 0) {
         FbLogic.deleteFbCase(cid, fbid);
         FbManager.msg.remove(Integer.valueOf(cid));
         FbManager.msgdoor.remove(Integer.valueOf(cid));
       }
       ses.removeAttribute("fbsesout");
     }
 
     FbMainBean f = FbLogic.selectFbMainByFbid(fbid);
 
     UserRole u = User.getUserManagerCache(ses.getSid()).getUserRole();
     if ((u.getLvl() < f.getLvl()) && (User.getTransformTimes(u.getRoletype()) == 0)) {
       RequestProcess.sendMsgBox(rps, f.getLvl() + "级以上才能进入该副本");
       req.setP1(fbid);
       req.setP5(xh);
       return 2;
     }
 
     FbJoinConBean fb = FbLogic.selectFbJoinCon(fbid);
     if (fb != null) {
       switch (fb.getContype()) {
       case 2:
         MyGoodsBean mygoods = Goods_Logic.getMyGoods(ses.getRoleid(), fb.getCon_id());
         if ((u.getSinew() < fb.getCon_num()) && (mygoods == null)) {
           RequestProcess.sendMsgBox_Sel(rps, "体力值不足，请补充体力值或购买虎符。", "补充体力", 1120, 0, 0, 0, 0, 0);
           return 1;
         }
         break;
       case 3:
         if (SanGuoLogic.getKillNpcNum(ses.getRoleid(), fb.getCon_id()) < fb.getCon_num()) {
           RequestProcess.sendMsgBox(rps, "未满足进入副本条件!");
           req.setP1(fbid);
           req.setP5(xh);
           return 2;
         }
         break;
       }
 
     }
 
     FbCaseBean fbcgn = FbLogic.selectFbCaseGoon(ses.getRoleid(), -1);
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1801);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("副本队伍列表");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1800);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setAct_id(1803);
     if (fbcgn != null) {
       gpibean.setAct_id(1812);
     }
     gpibean.setContent("创建队伍");
     gpibean.setIs_NewLine(1);
     gpibean.setP1(fbid);
     gpibean.setP4(xh);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setAct_id(1801);
     gpibean.setContent("刷新列表");
     gpibean.setIs_NewLine(0);
     gpibean.setP1(fbid);
     gpibean.setP4(xh);
     gpibean.setP5(pageindex);
     gpPack.list.add(gpibean);
 
     ArrayList list = FbLogic.selectFbCase(fbid);
 
     for (int j = pageindex * 5; j < list.size(); j++) {
       FbCaseBean fbc = (FbCaseBean)list.get(j);
       gpibean = new GLN_Page_Item_Bean();
       int l = fbc.getLvl();
       if ((fbc.getNum() < f.getPlayers_limit()) || (fbc.getStatus() == 0)) {
         gpibean.setType(78);
         gpibean.setAct_id(1802);
         if ((fbc.getPwd() != null) && (!fbc.getPwd().trim().equals("null")) && (!fbc.getPwd().trim().equals(""))) {
           gpibean.setAct_id(1810);
         }
         if (fbcgn != null) {
           gpibean.setAct_id(1812);
         }
 
         gpibean.setP1(fbid);
         gpibean.setP2(fbc.getCid());
         gpibean.setP4(xh);
 
         if (l < f.getLvl())
           l = f.getLvl();
       }
       else {
         gpibean.setType(10);
       }
 
       gpibean.setContent(j + 1 + "." + fbc.getRoomName() + " (" + l + "级)");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String p = "";
       if ((fbc.getPwd() != null) && (!fbc.getPwd().trim().equals("null")) && (!fbc.getPwd().trim().equals(""))) {
         p = "密";
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("人数" + fbc.getNum() + "/" + f.getPlayers_limit() + " ");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent(p + " ");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       if (fbc.getStatus() == 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("已开始");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       if (j + 1 == pageindex * 5 + 5)
       {
         break;
       }
     }
 
     if (list.size() > 5) {
       if (pageindex > 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setAct_id(1801);
         gpibean.setContent("上一页");
         gpibean.setIs_NewLine(1);
         gpibean.setP1(fbid);
         gpibean.setP2(cid);
         gpibean.setP4(xh);
         gpibean.setP5(pageindex - 1);
         gpPack.list.add(gpibean);
       }
 
       if (list.size() > pageindex * 5 + 5) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setAct_id(1801);
         gpibean.setContent("下一页");
         gpibean.setIs_NewLine(0);
         if (pageindex == 0) {
           gpibean.setIs_NewLine(1);
         }
         gpibean.setP1(fbid);
         gpibean.setP2(cid);
         gpibean.setP4(xh);
         gpibean.setP5(pageindex + 1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_fb_mm(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int fbid = req.getP1();
     int cid = req.getP2();
     int xh = req.getP4();
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1810);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("输入密码");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1801);
 
     gpPack.setRtn_p1(fbid);
     gpPack.setRtn_p2(cid);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(xh);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("密码:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
     gpibean.setContent("");
     gpibean.setP1(10);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setAct_id(1802);
     gpibean.setContent("确定");
     gpibean.setIs_NewLine(1);
     gpibean.setP1(fbid);
     gpibean.setP2(cid);
     gpibean.setP4(xh);
     gpibean.setP5(99);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_fb_infogoon(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int fbid = req.getP1();
     int cid = req.getP2();
     int xh = req.getP4();
 
     FbMainBean fb = FbLogic.selectFbMainByFbid(fbid);
 
     FbCaseBean fbc = (FbCaseBean)FbManager.fightcase.get(Integer.valueOf(cid));
     if (fbc == null) {
       RequestProcess.sendMsgBox(rps, "该副本任务已完成或已失败!");
       req.setP1(fbid);
       req.setP2(cid);
       req.setP4(xh);
       req.setP5(0);
       return 2;
     }
     long end = Long.parseLong(fbc.getEndtime());
     long c = end - System.currentTimeMillis();
     int m = (int)(c / 60000L);
     int s = (int)(c / 1000L % 60L);
 
     if (m < 0) {
       m = 0;
     }
     if (s < 0) {
       s = 0;
     }
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1814);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle(fb.getTitle());
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1801);
 
     gpPack.setRtn_p1(fbid);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(xh);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("副本剩余时间:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(m + "分" + s + "秒");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setAct_id(1814);
     gpibean.setContent("刷新");
     gpibean.setIs_NewLine(0);
     gpibean.setP1(fbid);
     gpibean.setP2(cid);
     gpibean.setP4(xh);
     gpibean.setP5(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setAct_id(1811);
     gpibean.setContent("返回副本");
     gpibean.setIs_NewLine(1);
     gpibean.setP1(fbid);
     gpibean.setP2(cid);
     gpibean.setP4(xh);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("当前队伍情况:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     ArrayList list = FbLogic.selectFbCasePlayerByCid(cid);
     for (int i = 0; i < list.size(); i++) {
       UserRole u = TempLogic.getUserRoleBuf(((Integer)list.get(i)).intValue());
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       if (i == 0)
         gpibean.setContent("队长 " + u.getName() + " (" + u.getLvl() + "级)");
       else {
         gpibean.setContent("队员 " + u.getName() + " (" + u.getLvl() + "级)");
       }
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("重新进入副本会按照你的设定消耗体力值或虎符，进入后将继承之前累计的战功。");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_fb_goon(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int fbid = req.getP1();
     int cid = req.getP2();
     int xh = req.getP4();
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1811);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("继续副本");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1801);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (User.isFight(ses.getSid())) {
       RequestProcess.sendMsgBox(rps, "您有一场战斗进行中,无法继续副本");
       return 1;
     }
     int joinnum = FbLogic.selectFbJoinNumToday(ses.getRoleid());
     if (joinnum > 3) {
       RequestProcess.sendMsgBox(rps, "您本日参加副本次数已经达到三次");
       return 1;
     }
 
     FbCaseBean f = (FbCaseBean)FbManager.fightcase.get(Integer.valueOf(cid));
     if (f == null) {
       RequestProcess.sendMsgBox(rps, "该副本任务已完成或已失败!");
       req.setP1(fbid);
       req.setP5(0);
       return 2;
     }
 
     long end = Long.parseLong(f.getEndtime());
     long c = end - System.currentTimeMillis();
 
     if (c <= 0L) {
       RequestProcess.sendMsgBox(rps, "该副本任务已完成或已失败!");
 
       req.setP1(fbid);
       req.setP5(0);
       return 2;
     }
 
     FbJoinConBean fbjc = FbLogic.selectFbJoinCon(fbid);
     UserRole u = User.getUserManagerCache(req.getSid()).getUserRole();
     if (fbjc != null)
     {
       switch (fbjc.getContype()) {
       case 2:
         MyGoodsBean mygoods = Goods_Logic.getMyGoods(ses.getRoleid(), fbjc.getCon_id());
         if ((u.getSinew() < fbjc.getCon_num()) && (mygoods == null)) {
           RequestProcess.sendMsgBox_Sel(rps, "体力值不足，请补充体力值或购买虎符。", "补充体力", 1120, 0, 0, 0, 0, 0);
           return 1;
         }
         break;
       }
 
       switch (fbjc.getContype()) {
       case 2:
         boolean b1 = false;
         boolean b2 = false;
         if (fbjc.getRecover() == 1) {
           if (u.getSinew() >= fbjc.getCon_num()) {
             b1 = true;
           }
 
           MyGoodsBean mygoods = Goods_Logic.getMyGoods(ses.getRoleid(), fbjc.getCon_id());
           if (mygoods != null) {
             b2 = true;
           }
 
           if ((b1) && (!b2) && (xh == 1)) {
             RequestProcess.sendMsgBox_Sel_Type3(rps, "您身上的虎符数量不足，是否选择消耗" + fbjc.getCon_num() + 
               "点体力值进入?", "返回", 1807, fbid, 0, 0, 0, 1, "进入", 1811, fbid, cid, 0, 0, 0);
             return 1;
           }
 
           if ((!b1) && (b2) && (xh == 0))
           {
             RequestProcess.sendMsgBox_Sel_Type3(rps, "您身上的体力值数量不足，是否选择消耗虎符进入?", "返回", 1807, fbid, 0, 0, 0, 0, 
               "进入", 1811, fbid, cid, 0, 1, 0);
             return 1;
           }
 
           if ((b1) && (xh == 0)) {
             RoleDAO.do_add_sinew(ses.getRoleid(), -fbjc.getCon_num());
             FluctuantCache.getInstance().terminateCacheObject("SGgetUserRoleBuf|" + ses.getRoleid());
             User.reloadUserRole(ses.getRoleid());
             RequestProcess.sendMsgBox(rps, "副本已开始，扣除" + fbjc.getCon_num() + "点体力");
           }
           if ((b2) && (xh == 1)) {
             Goods_Logic.userAddGoods(ses.getRoleid(), mygoods.getId(), -1, 112);
             RequestProcess.sendMsgBox(rps, "副本已开始，扣除1个虎符");
           }
         }
 
         break;
       case 3:
         if ((SanGuoLogic.getKillNpcNum(ses.getRoleid(), fbjc.getCon_id()) < fbjc.getCon_num()) && 
           (fbjc.getRecover() == 1)) {
           SanGuoLogic.descreatePlayerKillNpcNum(ses.getRoleid(), fbjc.getCon_id(), fbjc.getCon_num());
         }
         break;
       }
     }
 
     FbCaseBean fbc = FbLogic.selectFbCaseGoon(ses.getRoleid(), fbid);
     FbLogic.updateFbCasePlayerGoon(fbc.getCid(), ses.getRoleid(), 0, fbid);
 
     FbCacheBean ca = new FbCacheBean();
     ca.setCid(fbc.getCid());
     ca.setFbid(fbid);
     ca.setRid(ses.getRoleid());
 
     FbManager.usermap.put(Integer.valueOf(ses.getRoleid()), ca);
 
     FbMainBean fb = FbLogic.selectFbMainByFbid(fbid);
     SanGuoLogic.insertRoleSiteLog(ses.getRoleid(), 
       fb.getSite_id(), 
       User.getUserCurSiteId(ses.getSid()), User.getUserCurSiteId(ses.getSid()));
     SiteLogic.setUserCurSite(ses.getSid(), fb.getSite_id());
 
     int[] tpos = new int[2];
     tpos[0] = fb.getX();
     tpos[1] = fb.getY();
     User.setRolePosition(ses.getSid(), tpos);
     req.setP1(0);
     req.setP2(0);
     req.setP3(0);
     req.setP4(0);
     req.setP5(0);
     RequestProcess.send_to_site(req, rps, ses, new SiteBean());
 
     return 1;
   }
 
   public static int send_fb_closecase(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int fbid = req.getP1();
     int xh = req.getP4();
     int type = req.getP5();
 
     if (type == 1) {
       FbCasePlayerBean fb = FbDAO.selectFbCasePlayerByRid(ses.getRoleid(), 2);
 
       FbLogic.updateFbCasePlayerCloseCase(ses.getRoleid(), fbid);
       if (fb != null) {
         int num = FbDAO.selectFbCasePlayer2(fb.getCid()).size();
         if (num == 0) {
           FbLogic.updateFbCaseEnd(fb.getCid(), 3, "", fb.getFid());
           FbManager.msg.remove(Integer.valueOf(fb.getCid()));
           FbManager.msgdoor.remove(Integer.valueOf(fb.getCid()));
           FluctuantCache.getInstance().terminateCacheObject("selectFbCaseGoon|" + ses.getRoleid() + "|" + fb.getFid());
         }
       }
 
       req.setP1(fbid);
       req.setP4(xh);
       req.setP5(0);
       send_fb_room(req, rps, ses);
       return 1;
     }
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1812);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("继续副本");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1801);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     RequestProcess.sendMsgBox_Sel_Type3(rps, "有未完成副本进度，是否删除?", "删除", 1812, fbid, 0, 0, xh, 1, "返回", 1801, fbid, 0, 0, xh, 0);
     return 1;
   }
 
   public static int send_fb_joinroom(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int fbid = req.getP1();
     int cid = req.getP2();
     int d = req.getP3();
     int xh = req.getP4();
     int b = req.getP5();
 
     int joinnum = FbLogic.selectFbJoinNumToday(ses.getRoleid());
     if (joinnum > 3) {
       RequestProcess.sendMsgBox(rps, "您本日参加副本次数已经达到三次");
       return 1;
     }
 
     FbCaseBean fbc = FbLogic.selectFbCaseByCid(cid, 0);
 
     if (fbc == null) {
       RequestProcess.sendMsgBox(rps, "该队伍可能已经开始或解散，请重新选择!");
       req.setP1(fbid);
       req.setP3(0);
       req.setP4(xh);
       req.setP5(0);
       return 2;
     }
 
     if (b == 99) {
       String str = req.getP_str1();
       if (!fbc.getPwd().trim().equals(str)) {
         req.setP1(fbid);
         req.setP3(0);
         req.setP4(xh);
         req.setP5(0);
         RequestProcess.sendMsgBox(rps, "密码输入错误");
         return 2;
       }
 
     }
 
     FbMainBean fb = FbLogic.selectFbMainByFbid(fbid);
 
     UserRole user = TempLogic.getUserRoleBuf(ses.getRoleid());
     if ((fbc.getLvl() > user.getLvl()) && (b != 50) && (User.getTransformTimes(user.getRoletype()) == 0)) {
       RequestProcess.sendMsgBox(rps, fbc.getLvl() + "级以上才能加入该队伍");
       req.setP1(fbid);
       req.setP3(0);
       req.setP4(xh);
       return 2;
     }
 
     ArrayList list = FbLogic.selectFbCasePlayer(cid);
 
     if (list.size() >= fb.getPlayers_limit()) {
       RequestProcess.sendMsgBox(rps, "该队伍已满，请重新选择队伍!");
       req.setP1(fbid);
       req.setP3(0);
       req.setP4(xh);
       return 2;
     }
     int FBcount = FbLogic.selectFbJoinNumToday(ses.getRoleid());
     if (FBcount >= 3) {
       RequestProcess.sendMsgBox(rps, "对方今日已经进入3次副本,无法邀请");
       req.setP1(0);
       req.setP2(0);
       req.setP3(0);
       req.setP4(0);
       req.setP5(0);
       return 3;
     }
     if (d == -1) {
       FbCasePlayerBean fbp = FbDAO.selectFbCasePlayerByRid(ses.getRoleid(), 2);
 
       FbLogic.updateFbCasePlayerCloseCase(ses.getRoleid(), fbid);
       if (fbp != null) {
         int num = FbDAO.selectFbCasePlayer2(fbp.getCid()).size();
         if (num == 0) {
           FbLogic.updateFbCaseEnd(fbp.getCid(), 3, "", fbp.getFid());
           FbManager.msg.remove(Integer.valueOf(fbp.getCid()));
           FbManager.msgdoor.remove(Integer.valueOf(fbp.getCid()));
           FluctuantCache.getInstance().terminateCacheObject("selectFbCaseGoon|" + ses.getRoleid() + "|" + fbp.getFid());
         }
       }
       req.setP3(0);
     }
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1802);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("加入副本");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1801);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     FbCasePlayerBean fbplayer = new FbCasePlayerBean();
     fbplayer.setCid(cid);
     fbplayer.setFid(fbid);
     fbplayer.setRid(ses.getRoleid());
     fbplayer.setRname(TempLogic.getUserRoleBuf(ses.getRoleid()).getName());
     int siteid = User.getUserCurSiteId(ses.getSid());
     fbplayer.setSite_id(siteid);
 
     if (!list.contains(Integer.valueOf(ses.getRoleid())))
     {
       FbLogic.insertFbCasePlayer(fbplayer);
       FluctuantCache.getInstance().terminateCacheObject("FbCasePlayerBean|" + cid);
       FluctuantCache.getInstance().terminateCacheObject("selectFbCase|" + fbid);
     }
 
     req.setP1(fbid);
     req.setP2(cid);
     req.setP4(xh);
     req.setP5(0);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_fb_createroom(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int fbid = req.getP1();
     int xh = req.getP4();
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1803);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("新建队伍");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1801);
 
     gpPack.setRtn_p1(fbid);
     gpPack.setRtn_p4(xh);
     gpPack.setRtn_p5(0);
 
     FbJoinConBean fbjc = FbLogic.selectFbJoinCon(fbid);
     MyGoodsBean mygoods = Goods_Logic.getMyGoods(ses.getRoleid(), fbjc.getCon_id());
 
     UserRole user = TempLogic.getUserRoleBuf(ses.getRoleid());
     if ((user.getSinew() < fbjc.getCon_num()) && (mygoods == null)) {
       RequestProcess.sendMsgBox_Sel(rps, "体力值不足，请补充体力值或购买虎符。", "补充体力", 1120, 0, 0, 0, 0, 0);
       FluctuantCache.getInstance().terminateCacheObject("SGgetUserRoleBuf|" + ses.getRoleid());
       return 1;
     }
 
     FbMainBean fb = FbLogic.selectFbMainByFbid(fbid);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(fb.getTitle());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("队伍名称:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(30);
     gpibean.setContent(user.getName() + "的队伍");
     gpibean.setP1(10);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("(限10个字以内)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("进入等级限制:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
     gpibean.setContent("");
     gpibean.setP1(3);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("队伍密码:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
     gpibean.setContent("");
     gpibean.setP1(10);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(8);
     gpibean.setContent("(限8个数字以内)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setAct_id(1809);
     gpibean.setContent("确定");
     gpibean.setIs_NewLine(1);
     gpibean.setP1(fbid);
     gpibean.setP3(xh);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_fb_roominsert(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     String str1 = req.getP_str1();
     String str2 = req.getP_str2();
     String str3 = req.getP_str3();
     int fbid = req.getP1();
     int xh = req.getP3();
 
     UserRole user = TempLogic.getUserRoleBuf(ses.getRoleid());
 
     FbMainBean fb = FbLogic.selectFbMainByFbid(fbid);
     if ((str1 == null) || (str1.equals("")))
       str1 = user.getName() + "的队伍";
     else if (!SanGuoUtil.checkStringIsChinaese(str1)) {
       str1 = user.getName() + "的队伍";
     }
     if ((str2 == null) || (str2.equals(""))) {
       str2 = fb.getLvl();
     }
     if (str3 == null) {
       str3 = "";
     }
 
     FbCaseBean fbc = new FbCaseBean();
     fbc.setFbid(fbid);
     fbc.setRoomName(str1);
     fbc.setLvl(Integer.parseInt(str2));
     fbc.setPwd(str3);
 
     int cid = FbLogic.insertFbCase(fbc);
 
     FbCasePlayerBean player = new FbCasePlayerBean();
     player.setCid(cid);
     player.setFid(fbid);
     player.setRid(ses.getRoleid());
     player.setRname(user.getName());
     player.setSite_id(User.getUserCurSiteId(ses.getSid()));
     FbLogic.insertFbCasePlayer(player);
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1809);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("新建队伍");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1801);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     req.setP1(fbid);
     req.setP2(cid);
     req.setP4(xh);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_fb_roominfo(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int fbid = req.getP1();
     int cid = req.getP2();
     int xh = req.getP4();
     int rid = req.getP5();
 
     ses.setAttribute("fbsx", fbid + "/" + cid + "/" + xh + "/" + rid);
 
     int st = FbLogic.fbIsopen(cid);
     if (st > 0) {
       for (int i = 0; i < FbManager.getKeyIds().size(); i++) {
         Goods_Logic.userAddGoods(ses.getRoleid(), ((Integer)FbManager.getKeyIds().get(i)).intValue(), -1, 112);
       }
 
       FbJoinConBean fbjc = FbLogic.selectFbJoinCon(fbid);
 
       if (fbjc != null) {
         UserRole u = TempLogic.getUserRoleBuf(ses.getRoleid());
         int joinnum = FbLogic.selectFbJoinNumToday(ses.getRoleid());
         if (joinnum > 3) {
           RequestProcess.sendMsgBox(rps, "您本日参加副本次数已经达到三次");
           return 1;
         }
 
         switch (fbjc.getContype()) {
         case 2:
           boolean b1 = false;
           boolean b2 = false;
           if (fbjc.getRecover() == 1) {
             if (u.getSinew() >= fbjc.getCon_num()) {
               b1 = true;
             }
 
             MyGoodsBean mygoods = Goods_Logic.getMyGoods(ses.getRoleid(), fbjc.getCon_id());
             if (mygoods != null) {
               b2 = true;
             }
 
             if ((b1) && (!b2) && (xh == 1)) {
               RequestProcess.sendMsgBox_Sel_Type3(rps, "您身上的虎符数量不足，是否选择消耗" + fbjc.getCon_num() + 
                 "点体力值进入?", "返回", 1801, fbid, cid, 0, 1, 0, "进入", 1804, fbid, cid, 0, 0, 0);
               return 1;
             }
 
             if ((!b1) && (b2) && (xh == 0))
             {
               RequestProcess.sendMsgBox_Sel_Type3(rps, "您身上的体力值数量不足，是否选择消耗虎符进入?", "返回", 1801, fbid, cid, 0, 0, 0, 
                 "进入", 1804, fbid, cid, 0, 1, 0);
               return 1;
             }
 
             if ((b1) && (xh == 0)) {
               RoleDAO.do_add_sinew(ses.getRoleid(), -fbjc.getCon_num());
               FluctuantCache.getInstance().terminateCacheObject("SGgetUserRoleBuf|" + ses.getRoleid());
               User.reloadUserRole(ses.getRoleid());
               RequestProcess.sendMsgBox(rps, "副本已开始，扣除" + fbjc.getCon_num() + "点体力");
             }
             if ((b2) && (xh == 1)) {
               Goods_Logic.userAddGoods(ses.getRoleid(), mygoods.getId(), -1, 112);
               RequestProcess.sendMsgBox(rps, "副本已开始，扣除1个虎符");
             }
             ses.removeAttribute("fbsx");
           }
 
           break;
         case 3:
           if ((SanGuoLogic.getKillNpcNum(ses.getRoleid(), fbjc.getCon_id()) < fbjc.getCon_num()) && 
             (fbjc.getRecover() == 1)) {
             SanGuoLogic.descreatePlayerKillNpcNum(ses.getRoleid(), fbjc.getCon_id(), fbjc.getCon_num());
           }
           break;
         }
       }
       FbCacheBean ca = new FbCacheBean();
       ca.setCid(cid);
       ca.setFbid(fbid);
       ca.setRid(ses.getRoleid());
       FbManager.usermap.put(Integer.valueOf(ses.getRoleid()), ca);
 
       FbMainBean fb = FbLogic.selectFbMainByFbid(fbid);
 
       SanGuoLogic.insertRoleSiteLog(ses.getRoleid(), 
         fb.getSite_id(), 
         User.getUserCurSiteId(ses.getSid()), User.getUserCurSiteId(ses.getSid()));
       SiteLogic.setUserCurSite(ses.getSid(), fb.getSite_id());
 
       req.setP1(0);
       req.setP2(0);
       req.setP3(0);
       req.setP4(0);
       req.setP5(0);
       RequestProcess.send_to_site(req, rps, ses, new SiteBean());
       return 3;
     }
 
     if (rid != 0) {
       FbLogic.deleteFbCasePlayer(cid, rid);
       FluctuantCache.getInstance().terminateCacheObject("FbCasePlayerBean|" + cid);
       Session s = Session.getSession(rid);
       s.setAttribute("fbkickout", Integer.valueOf(cid));
     }
 
     ArrayList list = FbLogic.selectFbCasePlayer(cid);
 
     if ((ses.getAttribute("fbkickout") != null) && 
       (Integer.parseInt(ses.getAttribute("fbkickout")) == cid)) {
       ses.removeAttribute("fbkickout");
       ses.removeAttribute("fbsesout");
       RequestProcess.sendMsgBox(rps, "您已被踢出队伍!");
       req.setP1(fbid);
       req.setP4(xh);
       req.setP5(0);
       send_fb_room(req, rps, ses);
       return 2;
     }
 
     ses.setAttribute("fbsesout", Integer.valueOf(cid));
 
     FbMainBean fb = FbLogic.selectFbMainByFbid(fbid);
 
     FbCaseBean fbc = FbLogic.selectFbCaseByCid(cid, 0);
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1542);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle(fb.getTitle());
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1819);
 
     gpPack.setRtn_p1(fbid);
     gpPack.setRtn_p2(cid);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(xh);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(fbc.getRoomName());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("组队成员");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setAct_id(1804);
     gpibean.setContent("刷新");
     gpibean.setIs_NewLine(0);
     gpibean.setP1(fbid);
     gpibean.setP2(cid);
     gpibean.setP4(xh);
     gpPack.list.add(gpibean);
 
     if (ses.getRoleid() == ((Integer)list.get(0)).intValue()) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setAct_id(1805);
       gpibean.setContent("进入副本");
       gpibean.setIs_NewLine(0);
       gpibean.setP1(fbid);
       gpibean.setP2(cid);
       gpibean.setP3(xh);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setAct_id(1823);
       gpibean.setContent("邀请好友");
       gpibean.setIs_NewLine(1);
       gpibean.setP1(fbid);
       gpibean.setP2(cid);
       gpibean.setP3(xh);
       gpPack.list.add(gpibean);
     }
 
     for (int i = 0; i < fb.getPlayers_limit(); i++)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       if (i == 0)
         gpibean.setContent("队长");
       else {
         gpibean.setContent("队员");
       }
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       if (i < list.size()) {
         UserRole user = TempLogic.getUserRoleBuf(((Integer)list.get(i)).intValue());
         gpibean.setContent(user.getName() + "(" + user.getLvl() + "级)");
       } else {
         gpibean.setContent("(空)");
       }
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       if ((ses.getRoleid() == ((Integer)list.get(0)).intValue()) && (i != 0) && (i < list.size())) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setAct_id(1804);
         gpibean.setContent("踢出");
         gpibean.setIs_NewLine(0);
         gpibean.setP1(fbid);
         gpibean.setP2(cid);
         gpibean.setP4(xh);
         gpibean.setP5(((Integer)list.get(i)).intValue());
         gpPack.list.add(gpibean);
       }
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_fb_start(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int fbid = req.getP1();
     int cid = req.getP2();
     int xh = req.getP3();
 
     FbMainBean fb = FbLogic.selectFbMainByFbid(fbid);
 
     for (int i = 0; i < FbManager.getKeyIds().size(); i++) {
       Goods_Logic.userAddGoods(ses.getRoleid(), ((Integer)FbManager.getKeyIds().get(i)).intValue(), -1, 112);
     }
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1805);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("副本");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1801);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = FbLogic.selectFbCasePlayer(cid);
     if ((list == null) || (list.size() > fb.getPlayers_limit()) || (list.size() == 0)) {
       RequestProcess.sendMsgBox(rps, "参加人数错误!");
       req.setP1(fbid);
       req.setP2(cid);
       req.setP4(xh);
       return 2;
     }
     Session playerses;
     for (Iterator localIterator = list.iterator(); localIterator.hasNext(); ) { int rid = ((Integer)localIterator.next()).intValue();
       playerses = Session.getSession(rid);
       if (User.isFight(playerses.getSid())) {
         RequestProcess.sendMsgBox(rps, User.getRoleName(playerses.getSid()) + "正在战斗中,无法开始副本.");
         return 1;
       }
       int num = FbLogic.selectFbJoinNumToday(rid);
       if (num >= 3) {
         RequestProcess.sendMsgBox(rps, User.getRoleName(playerses.getSid()) + "今日已经进入3次副本,无法开始副本.");
         return 1;
       }
 
     }
 
     FbJoinConBean fbjc = FbLogic.selectFbJoinCon(fbid);
     if (fbjc != null)
     {
       for (playerses = list.iterator(); playerses.hasNext(); ) { int rid = ((Integer)playerses.next()).intValue();
 
         SanGuoLogic.insertRoleSiteLog(rid, 
           fb.getSite_id(), 
           User.getUserCurSiteId(ses.getSid()), User.getUserCurSiteId(ses.getSid()));
         Session ses_r = Session.getSession(rid);
         SiteLogic.setUserCurSite(ses_r.getSid(), fb.getSite_id());
       }
       UserRole u = TempLogic.getUserRoleBuf(ses.getRoleid());
       switch (fbjc.getContype()) {
       case 2:
         boolean b1 = false;
         boolean b2 = false;
         if (fbjc.getRecover() == 1) {
           if (u.getSinew() >= fbjc.getCon_num()) {
             b1 = true;
           }
           MyGoodsBean mygoods = Goods_Logic.getMyGoods(ses.getRoleid(), fbjc.getCon_id());
           if (mygoods != null) {
             b2 = true;
           }
           if ((b1) && (!b2) && (xh == 1)) {
             RequestProcess.sendMsgBox_Sel_Type3(rps, "您身上的虎符数量不足，是否选择消耗" + fbjc.getCon_num() + 
               "点体力值进入?", "返回", 1801, fbid, cid, 0, 1, 0, "进入", 1805, fbid, cid, 0, 0, 0);
             return 1;
           }
 
           if ((!b1) && (b2) && (xh == 0))
           {
             RequestProcess.sendMsgBox_Sel_Type3(rps, "您身上的体力值数量不足，是否选择消耗虎符进入?", "返回", 1801, fbid, cid, 0, 0, 0, 
               "进入", 1805, fbid, cid, 1, 0, 0);
             return 1;
           }
 
           if ((b1) && (xh == 0)) {
             RoleDAO.do_add_sinew(ses.getRoleid(), -fbjc.getCon_num());
             FluctuantCache.getInstance().terminateCacheObject("SGgetUserRoleBuf|" + ses.getRoleid());
             User.reloadUserRole(ses.getRoleid());
             RequestProcess.sendMsgBox(rps, "副本已开始，扣除" + fbjc.getCon_num() + "点体力");
           }
           if ((b2) && (xh == 1)) {
             Goods_Logic.userAddGoods(ses.getRoleid(), mygoods.getId(), -1, 112);
             RequestProcess.sendMsgBox(rps, "副本已开始，扣除1个虎符");
           }
           ses.removeAttribute("fbsx");
         }
         break;
       case 3:
         if ((SanGuoLogic.getKillNpcNum(ses.getRoleid(), fbjc.getCon_id()) < fbjc.getCon_num()) && 
           (fbjc.getRecover() == 1)) {
           SanGuoLogic.descreatePlayerKillNpcNum(ses.getRoleid(), fbjc.getCon_id(), fbjc.getCon_num());
         }
         break;
       }
 
     }
 
     long limit = fb.getTime_limit() * 60 * 1000;
     long begin = System.currentTimeMillis();
     long end = begin + limit;
     try
     {
       FbCaseBean c = new FbCaseBean();
       c.setCid(cid);
       c.setFbid(fbid);
       c.setStart(SanGuoUtil.longToString(begin));
       c.setEndtime(Long.parseLong(end));
       FbManager.fightcase.put(Integer.valueOf(cid), c);
 
       FbCacheBean ca = new FbCacheBean();
       ca.setCid(cid);
       ca.setFbid(fbid);
       ca.setRid(ses.getRoleid());
       FbManager.usermap.put(Integer.valueOf(ses.getRoleid()), ca);
     } catch (Exception e) {
       e.printStackTrace();
     }
 
     FbLogic.updateFbCase(SanGuoUtil.longToString(end), cid, fbid);
 
     int[] tpos = new int[2];
     tpos[0] = fb.getX();
     tpos[1] = fb.getY();
     User.setRolePosition(ses.getSid(), tpos);
 
     SanGuoLogic.insertRoleSiteLog(ses.getRoleid(), 
       fb.getSite_id(), 
       User.getUserCurSiteId(ses.getSid()), User.getUserCurSiteId(ses.getSid()));
     SiteLogic.setUserCurSite(ses.getSid(), fb.getSite_id());
 
     req.setP1(0);
     req.setP2(0);
     req.setP3(0);
     req.setP4(0);
     req.setP5(0);
     RequestProcess.send_to_site(req, rps, ses, new SiteBean());
     return 1;
   }
   public static boolean canGetFbPrize(String sid, int fb_id) {
     boolean flag = false;
     FbMainBean fb = FbLogic.selectFbMainByFbid(fb_id);
     if ((User.getLvl(sid) >= fb.getLvl()) || (User.getRoleType(sid) > 10)) {
       flag = true;
     }
     return flag;
   }
 
   public static int send_fb_prize(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int fbid = req.getP1();
     int cid = req.getP2();
     int type = req.getP3();
     int lvl = req.getP4();
     int k = req.getP5();
 
     ArrayList list = FbLogic.selectFbPrize(ses.getRoleid());
     int num = FbLogic.selectFbJoinNumToday(ses.getRoleid());
     int prize_num = FbLogic.selectFbPrizeNumToday(ses.getRoleid());
 
     if ((type == 1) && 
       (list != null) && (list.size() > 0) && (((FbCasePlayerBean)list.get(0)).getAwarded() == 0)) {
       fbid = ((FbCasePlayerBean)list.get(0)).getFid();
       lvl = FbManager.sendPrizeLvl(((FbCasePlayerBean)list.get(0)).getOrders());
       FbLogic.updateFbPrize(ses.getRoleid(), ((FbCasePlayerBean)list.get(0)).getCid(), k);
       if ((num > 3) || (prize_num > 3) || (((FbCasePlayerBean)list.get(0)).getScore() <= 0) || (!canGetFbPrize(ses.getSid(), fbid)))
       {
         String key = "selectFbPrize|" + ses.getRoleid();
         FluctuantCache.getInstance().terminateCacheObject(key);
         RequestProcess.sendMsgBox(rps, "您今天参加副本次数已超过3次,将无法再领取奖励");
         return 2;
       }
       ArrayList fb = FbLogic.selectFbPrizeType(fbid, lvl);
 
       String str = FbManager.sendPrize(fb, ses.getRoleid(), 1, ses);
       String s = "您领取了副本通关奖励" + str.split("/")[1] + str.split("/")[0];
       list = FbLogic.selectFbPrize(ses.getRoleid());
 
       RequestProcess.sendMsgBox(rps, s);
 
       RequestProcess.sendCancelQRTN(rps);
     }
     int prize;
     if (type == 2) {
       if ((list != null) && (list.size() > 0) && (((FbCasePlayerBean)list.get(0)).getAchievement() == 0)) {
         fbid = ((FbCasePlayerBean)list.get(0)).getFid();
         int cjp = FbDAO.selectAchievementByType(ses.getRoleid(), fbid, k);
         if (cjp == 1) {
           RequestProcess.sendMsgBox(rps, "该成就已领过");
           return 1;
         }
         FbLogic.updateFbPrize2(ses.getRoleid(), ((FbCasePlayerBean)list.get(0)).getCid());
         if ((num > 3) || (prize_num > 3)) {
           String key = "selectFbPrize|" + ses.getRoleid();
           FluctuantCache.getInstance().terminateCacheObject(key);
           RequestProcess.sendMsgBox(rps, "您今天参加副本次数已超过3次,将无法再领取奖励");
           return 2;
         }
         FbLogic.insertAchievement(ses.getRoleid(), k, fbid);
         String re = FbAchievementLogic.selectAchievementPrize(fbid, k);
         if ((re == null) || (re.equals(""))) {
           re = "0/0/0/0";
         }
         Random rnd = new Random();
         String[] prizes = re.split("/")[0].split("-");
         prize = 0;
         if (prizes.length == 2)
           prize = rnd.nextInt(Integer.parseInt(prizes[1]) - Integer.parseInt(prizes[0]) + 1) + Integer.parseInt(prizes[0]);
         else {
           prize = Integer.parseInt(prizes[0]);
         }
 
         String[] regions = re.split("/")[3].split("-");
         int region = 0;
         if (regions.length == 2)
           region = rnd.nextInt(Integer.parseInt(regions[1]) - Integer.parseInt(regions[0]) + 1) + Integer.parseInt(regions[0]);
         else {
           region = Integer.parseInt(regions[0]);
         }
 
         String str = "";
         int n = prize;
         switch (Integer.parseInt(re.split("/")[1])) {
         case 1:
           str = "银两";
           TempLogic.userAddMoney(ses.getRoleid(), prize, 125, 0, 1);
 
           FbLogDAO.insertFbPrizeLogBySubarea(fbid, ses.getRoleid(), 2, 1, prize, 0);
           break;
         case 2:
           str = "金砖";
           TempLogic.userAddGold(ses.getRoleid(), prize, 126, 0, 1);
 
           FbLogDAO.insertFbPrizeLogBySubarea(fbid, ses.getRoleid(), 2, 2, prize, 0);
           break;
         case 3:
           str = "次标准经验";
           n = SanGuoLogic.getStandarExp(User.getLvl(ses.getSid())) * Integer.parseInt(re.split("/")[0]);
           User.increateRoleExp(ses.getRoleid(), n);
           User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + n);
 
           FbLogDAO.insertFbPrizeLogBySubarea(fbid, ses.getRoleid(), 2, 3, n, 0);
           n = Integer.parseInt(re.split("/")[0]);
           break;
         case 4:
           int gid = Integer.parseInt(re.split("/")[2]);
           if (gid == 0) {
             int[] L1 = { 38, 48, 58 };
             int t = rnd.nextInt(3);
             gid = L1[t] + region - 1;
           }
           str = Goods_Logic.getGoodsInfo(gid).getName();
           Goods_Logic.userAddGoods(ses.getRoleid(), gid, prize, 115);
 
           FbLogDAO.insertFbPrizeLogBySubarea(fbid, ses.getRoleid(), 2, 4, prize, gid);
           break;
         }
 
         list = FbLogic.selectFbPrize(ses.getRoleid());
 
         if (Integer.parseInt(re.split("/")[1]) == 4)
           str = "获得成就奖励" + str;
         else {
           str = "获得成就奖励" + n + str;
         }
         RequestProcess.sendMsgBox(rps, str);
 
         RequestProcess.sendCancelQRTN(rps);
       } else {
         RequestProcess.sendMsgBox(rps, "每次通关副本限领一种成就");
       }
 
     }
 
     HashMap map = new HashMap();
     if (list.size() != 0) {
       map = FbManager.selectAchievement(ses.getRoleid(), ((FbCasePlayerBean)list.get(0)).getFid(), ((FbCasePlayerBean)list.get(0)).getCid());
     }
     if (map.size() == 0) {
       FbLogic.updateFbPrize2(ses.getRoleid(), cid);
     }
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1813);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("副本");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1800);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if ((list == null) || (list.size() == 0)) {
       return 2;
     }
 
     if (((FbCasePlayerBean)list.get(0)).getAwarded() == 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("通关奖励:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       for (FbCasePlayerBean fbc : list) {
         fbid = fbc.getFid();
         lvl = FbManager.sendPrizeLvl(fbc.getOrders());
         ArrayList fb = FbLogic.selectFbPrizeType(fbid, lvl);
         String time = fbc.getCreatedate();
         String[] t = time.split(" ")[0].split("-");
         int y = Integer.parseInt(t[0].substring(2));
         int m = Integer.parseInt(t[1]);
         int d = Integer.parseInt(t[2]);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(y + "年" + m + "月" + d + "日 " + fbc.getTitle() + "成功");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         String str = FbManager.sendPrize(fb, ses.getRoleid(), 0, ses);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("获得通关" + str.split("/")[0] + "奖励!");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (((FbCasePlayerBean)list.get(0)).getAwarded() == 0) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setAct_id(1813);
           gpibean.setContent("领取");
           gpibean.setIs_NewLine(0);
           gpibean.setP1(fbc.getFid());
           gpibean.setP2(fbc.getCid());
           gpibean.setP3(1);
           gpibean.setP4(lvl);
           gpibean.setP5(((Integer)map.get(Integer.valueOf(-1))).intValue());
           gpPack.list.add(gpibean);
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("已领取");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (map.size() > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("副本成就:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(12);
       gpibean.setContent("每次通关限领一种成就");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       for (prize = map.keySet().iterator(); prize.hasNext(); ) { int key = ((Integer)prize.next()).intValue();
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(FbManager.selectAchievementName(key, ((FbCasePlayerBean)list.get(0)).getFid()));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if ((key != -1) && (((Integer)map.get(Integer.valueOf(key))).intValue() == 1)) {
           if (((FbCasePlayerBean)list.get(0)).getAchievement() == 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(57);
             gpibean.setAct_id(1813);
             gpibean.setContent("领取");
             gpibean.setIs_NewLine(0);
             gpibean.setP1(((FbCasePlayerBean)list.get(0)).getFid());
             gpibean.setP2(((FbCasePlayerBean)list.get(0)).getCid());
             gpibean.setP3(2);
             gpibean.setP5(key);
             gpPack.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("领取");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
         } else if (key != -1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("未满足");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_fb_npc(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int type = req.getP5();
     if (type == 1) {
       RequestProcess.sendMsgBox_Sel(rps, "是否从密道退出副本?", "确定", 1800, 0, 0, 0, 0, 99);
       return 1;
     }
     if (type == 2)
     {
       int site = 296;
 
       SanGuoLogic.insertRoleSiteLog(ses.getRoleid(), 
         30, 
         User.getUserCurSiteId(ses.getSid()), 0);
       SiteLogic.setUserCurSite(ses.getSid(), 30);
 
       req.setP1(0);
       req.setP2(0);
       req.setP3(0);
       req.setP4(0);
       req.setP5(0);
       RequestProcess.send_to_site(req, rps, ses, new SiteBean());
 
       if (FbManager.usermap.containsKey(Integer.valueOf(ses.getRoleid()))) {
         FbLogic.updatePlayerCase(ses.getRoleid(), 1, ((FbCacheBean)FbManager.usermap.get(Integer.valueOf(ses.getRoleid()))).getFbid());
         FluctuantCache.getInstance().terminateCacheObject("selectFbCaseGoon|" + ses.getRoleid() + "|" + ((FbCacheBean)FbManager.usermap.get(Integer.valueOf(ses.getRoleid()))).getFbid());
         FbManager.usermap.remove(Integer.valueOf(ses.getRoleid()));
       }
       FluctuantCache.getInstance().terminateCacheObject("selectFbMain");
       FluctuantCache.getInstance().terminateCacheObject("selectRuningFb|" + ses.getRoleid());
       RequestProcess.sendMsgBox(rps, "副本时间已结束");
       send_fb_index(req, rps, ses);
       return 1;
     }
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1815);
     gpPack.setPage_type(1);
     gpPack.setPage_style(3);
     gpPack.setTitle("副本NPC");
     gpPack.setImgId(0);
 
     gpPack.setRtn_act_id(0);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (FbManager.usermap.containsKey(Integer.valueOf(ses.getRoleid()))) {
       FbCaseBean fbc = FbLogic.selectFbCaseByCid(((FbCacheBean)FbManager.usermap.get(Integer.valueOf(ses.getRoleid()))).getCid(), 2);
 
       FbCacheBean fb = (FbCacheBean)FbManager.usermap.get(Integer.valueOf(ses.getRoleid()));
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setAct_id(1816);
       if (fbc != null) {
         gpibean.setAct_id(1820);
       }
       gpibean.setContent("榜文");
       gpibean.setIs_NewLine(1);
       gpibean.setP1(fb.getFbid());
       gpibean.setP2(fb.getCid());
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("查看副本详细信息");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (fbc == null) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setAct_id(1815);
         gpibean.setContent("密道");
         gpibean.setIs_NewLine(1);
         gpibean.setP1(fb.getFbid());
         gpibean.setP2(fb.getCid());
         gpibean.setP5(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("离开副本");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("药品");
       gpibean.setAct_id(1825);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("购买药品");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setAct_id(1815);
       gpibean.setContent("退出");
       gpibean.setIs_NewLine(1);
       gpibean.setP1(0);
       gpibean.setP2(0);
       gpibean.setP5(2);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_fb_npc_fbinfo(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int fbid = req.getP1();
     int cid = req.getP2();
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1816);
     gpPack.setPage_type(1);
     gpPack.setPage_style(3);
     gpPack.setTitle("副本完成情况");
     gpPack.setImgId(0);
 
     gpPack.setRtn_act_id(1815);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     FbCaseBean fb = (FbCaseBean)FbManager.fightcase.get(Integer.valueOf(cid));
     long c = 0L;
     int m = 0;
     int s = 0;
     if (fb != null) {
       c = fb.getEndtime() - System.currentTimeMillis();
       m = (int)(c / 60000L);
       s = (int)(c / 1000L % 60L);
 
       if (m < 0) {
         m = 0;
       }
       if (s < 0) {
         s = 0;
       }
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("剩余时间：" + m + ":" + s);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setAct_id(1816);
     gpibean.setContent("刷新");
     gpibean.setIs_NewLine(0);
     gpibean.setP1(fbid);
     gpibean.setP2(cid);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("战功情况:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     ArrayList list = FbLogic.selectFbCasePlayerByCid2(cid);
 
     for (FbCasePlayerBean fbp : list) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       if (ses.getRoleid() == fbp.getRid()) {
         gpibean.setType(15);
       }
       gpibean.setContent(fbp.getRname() + ":");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(fbp.getScore());
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       String str = "";
       switch (fbp.getStatus()) {
       case 1:
         str = "(已退出)";
         break;
       case 2:
         str = "(临时退出)";
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(str);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     ArrayList listfrist = FbLogic.selectFbMissionIdFrist(fbid);
     ArrayList listsecond = FbLogic.selectFbMissionIdSecond(fbid);
     HashMap ma = FbLogic.selectFbMission(fbid);
     HashMap map = FbLogic.selectFbMissionState(cid);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("主线任务");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     for (Iterator localIterator2 = listfrist.iterator(); localIterator2.hasNext(); ) { int mid = ((Integer)localIterator2.next()).intValue();
       String str = "无";
 
       if (ma.get(Integer.valueOf(mid)) != null) {
         str = ((FbMissionBean)ma.get(Integer.valueOf(mid))).getMission_name();
         NpcDialog dialog = Mission.getMissionDescr2(cid, mid);
         ArrayList lm = null;
         if (dialog != null) {
           lm = Mission.getFinishDialogCon(dialog.getId(), ses.getRoleid());
         }
         if ((map != null) && (map.size() > 0) && (map.get(Integer.valueOf(mid)) != null) && (
           (((FbMissionBean)map.get(Integer.valueOf(mid))).getMission_state() == -1) || (((FbMissionBean)map.get(Integer.valueOf(mid))).getMission_state() == 1000))) {
           str = str + " 完成";
         } else if ((lm != null) && (((FbMissionBean)ma.get(Integer.valueOf(mid))).getMission_state() != 0)) {
           if (lm.size() == 0) {
             str = str + "(0/1)";
           }
           for (DialogFinishCon bean : lm) {
             if (bean.getNum() >= 0) {
               str = str + "(" + FbLogic.selectKillNpcLog(cid, bean.getEventid()) + "/" + bean.getNum() + ")";
               break;
             }
           }
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(78);
         if ((map != null) && (map.size() > 0) && (map.get(Integer.valueOf(mid)) != null) && (
           (((FbMissionBean)map.get(Integer.valueOf(mid))).getMission_state() == -1) || (((FbMissionBean)map.get(Integer.valueOf(mid))).getMission_state() == 1000))) {
           gpibean.setType(10);
         }
         gpibean.setContent(str);
         gpibean.setIs_NewLine(1);
         gpibean.setAct_id(1818);
         gpibean.setP1(fbid);
         gpibean.setP2(cid);
         gpibean.setP3(mid);
         gpPack.list.add(gpibean);
       }
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("支线任务");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     for (localIterator2 = listsecond.iterator(); localIterator2.hasNext(); ) { int mid = ((Integer)localIterator2.next()).intValue();
       String str = "无";
 
       if (ma.get(Integer.valueOf(mid)) != null) {
         str = ((FbMissionBean)ma.get(Integer.valueOf(mid))).getMission_name();
         NpcDialog dialog = Mission.getMissionDescr2(cid, mid);
         ArrayList lm = null;
         if (dialog != null) {
           lm = Mission.getFinishDialogCon(dialog.getId(), ses.getRoleid());
         }
         if ((map != null) && (map.size() > 0) && (map.get(Integer.valueOf(mid)) != null) && (
           (((FbMissionBean)map.get(Integer.valueOf(mid))).getMission_state() == -1) || (((FbMissionBean)map.get(Integer.valueOf(mid))).getMission_state() == 1000))) {
           str = str + " 完成";
         } else if (lm != null) {
           if (lm.size() == 0) {
             str = str + "(0/1)";
           }
           for (DialogFinishCon bean : lm) {
             if (bean.getNum() >= 0) {
               str = str + "(" + FbLogic.selectKillNpcLog(cid, bean.getEventid()) + "/" + bean.getNum() + ")";
               break;
             }
           }
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(78);
         if ((map != null) && (map.size() > 0) && (map.get(Integer.valueOf(mid)) != null) && (
           (((FbMissionBean)map.get(Integer.valueOf(mid))).getMission_state() == -1) || (((FbMissionBean)map.get(Integer.valueOf(mid))).getMission_state() == 1000))) {
           gpibean.setType(10);
         }
         gpibean.setContent(str);
         gpibean.setIs_NewLine(1);
         gpibean.setAct_id(1818);
         gpibean.setP1(fbid);
         gpibean.setP2(cid);
         gpibean.setP3(mid);
         gpPack.list.add(gpibean);
       }
     }
     if (listsecond.size() == 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("无");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_fb_npc_fbjd(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int fbid = req.getP1();
     int cid = req.getP2();
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1817);
     gpPack.setPage_type(1);
     gpPack.setPage_style(3);
     gpPack.setTitle("副本任务明细");
 
     gpPack.setRtn_act_id(1816);
     gpPack.setRtn_p1(fbid);
     gpPack.setRtn_p2(cid);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_fb_missioninfo(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int fbid = req.getP1();
     int cid = req.getP2();
     int mid = req.getP3();
 
     HashMap m = FbLogic.selectFbMission(fbid);
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1818);
     gpPack.setPage_type(1);
     gpPack.setPage_style(3);
     gpPack.setTitle("副本任务明细");
 
     gpPack.setRtn_act_id(1816);
     gpPack.setRtn_p1(fbid);
     gpPack.setRtn_p2(cid);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("任务:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(((FbMissionBean)m.get(Integer.valueOf(mid))).getMission_name());
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("任务提示:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(((FbMissionBean)m.get(Integer.valueOf(mid))).getMission_descr());
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("任务要求:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     String str = "";
     NpcDialog dialog = Mission.getMissionDescr2(cid, mid);
     if ((dialog.getStart_state() != 0) && (dialog.getEnd_state() != 0)) {
       ArrayList list = Mission.getFinishDialogCon(dialog.getId(), ses.getRoleid());
       if (list != null) {
         int count = 0;
         for (DialogFinishCon bean : list)
           if (bean.getTypeid() == 3) {
             NPCBean npcbean = NPCLogic.getNpcInfo(bean.getEventid());
             if (count == 0) {
               str = "消灭";
             }
             if (bean.getNum() > 1) {
               str = str + bean.getNum() + "组";
               if (count < list.size() - 1) {
                 str = str + ",";
               }
             }
             str = str + npcbean.getName();
             count++;
           } else if (bean.getTypeid() == 8) {
             MissionBean mis = Mission.getMissionInfo(bean.getEventid());
             str = str + mis.getDescr();
           }
       }
     }
     else {
       str = dialog.getDescr();
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(str);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_fb_msgbox(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int fbid = req.getP1();
     int cid = req.getP2();
     int xh = req.getP4();
     int rid = req.getP5();
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1819);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("副本");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1801);
 
     gpPack.setRtn_p1(fbid);
     gpPack.setRtn_p2(cid);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(xh);
     gpPack.setRtn_p5(0);
 
     int st = FbLogic.fbIsopen(cid);
     if (st > 0) {
       RequestProcess.sendMsgBox(rps, "副本已开始!");
       req.setP1(fbid);
       req.setP2(cid);
       req.setP4(xh);
       return 2;
     }
     RequestProcess.sendMsgBox_Sel_Type3(rps, "您要退出队伍么?", "是", 1801, fbid, cid, 0, xh, 0, "否", 1804, fbid, cid, 0, xh, 0);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_fb_success(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     FbCacheBean fb = (FbCacheBean)FbManager.usermap.get(Integer.valueOf(ses.getRoleid()));
     if (fb == null) {
       send_fb_index(req, rps, ses);
       return 1;
     }
 
     int cid = fb.getCid();
     int fbid = fb.getFbid();
     FbManager.usermap.remove(Integer.valueOf(ses.getRoleid()));
 
     FbCaseBean fbc = FbLogic.selectFbCaseByCid(cid, 2);
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1820);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("副本通关成功");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1800);
 
     if ((fbc.getSuccess() != null) && (!fbc.getSuccess().equals(""))) {
       long a = SanGuoUtil.stringToLong(fbc.getSuccess());
       long b = SanGuoUtil.stringToLong(fbc.getStart());
       long c = a - b;
       int m = (int)(c / 60000L);
       int s = (int)(c / 1000L % 60L);
 
       if (m < 0) {
         m = 0;
       }
       if (s < 0) {
         s = 0;
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("花费时间: ");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(m + "分" + s + "秒");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       long time = FbLogic.saveFinishTime(ses.getRoleid(), fbid, c);
       m = (int)(time / 60000L);
       s = (int)(time / 1000L % 60L);
 
       if (m < 0) {
         m = 0;
       }
       if (s < 0) {
         s = 0;
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("历史最快时间: ");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(m + "分" + s + "秒");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("最终战功:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     ArrayList list = FbLogic.selectFbCasePlayerByCid3(cid);
 
     int i = 1;
     for (FbCasePlayerBean fbp : list) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       if (ses.getRoleid() == fbp.getRid()) {
         gpibean.setType(15);
       }
       gpibean.setContent("第" + i + "名 " + fbp.getRname() + " ");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(fbp.getScore() + "战功");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       i++;
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(78);
     gpibean.setContent("领取奖励");
     gpibean.setIs_NewLine(1);
     gpibean.setAct_id(1813);
     gpibean.setP3(0);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_buy_medicine(SanguoRequest req, SanguoResponse rps, Session ses, SiteBean site)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1825);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("药品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1815);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("补气血药品");
     gpibean.setAct_id(1244);
     gpibean.setP1(1);
     gpibean.setP2(1825);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("补精力药品");
     gpibean.setAct_id(1244);
     gpibean.setP1(2);
     gpibean.setP2(1825);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_fb_lose(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     FbCacheBean fb = (FbCacheBean)FbManager.usermap.get(Integer.valueOf(ses.getRoleid()));
     if (fb == null) {
       send_fb_index(req, rps, ses);
       return 1;
     }
     int cid = fb.getCid();
     FbManager.usermap.remove(Integer.valueOf(ses.getRoleid()));
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1821);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("副本失败");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1800);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("超出副本时间限制");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("最终战功:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     ArrayList list = FbDAO.selectFbCasePlayerByCid4(cid);
 
     for (FbCasePlayerBean fbp : list) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       if (ses.getRoleid() == fbp.getRid()) {
         gpibean.setType(15);
       }
       gpibean.setContent(fbp.getRname() + " ");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(fbp.getScore() + "战功");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_fb_door(SanguoRequest req, SanguoResponse rps, Session ses, SiteBean site)
   {
     int t = req.getP5();
     int fbid = 0;
     int cid = 0;
 
     if (User.getHp(ses.getSid()) < 1) {
       RequestProcess.sendMsgBox(rps, "血量不足，无法攻城");
       return 0;
     }
 
     if (FbManager.usermap.get(Integer.valueOf(ses.getRoleid())) != null) {
       fbid = ((FbCacheBean)FbManager.usermap.get(Integer.valueOf(ses.getRoleid()))).getFbid();
       cid = ((FbCacheBean)FbManager.usermap.get(Integer.valueOf(ses.getRoleid()))).getCid();
     } else {
       RequestProcess.sendMsgBox(rps, "副本已结束");
     }
 
     FbDoorBean door = FbDoorLogic.selectDoor(fbid, site.getId());
 
     FbDoorBean doorLog = FbDoorLogic.selectDoorLog(cid, door.getId());
 
     FbDoorBean doorToSite = FbDoorLogic.selectDoorToSiteByDoorId(door.getId());
     int rest = 0;
     if (doorLog == null)
       rest = door.getDurable();
     else {
       rest = doorLog.getRest();
     }
     if ((t == 1) && (rest > 0)) {
       int ran = SanGuoUtil.getRan(101);
       if (ran < 31) {
         ses.setAttribute("doorfight", Integer.valueOf(door.getId()));
         FightBase fight = FightLogic.initPlayerVsTeamNpcBoutFight(req.getSid(), site.getId(), door.getNpcid(), door.getNpcid());
         if (fight != null)
         {
           ses.setAttribute("MTK_Fight_Name", "守关士卒");
 
           MTK_Logic.send_init_fight_info(req, rps, ses, site, fight);
           return 1;
         }
       } else {
         rest--;
         int siteid = User.getUserCurSiteId(ses.getSid());
         if (doorLog == null) {
           FbDoorLogic.insertDoorLog(cid, door.getId(), door.getDurable() - 1);
         } else {
           FbDoorLogic.updateDoorLog(cid, door.getId());
           if (doorLog.getRest() - 1 == 0) {
             ChatLogic.addAreaChat(siteid, ses.getRoleid(), "系统", door.getName() + "已被我军攻破");
             ArrayList rlist = FbDAO.selectFbCasePlayer2(cid);
             for (int j = 0; j < rlist.size(); j++) {
               FbLogic.updatePlayCaseScore(cid, ((Integer)rlist.get(j)).intValue(), door.getPrize());
             }
           }
         }
       }
     }
 
     if (t == 2) {
       String[] doorids = doorToSite.getDoorids().split(",");
       String doorName = "";
       for (int i = 0; i < doorids.length; i++) {
         FbDoorBean doorLogByCid = FbDoorLogic.selectDoorLog(cid, Integer.parseInt(doorids[i]));
         int re = 0;
         if (doorLogByCid == null)
           re = 1;
         else {
           re = doorLogByCid.getRest();
         }
         if (re > 0) {
           FbDoorBean otherdoor = FbDoorLogic.selectDoorByDoorId(Integer.parseInt(doorids[i]));
           doorName = doorName + otherdoor.getName() + ",";
         }
       }
       if (doorName.equals(""))
       {
         SiteLogic.setUserCurSite(ses.getSid(), doorToSite.getSiteid());
         req.setP1(0);
         req.setP2(0);
         req.setP3(0);
         req.setP4(0);
         req.setP5(0);
         RequestProcess.send_to_site(req, rps, ses, new SiteBean());
         return 1;
       }
       doorName = doorName.substring(0, doorName.length() - 1);
       RequestProcess.sendMsgBox(rps, doorName + "尚未攻克，暂不能进入");
     }
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1542);
     if (rest <= 0) {
       gpPack.setPage_id(1822);
       ses.removeAttribute("door");
     }
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle(door.getName());
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     if (rest < 0) {
       rest = 0;
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("城门耐久度:" + rest + "/" + door.getDurable());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (rest <= 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("此处城门已被我军攻破");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("入城");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(1822);
       gpibean.setP5(2);
       gpPack.list.add(gpibean);
     }
     else {
       if (FbManager.msgdoor.containsKey(Integer.valueOf(cid))) {
         if (!((ArrayList)FbManager.msgdoor.get(Integer.valueOf(cid))).contains(Integer.valueOf(site.getId()))) {
           ChatLogic.addAreaChat(site.getId(), ses.getRoleid(), "系统", User.getUserName(ses.getSid()) + "正在攻打城门" + door.getName() + 
             ",你也快去帮忙吧。");
           ArrayList npcteamlist = (ArrayList)FbManager.msgdoor.get(Integer.valueOf(cid));
           npcteamlist.add(Integer.valueOf(site.getId()));
           FbManager.msgdoor.put(Integer.valueOf(cid), npcteamlist);
         }
       } else {
         ChatLogic.addAreaChat(site.getId(), ses.getRoleid(), "系统", User.getUserName(ses.getSid()) + "正在攻打城门" + door.getName() + 
           ",你也快去帮忙吧。");
         ArrayList npcteamlist = new ArrayList(site.getId());
         FbManager.msgdoor.put(Integer.valueOf(cid), npcteamlist);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(12);
       gpibean.setContent("正在自动攻打城门中...请小心守军偷袭！");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (FbManager.lostbloods.containsKey(Integer.valueOf(ses.getRoleid()))) {
         FbLostBloodBean lb = (FbLostBloodBean)FbManager.lostbloods.get(Integer.valueOf(ses.getRoleid()));
         int hp = User.getHp(ses.getSid());
         int maxhp = User.getMaxHp(ses.getSid());
         int re = (int)Math.ceil(maxhp * (lb.getLost() * 0.01F));
         if (hp <= 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("受到守军严重打击,目前剩余血量" + hp + ",请尽快后退进行休整");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("受到守军攻击,损失血量" + re + ",剩余血量" + hp);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_fb_invite(SanguoRequest req, SanguoResponse rps, Session ses, SiteBean site)
   {
     int fbid = req.getP1();
     int cid = req.getP2();
     int xh = req.getP3();
     int rid = req.getP4();
     int pageindex = req.getP5();
 
     if (rid != 0) {
       int num = FbLogic.selectFbJoinNumToday(rid);
       FbMainBean fb = FbLogic.selectFbMainByFbid(fbid);
       FbJoinConBean fbjc = FbLogic.selectFbJoinCon(fbid);
       MyGoodsBean mygoods = Goods_Logic.getMyGoods(rid, fbjc.getCon_id());
       ArrayList prizes = FbLogic.selectFbPrize(rid);
       ArrayList caselist = FbLogic.selectFbCasePlayer(cid);
       if (num >= 3) {
         RequestProcess.sendMsgBox(rps, "对方今日已经进入3次副本,无法邀请");
       }
       else if (SiteLogic.getUserWhere(rid) == null) {
         RequestProcess.sendMsgBox(rps, "对方已经离开游戏，无法邀请。");
       }
       else if (FbManager.isDoingFb(rid)) {
         RequestProcess.sendMsgBox(rps, "对方正在进行副本中，无法邀请。");
       }
       else if ((TempLogic.getUserRoleBuf(rid).getLvl() < fb.getLvl()) && 
         (User.getTransformTimes(TempLogic.getUserRoleBuf(rid).getRoletype()) == 0)) {
         RequestProcess.sendMsgBox(rps, "对方等级与副本要求不符，无法邀请。");
       }
       else if ((TempLogic.getUserRoleBuf(rid).getSinew() < fbjc.getCon_num()) && (mygoods == null)) {
         RequestProcess.sendMsgBox(rps, "对方体力值不足，不能进入副本。");
       }
       else if (prizes.size() != 0) {
         RequestProcess.sendMsgBox(rps, "对方副本完成奖励未领取，不能加入副本。");
       }
       else if (caselist.size() >= fb.getPlayers_limit()) {
         RequestProcess.sendMsgBox(rps, "队伍人数已满，无法邀请。");
       } else if (caselist.contains(Integer.valueOf(rid))) {
         RequestProcess.sendMsgBox(rps, "此好友已经在队伍内");
       } else {
         Session ses_join = Session.getSession(rid);
         ses_join.setAttribute("fb_invite", fbid + "-" + cid + "-" + ses.getRoleid());
         UserRole u = TempLogic.getUserRoleBuf(rid);
         RequestProcess.sendMsgBox(rps, "已向" + u.getName() + "发出组队邀请");
       }
     }
 
     ArrayList list = SanGuoLogic.getMyAllFriend(ses.getRoleid());
 
     ArrayList onlinelist = SanGuoLogic.getMyAllOnlinFriend(ses
       .getRoleid());
     ArrayList offlinelist = SanGuoLogic.getMyAllOfflinFriend(ses
       .getRoleid());
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1823);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("邀请好友");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1804);
 
     gpPack.setRtn_p1(fbid);
     gpPack.setRtn_p2(cid);
     gpPack.setRtn_p3(xh);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int j = 0;
 
     for (int i = pageindex * 10; i < onlinelist.size(); i++) {
       if (j >= 10)
       {
         break;
       }
       UserInfo bean = (UserInfo)onlinelist.get(i);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent(bean.getName() + ".");
       gpibean.setAct_id(1020);
       gpibean.setP1(bean.getId());
       gpibean.setP2(fbid);
       gpibean.setP3(cid);
       gpibean.setP4(pageindex);
       gpibean.setP5(req.getAct_id());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("邀请");
       gpibean.setAct_id(1823);
       gpibean.setP1(fbid);
       gpibean.setP2(cid);
       gpibean.setP3(xh);
       gpibean.setP4(bean.getId());
       gpibean.setP5(pageindex);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       j++;
     }
 
     int b = pageindex * 10 - onlinelist.size();
     if (b < 0) {
       b = 0;
     }
     for (int i = b; i < offlinelist.size(); i++) {
       if (j >= 10)
       {
         break;
       }
       UserInfo bean = (UserInfo)offlinelist.get(i);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent(bean.getName() + ".");
       gpibean.setAct_id(1823);
       gpibean.setP1(fbid);
       gpibean.setP2(cid);
       gpibean.setP3(xh);
       gpibean.setP4(bean.getId());
       gpibean.setP5(0);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("离线");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       j++;
     }
 
     int N = 0;
     if (list.size() % 10 > 0) {
       N = list.size() / 10;
       N++;
     } else {
       N = list.size() / 10;
     }
 
     if (pageindex > 0)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("上一页");
       gpibean.setAct_id(1823);
       gpibean.setP1(fbid);
       gpibean.setP2(cid);
       gpibean.setP3(xh);
       gpibean.setP5(pageindex - 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (N - 1 > pageindex) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("下一页");
       gpibean.setAct_id(1823);
       gpibean.setP1(fbid);
       gpibean.setP2(cid);
       gpibean.setP3(xh);
       gpibean.setP5(pageindex + 1);
       gpibean.setIs_NewLine(0);
       if (pageindex <= 0) {
         gpibean.setIs_NewLine(1);
       }
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_fb_steal(SanguoRequest req, SanguoResponse rps, Session ses, SiteBean site)
   {
     FbCacheBean fbc = (FbCacheBean)FbManager.usermap.get(Integer.valueOf(ses.getRoleid()));
     if (fbc == null) {
       return 1;
     }
     int cid = fbc.getCid();
     int fbid = fbc.getFbid();
     int siteid = site.getId();
 
     FbStealBean fs = FbLogic.selectFbSteal(fbid, siteid);
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1824);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1804);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestFb
 * JD-Core Version:    0.6.2
 */