package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.FightResult;
 import com.game.xiyou.bean.MAF_Player;
 import com.game.xiyou.bean.MAF_Religion_Bean;
 import com.game.xiyou.bean.MyReligion_Bean;
 import com.game.xiyou.bean.Religion_Bean;
 import com.game.xiyou.bean.SectFight;
 import com.game.xiyou.bean.SectFightDurability;
 import com.game.xiyou.bean.SectPkUser;
 import com.game.xiyou.bean.SectQualifyBean;
 import com.game.xiyou.db.ReligionDAO;
 import com.game.xiyou.db.SectFightDAO;
 import com.game.xiyou.fight.SectFightManager;
 import com.game.xiyou.fight.Sect_qualification;
 import com.game.xiyou.manager.Session;
 import com.mag8.cache.engine.FluctuantCache;
 import com.sjgo5.forum.Util;
 import com.sjgo5.wapportal.util.Tools;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.Date;
 import java.util.Enumeration;
 import java.util.GregorianCalendar;
 import java.util.Hashtable;
 import java.util.Iterator;
 import java.util.Random;
public class SectFightLogic
{
    private static Random rd;
    public static Calendar calendar;
    private static ArrayList<FightResult> fightlist;
    public static Hashtable lastFightTime;
    public static Hashtable fightedPlayer;
    private static Hashtable tempSession;
    public static Hashtable sectDurability;
    public static Hashtable<Integer, Integer> sectPos;
    public static int fightLastTime;
    public static int enterlasttime;
    public static int allowEnter;
    public static int attackQZTime;
    public static int applyLastTime;
    private static int state;
    public static final int WAIT = 0;
    public static final int APPLYING = 1;
    public static final int READY_FIRST = 2;
    public static final int READY_SECOND = 3;
    public static final int READY_FINAL = 5;
    public static final int FIRST_FIGHTING_ENTER = 25;
    public static final int SECOND_FIGHTING_ENTER = 35;
    public static final int FINAL_FIGHTING_ENTER = 55;
    public static final int FIRST_FIGHTING = 26;
    public static final int SECOND_FIGHTING = 36;
    public static final int FINAL_FIGHTING = 56;
    public static final int END = 7;
    public static int areaid;
    public static final int WIN_TIMES_OUT = 6;
    public static final int FAIL_TIMES_OUT = 3;
    private static Object lock1;
    private static Object lock;
    
    static {
        SectFightLogic.rd = new Random();
        SectFightLogic.calendar = null;
        SectFightLogic.fightlist = null;
        SectFightLogic.lastFightTime = new Hashtable();
        SectFightLogic.fightedPlayer = new Hashtable();
        SectFightLogic.tempSession = new Hashtable();
        SectFightLogic.sectDurability = new Hashtable();
        SectFightLogic.sectPos = new Hashtable<Integer, Integer>();
        SectFightLogic.fightLastTime = 60;
        SectFightLogic.enterlasttime = 10;
        SectFightLogic.allowEnter = 30;
        SectFightLogic.attackQZTime = 30;
        SectFightLogic.applyLastTime = 7200;
        SectFightLogic.areaid = 38;
        SectFightLogic.calendar = Calendar.getInstance();
        SectFightLogic.lock1 = new Object();
        SectFightLogic.lock = new Object();
    }
    
    public static void initSectFightDate() {
        final SectFight fight = SectFightDAO.getLastFight();
        if (fight != null) {
            SectFightManager.setApplyBeginTime(fight.getApplytime());
            SectFightManager.setFirstFightTime(fight.getFirstfighttime());
            SectFightManager.setSecondFightTime(fight.getSecondfighttime());
            SectFightManager.setFinalFightTime(fight.getFinalfighttime());
            SectFightManager.setFightId(fight.getId());
            SectFightManager.setState(fight.getState());
            SectFightManager.setTurnId(fight.getTurnid());
        }
    }
    
    public static void initSectQualifyDate() {
        final SectFight fight = SectFightDAO.getLastSectQualify();
        if (fight != null) {
            Sect_qualification.setFightState(fight.getState());
            Sect_qualification.fightTime = fight.getFirstfighttime();
            Sect_qualification.contestid = fight.getId();
            Sect_qualification.sect_fightid = fight.getTurnid();
        }
    }
    
    public static ArrayList<Religion_Bean> getApplyScet1(final int fightid) {
        return (ArrayList<Religion_Bean>)SectFightDAO.getApplyScet1(fightid);
    }
    
    public static void dealCMQZ() {
        final Enumeration e = SectFightManager.getOnlineSessions();
        while (e.hasMoreElements()) {
            final SectPkUser user = (SectPkUser) e.nextElement();
            if (user != null && user.getCm_qz_status() > 0 && System.currentTimeMillis() - user.getCmQzTimes() > 1000L) {
                final int fightSectid = SectFightManager.getFightSectid(user.getSectid());
                final SectFightDurability durability = SectFightManager.getSectDurability(fightSectid);
                final int des_durability = (int)((System.currentTimeMillis() - user.getCmQzTimes()) / 1000L);
                if (user.getCm_qz_status() == 1) {
                    if (durability.getCm() > 0) {
                        durability.desCm(des_durability);
                        if (durability.getCm() == 0) {
                            updateCMQZStatus(user.getId(), 0);
                            broadcastMessageToSect(user.getSectid(), "我军先锋" + user.getName() + "攻破敌军城门！敌方大乱！我军军心大振！");
                            broadcastMessageToSect(fightSectid, "敌军" + user.getName() + "攻破我军城门！大家速速反攻！");
                        }
                        if (durability.checkCmPercent()) {
                            broadcastMessageToSect(user.getSectid(), "敌军城门将破，我军士气大振！");
                            broadcastMessageToSect(fightSectid, "敌军攻势猛烈，我军城门将破！");
                        }
                    }
                    else {
                        updateCMQZStatus(user.getId(), 0);
                    }
                }
                else if (user.getCm_qz_status() == 2) {
                    if (durability.getQz() > 0) {
                        durability.desQz(des_durability);
                        if (durability.getQz() == 0) {
                            durability.setAttacker(user.getName());
                            updateCMQZStatus(user.getId(), 0);
                        }
                        if (durability.checkQzPercent()) {
                            broadcastMessageToSect(user.getSectid(), "敌方守护将破，我军士气大振！");
                            broadcastMessageToSect(fightSectid, "敌军集中强攻，我方守护将破！");
                        }
                    }
                    else {
                        updateCMQZStatus(user.getId(), 0);
                    }
                }
                user.initCmQzTimes();
            }
        }
    }
    
