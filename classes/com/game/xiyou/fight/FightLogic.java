package com.game.xiyou.fight;

import com.game.xiyou.manager.*;
import com.game.xiyou.mtk.logic.*;
import com.game.xiyou.db.*;
import com.game.xiyou.hd.*;
import com.game.xiyou.logic.*;
import com.mag8.cache.engine.*;
import com.game.xiyou.*;
import java.util.*;
import com.game.xiyou.bean.*;

public class FightLogic
{
    private static Random rd;
    public static Hashtable<Integer, Integer> user_fight_time;
    public static Hashtable<Integer, Boolean> isTimeToCheck;
    public static Hashtable<Integer, Boolean> presentExp;
    
    static {
        FightLogic.rd = new Random();
        FightLogic.user_fight_time = new Hashtable<Integer, Integer>();
        FightLogic.isTimeToCheck = new Hashtable<Integer, Boolean>();
        FightLogic.presentExp = new Hashtable<Integer, Boolean>();
    }
    
    public static CortegePk initCortegeVsCortegeFight(final String player1Sid, final String player2Sid, final int siteid) {
        final Session player1 = Session.getSession(player1Sid);
        final Session player2 = Session.getSession(player2Sid);
        CortegePk bout = null;
        if (player1 != null && player2 != null) {
            int wrCount = 0;
            TeamSession team = null;
            if ((team == null || team.getCaptainId() == player1.getRoleid()) && !User.isFight(player1Sid) && !User.isFight(player2Sid)) {
                player1.removeAttribute("fightlogs");
                player2.removeAttribute("fightlogs");
                final FightAtt userAtt1 = loadPlayerFightAtt(player1Sid, 6);
                final FightAtt userAtt2 = loadPlayerFightAtt(player2Sid, 6);
                if (userAtt1 != null && userAtt2 != null && userAtt1.isAlive() && userAtt2.isAlive()) {
                    if (team != null) {
                        bout = new CortegePk(siteid, 7);
                        team.setFightkey(bout.getKey());
                        team.setFightState(team.getCaptainId(), true);
                        bout.setTeamKey(team.getKey(), FightAtt.WE);
                    }
                    else {
                        bout = new CortegePk(siteid, 6);
                    }
                    if (userAtt1.getBaseRoletype() == 2) {
                        ++wrCount;
                    }
                    bout.addPlayer(userAtt1, FightAtt.WE);
                    bout.setLeadPlayer1(userAtt1.getRoleid());
                    ArrayList<CortegeBean> list = (ArrayList<CortegeBean>)CortegeLogic.getPlayerAllCortege(userAtt1.getRoleid());
                    for (final CortegeBean bean : list) {
                        final FightAtt cortege = loadCortegeFightAtt(userAtt1.getRoleid(), bean, userAtt1.getName());
                        if (cortege != null && (cortege.getBaseRoletype() != 2 || wrCount < 2)) {
                            TalentBean talent = new TalentBean();
                            if (bean.getUpgrade_npc_id() != 0 && cortege != null) {
                                talent = CortegeLogic.getTalent(bean.getUpgrade_npc_id(), bean.getId());
                                if (talent != null) {
                                    cortege.setCan_change(1);
                                    loadChangeCortegeFightAtt(userAtt1.getRoleid(), bean, talent, userAtt1.getName(), cortege);
                                }
                            }
                            if (cortege == null) {
                                continue;
                            }
                            bout.addCortege(cortege, FightAtt.WE);
                        }
                    }
                    if (bout.getFightMode() == 7 && team != null) {
                        TeamLogic.sendFightMessage(player1Sid);
                    }
                    team = TeamSession.getMyTeam(player2.getRoleid());
                    if (team != null && team.getCaptainId() == player2.getRoleid()) {
                        team.setFightkey(bout.getKey());
                        team.setFightState(team.getCaptainId(), true);
                        bout.setTeamKey(team.getKey(), FightAtt.ENEMY);
                    }
                    bout.addPlayer(userAtt2, FightAtt.ENEMY);
                    bout.setLeadPlayer2(userAtt2.getRoleid());
                    list = (ArrayList<CortegeBean>)CortegeLogic.getPlayerAllCortege(userAtt2.getRoleid());
                    for (final CortegeBean bean : list) {
                        final FightAtt cortege = loadCortegeFightAtt(userAtt2.getRoleid(), bean, userAtt2.getName());
                        TalentBean talent = new TalentBean();
                        if (bean.getUpgrade_npc_id() != 0 && cortege != null) {
                            talent = CortegeLogic.getTalent(bean.getUpgrade_npc_id(), bean.getId());
                            if (talent != null) {
                                cortege.setCan_change(1);
                                loadChangeCortegeFightAtt(userAtt2.getRoleid(), bean, talent, userAtt2.getName(), cortege);
                            }
                        }
                        if (cortege != null) {
                            bout.addCortege(cortege, FightAtt.ENEMY);
                        }
                    }
                    if (bout.getFightMode() == 7 && team != null) {
                        TeamLogic.sendFightMessage(player2Sid);
                    }
                    bout.addUserShowInfo("您已进入与" + userAtt2.getName() + "武神斗", FightAtt.WE, 0);
                    bout.addUserShowInfo("您已进入与" + userAtt1.getName() + "武神斗", FightAtt.ENEMY, 0);
                }
            }
        }
        return bout;
    }
    
    public static void cortegesVsCortegesFight(final CortegePk fight) {
        if (fight != null) {
            fight.nextBout();
            cortegeVsCortege(fight);
            if (fight.isFigthboutOver()) {
                dealPlayerCPCEnd(fight);
                FightSessionManager.terminate(fight.getKey());
            }
        }
    }
    
    public static PlayerPk initPlayerChiBiPK(final String player1Sid, final String player2Sid) {
        return initPlayerVsPlayertFight(player1Sid, player2Sid, 0, 0, 20);
    }
    
    public static PlayerPk initPlayerSectPK(final String player1Sid, final String player2Sid) {
        return initPlayerVsPlayertFight(player1Sid, player2Sid, 0, 0, 17);
    }
    
    public static PlayerPk initPlayerJgdyZdPk(final String player1Sid, final String player2Sid) {
        return initPlayerVsPlayertFight(player1Sid, player2Sid, 0, 0, 21);
    }
    
    public static PlayerPk initPlayerJgdyZbPk(final String player1Sid, final String player2Sid) {
        return initPlayerVsPlayertFight(player1Sid, player2Sid, 0, 0, 22);
    }
    
    public static PlayerPk initPlayerJgdyTyPk(final String player1Sid, final String player2Sid) {
        return initPlayerVsPlayertFight(player1Sid, player2Sid, 0, 0, 23);
    }
    
    public static PlayerPk initPlayerDuelPK(final String player1Sid, final String player2Sid) {
        return initPlayerVsPlayertFight(player1Sid, player2Sid, 0, 0, 19);
    }
    
    public static PlayerPk initPlayerAct11PK(final String player1Sid, final String player2Sid) {
        return initPlayerVsPlayertFight(player1Sid, player2Sid, 0, 0, 23);
    }
    
    public static PlayerPk initPlayerSectQualifyPK(final String player1Sid, final String player2Sid) {
        return initPlayerVsPlayertFight(player1Sid, player2Sid, 0, 0, 18);
    }
    
    public static PlayerPk initPlayerPlunderPK(final String player1Sid, final String player2Sid) {
        return initPlayerVsPlayertFight(player1Sid, player2Sid, 0, 0, 16);
    }
    
    public static PlayerPk initPlayerArenaPK(final String player1Sid, final String player2Sid) {
        return initPlayerVsPlayertFight(player1Sid, player2Sid, 0, 0, 12);
    }
    
    public static PlayerPk initPlayerPK(final String player1Sid, final String player2Sid, final int siteid) {
        return initPlayerVsPlayertFight(player1Sid, player2Sid, siteid, 0, 0);
    }
    
    public static PlayerPk initPlayerQc(final String player1Sid, final String player2Sid, final int siteid, final int bet) {
        return initPlayerVsPlayertFight(player1Sid, player2Sid, siteid, bet, 11);
    }
    
    private static PlayerPk initPlayerVsPlayertFight(final String player1Sid, final String player2Sid, final int siteid, final int bet, final int pk_type) {
        final Session player1 = Session.getSession(player1Sid);
        final Session player2 = Session.getSession(player2Sid);
        PlayerPk bout = null;
        try {
            if (player1 != null && player2 != null) {
                int wrCount = 0;
                if (!User.isFight(player1Sid) && !User.isFight(player2Sid)) {
                    player1.removeAttribute("fightlogs");
                    player2.removeAttribute("fightlogs");
                    final FightAtt userAtt1 = loadPlayerFightAtt(player1Sid, pk_type);
                    final FightAtt userAtt2 = loadPlayerFightAtt(player2Sid, pk_type);
                    if (userAtt1 != null && userAtt2 != null && userAtt1.isAlive() && userAtt2.isAlive()) {
                        bout = new PlayerPk(siteid, 2);
                        if (pk_type > 0) {
                            bout.setBet(bet);
                            bout.setPk_type(pk_type);
                        }
                        if (userAtt1.getBaseRoletype() == 2) {
                            ++wrCount;
                        }
                        bout.addPlayer(userAtt1, FightAtt.WE);
                        bout.setLeadPlayer1(userAtt1.getRoleid());
                        final ArrayList<CortegeBean> list = (ArrayList<CortegeBean>)CortegeLogic.getPlayerFightCortege(userAtt1.getRoleid());
                        for (final CortegeBean bean : list) {
                            final FightAtt cortege = loadCortegeFightAtt(userAtt1.getRoleid(), bean, userAtt1.getName());
                            if (cortege != null) {
                                if (cortege.getBaseRoletype() != 2 || wrCount < 2) {
                                    TalentBean talent = new TalentBean();
                                    if (bean.getUpgrade_npc_id() != 0 && cortege != null) {
                                        talent = CortegeLogic.getTalent(bean.getUpgrade_npc_id(), bean.getId());
                                        if (talent != null) {
                                            cortege.setCan_change(1);
                                            loadChangeCortegeFightAtt(userAtt1.getRoleid(), bean, talent, userAtt1.getName(), cortege);
                                        }
                                    }
                                    if (cortege == null) {
                                        continue;
                                    }
                                    bout.addCortege(cortege, FightAtt.WE);
                                    if (cortege.getBaseRoletype() != 2) {
                                        continue;
                                    }
                                    ++wrCount;
                                }
                                else {
                                    CortegeLogic.setCortegeRest(cortege.getRoleid(), userAtt1.getRoleid());
                                    ChatLogic.addSystemMessage(userAtt1.getRoleid(), "您已经有2名仙族出战，所以仙族仙宠" + cortege.getName() + "不能出战");
                                }
                            }
                        }
                        wrCount = 0;
                        if (userAtt2.getBaseRoletype() == 2) {
                            ++wrCount;
                        }
                        bout.addPlayer(userAtt2, FightAtt.ENEMY);
                        bout.setLeadPlayer2(userAtt2.getRoleid());
                        final ArrayList<CortegeBean> list2 = (ArrayList<CortegeBean>)CortegeLogic.getPlayerFightCortege(userAtt2.getRoleid());
                        for (final CortegeBean bean2 : list2) {
                            final FightAtt cortege2 = loadCortegeFightAtt(userAtt2.getRoleid(), bean2, userAtt2.getName());
                            if (cortege2 != null) {
                                if (cortege2.getBaseRoletype() != 2 || wrCount < 2) {
                                    TalentBean talent2 = new TalentBean();
                                    if (bean2.getUpgrade_npc_id() != 0 && cortege2 != null) {
                                        talent2 = CortegeLogic.getTalent(bean2.getUpgrade_npc_id(), bean2.getId());
                                        if (talent2 != null) {
                                            cortege2.setCan_change(1);
                                            loadChangeCortegeFightAtt(userAtt2.getRoleid(), bean2, talent2, userAtt2.getName(), cortege2);
                                        }
                                    }
                                    if (cortege2 == null) {
                                        continue;
                                    }
                                    bout.addCortege(cortege2, FightAtt.ENEMY);
                                    if (cortege2.getBaseRoletype() != 2) {
                                        continue;
                                    }
                                    ++wrCount;
                                }
                                else {
                                    CortegeLogic.setCortegeRest(cortege2.getRoleid(), userAtt2.getRoleid());
                                    ChatLogic.addSystemMessage(userAtt2.getRoleid(), "您已经有2名仙族出战，所以仙族仙宠" + cortege2.getName() + "不能出战");
                                }
                            }
                        }
                        switch (pk_type) {
                            case 16: {
                                bout.addUserShowInfo("您已进入与" + userAtt2.getName() + "的抢宝战斗", FightAtt.WE, 0);
                                bout.addUserShowInfo("您已进入与" + userAtt1.getName() + "的抢宝战斗", FightAtt.ENEMY, 0);
                                break;
                            }
                            case 12: {
                                bout.addUserShowInfo("您已进入与" + userAtt2.getName() + "的擂台决斗", FightAtt.WE, 0);
                                bout.addUserShowInfo("您已进入与" + userAtt1.getName() + "的擂台决斗", FightAtt.ENEMY, 0);
                                break;
                            }
                            case 11: {
                                bout.addUserShowInfo("您已进入与" + userAtt2.getName() + "切磋", FightAtt.WE, 0);
                                bout.addUserShowInfo("您已进入与" + userAtt1.getName() + "切磋", FightAtt.ENEMY, 0);
                                break;
                            }
                            default: {
                                bout.addUserShowInfo("您已进入与" + userAtt2.getName() + "战斗", FightAtt.WE, 0);
                                bout.addUserShowInfo("您已进入与" + userAtt1.getName() + "战斗", FightAtt.ENEMY, 0);
                                break;
                            }
                        }
                        bout.addSortQueue();
                        player1.setAttribute("MTK_Fight_Name", (Object)userAtt2.getName());
                        player2.setAttribute("MTK_Fight_Name", (Object)userAtt1.getName());
                    }
                }
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return bout;
    }
    
    public static void playerVsPlayerFight(final PlayerPk fight) {
        if (fight != null) {
            fight.nextBout();
            playerVsPlayer(fight);
            dealFailCorteges_PVsP(fight, fight.isWsfbj);
            Hashtable players = fight.getPlayers();
            int fightid = 0;
            int isinsert = 0;
            Session ses = Session.getSession(fight.getLeadPlayer1());
            Session ses22 = Session.getSession(fight.getLeadPlayer2());
            FightBoutLogs logs = null;
            if (ses != null) {
                logs = (FightBoutLogs)ses.getAttribute("fightlogs");
            }
            boolean isActivity = false;
            isActivity = fight.willVideotape();
            try {
                isinsert = fight.getIsinsert();
            }
            catch (Exception ex) {}
            if (isActivity) {
                isinsert = 1;
            }
            try {
                fightid = fight.getFightid();
            }
            catch (Exception ex2) {}
            if (fight.isFigthboutOver()) {
                if (SanGuoUtil.set_lx_button) {
                    if (fightid != 0 && isinsert == 1 && logs != null) {
                        int state1 = FightVideoTapeLogic.SELECT_FightVideo_IS_Opne(fight.getLeadPlayer1());
                        int state2 = FightVideoTapeLogic.SELECT_FightVideo_IS_Opne(fight.getLeadPlayer2());
                        if (fight.willVideotape()) {
                            state1 = 1;
                            state2 = 1;
                        }
                        if (state1 == 1 || state2 == 1) {
                            FightDAO.insertIntoFight(logs, fightid, logs.getContent());
                            FightDAO.insertBoutFightInfo((FightBase)fight, logs, fightid);
                            fight.setIsinsert(0);
                        }
                    }
                    if (fightid != 0) {
                        final int state1 = FightVideoTapeLogic.SELECT_FightVideo_IS_Opne(fight.getLeadPlayer1());
                        final int state2 = FightVideoTapeLogic.SELECT_FightVideo_IS_Opne(fight.getLeadPlayer2());
                        if (state1 == 1) {
                            MovieLogic.insertUserMovie(fight.getLeadPlayer1(), fightid, 3, fight.getLeadPlayer1());
                            ses = Session.getSession(fight.getLeadPlayer1());
                        }
                        if (state2 == 1) {
                            MovieLogic.insertUserMovie(fight.getLeadPlayer2(), fightid, 3, fight.getLeadPlayer2());
                            ses = Session.getSession(fight.getLeadPlayer2());
                        }
                        if (fight.getFightMode() != 0 && fight.getFightMode() != 1 && fight.getFightMode() != 10) {
                            final int fightvideo_is_open1 = FightVideoTapeLogic.SELECT_FightVideo_IS_Opne(fight.getLeadPlayer1());
                            final int fightvideo_is_open2 = FightVideoTapeLogic.SELECT_FightVideo_IS_Opne(fight.getLeadPlayer2());
                            if (fightvideo_is_open1 == 1) {
                                final Session ses2 = Session.getSession(fight.getLeadPlayer1());
                                ses2.setAttribute("FightVideoOpen" + fight.getLeadPlayer1(), (Object)new Integer(1));
                            }
                            if (fightvideo_is_open2 == 1) {
                                final Session ses3 = Session.getSession(fight.getLeadPlayer2());
                                ses3.setAttribute("FightVideoOpen" + fight.getLeadPlayer2(), (Object)new Integer(1));
                            }
                        }
                    }
                }
                dealAliveCorteges_PVsP(fight);
                if (fight.isQc() || fight.isAct11() || fight.isArenaPk() || fight.isChiBi() || fight.isPlunder() || fight.isSectPk() || fight.isSectQualifyPk() || fight.isDuel() || fight.isJgdyZb() || fight.isJgdyTy() || fight.isJgdyZd() || fight.isZLFight()) {
                    dealPlayerPKEnd_1(fight);
                }
                else {
                    dealPlayerPkEnd(fight, fight.isWsfbj);
                }
                players = fight.getPlayers();
                final Enumeration e = players.elements();
                while (e.hasMoreElements()) {
                    final FightAtt playerAtt = (FightAtt) e.nextElement();
                    if (playerAtt.getRoleid() != fight.getPkWiner()) {
                        final Session ses4 = Session.getSessionBySid(playerAtt.getSid());
                        if (ses4 == null) {
                            continue;
                        }
                        ses4.setAttribute("mtkFightIsWin", (Object)new Integer(0));
                        if (fight.getPlayerSide(ses4.getRoleid()) == 1) {
                            ses4.setAttribute("mtkFightNeedCh", (Object)new Integer(1));
                        }
                        else {
                            ses4.setAttribute("mtkFightNeedCh", (Object)new Integer(0));
                        }
                    }
                    else {
                        final Session ses4 = Session.getSessionBySid(playerAtt.getSid());
                        if (ses4 == null) {
                            continue;
                        }
                        ses4.setAttribute("mtkFightIsWin", (Object)new Integer(1));
                        if (fight.getPlayerSide(ses4.getRoleid()) == 1) {
                            ses4.setAttribute("mtkFightNeedCh", (Object)new Integer(1));
                        }
                        else {
                            ses4.setAttribute("mtkFightNeedCh", (Object)new Integer(0));
                        }
                    }
                }
                FightSessionManager.terminate(fight.getKey());
                
            }
           
            
        }
    }
    
    public static PlayerNpcBoutFight initPlayerVsTeamNpcBoutFight(final String sid, final int siteid, final int teamid, final int id) {
        final Session ses = Session.getSession(sid);
        PlayerNpcBoutFight bout = null;
        try {
            if (ses != null) {
                if (ses.getAttribute("LAST_FIGHT_TIME") != null) {
                    final long time = (long)ses.getAttribute("LAST_FIGHT_TIME");
                    if (System.currentTimeMillis() - time < 5000L) {
                        return bout;
                    }
                }
                int wrCount = 0;
                final TeamSession team = null;
                final ArrayList<NPCBean> teamnpc = (ArrayList<NPCBean>)NPCLogic.getTeamNpc(teamid, team != null, ses);
                if (teamnpc != null && teamnpc.size() > 0 && !User.isFight(sid)) {
                    ses.removeAttribute("fightlogs");
                    FightSessionManager.clearPkInvite(ses.getRoleid());
                    if (team == null || team.getCaptainId() == ses.getRoleid()) {
                        final FightAtt userAtt = loadPlayerFightAtt(sid, 1);
                        if (userAtt != null) {
                            if (teamid >= 1922 && teamid <= 1934 && FunctionSettingLogic.getHDStateFromMaster(145) && MTK_Logic.exHD_PresentByRoleid(ses.getRoleid(), 145)) {
                                userAtt.incKwldj_arming(1.0f);
                            }
                            if (userAtt.isAlive()) {
                                if (team != null) {
                                    bout = new PlayerNpcBoutFight(siteid, 1);
                                    team.setFightkey(bout.getKey());
                                    team.setFightState(team.getCaptainId(), true);
                                    bout.setTeamKey(team.getKey(), FightAtt.WE);
                                }
                                else {
                                    bout = new PlayerNpcBoutFight(siteid, 0);
                                }
                                bout.setTeamid(id);
                                bout.addPlayer(userAtt, FightAtt.WE);
                                bout.setLeadPlayer1(userAtt.getRoleid());
                                if (userAtt.getBaseRoletype() == 2) {
                                    ++wrCount;
                                }
                                if (teamid == 387 || teamid == 491 || teamid == 393) {
                                    bout.isFirstMissionNpcFight = true;
                                    bout.setChoose_mode(1);
                                    final NPCBean npc505 = NPCLogic.loadSiteNpcAtt(505);
                                    final FightAtt cortege2 = loadCortegeFightAttByNpc(npc505, userAtt.getRoleid(), userAtt.getName());
                                    if (cortege2 != null) {
                                        cortege2.setMasterId(ses.getRoleid());
                                        cortege2.setMasterName(userAtt.getName());
                                        cortege2.setMqd(100);
                                        cortege2.setPlayerCortege(false);
                                        bout.addCortege(cortege2, FightAtt.WE);
                                    }
                                }
                                else {
                                    int fightcount = 0;
                                    final ArrayList<CortegeBean> list = (ArrayList<CortegeBean>)CortegeLogic.getPlayerFightCortege(userAtt.getRoleid());
                                    for (final CortegeBean bean : list) {
                                        final FightAtt cortege3 = loadCortegeFightAtt(userAtt.getRoleid(), bean, userAtt.getName());
                                        if (cortege3 != null) {
                                            if (cortege3.getBaseRoletype() != 2 || wrCount < 2) {
                                                TalentBean talent = new TalentBean();
                                                if (bean.getUpgrade_npc_id() != 0 && cortege3 != null) {
                                                    talent = CortegeLogic.getTalent(bean.getUpgrade_npc_id(), bean.getId());
                                                    if (talent != null) {
                                                        cortege3.setCan_change(1);
                                                        loadChangeCortegeFightAtt(userAtt.getRoleid(), bean, talent, userAtt.getName(), cortege3);
                                                    }
                                                }
                                                if (cortege3 == null) {
                                                    continue;
                                                }
                                                bout.addCortege(cortege3, FightAtt.WE);
                                                ++fightcount;
                                                if (cortege3.getBaseRoletype() != 2) {
                                                    continue;
                                                }
                                                ++wrCount;
                                            }
                                            else {
                                                CortegeLogic.setCortegeRest(cortege3.getRoleid(), userAtt.getRoleid());
                                                ChatLogic.addSystemMessage(userAtt.getRoleid(), "您已经有2名仙族出战，所以仙族仙宠" + cortege3.getName() + "不能出战");
                                            }
                                        }
                                    }
                                    if (list.size() < 3 && userAtt.getLvl() < 40) {
                                        final PlayerMercenary pm = Mercenary_Logic.getPlayerMercenaryFightingNpcInfo(userAtt.getRoleid());
                                        if (pm != null) {
                                            final NPCMercenary m = Mercenary_Logic.getNpcMercenaryByNpcId(pm.getNpcid());
                                            if (m != null) {
                                                final FightAtt m_fight_att = loadMercenaryFightAtt(userAtt.getRoleid(), userAtt.getName(), userAtt.getLvl(), m);
                                                if (m_fight_att != null) {
                                                    m_fight_att.setYongbing(true);
                                                    m_fight_att.setPlayerCortege(false);
                                                    bout.addCortege(m_fight_att, FightAtt.WE);
                                                    ++fightcount;
                                                }
                                            }
                                        }
                                    }
                                    int i = 0;
                                    while (i < SanGuoUtil.lingpai_id.length && fightcount < 3) {
                                        final MyGoodsBean mygoods = Goods_Logic.getMyGoods(ses.getRoleid(), SanGuoUtil.lingpai_id[i]);
                                        if (mygoods != null) {
                                            final int[] npcids = SanGuoUtil.lingpai_npcid[i];
                                            int npcid = 0;
                                            if (npcids.length > 1) {
                                                npcid = npcids[new Random().nextInt(npcids.length)];
                                            }
                                            else {
                                                npcid = npcids[0];
                                            }
                                            final NPCBean lingpainpc = NPCLogic.getNpcInfo(npcid);
                                            final FightAtt cortege4 = loadLingPaiNpcFightAtt(userAtt.getRoleid(), userAtt.getName(), userAtt.getLvl(), lingpainpc);
                                            if (cortege4 != null) {
                                                cortege4.setLingpai(true);
                                                bout.addCortege(cortege4, FightAtt.WE);
                                                ++fightcount;
                                                cortege4.setPlayerCortege(false);
                                                Goods_Logic.userAddGoods(ses.getRoleid(), SanGuoUtil.lingpai_id[i], -1, 2);
                                                break;
                                            }
                                            break;
                                        }
                                        else {
                                            ++i;
                                        }
                                    }
                                }
                                boolean appear = false;
                                boolean appear2 = false;
                                int[] aa = null;
                                aa = GoodsDAO.getMyShouyaohuCount(ses.getRoleid());
                                final int count = CortegeLogic.getAllSort4Cortege();
                                int sort4 = 0;
                                int sort4app = 0;
                                if (aa != null) {
                                    if (aa[0] > 0 || aa[1] > 0) {
                                        if (count < 1000) {
                                            sort4 = 150;
                                            sort4app = 30;
                                        }
                                        else if (count >= 1000 && count < 2000) {
                                            sort4 = 300;
                                            sort4app = 30;
                                        }
                                        else if (count >= 2000 && count < 3000) {
                                            sort4 = 500;
                                            sort4app = 30;
                                        }
                                        else {
                                            sort4 = 500;
                                            sort4app = 50;
                                        }
                                    }
                                    else if (count < 1000) {
                                        sort4 = 150;
                                        sort4app = 30;
                                    }
                                    else if (count >= 1000 && count < 2000) {
                                        sort4 = 300;
                                        sort4app = 30;
                                    }
                                    else if (count >= 2000 && count < 3000) {
                                        sort4 = 500;
                                        sort4app = 30;
                                    }
                                    else {
                                        sort4 = 500;
                                        sort4app = 50;
                                    }
                                    if (aa[1] > 0) {
                                        if (FightLogic.rd.nextInt(5000) < 1) {
                                            appear = true;
                                        }
                                    }
                                    else if (FightLogic.rd.nextInt(200) < 1) {
                                        appear = true;
                                    }
                                    if (!appear) {
                                        if (aa[0] > 0 || aa[1] > 0) {
                                            if (FightLogic.rd.nextInt(sort4) < 1) {
                                                appear2 = true;
                                            }
                                        }
                                        else if (FightLogic.rd.nextInt(sort4app) < 1) {
                                            appear2 = true;
                                        }
                                    }
                                }
                                else {
                                    if (FightLogic.rd.nextInt(200) < 1) {
                                        appear = true;
                                    }
                                    if (count < 1000) {
                                        sort4app = 30;
                                    }
                                    else if (count >= 1000 && count < 2000) {
                                        sort4app = 30;
                                    }
                                    else if (count >= 2000 && count < 3000) {
                                        sort4app = 30;
                                    }
                                    else {
                                        sort4app = 50;
                                    }
                                    if (!appear && FightLogic.rd.nextInt(sort4app) < 1) {
                                        appear2 = true;
                                    }
                                }
                                if (User.getUserRole(ses.getSid()).getSinew() == 0 && count >= 3000) {
                                    appear = false;
                                    appear2 = false;
                                }
                                if (SanGuoUtil.IMPROVE_SX_JL_SWITCH && User.getUserRole(ses.getSid()).getSinew() > 0) {
                                    if (aa != null) {
                                        sort4 /= 2;
                                    }
                                    sort4app /= 2;
                                }
                                if ((appear || appear2) && User.getLvl(sid) > 15) {
                                    if (teamnpc.size() >= 4) {
                                        for (int j = 0; j < teamnpc.size() && j <= 2; ++j) {
                                            final NPCBean bean2 = teamnpc.get(j);
                                            if (bean2.getLvl() == 0) {
                                                initNpcLvl(bean2, userAtt.getLvl());
                                            }
                                            final FightAtt npcAtt = loadNpcFightAtt(bean2);
                                            if (npcAtt != null) {
                                                bout.addNpc(npcAtt);
                                                final ArrayList<NpcSkill> npcSkillList = (ArrayList<NpcSkill>)NPCLogic.getMissionNpcSkillId(bean2.getNpcid());
                                                npcAtt.setNpcSkillList(npcSkillList);
                                            }
                                        }
                                        if (appear) {
                                            final ArrayList<NPCBean> list2 = (ArrayList<NPCBean>)NPCLogic.getYuanShenNpc(3, 0);
                                            final int rdid = FightLogic.rd.nextInt(list2.size());
                                            final NPCBean bean3 = list2.get(rdid);
                                            if (bean3.getLvl() == 0) {
                                                initNpcLvl(bean3, userAtt.getLvl());
                                            }
                                            final FightAtt npcAtt2 = loadNpcFightAtt(bean3);
                                            if (npcAtt2 != null) {
                                                npcAtt2.setYuanshe(true);
                                                bout.addNpc(npcAtt2);
                                                bout.setAppearYuanshen(1);
                                            }
                                        }
                                        else if (appear2) {
                                            final ArrayList<NPCBean> list2 = (ArrayList<NPCBean>)NPCLogic.getYuanShenNpc(4, 0);
                                            final int rdid = FightLogic.rd.nextInt(list2.size());
                                            final NPCBean bean3 = list2.get(rdid);
                                            if (bean3.getLvl() == 0) {
                                                initNpcLvl(bean3, userAtt.getLvl());
                                            }
                                            final FightAtt npcAtt2 = loadNpcFightAtt(bean3);
                                            if (npcAtt2 != null) {
                                                npcAtt2.setYuanshe(true);
                                                bout.addNpc(npcAtt2);
                                                bout.setAppearYuanshen(1);
                                            }
                                        }
                                    }
                                    else {
                                        for (final NPCBean bean4 : teamnpc) {
                                            if (bean4.getLvl() == 0) {
                                                initNpcLvl(bean4, userAtt.getLvl());
                                            }
                                            final FightAtt npcAtt = loadNpcFightAtt(bean4);
                                            if (npcAtt != null) {
                                                bout.addNpc(npcAtt);
                                                final ArrayList<NpcSkill> npcSkillList = (ArrayList<NpcSkill>)NPCLogic.getMissionNpcSkillId(bean4.getNpcid());
                                                npcAtt.setNpcSkillList(npcSkillList);
                                            }
                                        }
                                        if (appear) {
                                            final ArrayList<NPCBean> list2 = (ArrayList<NPCBean>)NPCLogic.getYuanShenNpc(3, 0);
                                            if (list2 != null && list2.size() > 0) {
                                                final int rdid = FightLogic.rd.nextInt(list2.size());
                                                final NPCBean bean3 = list2.get(rdid);
                                                if (bean3.getLvl() == 0) {
                                                    initNpcLvl(bean3, userAtt.getLvl());
                                                }
                                                final FightAtt npcAtt2 = loadNpcFightAtt(bean3);
                                                if (npcAtt2 != null) {
                                                    npcAtt2.setYuanshe(true);
                                                    bout.addNpc(npcAtt2);
                                                    bout.setAppearYuanshen(1);
                                                }
                                            }
                                        }
                                        else if (appear2) {
                                            final ArrayList<NPCBean> list2 = (ArrayList<NPCBean>)NPCLogic.getYuanShenNpc(4, 0);
                                            if (list2 != null && list2.size() > 0) {
                                                final int rdid = FightLogic.rd.nextInt(list2.size());
                                                final NPCBean bean3 = list2.get(rdid);
                                                if (bean3.getLvl() == 0) {
                                                    initNpcLvl(bean3, userAtt.getLvl());
                                                }
                                                final FightAtt npcAtt2 = loadNpcFightAtt(bean3);
                                                if (npcAtt2 != null) {
                                                    npcAtt2.setYuanshe(true);
                                                    bout.addNpc(npcAtt2);
                                                    bout.setAppearYuanshen(1);
                                                }
                                            }
                                        }
                                    }
                                }
                                else {
                                    for (final NPCBean bean4 : teamnpc) {
                                        if (bean4.getLvl() == 0) {
                                            initNpcLvl(bean4, userAtt.getLvl());
                                        }
                                        final FightAtt npcAtt = loadNpcFightAtt(bean4);
                                        if (npcAtt != null) {
                                            bout.addNpc(npcAtt);
                                            final ArrayList<NpcSkill> npcSkillList = (ArrayList<NpcSkill>)NPCLogic.getMissionNpcSkillId(bean4.getNpcid());
                                            npcAtt.setNpcSkillList(npcSkillList);
                                        }
                                    }
                                }
                                randToSetCheck(ses.getRoleid(), true);
                                if (bout.getFightMode() == 1) {
                                    TeamLogic.sendFightMessage(sid);
                                }
                                bout.addSortQueue();
                                if (FbManager.usermap.containsKey(ses.getRoleid())) {
                                    bout.leadPlayer2 = teamnpc.get(0).getNpcid();
                                }
                            }
                        }
                    }
                }
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return bout;
    }
    
    public static PlayerNpcBoutFight initPlayerVsMissionNpcBoutFight(final String sid, final int siteid, final NPCBean npcBean) {
        final Session ses = Session.getSession(sid);
        PlayerNpcBoutFight bout = null;
        try {
            if (ses != null && npcBean != null && !User.isFight(sid)) {
                ses.removeAttribute("fightlogs");
                FightSessionManager.clearPkInvite(ses.getRoleid());
                final FightAtt userAtt = loadPlayerFightAtt(sid, 10);
                if (userAtt != null && userAtt.isAlive()) {
                    bout = new PlayerNpcBoutFight(siteid, 0);
                    bout.addPlayer(userAtt, FightAtt.WE);
                    bout.setLeadPlayer1(userAtt.getRoleid());
                    bout.setPk_type(10);
                    ses.setAttribute("fightfinishmission", (Object)npcBean.getNpcid());
                    if (npcBean.getNpcid() == 493) {
                        bout.isFirstMissionNpcFight = true;
                        final NPCBean npc546 = NPCLogic.loadSiteNpcAtt(546);
                        bout.setChoose_mode(1);
                        final FightAtt cortege1 = loadCortegeFightAttByNpc(npc546, userAtt.getRoleid(), userAtt.getName());
                        if (cortege1 != null) {
                            cortege1.setMasterId(ses.getRoleid());
                            cortege1.setMasterName(userAtt.getName());
                            cortege1.setMqd(100);
                            cortege1.setPlayerCortege(false);
                            bout.addCortege(cortege1, FightAtt.WE);
                        }
                        final NPCBean npc547 = NPCLogic.loadSiteNpcAtt(547);
                        final FightAtt cortege2 = loadCortegeFightAttByNpc(npc547, userAtt.getRoleid(), userAtt.getName());
                        if (cortege2 != null) {
                            cortege2.setMasterId(ses.getRoleid());
                            cortege2.setMasterName(userAtt.getName());
                            cortege2.setMqd(100);
                            cortege2.setPlayerCortege(false);
                            bout.addCortege(cortege2, FightAtt.WE);
                        }
                    }
                    else if (npcBean.getNpcid() == 5) {
                        bout.isFirstMissionNpcFight = true;
                        bout.setChoose_mode(1);
                        final NPCBean npc548 = NPCLogic.loadSiteNpcAtt(573);
                        final FightAtt cortege3 = loadCortegeFightAttByNpc(npc548, userAtt.getRoleid(), userAtt.getName());
                        if (cortege3 != null) {
                            cortege3.setMasterId(ses.getRoleid());
                            cortege3.setMasterName(userAtt.getName());
                            cortege3.setMqd(100);
                            cortege3.setPlayerCortege(false);
                            bout.addCortege(cortege3, FightAtt.WE);
                        }
                    }
                    else if (npcBean.getNpcid() == 121 || npcBean.getNpcid() == 487 || npcBean.getNpcid() == 113) {
                        bout.isFirstMissionNpcFight = true;
                        final NPCBean npc549 = NPCLogic.loadSiteNpcAtt(505);
                        bout.setChoose_mode(1);
                        final FightAtt cortege3 = loadCortegeFightAttByNpc(npc549, userAtt.getRoleid(), userAtt.getName());
                        if (cortege3 != null) {
                            cortege3.setMasterId(ses.getRoleid());
                            cortege3.setMasterName(userAtt.getName());
                            cortege3.setMqd(100);
                            cortege3.setPlayerCortege(false);
                            bout.addCortege(cortege3, FightAtt.WE);
                        }
                    }
                    else if (npcBean.getNpcid() == 275) {
                        bout.isFirstMissionNpcFight = true;
                        bout.setChoose_mode(123);
                        final NPCBean npc550 = NPCLogic.loadSiteNpcAtt(593);
                        final FightAtt cortege3 = loadCortegeFightAttByNpc(npc550, userAtt.getRoleid(), userAtt.getName());
                        if (cortege3 != null) {
                            cortege3.setMasterId(ses.getRoleid());
                            cortege3.setMasterName(userAtt.getName());
                            cortege3.setMqd(100);
                            cortege3.setPlayerCortege(false);
                            bout.addCortege(cortege3, FightAtt.WE);
                        }
                    }
                    else if (npcBean.getNpcid() == 772) {
                        bout.setChoose_mode(123);
                        bout.isFirstMissionNpcFight = true;
                        final NPCBean npc551 = NPCLogic.loadSiteNpcAtt(777);
                        final FightAtt cortege3 = loadCortegeFightAttByNpc(npc551, userAtt.getRoleid(), userAtt.getName());
                        if (cortege3 != null) {
                            cortege3.setMasterId(ses.getRoleid());
                            cortege3.setMasterName(userAtt.getName());
                            cortege3.setMqd(100);
                            cortege3.setPlayerCortege(false);
                            bout.addCortege(cortege3, FightAtt.WE);
                        }
                    }
                    else if (npcBean.getNpcid() == 1033) {
                        bout.setChoose_mode(123);
                        bout.isFirstMissionNpcFight = true;
                        final NPCBean n_1051 = NPCLogic.loadSiteNpcAtt(1051);
                        final FightAtt cortege3 = loadCortegeFightAttByNpc(n_1051, userAtt.getRoleid(), userAtt.getName());
                        if (cortege3 != null) {
                            cortege3.setMasterId(ses.getRoleid());
                            cortege3.setMasterName(userAtt.getName());
                            cortege3.setMqd(100);
                            cortege3.setPlayerCortege(false);
                            bout.addCortege(cortege3, FightAtt.WE);
                        }
                    }
                    else if (npcBean.getNpcid() == 68) {
                        bout.setChoose_mode(123);
                        bout.isFirstMissionNpcFight = true;
                        final NPCBean n_1052 = NPCLogic.loadSiteNpcAtt(1065);
                        final FightAtt cortege3 = loadCortegeFightAttByNpc(n_1052, userAtt.getRoleid(), userAtt.getName());
                        if (cortege3 != null) {
                            cortege3.setMasterId(ses.getRoleid());
                            cortege3.setMasterName(userAtt.getName());
                            cortege3.setMqd(100);
                            cortege3.setPlayerCortege(false);
                            bout.addCortege(cortege3, FightAtt.WE);
                        }
                    }
                    if (npcBean.getNpcid() == 313) {
                        bout.setAlsoAlive(1);
                    }
                    final ArrayList<CortegeBean> list = (ArrayList<CortegeBean>)CortegeLogic.getPlayerFightCortege(userAtt.getRoleid());
                    int size = bout.getCortegeID().size();
                    for (final CortegeBean bean : list) {
                        if (size >= 3) {
                            break;
                        }
                        ++size;
                        final FightAtt cortege4 = loadCortegeFightAtt(userAtt.getRoleid(), bean, userAtt.getName());
                        TalentBean talent = new TalentBean();
                        if (bean.getUpgrade_npc_id() != 0 && cortege4 != null) {
                            talent = CortegeLogic.getTalent(bean.getUpgrade_npc_id(), bean.getId());
                            if (talent != null) {
                                cortege4.setCan_change(1);
                                loadChangeCortegeFightAtt(userAtt.getRoleid(), bean, talent, userAtt.getName(), cortege4);
                            }
                        }
                        if (cortege4 == null) {
                            continue;
                        }
                        bout.addCortege(cortege4, FightAtt.WE);
                    }
                    if (size < 3 && userAtt.getLvl() < 40) {
                        final PlayerMercenary pm = Mercenary_Logic.getPlayerMercenaryFightingNpcInfo(userAtt.getRoleid());
                        if (pm != null) {
                            final NPCMercenary m = Mercenary_Logic.getNpcMercenaryByNpcId(pm.getNpcid());
                            if (m != null) {
                                final FightAtt m_fight_att = loadMercenaryFightAtt(userAtt.getRoleid(), userAtt.getName(), userAtt.getLvl(), m);
                                if (m_fight_att != null) {
                                    m_fight_att.setPlayerCortege(false);
                                    bout.addCortege(m_fight_att, FightAtt.WE);
                                }
                            }
                        }
                    }
                    if (bout.getChoose_mode() == 0) {
                        bout.setChoose_mode(123);
                    }
                    final FightAtt npcAtt = loadNpcFightAtt(npcBean);
                    if (npcAtt != null) {
                        try {
                            if (FbManager.usermap.containsKey(ses.getRoleid())) {
                                bout.leadPlayer2 = npcBean.getNpcid();
                            }
                        }
                        catch (Exception e) {
                            e.printStackTrace();
                        }
                        bout.addNpc(npcAtt);
                        final ArrayList<NpcSkill> npcSkillList = (ArrayList<NpcSkill>)NPCLogic.getMissionNpcSkillId(npcBean.getNpcid());
                        npcAtt.setNpcSkillList(npcSkillList);
                        final ArrayList<TeamNpc> soldiers = (ArrayList<TeamNpc>)NPCLogic.getMissionNpcSoldiers(npcBean.getNpcid());
                        for (final TeamNpc npc552 : soldiers) {
                            final NPCBean bean2 = NPCLogic.loadSiteNpcAtt(npc552.getNpcid());
                            if (bean2 != null) {
                                for (int i = 0; i < npc552.getNum(); ++i) {
                                    final FightAtt soldier = loadNpcFightAtt(bean2);
                                    if (soldier != null) {
                                        bout.addNpc(soldier);
                                    }
                                }
                            }
                        }
                    }
                    bout.addSortQueue();
                }
            }
        }
        catch (Exception e2) {
            e2.printStackTrace();
        }
        return bout;
    }
    
    public static void playerVsNpcBoutFight(final PlayerNpcBoutFight fight) {
        try {
            if (fight != null) {
                fight.nextBout();
                playerVsNpc(fight);
                dealFailCorteges_PVsNpc(fight);
                fight.setFightBoutOver();
                if (fight.isFigthboutOver()) {
                    dealPlayerVsNpcEnd(fight);
                    FightSessionManager.terminate(fight.getKey());
                }
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private static void dealPlayerVsNpcEnd(final FightBase fight) {
        final Hashtable<String, Integer> fightHelper = new Hashtable<String, Integer>();
        final Hashtable players = fight.getPlayers();
        final ArrayList<FightAtt> npcs = (ArrayList<FightAtt>)fight.getNpcs();
        FightAtt player = null;
        FightAtt cortege = null;
        final Enumeration e = players.elements();
        while (e.hasMoreElements()) {
            player = (FightAtt) e.nextElement();
            if (player != null && player.isFight() && !player.isFlee()) {
                final VipRoleInfo vipbag = VipLogic.getUserHpBag(player.getRoleid());
                boolean full = false;
                if (vipbag != null) {
                    final int can = vipbag.getAddHptime();
                    if (can == 1) {
                        full = true;
                    }
                }
                int exp = 0;
                int[] allexp = new int[2];
                int modeid = 0;
                int mymode = 0;
                FightSessionManager.clearPlayerKey(player.getRoleid());
                if (Session.getSession(player.getSid()) == null) {
                    if (Session.getSession(player.getRoleid()) == null) {
                        return;
                    }
                    player.setSid(Session.getSession(player.getRoleid()).getSid());
                }
                final UserRole ur = User.getUserManagerCache(player.getSid()).getUserRole();
                final Enumeration en = player.getSkillList();
                while (en.hasMoreElements()) {
                    final SkillCount skill = (SkillCount) en.nextElement();
                    SkillLogic.increateUserSkillUseCount(player.getRoleid(), skill.getId(), skill.getCount());
                    try {
                        if (ur.getMr_t_rid() <= 0) {
                            continue;
                        }
                        final UserSkill skillInfo = SkillLogic.getUserSkillBySkillid(player.getRoleid(), skill.getId());
                        if (skillInfo == null) {
                            continue;
                        }
                        switch (skillInfo.getGrade()) {
                            case 1: {
                                SchoolLogic.add_MR_T_SML_s1(ur, skill.getCount());
                                continue;
                            }
                            case 2: {
                                SchoolLogic.add_MR_T_SML_s2(ur, skill.getCount());
                                continue;
                            }
                            case 3: {
                                SchoolLogic.add_MR_T_SML_s3(ur, skill.getCount());
                                continue;
                            }
                            case 4: {
                                SchoolLogic.add_MR_T_SML_s4(ur, skill.getCount());
                                continue;
                            }
                            case 5: {
                                SchoolLogic.add_MR_T_SML_s5(ur, skill.getCount());
                                continue;
                            }
                        }
                    }
                    catch (Exception ex2) {}
                }
                User.terminateMyGoodsache(player.getRoleid());
                if (!fight.isForceOver()) {
                    if (!player.isAlive()) {
                        final int fightId = 0;
                        if (FbManager.usermap.containsKey(fight.leadPlayer1)) {
                            final ArrayList<Integer> li = (ArrayList<Integer>)FbLogic.selectFbCasePlayerByCid(FbManager.usermap.get(fight.leadPlayer1).getCid());
                            for (final int rid : li) {
                                final Session ses = Session.getSession(rid);
                                if (ses != null && User.getUserCurSiteId(ses.getSid()) != 0) {
                                    final int siteid = User.getUserCurSiteId(ses.getSid());
                                    ChatLogic.addAreaChat(siteid, rid, "系统", String.valueOf(fight.getPlayer(fight.leadPlayer1).getName()) + "被" + fight.getNpc(0).getName() + "击败!");
                                    break;
                                }
                            }
                            final int cid = FbManager.usermap.get(fight.leadPlayer1).getCid();
                            if (FbManager.fightboss.get(String.valueOf(cid) + "|" + fight.leadPlayer2) != null) {
                                FbManager.fightboss.remove(String.valueOf(cid) + "|" + fight.leadPlayer2);
                            }
                            FbLogic.updatePlayerCase(fight.leadPlayer1, 2, FbManager.usermap.get(fight.leadPlayer1).getFbid());
                            FbLogic.updateFbCasePlayerGoon(FbManager.usermap.get(fight.leadPlayer1).getCid(), fight.leadPlayer1, 2, FbManager.usermap.get(fight.leadPlayer1).getFbid());
                            User.setUserRole(player.getSid(), player.getAtt(), player.getRoleid());
                            RoleDAO.updateRoleAtt(player.getRoleid(), player.getMaxHp(), player.getMaxMp(), player.getExp(), player.getIncMoney(), player.getSinew(), player.getToday_fight_c());
                            final Session ses2 = Session.getSession(player.getSid());
                            ses2.setAttribute("fbd", (Object)"1");
                            ses2.removeAttribute("doorfight");
                            final int siteid2 = FbLogic.selectPlayerCaseSite(ses2.getRoleid(), FbManager.usermap.get(ses2.getRoleid()).getCid());
                            SanGuoDAO.updateRoleSite(ses2.getRoleid(), siteid2, siteid2, 0);
                            SiteLogic.setUserCurSite(player.getSid(), siteid2);
                            continue;
                        }
                        boolean isFightWith493 = false;
                        if (npcs.size() > 0) {
                            final FightAtt npcAtt = npcs.get(0);
                            if (npcAtt != null && (npcAtt.getRoleid() == 493 || npcAtt.getRoleid() == 313)) {
                                isFightWith493 = true;
                                SanGuoLogic.increatePlayerKillNpcNum(player.getRoleid(), npcAtt.getRoleid(), 1);
                            }
                        }
                        if (player.getLvl() >= 21) {
                            exp = Formulary.getFightFailExp(SanGuoLogic.getUpLvlExp(player.getLvl()));
                            if (fight.getAlsoAlive() == 1) {
                                FightLogs.addLogs(player, null, null, 31, 0, "", "", 0);
                                final Session ses3 = Session.getSession(player.getRoleid());
                                User.setRoleHp(ses3.getRoleid(), User.getMaxHp(ses3.getSid()));
                                User.setCacheHp(ses3.getSid(), User.getMaxHp(ses3.getSid()));
                                User.setRoleMp(ses3.getRoleid(), User.getMaxMp(ses3.getSid()));
                                User.setCacheMp(ses3.getSid(), User.getMaxMp(ses3.getSid()));
                            }
                            else if (exp > 0) {
                                final int money = SanGuoUtil.floatToint(User.getRoleSilver(player.getRoleid()) * 0.1f);
                                MyGoodsBean goods = Goods_Logic.getMyGoods(player.getRoleid(), 387);
                                boolean ff = true;
                                if (goods == null) {
                                    goods = Goods_Logic.getMyGoods(player.getRoleid(), 78);
                                    ff = false;
                                }
                                if (goods != null && goods.getNum() > 0) {
                                    if (ff) {
                                        Goods_Logic.userAddGoods(player.getRoleid(), 387, -1, 70);
                                    }
                                    else {
                                        Goods_Logic.userAddGoods(player.getRoleid(), 78, -1, 70);
                                    }
                                    String str = "您本次战败会损失" + exp + "经验";
                                    if (money > 0) {
                                        str = String.valueOf(str) + "," + money + "银两";
                                    }
                                    String[] aa = null;
                                    aa = NPCLogic.findRoundNPCmode();
                                    if (aa == null) {
                                        aa = NPCLogic.findRoundNPCmode();
                                    }
                                    try {
                                        aa[0] = aa[0].replaceAll("群", "");
                                        str = String.valueOf(str) + ",危急关头，你使用救命毫毛变身为" + aa[0] + "，逃过一劫使您避免此次损失";
                                        final Session ses4 = Session.getSession(player.getRoleid());
                                        mymode = User.getUserRole(ses4.getSid()).getModeid();
                                        modeid = Integer.valueOf(aa[1]);
                                        User.getUserRole(player.getSid()).setMis_mode(0);
                                        if (SiteLogic.userSiteInfo.get(ses4.getRoleid()) != null) {
                                            SiteLogic.userSiteInfo.get(ses4.getRoleid()).setModeid(modeid);
                                            SiteLogic.userSiteInfo.get(ses4.getRoleid()).setMymode(mymode);
                                        }
                                    }
                                    catch (Exception ex3) {}
                                    ChatLogic.addSystemMessage(player.getRoleid(), str);
                                    FightLogs.addLogs(player, null, null, 31, 0, "", str, 0);
                                }
                                else {
                                    String str = "attobject本次战败损失" + exp + "经验";
                                    if (money > 0) {
                                        player.setIncMoney(-money);
                                        TempLogic.clearUserMoneyFS(player.getRoleid());
                                        str = String.valueOf(str) + "," + money + "银两";
                                        FightLogs.addLogs(player, null, null, 31, 0, "attobject损失" + money + "银两", str, 0);
                                    }
                                    FightLogs.addLogs(player, null, null, 32, -exp, "", str, 0);
                                    player.descreateExp(exp);
                                }
                            }
                        }
                        else {
                            exp = Formulary.getFightFailExp(SanGuoLogic.getUpLvlExp(player.getLvl()));
                            final int money = SanGuoUtil.floatToint(User.getRoleSilver(player.getRoleid()) * 0.1f);
                            String str2 = "您本次战败会损失" + exp + "经验";
                            if (money > 0) {
                                str2 = String.valueOf(str2) + "," + money + "银两";
                            }
                            str2 = String.valueOf(str2) + ",您处于20级以内新手保护期,以上损失免除.";
                            FightLogs.addLogs(player, null, null, 31, 0, "", str2, 0);
                            final Session ses = Session.getSession(player.getRoleid());
                            User.setRoleHp(ses.getRoleid(), User.getMaxHp(ses.getSid()));
                            User.setCacheHp(ses.getSid(), User.getMaxHp(ses.getSid()));
                        }
                        if (!isFightWith493) {
                            if (!User.playerDegrade(player.getSid(), player.getRoleid())) {
                                if (full) {
                                    updateFullRoleAtt(player);
                                }
                                else {
                                    updateRoleAtt(player);
                                }
                            }
                            else {
                                final int roleid = player.getRoleid();
                                final String sid = player.getSid();
                                final ArrayList<Arming_Bean> armingList = (ArrayList<Arming_Bean>)ArmingLogic.getUserPackArmingListALL(roleid);
                                if (armingList != null && armingList.size() > 0) {
                                    for (final Arming_Bean ab : armingList) {
                                        if (!ArmingLogic.checkEQ(roleid, ab, sid)) {
                                            ArmingLogic.unfixArming(roleid, ab.getType(), sid);
                                        }
                                    }
                                }
                            }
                        }
                        else {
                            updateFullRoleAtt(player);
                        }
                        if (!isFightWith493 && User.getLvl(player.getSid()) > 20) {
                            fight.setRtn_act(1437);
                            final Session ses3 = Session.getSession(player.getRoleid());
                            ses3.setAttribute("sendto34", (Object)100);
                            final int[] tpos = { 148, 188 };
                            User.setRolePosition(player.getSid(), tpos);
                            NPCLogic.clearRemoveFightNpc(player.getRoleid());
                            SanGuoLogic.insertRoleSiteLog(player.getRoleid(), 34, User.getUserCurSiteId(player.getSid()), 0);
                            SiteLogic.routeExitSiteUser(player.getRoleid(), User.getUserCurSiteId(player.getSid()));
                            SiteLogic.clearSiteUserShowList(player.getRoleid());
                            SiteLogic.setUserCurSite(player.getSid(), 34);
                            FightLogs.addLogs(player, null, null, 31, 0, "", "attobject回到" + SiteLogic.getSiteInfo(34).getName(), 0);
                        }
                    }
                    else {
                        if (player.getLvl() - getNpcLvl(fight) > 10 || getNpcLvl(fight) - player.getLvl() > 10) {
                            fightHelper.put("canuse", 1);
                        }
                        allexp = getFightNpcWinExp(player, npcs, null);
                        final TeamSession team = TeamSession.getMyTeam(player.getRoleid());
                        exp = allexp[0];
                        if (team != null) {
                            if (exp * 5 / 100 > 0) {
                                try {
                                    TeamSession.add_mpirical_value(player.getRoleid(), exp, team.getKey());
                                }
                                catch (Exception ex) {
                                    ex.printStackTrace();
                                }
                            }
                            fightHelper.put("canuse", 1);
                        }
                        final Session sess = Session.getSession(player.getSid());
                        if (FbManager.usermap.containsKey(fight.leadPlayer1) && sess.getAttribute("doorfight") == null) {
                            ArrayList<Integer> list = null;
                            final int cid2 = FbManager.usermap.get(fight.leadPlayer1).getCid();
                            FbManager.fightboss.remove(String.valueOf(cid2) + "|" + fight.leadPlayer2);
                            list = (ArrayList<Integer>)FbLogic.selectSorceByNpcid(fight.leadPlayer2, FbManager.usermap.get(fight.leadPlayer1).getFbid());
                            final int num = FbLogic.selectKillNum(cid2, fight.leadPlayer2);
                            FbLogic.insertKillNpcLog(cid2, NPCLogic.getNpcInfo(fight.leadPlayer2).getBase_npc_id());
                            if (list != null && list.size() > 0) {
                                if (list.get(1) == 1) {
                                    final Session ses5 = Session.getSession(fight.leadPlayer1);
                                    if (ses5 != null && User.getUserCurSiteId(ses5.getSid()) != 0) {
                                        final int siteid3 = User.getUserCurSiteId(ses5.getSid());
                                        ChatLogic.addAreaChat(siteid3, fight.leadPlayer1, "系统", String.valueOf(fight.getPlayer(fight.leadPlayer1).getName()) + "击败了" + fight.getNpc(0).getName() + "!");
                                    }
                                }
                                if (list.get(1) > num) {
                                    FbLogic.updatePlayCaseScore(FbManager.usermap.get(fight.leadPlayer1).getCid(), fight.leadPlayer1, (int)list.get(0));
                                    FbLogic.insertSorce(FbManager.usermap.get(fight.leadPlayer1).getCid(), fight.leadPlayer1, fight.leadPlayer2, 1, (int)list.get(0));
                                    FluctuantCache.getInstance().terminateCacheObject("selectKillNum|" + cid2 + "|" + fight.leadPlayer2);
                                    FluctuantCache.getInstance().terminateCacheObject("selectFbCPList|" + cid2);
                                }
                            }
                            final FbFinishBean ff2 = FbLogic.selectFbBossList(FbManager.usermap.get(fight.leadPlayer1).getFbid());
                            if (ff2.getId() == fight.leadPlayer2 && FbManager.usermap.containsKey(fight.leadPlayer1)) {
                                final ArrayList<Integer> l = (ArrayList<Integer>)FbLogic.selectSortByScore(cid2);
                                int i = 1;
                                for (final int r : l) {
                                    FluctuantCache.getInstance().terminateCacheObject("selectFbPrize|" + r);
                                    if (l.size() == 1) {
                                        i = 99;
                                    }
                                    final Session ses6 = Session.getSession(r);
                                    if (ses6 == null) {
                                        try {
                                            final int siteid4 = FbLogic.selectPlayerCaseSite(r, FbManager.usermap.get(r).getCid());
                                            SanGuoDAO.updateRoleSite(r, siteid4, siteid4, 0);
                                            FbLogic.updatePlayerCase(r, 1, FbManager.usermap.get(r).getFbid());
                                            FbManager.usermap.remove(r);
                                        }
                                        catch (Exception e2) {
                                            e2.printStackTrace();
                                        }
                                    }
                                    else {
                                        FbLogic.updatePlayerOrder(i, r, cid2);
                                        ++i;
                                    }
                                }
                                FbLogic.updateFbCaseEnd(cid2, 2, "1", FbManager.usermap.get(fight.leadPlayer1).getFbid());
                                FbManager.msg.remove(cid2);
                                FbManager.msgdoor.remove(cid2);
                                User.setUserRole(player.getSid(), player.getAtt(), player.getRoleid());
                                RoleDAO.updateRoleAtt(player.getRoleid(), player.getMaxHp(), player.getMaxMp(), player.getExp(), player.getIncMoney(), player.getSinew(), player.getToday_fight_c());
                                Session ses7 = Session.getSession(player.getSid());
                                ses7.setAttribute("fbd", (Object)"2");
                                FluctuantCache.getInstance().terminateCacheObject("selectFbCaseGoon|" + ses7.getRoleid() + "|" + FbManager.usermap.get(fight.leadPlayer1).getFbid());
                                if (ses7 != null && User.getUserCurSiteId(ses7.getSid()) != 0) {
                                    final int siteid5 = User.getUserCurSiteId(ses7.getSid());
                                    ChatLogic.addAreaChat(siteid5, ses7.getRoleid(), "系统", "副本已通关，您可以通过榜文退出副本。");
                                }
                                final ArrayList<Integer> li2 = (ArrayList<Integer>)FbLogic.selectFbCasePlayerByCid(FbManager.usermap.get(fight.leadPlayer1).getCid());
                                for (final int rid2 : li2) {
                                    if (player.getRoleid() == rid2) {
                                        continue;
                                    }
                                    ses7 = Session.getSession(rid2);
                                    ses7.setAttribute("fbd", (Object)"5");
                                    final FbCasePlayerBean fb = FbDAO.selectFbCasePlayerByRid(rid2, 2);
                                    if (fb != null) {
                                        FbLogic.updateFbCasePlayerCloseCase(rid2, fb.getFid());
                                    }
                                    final int siteid6 = FbLogic.selectPlayerCaseSite(rid2, FbManager.usermap.get(ses7.getRoleid()).getCid());
                                    SanGuoDAO.updateRoleSite(ses7.getRoleid(), siteid6, siteid6, 0);
                                    SiteLogic.setUserCurSite(ses7.getSid(), siteid6);
                                }
                            }
                            fightHelper.put("canuse", 1);
                        }
                        else if (FbManager.usermap.containsKey(fight.leadPlayer1) && sess.getAttribute("doorfight") != null) {
                            final int doorid = Integer.parseInt(new StringBuilder().append(sess.getAttribute("doorfight")).toString());
                            final int cid2 = FbManager.usermap.get(fight.leadPlayer1).getCid();
                            final int fbid = FbManager.usermap.get(fight.leadPlayer1).getFbid();
                            final FbDoorBean doorlog = FbDoorLogic.selectDoorLog(cid2, doorid);
                            final int siteid3 = User.getUserCurSiteId(sess.getSid());
                            final FbDoorBean door = FbDoorLogic.selectDoor(fbid, siteid3);
                            if (doorlog == null) {
                                FbDoorLogic.insertDoorLog(cid2, doorid, door.getDurable() - 1);
                            }
                            else {
                                FbDoorLogic.updateDoorLog(cid2, doorid);
                                if (doorlog.getRest() - 1 == 0) {
                                    ChatLogic.addAreaChat(siteid3, sess.getRoleid(), "系统", String.valueOf(door.getName()) + "已被我军攻破");
                                    final ArrayList<Integer> rlist = (ArrayList<Integer>)FbDAO.selectFbCasePlayer2(cid2);
                                    for (int j = 0; j < rlist.size(); ++j) {
                                        FbLogic.updatePlayCaseScore(cid2, (int)rlist.get(j), door.getPrize());
                                    }
                                }
                            }
                            fightHelper.put("canuse", 1);
                        }
                        player.increateExp(exp);
                        fightHelper.put("playerExp", exp);
                        try {
                            if (ur.getMr_t_rid() > 0) {
                                SchoolLogic.add_MR_T_SML_Exp(ur, exp);
                            }
                        }
                        catch (Exception ex4) {}
                        FightLogs.addLogs(player, null, null, 32, exp, "", "attobject获得" + exp + "经验", 0);
                        final Session ses8 = Session.getSessionBySid(player.getSid());
                        ses8.setAttribute("mtkFightIsWin", (Object)new Integer(1));
                        FightAtt npc = npcs.get(0);
                        if (fight.getSite() == 44) {
                            fightHelper.put("canuse", 1);
                        }
                        final NPCBean npcBean = NPCLogic.getNpcInfo(npc.getRoleid());
                        String str = "";
                        boolean auto_full_mp = false;
                        if (npcBean != null) {
                            if (HDUtil.isActivitysNpc(npc.getRoleid())) {
                                HDLogic.putFightActivityNpcTime(player.getRoleid());
                            }
                            final int npcid = npcBean.getBase_npc_id();
                            if (FbManager.usermap.containsKey(player.getRoleid())) {
                                str = Mission.isFinishFightNpcMissionFB(player.getRoleid(), npcid);
                            }
                            else {
                                str = Mission.isFinishFightNpcMission(player.getRoleid(), npcid);
                            }
                            if (str != null) {
                                FightLogs.addLogs(player, null, null, 31, 0, "", str, 0);
                            }
                            else if (FunctionSettingLogic.getHDStateFromMaster(13) && npcid == 1433) {
                                final int roleid2 = player.getRoleid();
                                if (!HDLogic.isGetReward(roleid2, 13)) {
                                    final int num2 = 100;
                                    final int killnum = SanGuoLogic.getKillNpcNum(roleid2, 1433);
                                    if (killnum < num2) {
                                        str = "已经打败" + killnum + "个小年兽,还差" + (num2 - killnum) + "个就可以得到驱逐小年兽奖励饺子一个.";
                                        FightLogs.addLogs(player, null, null, 31, 0, "", str, 0);
                                    }
                                    else if (killnum >= num2) {
                                        final int rtn = HDLogic.insertActivityBonus(roleid2, 1, 13);
                                        if (rtn == 1) {
                                            str = "恭喜您成功击败" + num2 + "个小年兽,获得饺子1个";
                                            ChatLogic.addSystemMessage(roleid2, str);
                                            SanGuoDAO.descreatePlayerKillActNpcNum(player.getRoleid(), 1433);
                                            Goods_Logic.userAddGoods(roleid2, 308, 1, 90);
                                            FightLogs.addLogs(player, null, null, 31, 0, "", str, 0);
                                        }
                                    }
                                }
                            }
                            else if (npcid == 1611 && FunctionSettingLogic.getHDStateFromMaster(26)) {
                                if (ur.getSinew() > 0 && ur.getSinew_button() == 0) {
                                    auto_full_mp = true;
                                }
                                final int roleid2 = player.getRoleid();
                                final int count = HDLogic.getPlayerRewardLogsToday(roleid2, 26);
                                if (count == 0) {
                                    final int num3 = 100;
                                    final int killnum2 = SanGuoLogic.getKillNpcNum(roleid2, 1611);
                                    if (killnum2 < num3) {
                                        str = "已经打败" + killnum2 + "个倭寇精,还差" + (num3 - killnum2) + "个就可以得到驱逐倭寇精奖励强体丹2个.";
                                        FightLogs.addLogs(player, null, null, 31, 0, "", str, 0);
                                    }
                                    else if (killnum2 >= num3) {
                                        final int rtn2 = HDLogic.insertActivityBonus(roleid2, 1, 26);
                                        if (rtn2 == 1) {
                                            str = "恭喜您成功击败" + num3 + "个倭寇精,获得强体丹2个";
                                            ChatLogic.addSystemMessage(roleid2, str);
                                            SanGuoDAO.descreatePlayerKillActNpcNum(player.getRoleid(), 1611);
                                            Goods_Logic.userAddGoods(roleid2, 151, 2, 90);
                                            FightLogs.addLogs(player, null, null, 31, 0, "", str, 0);
                                        }
                                    }
                                }
                            }
                        }
                        try {
                            if (ur.getSinew() > 0 && ur.getSinew_button() == 0 && FunctionSettingLogic.getHDStateFromMaster(21)) {
                                auto_full_mp = true;
                            }
                        }
                        catch (Exception e3) {
                            e3.printStackTrace();
                        }
                        if (SanGuoUtil.has_horse) {
                            int multiple = 1;
                            final HorseBean horseBean = HorseLogic.getMyRideHorse(player.getRoleid());
                            if (horseBean != null) {
                                int npclvl = 0;
                                for (int k = 0; k < npcs.size(); ++k) {
                                    npc = npcs.get(k);
                                    if (npc != null) {
                                        npclvl += npc.getLvl();
                                    }
                                }
                                npclvl /= npcs.size();
                                final int horseexp = Formulary.getPlayerWinExp(horseBean.getLvl(), npclvl, SanGuoUtil.floatToint((float)SanGuoLogic.getStandarExp(horseBean.getLvl())), npcs.size());
                                if (ur.getSinew() > 0 && ur.getSinew_button() == 0) {
                                    multiple += 2;
                                    if (SanGuoUtil.tlz_add2 || FunctionSettingLogic.getHDStateFromMaster(116)) {
                                        multiple += 2;
                                    }
                                    multiple += HDUtil.fightXG(ur.getSex());
                                }
                                else if (ur.getToday_fight_c() > 300) {
                                    multiple = 0;
                                }
                                if (horseBean.getLvl() < player.getLvl() + 10 && horseBean.getLvl() < 100) {
                                    HorseLogic.increateExp(player.getRoleid(), horseBean.getId(), horseexp * multiple);
                                    fightHelper.put("horseExp", horseexp * multiple);
                                    fightHelper.put("horseId", horseBean.getId());
                                    if (SanGuoUtil.getAppname().equals("sky") || fightHelper.get("canuse") != null || useFightHelperCount(fight, npcs.get(0).getRoleid(), ur) <= 1) {
                                        FightLogs.addLogs(player, null, null, 31, 0, "", "attobject" + horseBean.getName() + "坐骑获得" + horseexp * multiple + "经验", 0);
                                    }
                                }
                            }
                        }
                        final VipRoleInfo vip = VipLogic.getUserVipInfo(player.getRoleid());
                        for (int m = 0; m < fight.cortegeid.size(); ++m) {
                            final int id = fight.cortegeid.get(m);
                            cortege = (FightAtt) fight.getCorteges().get(id);
                            if (!cortege.isMercenary()) {
                                if (cortege.isPlayerCortege()) {
                                    try {
                                        if (cortege.isHas_change()) {
                                            cortege.dealFightEnd();
                                        }
                                    }
                                    catch (Exception ex5) {}
                                    if (cortege != null && cortege.getMasterId() == player.getRoleid() && cortege.isFight() && cortege.isAlive() && !cortege.isFlee()) {
                                        final Enumeration en2 = cortege.getSkillList();
                                        while (en2.hasMoreElements()) {
                                            final SkillCount skill2 = (SkillCount) en2.nextElement();
                                            SkillLogic.increateCortegeSkillUseCount(cortege.getRoleid(), skill2.getId(), skill2.getCount());
                                        }
                                        exp = 0;
                                        if (cortege.getLvl() - player.getLvl() < 10) {
                                            allexp = new int[3];
                                            allexp = getFightNpcWinExp(cortege, npcs, player.getSid());
                                            exp = allexp[0];
                                            int qizi = 0;
                                            if (vip != null) {
                                                if (vip.getLevel() >= 2 && cortege.getSort() == 5) {
                                                    qizi = allexp[1];
                                                }
                                                if (vip.getLevel() >= 4 && cortege.getSort() == 4) {
                                                    qizi = allexp[1];
                                                }
                                            }
                                            int tmpexp = 0;
                                            if (ur.getToday_fight_c() < 300) {
                                                tmpexp = exp + qizi;
                                            }
                                            else {
                                                tmpexp = exp;
                                                qizi = 0;
                                            }
                                            cortege.increateCortegeExp(tmpexp);
                                            fightHelper.put("cortegeExp" + id, tmpexp);
                                            if (qizi > 0) {
                                                if (!cortege.isLingpai()) {
                                                    FightLogs.addLogs(cortege, null, null, 32, exp, "", new StringBuilder().append(qizi).toString(), 0);
                                                }
                                            }
                                            else {
                                                FightLogs.addLogs(cortege, null, null, 32, exp, "", "attobject的仙宠获得" + exp + "经验", 0);
                                            }
                                            exp = qizi + allexp[0];
                                        }
                                        if (exp > 0 && CortegeLogic.cortegeUpgrade(cortege)) {
                                            ChatLogic.addPrivateChat(1000, "系统信息", player.getRoleid(), player.getName(), "你的仙宠升级了!与仙宠的默契度增加100.");
                                            cortege.updateCortegeLvl();
                                        }
                                        else {
                                            cortege.increateMqd(1);
                                            if (full) {
                                                cortege.setMpFull();
                                                cortege.setHpFull();
                                            }
                                            if (!full && auto_full_mp) {
                                                cortege.setHpFull();
                                            }
                                            if (cortege.isPlayerCortege()) {
                                                updateCortegeAtt(cortege);
                                            }
                                        }
                                        if (ur.getSinew() > 0 && ur.getSinew_button() == 0 && cortege.getSort() == 3 && cortege.getUpgrade_npc_id() > 0) {
                                            try {
                                                final int rtn3 = CortegeLogic.updateTalentEXP(player.getRoleid(), cortege.getRoleid(), 1);
                                                if (rtn3 == 1) {
                                                    ChatLogic.addPrivateChat(1000, "系统信息", player.getRoleid(), player.getName(), "你的金仙" + cortege.getName() + "的天赋升级了!");
                                                }
                                            }
                                            catch (Exception ex6) {}
                                        }
                                    }
                                }
                            }
                        }
                        DropBean dropbean = null;
                        if (ur.getSinew() > 0 && ur.getSinew_button() == 0) {
                            if (new Random().nextInt(100) < 1 && FunctionSettingLogic.getHDStateFromMaster(5)) {
                                String[] aa2 = null;
                                aa2 = NPCLogic.findRoundNPCmode();
                                if (aa2 == null) {
                                    aa2 = NPCLogic.findRoundNPCmode();
                                }
                                try {
                                    aa2[0] = aa2[0].replaceAll("群", "");
                                    str = "恭喜您变身为" + aa2[0] + ",加入西游万圣节变身大派对，只要还有体力值，继续打怪还有几率变身哦";
                                    final Session ses6 = Session.getSession(player.getRoleid());
                                    mymode = User.getUserRole(ses6.getSid()).getModeid();
                                    modeid = Integer.valueOf(aa2[1]);
                                    User.getUserRole(player.getSid()).setMis_mode(0);
                                    if (SiteLogic.userSiteInfo.get(ses6.getRoleid()) != null) {
                                        if (SiteLogic.userSiteInfo.get(ses6.getRoleid()).getMymode() == 0) {
                                            SiteLogic.userSiteInfo.get(ses6.getRoleid()).setModeid(modeid);
                                            SiteLogic.userSiteInfo.get(ses6.getRoleid()).setMymode(mymode);
                                        }
                                        else {
                                            SiteLogic.userSiteInfo.get(ses6.getRoleid()).setModeid(modeid);
                                        }
                                    }
                                }
                                catch (Exception ex7) {}
                                FightLogs.addLogs(player, null, null, 31, 0, "", str, 0);
                            }
                            final int count = TitleDAO.addUserFightCount(ur.getId());
                            if (count >= 10) {
                                ChatLogic.addSystemMessage(player.getRoleid(), "您完成了今天的10次体力值战斗获得1年修行");
                            }
                            dropbean = SiteLogic.getSiteDrop(fight.getSite(), player.getRoleid(), player.getSid(), npc.getRoleid(), getNpcLvl(fight));
                            fightHelper.put("dropbool", 1);
                            if (dropbean != null && dropbean.getDescr() != null && dropbean.getDescr().length() > 0) {
                                FightLogs.addLogs(player, null, null, 31, 0, "", dropbean.getDescr(), 0);
                            }
                            if (SanGuoUtil.has_suipian) {
                                int suipianId = 0;
                                final int lvl = RoleDAO.getUserRole(player.getRoleid()).getLvl();
                                final int spGet = Goods_Logic.getUserSuiPianLog(player.getRoleid(), 0);
                                if (spGet == 0 && lvl >= 20) {
                                    final int randnum = new Random().nextInt(5);
                                    if (randnum == 0) {
                                        suipianId = 448;
                                    }
                                    if (randnum == 1) {
                                        suipianId = 449;
                                    }
                                    if (randnum == 2) {
                                        suipianId = 450;
                                    }
                                    if (randnum == 3) {
                                        suipianId = 451;
                                    }
                                    if (randnum == 4) {
                                        suipianId = 452;
                                    }
                                    String ss = "";
                                    final Goods_Bean gb = Goods_Logic.getGoodsInfo(suipianId);
                                    Goods_Logic.userAddGoods(player.getRoleid(), suipianId, 1, 6);
                                    ss = "恭喜您获得1个" + gb.getName();
                                    FightLogs.addLogs(player, null, null, 31, 0, "", ss, 0);
                                }
                                else if (spGet < 200 && lvl >= 20 && Goods_Logic.getUserSuiPianLog(player.getRoleid(), 1) < 3) {
                                    int ranNum = 30;
                                    if (spGet >= 100) {
                                        ranNum *= 5;
                                    }
                                    final int rd = new Random().nextInt(ranNum);
                                    if (rd < 1) {
                                        final int randnum2 = new Random().nextInt(5);
                                        if (randnum2 == 0) {
                                            suipianId = 448;
                                        }
                                        if (randnum2 == 1) {
                                            suipianId = 449;
                                        }
                                        if (randnum2 == 2) {
                                            suipianId = 450;
                                        }
                                        if (randnum2 == 3) {
                                            suipianId = 451;
                                        }
                                        if (randnum2 == 4) {
                                            suipianId = 452;
                                        }
                                        String ss2 = "";
                                        final Goods_Bean gb2 = Goods_Logic.getGoodsInfo(suipianId);
                                        Goods_Logic.userAddGoods(player.getRoleid(), suipianId, 1, 6);
                                        ss2 = "恭喜您获得1个" + gb2.getName();
                                        FightLogs.addLogs(player, null, null, 31, 0, "", ss2, 0);
                                    }
                                }
                            }
                            int goodsid = 0;
                            if (new Random().nextInt(100) < 1) {
                                final int gcount = Goods_Logic.getUserLogGoods(player.getRoleid());
                                if (gcount < 2) {
                                    final int randnum3 = new Random().nextInt(5);
                                    if (randnum3 == 0) {
                                        goodsid = 362;
                                    }
                                    if (randnum3 == 1) {
                                        goodsid = 363;
                                    }
                                    if (randnum3 == 2) {
                                        goodsid = 364;
                                    }
                                    if (randnum3 == 3) {
                                        goodsid = 365;
                                    }
                                    if (randnum3 == 4) {
                                        goodsid = 366;
                                    }
                                    String ss3 = "";
                                    final Goods_Bean gb3 = Goods_Logic.getGoodsInfo(goodsid);
                                    if (User.getWeight(player.getSid()) + gb3.getWeight() <= User.getMaxWeight(player.getSid())) {
                                        Goods_Logic.userAddGoods(player.getRoleid(), goodsid, 1, 6);
                                        ss3 = "恭喜您获得1个" + gb3.getName();
                                    }
                                    else {
                                        final HouseBean hb = InnLogic.getUserHouse(player.getRoleid());
                                        if (hb == null) {
                                            ss3 = "您的负重不够,无法携带获得的" + gb3.getName() + ",系统已经帮您转交给童子!";
                                        }
                                        else {
                                            ss3 = "您的负重不够,无法携带获得的" + gb3.getName() + ",系统已经帮您转交给您的" + hb.getName() + "!";
                                        }
                                        GoodsDAO.saveLog_Goods(player.getRoleid(), goodsid, 1, 6);
                                        InnLogic.updateInnUserGoods_Pick(player.getRoleid(), gb3.getId(), 1, 1);
                                    }
                                    FightLogs.addLogs(player, null, null, 31, 0, "", ss3, 0);
                                }
                            }
                        }
                        final DropChipJinQuan chip = new DropChipJinQuan(player.getRoleid());
                        if (chip.prize()) {
                            FightLogs.addLogs(player, null, null, 31, 0, "", "恭喜您获得了一个汉风金券碎片,10个碎片可合成一张汉风金券.您还差" + (10 - chip.getNum()) + "个就可以合成一张汉风金券了,努力加油!", 0);
                        }
                        final DropChipHuaFei chiphuafei = new DropChipHuaFei(player.getRoleid());
                        if (chiphuafei.prize()) {
                            FightLogs.addLogs(player, null, null, 31, 0, "", "恭喜您获得了一个话费礼券碎片,10个碎片可兑换10元话费.您还差" + (10 - chiphuafei.getNum()) + "个就可以兑换10元话费,努力加油!", 0);
                        }
                        final int n_lvl = SanGuoLogic.getLvlByCurExp(User.getExp(player.getSid()));
                        if (User.playerUpgrade(player.getSid(), player.getRoleid())) {
                            FightLogs.addLogs(player, null, null, 31, 0, "", "恭喜attobject升级了", 0);
                            player.getAtt().setLvl(User.getLvl(player.getSid()));
                        }
                        else {
                            int money2 = getWinMoney(player, npcs);
                            if (ur.getSinew() > 0 && ur.getSinew_button() == 0 && ur.getToday_fight_c() < 300) {
                                money2 *= 2;
                            }
                            else if ((ur.getSinew() <= 0 || ur.getSinew_button() != 0) && ur.getToday_fight_c() >= 300) {
                                money2 = 0;
                            }
                            if (dropbean != null && dropbean.getMoney() > 0) {
                                money2 += dropbean.getMoney();
                            }
                            if (money2 > 0) {
                                player.setIncMoney(money2);
                                TempLogic.clearUserMoneyFS(player.getRoleid());
                                FightLogs.addLogs(player, null, null, 31, 0, "", "attobject获得" + money2 + "银两.", 0);
                            }
                            fightHelper.put("money", money2);
                            if (full) {
                                updateFullRoleAttIsVip(player);
                            }
                            else {
                                try {
                                    if (auto_full_mp) {
                                        final String sid2 = player.getSid();
                                        player.setHp(User.getMaxHp(sid2));
                                    }
                                }
                                catch (Exception e4) {
                                    e4.printStackTrace();
                                }
                                updateRoleAtt(player);
                            }
                            TempLogic.clearUserMoneyFS(player.getRoleid());
                        }
                        if (!SanGuoUtil.getAppname().equals("sky") && fightHelper.get("canuse") == null && ur.getSinew() > 0 && ur.getSinew_button() == 0) {
                            fightHelperResult(fightHelper, player, fight, npcs.get(0).getRoleid(), dropbean);
                        }
                    }
                }
                int x = User.getX(player.getSid());
                int y = User.getY(player.getSid());
                final int mis_mode = User.getMisMode(player.getSid());
                if (mymode == 0) {
                    mymode = User.getMyModeid(player.getSid());
                    modeid = User.getModeid(player.getSid());
                }
                User.getUserManagerCache(player.getSid(), player.getRoleid());
                if (mymode > 0) {
                    User.getUserRole(player.getSid()).setModeid(modeid);
                    User.getUserRole(player.getSid()).setMymode(mymode);
                }
                User.getUserRole(player.getSid()).setMis_mode(mis_mode);
                if (x == 0 && y == 0) {
                    final RoleLastLog sitelog = SanGuoDAO.getRoleLastLogs(player.getRoleid());
                    if (sitelog != null) {
                        x = sitelog.getNo_hd_scene_x();
                        y = sitelog.getNo_hd_scene_y();
                    }
                }
                User.getUserRole(player.getSid()).setX(x);
                User.getUserRole(player.getSid()).setY(y);
            }
            if (player != null && player.isFight() && player.isFlee()) {
                if (player.getHp() > player.getMaxHp()) {
                    player.setHp(player.getMaxHp());
                }
                updateRoleAtt(player);
            }
        }
    }
    
    public static ArrayList<MyGoodsBean> autoAddHp(final Hashtable<String, Integer> fightHelper, final int roleid, final int addHp, int num) {
        final ArrayList<MyGoodsBean> hp_list = (ArrayList<MyGoodsBean>)Goods_Logic.getUserPhysicList(roleid, 1);
        final ArrayList<MyGoodsBean> goods = new ArrayList<MyGoodsBean>();
        final int allHp = addHp * num;
        if (addHp > 0 && hp_list.size() == 0) {
            fightHelper.put("addHpGoodsNum", 0);
            return goods;
        }
        int canAddHp = 0;
        for (final MyGoodsBean mgb : hp_list) {
            if (mgb.getNum() + mgb.getBd_num() < 1) {
                continue;
            }
            if (mgb.getAdd_hp() <= 0) {
                continue;
            }
            if (mgb.getBd_num() > 0) {
                if (allHp > canAddHp + mgb.getBd_num() * mgb.getAdd_hp()) {
                    canAddHp += mgb.getBd_num() * mgb.getAdd_hp();
                    goods.add(mgb);
                }
                else {
                    for (int i = 1; i <= mgb.getBd_num(); ++i) {
                        if (allHp <= mgb.getAdd_hp() * i + canAddHp) {
                            mgb.setBd_num(i);
                            goods.add(mgb);
                            fightHelper.put("addHpGoodsNum", num);
                            return goods;
                        }
                    }
                }
            }
            else if (allHp > canAddHp + mgb.getNum() * mgb.getAdd_hp()) {
                canAddHp += mgb.getNum() * mgb.getAdd_hp();
                goods.add(mgb);
            }
            else {
                for (int i = 1; i <= mgb.getNum(); ++i) {
                    if (allHp <= mgb.getAdd_hp() * i + canAddHp) {
                        mgb.setNum(i);
                        goods.add(mgb);
                        fightHelper.put("addHpGoodsNum", num);
                        return goods;
                    }
                }
            }
        }
        num = canAddHp / addHp;
        fightHelper.put("addHpGoodsNum", num);
        return goods;
    }
    
    public static synchronized void fightHelperResult(final Hashtable<String, Integer> fightHelper, final FightAtt player, final FightBase fight, final int npcid, final DropBean drop) {
        if (SanGuoUtil.getAppname().equals("sky")) {
            return;
        }
        if (fightHelper.get("canuse") != null) {
            return;
        }
        final FightHelperLogsBean bean = FightHelperLogic.selectFightLogs(player.getRoleid(), SanGuoUtil.DAY_OF_MONTH);
        boolean isWeight = true;
        if (bean == null) {
            FightHelperLogic.insertFightLogs(player.getRoleid(), 1, SanGuoUtil.DAY_OF_MONTH);
        }
        else {
            FightHelperLogic.updateFightLogs(player.getRoleid(), SanGuoUtil.DAY_OF_MONTH, 1);
        }
        int cortegeFightCount = 500;
        for (final int cortegeid : fight.cortegeid) {
            final FightAtt cortege = (FightAtt) fight.getCorteges().get(cortegeid);
            final FightHelperLogsBean cortegebean = FightHelperLogic.selectFightCortegeLogs(cortegeid, SanGuoUtil.DAY_OF_MONTH);
            if (cortegebean != null) {
                if (500 - cortegebean.getFight_count() < cortegeFightCount) {
                    cortegeFightCount = 500 - cortegebean.getFight_count();
                }
                if (cortegeFightCount <= 0) {
                    FightLogs.addLogs(player, null, null, 31, 0, "", String.valueOf(cortege.getName()) + "战斗次数超过500次，战斗助手停止生效", 0);
                    cortegeFightCount = 0;
                    return;
                }
                continue;
            }
        }
        if (player.getIncMoney() > 0) {
            FightHelperLogic.insertFightDrop(player.getRoleid(), String.valueOf(player.getIncMoney()) + "银两");
        }
        if (drop != null) {
            if (!drop.getDescr().equals("") && drop.getDescr().indexOf("重不够") == -1) {
                FightHelperLogic.insertFightDrop(player.getRoleid(), drop.getDescr());
            }
            else if (drop.getDescr().indexOf("重不够") != -1) {
                FightLogs.addLogs(player, null, null, 31, 0, "", "负重不够，无法获取掉落物品", 0);
                isWeight = false;
            }
        }
        int count = useFightHelperCount(fight, npcid, player.getAtt()) - 1;
        if (count <= 0) {
            return;
        }
        int dropbool = 0;
        if (fightHelper.get("dropbool") != null) {
            dropbool = 1;
        }
        if (count > player.getSinew()) {
            count = player.getSinew();
        }
        if (count > cortegeFightCount) {
            count = cortegeFightCount;
        }
        int addHp = User.getMaxHp(player.getSid()) - player.getHp();
        for (int i = 0; i < fight.cortegeid.size(); ++i) {
            final int id = fight.cortegeid.get(i);
            final FightAtt cortege2 = (FightAtt) fight.getCorteges().get(id);
            if (!cortege2.isMercenary()) {
                addHp += cortege2.getMaxHp() - cortege2.getHp();
            }
        }
        final VipRoleInfo vipbag = VipLogic.getUserHpBag(player.getRoleid());
        boolean full = false;
        if (vipbag != null) {
            final int can = vipbag.getAddHptime();
            if (can == 1) {
                full = true;
            }
        }
        ArrayList<MyGoodsBean> goods = new ArrayList<MyGoodsBean>();
        int n1 = 0;
        if (!full && addHp > 0) {
            goods = autoAddHp(fightHelper, player.getRoleid(), addHp, count + 1);
            if (fightHelper.get("addHpGoodsNum") != null) {
                n1 = fightHelper.get("addHpGoodsNum");
                if (n1 == 0) {
                    FightLogs.addLogs(player, null, null, 31, 0, "", "您的药品已经耗尽,退出战斗助手模式.", 0);
                    return;
                }
                if (count > n1) {
                    count = n1;
                }
            }
        }
        for (final MyGoodsBean mgb : goods) {
            if (mgb.getBd_num() > 0) {
                BdSilverLogic.userAddBinDingGoods(player.getRoleid(), mgb.getId(), -mgb.getBd_num(), 27);
                Goods_Logic.userAddGoods(player.getRoleid(), mgb.getId(), -mgb.getBd_num(), 27);
            }
            else {
                Goods_Logic.userAddGoods(player.getRoleid(), mgb.getId(), -mgb.getNum(), 27);
            }
        }
        final int viplvl = VipLogic.getRoleVipLvlByRoleid(player.getRoleid());
        if (viplvl < 3) {
            FightHelperLogic.updateFightTry(player.getRoleid());
        }
        int n2 = 0;
        for (int j = 0; j < count; ++j) {
            ++n2;
            player.getAtt().setSinew(player.getSinew() - 1);
            if (player.getHp() < User.getMaxHp(player.getSid())) {
                player.setHp(User.getMaxHp(player.getSid()));
                updateRoleAtt(player);
            }
            int exp = 0;
            if (fightHelper.get("playerExp") != null) {
                exp = fightHelper.get("playerExp");
                player.increateExp(exp);
            }
            if (exp > 0 && User.playerUpgrade(player.getSid(), player.getRoleid())) {
                FightLogs.addLogs(player, null, null, 31, 0, "", "恭喜attobject升级了", 0);
                player.getAtt().setLvl(User.getLvl(player.getSid()));
            }
            if (TitleDAO.addUserFightCount(player.getRoleid()) >= 10) {
                ChatLogic.addSystemMessage(player.getRoleid(), "您完成了今天的10次体力值战斗获得1年修行");
            }
            try {
                if (player.getAtt().getMr_t_rid() > 0) {
                    SchoolLogic.add_MR_T_SML_Exp(player.getAtt(), exp);
                }
            }
            catch (Exception ex) {}
            for (final int cortegeid2 : fight.cortegeid) {
                final FightAtt cortege2 = (FightAtt) fight.getCorteges().get(cortegeid2);
                if (cortege2.isMercenary()) {
                    continue;
                }
                final FightHelperLogsBean cbean = FightHelperLogic.selectFightCortegeLogs(cortegeid2, SanGuoUtil.DAY_OF_MONTH);
                if (cbean == null) {
                    FightHelperLogic.insertFightCortegeLogs(cortegeid2, 1, SanGuoUtil.DAY_OF_MONTH);
                }
                else {
                    FightHelperLogic.updateFightCortegeLogs(cortegeid2, SanGuoUtil.DAY_OF_MONTH, 1);
                }
                if (cortege2.getHp() != cortege2.getMaxHp()) {
                    cortege2.setHpFull();
                    updateCortegeAtt(cortege2);
                }
                exp = 0;
                if (fightHelper.get("cortegeExp" + cortegeid2) != null) {
                    exp = fightHelper.get("cortegeExp" + cortegeid2);
                    cortege2.increateCortegeExp(exp);
                    updateCortegeAtt(cortege2);
                }
                if (exp > 0 && CortegeLogic.cortegeUpgrade(cortege2)) {
                    ChatLogic.addPrivateChat(1000, "系统信息", player.getRoleid(), player.getName(), "你的仙宠升级了!与仙宠的默契度增加100.");
                    cortege2.updateCortegeLvl();
                }
                else {
                    cortege2.increateMqd(1);
                    if (cortege2.isPlayerCortege()) {
                        updateCortegeAtt(cortege2);
                    }
                }
                if (cortege2.getSort() != 3 || cortege2.getUpgrade_npc_id() <= 0) {
                    continue;
                }
                try {
                    final int rtn = CortegeLogic.updateTalentEXP(player.getRoleid(), cortege2.getRoleid(), 1);
                    if (rtn != 1) {
                        continue;
                    }
                    ChatLogic.addPrivateChat(1000, "系统信息", player.getRoleid(), player.getName(), "你的金仙" + cortege2.getName() + "的天赋升级了!");
                }
                catch (Exception ex2) {}
            }
            exp = 0;
            if (SanGuoUtil.has_horse && fightHelper.get("horseExp") != null) {
                exp = fightHelper.get("horseExp");
                HorseLogic.increateExp(player.getRoleid(), (int)fightHelper.get("horseId"), exp);
            }
            if (dropbool == 1) {
                final DropBean dropbean = SiteLogic.getSiteDrop(fight.getSite(), player.getRoleid(), player.getSid(), npcid, getNpcLvl(fight));
                if (isWeight && !dropbean.getDescr().equals("")) {
                    if (dropbean.getDescr().indexOf("重不够") == -1) {
                        FightHelperLogic.insertFightDrop(player.getRoleid(), dropbean.getDescr());
                    }
                    else {
                        isWeight = false;
                        FightLogs.addLogs(player, null, null, 31, 0, "", "负重不够，无法获取掉落物品", 0);
                    }
                }
            }
        }
        FightHelperLogic.updateFightLogs(player.getRoleid(), SanGuoUtil.DAY_OF_MONTH, n2);
        final int money = fightHelper.get("money");
        if (money > 0) {
            player.setIncMoney(money * n2);
            TempLogic.clearUserMoneyFS(player.getRoleid());
            FightHelperLogic.insertFightDrop(player.getRoleid(), String.valueOf(money * n2) + "银两");
        }
        User.setUserRole(player.getSid(), player.getAtt(), player.getRoleid());
        updateRoleAtt(player);
        if (fightHelper.get("playerExp") != null) {
            FightLogs.addLogs(player, null, null, 31, 0, "", "本次使用战斗助手共战斗" + (n2 + 1) + "次,获得" + fightHelper.get("playerExp") * (n2 + 1) + "经验，掉落物品请在寺庙方丈处查看", 0);
        }
        if (fightHelper.get("horseExp") != null) {
            FightLogs.addLogs(player, null, null, 31, 0, "", "坐骑获得" + fightHelper.get("horseExp") * (n2 + 1) + "经验", 0);
        }
        if (player.getAtt().getSinew() == 0) {
            FightLogs.addLogs(player, null, null, 31, 0, "", "您的体力值已经耗尽,退出战斗助手模式.", 0);
        }
    }
    
    private static int useFightHelperCount(final FightBase fight, final int npcid, final UserRole ur) {
        if (fight.getAppearYuanshen() == 1) {
            return 0;
        }
        if (FbManager.usermap.containsKey(ur.getId())) {
            return 0;
        }
        if (HDUtil.getActivitysNpcType(npcid) != 0) {
            return 0;
        }
        if (fight.getFightMode() != 0) {
            return 0;
        }
        if (ur.getSinew() <= 0 || ur.getSinew_button() != 0) {
            return 0;
        }
        if (HDUtil.isActivitysNpc(npcid)) {
            return 0;
        }
        if (fight.getSite() == 600) {
            return 0;
        }
        final FightHelperTryBean ftryBean = FightHelperLogic.selectFightTry(ur.getId());
        final int viplvl = VipLogic.getRoleVipLvlByRoleid(ur.getId());
        if (viplvl > 2) {
            if (viplvl == 3) {
                return 5;
            }
            if (viplvl == 4) {
                return 10;
            }
            if (viplvl == 5) {
                return 20;
            }
            if (viplvl == 6) {
                return 40;
            }
            if (viplvl == 7) {
                return 60;
            }
            if (viplvl == 8) {
                return 80;
            }
            return 5;
        }
        else {
            if (viplvl < 3 && ur.getLvl() > 49 && ur.getHyd() > 99 && ftryBean != null && ftryBean.getTryf() == 0) {
                return 10;
            }
            return 1;
        }
    }
    
    private static int getSiteDropMoney(final int site_id) {
        final ArrayList<NPCFailEvent> list = getPKNPCWinEvent(site_id);
        for (final NPCFailEvent e : list) {
            if (e.getEvent_type() == 2) {
                return e.getNum();
            }
        }
        return 0;
    }
    
    private static int getWinMoney(final FightAtt player, final ArrayList<FightAtt> npcs) {
        int npclvl = 0;
        for (int k = 0; k < npcs.size(); ++k) {
            final FightAtt npc = npcs.get(k);
            if (npclvl < npc.getLvl()) {
                npclvl = npc.getLvl();
            }
        }
        int money = Formulary.getWinMoney(player.getLvl(), npclvl);
        if (User.getSex(player.getSid()) == 0) {
            money = SanGuoUtil.floatToint(money * 1.2f);
        }
        money = money - 10 + FightLogic.rd.nextInt(11);
        return money;
    }
    
    private static int[] getFightNpcWinExp(final FightAtt fightatt, final ArrayList<FightAtt> npcs, final String sid) {
        int npclvl = 0;
        NPCBean npcinfo = null;
        final int[] allexp = new int[2];
        if (fightatt.getObjectType() == 1) {
            AccomplishmentLogic.updateAccomplishment(fightatt.getRoleid(), 30, 0, npcs.size());
        }
        for (int k = 0; k < npcs.size(); ++k) {
            final FightAtt npc = npcs.get(k);
            npclvl += npc.getLvl();
            if (fightatt.getObjectType() == 1 && (npcinfo = NPCLogic.getNpcInfo(npc.getRoleid())) != null) {
                SanGuoLogic.increatePlayerKillNpcNum(fightatt.getRoleid(), npcinfo.getBase_npc_id(), 1);
            }
        }
        npclvl /= npcs.size();
        int exp = Formulary.getPlayerWinExp(fightatt.getLvl(), npclvl, SanGuoUtil.floatToint((float)SanGuoLogic.getStandarExp(fightatt.getLvl())), npcs.size());
        if (fightatt.getObjectType() == 1) {
            final VipRoleInfo vip = VipLogic.getUserVipInfo(fightatt.getRoleid());
            if (vip != null && vip.getLevel() >= 4) {
                exp += SanGuoUtil.floatToint(exp * 0.1f);
            }
            allexp[1] = exp;
            float a = User.getUpdateEfficiency(fightatt.getSid());
            int expE = 1;
            final UserRole ur = fightatt.getAtt();
            if (ur.getSinew() > 0 && ur.getSinew_button() == 0) {
                if (ur.getLvl() <= 30) {
                    expE = 2;
                }
                else if (ur.getLvl() <= 70) {
                    expE = 3;
                }
                else if (ur.getLvl() <= 100) {
                    expE = 4;
                }
                else if (ur.getLvl() <= 120) {
                    expE = 5;
                }
                else if (ur.getLvl() <= 140) {
                    expE = 7;
                }
                else if (ur.getLvl() > 140) {
                    expE = 9;
                }
                a += expE;
                if (SanGuoUtil.tlz_add2 || FunctionSettingLogic.getHDStateFromMaster(116)) {
                    a += 3.0f;
                }
                a += HDUtil.fightXG(ur.getSex());
                ur.setSinew(ur.getSinew() - 1);
                if (ur.getSinew() == 0) {
                    if (ur.getToday_use_tld() < 3) {
                        FightLogs.addLogs(fightatt, null, null, 31, 0, "", "您的体力值已经耗尽,战斗经验奖励恢复为正常水平,您可以使用强体丹增加体力值继续以高奖励模式升级.", 0);
                    }
                    else {
                        FightLogs.addLogs(fightatt, null, null, 31, 0, "", "您的体力值已经耗尽,战斗经验奖励恢复为正常水平,明天可以再次到寺庙方丈领取免费体力值奖励.", 0);
                    }
                }
                MTK_Logic.qmj_setrolehp(fightatt);
            }
            else if (ur.getToday_fight_c() < 300) {
                ur.setToday_fight_c(ur.getToday_fight_c() + 1);
                if (ur.getToday_fight_c() >= 300) {
                    FightLogs.addLogs(fightatt, null, null, 31, 0, "", "您今天战斗次数过多,已经进入疲劳状态,继续战斗不会再获得任何收获,请注意休息健康游戏.", 0);
                }
            }
            else {
                a = 0.0f;
            }
            if (exp > 0) {
                exp = SanGuoUtil.floatToint(exp * a);
            }
        }
        else {
            final VipRoleInfo vip = VipLogic.getUserVipInfo(fightatt.getMasterId());
            if (vip != null && vip.getLevel() >= 5) {
                exp += SanGuoUtil.floatToint(exp * 0.1f);
            }
            allexp[1] = exp;
            float a = CortegeLogic.getUpdateEfficiency(fightatt.getMasterId());
            final int cortegelvl = fightatt.getLvl();
            final UserRole m_ur = User.getUserManagerCache(sid).getUserRole();
            if (m_ur.getSinew() > 0 && m_ur.getSinew_button() == 0) {
                a += 3.0f;
                if (cortegelvl >= 51 && cortegelvl <= 100) {
                    ++a;
                }
                if (cortegelvl >= 101) {
                    a += 2.0f;
                }
                if (SanGuoUtil.tlz_add2 || FunctionSettingLogic.getHDStateFromMaster(116)) {
                    a += 3.0f;
                }
                a += HDUtil.fightXG(m_ur.getSex());
                MTK_Logic.qmj_setrolehp(fightatt);
            }
            else if (m_ur.getToday_fight_c() >= 300) {
                a = 0.0f;
            }
            if (exp > 0) {
                exp = SanGuoUtil.floatToint(exp * a);
            }
            else {
                exp = 0;
            }
        }
        allexp[0] = exp;
        return allexp;
    }
    
    private static void dealPlayerPkEnd(final FightBase fight, final boolean isWsfbj) {
        FightAtt player = null;
        final Hashtable players = fight.getPlayers();
        final Enumeration e = players.elements();
        while (e.hasMoreElements()) {
            player = (FightAtt) e.nextElement();
            if (player != null) {
                User.setFightKey(player.getSid(), "");
                final Enumeration en = player.getSkillList();
                while (en.hasMoreElements()) {
                    final SkillCount skill = (SkillCount) en.nextElement();
                    SkillLogic.increateUserSkillUseCount(player.getRoleid(), skill.getId(), skill.getCount());
                }
                int modeid = 0;
                int mymode = 0;
                if (!fight.isForceOver()) {
                    if (player.isFight() && !player.isAlive()) {
                        if (!isWsfbj) {
                            if (!player.isFlee()) {
                                final int exp = getPkLoseExp(player.getPkFlag(), player.getLvl());
                                final int money = SanGuoUtil.floatToint(User.getRoleSilver(player.getRoleid()) * 0.1f);
                                MyGoodsBean goods = Goods_Logic.getMyGoods(player.getRoleid(), 387);
                                boolean ff = true;
                                if (goods == null) {
                                    ff = false;
                                    goods = Goods_Logic.getMyGoods(player.getRoleid(), 78);
                                }
                                if (goods != null && goods.getNum() > 0) {
                                    if (ff) {
                                        Goods_Logic.userAddGoods(player.getRoleid(), 387, -1, 70);
                                    }
                                    else {
                                        Goods_Logic.userAddGoods(player.getRoleid(), 78, -1, 70);
                                    }
                                    String str = "您本次战败会损失" + exp + "经验";
                                    if (money > 0) {
                                        str = String.valueOf(str) + "," + money + "银两";
                                    }
                                    String[] aa = null;
                                    aa = NPCLogic.findRoundNPCmode();
                                    if (aa == null) {
                                        aa = NPCLogic.findRoundNPCmode();
                                    }
                                    try {
                                        aa[0] = aa[0].replaceAll("群", "");
                                        str = String.valueOf(str) + ",危急关头，你使用救命毫毛变身为" + aa[0] + "，逃过一劫使您避免此次损失";
                                        final Session ses = Session.getSession(player.getRoleid());
                                        mymode = User.getUserRole(ses.getSid()).getModeid();
                                        modeid = Integer.valueOf(aa[1]);
                                        User.getUserRole(player.getSid()).setMis_mode(0);
                                        if (SiteLogic.userSiteInfo.get(ses.getRoleid()) != null) {
                                            SiteLogic.userSiteInfo.get(ses.getRoleid()).setModeid(modeid);
                                            SiteLogic.userSiteInfo.get(ses.getRoleid()).setMymode(mymode);
                                        }
                                    }
                                    catch (Exception ex) {}
                                    ChatLogic.addSystemMessage(player.getRoleid(), str);
                                    FightLogs.addLogs(player, null, null, 31, 0, "", str, 0);
                                }
                                else {
                                    if (exp > 0) {
                                        FightLogs.addLogs(player, null, null, 32, -exp, "", "attobject损失了" + exp + "经验", 0);
                                        player.descreateExp(exp);
                                    }
                                    if (money > 0) {
                                        player.setIncMoney(-money);
                                        TempLogic.clearUserMoneyFS(player.getRoleid());
                                        FightLogs.addLogs(player, null, null, 31, 0, "", "attobject损失了" + money + "银两", 0);
                                    }
                                }
                            }
                            if (!User.playerDegrade(player.getSid(), player.getRoleid())) {
                                player.setPlayerDegrade(false);
                                updateRoleAtt(player);
                            }
                            else {
                                player.setPlayerDegrade(true);
                            }
                        }
                        if (User.getLvl(player.getSid()) > 15) {
                            final int[] tpos = { 148, 188 };
                            User.setRolePosition(player.getSid(), tpos);
                            NPCLogic.clearRemoveFightNpc(player.getRoleid());
                            SanGuoLogic.insertRoleSiteLog(player.getRoleid(), 34, User.getUserCurSiteId(player.getSid()), 0);
                            SiteLogic.routeExitSiteUser(player.getRoleid(), User.getUserCurSiteId(player.getSid()));
                            SiteLogic.clearSiteUserShowList(player.getRoleid());
                            SiteLogic.setUserCurSite(player.getSid(), 34);
                            FightLogs.addLogs(player, null, null, 31, 0, "", "attobject回到" + SiteLogic.getSiteInfo(34).getName(), 0);
                            fight.setRtn_act(1437);
                            final Session ses2 = Session.getSession(player.getRoleid());
                            ses2.setAttribute("sendto34", (Object)100);
                        }
                    }
                    else {
                        updateRoleAtt(player);
                    }
                }
                int x = User.getX(player.getSid());
                int y = User.getY(player.getSid());
                final int mis_mode = User.getMisMode(player.getSid());
                if (mymode == 0) {
                    mymode = User.getMyModeid(player.getSid());
                    modeid = User.getModeid(player.getSid());
                }
                User.getUserManagerCache(player.getSid(), player.getRoleid());
                if (mymode > 0) {
                    User.getUserRole(player.getSid()).setModeid(modeid);
                    User.getUserRole(player.getSid()).setMymode(mymode);
                }
                User.getUserRole(player.getSid()).setMis_mode(mis_mode);
                if (x == 0 && y == 0) {
                    final RoleLastLog sitelog = SanGuoDAO.getRoleLastLogs(player.getRoleid());
                    if (sitelog != null) {
                        x = sitelog.getNo_hd_scene_x();
                        y = sitelog.getNo_hd_scene_y();
                    }
                }
                User.getUserRole(player.getSid()).setX(x);
                User.getUserRole(player.getSid()).setY(y);
            }
        }
    }
    
    public static int getPkLoseExp(final int pknum, final int lvl) {
        int loseexp = 0;
        switch (pknum) {
            case 1: {
                loseexp = SanGuoUtil.floatToint(SanGuoLogic.getUpLvlExp(lvl) * 0.05f);
                break;
            }
            case 2: {
                loseexp = SanGuoUtil.floatToint(SanGuoLogic.getUpLvlExp(lvl) * 0.05f);
                break;
            }
            case 3: {
                loseexp = SanGuoUtil.floatToint(SanGuoLogic.getUpLvlExp(lvl) * 0.1f);
                break;
            }
            case 4: {
                loseexp = SanGuoUtil.floatToint(SanGuoLogic.getUpLvlExp(lvl) * 0.15f);
                break;
            }
            case 5: {
                loseexp = SanGuoUtil.floatToint(SanGuoLogic.getUpLvlExp(lvl) * 0.2f);
                break;
            }
            default: {
                loseexp = SanGuoUtil.floatToint(SanGuoLogic.getUpLvlExp(lvl) * 0.05f);
                break;
            }
        }
        return loseexp;
    }
    
    private static void dealPlayerPKEnd_1(final FightBase fight) {
        FightAtt player = null;
        final Hashtable players = fight.getPlayers();
        final Enumeration e = players.elements();
        while (e.hasMoreElements()) {
            player = (FightAtt) e.nextElement();
            if (player != null) {
                User.setFightKey(player.getSid(), "");
                final Enumeration en = player.getSkillList();
                while (en.hasMoreElements()) {
                    final SkillCount skill = (SkillCount) en.nextElement();
                    SkillLogic.increateUserSkillUseCount(player.getRoleid(), skill.getId(), skill.getCount());
                }
                if (!fight.isForceOver()) {
                    if (fight.isArenaPk() || fight.isAct11() || fight.isChiBi() || fight.isJgdyZb() || fight.isJgdyTy() || fight.isJgdyZd() || fight.isPlunder() || fight.isSectPk() || fight.isSectQualifyPk() || fight.isDuel() || fight.isZLFight()) {
                        updateFullRoleAtt(player);
                    }
                    else if (player.isFight()) {
                        updateRoleAtt(player);
                    }
                }
                if (player.isZLRole()) {
                    continue;
                }
                int x = User.getX(player.getSid());
                int y = User.getY(player.getSid());
                int mymode = User.getMyModeid(player.getSid());
                int modeid = User.getModeid(player.getSid());
                final int mis_mode = User.getMisMode(player.getSid());
                final String basename = User.getUserRole(player.getSid()).getBasename();
                if (mymode == 0) {
                    mymode = User.getMyModeid(player.getSid());
                    modeid = User.getModeid(player.getSid());
                }
                User.setUserRole(player.getSid(), player.getAtt(), player.getRoleid());
                if (mymode > 0) {
                    User.getUserRole(player.getSid()).setModeid(modeid);
                    User.getUserRole(player.getSid()).setMymode(mymode);
                }
                User.getUserRole(player.getSid()).setBasename(basename);
                User.getUserRole(player.getSid()).setMis_mode(mis_mode);
                if (x == 0 && y == 0) {
                    final RoleLastLog sitelog = SanGuoDAO.getRoleLastLogs(player.getRoleid());
                    if (sitelog != null) {
                        x = sitelog.getNo_hd_scene_x();
                        y = sitelog.getNo_hd_scene_y();
                    }
                }
                User.getUserRole(player.getSid()).setX(x);
                User.getUserRole(player.getSid()).setY(y);
            }
        }
    }
    
    private static void dealPlayerCPCEnd(final FightBase fight) {
        FightAtt player = null;
        final Hashtable players = fight.getPlayers();
        final Enumeration e = players.elements();
        while (e.hasMoreElements()) {
            player = (FightAtt) e.nextElement();
            if (player != null) {
                User.setFightKey(player.getSid(), "");
            }
        }
    }
    
    private static void dealFailCorteges_PVsNpc(final FightBase fight) {
        FightAtt cortege = null;
        final Hashtable corteges = fight.getCorteges();
        final Enumeration e = corteges.elements();
        while (e.hasMoreElements()) {
            cortege = (FightAtt) e.nextElement();
            if (cortege != null && cortege.isFight() && (!cortege.isAlive() || cortege.isFlee())) {
                final CortegeBean aaa = CortegeLogic.getMyCortege(cortege.getMasterId(), cortege.getRoleid());
                if (aaa != null) {
                    if (aaa.getMqd() >= 20) {
                        cortege.increateMqd(-20);
                    }
                    else {
                        cortege.increateMqd(-aaa.getMqd());
                    }
                }
                else {
                    cortege.increateMqd(-20);
                }
                FightLogs.addLogs(cortege, null, null, 31, 0, "", "您与仙宠默契度减20", 0);
                if (cortege.isPlayerCortege()) {
                    CortegeLogic.updateCortegeAtt(cortege.getRoleid(), cortege.getMp(), 1, cortege.getExp(), cortege.getMqd());
                }
                CortegeLogic.terminateCortegeList(cortege.getMasterId());
            }
        }
    }
    
    private static void dealFailCorteges_PVsP(final FightBase fight, final boolean isWsfbj) {
        FightAtt cortege = null;
        final Hashtable corteges = fight.getCorteges();
        final Enumeration e = corteges.elements();
        while (e.hasMoreElements()) {
            cortege = (FightAtt) e.nextElement();
            if (cortege != null && cortege.isFight() && (!cortege.isAlive() || cortege.isFlee())) {
                if (fight.isArenaPk() || fight.isAct11() || fight.isChiBi() || fight.isSectQualifyPk() || fight.isJgdyZb() || fight.isJgdyTy() || fight.isJgdyZd() || fight.isPlunder() || fight.isSectPk() || fight.isDuel() || fight.isZLFight()) {
                    if (cortege.isPlayerCortege()) {
                        CortegeLogic.updateCortegeAtt(cortege.getRoleid(), cortege.getMaxMp(), cortege.getMaxHp(), cortege.getExp(), cortege.getMqd());
                    }
                }
                else {
                    final CortegeBean aaa = CortegeLogic.getMyCortege(cortege.getMasterId(), cortege.getRoleid());
                    if (!isWsfbj) {
                        if (aaa != null) {
                            if (aaa.getMqd() >= 20) {
                                cortege.increateMqd(-20);
                            }
                            else {
                                cortege.increateMqd(-aaa.getMqd());
                            }
                        }
                        else {
                            cortege.increateMqd(-20);
                        }
                    }
                    CortegeLogic.updateCortegeAtt(cortege.getRoleid(), cortege.getMp(), 1, cortege.getExp(), cortege.getMqd());
                }
                CortegeLogic.terminateCortegeList(cortege.getMasterId());
            }
        }
    }
    
    private static void dealAliveCorteges_PVsP(final FightBase fight) {
        FightAtt cortege = null;
        final Hashtable corteges = fight.getCorteges();
        final Enumeration e = corteges.elements();
        while (e.hasMoreElements()) {
            cortege = (FightAtt) e.nextElement();
            if (cortege != null && cortege.isFight() && cortege.isAlive() && !cortege.isFlee()) {
                final Enumeration en = cortege.getSkillList();
                while (en.hasMoreElements()) {
                    final SkillCount skill = (SkillCount) en.nextElement();
                    SkillLogic.increateCortegeSkillUseCount(cortege.getRoleid(), skill.getId(), skill.getCount());
                }
                try {
                    if (cortege.isHas_change()) {
                        cortege.dealFightEnd();
                    }
                }
                catch (Exception ex) {}
                if (fight.isArenaPk() || fight.isAct11() || fight.isChiBi() || fight.isPlunder() || fight.isJgdyZb() || fight.isJgdyTy() || fight.isJgdyZd() || fight.isSectPk() || fight.isSectQualifyPk() || fight.isDuel() || fight.isZLFight()) {
                    if (cortege.isPlayerCortege()) {
                        cortege.increateMqd(5);
                        CortegeLogic.updateCortegeAtt(cortege.getRoleid(), cortege.getMaxMp(), cortege.getMaxHp(), cortege.getExp(), cortege.getMqd());
                    }
                }
                else {
                    CortegeLogic.updateCortegeAtt(cortege.getRoleid(), cortege.getMp(), cortege.getHp(), cortege.getExp(), cortege.getMqd());
                }
                CortegeLogic.terminateCortegeList(cortege.getMasterId());
            }
        }
    }
    
    private static void playerVsNpc(final PlayerNpcBoutFight fight) {
        final ArrayList<FightQueue> fightqueues = (ArrayList<FightQueue>)fight.getFightqueue();
        final int[] queue = fight.getFightqueueindex();
        final Hashtable players = fight.getPlayers();
        final Hashtable corteges = fight.getCorteges();
        final ArrayList<FightAtt> npclist = (ArrayList<FightAtt>)fight.getNpcs();
        FightAtt att = null;
        FightAtt rec = null;
        int a = 0;
        int b = 0;
        String aa = "";
        boolean br = false;
        ArrayList<int[]> tmpA = new ArrayList<int[]>();
        ArrayList<int[]> tmpB = new ArrayList<int[]>();
        tmpA = new ArrayList<int[]>();
        tmpB = new ArrayList<int[]>();
        final int wgjdcount = 0;
        for (int j = queue.length - 1; j >= 0; --j) {
            final FightQueue queue2 = fightqueues.get(queue[j]);
            if (queue2 != null) {
                if (queue2.getType() == 1) {
                    att = (FightAtt) players.get(queue2.getKey());
                }
                else if (queue2.getType() == 0) {
                    att = npclist.get(queue2.getKey());
                }
                else if (queue2.getType() == 2) {
                    att = (FightAtt) corteges.get(queue2.getKey());
                }
                if (att != null && att.isAlive()) {
                    final int[] hurt = att.getBleedHurtHp();
                    if (hurt[0] > 0) {
                        ++a;
                        b += hurt[0];
                        att.descreateHp(hurt[0], false);
                        if (!att.isAlive()) {
                            if (br) {
                                aa = String.valueOf(aa) + "<br/>";
                            }
                            br = true;
                            aa = String.valueOf(aa) + att.getName() + "被打败";
                        }
                        final int[] tmp = { att.getIndexID(), -hurt[0], 0 };
                        if (att.getObjectSide() == 0) {
                            tmpA.add(tmp);
                        }
                        else {
                            tmpB.add(tmp);
                        }
                    }
                }
            }
        }
        if (att != null && a > 0 && b > 0 && tmpA.size() > 0) {
            FightLogs.addLogs(att, null, tmpA, 9, 0, "流血", "上回流血效果持续伤害" + a + "目标，共伤" + b + "血", 1);
            if (aa.length() > 0) {
                FightLogs.addLogs(att, null, null, 30, att.getIndexID(), "", aa, 1);
            }
        }
        if (att != null && a > 0 && b > 0 && tmpB.size() > 0) {
            FightLogs.addLogs(att, null, tmpB, 9, 0, "流血", "上回流血效果持续伤害" + a + "目标，共伤" + b + "血", 1);
            if (aa.length() > 0) {
                FightLogs.addLogs(att, null, null, 30, att.getIndexID(), "", aa, 1);
            }
        }
        tmpA = new ArrayList<int[]>();
        tmpB = new ArrayList<int[]>();
        for (int j = queue.length - 1; j >= 0; --j) {
            final FightQueue queue2 = fightqueues.get(queue[j]);
            if (queue2 != null) {
                if (queue2.getType() == 1) {
                    att = (FightAtt) players.get(queue2.getKey());
                }
                else if (queue2.getType() == 0) {
                    att = npclist.get(queue2.getKey());
                }
                else if (queue2.getType() == 2) {
                    att = (FightAtt) corteges.get(queue2.getKey());
                }
                if (att != null && att.isAlive()) {
                    final int[] hurt = att.getWgjdHurtHp();
                    if (hurt[0] > 0) {
                        ++a;
                        b += hurt[0];
                        att.descreateHp(SanGuoUtil.floatToint(hurt[0] * 0.75f), false);
                        att.newWgjdskill();
                        att.setWgjd(SanGuoUtil.floatToint(hurt[0] * 0.75f), hurt[1] - 1);
                        if (!att.isAlive()) {
                            if (br) {
                                aa = String.valueOf(aa) + "<br/>";
                            }
                            br = true;
                            aa = String.valueOf(aa) + att.getName() + "被打败";
                        }
                        final int[] tmp = { att.getIndexID(), -SanGuoUtil.floatToint(hurt[0] * 0.75f), 0 };
                        if (att.getObjectSide() == 0) {
                            tmpA.add(tmp);
                        }
                        else {
                            tmpB.add(tmp);
                        }
                    }
                }
            }
        }
        if (att != null && a > 0 && b > 0 && tmpA.size() > 0) {
            FightLogs.addLogs(att, null, tmpA, 9, 0, "中毒伤害", "上回合毒效果持续伤害" + a + "目标，共伤" + b + "血", 1);
            if (aa.length() > 0) {
                FightLogs.addLogs(att, null, null, 30, att.getIndexID(), "", aa, 1);
            }
        }
        if (att != null && a > 0 && b > 0 && tmpB.size() > 0) {
            FightLogs.addLogs(att, null, tmpB, 9, 0, "中毒伤害", "上回合毒效果持续伤害" + a + "目标，共伤" + b + "血", 1);
            if (aa.length() > 0) {
                FightLogs.addLogs(att, null, null, 30, att.getIndexID(), "", aa, 1);
            }
        }
        aa = "";
        int htmd_hurt = 0;
        tmpA = new ArrayList<int[]>();
        for (int i = queue.length - 1; i >= 0; --i) {
            final FightQueue queue3 = fightqueues.get(queue[i]);
            if (queue3 != null) {
                if (queue3.getType() == 1) {
                    att = (FightAtt) players.get(queue3.getKey());
                }
                else if (queue3.getType() == 0) {
                    att = npclist.get(queue3.getKey());
                }
                else if (queue3.getType() == 2) {
                    att = (FightAtt) corteges.get(queue3.getKey());
                }
                int k = 0;
                tmpA = new ArrayList<int[]>();
                FightAtt rec2 = null;
                int count = 0;
                if (!att.isAlive()) {
                    att.setIskill(false);
                }
                HtmdSkillBean htmdSkill = null;
                if (att != null && att.isAlive() && (htmdSkill = att.getHtmdSkillStart()) != null && att.isIskill()) {
                    for (int mm = queue.length - 1; mm >= 0; --mm) {
                        final FightQueue queue4 = fightqueues.get(queue[mm]);
                        if (queue4 != null && ((att.getObjectType() == 0 && (queue4.getType() == 1 || queue4.getType() == 2)) || ((att.getObjectType() == 1 || att.getObjectType() == 2) && queue4.getType() == 0))) {
                            if (queue4.getType() == 1) {
                                rec = (FightAtt) players.get(queue4.getKey());
                            }
                            else if (queue4.getType() == 0) {
                                rec = npclist.get(queue4.getKey());
                            }
                            else if (queue4.getType() == 2) {
                                rec = (FightAtt) corteges.get(queue4.getKey());
                            }
                            final float hurt2 = getWoodAttack(att, rec);
                            int mainhurt = htmdSkill.getMain_subject_hurt_value();
                            int otherhurt = htmdSkill.getOther_subject_hurt_value();
                            if (rec != null && rec.isAlive()) {
                                if (rec.isHtmd_main_subject() && rec.getIndexID() == htmdSkill.getMain_subject() && rec.getObjectType() == htmdSkill.getMain_subject_type()) {
                                    if (hurt2 != 0.0f) {
                                        mainhurt *= (int)(hurt2 + 1.0f);
                                    }
                                    if (att.getMoshang() > 0.0f) {
                                        mainhurt = SanGuoUtil.floatToint(mainhurt * (1.0f + att.getMoshang()));
                                    }
                                    htmd_hurt += mainhurt;
                                    if (att.isYongbing() && rec.isYuanshe()) {
                                        mainhurt = 1;
                                    }
                                    rec.descreateHp(mainhurt, true);
                                    rec.setHtmd_main_subject(false);
                                }
                                else {
                                    if (count >= 3) {
                                        continue;
                                    }
                                    ++count;
                                    if (hurt2 != 0.0f) {
                                        otherhurt *= (int)(hurt2 + 1.0f);
                                    }
                                    if (att.getMoshang() > 0.0f) {
                                        otherhurt = SanGuoUtil.floatToint(otherhurt * (1.0f + att.getMoshang()));
                                    }
                                    htmd_hurt += otherhurt;
                                    if (att.isYongbing() && rec.isYuanshe()) {
                                        otherhurt = 1;
                                    }
                                    rec.descreateHp(otherhurt, true);
                                }
                                if (!rec.isAlive()) {
                                    if (br) {
                                        aa = String.valueOf(aa) + "<br/>";
                                    }
                                    br = true;
                                    aa = String.valueOf(aa) + rec.getName() + "被打败";
                                }
                                if (rec.getIndexID() == htmdSkill.getMain_subject() && rec.getObjectType() == htmdSkill.getMain_subject_type()) {
                                    rec2 = rec;
                                    final int[] tmp2 = { rec.getIndexID(), 0, -mainhurt, 0 };
                                    tmpA.add(tmp2);
                                }
                                else {
                                    final int[] tmp2 = { rec.getIndexID(), 0, -otherhurt, 0 };
                                    tmpA.add(tmp2);
                                }
                            }
                            if (++k == 4) {
                                break;
                            }
                        }
                    }
                    if (htmd_hurt > 0) {
                        FightLogs.addLogs(att, rec, tmpA, 10, 0, "", "attobject石破惊天法术引爆，造成" + htmd_hurt + "伤害", 1);
                    }
                    htmd_hurt = 0;
                    if (aa.length() > 0) {
                        FightLogs.addLogs(att, null, null, 30, rec.getIndexID(), "", aa, 1);
                    }
                }
            }
        }
        tmpA = new ArrayList<int[]>();
        tmpB = new ArrayList<int[]>();
        aa = "";
        int allhurt = 0;
        for (int l = queue.length - 1; l >= 0; --l) {
            final FightQueue queue5 = fightqueues.get(queue[l]);
            if (queue5 != null) {
                if (queue5.getType() == 1) {
                    att = (FightAtt) players.get(queue5.getKey());
                }
                else if (queue5.getType() == 0) {
                    att = npclist.get(queue5.getKey());
                }
                else if (queue5.getType() == 2) {
                    att = (FightAtt) corteges.get(queue5.getKey());
                }
                if (att != null && att.isAlive() && (att.isLock() || att.isLuan())) {
                    final int hurt3 = SanGuoUtil.floatToint(att.getXshurt());
                    if (hurt3 > 0) {
                        allhurt += hurt3;
                        att.descreateHp(hurt3, false);
                        if (!att.isAlive()) {
                            if (br) {
                                aa = String.valueOf(aa) + "<br/>";
                            }
                            br = true;
                            aa = String.valueOf(aa) + att.getName() + "被打败";
                        }
                        final int[] tmp3 = { att.getIndexID(), -hurt3, 0 };
                        if (att.getObjectSide() == 0) {
                            tmpA.add(tmp3);
                        }
                        else {
                            tmpB.add(tmp3);
                        }
                    }
                }
            }
        }
        if (att != null && tmpA.size() > 0) {
            FightLogs.addLogs(att, null, tmpA, 9, 0, "仙伤", "仙伤伤害" + allhurt + "血", 1);
            if (aa.length() > 0) {
                FightLogs.addLogs(att, null, null, 30, att.getIndexID(), "", aa, 1);
            }
        }
        if (att != null && tmpB.size() > 0) {
            FightLogs.addLogs(att, null, tmpB, 9, 0, "仙伤", "仙伤伤害" + allhurt + "血", 1);
            if (aa.length() > 0) {
                FightLogs.addLogs(att, null, null, 30, att.getIndexID(), "", aa, 1);
            }
        }
        tmpA = new ArrayList<int[]>();
        for (int l = queue.length - 1; l >= 0; --l) {
            final FightQueue queue5 = fightqueues.get(queue[l]);
            if (queue5 != null && queue5.getType() == 2) {
                att = (FightAtt) corteges.get(queue5.getKey());
                if (att != null && att.isAlive() && att.getZhiliao() > 0.0f) {
                    rec = getLowestHP_Player(att);
                    if (rec != null) {
                        int addhp = SanGuoUtil.floatToint(att.getZhiliao() * rec.getMaxHp());
                        if (addhp == 0) {
                            addhp = 1;
                        }
                        rec.increateHp(addhp);
                        final int[] tmp3 = { rec.getIndexID(), addhp, 0 };
                        tmpA.add(tmp3);
                        if (tmpA.size() > 0) {
                            FightLogs.addLogs(att, rec, tmpA, 3, 0, "治疗", "治疗" + addhp + "血", 1);
                        }
                    }
                }
            }
        }
        for (int m = queue.length - 1; m >= 0; --m) {
            final FightQueue fightqueue = fightqueues.get(queue[m]);
            if (fightqueue != null) {
                if (fightqueue.getType() == 1) {
                    att = (FightAtt) players.get(fightqueue.getKey());
                    if (att.getAttObjectType() == 2) {
                        final int changecid = fight.getChange_oldcid(att.getAttObject());
                        if (changecid != 0) {
                            att.setAttObject(changecid);
                        }
                    }
                    if (att != null && att.isAlive()) {
                        playerVsplayerRaoLuan(att);
                        if (att.getAttObjectType() == 0) {
                            rec = npclist.get(att.getAttObject());
                            if (rec.isAlive()) {
                                attack(att, rec);
                            }
                            else {
                                for (int k2 = 0; k2 < npclist.size(); ++k2) {
                                    rec = npclist.get(k2);
                                    if (rec.isAlive() && rec.isFight()) {
                                        attack(att, rec);
                                        break;
                                    }
                                }
                            }
                        }
                        else if (att.getAttObjectType() == 1) {
                            rec = (FightAtt) players.get(att.getAttObject());
                            if (att.getAttType() != 1) {
                                attack(att, rec);
                            }
                            else {
                                boolean h = false;
                                final Enumeration e = corteges.elements();
                                while (e.hasMoreElements()) {
                                    rec = (FightAtt) e.nextElement();
                                    if (rec.isAlive() && !rec.isFlee()) {
                                        att.setAttObjectType(rec.getObjectType());
                                        att.setAttObject(rec.getRoleid());
                                        attack(att, rec);
                                        h = true;
                                        break;
                                    }
                                }
                                if (!h) {
                                    for (int k3 = 0; k3 < npclist.size(); ++k3) {
                                        rec = npclist.get(k3);
                                        if (rec.isAlive() && rec.isFight()) {
                                            att.setAttObjectType(rec.getObjectType());
                                            att.setAttObject(rec.getIndexID());
                                            attack(att, rec);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        else if (att.getAttObjectType() == 2) {
                            rec = (FightAtt) corteges.get(att.getAttObject());
                            if (att.getAttType() != 1) {
                                attack(att, rec);
                            }
                            else if (rec != null && rec.isAlive() && !rec.isFlee()) {
                                attack(att, rec);
                            }
                            else {
                                boolean h = false;
                                final Enumeration e = corteges.elements();
                                while (e.hasMoreElements()) {
                                    rec = (FightAtt) e.nextElement();
                                    if (rec.isAlive() && !rec.isFlee()) {
                                        att.setAttObjectType(rec.getObjectType());
                                        att.setAttObject(rec.getRoleid());
                                        attack(att, rec);
                                        h = true;
                                        break;
                                    }
                                }
                                if (!h) {
                                    for (int k3 = 0; k3 < npclist.size(); ++k3) {
                                        rec = npclist.get(k3);
                                        if (rec.isAlive() && rec.isFight()) {
                                            att.setAttObjectType(rec.getObjectType());
                                            att.setAttObject(rec.getIndexID());
                                            attack(att, rec);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    att = null;
                    rec = null;
                }
                else if (fightqueue.getType() == 0) {
                    att = npclist.get(fightqueue.getKey());
                    if (att.getAttObjectType() == 2) {
                        final int changecid = fight.getChange_oldcid(att.getAttObject());
                        if (changecid != 0) {
                            att.setAttObject(changecid);
                        }
                    }
                    if (att != null && att.isAlive() && att.isFight()) {
                        playerVsNpcRaoLuan(att);
                        if (att.getAttObjectType() == 1) {
                            rec = (FightAtt) players.get(att.getAttObject());
                            if (rec.isAlive() && !rec.isFlee()) {
                                attack(att, rec);
                            }
                            else {
                                final Enumeration e2 = players.elements();
                                while (e2.hasMoreElements()) {
                                    rec = (FightAtt) e2.nextElement();
                                    if (rec.isAlive() && !rec.isFlee()) {
                                        attack(att, rec);
                                        break;
                                    }
                                }
                            }
                        }
                        else if (att.getAttObjectType() == 2) {
                            rec = (FightAtt) corteges.get(att.getAttObject());
                            if (rec != null && rec.isAlive() && !rec.isFlee()) {
                                attack(att, rec);
                            }
                            else {
                                boolean h = false;
                                Enumeration e = corteges.elements();
                                while (e.hasMoreElements()) {
                                    rec = (FightAtt) e.nextElement();
                                    if (rec.isAlive() && !rec.isFlee()) {
                                        att.setAttObjectType(rec.getObjectType());
                                        att.setAttObject(rec.getRoleid());
                                        attack(att, rec);
                                        h = true;
                                        break;
                                    }
                                }
                                if (!h) {
                                    e = players.elements();
                                    while (e.hasMoreElements()) {
                                        rec = (FightAtt) e.nextElement();
                                        if (rec.isAlive() && !rec.isFlee()) {
                                            att.setAttObjectType(rec.getObjectType());
                                            att.setAttObject(rec.getRoleid());
                                            attack(att, rec);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        else if (att.getAttObjectType() == 0) {
                            rec = npclist.get(att.getAttObject());
                            if (rec.isAlive() && rec.getAttObject() != att.getAttObject()) {
                                attack(att, rec);
                            }
                            else {
                                boolean h = false;
                                for (int k3 = 0; k3 < npclist.size(); ++k3) {
                                    rec = npclist.get(k3);
                                    if (rec.isAlive() && rec.isFight() && rec.getAttObject() != att.getAttObject()) {
                                        attack(att, rec);
                                        h = true;
                                        break;
                                    }
                                }
                                if (!h) {
                                    final Enumeration e = corteges.elements();
                                    while (e.hasMoreElements()) {
                                        rec = (FightAtt) e.nextElement();
                                        if (rec.isAlive() && !rec.isFlee()) {
                                            att.setAttObjectType(rec.getObjectType());
                                            att.setAttObject(rec.getRoleid());
                                            attack(att, rec);
                                            h = true;
                                            break;
                                        }
                                    }
                                }
                                if (!h) {
                                    final Enumeration e = players.elements();
                                    while (e.hasMoreElements()) {
                                        rec = (FightAtt) e.nextElement();
                                        if (rec.isAlive() && !rec.isFlee()) {
                                            att.setAttObjectType(rec.getObjectType());
                                            att.setAttObject(rec.getRoleid());
                                            attack(att, rec);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    att = null;
                    rec = null;
                }
                else if (fightqueue.getType() == 2) {
                    att = (FightAtt) corteges.get(fightqueue.getKey());
                    if (att.getAttObjectType() == 2) {
                        final int changecid = fight.getChange_oldcid(att.getAttObject());
                        if (changecid != 0) {
                            att.setAttObject(changecid);
                        }
                    }
                    if (att != null && att.isAlive()) {
                        playerVsplayerRaoLuan(att);
                        if (att.getAttObjectType() == 0) {
                        	if(att.getAttObject()>npclist.size()) {
                        		 System.out.println("role_id:"+att.getRoleid());
                        	}else {
                        		rec = npclist.get(att.getAttObject());
                        	}
                            if (rec.isAlive()) {
                                attack(att, rec);
                            }
                            else {
                                for (int k2 = 0; k2 < npclist.size(); ++k2) {
                                    rec = npclist.get(k2);
                                    if (rec.isAlive() && rec.isFight()) {
                                        attack(att, rec);
                                        break;
                                    }
                                }
                            }
                        }
                        else if (att.getAttObjectType() == 1) {
                            rec = (FightAtt) players.get(att.getAttObject());
                            if (att.getAttType() != 1) {
                                attack(att, rec);
                            }
                            else if (rec != null && rec.isAlive() && !rec.isFlee()) {
                                attack(att, rec);
                            }
                            else {
                                boolean h = false;
                                final Enumeration e = corteges.elements();
                                while (e.hasMoreElements()) {
                                    rec = (FightAtt) e.nextElement();
                                    if (rec.isAlive() && !rec.isFlee() && rec.getAttObject() != att.getAttObject()) {
                                        att.setAttObjectType(rec.getObjectType());
                                        att.setAttObject(rec.getRoleid());
                                        attack(att, rec);
                                        h = true;
                                        break;
                                    }
                                }
                                if (!h) {
                                    for (int k3 = 0; k3 < npclist.size(); ++k3) {
                                        rec = npclist.get(k3);
                                        if (rec.isAlive() && rec.isFight()) {
                                            att.setAttObjectType(rec.getObjectType());
                                            att.setAttObject(rec.getIndexID());
                                            attack(att, rec);
                                            h = true;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        else if (att.getAttObjectType() == 2) {
                            rec = (FightAtt) corteges.get(att.getAttObject());
                            if (att.getAttType() != 1) {
                                attack(att, rec);
                            }
                            else {
                                rec = (FightAtt) corteges.get(att.getAttObject());
                                if (rec != null && rec.isAlive() && !rec.isFlee() && rec.getAttObject() != att.getAttObject()) {
                                    attack(att, rec);
                                }
                                else {
                                    boolean h = false;
                                    Enumeration e = corteges.elements();
                                    while (e.hasMoreElements()) {
                                        rec = (FightAtt) e.nextElement();
                                        if (rec.isAlive() && !rec.isFlee() && rec.getAttObject() != att.getAttObject()) {
                                            att.setAttObjectType(rec.getObjectType());
                                            att.setAttObject(rec.getRoleid());
                                            attack(att, rec);
                                            h = true;
                                            break;
                                        }
                                    }
                                    if (!h) {
                                        e = players.elements();
                                        while (e.hasMoreElements()) {
                                            rec = (FightAtt) e.nextElement();
                                            if (rec.isAlive() && !rec.isFlee()) {
                                                att.setAttObjectType(rec.getObjectType());
                                                att.setAttObject(rec.getRoleid());
                                                attack(att, rec);
                                                h = true;
                                                break;
                                            }
                                        }
                                    }
                                    if (!h) {
                                        for (int k3 = 0; k3 < npclist.size(); ++k3) {
                                            rec = npclist.get(k3);
                                            if (rec.isAlive() && rec.isFight()) {
                                                att.setAttObjectType(rec.getObjectType());
                                                att.setAttObject(rec.getIndexID());
                                                attack(att, rec);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    att = null;
                    rec = null;
                }
            }
        }
        for (int l = queue.length - 1; l >= 0; --l) {
            final FightQueue queue5 = fightqueues.get(queue[l]);
            if (queue5 != null && queue5.getType() == 2) {
                att = (FightAtt) corteges.get(queue5.getKey());
                if (att != null && !att.isAlive() && att.getRelive() > 0.0f) {
                    int addhp = SanGuoUtil.floatToint(att.getMaxHp() * att.getRelive());
                    if (addhp == 0) {
                        addhp = 1;
                    }
                    att.clearAllSkillType();
                    att.increateHp(addhp);
                    final int[] tmp3 = { att.getIndexID(), addhp, 0 };
                    tmpA.add(tmp3);
                    if (tmpA.size() > 0) {
                        FightLogs.addLogs(att, att, tmpA, 3, 0, "", "复活恢复" + addhp + "血", 1);
                    }
                }
            }
        }
    }
    
    private static void cortegeVsCortege(final FightBase fight) {
        final ArrayList<FightQueue> fightqueues = (ArrayList<FightQueue>)fight.getFightqueue();
        final int[] queue = fight.getFightqueueindex();
        final Hashtable corteges = fight.getCorteges();
        FightAtt att = null;
        FightAtt rec = null;
        for (int i = queue.length - 1; i >= 0; --i) {
            final FightQueue fightqueue = fightqueues.get(queue[i]);
            if (fightqueue != null) {
                if (fightqueue.getType() == 2) {
                    att = (FightAtt) corteges.get(fightqueue.getKey());
                }
                if (att != null && att.isAlive()) {
                    if (att.getAttObjectType() == 2) {
                        rec = (FightAtt) corteges.get(att.getAttObject());
                        if (rec != null && rec.isAlive()) {
                            attack(att, rec);
                        }
                    }
                    else {
                        attack(att, null);
                    }
                }
                att = null;
                rec = null;
            }
        }
    }
    
    private static void playerVsPlayer(final FightBase fight) {
        final ArrayList<FightQueue> fightqueues = (ArrayList<FightQueue>)fight.getFightqueue();
        final int[] queue = fight.getFightqueueindex();
        final Hashtable players = fight.getPlayers();
        final Hashtable corteges = fight.getCorteges();
        FightAtt att = null;
        FightAtt rec = null;
        int a = 0;
        int b = 0;
        String aa = "";
        boolean br = false;
        ArrayList<int[]> tmpA = new ArrayList<int[]>();
        ArrayList<int[]> tmpB = new ArrayList<int[]>();
        tmpA = new ArrayList<int[]>();
        tmpB = new ArrayList<int[]>();
        for (int j = queue.length - 1; j >= 0; --j) {
            final FightQueue queue2 = fightqueues.get(queue[j]);
            if (queue2 != null) {
                if (queue2.getType() == 1) {
                    att = (FightAtt) players.get(queue2.getKey());
                }
                else if (queue2.getType() == 2) {
                    att = (FightAtt) corteges.get(queue2.getKey());
                }
                if (att != null && att.isAlive()) {
                    final int[] hurt = att.getBleedHurtHp();
                    if (hurt[0] > 0) {
                        ++a;
                        b += hurt[0];
                        att.descreateHp(hurt[0], false);
                        if (!att.isAlive()) {
                            if (br) {
                                aa = String.valueOf(aa) + "<br/>";
                            }
                            br = true;
                            aa = String.valueOf(aa) + att.getName() + "被打败";
                        }
                        final int[] tmp = { att.getIndexID(), -hurt[0], 0 };
                        if (att.getObjectSide() == 0) {
                            tmpA.add(tmp);
                        }
                        else {
                            tmpB.add(tmp);
                        }
                    }
                }
            }
        }
        if (att != null && a > 0 && b > 0 && tmpA.size() > 0) {
            FightLogs.addLogs(att, null, tmpA, 9, 0, "流血", "上回流血效果持续伤害" + a + "目标，共伤" + b + "血", 1);
            if (aa.length() > 0) {
                FightLogs.addLogs(att, null, null, 30, att.getIndexID(), "", aa, 1);
            }
        }
        if (att != null && a > 0 && b > 0 && tmpB.size() > 0) {
            FightLogs.addLogs(att, null, tmpB, 9, 0, "流血", "上回流血效果持续伤害" + a + "目标，共伤" + b + "血", 1);
            if (aa.length() > 0) {
                FightLogs.addLogs(att, null, null, 30, att.getIndexID(), "", aa, 1);
            }
        }
        tmpA = new ArrayList<int[]>();
        tmpB = new ArrayList<int[]>();
        final int wgjdcount = 0;
        for (int i = queue.length - 1; i >= 0; --i) {
            final FightQueue queue3 = fightqueues.get(queue[i]);
            if (queue3 != null) {
                if (queue3.getType() == 1) {
                    att = (FightAtt) players.get(queue3.getKey());
                }
                else if (queue3.getType() == 2) {
                    att = (FightAtt) corteges.get(queue3.getKey());
                }
                if (att != null && att.isAlive()) {
                    final int[] hurt2 = att.getWgjdHurtHp();
                    if (hurt2[0] > 0) {
                        ++a;
                        b += hurt2[0];
                        att.descreateHp(SanGuoUtil.floatToint(hurt2[0] * 0.75f), false);
                        att.newWgjdskill();
                        att.setWgjd(SanGuoUtil.floatToint(hurt2[0] * 0.75f), hurt2[1] - 1);
                        if (!att.isAlive()) {
                            if (br) {
                                aa = String.valueOf(aa) + "<br/>";
                            }
                            br = true;
                            aa = String.valueOf(aa) + att.getName() + "被打败";
                        }
                        final int[] tmp2 = { att.getIndexID(), -SanGuoUtil.floatToint(hurt2[0] * 0.75f), 0 };
                        if (att.getObjectSide() == 0) {
                            tmpA.add(tmp2);
                        }
                        else {
                            tmpB.add(tmp2);
                        }
                    }
                }
            }
        }
        if (att != null && a > 0 && b > 0 && tmpA.size() > 0) {
            FightLogs.addLogs(att, null, tmpA, 9, 0, "", "上回合毒效果持续伤害" + a + "目标，共伤" + b + "血", 1);
            if (aa.length() > 0) {
                FightLogs.addLogs(att, null, null, 30, att.getIndexID(), "", aa, 1);
            }
        }
        if (att != null && a > 0 && b > 0 && tmpB.size() > 0) {
            FightLogs.addLogs(att, null, tmpB, 9, 0, "", "上回合毒效果持续伤害" + a + "目标，共伤" + b + "血", 1);
            if (aa.length() > 0) {
                FightLogs.addLogs(att, null, null, 30, att.getIndexID(), "", aa, 1);
            }
        }
        aa = "";
        int htmd_hurt = 0;
        tmpA = new ArrayList<int[]>();
        for (int k = queue.length - 1; k >= 0; --k) {
            final FightQueue queue4 = fightqueues.get(queue[k]);
            if (queue4 != null) {
                if (queue4.getType() == 1) {
                    att = (FightAtt) players.get(queue4.getKey());
                }
                else if (queue4.getType() == 2) {
                    att = (FightAtt) corteges.get(queue4.getKey());
                }
                FightAtt rec2 = null;
                HtmdSkillBean htmdSkill = null;
                if (att != null && att.isAlive() && (htmdSkill = att.getHtmdSkillStart()) != null) {
                    for (int mm = queue.length - 1; mm >= 0; --mm) {
                        final FightQueue queue5 = fightqueues.get(queue[mm]);
                        if (queue5 != null) {
                            if (queue5.getType() == 1) {
                                rec = (FightAtt) players.get(queue5.getKey());
                            }
                            else if (queue5.getType() == 2) {
                                rec = (FightAtt) corteges.get(queue5.getKey());
                            }
                            final float hurt3 = getWoodAttack(att, rec);
                            int hurtValue = 0;
                            int mainhurt = htmdSkill.getMain_subject_hurt_value();
                            int otherhurt = htmdSkill.getOther_subject_hurt_value();
                            if (rec != null && rec.isAlive() && rec.getObjectSide() != att.getObjectSide()) {
                                if (rec.getIndexID() == htmdSkill.getMain_subject() && rec.getObjectType() == htmdSkill.getMain_subject_type()) {
                                    if (rec.getKll() > 0.0f) {
                                        if (att.getMoshang() > 0.0f) {
                                            mainhurt = SanGuoUtil.floatToint(mainhurt * (1.0f + att.getMoshang()));
                                        }
                                        float kll = 0.0f;
                                        kll = rec.getKll();
                                        if (kll > 0.0f) {
                                            hurtValue = SanGuoUtil.floatToint((1.0f - kll) * mainhurt);
                                        }
                                        if (hurt3 != 0.0f) {
                                            hurtValue *= (int)(hurt3 + 1.0f);
                                        }
                                        htmd_hurt += hurtValue;
                                        rec.descreateHp(hurtValue, true);
                                    }
                                    else {
                                        if (att.getMoshang() > 0.0f) {
                                            mainhurt = SanGuoUtil.floatToint(mainhurt * (1.0f + att.getMoshang()));
                                        }
                                        if (hurt3 != 0.0f) {
                                            mainhurt *= (int)(hurt3 + 1.0f);
                                        }
                                        htmd_hurt += mainhurt;
                                        rec.descreateHp(mainhurt, true);
                                    }
                                    rec.setHtmd_main_subject(false);
                                }
                                else if (rec.getKll() > 0.0f) {
                                    if (att.getMoshang() > 0.0f) {
                                        otherhurt = SanGuoUtil.floatToint(otherhurt * (1.0f + att.getMoshang()));
                                    }
                                    float kll = 0.0f;
                                    kll = rec.getKll();
                                    if (kll > 0.0f) {
                                        hurtValue = SanGuoUtil.floatToint((1.0f - kll) * otherhurt);
                                    }
                                    if (hurt3 != 0.0f) {
                                        hurtValue *= (int)(hurt3 + 1.0f);
                                    }
                                    rec.descreateHp(hurtValue, true);
                                }
                                else {
                                    if (att.getMoshang() > 0.0f) {
                                        otherhurt = SanGuoUtil.floatToint(otherhurt * (1.0f + att.getMoshang()));
                                    }
                                    if (hurt3 != 0.0f) {
                                        otherhurt *= (int)(hurt3 + 1.0f);
                                    }
                                    htmd_hurt += otherhurt;
                                    rec.descreateHp(otherhurt, true);
                                }
                                if (!rec.isAlive()) {
                                    if (br) {
                                        aa = String.valueOf(aa) + "<br/>";
                                    }
                                    br = true;
                                    aa = String.valueOf(aa) + rec.getName() + "被打败";
                                }
                                if (rec.getRoleid() == htmdSkill.getMain_subject() && rec.getObjectType() == htmdSkill.getMain_subject_type()) {
                                    int[] tmp3;
                                    if (rec.getKll() > 0.0f) {
                                        tmp3 = new int[] { rec.getIndexID(), 0, -hurtValue, 0 };
                                    }
                                    else {
                                        tmp3 = new int[] { rec.getIndexID(), 0, -mainhurt, 0 };
                                    }
                                    tmpA.add(tmp3);
                                    rec2 = rec;
                                }
                                else {
                                    int[] tmp3;
                                    if (rec.getKll() > 0.0f) {
                                        tmp3 = new int[] { rec.getIndexID(), 0, -hurtValue, 0 };
                                    }
                                    else {
                                        tmp3 = new int[] { rec.getIndexID(), 0, -otherhurt, 0 };
                                    }
                                    tmpA.add(tmp3);
                                }
                            }
                        }
                    }
                    if (htmd_hurt > 0) {
                        FightLogs.addLogs(att, rec2, tmpA, 10, 0, "", "attobject石破惊天法术引爆，造成" + htmd_hurt + "伤害", 1);
                    }
                    htmd_hurt = 0;
                    if (aa.length() > 0) {
                        FightLogs.addLogs(att, null, null, 30, rec2.getIndexID(), "", aa, 1);
                    }
                }
            }
        }
        aa = "";
        tmpA = new ArrayList<int[]>();
        tmpB = new ArrayList<int[]>();
        int allhurt = 0;
        for (int l = queue.length - 1; l >= 0; --l) {
            final FightQueue queue6 = fightqueues.get(queue[l]);
            if (queue6 != null) {
                if (queue6.getType() == 1) {
                    att = (FightAtt) players.get(queue6.getKey());
                }
                else if (queue6.getType() == 2) {
                    att = (FightAtt) corteges.get(queue6.getKey());
                }
                if (att != null && att.isAlive() && (att.isLock() || att.isLuan())) {
                    final int hurt4 = SanGuoUtil.floatToint(att.getXshurt());
                    if (hurt4 > 0) {
                        allhurt += hurt4;
                        att.descreateHp(hurt4, false);
                        if (!att.isAlive()) {
                            if (br) {
                                aa = String.valueOf(aa) + "<br/>";
                            }
                            br = true;
                            aa = String.valueOf(aa) + att.getName() + "被打败";
                        }
                        final int[] tmp4 = { att.getIndexID(), -hurt4, 0 };
                        if (att.getObjectSide() == 0) {
                            tmpA.add(tmp4);
                        }
                        else {
                            tmpB.add(tmp4);
                        }
                    }
                }
            }
        }
        if (att != null && tmpA.size() > 0) {
            FightLogs.addLogs(att, null, tmpA, 9, 0, "仙伤", "仙伤伤害" + allhurt + "血", 1);
            if (aa.length() > 0) {
                FightLogs.addLogs(att, null, null, 30, att.getIndexID(), "", aa, 1);
            }
        }
        if (att != null && tmpB.size() > 0) {
            FightLogs.addLogs(att, null, tmpB, 9, 0, "仙伤", "仙伤伤害" + allhurt + "血", 1);
            if (aa.length() > 0) {
                FightLogs.addLogs(att, null, null, 30, att.getIndexID(), "", aa, 1);
            }
        }
        for (int l = queue.length - 1; l >= 0; --l) {
            tmpA = new ArrayList<int[]>();
            final FightQueue queue6 = fightqueues.get(queue[l]);
            if (queue6 != null && queue6.getType() == 2) {
                att = (FightAtt) corteges.get(queue6.getKey());
                if (att != null && att.isAlive() && att.getZhiliao() > 0.0f) {
                    rec = getLowestHP_Player(att);
                    if (rec != null) {
                        int addhp = SanGuoUtil.floatToint(att.getZhiliao() * rec.getMaxHp());
                        if (addhp == 0) {
                            addhp = 1;
                        }
                        rec.increateHp(addhp);
                        final int[] tmp4 = { rec.getIndexID(), addhp, 0 };
                        tmpA.add(tmp4);
                        if (tmpA.size() > 0) {
                            FightLogs.addLogs(att, rec, tmpA, 3, 0, "治疗", "治疗" + addhp + "血", 1);
                        }
                    }
                }
            }
        }
        for (int m = queue.length - 1; m >= 0; --m) {
            final FightQueue fightqueue = fightqueues.get(queue[m]);
            if (fightqueue != null) {
                if (fightqueue.getType() == 1) {
                    att = (FightAtt) players.get(fightqueue.getKey());
                }
                else if (fightqueue.getType() == 2) {
                    att = (FightAtt) corteges.get(fightqueue.getKey());
                }
                if (att != null && att.isAlive()) {
                    if (att.getAttObjectType() == 2) {
                        final int changecid = fight.getChange_oldcid(att.getAttObject());
                        if (changecid != 0) {
                            att.setAttObject(changecid);
                        }
                    }
                    playerVsplayerRaoLuan(att);
                    if (att.getAttObjectType() == 1) {
                        rec = (FightAtt) players.get(att.getAttObject());
                        if (rec != null && (!rec.isAlive() || rec.isFlee()) && (att.getAttType() == 1 || att.getAttType() == 2)) {
                            final Enumeration e = corteges.elements();
                            while (e.hasMoreElements()) {
                                final FightAtt temp = (FightAtt) e.nextElement();
                                if (att.getAttId() == 6 || att.getAttId() == 7 || att.getAttId() == 15 || att.getAttId() == 18 || att.getAttId() == 19) {
                                    rec = att;
                                    break;
                                }
                                if (temp.isAlive() && !temp.isFlee() && att.getObjectSide() != temp.getObjectSide()) {
                                    rec = temp;
                                    break;
                                }
                            }
                        }
                        attack(att, rec);
                    }
                    else if (att.getAttObjectType() == 2) {
                        rec = (FightAtt) corteges.get(att.getAttObject());
                        if (rec != null && (!rec.isAlive() || rec.isFlee()) && (att.getAttType() == 1 || att.getAttType() == 2)) {
                            Enumeration e = players.elements();
                            while (e.hasMoreElements()) {
                                final FightAtt temp = (FightAtt) e.nextElement();
                                if (att.getAttId() == 6 || att.getAttId() == 7 || att.getAttId() == 15 || att.getAttId() == 18 || att.getAttId() == 19) {
                                    rec = att;
                                    break;
                                }
                                if (temp.isAlive() && !temp.isFlee() && att.getObjectSide() != temp.getObjectSide()) {
                                    rec = temp;
                                    break;
                                }
                            }
                            if (!rec.isAlive() || rec.isFlee()) {
                                e = corteges.elements();
                                while (e.hasMoreElements()) {
                                    final FightAtt temp = (FightAtt) e.nextElement();
                                    if (temp.isAlive() && !temp.isFlee() && att.getObjectSide() != temp.getObjectSide()) {
                                        rec = temp;
                                        break;
                                    }
                                }
                            }
                        }
                        attack(att, rec);
                    }
                    else {
                        attack(att, null);
                    }
                }
                att = null;
                rec = null;
                fightqueue.setDone(true);
            }
        }
        for (int l = queue.length - 1; l >= 0; --l) {
            final FightQueue queue6 = fightqueues.get(queue[l]);
            if (queue6 != null && queue6.getType() == 2) {
                att = (FightAtt) corteges.get(queue6.getKey());
                if (att != null && !att.isAlive() && att.getRelive() > 0.0f) {
                    int addhp = SanGuoUtil.floatToint(att.getMaxHp() * att.getRelive());
                    if (addhp == 0) {
                        addhp = 1;
                    }
                    att.clearAllSkillType();
                    att.increateHp(addhp);
                    final int[] tmp4 = { att.getIndexID(), addhp, 0 };
                    tmpA.add(tmp4);
                    if (tmpA.size() > 0) {
                        FightLogs.addLogs(att, att, tmpA, 3, 0, "", "复活恢复" + addhp + "血", 1);
                    }
                }
            }
        }
    }
    
    private static void playerVsNpcRaoLuan(final FightAtt att) {
        if (att != null && att.isLuan()) {
            final FightBase base = att.getFightManager();
            int attobjectype = 0;
            final int rand = FightLogic.rd.nextInt(100);
            int attobject = 0;
            if (rand <= 33) {
                attobjectype = 1;
                attobject = base.getRandPlayerAttObject();
            }
            else if (rand <= 66) {
                attobjectype = 2;
                attobject = base.getRandCortegeAttObject();
            }
            else {
                attobjectype = 0;
                attobject = base.gerRandAliveNpcIndex();
                final int indexid = att.getIndexID();
                if (attobject == indexid) {
                    if (FightLogic.rd.nextInt(100) <= 50) {
                        attobjectype = 1;
                        attobject = base.getRandPlayerAttObject();
                        if (attobject == -1) {
                            attobjectype = 2;
                            attobject = base.getRandCortegeAttObject();
                        }
                    }
                    else {
                        attobjectype = 2;
                        attobject = base.getRandCortegeAttObject();
                        if (attobject == -1) {
                            attobjectype = 1;
                            attobject = base.getRandPlayerAttObject();
                        }
                    }
                }
            }
            raoLuan(att, attobjectype, attobject);
        }
    }
    
    private static void playerVsplayerRaoLuan(final FightAtt att) {
        if (att != null && att.isLuan()) {
            final FightBase base = att.getFightManager();
            int attobjectype = 1;
            int attobject = 0;
            if (FightLogic.rd.nextInt(100) <= 50) {
                attobjectype = 1;
                attobject = base.getRandPlayerAttObject();
                if (attobject == -1 || (att.getObjectType() == attobjectype && attobject == att.getRoleid())) {
                    attobjectype = 2;
                    attobject = base.getRandCortegeAttObject();
                }
            }
            else {
                attobjectype = 2;
                attobject = base.getRandCortegeAttObject();
                if (attobject == -1 || (att.getObjectType() == attobjectype && attobject == att.getRoleid())) {
                    attobjectype = 1;
                    attobject = base.getRandOtherSidePlayerAttObject(att.getObjectSide());
                }
            }
            if (attobject == -1) {
                attobjectype = 1;
                attobject = base.getRandOtherSidePlayerAttObject(att.getObjectSide());
                if (attobject == -1) {
                    attobjectype = 2;
                    attobject = base.getRandOtherSideCortegeAttObject(att.getObjectSide());
                }
            }
            raoLuan(att, attobjectype, attobject);
        }
    }
    
    private static void raoLuan(final FightAtt att, final int attobjectype, final int attobject) {
        att.setAttObjectType(attobjectype);
        att.setAttObject(attobject);
        att.setAttType(1);
    }
    
    private static void attack(final FightAtt att, FightAtt rec) {
        if (att.isStop_one_bout_xuanmu() || att.isStop_one_bout_xuanyun()) {
            getDFlogs(att);
            return;
        }
        boolean flag = false;
        ArrayList<UserSkill> list = null;
        if ((att.getAttType() == 1 || att.getAttType() == 2) && rec != null) {
            if (rec.getObjectType() == 0) {
                att.setAttObject(rec.getIndexID());
            }
            else {
                att.setAttObject(rec.getRoleid());
            }
        }
        if (!att.isLuan() && att.getAttType() == 1 && att.getObjectType() == 2) {
            if (att.getSort() == 5) {
                list = (ArrayList<UserSkill>)SkillLogic.getCortegeAllSkill(att.getRoleid());
                if (list != null && list.size() > 0 && getSkillAttack(att, rec)) {
                    flag = true;
                }
            }
            if (flag) {
                list = (ArrayList<UserSkill>)SkillLogic.getCortegeAllSkill(att.getRoleid());
                if (list != null && list.size() > 0) {
                    final UserSkill skill = list.get(0);
                    boolean a = false;
                    a = SkillLogic.cortegeAllowSkill(att.getBaseRoletype(), att.getMp(), skill.getGrade(), skill.getUseCount());
                    if (a) {
                        if (skill.getSkillid() == 6 || skill.getSkillid() == 7 || skill.getSkillid() == 15 || skill.getSkillid() == 16) {
                            rec = att;
                            att.setAttObject(att.getRoleid());
                            att.setAttObjectType(att.getObjectType());
                        }
                        att.setAttType(2);
                        att.setAttId(skill.getSkillid());
                    }
                }
            }
        }
        switch (att.getAttType()) {
            case 1: {
                if (att != null && rec != null && rec.isAlive()) {
                    commonAttack(att, rec);
                    break;
                }
                break;
            }
            case 2: {
                if (att != null && rec != null && rec.isAlive()) {
                    skillAttack(att, rec);
                    break;
                }
                break;
            }
            case 3: {
                if (att != null && rec != null) {
                    useGoods(att, rec);
                    break;
                }
                break;
            }
            case 4: {
                if (att != null && !att.isLock()) {
                    playerFlee(att);
                    break;
                }
                break;
            }
            case 5: {
                if (att != null) {
                    if (att.isLock() && att.isSmcgLock()) {
                        att.setMulDf(2);
                    }
                    getDFlogs(att);
                    break;
                }
                break;
            }
            case 6: {
                if (att != null && rec != null) {
                    catchNpc(att, rec);
                    break;
                }
                break;
            }
            case 7: {
                if (att != null) {
                    callCortege(att);
                    break;
                }
                break;
            }
            case 8: {
                if (att != null) {
                    changeCortege(att, rec);
                    break;
                }
                break;
            }
        }
    }
    
    private static void callCortege(final FightAtt att) {
        if (!att.isSmcgLock()) {
            if (att.getObjectType() != 1) {
                FightLogs.addLogs(att, null, null, 19, 0, "招换仙宠失败", "非玩家操作，非法操作", 0);
                return;
            }
            int count = CortegeLogic.getUserMaxFightCortege(User.getLvl(att.getSid()));
            final VipRoleInfo vip = VipLogic.getUserVipInfo(att.getRoleid());
            if (vip != null) {
                if (vip.getLevel() >= 2 && count < 2) {
                    count = 2;
                }
                if (vip.getLevel() >= 3 && count < 3) {
                    count = 3;
                }
            }
            if (att.getFightManager().getMyFightCortegeCount(att.getRoleid()) < count) {
                final CortegeBean cortege = CortegeLogic.getMyCortege(att.getRoleid(), att.getAttId());
                final FightAtt callCortege = loadCortegeFightAtt(att.getRoleid(), cortege, att.getName());
                if (callCortege != null) {
                    if (callCortege.getBaseRoletype() == 2 && att.getFightManager().getWrCount(att.getRoleid()) >= 2) {
                        FightLogs.addLogs(att, null, null, 19, 0, "招换仙宠失败", "您出战的仙族已达2名，所以仙族仙宠" + callCortege.getName() + "不能出战", 0);
                        return;
                    }
                    if (User.getTransformTimes(att.getRoletype()) > 0 || callCortege.getLvl() - att.getLvl() <= 10 || (vip != null && vip.getLevel() >= 1 && vip.getLevel() < 4 && callCortege.getLvl() <= 30) || (vip != null && vip.getLevel() >= 4 && callCortege.getLvl() <= 40) || (vip != null && vip.getLevel() >= 6 && callCortege.getLvl() <= 50) || (vip != null && vip.getLevel() >= 7 && callCortege.getLvl() <= 60) || (vip != null && vip.getLevel() >= 8 && callCortege.getLvl() <= 70)) {
                        if (User.getTransformTimes(callCortege.getRoletype()) == 0 || User.getTransformTimes(att.getRoletype()) > 0) {
                            if (User.getTransformTimes(callCortege.getRoletype()) == 2 && User.getTransformTimes(att.getRoletype()) < 2) {
                                FightLogs.addLogs(att, null, null, 19, 0, "招唤副将失败", "招出副将失败！二转副将只能二转主将才可以使用.", 0);
                                return;
                            }
                            if (cortege.getSort() == 3) {
                                final Hashtable corteges = att.getFightManager().getCorteges();
                                final Enumeration e = corteges.elements();
                                while (e.hasMoreElements()) {
                                    final FightAtt cortegeAtt = (FightAtt) e.nextElement();
                                    if (cortege == null) {
                                        break;
                                    }
                                    if (att.getRoleid() == cortegeAtt.getRoleid()) {
                                        continue;
                                    }
                                    if (cortegeAtt.getObjectSide() != att.getObjectSide()) {
                                        continue;
                                    }
                                    if (cortegeAtt.getBase_npc_id() == 0) {
                                        if (cortege.getNpc_base_id() == cortegeAtt.getNPCid()) {
                                            FightLogs.addLogs(att, null, null, 19, 0, "招唤仙宠失败", "招出仙宠失败！同一场战斗中不能同时存在2种相同的金仙.", 0);
                                            return;
                                        }
                                        continue;
                                    }
                                    else {
                                        if (cortege.getNpc_base_id() == cortegeAtt.getBase_npc_id()) {
                                            FightLogs.addLogs(att, null, null, 19, 0, "招唤仙宠失败", "招出仙宠失败！同一场战斗中不能同时存在2种相同的金仙.", 0);
                                            return;
                                        }
                                        continue;
                                    }
                                }
                            }
                            att.getFightManager().addCortege(callCortege, att.getObjectSide());
                            TalentBean talent = new TalentBean();
                            if (cortege.getUpgrade_npc_id() != 0) {
                                talent = CortegeLogic.getTalent(cortege.getUpgrade_npc_id(), cortege.getId());
                                if (talent != null) {
                                    callCortege.setCan_change(1);
                                    loadChangeCortegeFightAtt(0, cortege, talent, "", callCortege);
                                }
                            }
                            FightLogs.addLogs(att, null, null, 7, 0, "招唤仙宠 " + callCortege.getName(), "attobject招出仙宠" + callCortege.getName(), 1);
                        }
                        else {
                            FightLogs.addLogs(att, null, null, 19, 0, "招唤仙宠失败", "招出仙宠失败！转职仙宠只能转职主将才可以使用.", 0);
                        }
                    }
                    else {
                        FightLogs.addLogs(att, null, null, 19, 0, "招唤仙宠失败", "仙宠级别比你高出10级，不能把仙宠招出" + callCortege.getName(), 0);
                    }
                }
                else {
                    FightLogs.addLogs(att, null, null, 19, 0, "招唤仙宠失败", "招出仙宠失败,可能您的仙宠忠诚度偏低！", 0);
                }
            }
            else {
                FightLogs.addLogs(att, null, null, 19, 0, "招唤仙宠失败", "招出仙宠失败！", 0);
            }
        }
        else if (att.getObjectType() != 0) {
            Session ses = null;
            if (att.getObjectType() == 1) {
                ses = Session.getSession(att.getRoleid());
            }
            else if (att.getObjectType() == 2) {
                ses = Session.getSession(att.getMasterId());
            }
            FightBoutLogs boutlogs = null;
            try {
                boutlogs = (FightBoutLogs)ses.getAttribute("fightlogs");
            }
            catch (Exception e2) {
                boutlogs = null;
            }
            if (ses != null) {
                if (boutlogs == null) {
                    ses.setAttribute("fightlogs", (Object)new FightBoutLogs(att.getFightManager().getBout()));
                }
                else if (boutlogs.getContent() == null) {
                    ses.setAttribute("fightlogs", (Object)new FightBoutLogs(att.getFightManager().getBout()));
                }
                else if (boutlogs.getContent().size() == 0) {
                    ses.setAttribute("fightlogs", (Object)new FightBoutLogs(att.getFightManager().getBout()));
                }
            }
        }
    }
    
    private static void changeCortege(final FightAtt att, final FightAtt rec) {
        if (!att.isLock() && !att.isSmcgLock() && att != null) {
            int roleid = 0;
            if (att.getObjectType() == 2) {
                roleid = att.getMasterId();
            }
            else {
                roleid = att.getRoleid();
            }
            final FightAtt player = att.getFightManager().getPlayer(att.getMasterId());
            if (player == null) {
                FightLogs.addLogs(att, null, null, 19, 0, "招唤仙宠失败", "更换仙宠失败！", 0);
                return;
            }
            final Hashtable changecorteges = att.getFightManager().getChange_oldcids();
            if (changecorteges != null) {
                final Enumeration e = changecorteges.elements();
                while (e.hasMoreElements()) {
                    final int change_cid = (int) e.nextElement();
                    if (change_cid == att.getAttId()) {
                        FightLogs.addLogs(att, null, null, 19, 0, "招唤仙宠失败", "招出仙宠失败！召唤的仙宠已出战.", 0);
                    }
                }
            }
            final CortegeBean bean = CortegeLogic.getMyCortege(roleid, att.getAttId());
            final FightAtt callCortege = loadCortegeFightAtt(roleid, CortegeLogic.getMyCortege(roleid, att.getAttId()), att.getName());
            final FightAtt callCortege_base = loadCortegeFightAtt(roleid, CortegeLogic.getMyCortege(roleid, att.getAttId()), att.getName());
            if (bean != null && callCortege != null) {
                VipRoleInfo vip = null;
                if (callCortege.getLvl() < 41) {
                    vip = VipLogic.getUserVipInfo(callCortege.getMasterId());
                }
                if (User.getTransformTimes(player.getRoletype()) > 0 || callCortege.getLvl() - player.getLvl() <= 10 || (vip != null && vip.getLevel() >= 1 && vip.getLevel() < 4 && callCortege.getLvl() <= 30) || (vip != null && vip.getLevel() >= 4 && callCortege.getLvl() <= 40)) {
                    if (User.getTransformTimes(callCortege.getRoletype()) == 0 || User.getTransformTimes(player.getRoletype()) > 0) {
                        if (User.getTransformTimes(callCortege.getRoletype()) == 2 && User.getTransformTimes(player.getRoletype()) < 2) {
                            FightLogs.addLogs(att, null, null, 19, 0, "招唤仙宠失败", "招出副将失败！二转仙宠只能二转主将才可以使用.", 0);
                            return;
                        }
                        if (bean.getSort() == 3) {
                            final Hashtable corteges = att.getFightManager().getCorteges();
                            final Enumeration e2 = corteges.elements();
                            while (e2.hasMoreElements()) {
                                final FightAtt cortegeAtt = (FightAtt) e2.nextElement();
                                if (bean == null) {
                                    break;
                                }
                                if (att.getRoleid() == cortegeAtt.getRoleid()) {
                                    continue;
                                }
                                if (cortegeAtt.getObjectSide() != att.getObjectSide()) {
                                    continue;
                                }
                                if (cortegeAtt.getBase_npc_id() == 0) {
                                    if (bean.getNpc_base_id() == cortegeAtt.getNPCid()) {
                                        FightLogs.addLogs(att, null, null, 19, 0, "招唤仙宠失败", "招出仙宠失败！同一场战斗中不能同时存在2种相同的金仙.", 0);
                                        return;
                                    }
                                    continue;
                                }
                                else {
                                    if (bean.getNpc_base_id() == cortegeAtt.getBase_npc_id()) {
                                        FightLogs.addLogs(att, null, null, 19, 0, "招唤仙宠失败", "招出仙宠失败！同一场战斗中不能同时存在2种相同的金仙.", 0);
                                        return;
                                    }
                                    continue;
                                }
                            }
                        }
                        if (att.getBaseRoletype() != 2 && att.getFightManager().getWrCount(roleid) >= 2 && callCortege.getBaseRoletype() == 2) {
                            FightLogs.addLogs(att, null, null, 19, 0, "招换仙宠失败", "您出战的仙族已达2名，所以仙族仙宠" + callCortege.getName() + "不能出战", 0);
                            return;
                        }
                        if (bean != null && !att.getFightManager().isFightCortege(bean.getId())) {
                            TalentBean talent = new TalentBean();
                            if (bean.getUpgrade_npc_id() != 0) {
                                talent = CortegeLogic.getTalent(bean.getUpgrade_npc_id(), bean.getId());
                                if (talent != null) {
                                    callCortege.setCan_change(1);
                                    loadChangeCortegeFightAtt(player.getRoleid(), bean, talent, player.getName(), callCortege);
                                }
                            }
                            if (callCortege != null) {
                                callCortege.setIndexID(att.getIndexID());
                                callCortege_base.setIndexID(att.getIndexID());
                                CortegeLogic.updateCortegePos(att.getAttId(), roleid, bean.getPos());
                                att.getFightManager().updateCortege(callCortege, att.getRoleid(), callCortege_base);
                            }
                            CortegeLogic.updateCortegeAtt(att.getRoleid(), att.getMp(), att.getHp(), att.getExp(), att.getMqd());
                            CortegeLogic.terminateCortegeList(att.getMasterId());
                            FightLogs.addLogs(att, null, null, 8, att.getIndexID(), "招唤仙宠 " + callCortege.getName(), "attobject招换出仙宠" + callCortege.getName(), 1);
                        }
                    }
                    else {
                        FightLogs.addLogs(att, null, null, 19, 0, "招唤仙宠失败", "更换仙宠失败！转职仙宠只能转职主将才可以使用.", 0);
                    }
                }
                else {
                    FightLogs.addLogs(att, null, null, 19, 0, "招唤仙宠失败", "仙宠级别比你高出10级，不能把仙宠招换出" + callCortege.getName(), 0);
                }
            }
            else {
                FightLogs.addLogs(att, null, null, 19, 0, "招唤仙宠失败", "更换仙宠失败！", 0);
            }
        }
        else {
            FightLogs.addLogs(att, null, null, 19, 0, "招唤仙宠失败", "仙宠更换失败！", 0);
        }
    }
    
    private static void commonAttack(final FightAtt att, final FightAtt rec) {
        if (!att.isLock() && !att.isSmcgLock()) {
            if (isMz(att, rec) && (!att.isYongbing() || !rec.isYuanshe()) && (!att.isLingpai() || !rec.isYuanshe())) {
                final float hurt = getWoodAttack(att, rec);
                int hurtValue = 0;
                int deshp = 0;
                int desmp = 0;
                int lostmp = 0;
                int xjhp = 0;
                int xjmp = 0;
                int wdhp = 0;
                final int lastBout = 3;
                if (att.getXuanshang() > 0.0f) {
                    xjhp = SanGuoUtil.floatToint(att.getXuanshang() * rec.getHp());
                    xjmp = SanGuoUtil.floatToint(att.getXuanshang() * rec.getMp());
                    if (xjhp < 1) {
                        xjhp = 1;
                    }
                    if (xjmp < 1) {
                        xjmp = 1;
                    }
                    rec.descreateHp(xjhp, true);
                    rec.descreateMp(xjmp);
                }
                hurtValue = Formulary.getHurtValue(Formulary.getAttValue(att.getAp(), att.getSkillApMul(), false), Formulary.getRecValue(rec.getDf(), att.getIgnore_df()), rec.getKwldj() * (1.0f - att.getIgnore_df()), att.getCtl());
                hurtValue = SanGuoUtil.floatToint(hurtValue * (1.0f + att.getUp_attack()));
                hurtValue = SanGuoUtil.floatToint(hurtValue * (1.0f - att.getDis_ap()));
                if (isBj(att)) {
                    hurtValue = Formulary.getHurtValue(Formulary.getAttValue(att.getAp(), att.getSkillApMul(), true), Formulary.getRecValue(rec.getDf(), att.getIgnore_df()), rec.getKwldj() * (1.0f - att.getIgnore_df()), att.getCtl());
                    hurtValue = SanGuoUtil.floatToint(hurtValue * (1.0f + att.getUp_attack()));
                    hurtValue = SanGuoUtil.floatToint(hurtValue * (1.0f - att.getDis_ap()));
                    final ArrayList<int[]> tmpA = new ArrayList<int[]>();
                    final ArrayList<int[]> tmpB = new ArrayList<int[]>();
                    hurtValue = SanGuoUtil.floatToint((hurt + 1.0f) * hurtValue);
                    if (hurtValue <= 0) {
                        hurtValue = 1;
                    }
                    if (hurtValue >= 0) {
                        if (hurtValue <= 0) {
                            hurtValue = 1;
                        }
                        if (att.getSuck_hp() > 0.0f) {
                            deshp = SanGuoUtil.floatToint(hurtValue * att.getSuck_hp());
                            hurtValue += deshp;
                            att.increateHp(deshp);
                            tmpB.add(new int[] { att.getIndexID(), deshp, 0 });
                        }
                        else if (att.getSuck_mp() > 0.0f) {
                            desmp = SanGuoUtil.floatToint(hurtValue * att.getSuck_mp());
                            att.increateMp(desmp);
                            rec.descreateMp(desmp);
                            tmpB.add(new int[] { att.getIndexID(), 0, desmp });
                        }
                        rec.descreateHp(hurtValue, true);
                        if (att.getDisabled_ap() > 0.0f) {
                            rec.setDisabled_count(3.0f);
                            rec.setDis_ap(att.getDisabled_ap());
                        }
                        if (att.getBleed() > 0.0f && rec != null) {
                            rec.newAttack_Bleed();
                            int bleed = SanGuoUtil.floatToint(hurtValue * att.getBleed());
                            if (bleed <= 0) {
                                bleed = 1;
                            }
                            rec.setCommon_Attack_bleed(bleed, 4);
                        }
                    }
                    if (att.getJinfa() > 0.0f && FightLogic.rd.nextInt(100) <= att.getJinfa() * 100.0f) {
                        rec.setNo_caster(true);
                        rec.setNo_casterBout(2);
                        rec.setOld_choose_mode(rec.getFightManager().getChoose_mode());
                        rec.setChoose_mode(121);
                    }
                    if (att.getXuanyun() > 0.0f && FightLogic.rd.nextInt(100) <= att.getXuanyun() * 100.0f) {
                        rec.setStop_one_bout_xuanyun(true);
                    }
                    if (att.getAttack_fengyin() > 0.0f && FightLogic.rd.nextInt(100) <= att.getAttack_fengyin() * 100.0f) {
                        rec.smcgInit();
                        rec.setSmcgLock(true);
                        rec.setSmcgLockBout(2);
                    }
                    if (att.getAttack_hunluan() > 0.0f && FightLogic.rd.nextInt(100) <= att.getAttack_hunluan() * 100.0f) {
                        rec.luanInit();
                        rec.setLuan(true);
                        rec.setLuanBout(4);
                        rec.setSxjl(-0.3f);
                        att.setCaster_attack_hunluan(true);
                    }
                    if (att.getLijie() > 0.0f && !rec.isLiJie()) {
                        rec.ljInit();
                        rec.setLiJie(true);
                        rec.setLjBout(3);
                        rec.setLjsp(SanGuoUtil.floatToint(rec.getSp() * att.getLijie()));
                    }
                    if (att.getShifa() > 0.0f && FightLogic.rd.nextInt(100) <= att.getShifa() * 100.0f) {
                        lostmp = rec.getMp();
                        rec.descreateMp(lostmp);
                        tmpB.add(new int[] { rec.getIndexID(), 0, -lostmp });
                    }
                    if (xjhp > 0) {
                        hurtValue += xjhp;
                        tmpA.add(new int[] { rec.getIndexID(), -hurtValue, -xjmp });
                    }
                    else if (desmp > 0) {
                        tmpA.add(new int[] { rec.getIndexID(), -hurtValue, -desmp });
                    }
                    else {
                        tmpA.add(new int[] { rec.getIndexID(), -hurtValue, 0 });
                    }
                    if (att.getShuangji() > 0.0f && FightLogic.rd.nextInt(100) <= att.getShuangji() * 100.0f) {
                        final FightAtt other = getLowestDF_Player(rec);
                        if (other != null) {
                            att.setCaster_shuangji(true);
                            int other_hurtValue = Formulary.getHurtValue(Formulary.getAttValue(att.getAp(), att.getSkillApMul(), false), Formulary.getRecValue(other.getDf(), att.getIgnore_df()), other.getKwldj() * (1.0f - att.getIgnore_df()), att.getCtl());
                            other_hurtValue = SanGuoUtil.floatToint((hurt + 1.0f) * other_hurtValue);
                            if (other_hurtValue <= 0) {
                                other_hurtValue = 1;
                            }
                            other.descreateHp(other_hurtValue, true);
                            tmpA.add(new int[] { other.getIndexID(), -other_hurtValue, 0 });
                        }
                    }
                    int c = 0;
                    int d = 0;
                    if (!att.isLuan() && att.getWu_du() > 0.0f) {
                        final FightBase fight = att.getFightManager();
                        final int[] queue = fight.getFightqueueindex();
                        final ArrayList<FightQueue> fightqueues = (ArrayList<FightQueue>)fight.getFightqueue();
                        final int k = 0;
                        for (int i = queue.length - 1; i >= 0; --i) {
                            final FightQueue fightqueue = fightqueues.get(queue[i]);
                            if (fightqueue != null && (fightqueue.getType() != 1 || fightqueue.getKey() != att.getRoleid()) && (fightqueue.getType() != 2 || fightqueue.getKey() != att.getRoleid()) && fightqueue.getKey() != att.getAttObject()) {
                                FightAtt otherRec = null;
                                if (att.getFightManager().getFightMode() == 2 || att.getFightManager().getFightMode() == 3) {
                                    if (fightqueue.getType() == 1) {
                                        otherRec = (FightAtt) fight.getPlayers().get(fightqueue.getKey());
                                    }
                                    else if (fightqueue.getType() == 2) {
                                        otherRec = (FightAtt) fight.getCorteges().get(fightqueue.getKey());
                                    }
                                    if (otherRec != null && otherRec.getObjectSide() == att.getObjectSide()) {
                                        otherRec = null;
                                    }
                                }
                                else if (fightqueue.getType() == 0) {
                                    otherRec = (FightAtt) fight.getNpcs().get(fightqueue.getKey());
                                }
                                if (otherRec != null && otherRec.isAlive()) {
                                    wdhp = SanGuoUtil.floatToint((1.0f - otherRec.getKd()) * att.getAp() * att.getWu_du());
                                    if (hurt != 0.0f) {
                                        wdhp = SanGuoUtil.floatToint((hurt + 1.0f) * wdhp);
                                    }
                                    if (att.isYongbing() && otherRec.isYuanshe()) {
                                        wdhp = 1;
                                    }
                                    otherRec.setWgjd(wdhp, lastBout + 1);
                                    if (wdhp == 0) {
                                        wdhp = 1;
                                    }
                                    otherRec.descreateHp(wdhp, true);
                                    d += wdhp;
                                    final int[] tmp = { otherRec.getIndexID(), -wdhp, 0 };
                                    tmpA.add(tmp);
                                    ++c;
                                }
                            }
                        }
                    }
                    if (xjhp > 0) {
                        FightLogs.addLogs(att, rec, tmpA, 11, 0, "玄伤暴击攻击", "attobject玄伤暴击recobject" + hurtValue + "血," + xjmp + "法", 1);
                    }
                    else if (d > 0) {
                        FightLogs.addLogs(att, rec, tmpA, 11, 0, "五毒暴击攻击", "attobject五毒暴击recobject" + hurtValue + ",另毒中" + c + "目标,共伤" + d + "血", 1);
                    }
                    else {
                        FightLogs.addLogs(att, rec, tmpA, 11, 0, "暴击攻击", "attobject暴击recobject" + hurtValue + "血", 1);
                    }
                    if (deshp > 0) {
                        FightLogs.addLogs(att, att, tmpB, 3, 1, "吸血", "attobject吸血" + deshp, 1);
                    }
                    if (desmp > 0) {
                        FightLogs.addLogs(att, att, tmpB, 3, 2, "吸法", "attobject吸法" + desmp, 1);
                    }
                    if (lostmp > 0) {
                        FightLogs.addLogs(att, rec, tmpB, 3, 3, "失法", "recobject失法" + desmp, 1);
                    }
                }
                else if (isZm(att)) {
                    hurtValue += SanGuoUtil.floatToint(rec.getHp() * 0.2f);
                    final ArrayList<int[]> tmpA = new ArrayList<int[]>();
                    final ArrayList<int[]> tmpB = new ArrayList<int[]>();
                    hurtValue = SanGuoUtil.floatToint((hurt + 1.0f) * hurtValue);
                    if (hurtValue <= 0) {
                        hurtValue = 1;
                    }
                    if (hurtValue >= 0) {
                        if (hurtValue <= 0) {
                            hurtValue = 1;
                        }
                        if (att.getSuck_hp() > 0.0f) {
                            deshp = SanGuoUtil.floatToint(hurtValue * att.getSuck_hp());
                            hurtValue += deshp;
                            att.increateHp(deshp);
                            tmpB.add(new int[] { att.getIndexID(), deshp, 0 });
                        }
                        else if (att.getSuck_mp() > 0.0f) {
                            desmp = SanGuoUtil.floatToint(hurtValue * att.getSuck_mp());
                            att.increateMp(desmp);
                            rec.descreateMp(desmp);
                            tmpB.add(new int[] { att.getIndexID(), 0, desmp });
                        }
                        rec.descreateHp(hurtValue, true);
                        if (att.getDisabled_ap() > 0.0f) {
                            rec.setDisabled_count(3.0f);
                            rec.setDis_ap(att.getDisabled_ap());
                        }
                        if (att.getBleed() > 0.0f && rec != null) {
                            rec.newAttack_Bleed();
                            int bleed = SanGuoUtil.floatToint(hurtValue * att.getBleed());
                            if (bleed <= 0) {
                                bleed = 1;
                            }
                            rec.setCommon_Attack_bleed(bleed, 4);
                        }
                    }
                    if (att.getJinfa() > 0.0f && FightLogic.rd.nextInt(100) <= att.getJinfa() * 100.0f) {
                        rec.setNo_caster(true);
                        rec.setNo_casterBout(2);
                        rec.setOld_choose_mode(rec.getFightManager().getChoose_mode());
                        rec.setChoose_mode(121);
                    }
                    if (att.getXuanyun() > 0.0f && FightLogic.rd.nextInt(100) <= att.getXuanyun() * 100.0f) {
                        rec.setStop_one_bout_xuanyun(true);
                    }
                    if (att.getAttack_fengyin() > 0.0f && FightLogic.rd.nextInt(100) <= att.getAttack_fengyin() * 100.0f) {
                        rec.smcgInit();
                        rec.setSmcgLock(true);
                        rec.setSmcgLockBout(2);
                    }
                    if (att.getAttack_hunluan() > 0.0f && FightLogic.rd.nextInt(100) <= att.getAttack_hunluan() * 100.0f) {
                        rec.luanInit();
                        rec.setLuan(true);
                        rec.setLuanBout(4);
                        rec.setSxjl(-0.3f);
                        att.setCaster_attack_hunluan(true);
                    }
                    if (att.getLijie() > 0.0f && !rec.isLiJie()) {
                        rec.ljInit();
                        rec.setLiJie(true);
                        rec.setLjBout(3);
                        rec.setLjsp(SanGuoUtil.floatToint(rec.getSp() * att.getLijie()));
                    }
                    if (att.getShifa() > 0.0f && FightLogic.rd.nextInt(100) <= att.getShifa() * 100.0f) {
                        lostmp = rec.getMp();
                        rec.descreateMp(lostmp);
                        tmpB.add(new int[] { rec.getIndexID(), 0, -lostmp });
                    }
                    if (xjhp > 0) {
                        hurtValue += xjhp;
                        tmpA.add(new int[] { rec.getIndexID(), -hurtValue, -xjmp });
                    }
                    else if (desmp > 0) {
                        tmpA.add(new int[] { rec.getIndexID(), -hurtValue, -desmp });
                    }
                    else {
                        tmpA.add(new int[] { rec.getIndexID(), -hurtValue, 0 });
                    }
                    if (att.getShuangji() > 0.0f && FightLogic.rd.nextInt(100) <= att.getShuangji() * 100.0f) {
                        final FightAtt other = getLowestDF_Player(rec);
                        if (other != null) {
                            att.setCaster_shuangji(true);
                            int other_hurtValue = Formulary.getHurtValue(Formulary.getAttValue(att.getAp(), att.getSkillApMul(), false), Formulary.getRecValue(other.getDf(), att.getIgnore_df()), other.getKwldj() * (1.0f - att.getIgnore_df()), att.getCtl());
                            other_hurtValue = SanGuoUtil.floatToint((hurt + 1.0f) * other_hurtValue);
                            if (other_hurtValue <= 0) {
                                other_hurtValue = 1;
                            }
                            other.descreateHp(other_hurtValue, true);
                            tmpA.add(new int[] { other.getIndexID(), -other_hurtValue, 0 });
                        }
                    }
                    int c = 0;
                    int d = 0;
                    if (!att.isLuan() && att.getWu_du() > 0.0f) {
                        final FightBase fight = att.getFightManager();
                        final int[] queue = fight.getFightqueueindex();
                        final ArrayList<FightQueue> fightqueues = (ArrayList<FightQueue>)fight.getFightqueue();
                        final int k = 0;
                        for (int i = queue.length - 1; i >= 0; --i) {
                            final FightQueue fightqueue = fightqueues.get(queue[i]);
                            if (fightqueue != null && (fightqueue.getType() != 1 || fightqueue.getKey() != att.getRoleid()) && (fightqueue.getType() != 2 || fightqueue.getKey() != att.getRoleid()) && fightqueue.getKey() != att.getAttObject()) {
                                FightAtt otherRec = null;
                                if (att.getFightManager().getFightMode() == 2 || att.getFightManager().getFightMode() == 3) {
                                    if (fightqueue.getType() == 1) {
                                        otherRec = (FightAtt) fight.getPlayers().get(fightqueue.getKey());
                                    }
                                    else if (fightqueue.getType() == 2) {
                                        otherRec = (FightAtt) fight.getCorteges().get(fightqueue.getKey());
                                    }
                                    if (otherRec != null && otherRec.getObjectSide() == att.getObjectSide()) {
                                        otherRec = null;
                                    }
                                }
                                else if (fightqueue.getType() == 0) {
                                    otherRec = (FightAtt) fight.getNpcs().get(fightqueue.getKey());
                                }
                                if (otherRec != null && otherRec.isAlive()) {
                                    wdhp = SanGuoUtil.floatToint((1.0f - otherRec.getKd()) * att.getAp() * att.getWu_du());
                                    if (hurt != 0.0f) {
                                        wdhp = SanGuoUtil.floatToint((hurt + 1.0f) * wdhp);
                                    }
                                    if (att.isYongbing() && otherRec.isYuanshe()) {
                                        wdhp = 1;
                                    }
                                    otherRec.setWgjd(wdhp, lastBout + 1);
                                    if (wdhp == 0) {
                                        wdhp = 1;
                                    }
                                    otherRec.descreateHp(wdhp, true);
                                    d += wdhp;
                                    final int[] tmp = { otherRec.getIndexID(), -wdhp, 0 };
                                    tmpA.add(tmp);
                                    ++c;
                                }
                            }
                        }
                    }
                    if (xjhp > 0) {
                        FightLogs.addLogs(att, rec, tmpA, 12, 0, "玄伤致命攻击", "attobject玄伤致命打击recobject" + hurtValue + "血," + xjmp + "法", 1);
                    }
                    else if (d > 0) {
                        FightLogs.addLogs(att, rec, tmpA, 12, 0, "五毒致命攻击", "attobject五毒致命打击recobject" + hurtValue + ",另毒中" + c + "目标,共伤" + d + "血", 1);
                    }
                    else {
                        FightLogs.addLogs(att, rec, tmpA, 12, 0, "致命攻击", "attobject致命打击recobject" + hurtValue + "血", 1);
                    }
                    if (deshp > 0) {
                        FightLogs.addLogs(att, att, tmpB, 3, 1, "吸血", "attobject吸血" + deshp, 1);
                    }
                    if (desmp > 0) {
                        FightLogs.addLogs(att, att, tmpB, 3, 2, "吸法", "attobject吸法" + desmp, 1);
                    }
                    if (lostmp > 0) {
                        FightLogs.addLogs(att, rec, tmpB, 3, 3, "失法", "recobject失法" + desmp, 1);
                    }
                }
                else if (isLj(att)) {
                    int ljCount = SanGuoUtil.getRan(5 + att.getLj_count_arming());
                    if (ljCount < 2) {
                        ljCount = 2;
                    }
                    final ArrayList<int[]> tmpA2 = new ArrayList<int[]>();
                    final ArrayList<int[]> tmpB2 = new ArrayList<int[]>();
                    if (hurt != 0.0f) {
                        hurtValue = SanGuoUtil.floatToint((hurt + 1.0f) * hurtValue);
                    }
                    int tempHurt = hurtValue;
                    int ljHurtCount = hurtValue;
                    for (int j = 0; j < ljCount; ++j) {
                        tempHurt = SanGuoUtil.floatToint(tempHurt * 0.5f);
                        ljHurtCount += tempHurt;
                    }
                    if ((hurtValue = ljHurtCount) <= 0) {
                        ljHurtCount = 1;
                    }
                    if (hurtValue >= 0) {
                        if (hurtValue <= 0) {
                            hurtValue = 1;
                        }
                        if (att.getSuck_hp() > 0.0f) {
                            deshp = SanGuoUtil.floatToint(hurtValue * att.getSuck_hp());
                            hurtValue += deshp;
                            att.increateHp(deshp);
                            tmpB2.add(new int[] { att.getIndexID(), deshp, 0 });
                        }
                        else if (att.getSuck_mp() > 0.0f) {
                            desmp = SanGuoUtil.floatToint(hurtValue * att.getSuck_mp());
                            att.increateMp(desmp);
                            rec.descreateMp(desmp);
                            tmpB2.add(new int[] { att.getIndexID(), 0, desmp });
                        }
                        rec.descreateHp(hurtValue, true);
                        if (att.getDisabled_ap() > 0.0f) {
                            rec.setDisabled_count(3.0f);
                            rec.setDis_ap(att.getDisabled_ap());
                        }
                        if (att.getBleed() > 0.0f && rec != null) {
                            rec.newAttack_Bleed();
                            int bleed2 = SanGuoUtil.floatToint(hurtValue * att.getBleed());
                            if (bleed2 <= 0) {
                                bleed2 = 1;
                            }
                            rec.setCommon_Attack_bleed(bleed2, 4);
                        }
                    }
                    if (xjhp > 0) {
                        hurtValue += xjhp;
                        tmpA2.add(new int[] { rec.getIndexID(), -hurtValue, -xjmp });
                    }
                    else if (desmp > 0) {
                        tmpA2.add(new int[] { rec.getIndexID(), -ljHurtCount, -desmp });
                    }
                    else {
                        tmpA2.add(new int[] { rec.getIndexID(), -ljHurtCount, 0 });
                    }
                    if (att.getJinfa() > 0.0f && FightLogic.rd.nextInt(100) <= att.getJinfa() * 100.0f) {
                        rec.setNo_caster(true);
                        rec.setNo_casterBout(2);
                        rec.setOld_choose_mode(rec.getFightManager().getChoose_mode());
                        rec.setChoose_mode(121);
                    }
                    if (att.getXuanyun() > 0.0f && FightLogic.rd.nextInt(100) <= att.getXuanyun() * 100.0f) {
                        rec.setStop_one_bout_xuanyun(true);
                    }
                    if (att.getAttack_fengyin() > 0.0f && FightLogic.rd.nextInt(100) <= att.getAttack_fengyin() * 100.0f) {
                        rec.smcgInit();
                        rec.setSmcgLock(true);
                        rec.setSmcgLockBout(2);
                    }
                    if (att.getAttack_hunluan() > 0.0f && FightLogic.rd.nextInt(100) <= att.getAttack_hunluan() * 100.0f) {
                        rec.luanInit();
                        rec.setLuan(true);
                        rec.setLuanBout(4);
                        rec.setSxjl(-0.3f);
                        att.setCaster_attack_hunluan(true);
                    }
                    if (att.getLijie() > 0.0f && !rec.isLiJie()) {
                        rec.ljInit();
                        rec.setLiJie(true);
                        rec.setLjBout(3);
                        rec.setLjsp(SanGuoUtil.floatToint(rec.getSp() * att.getLijie()));
                    }
                    if (att.getShifa() > 0.0f && FightLogic.rd.nextInt(100) <= att.getShifa() * 100.0f) {
                        lostmp = rec.getMp();
                        rec.descreateMp(lostmp);
                        tmpB2.add(new int[] { rec.getIndexID(), 0, -lostmp });
                    }
                    if (att.getShuangji() > 0.0f && FightLogic.rd.nextInt(100) <= att.getShuangji() * 100.0f) {
                        final FightAtt other2 = getLowestDF_Player(rec);
                        if (other2 != null) {
                            att.setCaster_shuangji(true);
                            int other_hurtValue2 = Formulary.getHurtValue(Formulary.getAttValue(att.getAp(), att.getSkillApMul(), false), Formulary.getRecValue(other2.getDf(), att.getIgnore_df()), other2.getKwldj() * (1.0f - att.getIgnore_df()), att.getCtl());
                            other_hurtValue2 = SanGuoUtil.floatToint((hurt + 1.0f) * other_hurtValue2);
                            if (other_hurtValue2 <= 0) {
                                other_hurtValue2 = 1;
                            }
                            other2.descreateHp(other_hurtValue2, true);
                            tmpA2.add(new int[] { other2.getIndexID(), -other_hurtValue2, 0 });
                        }
                    }
                    int c2 = 0;
                    int d2 = 0;
                    if (!att.isLuan() && att.getWu_du() > 0.0f) {
                        final FightBase fight2 = att.getFightManager();
                        final int[] queue2 = fight2.getFightqueueindex();
                        final ArrayList<FightQueue> fightqueues2 = (ArrayList<FightQueue>)fight2.getFightqueue();
                        final int l = 0;
                        for (int m = queue2.length - 1; m >= 0; --m) {
                            final FightQueue fightqueue2 = fightqueues2.get(queue2[m]);
                            if (fightqueue2 != null && (fightqueue2.getType() != 1 || fightqueue2.getKey() != att.getRoleid()) && (fightqueue2.getType() != 2 || fightqueue2.getKey() != att.getRoleid()) && fightqueue2.getKey() != att.getAttObject()) {
                                FightAtt otherRec2 = null;
                                if (att.getFightManager().getFightMode() == 2 || att.getFightManager().getFightMode() == 3) {
                                    if (fightqueue2.getType() == 1) {
                                        otherRec2 = (FightAtt) fight2.getPlayers().get(fightqueue2.getKey());
                                    }
                                    else if (fightqueue2.getType() == 2) {
                                        otherRec2 = (FightAtt) fight2.getCorteges().get(fightqueue2.getKey());
                                    }
                                    if (otherRec2 != null && otherRec2.getObjectSide() == att.getObjectSide()) {
                                        otherRec2 = null;
                                    }
                                }
                                else if (fightqueue2.getType() == 0) {
                                    otherRec2 = (FightAtt) fight2.getNpcs().get(fightqueue2.getKey());
                                }
                                if (otherRec2 != null && otherRec2.isAlive()) {
                                    wdhp = SanGuoUtil.floatToint((1.0f - otherRec2.getKd()) * att.getAp() * att.getWu_du());
                                    if (hurt != 0.0f) {
                                        wdhp = SanGuoUtil.floatToint((hurt + 1.0f) * wdhp);
                                    }
                                    if (att.isYongbing() && otherRec2.isYuanshe()) {
                                        wdhp = 1;
                                    }
                                    otherRec2.setWgjd(wdhp, lastBout + 1);
                                    if (wdhp == 0) {
                                        wdhp = 1;
                                    }
                                    otherRec2.descreateHp(wdhp, true);
                                    d2 += wdhp;
                                    final int[] tmp2 = { otherRec2.getIndexID(), -wdhp, 0 };
                                    tmpA2.add(tmp2);
                                    ++c2;
                                }
                            }
                        }
                    }
                    if (xjhp > 0) {
                        FightLogs.addLogs(att, rec, tmpA2, 21, ljCount, "玄伤连续攻击", "attobject玄伤连续攻击recobject" + ljHurtCount + "血," + xjmp + "法", 1);
                    }
                    else if (d2 > 0) {
                        FightLogs.addLogs(att, rec, tmpA2, 21, 0, "五毒连续攻击", "attobject五毒连续攻击recobject" + hurtValue + ",另毒中" + c2 + "目标,共伤" + d2 + "血", 1);
                    }
                    else {
                        FightLogs.addLogs(att, rec, tmpA2, 21, ljCount, "连续攻击", "attobject连续攻击recobject" + ljHurtCount + "血", 1);
                    }
                    if (deshp > 0) {
                        FightLogs.addLogs(att, att, tmpB2, 3, 1, "吸血", "attobject吸血" + deshp, 1);
                    }
                    if (desmp > 0) {
                        FightLogs.addLogs(att, att, tmpB2, 3, 2, "吸法", "attobject吸法" + desmp, 1);
                    }
                    if (lostmp > 0) {
                        FightLogs.addLogs(att, rec, tmpB2, 3, 3, "失法", "recobject失法" + desmp, 1);
                    }
                }
                else {
                    final ArrayList<int[]> tmpA = new ArrayList<int[]>();
                    final ArrayList<int[]> tmpB = new ArrayList<int[]>();
                    if (hurt != 0.0f) {
                        hurtValue = SanGuoUtil.floatToint((hurt + 1.0f) * hurtValue);
                    }
                    if (hurtValue <= 0) {
                        hurtValue = 1;
                    }
                    if (hurtValue >= 0) {
                        if (hurtValue <= 0) {
                            hurtValue = 1;
                        }
                        if (att.getSuck_hp() > 0.0f) {
                            deshp = SanGuoUtil.floatToint(hurtValue * att.getSuck_hp());
                            hurtValue += deshp;
                            att.increateHp(deshp);
                            tmpB.add(new int[] { att.getIndexID(), deshp, 0 });
                        }
                        else if (att.getSuck_mp() > 0.0f) {
                            desmp = SanGuoUtil.floatToint(hurtValue * att.getSuck_mp());
                            att.increateMp(desmp);
                            rec.descreateMp(desmp);
                            tmpB.add(new int[] { att.getIndexID(), 0, desmp });
                        }
                        rec.descreateHp(hurtValue, true);
                        if (att.getDisabled_ap() > 0.0f) {
                            rec.setDisabled_count(3.0f);
                            rec.setDis_ap(att.getDisabled_ap());
                        }
                        if (att.getBleed() > 0.0f && rec != null) {
                            rec.newAttack_Bleed();
                            int bleed = SanGuoUtil.floatToint(hurtValue * att.getBleed());
                            if (bleed <= 0) {
                                bleed = 1;
                            }
                            rec.setCommon_Attack_bleed(bleed, 4);
                        }
                    }
                    if (att.getJinfa() > 0.0f && FightLogic.rd.nextInt(100) <= att.getJinfa() * 100.0f) {
                        rec.setNo_caster(true);
                        rec.setNo_casterBout(2);
                        rec.setOld_choose_mode(rec.getFightManager().getChoose_mode());
                        rec.setChoose_mode(121);
                    }
                    if (att.getXuanyun() > 0.0f && FightLogic.rd.nextInt(100) <= att.getXuanyun() * 100.0f) {
                        rec.setStop_one_bout_xuanyun(true);
                    }
                    if (att.getAttack_fengyin() > 0.0f && FightLogic.rd.nextInt(100) <= att.getAttack_fengyin() * 100.0f) {
                        rec.smcgInit();
                        rec.setSmcgLock(true);
                        rec.setSmcgLockBout(2);
                    }
                    if (att.getAttack_hunluan() > 0.0f && FightLogic.rd.nextInt(100) <= att.getAttack_hunluan() * 100.0f) {
                        rec.luanInit();
                        rec.setLuan(true);
                        rec.setLuanBout(4);
                        rec.setSxjl(-0.3f);
                        att.setCaster_attack_hunluan(true);
                    }
                    if (xjhp > 0) {
                        hurtValue += xjhp;
                        tmpA.add(new int[] { rec.getIndexID(), -hurtValue, -xjmp });
                    }
                    else if (desmp > 0) {
                        tmpA.add(new int[] { rec.getIndexID(), -hurtValue, -desmp });
                    }
                    else {
                        tmpA.add(new int[] { rec.getIndexID(), -hurtValue, 0 });
                    }
                    if (att.getLijie() > 0.0f && !rec.isLiJie()) {
                        rec.ljInit();
                        rec.setLiJie(true);
                        rec.setLjBout(3);
                        rec.setLjsp(SanGuoUtil.floatToint(rec.getSp() * att.getLijie()));
                    }
                    if (att.getShifa() > 0.0f && FightLogic.rd.nextInt(100) <= att.getShifa() * 100.0f) {
                        lostmp = rec.getMp();
                        rec.descreateMp(lostmp);
                        tmpB.add(new int[] { rec.getIndexID(), 0, -lostmp });
                    }
                    if (att.getShuangji() > 0.0f && FightLogic.rd.nextInt(100) <= att.getShuangji() * 100.0f) {
                        final FightAtt other = getLowestDF_Player(rec);
                        if (other != null) {
                            att.setCaster_shuangji(true);
                            int other_hurtValue = Formulary.getHurtValue(Formulary.getAttValue(att.getAp(), att.getSkillApMul(), false), Formulary.getRecValue(other.getDf(), att.getIgnore_df()), other.getKwldj() * (1.0f - att.getIgnore_df()), att.getCtl());
                            other_hurtValue = SanGuoUtil.floatToint((hurt + 1.0f) * other_hurtValue);
                            if (other_hurtValue <= 0) {
                                other_hurtValue = 1;
                            }
                            other.descreateHp(other_hurtValue, true);
                            tmpA.add(new int[] { other.getIndexID(), -other_hurtValue, 0 });
                        }
                    }
                    int c = 0;
                    int d = 0;
                    if (!att.isLuan() && att.getWu_du() > 0.0f) {
                        final FightBase fight = att.getFightManager();
                        final int[] queue = fight.getFightqueueindex();
                        final ArrayList<FightQueue> fightqueues = (ArrayList<FightQueue>)fight.getFightqueue();
                        final int k = 0;
                        for (int i = queue.length - 1; i >= 0; --i) {
                            final FightQueue fightqueue = fightqueues.get(queue[i]);
                            if (fightqueue != null && (fightqueue.getType() != 1 || fightqueue.getKey() != att.getRoleid()) && (fightqueue.getType() != 2 || fightqueue.getKey() != att.getRoleid()) && fightqueue.getKey() != att.getAttObject()) {
                                FightAtt otherRec = null;
                                if (att.getFightManager().getFightMode() == 2 || att.getFightManager().getFightMode() == 3) {
                                    if (fightqueue.getType() == 1) {
                                        otherRec = (FightAtt) fight.getPlayers().get(fightqueue.getKey());
                                    }
                                    else if (fightqueue.getType() == 2) {
                                        otherRec = (FightAtt) fight.getCorteges().get(fightqueue.getKey());
                                    }
                                    if (otherRec != null && otherRec.getObjectSide() == att.getObjectSide()) {
                                        otherRec = null;
                                    }
                                }
                                else if (fightqueue.getType() == 0) {
                                    otherRec = (FightAtt) fight.getNpcs().get(fightqueue.getKey());
                                }
                                if (otherRec != null && otherRec.isAlive()) {
                                    wdhp = SanGuoUtil.floatToint((1.0f - otherRec.getKd()) * att.getAp() * att.getWu_du());
                                    if (hurt != 0.0f) {
                                        wdhp = SanGuoUtil.floatToint((hurt + 1.0f) * wdhp);
                                    }
                                    if (att.isYongbing() && otherRec.isYuanshe()) {
                                        wdhp = 1;
                                    }
                                    otherRec.setWgjd(wdhp, lastBout + 1);
                                    if (wdhp == 0) {
                                        wdhp = 1;
                                    }
                                    otherRec.descreateHp(wdhp, true);
                                    d += wdhp;
                                    final int[] tmp = { otherRec.getIndexID(), -wdhp, 0 };
                                    tmpA.add(tmp);
                                    ++c;
                                }
                            }
                        }
                    }
                    if (xjhp > 0) {
                        FightLogs.addLogs(att, rec, tmpA, 1, 0, "玄伤攻击", "attobject玄伤攻recobject" + hurtValue + "血," + xjmp + "法", 1);
                    }
                    else if (d > 0) {
                        FightLogs.addLogs(att, rec, tmpA, 1, 0, "五毒攻击", "attobject五毒攻recobject" + hurtValue + ",另毒中" + c + "目标,共伤" + d + "血", 1);
                    }
                    else {
                        FightLogs.addLogs(att, rec, tmpA, 1, 0, "普通攻击", "attobject攻recobject" + hurtValue + "血", 1);
                    }
                    if (deshp > 0) {
                        FightLogs.addLogs(att, att, tmpB, 3, 1, "吸血", "attobject吸血" + deshp, 1);
                    }
                    if (desmp > 0) {
                        FightLogs.addLogs(att, att, tmpB, 3, 2, "吸法", "attobject吸法" + desmp, 1);
                    }
                    if (lostmp > 0) {
                        FightLogs.addLogs(att, rec, tmpB, 3, 2, "失法", "recobject失法" + desmp, 1);
                    }
                }
                if (!rec.isAlive()) {
                    FightLogs.addLogs(att, rec, null, 30, rec.getIndexID(), "", "recobject被打败", 1);
                }
                if (att.getHeji() > 0.0f && FightLogic.rd.nextInt(100) <= att.getHeji() * 100.0f && rec.isAlive()) {
                    final ArrayList<int[]> tmpA = new ArrayList<int[]>();
                    final FightAtt other3 = getHighestAP_Player(att);
                    if (other3 != null) {
                        other3.setCaster_heji(true);
                        int other_hurtValue3 = Formulary.getHurtValue(Formulary.getAttValue(other3.getAp(), other3.getSkillApMul(), false), Formulary.getRecValue(rec.getDf(), other3.getIgnore_df()), rec.getKwldj() * (1.0f - other3.getIgnore_df()), att.getCtl());
                        other_hurtValue3 = SanGuoUtil.floatToint((hurt + 1.0f) * other_hurtValue3);
                        if (other_hurtValue3 <= 0) {
                            other_hurtValue3 = 1;
                        }
                        rec.descreateHp(other_hurtValue3, true);
                        tmpA.add(new int[] { rec.getIndexID(), -other_hurtValue3, 0 });
                        FightLogs.addLogs(other3, rec, tmpA, 1, 0, "合击", "attobject攻recobject" + other_hurtValue3 + "血", 1);
                    }
                }
                if (!rec.isLock() && !rec.isSmcgLock()) {
                    if (rec.isAlive() && (isFz(rec) || rec.getFanzhen() > 0.0f)) {
                        if (rec.getFanzhen() > 0.0f) {
                            hurtValue = SanGuoUtil.floatToint(rec.getFanzhen() * hurtValue);
                            if (hurtValue <= 0) {
                                hurtValue = 1;
                            }
                            att.descreateHp(hurtValue, false);
                            final ArrayList<int[]> tmpA = new ArrayList<int[]>();
                            tmpA.add(new int[] { att.getIndexID(), -hurtValue, 0 });
                            FightLogs.addLogs(rec, att, tmpA, 14, 0, "天赋反震", "attobject反震recobject" + hurtValue + "血", 1);
                        }
                        else {
                            if (hurt != 0.0f) {
                                hurtValue = SanGuoUtil.floatToint((hurt + 1.0f) * hurtValue);
                            }
                            if (hurtValue <= 0) {
                                hurtValue = 1;
                            }
                            att.descreateHp(hurtValue, false);
                            final ArrayList<int[]> tmpA = new ArrayList<int[]>();
                            tmpA.add(new int[] { att.getIndexID(), -hurtValue, 0 });
                            FightLogs.addLogs(rec, att, tmpA, 14, 0, "反震" + rec.getName(), "attobject反震recobject" + hurtValue + "血", 1);
                        }
                    }
                    if (rec.isAlive() && isFj(rec) && !att.isStop_one_bout_xuanmu() && !att.isStop_one_bout_xuanyun()) {
                        final ArrayList<int[]> tmpB3 = new ArrayList<int[]>();
                        int fjHurtValue = Formulary.getHurtValue(Formulary.getAttValue(rec.getAp(), rec.getSkillApMul(), false), Formulary.getRecValue(att.getDf(), rec.getIgnore_df()), att.getKwldj() * (1.0f - rec.getIgnore_df()), att.getCtl());
                        fjHurtValue = SanGuoUtil.floatToint(fjHurtValue * (1.0f + att.getUp_attack()));
                        fjHurtValue = SanGuoUtil.floatToint(fjHurtValue * (1.0f - att.getDis_ap()));
                        if (hurt != 0.0f) {
                            fjHurtValue = SanGuoUtil.floatToint((hurt + 1.0f) * fjHurtValue);
                        }
                        if (fjHurtValue <= 0) {
                            fjHurtValue = 1;
                        }
                        att.descreateHp(fjHurtValue, true);
                        if (rec.getDisabled_ap() > 0.0f) {
                            att.setDisabled_count(3.0f);
                            att.setDis_ap(rec.getDisabled_ap());
                        }
                        final ArrayList<int[]> tmpA3 = new ArrayList<int[]>();
                        tmpA3.add(new int[] { att.getIndexID(), -fjHurtValue, 0 });
                        FightLogs.addLogs(rec, att, tmpA3, 13, 0, "反击" + att.getName(), "attobject反击recobject" + fjHurtValue + "血", 1);
                    }
                }
                if (!att.isAlive()) {
                    FightLogs.addLogs(att, null, null, 30, att.getIndexID(), "", "attobject被打败", 1);
                }
            }
            else {
                final ArrayList<int[]> tmpA4 = new ArrayList<int[]>();
                tmpA4.add(new int[] { rec.getIndexID(), 0, 0 });
                FightLogs.addLogs(att, rec, tmpA4, 1, 0, "普通攻击", "attobject攻recobject未中", 1);
            }
        }
        else if (att.getObjectType() != 0) {
            Session ses = null;
            if (att.getObjectType() == 1) {
                ses = Session.getSession(att.getRoleid());
            }
            else if (att.getObjectType() == 2) {
                ses = Session.getSession(att.getMasterId());
            }
            FightBoutLogs boutlogs = null;
            try {
                boutlogs = (FightBoutLogs)ses.getAttribute("fightlogs");
            }
            catch (Exception e) {
                boutlogs = null;
            }
            if (ses != null) {
                if (boutlogs == null) {
                    ses.setAttribute("fightlogs", (Object)new FightBoutLogs(att.getFightManager().getBout()));
                }
                else if (boutlogs.getContent() == null) {
                    ses.setAttribute("fightlogs", (Object)new FightBoutLogs(att.getFightManager().getBout()));
                }
                else if (boutlogs.getContent().size() == 0) {
                    ses.setAttribute("fightlogs", (Object)new FightBoutLogs(att.getFightManager().getBout()));
                }
            }
        }
    }
    
    private static FightAtt getLowestDF_Player(final FightAtt rec) {
        FightAtt lowest = null;
        final Hashtable corteges = rec.getFightManager().getCorteges();
        final Hashtable players = rec.getFightManager().getPlayers();
        final ArrayList<FightAtt> npcs = (ArrayList<FightAtt>)rec.getFightManager().getNpcs();
        Enumeration e = players.elements();
        while (e.hasMoreElements()) {
            final FightAtt playerAtt = (FightAtt) e.nextElement();
            if (rec.getObjectSide() == playerAtt.getObjectSide() && rec.getIndexID() != playerAtt.getIndexID() && playerAtt.getIndexID() < 4 && playerAtt.isAlive()) {
                if (lowest == null) {
                    lowest = playerAtt;
                }
                else {
                    if (lowest.getDf() <= playerAtt.getDf()) {
                        continue;
                    }
                    lowest = playerAtt;
                }
            }
        }
        e = corteges.elements();
        while (e.hasMoreElements()) {
            final FightAtt cortegesAtt = (FightAtt) e.nextElement();
            if (rec.getObjectSide() == cortegesAtt.getObjectSide() && rec.getIndexID() != cortegesAtt.getIndexID() && cortegesAtt.getIndexID() < 4 && cortegesAtt.isAlive()) {
                if (lowest == null) {
                    lowest = cortegesAtt;
                }
                else {
                    if (lowest.getDf() <= cortegesAtt.getDf()) {
                        continue;
                    }
                    lowest = cortegesAtt;
                }
            }
        }
        if (npcs != null) {
            for (final FightAtt npcFBean : npcs) {
                if (rec.getObjectSide() == npcFBean.getObjectSide() && rec.getIndexID() != npcFBean.getIndexID() && npcFBean.getIndexID() < 4 && npcFBean.isAlive()) {
                    if (lowest == null) {
                        lowest = npcFBean;
                    }
                    else {
                        if (lowest.getDf() <= npcFBean.getDf()) {
                            continue;
                        }
                        lowest = npcFBean;
                    }
                }
            }
        }
        return lowest;
    }
    
    private static FightAtt getLowestHP_Player(final FightAtt rec) {
        FightAtt lowest = null;
        final Hashtable corteges = rec.getFightManager().getCorteges();
        final Hashtable players = rec.getFightManager().getPlayers();
        Enumeration e = players.elements();
        while (e.hasMoreElements()) {
            final FightAtt playerAtt = (FightAtt) e.nextElement();
            if (rec.getObjectSide() == playerAtt.getObjectSide() && playerAtt.getIndexID() >= 4 && playerAtt.isAlive()) {
                if (lowest == null) {
                    lowest = playerAtt;
                }
                else {
                    if (lowest.getHp() / lowest.getMaxHp() <= playerAtt.getHp() / playerAtt.getMaxHp()) {
                        continue;
                    }
                    lowest = playerAtt;
                }
            }
        }
        e = corteges.elements();
        while (e.hasMoreElements()) {
            final FightAtt cortegesAtt = (FightAtt) e.nextElement();
            if (rec.getObjectSide() == cortegesAtt.getObjectSide() && cortegesAtt.getIndexID() >= 4 && cortegesAtt.isAlive()) {
                if (lowest == null) {
                    lowest = cortegesAtt;
                }
                else {
                    if (lowest.getHp() / lowest.getMaxHp() <= cortegesAtt.getHp() / cortegesAtt.getMaxHp()) {
                        continue;
                    }
                    lowest = cortegesAtt;
                }
            }
        }
        return lowest;
    }
    
    private static FightAtt getHighestAP_Player(final FightAtt att) {
        FightAtt highest = null;
        final boolean find = false;
        final Hashtable corteges = att.getFightManager().getCorteges();
        final Hashtable players = att.getFightManager().getPlayers();
        Enumeration e = players.elements();
        while (e.hasMoreElements()) {
            final FightAtt playerAtt = (FightAtt) e.nextElement();
            if (att.getObjectSide() == playerAtt.getObjectSide() && att.getIndexID() != playerAtt.getIndexID() && playerAtt.getIndexID() >= 4 && playerAtt.isAlive()) {
                if (highest == null) {
                    highest = playerAtt;
                }
                else {
                    if (highest.getAp() >= playerAtt.getAp()) {
                        continue;
                    }
                    highest = playerAtt;
                }
            }
        }
        e = corteges.elements();
        while (e.hasMoreElements()) {
            final FightAtt cortegesAtt = (FightAtt) e.nextElement();
            if (att.getObjectSide() == cortegesAtt.getObjectSide() && att.getIndexID() != cortegesAtt.getIndexID() && cortegesAtt.getIndexID() >= 4 && cortegesAtt.isAlive()) {
                if (highest == null) {
                    highest = cortegesAtt;
                }
                else {
                    if (highest.getAp() >= cortegesAtt.getAp()) {
                        continue;
                    }
                    highest = cortegesAtt;
                }
            }
        }
        return highest;
    }
    
    private static void skillAttack(final FightAtt att, final FightAtt rec) {
        if (!att.isLock() && !att.isSmcgLock() && !att.isNo_caster()) {
            UserSkill skill = null;
            if (att.isAINpc()) {
                skill = att.getAiNpcSkill(att.getAttId());
            }
            else if (att.getObjectType() == 1) {
                if (att.isZLRole()) {
                    skill = SkillLogic.getUserSkillBySkillid(att.getZlId(), att.getAttId());
                }
                else {
                    skill = SkillLogic.getUserSkillBySkillid(att.getRoleid(), att.getAttId());
                }
            }
            else if (att.getObjectType() == 2) {
                if (att.isMercenary()) {
                    skill = att.getMercenarySkill();
                }
                else {
                    if (att.isZLRole()) {
                        skill = SkillLogic.getCortegeSkillBySkillid(att.getZlId(), att.getAttId());
                    }
                    else {
                        skill = SkillLogic.getCortegeSkillBySkillid(att.getRoleid(), att.getAttId());
                    }
                    if (skill == null) {
                        skill = new UserSkill();
                        skill.setSkillid(att.getAttId());
                        skill.setEffecttype(SkillEffect.EFFECTTYPE_COMMAND);
                        skill.setGrade(1);
                        if (att.getRoleid() == 546) {
                            skill.setUseCount(200);
                            skill.setName("三昧真火");
                        }
                        else if (att.getRoleid() == 547) {
                            skill.setUseCount(200);
                            skill.setName("舍生取义");
                        }
                        else if (att.getRoleid() == 505) {
                            skill.setUseCount(100);
                            skill.setName("舍生取义");
                        }
                        else if (att.getRoleid() == 573) {
                            skill.setUseCount(100);
                            skill.setName("三昧真火");
                        }
                    }
                }
            }
            else if (att.getObjectType() == 0) {
                skill = SkillLogic.getNpcSkillBySkillid(att.getRoleid(), att.getAttId());
            }
            if (skill != null) {
                boolean a = false;
                if (att.getObjectType() == 1) {
                    if (skill.getEffecttype() == SkillEffect.EFFECTTYPE_HUAJING) {
                        a = SkillLogic.allowSkill_Huajing(att.getBaseRoletype(), att.getMp(), skill.getTypeid(), skill.getUseCount());
                    }
                    else {
                        a = SkillLogic.allowSkill(att.getBaseRoletype(), att.getMp(), skill.getGrade(), skill.getUseCount(), skill.getTypeid());
                    }
                }
                else if (att.getObjectType() == 2) {
                    if (skill.getEffecttype() == SkillEffect.EFFECTTYPE_HUAJING) {
                        a = SkillLogic.cortegeAllowSkill_Huajing(att.getBaseRoletype(), att.getMp(), skill.getUseCount());
                    }
                    else {
                        a = SkillLogic.cortegeAllowSkill(att.getBaseRoletype(), att.getMp(), skill.getGrade(), skill.getUseCount());
                    }
                    if (att.getRoleid() == 546 || att.getRoleid() == 547 || att.getRoleid() == 573 || att.getRoleid() == 505) {
                        a = true;
                    }
                }
                else if (att.getObjectType() == 0) {
                    a = true;
                }
                if (att.isAINpc()) {
                    a = true;
                }
                if (a) {
                    switch (skill.getSkillid()) {
                        case 1: {
                            SkillEffect.ws_Skill_1_ID1_Effect(skill, att, rec);
                            break;
                        }
                        case 7: {
                            SkillEffect.ws_lbwb(skill, att, rec);
                            break;
                        }
                        case 10: {
                            SkillEffect.ws_Skill_4_ID10_Effect(skill, att, rec);
                            break;
                        }
                        case 9: {
                            SkillEffect.ws_Skill_5_ID9_Effect(skill, att, rec);
                            break;
                        }
                        case 15: {
                            SkillEffect.ws_Skill_6_ID15_Effect(skill, att, rec);
                            break;
                        }
                        case 5: {
                            SkillEffect.wr_Skill_1_ID5_Effect(skill, att, rec);
                            break;
                        }
                        case 6: {
                            SkillEffect.wr_adcc(skill, att, rec);
                            break;
                        }
                        case 11: {
                            SkillEffect.wr_Skill_4_ID11_Effect(skill, att, rec);
                            break;
                        }
                        case 12: {
                            SkillEffect.wr_Skill_5_ID12_Effect(skill, att, rec);
                            break;
                        }
                        case 16: {
                            SkillEffect.wr_Skill_6_ID16_Effect(skill, att, rec);
                            break;
                        }
                        case 3: {
                            SkillEffect.yr_Skill_1_ID3_Effect(skill, att, rec);
                            break;
                        }
                        case 8: {
                            SkillEffect.yr_Skill_3_ID8_Effect(skill, att, rec);
                            break;
                        }
                        case 13: {
                            SkillEffect.yr_Skill_4_ID13_Effect(skill, att, rec);
                            break;
                        }
                        case 14: {
                            SkillEffect.yr_Skill_5_ID14_Effect(skill, att, rec);
                            break;
                        }
                        case 17: {
                            SkillEffect.yr_Skill_6_ID17_Effect(skill, att, rec);
                            break;
                        }
                    }
                }
                else {
                    FightLogs.addLogs(att, null, null, 15, skill.getSkillid(), "法力不足,技能失败", "attobject法力不够,无法使用" + skill.getName() + "技能", 1);
                }
            }
        }
        else if (att.getObjectType() != 0) {
            Session ses = null;
            if (att.getObjectType() == 1) {
                ses = Session.getSession(att.getRoleid());
            }
            else if (att.getObjectType() == 2) {
                ses = Session.getSession(att.getMasterId());
            }
            FightBoutLogs boutlogs = null;
            try {
                boutlogs = (FightBoutLogs)ses.getAttribute("fightlogs");
            }
            catch (Exception e) {
                boutlogs = null;
            }
            if (ses != null) {
                if (boutlogs == null) {
                    ses.setAttribute("fightlogs", (Object)new FightBoutLogs(att.getFightManager().getBout()));
                }
                else if (boutlogs.getContent() == null) {
                    ses.setAttribute("fightlogs", (Object)new FightBoutLogs(att.getFightManager().getBout()));
                }
                else if (boutlogs.getContent().size() == 0) {
                    ses.setAttribute("fightlogs", (Object)new FightBoutLogs(att.getFightManager().getBout()));
                }
            }
        }
    }
    
    private static int[] goodsIncreateAtt(final FightAtt att, final Goods_Bean goods) {
        final int[] add_hp_mp = new int[2];
        int hp = 0;
        int mp = 0;
        if (goods.getAdd_hp() > 0) {
            hp = goods.getAdd_hp();
        }
        else if (goods.getAdd_hp_rate() > 0) {
            hp = SanGuoUtil.floatToint(goods.getAdd_hp_rate() / 100.0f * att.getMaxHp());
        }
        if (goods.getAdd_mp() > 0) {
            mp = goods.getAdd_mp();
        }
        else if (goods.getAdd_mp_rate() > 0) {
            mp = SanGuoUtil.floatToint(goods.getAdd_mp_rate() / 100.0f * att.getMaxMp());
        }
        if (hp > 0) {
            att.increateHp(hp);
            add_hp_mp[0] = hp;
        }
        if (mp > 0) {
            att.increateMp(mp);
            add_hp_mp[1] = mp;
        }
        return add_hp_mp;
    }
    
    private static void useGoods(final FightAtt att, final FightAtt rec) {
        if (att.isAlive() && !att.isSmcgLock()) {
            if (rec.getObjectType() == 1 || rec.isAlive()) {
                MyGoodsBean goods = null;
                if (att.getObjectType() == 1) {
                    goods = Goods_Logic.getMyGoods(att.getRoleid(), att.getAttId());
                }
                else if (att.getObjectType() == 2) {
                    if (att.isMercenary()) {
                        goods = new MyGoodsBean();
                        goods.setNum(1);
                        goods.setName("护命丹");
                        goods.setId(att.getAttId());
                        goods.setAdd_hp_rate(55);
                    }
                    else {
                        goods = Goods_Logic.getMyGoods(att.getMasterId(), att.getAttId());
                    }
                }
                if (goods != null && goods.getNum() + goods.getBd_num() > 0) {
                    final int[] add_hp_mp = goodsIncreateAtt(rec, (Goods_Bean)goods);
                    String str = "";
                    if (add_hp_mp[0] > 0) {
                        str = String.valueOf(str) + "气血值加" + add_hp_mp[0] + "点";
                    }
                    if (add_hp_mp[1] > 0) {
                        str = String.valueOf(str) + "法力值加" + add_hp_mp[1] + "点";
                    }
                    if (att.getAttObjectType() == 1 && att.getRoleid() == rec.getRoleid()) {
                        final ArrayList<int[]> tmpA = new ArrayList<int[]>();
                        tmpA.add(new int[] { att.getIndexID(), add_hp_mp[0], add_hp_mp[1] });
                        FightLogs.addLogs(att, att, tmpA, 3, goods.getType(), "使用" + goods.getName(), "attobject使用" + goods.getName() + "," + str, 1);
                    }
                    else {
                        final ArrayList<int[]> tmpA = new ArrayList<int[]>();
                        tmpA.add(new int[] { rec.getIndexID(), add_hp_mp[0], add_hp_mp[1] });
                        FightLogs.addLogs(att, rec, tmpA, 3, goods.getType(), "使用" + goods.getName(), "attobject给recobject使用" + goods.getName() + "," + str, 1);
                    }
                    if (att.getObjectType() == 1) {
                        if (goods.getBd_num() > 0) {
                            BdSilverLogic.userAddBinDingGoods(att.getRoleid(), att.getAttId(), -1, 70);
                        }
                        else {
                            Goods_Logic.userAddGoods(att.getRoleid(), att.getAttId(), -1, 70);
                        }
                    }
                    else if (att.getObjectType() == 2) {
                        if (goods.getBd_num() > 0) {
                            BdSilverLogic.userAddBinDingGoods(att.getMasterId(), att.getAttId(), -1, 70);
                        }
                        else {
                            Goods_Logic.userAddGoods(att.getMasterId(), att.getAttId(), -1, 70);
                        }
                    }
                }
                else {
                    FightLogs.addLogs(att, null, null, 16, 0, "物品已用完", "attobject物品使用完", 1);
                }
            }
        }
        else if (att.getObjectType() != 0) {
            Session ses = null;
            if (att.getObjectType() == 1) {
                ses = Session.getSession(att.getRoleid());
            }
            else if (att.getObjectType() == 2) {
                ses = Session.getSession(att.getMasterId());
            }
            FightBoutLogs boutlogs = null;
            try {
                boutlogs = (FightBoutLogs)ses.getAttribute("fightlogs");
            }
            catch (Exception e) {
                boutlogs = null;
            }
            if (ses != null) {
                if (boutlogs == null) {
                    ses.setAttribute("fightlogs", (Object)new FightBoutLogs(att.getFightManager().getBout()));
                }
                else if (boutlogs.getContent() == null) {
                    ses.setAttribute("fightlogs", (Object)new FightBoutLogs(att.getFightManager().getBout()));
                }
                else if (boutlogs.getContent().size() == 0) {
                    ses.setAttribute("fightlogs", (Object)new FightBoutLogs(att.getFightManager().getBout()));
                }
            }
        }
    }
    
    private static void catchNpc(final FightAtt att, final FightAtt rec) {
        boolean catchnpc = false;
        if (!att.isLock() && !att.isSmcgLock() && !rec.isSmcgLock()) {
            if (HDUtil.isActivitysNpc(rec.getRoleid())) {
                FightLogs.addLogs(att, null, null, 17, rec.getIndexID(), String.valueOf(rec.getName()) + "不能招降1", "attobject招降失败", 1);
                return;
            }
            final NPCBean n = NPCLogic.getNpcInfo(rec.getRoleid());
            if (n == null) {
                FightLogs.addLogs(att, rec, null, 17, rec.getIndexID(), "招降失败", "attobject招降失败", 1);
                return;
            }
            if ((n.getSort() == 4 || n.getSort() == 3) && n.getName().indexOf("元神") == -1) {
                if (att.getAttId() == 1) {
                    int gcount = Goods_Logic.userAddGoods(att.getRoleid(), 153, -1, 4);
                    if (gcount == -1) {
                        gcount = Goods_Logic.userAddGoods(att.getRoleid(), 68, -1, 4);
                    }
                }
                else if (att.getAttId() == 2) {
                    Goods_Logic.userAddGoods(att.getRoleid(), 69, -1, 4);
                }
                FightLogs.addLogs(att, null, null, 17, rec.getIndexID(), String.valueOf(n.getName()) + "不能招降2", "attobject招降失败", 1);
                return;
            }
            if (att.getMp() >= 20 * rec.getLvl()) {
                if (rec.getNpcsort() == 5 && rec.getLvl() - att.getLvl() <= 10) {
                    if (catchNpcMzl(att, rec)) {
                        catchnpc = true;
                    }
                }
                else if (rec.getNpcsort() == 4) {
                    if (att.getAttId() == 1) {
                        if (FightLogic.rd.nextInt(100) < (1.1 - rec.getCzl()) * 1000.0) {
                            catchnpc = true;
                        }
                    }
                    else if (att.getAttId() == 2 && FightLogic.rd.nextInt(100) < 50) {
                        catchnpc = true;
                    }
                }
                else if (rec.getNpcsort() == 3 && FightLogic.rd.nextInt(100) < (1.2 - rec.getCzl()) * 500.0 && att.getAttId() == 2) {
                    catchnpc = true;
                }
                att.descreateMp(20 * rec.getLvl());
                if (catchnpc) {
                    rec.setHpZero();
                    int id = 0;
                    if (att.getObjectType() == 1) {
                        id = CortegeLogic.insertCortege(att.getRoleid(), rec.getRoleid(), 1);
                    }
                    else if (att.getObjectType() == 2) {
                        id = CortegeLogic.insertCortege(att.getMasterId(), rec.getRoleid(), 1);
                    }
                    if (id > 0) {
                        FightLogs.addLogs(att, rec, null, 6, rec.getIndexID(), "招降" + rec.getName(), "attobject已成功收降仙宠", 1);
                    }
                    else {
                        FightLogs.addLogs(att, rec, null, 17, rec.getIndexID(), "招降" + rec.getName() + "失败", "attobject招收仙宠出现错误", 1);
                    }
                }
                else {
                    FightLogs.addLogs(att, rec, null, 17, rec.getIndexID(), "招降" + rec.getName() + "失败", "attobject招收仙宠失败", 1);
                }
                if (att.getAttId() == 1) {
                    int gcount = Goods_Logic.userAddGoods(att.getRoleid(), 153, -1, 4);
                    if (gcount == -1) {
                        gcount = Goods_Logic.userAddGoods(att.getRoleid(), 68, -1, 4);
                    }
                }
                else if (att.getAttId() == 2) {
                    Goods_Logic.userAddGoods(att.getRoleid(), 69, -1, 4);
                }
            }
            else {
                FightLogs.addLogs(att, rec, null, 17, rec.getIndexID(), "法力不足,招降失败", "attobject招降失败", 1);
            }
        }
        else if (att.getObjectType() != 0) {
            Session ses = null;
            if (att.getObjectType() == 1) {
                ses = Session.getSession(att.getRoleid());
            }
            else if (att.getObjectType() == 2) {
                ses = Session.getSession(att.getMasterId());
            }
            FightBoutLogs boutlogs = null;
            try {
                boutlogs = (FightBoutLogs)ses.getAttribute("fightlogs");
            }
            catch (Exception e) {
                boutlogs = null;
            }
            if (ses != null) {
                if (boutlogs == null) {
                    ses.setAttribute("fightlogs", (Object)new FightBoutLogs(att.getFightManager().getBout()));
                }
                else if (boutlogs.getContent() == null) {
                    ses.setAttribute("fightlogs", (Object)new FightBoutLogs(att.getFightManager().getBout()));
                }
                else if (boutlogs.getContent().size() == 0) {
                    ses.setAttribute("fightlogs", (Object)new FightBoutLogs(att.getFightManager().getBout()));
                }
            }
        }
    }
    
    private static void playerFlee(final FightAtt att) {
        if (!att.isSmcgLock()) {
            boolean can_Flee = true;
            final Session ses = Session.getSessionBySid(att.getSid());
            if (ses != null) {
                final FightBoutLogs boutlog = (FightBoutLogs)ses.getAttribute("fightlogs");
                if (boutlog != null) {
                    final ArrayList<BoutLogs> list = (ArrayList<BoutLogs>)boutlog.getContent();
                    for (final BoutLogs bout : list) {
                        if (bout.getAct_type() == 4) {
                            can_Flee = false;
                            break;
                        }
                    }
                }
            }
            final FightBase fight = FightSessionManager.getBoutFight(User.getFightKey(att.getSid()));
            boolean vsplayer = false;
            if (fight != null && fight.getFightMode() != 0 && fight.getFightMode() != 1 && fight.getFightMode() != 10) {
                vsplayer = true;
            }
            if (FightLogic.rd.nextInt(100) < 33 && can_Flee && !vsplayer) {
                final TeamSession team = TeamSession.getMyTeam(att.getRoleid());
                if (team != null) {
                    if (team.getCaptainId() == att.getRoleid()) {
                        FightLogs.addLogs(att, null, null, 4, 0, "", "队长跳跑,本次战斗结束", 1);
                        att.getFightManager().setForceOver(true);
                    }
                    else {
                        TeamLogic.fallOut(att.getSid());
                        FightLogs.addLogs(att, null, null, 4, 0, "", "attobject已经逃跑,被踢除队伍", 1);
                    }
                }
                else {
                    FightLogs.addLogs(att, null, null, 4, 0, "", "attobject已经逃跑", 1);
                }
                att.setFlee(true);
            }
            else {
                FightLogs.addLogs(att, null, null, 18, 0, "逃跑失败", "attobject逃跑失败", 1);
            }
        }
        else if (att.getObjectType() != 0) {
            Session ses2 = null;
            if (att.getObjectType() == 1) {
                ses2 = Session.getSession(att.getRoleid());
            }
            else if (att.getObjectType() == 2) {
                ses2 = Session.getSession(att.getMasterId());
            }
            FightBoutLogs boutlogs = null;
            try {
                boutlogs = (FightBoutLogs)ses2.getAttribute("fightlogs");
            }
            catch (Exception e) {
                boutlogs = null;
            }
            if (ses2 != null) {
                if (boutlogs == null) {
                    ses2.setAttribute("fightlogs", (Object)new FightBoutLogs(att.getFightManager().getBout()));
                }
                else if (boutlogs.getContent() == null) {
                    ses2.setAttribute("fightlogs", (Object)new FightBoutLogs(att.getFightManager().getBout()));
                }
                else if (boutlogs.getContent().size() == 0) {
                    ses2.setAttribute("fightlogs", (Object)new FightBoutLogs(att.getFightManager().getBout()));
                }
            }
        }
    }
    
    public static void setReliveSite(final String sid) {
        if (User.getReliveSite(sid) != 0) {
            SiteLogic.setUserCurSite(sid, User.getReliveSite(sid));
        }
        else {
            SiteLogic.setUserCurSite(sid, User.getUserFromSiteId(sid));
        }
    }
    
    private static void updateCortegeAtt(final FightAtt cortege) {
        if (cortege.getObjectType() == 2) {
            CortegeLogic.updateCortegeAtt(cortege.getRoleid(), cortege.getMp(), cortege.getHp(), cortege.getExp(), cortege.getMqd());
            CortegeLogic.terminateCortegeList(cortege.getMasterId());
        }
    }
    
    public static void updateRoleAtt(final FightAtt fightAtt) {
        if (fightAtt.isPlayer()) {
            RoleDAO.updateRoleAtt(fightAtt.getRoleid(), fightAtt.getHp(), (fightAtt.getMp() < 0) ? 0 : fightAtt.getMp(), fightAtt.getExp(), fightAtt.getIncMoney(), fightAtt.getSinew(), fightAtt.getToday_fight_c());
        }
    }
    
    public static void updateFullRoleAtt(final FightAtt fightAtt) {
        if (fightAtt.isPlayer()) {
            RoleDAO.updateRoleAtt(fightAtt.getRoleid(), fightAtt.getMaxHp(), fightAtt.getMaxMp(), fightAtt.getExp(), 0, fightAtt.getSinew(), fightAtt.getToday_fight_c());
            User.reloadUserRole(fightAtt.getSid());
            final Session ses = Session.getSessionBySid(fightAtt.getSid());
            if (ses != null) {
                ses.setAttribute("need_clear_buf", (Object)"1");
            }
        }
    }
    
    public static void updateFullRoleAttIsVip(final FightAtt fightAtt) {
        if (fightAtt.isPlayer()) {
            RoleDAO.updateRoleAtt(fightAtt.getRoleid(), fightAtt.getMaxHp(), fightAtt.getMaxMp(), fightAtt.getExp(), fightAtt.getIncMoney(), fightAtt.getSinew(), fightAtt.getToday_fight_c());
            User.reloadUserRole(fightAtt.getSid());
            final Session ses = Session.getSessionBySid(fightAtt.getSid());
            if (ses != null) {
                ses.setAttribute("need_clear_buf", (Object)"1");
            }
        }
    }
    
    public static FightAtt loadPlayerFightAtt(final String sid, final int pk_type) {
        final Session ses = Session.getSession(sid);
        FightAtt att = null;
        if (ses != null) {
            final UserManager cache = (UserManager)ses.getAttribute(SanGuoUtil.USER_MANAGER);
            if (cache != null && cache.getUserRole() != null) {
                final UserRole user = cache.getUserRole();
                if (user != null) {
                    att = new FightAtt(user, 1);
                    att.setSid(sid);
                    att.setMaxHp(User.getMaxHp(sid));
                    att.setMaxMp(User.getMaxMp(sid));
                    att.setAp(User.getAp(sid));
                    att.setSp(User.getSp(sid));
                    att.setDF(User.getDf(sid));
                    att.setMp_p(User.getMp_p(sid));
                    final Role role = RoleLogic.getRoleType(user.getRoletype());
                    att.setMzl(role.getMzl());
                    att.setLjl(role.getLjl());
                    att.setWlbjl(role.getWlbjl());
                    att.setFjl(role.getFjl());
                    att.setZml(role.getZml());
                    att.setFsbjl(role.getFsbjl());
                    att.setFzl(role.getFzl());
                    att.setDsl(role.getDsl());
                    att.setKwldj(role.getKwldj());
                    att.setKxhp(role.getKxhp());
                    att.setKrl(role.getKrl());
                    att.setKwb(role.getKwb());
                    att.setKwk(role.getKwk());
                    att.setKfjn(role.getKfjn());
                    att.setKfs(role.getKfs());
                    att.setKyh(role.getKyh());
                    att.setKd(role.getKd());
                    att.setKll(role.getKll());
                    att.setKss(role.getKss());
                    att.setSex(user.getSex());
                    if (User.getUserCurSiteId(ses.getSid()) == 50) {
                        att.setHasupdate(1);
                        att.setModeid(User.getModeid(ses.getSid()));
                    }
                    else if (pk_type == 11 || pk_type == 10 || pk_type == 1 || pk_type == 0) {
                        att.setModeid(User.getModeid(sid));
                        if (User.getMyModeid(ses.getSid()) > 0 || User.getMisMode(ses.getSid()) > 0) {
                            att.setHasupdate(1);
                            if (User.getMisMode(ses.getSid()) > 0) {
                                att.setModeid(User.getMisMode(ses.getSid()));
                            }
                        }
                    }
                    else if (User.getMyModeid(ses.getSid()) > 0) {
                        att.setModeid(User.getMyModeid(ses.getSid()));
                    }
                    else {
                        att.setModeid(User.getModeid(sid));
                    }
                    att.setArm_id(User.getArm_id(sid));
                    att.setWood(5);
                    final ArmingIncAttValueTemp incAtttemp = RoleLogic.getRoleOtherFightAtt(ses.getRoleid());
                    att.incWood(incAtttemp.getWood());
                    if (incAtttemp.getR_mz() > 0.0f) {
                        att.incMzl_arming(incAtttemp.getR_mz());
                    }
                    if (incAtttemp.getR_bj() > 0.0f) {
                        att.incWlbjl_arming(incAtttemp.getR_bj());
                    }
                    if (incAtttemp.getR_fj() > 0.0f) {
                        att.incFjl_arming(incAtttemp.getR_fj());
                    }
                    if (incAtttemp.getR_zm() > 0.0f) {
                        att.incZml_arming(incAtttemp.getR_zm());
                    }
                    if (incAtttemp.getR_mf() > 0.0f) {
                        att.incFsbjl_arming(incAtttemp.getR_mf());
                    }
                    if (incAtttemp.getR_fz() > 0.0f) {
                        att.incFzl_arming(incAtttemp.getR_fz());
                    }
                    if (incAtttemp.getR_hb() > 0.0f) {
                        att.incDsl_arming(incAtttemp.getR_hb());
                    }
                    if (incAtttemp.getR_lj() > 0.0f) {
                        att.incLjl_arming(incAtttemp.getR_lj());
                    }
                    if (incAtttemp.getLj_count() > 0) {
                        att.setLj_count_arming(incAtttemp.getLj_count());
                    }
                    if (incAtttemp.getK_wl() > 0.0f) {
                        att.incKwldj_arming(incAtttemp.getK_wl());
                    }
                    if (incAtttemp.getK_xi() > 0.0f) {
                        att.incKxhp_arming(incAtttemp.getK_xi());
                    }
                    if (incAtttemp.getK_feng() > 0.0f) {
                        att.incKfjn_arming(incAtttemp.getK_feng());
                    }
                    if (incAtttemp.getK_luan() > 0.0f) {
                        att.incKrl_arming(incAtttemp.getK_luan());
                    }
                    if (incAtttemp.getK_wei() > 0.0f) {
                        att.incKwk_arming(incAtttemp.getK_wei());
                    }
                    if (incAtttemp.getK_fa() > 0.0f) {
                        att.incKfs_arming(incAtttemp.getK_fa());
                    }
                    if (incAtttemp.getK_yao() > 0.0f) {
                        att.incKyh_arming(incAtttemp.getK_yao());
                    }
                    if (incAtttemp.getK_du() > 0.0f) {
                        att.incKd_arming(incAtttemp.getK_du());
                    }
                    if (incAtttemp.getK_ll() > 0.0f) {
                        att.incKll_arming(incAtttemp.getK_ll());
                    }
                    if (incAtttemp.getK_ss() > 0.0f) {
                        att.incKss_arming(incAtttemp.getK_ss());
                    }
                }
            }
        }
        return att;
    }
    
    public static FightAtt loadPlayerFightAtt(final int roleid, final int siteid, final int pk_type) {
        FightAtt att = null;
        final UserRole user = User.loadUserRole(roleid);
        if (user != null) {
            user.setId(-10000);
            user.setHp(User.getMaxHp(roleid, user.getRoletype(), user.getLvl(), user.getHp_p()));
            user.setMp(User.getMaxMp(roleid, user.getRoletype(), user.getLvl(), user.getMp_p()));
            att = new FightAtt(user, 1);
            att.setMaxHp(User.getMaxHp(roleid, user.getRoletype(), user.getLvl(), user.getHp_p()));
            att.setMaxMp(User.getMaxMp(roleid, user.getRoletype(), user.getLvl(), user.getMp_p()));
            att.setAp(User.getAp(roleid, user.getRoletype(), user.getLvl(), user.getAp_p()));
            att.setSp(User.getSp(roleid, user.getRoletype(), user.getSp_p()));
            att.setDF(User.getDf(roleid, user.getHp_p()));
            att.setZlId(roleid);
            final Role role = RoleLogic.getRoleType(user.getRoletype());
            att.setMzl(role.getMzl());
            att.setLjl(role.getLjl());
            att.setWlbjl(role.getWlbjl());
            att.setFjl(role.getFjl());
            att.setZml(role.getZml());
            att.setFsbjl(role.getFsbjl());
            att.setFzl(role.getFzl());
            att.setDsl(role.getDsl());
            att.setKwldj(role.getKwldj());
            att.setKxhp(role.getKxhp());
            att.setKrl(role.getKrl());
            att.setKwb(role.getKwb());
            att.setKwk(role.getKwk());
            att.setKfjn(role.getKfjn());
            att.setKfs(role.getKfs());
            att.setKyh(role.getKyh());
            att.setKd(role.getKd());
            att.setKll(role.getKll());
            att.setKss(role.getKss());
            att.setHas_change(false);
            att.setSex(user.getSex());
            att.setModeid(user.getModeid());
            att.setArm_id(user.getArm_id());
            att.setWood(5);
            final ArmingIncAttValueTemp incAtttemp = RoleLogic.getRoleOtherFightAtt(roleid);
            att.incWood(incAtttemp.getWood());
            if (incAtttemp.getR_mz() > 0.0f) {
                att.incMzl_arming(incAtttemp.getR_mz());
            }
            if (incAtttemp.getR_bj() > 0.0f) {
                att.incWlbjl_arming(incAtttemp.getR_bj());
            }
            if (incAtttemp.getR_fj() > 0.0f) {
                att.incFjl_arming(incAtttemp.getR_fj());
            }
            if (incAtttemp.getR_zm() > 0.0f) {
                att.incZml_arming(incAtttemp.getR_zm());
            }
            if (incAtttemp.getR_mf() > 0.0f) {
                att.incFsbjl_arming(incAtttemp.getR_mf());
            }
            if (incAtttemp.getR_fz() > 0.0f) {
                att.incFzl_arming(incAtttemp.getR_fz());
            }
            if (incAtttemp.getR_hb() > 0.0f) {
                att.incDsl_arming(incAtttemp.getR_hb());
            }
            if (incAtttemp.getR_lj() > 0.0f) {
                att.incLjl_arming(incAtttemp.getR_lj());
            }
            if (incAtttemp.getLj_count() > 0) {
                att.setLj_count_arming(incAtttemp.getLj_count());
            }
            if (incAtttemp.getK_wl() > 0.0f) {
                att.incKwldj_arming(incAtttemp.getK_wl());
            }
            if (incAtttemp.getK_xi() > 0.0f) {
                att.incKxhp_arming(incAtttemp.getK_xi());
            }
            if (incAtttemp.getK_feng() > 0.0f) {
                att.incKfjn_arming(incAtttemp.getK_feng());
            }
            if (incAtttemp.getK_luan() > 0.0f) {
                att.incKrl_arming(incAtttemp.getK_luan());
            }
            if (incAtttemp.getK_wei() > 0.0f) {
                att.incKwk_arming(incAtttemp.getK_wei());
            }
            if (incAtttemp.getK_fa() > 0.0f) {
                att.incKfs_arming(incAtttemp.getK_fa());
            }
            if (incAtttemp.getK_yao() > 0.0f) {
                att.incKyh_arming(incAtttemp.getK_yao());
            }
            if (incAtttemp.getK_du() > 0.0f) {
                att.incKd_arming(incAtttemp.getK_du());
            }
            if (incAtttemp.getK_ll() > 0.0f) {
                att.incKll_arming(incAtttemp.getK_ll());
            }
            if (incAtttemp.getK_ss() > 0.0f) {
                att.incKss_arming(incAtttemp.getK_ss());
            }
        }
        return att;
    }
    
    public static FightAtt loadCortegeFightAtt(final int roleid, final CortegeBean cortege, final String roleName) {
        FightAtt cortegeAtt = null;
        if (cortege != null && cortege.getHp() > 0) {
            boolean f = false;
            final int rand = FightLogic.rd.nextInt(100) + 1;
            if (cortege.getZcd() < 11) {
                f = false;
            }
            else if (cortege.getZcd() < 41) {
                if (rand < 30) {
                    f = true;
                }
            }
            else if (cortege.getZcd() < 71) {
                if (rand < 50) {
                    f = true;
                }
            }
            else {
                f = true;
            }
            if (f) {
                final UserRole cort = new UserRole();
                cort.setId(cortege.getId());
                cort.setName(cortege.getName());
                cort.setRoletype(cortege.getRoletype());
                cort.setLvl(cortege.getLvl());
                cort.setHp(cortege.getHp());
                cort.setMp(cortege.getMp());
                cort.setExp(cortege.getExp());
                cort.setDefault_attack_type(cortege.getDefault_attack_type());
                cort.setResourceid(cortege.getResourceid());
                cort.setCzl(cortege.getCzl());
                cort.setHp_ini(cortege.getHp_ini());
                cort.setHp_p(cortege.getHp_p());
                cort.setSort(cortege.getSort());
                cort.setHeader(cortege.getHeader());
                cort.setUpgrade_npc_id(cortege.getUpgrade_npc_id());
                cort.setNpc_id(cortege.getNpc_id());
                cort.setBase_npc_id(cortege.getNpc_base_id());
                cortegeAtt = new FightAtt(cort, 2);
                cortegeAtt.setHas_change(false);
                cortegeAtt.setWood(cortege.getWood());
                cortegeAtt.setMp_p(cortege.getMp_p());
                cortegeAtt.setMasterId(roleid);
                cortegeAtt.setMasterName(roleName);
                cortegeAtt.setMqd(cortege.getMqd());
                final int sp = Formulary.calcNpcMaxSp(cortege.getId(), cortege.getCzl(), cortege.getSp_p(), cortege.getSp_ini());
                cortegeAtt.setAp(Formulary.calcNpcMaxAp(cortege.getId(), cortege.getLvl(), cortege.getAp_p(), cortege.getCzl(), cortege.getAp_ini()));
                cortegeAtt.setSp(sp);
                cortegeAtt.setDF(Formulary.calcNpcDf(cortege.getHp_p(), cortege.getLvl()));
                cortegeAtt.setMaxHp(Formulary.calcNpcMaxHp(cortege.getId(), cortege.getLvl(), cortege.getHp_p(), cortege.getCzl(), cortege.getHp_ini()));
                cortegeAtt.setMaxMp(Formulary.calcNpcMaxMp(cortege.getLvl(), cortege.getMp_p(), cortege.getCzl(), cortege.getMp_ini()));
                cortegeAtt.setResourceid(cortege.getResourceid());
                if (cortegeAtt.getHp() > cortegeAtt.getMaxHp()) {
                    cortegeAtt.setHp(cortegeAtt.getMaxHp());
                }
                final Role npcrole = NPCLogic.getNpcRoleType(cortege.getRoletype());
                final Arming_Bean c_eff = CortegeLogic.cortegeeffect(cortege.getId());
                cortegeAtt.setMzl(npcrole.getMzl() + 0.15f * (cortege.getMqd() / 200000.0f));
                cortegeAtt.setWlbjl(npcrole.getWlbjl() + 0.1f * (cortege.getMqd() / 200000.0f));
                cortegeAtt.setFjl(npcrole.getFjl() + 0.1f * (cortege.getMqd() / 200000.0f));
                cortegeAtt.setZml(npcrole.getZml() + 0.05f * (cortege.getMqd() / 200000.0f));
                cortegeAtt.setFsbjl(npcrole.getFsbjl() + 0.15f * (cortege.getMqd() / 200000.0f));
                cortegeAtt.setDsl(npcrole.getDsl() + 0.1f * (cortege.getMqd() / 200000.0f));
                cortegeAtt.setSex(MTK_Logic.getNpcSex(cortege.getNpc_id()));
                final NPCBean nBean = NPCLogic.getNpcInfo(cortege.getNpc_id());
                cortegeAtt.setLjl(npcrole.getLjl());
                cortegeAtt.setFzl(npcrole.getFzl());
                cortegeAtt.setKwldj(npcrole.getKwldj() + c_eff.getK_wl_f());
                cortegeAtt.setKxhp(npcrole.getKxhp() + c_eff.getK_xi_f());
                cortegeAtt.setKrl(npcrole.getKrl() + c_eff.getK_luan_f());
                cortegeAtt.setKwk(npcrole.getKwk() + c_eff.getK_wei_f());
                cortegeAtt.setKfjn(npcrole.getKfjn() + c_eff.getK_feng_f());
                cortegeAtt.setKfs(npcrole.getKfs() + c_eff.getK_fa_f());
                cortegeAtt.setKyh(npcrole.getKyh() + c_eff.getK_yao_f());
                cortegeAtt.setKd(npcrole.getKd() + c_eff.getK_du_f());
                cortegeAtt.setKll(npcrole.getKll() + c_eff.getK_ll_f());
                cortegeAtt.setKss(npcrole.getKss() + c_eff.getK_ss_f());
            }
        }
        return cortegeAtt;
    }
    
    public static void loadChangeCortegeFightAtt(final int roleid, final CortegeBean oldcor, final TalentBean talent, final String roleName, final FightAtt cortegeAtt) {
        if (oldcor != null && oldcor.getHp() > 0) {
            final int newheader = talent.getHeader();
            cortegeAtt.setUp_header(newheader);
            final float up_czl = oldcor.getCzl() + 0.1f * (talent.getTalent_lvl() / 100);
            final int up_maxhp = Formulary.calcNpcMaxHp(oldcor.getId(), oldcor.getLvl(), oldcor.getHp_p(), up_czl, oldcor.getHp_ini());
            final int up_maxmp = Formulary.calcNpcMaxMp(oldcor.getLvl(), oldcor.getMp_p(), up_czl, oldcor.getMp_ini());
            cortegeAtt.getAtt().setUp_name(talent.getName());
            final int sp = Formulary.calcNpcMaxSp(oldcor.getId(), up_czl, oldcor.getSp_p(), oldcor.getSp_ini());
            cortegeAtt.setUp_ap(Formulary.calcNpcMaxAp(oldcor.getId(), oldcor.getLvl(), oldcor.getAp_p(), up_czl, oldcor.getAp_ini()));
            cortegeAtt.setUp_sp(sp);
            cortegeAtt.setUp_df(Formulary.calcNpcDf(oldcor.getHp_p(), oldcor.getLvl()));
            cortegeAtt.setUp_maxHp(up_maxhp);
            cortegeAtt.setUp_maxMp(up_maxmp);
            cortegeAtt.setUp_resourceid(talent.getResourceid());
            cortegeAtt.setTalent_id(talent.getTalent_id());
            cortegeAtt.setTalent_lvl(talent.getTalent_lvl());
            cortegeAtt.setTalent_name(talent.getTalent_name());
            float effect = 0.0f;
            effect = getTalentEffect(talent);
            if (talent.getTalent_id() == 1) {
                cortegeAtt.setIgnore_df(effect);
            }
            else if (talent.getTalent_id() == 2) {
                cortegeAtt.setUp_attack(effect);
            }
            else if (talent.getTalent_id() == 3) {
                cortegeAtt.setDisabled_ap(effect);
            }
            else if (talent.getTalent_id() == 4) {
                cortegeAtt.setFslj(effect);
            }
            else if (talent.getTalent_id() == 5) {
                cortegeAtt.setHuti(effect);
            }
            else if (talent.getTalent_id() == 6) {
                cortegeAtt.setTransfer_hurt(effect);
            }
            else if (talent.getTalent_id() == 7) {
                cortegeAtt.setBleed(effect);
            }
            else if (talent.getTalent_id() == 8) {
                cortegeAtt.setSuck_hp(effect);
            }
            else if (talent.getTalent_id() == 9) {
                cortegeAtt.setSuck_mp(effect);
            }
            else if (talent.getTalent_id() == 10) {
                cortegeAtt.setRelive(effect);
            }
            else if (talent.getTalent_id() == 11) {
                cortegeAtt.setUp_skill3(effect);
            }
            else if (talent.getTalent_id() == 12) {
                cortegeAtt.setUp_skill8(effect);
            }
            else if (talent.getTalent_id() == 13) {
                cortegeAtt.setJinfa(effect);
            }
            else if (talent.getTalent_id() == 14) {
                cortegeAtt.setXuanmu(effect);
            }
            else if (talent.getTalent_id() == 15) {
                cortegeAtt.setFashubaoji(effect);
            }
            else if (talent.getTalent_id() == 16) {
                cortegeAtt.setFanzhen(effect);
            }
            else if (talent.getTalent_id() == 17) {
                cortegeAtt.setAttack_fengyin(effect);
            }
            else if (talent.getTalent_id() == 18) {
                cortegeAtt.setXuanyun(effect);
            }
            else if (talent.getTalent_id() == 19) {
                cortegeAtt.setUp_skill14(effect);
            }
            else if (talent.getTalent_id() == 20) {
                cortegeAtt.setXiankong(effect);
            }
            else if (talent.getTalent_id() == 21) {
                cortegeAtt.setHeji(effect);
            }
            else if (talent.getTalent_id() == 22) {
                cortegeAtt.setShuangji(effect);
            }
            else if (talent.getTalent_id() == 23) {
                cortegeAtt.setUp_skill10(effect);
            }
            else if (talent.getTalent_id() == 24) {
                cortegeAtt.setAttack_hunluan(effect);
            }
            else if (talent.getTalent_id() == 25) {
                cortegeAtt.setMoshang(effect);
            }
            else if (talent.getTalent_id() == 26) {
                cortegeAtt.setXianshang(effect);
            }
            else if (talent.getTalent_id() == 27) {
                cortegeAtt.setZhiliao(effect);
            }
            else if (talent.getTalent_id() == 28) {
                cortegeAtt.setLijie(effect);
            }
            else if (talent.getTalent_id() == 29) {
                cortegeAtt.setShifa(effect);
            }
            else if (talent.getTalent_id() == 30) {
                cortegeAtt.setXuanshang(effect);
            }
            else if (talent.getTalent_id() == 31) {
                cortegeAtt.setWu_du(effect);
            }
            else if (talent.getTalent_id() == 32) {
                cortegeAtt.setDu_feng(effect);
            }
            else if (talent.getTalent_id() == 33) {
                cortegeAtt.setUp_skill9(effect);
            }
            else if (talent.getTalent_id() == 34) {
                cortegeAtt.setUp_skill13(effect);
            }
            else if (talent.getTalent_id() == 35) {
                cortegeAtt.setUp_skill1(effect);
            }
        }
    }
    
    public static float getTalentEffect(final TalentBean talent) {
        float effect = 0.0f;
        if (talent.getTalent_id() == 4 || talent.getTalent_id() == 11 || talent.getTalent_id() == 12 || talent.getTalent_id() == 13 || talent.getTalent_id() == 14 || talent.getTalent_id() == 15 || talent.getTalent_id() == 17 || talent.getTalent_id() == 19) {
            if (talent.getTalent_lvl() <= 100) {
                effect = 0.15f * talent.getTalent_lvl() / 100.0f;
            }
            else if (talent.getTalent_lvl() > 100 && talent.getTalent_lvl() <= 120) {
                effect = 0.15f + 0.05f * (talent.getTalent_lvl() - 100) / 20.0f;
            }
            else if (talent.getTalent_lvl() > 120 && talent.getTalent_lvl() <= 140) {
                effect = 0.2f + 0.05f * (talent.getTalent_lvl() - 120) / 20.0f;
            }
            else if (talent.getTalent_lvl() > 140 && talent.getTalent_lvl() <= 160) {
                effect = 0.25f + 0.05f * (talent.getTalent_lvl() - 140) / 20.0f;
            }
        }
        else if (talent.getTalent_id() == 10 || talent.getTalent_id() == 20 || talent.getTalent_id() == 26 || talent.getTalent_id() == 28) {
            if (talent.getTalent_lvl() <= 100) {
                effect = 0.1f * talent.getTalent_lvl() / 100.0f;
            }
            else if (talent.getTalent_lvl() > 100 && talent.getTalent_lvl() <= 120) {
                effect = 0.1f + 0.05f * (talent.getTalent_lvl() - 100) / 20.0f;
            }
            else if (talent.getTalent_lvl() > 120 && talent.getTalent_lvl() <= 140) {
                effect = 0.15f + 0.05f * (talent.getTalent_lvl() - 120) / 20.0f;
            }
            else if (talent.getTalent_lvl() > 140 && talent.getTalent_lvl() <= 160) {
                effect = 0.2f + 0.05f * (talent.getTalent_lvl() - 140) / 20.0f;
            }
        }
        else if (talent.getTalent_id() == 9 || talent.getTalent_id() == 8 || talent.getTalent_id() == 29) {
            if (talent.getTalent_lvl() <= 100) {
                effect = 0.2f * talent.getTalent_lvl() / 100.0f;
            }
            else if (talent.getTalent_lvl() > 100 && talent.getTalent_lvl() <= 120) {
                effect = 0.2f + 0.1f * (talent.getTalent_lvl() - 100) / 20.0f;
            }
            else if (talent.getTalent_lvl() > 120 && talent.getTalent_lvl() <= 140) {
                effect = 0.3f + 0.1f * (talent.getTalent_lvl() - 120) / 20.0f;
            }
            else if (talent.getTalent_lvl() > 140 && talent.getTalent_lvl() <= 160) {
                effect = 0.4f + 0.1f * (talent.getTalent_lvl() - 140) / 20.0f;
            }
        }
        else if (talent.getTalent_id() == 7 || talent.getTalent_id() == 18 || talent.getTalent_id() == 24 || talent.getTalent_id() == 32) {
            if (talent.getTalent_lvl() <= 100) {
                effect = 0.3f * talent.getTalent_lvl() / 100.0f;
            }
            else if (talent.getTalent_lvl() > 100 && talent.getTalent_lvl() <= 120) {
                effect = 0.3f + 0.15f * (talent.getTalent_lvl() - 100) / 20.0f;
            }
            else if (talent.getTalent_lvl() > 120 && talent.getTalent_lvl() <= 140) {
                effect = 0.45f + 0.15f * (talent.getTalent_lvl() - 120) / 20.0f;
            }
            else if (talent.getTalent_lvl() > 140 && talent.getTalent_lvl() <= 160) {
                effect = 0.6f + 0.15f * (talent.getTalent_lvl() - 140) / 20.0f;
            }
        }
        else if (talent.getTalent_id() == 16) {
            if (talent.getTalent_lvl() <= 100) {
                effect = 0.5f * talent.getTalent_lvl() / 100.0f;
            }
            else if (talent.getTalent_lvl() > 100 && talent.getTalent_lvl() <= 120) {
                effect = 0.5f + 0.25f * (talent.getTalent_lvl() - 100) / 20.0f;
            }
            else if (talent.getTalent_lvl() > 120 && talent.getTalent_lvl() <= 140) {
                effect = 0.75f + 0.25f * (talent.getTalent_lvl() - 120) / 20.0f;
            }
            else if (talent.getTalent_lvl() > 140 && talent.getTalent_lvl() <= 160) {
                effect = 1.0f + 0.25f * (talent.getTalent_lvl() - 140) / 20.0f;
            }
        }
        else if (talent.getTalent_id() == 23 || talent.getTalent_id() == 33) {
            if (talent.getTalent_lvl() <= 100) {
                effect = 0.06f * talent.getTalent_lvl() / 100.0f;
            }
            else if (talent.getTalent_lvl() > 100 && talent.getTalent_lvl() <= 120) {
                effect = 0.06f + 0.03f * (talent.getTalent_lvl() - 100) / 20.0f;
            }
            else if (talent.getTalent_lvl() > 120 && talent.getTalent_lvl() <= 140) {
                effect = 0.09f + 0.03f * (talent.getTalent_lvl() - 120) / 20.0f;
            }
            else if (talent.getTalent_lvl() > 140 && talent.getTalent_lvl() <= 160) {
                effect = 0.12f + 0.03f * (talent.getTalent_lvl() - 140) / 20.0f;
            }
        }
        else if (talent.getTalent_id() == 25) {
            if (talent.getTalent_lvl() <= 100) {
                effect = 0.15f * talent.getTalent_lvl() / 100.0f;
            }
            else if (talent.getTalent_lvl() > 100 && talent.getTalent_lvl() <= 120) {
                effect = 0.15f + 0.05f * (talent.getTalent_lvl() - 100) / 20.0f;
            }
            else if (talent.getTalent_lvl() > 120 && talent.getTalent_lvl() <= 140) {
                effect = 0.2f + 0.05f * (talent.getTalent_lvl() - 120) / 20.0f;
            }
            else if (talent.getTalent_lvl() > 140 && talent.getTalent_lvl() <= 160) {
                effect = 0.25f + 0.05f * (talent.getTalent_lvl() - 140) / 20.0f;
            }
        }
        else if (talent.getTalent_id() == 30) {
            if (talent.getTalent_lvl() <= 100) {
                effect = 0.3f * talent.getTalent_lvl() / 100.0f;
            }
            else if (talent.getTalent_lvl() > 100 && talent.getTalent_lvl() <= 120) {
                effect = 0.3f + 0.1f * (talent.getTalent_lvl() - 100) / 20.0f;
            }
            else if (talent.getTalent_lvl() > 120 && talent.getTalent_lvl() <= 140) {
                effect = 0.4f + 0.05f * (talent.getTalent_lvl() - 120) / 20.0f;
            }
            else if (talent.getTalent_lvl() > 140 && talent.getTalent_lvl() <= 160) {
                effect = 0.45f + 0.05f * (talent.getTalent_lvl() - 140) / 20.0f;
            }
        }
        else if (talent.getTalent_id() == 31 || talent.getTalent_id() == 34 || talent.getTalent_id() == 35) {
            if (talent.getTalent_lvl() <= 100) {
                effect = 0.3f * talent.getTalent_lvl() / 100.0f;
            }
            else if (talent.getTalent_lvl() > 100 && talent.getTalent_lvl() <= 120) {
                effect = 0.3f + 0.1f * (talent.getTalent_lvl() - 100) / 20.0f;
            }
            else if (talent.getTalent_lvl() > 120 && talent.getTalent_lvl() <= 140) {
                effect = 0.4f + 0.1f * (talent.getTalent_lvl() - 120) / 20.0f;
            }
            else if (talent.getTalent_lvl() > 140 && talent.getTalent_lvl() <= 160) {
                effect = 0.5f + 0.1f * (talent.getTalent_lvl() - 140) / 20.0f;
            }
        }
        else if (talent.getTalent_lvl() <= 100) {
            effect = 0.4f * talent.getTalent_lvl() / 100.0f;
        }
        else if (talent.getTalent_lvl() > 100 && talent.getTalent_lvl() <= 120) {
            effect = 0.4f + 0.2f * (talent.getTalent_lvl() - 100) / 20.0f;
        }
        else if (talent.getTalent_lvl() > 120 && talent.getTalent_lvl() <= 140) {
            effect = 0.6f + 0.2f * (talent.getTalent_lvl() - 120) / 20.0f;
        }
        else if (talent.getTalent_lvl() > 140 && talent.getTalent_lvl() <= 160) {
            effect = 0.8f + 0.2f * (talent.getTalent_lvl() - 140) / 20.0f;
        }
        return effect;
    }
    
    public static float Shape_changed(final FightAtt cortege) {
        float change = 0.0f;
        if (cortege.getChange_count() < 3) {
            final int max_hp = Formulary.calcNpcMaxHp(0, cortege.getLvl(), cortege.getHp_p(), cortege.getCzl(), cortege.getHp_ini());
            final int roletype = cortege.getRoletype();
            int time = 0;
            if (roletype > 1000) {
                time = 3;
            }
            else if (roletype > 100) {
                time = 2;
            }
            else if (roletype > 10) {
                time = 1;
            }
            else {
                time = 0;
            }
            try {
                change = 0.1f * cortege.getLvl() / 100.0f + 0.15f * (1.0f - cortege.getHp() / max_hp) + 0.1f * cortege.getMqd() / 200000.0f + 0.15f * (cortege.getTalent_lvl() / 100.0f) + 0.05f * time;
            }
            catch (Exception e) {
                change = 0.0f;
            }
            if (cortege.getChange_count() == 1) {
                change *= 0.5f;
            }
            if (cortege.getChange_count() == 2) {
                change *= 0.2f;
            }
        }
        if(cortege.getSort()==2) {
        	change=1.0f;
        }
        return change;
    }
    
    private static void initNpcLvl(final NPCBean bean, int lvl) {
        if (lvl < 30) {
            lvl = 30;
        }
        bean.setLvl(lvl);
        bean.setAp_p(8 * lvl / 4);
        bean.setMp_p(8 * lvl / 4);
        bean.setSp_p(8 * lvl / 4);
        bean.setHp_p(8 * lvl / 4);
        bean.setAp(Formulary.calcNpcMaxAp(0, bean.getLvl(), bean.getAp_p(), bean.getCzl(), bean.getAp_ini_max()));
        bean.setSp(Formulary.calcNpcMaxSp(0, bean.getCzl(), bean.getSp_p(), bean.getSp_ini_max()));
        bean.setHp(Formulary.calcNpcMaxHp(0, bean.getLvl(), bean.getHp_p(), bean.getCzl(), bean.getHp_ini_max()));
        bean.setMp(Formulary.calcNpcMaxMp(bean.getLvl(), bean.getMp_p(), bean.getCzl(), bean.getMp_ini_max()));
        bean.setMaxHp(bean.getHp());
        bean.setMaxMp(bean.getMp());
    }
    
    private static FightAtt loadNpcFightAtt(final NPCBean bean) {
        final UserRole npc = new UserRole();
        npc.setId(bean.getNpcid());
        npc.setName(bean.getName());
        npc.setRoletype(bean.getRoletype());
        npc.setLvl(bean.getLvl());
        npc.setHp(bean.getHp());
        npc.setMp(bean.getMp());
        npc.setCzl(bean.getCzl());
        final FightAtt att = new FightAtt(npc, 0);
        att.setAp(bean.getAp());
        att.setSp(bean.getSp());
        att.setMaxHp(bean.getMaxHp());
        att.setMaxMp(bean.getMaxMp());
        att.setDF(bean.getDf());
        att.setNpcsort(bean.getSort());
        att.setResourceid(bean.getResourceid());
        att.setWood(bean.getWood());
        Role npcrole = null;
        if (bean.getSort() == 6) {
            npcrole = NPCLogic.getMissionNpcAtt(bean.getNpcid());
        }
        else {
            npcrole = NPCLogic.getNpcRoleType(bean.getRoletype());
        }
        if (npcrole != null) {
            att.setMzl(npcrole.getMzl());
            att.setLjl(npcrole.getLjl());
            att.setWlbjl(npcrole.getWlbjl());
            att.setFjl(npcrole.getFjl());
            att.setZml(npcrole.getZml());
            att.setFsbjl(npcrole.getFsbjl());
            att.setFzl(npcrole.getFzl());
            att.setDsl(npcrole.getDsl());
            att.setKwldj(npcrole.getKwldj());
            att.setKxhp(npcrole.getKxhp());
            att.setKrl(npcrole.getKrl());
            att.setKwb(npcrole.getKwb());
            att.setKwk(npcrole.getKwk());
            att.setKfjn(npcrole.getKfjn());
            att.setKfs(npcrole.getKfs());
            att.setKyh(npcrole.getKyh());
            att.setKd(npcrole.getKd());
            att.setKll(npcrole.getKll());
            att.setKss(npcrole.getKss());
            att.setSex(MTK_Logic.getNpcSex(bean.getNpcid()));
            final String[] imgs = MTK_Logic.getNPCFightImg(bean.getNpcid());
            att.setImg_h(imgs[0]);
            att.setImg_b(imgs[1]);
            att.setImg_f(imgs[2]);
            if (bean.getBase_npc_id() == 1907 && FunctionSettingLogic.getHDStateFromMaster(145)) {
                att.setCtl(bean.getLvl() / 100);
            }
        }
        return att;
    }
    
    private static FightAtt loadCortegeFightAttByNpc(final NPCBean bean, final int masterId, final String masterName) {
        final UserRole npc = new UserRole();
        npc.setId(bean.getNpcid());
        npc.setName(bean.getName());
        npc.setRoletype(bean.getRoletype());
        npc.setLvl(bean.getLvl());
        npc.setHp(bean.getHp());
        npc.setMp(bean.getMp());
        npc.setHeader(bean.getHeader());
        final FightAtt att = new FightAtt(npc, 2);
        att.setAp(bean.getAp());
        att.setSp(bean.getSp());
        att.setMaxHp(bean.getMaxHp());
        att.setMaxMp(bean.getMaxMp());
        att.setDF(bean.getDf());
        att.setNpcsort(bean.getSort());
        att.setResourceid(bean.getResourceid());
        att.setMasterId(masterId);
        att.setMasterName(masterName);
        att.setMp_p(bean.getMp_p());
        Role npcrole = null;
        if (bean.getSort() == 6) {
            npcrole = NPCLogic.getMissionNpcAtt(bean.getNpcid());
        }
        else {
            npcrole = NPCLogic.getNpcRoleType(bean.getRoletype());
        }
        if (npcrole != null) {
            att.setMzl(npcrole.getMzl());
            att.setLjl(npcrole.getLjl());
            att.setWlbjl(npcrole.getWlbjl());
            att.setFjl(npcrole.getFjl());
            att.setZml(npcrole.getZml());
            att.setFsbjl(npcrole.getFsbjl());
            att.setFzl(npcrole.getFzl());
            att.setDsl(npcrole.getDsl());
            att.setKwldj(npcrole.getKwldj());
            att.setKxhp(npcrole.getKxhp());
            att.setKrl(npcrole.getKrl());
            att.setKwb(npcrole.getKwb());
            att.setKwk(npcrole.getKwk());
            att.setKfjn(npcrole.getKfjn());
            att.setKfs(npcrole.getKfs());
            att.setKyh(npcrole.getKyh());
            att.setKd(npcrole.getKd());
            att.setKll(npcrole.getKll());
            att.setKss(npcrole.getKss());
            att.setSex(MTK_Logic.getNpcSex(bean.getNpcid()));
            final String[] imgs = MTK_Logic.getNPCFightImg(bean.getNpcid());
            att.setImg_h(imgs[0]);
            att.setImg_b(imgs[1]);
            att.setImg_f(imgs[2]);
        }
        return att;
    }
    
    private static boolean catchNpcMzl(final FightAtt att, final FightAtt rec) {
        boolean f = false;
        if (rec.isAlive()) {
            int b = Formulary.getCatchMzl(rec.getHp(), rec.getMaxHp(), att.getLvl(), rec.getLvl(), false);
            if (att.getAttId() == 1) {
                b += 30;
            }
            else if (att.getAttId() == 2) {
                b += 100;
            }
            final int rand = FightLogic.rd.nextInt(80) + 1;
            if (b > 100) {
                f = true;
            }
            else if (rand < b) {
                f = true;
            }
        }
        return f;
    }
    
    private static boolean isBj(final FightAtt att) {
        boolean bj = false;
        final int rand = FightLogic.rd.nextInt(100) + 1;
        final int b = SanGuoUtil.floatToint(att.getWlbjl() * 100.0f);
        if (b > 100) {
            bj = true;
        }
        else if (rand < b) {
            bj = true;
        }
        return bj;
    }
    
    private static boolean isZm(final FightAtt att) {
        boolean zm = false;
        final int rand = FightLogic.rd.nextInt(100) + 1;
        final int b = SanGuoUtil.floatToint(att.getZml() * 100.0f);
        if (b > 100) {
            zm = true;
        }
        else if (rand < b) {
            zm = true;
        }
        return zm;
    }
    
    private static boolean isLj(final FightAtt att) {
        boolean lj = false;
        final int rand = SanGuoUtil.getRan(100) + 1;
        final int b = SanGuoUtil.floatToint(att.getLjl() * 100.0f);
        if (b > 100) {
            lj = true;
        }
        else if (rand < b) {
            lj = true;
        }
        return lj;
    }
    
    private static boolean isFj(final FightAtt rec) {
        boolean fj = false;
        final int rand = FightLogic.rd.nextInt(100) + 1;
        final int b = SanGuoUtil.floatToint(rec.getFjl() * 100.0f);
        if (b > 100) {
            fj = true;
        }
        else if (rand < b) {
            fj = true;
        }
        return fj;
    }
    
    public static boolean isFz(final FightAtt rec) {
        boolean fz = false;
        final int rand = FightLogic.rd.nextInt(100) + 1;
        final int b = SanGuoUtil.floatToint(rec.getFzl() * 100.0f);
        if (b > 100) {
            fz = true;
        }
        else if (rand < b) {
            fz = true;
        }
        return fz;
    }
    
    public static boolean isMz(final FightAtt att, final FightAtt rec) {
        boolean mz = false;
        final int rand = FightLogic.rd.nextInt(100) + 1;
        final float a = Formulary.getMzl(att.getMzl(), rec.getDsl(), rec.getTalent_effect(att.getTalent_id()));
        final int b = SanGuoUtil.floatToint(a * 100.0f);
        if (b > 100) {
            mz = true;
        }
        else if (rand < b) {
            mz = true;
        }
        if (att.getLvl() <= 30 && att.getObjectType() != 0) {
            mz = true;
        }
        return mz;
    }
    
    private static ArrayList<NPCFailEvent> getPKNPCWinEvent(final int site_id) {
        ArrayList<NPCFailEvent> list = null;
        final String key = "getPKNPCWinEvent|" + site_id;
        if ((list = (ArrayList<NPCFailEvent>)PermanentCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<NPCFailEvent>)SanGuoDAO.getPKNPCWinEvent(site_id);
            PermanentCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static String getMysideAllPlayer(final FightBase fight, final int roleid, final String para) {
        final StringBuffer sb = new StringBuffer();
        FightAtt turnCortege = null;
        FightAtt temp = null;
        temp = fight.getPlayer(roleid);
        sb.append(String.valueOf(fight.getQueuePos(temp.getObjectType(), temp.getRoleid())) + ",");
        if (temp.isSmcgLock()) {
            sb.append("(封)");
        }
        if (temp.isLock()) {
            sb.append("(围)");
        }
        if (temp.isUseSkill7()) {
            sb.append("(攻)");
        }
        if (temp.isLuan()) {
            sb.append("(乱)");
        }
        if (temp.isWgjd()) {
            sb.append("(毒)");
        }
        if (temp.isAdccskill()) {
            sb.append("(暗)");
        }
        if (temp.isHtmd_attacker()) {
            sb.append("(毁)");
        }
        if (temp.isHtmd_main_subject()) {
            sb.append("(灭)");
        }
        sb.append(temp.getLastdesHp());
        if (fight.isMyTurn(roleid)) {
            sb.append("*");
        }
        else {
            turnCortege = fight.getTurnCortege(roleid);
        }
        final int defaultHpGoodsId = User.getDefaultHpGoods(temp.getAtt());
        final int defaultMpGoodsId = User.getDefaultMpGoods(temp.getAtt());
        final MyGoodsBean defaultHpGoods = Goods_Logic.getMyGoods(temp.getRoleid(), defaultHpGoodsId);
        final MyGoodsBean defaultMpGoods = Goods_Logic.getMyGoods(temp.getRoleid(), defaultMpGoodsId);
        String page = "";
        if (fight.getFightMode() == 2 || fight.getFightMode() == 3) {
            page = "playerPk.jsp";
        }
        else if (fight.getFightMode() == 7 || fight.getFightMode() == 6) {
            page = "cortegePk.jsp";
        }
        else {
            page = "playerVsNpc.jsp";
        }
        sb.append("我血" + temp.getHp() + "法" + temp.getMp());
        if ((fight.isMyTurn(roleid) || turnCortege != null) && User.getLvl(para) >= 10) {
            if (defaultHpGoods != null && defaultHpGoods.getNum() > 0) {
                sb.append("<a href='" + page + "?para=" + para + "&amp;attobject=" + temp.getRoleid() + "&amp;attobjecttype=" + 1 + "&amp;atttype=" + 3 + "&amp;attid=" + defaultHpGoodsId + "&amp;n=" + SanGuoUtil.getRan(500) + "&amp;act=att'>血</a>");
            }
            else {
                sb.append("血");
            }
            if (defaultMpGoods != null && defaultMpGoods.getNum() > 0) {
                sb.append(".<a href='" + page + "?para=" + para + "&amp;attobject=" + temp.getRoleid() + "&amp;attobjecttype=" + 1 + "&amp;atttype=" + 3 + "&amp;attid=" + defaultMpGoodsId + "&amp;n=" + SanGuoUtil.getRan(500) + "&amp;act=att'>法</a>");
            }
            else {
                sb.append(".法");
            }
        }
        sb.append("<br/>");
        for (int i = 0; i < fight.cortegeid.size(); ++i) {
            final int id = fight.cortegeid.get(i);
            temp = (FightAtt) fight.getCorteges().get(id);
            if (temp != null && temp.getMasterId() == roleid && temp.isFight() && temp.isAlive() && !temp.isFlee()) {
                sb.append(String.valueOf(fight.getQueuePos(temp.getObjectType(), id)) + ",");
                if (temp.isSmcgLock()) {
                    sb.append("(封)");
                }
                if (temp.isLock()) {
                    sb.append("(围)");
                }
                if (temp.isUseSkill7()) {
                    sb.append("(攻)");
                }
                if (temp.isLuan()) {
                    sb.append("(乱)");
                }
                if (temp.isWgjd()) {
                    sb.append("(毒)");
                }
                if (temp.isAdccskill()) {
                    sb.append("(暗)");
                }
                if (temp.isHtmd_attacker()) {
                    sb.append("(毁)");
                }
                if (temp.isHtmd_main_subject()) {
                    sb.append("(灭)");
                }
                if (turnCortege != null && turnCortege.getRoleid() == temp.getRoleid()) {
                    sb.append("*");
                }
                sb.append(temp.getLastdesHp());
                sb.append(String.valueOf(Constant.roleyshotname[temp.getBaseRoletype()]) + "." + temp.getName() + "血" + temp.getHp() + "法" + temp.getMp());
                if ((fight.isMyTurn(roleid) || turnCortege != null) && User.getLvl(para) >= 10) {
                    if (defaultHpGoods != null && defaultHpGoods.getNum() > 0) {
                        sb.append("<a href='" + page + "?para=" + para + "&amp;attobject=" + temp.getRoleid() + "&amp;attobjecttype=" + 2 + "&amp;atttype=" + 3 + "&amp;attid=" + defaultHpGoodsId + "&amp;n=" + SanGuoUtil.getRan(500) + "&amp;act=att'>血</a>");
                    }
                    else {
                        sb.append("血");
                    }
                    if (defaultMpGoods != null && defaultMpGoods.getNum() > 0) {
                        sb.append(".<a href='" + page + "?para=" + para + "&amp;attobject=" + temp.getRoleid() + "&amp;attobjecttype=" + 2 + "&amp;atttype=" + 3 + "&amp;attid=" + defaultMpGoodsId + "&amp;n=" + SanGuoUtil.getRan(500) + "&amp;act=att'>法</a>");
                    }
                    else {
                        sb.append(".法");
                    }
                }
                if (fight.isMyTurn(roleid)) {
                    sb.append(".<a href='changecortege.jsp?para=" + para + "&amp;attobject=" + temp.getRoleid() + "&amp;n=" + SanGuoUtil.getRan(500) + "'>换</a>");
                }
                sb.append("<br/>");
            }
        }
        return sb.toString();
    }
    
    public static String getMysideAllCortege(final FightBase fight, final int roleid, final String para) {
        final StringBuffer sb = new StringBuffer();
        final int myside = fight.getPlayerSide(roleid);
        FightAtt temp = null;
        final FightAtt turnCortege = fight.getTurnCortege(roleid);
        for (int i = 0; i < fight.cortegeid.size(); ++i) {
            final int id = fight.cortegeid.get(i);
            temp = (FightAtt) fight.getCorteges().get(id);
            if (temp != null && temp.getMasterId() == roleid && temp.isFight() && temp.isAlive() && !temp.isFlee()) {
                if (temp.isSmcgLock()) {
                    sb.append("(封)");
                }
                if (temp.isLock()) {
                    sb.append("(围)");
                }
                if (temp.isUseSkill7()) {
                    sb.append("(攻)");
                }
                if (temp.isLuan()) {
                    sb.append("(乱)");
                }
                if (temp.isWgjd()) {
                    sb.append("(毒)");
                }
                if (temp.isAdccskill()) {
                    sb.append("(暗)");
                }
                if (temp.isHtmd_attacker()) {
                    sb.append("(毁)");
                }
                if (temp.isHtmd_main_subject()) {
                    sb.append("(灭)");
                }
                if (turnCortege != null && turnCortege.getRoleid() == temp.getRoleid()) {
                    sb.append("*");
                }
                sb.append(temp.getLastdesHp());
                sb.append("(副)" + temp.getName() + "血" + temp.getHp() + "法" + temp.getMp());
                if (turnCortege != null) {
                    sb.append("<a href='selectgoods.jsp?para=" + para + "&amp;attobjecttype=" + 2 + "&amp;attobject=" + temp.getRoleid() + "&amp;n=" + SanGuoUtil.getRan(500) + "'>药</a>");
                }
                sb.append("<br/>");
            }
        }
        for (int i = 0; i < fight.cortegeid.size(); ++i) {
            final int id = fight.cortegeid.get(i);
            temp = (FightAtt) fight.getCorteges().get(id);
            if (temp != null && temp.getObjectSide() == myside && temp.getMasterId() != roleid && temp.isFight() && temp.isAlive() && !temp.isFlee()) {
                if (temp.isSmcgLock()) {
                    sb.append("(封)");
                }
                if (temp.isLock()) {
                    sb.append("(围)");
                }
                if (temp.isUseSkill7()) {
                    sb.append("(攻)");
                }
                if (temp.isLuan()) {
                    sb.append("(乱)");
                }
                if (temp.isAdccskill()) {
                    sb.append("(暗)");
                }
                if (temp.isWgjd()) {
                    sb.append("(毒)");
                }
                if (temp.isHtmd_attacker()) {
                    sb.append("(毁)");
                }
                if (temp.isHtmd_main_subject()) {
                    sb.append("(灭)");
                }
                sb.append(temp.getLastdesHp());
                sb.append("(副)" + temp.getName() + "血" + temp.getHp() + "法" + temp.getMp());
                if (turnCortege != null) {
                    sb.append("<a href='selectgoods.jsp?para=" + para + "&amp;attobjecttype=" + 2 + "&amp;attobject=" + temp.getRoleid() + "&amp;n=" + SanGuoUtil.getRan(500) + "'>药</a>");
                }
                sb.append("<br/>");
            }
        }
        return sb.toString();
    }
    
    public static void randToSetCheck(final int roleid, final boolean presentExp) {
        if (FightLogic.rd.nextInt(100) == 0) {
            setTimeToCheck(roleid, true);
            setPresentExp(roleid, presentExp);
        }
    }
    
    public static void increateFightTimes(final int roleid) {
        if (!FightLogic.isTimeToCheck.containsKey(roleid)) {
            setTimeToCheck(roleid, false);
        }
        if (!FightLogic.isTimeToCheck.get(roleid)) {
            if (FightLogic.user_fight_time.containsKey(roleid)) {
                FightLogic.user_fight_time.put(roleid, FightLogic.user_fight_time.get(roleid) + 1);
            }
            else {
                FightLogic.user_fight_time.put(roleid, 1);
            }
            if (FightLogic.user_fight_time.get(roleid) > FightLogic.rd.nextInt(20) + 90) {
                setTimeToCheck(roleid, true);
                FightLogic.user_fight_time.put(roleid, 0);
            }
        }
    }
    
    public static boolean isTimeToCheck(final int roleid) {
        return FightLogic.isTimeToCheck.containsKey(roleid) && FightLogic.isTimeToCheck.get(roleid);
    }
    
    public static boolean isPresentExp(final int roleid) {
        return FightLogic.presentExp.containsKey(roleid) && FightLogic.presentExp.get(roleid);
    }
    
    public static void setPresentExp(final int roleid, final boolean v) {
        FightLogic.presentExp.put(roleid, v);
    }
    
    public static void setTimeToCheck(final int roleid, final boolean v) {
        FightLogic.isTimeToCheck.put(roleid, v);
    }
    
    public static float getWoodAttack(final FightAtt att, final FightAtt rec) {
        final int w = att.getWood() - rec.getWood();
        float hurt = 0.0f;
        final Random rd = new Random();
        int rnd = 0;
        rnd = rd.nextInt(30);
        if (att.getWood() != 5 && rec.getWood() != 5) {
            if (w == -1 || w == 4) {
                if (rnd < 10 && rnd >= 0) {
                    rnd += 10;
                }
                hurt = rnd / 100.0f;
            }
            else if (w == 1 || w == -4) {
                if (rnd < 10 && rnd >= 0) {
                    rnd += 10;
                }
                hurt = -(rnd / 100.0f);
            }
            else {
                hurt = 0.0f;
            }
        }
        else {
            hurt = 0.0f;
        }
        return hurt;
    }
    
    public static boolean getSkillAttack(final FightAtt att, final FightAtt rec) {
        float effect = 0.0f;
        final Random rd = new Random();
        int rnd = 0;
        rnd = rd.nextInt(100);
        final int mqd = att.getMqd();
        if (mqd >= 0 && mqd <= 999) {
            effect = 0.1f;
        }
        else if (mqd > 999 && mqd <= 9999) {
            effect = 0.1f + 0.1f * mqd / 9999.0f;
        }
        else {
            effect = 0.2f + 0.2f * (att.getLvl() / 100.0f) + 0.4f * mqd / 200000.0f;
        }
        return rnd <= SanGuoUtil.floatToint(effect * 100.0f);
    }
    
    public static boolean getDFlogs(final FightAtt att) {
        final boolean can = false;
        Session ses = null;
        if (att.getObjectType() == 1) {
            ses = Session.getSession(att.getRoleid());
        }
        else {
            if (att.getObjectType() != 2) {
                return false;
            }
            ses = Session.getSession(att.getMasterId());
        }
        FightBoutLogs boutlogs = null;
        try {
            boutlogs = (FightBoutLogs)ses.getAttribute("fightlogs");
        }
        catch (Exception e) {
            boutlogs = null;
        }
        if (boutlogs == null) {
            ses.setAttribute("fightlogs", (Object)new FightBoutLogs(att.getFightManager().getBout()));
        }
        else if (boutlogs.getContent() == null) {
            ses.setAttribute("fightlogs", (Object)new FightBoutLogs(att.getFightManager().getBout()));
        }
        else if (boutlogs.getContent().size() == 0) {
            ses.setAttribute("fightlogs", (Object)new FightBoutLogs(att.getFightManager().getBout()));
        }
        return can;
    }
    
    public static FightAtt loadMercenaryFightAtt(final int roleid, final String roleName, final int roleLvl, final NPCMercenary mercenary) {
        int npc_skill_id = 0;
        final UserRole npc = new UserRole();
        npc.setId(mercenary.getNpcid());
        npc.setName(mercenary.getName());
        npc.setRoletype(mercenary.getRoletype());
        npc.setLvl(mercenary.getLvl());
        npc.setHp(mercenary.getHp());
        npc.setMp(mercenary.getMp());
        npc.setResourceid(mercenary.getResourceid());
        npc.setHeader(mercenary.getHeader());
        final FightAtt att = new FightAtt(npc, 2);
        att.setMercenary(true);
        final ArrayList<NpcSkill> skill_list = (ArrayList<NpcSkill>)NPCLogic.getMissionNpcSkillId(mercenary.getNpcid());
        if (skill_list != null && skill_list.size() != 0) {
            npc_skill_id = skill_list.get(0).getSkillid();
            final UserSkill skill = SkillLogic.getNpcSkillBySkillid(mercenary.getNpcid(), npc_skill_id);
            if (skill != null) {
                att.setMercenarySkill(skill);
            }
        }
        att.setMasterId(roleid);
        att.setMasterName(roleName);
        att.setAp(mercenary.getAp());
        att.setSp(mercenary.getSp());
        att.setMaxHp(Formulary.calcMercenaryMaxHp(mercenary.getLvl(), mercenary.getHp_p(), mercenary.getCzl(), mercenary.getHp_ini_max()));
        att.setMaxMp(Formulary.calcNpcMaxMp(mercenary.getLvl(), mercenary.getMp_p(), mercenary.getCzl(), mercenary.getMp_ini_max()));
        att.setDF(mercenary.getDf());
        att.setNpcsort(mercenary.getSort());
        att.setResourceid(mercenary.getResourceid());
        att.setHeader(mercenary.getHeader());
        final Role npcrole = NPCLogic.getNpcRoleType(mercenary.getRoletype());
        if (npcrole != null) {
            att.setMzl(npcrole.getMzl());
            att.setLjl(npcrole.getLjl());
            att.setWlbjl(npcrole.getWlbjl());
            att.setFjl(npcrole.getFjl());
            att.setZml(npcrole.getZml());
            att.setFsbjl(npcrole.getFsbjl());
            att.setFzl(npcrole.getFzl());
            att.setDsl(npcrole.getDsl());
            att.setKwldj(npcrole.getKwldj());
            att.setKxhp(npcrole.getKxhp());
            att.setKrl(npcrole.getKrl());
            att.setKwb(npcrole.getKwb());
            att.setKwk(npcrole.getKwk());
            att.setKfjn(npcrole.getKfjn());
            att.setKfs(npcrole.getKfs());
            att.setKyh(npcrole.getKyh());
            att.setKd(npcrole.getKd());
            att.setKll(npcrole.getKll());
            att.setSex(MTK_Logic.getNpcSex(mercenary.getBase_npc_id()));
            final String[] imgs = MTK_Logic.getNPCFightImg(mercenary.getBase_npc_id());
            att.setImg_h(imgs[0]);
        }
        return att;
    }
    
    public static FightAtt loadLingPaiNpcFightAtt(final int roleid, final String roleName, final int roleLvl, final NPCBean mercenary) {
        int npc_skill_id = 0;
        final UserRole npc = new UserRole();
        npc.setId(mercenary.getNpcid());
        npc.setName(mercenary.getName());
        npc.setRoletype(mercenary.getRoletype());
        npc.setLvl(mercenary.getLvl());
        npc.setHp(mercenary.getHp());
        npc.setMp(mercenary.getMp());
        npc.setResourceid(mercenary.getResourceid());
        npc.setHeader(mercenary.getHeader());
        final FightAtt att = new FightAtt(npc, 2);
        final ArrayList<NpcSkill> skill_list = (ArrayList<NpcSkill>)NPCLogic.getMissionNpcSkillId(mercenary.getNpcid());
        if (skill_list != null && skill_list.size() != 0) {
            npc_skill_id = skill_list.get(0).getSkillid();
            final UserSkill skill = SkillLogic.getNpcSkillBySkillid(mercenary.getNpcid(), npc_skill_id);
            if (skill != null) {
                att.setMercenarySkill(skill);
            }
        }
        att.setMasterId(roleid);
        att.setMasterName(roleName);
        att.setAp(mercenary.getAp());
        att.setSp(mercenary.getSp());
        att.setMaxHp(Formulary.calcMercenaryMaxHp(mercenary.getLvl(), mercenary.getHp_p(), mercenary.getCzl(), mercenary.getHp_ini_max()));
        att.setMaxMp(Formulary.calcNpcMaxMp(mercenary.getLvl(), mercenary.getMp_p(), mercenary.getCzl(), mercenary.getMp_ini_max()));
        att.setDF(mercenary.getDf());
        att.setNpcsort(mercenary.getSort());
        att.setResourceid(mercenary.getResourceid());
        att.setHeader(mercenary.getHeader());
        final Role npcrole = NPCLogic.getNpcRoleType(mercenary.getRoletype());
        if (npcrole != null) {
            att.setMzl(npcrole.getMzl());
            att.setLjl(npcrole.getLjl());
            att.setWlbjl(npcrole.getWlbjl());
            att.setFjl(npcrole.getFjl());
            att.setZml(npcrole.getZml());
            att.setFsbjl(npcrole.getFsbjl());
            att.setFzl(npcrole.getFzl());
            att.setDsl(npcrole.getDsl());
            att.setKwldj(npcrole.getKwldj());
            att.setKxhp(npcrole.getKxhp());
            att.setKrl(npcrole.getKrl());
            att.setKwb(npcrole.getKwb());
            att.setKwk(npcrole.getKwk());
            att.setKfjn(npcrole.getKfjn());
            att.setKfs(npcrole.getKfs());
            att.setKyh(npcrole.getKyh());
            att.setKd(npcrole.getKd());
            att.setKll(npcrole.getKll());
            att.setSex(MTK_Logic.getNpcSex(mercenary.getBase_npc_id()));
        }
        return att;
    }
    
    public static PlayerPk initPlayerZLFight(final String player1Sid, final int player2Roleid, final int siteid) {
        return initPlayerZLFight(player1Sid, player2Roleid, siteid, 28);
    }
    
    public static PlayerPk initPlayerZLFight(final String player1Sid, final int palyer2Roleid, final int siteid, final int pk_type) {
        final Session player1 = Session.getSession(player1Sid);
        PlayerPk bout = null;
        if (player1 != null && !User.isFight(player1Sid)) {
            player1.removeAttribute("fightlogs");
            final FightAtt userAtt1 = loadPlayerFightAtt(player1Sid, pk_type);
            int wrCount = 0;
            if (userAtt1 != null && userAtt1.isAlive()) {
                bout = new PlayerPk(siteid, 2);
                if (pk_type > 0) {
                    bout.setPk_type(pk_type);
                }
                if (userAtt1.getBaseRoletype() == 2) {
                    ++wrCount;
                }
                bout.addPlayer(userAtt1, FightAtt.WE);
                bout.setLeadPlayer1(userAtt1.getRoleid());
                CortegeLogic.checkPlayerFightCortege(userAtt1.getRoleid(), userAtt1.getLvl());
                final ArrayList<CortegeBean> list = (ArrayList<CortegeBean>)CortegeLogic.getPlayerFightCortege(userAtt1.getRoleid());
                for (final CortegeBean bean : list) {
                    final FightAtt cortege = loadCortegeFightAtt(userAtt1.getRoleid(), bean, userAtt1.getName());
                    if (cortege != null) {
                        if (!zlCortegeCanFight(userAtt1.getRoleid(), cortege) && User.getTransformTimes(userAtt1.getRoletype()) == 0 && cortege.getLvl() - userAtt1.getLvl() > 10) {
                            CortegeLogic.setCortegeRest(cortege.getRoleid(), userAtt1.getRoleid());
                            ChatLogic.addSystemMessage(userAtt1.getRoleid(), "您的仙宠" + cortege.getName() + "高于您10级所以不能出战");
                        }
                        else if (cortege.getBaseRoletype() != 2 || wrCount < 2) {
                            TalentBean talent = new TalentBean();
                            if (bean.getUpgrade_npc_id() != 0 && cortege != null) {
                                talent = CortegeLogic.getTalent(bean.getUpgrade_npc_id(), bean.getId());
                                if (talent != null) {
                                    cortege.setCan_change(1);
                                    loadChangeCortegeFightAtt(userAtt1.getRoleid(), bean, talent, userAtt1.getName(), cortege);
                                }
                            }
                            if (cortege == null) {
                                continue;
                            }
                            bout.addCortege(cortege, FightAtt.WE);
                            if (cortege.getBaseRoletype() != 2) {
                                continue;
                            }
                            ++wrCount;
                        }
                        else {
                            CortegeLogic.setCortegeRest(cortege.getRoleid(), userAtt1.getRoleid());
                            ChatLogic.addSystemMessage(userAtt1.getRoleid(), "您已经有2名仙族出战，所以仙族仙宠" + cortege.getName() + "不能出战");
                        }
                    }
                }
                final int state = initPlayerAndCortegeZLFight(palyer2Roleid, bout, FightAtt.ENEMY);
                if (state != 1) {
                    return null;
                }
                player1.setAttribute("MTK_Fight_Name", (Object)bout.getPlayer(-10000).getName());
                bout.addSortQueue();
            }
        }
        return bout;
    }
    
    public static int initPlayerAndCortegeZLFight(final int roleid, final PlayerPk bout, final int side) {
        int wrCount = 0;
        final FightAtt userAtt = loadPlayerFightAtt(roleid, bout.getSite(), 28);
        if (userAtt == null) {
            return -1;
        }
        if (userAtt.getBaseRoletype() == 2) {
            ++wrCount;
        }
        bout.addPlayer(userAtt, side);
        bout.setLeadPlayer2(userAtt.getRoleid());
        CortegeLogic.checkPlayerFightCortege(roleid, userAtt.getLvl());
        final ArrayList<CortegeBean> list = (ArrayList<CortegeBean>)CortegeLogic.getPlayerFightCortege(roleid);
        int n = 0;
        for (final CortegeBean bean : list) {
            final FightAtt cortege = loadCortegeZLFightAtt(userAtt.getRoleid(), bean, userAtt.getName(), userAtt.getLvl(), bout.getSite(), n);
            if (cortege != null) {
                if (!zlCortegeCanFight(userAtt.getRoleid(), cortege) && User.getTransformTimes(userAtt.getRoletype()) == 0 && cortege.getLvl() - userAtt.getLvl() > 10) {
                    CortegeLogic.setCortegeRest(cortege.getRoleid(), userAtt.getRoleid());
                    ChatLogic.addSystemMessage(userAtt.getRoleid(), "您的仙宠" + cortege.getName() + "高于您10级所以不能出战");
                }
                else if (cortege.getBaseRoletype() != 2 || wrCount < 2) {
                    TalentBean talent = new TalentBean();
                    if (bean.getUpgrade_npc_id() != 0 && cortege != null) {
                        talent = CortegeLogic.getTalent(bean.getUpgrade_npc_id(), bean.getId());
                        if (talent != null) {
                            cortege.setCan_change(1);
                            loadChangeCortegeFightAtt(userAtt.getRoleid(), bean, talent, userAtt.getName(), cortege);
                        }
                    }
                    if (cortege == null) {
                        continue;
                    }
                    cortege.setPlayerCortege(false);
                    bout.addCortege(cortege, side);
                    if (cortege.getBaseRoletype() == 2) {
                        ++wrCount;
                    }
                    ++n;
                }
                else {
                    CortegeLogic.setCortegeRest(cortege.getRoleid(), userAtt.getRoleid());
                    ChatLogic.addSystemMessage(userAtt.getRoleid(), "您已经有2名仙族出战，所以仙族仙宠" + cortege.getName() + "不能出战");
                }
            }
        }
        return 1;
    }
    
    public static FightAtt loadCortegeZLFightAtt(final int roleid, final CortegeBean cortege, final String roleName, final int roleLvl, final int siteid, final int n) {
        FightAtt cortegeAtt = null;
        if (cortege != null && cortege.getHp() > 0) {
            final UserRole cort = new UserRole();
            cort.setId(n);
            cort.setName(cortege.getName());
            cort.setRoletype(cortege.getRoletype());
            cort.setLvl(cortege.getLvl());
            cort.setHp(Formulary.calcNpcMaxHp(cortege.getId(), cortege.getLvl(), cortege.getHp_p(), cortege.getCzl(), cortege.getHp_ini()));
            cort.setMp(Formulary.calcNpcMaxMp(cortege.getLvl(), cortege.getMp_p(), cortege.getCzl(), cortege.getMp_ini()));
            cort.setExp(cortege.getExp());
            cort.setDefault_attack_type(cortege.getDefault_attack_type());
            cort.setResourceid(cortege.getResourceid());
            cort.setCzl(cortege.getCzl());
            cort.setHp_ini(cortege.getHp_ini());
            cort.setHp_p(cortege.getHp_p());
            cort.setSort(cortege.getSort());
            cort.setHeader(cortege.getHeader());
            cort.setUpgrade_npc_id(cortege.getUpgrade_npc_id());
            cort.setNpc_id(cortege.getNpc_id());
            cort.setBase_npc_id(cortege.getNpc_base_id());
            cortegeAtt = new FightAtt(cort, 2);
            cortegeAtt.setZlId(cortege.getId());
            cortegeAtt.setHas_change(false);
            cortegeAtt.setWood(cortege.getWood());
            cortegeAtt.setMp_p(cortege.getMp_p());
            cortegeAtt.setMasterId(roleid);
            cortegeAtt.setMasterName(roleName);
            cortegeAtt.setMqd(cortege.getMqd());
            final int sp = Formulary.calcNpcMaxSp(cortege.getId(), cortege.getCzl(), cortege.getSp_p(), cortege.getSp_ini());
            cortegeAtt.setAp(Formulary.calcNpcMaxAp(cortege.getId(), cortege.getLvl(), cortege.getAp_p(), cortege.getCzl(), cortege.getAp_ini()));
            cortegeAtt.setSp(sp);
            cortegeAtt.setDF(Formulary.calcNpcDf(cortege.getHp_p(), cortege.getLvl()));
            cortegeAtt.setMaxHp(Formulary.calcNpcMaxHp(0, cortege.getLvl(), cortege.getHp_p(), cortege.getCzl(), cortege.getHp_ini()));
            cortegeAtt.setMaxMp(Formulary.calcNpcMaxMp(cortege.getLvl(), cortege.getMp_p(), cortege.getCzl(), cortege.getMp_ini()));
            cortegeAtt.setResourceid(cortege.getResourceid());
            if (cortegeAtt.getHp() > cortegeAtt.getMaxHp()) {
                cortegeAtt.setHp(cortegeAtt.getMaxHp());
            }
            final Role npcrole = NPCLogic.getNpcRoleType(cortege.getRoletype());
            final Arming_Bean c_eff = CortegeLogic.cortegeeffect(cortege.getId());
            cortegeAtt.setMzl(npcrole.getMzl() + 0.15f * (cortege.getMqd() / 200000.0f));
            cortegeAtt.setWlbjl(npcrole.getWlbjl() + 0.1f * (cortege.getMqd() / 200000.0f));
            cortegeAtt.setFjl(npcrole.getFjl() + 0.1f * (cortege.getMqd() / 200000.0f));
            cortegeAtt.setZml(npcrole.getZml() + 0.05f * (cortege.getMqd() / 200000.0f));
            cortegeAtt.setFsbjl(npcrole.getFsbjl() + 0.15f * (cortege.getMqd() / 200000.0f));
            cortegeAtt.setDsl(npcrole.getDsl() + 0.1f * (cortege.getMqd() / 200000.0f));
            cortegeAtt.setSex(MTK_Logic.getNpcSex(cortege.getNpc_id()));
            cortegeAtt.setLjl(npcrole.getLjl());
            cortegeAtt.setFzl(npcrole.getFzl());
            cortegeAtt.setKwldj(npcrole.getKwldj() + c_eff.getK_wl_f());
            cortegeAtt.setKxhp(npcrole.getKxhp() + c_eff.getK_xi_f());
            cortegeAtt.setKrl(npcrole.getKrl() + c_eff.getK_luan_f());
            cortegeAtt.setKwk(npcrole.getKwk() + c_eff.getK_wei_f());
            cortegeAtt.setKfjn(npcrole.getKfjn() + c_eff.getK_feng_f());
            cortegeAtt.setKfs(npcrole.getKfs() + c_eff.getK_fa_f());
            cortegeAtt.setKyh(npcrole.getKyh() + c_eff.getK_yao_f());
            cortegeAtt.setKd(npcrole.getKd() + c_eff.getK_du_f());
            cortegeAtt.setKll(npcrole.getKll() + c_eff.getK_ll_f());
            cortegeAtt.setKss(npcrole.getKss() + c_eff.getK_ss_f());
        }
        return cortegeAtt;
    }
    
    public static int[] attackZLFight(final FightAtt attacker, final Hashtable players, final Hashtable corteges) {
        final int[] attack = new int[4];
        if (attacker != null && attacker.isZLRole()) {
            if (attacker.getObjectType() == 1) {
                final UserSkill skill = SkillLogic.getFirstSkillInfo(attacker.getZlId());
                if (skill != null) {
                    if (skill.getEffect_side() == 0) {
                        int descMp = 0;
                        if (skill.getEffecttype() == SkillEffect.EFFECTTYPE_COMMAND) {
                            descMp = SkillLogic.getSkillNeedMp(attacker.getBaseRoletype(), skill.getGrade(), skill.getUseCount());
                        }
                        else {
                            descMp = SkillLogic.getHuaJingSkillNeedMp(attacker.getBaseRoletype(), skill.getGrade(), skill.getUseCount());
                        }
                        final int[] object = priority_2(attacker, players, corteges);
                        if (skill != null && attacker.getMp() >= descMp) {
                            attack[0] = object[0];
                            attack[1] = object[1];
                            attack[2] = 2;
                            attack[3] = skill.getSkillid();
                            return attack;
                        }
                    }
                    else {
                        int descMp = 0;
                        if (skill.getEffecttype() == SkillEffect.EFFECTTYPE_COMMAND) {
                            descMp = SkillLogic.getSkillNeedMp(attacker.getBaseRoletype(), skill.getGrade(), skill.getUseCount());
                        }
                        else {
                            descMp = SkillLogic.getHuaJingSkillNeedMp(attacker.getBaseRoletype(), skill.getGrade(), skill.getUseCount());
                        }
                        final int[] object = getRandObjectByMySide(attacker.getObjectSide(), players, corteges);
                        if (skill != null && attacker.getMp() >= descMp) {
                            attack[0] = object[0];
                            attack[1] = object[1];
                            attack[2] = 2;
                            attack[3] = skill.getSkillid();
                            return attack;
                        }
                    }
                }
            }
            else {
                final UserSkill skill = SkillLogic.getCortegeFirstSkillInfo(attacker.getZlId());
                if (skill != null) {
                    if (skill.getEffect_side() == 0) {
                        int descMp = 0;
                        if (skill.getEffecttype() == SkillEffect.EFFECTTYPE_COMMAND) {
                            descMp = SkillLogic.getSkillNeedMp(attacker.getBaseRoletype(), skill.getGrade(), skill.getUseCount());
                        }
                        else {
                            descMp = SkillLogic.getHuaJingSkillNeedMp(attacker.getBaseRoletype(), skill.getGrade(), skill.getUseCount());
                        }
                        final int[] object = priority_2(attacker, players, corteges);
                        if (attacker.getMp() >= descMp) {
                            attack[0] = object[0];
                            attack[1] = object[1];
                            attack[2] = 2;
                            attack[3] = skill.getSkillid();
                            return attack;
                        }
                    }
                    else {
                        int descMp = 0;
                        if (skill.getEffecttype() == SkillEffect.EFFECTTYPE_COMMAND) {
                            descMp = SkillLogic.getSkillNeedMp(attacker.getBaseRoletype(), skill.getGrade(), skill.getUseCount());
                        }
                        else {
                            descMp = SkillLogic.getHuaJingSkillNeedMp(attacker.getBaseRoletype(), skill.getGrade(), skill.getUseCount());
                        }
                        final int[] object = getRandObjectByMySide(attacker.getObjectSide(), players, corteges);
                        if (attacker.getMp() > descMp) {
                            attack[0] = object[0];
                            attack[1] = object[1];
                            attack[2] = 2;
                            attack[3] = skill.getSkillid();
                            return attack;
                        }
                    }
                }
            }
        }
        final int[] object2 = priority_2(attacker, players, corteges);
        attack[0] = object2[0];
        attack[1] = object2[1];
        attack[2] = 1;
        attack[3] = 0;
        return attack;
    }
    
    private static int[] priority_2(final FightAtt attacker, final Hashtable<Integer, FightAtt> players, final Hashtable<Integer, FightAtt> corteges) {
        FightAtt temp = null;
        final int[] a = new int[2];
        int sp = 0;
        Enumeration<FightAtt> e = corteges.elements();
        while (e.hasMoreElements()) {
            temp = e.nextElement();
            if (temp != null && temp.isFight() && temp.isAlive() && !temp.isFlee() && temp.getObjectSide() != attacker.getObjectSide() && temp.getSp() > sp) {
                sp = temp.getSp();
                a[0] = temp.getRoleid();
                a[1] = 2;
            }
        }
        e = players.elements();
        while (e.hasMoreElements()) {
            temp = e.nextElement();
            if (temp != null && temp.isFight() && temp.isAlive() && !temp.isFlee() && temp.getObjectSide() != attacker.getObjectSide() && temp.getSp() > sp) {
                sp = temp.getSp();
                a[0] = temp.getRoleid();
                a[1] = 1;
            }
        }
        return a;
    }
    
    private static int[] getRandObjectByMySide(final int objectSide, final Hashtable<Integer, FightAtt> players, final Hashtable<Integer, FightAtt> corteges) {
        FightAtt temp = null;
        int[] a = new int[2];
        final ArrayList<int[]> object = new ArrayList<int[]>();
        Enumeration<FightAtt> e = corteges.elements();
        while (e.hasMoreElements()) {
            temp = e.nextElement();
            if (temp != null && temp.isFight() && temp.isAlive() && !temp.isFlee() && temp.getObjectSide() == objectSide) {
                object.add(new int[] { temp.getRoleid(), 2 });
            }
        }
        e = players.elements();
        while (e.hasMoreElements()) {
            temp = e.nextElement();
            if (temp != null && temp.isFight() && !temp.isFlee() && temp.getObjectSide() == objectSide) {
                object.add(new int[] { temp.getRoleid(), 1 });
            }
        }
        if (object.size() > 0) {
            a = object.get(SanGuoUtil.getRan(object.size()));
        }
        return a;
    }
    
    public static PlayerNpcBoutFight initPlayerPlunderBOSSAIPK(final String player1Sid, final ArrayList<FightAICortegeBean> AINpcList) {
        return initPlayerVsAINPCFight(player1Sid, AINpcList, 0, 0, 0, 10);
    }
    
    private static PlayerNpcBoutFight initPlayerVsAINPCFight(final String player1Sid, final List<FightAICortegeBean> AINpcList, final int siteid, final int bet, final int fight_mode, final int pk_type) {
        final Session player1 = Session.getSession(player1Sid);
        PlayerNpcBoutFight bout = null;
        if (player1 == null) {
            return null;
        }
        if (AINpcList == null || AINpcList.size() == 0) {
            return null;
        }
        if (User.isFight(player1Sid)) {
            return null;
        }
        FightAtt userAtt1 = loadPlayerFightAtt(player1Sid, 10);
        if (userAtt1 == null || !userAtt1.isAlive()) {
            return null;
        }
        if (FbManager.usermap.containsKey(userAtt1.getRoleid())) {
            userAtt1 = FbManager.changePlayerFightAtt(userAtt1, User.getUserCurSiteId(player1Sid));
        }
        player1.removeAttribute("fightlogs");
        bout = new PlayerNpcBoutFight(siteid, fight_mode);
        if (pk_type > 0) {
            bout.setBet(bet);
            bout.setPk_type(pk_type);
        }
        bout.addPlayer(userAtt1, FightAtt.WE);
        bout.setLeadPlayer1(userAtt1.getRoleid());
        final ArrayList<CortegeBean> list = (ArrayList<CortegeBean>)CortegeLogic.getPlayerFightCortege(userAtt1.getRoleid());
        for (final CortegeBean bean : list) {
            FightAtt cortege = loadCortegeFightAtt(userAtt1.getRoleid(), bean, userAtt1.getName());
            if (cortege != null) {
                if (FbManager.usermap.containsKey(userAtt1.getRoleid())) {
                    cortege = FbManager.changePlayerFightAtt(cortege, User.getUserCurSiteId(player1Sid));
                }
                bout.addCortege(cortege, FightAtt.WE);
            }
        }
        if (list.size() < 3 && userAtt1.getLvl() < 40) {
            final PlayerMercenary pm = Mercenary_Logic.getPlayerMercenaryFightingNpcInfo(userAtt1.getRoleid());
            if (pm != null) {
                final NPCMercenary m = Mercenary_Logic.getNpcMercenaryByNpcId(pm.getNpcid());
                if (m != null) {
                    FightAtt m_fight_att = loadMercenaryFightAtt(userAtt1.getRoleid(), userAtt1.getName(), userAtt1.getLvl(), m);
                    if (m_fight_att != null) {
                        if (FbManager.usermap.containsKey(userAtt1.getRoleid())) {
                            m_fight_att = FbManager.changePlayerFightAtt(m_fight_att, User.getUserCurSiteId(player1Sid));
                        }
                        m_fight_att.setPlayerCortege(false);
                        bout.addCortege(m_fight_att, FightAtt.WE);
                    }
                }
            }
        }
        for (final FightAICortegeBean aiNpc : AINpcList) {
            FightAtt npcAtt = loadAINpcFightAtt(aiNpc);
            if (npcAtt != null) {
                if (FbManager.usermap.containsKey(userAtt1.getRoleid())) {
                    final HashMap<Integer, FightAIBean> i = (HashMap<Integer, FightAIBean>)FbLogic.selectFbNpcPointUp(FbManager.usermap.get(userAtt1.getRoleid()).getFbid(), aiNpc.getId());
                    if (i.size() > 0 && i.containsKey(aiNpc.getId())) {
                        final int mid = i.get(aiNpc.getId()).getMissionid();
                        final FbCaseMission mission = FbLogic.selectFbCaseMission(FbManager.usermap.get(userAtt1.getRoleid()).getCid(), mid);
                        if (mission.getMission_state() == -1 && mission.getMission_state() == 1000) {
                            npcAtt = FbManager.npcPointUp(npcAtt, i.get(aiNpc.getId()));
                        }
                    }
                }
                bout.setChoose_mode(123);
                bout.addAiNpc(npcAtt, FightAtt.ENEMY);
            }
        }
        player1.setAttribute("MTK_Fight_Name", (Object)AINpcList.get(0).getName());
        bout.addSortQueue();
        return bout;
    }
    
    public static FightAtt loadAINpcFightAtt(final FightAICortegeBean aiNpc) {
        FightAtt cortegeAtt = null;
        if (aiNpc != null) {
            final UserRole cort = new UserRole();
            cort.setId(aiNpc.getId());
            cort.setName(aiNpc.getName());
            cort.setRoletype(aiNpc.getRoletype());
            cort.setLvl(aiNpc.getLvl());
            cort.setHp(aiNpc.getHp());
            cort.setMp(aiNpc.getMp());
            cort.setExp(aiNpc.getExp());
            cort.setDefault_attack_type(aiNpc.getDefault_attack_type());
            cortegeAtt = new FightAtt(cort, 0);
            cortegeAtt.setAiId(aiNpc.getAiBean().getId());
            cortegeAtt.setSex(aiNpc.getSex());
            cortegeAtt.setAiNpcSkill(aiNpc.getAiNpcSkill());
            cortegeAtt.setMasterId(aiNpc.getMaster_id());
            cortegeAtt.setMqd(aiNpc.getMqd());
            cortegeAtt.setNpcsort(aiNpc.getSort());
            final int sp = Formulary.calcNpcMaxSp(aiNpc.getId(), aiNpc.getCzl(), aiNpc.getSp_p(), aiNpc.getSp_ini());
            cortegeAtt.setAp(Formulary.calcNpcMaxAp(aiNpc.getLvl(), aiNpc.getAp_p(), aiNpc.getCzl(), aiNpc.getAp_ini()));
            cortegeAtt.setSp(sp);
            cortegeAtt.setDF(Formulary.calcNpcDf(aiNpc.getHp_p(), aiNpc.getLvl()));
            if (aiNpc.getAp_ini() == 0) {
                cortegeAtt.setAp(aiNpc.getAp_p());
            }
            if (aiNpc.getSp_ini() == 0) {
                cortegeAtt.setSp(aiNpc.getSp_p());
            }
            int maxhp = Formulary.calcNpcMaxHp(aiNpc.getLvl(), aiNpc.getHp_p(), aiNpc.getCzl(), aiNpc.getHp_ini());
            if (maxhp == 0) {
                maxhp = aiNpc.getHp();
            }
            int maxmp = Formulary.calcNpcMaxMp(aiNpc.getLvl(), aiNpc.getMp_p(), aiNpc.getCzl(), aiNpc.getMp_ini());
            if (maxmp == 0) {
                maxmp = aiNpc.getMp();
            }
            cortegeAtt.setMaxHp(maxhp);
            cortegeAtt.setMaxMp(maxmp);
            cortegeAtt.setNpcsort(aiNpc.getSort());
            cortegeAtt.setResourceid(aiNpc.getResourceid());
            cortegeAtt.setWood(aiNpc.getWood());
            final Role npcrole = NPCLogic.getNpcRoleType(aiNpc.getRoletype());
            if (npcrole == null) {
                System.out.println("AI DEBUG:FightLogic.loadAINpcFightAtt:NPCLogic.getNpcRoleType failed.");
                return null;
            }
            cortegeAtt.setMzl(npcrole.getMzl() + aiNpc.getAiBean().getMzl());
            cortegeAtt.setWlbjl(npcrole.getWlbjl() + aiNpc.getAiBean().getWlbjl());
            cortegeAtt.setFjl(npcrole.getFjl() + aiNpc.getAiBean().getFjl());
            cortegeAtt.setZml(npcrole.getZml() + aiNpc.getAiBean().getZml());
            cortegeAtt.setFsbjl(npcrole.getFsbjl() + aiNpc.getAiBean().getFsbjl());
            cortegeAtt.setDsl(npcrole.getDsl() + aiNpc.getAiBean().getDsl());
            cortegeAtt.setLjl(npcrole.getLjl() + aiNpc.getAiBean().getLjl());
            cortegeAtt.setFzl(npcrole.getFzl() + aiNpc.getAiBean().getFzl());
            cortegeAtt.setKss(npcrole.getKss() + aiNpc.getAiBean().getKss());
            cortegeAtt.setKwldj(npcrole.getKwldj() + aiNpc.getAiBean().getKwldj());
            cortegeAtt.setKxhp(npcrole.getKxhp() + aiNpc.getAiBean().getKxhp());
            cortegeAtt.setKrl(npcrole.getKrl() + aiNpc.getAiBean().getKrl());
            cortegeAtt.setKwk(npcrole.getKwk() + aiNpc.getAiBean().getKwk());
            cortegeAtt.setKfjn(npcrole.getKfjn() + aiNpc.getAiBean().getKfjn());
            cortegeAtt.setKfs(npcrole.getKfs() + aiNpc.getAiBean().getKfs());
            cortegeAtt.setKyh(npcrole.getKyh() + aiNpc.getAiBean().getKyh());
            cortegeAtt.setKd(npcrole.getKd() + aiNpc.getAiBean().getKd());
            cortegeAtt.setKll(npcrole.getKll() + aiNpc.getAiBean().getKll());
        }
        return cortegeAtt;
    }
    
    private static boolean zlCortegeCanFight(final int roleid, final FightAtt cb) {
        final VipRoleInfo vip = VipLogic.getUserVipInfo(roleid);
        boolean can = false;
        if (vip != null) {
            if (cb.getLvl() <= 30 && vip.getLevel() >= 1 && vip.getLevel() <= 3) {
                can = true;
            }
            else if (cb.getLvl() <= 40 && vip.getLevel() == 4) {
                can = true;
            }
            else if (cb.getLvl() <= 50 && vip.getLevel() == 6) {
                can = true;
            }
            else if (cb.getLvl() <= 60 && vip.getLevel() == 7) {
                can = true;
            }
            else if (cb.getLvl() <= 70 && vip.getLevel() == 8) {
                can = true;
            }
        }
        return can;
    }
    
    public static int getNpcLvl(final FightBase fight) {
        final ArrayList<FightAtt> npcs = (ArrayList<FightAtt>)fight.getNpcs();
        int npclvl = 0;
        for (int k = 0; k < npcs.size(); ++k) {
            final FightAtt npc = npcs.get(k);
            if (npclvl < npc.getLvl()) {
                npclvl = npc.getLvl();
            }
        }
        return npclvl;
    }
}
