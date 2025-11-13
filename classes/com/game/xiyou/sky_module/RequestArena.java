  package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.ChiBiUser;
 import com.game.xiyou.bean.FightResult;
import com.game.xiyou.bean.FightVideoTapeBean;
import com.game.xiyou.bean.MAF_Player;
 import com.game.xiyou.bean.MAF_Religion_Bean;
 import com.game.xiyou.bean.MyReligion_Bean;
 import com.game.xiyou.bean.Religion_Bean;
 import com.game.xiyou.bean.Role;
 import com.game.xiyou.bean.SectFight;
 import com.game.xiyou.bean.SectFightDurability;
 import com.game.xiyou.bean.SectPkUser;
 import com.game.xiyou.bean.SectQualifyBean;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.db.FightDAO;
 import com.game.xiyou.db.SectFightDAO;
 import com.game.xiyou.fight.ArenaSessionManager;
 import com.game.xiyou.fight.ChiBiFightManager;
 import com.game.xiyou.fight.DuelFightManager;
 import com.game.xiyou.fight.SectFightManager;
 import com.game.xiyou.fight.Sect_qualification;
 import com.game.xiyou.fight.ShenQuanManager;
 import com.game.xiyou.logic.AccomplishmentLogic;
 import com.game.xiyou.logic.FightVideoTapeLogic;
 import com.game.xiyou.logic.ReligionLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.SectFightLogic;
 import com.game.xiyou.logic.SiteLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_List_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_TAB;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.Date;
 import java.util.HashMap;
 import java.util.Hashtable;
 import java.util.Iterator;
 