    public static String attackCmQZ(final Session ses, final int type) {
        String str = "";
        final SectPkUser mySectPk = SectFightManager.getSectPkUser(ses.getRoleid());
        if (type == 1 && getAttackCmPlayerCount(mySectPk.getSectid()) >= 5) {
            str = "目前已经有5人在同时攻城,你不能再攻城了.";
        }
        if (type == 1) {
            final int fightSectid = SectFightManager.getFightSectid(mySectPk.getSectid());
            final SectFightDurability durability = SectFightManager.getSectDurability(fightSectid);
            if (!durability.isCmAlreadyAttack()) {
                durability.setCmAlreadyAttack(true);
                str = "我军" + mySectPk.getName() + "开始攻击敌方城门！";
                broadcastMessageToSect(mySectPk.getSectid(), "我军" + mySectPk.getName() + "已经开始攻打对方城门，敌方大乱！我军军心大振！");
                broadcastMessageToSect(fightSectid, "敌军" + mySectPk.getName() + "已经开始攻击我方城门，大家速速反攻！到城门处杀敌！");
            }
            updateCMQZStatus(ses.getRoleid(), type);
            return str;
        }
        if (type == 2) {
            boolean a = false;
            String b = "";
            switch (SectFightManager.getState()) {
                case 26: {
                    if (System.currentTimeMillis() > SectFightManager.firstFightTime.getTime() + SectFightManager.attackQZTime * 60 * 1000) {
                        a = true;
                        break;
                    }
                    b = SanGuoUtil.getLeavingTime(Util.formatTime(SectFightManager.firstFightTime.getTime() + SectFightManager.attackQZTime * 60 * 1000, "yyyy-MM-dd HH:mm:ss"));
                    break;
                }
                case 36: {
                    if (System.currentTimeMillis() > SectFightManager.secondFightTime.getTime() + SectFightManager.attackQZTime * 60 * 1000) {
                        a = true;
                        break;
                    }
                    b = SanGuoUtil.getLeavingTime(Util.formatTime(SectFightManager.secondFightTime.getTime() + SectFightManager.attackQZTime * 60 * 1000, "yyyy-MM-dd HH:mm:ss"));
                    break;
                }
                case 56: {
                    if (System.currentTimeMillis() > SectFightManager.finalFightTime.getTime() + SectFightManager.attackQZTime * 60 * 1000) {
                        a = true;
                        break;
                    }
                    b = SanGuoUtil.getLeavingTime(Util.formatTime(SectFightManager.finalFightTime.getTime() + SectFightManager.attackQZTime * 60 * 1000, "yyyy-MM-dd HH:mm:ss"));
                    break;
                }
            }
            if (a) {
                final int fightSectid2 = SectFightManager.getFightSectid(mySectPk.getSectid());
                if (mySectPk.getPosition() == fightSectid2) {
                    final SectFightDurability durability2 = SectFightManager.getSectDurability(fightSectid2);
                    if (!durability2.isQzAlreadyAttack()) {
                        durability2.setQzAlreadyAttack(true);
                        broadcastMessageToSect(mySectPk.getSectid(), "我军骁将" + mySectPk.getName() + "率先进攻敌方守护！我军军心大振！");
                        broadcastMessageToSect(fightSectid2, "敌军" + mySectPk.getName() + "开始进攻我方守护！大家速速反攻！到守护处杀敌！");
                    }
                }
                else {
                    str = "您没在敌方军营，无法攻击敌军守护！";
                }
                updateCMQZStatus(ses.getRoleid(), type);
            }
            else {
                str = String.valueOf(b) + "后才能攻打敌军守护";
            }
        }
        return str;
    }
    
    public static int getAttackCmPlayerCount(final int sectid) {
        int count = 0;
        final Enumeration e = SectFightManager.getSectOlinePlayer(sectid);
        while (e.hasMoreElements()) {
            final SectPkUser user = (SectPkUser) e.nextElement();
            if (user.getCm_qz_status() == 1) {
                ++count;
            }
        }
        return count;
    }
    
    public static void updateCMQZStatus(final int roleid, final int c_status) {
        final SectPkUser mySectPk = SectFightManager.getSectPkUser(roleid);
        if (mySectPk != null && mySectPk.getCm_qz_status() != c_status) {
            mySectPk.setCm_qz_status(c_status);
        }
    }
    
