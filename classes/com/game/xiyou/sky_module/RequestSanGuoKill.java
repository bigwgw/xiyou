 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.GameChiBi;
 import com.game.xiyou.bean.LoanAccBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.SanGuoKillBean;
 import com.game.xiyou.bean.SanGuoKill_item;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.SanGuoKillDAO;
 import com.game.xiyou.fight.SanguoKillManager;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.LoanLogic;
 import com.game.xiyou.logic.SanGuoKillLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.skymobi.keyword.KeywordFilter;
 import java.text.ParseException;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.Date;
 import java.util.HashMap;
 
 public class RequestSanGuoKill
 {
   public static int send_XiYouKill_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     if (!SanGuoUtil.has_xiyoukill)
     {
       RequestProcess.sendMsgBox(rps, "西游杀暂时未开");
       return 1;
     }
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int type = 0;
 
     boolean flag = true;
 
     gpPack.setPage_id(4500);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("西游杀");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (SanGuoUtil.has_shaizi)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("猜猜猜");
       gpibean.setAct_id(1332);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (SanGuoUtil.has_chibidou)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("赤壁" + GameChiBi.getEndLeavingMin());
       gpibean.setAct_id(4430);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("猜拳");
     gpibean.setAct_id(2103);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     ArrayList Match = SanGuoKillLogic.getGeneralMatch();
     SanGuoKillBean matchbean = null;
     if (Match.size() == 4)
     {
       matchbean = SanGuoKillLogic.getGeneralMatch(1);
       type = 1;
     } else if (Match.size() == 3)
     {
       type = 2;
       matchbean = SanGuoKillLogic.getGeneralMatch(2);
     } else if (Match.size() == 2)
     {
       type = 3;
       matchbean = SanGuoKillLogic.getGeneralMatch(3);
     } else if (Match.size() == 1)
     {
       type = 4;
       matchbean = SanGuoKillLogic.getGeneralMatch(4);
     }
 
     if (matchbean == null)
     {
       if (!SanGuoUtil.has_xiyoukill)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("西游杀已关闭,请稍后在试!");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (flag) {
           rps.bufHT.put(Integer.valueOf(600), gpPack);
         }
         return 1;
       }
 
       if (!SanguoKillManager.isOpen()) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("西游杀开放时间未到(开放时间为中午12:00-13:00点,晚上19:00-20:00点)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (flag) {
           rps.bufHT.put(Integer.valueOf(600), gpPack);
         }
         return 1;
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("数据生成中,请稍后在试!");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("刷新");
       gpibean.setAct_id(4500);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else {
       Calendar footcal = Calendar.getInstance();
       SimpleDateFormat footformatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
       String foottime = footformatter.format(footcal.getTime());
 
       SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
       Date date = null;
       try {
         date = df.parse(foottime);
       } catch (ParseException e1) {
         e1.printStackTrace();
       }
       Date now = null;
       try {
         now = df.parse(matchbean.getUpdatetime());
       } catch (ParseException e) {
         e.printStackTrace();
       }
       long l = now.getTime() - date.getTime();
       long day = l / 86400000L;
       long hour = l / 3600000L - day * 24L;
       long min = l / 60000L - day * 24L * 60L - hour * 60L;
       long s = l / 1000L - day * 24L * 60L * 60L - hour * 60L * 60L - min * 60L;
       hour += day * 24L;
       String showtimestr = "";
       if (min == 0L)
         showtimestr = "还有" + s + "秒";
       else {
         showtimestr = "还有" + min + "分" + s + "秒";
       }
 
       if ((min < 1L) && (s < 2L)) {
         if (type == 1)
           showtimestr = "马上进入下一轮";
         else {
           showtimestr = "马上";
         }
 
       }
 
       if (type == 1) {
         SanGuoKillBean shangjiebean = SanGuoKillLogic.getzhanji(matchbean.getGame_id() - 1, 4);
         if ((shangjiebean != null) && (shangjiebean.getWinname1() != null)) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("上届三甲:" + shangjiebean.getWinname1() + "," + (shangjiebean.getPlay1_1() == shangjiebean.getWin1() ? shangjiebean.getPlayname1_2() : shangjiebean.getPlayname1_1()) + "," + shangjiebean.getWinname2());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("第" + matchbean.getGame_id() + "届比武即将开始," + showtimestr + "各位赶紧声援自己喜欢的武将啊!");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else if ((type == 2) || (type == 3) || (type == 4)) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("第" + matchbean.getGame_id() + "届第" + (matchbean.getTurn_id() - 1) + "轮比武进行中," + showtimestr + "分出胜负,各位拭目以待为自己声援武将加油助威!");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("刷新");
       gpibean.setAct_id(4500);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       SanGuoKill_item sgk_item = SanGuoKillLogic.getGoldSilver(matchbean.getGame_id());
       long gold = sgk_item.getGold();
       long silver = sgk_item.getSilver();
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("目前声援总量" + gold + "金," + silver + "银两");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (type == 1)
       {
         ArrayList list1 = SanGuoKillDAO.getgid(matchbean.getGame_id(), ses.getRoleid());
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(matchbean.getPlayname1_1());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (list1.size() < 4) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("声援");
           gpibean.setAct_id(4501);
           gpibean.setP1(matchbean.getPlay1_1());
           gpibean.setP2(matchbean.getGame_id());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         } else {
           for (int i = 0; i < list1.size(); i++) {
             if (matchbean.getPlay1_1() == ((SanGuoKill_item)list1.get(i)).getG_id()) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("声援");
               gpibean.setAct_id(4501);
               gpibean.setP1(matchbean.getPlay1_1());
               gpibean.setP2(matchbean.getGame_id());
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
           }
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(matchbean.getPlayname1_2());
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         if (list1.size() < 4) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("声援");
           gpibean.setAct_id(4501);
           gpibean.setP1(matchbean.getPlay1_2());
           gpibean.setP2(matchbean.getGame_id());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         } else {
           for (int i = 0; i < list1.size(); i++) {
             if (matchbean.getPlay1_2() == ((SanGuoKill_item)list1.get(i)).getG_id()) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("声援");
               gpibean.setAct_id(4501);
               gpibean.setP1(matchbean.getPlay1_2());
               gpibean.setP2(matchbean.getGame_id());
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
           }
 
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(matchbean.getPlayname2_1());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (list1.size() < 4) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("声援");
           gpibean.setAct_id(4501);
           gpibean.setP1(matchbean.getPlay2_1());
           gpibean.setP2(matchbean.getGame_id());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         } else {
           for (int i = 0; i < list1.size(); i++) {
             if (matchbean.getPlay2_1() == ((SanGuoKill_item)list1.get(i)).getG_id()) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("声援");
               gpibean.setAct_id(4501);
               gpibean.setP1(matchbean.getPlay2_1());
               gpibean.setP2(matchbean.getGame_id());
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
           }
 
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(matchbean.getPlayname2_2());
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         if (list1.size() < 4) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("声援");
           gpibean.setAct_id(4501);
           gpibean.setP1(matchbean.getPlay2_2());
           gpibean.setP2(matchbean.getGame_id());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         } else {
           for (int i = 0; i < list1.size(); i++) {
             if (matchbean.getPlay2_2() == ((SanGuoKill_item)list1.get(i)).getG_id()) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("声援");
               gpibean.setAct_id(4501);
               gpibean.setP1(matchbean.getPlay2_2());
               gpibean.setP2(matchbean.getGame_id());
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
           }
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(matchbean.getPlayname3_1());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (list1.size() < 4) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("声援");
           gpibean.setAct_id(4501);
           gpibean.setP1(matchbean.getPlay3_1());
           gpibean.setP2(matchbean.getGame_id());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         } else {
           for (int i = 0; i < list1.size(); i++) {
             if (matchbean.getPlay3_1() == ((SanGuoKill_item)list1.get(i)).getG_id()) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("声援");
               gpibean.setAct_id(4501);
               gpibean.setP1(matchbean.getPlay3_1());
               gpibean.setP2(matchbean.getGame_id());
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
           }
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(matchbean.getPlayname3_2());
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         if (list1.size() < 4) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("声援");
           gpibean.setAct_id(4501);
           gpibean.setP1(matchbean.getPlay3_2());
           gpibean.setP2(matchbean.getGame_id());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         } else {
           for (int i = 0; i < list1.size(); i++) {
             if (matchbean.getPlay3_2() == ((SanGuoKill_item)list1.get(i)).getG_id()) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("声援");
               gpibean.setAct_id(4501);
               gpibean.setP1(matchbean.getPlay3_2());
               gpibean.setP2(matchbean.getGame_id());
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
           }
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(matchbean.getPlayname4_1());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (list1.size() < 4) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("声援");
           gpibean.setAct_id(4501);
           gpibean.setP1(matchbean.getPlay4_1());
           gpibean.setP2(matchbean.getGame_id());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         } else {
           for (int i = 0; i < list1.size(); i++) {
             if (matchbean.getPlay4_1() == ((SanGuoKill_item)list1.get(i)).getG_id()) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("声援");
               gpibean.setAct_id(4501);
               gpibean.setP1(matchbean.getPlay4_1());
               gpibean.setP2(matchbean.getGame_id());
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
           }
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(matchbean.getPlayname4_2());
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         if (list1.size() < 4) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("声援");
           gpibean.setAct_id(4501);
           gpibean.setP1(matchbean.getPlay4_2());
           gpibean.setP2(matchbean.getGame_id());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         } else {
           for (int i = 0; i < list1.size(); i++) {
             if (matchbean.getPlay4_2() == ((SanGuoKill_item)list1.get(i)).getG_id()) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("声援");
               gpibean.setAct_id(4501);
               gpibean.setP1(matchbean.getPlay4_2());
               gpibean.setP2(matchbean.getGame_id());
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
           }
         }
 
       }
       else if (type == 2) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("第一轮:" + matchbean.getPlayname1_1());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("VS");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(matchbean.getPlayname1_2());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("第一轮:" + matchbean.getPlayname2_1());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("VS");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(matchbean.getPlayname2_2());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("第一轮:" + matchbean.getPlayname3_1());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("VS");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(matchbean.getPlayname3_2());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("第一轮:" + matchbean.getPlayname4_1());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("VS");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(matchbean.getPlayname4_2());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else if (type == 3) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("前四名:" + matchbean.getPlayname1_1());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("VS");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(matchbean.getPlayname1_2());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("前四名:" + matchbean.getPlayname2_1());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("VS");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(matchbean.getPlayname2_2());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("后四名:" + matchbean.getPlayname3_1());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("VS");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(matchbean.getPlayname3_2());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("后四名:" + matchbean.getPlayname4_1());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("VS");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(matchbean.getPlayname4_2());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         if ((SanGuoKillLogic.getEachRoundPrize(matchbean.getGame_id(), matchbean.getTurn_id() - 1, ses.getRoleid(), 1, 0) > 0L) && (SanGuoKillLogic.getEachRoundPrize(matchbean.getGame_id(), matchbean.getTurn_id() - 1, ses.getRoleid(), 0, 0) > 0L)) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(12);
           gpibean.setContent("你可能得到奖励" + SanGuoKillLogic.getEachRoundPrize(matchbean.getGame_id(), matchbean.getTurn_id() - 1, ses.getRoleid(), 1, 0) + 
             "-" + SanGuoKillLogic.getEachRoundPrize(matchbean.getGame_id(), matchbean.getTurn_id() - 1, ses.getRoleid(), 1, 1) + "金" + 
             "," + SanGuoKillLogic.getEachRoundPrize(matchbean.getGame_id(), matchbean.getTurn_id() - 1, ses.getRoleid(), 0, 0) + "-" + 
             SanGuoKillLogic.getEachRoundPrize(matchbean.getGame_id(), matchbean.getTurn_id() - 1, ses.getRoleid(), 0, 1) + "银");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else if (SanGuoKillLogic.getEachRoundPrize(matchbean.getGame_id(), matchbean.getTurn_id() - 1, ses.getRoleid(), 1, 0) > 0L) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(12);
           gpibean.setContent("你可能得到奖励" + SanGuoKillLogic.getEachRoundPrize(matchbean.getGame_id(), matchbean.getTurn_id() - 1, ses.getRoleid(), 1, 0) + 
             "-" + SanGuoKillLogic.getEachRoundPrize(matchbean.getGame_id(), matchbean.getTurn_id() - 1, ses.getRoleid(), 1, 1) + "金");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else if (SanGuoKillLogic.getEachRoundPrize(matchbean.getGame_id(), matchbean.getTurn_id() - 1, ses.getRoleid(), 0, 0) > 0L) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(12);
           gpibean.setContent("你可能得到奖励" + SanGuoKillLogic.getEachRoundPrize(matchbean.getGame_id(), matchbean.getTurn_id() - 1, ses.getRoleid(), 0, 0) + "-" + 
             SanGuoKillLogic.getEachRoundPrize(matchbean.getGame_id(), matchbean.getTurn_id() - 1, ses.getRoleid(), 0, 1) + "银");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("第一轮战绩");
         gpibean.setAct_id(4503);
         gpibean.setP1(matchbean.getGame_id());
         gpibean.setP2(2);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (type == 4) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("决赛:" + matchbean.getPlayname1_1());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("VS");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(matchbean.getPlayname1_2());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("季军赛:" + matchbean.getPlayname2_1());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("VS");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(matchbean.getPlayname2_2());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("五六名:" + matchbean.getPlayname3_1());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("VS");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(matchbean.getPlayname3_2());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("七八名:" + matchbean.getPlayname4_1());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("VS");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(matchbean.getPlayname4_2());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         if ((SanGuoKillLogic.getEachRoundPrize(matchbean.getGame_id(), matchbean.getTurn_id() - 1, ses.getRoleid(), 1, 0) > 0L) && (SanGuoKillLogic.getEachRoundPrize(matchbean.getGame_id(), matchbean.getTurn_id() - 1, ses.getRoleid(), 0, 0) > 0L)) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(12);
           gpibean.setContent("你可能得到奖励" + SanGuoKillLogic.getEachRoundPrize(matchbean.getGame_id(), matchbean.getTurn_id() - 1, ses.getRoleid(), 1, 0) + 
             "-" + SanGuoKillLogic.getEachRoundPrize(matchbean.getGame_id(), matchbean.getTurn_id() - 1, ses.getRoleid(), 1, 1) + "金" + 
             "," + SanGuoKillLogic.getEachRoundPrize(matchbean.getGame_id(), matchbean.getTurn_id() - 1, ses.getRoleid(), 0, 0) + "-" + 
             SanGuoKillLogic.getEachRoundPrize(matchbean.getGame_id(), matchbean.getTurn_id() - 1, ses.getRoleid(), 0, 1) + "银");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         } else if (SanGuoKillLogic.getEachRoundPrize(matchbean.getGame_id(), matchbean.getTurn_id() - 1, ses.getRoleid(), 1, 0) > 0L) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(12);
           gpibean.setContent("你可能得到奖励" + SanGuoKillLogic.getEachRoundPrize(matchbean.getGame_id(), matchbean.getTurn_id() - 1, ses.getRoleid(), 1, 0) + 
             "-" + SanGuoKillLogic.getEachRoundPrize(matchbean.getGame_id(), matchbean.getTurn_id() - 1, ses.getRoleid(), 1, 1) + "金");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         } else if (SanGuoKillLogic.getEachRoundPrize(matchbean.getGame_id(), matchbean.getTurn_id() - 1, ses.getRoleid(), 0, 0) > 0L) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(12);
           gpibean.setContent("你可能得到奖励" + SanGuoKillLogic.getEachRoundPrize(matchbean.getGame_id(), matchbean.getTurn_id() - 1, ses.getRoleid(), 0, 0) + "-" + 
             SanGuoKillLogic.getEachRoundPrize(matchbean.getGame_id(), matchbean.getTurn_id() - 1, ses.getRoleid(), 0, 1) + "银");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("第二战绩");
         gpibean.setAct_id(4503);
         gpibean.setP1(matchbean.getGame_id());
         gpibean.setP2(3);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("第一轮战绩");
         gpibean.setAct_id(4503);
         gpibean.setP1(matchbean.getGame_id());
         gpibean.setP2(2);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       ArrayList list = SanGuoKillLogic.getRoleGoldSilver(matchbean.getGame_id(), ses.getRoleid());
       if (list.size() > 0) {
         for (int i = 0; i < list.size(); i++) {
           String mes = "";
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           if (type == 2) {
             mes = ",第一轮比武中";
           } else if (type == 3) {
             if ((matchbean.getPlay1_1() == ((SanGuoKill_item)list.get(i)).getG_id()) || (((SanGuoKill_item)list.get(i)).getG_id() == matchbean.getPlay1_2()) || (((SanGuoKill_item)list.get(i)).getG_id() == matchbean.getPlay2_1()) || (((SanGuoKill_item)list.get(i)).getG_id() == matchbean.getPlay2_2())) {
               mes = ",前四名比武中";
             }
             if ((matchbean.getPlay3_1() == ((SanGuoKill_item)list.get(i)).getG_id()) || (((SanGuoKill_item)list.get(i)).getG_id() == matchbean.getPlay3_2()) || (((SanGuoKill_item)list.get(i)).getG_id() == matchbean.getPlay4_1()) || (((SanGuoKill_item)list.get(i)).getG_id() == matchbean.getPlay4_2()))
               mes = ",后四名比武中";
           }
           else if (type == 4) {
             if ((matchbean.getPlay1_1() == ((SanGuoKill_item)list.get(i)).getG_id()) || (((SanGuoKill_item)list.get(i)).getG_id() == matchbean.getPlay1_2()))
               mes = ",决赛比武中";
             else if ((((SanGuoKill_item)list.get(i)).getG_id() == matchbean.getPlay2_1()) || (((SanGuoKill_item)list.get(i)).getG_id() == matchbean.getPlay2_2())) {
               mes = ",季军赛比武中";
             }
             if ((matchbean.getPlay3_1() == ((SanGuoKill_item)list.get(i)).getG_id()) || (((SanGuoKill_item)list.get(i)).getG_id() == matchbean.getPlay3_2()))
               mes = ",五六名比武中";
             else if ((((SanGuoKill_item)list.get(i)).getG_id() == matchbean.getPlay4_1()) || (((SanGuoKill_item)list.get(i)).getG_id() == matchbean.getPlay4_2())) {
               mes = ",七八名比武中";
             }
           }
           if (((SanGuoKill_item)list.get(i)).getType() == 1)
             gpibean.setContent("您声援" + SanGuoKillLogic.getfujiangname(((SanGuoKill_item)list.get(i)).getG_id()) + ((SanGuoKill_item)list.get(i)).getGold() + "金" + mes);
           else {
             gpibean.setContent("您声援" + SanGuoKillLogic.getfujiangname(((SanGuoKill_item)list.get(i)).getG_id()) + ((SanGuoKill_item)list.get(i)).getSilver() + "银" + mes);
           }
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
 
       if (matchbean.getGame_id() > 1) {
         SanGuoKill_item logs = SanGuoKillLogic.getlog(matchbean.getGame_id() - 1);
         if (logs != null)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("上届奖励总额" + logs.getRec_gold() + "金," + logs.getRec_sivler() + "两");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("上届获奖排名");
         gpibean.setAct_id(4502);
         gpibean.setP1(matchbean.getGame_id() > 1 ? matchbean.getGame_id() - 1 : 1);
         gpibean.setP2(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("历史查询");
       gpibean.setAct_id(4508);
       gpibean.setP1(matchbean.getGame_id());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("声援记录");
       gpibean.setAct_id(4505);
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("奖励排行");
       gpibean.setAct_id(4506);
       gpibean.setP1(1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("游戏规则");
       gpibean.setAct_id(4507);
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_XiYouKill_add(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int gamdid = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(4501);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("西游杀");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(4500);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("您现有" + TempLogic.getUserGold(ses.getRoleid()) + "金砖," + TempLogic.getUserMoney(ses.getRoleid()) + "银两");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("声援" + SanGuoKillLogic.getfujiangname(gid) + "金:(100-1000金)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("100");
     gpibean.setAct_id(4504);
     gpibean.setP1(100);
     gpibean.setP2(1);
     gpibean.setP3(gamdid);
     gpibean.setP4(gid);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("300");
     gpibean.setAct_id(4504);
     gpibean.setP1(300);
     gpibean.setP2(1);
     gpibean.setP3(gamdid);
     gpibean.setP4(gid);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("500");
     gpibean.setAct_id(4504);
     gpibean.setP1(500);
     gpibean.setP2(1);
     gpibean.setP3(gamdid);
     gpibean.setP4(gid);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("1000");
     gpibean.setAct_id(4504);
     gpibean.setP1(1000);
     gpibean.setP2(1);
     gpibean.setP3(gamdid);
     gpibean.setP4(gid);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("声援" + SanGuoKillLogic.getfujiangname(gid) + "银两:(1000-10万)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("1千");
     gpibean.setAct_id(4504);
     gpibean.setP1(1000);
     gpibean.setP2(2);
     gpibean.setP3(gamdid);
     gpibean.setP4(gid);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("3千");
     gpibean.setAct_id(4504);
     gpibean.setP1(3000);
     gpibean.setP2(2);
     gpibean.setP3(gamdid);
     gpibean.setP4(gid);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("5千");
     gpibean.setAct_id(4504);
     gpibean.setP1(5000);
     gpibean.setP2(2);
     gpibean.setP3(gamdid);
     gpibean.setP4(gid);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("1万");
     gpibean.setAct_id(4504);
     gpibean.setP1(10000);
     gpibean.setP2(2);
     gpibean.setP3(gamdid);
     gpibean.setP4(gid);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("3万");
     gpibean.setAct_id(4504);
     gpibean.setP1(30000);
     gpibean.setP2(2);
     gpibean.setP3(gamdid);
     gpibean.setP4(gid);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("5万");
     gpibean.setAct_id(4504);
     gpibean.setP1(50000);
     gpibean.setP2(2);
     gpibean.setP3(gamdid);
     gpibean.setP4(gid);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("10万");
     gpibean.setAct_id(4504);
     gpibean.setP1(100000);
     gpibean.setP2(2);
     gpibean.setP3(gamdid);
     gpibean.setP4(gid);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     String strUserMoney = null;
     if (Goods_Logic.getUserGoodsCount(ses.getRoleid(), 123) > 0)
     {
       strUserMoney = strUserMoney + Goods_Logic.getUserGoodsCount(ses.getRoleid(), 123) + "个1000代金券";
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("1000代金券");
       gpibean.setAct_id(4504);
       gpibean.setP1(1000);
       gpibean.setP2(10);
       gpibean.setP3(gamdid);
       gpibean.setP4(gid);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (Goods_Logic.getUserGoodsCount(ses.getRoleid(), 124) > 0)
     {
       strUserMoney = strUserMoney + Goods_Logic.getUserGoodsCount(ses.getRoleid(), 124) + "个2000代金券";
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("2000代金券");
       gpibean.setAct_id(4504);
       gpibean.setP1(2000);
       gpibean.setP2(10);
       gpibean.setP3(gamdid);
       gpibean.setP4(gid);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("其他金额:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("金:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(30);
     gpibean.setContent("");
     gpibean.setP1(4);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("银:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(30);
     gpibean.setContent("");
     gpibean.setP1(6);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("确定");
     gpibean.setAct_id(4504);
     gpibean.setP1(0);
     gpibean.setP2(0);
     gpibean.setP3(gamdid);
     gpibean.setP4(gid);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_XiYouKill_add_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int money = req.getP1();
     int type = req.getP2();
     int gameid = req.getP3();
     int gid = req.getP4();
     int gold = 0;
     int silver = 0;
 
     if ((RequestProcess.filter.containKeyword(req.getP_str1().trim())) || (SanGuoUtil.checkFilter(req.getP_str1().trim()))) {
       RequestProcess.sendMsgBox(rps, "输入内容不合法，请重新输入");
       return 1;
     }
     if (type == 0) {
       try {
         if ((req.getP_str1().trim().equals("")) || (req.getP_str1().trim() == null))
           gold = 0;
         else
           gold = Integer.parseInt(req.getP_str1().trim());
       }
       catch (Exception e) {
         RequestProcess.sendMsgBox(rps, "输入不合法,请重新输入!");
         return 1;
       }
       try {
         if ((req.getP_str2().trim().equals("")) || (req.getP_str2().trim() == null))
           silver = 0;
         else
           silver = Integer.parseInt(req.getP_str2().trim());
       }
       catch (Exception e)
       {
         RequestProcess.sendMsgBox(rps, "输入不合法,请重新输入!");
         return 1;
       }
     }
     else if (type == 10)
     {
       silver = money;
     } else if (type == 1) {
       gold = money;
     } else if (type == 2) {
       silver = money;
     }
 
     LoanAccBean laBean = LoanLogic.getUserLoanInfo(ses.getRoleid());
     if ((laBean != null) && (laBean.getLoan_gold() > 0))
     {
       RequestProcess.sendMsgBox(rps, "您的金砖借款尚未还清,暂时不能使用娱乐场功能.");
       return 1;
     }
     SanGuoKillBean bean1 = SanGuoKillDAO.getzhanji(gameid, 1);
     if (bean1.getState() == 1) {
       RequestProcess.sendMsgBox(rps, "这轮已经开始,不能声援自己的武将");
       return 1;
     }
 
     SanGuoKill_item bean = null;
     bean = SanGuoKillLogic.getRoleGoldSilverCount(gameid, ses.getRoleid(), gid);
     if (bean == null) {
       bean = new SanGuoKill_item();
       bean.setGold(0);
       bean.setSilver(0);
     }
     if (type == 10) {
       int r1 = 0;
       if ((silver < 1000) || (silver > 100000)) {
         RequestProcess.sendMsgBox(rps, "输入范围不正确,请重新输入!");
         return 1;
       }if (TempLogic.getUserMoney(ses.getRoleid()) < silver) {
         RequestProcess.sendMsgBox(rps, "你的银子不足");
         return 1;
       }if (bean.getSilver() + silver > 100000) {
         RequestProcess.sendMsgBox(rps, "你声援的银子已经超过的最大声援银两");
         return 1;
       }
       if (silver == 1000)
       {
         MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 123);
         if (mgb != null)
         {
           r1 = Goods_Logic.userAddGoods(ses.getRoleid(), 123, -1, 2);
         }
         else
         {
           RequestProcess.sendMsgBox(rps, "您没有1000两代金券");
           return 1;
         }
       } else if (silver == 2000)
       {
         MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 124);
         if (mgb != null)
         {
           r1 = Goods_Logic.userAddGoods(ses.getRoleid(), 124, -1, 2);
         }
         else
         {
           RequestProcess.sendMsgBox(rps, "您没有2000两代金券");
           return 1;
         }
       }
 
       if (r1 == 1) {
         if (SanGuoKillDAO.check_xiyouitem(gameid, ses.getRoleid(), 0, gid) > 0)
           SanGuoKillDAO.update_xiyoukill_item(gameid, ses.getRoleid(), gid, 0, silver);
         else {
           SanGuoKillDAO.intsert_xiyoukill_item(gameid, ses.getRoleid(), gid, 0, silver);
         }
         SanGuoKillLogic.cleargetGoldSivler(gameid);
         SanGuoKillLogic.cleargetRoleGoldSilver(gameid, ses.getRoleid());
         SanGuoKillLogic.cleargetRoleGoldSilverCount(gameid, ses.getRoleid());
         SanGuoKillLogic.cleargetRoleList(0, 80);
 
         RequestProcess.sendMsgBox(rps, "你成功声援" + silver + "两代金券");
         req.setP1(gid);
         req.setP2(gameid);
         req.setP3(0);
         req.setP4(0);
         send_XiYouKill_add(req, rps, ses);
         return 1;
       }
       RequestProcess.sendMsgBox(rps, "声援失败");
     }
     else if (type == 1) {
       String mes = "";
       if ((gold < 100) || (gold > 1000)) {
         RequestProcess.sendMsgBox(rps, "输入范围不正确,请重新输入!");
         return 1;
       }if (TempLogic.getUserGold(ses.getRoleid()) < gold) {
         RequestProcess.sendMsgBox(rps, "你的金子不足");
         return 1;
       }if (bean.getGold() + gold > 1000) {
         RequestProcess.sendMsgBox(rps, "你声援的金子已经超过的最大声援金数");
         return 1;
       }
 
       int rg = TempLogic.userAddGold(ses.getRoleid(), -gold, 95, 0, 0);
       if (rg == 1) {
         int r1 = 0;
         if (SanGuoKillDAO.check_xiyouitem(gameid, ses.getRoleid(), 1, gid) > 0)
           r1 = SanGuoKillDAO.update_xiyoukill_item(gameid, ses.getRoleid(), gid, 1, gold);
         else {
           r1 = SanGuoKillDAO.intsert_xiyoukill_item(gameid, ses.getRoleid(), gid, 1, gold);
         }
 
         SanGuoKillLogic.cleargetGoldSivler(gameid);
         SanGuoKillLogic.cleargetRoleGoldSilver(gameid, ses.getRoleid());
         SanGuoKillLogic.cleargetRoleGoldSilverCount(gameid, ses.getRoleid());
         SanGuoKillLogic.cleargetRoleList(0, 80);
         if (r1 == 1) {
           mes = "你成功声援" + gold + "金";
         }
 
         RequestProcess.sendMsgBox(rps, mes);
         req.setP1(gid);
         req.setP2(gameid);
         req.setP3(0);
         req.setP4(0);
         send_XiYouKill_add(req, rps, ses);
       }
     } else { if (type == 2) {
         String mes = "";
         if ((silver < 1000) || (silver > 100000)) {
           RequestProcess.sendMsgBox(rps, "输入范围不正确,请重新输入!");
           return 1;
         }if (TempLogic.getUserMoney(ses.getRoleid()) < silver) {
           RequestProcess.sendMsgBox(rps, "你的银子不足");
           return 1;
         }if (bean.getSilver() + silver > 100000) {
           RequestProcess.sendMsgBox(rps, "你声援的银子已经超过的最大声援银两");
           return 1;
         }
         int rs = TempLogic.userAddMoney(ses.getRoleid(), -silver, 95, 0, 0);
         if (rs == 1) {
           int r1 = 0;
           if (SanGuoKillDAO.check_xiyouitem(gameid, ses.getRoleid(), 0, gid) > 0)
             r1 = SanGuoKillDAO.update_xiyoukill_item(gameid, ses.getRoleid(), gid, 0, silver);
           else {
             r1 = SanGuoKillDAO.intsert_xiyoukill_item(gameid, ses.getRoleid(), gid, 0, silver);
           }
 
           SanGuoKillLogic.cleargetGoldSivler(gameid);
           SanGuoKillLogic.cleargetRoleGoldSilver(gameid, ses.getRoleid());
           SanGuoKillLogic.cleargetRoleGoldSilverCount(gameid, ses.getRoleid());
           SanGuoKillLogic.cleargetRoleList(0, 80);
           if (r1 == 1) {
             mes = "你成功声援" + silver + "银";
           }
         }
 
         RequestProcess.sendMsgBox(rps, mes);
         req.setP1(gid);
         req.setP2(gameid);
         req.setP3(0);
         req.setP4(0);
         send_XiYouKill_add(req, rps, ses);
         return 1;
       }if (type == 0) {
         int is_gold = 0;
         int is_silver = 0;
         if ((gold < 100) || (gold > 1000) || (TempLogic.getUserGold(ses.getRoleid()) < gold) || (bean.getGold() + gold > 1000))
           is_gold = -1;
         else {
           is_gold = 1;
         }
         if ((silver < 1000) || (silver > 100000) || (TempLogic.getUserMoney(ses.getRoleid()) < silver) || (bean.getSilver() + silver > 100000))
           is_silver = -1;
         else {
           is_silver = 1;
         }
 
         if ((is_gold > 0) && (is_silver > 0)) {
           String mes = "";
           int rg = TempLogic.userAddGold(ses.getRoleid(), -gold, 95, 0, 0);
           if (rg == 1) {
             int r1 = 0;
             if (SanGuoKillDAO.check_xiyouitem(gameid, ses.getRoleid(), 1, gid) > 0)
               r1 = SanGuoKillDAO.update_xiyoukill_item(gameid, ses.getRoleid(), gid, 1, gold);
             else {
               r1 = SanGuoKillDAO.intsert_xiyoukill_item(gameid, ses.getRoleid(), gid, 1, gold);
             }
 
             SanGuoKillLogic.cleargetGoldSivler(gameid);
             SanGuoKillLogic.cleargetRoleGoldSilver(gameid, ses.getRoleid());
             SanGuoKillLogic.cleargetRoleGoldSilverCount(gameid, ses.getRoleid());
             SanGuoKillLogic.cleargetRoleList(0, 80);
             if (r1 == 1) {
               mes = "你成功声援" + gold + "金";
             }
 
           }
 
           int rs = TempLogic.userAddMoney(ses.getRoleid(), -silver, 95, 0, 0);
           if (rs == 1) {
             int r1 = 0;
             if (SanGuoKillDAO.check_xiyouitem(gameid, ses.getRoleid(), 0, gid) > 0)
               r1 = SanGuoKillDAO.update_xiyoukill_item(gameid, ses.getRoleid(), gid, 0, silver);
             else {
               r1 = SanGuoKillDAO.intsert_xiyoukill_item(gameid, ses.getRoleid(), gid, 0, silver);
             }
 
             SanGuoKillLogic.cleargetGoldSivler(gameid);
             SanGuoKillLogic.cleargetRoleGoldSilver(gameid, ses.getRoleid());
             SanGuoKillLogic.cleargetRoleGoldSilverCount(gameid, ses.getRoleid());
             SanGuoKillLogic.cleargetRoleList(0, 80);
             if (r1 == 1) {
               mes = mes + "," + silver + "银";
             }
           }
 
           RequestProcess.sendMsgBox(rps, mes);
           req.setP1(gid);
           req.setP2(gameid);
           req.setP3(0);
           req.setP4(0);
           send_XiYouKill_add(req, rps, ses);
           return 1;
         }if ((is_gold > 0) && (is_silver < 0)) {
           String mes = "";
           int rg = TempLogic.userAddGold(ses.getRoleid(), -gold, 95, 0, 0);
           if (rg == 1) {
             int r1 = 0;
             if (SanGuoKillDAO.check_xiyouitem(gameid, ses.getRoleid(), 1, gid) > 0)
               r1 = SanGuoKillDAO.update_xiyoukill_item(gameid, ses.getRoleid(), gid, 1, gold);
             else {
               r1 = SanGuoKillDAO.intsert_xiyoukill_item(gameid, ses.getRoleid(), gid, 1, gold);
             }
 
             SanGuoKillLogic.cleargetGoldSivler(gameid);
             SanGuoKillLogic.cleargetRoleGoldSilver(gameid, ses.getRoleid());
             SanGuoKillLogic.cleargetRoleGoldSilverCount(gameid, ses.getRoleid());
             SanGuoKillLogic.cleargetRoleList(0, 80);
             if (r1 == 1) {
               mes = "你成功声援" + gold + "金";
             }
           }
 
           RequestProcess.sendMsgBox(rps, mes);
           req.setP1(gid);
           req.setP2(gameid);
           req.setP3(0);
           req.setP4(0);
           send_XiYouKill_add(req, rps, ses);
           return 1;
         }if ((is_silver > 0) && (is_gold < 0)) {
           String mes = "";
           int rs = TempLogic.userAddMoney(ses.getRoleid(), -silver, 95, 0, 0);
           if (rs == 1) {
             int r1 = 0;
             if (SanGuoKillDAO.check_xiyouitem(gameid, ses.getRoleid(), 0, gid) > 0)
               r1 = SanGuoKillDAO.update_xiyoukill_item(gameid, ses.getRoleid(), gid, 0, silver);
             else {
               r1 = SanGuoKillDAO.intsert_xiyoukill_item(gameid, ses.getRoleid(), gid, 0, silver);
             }
 
             SanGuoKillLogic.cleargetGoldSivler(gameid);
             SanGuoKillLogic.cleargetRoleGoldSilver(gameid, ses.getRoleid());
             SanGuoKillLogic.cleargetRoleGoldSilverCount(gameid, ses.getRoleid());
             SanGuoKillLogic.cleargetRoleList(0, 80);
             if (r1 == 1) {
               mes = "你成功声援" + silver + "银";
             }
           }
 
           RequestProcess.sendMsgBox(rps, mes);
           req.setP1(gid);
           req.setP2(gameid);
           req.setP3(0);
           req.setP4(0);
           send_XiYouKill_add(req, rps, ses);
           return 1;
         }
         if (gold > 0) {
           if ((gold < 100) || (gold > 1000)) {
             RequestProcess.sendMsgBox(rps, "输入范围不正确,请重新输入!");
             return 1;
           }if (TempLogic.getUserGold(ses.getRoleid()) < gold) {
             RequestProcess.sendMsgBox(rps, "你的金子不足");
             return 1;
           }if (bean.getGold() + gold > 1000) {
             RequestProcess.sendMsgBox(rps, "你声援的金子已经超过的最大声援金数");
             return 1;
           }
         } else if (silver > 0) {
           if ((silver < 1000) || (silver > 100000)) {
             RequestProcess.sendMsgBox(rps, "输入范围不正确,请重新输入!");
             return 1;
           }if (TempLogic.getUserMoney(ses.getRoleid()) < silver) {
             RequestProcess.sendMsgBox(rps, "你的银子不足");
             return 1;
           }if (bean.getSilver() + silver > 100000) {
             RequestProcess.sendMsgBox(rps, "你声援的银子已经超过的最大声援银两");
             return 1;
           }
         } else {
           if ((gold < 100) || (gold > 1000)) {
             RequestProcess.sendMsgBox(rps, "输入范围不正确,请重新输入!");
             return 1;
           }if (TempLogic.getUserGold(ses.getRoleid()) < gold) {
             RequestProcess.sendMsgBox(rps, "你的金子不足");
             return 1;
           }if (bean.getGold() + gold > 1000) {
             RequestProcess.sendMsgBox(rps, "你声援的金子已经超过的最大声援金数");
             return 1;
           }
 
           if ((silver < 1000) || (silver > 100000)) {
             RequestProcess.sendMsgBox(rps, "输入范围不正确,请重新输入!");
             return 1;
           }if (TempLogic.getUserMoney(ses.getRoleid()) < silver) {
             RequestProcess.sendMsgBox(rps, "你的银子不足");
             return 1;
           }if (bean.getSilver() + silver > 100000) {
             RequestProcess.sendMsgBox(rps, "你声援的银子已经超过的最大声援银两");
             return 1;
           }
         }
 
       }
 
     }
 
     return 1;
   }
 
   public static int send_XiYouKill_results(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int gameid = req.getP1();
     int turnid = req.getP2();
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(4503);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("战绩");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(4500);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SanGuoKillBean bean = SanGuoKillLogic.getzhanji(gameid, turnid);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("第" + (turnid - 1) + "轮:" + bean.getWinname1());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("战胜");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(bean.getWin1() == bean.getPlay1_1() ? bean.getPlayname1_2() : bean.getPlayname1_1());
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("第" + (turnid - 1) + "轮:" + bean.getWinname2());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("战胜");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(bean.getWin2() == bean.getPlay2_1() ? bean.getPlayname2_2() : bean.getPlayname2_1());
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("第" + (turnid - 1) + "轮:" + bean.getWinname3());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("战胜");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(bean.getWin3() == bean.getPlay3_1() ? bean.getPlayname3_2() : bean.getPlayname3_1());
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("第" + (turnid - 1) + "轮:" + bean.getWinname4());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("战胜");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(bean.getWin4() == bean.getPlay4_1() ? bean.getPlayname4_2() : bean.getPlayname4_1());
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_XiYouKill_prize_list(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gameid = req.getP1();
     int type = req.getP2();
     int pageid = req.getP5();
     boolean flag = true;
 
     gpPack.setPage_id(4502);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("获奖排行");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(4500);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (type == 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("金排行");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("银排行");
       gpibean.setAct_id(4502);
       gpibean.setP1(gameid);
       gpibean.setP2(2);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     if (type == 2)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("金排行");
       gpibean.setAct_id(4502);
       gpibean.setP1(gameid);
       gpibean.setP2(1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("银排行");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     ArrayList logs = SanGuoKillLogic.getPrizeList(gameid, type, pageid, 80);
     if (logs.size() >= 80) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(4502);
       gpibean.setP1(gameid);
       gpibean.setP2(type);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (pageid > 0) {
       if ((logs.size() < 80) && (logs.size() > 0)) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更多");
         gpibean.setAct_id(4502);
         gpibean.setP1(gameid);
         gpibean.setP2(type);
         gpibean.setP5(0);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (logs.size() == 0) {
         req.setP5(0);
         req.setP1(gameid);
         req.setP2(type);
         send_XiYouKill_prize_list(req, rps, ses);
         return 1;
       }
     }
     if (logs.size() == 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("无获奖排行");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       for (int i = 0; i < logs.size(); i++) {
         SanGuoKill_item bean = (SanGuoKill_item)logs.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(i + 1 + ".");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(User.loadUserRole(bean.getUserid()).getName());
         gpibean.setAct_id(780);
         gpibean.setP1(bean.getUserid());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("获得" + (type == 1 ? bean.getRec_gold() + "金" : new StringBuilder(String.valueOf(bean.getRec_sivler())).append("银").toString()));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_XiYouKill_history(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int Nowgameid = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(4508);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("历史查询");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(4500);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int pageid = req.getP5();
     ArrayList list = SanGuoKillLogic.getallgameid(pageid, 80);
 
     if (list.size() >= 80) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(4508);
       gpibean.setP1(Nowgameid);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (pageid > 0) {
       if ((list.size() < 80) && (list.size() > 0)) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更多");
         gpibean.setAct_id(4508);
         gpibean.setP1(Nowgameid);
         gpibean.setP5(0);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (list.size() == 0) {
         req.setP5(0);
         req.setP1(Nowgameid);
         send_XiYouKill_history(req, rps, ses);
         return 1;
       }
     }
     for (int i = 0; i < list.size(); i++) {
       int game_id = ((SanGuoKill_item)list.get(i)).getGame_id();
       if (Nowgameid != game_id) {
         String str = "";
         SanGuoKillBean bean = SanGuoKillLogic.getzhanji(game_id, 4);
 
         str = "第" + game_id + "届名次:" + bean.getWinname1() + "," + (
           bean.getWin1() == bean.getPlay1_1() ? bean.getPlayname1_2() : bean.getPlayname1_1()) + "," + 
           bean.getWinname2() + "," + (bean.getWin2() == bean.getPlay2_1() ? bean.getPlayname2_2() : bean.getPlayname2_1()) + "," + 
           bean.getWinname3() + "," + (
           bean.getWin3() == bean.getPlay3_1() ? bean.getPlayname3_2() : bean.getPlayname3_1()) + "," + 
           bean.getWinname4() + "," + (
           bean.getWin4() == bean.getPlay4_1() ? bean.getPlayname4_2() : bean.getPlayname4_1());
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(str);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_XiYouKill_Rewards_ranking(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
     int pageid = req.getP5();
     boolean flag = true;
 
     gpPack.setPage_id(4506);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("奖励排行");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(4500);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (type == 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("金排行");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("银排行");
       gpibean.setAct_id(4506);
       gpibean.setP1(2);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     if (type == 2) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("金排行");
       gpibean.setAct_id(4506);
       gpibean.setP1(1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("银排行");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     ArrayList list = SanGuoKillLogic.getReclogs(type, pageid, 80);
 
     if (list.size() >= 80) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(4506);
       gpibean.setP1(type);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (pageid > 0) {
       if ((list.size() < 80) && (list.size() > 0)) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更多");
         gpibean.setAct_id(4506);
         gpibean.setP1(type);
         gpibean.setP5(0);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (list.size() == 0) {
         req.setP1(type);
         req.setP5(0);
         send_XiYouKill_Rewards_ranking(req, rps, ses);
         return 1;
       }
     }
     for (int i = 0; i < list.size(); i++)
     {
       if (type == 1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(i + 1 + ".");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(User.loadUserRole(((SanGuoKill_item)list.get(i)).getUserid()).getName());
         gpibean.setAct_id(780);
         gpibean.setP1(((SanGuoKill_item)list.get(i)).getUserid());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("获得" + ((SanGuoKill_item)list.get(i)).getRec_gold() + "金砖的奖励");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(i + 1 + ".");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(User.loadUserRole(((SanGuoKill_item)list.get(i)).getUserid()).getName());
         gpibean.setAct_id(780);
         gpibean.setP1(((SanGuoKill_item)list.get(i)).getUserid());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("获得" + ((SanGuoKill_item)list.get(i)).getRec_sivler() + "银两的奖励");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_XiYouKill_record(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(4505);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("声援记录");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(4500);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int pageid = req.getP5();
     ArrayList list = SanGuoKillLogic.getRoleList(ses.getRoleid(), pageid, 80);
 
     if (list.size() >= 80) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(4505);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (pageid > 0) {
       if ((list.size() < 80) && (list.size() > 0)) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更多");
         gpibean.setAct_id(4505);
         gpibean.setP5(0);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (list.size() == 0) {
         req.setP5(0);
         send_XiYouKill_record(req, rps, ses);
         return 1;
       }
     }
     for (int i = 0; i < list.size(); i++) {
       int game_id = ((SanGuoKill_item)list.get(i)).getGame_id();
 
       ArrayList listtemp = SanGuoKillLogic.getRoleGoldSilver(game_id, ses.getRoleid());
 
       if (listtemp.size() > 0)
       {
         String str = i + 1 + ".第" + game_id + "届西游杀你声援";
         for (int j = 0; j < listtemp.size(); j++) {
           if (((SanGuoKill_item)listtemp.get(j)).getType() == 1)
             str = str + SanGuoKillLogic.getfujiangname(((SanGuoKill_item)listtemp.get(j)).getG_id()) + ((SanGuoKill_item)listtemp.get(j)).getGold() + "金.";
           else {
             str = str + SanGuoKillLogic.getfujiangname(((SanGuoKill_item)listtemp.get(j)).getG_id()) + ((SanGuoKill_item)listtemp.get(j)).getSilver() + "银.";
           }
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(str);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_XiYouKill_rules(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(4507);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("游戏规则");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(4500);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("1.每局会有随机8位知名武将上场比武");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("2.玩家可以选择声援自己支持的武将,每轮只能声援四个武将");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("3.比武结束以后,获胜武将得到相应名次的奖金,而自己可以分享声援武将的部分奖金");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("4.奖金规则:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("冠军奖励总声援的30%");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("亚军奖励总声援的20%");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("季军奖励总声援的20%");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("第四奖励总声援的12%");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("第五奖励总声援的8%");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("第六奖励总声援的5%");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("第七奖励总声援的3%");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("第八奖励总声援的2%");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("5.参赛武将奋战辛苦,取得前三名的武将留下其名次奖金的5%作为奖励,其余部分分给声援玩家.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("6.未取得前三名的武将,愧对声援者的支持,将其奖励毫无保留全部分给声援玩家.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("7.声明:比赛结果会受武将自身武力,运势,以及当天发挥情况影响,不能保证任何武将肯定获胜或失败.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestSanGuoKill
 * JD-Core Version:    0.6.2
 */