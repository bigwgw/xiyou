 package com.game.xiyou.fight;
 
 import com.game.xiyou.Constant;
import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.ArenaUser;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.ChiBiUser;
 import com.game.xiyou.bean.FightPowerBean;
 import com.game.xiyou.bean.FightQueue;
 import com.game.xiyou.bean.HorseBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.PlunderUser;
 import com.game.xiyou.bean.SectPkUser;
import com.game.xiyou.bean.SiteBean;
import com.game.xiyou.bean.SitePlunder;
import com.game.xiyou.bean.UserRole;
import com.game.xiyou.db.Act11DAO;
 import com.game.xiyou.db.FightDAO;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.logic.AccomplishmentLogic;
 import com.game.xiyou.logic.ArmingLogic;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.FightVideoTapeLogic;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.HDLogic;
 import com.game.xiyou.logic.HorseLogic;
 import com.game.xiyou.logic.Mine_Logic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.SectFightLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
import com.game.xiyou.mtk.logic.MTK_Logic;
import com.game.xiyou.sky_module.SanguoRequest;
import com.game.xiyou.sky_module.SanguoResponse;

import java.util.ArrayList;
 import java.util.Enumeration;
 import java.util.Hashtable;
 import java.util.Random;
 public class PlayerPk extends FightBase
 {
     public boolean isWsfbj;
     public static String[] duelpresentgoodsname;
     public static int[] duelpresentgoodsid;
     
     static {
         PlayerPk.duelpresentgoodsname = new String[] { "微光之匙", "星光之匙", "原石宝锤", "精石宝锤", "初级仙宠金丹", "高级仙宠金丹", "特级仙宠金丹" };
         PlayerPk.duelpresentgoodsid = new int[] { 79, 80, 157, 158, 147, 148, 149 };
     }
     
     public PlayerPk(final int site, final int fightMode) {
         super(site, fightMode);
     }
     
     @Override
     public boolean startFighting() {
         this.checkZLAttack();
        
         int state1 = 0;
         int state2 = 0;
         try {
             state1 = FightVideoTapeLogic.SELECT_FightVideo_IS_Opne(this.getLeadPlayer1());
         }
         catch (Exception ex) {}
         try {
             state2 = FightVideoTapeLogic.SELECT_FightVideo_IS_Opne(this.getLeadPlayer2());
         }
         catch (Exception ex2) {}
         if (this.willVideotape()) {
             state1 = 1;
             state2 = 1;
         }
         if (SanGuoUtil.set_lx_button && (state1 == 1 || state2 == 1)) {
             int fight_id = 0;
             int fid = 0;
             try {
                 try {
                     fight_id = this.getFightid();
                 }
                 catch (Exception e3) {
                     fight_id = 0;
                 }
                 if (fight_id != 0) {
                     this.fightid = fight_id;
                 }
                 else {
                     fid = FightDAO.insertPlayerPk((FightBase)this);
                     FightDAO.insertIntoPlayerFightInfo((FightBase)this, fid);
                     this.fightid = fid;
                 }
             }
             catch (Exception e1) {
                 e1.printStackTrace();
             }
         }
         for (final Integer userid : this.playerid) {
             final FightAtt player = (FightAtt) this.players.get(userid);
             if (!player.isFlee() && !this.isPlayerAttack(userid)) {
                 return false;
             }
         }
         for (final Integer id : this.cortegeid) {
             final FightAtt cortege = (FightAtt) this.corteges.get(id);
             if (cortege != null && !cortege.isFlee() && cortege.isAlive() && !this.isCortegeAttack(id)) {
                 return false;
             }
         }
         FightLogs.remove(this.players, this.key);
         this.fighting = true;
         if (SanGuoUtil.set_lx_button && (state1 == 1 || state2 == 1)) {
             this.isinsert = 1;
         }
         FightLogic.playerVsPlayerFight(this);
         this.init();
         final Enumeration e2 = this.corteges.elements();
         while (e2.hasMoreElements()) {
             final FightAtt cFAtt = (FightAtt) e2.nextElement();
             if (cFAtt.getCan_change() == 1) {
                 if (cFAtt.isHas_change()) {
                     cFAtt.setChange_bout();
                     cFAtt.setWill_change(0);
                 }
                 else if (cFAtt.getChange_count() < 3) {
                     final float can_change = FightLogic.Shape_changed(cFAtt);
                     if (can_change > 0.0f && PlayerPk.rd.nextInt(100) <= can_change * 100.0f) {
                         cFAtt.setHas_change(true);
                         cFAtt.setChange_bout();
                         cFAtt.setChange_count();
                         this.setHaschange(1);
                         cFAtt.setWill_change(1);
                         cFAtt.setOver_change(false);
                     }
                 }
             }
             if (cFAtt.isOver_change()) {
                 this.setHaschange(1);
                 cFAtt.setWill_change(0);
                 cFAtt.setOver_change(false);
             }
         }
         for (final Integer userid : this.playerid) {
             final FightAtt att = (FightAtt) this.players.get(userid);
             if (att.isLock()) {
                 att.increateLockedBoutCount();
             }
             if (att.isLuan()) {
                 att.increateLuanedBoutCount();
             }
             if (att.isSmcgLock()) {
                 att.increateSmcgLockedBoutCount();
             }
             if (att.isGrjtskill()) {
                 att.increateGrjtBoutCount();
             }
             if (att.isHtmd_attacker()) {
                 att.increateHtmdSkillBoutCount();
             }
             if (att.isNo_caster()) {
                 att.increateNo_casterBoutCount();
             }
             if (att.isAdccskill()) {
                 att.increateAdccBoutCount();
             }
             if (att.isLiJie()) {
                 att.increateLjBoutCount();
             }
             att.increateWgjdCount();
             att.increateBleedCount();
             att.descreateSkillApMulLastBout();
             att.clearLastdesHp();
         }
         for (final Integer cortege2 : this.cortegeid) {
             final FightAtt cortegeAtt = (FightAtt) this.corteges.get(cortege2);
             if (cortegeAtt.isLock()) {
                 cortegeAtt.increateLockedBoutCount();
             }
             if (cortegeAtt.isLuan()) {
                 cortegeAtt.increateLuanedBoutCount();
             }
             if (cortegeAtt.isSmcgLock()) {
                 cortegeAtt.increateSmcgLockedBoutCount();
             }
             if (cortegeAtt.isGrjtskill()) {
                 cortegeAtt.increateGrjtBoutCount();
             }
             if (cortegeAtt.isNo_caster()) {
                 cortegeAtt.increateNo_casterBoutCount();
             }
             if (cortegeAtt.isAdccskill()) {
                 cortegeAtt.increateAdccBoutCount();
             }
             if (cortegeAtt.isHtmd_attacker()) {
                 cortegeAtt.increateHtmdSkillBoutCount();
             }
             if (cortegeAtt.isLiJie()) {
                 cortegeAtt.increateLjBoutCount();
             }
             cortegeAtt.increateWgjdCount();
             cortegeAtt.increateBleedCount();
             cortegeAtt.descreateSkillApMulLastBout();
             cortegeAtt.clearLastdesHp();
         }
         return true;
     }
     
     @Override
     public void init() {
         super.init();
         if (this.isFigthboutOver()) {
        	 Session pl1 = Session.getSession(this.leadPlayer1);
        	 Session pl2 = Session.getSession(this.leadPlayer2);
        	 long zhandou_chaoshi_time=-1L;
        	 if(pl1!=null&&pl1.getAttribute("zhandou_chaoshi_time")!=null) {
        		 zhandou_chaoshi_time=((long) pl1.getAttribute("zhandou_chaoshi_time"));
        		 if(zhandou_chaoshi_time>0L) {
        			 pl1.removeAttribute("zhandou_chaoshi_time");
        		 }
        	 }else if(pl2!=null&&pl2.getAttribute("zhandou_chaoshi_time")!=null) {
        		 zhandou_chaoshi_time=((long) pl2.getAttribute("zhandou_chaoshi_time"));
        		 if(zhandou_chaoshi_time>0L) {
        			 pl2.removeAttribute("zhandou_chaoshi_time");
        		 }
        	 }
             if (this.isQc()) {
                 FightAtt att = this.getPlayer(this.leadPlayer1);
                 final int winer = this.getPkWiner();
                 if (this.bet > 0) {
                     if (winer == this.leadPlayer1) {
                         TempLogic.userAddMoney(this.leadPlayer1, 2 * this.bet, 54, 0, 0);
                         FightLogs.addLogs(att, null, null, 31, 0, "", "attobject赢得赌注" + this.bet + "银两", 1);
                         if (this.bet >= 10000 && this.bet >= 10000) {
                             ChatLogic.sendWordChat(String.valueOf(att.getName()) + "在与" + this.getPlayer(this.leadPlayer2).getName() + "切磋中赢得" + this.bet + "银两");
                         }
                     }
                     else if ((att = this.getPlayer(this.leadPlayer2)) != null) {
                         TempLogic.userAddMoney(this.leadPlayer2, 2 * this.bet, 54, 0, 0);
                         att = this.getPlayer(this.leadPlayer2);
                         FightLogs.addLogs(att, null, null, 31, 0, "", "attobject赢得赌注" + this.bet + "银两", 1);
                         if (this.bet >= 10000) {
                             ChatLogic.sendWordChat(String.valueOf(att.getName()) + "在与" + this.getPlayer(this.leadPlayer1).getName() + "切磋中赢得" + this.bet + "银两");
                         }
                     }
                 }
                 if (FunctionSettingLogic.getHDStateFromMaster(31)) {
                     int standarExp = 0;
                     final MyGoodsBean mgb1 = Goods_Logic.getMyGoods(this.leadPlayer1, 434);
                     final MyGoodsBean mgb2 = Goods_Logic.getMyGoods(this.leadPlayer2, 434);
                     if (mgb1 != null && mgb2 != null) {
                         standarExp = HDLogic.standarExp_50(winer);
                         Goods_Logic.userAddGoods(this.leadPlayer1, 434, -1, 2);
                         Goods_Logic.userAddGoods(this.leadPlayer2, 434, -1, 2);
                         if (winer == this.leadPlayer1) {
                             ChatLogic.addSystemMessage(winer, "恭喜您在与" + this.getPlayer(this.leadPlayer2).getName() + "切磋中获胜，获得驱鬼奖励50次标准战斗经验值" + standarExp);
                             ChatLogic.addSystemMessage(this.leadPlayer2, "非常遗憾,您战败了.再接再厉！");
                         }
                         else {
                             ChatLogic.addSystemMessage(winer, "恭喜您在与" + this.getPlayer(this.leadPlayer1).getName() + "切磋中获胜，获得驱鬼奖励50次标准战斗经验值" + standarExp);
                             ChatLogic.addSystemMessage(this.leadPlayer1, "非常遗憾,您战败了.再接再厉！");
                         }
                         ChatLogic.sendWordChat(String.valueOf(att.getName()) + "在与" + this.getPlayer(this.leadPlayer2).getName() + "切磋中获胜,获得驱鬼奖励50次标准战斗经验值" + standarExp);
                     }
                 }
                 FightAtt fail = null;
                 att = this.getPlayer(this.leadPlayer1);
                 if (winer == this.leadPlayer1) {
                     att = this.getPlayer(this.leadPlayer1);
                     fail = this.getPlayer(this.leadPlayer2);
                 }
                 else {
                     fail = this.getPlayer(this.leadPlayer1);
                     att = this.getPlayer(this.leadPlayer2);
                 }
                 if (att != null && fail != null) {
                     FightLogs.addLogs(fail, null, null, 31, 0, "", "你被" + att.getLvl() + "级" + Constant.roleyname[att.getBaseRoletype()] + att.getName() + ",打败了!", 0);
                 }
             }
             else if (this.isArenaPk()) {
                 FightAtt att = null;
                 FightAtt fail2 = null;
                 att = this.getPlayer(this.leadPlayer1);
                 int winer2 = 0;
                 int failer = 0;
                 if (ArenaSessionManager.isOpen()) {
                     winer2 = this.getPkWiner();
                     failer = ((winer2 == this.leadPlayer1) ? this.leadPlayer2 : this.leadPlayer1);
                     fail2 = this.getPlayer(failer);
                     att = this.getPlayer(winer2);
                     final ArenaUser user1 = ArenaSessionManager.getArenaPkUser(this.leadPlayer1);
                     final ArenaUser user2 = ArenaSessionManager.getArenaPkUser(this.leadPlayer2);
                     String user1_name = "";
                     String user2_name = "";
                     if (user1 != null) {
                         user1_name = user1.getName();
                     }
                     else {
                         user1_name = TempLogic.getUserName(this.leadPlayer1);
                     }
                     if (user2 != null) {
                         user2_name = user2.getName();
                     }
                     else {
                         user2_name = TempLogic.getUserName(this.leadPlayer2);
                     }
                     final int jf = ArenaSessionManager.getJf(winer2, failer);
                     final int failgetexp = ArenaSessionManager.getFailExp(winer2, failer);
                     final int wingetexp = ArenaSessionManager.getWinExp(winer2, failer);
                     final int fightCount = SanGuoLogic.getArenaPlayerFightCount(ArenaSessionManager.getArenaid(), winer2);
                     if (fightCount < 15) {
                         SanGuoLogic.increatePlayerFightJf(ArenaSessionManager.getArenaid(), winer2, jf);
                     }
                     SanGuoLogic.insertArenaPkFight(ArenaSessionManager.getArenaid(), this.leadPlayer1, user1_name, this.leadPlayer2, user2_name, winer2, jf);
                     ArenaSessionManager.terminateOnline(this.leadPlayer1);
                     ArenaSessionManager.terminateOnline(this.leadPlayer2);
                     if (att != null && fail2 != null) {
                         fail2.increateExp(failgetexp);
                         att.increateExp(wingetexp);
                         FightLogs.addLogs(att, null, null, 32, wingetexp, "", "attobject获得" + wingetexp + "经验奖励.", 0);
                         FightLogs.addLogs(fail2, null, null, 32, failgetexp, "", "attobject获得" + failgetexp + "经验奖励.", 0);
                         if (!User.playerUpgrade(att.getSid())) {
                             FightLogic.updateFullRoleAtt(att);
                         }
                         if (!User.playerUpgrade(fail2.getSid())) {
                             FightLogic.updateFullRoleAtt(fail2);
                         }
                         try {
                             FightAtt cortege = null;
                             for (int i = 0; i < this.cortegeid.size(); ++i) {
                                 final int id = this.cortegeid.get(i);
                                 cortege = (FightAtt) this.getCorteges().get(id);
                                 if (cortege != null && cortege.getMasterId() == winer2 && cortege.isFight() && cortege.isAlive() && !cortege.isFlee()) {
                                     cortege.increateExp(wingetexp);
                                     CortegeLogic.updateCortegeAtt(cortege.getRoleid(), cortege.getMaxMp(), cortege.getMaxHp(), cortege.getExp(), cortege.getMqd());
                                     CortegeLogic.terminateCortegeList(cortege.getMasterId());
                                     FightLogs.addLogs(cortege, null, null, 32, wingetexp, "", "attobject的仙宠" + cortege.getName() + "获得" + wingetexp + "经验奖励", 0);
                                 }
                                 else if (cortege != null && cortege.getMasterId() == failer && cortege.isFight() && cortege.isAlive() && !cortege.isFlee()) {
                                     cortege.increateExp(failgetexp);
                                     CortegeLogic.updateCortegeAtt(cortege.getRoleid(), cortege.getMaxMp(), cortege.getMaxHp(), cortege.getExp(), cortege.getMqd());
                                     CortegeLogic.terminateCortegeList(cortege.getMasterId());
                                     FightLogs.addLogs(cortege, null, null, 32, failgetexp, "", "attobject的仙宠" + cortege.getName() + "获得" + failgetexp + "经验奖励", 0);
                                 }
                             }
                             if (SanGuoUtil.has_horse) {
                                 final HorseBean horseBeanWin = HorseLogic.getMyRideHorse(winer2);
                                 if (horseBeanWin != null && horseBeanWin.getLvl() < att.getLvl() + 10 && horseBeanWin.getLvl() < 100) {
                                     HorseLogic.increateExp(winer2, horseBeanWin.getId(), wingetexp);
                                     FightLogs.addLogs(att, null, null, 31, 0, "", "attobject" + horseBeanWin.getName() + "坐骑获得" + wingetexp + "经验", 0);
                                 }
                                 final HorseBean horseBeanFail = HorseLogic.getMyRideHorse(failer);
                                 if (horseBeanFail != null && horseBeanFail.getLvl() < fail2.getLvl() + 10 && horseBeanFail.getLvl() < 100) {
                                     HorseLogic.increateExp(failer, horseBeanFail.getId(), failgetexp);
                                     FightLogs.addLogs(fail2, null, null, 31, 0, "", "attobject" + horseBeanFail.getName() + "坐骑获得" + failgetexp + "经验", 0);
                                 }
                             }
                         }
                         catch (Exception e) {
                             e.printStackTrace();
                         }
                     }
                 }
                 if (att != null && fail2 != null) {
                     FightLogs.addLogs(fail2, null, null, 31, 0, "", "你被" + att.getLvl() + "级" + Constant.roleyname[att.getBaseRoletype()] + att.getName() + ",打败了!", 0);
                 }
             }
             else if (this.isChiBi()) {
                 FightAtt winerAtt = null;
                 FightAtt failAtt = null;
                 int winer2 = 0;
                 int failer = 0;
                 try {
                     if (ChiBiFightManager.isOpen()) {
                         winer2 = this.getPkWiner();
                         failer = ((winer2 == this.leadPlayer1) ? this.leadPlayer2 : this.leadPlayer1);
                         failAtt = this.getPlayer(failer);
                         winerAtt = this.getPlayer(winer2);
                         final ChiBiUser winerUser = ChiBiFightManager.getChiBiPkUser(winer2);
                         final ChiBiUser failUser = ChiBiFightManager.getChiBiPkUser(failer);
                         if (winerAtt != null && failAtt != null) {
                             winerUser.setFight(false);
                             failUser.setFight(false);
                         }
                         if (winerUser != null && failUser != null) {
                             final int winJf = ChiBiFightManager.getWinJf(failUser.getDistinction());
                             final int descJf = ChiBiFightManager.getFailJf(winerUser.getGrade(), failUser.getGrade());
                             final int expForWiner = ChiBiFightManager.getExpForWiner(winerUser.getGrade(), failUser.getGrade());
                             final int extForFailer = ChiBiFightManager.getExpForFailer();
                             if (SanGuoLogic.getChiBiPlayerFightCount(ChiBiFightManager.getChiBiFightid(), winer2) < 15) {
                                 SanGuoLogic.increateChiBiPlayerJf(ChiBiFightManager.getChiBiFightid(), winer2, winJf, winerUser.getName(), winerUser.getSide());
                             }
                             if (SanGuoLogic.getChiBiPlayerFightCount(ChiBiFightManager.getChiBiFightid(), failer) < 15) {
                                 SanGuoLogic.increateChiBiPlayerJf(ChiBiFightManager.getChiBiFightid(), failer, -descJf, failUser.getName(), failUser.getSide());
                             }
                             SanGuoLogic.insertChiBiPkFight(ChiBiFightManager.getChiBiFightid(), winer2, winerUser.getName(), failer, failUser.getName(), winer2, winerUser.getSide(), winJf, -descJf);
                             if (winerAtt != null && failAtt != null) {
                                 winerAtt.increateExp(expForWiner);
                                 FightLogs.addLogs(winerAtt, null, null, 32, expForWiner, "", "attobject获得" + expForWiner + "经验奖励.", 0);
                                 failAtt.increateExp(extForFailer);
                                 FightLogs.addLogs(failAtt, null, null, 32, extForFailer, "", "attobject获得" + extForFailer + "经验奖励.", 0);
                                 if (!User.playerUpgrade(winerAtt.getSid())) {
                                     FightLogic.updateFullRoleAtt(winerAtt);
                                 }
                                 if (!User.playerUpgrade(failAtt.getSid())) {
                                     FightLogic.updateFullRoleAtt(failAtt);
                                 }
                                 FightAtt cortege2 = null;
                                 for (int j = 0; j < this.cortegeid.size(); ++j) {
                                     final int id2 = this.cortegeid.get(j);
                                     cortege2 = (FightAtt) this.getCorteges().get(id2);
                                     if (cortege2 != null && cortege2.getMasterId() == winer2 && cortege2.isFight() && cortege2.isAlive() && !cortege2.isFlee()) {
                                         cortege2.increateExp(expForWiner);
                                         CortegeLogic.updateCortegeAtt(cortege2.getRoleid(), cortege2.getMaxMp(), cortege2.getMaxHp(), cortege2.getExp(), cortege2.getMqd());
                                         CortegeLogic.terminateCortegeList(cortege2.getMasterId());
                                         FightLogs.addLogs(cortege2, null, null, 32, expForWiner, "", "attobject的仙宠" + cortege2.getName() + "获得" + expForWiner + "经验奖励", 0);
                                     }
                                     else if (cortege2 != null && cortege2.getMasterId() == failer && cortege2.isFight() && cortege2.isAlive() && !cortege2.isFlee()) {
                                         cortege2.increateExp(extForFailer);
                                         CortegeLogic.updateCortegeAtt(cortege2.getRoleid(), cortege2.getMaxMp(), cortege2.getMaxHp(), cortege2.getExp(), cortege2.getMqd());
                                         CortegeLogic.terminateCortegeList(cortege2.getMasterId());
                                         FightLogs.addLogs(cortege2, null, null, 32, extForFailer, "", "attobject的仙宠" + cortege2.getName() + "获得" + extForFailer + "经验奖励", 0);
                                     }
                                 }
                                 if (SanGuoUtil.has_horse) {
                                     final HorseBean horseBeanWin2 = HorseLogic.getMyRideHorse(winer2);
                                     if (horseBeanWin2 != null) {
                                         HorseLogic.increateExp(winer2, horseBeanWin2.getId(), expForWiner);
                                         FightLogs.addLogs(winerAtt, null, null, 31, 0, "", "attobject" + horseBeanWin2.getName() + "坐骑获得" + expForWiner + "经验", 0);
                                     }
                                     final HorseBean horseBeanFail2 = HorseLogic.getMyRideHorse(failer);
                                     if (horseBeanFail2 != null) {
                                         HorseLogic.increateExp(failer, horseBeanFail2.getId(), extForFailer);
                                         FightLogs.addLogs(failAtt, null, null, 31, 0, "", "attobject" + horseBeanFail2.getName() + "坐骑获得" + extForFailer + "经验", 0);
                                     }
                                 }
                             }
                         }
                     }
                 }
                 catch (Exception e2) {
                     e2.printStackTrace();
                 }
                 final int fightCount2 = SanGuoLogic.getChiBiPlayerFightCount(ChiBiFightManager.getChiBiFightid(), this.leadPlayer1);
                 final int fightCount3 = SanGuoLogic.getChiBiPlayerFightCount(ChiBiFightManager.getChiBiFightid(), this.leadPlayer2);
                 if (fightCount2 > 15) {
                     ChiBiFightManager.terminateOnline(this.leadPlayer1);
                 }
                 if (fightCount3 > 15) {
                     ChiBiFightManager.terminateOnline(this.leadPlayer2);
                 }
                 if (winerAtt != null && failAtt != null) {
                     FightLogs.addLogs(failAtt, null, null, 31, 0, "", "你被" + winerAtt.getLvl() + "级" + Constant.roleyname[winerAtt.getBaseRoletype()] + winerAtt.getName() + ",打败了!", 0);
                 }
             }
             else if (this.isAct11()) {
                 FightAtt att = null;
                 FightAtt fail2 = null;
                 att = this.getPlayer(this.leadPlayer1);
                 int winer2 = 0;
                 int failer = 0;
                 try {
                     if (Act11FightManager.isOpen()) {
                         winer2 = this.getPkWiner();
                         failer = ((winer2 == this.leadPlayer1) ? this.leadPlayer2 : this.leadPlayer1);
                         fail2 = this.getPlayer(failer);
                         att = this.getPlayer(winer2);
                         final SectPkUser user3 = Act11FightManager.getSectPkUser(this.leadPlayer1);
                         final SectPkUser user4 = Act11FightManager.getSectPkUser(this.leadPlayer2);
                         if (user3 != null && user4 != null) {
                             Act11DAO.insertDuelFight(Act11FightManager.getDuelId(), this.leadPlayer1, user3.getName(), this.leadPlayer2, user4.getName(), winer2, user3.getAct11_lvl(), "");
                             if (Act11DAO.getUserDuelFailCount(failer, Act11FightManager.getDuelId()) > 3) {
                                 Act11FightManager.terminateOnline(failer);
                             }
                         }
                     }
                 }
                 catch (Exception e2) {
                     e2.printStackTrace();
                 }
                 if (att != null && fail2 != null) {
                     FightLogs.addLogs(fail2, null, null, 31, 0, "", "你被" + att.getLvl() + "级" + Constant.roleyname[att.getBaseRoletype()] + att.getName() + ",打败了!", 0);
                 }
             }
             else if (this.isDuel()) {
                 FightAtt att = null;
                 FightAtt fail2 = null;
                 att = this.getPlayer(this.leadPlayer1);
                 int winer2 = 0;
                 int failer = 0;
                 try {
                     if (DuelFightManager.isOpen()) {
                         winer2 = this.getPkWiner();
                         failer = ((winer2 == this.leadPlayer1) ? this.leadPlayer2 : this.leadPlayer1);
                         fail2 = this.getPlayer(failer);
                         att = this.getPlayer(winer2);
                         final SectPkUser user3 = DuelFightManager.getSectPkUser(this.leadPlayer1);
                         final SectPkUser user4 = DuelFightManager.getSectPkUser(this.leadPlayer2);
                         if (user3 != null && user4 != null) {
                             user3.setFight(false);
                             user4.setFight(false);
                         }
                         if (att != null && fail2 != null) {
                             String descr = "";
                             final int failexp = DuelFightManager.getFailExp(fail2.getLvl());
                             final int winexp = DuelFightManager.getWinWxp(fail2.getLvl());
                             boolean can_add = false;
                             if (user3 != null && user4 != null && DuelFightManager.getDuelId() != 0) {
                                 can_add = SanGuoLogic.insertDuelFight(DuelFightManager.getDuelId(), this.leadPlayer1, user3.getName(), this.leadPlayer2, user4.getName(), winer2, winexp, descr);
                             }
                             if (!can_add) {
                                 return;
                             }
                             att.increateExp(winexp);
                             FightLogs.addLogs(att, null, null, 32, winexp, "", "attobject获得" + winexp + "经验.", 0);
                             if (!User.playerUpgrade(att.getSid())) {
                                 FightLogic.updateFullRoleAtt(att);
                             }
                             descr = "得到" + winexp + "经验值";
                             fail2.descreateExp(failexp);
                             FightLogs.addLogs(fail2, null, null, 31, 0, "", "attobject损失" + failexp + "经验.", 0);
                             if (!User.playerDegrade(fail2.getSid())) {
                                 FightLogic.updateFullRoleAtt(fail2);
                             }
                             else {
                                 final int roleid = fail2.getRoleid();
                                 final String sid = fail2.getSid();
                                 final ArrayList<Arming_Bean> armingList = (ArrayList<Arming_Bean>)ArmingLogic.getUserPackArmingListALL(roleid);
                                 if (armingList != null && armingList.size() > 0) {
                                     for (final Arming_Bean ab : armingList) {
                                         if (!ArmingLogic.checkEQ(roleid, ab, sid)) {
                                             ArmingLogic.unfixArming(roleid, ab.getType(), sid);
                                         }
                                     }
                                 }
                                 ChatLogic.addSystemMessage(roleid, "本次战败损失" + failexp + "经验,因当前级别损失经验不够，级别降至" + User.getLvl(roleid) + "级");
                             }
                             final int drop_probability = SanGuoUtil.floatToint((0.01f + (fail2.getLvl() - att.getLvl()) / 1000.0f) * 100.0f);
                             if (SanGuoUtil.getRan(100) < drop_probability) {
                                 final int randindex = PlayerPk.rd.nextInt(PlayerPk.duelpresentgoodsid.length);
                                 final int goodsid = PlayerPk.duelpresentgoodsid[randindex];
                                 final String goodsname = PlayerPk.duelpresentgoodsname[randindex];
                                 if (goodsid > 0) {
                                     Goods_Logic.userAddGoods(att.getRoleid(), goodsid, 1, 71);
                                     FightLogs.addLogs(att, null, null, 31, 0, "", "attobject获得" + goodsname, 0);
                                 }
                                 descr = String.valueOf(descr) + "," + goodsname;
                             }
                             if (user3 != null && user4 != null && DuelFightManager.getDuelId() != 0) {
                                 SanGuoLogic.insertDuelFight(DuelFightManager.getDuelId(), this.leadPlayer1, user3.getName(), this.leadPlayer2, user4.getName(), winer2, winexp, descr);
                             }
                             if (winer2 > 0) {
                                 AccomplishmentLogic.updateAccomplishment(winer2, 16, 0, 1);
                             }
                         }
                         if (user3 != null) {
                             user3.setLastonlinetime(System.currentTimeMillis());
                         }
                         if (user4 != null) {
                             user4.setLastonlinetime(System.currentTimeMillis());
                         }
                     }
                 }
                 catch (Exception e2) {
                     e2.printStackTrace();
                 }
                 if (DuelFightManager.duelId != 0) {
                     if (SanGuoLogic.getUserDuelFailCount(this.leadPlayer1, DuelFightManager.duelId) >= 5 || SanGuoLogic.getUserDuelWinCount(this.leadPlayer1, DuelFightManager.duelId) >= 10) {
                         DuelFightManager.terminateOnline(this.leadPlayer1);
                     }
                     if (SanGuoLogic.getUserDuelFailCount(this.leadPlayer2, DuelFightManager.duelId) >= 5 || SanGuoLogic.getUserDuelWinCount(this.leadPlayer2, DuelFightManager.duelId) >= 10) {
                         DuelFightManager.terminateOnline(this.leadPlayer2);
                     }
                 }
                 if (att != null && fail2 != null) {
                     FightLogs.addLogs(fail2, null, null, 31, 0, "", "你被" + att.getLvl() + "级" + Constant.roleyname[att.getBaseRoletype()] + att.getName() + ",打败了!", 0);
                 }
             }
             else if (this.isPlunder()) {
                 FightAtt att = this.getPlayer(this.leadPlayer1);
                 FightAtt fail2 = null;
                 final int winer2 = this.getPkWiner();
                 final PlunderUser bean = TreasureSessionManager.getPlunderUser(winer2);
                 if (bean != null) {
                     SanGuoLogic.insertPlunderPkFight(TreasureSessionManager.getTurnId(), this.leadPlayer1, "", this.leadPlayer2, "", winer2);
                     att = this.getPlayer(this.leadPlayer1);
                     if (winer2 == this.leadPlayer1) {
                         fail2 = this.getPlayer(this.leadPlayer2);
                     }
                     else {
                         fail2 = this.getPlayer(this.leadPlayer1);
                         att = this.getPlayer(this.leadPlayer2);
                     }
                     if (att != null && fail2 != null) {
                         FightLogs.addLogs(fail2, null, null, 31, 0, "", "你被" + att.getLvl() + "级" + Constant.roleyname[att.getBaseRoletype()] + att.getName() + ",打败了!", 0);
                     }
                     try {
                         if (SanGuoLogic.isUserPlunderWin(TreasureSessionManager.getTurnId(), winer2)) {
                             final SitePlunder sitePlunder = SanGuoLogic.getSitePlunder(bean.getSite(), bean.getNpcid());
                             if (sitePlunder != null && sitePlunder.getWintimes() < TreasureSessionManager.MAX_TURN_WIN_TIMES) {
                                 SanGuoLogic.increatePlunderSiteWinTimes(bean.getSite(), bean.getNpcid());
                                 int money = 0;
                                 int rand = PlayerPk.rd.nextInt(100);
                                 att = this.getPlayer(winer2);
                                 final String str = "";
                                 switch (bean.getPlunderGrade()) {
                                     case 1: {
                                         money = 20000;
                                         break;
                                     }
                                     case 2: {
                                         money = 40000;
                                         break;
                                     }
                                     case 3: {
                                         money = 50000;
                                         break;
                                     }
                                     case 4: {
                                         money = 60000;
                                         break;
                                     }
                                     case 5: {
                                         money = 70000;
                                         break;
                                     }
                                     case 6: {
                                         money = 80000;
                                         rand = PlayerPk.rd.nextInt(100);
                                         break;
                                     }
                                     case 7: {
                                         money = 90000;
                                         rand = PlayerPk.rd.nextInt(100);
                                         break;
                                     }
                                     case 8: {
                                         money = 100000;
                                         rand = PlayerPk.rd.nextInt(100);
                                         break;
                                     }
                                     case 9: {
                                         money = 110000;
                                         rand = PlayerPk.rd.nextInt(100);
                                         break;
                                     }
                                     case 10: {
                                         money = 120000;
                                         break;
                                     }
                                 }
                                 final int range = SanGuoUtil.floatToint(money * 0.1f);
                                 money = money + PlayerPk.rd.nextInt(range * 2) - range;
                                 if (money > 0) {
                                     TempLogic.userAddMoney(winer2, money, 55, 0, 0);
                                     FightLogs.addLogs(att, null, null, 31, 0, "", "恭喜attobject赢得战斗,得到了宝藏！获得" + money + "银两," + str, 0);
                                     Mine_Logic.addUserQBCount(att.getRoleid());
                                 }
                                 if (winer2 > 0) {
                                     AccomplishmentLogic.updateAccomplishment(winer2, 15, 0, 1);
                                 }
                             }
                         }
                     }
                     catch (Exception e2) {
                         e2.printStackTrace();
                     }
                 }
                 TreasureSessionManager.terminateOnline(this.leadPlayer1);
                 TreasureSessionManager.terminateOnline(this.leadPlayer2);
             }
             else if (this.isSectPk()) {
                 FightAtt att = this.getPlayer(this.leadPlayer1);
                 final int winer = this.getPkWiner();
                 try {
                     if (SectFightManager.isFighting()) {
                         SectFightLogic.insertPlayerFightLogs(SectFightManager.getFightId(), SectFightManager.getTurnId(), this.leadPlayer1, SectFightManager.getSectPkUser(this.leadPlayer1).getName(), this.leadPlayer2, SectFightManager.getSectPkUser(this.leadPlayer2).getName(), winer, SectFightManager.getSectPkUser(winer).getSectid());
                     }
                 }
                 catch (Exception e3) {
                     e3.printStackTrace();
                 }
                 SectPkUser bean2 = SectFightManager.getSectPkUser(this.leadPlayer1);
                 Session ses = null;
                 ses = Session.getSession(this.leadPlayer1);
                 if (bean2 != null) {
                     bean2.setFight(false);
                     if (this.leadPlayer1 != winer) {
                         bean2.setPosition(bean2.getSectid());
                         ses.setAttribute("sectfailplayer", (Object)this.leadPlayer1);
                     }
                     final int winCount = SectFightLogic.getUserSectWinCount(this.leadPlayer1, SectFightManager.fightId, SectFightManager.turnId);
                     final int failCount = SectFightLogic.getUserSectFailCount(this.leadPlayer1, SectFightManager.fightId, SectFightManager.turnId);
                     if (winCount >= 6 || failCount >= 3) {
                         this.setRolertn(this.leadPlayer1, 6067);
                         ses.setAttribute("outsect", (Object)6067);
                         ses.removeAttribute("sectfailplayer");
                         final int fightSectid = SectFightManager.getFightSectid(bean2.getSectid());
                         final SectPkUser bean3 = SectFightManager.getSectPkUser(this.leadPlayer2);
                         if (failCount >= 3) {
                             if (bean2.getStatus() == 2) {
                                 SectFightLogic.broadcastMessageToSect(bean2.getSectid(), "我军教主" + bean2.getName() + "已被敌军" + bean3.getName() + "打败清出战场！我军军心动摇！");
                                 SectFightLogic.broadcastMessageToSect(fightSectid, "敌方教主" + bean2.getName() + "已被我军" + bean3.getName() + "打败清出战场！我军军威大振！");
                             }
                             else if (bean2.getStatus() == 3 || bean2.getStatus() == 4) {
                                 SectFightLogic.broadcastMessageToSect(bean2.getSectid(), "我军护法" + bean2.getName() + "已被敌军" + bean3.getName() + "打败清出战场！我军军心动摇！");
                                 SectFightLogic.broadcastMessageToSect(fightSectid, "敌方护法" + bean2.getName() + "已被我军" + bean3.getName() + "打败清出战场！我军军威大振！");
                             }
                         }
                     }
                     SectFightManager.setLastFightTime(bean2.getSectid());
                     try {
                         if (SectFightLogic.getUserSectFailCount(this.leadPlayer1, SectFightManager.fightId, SectFightManager.turnId) >= 3 || SectFightLogic.getUserSectWinCount(this.leadPlayer1, SectFightManager.fightId, SectFightManager.turnId) >= 6) {
                             SectFightManager.removeSectPlayer(bean2.getSectid(), bean2.getId());
                             SectFightManager.terminateOnline(this.leadPlayer1);
                         }
                     }
                     catch (Exception e4) {
                         e4.printStackTrace();
                     }
                 }
                 bean2 = SectFightManager.getSectPkUser(this.leadPlayer2);
                 ses = Session.getSession(this.leadPlayer2);
                 if (bean2 != null) {
                     bean2.setFight(false);
                     if (this.leadPlayer2 != winer) {
                         bean2.setPosition(bean2.getSectid());
                         ses.setAttribute("sectfailplayer", (Object)this.leadPlayer2);
                     }
                     final int winCount = SectFightLogic.getUserSectWinCount(this.leadPlayer2, SectFightManager.fightId, SectFightManager.turnId);
                     final int failCount = SectFightLogic.getUserSectFailCount(this.leadPlayer2, SectFightManager.fightId, SectFightManager.turnId);
                     if (winCount >= 6 || failCount >= 3) {
                         this.setRolertn(this.leadPlayer2, 6067);
                         ses.setAttribute("outsect", (Object)6067);
                         ses.removeAttribute("sectfailplayer");
                         final int fightSectid = SectFightManager.getFightSectid(bean2.getSectid());
                         final SectPkUser bean3 = SectFightManager.getSectPkUser(this.leadPlayer1);
                         if (failCount >= 3) {
                             if (bean2.getStatus() == 2) {
                                 SectFightLogic.broadcastMessageToSect(bean2.getSectid(), "我军教主" + bean2.getName() + "已被敌军" + bean3.getName() + "打败清出战场！我军军心动摇！");
                                 SectFightLogic.broadcastMessageToSect(fightSectid, "敌方教主" + bean2.getName() + "已被我军" + bean3.getName() + "打败清出战场！我军军威大振！");
                             }
                             else if (bean2.getStatus() == 3 || bean2.getStatus() == 4) {
                                 SectFightLogic.broadcastMessageToSect(bean2.getSectid(), "我军护法" + bean2.getName() + "已被敌军" + bean3.getName() + "打败清出战场！我军军心动摇！");
                                 SectFightLogic.broadcastMessageToSect(fightSectid, "敌方护法" + bean2.getName() + "已被我军" + bean3.getName() + "打败清出战场！我军军威大振！");
                             }
                         }
                     }
                     SectFightManager.setLastFightTime(bean2.getSectid());
                     try {
                         if (SectFightLogic.getUserSectFailCount(this.leadPlayer2, SectFightManager.fightId, SectFightManager.turnId) >= 3 || SectFightLogic.getUserSectWinCount(this.leadPlayer2, SectFightManager.fightId, SectFightManager.turnId) >= 6) {
                             SectFightManager.removeSectPlayer(bean2.getSectid(), bean2.getId());
                             SectFightManager.terminateOnline(this.leadPlayer2);
                         }
                     }
                     catch (Exception e4) {
                         e4.printStackTrace();
                     }
                 }
                 FightAtt fail3 = null;
                 att = this.getPlayer(this.leadPlayer1);
                 if (winer == this.leadPlayer1) {
                     fail3 = this.getPlayer(this.leadPlayer2);
                 }
                 else {
                     fail3 = this.getPlayer(this.leadPlayer1);
                     att = this.getPlayer(this.leadPlayer2);
                 }
                 if (att != null && fail3 != null) {
                     int multiple = 0;
                     int exp_win = 0;
                     int exp_fail = 0;
                     int standarExp2 = SanGuoLogic.getStandarExp(fail3.getLvl());
                     if (fail3.getLvl() - att.getLvl() > 10) {
                         multiple = 2;
                     }
                     else {
                         multiple = 5;
                     }
                     exp_fail = standarExp2 * multiple;
                     fail3.increateExp(standarExp2 * multiple);
                     FightLogs.addLogs(fail3, null, null, 32, standarExp2 * multiple, "", "attobject获得" + standarExp2 * multiple + "经验奖励.", 1);
                     if (!User.playerUpgrade(fail3.getSid())) {
                         FightLogic.updateFullRoleAtt(fail3);
                     }
                     standarExp2 = SanGuoLogic.getStandarExp(att.getLvl());
                     if (fail3.getLvl() - att.getLvl() > 10) {
                         multiple = 20;
                     }
                     else {
                         multiple = 10;
                     }
                     exp_win = standarExp2 * multiple;
                     att.increateExp(standarExp2 * multiple);
                     FightLogs.addLogs(att, null, null, 32, standarExp2 * multiple, "", "attobject获得" + standarExp2 * multiple + "经验奖励.", 1);
                     if (!User.playerUpgrade(att.getSid())) {
                         FightLogic.updateFullRoleAtt(att);
                     }
                     FightAtt cortege3 = null;
                     for (int k = 0; k < this.cortegeid.size(); ++k) {
                         final int id3 = this.cortegeid.get(k);
                         cortege3 = (FightAtt) this.getCorteges().get(id3);
                         if (cortege3 != null && cortege3.getMasterId() == att.getRoleid() && cortege3.isFight() && cortege3.isAlive() && !cortege3.isFlee()) {
                             standarExp2 = SanGuoLogic.getStandarExp(cortege3.getLvl());
                             cortege3.increateExp(standarExp2 * multiple);
                             CortegeLogic.updateCortegeAtt(cortege3.getRoleid(), cortege3.getMaxMp(), cortege3.getMaxHp(), cortege3.getExp(), cortege3.getMqd());
                             CortegeLogic.terminateCortegeList(cortege3.getMasterId());
                             FightLogs.addLogs(att, null, null, 31, 0, "", "attobject的仙宠" + cortege3.getName() + "获得" + standarExp2 * multiple + "经验奖励", 0);
                         }
                     }
                     if (SanGuoUtil.has_horse) {
                         final HorseBean horseBeanWin3 = HorseLogic.getMyRideHorse(att.getRoleid());
                         if (horseBeanWin3 != null) {
                             HorseLogic.increateExp(att.getRoleid(), horseBeanWin3.getId(), exp_win);
                             FightLogs.addLogs(att, null, null, 31, 0, "", "attobject" + horseBeanWin3.getName() + "坐骑获得" + exp_win + "经验", 0);
                         }
                         final HorseBean horseBeanFail3 = HorseLogic.getMyRideHorse(fail3.getRoleid());
                         if (horseBeanFail3 != null) {
                             HorseLogic.increateExp(fail3.getRoleid(), horseBeanFail3.getId(), exp_fail);
                             FightLogs.addLogs(fail3, null, null, 31, 0, "", "attobject" + horseBeanFail3.getName() + "坐骑获得" + exp_fail + "经验", 0);
                         }
                     }
                 }
                 if (att != null && fail3 != null) {
                     FightLogs.addLogs(fail3, null, null, 31, 0, "", "你被" + att.getLvl() + "级" + Constant.roleyname[att.getBaseRoletype()] + att.getName() + ",打败了!", 0);
                 }
             }
             else if (this.isSectQualifyPk()) {
                 FightAtt att = null;
                 FightAtt fail2 = null;
                 att = this.getPlayer(this.leadPlayer1);
                 int winer2 = 0;
                 int failer = 0;
                 if (Sect_qualification.isFighting()) {
                     winer2 = this.getPkWiner();
                     failer = ((winer2 == this.leadPlayer1) ? this.leadPlayer2 : this.leadPlayer1);
                     fail2 = this.getPlayer(failer);
                     att = this.getPlayer(winer2);
                     try {
                         SectFightLogic.insertSectQualifyPlayerFightLogs(Sect_qualification.contestid, this.leadPlayer1, Sect_qualification.getSectPkUser(this.leadPlayer1).getName(), this.leadPlayer2, Sect_qualification.getSectPkUser(this.leadPlayer2).getName(), winer2, Sect_qualification.getSectPkUser(winer2).getSectid());
                     }
                     catch (Exception ex) {}
                     final SectPkUser bean4 = Sect_qualification.getSectPkUser(winer2);
                     if (bean4 != null) {
                         SectFightLogic.increateSectQualifyWinTimes(Sect_qualification.contestid, bean4.getSectid());
                     }
                     if (att != null && fail2 != null) {
                         int prizeExp = 0;
                         if (fail2.getLvl() > 15) {
                             if (att.getLvl() - fail2.getLvl() < 10) {
                                 prizeExp = 200;
                             }
                             else {
                                 prizeExp = 500;
                             }
                             fail2.increateExp(prizeExp);
                             FightLogs.addLogs(fail2, null, null, 31, 0, "", "attobject获得" + prizeExp + "经验奖励.", 1);
                             if (!User.playerUpgrade(fail2.getSid())) {
                                 FightLogic.updateFullRoleAtt(fail2);
                             }
                             try {
                                 FightAtt cortege4 = null;
                                 for (int l = 0; l < this.cortegeid.size(); ++l) {
                                     final int id4 = this.cortegeid.get(l);
                                     cortege4 = (FightAtt) this.getCorteges().get(id4);
                                     if (cortege4 != null && cortege4.getMasterId() == failer && cortege4.isFight() && cortege4.isAlive() && !cortege4.isFlee()) {
                                         cortege4.increateExp(prizeExp);
                                         CortegeLogic.updateCortegeAtt(cortege4.getRoleid(), cortege4.getMaxMp(), cortege4.getMaxHp(), cortege4.getExp(), cortege4.getMqd());
                                         CortegeLogic.terminateCortegeList(cortege4.getMasterId());
                                         FightLogs.addLogs(cortege4, null, null, 32, prizeExp, "", "attobject的仙宠" + cortege4.getName() + "获得" + prizeExp + "经验奖励", 0);
                                     }
                                 }
                                 if (SanGuoUtil.has_horse) {
                                     final HorseBean horseBeanFail4 = HorseLogic.getMyRideHorse(failer);
                                     if (horseBeanFail4 != null) {
                                         HorseLogic.increateExp(failer, horseBeanFail4.getId(), prizeExp);
                                         FightLogs.addLogs(fail2, null, null, 31, 0, "", "attobject" + horseBeanFail4.getName() + "坐骑获得" + prizeExp + "经验", 0);
                                     }
                                 }
                             }
                             catch (Exception e4) {
                                 e4.printStackTrace();
                             }
                         }
                         if (att.getLvl() > 15) {
                             if (fail2.getLvl() - att.getLvl() > 10) {
                                 prizeExp = 2000;
                             }
                             else {
                                 prizeExp = 1000;
                             }
                             att.increateExp(prizeExp);
                             FightLogs.addLogs(att, null, null, 31, 0, "", "attobject获得" + prizeExp + "经验奖励.", 1);
                             if (!User.playerUpgrade(att.getSid())) {
                                 FightLogic.updateFullRoleAtt(att);
                             }
                             try {
                                 FightAtt cortege4 = null;
                                 for (int l = 0; l < this.cortegeid.size(); ++l) {
                                     final int id4 = this.cortegeid.get(l);
                                     cortege4 = (FightAtt) this.getCorteges().get(id4);
                                     if (cortege4 != null && cortege4.getMasterId() == winer2 && cortege4.isFight() && cortege4.isAlive() && !cortege4.isFlee()) {
                                         cortege4.increateExp(prizeExp);
                                         CortegeLogic.updateCortegeAtt(cortege4.getRoleid(), cortege4.getMaxMp(), cortege4.getMaxHp(), cortege4.getExp(), cortege4.getMqd());
                                         CortegeLogic.terminateCortegeList(cortege4.getMasterId());
                                         FightLogs.addLogs(cortege4, null, null, 32, prizeExp, "", "attobject的仙宠" + cortege4.getName() + "获得" + prizeExp + "经验奖励", 0);
                                     }
                                 }
                                 if (SanGuoUtil.has_horse) {
                                     final HorseBean horseBeanWin4 = HorseLogic.getMyRideHorse(winer2);
                                     if (horseBeanWin4 != null) {
                                         HorseLogic.increateExp(winer2, horseBeanWin4.getId(), prizeExp);
                                         FightLogs.addLogs(att, null, null, 31, 0, "", "attobject" + horseBeanWin4.getName() + "坐骑获得" + prizeExp + "经验", 0);
                                     }
                                 }
                             }
                             catch (Exception e4) {
                                 e4.printStackTrace();
                             }
                         }
                     }
                 }
                 Sect_qualification.terminateOnline(this.leadPlayer1);
                 Sect_qualification.terminateOnline(this.leadPlayer2);
                 if (att != null && fail2 != null) {
                     FightLogs.addLogs(fail2, null, null, 31, 0, "", "你被" + att.getLvl() + "级" + Constant.roleyname[att.getBaseRoletype()] + att.getName() + ",打败了!", 0);
                 }
             }
             else if (this.isZLFight()) {
                 final FightAtt att = this.getPlayer(this.leadPlayer1);
                 FightAtt fail2 = null;
                 final int winer2 = this.getPkWiner();
                 final int failer = (winer2 == this.leadPlayer1) ? this.leadPlayer2 : this.leadPlayer1;
                 if (winer2 == this.leadPlayer1) {
                     fail2 = this.getPlayer(this.leadPlayer2);
                     final FightPowerBean bean5 = RoleDAO.getPowerFightUserByRoleid(winer2, fail2.getZlId(), 1, (long)this.fightid);
                     this.savePowerFightInfo();
                     if (bean5 != null) {
                         User.increateRoleExp(winer2, bean5.getWinExp());
                         User.setCacheExp(att.getSid(), User.getExp(att.getSid()) + bean5.getWinExp());
                         if (!User.playerUpgrade(att.getSid())) {
                             FightLogic.updateFullRoleAtt(att);
                         }
                         RoleDAO.insertPowerFightLogs(winer2, bean5.getRoleId(), bean5.getWinExp(), 1);
                         RoleLogic.clearPowerFightUserListBuf(winer2);
                         FightLogs.addLogs(att, null, null, 32, bean5.getWinExp(), " ", "attobject本次战败损失" + bean5.getWinExp() + "经验", 0);
                     }
                     final Session ses2 = Session.getSession(att.getSid());
                     ses2.setAttribute("XY_FIGHT_POWER_RESULT", (Object)1);
                 }
                 else {
                     final FightPowerBean bean5 = RoleDAO.getPowerFightUserByRoleid(this.leadPlayer1, this.getPlayer(winer2).getZlId(), 2, (long)this.fightid);
                     this.savePowerFightInfo();
                     if (bean5 != null) {
                         RoleDAO.insertPowerFightLogs(failer, bean5.getRoleId(), bean5.getWinExp(), 2);
                     }
                     FightLogs.addLogs(att, null, null, 32, 0, " ", "attobject本次战败损失" + bean5.getWinExp() + "经验", 0);
                     final Session ses2 = Session.getSession(att.getSid());
                     ses2.setAttribute("XY_FIGHT_POWER_RESULT", (Object)2);
                 }
             }
             else {
                 FightAtt att = this.getPlayer(this.leadPlayer1);
                 final int winer = this.getPkWiner();
                 FightAtt fail = null;
                 att = this.getPlayer(this.leadPlayer1);
                 if (this.isWsfbj) {
                     if (winer == this.leadPlayer1) {
                         fail = this.getPlayer(this.leadPlayer2);
                     }
                     else {
                         fail = this.getPlayer(this.leadPlayer1);
                         att = this.getPlayer(this.leadPlayer2);
                     }
                     if (winer == this.leadPlayer2) {
                         ChatLogic.addSystemMessage(winer, "您成功战胜PK者" + fail.getName() + ",此为恶作剧，不会让对方造成损失");
                         FightLogs.addLogs(att, null, null, 31, 0, "", "您成功战胜PK者" + fail.getName() + "，此为恶作剧，不会让对方造成损失", 0);
                     }
                     else {
                         ChatLogic.addSystemMessage(fail.getRoleid(), "您被" + att.getName() + "PK，此为恶作剧，不会对您造成损失");
                         FightLogs.addLogs(fail, null, null, 31, 0, "", "您被" + att.getName() + "PK，此为恶作剧，不会对您造成损失", 0);
                     }
                     if (winer == this.leadPlayer1) {
                         ChatLogic.addSystemMessage(winer, "您成功PK了" + fail.getName() + "此为恶作剧，不会让对方造成损失");
                         FightLogs.addLogs(att, null, null, 31, 0, "", "您成功PK了" + fail.getName() + "此为恶作剧，不会让对方造成损失", 0);
                     }
                     else {
                         ChatLogic.addSystemMessage(fail.getRoleid(), "您被" + att.getName() + "PK，此为恶作剧，不会对您造成损失");
                         FightLogs.addLogs(fail, null, null, 31, 0, "", "您被" + att.getName() + "PK，此为恶作剧，不会对您造成损失", 0);
                     }
                     return;
                 }
                 if (winer == this.leadPlayer1) {
                     User.increateRoleKillNum(att.getRoleid(), 1);
                     if (!SanGuoLogic.isMyEnmity(this.leadPlayer1, this.leadPlayer2)) {
                         att.increateOnePkFlag();
                         User.setRolePKFlag(att.getRoleid(), att.getPkFlag());
                         att = this.getPlayer(this.leadPlayer2);
                         if (att != null) {
                             att.descreateOnePkFlag();
                             User.setRolePKFlag(att.getRoleid(), att.getPkFlag());
                         }
                         if (!SanGuoLogic.isMyEnmity(this.leadPlayer2, this.leadPlayer1)) {
                             SanGuoLogic.insertPlayerEnmity(this.leadPlayer2, this.leadPlayer1);
                         }
                     }
                     else {
                         SanGuoLogic.deletePlayerEnmity(this.leadPlayer1, this.leadPlayer2);
                     }
                 }
                 if (winer == this.leadPlayer1) {
                     fail = this.getPlayer(this.leadPlayer2);
                     att = this.getPlayer(this.leadPlayer1);
                 }
                 else {
                     fail = this.getPlayer(this.leadPlayer1);
                     att = this.getPlayer(this.leadPlayer2);
                 }
                 if (att != null && fail != null) {
                     String failStr = "";
                     String winerStr = "";
                     if (fail.isPlayerDegrade()) {
                         final int roleid2 = fail.getRoleid();
                         final String sid2 = fail.getSid();
                         final ArrayList<Arming_Bean> armingList2 = (ArrayList<Arming_Bean>)ArmingLogic.getUserPackArmingListALL(roleid2);
                         if (armingList2 != null && armingList2.size() > 0) {
                             for (final Arming_Bean ab2 : armingList2) {
                                 if (!ArmingLogic.checkEQ(roleid2, ab2, sid2)) {
                                     ArmingLogic.unfixArming(roleid2, ab2.getType(), sid2);
                                 }
                             }
                         }
                         failStr = "因当前级别损失经验不够，级别降至" + User.getLvl(fail.getRoleid()) + "级";
                         winerStr = ",致使对方降至" + User.getLvl(fail.getRoleid()) + "级";
                     }
                     if (this.leadPlayer1 == winer) {
                         ChatLogic.addSystemMessage(fail.getRoleid(), String.valueOf(att.getName()) + "(" + att.getRoleid() + ")将您pk，您损失" + fail.getLoseExp() + "经验值," + Math.abs(fail.getIncMoney()) + "银两" + failStr);
                         ChatLogic.addSystemMessage(winer, "您成功pk了" + fail.getName() + "(" + fail.getRoleid() + "),造成其损失" + fail.getLoseExp() + "经验值" + Math.abs(fail.getIncMoney()) + "银两" + winerStr + ",您目前pk标识为" + att.getPkFlag());
                     }
                     else {
                         ChatLogic.addSystemMessage(fail.getRoleid(), "非常遗憾,您未能击败对方,反被对方" + att.getName() + "(" + att.getRoleid() + ")杀死，您损失" + fail.getLoseExp() + "经验值," + Math.abs(fail.getIncMoney()) + "银两" + failStr);
                         ChatLogic.addSystemMessage(winer, String.valueOf(fail.getName()) + "(" + fail.getRoleid() + ")未能将您杀死,反被您所杀,造成其损失" + fail.getLoseExp() + "经验值" + Math.abs(fail.getIncMoney()) + "银两" + winerStr);
                     }
                     FightLogs.addLogs(att, null, null, 31, 0, "", "你成功pk了" + fail.getName() + ",造成其损失" + fail.getLoseExp() + "经验值" + Math.abs(fail.getIncMoney()) + "银两", 0);
                     if (winer > 0) {
                         AccomplishmentLogic.updateAccomplishment(winer, 23, 0, 1);
                     }
                     FightLogs.addLogs(fail, null, null, 31, 0, "", "你被" + att.getLvl() + "级" + Constant.roleyname[att.getBaseRoletype()] + att.getName() + "pk,损失" + fail.getLoseExp() + "经验值," + Math.abs(fail.getIncMoney()) + "银两", 0);
                 }
             }
             
         }
     }
     
     @Override
     public boolean isFigthboutOver() {
         return this.isForceOver() || this.isSideFail();
     }
     
     public boolean isSideFail() {
         boolean a = true;
         boolean b = true;
         for (int i = 0; i < 2; ++i) {
             a = true;
             b = true;
             for (final Integer userid : this.playerid) {
                 final FightAtt att = (FightAtt) this.players.get(userid);
                 if (att != null && att.getObjectSide() == i && !att.isFlee()) {
                     a = false;
                     break;
                 }
             }
             if (a) {
                 return true;
             }
             a = true;
             for (final Integer userid : this.playerid) {
                 final FightAtt att = (FightAtt) this.players.get(userid);
                 if (att != null && att.getObjectSide() == i && att.isAlive()) {
                     a = false;
                     break;
                 }
             }
             for (final Integer cortege : this.cortegeid) {
                 final FightAtt att = (FightAtt) this.corteges.get(cortege);
                 if (att != null && att.getObjectSide() == i && att.isAlive()) {
                     b = false;
                     break;
                 }
             }
             if (a && b) {
                 return true;
             }
         }
         return false;
     }
     
     @Override
     public void checkTimeOut() {
         if (this.getMarginTime() < 0L && !this.fighting && !this.isFightend()) {
             boolean a = false;
             for (int i = 0; i < this.playerid.size(); ++i) {
                 final int userid = this.playerid.get(i);
                 final FightAtt player = (FightAtt) this.players.get(userid);
                 if (player.isFight() && !player.isFlee() && !this.isPlayerAttack(userid)) {
                     Session session = null;
                     session = Session.getSessionBySid(player.getSid());
                     if (session != null) {
                         session.removeAttribute("fightlogs");
                     }
                     int id = this.getRandOtherSidePlayerAttObject(player.getObjectSide());
                     if (id > 0) {
                         a = this.setPlayerAttack(userid, id, 1, 1, 0);
                     }
                     else {
                         id = this.getRandOtherSideCortegeAttObject(player.getObjectSide());
                         if (id > 0) {
                             a = this.setPlayerAttack(userid, id, 2, 1, 0);
                         }
                     }
                     session.setAttribute("zhandou_chaoshi_time", Long.valueOf(System.currentTimeMillis()+1200000L));
                     checkChaoShi();
                     if (a) {
                         break;
                     }
                    
                 }
                
             }
             if (!a) {
                 for (int i = 0; i < this.cortegeid.size(); ++i) {
                     final int cortege = this.cortegeid.get(i);
                     final FightAtt att = (FightAtt) this.corteges.get(cortege);
                     if (att.isAlive() && !this.isCortegeAttack(att.getRoleid())) {
                         int id2 = this.getRandOtherSidePlayerAttObject(att.getObjectSide());
                         if (id2 > 0) {
                             a = this.setCortegeAttack(att.getMasterId(), id2, 1, 1, 0);
                         }
                         else {
                             id2 = this.getRandOtherSideCortegeAttObject(att.getObjectSide());
                             if (id2 > 0) {
                                 a = this.setCortegeAttack(att.getMasterId(), id2, 2, 1, 0);
                             }
                         }
                         if (a) {
                             break;
                         }
                     }
                 } 
                 //System.out.println("超时战斗+"+userid1);
             }
         }
         if (this.getMarginTime() < 0L) {
             this.setForceOver(true);
         }
     }
     public void checkChaoShi() {
    	 Session ses = Session.getSession(this.leadPlayer1);
    	 Session ses22 = Session.getSession(this.leadPlayer2);
         boolean a = false;
         int userid = 0;
         boolean b = false;
         long zhandou_chaoshi_time=-1L;
         if(ses!=null&&ses.getAttribute("zhandou_chaoshi_time")!=null) {
        	  zhandou_chaoshi_time = ((long) ses.getAttribute("zhandou_chaoshi_time"));
        	 if (zhandou_chaoshi_time > 0L) {
    	         userid=ses.getRoleid();
    	        // a=true;
        	 }
         }else if(ses22!=null&&ses22.getAttribute("zhandou_chaoshi_time")!=null) {
        	  zhandou_chaoshi_time = ((long) ses22.getAttribute("zhandou_chaoshi_time"));
        	  if (zhandou_chaoshi_time > 0L) {
        	 userid=ses22.getRoleid();
        	 //b=true;
        	  }
         }else {
        	 return;
         }
         if(zhandou_chaoshi_time>0L&&zhandou_chaoshi_time>System.currentTimeMillis()) {
        	 this.setForceOver(true);
         }
         /*if (fight.getMarginTime() < 0L) {
        	 fight.setForceOver(true);
         }*/
     }
     
     @Override
     public void addSortQueue() {
         this.fightqueue = new ArrayList<FightQueue>();
         for (final Integer userid : this.playerid) {
             final FightAtt att = (FightAtt) this.players.get(userid);
             if (att != null && att.isFight() && !att.isFlee()) {
                 final FightQueue queue = new FightQueue();
                 queue.setType(att.getObjectType());
                 queue.setKey((int)userid);
                 queue.setSp(att.getSp() + PlayerPk.rd.nextInt(10));
                 this.fightqueue.add(queue);
             }
         }
         for (final Integer cortege : this.cortegeid) {
             final FightAtt cortegeAtt = (FightAtt) this.corteges.get(cortege);
             if (cortegeAtt != null && cortegeAtt.isFight() && cortegeAtt.isAlive() && !cortegeAtt.isFlee()) {
                 final FightQueue queue = new FightQueue();
                 queue.setType(cortegeAtt.getObjectType());
                 queue.setKey((int)cortege);
                 queue.setSp(cortegeAtt.getSp() + PlayerPk.rd.nextInt(10));
                 this.fightqueue.add(queue);
             }
         }
         this.sort(this.fightqueue);
     }
     
     @Override
     public void setFastFightAttack(final int roleid) {
     }
     
     @Override
     public int gerRandAliveNpcIndex() {
         return -1;
     }
     
     @Override
     public int getRandOtherSideCortegeAttObject(final int side) {
         for (final Integer id : this.cortegeid) {
             final FightAtt cortege = (FightAtt) this.corteges.get(id);
             if (cortege.getObjectSide() != side && cortege.isAlive()) {
                 return id;
             }
         }
         return -1;
     }
     
     @Override
     public int getRandOtherSidePlayerAttObject(final int side) {
         for (int i = 0; i < this.playerid.size(); ++i) {
             final int userid = this.playerid.get(i);
             final FightAtt player = (FightAtt) this.players.get(userid);
             if (player.getObjectSide() != side && player.isAlive()) {
                 return userid;
             }
         }
         return -1;
     }
     
     public int[] getRandEnemyAliveObject(final int side) {
         final int[] index = new int[2];
         final int aa = PlayerPk.rd.nextInt(2);
         if (aa == 0) {
             for (int i = 0; i < this.playerid.size(); ++i) {
                 final int userid = this.playerid.get(i);
                 final FightAtt player = (FightAtt) this.players.get(userid);
                 if (player != null && player.getObjectSide() != side && player.isAlive()) {
                     index[index[0] = 1] = userid;
                     break;
                 }
             }
         }
         if (aa == 1 || index[1] == 0) {
             if (this.cortegeid.size() > 0) {
                 for (int i = 0; i < 20; ++i) {
                     final int id = this.cortegeid.get(PlayerPk.rd.nextInt(this.cortegeid.size()));
                     final FightAtt cortege = (FightAtt) this.corteges.get(id);
                     if (cortege != null && cortege.getObjectSide() != side && cortege.isAlive()) {
                         index[0] = 2;
                         index[1] = id;
                         break;
                     }
                 }
             }
             if (index[1] == 0) {
                 for (int i = 0; i < this.playerid.size(); ++i) {
                     final int userid = this.playerid.get(i);
                     final FightAtt player = (FightAtt) this.players.get(userid);
                     if (player != null && player.getObjectSide() != side && player.isAlive()) {
                         index[index[0] = 1] = userid;
                         break;
                     }
                 }
             }
         }
         return index;
     }
     
     @Override
     public boolean isNpcFail() {
         return false;
     }
     
     @Override
     public void addNpc(final FightAtt npc) {
     }
     
     @Override
     public ArrayList getNpcs() {
         return null;
     }
     
     @Override
     public boolean allowCatch() {
         return false;
     }
     
     @Override
     public FightAtt getNpc(final int index) {
         return null;
     }
     
     public boolean willVideotape() {
         return this.isChiBi() || this.isArenaPk() || this.isSectPk() || this.isSectQualifyPk() || this.isPlunder() || this.isSectPk();
     }
 }