    public static void move(final Session ses, final String nr) {
        if (SectFightManager.isFirstFighting() || SectFightManager.isSecondFighting() || SectFightManager.isFinalFighting()) {
            final StringBuffer sb = new StringBuffer();
            final String[] tmp = null;
            final int direc = Tools.getInt(tmp[0]);
            final int x = Tools.getInt(tmp[1]);
            final int y = Tools.getInt(tmp[2]);
            final int state = Tools.getInt(tmp[3]);
            if (x > 0 && y > 0) {
                try {
                    User.setRolePosition(ses.getSid(), new int[] { x, y });
                    SiteLogic.updateSiteUserXyState(ses.getRoleid(), x, y, state);
                }
                catch (Exception e) {
                    e.printStackTrace();
                }
            }
            final SectPkUser mySectPk = SectFightManager.getSectPkUser(ses.getRoleid());
            if (mySectPk == null) {
                return;
            }
            if (direc == 1) {
                mySectPk.setPosition(0);
                sb.append(1);
            }
            else if (direc == 2) {
                mySectPk.setPosition(mySectPk.getSectid());
                sb.append(2);
            }
            else if (direc == 3) {
                final int fightSectid = SectFightManager.getFightSectid(mySectPk.getSectid());
                final SectFightDurability dur = SectFightManager.getSectDurability(fightSectid);
                if (dur != null && dur.getCm() == 0) {
                    if (!dur.isAlreadyEnter()) {
                        broadcastMessageToSect(mySectPk.getSectid(), "我军勇将" + mySectPk.getName() + "杀入敌城，敌军大乱！");
                        broadcastMessageToSect(fightSectid, "敌军" + mySectPk.getName() + "率先杀入我军城内！");
                        dur.setAlreadyEnter(true);
                    }
                    mySectPk.setPosition(fightSectid);
                    sb.append(3);
                }
            }
        }
        else {
            ChatLogic.addArenaChat(ses.getRoleid(), "系统", "现在是进场时间，还不能离开自己军营！");
        }
    }
    
    public static void broadcastMessageToSect(final int sectid, final String content) {
        final Enumeration e = SectFightManager.getSectOlinePlayer(sectid);
        if (e != null) {
            ChatLogic.addReligionChat(sectid, 1000, "系统", content);
        }
    }
    
    public static void sendHeadMessageToSect(final int sectid, final String content) {
        final Enumeration e = SectFightManager.getSectOlinePlayer(sectid);
        if (e != null) {
            SectPkUser temp = null;
            final int count = 0;
            while (e.hasMoreElements()) {
                temp = (SectPkUser) e.nextElement();
                if (temp != null) {
                    final Session ses = Session.getSession(temp.getId());
                    UserHeadInfo.addSendInfo_Type1(temp.getId(), content);
                }
            }
        }
    }
    
    public static void sendSectFightResultClearPlayer(final int sectid) {
        final Enumeration e = SectFightManager.getSectOlinePlayer(sectid);
        if (e != null) {
            SectPkUser temp = null;
            final int count = 0;
            while (e.hasMoreElements()) {
                temp = (SectPkUser) e.nextElement();
                if (temp != null) {
                    final Session ses = Session.getSession(temp.getId());
                    ses.setAttribute("clearsect", (Object)6067);
                }
            }
        }
    }
    
    public static void changeQualifyState() {
        synchronized (SectFightLogic.lock1) {
            switch (Sect_qualification.getState()) {
                case 0: {
                    if (!Sect_qualification.broadcast && System.currentTimeMillis() > Sect_qualification.fightTime.getTime() - 600000L) {
                        ChatLogic.sendWordChat("20点开始进行本日教派大战预选赛,请玩家提前做好准备,届时找到'教派守护'即可参与比赛.");
                        Sect_qualification.broadcast = true;
                    }
                    if (System.currentTimeMillis() > Sect_qualification.fightTime.getTime()) {
                        updateSectQualifyState(Sect_qualification.contestid, 1);
                        break;
                    }
                    break;
                }
                case 1: {
                    if (Sect_qualification.getFightList() == null || Sect_qualification.getFightList().size() == 0) {
                        final ArrayList<Integer> list = (ArrayList<Integer>)SectFightDAO.getSectQualifyApplyList(Sect_qualification.sect_fightid);
                        for (final Integer sectid : list) {
                            if (!SectFightDAO.sectAllowFight(SectFightManager.getFightId(), (int)sectid)) {
                                Sect_qualification.addFightSect((int)sectid);
                            }
                        }
                    }
                    if (System.currentTimeMillis() > Sect_qualification.fightTime.getTime() + Sect_qualification.fightLastTime * 60 * 1000) {
                        updateSectQualifyState(Sect_qualification.contestid, 2);
                        break;
                    }
                    break;
                }
                case 2: {
                    initSectQualify();
                    break;
                }
            }
        }
       // monitorexit(SectFightLogic.lock1)
    }
    
    private static void initSectQualify() {
        String message = "今日资格赛";
        final ArrayList<SectQualifyBean> list = getSectQualifyBean(Sect_qualification.contestid);
        int i = 0;
        int winerSectId = 0;
        String winerSectName = "";
        for (final SectQualifyBean bean : list) {
            if (++i == 1) {
                winerSectId = bean.getSectid();
                winerSectName = bean.getSectname();
                message = String.valueOf(message) + "冠军" + bean.getSectname() + ",";
            }
            else if (i == 2) {
                message = String.valueOf(message) + "亚军" + bean.getSectname() + ",";
            }
            else if (i == 3) {
                message = String.valueOf(message) + "季军" + bean.getSectname() + ",恭喜" + winerSectName + "出线获得参加周末教派大战资格";
            }
            final int credit = SectFightDAO.getSectCreditCount(Sect_qualification.sect_fightid, bean.getSectid());
            int incSwV = 0;
            if (credit < Sect_qualification.MAX_SW) {
                if (Sect_qualification.MAX_SW - credit < bean.getWintimes()) {
                    incSwV = Sect_qualification.MAX_SW - credit;
                }
                else {
                    incSwV = bean.getWintimes();
                }
                if (!SectFightDAO.increateSectCredit(Sect_qualification.sect_fightid, bean.getSectid(), incSwV)) {
                    SectFightDAO.insertSectCredit(Sect_qualification.sect_fightid, bean.getSectid(), incSwV);
                }
                ReligionDAO.update_credit(bean.getSectid(), incSwV);
                ChatLogic.addReligionChat(bean.getSectid(), 1000, "系统", "恭喜我派在本次比赛中获得" + incSwV + "声望值");
            }
        }
        ChatLogic.sendWordChat(message);
        if (winerSectId > 0) {
            SectFightDAO.insertApplySect(SectFightManager.getFightId(), winerSectId, 0, SectFightDAO.getLastFightOrder(SectFightManager.getFightId()) + 1);
        }
        SectFightDAO.insertSectQualify(Sect_qualification.sect_fightid + 1, Sect_qualification.contestid);
        initSectQualifyDate();
        Sect_qualification.init();
    }
    