public class RequestArena
{
    public static int send_arenaindex(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        int iRet = 0;
        final boolean flag = true;
        gpPack.setPage_id(1521);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        boolean is_arena_event = false;
        iRet = RequestMAF_Single.send_arena_index(req, ses, gpPack);
        if (1 == iRet) {
            is_arena_event = true;
        }
        else if (2 == iRet) {
            return 8;
        }
        iRet = RequestMAF_Religion.send_arena_index(req, ses, gpPack);
        if (1 == iRet) {
            is_arena_event = true;
        }
        else if (2 == iRet) {
            return 9;
        }
        if (Sect_qualification.fightTime.getTime() - System.currentTimeMillis() < 691200000L) {
            is_arena_event = true;
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("派战资格赛");
            gpibean.setAct_id(7201);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (Sect_qualification.isFighting()) {
                return 2;
            }
            if (SectFightLogic.showZGSStartTime()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("距比赛开始还有" + SectFightLogic.getZGSStartTime());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("周一至周五,每天20-21点");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        if (System.currentTimeMillis() > ChiBiFightManager.getBeginTime() - 691200000L) {
            is_arena_event = true;
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("大闹天宫");
            gpibean.setAct_id(1523);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (ChiBiFightManager.isOpen()) {
                return 3;
            }
            if (ChiBiFightManager.showFightStartLeavingTime()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("距离比赛开始还有" + ChiBiFightManager.getFightStartLeavingTime());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("每周一的21-22点比赛");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        if (System.currentTimeMillis() > ArenaSessionManager.getBeginTime() - 691200000L) {
            is_arena_event = true;
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("进入武神斗");
            gpibean.setAct_id(7200);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (ArenaSessionManager.isOpen()) {
                return 4;
            }
            if (ArenaSessionManager.showFightStartLeavingTime()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("距离比赛开始还有" + ArenaSessionManager.getFightStartLeavingTime());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("每周三、五的21-22点比赛");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        if (SectFightManager.applyBeginTime.getTime() - System.currentTimeMillis() < 691200000L) {
            is_arena_event = true;
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("教派大战");
            gpibean.setAct_id(7202);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (SectFightManager.isWaitTime()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("距报名还有:" + SectFightLogic.getApplyLeavingTime());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else if (SectFightManager.isApplyTime()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("距出对战表还有:" + SectFightLogic.getApplyEndLeavingTime());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else if (SectFightManager.isReadyFinalFight()) {
                if (SectFightLogic.showFinalFightLeavingTime()) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("距开战还有:" + SectFightLogic.getFinalFightLeavingTime());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("每周六、日20-22点进行");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
            }
            else if (SectFightManager.isReadySecondFight()) {
                if (SectFightLogic.showSecondFightLeavingTime()) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("距开战还有" + SectFightLogic.getSecondFightLeavingTime());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("每周六、日20-22点进行");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
            }
            else if (SectFightManager.isReadyFirstFight()) {
                if (SectFightLogic.showFirstFightLeavingTime()) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("距开战还有" + SectFightLogic.getFirstFightLeavingTime());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("每周六、日20-22点进行");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
            }
            if (System.currentTimeMillis() > ShenQuanManager.getBeginTime() && ShenQuanManager.getEndTime() > System.currentTimeMillis()) {
                return 12;
            }
        }
        if (ShenQuanManager.shenquankg) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("妙手神拳大会");
            gpibean.setAct_id(1700);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("每周四晚21-22点举行");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        if (!is_arena_event) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("擂台暂时无活动");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_sectpk_qualify_index(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final boolean flag = true;
        gpPack.setPage_id(1522);
        gpPack.setPage_type(1);
        gpPack.setTitle("派战资格赛");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1524);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        SectFightLogic.changeQualifyState();
        ses.removeAttribute("sect");
        final MyReligion_Bean myReligion = ReligionLogic.getUserReligion(ses.getRoleid());
        if (Sect_qualification.isWaitTime()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("距比赛开始还有:" + SectFightLogic.getZGSStartTime());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("刷新");
            gpibean.setAct_id(1522);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("入围列表");
            gpibean.setAct_id(1526);
            gpibean.setP1(2);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("奖励说明");
            gpibean.setAct_id(1527);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("比赛规则");
            gpibean.setAct_id(1528);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            final int year = Calendar.getInstance().get(1);
            final int month = Calendar.getInstance().get(2) + 1;
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("派战月榜");
            gpibean.setAct_id(1580);
            gpibean.setP1(year);
            gpibean.setP2(month);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            final ArrayList<SectQualifyBean> list = SectFightLogic.getSectQualifyBeanCache(Sect_qualification.contestid - 1);
            final SectFight sectFight = SectFightLogic.getSectQualifyByID(Sect_qualification.contestid - 1);
            if (list.size() != 0 && sectFight != null) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(String.valueOf(SanGuoUtil.getWeekOfDate(sectFight.getFirstfighttime())) + "战绩");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            int i = 0;
            for (final SectQualifyBean bean : list) {
                switch (++i) {
                    case 1: {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("冠军:");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        break;
                    }
                    case 2: {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("亚军:");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        break;
                    }
                    case 3: {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("季军:");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        break;
                    }
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(bean.getSectname());
                gpibean.setAct_id(1196);
                gpibean.setP1(bean.getSectid());
                gpibean.setP2(2);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent("(" + bean.getWintimes() + "胜)");
                gpibean.setAct_id(1529);
                gpibean.setP1(Sect_qualification.contestid - 1);
                gpibean.setP2(bean.getSectid());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                if (i >= 3) {
                    break;
                }
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("更多战绩");
            gpibean.setAct_id(1530);
            gpibean.setP1(Sect_qualification.contestid - 1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        else if (Sect_qualification.isFighting()) {
            if (myReligion != null) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("进入擂台为" + myReligion.getName() + "作战");
                gpibean.setAct_id(8002);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("离结束还有" + SectFightLogic.getZGSFightEndTime());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            final ArrayList<SectQualifyBean> list2 = SectFightLogic.getSectQualifyBean(Sect_qualification.contestid);
            int j = 0;
            for (final SectQualifyBean bean2 : list2) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(String.valueOf(++j) + ".");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(bean2.getSectname());
                gpibean.setAct_id(1196);
                gpibean.setP1(bean2.getSectid());
                gpibean.setP2(2);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("(");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(String.valueOf(bean2.getWintimes()) + "胜");
                gpibean.setAct_id(1529);
                gpibean.setP1(Sect_qualification.contestid);
                gpibean.setP2(bean2.getSectid());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(")");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_chibi_index(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final boolean flag = true;
        gpPack.setPage_id(1523);
        gpPack.setPage_type(2);
        gpPack.setTitle("大闹天宫");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(82);
        gpibean.setContent("890004");
        gpibean.setP4(180);
        gpibean.setP5(50);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        int chibiid = ChiBiFightManager.getChiBiFightid();
        if (ChiBiFightManager.isOpen()) {
            if (site.getId() != 50) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("进入大闹天宫");
                gpibean.setAct_id(1437);
                gpibean.setP1(50);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("刷新");
                gpibean.setAct_id(1523);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("刷新");
                gpibean.setAct_id(1523);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("距结束剩" + ChiBiFightManager.getFightEndLeavingTime());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent(String.valueOf(ChiBiFightManager.playerCount()) + "人参战");
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("花果山");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("(" + SanGuoLogic.getChiBiSieWinTimes(chibiid, ChiBiFightManager.HUAGUOSHAN) + "胜)");
            gpibean.setAct_id(1533);
            gpibean.setP1(ChiBiFightManager.HUAGUOSHAN);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            if (SanGuoLogic.getChiBiSieWinTimes(chibiid, ChiBiFightManager.HUAGUOSHAN) >= 100) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("VS天庭");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("VS天庭");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("(" + SanGuoLogic.getChiBiSieWinTimes(chibiid, ChiBiFightManager.TIANBING) + "胜)");
            gpibean.setAct_id(1533);
            gpibean.setP1(ChiBiFightManager.TIANBING);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            final ArrayList<FightResult> aalist = SanGuoLogic.getChiBiPlayerJf(chibiid);
            int j = 0;
            for (final FightResult bean : aalist) {
                ++j;
                if (bean.getP1() == ses.getRoleid()) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("您当前" + bean.getWinnum() + "战功,处于" + j + "名");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    break;
                }
            }
            int N = 0;
            if (aalist.size() % 50 > 0) {
                N = aalist.size() / 50;
                ++N;
            }
            else {
                N = aalist.size() / 50;
            }
            int pageid = req.getP5();
            if (pageid >= N) {
                pageid = 0;
            }
            if (N > 1) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("更多");
                gpibean.setAct_id(1523);
                gpibean.setP5(pageid + 1);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            int i;
            for (int start = i = pageid * 50; i < start + 50; ++i) {
                if (i >= aalist.size()) {
                    break;
                }
                final FightResult bean2 = aalist.get(i);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(String.valueOf(i + 1) + ".");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(bean2.getName1());
                gpibean.setAct_id(780);
                gpibean.setP1(bean2.getP1());
                gpibean.setP2(1523);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("(");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(String.valueOf(bean2.getWinnum()) + "功");
                gpibean.setAct_id(1534);
                gpibean.setP1(bean2.getP1());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(")");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
        }
        else {
            --chibiid;
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("距离大战开始还有" + ChiBiFightManager.getFightStartLeavingTime());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("查看上届战况");
            gpibean.setAct_id(2074);
            gpibean.setP1(chibiid);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("奖励说明");
        gpibean.setAct_id(1535);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("比赛规则");
        gpibean.setAct_id(1536);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("刷新");
        gpibean.setAct_id(1523);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_chibi_can_attack_player(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final boolean flag = true;
        gpPack.setPage_id(2523);
        gpPack.setPage_type(2);
        gpPack.setTitle("大闹天宫");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final int chibiid = ChiBiFightManager.getChiBiFightid();
        if (ChiBiFightManager.isOpen()) {
            final int side = ChiBiFightManager.getPlayerSide(ses.getRoleid());
            int otherside = 0;
            if (side == 1) {
                otherside = 2;
            }
            else if (side == 2) {
                otherside = 1;
            }
            final ChiBiUser myChiBiUser = ChiBiFightManager.getChiBiPkUser(ses.getRoleid());
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("您扮演" + myChiBiUser.getTempName());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent(String.valueOf(ChiBiFightManager.playerCount()) + "人参战");
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("天庭");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("(" + SanGuoLogic.getChiBiSieWinTimes(chibiid, ChiBiFightManager.HUAGUOSHAN) + "胜)");
            gpibean.setAct_id(1533);
            gpibean.setP1(ChiBiFightManager.HUAGUOSHAN);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("VS花果山");
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("(" + SanGuoLogic.getChiBiSieWinTimes(chibiid, ChiBiFightManager.TIANBING) + "胜)");
            gpibean.setAct_id(1533);
            gpibean.setP1(ChiBiFightManager.TIANBING);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            final ArrayList<FightResult> aalist = SanGuoLogic.getChiBiPlayerJf(chibiid);
            final ArrayList<ChiBiUser> list = (ArrayList<ChiBiUser>)ChiBiFightManager.getWaitPlayer(otherside, User.getLvl(ses.getSid()));
            int j = 0;
            for (final FightResult bean : aalist) {
                ++j;
                if (bean.getP1() == ses.getRoleid()) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("您当前" + bean.getWinnum() + "战功,处于" + j + "名");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    break;
                }
            }
            int N = 0;
            if (list.size() % 50 > 0) {
                N = list.size() / 50;
                ++N;
            }
            else {
                N = list.size() / 50;
            }
            int pageid = req.getP5();
            if (pageid >= N) {
                pageid = 0;
            }
            if (N > 1) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("更多");
                gpibean.setAct_id(2523);
                gpibean.setP5(pageid + 1);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            int i;
            for (int start = i = pageid * 50; i < start + 50 && i < list.size(); ++i) {
                final ChiBiUser bean2 = list.get(i);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(String.valueOf(i + 1) + ".");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                String ss = "";
                if (bean2.getRoletype() == 1) {
                    ss = "金刚";
                }
                else if (bean2.getRoletype() == 2) {
                    ss = "神仙";
                }
                else if (bean2.getRoletype() == 3) {
                    ss = "妖魔";
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(String.valueOf(bean2.getName()) + "(" + bean2.getGrade() + "级)");
                gpibean.setAct_id(780);
                gpibean.setP1(bean2.getId());
                gpibean.setP2(req.getAct_id());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(53);
                gpibean.setContent("攻击");
                gpibean.setAct_id(1532);
                gpibean.setP1(bean2.getId());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_chibi_previous(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int chibiid = req.getP1();
        final boolean flag = true;
        gpPack.setPage_id(2074);
        gpPack.setPage_type(1);
        gpPack.setTitle("大闹天宫");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1523);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("花果山");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("(" + SanGuoLogic.getChiBiSieWinTimes(chibiid, ChiBiFightManager.HUAGUOSHAN) + "胜)");
        gpibean.setAct_id(1533);
        gpibean.setP1(ChiBiFightManager.HUAGUOSHAN);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("VS");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        if (SanGuoLogic.getChiBiSieWinTimes(chibiid, ChiBiFightManager.HUAGUOSHAN) >= 1000) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("天庭");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        else {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("天庭");
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("(" + SanGuoLogic.getChiBiSieWinTimes(chibiid, ChiBiFightManager.TIANBING) + "胜)");
        gpibean.setAct_id(1533);
        gpibean.setP1(ChiBiFightManager.TIANBING);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        final ArrayList<FightResult> aalist = SanGuoLogic.getChiBiPlayerJf(chibiid);
        int j = 0;
        for (final FightResult bean : aalist) {
            ++j;
            if (bean.getP1() == ses.getRoleid()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("您当前" + bean.getWinnum() + "战功,处于" + j + "名");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                break;
            }
        }
        int N = 0;
        if (aalist.size() % 30 > 0) {
            N = aalist.size() / 30;
            ++N;
        }
        else {
            N = aalist.size() / 30;
        }
        int pageid = req.getP5();
        if (pageid >= N) {
            pageid = 0;
        }
        if (N > 1) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("更多");
            gpibean.setAct_id(2074);
            gpibean.setP5(pageid + 1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        int i;
        for (int start = i = pageid * 30; i < start + 30 && i < aalist.size(); ++i) {
            final FightResult bean2 = aalist.get(i);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent(String.valueOf(i + 1) + ".");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(76);
            gpibean.setContent(bean2.getName1());
            gpibean.setAct_id(780);
            gpibean.setP1(bean2.getP1());
            gpibean.setP2(2074);
            gpibean.setP4(chibiid);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("(");
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(76);
            gpibean.setContent(String.valueOf(bean2.getWinnum()) + "功");
            gpibean.setAct_id(1534);
            gpibean.setP1(bean2.getP1());
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent(")");
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            if (i + 1 <= 10 && ((req.getCln_ver() == null) ? 0 : Integer.valueOf(req.getCln_ver())) >= SanGuoUtil.fight_video_cln_ver && SanGuoUtil.set_lx_button) {
                final ArrayList<FightVideoTapeBean> list = FightVideoTapeLogic.selectUserActivityMovie(bean2.getP1(), 9, chibiid);
                if (list != null && list.size() > 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("        ");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(57);
                    gpibean.setContent("赏");
                    gpibean.setAct_id(11111);
                    gpibean.setP1(bean2.getP1());
                    gpibean.setP2(9);
                    gpibean.setP3(chibiid);
                    gpibean.setP4(2074);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_sectpk_index(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final boolean flag = true;
        gpPack.setPage_id(1524);
        gpPack.setPage_type(1);
        gpPack.setTitle("教派大战");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        SectFightLogic.changeState();
        final MyReligion_Bean myReligion = ReligionLogic.getUserReligion(ses.getRoleid());
        if (SectFightManager.isWaitTime()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("距报名还有:" + SectFightLogic.getApplyLeavingTime());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("奖励说明");
            gpibean.setAct_id(1537);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("比赛规则");
            gpibean.setAct_id(1538);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            final ArrayList<Integer> lastWiner = SectFightLogic.getLastFightWiner();
            if (lastWiner != null && lastWiner.size() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("上届排名");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                int i = 0;
                Religion_Bean religionBean1 = null;
                for (final Integer aa : lastWiner) {
                    religionBean1 = ReligionLogic.getReligionInfo(aa);
                    if (religionBean1 != null) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("第" + ++i + "名.");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(76);
                        gpibean.setContent(religionBean1.getName());
                        gpibean.setAct_id(1539);
                        gpibean.setP1(religionBean1.getId());
                        gpibean.setP2(i);
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                    if (i == 3) {
                        break;
                    }
                }
            }
        }
        else if (SectFightManager.isApplyTime()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("进入派战资格赛");
            gpibean.setAct_id(1522);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("入围列表");
            gpibean.setAct_id(1526);
            gpibean.setP1(1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("奖励说明");
            gpibean.setAct_id(1537);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("比赛规则");
            gpibean.setAct_id(1538);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            final ArrayList<Integer> lastWiner = SectFightLogic.getLastFightWiner();
            if (lastWiner != null && lastWiner.size() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("上届排名");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                int i = 0;
                Religion_Bean religionBean1 = null;
                for (final Integer aa : lastWiner) {
                    religionBean1 = ReligionLogic.getReligionInfo(aa);
                    if (religionBean1 != null) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("第" + ++i + "名.");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(76);
                        gpibean.setContent(religionBean1.getName());
                        gpibean.setAct_id(1539);
                        gpibean.setP1(religionBean1.getId());
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                    if (i == 3) {
                        break;
                    }
                }
            }
        }
        else if (SectFightManager.isReadyFirstFight()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("教派大战" + SectFightLogic.getFirstFightLeavingTime() + "后开战!");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("第一轮淘汰赛对阵形势");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("刷新");
            gpibean.setAct_id(1524);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            final ArrayList<FightResult> fightlist = SectFightLogic.getFightResult(SectFightManager.getFightId(), 1);
            Religion_Bean religionBean2 = null;
            Religion_Bean religionBean3 = null;
            for (final FightResult result : fightlist) {
                religionBean2 = ReligionLogic.getReligionInfo(result.getSect1());
                religionBean3 = ReligionLogic.getReligionInfo(result.getSect2());
                if (religionBean2 != null && religionBean3 != null) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(religionBean2.getName());
                    gpibean.setAct_id(1196);
                    gpibean.setP1(religionBean2.getId());
                    gpibean.setP2(3);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("VS");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(religionBean3.getName());
                    gpibean.setAct_id(1196);
                    gpibean.setP1(religionBean3.getId());
                    gpibean.setP2(3);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("还请各教派的友友在周六晚20点准时参战,不管输赢都会有丰厚的奖品");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("奖励说明");
            gpibean.setAct_id(1537);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("比赛规则");
            gpibean.setAct_id(1538);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        else if (SectFightManager.isReadySecondFight()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("教派大战" + SectFightLogic.getSecondFightLeavingTime() + "后开战!");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("第二轮淘汰赛对阵形势");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("刷新");
            gpibean.setAct_id(1524);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            final ArrayList<FightResult> fightlist = SectFightLogic.getFightResult(SectFightManager.getFightId(), 2);
            Religion_Bean religionBean2 = null;
            Religion_Bean religionBean3 = null;
            for (final FightResult result : fightlist) {
                religionBean2 = ReligionLogic.getReligionInfo(result.getSect1());
                religionBean3 = ReligionLogic.getReligionInfo(result.getSect2());
                if (religionBean2 != null && religionBean3 != null) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(religionBean2.getName());
                    gpibean.setAct_id(1196);
                    gpibean.setP1(religionBean2.getId());
                    gpibean.setP2(3);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("VS");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(religionBean3.getName());
                    gpibean.setAct_id(1196);
                    gpibean.setP1(religionBean3.getId());
                    gpibean.setP2(3);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("还请各教派的友友在" + SanGuoUtil.getWeekOfDate(SectFightManager.secondFightTime) + "晚21点准时参战, 不管输赢都会有丰厚的奖品");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("奖励说明");
            gpibean.setAct_id(1537);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("比赛规则");
            gpibean.setAct_id(1538);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        else if (SectFightManager.isReadyFinalFight()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("教派大战" + SectFightLogic.getFinalFightLeavingTime() + "后开战!");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("决赛对阵形势");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("刷新");
            gpibean.setAct_id(1524);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            Religion_Bean religionBean4 = null;
            Religion_Bean religionBean5 = null;
            int winer = 0;
            final ArrayList<FightResult> fightlist2 = SectFightLogic.getFightResult(SectFightManager.getFightId(), 3);
            final ArrayList<FightResult> secondfight = SectFightLogic.getFightResult(SectFightManager.getFightId(), 2);
            if (secondfight.size() == 2) {
                religionBean4 = ReligionLogic.getReligionInfo(secondfight.get(0).getWiner());
                religionBean5 = ReligionLogic.getReligionInfo(secondfight.get(1).getWiner());
                if (religionBean4 != null && religionBean5 != null) {
                    winer = secondfight.get(0).getWiner();
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("冠军之争");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(religionBean4.getName());
                    gpibean.setAct_id(1196);
                    gpibean.setP1(religionBean4.getId());
                    gpibean.setP2(3);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("VS");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(religionBean5.getName());
                    gpibean.setAct_id(1196);
                    gpibean.setP1(religionBean5.getId());
                    gpibean.setP2(3);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
            for (final FightResult result2 : fightlist2) {
                if (result2.getSect1() != winer && result2.getSect2() != winer) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("三名之争");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    religionBean4 = ReligionLogic.getReligionInfo(result2.getSect1());
                    religionBean5 = ReligionLogic.getReligionInfo(result2.getSect2());
                    if (religionBean4 == null || religionBean5 == null) {
                        continue;
                    }
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(religionBean4.getName());
                    gpibean.setAct_id(1196);
                    gpibean.setP1(religionBean4.getId());
                    gpibean.setP2(3);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("VS");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(religionBean5.getName());
                    gpibean.setAct_id(1196);
                    gpibean.setP1(religionBean5.getId());
                    gpibean.setP2(3);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("还请各教派的友友在" + SanGuoUtil.getWeekOfDate(SectFightManager.finalFightTime) + "晚21点准时参战,不管输赢都会有丰厚的奖品");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("奖励说明");
            gpibean.setAct_id(1537);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("比赛规则");
            gpibean.setAct_id(1538);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        else if (SectFightManager.isEnterTime()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("现在是玩家进场时间");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (SectFightManager.isFirstEnterTime()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(SectFightLogic.getFirstBeginFightingLeavingTime());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else if (SectFightManager.isSecondEnterTime()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(SectFightLogic.getSecondBeginFightLeavingTime());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else if (SectFightManager.isFinalEnterTime()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(SectFightLogic.getFinalBeginFightLeavingTime());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("后开始战斗");
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("对阵形势");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            final ArrayList<FightResult> fightlist = (ArrayList<FightResult>)SectFightManager.getFightList();
            if (fightlist != null) {
                Religion_Bean religionBean2 = null;
                Religion_Bean religionBean3 = null;
                for (final FightResult bean : fightlist) {
                    religionBean2 = ReligionLogic.getReligionInfo(bean.getSect1());
                    religionBean3 = ReligionLogic.getReligionInfo(bean.getSect2());
                    if (religionBean2 != null && religionBean3 != null) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(76);
                        gpibean.setContent(religionBean2.getName());
                        gpibean.setAct_id(1540);
                        gpibean.setP1(religionBean2.getId());
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("(" + SectFightManager.getSectOnlineCount(religionBean2.getId()) + "人)");
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("VS");
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(76);
                        gpibean.setContent(religionBean3.getName());
                        gpibean.setAct_id(1540);
                        gpibean.setP1(religionBean3.getId());
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("(" + SectFightManager.getSectOnlineCount(religionBean3.getId()) + "人)");
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                }
            }
        }
        else if (SectFightManager.isFirstFighting() || SectFightManager.isSecondFighting() || SectFightManager.isFinalFighting()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("教派大战正在火热进行,还有");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (SectFightManager.isFirstFighting()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(SectFightLogic.getFirstFightEndTime() + "比赛结束");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else if (SectFightManager.isSecondFighting()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(SectFightLogic.getSecondFightEndTime() + "比赛结束");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else if (SectFightManager.isFinalFighting()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(SectFightLogic.getFinalFightEndTime() + "比赛结束");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            final ArrayList<FightResult> fightlist = (ArrayList<FightResult>)SectFightManager.getFightList();
            if (fightlist != null) {
                Religion_Bean religionBean2 = null;
                Religion_Bean religionBean3 = null;
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("目前形势");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                for (final FightResult bean : fightlist) {
                    religionBean2 = ReligionLogic.getReligionInfo(bean.getSect1());
                    religionBean3 = ReligionLogic.getReligionInfo(bean.getSect2());
                    if (religionBean2 != null && religionBean3 != null) {
                        if (bean.getWiner() != 0) {
                            if (bean.getSect1() == bean.getWiner()) {
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(76);
                                gpibean.setContent(String.valueOf(religionBean2.getName()) + "(胜)");
                                gpibean.setAct_id(1540);
                                gpibean.setP1(religionBean2.getId());
                                gpibean.setIs_NewLine(1);
                                gpPack.list.add(gpibean);
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(10);
                                gpibean.setContent("VS");
                                gpibean.setIs_NewLine(0);
                                gpPack.list.add(gpibean);
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(76);
                                gpibean.setContent(String.valueOf(religionBean3.getName()) + "(败)");
                                gpibean.setAct_id(1540);
                                gpibean.setP1(religionBean3.getId());
                                gpibean.setIs_NewLine(0);
                                gpPack.list.add(gpibean);
                            }
                            else {
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(76);
                                gpibean.setContent(String.valueOf(religionBean2.getName()) + "(败)");
                                gpibean.setAct_id(1540);
                                gpibean.setP1(religionBean2.getId());
                                gpibean.setIs_NewLine(1);
                                gpPack.list.add(gpibean);
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(10);
                                gpibean.setContent("VS");
                                gpibean.setIs_NewLine(0);
                                gpPack.list.add(gpibean);
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(76);
                                gpibean.setContent(String.valueOf(religionBean3.getName()) + "(胜)");
                                gpibean.setAct_id(1540);
                                gpibean.setP1(religionBean3.getId());
                                gpibean.setIs_NewLine(0);
                                gpPack.list.add(gpibean);
                            }
                        }
                        else {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(religionBean2.getName());
                            gpibean.setAct_id(1540);
                            gpibean.setP1(religionBean2.getId());
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("(" + SectFightManager.getSectOnlineCount(religionBean2.getId()) + "人" + SectFightLogic.getWinTimes(religionBean2.getId()) + "胜)");
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("-");
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(religionBean3.getName());
                            gpibean.setAct_id(1540);
                            gpibean.setP1(religionBean3.getId());
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("(" + SectFightManager.getSectOnlineCount(religionBean3.getId()) + "人" + SectFightLogic.getWinTimes(religionBean3.getId()) + "胜)");
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                    }
                }
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("奖励说明");
            gpibean.setAct_id(1537);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("比赛规则");
            gpibean.setAct_id(1538);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_arena_index(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        ArenaSessionManager.terminateOnline(ses.getRoleid());
        final int pageid = req.getP5();
        final boolean flag = true;
        gpPack.setPage_id(1525);
        gpPack.setPage_type(2);
        gpPack.setTitle("武神斗");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (ArenaSessionManager.isOpen()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("还有" + ArenaSessionManager.getFightEndLeavingTime() + "结束");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(76);
            gpibean.setContent("进入武神斗台参战(共" + ArenaSessionManager.getOnlineCount() + "人)");
            gpibean.setAct_id(8003);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            final FightResult result = SanGuoLogic.getArenaOrder(ArenaSessionManager.getArenaid(), ses.getRoleid());
            if (result.getNum() != -1) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("您处于" + result.getOrder() + "名");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            final ArrayList<FightResult> list = SanGuoLogic.getAreanWin(ArenaSessionManager.getArenaid(), pageid, 5);
            if (list.size() >= 5) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("更多");
                gpibean.setAct_id(1525);
                gpibean.setP5(pageid + 1);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (pageid > 0) {
                if (list.size() < 5 && list.size() > 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(57);
                    gpibean.setContent("更多");
                    gpibean.setAct_id(1525);
                    gpibean.setP5(0);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                if (list.size() == 0) {
                    req.setP5(0);
                    return 2;
                }
            }
            int i = pageid * 5;
            for (final FightResult bean : list) {
                switch (++i) {
                    case 1: {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("冠.");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        break;
                    }
                    case 2: {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("亚.");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        break;
                    }
                    case 3: {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("季.");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        break;
                    }
                    default: {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent(String.valueOf(i) + ".");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        break;
                    }
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(bean.getName1());
                gpibean.setAct_id(780);
                gpibean.setP1(bean.getP1());
                gpibean.setP2(req.getAct_id());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("(");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(String.valueOf(bean.getWinnum()) + "分");
                gpibean.setAct_id(1543);
                gpibean.setP1(bean.getP1());
                gpibean.setP2(ArenaSessionManager.getArenaid());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(")");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("奖励说明");
            gpibean.setAct_id(1544);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("比赛规则");
            gpibean.setAct_id(1545);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        else {
            final ArrayList<FightResult> list2 = SanGuoLogic.getAreanWin(ArenaSessionManager.getArenaid() - 1, 0, 3);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("距离比赛开始还有" + ArenaSessionManager.getFightStartLeavingTime());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("武神斗月榜");
            gpibean.setAct_id(1546);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("刷新");
            gpibean.setAct_id(1525);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("奖励说明");
            gpibean.setAct_id(1544);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("比赛规则");
            gpibean.setAct_id(1545);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            if (list2.size() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("上届记录");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                int j = 0;
                for (final FightResult bean2 : list2) {
                    switch (++j) {
                        case 1: {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("冠军:");
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            break;
                        }
                        case 2: {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("亚军:");
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            break;
                        }
                        case 3: {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("季军:");
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            break;
                        }
                    }
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(bean2.getName1());
                    gpibean.setAct_id(780);
                    gpibean.setP1(bean2.getP1());
                    gpibean.setP2(req.getAct_id());
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("(");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(String.valueOf(bean2.getWinnum()) + "分");
                    gpibean.setAct_id(1543);
                    gpibean.setP1(bean2.getP1());
                    gpibean.setP2(ArenaSessionManager.getArenaid() - 1);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(")");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    if (j <= 10 && ((req.getCln_ver() == null) ? 0 : Integer.parseInt(req.getCln_ver())) >= SanGuoUtil.fight_video_cln_ver && SanGuoUtil.set_lx_button) {
                        final ArrayList<FightVideoTapeBean> flist = FightVideoTapeLogic.selectUserActivityMovie(bean2.getP1(), 20, ArenaSessionManager.getArenaid() - 1);
                        if (flist == null || flist.size() <= 0) {
                            continue;
                        }
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("        ");
                        gpibean.setIs_NewLine(2);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(57);
                        gpibean.setContent("赏");
                        gpibean.setAct_id(11111);
                        gpibean.setP1(bean2.getP1());
                        gpibean.setP2(20);
                        gpibean.setP3(ArenaSessionManager.getArenaid() - 1);
                        gpibean.setP4(1525);
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                }
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("更多排名");
            gpibean.setAct_id(1547);
            gpibean.setP1(ArenaSessionManager.getArenaid() - 1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (User.isFight(ses.getSid())) {
                final SiteBean site = User.getUserCurSite(ses.getSid());
                MTK_Logic.process_user_Fight_con(req, rps, ses, site);
            }
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_sectpk_applysect(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int backtype = req.getP1();
        boolean flag = true;
        gpPack.setPage_id(1526);
        gpPack.setPage_type(2);
        gpPack.setTitle("资格赛列表");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        if (backtype == 1) {
            gpPack.setRtn_act_id(1524);
        }
        if (backtype == 2) {
            gpPack.setRtn_act_id(1522);
        }
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        int i = 0;
        final ArrayList<Religion_Bean> list11 = SectFightLogic.getApplyScet1(SectFightManager.getFightId());
        if (list11.size() == 0) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "暂无资格赛入围列表");
        }
        else {
            for (final Religion_Bean bean : list11) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(String.valueOf(++i) + ".");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                switch (i) {
                    case 1: {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("上届冠军");
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                        break;
                    }
                    case 2: {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("上届亚军");
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                        break;
                    }
                    case 3: {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("上届季军");
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                        break;
                    }
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(bean.getName());
                gpibean.setAct_id(1196);
                gpibean.setP1(bean.getId());
                gpibean.setP2(4);
                gpibean.setP3(backtype);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_sectpk_qualify_jl(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final boolean flag = true;
        gpPack.setPage_id(1527);
        gpPack.setPage_type(1);
        gpPack.setTitle("奖励说明");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1522);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("1.参战教派每获取1次胜利可得到1声望,每周上限20声望.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("2.15级以上玩家,每次战斗胜者获得500经验值,败者获得200经验值.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_sectpk_qualify_gz(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final boolean flag = true;
        gpPack.setPage_id(1528);
        gpPack.setPage_type(1);
        gpPack.setTitle("教派资格赛规则");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1522);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("1.每周一到周五20点进行比赛");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("2.每场资格赛以最后胜利次数最多的派为冠军,直接进入周末大战赛.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("3.每个玩家最多可赢5场输3场");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("4.已入围大战赛的派不可再参加资格赛.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_sectpk_qualify_player_logs(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int contestid = req.getP1();
        final int sectid = req.getP2();
        final int pageid = req.getP5();
        final boolean flag = true;
        gpPack.setPage_id(1529);
        gpPack.setPage_type(2);
        gpPack.setTitle("资格赛战绩");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1522);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final ArrayList<FightResult> fightlist = SectFightLogic.getQualifyFightLogsByRoleid(contestid, sectid, pageid, 100);
        if (fightlist.size() >= 100) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("更多");
            gpibean.setAct_id(1529);
            gpibean.setP1(contestid);
            gpibean.setP2(sectid);
            gpibean.setP5(pageid + 1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        if (pageid > 0) {
            if (fightlist.size() < 100 && fightlist.size() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("更多");
                gpibean.setAct_id(1529);
                gpibean.setP1(contestid);
                gpibean.setP2(sectid);
                gpibean.setP5(0);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (fightlist.size() == 0) {
                req.setP1(contestid);
                req.setP2(sectid);
                req.setP5(0);
                return 2;
            }
        }
        for (final FightResult bean : fightlist) {
            if (bean.getWiner() == bean.getP1()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(bean.getName1());
                gpibean.setAct_id(780);
                gpibean.setP1(bean.getP1());
                gpibean.setP2(req.getAct_id());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(bean.getName2());
                gpibean.setAct_id(780);
                gpibean.setP1(bean.getP2());
                gpibean.setP2(req.getAct_id());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("战胜" + bean.getWinnum() + "次");
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_sectpk_morequalifylog(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int contestid = req.getP1();
        boolean flag = true;
        gpPack.setPage_id(1530);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1522);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final ArrayList<SectQualifyBean> aalist = SectFightLogic.getSectQualifyBeanCache(contestid);
        final SectFight sectFight = SectFightLogic.getSectQualifyByID(contestid);
        if (aalist.size() == 0) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "暂无资格赛战绩");
        }
        else if (sectFight != null) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent(String.valueOf(SanGuoUtil.getWeekOfDate(sectFight.getFirstfighttime())) + "战绩");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        int i = 0;
        for (final SectQualifyBean bean : aalist) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent(String.valueOf(++i) + ".");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(76);
            gpibean.setContent(bean.getSectname());
            gpibean.setAct_id(1196);
            gpibean.setP1(bean.getSectid());
            gpibean.setP2(5);
            gpibean.setP3(contestid);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("(");
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(76);
            gpibean.setContent(String.valueOf(bean.getWintimes()) + "胜");
            gpibean.setAct_id(1529);
            gpibean.setP1(Sect_qualification.contestid - 1);
            gpibean.setP2(bean.getSectid());
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent(")");
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_sectpk_waitqualifyfight(final SanguoRequest req, final SanguoResponse rps, final Session ses, final SiteBean site) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int act1 = req.getP1();
        String act2 = "";
        if (act1 == 1) {
            act2 = "leave";
        }
        final boolean flag = true;
        gpPack.setPage_id(8002);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(8002);
        gpPack.setRtn_p1(1);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        SanGuoUtil.getRan(500);
        if (act2 != null && act2.equals("leave")) {
            Sect_qualification.terminateOnline(ses.getRoleid());
            req.setP1(0);
            return 2;
        }
        if (User.getHp(ses.getSid()) <= 0) {
            req.setP1(1);
            return 3;
        }
        int state = 0;
        if ((state = Sect_qualification.waitFight(ses.getSid())) == 6) {
            AccomplishmentLogic.updateAccomplishment(ses.getRoleid(), 18, Sect_qualification.contestid, 0);
            ses.setAttribute("pkfrom", (Object)"sectpkqualify");
            if (site.getId() == 41) {
                ses.setAttribute("sect", (Object)1522);
            }
            MTK_Logic.process_user_Fight_con(req, rps, ses, site);
            ses.setAttribute("fight_leitai", (Object)"1");
            return 1;
        }
        if (state != 2) {
            req.setP1(state);
            return 3;
        }
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("目前资格赛有" + Sect_qualification.getCount() + "人正在进行战斗!您正在等待和对方进行战斗,页面会自动刷新寻找对手!");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("刷新");
        gpibean.setAct_id(8002);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("退出战斗台");
        gpibean.setAct_id(8002);
        gpibean.setP1(1);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_sectpk_jlsm(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final boolean flag = true;
        gpPack.setPage_id(1537);
        gpPack.setPage_type(1);
        gpPack.setTitle("教派大战");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1524);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("丰厚的教派大战奖励!只要参与就有奖励");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("比赛奖品:");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("冠军教派:声望100,每人获得随机5级宝石或4级矿石1块,随机100%药品10个.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("亚军教派:声望80,每人获得随机4级宝石或3级矿石1块,随机70%药品10个.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("季军教派:声望50,每人获得随机3级宝石或2级矿石1块,随机10级药品10个.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("第四名:参加成员每人获得随机2级宝石或1级矿石1块,随机9级药品10个.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("淘汰赛奖品:");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("胜者组:参加成员每人获得随机1级宝石或1级矿石1块,随机8级药品10个.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("败者组:参加成员每人获得随机1级宝石或1级矿石1块,随机7级药品10个.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("额外奖励:将前3名教派的教主分配金丹改为各教派本周比赛累计获胜次数前10名成员,每人获得额外5个金丹奖励.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_sectpk_bsgz(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final GLN_List_Page_Item_Bean bean = new GLN_List_Page_Item_Bean();
        GLN_TAB tab = new GLN_TAB();
        final ArrayList<GLN_TAB> tablist = new ArrayList<GLN_TAB>();
        final int type = req.getP1();
        final boolean flag = true;
        gpPack.setPage_id(1538);
        gpPack.setPage_type(1);
        gpPack.setTitle("教派大战比赛规则");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1524);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        tab = new GLN_TAB();
        tab.setPage_id(1);
        tab.setPage_type(1);
        tab.setPage_style(3);
        tab.setTitle("淘汰赛");
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("淘汰赛规则：");
        gpibean.setIs_NewLine(1);
        tab.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("1.每周六20点进行第一轮淘汰赛,淘汰赛由教派按抽签配对进行厮杀.");
        gpibean.setIs_NewLine(1);
        tab.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("2.每周六21点进行第二轮淘汰赛,淘汰赛由教派按抽签配对进行厮杀.");
        gpibean.setIs_NewLine(1);
        tab.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("3.一小时激战结束后,按照各个教派成员的胜利场数之和排序,第一名的教派,为本天的入围教派,入围后,第二天即不用再参加资格赛,等到周六参加8强赛.");
        gpibean.setIs_NewLine(1);
        tab.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("4.周一至周五的资格赛中,每个参赛教派会最多得到20点声望,资格赛中,胜利场数大于20场胜利的,即得20点声望,胜利场数小于20场的,声望会等于教派本周的胜利场数.");
        gpibean.setIs_NewLine(1);
        tab.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("注:上周日教派战决赛的前三名,下周不需要参加资格赛,直接入围!");
        gpibean.setIs_NewLine(1);
        tab.list.add(gpibean);
        tablist.add(tab);
        tab = new GLN_TAB();
        tab.setPage_id(2);
        tab.setPage_type(1);
        tab.setPage_style(3);
        tab.setTitle("教派决赛");
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("教派决赛规则：");
        gpibean.setIs_NewLine(1);
        tab.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("1.教派战开始的前10分钟为进场时间,后50分钟为战斗阶段,比赛进入战斗阶段后将无法再入场,比赛进行中退出赛场的判定为弃权,无法再进入赛场.");
        gpibean.setIs_NewLine(1);
        tab.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("2.每轮比赛每个玩家赢6次或败3次以后即无法再入场战斗,战斗开始20分钟可以攻打教派守护后将无法再入场,此后的比赛进行中退出赛场的判定为弃权,无法再进入赛场.");
        gpibean.setIs_NewLine(1);
        tab.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("3.比赛开始20分钟后,可以攻击对方教派守护,将对方的教派守护打倒或将对方成员全部打出战场为胜!如果以上两条均未做到,在比赛结束时,场内剩余人数,胜利场数,教派守护血量之和高的为获胜方.");
        gpibean.setIs_NewLine(1);
        tab.list.add(gpibean);
        tablist.add(tab);
        gpPack.list = tablist;
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_sectpk_fightweeklogs(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int sectid = req.getP1();
        final int ranking = req.getP2();
        boolean flag = true;
        gpPack.setPage_id(1539);
        gpPack.setPage_type(2);
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1524);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final Religion_Bean religionBean = ReligionLogic.getReligionInfo(sectid);
        if (religionBean == null) {
            req.setP1(0);
            return 2;
        }
        gpPack.setTitle(String.valueOf(religionBean.getName()) + "本周战绩");
        final ArrayList<FightResult> logslist = SectFightLogic.getPlayerSectWintimesOfWeek(SectFightManager.getFightId() - 1, sectid);
        int N = 0;
        if (logslist.size() % 100 > 0) {
            N = logslist.size() / 100;
            ++N;
        }
        else {
            N = logslist.size() / 100;
        }
        int pageid = req.getP5();
        if (pageid >= N) {
            pageid = 0;
        }
        if (N > 1) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("更多");
            gpibean.setAct_id(1539);
            gpibean.setP1(sectid);
            gpibean.setP5(pageid + 1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        final int pAGE_COUNT = 100;
        final int start = pAGE_COUNT * pageid;
        if (logslist.size() > 0) {
            for (int i = start; i < start + pAGE_COUNT; ++i) {
                if (i >= logslist.size()) {
                    break;
                }
                final FightResult result = logslist.get(i);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(String.valueOf((result.getWiner() == result.getP1()) ? result.getName1() : result.getName2()) + "(胜" + result.getWinnum() + "场)");
                gpibean.setAct_id(780);
                gpibean.setP1(result.getWiner());
                gpibean.setP2(req.getAct_id());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                if (ranking <= 4 && i + 1 <= 10 && ((req.getCln_ver() == null) ? 0 : Integer.parseInt(req.getCln_ver())) >= SanGuoUtil.fight_video_cln_ver && SanGuoUtil.set_lx_button) {
                    final ArrayList<FightVideoTapeBean> list = FightVideoTapeLogic.selectUserActivityMovie((result.getWiner() == result.getP1()) ? result.getP1() : result.getP2(), 8, SectFightManager.getFightId() - 1);
                    if (list != null && list.size() > 0) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("        ");
                        gpibean.setIs_NewLine(2);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(57);
                        gpibean.setContent("赏");
                        gpibean.setAct_id(11114);
                        gpibean.setP1((result.getWiner() == result.getP1()) ? result.getP1() : result.getP2());
                        gpibean.setP2(8);
                        gpibean.setP3(SectFightManager.getFightId() - 1);
                        gpibean.setP4(sectid);
                        gpibean.setP5(ranking);
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                }
            }
        }
        else {
            flag = false;
            RequestProcess.sendMsgBox(rps, "无战胜记录");
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_sectpk_sectfightlogs(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int sectid = req.getP1();
        final int returntype = req.getP2();
        boolean flag = true;
        gpPack.setPage_id(1540);
        gpPack.setPage_type(2);
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final Religion_Bean religionBean = ReligionLogic.getReligionInfo(sectid);
        if (religionBean == null) {
            req.setP1(0);
            req.setP2(0);
            return 2;
        }
        gpPack.setTitle(String.valueOf(religionBean.getName()) + "战绩");
        final ArrayList<FightResult> logslist = SectFightLogic.getFightLogs(SectFightManager.getFightId(), SectFightManager.getTurnId(), sectid);
        int N = 0;
        if (logslist.size() % 100 > 0) {
            N = logslist.size() / 100;
            ++N;
        }
        else {
            N = logslist.size() / 100;
        }
        int pageid = req.getP5();
        if (pageid >= N) {
            pageid = 0;
        }
        if (N > 1) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("更多");
            gpibean.setAct_id(1540);
            gpibean.setP1(sectid);
            gpibean.setP2(returntype);
            gpibean.setP5(pageid + 1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        final int pAGE_COUNT = 100;
        final int start = pAGE_COUNT * pageid;
        if (logslist.size() > 0) {
            for (int i = start; i < start + pAGE_COUNT; ++i) {
                if (i >= logslist.size()) {
                    break;
                }
                final FightResult result = logslist.get(i);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(String.valueOf((result.getWiner() == result.getP1()) ? result.getName1() : result.getName2()) + "(胜" + result.getWinnum() + "场)");
                gpibean.setAct_id(1550);
                gpibean.setP1(result.getWiner());
                if (returntype == 6067) {
                    gpibean.setP2(6067);
                }
                else {
                    gpibean.setP2(1);
                }
                gpibean.setP3(sectid);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                if (i + 1 <= 10 && ((req.getCln_ver() == null) ? 0 : Integer.parseInt(req.getCln_ver())) >= SanGuoUtil.fight_video_cln_ver && SanGuoUtil.set_lx_button) {
                    final ArrayList<FightVideoTapeBean> list = FightVideoTapeLogic.selectUserActivityMovie((result.getWiner() == result.getP1()) ? result.getP1() : result.getP2(), 8, SectFightManager.getFightId());
                    if (list != null && list.size() > 0) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("        ");
                        gpibean.setIs_NewLine(2);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(57);
                        gpibean.setContent("赏");
                        gpibean.setAct_id(11115);
                        gpibean.setP1((result.getWiner() == result.getP1()) ? result.getP1() : result.getP2());
                        gpibean.setP2(8);
                        gpibean.setP3(SectFightManager.getFightId());
                        gpibean.setP4(sectid);
                        gpibean.setP5(returntype);
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                }
            }
        }
        else {
            flag = false;
            RequestProcess.sendMsgBox(rps, "无战胜记录");
        }
        if (returntype == 1) {
            gpPack.setRtn_act_id(1541);
        }
        else if (returntype == 6067) {
            gpPack.setRtn_act_id(6067);
        }
        else {
            gpPack.setRtn_act_id(1524);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_sectpk_waitfight(final SanguoRequest req, final SanguoResponse rps, final Session ses, final SiteBean site) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int act = req.getP1();
        String act_1 = "";
        if (act == 1) {
            act_1 = "leave";
        }
        if (act == 2) {
            act_1 = "move";
        }
        if (act == 3) {
            act_1 = "fight";
        }
        int showtype = req.getP2();
        final int r = req.getP3();
        final int fightid = req.getP4();
        boolean flag = true;
        gpPack.setPage_id(1541);
        gpPack.setPage_type(2);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1524);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        int state = 0;
        if ((state = SectFightManager.enterFight(ses.getSid())) == 6) {
            ses.setAttribute("pkfrom", (Object)"sectpk");
            MTK_Logic.process_user_Fight_con(req, rps, ses, site);
            ses.setAttribute("fight_leitai", (Object)"1");
            return 1;
        }
        if (state != 2) {
            req.setP1(state);
            req.setP2(0);
            req.setP3(0);
            req.setP4(0);
            return 2;
        }
        if (act_1 != null && act_1.equals("leave")) {
            final SectPkUser user = SectFightManager.getSectPkUser(ses.getRoleid());
            SectFightManager.terminateOnline(ses.getRoleid());
            if (user != null) {
                SectFightManager.removeSectPlayer(user.getSectid(), user.getId());
            }
            req.setP1(0);
            req.setP2(0);
            req.setP3(0);
            req.setP4(0);
            return 3;
        }
        String message = "";
        if (act_1 != null && act_1.equals("fight") && fightid > 0) {
            int statetype = 0;
            if ((statetype = SectFightManager.fightAct1(ses.getRoleid(), fightid)) == 1) {
                ses.setAttribute("pkfrom", (Object)"sectpk");
                MTK_Logic.process_user_Fight_con(req, rps, ses, site);
                ses.setAttribute("fight_leitai", (Object)"1");
                return 1;
            }
            if (statetype == 2) {
                message = "该玩家已经离开战斗区或处于战斗状态,请选择其它玩家战斗.";
            }
            else if (statetype == 3) {
                message = "您与对手实力差距悬殊,无法发起攻击,请选择其他对手.";
            }
            else if (statetype == 6) {
                message = "你不在场内,不能发起攻击.";
            }
            else if (statetype == 8) {
                message = "对方不在场内,不能发起攻击.";
            }
            else if (statetype == 9) {
                message = "双方不在同一阵地,不能发起攻击.";
            }
            else if (statetype == 10) {
                message = "战斗还未正式开始,不能发起攻击.";
            }
            else if (statetype == 11) {
                message = "对方没气血,不能发起攻击.";
            }
        }
        final MyReligion_Bean mySect = ReligionLogic.getUserReligion(ses.getRoleid());
        if (mySect == null) {
            req.setP1(8);
            req.setP2(0);
            req.setP3(0);
            req.setP4(0);
            return 2;
        }
        final Religion_Bean fightSect = ReligionLogic.getReligionInfo(SectFightManager.getFightSectid(mySect.getId()));
        if (fightSect == null) {
            req.setP1(9);
            req.setP2(0);
            req.setP3(0);
            req.setP4(0);
            return 2;
        }
        if (message.length() > 0) {
            flag = false;
            RequestProcess.sendMsgBox(rps, message);
        }
        boolean fightover = false;
        if (SectFightManager.isEnterTime()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("等待玩家进场");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (SectFightManager.isFirstEnterTime()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(SectFightLogic.getFirstBeginFightingLeavingTime());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else if (SectFightManager.isSecondEnterTime()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(SectFightLogic.getSecondBeginFightLeavingTime());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else if (SectFightManager.isFinalEnterTime()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(SectFightLogic.getFinalBeginFightLeavingTime());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("后开始战斗");
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        if (act_1 != null && act_1.equals("confirm_leave")) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("你确定要退出战场吗?比赛中途退出战场属于自动弃权,无法再进入赛场");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("确定");
            gpibean.setAct_id(1541);
            gpibean.setP1(1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("算了");
            gpibean.setAct_id(1541);
            gpibean.setP2(showtype);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            gpPack.setRtn_act_id(1541);
            gpPack.setRtn_p2(showtype);
        }
        final ArrayList<FightResult> fightlist = SectFightLogic.getFightResult(SectFightManager.getFightId(), SectFightManager.getTurnId());
        Religion_Bean religionBean1 = null;
        Religion_Bean religionBean2 = null;
        for (final FightResult bean : fightlist) {
            if (bean.getSect1() == mySect.getId() || bean.getSect2() == mySect.getId()) {
                religionBean1 = ReligionLogic.getReligionInfo(bean.getSect1());
                religionBean2 = ReligionLogic.getReligionInfo(bean.getSect2());
                if (religionBean1 == null || religionBean2 == null) {
                    break;
                }
                if (bean.getWiner() == 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(religionBean1.getName());
                    gpibean.setAct_id(1540);
                    gpibean.setP1(religionBean1.getId());
                    gpibean.setP2(1);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("(" + SectFightManager.getSectOnlineCount(religionBean1.getId()) + "人" + SectFightLogic.getWinTimes(religionBean1.getId()) + "胜)");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("VS");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(religionBean2.getName());
                    gpibean.setAct_id(1540);
                    gpibean.setP1(religionBean2.getId());
                    gpibean.setP2(1);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("(" + SectFightManager.getSectOnlineCount(religionBean2.getId()) + "人" + SectFightLogic.getWinTimes(religionBean2.getId()) + "胜)");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    break;
                }
                fightover = true;
                if (bean.getSect1() == bean.getWiner()) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(String.valueOf(religionBean1.getName()) + "(胜)");
                    gpibean.setAct_id(1540);
                    gpibean.setP1(religionBean1.getId());
                    gpibean.setP2(1);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("VS");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(String.valueOf(religionBean2.getName()) + "(败)");
                    gpibean.setAct_id(1540);
                    gpibean.setP1(religionBean2.getId());
                    gpibean.setP2(1);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    break;
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(String.valueOf(religionBean1.getName()) + "(败)");
                gpibean.setAct_id(1540);
                gpibean.setP1(religionBean1.getId());
                gpibean.setP2(1);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("VS");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(String.valueOf(religionBean2.getName()) + "(胜)");
                gpibean.setAct_id(1540);
                gpibean.setP1(religionBean2.getId());
                gpibean.setP2(1);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                break;
            }
        }
        final SectPkUser mySectPk = SectFightManager.getSectPkUser(ses.getRoleid());
        if (mySectPk != null) {
            if (act_1 != null && act_1.equals("move") && r == 1) {
                if (mySectPk.getPosition() == 0) {
                    if (showtype == 0) {
                        if (SectFightManager.isAllowEnterAdversary(fightSect.getId())) {
                            mySectPk.setPosition(fightSect.getId());
                        }
                    }
                    else if (showtype == 2) {
                        mySectPk.setPosition(mySect.getId());
                    }
                }
                else if (mySectPk.getPosition() == mySect.getId()) {
                    mySectPk.setPosition(0);
                }
                else if (showtype == 0) {
                    mySectPk.setPosition(0);
                }
                else if (showtype == 2) {
                    mySectPk.setPosition(mySect.getId());
                }
                showtype = 0;
            }
            if (mySectPk.getPosition() == 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("前线:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else if (mySectPk.getPosition() == mySect.getId()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("我营:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("敌营:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (showtype == 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("敌方(" + SectFightManager.getSectPlayerCountInPosition(fightSect.getId(), mySectPk.getPosition()) + "人)");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent("我方(" + SectFightManager.getSectPlayerCountInPosition(mySect.getId(), mySectPk.getPosition()) + "人)");
                gpibean.setAct_id(1541);
                gpibean.setP2(2);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else if (showtype == 2) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent("敌方(" + SectFightManager.getSectPlayerCountInPosition(fightSect.getId(), mySectPk.getPosition()) + "人)");
                gpibean.setAct_id(1541);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("我方(" + SectFightManager.getSectPlayerCountInPosition(mySect.getId(), mySectPk.getPosition()) + "人)");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            final String rand = SanGuoUtil.getRandStr(5);
            ses.setAttribute("fightRand", (Object)rand);
            if (mySectPk.getPosition() == 0) {
                if (SectFightManager.isAllowEnterAdversary(fightSect.getId())) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(57);
                    gpibean.setContent("攻入敌营");
                    gpibean.setAct_id(1541);
                    gpibean.setP1(2);
                    gpibean.setP2(showtype);
                    gpibean.setP3(1);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("攻入敌营");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("退回我营");
                gpibean.setAct_id(1541);
                gpibean.setP1(2);
                gpibean.setP2(2);
                gpibean.setP3(1);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else if (mySectPk.getPosition() == mySect.getId()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("进入前线");
                gpibean.setAct_id(1541);
                gpibean.setP1(2);
                gpibean.setP2(showtype);
                gpibean.setP3(1);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("退回前线");
                gpibean.setAct_id(1541);
                gpibean.setP1(2);
                gpibean.setP2(showtype);
                gpibean.setP3(1);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("退回我营");
                gpibean.setAct_id(1541);
                gpibean.setP1(2);
                gpibean.setP2(2);
                gpibean.setP3(1);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            if (showtype == 0) {
                final ArrayList<SectPkUser> waiting = (ArrayList<SectPkUser>)SectFightManager.getSectWaitPlayer(fightSect.getId(), mySectPk.getPosition());
                final ArrayList<SectPkUser> fighting = (ArrayList<SectPkUser>)SectFightManager.getSectFightingPlayer(fightSect.getId(), mySectPk.getPosition());
                int N = 0;
                if ((waiting.size() + fighting.size()) % 100 > 0) {
                    N = (waiting.size() + fighting.size()) / 100;
                    ++N;
                }
                else {
                    N = (waiting.size() + fighting.size()) / 100;
                }
                int pageid = req.getP5();
                if (pageid >= N) {
                    pageid = 0;
                }
                if (N > 1) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(57);
                    gpibean.setContent("更多");
                    gpibean.setAct_id(1541);
                    gpibean.setP5(pageid + 1);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                final int pAGE_COUNT = 100;
                final int start = pAGE_COUNT * pageid;
                if (waiting.size() == 0 && fighting.size() == 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("敌方没人员在场");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                else {
                    int i = start;
                    if (i < waiting.size()) {
                        while (i < start + pAGE_COUNT) {
                            if (i >= waiting.size()) {
                                break;
                            }
                            final SectPkUser user2 = waiting.get(i);
                            if (user2 != null) {
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(76);
                                gpibean.setContent(user2.getName());
                                gpibean.setAct_id(780);
                                gpibean.setP1(user2.getId());
                                gpibean.setP2(req.getAct_id());
                                gpibean.setIs_NewLine(1);
                                gpPack.list.add(gpibean);
                                if (!fightover) {
                                    if (!user2.isFight()) {
                                        gpibean = new GLN_Page_Item_Bean();
                                        gpibean.setType(76);
                                        gpibean.setContent("攻");
                                        gpibean.setAct_id(1541);
                                        gpibean.setP1(3);
                                        gpibean.setP4(user2.getId());
                                        gpibean.setIs_NewLine(0);
                                        gpPack.list.add(gpibean);
                                    }
                                    else {
                                        gpibean = new GLN_Page_Item_Bean();
                                        gpibean.setType(10);
                                        gpibean.setContent("VS");
                                        gpibean.setIs_NewLine(0);
                                        gpPack.list.add(gpibean);
                                        gpibean = new GLN_Page_Item_Bean();
                                        gpibean.setType(76);
                                        gpibean.setContent(user2.getFightuserName());
                                        gpibean.setAct_id(780);
                                        gpibean.setP1(user2.getFightuserId());
                                        gpibean.setP2(req.getAct_id());
                                        gpibean.setIs_NewLine(0);
                                        gpPack.list.add(gpibean);
                                    }
                                }
                            }
                            ++i;
                        }
                    }
                    while (i < start + pAGE_COUNT) {
                        if (i >= fighting.size() + waiting.size()) {
                            break;
                        }
                        final SectPkUser user2 = fighting.get(i - waiting.size());
                        if (user2 != null) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(user2.getName());
                            gpibean.setAct_id(780);
                            gpibean.setP1(user2.getId());
                            gpibean.setP2(req.getAct_id());
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            if (!fightover) {
                                if (!user2.isFight()) {
                                    gpibean = new GLN_Page_Item_Bean();
                                    gpibean.setType(76);
                                    gpibean.setContent("攻");
                                    gpibean.setAct_id(1541);
                                    gpibean.setP1(3);
                                    gpibean.setP4(user2.getId());
                                    gpibean.setIs_NewLine(0);
                                    gpPack.list.add(gpibean);
                                }
                                else {
                                    gpibean = new GLN_Page_Item_Bean();
                                    gpibean.setType(10);
                                    gpibean.setContent("VS");
                                    gpibean.setIs_NewLine(0);
                                    gpPack.list.add(gpibean);
                                    gpibean = new GLN_Page_Item_Bean();
                                    gpibean.setType(76);
                                    gpibean.setContent(user2.getFightuserName());
                                    gpibean.setAct_id(780);
                                    gpibean.setP1(user2.getFightuserId());
                                    gpibean.setP2(req.getAct_id());
                                    gpibean.setIs_NewLine(0);
                                    gpPack.list.add(gpibean);
                                }
                            }
                        }
                        ++i;
                    }
                }
            }
            else if (showtype == 2) {
                final ArrayList<SectPkUser> waiting = (ArrayList<SectPkUser>)SectFightManager.getSectWaitPlayer(mySect.getId(), mySectPk.getPosition());
                final ArrayList<SectPkUser> fighting = (ArrayList<SectPkUser>)SectFightManager.getSectFightingPlayer(mySect.getId(), mySectPk.getPosition());
                int N = 0;
                if ((waiting.size() + fighting.size()) % 100 > 0) {
                    N = (waiting.size() + fighting.size()) / 100;
                    ++N;
                }
                else {
                    N = (waiting.size() + fighting.size()) / 100;
                }
                int pageid = req.getP5();
                if (pageid >= N) {
                    pageid = 0;
                }
                if (N > 1) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(57);
                    gpibean.setContent("更多");
                    gpibean.setAct_id(1541);
                    gpibean.setP2(showtype);
                    gpibean.setP5(pageid + 1);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                final int pAGE_COUNT = 100;
                final int start = pAGE_COUNT * pageid;
                if (waiting.size() == 0 && fighting.size() == 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("敌方没在线人员");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                else {
                    int i = start;
                    if (i < waiting.size()) {
                        while (i < start + pAGE_COUNT) {
                            if (i >= waiting.size()) {
                                break;
                            }
                            final SectPkUser user2 = waiting.get(i);
                            if (user2 != null) {
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(76);
                                gpibean.setContent(user2.getName());
                                gpibean.setAct_id(780);
                                gpibean.setP1(user2.getId());
                                gpibean.setP2(req.getAct_id());
                                gpibean.setIs_NewLine(1);
                                gpPack.list.add(gpibean);
                                if (!fightover && user2.isFight()) {
                                    gpibean = new GLN_Page_Item_Bean();
                                    gpibean.setType(10);
                                    gpibean.setContent("VS");
                                    gpibean.setIs_NewLine(0);
                                    gpPack.list.add(gpibean);
                                    gpibean = new GLN_Page_Item_Bean();
                                    gpibean.setType(76);
                                    gpibean.setContent(user2.getFightuserName());
                                    gpibean.setAct_id(780);
                                    gpibean.setP1(user2.getFightuserId());
                                    gpibean.setP2(req.getAct_id());
                                    gpibean.setIs_NewLine(0);
                                    gpPack.list.add(gpibean);
                                }
                            }
                            ++i;
                        }
                    }
                    while (i < start + pAGE_COUNT && i < fighting.size() + waiting.size()) {
                        final SectPkUser user2 = fighting.get(i - waiting.size());
                        if (user2 != null) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(user2.getName());
                            gpibean.setAct_id(780);
                            gpibean.setP1(user2.getId());
                            gpibean.setP2(req.getAct_id());
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            if (!fightover && user2.isFight()) {
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(10);
                                gpibean.setContent("VS");
                                gpibean.setIs_NewLine(0);
                                gpPack.list.add(gpibean);
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(76);
                                gpibean.setContent(user2.getFightuserName());
                                gpibean.setAct_id(780);
                                gpibean.setP1(user2.getFightuserId());
                                gpibean.setP2(req.getAct_id());
                                gpibean.setIs_NewLine(0);
                                gpPack.list.add(gpibean);
                            }
                        }
                        ++i;
                    }
                }
            }
        }
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("刷新");
        gpibean.setAct_id(1541);
        gpibean.setP2(showtype);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("退出战场");
        gpibean.setAct_id(1552);
        gpibean.setP1(1);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_sectpk_playerlogs(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int playerid = req.getP1();
        final int type = req.getP2();
        final int sectid = req.getP3();
        final boolean flag = true;
        gpPack.setPage_id(1550);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final ArrayList<FightResult> fightlist = SectFightLogic.getFightLogsByRoleid(SectFightManager.getFightId(), SectFightManager.getTurnId(), playerid);
        final SectPkUser myPkUser = SectFightManager.getSectPkUser(ses.getRoleid());
        final SectPkUser sectUser = SectFightManager.getSectPkUser(playerid);
        if (sectUser != null && myPkUser != null) {
            if (sectUser.isFight()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("正在与");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(sectUser.getFightuserName());
                gpibean.setAct_id(780);
                gpibean.setP1(sectUser.getFightuserId());
                gpibean.setP2(req.getAct_id());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("战斗");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else if (sectUser.getSectid() == SectFightManager.getFightSectid(myPkUser.getSectid())) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent("向" + sectUser.getFightuserName() + "发起攻击");
                gpibean.setAct_id(1541);
                gpibean.setP1(3);
                gpibean.setP4(sectUser.getId());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        if (fightlist.size() > 0) {
            for (final FightResult bean : fightlist) {
                if (bean.getWiner() == playerid) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("已战胜");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("已败给");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent((bean.getP1() == playerid) ? bean.getName2() : bean.getName1());
                gpibean.setAct_id(780);
                gpibean.setP1((bean.getP1() == playerid) ? bean.getP2() : bean.getP1());
                if (type == 6067) {
                    gpibean.setP2(type);
                }
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
        }
        else {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("无战斗记录");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        if (type == 1) {
            gpPack.setRtn_act_id(1540);
            gpPack.setRtn_p1(sectid);
        }
        else if (type == 6067) {
            gpPack.setRtn_act_id(6067);
        }
        else {
            gpPack.setRtn_act_id(1541);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_sectpk_qualifyerror(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int type = req.getP1();
        boolean flag = true;
        gpPack.setPage_id(1549);
        gpPack.setPage_type(1);
        gpPack.setTitle("教派大战");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1524);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final MyReligion_Bean myReligion = ReligionLogic.getUserReligion(ses.getRoleid());
        if (type == 1) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "你气血值为零,不能参加战斗");
        }
        else if (type == 3) {
            RequestProcess.sendMsgBox_Sel(rps, "您有一场战斗正在进行中,不能走动.如不继续，系统将自动随机出招，直到一方气血值为零,结束.", "继续战斗", 530, 0, 0, 0, 0, 0);
        }
        else if (type == 5) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "本轮战斗结束,请等待下一次战斗.");
        }
        else if (type == 7) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "请先登录.");
        }
        else if (type == 8) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "你还没加入派,赶快加入派就可以参加派战了.");
        }
        else if (type == 9) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "您的教派已经入围,不能再参加比赛.");
        }
        else if (type == 12) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "您在本次比赛已经为" + ((myReligion != null) ? myReligion.getName() : "") + "出战而且失败3次了,不能再继续比赛了.");
        }
        else if (type == 13) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "您在本次比赛已经为" + ((myReligion != null) ? myReligion.getName() : "") + "出战而且赢了5次了,不能再继续比赛了.");
        }
        else if (type == 14) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "级别大于15级才可以进入");
        }
        else {
            flag = false;
            RequestProcess.sendMsgBox(rps, "出错");
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_sectpk_error(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int type = req.getP1();
        boolean flag = true;
        gpPack.setPage_id(1551);
        gpPack.setPage_type(1);
        gpPack.setTitle("教派大战");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1524);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final MyReligion_Bean myReligion = ReligionLogic.getUserReligion(ses.getRoleid());
        if (type == 1) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "你气血值为零,不能参加战斗.");
        }
        else if (type == 3) {
            RequestProcess.sendMsgBox_Sel(rps, "您有一场战斗正在进行中,不能走动.如不继续，系统将自动随机出招，直到一方气血值为零,结束.", "继续战斗", 530, 0, 0, 0, 0, 0);
        }
        else if (type == 5) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "你没在规定时间进场,不能参加此次战斗.");
        }
        else if (type == 7) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "请先登录.");
        }
        else if (type == 8) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "你还没加入派,赶快加入派就可以参加派战了.");
        }
        else if (type == 9) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "您的教派" + ((myReligion != null) ? myReligion.getName() : "") + "没参加此轮战斗.");
        }
        else if (type == 10) {
            final Religion_Bean bbb = ReligionLogic.getReligionInfo(SectFightManager.getFightSectid(myReligion.getId()));
            flag = false;
            RequestProcess.sendMsgBox(rps, "您的教派" + ((myReligion != null) ? myReligion.getName() : "") + "已经在和" + bbb.getName() + "的比赛中获胜.");
        }
        else if (type == 11) {
            final Religion_Bean bbb = ReligionLogic.getReligionInfo(SectFightManager.getFightSectid(myReligion.getId()));
            flag = false;
            RequestProcess.sendMsgBox(rps, "您的教派" + ((myReligion != null) ? myReligion.getName() : "") + "已经在和" + bbb.getName() + "的比赛中失败.");
        }
        else if (type == 12) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "您在本次比赛已经为" + ((myReligion != null) ? myReligion.getName() : "") + "出战而且失败3次了,不能再继续比赛了.");
        }
        else if (type == 13) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "您在本次比赛已经为" + ((myReligion != null) ? myReligion.getName() : "") + "出战而且赢了6次了,不能再继续比赛了.");
        }
        else if (type == 15) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "你不允许进入");
        }
        else {
            flag = false;
            RequestProcess.sendMsgBox(rps, "出错");
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_sectpk_leaveconfirm(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int act = req.getP1();
        String act_1 = "";
        if (act == 1) {
            act_1 = "confirm_leave";
        }
        final boolean flag = true;
        final String str = "你确定要退出战场吗?比赛中途退出战场属于自动弃权,无法再进入赛场.";
        RequestProcess.sendMsgBox_Sel(rps, str, "确定", 1541, 1, 0, 0, 0, 0);
        return 1;
    }
    
    public static int send_chibi_waitfight(final SanguoRequest req, final SanguoResponse rps, final Session ses, final SiteBean site) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        int showtype = req.getP1();
        final int act = req.getP2();
        String act_1 = "";
        if (act == 1) {
            act_1 = "fight";
        }
        if (act == 2) {
            act_1 = "leave";
        }
        final int fightid = req.getP3();
        boolean flag = true;
        gpPack.setPage_id(8008);
        gpPack.setPage_type(1);
        gpPack.setTitle("大闹天宫");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(2);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (ChiBiFightManager.getChiBiPkUser(ses.getRoleid()) == null) {
            RequestProcess.sendMsgBox(rps, "您还没加入到大闹天宫无法查看敌对势力，请退出重新进入场景");
            RequestProcess.sendCancelQRTN(rps);
            return 1;
        }
        if (User.getLvl(ses.getSid()) <= 20) {
            req.setP1(9);
            return 2;
        }
        if (act_1 != null && act_1.equals("leave")) {
            req.setP1(0);
            return 3;
        }
        if (User.getHp(ses.getSid()) <= 0) {
            req.setP1(8);
            return 2;
        }
        int state = 0;
        if ((state = ChiBiFightManager.waitFight(ses.getSid())) == 6) {
            ses.setAttribute("pkfrom", (Object)"chibi");
            MTK_Logic.process_user_Fight_con(req, rps, ses, site);
            ses.setAttribute("fight_leitai", (Object)"1");
            return 1;
        }
        if (state != 2) {
            req.setP1(state);
            return 2;
        }
        String message = "";
        if (act_1 != null && act_1.equals("fight") && fightid > 0) {
            int statetype = 0;
            if ((statetype = ChiBiFightManager.fightAct1(ses.getRoleid(), fightid)) == 1) {
                ses.removeAttribute("mypage");
                ses.setAttribute("pkfrom", (Object)"chibi");
                MTK_Logic.process_user_Fight_con(req, rps, ses, site);
                ses.setAttribute("fight_leitai", (Object)"1");
                return 1;
            }
            if (statetype == 9) {
                message = "同势力玩家之间不能战斗,请选择敌对玩家战斗.";
            }
            else if (statetype == 2) {
                message = "该玩家已经离开战斗区或处于战斗状态,请选择其它玩家战斗.";
            }
            else if (statetype == 3) {
                message = "您与对手实力差距悬殊,无法发起攻击,请选择其他对手.";
            }
            else if (statetype == 5) {
                message = "您与该对手战斗已经达3次,请选择其它对手.";
            }
            else {
                if (statetype == 7) {
                    message = "您已参加满15次战斗,不能再继续参战.";
                    RequestProcess.sendMsgBox(rps, message);
                    RequestProcess.sendCancelQRTN(rps);
                    return 1;
                }
                if (statetype == 8) {
                    message = "对方已参加满15次战斗,您不能攻击对方了.";
                }
            }
        }
        ses.setAttribute("chatreturn", (Object)"waitfight.jsp");
        final int myside = ChiBiFightManager.getPlayerSide(ses.getRoleid());
        if (showtype == 0) {
            if (myside == ChiBiFightManager.TIANBING) {
                showtype = ChiBiFightManager.HUAGUOSHAN;
            }
            else {
                showtype = ChiBiFightManager.TIANBING;
            }
        }
        if (message.length() > 0) {
            flag = false;
            RequestProcess.sendMsgBox(rps, message);
        }
        final ChiBiUser myChiBiUser = ChiBiFightManager.getChiBiPkUser(ses.getRoleid());
        final boolean fightover = false;
        if (myChiBiUser.getTempName() != null) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("您今日隶属");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (myChiBiUser.getSide() == ChiBiFightManager.HUAGUOSHAN) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(15);
                gpibean.setContent("花果山");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(15);
                gpibean.setContent("天庭");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("阵营,您扮演" + myChiBiUser.getTempName());
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        else {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("您今日隶属");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (myChiBiUser.getSide() == ChiBiFightManager.HUAGUOSHAN) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("花果山");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("天庭");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("阵营");
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        final ArrayList<FightResult> listaa = SanGuoLogic.getChiBiPlayerJf(ChiBiFightManager.getChiBiFightid());
        int j = 0;
        for (final FightResult bean : listaa) {
            ++j;
            if (bean.getP1() == ses.getRoleid()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("您当前" + bean.getWinnum() + "战功,处于" + j + "名");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                break;
            }
        }
        if (myside == ChiBiFightManager.TIANBING) {
            if (showtype == ChiBiFightManager.HUAGUOSHAN) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("花果山阵营");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("天庭阵营");
                gpibean.setAct_id(8008);
                gpibean.setP1(ChiBiFightManager.TIANBING);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else if (showtype == ChiBiFightManager.TIANBING) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("花果山阵营");
                gpibean.setAct_id(8008);
                gpibean.setP1(ChiBiFightManager.HUAGUOSHAN);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("天庭阵营");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
        }
        else if (showtype == ChiBiFightManager.HUAGUOSHAN) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("天庭阵营");
            gpibean.setAct_id(8008);
            gpibean.setP1(ChiBiFightManager.TIANBING);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("花果山阵营");
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        else if (showtype == ChiBiFightManager.TIANBING) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("天庭阵营");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("花果山阵营");
            gpibean.setAct_id(8008);
            gpibean.setP1(ChiBiFightManager.HUAGUOSHAN);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        ArrayList<ChiBiUser> waiting = null;
        if (showtype == myside) {
            waiting = (ArrayList<ChiBiUser>)ChiBiFightManager.getMySidePlayer(showtype);
        }
        else {
            waiting = (ArrayList<ChiBiUser>)ChiBiFightManager.getWaitPlayer(showtype, User.getLvl(ses.getSid()));
        }
        final ArrayList<ChiBiUser> base = new ArrayList<ChiBiUser>();
        final ArrayList<ChiBiUser> base2 = new ArrayList<ChiBiUser>();
        if (waiting != null && waiting.size() > 0 && showtype != myside) {
            int count = 0;
            for (int i = 0; i < waiting.size(); ++i) {
                if (waiting.get(i).getDistinction() == myChiBiUser.getDistinction() && count < 6) {
                    base.add(waiting.get(i));
                    ++count;
                }
                else {
                    base2.add(waiting.get(i));
                }
            }
        }
        if (base.size() + base2.size() > 0) {
            waiting = new ArrayList<ChiBiUser>();
            for (final ChiBiUser bean2 : base) {
                waiting.add(bean2);
            }
            for (final ChiBiUser bean2 : base2) {
                waiting.add(bean2);
            }
        }
        int N = 0;
        if (waiting.size() % 10 > 0) {
            N = waiting.size() / 10;
            ++N;
        }
        else {
            N = waiting.size() / 10;
        }
        int pageid = req.getP5();
        if (pageid != 0) {
            ses.setAttribute("mypage", (Object)pageid);
        }
        else {
            try {
                pageid = (int)ses.getAttribute("mypage");
            }
            catch (Exception ex) {}
        }
        if (pageid >= N) {
            pageid = 0;
        }
        if (N > 1) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("更多");
            gpibean.setAct_id(8008);
            gpibean.setP1(showtype);
            gpibean.setP5(pageid + 1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        final int pAGE_COUNT = 10;
        final int start = pAGE_COUNT * pageid;
        if (waiting.size() == 0) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("敌方没在线人员");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        else {
            int k = start;
            if (k < waiting.size()) {
                while (k < start + pAGE_COUNT && k < waiting.size()) {
                    final ChiBiUser user = waiting.get(k);
                    if (user != null && !user.isFight() && user.getSiteid() == 0 && SanGuoLogic.getChiBiPlayerFightCount(ChiBiFightManager.getChiBiFightid(), user.getId()) < 15) {
                        if (user.getTempName() != null) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent(user.getTempName());
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                        }
                        else {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent(String.valueOf(user.getGrade()) + "级" + user.getTempName());
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                        }
                        if (showtype != myside) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("(" + ChiBiFightManager.getWinJf(user.getDistinction()) + "功)");
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(57);
                            gpibean.setContent("攻");
                            gpibean.setAct_id(8008);
                            gpibean.setP2(1);
                            gpibean.setP3(user.getId());
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                    }
                    ++k;
                }
            }
        }
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("刷新");
        gpibean.setAct_id(8008);
        gpibean.setP1(showtype);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("退出");
        gpibean.setAct_id(8008);
        gpibean.setP2(2);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_chibi_zkdetail(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int side = req.getP1();
        final boolean flag = true;
        gpPack.setPage_id(1533);
        gpPack.setPage_type(2);
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1523);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        int chibiid = ChiBiFightManager.getChiBiFightid();
        if (!ChiBiFightManager.isOpen()) {
            --chibiid;
        }
        if (side == ChiBiFightManager.HUAGUOSHAN) {
            gpPack.setTitle("花果山战功榜");
        }
        else {
            gpPack.setTitle("战功榜");
        }
        final ArrayList<FightResult> fighting = SanGuoLogic.getChiBiResultBySide(chibiid, side);
        if (fighting.size() == 0) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("暂无战功榜");
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        else {
            int N = 0;
            if (fighting.size() % 100 > 0) {
                N = fighting.size() / 100;
                ++N;
            }
            else {
                N = fighting.size() / 100;
            }
            int pageid = req.getP5();
            if (pageid >= N) {
                pageid = 0;
            }
            if (N > 1) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("更多");
                gpibean.setAct_id(1533);
                gpibean.setP1(side);
                gpibean.setP5(pageid + 1);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            int i;
            for (int pAGE_COUNT = 100, start = i = pAGE_COUNT * pageid; i < start + pAGE_COUNT && i < fighting.size(); ++i) {
                final FightResult bean = fighting.get(i);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(bean.getName1());
                gpibean.setAct_id(780);
                gpibean.setP1(bean.getP1());
                gpibean.setP2(1523);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("(");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(String.valueOf(bean.getWinnum()) + "功");
                gpibean.setAct_id(1534);
                gpibean.setP1(bean.getP1());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(")");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_chibi_playerfightlogs(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int playerid = req.getP1();
        final int pageid = req.getP5();
        final boolean flag = true;
        gpPack.setPage_id(1534);
        gpPack.setPage_type(2);
        gpPack.setTitle("大闹天宫战功榜");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1523);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        int chibiid = ChiBiFightManager.getChiBiFightid();
        if (!ChiBiFightManager.isOpen()) {
            --chibiid;
        }
        final ArrayList<FightResult> fightlist = SanGuoLogic.getChiBiPlayerFightLogsDetail(chibiid, playerid, pageid, 100);
        if (fightlist.size() >= 100) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("更多");
            gpibean.setAct_id(1534);
            gpibean.setP1(playerid);
            gpibean.setP5(pageid + 1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        if (pageid > 0) {
            if (fightlist.size() < 100 && fightlist.size() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("更多");
                gpibean.setAct_id(1534);
                gpibean.setP1(playerid);
                gpibean.setP5(0);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (fightlist.size() == 0) {
                req.setP1(playerid);
                req.setP5(0);
                return 2;
            }
        }
        String showname = "";
        int showid = 0;
        final FightResult result = null;
        for (final FightResult bean : fightlist) {
            if (bean.getWiner() == playerid) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("战胜");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("败给");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (bean.getP1() == playerid) {
                showname = bean.getName2();
                showid = bean.getP2();
            }
            else {
                showname = bean.getName1();
                showid = bean.getP1();
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(76);
            gpibean.setContent(showname);
            gpibean.setAct_id(780);
            gpibean.setP1(showid);
            gpibean.setP2(1523);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            if (bean.getWiner() == playerid) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("(+" + bean.getWinnum() + ")");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("(" + bean.getFail_jf() + ")");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
        }
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("奖励说明");
        gpibean.setAct_id(1535);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("比赛规则");
        gpibean.setAct_id(1536);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_chibi_jl(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final boolean flag = true;
        gpPack.setPage_id(1535);
        gpPack.setPage_type(1);
        gpPack.setTitle("奖励说明");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1523);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("1.战斗结束后,获胜阵营奖励标准经验值,第一名(200次),第二名(150次),第三名(100次),其他参加者每人获得50次标准战斗经验值");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("2.每个玩家最多可以战斗15次,战胜获得1000经验值,战败获得500经验值,战胜高于自己10级以上对手获得2000经验值,玩家自身和参战仙宠均可获得经验奖励");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("3.总战功排行榜第一名奖励2000金,第二名奖励1500金,第三名奖励1000金");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("4.总战功榜4-13名每人200金");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_chibi_gz(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final boolean flag = true;
        gpPack.setPage_id(1536);
        gpPack.setPage_type(1);
        gpPack.setTitle("比赛规则");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1523);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("1.达到20级的玩家,即可进入擂台参加大闹天宫,每次大闹天宫,最多可交战3次!");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("2.每次战胜一等玄仙得5分,战胜二等上仙得3分,战胜三等散仙得2分,战胜普通对手得1分,战败减1分,败给低于自己10级以下对手减2分");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("3.为了使战斗撮合更加合理化,避免有玩家用小号恶意浪费高级玩家的战斗次数,限制玩家无法向高于自己30级以上的对手发起战斗!");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_chibi_error(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int type = req.getP1();
        boolean flag = true;
        gpPack.setPage_id(1553);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1523);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (type == 1) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "大闹天宫未开放");
        }
        else if (type == 9) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "级别到达20级才能参加战斗.");
        }
        else if (type == 8) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "气血值为0不能进行战斗.");
        }
        else {
            if (type == 7) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "您已参加满15次战斗,不能再继续参战.");
                RequestProcess.sendCancelQRTN(rps);
                return 1;
            }
            flag = false;
            RequestProcess.sendMsgBox(rps, "出错");
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_chibi_zk(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final boolean flag = true;
        gpPack.setPage_id(1554);
        gpPack.setPage_type(2);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1521);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (ChiBiFightManager.isOpen()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("花果山");
            gpibean.setAct_id(1532);
            gpibean.setP1(ChiBiFightManager.HUAGUOSHAN);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("天庭");
            gpibean.setAct_id(1532);
            gpibean.setP1(ChiBiFightManager.TIANBING);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("战况");
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            final ArrayList<ChiBiUser> fighting = (ArrayList<ChiBiUser>)ChiBiFightManager.getFightingPlayer();
            int N = 0;
            if (fighting.size() % 100 > 0) {
                N = fighting.size() / 100;
                ++N;
            }
            else {
                N = fighting.size() / 100;
            }
            int pageid = req.getP5();
            if (pageid >= N) {
                pageid = 0;
            }
            if (N > 1) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("更多");
                gpibean.setAct_id(1554);
                gpibean.setP5(pageid + 1);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            int i;
            for (int pAGE_COUNT = 100, start = i = pAGE_COUNT * pageid; i < start + pAGE_COUNT && i < fighting.size(); ++i) {
                final ChiBiUser user = fighting.get(i);
                if (user != null && user.isFight()) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(user.getName());
                    gpibean.setAct_id(1555);
                    gpibean.setP1(user.getId());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("VS");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(user.getFightuserName());
                    gpibean.setAct_id(1555);
                    gpibean.setP1(user.getFightuserId());
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
        }
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("奖励说明");
        gpibean.setAct_id(1535);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("比赛规则");
        gpibean.setAct_id(1536);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_arena_wait(final SanguoRequest req, final SanguoResponse rps, final Session ses, final SiteBean site) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int act1 = req.getP1();
        String act2 = "";
        if (act1 == 1) {
            act2 = "leave";
        }
        final boolean flag = true;
        gpPack.setPage_id(8003);
        gpPack.setPage_type(1);
        gpPack.setTitle("武神斗");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1525);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (!ArenaSessionManager.isOpen()) {
            ArenaSessionManager.terminateOnline(ses.getRoleid());
            return 3;
        }
        if (User.getHp(ses.getSid()) <= 0) {
            req.setP1(8);
            return 2;
        }
        int state = 0;
        if ((state = ArenaSessionManager.waitFight(ses.getSid())) == 6) {
            AccomplishmentLogic.updateAccomplishment(ses.getRoleid(), 17, ArenaSessionManager.getArenaid(), 0);
            ses.setAttribute("pkfrom", (Object)"arena");
            if (site.getId() == 42) {
                ses.setAttribute("sect", (Object)1525);
            }
            MTK_Logic.process_user_Fight_con(req, rps, ses, site);
            ses.setAttribute("fight_leitai", (Object)"1");
            return 1;
        }
        if (state != 2) {
            req.setP1(state);
            return 2;
        }
        if (User.isFight(ses.getSid())) {
            req.setP1(3);
            return 2;
        }
        if (act2 != null && act2.equals("leave")) {
            ArenaSessionManager.terminateOnline(ses.getRoleid());
            return 3;
        }
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("目前武神斗台有" + ArenaSessionManager.getOnlineCount() + "人正在武神斗!您正在等待和对方进行武神斗,页面会自动刷新寻找对手!");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("刷新");
        gpibean.setAct_id(8003);
        gpibean.setP5(SanGuoUtil.getRan(500));
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("退出武神斗");
        gpibean.setAct_id(8003);
        gpibean.setP1(1);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_arena_viewdetail(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int winer = req.getP1();
        final int arenaid = req.getP2();
        final int pageid = req.getP5();
        final boolean flag = true;
        gpPack.setPage_id(1543);
        gpPack.setPage_type(2);
        gpPack.setTitle("武神斗战胜记录");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1525);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final ArrayList<FightResult> list = SanGuoLogic.getArenaFightDetail(arenaid, winer, pageid, 70);
        if (list.size() >= 70) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("更多");
            gpibean.setAct_id(1543);
            gpibean.setP1(winer);
            gpibean.setP2(arenaid);
            gpibean.setP5(pageid + 1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        if (pageid > 0) {
            if (list.size() < 70 && list.size() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("更多");
                gpibean.setAct_id(1543);
                gpibean.setP1(winer);
                gpibean.setP2(arenaid);
                gpibean.setP5(0);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (list.size() == 0) {
                req.setP1(winer);
                req.setP2(arenaid);
                req.setP5(0);
                return 2;
            }
        }
        String showname = "";
        int showid = 0;
        final FightResult result = null;
        for (final FightResult bean : list) {
            if (bean.getWiner() == winer) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("战胜");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("败给");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (bean.getP1() == winer) {
                showname = bean.getName2();
                showid = bean.getP2();
            }
            else {
                showname = bean.getName1();
                showid = bean.getP1();
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(76);
            gpibean.setContent(showname);
            gpibean.setAct_id(780);
            gpibean.setP1(showid);
            gpibean.setP2(req.getAct_id());
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            if (bean.getWiner() == winer) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("(+" + bean.getWinnum() + ")");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("(0)");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_arena_jl(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final boolean flag = true;
        gpPack.setPage_id(1544);
        gpPack.setPage_type(1);
        gpPack.setTitle("奖励说明");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1525);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("第一名:金砖2000块,随机5级宝石1块.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("第二名:金砖1500块,随机5级宝石1块.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("第三名:金砖1000块,随机5级宝石1块.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("第四-十三名:每人金砖200块");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("幸运奖20名:其中十人每人金砖100块,另外十人获得随机5级宝石1块.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_arena_gz(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final boolean flag = true;
        gpPack.setPage_id(1545);
        gpPack.setPage_type(1);
        gpPack.setTitle("比赛规则");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1525);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("1.每周三,周五举办武神斗大赛,比赛当天晚上21点-22点之间玩家可到擂台点选武神斗大赛进场比武.15级以上玩家可进场由系统随机给玩家配对比试.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("2.武神斗规则:系统撮合对手,胜败判定同切磋,战斗结束后玩家退出场外,待休整好可再次再次进入比赛.每个玩家最多可战斗15次,战胜对手每次积1分,战败积0分.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("3.至22点,按整个武神斗台活动中玩家战斗积分排名确定前13名,分数相同者以先获得分数者为优先以比赛过程中即时刷新的排名顺序为准,并随机产生10名幸运参赛者.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("4.需至少参加过3次战斗的玩家才有机会获得幸运奖");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("5.每次比赛的前3名选手,比赛结束后各增加4,3,2分,其他4-13名选手比赛结束时各增加1分,例如第一名15分,计入最后排名的成绩为19分");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_arena_monthRank(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        int year = req.getP1();
        int month = req.getP2();
        final boolean flag = true;
        gpPack.setPage_id(1546);
        gpPack.setPage_type(2);
        gpPack.setTitle("武神斗月榜");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1525);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final Calendar c = Calendar.getInstance();
        if (year == 0) {
            year = c.get(1);
        }
        if (month == 0) {
            month = c.get(2) + 1;
        }
        if (year < 2008) {
            year = 2008;
        }
        if (year > 3000) {
            year = 3000;
        }
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("上一年");
        gpibean.setAct_id(1546);
        gpibean.setP1(year - 1);
        gpibean.setP2(month);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("下一年");
        gpibean.setAct_id(1546);
        gpibean.setP1(year + 1);
        gpibean.setP2(month);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("上一月");
        gpibean.setAct_id(1546);
        gpibean.setP1(year);
        gpibean.setP2((month - 1 > 0) ? (month - 1) : 1);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("下一月");
        gpibean.setAct_id(1546);
        gpibean.setP1(year);
        gpibean.setP2((month + 1 < 12) ? (month + 1) : 12);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("武神斗月榜" + year + "年" + month + "月");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        final ArrayList<FightResult> list = SanGuoLogic.getArenaPlayerMonthWin(year, month);
        int N = 0;
        if (list.size() % 70 > 0) {
            N = list.size() / 70;
            ++N;
        }
        else {
            N = list.size() / 70;
        }
        int pageid = req.getP5();
        if (pageid >= N) {
            pageid = 0;
        }
        if (N > 1) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("更多");
            gpibean.setAct_id(1546);
            gpibean.setP1(year);
            gpibean.setP2(month);
            gpibean.setP5(pageid + 1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        final int pAGE_COUNT = 70;
        final int start = pAGE_COUNT * pageid;
        if (list.size() > 0) {
            for (int i = start; i < start + pAGE_COUNT; ++i) {
                if (i >= list.size()) {
                    break;
                }
                final FightResult bean = list.get(i);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(String.valueOf(i + 1) + ".");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(bean.getName1());
                gpibean.setAct_id(780);
                gpibean.setP1(bean.getP1());
                gpibean.setP2(req.getAct_id());
                gpibean.setP3(month);
                gpibean.setP5(1546);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("-");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(String.valueOf(bean.getWinnum()) + "分");
                gpibean.setAct_id(1557);
                gpibean.setP1(bean.getP1());
                gpibean.setP2(year);
                gpibean.setP3(month);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
        }
        else {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("没有相关日期的武神斗排行榜");
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_arena_morewiner(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int arenaid = req.getP1();
        final boolean flag = true;
        gpPack.setPage_id(1547);
        gpPack.setPage_type(2);
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1525);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpPack.setTitle("第" + arenaid + "期斗奖排名");
        if (arenaid != 0) {
            final FightResult result = SanGuoLogic.getArenaOrder(arenaid, ses.getRoleid());
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(15);
            gpibean.setContent("您当前处于" + result.getOrder() + "名");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            final int pageid = req.getP5();
            final ArrayList<FightResult> list = SanGuoLogic.getAreanWin(arenaid, pageid, 30);
            int i = pageid * 30;
            if (list.size() >= 30) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("更多");
                gpibean.setAct_id(1547);
                gpibean.setP1(arenaid);
                gpibean.setP5(pageid + 1);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (pageid > 0) {
                if (list.size() < 30 && list.size() > 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(57);
                    gpibean.setContent("更多");
                    gpibean.setAct_id(1547);
                    gpibean.setP1(arenaid);
                    gpibean.setP5(0);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                if (list.size() == 0) {
                    req.setP1(arenaid);
                    req.setP5(0);
                    return 2;
                }
            }
            int count = 0;
            for (final FightResult bean : list) {
                ++count;
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(String.valueOf(++i) + ".");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(bean.getName1());
                gpibean.setAct_id(780);
                gpibean.setP1(bean.getP1());
                gpibean.setP2(req.getAct_id());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("-");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(String.valueOf(bean.getWinnum()) + "分");
                gpibean.setAct_id(1543);
                gpibean.setP1(bean.getP1());
                gpibean.setP2(arenaid);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                if (count <= 10 && ((req.getCln_ver() == null) ? 0 : Integer.parseInt(req.getCln_ver())) >= SanGuoUtil.fight_video_cln_ver && SanGuoUtil.set_lx_button) {
                    final ArrayList<FightVideoTapeBean> flist = FightVideoTapeLogic.selectUserActivityMovie(bean.getP1(), 20, arenaid);
                    if (flist == null || flist.size() <= 0) {
                        continue;
                    }
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("        ");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(57);
                    gpibean.setContent("赏");
                    gpibean.setAct_id(11111);
                    gpibean.setP1(bean.getP1());
                    gpibean.setP2(20);
                    gpibean.setP3(arenaid);
                    gpibean.setP4(1547);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_arena_morehistory(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final boolean flag = true;
        gpPack.setPage_id(1548);
        gpPack.setPage_type(2);
        gpPack.setTitle("武神斗历届记录");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1525);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final Calendar c = Calendar.getInstance();
        final int year = c.get(1);
        final int month = c.get(2) + 1;
        for (int i = year; i > 2008; --i) {
            for (int j = month; j > 0; --j) {
                if (year != 2009 || j > 3) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(String.valueOf(i) + "年" + j + "月");
                    gpibean.setAct_id(1546);
                    gpibean.setP1(i);
                    gpibean.setP2(j);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
            }
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_arena_error(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int type = req.getP1();
        boolean flag = true;
        gpPack.setPage_id(1556);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1525);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (type == 1) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "武神斗大赛未开放");
        }
        else if (type == 3) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
        }
        else if (type == 5) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "您需要达到15级才可参加武神斗大赛");
        }
        else if (type == 7) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "您在武神斗台已战斗15次,不能再进入战斗了.");
        }
        else if (type == 8) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "你的气血值为0,不可能参加战斗.");
        }
        else {
            flag = false;
            RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_arena_viewmonthdetail(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int winer = req.getP1();
        final int year = req.getP2();
        final int month = req.getP3();
        final boolean flag = true;
        gpPack.setPage_id(1557);
        gpPack.setPage_type(2);
        gpPack.setTitle("武神斗战胜记录");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1546);
        gpPack.setRtn_p1(year);
        gpPack.setRtn_p2(month);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final int pageid = req.getP5();
        final ArrayList<FightResult> list = SanGuoLogic.getArenaFightMonthDetail(winer, pageid, 80);
        if (list.size() >= 80) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("更多");
            gpibean.setAct_id(1557);
            gpibean.setP1(winer);
            gpibean.setP5(pageid + 1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        if (pageid > 0) {
            if (list.size() < 80 && list.size() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("更多");
                gpibean.setAct_id(1557);
                gpibean.setP1(winer);
                gpibean.setP5(0);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (list.size() == 0) {
                req.setP1(winer);
                req.setP5(0);
                return 2;
            }
        }
        String showname = "";
        int showid = 0;
        final FightResult result = null;
        for (final FightResult bean : list) {
            if (bean.getWiner() == winer) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("战胜");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("败给");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (bean.getP1() == winer) {
                showname = bean.getName2();
                showid = bean.getP2();
            }
            else {
                showname = bean.getName1();
                showid = bean.getP1();
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(76);
            gpibean.setContent(showname);
            gpibean.setAct_id(780);
            gpibean.setP2(req.getAct_id());
            gpibean.setP1(showid);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            if (bean.getWiner() == winer) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("(+" + bean.getWinnum() + ")");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("(0)");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static void send_sectpk_sect_rank_by_month(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final int year = req.getP1();
        final int month = req.getP2();
        int pageid = req.getP5();
        int nextYear = 0;
        int nextMonth = 0;
        int lastYear = 0;
        int lastMonth = 0;
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        gpPack.setPage_id(1580);
        gpPack.setPage_type(2);
        gpPack.setTitle(String.valueOf(year % 100) + "年" + month + "月派战月榜");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1522);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (pageid <= 1) {
            if (month <= 1) {
                lastYear = year - 1;
                lastMonth = 12;
                nextYear = year;
                nextMonth = month + 1;
            }
            else if (month >= 12) {
                lastYear = year;
                lastMonth = month - 1;
                nextYear = year + 1;
                nextMonth = 1;
            }
            else {
                lastYear = year;
                lastMonth = month - 1;
                nextYear = year;
                nextMonth = month + 1;
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("上月");
            gpibean.setAct_id(1580);
            gpibean.setP1(lastYear);
            gpibean.setP2(lastMonth);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("下月");
            gpibean.setAct_id(1580);
            gpibean.setP1(nextYear);
            gpibean.setP2(nextMonth);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        final ArrayList<MAF_Religion_Bean> list = SectFightLogic.getSectRankListByMonth(year, month);
        if (list == null || list.size() == 0) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("当月没有比赛记录");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            rps.bufHT.put(600, gpPack);
            return;
        }
        int N = 0;
        final int pAGE_COUNT = 50;
        if (list.size() % pAGE_COUNT > 0) {
            N = list.size() / pAGE_COUNT;
            ++N;
        }
        else {
            N = list.size() / pAGE_COUNT;
        }
        if (pageid >= N) {
            pageid = 0;
        }
        int i;
        for (int start = i = pAGE_COUNT * pageid; i < start + pAGE_COUNT && i < list.size(); ++i) {
            final MAF_Religion_Bean curSect = list.get(i);
            if (curSect != null) {
                final Religion_Bean sect = ReligionLogic.getReligionInfo(curSect.getId());
                if (sect != null) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(String.valueOf(i + 1) + ".");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(sect.getName());
                    gpibean.setAct_id(1581);
                    gpibean.setP1(curSect.getId());
                    gpibean.setP2(year);
                    gpibean.setP3(month);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(String.valueOf(curSect.getPoint()) + "胜");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
        }
        if (N > 1) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("更多");
            gpibean.setAct_id(1580);
            gpibean.setP1(year);
            gpibean.setP2(month);
            gpibean.setP5(pageid + 1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        rps.bufHT.put(600, gpPack);
    }
    
    public static void send_sectpk_sect_info(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final int sectid = req.getP1();
        final int year = req.getP2();
        final int month = req.getP3();
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        gpPack.setPage_id(1581);
        gpPack.setPage_type(2);
        gpPack.setTitle("教派信息");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1580);
        gpPack.setRtn_p1(year);
        gpPack.setRtn_p2(month);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final Religion_Bean sect = ReligionLogic.getReligionInfo(sectid);
        if (sect == null) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("指定的教派不存在");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            rps.bufHT.put(600, gpPack);
            return;
        }
        gpPack.setTitle(String.valueOf(sect.getName()) + "-战功排行");
        final ArrayList<MAF_Player> list = SectFightLogic.getSectPlayerRankListByMonth(sectid, year, month);
        if (list == null || list.size() == 0) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("暂时没有战功信息");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            rps.bufHT.put(600, gpPack);
            return;
        }
        int N = 0;
        int pageid = req.getP5();
        final int pAGE_COUNT = 50;
        if (list.size() % pAGE_COUNT > 0) {
            N = list.size() / pAGE_COUNT;
            ++N;
        }
        else {
            N = list.size() / pAGE_COUNT;
        }
        if (pageid >= N) {
            pageid = 0;
        }
        int i;
        for (int start = i = pAGE_COUNT * pageid; i < start + pAGE_COUNT && i < list.size(); ++i) {
            final MAF_Player player = list.get(i);
            if (player != null) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(String.valueOf(i + 1) + ".");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(player.getName());
                gpibean.setAct_id(1020);
                gpibean.setP1(player.getId());
                gpibean.setP2(sectid);
                gpibean.setP3(year);
                gpibean.setP4(month);
                gpibean.setP5(req.getAct_id());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(String.valueOf(player.getLvl()) + "级" + RoleLogic.getRoleType(player.getRoletype()).getName());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                if (i + 1 <= 10 && ((req.getCln_ver() == null) ? 0 : Integer.parseInt(req.getCln_ver())) >= SanGuoUtil.fight_video_cln_ver && SanGuoUtil.set_lx_button) {
                    final ArrayList<FightVideoTapeBean> rlist = (ArrayList<FightVideoTapeBean>)FightDAO.selectUserActivityMovieByYearMonth(player.getId(), 8, year, month);
                    if (rlist != null && rlist.size() > 0) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("        ");
                        gpibean.setIs_NewLine(2);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(57);
                        gpibean.setContent("赏");
                        gpibean.setAct_id(11113);
                        gpibean.setP1(player.getId());
                        gpibean.setP2(8);
                        gpibean.setP3(sectid);
                        gpibean.setP4(year);
                        gpibean.setP5(month);
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                }
            }
        }
        if (N > 1) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("更多");
            gpibean.setAct_id(1581);
            gpibean.setP1(sectid);
            gpibean.setP2(year);
            gpibean.setP3(month);
            gpibean.setP5(pageid + 1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        rps.bufHT.put(600, gpPack);
    }
    
    public static int send_enemy_fightplayer(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int leave = req.getP3();
        ArrayList<SectPkUser> list = null;
        final boolean flag = true;
        gpPack.setPage_id(8005);
        gpPack.setPage_type(2);
        gpPack.setTitle("敌对玩家");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (leave == 1) {
            RequestProcess.sendCancelQRTN(rps);
            final SiteBean site = User.getUserCurSite(ses.getSid());
            RequestProcess.send_to_site(req, rps, ses, site);
            return 1;
        }
        if (User.isFight(ses.getSid())) {
            final SiteBean site = User.getUserCurSite(ses.getSid());
            MTK_Logic.process_user_Fight_con(req, rps, ses, site);
            return 1;
        }
        int act_id = 0;
        try {
            act_id = (int)ses.getAttribute("clearsect");
        }
        catch (Exception e) {
            act_id = 0;
        }
        if (act_id > 0) {
            out_sect(req, rps, ses);
            ses.removeAttribute("clearsect");
            return 1;
        }
        final SectPkUser mySectPk = SectFightManager.getSectPkUser(ses.getRoleid());
        final int fightSectId = SectFightManager.getFightSectid(mySectPk.getSectid());
        list = (ArrayList<SectPkUser>)SectFightManager.getSectAllowShowPlayerList(fightSectId, mySectPk.getPosition());
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("刷新");
        gpibean.setAct_id(8005);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("退出");
        gpibean.setAct_id(8005);
        gpibean.setP3(1);
        gpibean.setIs_NewLine(2);
        gpPack.list.add(gpibean);
        if (list != null && list.size() > 0) {
            int N = 0;
            int pageid = req.getP5();
            final int pAGE_COUNT = 50;
            if (list.size() % pAGE_COUNT > 0) {
                N = list.size() / pAGE_COUNT;
                ++N;
            }
            else {
                N = list.size() / pAGE_COUNT;
            }
            if (pageid >= N) {
                pageid = 0;
            }
            final int start = pAGE_COUNT * pageid;
            final ArrayList<SectPkUser> newlist = new ArrayList<SectPkUser>();
            for (int i = 0; i < list.size(); ++i) {
                final SectPkUser suser = list.get(i);
                if (suser.getCm_qz_status() == 1 || suser.getCm_qz_status() == 2) {
                    newlist.add(suser);
                }
            }
            for (int i = 0; i < list.size(); ++i) {
                final SectPkUser suser = list.get(i);
                final Session sess = Session.getSession(suser.getId());
                if (suser.getCm_qz_status() != 1 && suser.getCm_qz_status() != 2 && User.isFight(sess.getSid())) {
                    newlist.add(suser);
                }
            }
            for (int i = start; i < start + pAGE_COUNT; ++i) {
                if (i >= list.size()) {
                    break;
                }
                final SectPkUser user = list.get(i);
                final Session sess = Session.getSession(user.getId());
                final SiteBean site2 = SiteLogic.getUserWhere(user.getId());
                if (!user.isFight() && site2.getId() == 46) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(String.valueOf(user.getName()) + "(" + User.getLvl(sess.getSid()) + "级)");
                    gpibean.setAct_id(780);
                    gpibean.setP1(user.getId());
                    gpibean.setP2(req.getAct_id());
                    gpibean.setIs_NewLine(1);
                    if (user.getCm_qz_status() == 1) {
                        gpibean.setContent(String.valueOf(user.getName()) + "(" + User.getLvl(sess.getSid()) + "级)" + "(攻城中)");
                    }
                    else if (user.getCm_qz_status() == 2) {
                        gpibean.setContent(String.valueOf(user.getName()) + "(" + User.getLvl(sess.getSid()) + "级)" + "(攻旗中)");
                    }
                    else if (!User.isFight(sess.getSid())) {
                        gpibean.setContent(String.valueOf(user.getName()) + "(" + User.getLvl(sess.getSid()) + "级)" + "(待战中)");
                    }
                    gpPack.list.add(gpibean);
                    final int winCount = SectFightLogic.getUserSectWinCount(user.getId(), SectFightManager.fightId, SectFightManager.turnId);
                    final int failCount = SectFightLogic.getUserSectFailCount(user.getId(), SectFightManager.fightId, SectFightManager.turnId);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(String.valueOf(winCount) + "胜" + failCount + "负");
                    gpibean.setAct_id(780);
                    gpibean.setP1(user.getId());
                    gpibean.setP2(req.getAct_id());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("          ");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(57);
                    gpibean.setContent("攻击");
                    gpibean.setAct_id(6061);
                    gpibean.setP1(user.getId());
                    gpibean.setP2(req.getAct_id());
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
        }
        else {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("暂时没有可攻击的敌对帮派玩家");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        final SiteBean site3 = User.getUserCurSite(ses.getSid());
        if (User.isFight(ses.getSid())) {
            MTK_Logic.process_user_Fight_con(req, rps, ses, site3);
        }
        return 1;
    }
    
    public static int attack_enemy(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final int pkRoleId = req.getP1();
        final int rtn = req.getP2();
        String message = "";
        final SiteBean site = new SiteBean();
        message = SectFightManager.fightAct(ses.getRoleid(), pkRoleId);
        if (message.equals("")) {
            MTK_Logic.process_user_Fight_con(req, rps, ses, site);
        }
        else {
            RequestProcess.sendMsgBox(rps, message);
        }
        return 1;
    }
    
    public static int stop_attack_cm_qz(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final int type = req.getP1();
        final SectPkUser mySectPk = SectFightManager.getSectPkUser(ses.getRoleid());
        final int fightSectid = SectFightManager.getFightSectid(mySectPk.getSectid());
        final SectFightDurability durability = SectFightManager.getSectDurability(fightSectid);
        if (type == 1) {
            SectFightLogic.updateCMQZStatus(ses.getRoleid(), 0);
            durability.setCmAlreadyAttack(true);
        }
        else if (type == 2) {
            SectFightLogic.updateCMQZStatus(ses.getRoleid(), 0);
            durability.setCmAlreadyAttack(true);
        }
        final SiteBean site = User.getUserCurSite(ses.getSid());
        RequestProcess.sendSiteInfo(req, rps, ses);
        RequestProcess.send_site_user_info(req, rps, ses, site);
        RequestProcess.send_Site_Npc_List(req, rps, ses, site);
        RequestProcess.sendUserInfo(req, rps, ses);
        RequestProcess.sendUserStateInfo(req, rps, ses);
        RequestProcess.process_SEND_MAP_CORTEGE(req, rps, ses, site);
        RequestProcess.sendChat_ALL(req, rps, ses, site);
        RequestProcess.send_Site_MoreUser_List(req, rps, ses, site);
        return 1;
    }
    
    public static int attack_cm(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int type = req.getP1();
        final int act = req.getP2();
        final int leave = req.getP3();
        ArrayList<SectPkUser> list = null;
        final boolean flag = true;
        final String ss = "城门";
        gpPack.setPage_id(8004);
        gpPack.setPage_type(2);
        gpPack.setTitle("攻击" + ss);
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(6068);
        gpPack.setRtn_p1(1);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (leave == 1) {
            RequestProcess.sendCancelQRTN(rps);
            final SiteBean site = User.getUserCurSite(ses.getSid());
            RequestProcess.send_to_site(req, rps, ses, site);
            return 1;
        }
        String str = "";
        if (User.isFight(ses.getSid())) {
            final SiteBean site2 = User.getUserCurSite(ses.getSid());
            MTK_Logic.process_user_Fight_con(req, rps, ses, site2);
            return 1;
        }
        int act_id = 0;
        try {
            act_id = (int)ses.getAttribute("clearsect");
        }
        catch (Exception e) {
            act_id = 0;
        }
        if (act_id > 0) {
            out_sect(req, rps, ses);
            ses.removeAttribute("clearsect");
            return 1;
        }
        final SectPkUser mySectPk = SectFightManager.getSectPkUser(ses.getRoleid());
        final int fightSectId = SectFightManager.getFightSectid(mySectPk.getSectid());
        if (act == 1) {
            str = SectFightLogic.attackCmQZ(ses, type);
        }
        final SectFightDurability durability = SectFightManager.getSectDurability(fightSectId);
        if (str.length() > 0) {
            RequestProcess.sendMsgBox(rps, str);
            final Religion_Bean a = ReligionLogic.getReligionInfo(mySectPk.getSectid());
            if (durability.getCm() < SectFightManager.getSectCmInitDurability(a.getLevel())) {
                if (SectFightManager.getHassend("cm") == 0) {
                    final String content = "我军" + mySectPk.getName() + "开始攻击敌方城门！";
                    final String content2 = "敌军" + mySectPk.getName() + "开始攻击我方城门！";
                    SectFightLogic.sendHeadMessageToSect(mySectPk.getSectid(), content);
                    SectFightLogic.sendHeadMessageToSect(fightSectId, content2);
                    SectFightManager.addHassend("cm", ses.getRoleid());
                }
            }
            else if (durability.getCm() <= 0 && SectFightManager.getHassend("overcm") == 0) {
                final String content = "敌方城门已被我军" + mySectPk.getName() + "攻破！";
                final String content2 = "我方城门已被敌军" + mySectPk.getName() + "攻破！";
                SectFightLogic.sendHeadMessageToSect(mySectPk.getSectid(), content);
                SectFightLogic.sendHeadMessageToSect(fightSectId, content2);
                SectFightManager.addHassend("overcm", ses.getRoleid());
            }
        }
        final SectPkUser my = SectFightManager.getSectPkUser(ses.getRoleid());
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent(String.valueOf(ss) + ":" + durability.getCm());
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        req.setP1(1);
        req.setP2(1);
        SanGuoUtil.getRan(500);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("刷新");
        gpibean.setAct_id(8004);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        if (durability.getCm() < 1) {
            final SiteBean site3 = User.getUserCurSite(ses.getSid());
            RequestProcess.send_Site_Npc_List(req, rps, ses, site3);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("城门已破");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("攻进敌城");
            gpibean.setAct_id(6065);
            gpibean.setP1(3);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("回城防守");
            gpibean.setAct_id(6065);
            gpibean.setP1(4);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        else if (durability.isQzAlreadyAttack()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("正在攻打城门中");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        else {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("攻打城门");
            gpibean.setAct_id(8004);
            gpibean.setP1(1);
            gpibean.setP2(1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("退出");
        gpibean.setAct_id(8004);
        gpibean.setP3(1);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        list = (ArrayList<SectPkUser>)SectFightManager.getSectAllowShowPlayerList(fightSectId, mySectPk.getPosition());
        if (durability.getQz() > 0) {
            if (list != null && list.size() > 0) {
                int N = 0;
                int pageid = req.getP5();
                final int pAGE_COUNT = 50;
                if (list.size() % pAGE_COUNT > 0) {
                    N = list.size() / pAGE_COUNT;
                    ++N;
                }
                else {
                    N = list.size() / pAGE_COUNT;
                }
                if (pageid >= N) {
                    pageid = 0;
                }
                final int start = pAGE_COUNT * pageid;
                final ArrayList<SectPkUser> newlist = new ArrayList<SectPkUser>();
                for (int i = 0; i < list.size(); ++i) {
                    final SectPkUser suser = list.get(i);
                    if (suser.getCm_qz_status() == 1 || suser.getCm_qz_status() == 2) {
                        newlist.add(suser);
                    }
                }
                for (int i = 0; i < list.size(); ++i) {
                    final SectPkUser suser = list.get(i);
                    final Session sess = Session.getSession(suser.getId());
                    if (suser.getCm_qz_status() != 1 && suser.getCm_qz_status() != 2 && User.isFight(sess.getSid())) {
                        newlist.add(suser);
                    }
                }
                for (int i = start; i < start + pAGE_COUNT; ++i) {
                    if (i >= list.size()) {
                        break;
                    }
                    final SectPkUser user = list.get(i);
                    final Session sess = Session.getSession(user.getId());
                    final SiteBean site4 = SiteLogic.getUserWhere(user.getId());
                    if (!user.isFight() && site4.getId() == 46) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(76);
                        gpibean.setContent(String.valueOf(user.getName()) + "(" + User.getLvl(sess.getSid()) + "级)");
                        gpibean.setAct_id(780);
                        gpibean.setP1(user.getId());
                        gpibean.setP2(req.getAct_id());
                        gpibean.setIs_NewLine(1);
                        if (user.getCm_qz_status() == 1) {
                            gpibean.setContent(String.valueOf(user.getName()) + "(" + User.getLvl(sess.getSid()) + "级)" + "(攻城中)");
                        }
                        else if (user.getCm_qz_status() == 2) {
                            gpibean.setContent(String.valueOf(user.getName()) + "(" + User.getLvl(sess.getSid()) + "级)" + "(攻旗中)");
                        }
                        else if (!User.isFight(sess.getSid())) {
                            gpibean.setContent(String.valueOf(user.getName()) + "(" + User.getLvl(sess.getSid()) + "级)" + "(待战中)");
                        }
                        else if (User.isFight(sess.getSid())) {
                            gpibean.setContent(String.valueOf(user.getName()) + "(" + user.getGrade() + "级)" + "(战斗中)");
                        }
                        gpPack.list.add(gpibean);
                        final int winCount = SectFightLogic.getUserSectWinCount(user.getId(), SectFightManager.fightId, SectFightManager.turnId);
                        final int failCount = SectFightLogic.getUserSectFailCount(user.getId(), SectFightManager.fightId, SectFightManager.turnId);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(76);
                        gpibean.setContent(String.valueOf(winCount) + "胜" + failCount + "负");
                        gpibean.setAct_id(780);
                        gpibean.setP1(user.getId());
                        gpibean.setP2(req.getAct_id());
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("          ");
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(57);
                        gpibean.setContent("攻击");
                        gpibean.setAct_id(6061);
                        gpibean.setP1(user.getId());
                        gpibean.setP2(req.getAct_id());
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                }
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("暂时没有可攻击的敌对帮派玩家");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int attack_qz(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int type = req.getP1();
        final int act = req.getP2();
        final int leave = req.getP3();
        ArrayList<SectPkUser> list = null;
        final boolean flag = true;
        final String ss = "教派守护";
        gpPack.setPage_id(8006);
        gpPack.setPage_type(2);
        gpPack.setTitle("攻击" + ss);
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(6068);
        gpPack.setRtn_p1(2);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        String str = "";
        if (leave == 1) {
            RequestProcess.sendCancelQRTN(rps);
            final SiteBean site = User.getUserCurSite(ses.getSid());
            RequestProcess.send_to_site(req, rps, ses, site);
            return 1;
        }
        if (User.isFight(ses.getSid())) {
            final SiteBean site = User.getUserCurSite(ses.getSid());
            MTK_Logic.process_user_Fight_con(req, rps, ses, site);
            return 1;
        }
        int act_id = 0;
        try {
            act_id = (int)ses.getAttribute("clearsect");
        }
        catch (Exception e) {
            act_id = 0;
        }
        if (act_id > 0) {
            out_sect(req, rps, ses);
            ses.removeAttribute("clearsect");
            return 1;
        }
        if (act == 1) {
            str = SectFightLogic.attackCmQZ(ses, type);
        }
        final SectPkUser mySectPk = SectFightManager.getSectPkUser(ses.getRoleid());
        final int fightSectId = SectFightManager.getFightSectid(mySectPk.getSectid());
        final SectFightDurability durability = SectFightManager.getSectDurability(fightSectId);
        if (str.length() > 0) {
            RequestProcess.sendMsgBox(rps, str);
            final Religion_Bean a = ReligionLogic.getReligionInfo(mySectPk.getSectid());
            if (durability.getQz() < SectFightManager.getSectQzInitDurability(a.getLevel())) {
                if (SectFightManager.getHassend("qz") == 0) {
                    final String content = "我军" + mySectPk.getName() + "开始攻击敌方守护！";
                    final String content2 = "敌军" + mySectPk.getName() + "开始攻击我方守护！";
                    SectFightLogic.sendHeadMessageToSect(mySectPk.getSectid(), content);
                    SectFightLogic.sendHeadMessageToSect(fightSectId, content2);
                    SectFightManager.addHassend("qz", ses.getRoleid());
                }
            }
            else if (durability.getQz() <= 0 && SectFightManager.getHassend("overqz") == 0) {
                final String content = "我方" + mySectPk.getName() + "打败，本次派战我方战败";
                final String content2 = "我方守护已经被敌军" + mySectPk.getName() + "打败！";
                SectFightLogic.sendHeadMessageToSect(mySectPk.getSectid(), content);
                SectFightLogic.sendHeadMessageToSect(fightSectId, content2);
                SectFightManager.addHassend("overqz", ses.getRoleid());
                out_sect(req, rps, ses);
                return 1;
            }
        }
        final SectPkUser my = SectFightManager.getSectPkUser(ses.getRoleid());
        final int fightSectid = SectFightManager.getFightSectid(my.getSectid());
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent(String.valueOf(ss) + ":" + durability.getQz());
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        SanGuoUtil.getRan(500);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("刷新");
        gpibean.setAct_id(8006);
        gpibean.setP1(2);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        if (durability.getQz() < 1) {
            final SiteBean site2 = User.getUserCurSite(ses.getSid());
            RequestProcess.send_Site_Npc_List(req, rps, ses, site2);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("守护已死");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        else if (durability.isQzAlreadyAttack()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("正在攻打守护中");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        else {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("攻打守护");
            gpibean.setAct_id(8006);
            gpibean.setP1(2);
            gpibean.setP2(1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("退出");
        gpibean.setAct_id(8006);
        gpibean.setP3(1);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        list = (ArrayList<SectPkUser>)SectFightManager.getSectAllowShowPlayerList(fightSectId, mySectPk.getPosition());
        if (durability.getQz() > 0) {
            if (list != null && list.size() > 0) {
                int N = 0;
                int pageid = req.getP5();
                final int pAGE_COUNT = 50;
                if (list.size() % pAGE_COUNT > 0) {
                    N = list.size() / pAGE_COUNT;
                    ++N;
                }
                else {
                    N = list.size() / pAGE_COUNT;
                }
                if (pageid >= N) {
                    pageid = 0;
                }
                final int start = pAGE_COUNT * pageid;
                final ArrayList<SectPkUser> newlist = new ArrayList<SectPkUser>();
                for (int i = 0; i < list.size(); ++i) {
                    final SectPkUser suser = list.get(i);
                    if (suser.getCm_qz_status() == 1 || suser.getCm_qz_status() == 2) {
                        newlist.add(suser);
                    }
                }
                for (int i = 0; i < list.size(); ++i) {
                    final SectPkUser suser = list.get(i);
                    final Session sess = Session.getSession(suser.getId());
                    if (suser.getCm_qz_status() != 1 && suser.getCm_qz_status() != 2 && User.isFight(sess.getSid())) {
                        newlist.add(suser);
                    }
                }
                for (int i = start; i < start + pAGE_COUNT; ++i) {
                    if (i >= list.size()) {
                        break;
                    }
                    final SectPkUser user = list.get(i);
                    final Session sess = Session.getSession(user.getId());
                    final SiteBean site3 = SiteLogic.getUserWhere(user.getId());
                    if (!user.isFight() && site3.getId() == 46) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(76);
                        gpibean.setContent(String.valueOf(user.getName()) + "(" + user.getGrade() + "级)");
                        gpibean.setAct_id(780);
                        gpibean.setP1(user.getId());
                        gpibean.setP2(req.getAct_id());
                        gpibean.setIs_NewLine(1);
                        if (user.getCm_qz_status() == 1) {
                            gpibean.setContent(String.valueOf(user.getName()) + "(" + user.getGrade() + "级)" + "(攻城中)");
                        }
                        else if (user.getCm_qz_status() == 2) {
                            gpibean.setContent(String.valueOf(user.getName()) + "(" + user.getGrade() + "级)" + "(攻旗中)");
                        }
                        else if (!User.isFight(sess.getSid())) {
                            gpibean.setContent(String.valueOf(user.getName()) + "(" + user.getGrade() + "级)" + "(待战中)");
                        }
                        else if (User.isFight(sess.getSid())) {
                            gpibean.setContent(String.valueOf(user.getName()) + "(" + user.getGrade() + "级)" + "(战斗中)");
                        }
                        gpPack.list.add(gpibean);
                        final int winCount = SectFightLogic.getUserSectWinCount(user.getId(), SectFightManager.fightId, SectFightManager.turnId);
                        final int failCount = SectFightLogic.getUserSectFailCount(user.getId(), SectFightManager.fightId, SectFightManager.turnId);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(76);
                        gpibean.setContent(String.valueOf(winCount) + "胜" + failCount + "负");
                        gpibean.setAct_id(780);
                        gpibean.setP1(user.getId());
                        gpibean.setP2(req.getAct_id());
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("          ");
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(57);
                        gpibean.setContent("攻击");
                        gpibean.setAct_id(6061);
                        gpibean.setP1(user.getId());
                        gpibean.setP2(req.getAct_id());
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                }
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("暂时没有可攻击的敌对帮派玩家");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int enter_sect_map(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final int siteid = req.getP1();
        final boolean flag = true;
        gpPack.setPage_id(6060);
        gpPack.setPage_type(2);
        gpPack.setTitle("敌对玩家");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        boolean enter = false;
        final MyReligion_Bean r1 = ReligionLogic.getUserReligion(ses.getRoleid());
        try {
            if (SectFightManager.getSectPos(r1.getId()) == -1 || SectFightManager.getSectPos(r1.getId()) == 1) {
                enter = true;
            }
        }
        catch (Exception e) {
            enter = false;
        }
        int fromOldSiteId2 = 0;
        int x = 0;
        int y = 0;
        String message = "";
        if (SectFightManager.isEnterTime()) {
            if (r1 != null) {
                if (SectFightDAO.selectFightSect(r1.getId(), SectFightManager.getTurnId())) {
                    if (enter) {
                        message = SectFightManager.enterFight2(ses.getSid());
                        if (message.equals("")) {
                            final int fromOldSiteId3 = User.getUserCurSiteId(ses.getSid());
                            final int[] tpos = new int[2];
                            if (SectFightManager.getSectPos(r1.getId()) == -1) {
                                x = 406;
                                y = 154;
                                fromOldSiteId2 = User.getUserCurSiteId(ses.getSid());
                            }
                            else {
                                x = 402;
                                y = 714;
                                fromOldSiteId2 = User.getUserCurSiteId(ses.getSid());
                            }
                            tpos[0] = x;
                            tpos[1] = y;
                            User.setRolePosition(ses.getSid(), tpos);
                            SiteLogic.setUserCurSite(ses.getSid(), siteid);
                            SanGuoLogic.insertRoleSiteLog(ses.getRoleid(), User.getUserCurSiteId(ses.getSid()), User.getUserFromSiteId(ses.getSid()), fromOldSiteId2);
                            SiteLogic.routeEnterSiteUser(ses.getSid(), ses.getRoleid(), User.getUserCurSiteId(ses.getSid()));
                            SiteLogic.routeExitSiteUser(ses.getRoleid(), fromOldSiteId3);
                            SiteLogic.clearSiteUserShowList(ses.getRoleid());
                            final SiteBean site = User.getUserCurSite(ses.getSid());
                            RequestProcess.sendSiteInfo(req, rps, ses);
                            RequestProcess.send_site_user_info(req, rps, ses, site);
                            RequestProcess.send_Site_Npc_List(req, rps, ses, site);
                            RequestProcess.sendUserInfo(req, rps, ses);
                            RequestProcess.sendUserStateInfo(req, rps, ses);
                            RequestProcess.process_SEND_MAP_CORTEGE(req, rps, ses, site);
                            RequestProcess.sendChat_ALL(req, rps, ses, site);
                            RequestProcess.send_Site_MoreUser_List(req, rps, ses, site);
                        }
                        else {
                            RequestProcess.sendMsgBox(rps, message);
                        }
                    }
                    else {
                        RequestProcess.sendMsgBox(rps, "此次大战不是您所属的教派");
                    }
                }
                else {
                    RequestProcess.sendMsgBox(rps, "您的教派没有入围决赛");
                }
            }
            else {
                RequestProcess.sendMsgBox(rps, "您还没有教派无法进入教派大战");
            }
        }
        else {
            RequestProcess.sendMsgBox(rps, "进场时间已经结束");
        }
        return 1;
    }
    
    public static int sect_move(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final int inorout = req.getP1();
        final SectPkUser mySectPk = SectFightManager.getSectPkUser(ses.getRoleid());
        final int[] tpos = new int[2];
        int x = 0;
        int y = 0;
        if (SectFightManager.isFirstFighting() || SectFightManager.isSecondFighting() || SectFightManager.isFinalFighting()) {
            if (SectFightManager.sectPos.get(mySectPk.getSectid()) == 1) {
                if (inorout == 1) {
                    x = 558;
                    y = 522;
                    mySectPk.setPosition(0);
                }
                else if (inorout == 2) {
                    x = 564;
                    y = 672;
                    mySectPk.setPosition(mySectPk.getSectid());
                }
                else if (inorout == 3) {
                    final int fightSectid = SectFightManager.getFightSectid(mySectPk.getSectid());
                    SectFightLogic.broadcastMessageToSect(mySectPk.getSectid(), "我军勇将" + mySectPk.getName() + "杀入敌城，敌军大乱！");
                    SectFightLogic.broadcastMessageToSect(fightSectid, "敌军" + mySectPk.getName() + "率先杀入我军城内！");
                    x = 240;
                    y = 186;
                    mySectPk.setPosition(fightSectid);
                }
                else if (inorout == 4) {
                    x = 238;
                    y = 310;
                    mySectPk.setPosition(0);
                }
            }
            else if (SectFightManager.sectPos.get(mySectPk.getSectid()) == -1) {
                if (inorout == 1) {
                    x = 238;
                    y = 310;
                    mySectPk.setPosition(0);
                }
                else if (inorout == 2) {
                    x = 240;
                    y = 186;
                    mySectPk.setPosition(mySectPk.getSectid());
                }
                else if (inorout == 3) {
                    final int fightSectid = SectFightManager.getFightSectid(mySectPk.getSectid());
                    SectFightLogic.broadcastMessageToSect(mySectPk.getSectid(), "我军勇将" + mySectPk.getName() + "杀入敌城，敌军大乱！");
                    SectFightLogic.broadcastMessageToSect(fightSectid, "敌军" + mySectPk.getName() + "率先杀入我军城内！");
                    x = 564;
                    y = 672;
                    mySectPk.setPosition(fightSectid);
                }
                else if (inorout == 4) {
                    x = 558;
                    y = 522;
                    mySectPk.setPosition(0);
                }
            }
            tpos[0] = x;
            tpos[1] = y;
            User.setRolePosition(ses.getSid(), tpos);
            final SiteBean site = User.getUserCurSite(ses.getSid());
            SiteLogic.routeEnterSiteUser(ses.getSid(), ses.getRoleid(), User.getUserCurSiteId(ses.getSid()));
            RequestProcess.sendSiteInfo(req, rps, ses);
            RequestProcess.send_site_user_info(req, rps, ses, site);
            RequestProcess.send_Site_Npc_List(req, rps, ses, site);
            RequestProcess.sendUserInfo(req, rps, ses);
            RequestProcess.sendUserStateInfo(req, rps, ses);
            RequestProcess.process_SEND_MAP_CORTEGE(req, rps, ses, site);
            RequestProcess.sendChat_ALL(req, rps, ses, site);
            RequestProcess.correct_client_coordinate(req, rps, ses);
            RequestProcess.send_Site_MoreUser_List(req, rps, ses, site);
        }
        else {
            RequestProcess.sendMsgBox(rps, "现为进场时间,还不能出城迎战!距离开场还有" + SectFightLogic.getFirstBeginFightingLeavingTime());
        }
        return 1;
    }
    
    public static int sect_sect_PK_failplayer(final SanguoRequest req, final SanguoResponse rps, final Session ses, final int id) {
        if (id > 0) {
            final int[] tpos = new int[2];
            int x = 0;
            int y = 0;
            final int roleid = ses.getRoleid();
            final SectPkUser user = SectFightManager.getSectPkUser(id);
            if (user != null) {
                final int winCount = SectFightLogic.getUserSectWinCount(roleid, SectFightManager.fightId, SectFightManager.turnId);
                final int failCount = SectFightLogic.getUserSectFailCount(roleid, SectFightManager.fightId, SectFightManager.turnId);
                if (winCount >= 6 || failCount >= 3) {
                    out_sect(req, rps, ses);
                }
                else {
                    if (SectFightManager.sectPos.get(user.getSectid()) == 1) {
                        x = 402;
                        y = 714;
                    }
                    else if (SectFightManager.sectPos.get(user.getSectid()) == -1) {
                        x = 406;
                        y = 154;
                    }
                    tpos[0] = x;
                    tpos[1] = y;
                    User.setRolePosition(ses.getSid(), tpos);
                    SiteLogic.routeEnterSiteUser(ses.getSid(), ses.getRoleid(), User.getUserCurSiteId(ses.getSid()));
                }
            }
        }
        return 1;
    }
    
    public static int out_sect(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        gpPack.setPage_id(6067);
        gpPack.setPage_type(2);
        gpPack.setTitle("最新战况");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1437);
        gpPack.setRtn_p1(49);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final int winCount = SectFightLogic.getUserSectWinCount(ses.getRoleid(), SectFightManager.fightId, SectFightManager.turnId);
        final int failCount = SectFightLogic.getUserSectFailCount(ses.getRoleid(), SectFightManager.fightId, SectFightManager.turnId);
        if (winCount >= 6) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("您已经获胜6场，将被传送出教派大战场景，返回到神坛。");
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        else if (failCount >= 3) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("您已经战败3场，将被传送出教派大战场景，返回到神坛。");
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        else {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("教派大战已经结束，点击返回回到神坛。");
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        final ArrayList<FightResult> fightlist = (ArrayList<FightResult>)SectFightManager.getFightList();
        if (fightlist != null) {
            Religion_Bean religionBean1 = null;
            Religion_Bean religionBean2 = null;
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("目前形势");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            for (final FightResult bean : fightlist) {
                religionBean1 = ReligionLogic.getReligionInfo(bean.getSect1());
                religionBean2 = ReligionLogic.getReligionInfo(bean.getSect2());
                if (religionBean1 != null && religionBean2 != null) {
                    if (bean.getWiner() != 0) {
                        if (bean.getSect1() == bean.getWiner()) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(String.valueOf(religionBean1.getName()) + "(胜)");
                            gpibean.setAct_id(1540);
                            gpibean.setP1(religionBean1.getId());
                            gpibean.setP2(6067);
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("VS");
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(String.valueOf(religionBean2.getName()) + "(败)");
                            gpibean.setAct_id(1540);
                            gpibean.setP1(religionBean2.getId());
                            gpibean.setP2(6067);
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                        else {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(String.valueOf(religionBean1.getName()) + "(败)");
                            gpibean.setAct_id(1540);
                            gpibean.setP1(religionBean1.getId());
                            gpibean.setP2(6067);
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("VS");
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(String.valueOf(religionBean2.getName()) + "(胜)");
                            gpibean.setAct_id(1540);
                            gpibean.setP1(religionBean2.getId());
                            gpibean.setP2(6067);
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                    }
                    else {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(76);
                        gpibean.setContent(religionBean1.getName());
                        gpibean.setAct_id(1540);
                        gpibean.setP1(religionBean1.getId());
                        gpibean.setP2(6067);
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("(" + SectFightManager.getSectOnlineCount(religionBean1.getId()) + "人" + SectFightLogic.getWinTimes(religionBean1.getId()) + "胜)");
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("-");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(76);
                        gpibean.setContent(religionBean2.getName());
                        gpibean.setAct_id(1540);
                        gpibean.setP1(religionBean2.getId());
                        gpibean.setP2(6067);
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("(" + SectFightManager.getSectOnlineCount(religionBean2.getId()) + "人" + SectFightLogic.getWinTimes(religionBean2.getId()) + "胜)");
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                }
            }
        }
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_mysite_player(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        ArrayList<SectPkUser> list = null;
        final boolean flag = true;
        gpPack.setPage_id(6069);
        gpPack.setPage_type(2);
        gpPack.setTitle("己方玩家");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (User.isFight(ses.getSid())) {
            final SiteBean site = User.getUserCurSite(ses.getSid());
            MTK_Logic.process_user_Fight_con(req, rps, ses, site);
            return 1;
        }
        int act_id = 0;
        try {
            act_id = (int)ses.getAttribute("clearsect");
        }
        catch (Exception e) {
            act_id = 0;
        }
        if (act_id > 0) {
            out_sect(req, rps, ses);
            ses.removeAttribute("clearsect");
            return 1;
        }
        final SectPkUser mySectPk = SectFightManager.getSectPkUser(ses.getRoleid());
        list = (ArrayList<SectPkUser>)SectFightManager.getMySectPlayerList(mySectPk.getSectid());
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("刷新");
        gpibean.setAct_id(6069);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        if (list != null && list.size() > 0) {
            int N = 0;
            int pageid = req.getP5();
            final int pAGE_COUNT = 50;
            if (list.size() % pAGE_COUNT > 0) {
                N = list.size() / pAGE_COUNT;
                ++N;
            }
            else {
                N = list.size() / pAGE_COUNT;
            }
            if (pageid >= N) {
                pageid = 0;
            }
            final int start = pAGE_COUNT * pageid;
            final ArrayList<SectPkUser> newlist = new ArrayList<SectPkUser>();
            for (int i = 0; i < list.size(); ++i) {
                final SectPkUser suser = list.get(i);
                if (suser.getCm_qz_status() == 1 || suser.getCm_qz_status() == 2) {
                    newlist.add(suser);
                }
            }
            for (int i = 0; i < list.size(); ++i) {
                final SectPkUser suser = list.get(i);
                final Session sess = Session.getSession(suser.getId());
                if (suser.getCm_qz_status() != 1 && suser.getCm_qz_status() != 2 && User.isFight(sess.getSid())) {
                    newlist.add(suser);
                }
            }
            for (int i = start; i < start + pAGE_COUNT; ++i) {
                if (i >= list.size()) {
                    break;
                }
                final SectPkUser user = list.get(i);
                final Session sess = Session.getSession(user.getId());
                final SiteBean site2 = SiteLogic.getUserWhere(user.getId());
                if (!user.isFight() && site2.getId() == 46) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(String.valueOf(user.getName()) + "(" + User.getLvl(sess.getSid()) + "级)");
                    gpibean.setAct_id(780);
                    gpibean.setP1(user.getId());
                    gpibean.setP2(req.getAct_id());
                    gpibean.setIs_NewLine(1);
                    if (user.getCm_qz_status() == 1) {
                        gpibean.setContent(String.valueOf(user.getName()) + "(" + User.getLvl(sess.getSid()) + "级)" + "(攻城中)");
                    }
                    else if (user.getCm_qz_status() == 2) {
                        gpibean.setContent(String.valueOf(user.getName()) + "(" + User.getLvl(sess.getSid()) + "级)" + "(攻旗中)");
                    }
                    else if (!User.isFight(sess.getSid())) {
                        gpibean.setContent(String.valueOf(user.getName()) + "(" + User.getLvl(sess.getSid()) + "级)" + "(待战中)");
                    }
                    gpPack.list.add(gpibean);
                    final int winCount = SectFightLogic.getUserSectWinCount(user.getId(), SectFightManager.fightId, SectFightManager.turnId);
                    final int failCount = SectFightLogic.getUserSectFailCount(user.getId(), SectFightManager.fightId, SectFightManager.turnId);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(String.valueOf(winCount) + "胜" + failCount + "负");
                    gpibean.setAct_id(1540);
                    gpibean.setP1(user.getSectid());
                    gpibean.setP2(6067);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
        }
        else {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("暂时没有己方玩家");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        final SiteBean site3 = User.getUserCurSite(ses.getSid());
        if (User.isFight(ses.getSid())) {
            MTK_Logic.process_user_Fight_con(req, rps, ses, site3);
        }
        return 1;
    }
    
    public static int send_menu_arena_index(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int pageid = req.getP5();
        final boolean flag = true;
        gpPack.setPage_id(7200);
        gpPack.setPage_type(2);
        gpPack.setTitle("武神斗");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(82);
        gpibean.setContent("890001");
        gpibean.setP4(180);
        gpibean.setP5(50);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        if (ArenaSessionManager.isOpen()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("还有" + ArenaSessionManager.getFightEndLeavingTime() + "结束");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            final SiteBean site = User.getUserCurSite(ses.getSid());
            if (site.getId() != 42) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent("进入武神斗");
                gpibean.setAct_id(1437);
                gpibean.setP1(42);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent("进入武神斗台参战(共" + ArenaSessionManager.getOnlineCount() + "人)");
                gpibean.setAct_id(8003);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            final FightResult result = SanGuoLogic.getArenaOrder(ArenaSessionManager.getArenaid(), ses.getRoleid());
            if (result.getNum() != -1) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("您处于" + result.getOrder() + "名");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            final ArrayList<FightResult> list = SanGuoLogic.getAreanWin(ArenaSessionManager.getArenaid(), pageid, 50);
            if (list.size() >= 50) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("更多");
                gpibean.setAct_id(1525);
                gpibean.setP5(pageid + 1);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (pageid > 0) {
                if (list.size() < 50 && list.size() > 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(57);
                    gpibean.setContent("更多");
                    gpibean.setAct_id(1525);
                    gpibean.setP5(0);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                if (list.size() == 0) {
                    req.setP5(0);
                    return 2;
                }
            }
            int i = pageid * 50;
            for (final FightResult bean : list) {
                switch (++i) {
                    case 1: {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("冠.");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        break;
                    }
                    case 2: {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("亚.");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        break;
                    }
                    case 3: {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("季.");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        break;
                    }
                    default: {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent(String.valueOf(i) + ".");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        break;
                    }
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(bean.getName1());
                gpibean.setAct_id(780);
                gpibean.setP1(bean.getP1());
                gpibean.setP2(req.getAct_id());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("(");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(String.valueOf(bean.getWinnum()) + "分");
                gpibean.setAct_id(1543);
                gpibean.setP1(bean.getP1());
                gpibean.setP2(ArenaSessionManager.getArenaid());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(")");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("奖励说明");
            gpibean.setAct_id(1544);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("比赛规则");
            gpibean.setAct_id(1545);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        else {
            final ArrayList<FightResult> list2 = SanGuoLogic.getAreanWin(ArenaSessionManager.getArenaid() - 1, 0, 3);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("距离比赛开始还有" + ArenaSessionManager.getFightStartLeavingTime());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("武神斗月榜");
            gpibean.setAct_id(1546);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("刷新");
            gpibean.setAct_id(7200);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("奖励说明");
            gpibean.setAct_id(1544);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("比赛规则");
            gpibean.setAct_id(1545);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            if (list2.size() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("上届记录");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                int j = 0;
                for (final FightResult bean2 : list2) {
                    switch (++j) {
                        case 1: {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("冠军:");
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            break;
                        }
                        case 2: {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("亚军:");
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            break;
                        }
                        case 3: {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("季军:");
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            break;
                        }
                    }
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(bean2.getName1());
                    gpibean.setAct_id(780);
                    gpibean.setP1(bean2.getP1());
                    gpibean.setP2(req.getAct_id());
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("(");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(String.valueOf(bean2.getWinnum()) + "分");
                    gpibean.setAct_id(1543);
                    gpibean.setP1(bean2.getP1());
                    gpibean.setP2(ArenaSessionManager.getArenaid() - 1);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(")");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("更多排名");
            gpibean.setAct_id(1547);
            gpibean.setP1(ArenaSessionManager.getArenaid() - 1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_menu_sectpk_qualify_index(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final boolean flag = true;
        gpPack.setPage_id(7201);
        gpPack.setPage_type(1);
        gpPack.setTitle("派战资格赛");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(82);
        gpibean.setContent("890002");
        gpibean.setP4(180);
        gpibean.setP5(50);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        SectFightLogic.changeQualifyState();
        final MyReligion_Bean myReligion = ReligionLogic.getUserReligion(ses.getRoleid());
        if (Sect_qualification.isWaitTime()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("距比赛开始还有:" + SectFightLogic.getZGSStartTime());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("刷新");
            gpibean.setAct_id(7201);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("入围列表");
            gpibean.setAct_id(1526);
            gpibean.setP1(2);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("奖励说明");
            gpibean.setAct_id(1527);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("比赛规则");
            gpibean.setAct_id(1528);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            final int year = Calendar.getInstance().get(1);
            final int month = Calendar.getInstance().get(2) + 1;
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("派战月榜");
            gpibean.setAct_id(1580);
            gpibean.setP1(year);
            gpibean.setP2(month);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            final ArrayList<SectQualifyBean> list = SectFightLogic.getSectQualifyBeanCache(Sect_qualification.contestid - 1);
            final SectFight sectFight = SectFightLogic.getSectQualifyByID(Sect_qualification.contestid - 1);
            if (list.size() != 0 && sectFight != null) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(String.valueOf(SanGuoUtil.getWeekOfDate(sectFight.getFirstfighttime())) + "战绩");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            int i = 0;
            for (final SectQualifyBean bean : list) {
                switch (++i) {
                    case 1: {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("冠军:");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        break;
                    }
                    case 2: {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("亚军:");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        break;
                    }
                    case 3: {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("季军:");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        break;
                    }
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(bean.getSectname());
                gpibean.setAct_id(1196);
                gpibean.setP1(bean.getSectid());
                gpibean.setP2(2);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent("(" + bean.getWintimes() + "胜)");
                gpibean.setAct_id(1529);
                gpibean.setP1(Sect_qualification.contestid - 1);
                gpibean.setP2(bean.getSectid());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                if (i >= 3) {
                    break;
                }
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("更多战绩");
            gpibean.setAct_id(1530);
            gpibean.setP1(Sect_qualification.contestid - 1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        else if (Sect_qualification.isFighting()) {
            if (myReligion != null) {
                final SiteBean site = User.getUserCurSite(ses.getSid());
                if (site.getId() != 42) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent("进入资格赛");
                    gpibean.setAct_id(1437);
                    gpibean.setP1(41);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(57);
                    gpibean.setContent("进入擂台为" + myReligion.getName() + "作战");
                    gpibean.setAct_id(8002);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("离结束还有" + SectFightLogic.getZGSFightEndTime());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            final ArrayList<SectQualifyBean> list2 = SectFightLogic.getSectQualifyBean(Sect_qualification.contestid);
            int j = 0;
            for (final SectQualifyBean bean2 : list2) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(String.valueOf(++j) + ".");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(bean2.getSectname());
                gpibean.setAct_id(1196);
                gpibean.setP1(bean2.getSectid());
                gpibean.setP2(2);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("(");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(String.valueOf(bean2.getWintimes()) + "胜");
                gpibean.setAct_id(1529);
                gpibean.setP1(Sect_qualification.contestid);
                gpibean.setP2(bean2.getSectid());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(")");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_menu_sectpk_index(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final boolean flag = true;
        gpPack.setPage_id(7202);
        gpPack.setPage_type(1);
        gpPack.setTitle("教派大战");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(82);
        gpibean.setContent("890003");
        gpibean.setP4(180);
        gpibean.setP5(50);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        SectFightLogic.changeState();
        final MyReligion_Bean myReligion = ReligionLogic.getUserReligion(ses.getRoleid());
        if (SectFightManager.isWaitTime()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("距报名还有:" + SectFightLogic.getApplyLeavingTime());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("奖励说明");
            gpibean.setAct_id(1537);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("比赛规则");
            gpibean.setAct_id(1538);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            final ArrayList<Integer> lastWiner = SectFightLogic.getLastFightWiner();
            if (lastWiner != null && lastWiner.size() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("上届排名");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                int i = 0;
                Religion_Bean religionBean1 = null;
                for (final Integer aa : lastWiner) {
                    religionBean1 = ReligionLogic.getReligionInfo(aa);
                    if (religionBean1 != null) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("第" + ++i + "名.");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(76);
                        gpibean.setContent(religionBean1.getName());
                        gpibean.setAct_id(1539);
                        gpibean.setP1(religionBean1.getId());
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                    if (i == 3) {
                        break;
                    }
                }
            }
        }
        else if (SectFightManager.isApplyTime()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("入围列表");
            gpibean.setAct_id(1526);
            gpibean.setP1(1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("奖励说明");
            gpibean.setAct_id(1537);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("比赛规则");
            gpibean.setAct_id(1538);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            final ArrayList<Integer> lastWiner = SectFightLogic.getLastFightWiner();
            if (lastWiner != null && lastWiner.size() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("上届排名");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                int i = 0;
                Religion_Bean religionBean1 = null;
                for (final Integer aa : lastWiner) {
                    religionBean1 = ReligionLogic.getReligionInfo(aa);
                    if (religionBean1 != null) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("第" + ++i + "名.");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(76);
                        gpibean.setContent(religionBean1.getName());
                        gpibean.setAct_id(1539);
                        gpibean.setP1(religionBean1.getId());
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                    if (i == 3) {
                        break;
                    }
                }
            }
        }
        else if (SectFightManager.isReadyFirstFight()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("教派大战" + SectFightLogic.getFirstFightLeavingTime() + "后开战!");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("第一轮淘汰赛对阵形势");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("刷新");
            gpibean.setAct_id(7202);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            final ArrayList<FightResult> fightlist = SectFightLogic.getFightResult(SectFightManager.getFightId(), 1);
            Religion_Bean religionBean2 = null;
            Religion_Bean religionBean3 = null;
            for (final FightResult result : fightlist) {
                religionBean2 = ReligionLogic.getReligionInfo(result.getSect1());
                religionBean3 = ReligionLogic.getReligionInfo(result.getSect2());
                if (religionBean2 != null && religionBean3 != null) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(religionBean2.getName());
                    gpibean.setAct_id(1196);
                    gpibean.setP1(religionBean2.getId());
                    gpibean.setP2(3);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("VS");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(religionBean3.getName());
                    gpibean.setAct_id(1196);
                    gpibean.setP1(religionBean3.getId());
                    gpibean.setP2(3);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("还请各教派的友友在周六晚20点准时参战,不管输赢都会有丰厚的奖品");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("奖励说明");
            gpibean.setAct_id(1537);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("比赛规则");
            gpibean.setAct_id(1538);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        else if (SectFightManager.isReadySecondFight()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("教派大战" + SectFightLogic.getSecondFightLeavingTime() + "后开战!");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("第二轮淘汰赛对阵形势");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("刷新");
            gpibean.setAct_id(7202);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            final ArrayList<FightResult> fightlist = SectFightLogic.getFightResult(SectFightManager.getFightId(), 2);
            Religion_Bean religionBean2 = null;
            Religion_Bean religionBean3 = null;
            for (final FightResult result : fightlist) {
                religionBean2 = ReligionLogic.getReligionInfo(result.getSect1());
                religionBean3 = ReligionLogic.getReligionInfo(result.getSect2());
                if (religionBean2 != null && religionBean3 != null) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(religionBean2.getName());
                    gpibean.setAct_id(1196);
                    gpibean.setP1(religionBean2.getId());
                    gpibean.setP2(3);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("VS");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(religionBean3.getName());
                    gpibean.setAct_id(1196);
                    gpibean.setP1(religionBean3.getId());
                    gpibean.setP2(3);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("还请各教派的友友在" + SanGuoUtil.getWeekOfDate(SectFightManager.secondFightTime) + "晚21点准时参战, 不管输赢都会有丰厚的奖品");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("奖励说明");
            gpibean.setAct_id(1537);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("比赛规则");
            gpibean.setAct_id(1538);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        else if (SectFightManager.isReadyFinalFight()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("教派大战" + SectFightLogic.getFinalFightLeavingTime() + "后开战!");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("决赛对阵形势");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("刷新");
            gpibean.setAct_id(7202);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            Religion_Bean religionBean4 = null;
            Religion_Bean religionBean5 = null;
            int winer = 0;
            final ArrayList<FightResult> fightlist2 = SectFightLogic.getFightResult(SectFightManager.getFightId(), 3);
            final ArrayList<FightResult> secondfight = SectFightLogic.getFightResult(SectFightManager.getFightId(), 2);
            if (secondfight.size() == 2) {
                religionBean4 = ReligionLogic.getReligionInfo(secondfight.get(0).getWiner());
                religionBean5 = ReligionLogic.getReligionInfo(secondfight.get(1).getWiner());
                if (religionBean4 != null && religionBean5 != null) {
                    winer = secondfight.get(0).getWiner();
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("冠军之争");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(religionBean4.getName());
                    gpibean.setAct_id(1196);
                    gpibean.setP1(religionBean4.getId());
                    gpibean.setP2(3);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("VS");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(religionBean5.getName());
                    gpibean.setAct_id(1196);
                    gpibean.setP1(religionBean5.getId());
                    gpibean.setP2(3);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
            for (final FightResult result2 : fightlist2) {
                if (result2.getSect1() != winer && result2.getSect2() != winer) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("三名之争");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    religionBean4 = ReligionLogic.getReligionInfo(result2.getSect1());
                    religionBean5 = ReligionLogic.getReligionInfo(result2.getSect2());
                    if (religionBean4 == null || religionBean5 == null) {
                        continue;
                    }
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(religionBean4.getName());
                    gpibean.setAct_id(1196);
                    gpibean.setP1(religionBean4.getId());
                    gpibean.setP2(3);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("VS");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(religionBean5.getName());
                    gpibean.setAct_id(1196);
                    gpibean.setP1(religionBean5.getId());
                    gpibean.setP2(3);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("还请各教派的友友在" + SanGuoUtil.getWeekOfDate(SectFightManager.finalFightTime) + "晚21点准时参战,不管输赢都会有丰厚的奖品");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("奖励说明");
            gpibean.setAct_id(1537);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("比赛规则");
            gpibean.setAct_id(1538);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        else if (SectFightManager.isEnterTime()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("现在是玩家进场时间");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (SectFightManager.isFirstEnterTime()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(SectFightLogic.getFirstBeginFightingLeavingTime());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else if (SectFightManager.isSecondEnterTime()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(SectFightLogic.getSecondBeginFightLeavingTime());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else if (SectFightManager.isFinalEnterTime()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(SectFightLogic.getFinalBeginFightLeavingTime());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("后开始战斗");
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            final SiteBean site = User.getUserCurSite(ses.getSid());
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(76);
            gpibean.setContent("进入资格赛");
            gpibean.setAct_id(6060);
            gpibean.setP1(46);
            gpibean.setP2(site.getId());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("对阵形势");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            final ArrayList<FightResult> fightlist3 = (ArrayList<FightResult>)SectFightManager.getFightList();
            if (fightlist3 != null) {
                Religion_Bean religionBean1 = null;
                Religion_Bean religionBean6 = null;
                for (final FightResult bean : fightlist3) {
                    religionBean1 = ReligionLogic.getReligionInfo(bean.getSect1());
                    religionBean6 = ReligionLogic.getReligionInfo(bean.getSect2());
                    if (religionBean1 != null && religionBean6 != null) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(76);
                        gpibean.setContent(religionBean1.getName());
                        gpibean.setAct_id(1540);
                        gpibean.setP1(religionBean1.getId());
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("(" + SectFightManager.getSectOnlineCount(religionBean1.getId()) + "人)");
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("VS");
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(76);
                        gpibean.setContent(religionBean6.getName());
                        gpibean.setAct_id(1540);
                        gpibean.setP1(religionBean6.getId());
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("(" + SectFightManager.getSectOnlineCount(religionBean6.getId()) + "人)");
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                }
            }
        }
        else if (SectFightManager.isFirstFighting() || SectFightManager.isSecondFighting() || SectFightManager.isFinalFighting()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("教派大战正在火热进行,还有");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (SectFightManager.isFirstFighting()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(SectFightLogic.getFirstFightEndTime() + "比赛结束");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else if (SectFightManager.isSecondFighting()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(SectFightLogic.getSecondFightEndTime() + "比赛结束");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else if (SectFightManager.isFinalFighting()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(SectFightLogic.getFinalFightEndTime() + "比赛结束");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            final ArrayList<FightResult> fightlist = (ArrayList<FightResult>)SectFightManager.getFightList();
            if (fightlist != null) {
                Religion_Bean religionBean2 = null;
                Religion_Bean religionBean3 = null;
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("目前形势");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                for (final FightResult bean2 : fightlist) {
                    religionBean2 = ReligionLogic.getReligionInfo(bean2.getSect1());
                    religionBean3 = ReligionLogic.getReligionInfo(bean2.getSect2());
                    if (religionBean2 != null && religionBean3 != null) {
                        if (bean2.getWiner() != 0) {
                            if (bean2.getSect1() == bean2.getWiner()) {
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(76);
                                gpibean.setContent(String.valueOf(religionBean2.getName()) + "(胜)");
                                gpibean.setAct_id(1540);
                                gpibean.setP1(religionBean2.getId());
                                gpibean.setIs_NewLine(1);
                                gpPack.list.add(gpibean);
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(10);
                                gpibean.setContent("VS");
                                gpibean.setIs_NewLine(0);
                                gpPack.list.add(gpibean);
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(76);
                                gpibean.setContent(String.valueOf(religionBean3.getName()) + "(败)");
                                gpibean.setAct_id(1540);
                                gpibean.setP1(religionBean3.getId());
                                gpibean.setIs_NewLine(0);
                                gpPack.list.add(gpibean);
                            }
                            else {
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(76);
                                gpibean.setContent(String.valueOf(religionBean2.getName()) + "(败)");
                                gpibean.setAct_id(1540);
                                gpibean.setP1(religionBean2.getId());
                                gpibean.setIs_NewLine(1);
                                gpPack.list.add(gpibean);
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(10);
                                gpibean.setContent("VS");
                                gpibean.setIs_NewLine(0);
                                gpPack.list.add(gpibean);
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(76);
                                gpibean.setContent(String.valueOf(religionBean3.getName()) + "(胜)");
                                gpibean.setAct_id(1540);
                                gpibean.setP1(religionBean3.getId());
                                gpibean.setIs_NewLine(0);
                                gpPack.list.add(gpibean);
                            }
                        }
                        else {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(religionBean2.getName());
                            gpibean.setAct_id(1540);
                            gpibean.setP1(religionBean2.getId());
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("(" + SectFightManager.getSectOnlineCount(religionBean2.getId()) + "人" + SectFightLogic.getWinTimes(religionBean2.getId()) + "胜)");
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("-");
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(religionBean3.getName());
                            gpibean.setAct_id(1540);
                            gpibean.setP1(religionBean3.getId());
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("(" + SectFightManager.getSectOnlineCount(religionBean3.getId()) + "人" + SectFightLogic.getWinTimes(religionBean3.getId()) + "胜)");
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                    }
                }
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("奖励说明");
            gpibean.setAct_id(1537);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("比赛规则");
            gpibean.setAct_id(1538);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_duel_index(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int fightid = req.getP1();
        final int act = req.getP2();
        final int duelid = req.getP3();
        String act_1 = "";
        if (act == 1) {
            act_1 = "fight";
        }
        if (act == 2) {
            act_1 = "leave";
        }
        boolean flag = true;
        gpPack.setPage_id(2065);
        gpPack.setPage_type(2);
        gpPack.setTitle("修罗杀阵");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(1410);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        String message = "";
        final int state = 0;
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(82);
        gpibean.setContent("890006");
        gpibean.setP4(180);
        gpibean.setP5(50);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        if (DuelFightManager.isOpen() && site.getId() != 87) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(76);
            gpibean.setContent("进入修罗杀阵");
            gpibean.setAct_id(1437);
            gpibean.setP1(87);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        if (message.length() > 0) {
            flag = false;
            RequestProcess.sendMsgBox(rps, message);
            message = "";
        }
        if (DuelFightManager.isWaitTime()) {
            if (User.getLvl(ses.getSid()) >= 20) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("距修罗杀阵开放还有" + DuelFightManager.getFightStartLeavingTime());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(62);
                gpibean.setContent("上期修罗杀阵记录");
                gpibean.setAct_id(1531);
                gpibean.setP3(DuelFightManager.getDuelId() - 1);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(62);
                gpibean.setContent("修罗杀阵说明");
                gpibean.setAct_id(2069);
                gpibean.setP1(1531);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                final int pageid = req.getP5();
                final ArrayList<FightResult> logs = SanGuoLogic.getDuelFightLogs(duelid, pageid, 80);
                if (logs.size() >= 80) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(62);
                    gpibean.setContent("更多");
                    gpibean.setAct_id(2067);
                    gpibean.setP1(duelid);
                    gpibean.setP5(pageid + 1);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                if (pageid > 0) {
                    if (logs.size() < 80 && logs.size() > 0) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(62);
                        gpibean.setContent("更多");
                        gpibean.setAct_id(2067);
                        gpibean.setP1(duelid);
                        gpibean.setP5(0);
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                    if (logs.size() == 0) {
                        req.setP5(0);
                        req.setP1(duelid);
                        return 2;
                    }
                }
                if (logs.size() == 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("暂无修罗杀阵记录");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                else {
                    for (final FightResult bean : logs) {
                        if (bean.getP1() == bean.getWiner()) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(bean.getName1());
                            gpibean.setAct_id(780);
                            gpibean.setP1(bean.getP1());
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("战胜");
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(bean.getName2());
                            gpibean.setAct_id(780);
                            gpibean.setP1(bean.getP2());
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                        else {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(bean.getName2());
                            gpibean.setAct_id(780);
                            gpibean.setP1(bean.getP2());
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("战胜");
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(bean.getName1());
                            gpibean.setAct_id(780);
                            gpibean.setP1(bean.getP1());
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent(bean.getDescr());
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                }
            }
            else {
                flag = false;
                RequestProcess.sendMsgBox(rps, "20级以上玩家才可以进入修罗杀阵");
            }
        }
        else if (DuelFightManager.isOpen()) {
            if (User.getLvl(ses.getSid()) >= 20) {
                final int[] wininfo = SanGuoLogic.getPlayerDuelWinInfo(DuelFightManager.getDuelId(), ses.getRoleid());
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(56);
                gpibean.setContent("当前战况");
                gpibean.setAct_id(1531);
                gpibean.setP1(1531);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(62);
                gpibean.setContent("修罗杀阵说明");
                gpibean.setAct_id(2069);
                gpibean.setP1(1531);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                ArrayList<SectPkUser> fighting = (ArrayList<SectPkUser>)DuelFightManager.getFightingPlayer();
                final ArrayList<SectPkUser> base = new ArrayList<SectPkUser>();
                if (fighting != null) {
                    for (int i = 0; i < fighting.size(); ++i) {
                        final SectPkUser su = fighting.get(i);
                        if (i == 0) {
                            base.add(su);
                        }
                        else {
                            boolean ff = true;
                            for (int k = 0; k < base.size(); ++k) {
                                if (su.getId() == base.get(k).getId() || su.getId() == base.get(k).getFightuserId()) {
                                    ff = false;
                                }
                            }
                            if (ff) {
                                base.add(su);
                            }
                        }
                    }
                }
                if (base.size() > 0) {
                    fighting = new ArrayList<SectPkUser>(base);
                }
                if (fighting.size() == 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("暂无战况");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                else {
                    int N = 0;
                    if (fighting.size() % 100 > 0) {
                        N = fighting.size() / 100;
                        ++N;
                    }
                    else {
                        N = fighting.size() / 100;
                    }
                    int pageid2 = req.getP5();
                    if (pageid2 >= N) {
                        pageid2 = 0;
                    }
                    if (N > 1) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(50);
                        gpibean.setContent("更多");
                        gpibean.setAct_id(2068);
                        gpibean.setP5(pageid2 + 1);
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                    int j;
                    for (int pAGE_COUNT = 100, start = j = pAGE_COUNT * pageid2; j < start + pAGE_COUNT; ++j) {
                        if (j >= fighting.size()) {
                            break;
                        }
                        final SectPkUser user = fighting.get(j);
                        if (user != null) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(user.getName());
                            gpibean.setAct_id(780);
                            gpibean.setP1(user.getId());
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("VS");
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(user.getFightuserName());
                            gpibean.setAct_id(780);
                            gpibean.setP1(user.getFightuserId());
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                    }
                }
            }
            else {
                flag = false;
                RequestProcess.sendMsgBox(rps, "20级以上玩家才可以进入修罗杀阵");
            }
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
}