    public static void changeState() {
        synchronized (SectFightLogic.lock) {
            boolean nextState = false;
            switch (SectFightManager.getState()) {
                case 0: {
                    if (System.currentTimeMillis() > SectFightManager.applyBeginTime.getTime()) {
                        updateFightState(SectFightManager.getFightId(), 1);
                        break;
                    }
                    break;
                }
                case 1: {
                    if (System.currentTimeMillis() > SectFightManager.applyBeginTime.getTime() + SectFightManager.applyLastTime * 60 * 1000) {
                        final ArrayList<Integer> list = getApplyScet(SectFightManager.getFightId());
                        updateFightState(SectFightManager.getFightId(), 2, 1);
                        firstFightMatching(list, SectFightManager.getFightId());
                        ChatLogic.sendWordChat("教派大战首轮淘汰赛对战表产生,请到教派使者处查看.");
                        break;
                    }
                    break;
                }
                case 2: {
                    if (System.currentTimeMillis() > SectFightManager.firstFightTime.getTime()) {
                        ChatLogic.sendWordChat("教派大战第一轮淘汰赛开战,请点击系统信息进入，也可从教派使者处进入.");
                        updateFightState(SectFightManager.getFightId(), 25);
                        break;
                    }
                    break;
                }
                case 3: {
                    if (System.currentTimeMillis() > SectFightManager.secondFightTime.getTime()) {
                        ChatLogic.sendWordChat("教派大战第二轮淘汰赛开战,请点击系统信息进入，也可从教派使者处进入.");
                        updateFightState(SectFightManager.getFightId(), 35);
                        break;
                    }
                    break;
                }
                case 5: {
                    if (System.currentTimeMillis() > SectFightManager.finalFightTime.getTime()) {
                        ChatLogic.sendWordChat("教派大战决赛开战,请点击系统信息进入，也可从教派使者处进入.");
                        updateFightState(SectFightManager.getFightId(), 55);
                        break;
                    }
                    break;
                }
                case 25: {
                    if (SectFightManager.getFightList() == null) {
                        final ArrayList<FightResult> list2 = (ArrayList<FightResult>)SectFightDAO.getFightResult(SectFightManager.getFightId(), 1);
                        SectFightManager.setFightList((ArrayList)list2);
                    }
                    if (System.currentTimeMillis() > SectFightManager.firstFightTime.getTime() + SectFightManager.enterlasttime * 60 * 1000) {
                        updateFightState(SectFightManager.getFightId(), 26);
                        break;
                    }
                    break;
                }
                case 35: {
                    if (SectFightManager.getFightList() == null) {
                        final ArrayList<FightResult> list2 = (ArrayList<FightResult>)SectFightDAO.getFightResult(SectFightManager.getFightId(), 2);
                        SectFightManager.setFightList((ArrayList)list2);
                    }
                    if (System.currentTimeMillis() > SectFightManager.secondFightTime.getTime() + SectFightManager.enterlasttime * 60 * 1000) {
                        updateFightState(SectFightManager.getFightId(), 36);
                        break;
                    }
                    break;
                }
                case 55: {
                    if (SectFightManager.getFightList() == null) {
                        final ArrayList<FightResult> list2 = (ArrayList<FightResult>)SectFightDAO.getFightResult(SectFightManager.getFightId(), 3);
                        SectFightManager.setFightList((ArrayList)list2);
                    }
                    if (System.currentTimeMillis() > SectFightManager.finalFightTime.getTime() + SectFightManager.enterlasttime * 60 * 1000) {
                        updateFightState(SectFightManager.getFightId(), 56);
                        break;
                    }
                    break;
                }
                case 26: {
                    if (SectFightManager.getFightList() == null) {
                        final ArrayList<FightResult> list2 = (ArrayList<FightResult>)SectFightDAO.getFightResult(SectFightManager.getFightId(), 1);
                        SectFightManager.setFightList((ArrayList)list2);
                    }
                    if (System.currentTimeMillis() > SectFightManager.firstFightTime.getTime() + SectFightManager.fightLastTime * 60 * 1000) {
                        dealTimeOutWiner();
                        nextState = true;
                    }
                    else {
                        checkSectWiner();
                    }
                    if (nextState) {
                        prizeTaoTai();
                        final ArrayList<Integer> list = (ArrayList<Integer>)SectFightDAO.getFightSect(SectFightManager.getFightId(), 1);
                        updateFightState(SectFightManager.getFightId(), 3, 2);
                        secondFightmatching(list, SectFightManager.getFightId());
                        SectFightManager.init();
                        ChatLogic.sendWordChat("教派大战第一轮淘汰赛结束,点击擂台查看第二轮对战表.");
                        break;
                    }
                    break;
                }
                case 36: {
                    if (SectFightManager.getFightList() == null) {
                        final ArrayList<FightResult> list2 = (ArrayList<FightResult>)SectFightDAO.getFightResult(SectFightManager.getFightId(), 2);
                        SectFightManager.setFightList((ArrayList)list2);
                    }
                    if (System.currentTimeMillis() > SectFightManager.secondFightTime.getTime() + SectFightManager.fightLastTime * 60 * 1000) {
                        dealTimeOutWiner();
                        nextState = true;
                    }
                    else {
                        checkSectWiner();
                    }
                    if (nextState) {
                        updateFightState(SectFightManager.getFightId(), 5, 3);
                        prizeTaoTai();
                        final ArrayList<FightResult> list2 = (ArrayList<FightResult>)SectFightDAO.getFightResult(SectFightManager.getFightId(), 2);
                        if (list2.size() == 2) {
                            final FightResult result1 = list2.get(0);
                            final FightResult result2 = list2.get(1);
                            SectFightDAO.insertFightMatching(SectFightManager.getFightId(), SectFightManager.getTurnId(), result1.getWiner(), result2.getWiner(), 0);
                            SectFightDAO.insertFightMatching(SectFightManager.getFightId(), SectFightManager.getTurnId(), (result1.getSect1() != result1.getWiner()) ? result1.getSect1() : result1.getSect2(), (result2.getSect1() != result2.getWiner()) ? result2.getSect1() : result2.getSect2(), 0);
                        }
                        else {
                            updateFightState(SectFightManager.getFightId(), 7);
                            SectFightManager.init();
                        }
                        SectFightManager.init();
                        ChatLogic.sendWordChat("教派大战第二轮淘汰赛结束,点击擂台查看决赛对战表.");
                        break;
                    }
                    break;
                }
                case 56: {
                    if (SectFightManager.getFightList() == null) {
                        final ArrayList<FightResult> list2 = (ArrayList<FightResult>)SectFightDAO.getFightResult(SectFightManager.getFightId(), 3);
                        SectFightManager.setFightList((ArrayList)list2);
                    }
                    if (System.currentTimeMillis() > SectFightManager.finalFightTime.getTime() + SectFightManager.fightLastTime * 60 * 1000) {
                        dealTimeOutWiner();
                        nextState = true;
                    }
                    else {
                        checkSectWiner();
                    }
                    if (nextState) {
                        prizeFinal();
                        updateFightState(SectFightManager.getFightId(), 7);
                        SectFightManager.init();
                        break;
                    }
                    break;
                }
                case 7: {
                    init();
                    break;
                }
            }
        }
        // monitorexit(SectFightLogic.lock)
    }
    
    public static ArrayList<Integer> getLastFightWiner() {
        return getFinalWiner(SectFightDAO.getLastFightId());
    }
    
    public static ArrayList<Integer> getFinalWiner(final int fight) {
        final ArrayList<Integer> list = new ArrayList<Integer>();
        final ArrayList<FightResult> secondfight = (ArrayList<FightResult>)SectFightDAO.getFightResult(fight, 2);
        final ArrayList<FightResult> finalfight = (ArrayList<FightResult>)SectFightDAO.getFightResult(fight, 3);
        if (secondfight.size() == 2) {
            for (final FightResult bean : finalfight) {
                if (bean.getSect1() == secondfight.get(0).getWiner() || bean.getSect2() == secondfight.get(0).getWiner()) {
                    list.add(bean.getWiner());
                    list.add((bean.getSect1() != bean.getWiner()) ? bean.getSect1() : bean.getSect2());
                }
            }
            for (final FightResult bean : finalfight) {
                if (bean.getSect1() != secondfight.get(0).getWiner() && bean.getSect2() != secondfight.get(0).getWiner()) {
                    list.add(bean.getWiner());
                    list.add((bean.getSect1() != bean.getWiner()) ? bean.getSect1() : bean.getSect2());
                }
            }
        }
        return list;
    }
    
    public static void init() {
        final int newfightid = SectFightDAO.insertFight();
        final ArrayList<Integer> lastWiner = getFinalWiner(SectFightManager.getFightId());
        int i = 0;
        for (final Integer sectid : lastWiner) {
            if (++i > 3) {
                break;
            }
            SectFightDAO.insertApplySect(newfightid, (int)sectid, 0, i);
        }
        initSectFightDate();
        SectFightManager.init();
    }
    
    public static void prizeTaoTai() {
        final ArrayList<FightResult> list = (ArrayList<FightResult>)SectFightDAO.getFightResult(SectFightManager.getFightId(), SectFightManager.getTurnId());
        for (final FightResult result : list) {
            ReligionLogic.Match_Prize(SectFightManager.getFightId(), SectFightManager.getTurnId(), result.getSect1(), result.getWiner() == result.getSect1());
            ReligionLogic.Match_Prize(SectFightManager.getFightId(), SectFightManager.getTurnId(), result.getSect2(), result.getWiner() == result.getSect2());
        }
    }
    
    public static void prizeFinal() {
        final ArrayList<Integer> lastWiner = getFinalWiner(SectFightManager.getFightId());
        int i = 0;
        for (final Integer rid : lastWiner) {
            ReligionLogic.Match_Final_Prize(SectFightManager.getFightId(), SectFightManager.getTurnId(), rid, ++i);
        }
    }
    
    public static boolean isSectFightEnd() {
        final ArrayList<FightResult> fightlist = (ArrayList<FightResult>)SectFightManager.getFightList();
        if (fightlist != null) {
            for (final FightResult bean : fightlist) {
                if (bean.getWiner() == 0) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
    
    public static void dealTimeOutWiner() {
        final ArrayList<FightResult> fightlist = (ArrayList<FightResult>)SectFightManager.getFightList();
        if (fightlist != null) {
            for (final FightResult bean : fightlist) {
                if (bean.getWiner() == 0) {
                    makeWiner(bean);
                }
            }
        }
    }
    
    public static void checkSectWiner() {
        final ArrayList<FightResult> fightlist = (ArrayList<FightResult>)SectFightManager.getFightList();
        if (fightlist != null) {
            for (final FightResult bean : fightlist) {
                if (bean.getWiner() == 0) {
                    if (SectFightManager.getSectQzDurability(bean.getSect1()) == 0 || SectFightManager.getSectOnlineCount(bean.getSect1()) == 0) {
                        makeWiner(bean);
                    }
                    else {
                        if (SectFightManager.getSectQzDurability(bean.getSect2()) != 0 && SectFightManager.getSectOnlineCount(bean.getSect2()) != 0) {
                            continue;
                        }
                        makeWiner(bean);
                    }
                }
            }
        }
    }
    
    public static void makeWiner(final FightResult bean) {
        if (bean.getWiner() == 0) {
            final int sect1wintimes = SectFightDAO.getWinTimes(SectFightManager.getFightId(), SectFightManager.getTurnId(), bean.getSect1());
            final int sect2wintimes = SectFightDAO.getWinTimes(SectFightManager.getFightId(), SectFightManager.getTurnId(), bean.getSect2());
            final int sect1count = SectFightManager.getSectOnlineCount(bean.getSect1());
            final int sect2count = SectFightManager.getSectOnlineCount(bean.getSect2());
            int winSect = 0;
            if (SectFightManager.getSectQzDurability(bean.getSect1()) == 0 || sect1count == 0) {
                winSect = bean.getSect2();
            }
            else if (SectFightManager.getSectQzDurability(bean.getSect2()) == 0 || sect2count == 0) {
                winSect = bean.getSect1();
            }
            if (sect1count == 0 && sect2count == 0) {
                winSect = 0;
            }
            if (winSect == 0) {
                if (sect1wintimes + sect1count > sect2wintimes + sect2count) {
                    winSect = bean.getSect1();
                }
                else if (sect2wintimes + sect2count > sect1wintimes + sect1count) {
                    winSect = bean.getSect2();
                }
                else if (sect1wintimes > sect2wintimes) {
                    winSect = bean.getSect1();
                }
                else {
                    winSect = bean.getSect2();
                }
            }
            if (winSect > 0) {
                bean.setWiner(winSect);
                SectFightDAO.updateSectWiner(SectFightManager.getFightId(), SectFightManager.getTurnId(), bean.getSect1(), bean.getSect2(), winSect);
                final Religion_Bean religionBean1 = ReligionLogic.getReligionInfo(bean.getSect1());
                final Religion_Bean religionBean2 = ReligionLogic.getReligionInfo(bean.getSect2());
                String str = String.valueOf(religionBean1.getName()) + "VS" + religionBean2.getName() + "比赛结束,";
                if (winSect == bean.getSect1()) {
                    str = String.valueOf(str) + religionBean1.getName() + "获胜";
                }
                else {
                    str = String.valueOf(str) + religionBean2.getName() + "获胜";
                }
                ChatLogic.sendWordChat(str);
                sendSectFightResultClearPlayer(bean.getSect1());
                sendSectFightResultClearPlayer(bean.getSect2());
            }
        }
    }
    
    public static void firstFightMatching(final ArrayList<Integer> list, final int fightid) {
        final ArrayList<Religion_Bean> religion_list = ReligionLogic.getReligionList(2, 1);
        if (list.size() < 8) {
            boolean f = false;
            for (final Religion_Bean bean : religion_list) {
                f = false;
                for (final Integer id : list) {
                    if (id == bean.getId()) {
                        f = true;
                    }
                }
                if (!f) {
                    SectFightDAO.insertApplySect(SectFightManager.getFightId(), bean.getId(), 0, SectFightDAO.getLastFightOrder(SectFightManager.getFightId()) + 1);
                    list.add(bean.getId());
                }
                if (list.size() == 8) {
                    break;
                }
            }
        }
        if (list.size() == 8) {
            SectFightDAO.insertFightMatching(fightid, SectFightManager.getTurnId(), (int)list.get(0), (int)list.get(7), 0);
            SectFightDAO.insertFightMatching(fightid, SectFightManager.getTurnId(), (int)list.get(1), (int)list.get(6), 0);
            SectFightDAO.insertFightMatching(fightid, SectFightManager.getTurnId(), (int)list.get(2), (int)list.get(5), 0);
            SectFightDAO.insertFightMatching(fightid, SectFightManager.getTurnId(), (int)list.get(3), (int)list.get(4), 0);
        }
    }
    
    public static void secondFightmatching(final ArrayList<Integer> winSect, final int fightid) {
        final ArrayList<Integer> allSect = getApplyScet(fightid);
        for (final int winSectId1 : winSect) {
            if (winSectId1 == allSect.get(0) || winSectId1 == allSect.get(7)) {
                for (final int winSectId2 : winSect) {
                    if (winSectId2 == allSect.get(3) || winSectId2 == allSect.get(4)) {
                        SectFightDAO.insertFightMatching(fightid, SectFightManager.getTurnId(), winSectId1, winSectId2, 0);
                        break;
                    }
                }
            }
            else {
                if (winSectId1 != allSect.get(1) && winSectId1 != allSect.get(6)) {
                    continue;
                }
                for (final int winSectId2 : winSect) {
                    if (winSectId2 == allSect.get(2) || winSectId2 == allSect.get(5)) {
                        SectFightDAO.insertFightMatching(fightid, SectFightManager.getTurnId(), winSectId1, winSectId2, 0);
                        break;
                    }
                }
            }
        }
    }
    
    public static ArrayList<FightResult> getFightLogsByRoleid(final int fightid, final int turnid, final int player) {
        return (ArrayList<FightResult>)SectFightDAO.getFightLogsByRoleid(fightid, turnid, player);
    }
    
    public static boolean showZGSStartTime() {
        return Sect_qualification.fightTime.getTime() - System.currentTimeMillis() < 7200000L;
    }
    
    public static String getZGSStartTime() {
        return SanGuoUtil.getLeavingTime(Util.formatTime(Sect_qualification.fightTime.getTime(), "yyyy-MM-dd HH:mm:ss"));
    }
    
    public static String getZGSFightEndTime() {
        return SanGuoUtil.getLeavingTime(Util.formatTime(Sect_qualification.fightTime.getTime() + Sect_qualification.fightLastTime * 60 * 1000, "yyyy-MM-dd HH:mm:ss"));
    }
    
    public static String getApplyLeavingTime() {
        return SanGuoUtil.getLeavingTime(Util.formatTime(SectFightManager.applyBeginTime.getTime(), "yyyy-MM-dd HH:mm:ss"));
    }
    
    public static String getApplyEndLeavingTime() {
        return SanGuoUtil.getLeavingTime(Util.formatTime(SectFightManager.applyBeginTime.getTime() + SectFightManager.applyLastTime * 60 * 1000, "yyyy-MM-dd HH:mm:ss"));
    }
    
    public static boolean showFirstFightLeavingTime() {
        final Calendar b = new GregorianCalendar();
        b.setTimeInMillis(SectFightManager.firstFightTime.getTime());
        return Calendar.getInstance().get(5) == b.get(5);
    }
    
    public static String getFirstFightLeavingTime() {
        return SanGuoUtil.getLeavingTime(Util.formatTime(SectFightManager.firstFightTime.getTime(), "yyyy-MM-dd HH:mm:ss"));
    }
    
    public static String getFirstBeginFightingLeavingTime() {
        return SanGuoUtil.getLeavingTime(Util.formatTime(SectFightManager.firstFightTime.getTime() + SectFightManager.enterlasttime * 60 * 1000, "yyyy-MM-dd HH:mm:ss"));
    }
    
    public static boolean showSecondFightLeavingTime() {
        final Calendar b = new GregorianCalendar();
        b.setTimeInMillis(SectFightManager.secondFightTime.getTime());
        return Calendar.getInstance().get(5) == b.get(5);
    }
    
    public static String getSecondFightLeavingTime() {
        return SanGuoUtil.getLeavingTime(Util.formatTime(SectFightManager.secondFightTime.getTime(), "yyyy-MM-dd HH:mm:ss"));
    }
    
    public static String getSecondBeginFightLeavingTime() {
        return SanGuoUtil.getLeavingTime(Util.formatTime(SectFightManager.secondFightTime.getTime() + SectFightManager.enterlasttime * 60 * 1000, "yyyy-MM-dd HH:mm:ss"));
    }
    
    public static boolean showFinalFightLeavingTime() {
        final Calendar b = new GregorianCalendar();
        b.setTimeInMillis(SectFightManager.finalFightTime.getTime());
        return Calendar.getInstance().get(5) == b.get(5);
    }
    
    public static String getFinalFightLeavingTime() {
        return SanGuoUtil.getLeavingTime(Util.formatTime(SectFightManager.finalFightTime.getTime(), "yyyy-MM-dd HH:mm:ss"));
    }
    
    public static String getFinalBeginFightLeavingTime() {
        return SanGuoUtil.getLeavingTime(Util.formatTime(SectFightManager.finalFightTime.getTime() + SectFightManager.enterlasttime * 60 * 1000, "yyyy-MM-dd HH:mm:ss"));
    }
    
    public static String getFirstFightEndTime() {
        return SanGuoUtil.getLeavingTime(Util.formatTime(SectFightManager.firstFightTime.getTime() + SectFightManager.fightLastTime * 60 * 1000, "yyyy-MM-dd HH:mm:ss"));
    }
    
    public static String getSecondFightEndTime() {
        return SanGuoUtil.getLeavingTime(Util.formatTime(SectFightManager.secondFightTime.getTime() + SectFightManager.fightLastTime * 60 * 1000, "yyyy-MM-dd HH:mm:ss"));
    }
    
    public static String getFinalFightEndTime() {
        return SanGuoUtil.getLeavingTime(Util.formatTime(SectFightManager.finalFightTime.getTime() + SectFightManager.fightLastTime * 60 * 1000, "yyyy-MM-dd HH:mm:ss"));
    }
    
    public static ArrayList<FightResult> getFightLogs(final int fightid, final int turnid, final int sect) {
        return (ArrayList<FightResult>)SectFightDAO.getFightLogs(fightid, turnid, sect);
    }
    
    public static ArrayList<FightResult> getQualifyFightLogsByRoleid(final int contestid, final int sect, final int begin, final int length) {
        return (ArrayList<FightResult>)SectFightDAO.getQualifyFightLogsByRoleid(contestid, sect, begin, length);
    }
    
    public static String applySectQualify(final String sid) {
        String message = "";
        final Session ses = Session.getSessionBySid(sid);
        if (ses != null) {
            final MyReligion_Bean rbean = ReligionLogic.getUserReligion(ses.getRoleid());
            if (rbean != null) {
                if (rbean.getStatus() > 1 && rbean.getStatus() < 5) {
                    if (!SectFightDAO.sectAllowFight(SectFightManager.getFightId(), rbean.getId())) {
                        if (SectFightDAO.insertSectQualifyApply(Sect_qualification.sect_fightid, rbean.getId(), ses.getRoleid())) {
                            Sect_qualification.addFightSect(rbean.getId());
                            message = "您的教派报名资格赛" + rbean.getName() + "成功.";
                        }
                        else {
                            message = "您的教派已经报名资格赛!";
                        }
                    }
                    else {
                        message = "你的教派已经入围大战,不需要再进行资格赛.";
                    }
                }
                else {
                    message = "对不起,只能是教派教主、左右护法和当地舵主可以报名";
                }
            }
            else {
                message = "你还没加入教派";
            }
        }
        else {
            message = "出错";
        }
        return message;
    }
    
    public static ArrayList<FightResult> getPlayerSectWintimesOfWeek(final int fightid, final int sect) {
        ArrayList<FightResult> bean = null;
        final String key = "getPlayerSectWintimesOfWeek|" + fightid + "|" + sect;
        if ((bean = (ArrayList<FightResult>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            bean = (ArrayList<FightResult>)SectFightDAO.getPlayerSectWintimesOfWeek(fightid, sect);
            FluctuantCache.getInstance().putCacheObject(key, (Object)bean);
        }
        return bean;
    }
    
    public static ArrayList<SectQualifyBean> getSectQualifyBeanCache(final int contestid) {
        ArrayList<SectQualifyBean> bean = null;
        final String key = "getSectQualifyBeanCache|" + contestid;
        if ((bean = (ArrayList<SectQualifyBean>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            bean = (ArrayList<SectQualifyBean>)SectFightDAO.getSectQualifyBean(contestid);
            FluctuantCache.getInstance().putCacheObject(key, (Object)bean);
        }
        return bean;
    }
    
    public static SectFight getSectQualifyByID(final int id) {
        SectFight bean = null;
        final String key = "getSectQualifyByID|" + id;
        if ((bean = (SectFight)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            bean = SectFightDAO.getSectQualifyByID(id);
            FluctuantCache.getInstance().putCacheObject(key, (Object)bean);
        }
        return bean;
    }
    
    public static int getFightApply(final int fightid) {
        Integer count = null;
        final String key = "getFightApply|" + fightid;
        if ((count = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            count = SectFightDAO.getFightApply(fightid);
            FluctuantCache.getInstance().putCacheObject(key, (Object)count);
        }
        return count;
    }
    
    public static boolean updateSectQualifyState(final int contestid, final int state) {
        Sect_qualification.setFightState(state);
        return SectFightDAO.updateSectQualifyState(contestid, state);
    }
    
    public static boolean updateFightState(final int fightid, final int state) {
        SectFightManager.setFightState(state);
        return SectFightDAO.updateFightState(fightid, state);
    }
    
    public static boolean insertFightPlayer(final int fightid, final int turnid, final int sectid, final int player) {
        return SectFightDAO.insertFightPlayer(fightid, turnid, sectid, player);
    }
    
    public static int getWinTimes(final int winer_sect) {
        return SectFightDAO.getWinTimes(SectFightManager.getFightId(), SectFightManager.getTurnId(), winer_sect);
    }
    
    public static boolean updateFightState(final int fightid, final int state, final int turnid) {
        SectFightManager.setFightState(state);
        SectFightManager.setTurnId(turnid);
        return SectFightDAO.updateFightState(fightid, state, turnid);
    }
    
    public static boolean insertSectQualifyPlayerFightLogs(final int contestid, final int player1, final String name1, final int player2, final String name2, final int winer, final int winer_sect) {
        return SectFightDAO.insertSectQualifyPlayerFightLogs(contestid, player1, name1, player2, name2, winer, winer_sect);
    }
    
    public static boolean insertPlayerFightLogs(final int fightid, final int turnid, final int player1, final String name1, final int player2, final String name2, final int winer, final int winer_sect) {
        return SectFightDAO.insertPlayerFightLogs(fightid, turnid, player1, name1, player2, name2, winer, winer_sect);
    }
    
    public static ArrayList<Integer> getApplyScet(final int fightid) {
        return (ArrayList<Integer>)SectFightDAO.getApplyScet(fightid);
    }
    
    public static ArrayList<FightResult> getFightResult(final int fightid, final int turnid) {
        return (ArrayList<FightResult>)SectFightDAO.getFightResult(fightid, turnid);
    }
    
    public static int getUserSectQualifyFailCount(final int roleid, final int contestid) {
        return SectFightDAO.getUserSectQualifyFailCount(roleid, contestid);
    }
    
    public static int getUserSectQualifyWinCount(final int roleid, final int fightid) {
        return SectFightDAO.getUserSectQualifyWinCount(roleid, fightid);
    }
    
    public static void increateSectQualifyWinTimes(final int contestid, final int sectid) {
        if (!SectFightDAO.increateSectQualifyWinTimes(contestid, sectid)) {
            final Religion_Bean rbean = ReligionLogic.getReligionInfo(sectid);
            if (rbean != null) {
                SectFightDAO.insertSectQualifyLogs(contestid, sectid, rbean.getName(), 0, Sect_qualification.sect_fightid);
            }
        }
    }
    
    public static int getUserSectFailCount(final int roleid, final int fightid, final int turnid) {
        return SectFightDAO.getUserSectFailCount(roleid, fightid, turnid);
    }
    
    public static int getUserSectWinCount(final int roleid, final int fightid, final int turnid) {
        return SectFightDAO.getUserSectWinCount(roleid, fightid, turnid);
    }
    
    public static ArrayList<SectQualifyBean> getSectQualifyBean(final int contestid) {
        return (ArrayList<SectQualifyBean>)SectFightDAO.getSectQualifyBean(contestid);
    }
    
    public static void terminateSectRankList(final int year, final int month) {
        final String key = "SectRankListByMonth|" + year + "|" + month;
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static ArrayList<MAF_Religion_Bean> getSectRankListByMonth(final int year, final int month) {
        ArrayList<MAF_Religion_Bean> list = null;
        final String key = "SectRankListByMonth|" + year + "|" + month;
        list = (ArrayList<MAF_Religion_Bean>)FluctuantCache.getInstance().getCacheObject(key);
        if (list == null || list.size() == 0) {
            list = (ArrayList<MAF_Religion_Bean>)SectFightDAO.getSectRankListByMonth(year, month);
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static void terminateSectPlayerRankList(final int sectid, final int year, final int month) {
        final String key = "SectPlayerRankListByMonth|" + sectid + "|" + year + "|" + month;
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static ArrayList<MAF_Player> getSectPlayerRankListByMonth(final int sectid, final int year, final int month) {
        ArrayList<MAF_Player> list = null;
        final String key = "SectPlayerRankListByMonth|" + sectid + "|" + year + "|" + month;
        list = (ArrayList<MAF_Player>)FluctuantCache.getInstance().getCacheObject(key);
        if (list == null || list.size() == 0) {
            list = (ArrayList<MAF_Player>)SectFightDAO.getSectPlayerRankListByMonth(sectid, year, month);
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
}
