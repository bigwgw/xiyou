package com.game.xiyou.logic;

import com.sjgo5.forum.*;
import com.mag8.cache.engine.*;
import com.game.xiyou.*;
import com.game.xiyou.pay.*;
import com.game.xiyou.manager.*;
import com.sjgo5.wapportal.util.*;
import com.game.xiyou.sky_module.*;
import com.game.xiyou.fight.*;
import java.util.*;
import com.game.xiyou.db.*;
import com.game.xiyou.bean.*;

public class User
{
    public static synchronized void updateDistinction(final UserRole bean) {
        String key = "getDistinctionStandard";
        Integer standard = 90;
        final int lvl = bean.getLvl();
        if (lvl < 20) {
            return;
        }
        final MyReligion_Bean mrb = ReligionLogic.getUserReligion(bean.getId());
        if ((standard = (Integer)PermanentCache.getInstance().getCacheObject(key)) == null) {
            standard = RoleDAO.getDistinctionStandardDAO();
            PermanentCache.getInstance().putCacheObject(key, (Object)standard);
        }
        String religion = "";
        if (mrb != null && mrb.getStatus() > 0) {
            religion = String.valueOf(mrb.getName()) + "的";
        }
        if (lvl >= standard) {
            standard += 10;
            RoleDAO.updateDistinctionStandardDAO((int)standard);
            PermanentCache.getInstance().putCacheObject(key, (Object)standard);
            ChatLogic.sendWordChat("恭喜" + religion + bean.getName() + "达到" + lvl + "级成为新的一等玄仙标准制定者,名动九州,天下同贺！");
            ChatLogic.addPrivateChat(1000, "系统", bean.getId(), "", Util.filterString("恭喜您羽化飞升，晋升为一等玄仙标准制定者,名动九州,天下同贺！"));
            int stlvl = 0;
            if (standard - 40 < 20) {
                stlvl = 20;
            }
            else {
                stlvl = standard - 40;
            }
            final ArrayList<UserRole> list = (ArrayList<UserRole>)RoleDAO.getAllRolesDAO(stlvl);
            for (final UserRole i : list) {
                String msg = null;
                if (i.getLvl() >= ((standard - 20 >= 20) ? (standard - 20) : 20) && i.getLvl() < ((standard - 10 >= 20) ? (standard - 10) : 20)) {
                    msg = "因为" + bean.getName() + "达到" + lvl + "级,一等玄仙标准提高,您被降为二等上仙,请您努力争取再次获得荣誉称号。";
                }
                else if (i.getLvl() >= ((standard - 30 >= 20) ? (standard - 30) : 20) && i.getLvl() < ((standard - 20 >= 20) ? (standard - 20) : 20)) {
                    msg = "因为" + bean.getName() + "达到" + lvl + "级,二等上仙标准提高,您被降为三等散仙,请您努力争取再次获得荣誉称号。";
                }
                else if (i.getLvl() >= ((standard - 40 >= 20) ? (standard - 40) : 20) && i.getLvl() < ((standard - 30 >= 20) ? (standard - 30) : 20)) {
                    msg = "因为" + bean.getName() + "达到" + lvl + "级，三等散仙标准提高,您被取消散仙资格,请您努力争取再次获得荣誉称号。";
                }
                final ArrayList<Religion_Bean> list2 = ReligionLogic.getReligionList(1, 1);
                for (int n = 0; n < list2.size(); ++n) {
                    final Religion_Bean rb = list2.get(n);
                    final int Religion_id = rb.getId();
                    for (int j = standard - 40; j <= standard - 20; j += 10) {
                        key = "getMemListDistinction|" + Religion_id + "|" + j;
                        FluctuantCache.getInstance().terminateCacheObject(key);
                    }
                }
                ChatLogic.addPrivateChat(1000, "系统", i.getId(), "", Util.filterString(msg));
            }
        }
        else if (lvl + 10 == standard) {
            ChatLogic.addPrivateChat(1000, "系统", bean.getId(), "", Util.filterString("恭贺您羽化飞升，晋升为一等玄仙,扬名立威！"));
            if (mrb != null && mrb.getStatus() > 0) {
                ChatLogic.addReligionChat(mrb.getId(), 1000, "系统", Util.filterString("祝贺我派" + bean.getName() + "羽化飞升，晋升为一等玄仙,为我派扬名立威！"));
                final String key2 = "getMemListDistinction|" + mrb.getId() + "|" + (lvl - 10);
                FluctuantCache.getInstance().terminateCacheObject(key2);
                final String key3 = "getMemListDistinction|" + mrb.getId() + "|" + lvl;
                FluctuantCache.getInstance().terminateCacheObject(key3);
            }
            ChatLogic.sendWordChat("恭贺" + religion + bean.getName() + "羽化飞升，晋升为一等玄仙,扬名立威！");
        }
        else if (lvl + 20 == standard) {
            ChatLogic.addPrivateChat(1000, "系统", bean.getId(), "", Util.filterString("恭贺您羽化飞升，晋升为二等上仙,扬名立威！"));
            if (mrb != null && mrb.getStatus() > 0) {
                ChatLogic.addReligionChat(mrb.getId(), 1000, "系统", Util.filterString("祝贺我派" + bean.getName() + "羽化飞升，晋升为二等上仙,为我派扬名立威！"));
                final String key2 = "getMemListDistinction|" + mrb.getId() + "|" + (lvl - 10);
                FluctuantCache.getInstance().terminateCacheObject(key2);
                final String key3 = "getMemListDistinction|" + mrb.getId() + "|" + lvl;
                FluctuantCache.getInstance().terminateCacheObject(key3);
            }
            ChatLogic.sendWordChat("恭贺" + religion + bean.getName() + "羽化飞升，晋升为二等上仙,扬名立威！");
        }
        else if (lvl + 30 == standard) {
            if (mrb != null && mrb.getStatus() > 0) {
                ChatLogic.addReligionChat(mrb.getId(), 1000, "系统", Util.filterString("祝贺我派" + bean.getName() + "羽化飞升，晋升为三等散仙,为我派扬名立威！"));
                final String key4 = "getMemListDistinction|" + mrb.getId() + "|" + lvl;
                FluctuantCache.getInstance().terminateCacheObject(key4);
            }
            ChatLogic.addPrivateChat(1000, "系统", bean.getId(), "", Util.filterString("恭贺您羽化飞升，晋升为三等散仙,扬名立威！"));
            ChatLogic.sendWordChat("恭贺" + religion + bean.getName() + "羽化飞升，晋升为三等散仙,扬名立威！");
        }
    }
    
    public static void redistribution(final int roleid, final int goodsid, final String sid, final int cid) {
        final boolean flag = CortegeDAO.isexist(roleid, goodsid);
        int type = 0;
        switch (goodsid) {
            case 242: {
                type = 1;
                break;
            }
            case 243: {
                type = 2;
                break;
            }
            case 244: {
                type = 3;
                break;
            }
            case 245: {
                type = 4;
                break;
            }
        }
        if (flag) {
            int limit_value = 0;
            if (Goods_Logic.userAddGoods(roleid, goodsid, -1, 18) == 1) {
                if (cid == 0) {
                    limit_value = getLvl(sid);
                    final int max_lvl = RoleLogic.playerMaxUpgradeLvl(roleid);
                    if (max_lvl > limit_value) {
                        limit_value = max_lvl;
                    }
                    if (type == 1) {
                        final int current_value = getInitHp_p(sid);
                        final int value = (current_value - 10 > limit_value) ? 10 : (current_value - limit_value);
                        RoleDAO.redistributionDAO(roleid, value, 0, 0, 0, value);
                    }
                    else if (type == 2) {
                        final int current_value = getInitMp_p(sid);
                        final int value = (current_value - 10 > limit_value) ? 10 : (current_value - limit_value);
                        RoleDAO.redistributionDAO(roleid, 0, value, 0, 0, value);
                    }
                    else if (type == 3) {
                        final int current_value = getInitAp_p(sid);
                        final int value = (current_value - 10 > limit_value) ? 10 : (current_value - limit_value);
                        RoleDAO.redistributionDAO(roleid, 0, 0, value, 0, value);
                    }
                    else if (type == 4) {
                        final int current_value = getInitSp_p(sid);
                        final int value = (current_value - 10 > limit_value) ? 10 : (current_value - limit_value);
                        RoleDAO.redistributionDAO(roleid, 0, 0, 0, value, value);
                    }
                    reloadUserRole(roleid);
                }
                else {
                    final CortegeBean cortege = CortegeLogic.getCortege(cid);
                    limit_value = cortege.getLvl();
                    if (type == 1) {
                        final int current_value = cortege.getHp_p();
                        final int value = (current_value - 10 > limit_value) ? 10 : (current_value - limit_value);
                        CortegeDAO.redistributionDAO(cid, value, 0, 0, 0, value);
                    }
                    else if (type == 2) {
                        final int current_value = cortege.getMp_p();
                        final int value = (current_value - 10 > limit_value) ? 10 : (current_value - limit_value);
                        CortegeDAO.redistributionDAO(cid, 0, value, 0, 0, value);
                    }
                    else if (type == 3) {
                        final int current_value = cortege.getAp_p();
                        final int value = (current_value - 10 > limit_value) ? 10 : (current_value - limit_value);
                        CortegeDAO.redistributionDAO(cid, 0, 0, value, 0, value);
                    }
                    else if (type == 4) {
                        final int current_value = cortege.getSp_p();
                        final int value = (current_value - 10 > limit_value) ? 10 : (current_value - limit_value);
                        CortegeDAO.redistributionDAO(cid, 0, 0, 0, value, value);
                    }
                }
                final User_Arming_Profile_Bean uab = ArmingLogic.getUserProfile(roleid);
                Arming_Bean ab = ArmingLogic.getArmingBeanByID(uab.getHead(), roleid);
                if (ab != null && !ArmingLogic.checkEQ(roleid, ab, sid)) {
                    ArmingLogic.unfixArming(roleid, ab.getType(), sid);
                }
                ab = ArmingLogic.getArmingBeanByID(uab.getRight_hand(), roleid);
                if (ab != null && !ArmingLogic.checkEQ(roleid, ab, sid)) {
                    ArmingLogic.unfixArming(roleid, ab.getType(), sid);
                }
                ab = ArmingLogic.getArmingBeanByID(uab.getBody(), roleid);
                if (ab != null && !ArmingLogic.checkEQ(roleid, ab, sid)) {
                    ArmingLogic.unfixArming(roleid, ab.getType(), sid);
                }
                ab = ArmingLogic.getArmingBeanByID(uab.getNeck(), roleid);
                if (ab != null && !ArmingLogic.checkEQ(roleid, ab, sid)) {
                    ArmingLogic.unfixArming(roleid, ab.getType(), sid);
                }
                ab = ArmingLogic.getArmingBeanByID(uab.getNeck(), roleid);
                if (ab != null && !ArmingLogic.checkEQ(roleid, ab, sid)) {
                    ArmingLogic.unfixArming(roleid, ab.getType(), sid);
                }
                ab = ArmingLogic.getArmingBeanByID(uab.getLeft_hand(), roleid);
                if (ab != null && !ArmingLogic.checkEQ(roleid, ab, sid)) {
                    ArmingLogic.unfixArming(roleid, ab.getType(), sid);
                }
                ab = ArmingLogic.getArmingBeanByID(uab.getFoot(), roleid);
                if (ab != null && !ArmingLogic.checkEQ(roleid, ab, sid)) {
                    ArmingLogic.unfixArming(roleid, ab.getType(), sid);
                }
            }
        }
    }
    
    public static int redistribution_without_goods(final int roleid, final int goodsid, final String sid, final int cid) {
        int type = 0;
        switch (goodsid) {
            case 242: {
                type = 1;
                break;
            }
            case 243: {
                type = 2;
                break;
            }
            case 244: {
                type = 3;
                break;
            }
            case 245: {
                type = 4;
                break;
            }
        }
        int limit_value = 0;
        int count = 0;
        if (cid == 0) {
            limit_value = getLvl(sid);
            final int max_lvl = RoleLogic.playerMaxUpgradeLvl(roleid);
            if (max_lvl > limit_value) {
                limit_value = max_lvl;
            }
            if (type == 1) {
                final int current_value = getInitHp_p(sid);
                final int value = count = ((current_value - 10 > limit_value) ? 10 : (current_value - limit_value));
                RoleDAO.redistributionDAO(roleid, value, 0, 0, 0, value);
            }
            else if (type == 2) {
                final int current_value = getInitMp_p(sid);
                final int value = count = ((current_value - 10 > limit_value) ? 10 : (current_value - limit_value));
                RoleDAO.redistributionDAO(roleid, 0, value, 0, 0, value);
            }
            else if (type == 3) {
                final int current_value = getInitAp_p(sid);
                final int value = count = ((current_value - 10 > limit_value) ? 10 : (current_value - limit_value));
                RoleDAO.redistributionDAO(roleid, 0, 0, value, 0, value);
            }
            else if (type == 4) {
                final int current_value = getInitSp_p(sid);
                final int value = count = ((current_value - 10 > limit_value) ? 10 : (current_value - limit_value));
                RoleDAO.redistributionDAO(roleid, 0, 0, 0, value, value);
            }
            reloadUserRole(roleid);
        }
        else {
            final CortegeBean cortege = CortegeLogic.getCortege(cid);
            limit_value = cortege.getLvl();
            if (type == 1) {
                final int current_value = cortege.getHp_p();
                final int value = count = ((current_value - 10 > limit_value) ? 10 : (current_value - limit_value));
                CortegeDAO.redistributionDAO(cid, value, 0, 0, 0, value);
            }
            else if (type == 2) {
                final int current_value = cortege.getMp_p();
                final int value = count = ((current_value - 10 > limit_value) ? 10 : (current_value - limit_value));
                CortegeDAO.redistributionDAO(cid, 0, value, 0, 0, value);
            }
            else if (type == 3) {
                final int current_value = cortege.getAp_p();
                final int value = count = ((current_value - 10 > limit_value) ? 10 : (current_value - limit_value));
                CortegeDAO.redistributionDAO(cid, 0, 0, value, 0, value);
            }
            else if (type == 4) {
                final int current_value = cortege.getSp_p();
                final int value = count = ((current_value - 10 > limit_value) ? 10 : (current_value - limit_value));
                CortegeDAO.redistributionDAO(cid, 0, 0, 0, value, value);
            }
        }
        final User_Arming_Profile_Bean uab = ArmingLogic.getUserProfile(roleid);
        Arming_Bean ab = ArmingLogic.getArmingBeanByID(uab.getHead(), roleid);
        if (ab != null && !ArmingLogic.checkEQ(roleid, ab, sid)) {
            ArmingLogic.unfixArming(roleid, ab.getType(), sid);
        }
        ab = ArmingLogic.getArmingBeanByID(uab.getRight_hand(), roleid);
        if (ab != null && !ArmingLogic.checkEQ(roleid, ab, sid)) {
            ArmingLogic.unfixArming(roleid, ab.getType(), sid);
        }
        ab = ArmingLogic.getArmingBeanByID(uab.getBody(), roleid);
        if (ab != null && !ArmingLogic.checkEQ(roleid, ab, sid)) {
            ArmingLogic.unfixArming(roleid, ab.getType(), sid);
        }
        ab = ArmingLogic.getArmingBeanByID(uab.getNeck(), roleid);
        if (ab != null && !ArmingLogic.checkEQ(roleid, ab, sid)) {
            ArmingLogic.unfixArming(roleid, ab.getType(), sid);
        }
        ab = ArmingLogic.getArmingBeanByID(uab.getNeck(), roleid);
        if (ab != null && !ArmingLogic.checkEQ(roleid, ab, sid)) {
            ArmingLogic.unfixArming(roleid, ab.getType(), sid);
        }
        ab = ArmingLogic.getArmingBeanByID(uab.getLeft_hand(), roleid);
        if (ab != null && !ArmingLogic.checkEQ(roleid, ab, sid)) {
            ArmingLogic.unfixArming(roleid, ab.getType(), sid);
        }
        ab = ArmingLogic.getArmingBeanByID(uab.getFoot(), roleid);
        if (ab != null && !ArmingLogic.checkEQ(roleid, ab, sid)) {
            ArmingLogic.unfixArming(roleid, ab.getType(), sid);
        }
        return count;
    }
    
    public static UserManager getUserManagerCache(final String sid) {
        return getUserManagerCache(sid, 0);
    }
    
    public static UserManager getUserManagerCache(final String sid, final int roleid) {
        final Session ses = Session.getSession(sid);
        UserManager cache = null;
        if (ses != null) {
            cache = (UserManager)ses.getAttribute(SanGuoUtil.USER_MANAGER);
            if (cache == null || roleid != 0) {
                cache = loadUserManager(sid, roleid);
                if (cache != null) {
                    if (ses.getRoleid() != 0 && ses.getRoleid() != roleid && SiteLogic.getUserWhere(ses.getRoleid()) != null) {
                        clearRoleCacheUserOffLine(ses);
                    }
                    ses.setRoleid(cache.getRoleId());
                    ses.getUserBean().setName(cache.getUserRole().getName());
                    final ArrayList<OffMessage> systemmessage = SanGuoLogic.getSystemMessage(SanGuoLogic.getUserLastSysMessId(ses.getRoleid()));
                    if (systemmessage.size() > 0) {
                        for (final OffMessage mess : systemmessage) {
                            ChatLogic.addToCachePrivateChat(1000, "系统信息", ses.getRoleid(), cache.getUserRole().getName(), mess.getMessage(), Util.getFormatDate(mess.getCreation_date(), "HH:mm"), true);
                        }
                        SanGuoLogic.updateUserLastSysMessageId(ses.getRoleid());
                    }
                    if (ses.getRoleid() != 1001) {
                        final ArrayList<OffMessage> offmessage = SanGuoLogic.getMyOffMessage(ses.getRoleid());
                        if (offmessage.size() > 0) {
                            for (final OffMessage mess2 : offmessage) {
                                ChatLogic.addToCachePrivateChat(mess2.getFrom_rid(), mess2.getFrom_username(), ses.getRoleid(), cache.getUserRole().getName(), mess2.getMessage(), Util.getFormatDate(mess2.getCreation_date(), "HH:mm"), true);
                            }
                            SanGuoLogic.updateMessageOffState(ses.getRoleid());
                        }
                    }
                    RoleLogic.updateUserLastInfo(ses.getUserId(), cache.getRoleId(), SanGuoUtil.USER_ONLINE);
                    final int role_id = cache.getRoleId();
                    if (RoleLogic.isDayFirstLogon(role_id)) {
                        if (cache.getUserRole().getDistinction() == 1) {
                            ChatLogic.sendWordChat("一等玄仙" + cache.getUserRole().getName() + "参见,与各路高手比肩齐进");
                        }
                        if (getWeight(sid) >= getMaxWeight(sid)) {
                            ChatLogic.addSystemMessage(roleid, "您目前负重已满,会导致某些任务物品无法得到,请清理一下或使用乾坤袋提高负重上限.");
                        }
                        final int role_lvl = getLvl(ses.getSid());
                        final int sex = getSex(ses.getSid());
                        if (role_lvl >= 15 && !SanGuoUtil.isTK() && PayDAO.getPayCountAfter20090123(role_id) == 0) {
                            ChatLogic.addSystemMessage(roleid, "您好,现在只要您充值就会有额外奖励,短信充值送30张1000两银票,充30卡获赠价值90金砖的强体丹5个,充50卡获赠价值280金砖收仙金葫3个,充100卡获赠价值280金砖收仙金葫5个.");
                        }
                        if (role_lvl >= 15 && cache.getUserRole().getJl_times() < 0) {
                            ChatLogic.addPrivateChat(1000, "系统", role_id, "", "您昨天没有领取体力值,今天在线半小时后可以领取今天可领体力值与昨天未领体力的一半.");
                        }
                        if (cache.getUserRole().getSinew() > 50 && TaskThread.now_date.getDay() == 6) {
                            ChatLogic.addPrivateChat(1000, "系统", role_id, "", "请于周末结束前将剩余体力值用完,每周一凌晨系统将自动将所有玩家体力值清零,以免造成体力值浪费.");
                        }
                        try {
                            SchoolLogic.update_SML(cache.getUserRole());
                        }
                        catch (Exception e) {
                            e.printStackTrace();
                        }
                        try {
                            if (FunctionSettingLogic.getHDStateFromMaster(84) && getLvl(ses.getRoleid()) >= 30 && HDLogic.getCJRoleInfoByRoleid(ses.getRoleid())) {
                                ChatLogic.addSystemMessage(ses.getRoleid(), "您已经30级了，赶快使用[5元充值卡]物品申请领取5元话费吧，过期作废哦！");
                            }
                        }
                        catch (Exception e) {
                            e.printStackTrace();
                        }
                        if (SanGuoUtil.is_sgznq2() && SanGuoLogic.is_YXHD_role(role_id) && !PayDAO.exitPresentByRoleid(role_id, 3180)) {
                            PayDAO.insertPresentLogs(role_id, "", 3180);
                            ChatLogic.addSystemMessage(role_id, "欢迎您参与周年庆活动,您拥有幸运星特权,周年庆期间,您首次使用充值卡以后,会获得大礼包一份,祝您游戏愉快.");
                        }
                    }
                    LockLogic.remindRole(roleid);
                    RoleLogic.updateUserLastInfo(cache.getRoleId());
                    final int userid = Tools.getInt(ses.getUserBean().getMerchant_user());
                    if (userid > 0 && roleid > 0) {
                        SynHandler.addLogin(userid, roleid, cache.getLvl(), cache.getUserRole().getRoletype(), cache.getName(), ses.getCid());
                    }
                }
            }
        }
        return cache;
    }
    
    public static int add_role_sinew(final UserRole ur, int add) {
        int limit_s = 200;
        int r = 0;
        if (ur.getLvl() > 20) {
            limit_s += (ur.getLvl() - 20) / 10 * 30;
        }
        if (ur.getSinew() < limit_s) {
            if (ur.getSinew() + add > limit_s) {
                add = limit_s - ur.getSinew();
            }
            r = RoleDAO.addRole_use_tlz_not_tld(ur.getId(), add);
            ur.setSinew(ur.getSinew() + add);
        }
        return add;
    }
    
    public static int getTransformTimes(final int roletype) {
        if (roletype < 10) {
            return 0;
        }
        if (roletype < 100) {
            return 1;
        }
        if (roletype < 1000) {
            return 2;
        }
        if (roletype < 10000) {
            return 3;
        }
        return 0;
    }
    
    public static UserManager loadUserManager(final String sid, int roleid) {
        final Session ses = Session.getSession(sid);
        UserManager userManager = null;
        if (ses != null) {
            if (roleid == 0) {
                roleid = RoleDAO.getUserLastRole(ses.getUserId());
                if (roleid == 0) {
                    final ArrayList<UserRole> rolelist = RoleLogic.getUserAllRole(ses.getUserId());
                    if (rolelist.size() > 0) {
                        roleid = rolelist.get(0).getId();
                    }
                }
            }
            if (!SanGuoUtil.isTK() && SanGuoUtil.isPcAccess(ses.getIp()) && Session.getIpOnlineCount(ses.getIp()) > 5) {
                return null;
            }
            if (RoleLogic.allowLogon(roleid) && !RoleLogic.isDelete(roleid)) {
                final UserRole att = roleLogic(ses.getUserId(), roleid);
                if (att != null) {
                    userManager = new UserManager();
                    int lastsite = 0;
                    int fromsite = 0;
                    RoleLastLog sitelog = SanGuoDAO.getRoleLastLogs(roleid);
                    if (sitelog != null) {
                        lastsite = sitelog.getLastside();
                        fromsite = sitelog.getFromside();
                        if (sitelog.getNo_hd_scene_x() != 0 && sitelog.getNo_hd_scene_y() != 0) {
                            att.setX(sitelog.getNo_hd_scene_x());
                            att.setY(sitelog.getNo_hd_scene_y());
                        }
                    }
                    if (lastsite == 0) {
                        sitelog = SanGuoDAO.getRoleLastLogs(roleid);
                        if (sitelog != null) {
                            lastsite = sitelog.getLastside();
                            fromsite = sitelog.getFromside();
                        }
                    }
                    if (lastsite == 0) {
                        lastsite = att.getHousesite();
                    }
                    if (fromsite == 0) {
                        fromsite = att.getHomeplace();
                    }
                    if (lastsite == 0) {
                        lastsite = att.getHomeplace();
                    }
                    if (fromsite == 0) {
                        fromsite = att.getHomeplace();
                    }
                    if (ses.getCid() >= 100 && ses.getCid() < 1000) {
                        att.setShow_player_horse(InnLogic.getRoleShowPlayerHorseState(roleid)[0]);
                    }
                    else {
                        att.setShow_player_horse(0);
                    }
                    getUserCurSwitch(att, roleid);
                    userManager.setUserAtt(att);
                    ses.setAttribute(SanGuoUtil.USER_MANAGER, (Object)userManager);
                    SiteLogic.setUserCurSite(sid, lastsite);
                    userManager.setFromsiteid(fromsite);
                }
            }
        }
        return userManager;
    }
    
    private static void getUserCurSwitch(final UserRole role, final int roleid) {
        try {
            final int[] state = InnLogic.getRoleTlzState(roleid);
            role.setSinew_button(state[0]);
            role.setData_button(state[1]);
        }
        catch (Exception e) {
            role.setSinew_button(0);
            role.setData_button(1);
        }
    }
    
    public static UserRole loadUserRole(final int roleid) {
        final UserRole att = RoleDAO.getUserRole(roleid);
        return att;
    }
    
    public static UserRole roleLogic(final int userid, final int roleid) {
        final UserRole att = RoleDAO.getUserRole(userid, roleid);
        return att;
    }
    
    public static void setUserRole(final String sid, final UserRole role, final int uproleid) {
        final Session ses = Session.getSession(sid);
        if (ses != null && ses.getRoleid() == uproleid) {
            setUserRole(sid, role);
        }
    }
    
    public static void setUserRole(final String sid, final UserRole role) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = (UserManager)ses.getAttribute(SanGuoUtil.USER_MANAGER);
            if (cache != null && cache.getUserRole() != null && role != null) {
                cache.setUserAtt(role);
            }
        }
    }
    
    public static void setUserName(final String sid, final String name) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                cache.getUserRole().setName(name);
            }
        }
    }
    
    public static void setUserHomePlace(final String sid, final int id) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                cache.getUserRole().setHomeplace(id);
            }
        }
    }
    
    public static UserRole reloadUserRole(final int roleid) {
        final Session ses = Session.getSession(roleid);
        if (ses != null) {
            final int modeid = getModeid(ses.getSid());
            final int mymode = getMyModeid(ses.getSid());
            final int mis_mode = getMisMode(ses.getSid());
            final UserManager cache = (UserManager)ses.getAttribute(SanGuoUtil.USER_MANAGER);
            if (cache != null && cache.getUserRole() != null) {
                final UserRole att = roleLogic(ses.getUserId(), ses.getRoleid());
                if (att != null) {
                    cache.setUserAtt(att);
                    if (mymode != 0) {
                        getUserRole(ses.getSid()).setModeid(modeid);
                        getUserRole(ses.getSid()).setMymode(mymode);
                    }
                    if (mis_mode != 0) {
                        getUserRole(ses.getSid()).setMis_mode(mis_mode);
                    }
                }
                return att;
            }
        }
        return null;
    }
    
    public static UserRole reloadUserRole(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = (UserManager)ses.getAttribute(SanGuoUtil.USER_MANAGER);
            if (cache != null && cache.getUserRole() != null) {
                final int x = getX(sid);
                final int y = getY(sid);
                final int mymode = getMyModeid(sid);
                final int modeid = getModeid(sid);
                final int mis_mode = getMisMode(sid);
                final UserRole att = roleLogic(ses.getUserId(), cache.getUserRole().getId());
                if (x != 0 && y != 0) {
                    att.setX(x);
                    att.setY(y);
                }
                if (mymode != 0) {
                    att.setMymode(mymode);
                    att.setModeid(modeid);
                }
                if (mis_mode != 0) {
                    att.setMis_mode(mis_mode);
                }
                if (att != null) {
                    cache.setUserAtt(att);
                }
                return att;
            }
        }
        return null;
    }
    
    public static int createUserRole(final int userid, final String name, final int roletype, final int sex, final int homeplace, final int header) {
        return createUserRole(userid, name, roletype, sex, homeplace, header, 0);
    }
    
    public static int createUserRole(final int userid, final String name, final int roletype, final int sex, final int homeplace, final int header, final int cid) {
        final Role role = RoleLogic.getRoleType(roletype);
        int roleid = 0;
        if (role != null) {
            final ArrayList<UserRole> list = RoleLogic.getUserAllRole(userid);
            int c = 0;
            for (final UserRole bean : list) {
                if (!RoleLogic.isDelete(bean.getId())) {
                    ++c;
                }
            }
            if (c < 3) {
                int lvl = 1;
                int exp = 0;
                if (cid == 601 && FunctionSettingLogic.isOpen(7)) {
                    lvl = 5;
                    exp = SanGuoLogic.getCurLvlNeedExpCount(5);
                }
                final int attpoint = 8 * lvl / 2;
                final int hp_p = role.getHp_p() * lvl;
                final int mp_p = role.getMp_p() * lvl;
                final int ap_p = role.getAp_p() * lvl;
                final int sp_p = role.getSp_p() * lvl;
                final int hp = Formulary.calcMaxHp(0, lvl, hp_p, role.getHp_c(), role.getHp(), 0);
                final int mp = Formulary.calcMaxMp(lvl, mp_p, role.getMp_c(), role.getMp(), 0);
                final int ap = Formulary.calcMaxAp(0, lvl, ap_p, role.getAp_c(), role.getAp(), 0);
                final int sp = Formulary.calcMaxSp(0, sp_p, role.getSp_c(), 0);
                if ((roleid = createUserRole(userid, name, roletype, sex, homeplace, lvl, 1, hp, hp_p, mp, mp_p, ap, ap_p, sp, sp_p, 0, 0, attpoint, header)) > 0 && exp > 0) {
                    setRoleEXp(roleid, exp);
                }
            }
        }
        return roleid;
    }
    
    public static boolean updateRoleHouse(final int roleid, final int houseid) {
        return RoleDAO.updateRoleHouse(roleid, houseid);
    }
    
    public static boolean updateRoleHomePlace(final int roleid, final int hpmeplace) {
        return RoleDAO.updateRoleHomePlace(roleid, hpmeplace);
    }
    
    public static int insertUserHouse(final int user_id, final int house_id, final int site_id) {
        return SanGuoDAO.insertUserHouse(user_id, house_id, site_id);
    }
    
    private static int createUserRole(final int user_id, final String name, final int job, final int sex, final int homeplace, final int lvl, final int title, final int hp, final int hp_p, final int mp, final int mp_p, final int ap, final int ap_p, final int sp, final int sp_p, final int df, final int weight, final int attpoint, final int header) {
        return RoleDAO.createUserRole(user_id, name, job, sex, homeplace, lvl, title, hp, hp_p, mp, mp_p, ap, ap_p, sp, sp_p, df, weight, attpoint, header);
    }
    
    public static void terminateUserSkillCache(final int userid) {
        FluctuantCache.getInstance().terminateCacheObject("SGgetUserSkill|" + userid + "|0|5");
        FluctuantCache.getInstance().terminateCacheObject("SGgetUserSkill|" + userid + "|1|5");
        FluctuantCache.getInstance().terminateCacheObject("SGgetUserSkill|" + userid + "|2|5");
    }
    
    public static ArrayList<UserSkill> getUserSkill(final int userid, final int begin, final int length) {
        ArrayList<UserSkill> list = null;
        final String key = "SGgetUserSkill|" + userid + "|" + begin + "|" + length;
        if ((list = (ArrayList<UserSkill>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<UserSkill>)SkillDAO.getUserSkill(userid, begin, length);
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static SiteBean getUserCurSite(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                int site = cache.getSiteid();
                if (site == 0) {
                    final RoleLastLog sitelog = SanGuoDAO.getRoleLastLogs(cache.getRoleId());
                    if (sitelog != null) {
                        site = sitelog.getLastside();
                    }
                }
                if (site == 0) {
                    site = cache.getUserRole().getHomeplace();
                    SiteLogic.setUserCurSite(sid, site);
                }
                final SiteBean sitebean = SiteLogic.getSiteInfo(site);
                return sitebean;
            }
        }
        System.out.println("ses is null, sid:" + sid);
        return null;
    }
    
    public static String getUserName(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getName();
            }
        }
        return "";
    }
    
    public static UserRole getUserRole(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole();
            }
        }
        return null;
    }
    
    public static int getRoleSpouse(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getSpouse();
            }
        }
        return 0;
    }
    
    public static int getUserCurRoleId(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getId();
            }
        }
        return 0;
    }
    
    public static int getUserCurSiteId(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null) {
                return cache.getSiteid();
            }
        }
        return 0;
    }
    
    public static int getUserFromSiteId(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null) {
                return cache.getFromsiteid();
            }
        }
        return 0;
    }
    
    private static HouseBean getUserHouse(final int user_id, final int id) {
        return SanGuoDAO.getUserHouseSite(user_id, id);
    }
    
    public static int getUserHouseSite(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getHousesite();
            }
        }
        return 0;
    }
    
    public static int getUserHomePlace(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getHomeplace();
            }
        }
        return 0;
    }
    
    public static int getLvl(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getLvl();
            }
        }
        return 1;
    }
    
    public static int getArm_id(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getArm_id();
            }
        }
        return 1;
    }
    
    public static int getModeid(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getModeid();
            }
        }
        return 0;
    }
    
    public static int getMyModeid(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getMymode();
            }
        }
        return 0;
    }
    
    public static int getMisMode(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getMis_mode();
            }
        }
        return 0;
    }
    
    public static int getHeader(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getHeader();
            }
        }
        return 1;
    }
    
    public static int getP_role(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getP_role_id();
            }
        }
        return 1;
    }
    
    public static boolean setRoleCacheLvl(final String sid, final int lvl) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                cache.getUserRole().setLvl(lvl);
                return true;
            }
        }
        return false;
    }
    
    public static String getRoleName(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getName();
            }
        }
        return "";
    }
    
    public static String getRoleTitleName(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                if (cache.getUserRole().getTitle() != 1) {
                    return cache.getUserRole().getTitleName();
                }
                if (cache.getUserRole().getTitleName() != null && cache.getUserRole().getTitleName().length() > 0) {
                    return String.valueOf(cache.getUserRole().getTitleName()) + "." + cache.getUserRole().getName();
                }
                return cache.getUserRole().getName();
            }
        }
        return "";
    }
    
    public static int getRoleModeID(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getModeid();
            }
        }
        return 0;
    }
    
    public static int getRoleArm_id(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getArm_id();
            }
        }
        return 0;
    }
    
    public static int getRoleTitle(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getTitle();
            }
        }
        return 0;
    }
    
    public static int getRoleHeader(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getHeader();
            }
        }
        return 0;
    }
    
    public static int getAttPoint(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getAttpoint();
            }
        }
        return 0;
    }
    
    public static void setCacheHp(final String sid, final int v) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                cache.getUserRole().setHp(v);
            }
        }
    }
    
    public static void setCacheMp(final String sid, final int v) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                cache.getUserRole().setMp(v);
            }
        }
    }
    
    public static void setCacheAttPoint(final String sid, final int attp) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                cache.getUserRole().setAttpoint(attp);
            }
        }
    }
    
    public static void descreateCahcePoint(final String sid, final int value) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                cache.getUserRole().setAttpoint(cache.getUserRole().getAttpoint() - value);
            }
        }
    }
    
    public static int getExp(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getExp();
            }
        }
        return 0;
    }
    
    public static void setCacheExp(final String sid, final int exp) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                if (SanGuoUtil.TRANSFORM_TQ && cache.getLvl() >= getPlayerLvlLimit(ses.getRoleid(), cache.getUserRole().getRoletype()) && TransformDAO.ifUserTransformTQ(ses.getRoleid(), getTransformTimes(cache.getUserRole().getRoletype()), 2)) {
                    cache.getUserRole().setExp(cache.getUserRole().getExp());
                }
                else {
                    cache.getUserRole().setExp(exp);
                }
            }
        }
    }
    
    public static void setCacheHyd(final String sid, final int hyd) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                cache.getUserRole().setHyd(hyd);
            }
        }
    }
    
    public static int getHonour(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getHonour();
            }
        }
        return 0;
    }
    
    public static int getCortege(final String sid) {
        final Session ses = Session.getSession(sid);
        return 0;
    }
    
    public static int getRoleId(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getId();
            }
        }
        return 0;
    }
    
    public static int[] getDefaultSkill(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return getDefaultSkill(cache.getUserRole());
            }
        }
        return null;
    }
    
    public static int[] getDefaultSkill(final UserRole role) {
        final int[] id = new int[2];
        if (role != null) {
            id[0] = role.getDefault_skill();
            id[1] = role.getDefault_skill_1();
            if (id[0] == 0 && id[1] == 0) {
                final ArrayList<UserSkill> list = SkillLogic.getRoleSkill(role.getId(), 0, 5);
                if (list != null && list.size() > 0) {
                    id[0] = list.get(0).getSkillid();
                    SkillLogic.updateRoleDefaultSkill(role.getId(), id[0], 1);
                    role.setDefault_skill(id[0]);
                }
            }
        }
        return id;
    }
    
    public static int getDefaultHpGoods(final String sid) {
        final Session ses = Session.getSession(sid);
        int id = 0;
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                id = getDefaultHpGoods(cache.getUserRole());
            }
        }
        return id;
    }
    
    public static int getDefaultHpGoods(final UserRole role) {
        int id = 0;
        if (role != null) {
            id = role.getDefault_hp_goods();
            if (id == 0) {
                id = 1;
                RoleDAO.updateRoleDefaultHpGoods(role.getId(), id);
            }
        }
        return id;
    }
    
    public static int getDefaultMpGoods(final String sid) {
        final Session ses = Session.getSession(sid);
        int id = 0;
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                id = getDefaultMpGoods(cache.getUserRole());
            }
        }
        return id;
    }
    
    public static int getDefaultMpGoods(final UserRole role) {
        int id = 0;
        if (role != null) {
            id = role.getDefault_mp_goods();
            if (id == 0) {
                id = 17;
                RoleDAO.updateRoleDefaultMpGoods(role.getId(), id);
            }
        }
        return id;
    }
    
    public static void setDefaultMpGoods(final String sid, final int gid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                RoleDAO.updateRoleDefaultMpGoods(ses.getRoleid(), gid);
                cache.getUserRole().setDefault_mp_goods(gid);
            }
        }
    }
    
    public static void setDefaultHpGoods(final String sid, final int gid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                RoleDAO.updateRoleDefaultHpGoods(ses.getRoleid(), gid);
                cache.getUserRole().setDefault_hp_goods(gid);
            }
        }
    }
    
    public static void setCacheDefaultSkill(final String sid, final int skillid, final int order) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                if (order == 1) {
                    cache.getUserRole().setDefault_skill(skillid);
                }
                else if (order == 2) {
                    cache.getUserRole().setDefault_skill_1(skillid);
                }
            }
        }
    }
    
    public static int getRoleType(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getRoletype();
            }
        }
        return 0;
    }
    
    public static int getBaseRoleType(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getBaseRoletype();
            }
        }
        return 0;
    }
    
    public static int getCorps(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getCorps();
            }
        }
        return 0;
    }
    
    public static int getHp(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getHp();
            }
        }
        return 0;
    }
    
    public static int getPkFlag(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getPk_flag();
            }
        }
        return 0;
    }
    
    public static int getReliveSite(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getRelive_site();
            }
        }
        return 0;
    }
    
    public static int getInitHp_p(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getHp_p();
            }
        }
        return 0;
    }
    
    public static int getHp_p(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getHp_p() + getRoleArmingHp_p(cache.getRoleId());
            }
        }
        return 0;
    }
    
    public static int getRoleArmingHp_p(final int roleid) {
        final ArmingIncAttValueTemp temp = getUserArmingIncAttValue(roleid);
        return temp.getA_qx();
    }
    
    public static void setCacheHp_p(final String sid, final int hp_p) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                cache.getUserRole().setHp_p(hp_p);
            }
        }
    }
    
    public static int getMaxHp(final String sid) {
        return getMaxHp(getRoleId(sid), getRoleType(sid), getLvl(sid), getHp_p(sid));
    }
    
    public static int getMaxHp(final int roleid, final int roletype, final int lvl, final int hp_p) {
        int maxhp = 0;
        final Role role = RoleLogic.getRoleType(roletype);
        if (role != null) {
            maxhp = Formulary.calcMaxHp(roleid, lvl, hp_p, role.getHp_c(), role.getHp(), getRoleArmingHp(roleid));
            final HorseBean horseBean = HorseLogic.getMyRideHorse(roleid);
            if (horseBean != null) {
                maxhp += HorseLogic.getHorseHp(horseBean.getHorse_type(), horseBean.getLvl(), horseBean.getHp_p(), horseBean.getCzl());
            }
        }
        return maxhp;
    }
    
    public static int calcMaxHpTemp(final String sid, final int hp_p) {
        int maxhp = 0;
        final Role role = RoleLogic.getRoleType(getRoleType(sid));
        if (role != null) {
            maxhp = Formulary.calcMaxHp(getRoleId(sid), getLvl(sid), hp_p, role.getHp_c(), role.getHp(), getRoleArmingHp(getRoleId(sid)));
        }
        return maxhp;
    }
    
    private static int getRoleArmingHp(final int roleid) {
        final ArmingIncAttValueTemp temp = getUserArmingIncAttValue(roleid);
        return temp.getHp();
    }
    
    public static int getAp(final String sid) {
        return getAp(getRoleId(sid), getRoleType(sid), getLvl(sid), getAp_p(sid));
    }
    
    public static int getAp(final int roleid, final int roletype, final int lvl, final int ap_p) {
        int maxap = 0;
        final Role role = RoleLogic.getRoleType(roletype);
        if (role != null) {
            maxap = Formulary.calcMaxAp(roleid, lvl, ap_p, role.getAp_c(), role.getAp(), getRoleArmingAp(roleid));
            final HorseBean horseBean = HorseLogic.getMyRideHorse(roleid);
            if (horseBean != null) {
                maxap += HorseLogic.getHorseAp(horseBean.getHorse_type(), horseBean.getLvl(), horseBean.getAp_p(), horseBean.getCzl());
            }
        }
        return maxap;
    }
    
    public static int calcApTemp(final String sid, final int ap_p) {
        int maxap = 0;
        final Role role = RoleLogic.getRoleType(getRoleType(sid));
        if (role != null) {
            maxap = Formulary.calcMaxAp(getRoleId(sid), getLvl(sid), ap_p, role.getAp_c(), role.getAp(), getRoleArmingAp(getRoleId(sid)));
        }
        return maxap;
    }
    
    public static int getSex(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getSex();
            }
        }
        return 0;
    }
    
    public static int getInitAp_p(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getAp_p();
            }
        }
        return 0;
    }
    
    public static int getAp_p(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getAp_p() + getRoleArmingAp_p(cache.getRoleId());
            }
        }
        return 0;
    }
    
    public static int getRoleArmingAp_p(final int roleid) {
        final ArmingIncAttValueTemp temp = getUserArmingIncAttValue(roleid);
        return temp.getA_ll();
    }
    
    public static void setCacheSpouse(final String sid, final int spouse) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                cache.getUserRole().setSpouse(spouse);
            }
        }
    }
    
    public static void setCacheAp_p(final String sid, final int ap_p) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                cache.getUserRole().setAp_p(ap_p);
            }
        }
    }
    
    private static int getRoleArmingDf(final int roleid) {
        final ArmingIncAttValueTemp temp = getUserArmingIncAttValue(roleid);
        return temp.getDf();
    }
    
    private static int getRoleArmingAp(final int roleid) {
        final ArmingIncAttValueTemp temp = getUserArmingIncAttValue(roleid);
        return temp.getAp();
    }
    
    public static int getRoleArmingWood(final int roleid) {
        final ArmingIncAttValueTemp temp = getUserArmingIncAttValue(roleid);
        return temp.getWood();
    }
    
    public static int getDf(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return getDf(ses.getRoleid(), cache.getUserRole().getHp_p());
            }
        }
        return 0;
    }
    
    public static int getDf(final int roleid, final int hp_p) {
        return hp_p * 2 + getRoleArmingDf(roleid);
    }
    
    public static int calcDfTemp(final String sid, final int hp_p) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return hp_p * 2 + getRoleArmingDf(ses.getRoleid());
            }
        }
        return 0;
    }
    
    public static void setFightKey(final String sid, final String value) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null) {
                FightSessionManager.putPlayerKey(ses.getRoleid(), value);
            }
        }
    }
    
    public static boolean isMobilePlayer(final String sid) {
        return true;
    }
    
    public static String getFightKey(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null) {
                return FightSessionManager.getPlayerFightKey(ses.getRoleid());
            }
        }
        return "";
    }
    
    public static boolean isFight(final String sid) {
        final FightBase fight = FightSessionManager.getBoutFight(getFightKey(sid));
        if (fight == null) {
            setFightKey(sid, "");
            return false;
        }
        return true;
    }
    
    public static void setFightShow(final String sid, final int a) {
        if (a == 1) {
            setFightUnShowResult(sid);
        }
        else {
            setFightShowResult(sid);
        }
    }
    
    public static void setFightUnShowResult(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            RoleLogic.updateFightShowMode(ses.getRoleid(), 1);
            if (ses.getUserSetting() != null) {
                ses.getUserSetting().setFightshowmode(1);
            }
        }
    }
    
    public static void setFightShowResult(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            RoleLogic.updateFightShowMode(ses.getRoleid(), 0);
            if (ses.getUserSetting() != null) {
                ses.getUserSetting().setFightshowmode(0);
            }
        }
    }
    
    public static void setRecvStrMess(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            RoleDAO.updateRecvStrangerMess(ses.getRoleid(), 0);
            if (ses.getUserSetting() != null) {
                ses.getUserSetting().setRecv_stranger_mess(0);
            }
        }
    }
    
    public static void setUnRecvStrMess(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            RoleDAO.updateRecvStrangerMess(ses.getRoleid(), 1);
            if (ses.getUserSetting() != null) {
                ses.getUserSetting().setRecv_stranger_mess(1);
            }
        }
    }
    
    public static boolean showFightResult(final String sid) {
        final Session ses = Session.getSession(sid);
        return ses == null || ses.getUserSetting() == null || ses.getUserSetting().getFightshowmode() != 1;
    }
    
    public static boolean recvStrangerMess(final String sid) {
        final Session ses = Session.getSession(sid);
        return ses == null || ses.getUserSetting() == null || ses.getUserSetting().getRecv_stranger_mess() != 1;
    }
    
    public static boolean isAllowRecvStrangerMess(final int roleid) {
        final UserSetting usersetting = RoleLogic.getUserSetting(roleid);
        return usersetting == null || usersetting.getRecv_stranger_mess() == 0;
    }
    
    public static void upMenuPos(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null && ses.getUserSetting() != null) {
            updateHeadMenu(ses.getRoleid(), ses.getUserSetting().getMenu_item2(), ses.getUserSetting().getMenu_item1());
            final int temp = ses.getUserSetting().getMenu_item2();
            ses.getUserSetting().setMenu_item2(ses.getUserSetting().getMenu_item1());
            ses.getUserSetting().setMenu_item1(temp);
        }
    }
    
    public static void setMenu(final String sid, final int item2) {
        final Session ses = Session.getSession(sid);
        if (ses != null && ses.getUserSetting() != null) {
            updateHeadMenu(ses.getRoleid(), ses.getUserSetting().getMenu_item1(), item2);
            ses.getUserSetting().setMenu_item2(item2);
        }
    }
    
    public static int[] getHeadMenu(final String sid) {
        final Session ses = Session.getSession(sid);
        final int[] a = { 1, 2, 3 };
        if (ses != null && ses.getUserSetting() != null) {
            a[0] = ses.getUserSetting().getMenu_item1();
            a[1] = ses.getUserSetting().getMenu_item2();
            a[2] = ses.getUserSetting().getMenu_item3();
        }
        return a;
    }
    
    public static void updateHeadMenu(final int roleid, final int item1, final int item2) {
        RoleLogic.updateMenuItem(roleid, item1, item2);
    }
    
    public static void setUnShowImg(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            RoleLogic.updateShowImgMode(ses.getRoleid(), 1);
            if (ses.getUserSetting() != null) {
                ses.getUserSetting().setShowimgmode(1);
            }
        }
    }
    
    public static void setShowImg(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            RoleLogic.updateShowImgMode(ses.getRoleid(), 0);
            if (ses.getUserSetting() != null) {
                ses.getUserSetting().setShowimgmode(0);
            }
        }
    }
    
    public static boolean isShowImg(final String sid) {
        return getShowImg(sid) == 0;
    }
    
    public static int getShowImg(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null && ses.getUserSetting() != null) {
            return ses.getUserSetting().getShowimgmode();
        }
        return 0;
    }
    
    public static void setUnShowHelp(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            RoleLogic.updateShowHelpMode(ses.getRoleid(), 0);
            if (ses.getUserSetting() != null) {
                ses.getUserSetting().setShowhelpmode(0);
            }
        }
    }
    
    public static void setShowHelp(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            RoleLogic.updateShowHelpMode(ses.getRoleid(), 1);
            if (ses.getUserSetting() != null) {
                ses.getUserSetting().setShowhelpmode(1);
            }
        }
    }
    
    public static boolean isShowHelp(final String sid) {
        return getShowHelp(sid) == 1;
    }
    
    public static int getShowHelp(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null && ses.getUserSetting() != null) {
            return ses.getUserSetting().getShowhelpmode();
        }
        return 0;
    }
    
    public static int getWeight(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getWeight();
            }
        }
        return 0;
    }
    
    public static int getMaxWeight(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getMaxWeight();
            }
        }
        return 0;
    }
    
    public static int calcMaxWeightTemp(final String sid, final int ap_p) {
        int bag_w = 0;
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            bag_w = Goods_Logic.getMyBag_Wei(ses.getRoleid());
        }
        return ap_p * 2 + 50 + bag_w;
    }
    
    public static int getMyHouseID(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getHouse();
            }
        }
        return 0;
    }
    
    public static int getSp(final String sid) {
        return getSp(getRoleId(sid), getRoleType(sid), getSp_p(sid));
    }
    
    public static int getSp(final int roleid, final int roletype, final int sp_p) {
        int maxsp = 0;
        final Role role = RoleLogic.getRoleType(roletype);
        if (role != null) {
            maxsp = Formulary.calcMaxSp(roleid, sp_p, role.getSp_c(), getRoleArmingSp(roleid));
            final HorseBean horseBean = HorseLogic.getMyRideHorse(roleid);
            if (horseBean != null) {
                maxsp += HorseLogic.getHorseSp(horseBean.getHorse_type(), horseBean.getSp_p(), horseBean.getCzl());
            }
        }
        return maxsp;
    }
    
    public static int calcSpTemp(final String sid, final int sp_p) {
        int maxsp = 0;
        final Role role = RoleLogic.getRoleType(getRoleType(sid));
        if (role != null) {
            maxsp = Formulary.calcMaxSp(getRoleId(sid), sp_p, role.getSp_c(), getRoleArmingSp(getRoleId(sid)));
        }
        return maxsp;
    }
    
    public static int getInitSp_p(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getSp_p();
            }
        }
        return 0;
    }
    
    public static int getSp_p(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getSp_p() + getRoleArmingSp_p(cache.getRoleId());
            }
        }
        return 0;
    }
    
    public static int getRoleArmingSp_p(final int roleid) {
        final ArmingIncAttValueTemp temp = getUserArmingIncAttValue(roleid);
        return temp.getA_mj();
    }
    
    public static void setCacheSp_p(final String sid, final int sp_p) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                cache.getUserRole().setSp_p(sp_p);
            }
        }
    }
    
    private static int getRoleArmingSp(final int roleid) {
        final ArmingIncAttValueTemp temp = getUserArmingIncAttValue(roleid);
        return temp.getSp();
    }
    
    public static int getMp(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getMp();
            }
        }
        return 1;
    }
    
    public static int getInitMp_p(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getMp_p();
            }
        }
        return 0;
    }
    
    public static int getMp_p(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getMp_p() + getRoleArmingMp_p(cache.getRoleId());
            }
        }
        return 0;
    }
    
    public static boolean increateRoleSinew(final int roleid, final int count) {
        return SanGuoDAO.increateCoin(roleid, count, "update xiyou_user_role set sinew = sinew+? where id = ?");
    }
    
    public static boolean descreateRoleSinew(final int roleid, final int count) {
        return SanGuoDAO.descreateCoin(roleid, count, "update xiyou_user_role set sinew = sinew-? where id = ?");
    }
    
    public static int getRoleArmingMp_p(final int roleid) {
        final ArmingIncAttValueTemp temp = getUserArmingIncAttValue(roleid);
        return temp.getA_jl();
    }
    
    public static void setCacheMp_p(final String sid, final int mp_p) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                cache.getUserRole().setMp_p(mp_p);
            }
        }
    }
    
    public static int getMaxMp(final String sid) {
        return getMaxMp(getRoleId(sid), getRoleType(sid), getLvl(sid), getMp_p(sid));
    }
    
    public static int getMaxMp(final int roleid, final int roletype, final int lvl, final int mp_p) {
        int maxmp = 0;
        final Role role = RoleLogic.getRoleType(roletype);
        if (role != null) {
            maxmp = Formulary.calcMaxMp(lvl, mp_p, role.getMp_c(), role.getMp(), getRoleArmingMp(roleid));
            final HorseBean horseBean = HorseLogic.getMyRideHorse(roleid);
            if (horseBean != null) {
                maxmp += HorseLogic.getHorseMp(horseBean.getHorse_type(), horseBean.getLvl(), horseBean.getMp_p(), horseBean.getCzl());
            }
        }
        return maxmp;
    }
    
    public static boolean setRolePosition(final String sid, final int[] position) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                cache.getUserRole().setX(position[0]);
                cache.getUserRole().setY(position[1]);
                return true;
            }
        }
        return false;
    }
    
    public static int calcMaxMpTemp(final String sid, final int mp_p) {
        int maxmp = 0;
        final Role role = RoleLogic.getRoleType(getRoleType(sid));
        if (role != null) {
            maxmp = Formulary.calcMaxMp(getLvl(sid), mp_p, role.getMp_c(), role.getMp(), getRoleArmingMp(getRoleId(sid)));
        }
        return maxmp;
    }
    
    private static int getRoleArmingMp(final int roleid) {
        final ArmingIncAttValueTemp temp = getUserArmingIncAttValue(roleid);
        return temp.getMp();
    }
    
    public static void setLastViewWordHightChat(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            ChatLogic.setWordHightchatlast(ses.getRoleid());
        }
    }
    
    public static void setLastViewWordChat(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            ChatLogic.setWordchatlast(ses.getRoleid());
        }
    }
    
    public static int getBagGridCount(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getBag_grid();
            }
        }
        return 0;
    }
    
    public static long getLastViewWordHightChat(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            return ChatLogic.getWordHightchatlast(ses.getRoleid());
        }
        return 0L;
    }
    
    public static long getLastViewWordChat(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            return ChatLogic.getWordchatlast(ses.getRoleid());
        }
        return 0L;
    }
    
    public static void setLastViewCorpsChat(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            ChatLogic.setCorpschatlast(ses.getRoleid());
        }
    }
    
    public static long getLastViewCorpsChat(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            return ChatLogic.getCorpschatlast(ses.getRoleid());
        }
        return 0L;
    }
    
    public static void setLastViewPrivateChat(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            ChatLogic.setPrivatechatlast(ses.getRoleid());
        }
    }
    
    public static void setUserRand(final String sid, final String rand) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null) {
                cache.setR(rand);
            }
        }
    }
    
    public static String getUserRand(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null) {
                return cache.getR();
            }
        }
        return "";
    }
    
    public static void setUserFirstLogon(final String sid, final boolean f) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null) {
                cache.setFirstlogon(f);
            }
        }
    }
    
    public static boolean isFirstLogon(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null) {
                return cache.isFirstlogon();
            }
        }
        return false;
    }
    
    public static long getLastViewPrivateChat(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            return ChatLogic.getPrivatechatlast(ses.getRoleid());
        }
        return 0L;
    }
    
    public static void setLastViewTeamChat(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            ChatLogic.setTeamchatlast(ses.getRoleid());
        }
    }
    
    public static void setReligionchatlast(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            ChatLogic.setRelegionchatlast(ses.getRoleid());
        }
    }
    
    public static void setCommercechatlast(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            ChatLogic.setCommercechatlast(ses.getRoleid());
        }
    }
    
    public static void setLastViewSceneChat(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            ChatLogic.setScenechatlast(ses.getRoleid());
        }
    }
    
    public static long getLastViewReligionChat(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            return ChatLogic.getRelegionchatlast(ses.getRoleid());
        }
        return 0L;
    }
    
    public static long getLastViewTeamChat(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            return ChatLogic.getTeamchatlast(ses.getRoleid());
        }
        return 0L;
    }
    
    public static long getCommercechatlast(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            return ChatLogic.getCommercechatlast(ses.getRoleid());
        }
        return 0L;
    }
    
    public static long getLastViewSceneChat(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            return ChatLogic.getScenechatlast(ses.getRoleid());
        }
        return 0L;
    }
    
    public static int increateRoleHp(final int roleid, int v) {
        final UserRole user = loadUserRole(roleid);
        if (user != null) {
            final int maxhp = getMaxHp(roleid, user.getRoletype(), user.getLvl(), user.getHp_p() + getRoleArmingHp_p(roleid));
            if (user.getHp() + v > maxhp) {
                v = maxhp - user.getHp();
            }
            if (v > 0) {
                RoleDAO.in_DesCreateRoleAtt(roleid, v, "update xiyou_user_role set hp = hp + ? where id = ?");
                reloadUserRole(roleid);
            }
        }
        return v;
    }
    
    public static int increateRoleMp(final int roleid, int v) {
        final UserRole user = loadUserRole(roleid);
        if (user != null) {
            final int maxmp = getMaxMp(roleid, user.getRoletype(), user.getLvl(), user.getMp_p() + getRoleArmingMp_p(roleid));
            if (user.getMp() + v > maxmp) {
                v = maxmp - user.getMp();
            }
            if (v > 0) {
                RoleDAO.in_DesCreateRoleAtt(roleid, v, "update xiyou_user_role set mp = mp + ? where id = ?");
                reloadUserRole(roleid);
            }
        }
        return v;
    }
    
    public static int increateRoleHonour(final int roleid, final int v) {
        final UserRole user = loadUserRole(roleid);
        if (user != null) {
            RoleDAO.in_DesCreateRoleAtt(roleid, v, "update xiyou_user_role set honour = honour + ? where id = ?");
            reloadUserRole(roleid);
        }
        return v;
    }
    
    public static boolean descreateRoleMp(final int roleid, final int v) {
        return RoleDAO.in_DesCreateRoleAtt(roleid, v, "update xiyou_user_role set mp = mp - ? where id = ?");
    }
    
    public static boolean increateRoleWeight(final int roleid, final int v) {
        return RoleDAO.in_DesCreateRoleAtt(roleid, v, "update xiyou_user_role set weight = weight + ? where id = ?");
    }
    
    public static boolean descreateRoleWeight(final int roleid, final int v) {
        return RoleDAO.in_DesCreateRoleAtt(roleid, v, "update xiyou_user_role set weight = weight - ? where id = ?");
    }
    
    public static boolean roleUpLvl(final int user_id, final int hp, final int itf, final int xp, final int grade, final int inc_attpoint) {
        return RoleDAO.upGrade(user_id, hp, itf, xp, grade, inc_attpoint);
    }
    
    public static boolean setRoleHp(final int userid, final int value) {
        return RoleDAO.updateRoleAtt(userid, value, RoleDAO.UPDATE_USER_HP);
    }
    
    public static boolean setRolePKFlag(final int userid, final int value) {
        return RoleDAO.updateRoleAtt(userid, value, RoleDAO.SET_USER_PK_FLAG);
    }
    
    public static boolean setRoleMp(final int userid, final int value) {
        return RoleDAO.updateRoleAtt(userid, value, RoleDAO.UPDATE_USER_MP);
    }
    
    public static boolean increateRoleExp(final int userid, final int value) {
        final UserRole ur = RoleDAO.getUserRole(userid);
        if (ur != null) {
            final int zztimes = getTransformTimes(ur.getRoletype());
            if (SanGuoUtil.TRANSFORM_TQ && ur.getLvl() >= getPlayerLvlLimit(userid, ur.getRoletype()) && value > 0) {
                if (TransformDAO.ifUserTransformTQ(userid, zztimes, 2)) {
                    TransformLogic.addTransformTQExp(userid, ur.getRoletype(), value);
                }
                return true;
            }
        }
        return RoleDAO.updateRoleAtt(userid, value, "update xiyou_user_role set exp = exp + ? where id = ?");
    }
    
    public static boolean increateRoleKillNum(final int userid, final int value) {
        return RoleDAO.updateRoleAtt(userid, value, RoleDAO.INCREATE_USER_SKILL_NUM);
    }
    
    public static boolean increateRoleHyd(final int userid, final int value) {
        return RoleDAO.updateRoleAtt(userid, value, "update xiyou_user_role set hyd = hyd + ? where id = ? and hyd<100 ");
    }
    
    public static boolean setRoleHyd(final int userid, final int value) {
        return RoleDAO.updateRoleAtt(userid, value, "update xiyou_user_role set hyd = ? where id = ? ");
    }
    
    public static boolean setRoleEXp(final int userid, final int value) {
        return RoleDAO.updateRoleAtt(userid, value, RoleDAO.UPDATE_USER_EXP);
    }
    
    public static boolean setRoleLvl(final int userid, final int value) {
        return RoleDAO.updateRoleAtt(userid, value, RoleDAO.UPDATE_USER_LVL);
    }
    
    public static boolean updatePayCount(final int role_id, final int p_count) {
        reloadUserRole(role_id);
        return RoleDAO.updatePayCount(role_id, p_count);
    }
    
    public static boolean playerDegrade(final String sid, final int fightRoleid) {
        final Session ses = Session.getSession(sid);
        return ses != null && ses.getRoleid() == fightRoleid && playerDegrade(sid);
    }
    
    public static synchronized boolean playerDegrade(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                final int lvl = SanGuoLogic.getLvlByCurExp(getExp(sid));
                if (lvl < getLvl(sid)) {
                    RoleLogic.insertUpgradeLogs(ses.getRoleid(), getLvl(sid), getExp(sid), lvl, 2, 0, 0);
                    setRoleCacheLvl(sid, lvl);
                    ChatLogic.addSystemMessage(ses.getRoleid(), "由于您当前等级经验不足以完成本次克扣经验，您将降低一级");
                    RoleLogic.playerUpLvl(ses.getRoleid(), getAttPoint(sid), getMaxMp(sid), getMaxHp(sid), getInitAp_p(sid), getInitSp_p(sid), getInitHp_p(sid), getInitMp_p(sid), getLvl(sid), getExp(sid), 0);
                    return true;
                }
            }
        }
        return false;
    }
    
    public static boolean playerUpgrade(final String sid, final int fightRoleid) {
        final Session ses = Session.getSession(sid);
        return ses != null && ses.getRoleid() == fightRoleid && playerUpgrade(sid);
    }
    
    public static int getPlayerLvlLimit(final int roleid, final int roletype) {
        if (SanGuoUtil.TRANSFORM_TQ) {
            if (roletype < 10) {
                return SanGuoUtil.ROLE_LVL_LIMIT;
            }
            if (roletype < 100) {
                if (TransformDAO.ifUserTransformTQ(roleid, 1, 2)) {
                    return 109;
                }
                return 120;
            }
            else if (roletype < 1000) {
                if (TransformDAO.ifUserTransformTQ(roleid, 2, 2)) {
                    return 129;
                }
                return 140;
            }
            else {
                if (roletype >= 10000) {
                    return 100;
                }
                if (TransformDAO.ifUserTransformTQ(roleid, 3, 2)) {
                    return 149;
                }
                return 160;
            }
        }
        else {
            if (roletype < 10) {
                return SanGuoUtil.ROLE_LVL_LIMIT;
            }
            if (roletype < 100) {
                return 120;
            }
            if (roletype < 1000) {
                return 140;
            }
            if (roletype < 10000) {
                return 160;
            }
            return 100;
        }
    }
    
    public static int getFJLvlLimit(final int roletype) {
        if (roletype < 10) {
            return 100;
        }
        if (roletype < 100) {
            return 120;
        }
        if (roletype < 1000) {
            return 140;
        }
        if (roletype < 10000) {
            return 120;
        }
        return 100;
    }
    
    public static UserRole saveuserlvlup(final String sid) {
        final UserRole user = new UserRole();
        final int level = getLvl(sid);
        final int maxhp = getMaxHp(sid);
        final int maxmp = getMaxMp(sid);
        final int maxweight = getMaxWeight(sid);
        final int ap = getAp(sid);
        final int df = getDf(sid);
        final int sp = getSp(sid);
        user.setLvl(level);
        user.setMax_hp(maxhp);
        user.setMax_mp(maxmp);
        user.setMax_weight(maxweight);
        user.setAp(ap);
        user.setDf(df);
        user.setSp(sp);
        return user;
    }
    
    public static synchronized boolean playerUpgrade(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            SiteLogic.updateSiteUserXyState(ses.getRoleid(), getX(ses.getSid()), getY(ses.getSid()), 5);
            final UserManager cache = getUserManagerCache(sid);
            final UserRole user1 = saveuserlvlup(sid);
            ses.setAttribute("user_lvlup", (Object)user1);
            if (cache != null && cache.getUserRole() != null) {
                boolean sendtongtianfu = false;
                final int lvl = SanGuoLogic.getLvlByCurExp(getExp(sid));
                int getPointNum = 0;
                if (getLvl(sid) == getPlayerLvlLimit(ses.getRoleid(), getRoleType(sid))) {
                    if (checkUpLvlLimit()) {
                        return playerUpgrade(sid);
                    }
                    final int exp_for_limit_lvl = SanGuoLogic.getNextLvlNeedExpCount(getLvl(sid) - 1) + 50;
                    setCacheExp(sid, exp_for_limit_lvl);
                }
                else if (getLvl(sid) <= getPlayerLvlLimit(ses.getRoleid(), getRoleType(sid)) && lvl > getLvl(sid)) {
                    if (lvl >= 3 && lvl <= 6 && isMobilePlayer(sid)) {
                        SanGuoUtil.playerUpgrade_spec_oper(ses, 3);
                    }
                    if (ses.getCid() == 350) {
                        if (lvl >= 30) {
                            if (!RoleLogic.playerAlreadyUpgradeLvl(ses.getRoleid(), 20)) {
                                SanGuoUtil.playerUpgrade_spec_oper(ses, 4);
                            }
                            if (!RoleLogic.playerAlreadyUpgradeLvl(ses.getRoleid(), 30)) {
                                SanGuoUtil.playerUpgrade_spec_oper(ses, 5);
                            }
                        }
                        else if (lvl >= 20 && !RoleLogic.playerAlreadyUpgradeLvl(ses.getRoleid(), 20)) {
                            SanGuoUtil.playerUpgrade_spec_oper(ses, 4);
                        }
                    }
                    String name = "";
                    try {
                        name = ses.getUserRole().getName();
                    }
                    catch (Exception ex) {}
                    final boolean alreadyUpgradeLvl = RoleLogic.playerAlreadyUpgradeLvl(ses.getRoleid(), lvl);
                    getPointNum = RoleLogic.getRoleUpLvlAttpoint(cache.getRoleId(), lvl * 8);
                    RoleLogic.insertUpgradeLogs(ses.getRoleid(), getLvl(sid), getExp(sid), lvl, 1, Math.abs(getPointNum), alreadyUpgradeLvl ? 1 : 0);
                    setRoleCacheLvl(sid, lvl);
                    int money = 0;
                    String str = "";
                    if (!alreadyUpgradeLvl) {
                        money = Formulary.getUplLvlJlMoney(getLvl(sid));
                        if (getSex(sid) == 0) {
                            money = SanGuoUtil.floatToint(money * 1.2f);
                        }
                    }
                    else {
                        sendtongtianfu = true;
                    }
                    if (getPointNum < 0) {
                        getPointNum = Math.abs(getPointNum);
                        setCacheAp_p(sid, getInitAp_p(sid) + getPointNum / 8);
                        setCacheHp_p(sid, getInitHp_p(sid) + getPointNum / 8);
                        setCacheMp_p(sid, getInitMp_p(sid) + getPointNum / 8);
                        setCacheSp_p(sid, getInitSp_p(sid) + getPointNum / 8);
                        if (lvl < 15) {
                            setCacheAp_p(sid, getInitAp_p(sid) + getPointNum / 8 * 2);
                            setCacheHp_p(sid, getInitHp_p(sid) + getPointNum / 8 * 2);
                            if (lvl == 2 && getAttPoint(sid) == 4) {
                                setCacheAp_p(sid, getInitAp_p(sid) + 2);
                                setCacheHp_p(sid, getInitHp_p(sid) + 2);
                                setCacheAttPoint(sid, 0);
                            }
                        }
                        else {
                            setCacheAttPoint(sid, getAttPoint(sid) + getPointNum / 2);
                        }
                        if (lvl == 15) {
                            getPointNum = 52;
                            setCacheAp_p(sid, 15);
                            setCacheHp_p(sid, 15);
                            setCacheMp_p(sid, 15);
                            setCacheSp_p(sid, 15);
                            setCacheAttPoint(sid, 60);
                        }
                        final int hp = getMaxHp(sid);
                        final int mp = getMaxMp(sid);
                        setCacheHp(sid, hp);
                        setCacheMp(sid, mp);
                        RoleLogic.playerUpLvl(ses.getRoleid(), getAttPoint(sid), mp, hp, getInitAp_p(sid), getInitSp_p(sid), getInitHp_p(sid), getInitMp_p(sid), getLvl(sid), getExp(sid), 0);
                        str = "恭喜您升到" + getLvl(sid) + "级!";
                        final UserRole user2 = saveuserlvlup(sid);
                        ses.setAttribute("user_lvlup2", (Object)user2);
                        ses.setAttribute("send17", (Object)1);
                        ses.setAttribute("sns_push", (Object)new Long(System.currentTimeMillis()));
                        if (lvl == 15) {
                            ses.removeAttribute("user_lvlup2");
                            ses.removeAttribute("user_lvlup");
                        }
                        if (lvl >= 10 && lvl <= 100 && lvl % 5 == 0) {
                            AccomplishmentLogic.updateAccomplishment(ses.getRoleid(), 28, 0, lvl);
                        }
                    }
                    else if (getPointNum == 0) {
                        RoleLogic.playerUpLvl(ses.getRoleid(), getLvl(sid), getExp(sid), money);
                    }
                    else {
                        RoleLogic.playerUpLvl(ses.getRoleid(), getAttPoint(sid), getMaxMp(sid), getMaxHp(sid), getInitAp_p(sid), getInitSp_p(sid), getInitHp_p(sid), getInitMp_p(sid), getLvl(sid), getExp(sid), 0);
                        str = "恭喜您升到" + getLvl(sid) + "级!";
                    }
                    if (money > 0) {
                        if (lvl > 10) {
                            str = String.valueOf(str) + "获得" + money + "银两奖励.";
                        }
                        if (lvl >= 50) {
                            TempLogic.userAddMoney(ses.getRoleid(), money, 71, 0, 0);
                        }
                        else {
                            BdSilverLogic.userAddBdSliver(ses.getRoleid(), money, 71, 0, 0);
                        }
                        if (lvl >= 5 && lvl <= 50) {
                            final int lvlrate_y = TitleLogic.getRateByLvl(lvl - 1);
                            final int lvlrate = TitleLogic.getRateByLvl(lvl);
                            final int upRate = lvlrate_y - lvlrate;
                            if (upRate > 0) {
                                str = String.valueOf(str) + "您本次升级在高手榜的排行提升" + upRate + "名,进展神速,继续奋战必成明日之星!";
                            }
                        }
                        if (lvl > 10) {
                            ChatLogic.addSystemMessage(ses.getRoleid(), str);
                        }
                        TempLogic.clearUserMoneyFS(ses.getRoleid());
                    }
                    final int userid = Tools.getInt(ses.getUserBean().getMerchant_user());
                    if (userid > 0) {
                        SynHandler.addUpGradeAct(userid, ses.getRoleid(), getLvl(ses.getSid()), getRoleType(ses.getSid()), getUserName(ses.getSid()));
                    }
                    final int p_role = 0;
                    switch (getLvl(sid)) {
                        case 15: {
                            if (!isFight(ses.getSid()) && getPointNum > 0) {
                                final String nestr = "您15级之前由系统分配的属性点已经全部重置，请到菜单个人状态里点击属性点分配";
                                UserHeadInfo.addSendInfo_Type2(ses.getRoleid(), nestr, "确定", 720, 0, 0, 0, 0, 0);
                                break;
                            }
                            break;
                        }
                        case 20: {
                            ChatLogic.addSystemMessage(ses.getRoleid(), "恭喜您到达20级,可以设置2名仙宠参战了,可以再多收一个徒弟了,可以找异性玩家结婚了,可以进行PK战了!");
                            if (!sendtongtianfu) {
                                UserHeadInfo.addSendInfo_Type1(ses.getRoleid(), "恭喜您达到20，赠送您一个通天符，使用此符可传送至离恨天免费修炼金丹一颗");
                                Goods_Logic.userAddGoods(ses.getRoleid(), 384, 1, 4);
                                break;
                            }
                            break;
                        }
                        case 30: {
                            if (p_role > 0 && !alreadyUpgradeLvl) {
                                TempLogic.userAddMoney(p_role, 100000, 59, 0, 0);
                                ChatLogic.addPrivateChat(1000, "系统", p_role, "", Util.filterString("您推广的玩家" + getRoleName(sid) + "(ID:" + ses.getRoleid() + ")升到30级,您获得奖励10万银."));
                                updatePayCount(ses.getRoleid(), 0);
                            }
                            ChatLogic.addSystemMessage(ses.getRoleid(), "恭喜您到达30级,可以将原来的技能升级为3级了,可以成立教派,做一教之主了!");
                            try {
                                if (FunctionSettingLogic.getHDStateFromMaster(84) && HDLogic.getCJRoleInfoByRoleid(ses.getRoleid())) {
                                    ChatLogic.addSystemMessage(ses.getRoleid(), "您已经升到30级了，赶快使用[十元充值卡]物品申请领取10元话费吧，过期作废哦！");
                                }
                            }
                            catch (Exception e) {
                                e.printStackTrace();
                            }
                            break;
                        }
                        case 40: {
                            if (p_role > 0 && !alreadyUpgradeLvl) {
                                ExtendLogic.add_Extend_Acc_Gold(p_role, ses.getRoleid(), 100, 40);
                                updatePayCount(ses.getRoleid(), 0);
                            }
                            BdSilverDAO.updateUserBySwitch(ses.getRoleid(), 1);
                            cache.getUserRole().setBs_switch(1);
                            ChatLogic.addSystemMessage(ses.getRoleid(), "恭喜您到达40级,可以设置3个仙宠参战了!");
                            break;
                        }
                        case 50: {
                            if (p_role > 0 && !alreadyUpgradeLvl) {
                                ExtendLogic.add_Extend_Acc_Gold(p_role, ses.getRoleid(), 150, 50);
                                updatePayCount(ses.getRoleid(), 0);
                            }
                            BdSilverDAO.updateUserBySwitch(ses.getRoleid(), 0);
                            cache.getUserRole().setBs_switch(0);
                            ChatLogic.addSystemMessage(ses.getRoleid(), "恭喜您到达50级,可以将原来的技能升级为4级了!");
                            break;
                        }
                        case 60: {
                            if (p_role > 0 && !alreadyUpgradeLvl) {
                                ExtendLogic.add_Extend_Acc_Gold(p_role, ses.getRoleid(), 150, 60);
                                updatePayCount(ses.getRoleid(), 0);
                                break;
                            }
                            break;
                        }
                        case 70: {
                            if (p_role > 0 && !alreadyUpgradeLvl) {
                                ExtendLogic.add_Extend_Acc_Gold(p_role, ses.getRoleid(), 200, 70);
                                updatePayCount(ses.getRoleid(), 0);
                                break;
                            }
                            break;
                        }
                        case 80: {
                            if (p_role > 0 && !alreadyUpgradeLvl) {
                                ExtendLogic.add_Extend_Acc_Gold(p_role, ses.getRoleid(), 200, 80);
                                break;
                            }
                            break;
                        }
                        case 90: {
                            if (p_role > 0 && !alreadyUpgradeLvl) {
                                ExtendLogic.add_Extend_Acc_Gold(p_role, ses.getRoleid(), 200, 90);
                                break;
                            }
                            break;
                        }
                    }
                    if (getLvl(sid) == SanGuoUtil.ROLE_LVL_LIMIT && !SanGuoUtil.hasZhuan && SanGuoUtil.ROLE_LVL_LIMIT < SanGuoUtil.ROLE_SET_LVL_LIMIT) {
                        ChatLogic.addSystemMessage(ses.getRoleid(), "您已经达到目前一等玄仙玩家封顶级别,继续修炼无法获得经验值,需要一等玄仙玩家达到20名时才能开启更高级别上限.");
                    }
                    if (getLvl(sid) >= 50) {
                        final UserRole ur = getUserManagerCache(sid).getUserRole();
                        SchoolLogic.do_cs_up_MT(ur);
                        SchoolDAO.del_TIE(ses.getRoleid(), 0);
                        SchoolDAO.del_RP_By_RpUSER(ses.getRoleid(), 1);
                        SchoolLogic.clearBufByUser(ses.getRoleid(), 0);
                        SchoolLogic.clearBufByUser(ses.getRoleid(), 1);
                        SchoolLogic.clearUserTeacherBuf(ses.getRoleid());
                        SchoolLogic.clearTeacherUserBuf(ses.getRoleid());
                        SchoolLogic.clearRPBuf(ses.getRoleid(), 1);
                    }
                    if (!alreadyUpgradeLvl) {
                        final int shiFuID = SchoolLogic.getUserTeacher(ses.getRoleid());
                        if (shiFuID > 0) {
                            final UserRole sf_user = loadUserRole(shiFuID);
                            if (sf_user != null) {
                                do_st_jl(ses.getRoleid(), getRoleName(sid), getLvl(sid), sf_user, money);
                                if (getLvl(sid) >= 50 && getLvl(sid) < sf_user.getLvl() + ((sf_user.getRoletype() > 10) ? 120 : 0)) {
                                    final UserRole ur2 = getUserManagerCache(sid).getUserRole();
                                    SchoolLogic.do_cs_up_MT(ur2);
                                    SchoolDAO.del_TIE(ses.getRoleid(), 0);
                                    SchoolDAO.del_RP_By_RpUSER(ses.getRoleid(), 1);
                                    SchoolLogic.clearBufByUser(ses.getRoleid(), 0);
                                    SchoolLogic.clearBufByUser(ses.getRoleid(), 1);
                                    SchoolLogic.clearUserTeacherBuf(ses.getRoleid());
                                    SchoolLogic.clearTeacherUserBuf(ses.getRoleid());
                                    SchoolLogic.clearRPBuf(ses.getRoleid(), 1);
                                }
                                else if (getLvl(sid) >= sf_user.getLvl() + ((sf_user.getRoletype() > 10) ? 120 : 0)) {
                                    SchoolLogic.do_cs(ses.getRoleid());
                                    SchoolDAO.del_TIE(ses.getRoleid(), 0);
                                    SchoolDAO.del_RP_By_RpUSER(ses.getRoleid(), 1);
                                    SchoolLogic.clearBufByUser(ses.getRoleid(), 0);
                                    SchoolLogic.clearBufByUser(ses.getRoleid(), 1);
                                    SchoolLogic.clearUserTeacherBuf(ses.getRoleid());
                                    SchoolLogic.clearTeacherUserBuf(ses.getRoleid());
                                    SchoolLogic.clearRPBuf(ses.getRoleid(), 1);
                                }
                            }
                        }
                    }
                    try {
                        updateDistinction(cache.getUserRole());
                    }
                    catch (Exception e) {
                        e.printStackTrace();
                    }
                    RoleLogic.clearMaxUpgradeLvlBuf(ses.getRoleid());
                    if (SanGuoUtil.has_SEND_FEED) {
                        final int feed_lvl = getLvl(sid);
                        if (feed_lvl > 30) {
                            long skyid = 0L;
                            try {
                                skyid = Long.parseLong(RoleDAO.getMerchantUserByRoleid(ses.getRoleid()));
                            }
                            catch (Exception e2) {
                                e2.printStackTrace();
                            }
                            SkyFEED_Logic.addUserFeed(skyid, 6, "${fromSkyid}在${appName}中成功升至" + feed_lvl + "级.");
                        }
                    }
                    updateRolePower(ses);
                    return true;
                }
            }
        }
        return false;
    }
    
    public static int do_st_jl(final int roleid, final String name, final int lvl, final UserRole t_ur, final int money) {
        if (SchoolDAO.is_today_BS(t_ur.getId(), roleid)) {
            return 0;
        }
        final int count = SchoolDAO.selectRoleGetTDTLZPrizecount(t_ur.getId());
        if (count >= 5) {
            return 0;
        }
        if (lvl >= 10 && lvl <= 50) {
            if (!SchoolDAO.updateRoleGetTDTLZPrizeCount(t_ur.getId())) {
                return 0;
            }
            final int r = add_role_sinew(t_ur, lvl);
            if (r > 0) {
                final Session t_ses = Session.getSession(t_ur.getId());
                if (t_ses != null) {
                    final UserRole t_ur2 = getUserManagerCache(t_ses.getSid()).getUserRole();
                    t_ur2.setSinew(t_ur2.getSinew() + r);
                }
                ChatLogic.addPrivateChat(1000, "系统消息", t_ur.getId(), t_ur.getName(), "徒弟[" + name + "]升级,你获得" + r + "点体力值.");
            }
        }
        if (lvl >= 30 && lvl <= 100) {
            TempLogic.userAddMoney(t_ur.getId(), money, 39, 0, 0);
            if (lvl > 50) {
                ChatLogic.addPrivateChat(1000, "系统消息", t_ur.getId(), t_ur.getName(), Util.filterString("门人[" + name + "]升级,你获得" + money + "银两奖励."));
            }
            else {
                ChatLogic.addPrivateChat(1000, "系统消息", t_ur.getId(), t_ur.getName(), Util.filterString("徒弟[" + name + "]升级,你获得" + money + "银两奖励."));
            }
        }
        return 1;
    }
    
    public static synchronized boolean playerUpgradeOffline(final int roleid) {
        final UserRole ur = loadUserRole(roleid);
        if (ur != null) {
            final int lvl = SanGuoLogic.getLvlByCurExp(ur.getExp());
            if (ur.getLvl() == getPlayerLvlLimit(roleid, ur.getRoletype())) {
                if (checkUpLvlLimit()) {
                    return playerUpgradeOffline(roleid);
                }
            }
            else if (ur.getLvl() <= getPlayerLvlLimit(roleid, ur.getRoletype()) && lvl > ur.getLvl()) {
                final boolean alreadyUpgradeLvl = RoleLogic.playerAlreadyUpgradeLvl(roleid, lvl);
                int getPointNum = RoleLogic.getRoleUpLvlAttpoint(roleid, lvl * 8);
                RoleLogic.insertUpgradeLogs(roleid, ur.getLvl(), ur.getExp(), lvl, 1, Math.abs(getPointNum), alreadyUpgradeLvl ? 1 : 0);
                int money = 0;
                if (!alreadyUpgradeLvl) {
                    if (getPointNum < 0) {
                        getPointNum = Math.abs(getPointNum);
                        final int hp = getMaxHp(roleid, ur.getRoletype(), lvl, ur.getHp_p() + getPointNum / 8);
                        final int mp = getMaxMp(roleid, ur.getRoletype(), lvl, ur.getMp_p() + getPointNum / 8);
                        money = Formulary.getUplLvlJlMoney(lvl);
                        if (ur.getSex() == 0) {
                            money = SanGuoUtil.floatToint(money * 1.5f);
                        }
                        RoleLogic.playerUpLvl(roleid, ur.getAttpoint() + getPointNum / 2, mp, hp, ur.getAp_p() + getPointNum / 8, ur.getSp_p() + getPointNum / 8, ur.getHp_p() + getPointNum / 8, ur.getMp_p() + getPointNum / 8, lvl, ur.getExp(), 0);
                        if (money > 0) {
                            String str = "恭喜您升到" + lvl + "级!获得" + money + "银两奖励.";
                            if (lvl >= 50) {
                                TempLogic.userAddMoney(roleid, money, 71, 0, 0);
                            }
                            else {
                                BdSilverLogic.userAddBdSliver(roleid, money, 71, 0, 0);
                            }
                            if (lvl >= 5 && lvl <= 50) {
                                final int lvlrate_y = TitleLogic.getRateByLvl(lvl - 1);
                                final int lvlrate = TitleLogic.getRateByLvl(lvl);
                                final int upRate = lvlrate_y - lvlrate;
                                if (upRate > 0) {
                                    str = String.valueOf(str) + "您本次升级在高手榜的排行提升" + upRate + "名,进展神速,继续奋战必成明日之星!";
                                }
                            }
                            ChatLogic.addSystemMessage(roleid, str);
                            TempLogic.clearUserMoneyFS(roleid);
                        }
                    }
                    else {
                        RoleLogic.playerUpLvl(roleid, ur.getAttpoint(), getMaxMp(roleid, ur.getRoletype(), lvl, ur.getMp_p()), getMaxHp(roleid, ur.getRoletype(), lvl, ur.getHp_p()), ur.getAp_p(), ur.getSp_p(), ur.getHp_p(), ur.getMp_p(), lvl, ur.getExp(), 0);
                    }
                }
                else {
                    RoleLogic.playerUpLvl(roleid, ur.getAttpoint(), getMaxMp(roleid, ur.getRoletype(), lvl, ur.getMp_p()), getMaxHp(roleid, ur.getRoletype(), lvl, ur.getHp_p()), ur.getAp_p(), ur.getSp_p(), ur.getHp_p(), ur.getMp_p(), lvl, ur.getExp(), 0);
                }
                final int p_role = ur.getP_role_id();
                if (lvl >= 30 && p_role > 0 && ExtendLogic.getExtendByUserID(ur.getUserid()) != null) {
                    ExtendLogic.delExtendForLvlUp(ur.getId(), ur.getP_role_id());
                }
                switch (lvl) {
                    case 10: {
                        ChatLogic.addSystemMessage(roleid, "恭喜您达到10级,您可以获得新称号了,可以收徒弟了,可以学习新技能了,可以找好朋友结拜了!");
                    }
                    case 20: {
                        ChatLogic.addSystemMessage(roleid, "恭喜您到达20级,您可以获得新称号了,可以设置2名仙宠参战了,可以再多收一个徒弟了,可以找异性玩家结婚了,可以进行PK战了!");
                        break;
                    }
                    case 30: {
                        if (p_role > 0 && !alreadyUpgradeLvl) {
                            TempLogic.userAddMoney(p_role, 100000, 59, 0, 0);
                            ChatLogic.addPrivateChat(1000, "系统", p_role, "", Util.filterString("您推广的玩家" + ur.getName() + "(ID:" + roleid + ")升到30级,您获得奖励10万银."));
                            updatePayCount(roleid, 0);
                        }
                        ChatLogic.addSystemMessage(roleid, "恭喜您到达30级,您可以获得新称号了,可以将原来的技能升级了,可以成立教派,做一教之主了!");
                        try {
                            if (FunctionSettingLogic.getHDStateFromMaster(84) && HDLogic.getCJRoleInfoByRoleid(roleid)) {
                                ChatLogic.addSystemMessage(roleid, "您已经升到30级了，赶快使用[十元充值卡]物品申请领取10元话费吧，过期作废哦！");
                            }
                        }
                        catch (Exception e) {
                            e.printStackTrace();
                        }
                        break;
                    }
                    case 40: {
                        if (p_role > 0 && !alreadyUpgradeLvl) {
                            ExtendLogic.add_Extend_Acc_Gold(p_role, roleid, 100, 40);
                        }
                        BdSilverDAO.updateUserBySwitch(roleid, 1);
                        ChatLogic.addSystemMessage(roleid, "恭喜您到达40级,您可以获得新称号了,可以设置3个仙宠参战了!");
                        break;
                    }
                    case 50: {
                        if (p_role > 0 && !alreadyUpgradeLvl) {
                            ExtendLogic.add_Extend_Acc_Gold(p_role, roleid, 150, 50);
                        }
                        BdSilverDAO.updateUserBySwitch(roleid, 0);
                        BdSilverLogic.userAddBdSliver(roleid, -BdSilverLogic.getUserBinDingMoney(roleid), 200, 0, 0);
                        ChatLogic.addSystemMessage(roleid, "恭喜您到达50级,您可以获得新称号了,可以将原来的技能升级为4级技能了!");
                        break;
                    }
                    case 60: {
                        if (p_role > 0 && !alreadyUpgradeLvl) {
                            ExtendLogic.add_Extend_Acc_Gold(p_role, roleid, 150, 60);
                            break;
                        }
                        break;
                    }
                    case 70: {
                        if (p_role > 0 && !alreadyUpgradeLvl) {
                            ExtendLogic.add_Extend_Acc_Gold(p_role, roleid, 200, 70);
                            break;
                        }
                        break;
                    }
                    case 80: {
                        if (p_role > 0 && !alreadyUpgradeLvl) {
                            ExtendLogic.add_Extend_Acc_Gold(p_role, roleid, 200, 80);
                            break;
                        }
                        break;
                    }
                    case 90: {
                        if (p_role > 0 && !alreadyUpgradeLvl) {
                            ExtendLogic.add_Extend_Acc_Gold(p_role, roleid, 200, 90);
                            break;
                        }
                        break;
                    }
                }
                if (lvl == SanGuoUtil.ROLE_LVL_LIMIT && !SanGuoUtil.hasZhuan && SanGuoUtil.ROLE_LVL_LIMIT < SanGuoUtil.ROLE_SET_LVL_LIMIT) {
                    ChatLogic.addSystemMessage(roleid, "您已经达到目前一等玄仙玩家封顶级别,继续修炼无法获得经验值,需要一等玄仙玩家达到20名时才能开启更高级别上限.");
                }
                if (!alreadyUpgradeLvl) {
                    final int shiFuID = SchoolLogic.getUserTeacher(roleid);
                    if (shiFuID > 0) {
                        final UserRole sf_user = loadUserRole(shiFuID);
                        if (sf_user != null) {
                            final String s_name = ur.getName();
                            do_st_jl(roleid, s_name, lvl, sf_user, money);
                            if (ur.getLvl() >= 50 && ur.getLvl() < sf_user.getLvl() + ((sf_user.getRoletype() > 10) ? 120 : 0)) {
                                SchoolLogic.do_cs_up_MT(ur);
                                SchoolDAO.del_TIE(ur.getId(), 0);
                                SchoolDAO.del_RP_By_RpUSER(ur.getId(), 1);
                            }
                            else if (ur.getLvl() >= sf_user.getLvl() + ((sf_user.getRoletype() > 10) ? 120 : 0)) {
                                SchoolLogic.do_cs(roleid);
                                SchoolDAO.del_TIE(ur.getId(), 0);
                                SchoolDAO.del_RP_By_RpUSER(ur.getId(), 1);
                            }
                        }
                    }
                }
                try {
                    updateDistinction(loadUserRole(roleid));
                }
                catch (Exception e) {
                    e.printStackTrace();
                }
                RoleLogic.clearMaxUpgradeLvlBuf(ur.getId());
                if (SanGuoUtil.has_SEND_FEED && lvl > 30) {
                    long skyid = 0L;
                    try {
                        skyid = Long.parseLong(RoleDAO.getMerchantUserByRoleid(roleid));
                    }
                    catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    SkyFEED_Logic.addUserFeed(skyid, 6, "${fromSkyid}在${appName}中成功升至" + lvl + "级.");
                }
                return true;
            }
        }
        return false;
    }
    
    public static int getSceneShowNum(final String sid) {
        final Session ses = Session.getSession(sid);
        return 10;
    }
    
    public static boolean checkUpLvlLimit() {
        boolean rtn = false;
        if (SanGuoUtil.hasZhuan || SanGuoUtil.ROLE_LVL_LIMIT >= SanGuoUtil.ROLE_SET_LVL_LIMIT) {
            return false;
        }
        int max_lvl = 0;
        ArrayList<UserRole> list = null;
        final ArrayList<UserRole> tmp_list = new ArrayList<UserRole>();
        int c = 0;
        list = TitleLogic.getUserRateList(1);
        for (int i = 0; i < list.size() && c < 40; ++i) {
            final UserRole bean = list.get(i);
            if (bean != null && bean.getLvl() >= SanGuoUtil.ROLE_LVL_LIMIT - 9) {
                if (bean.getLvl() == SanGuoUtil.ROLE_LVL_LIMIT) {
                    tmp_list.add(bean);
                }
                ++c;
                if (max_lvl < bean.getLvl()) {
                    max_lvl = bean.getLvl();
                }
            }
        }
        if (c >= 10) {
            SanGuoUtil.ROLE_LVL_LIMIT += 10;
            if (SanGuoUtil.ROLE_LVL_LIMIT > SanGuoUtil.ROLE_SET_LVL_LIMIT) {
                SanGuoUtil.ROLE_LVL_LIMIT = SanGuoUtil.ROLE_SET_LVL_LIMIT;
            }
            FunctionSettingLogic.changeFunctionState(SanGuoUtil.ROLE_LVL_LIMIT, 11);
            for (int i = 0; i < tmp_list.size(); ++i) {
                final UserRole bean = list.get(i);
                ChatLogic.addSystemMessage(bean.getId(), "恭喜您已经打开级别上限,现在修炼可以继续提高级别了!");
            }
            rtn = true;
        }
        if (max_lvl > SanGuoUtil.ROLE_LVL_LIMIT + 10) {
            SanGuoUtil.ROLE_LVL_LIMIT = (max_lvl / 10 + 1) * 10;
            if (SanGuoUtil.ROLE_LVL_LIMIT > SanGuoUtil.ROLE_SET_LVL_LIMIT) {
                SanGuoUtil.ROLE_LVL_LIMIT = SanGuoUtil.ROLE_SET_LVL_LIMIT;
            }
            FunctionSettingLogic.changeFunctionState(SanGuoUtil.ROLE_LVL_LIMIT, 11);
        }
        return rtn;
    }
    
    public static ArrayList<MyArming> getMyBagArmingList(final int user_id, final int begin, final int lenght) {
        ArrayList<MyArming> list = null;
        final String key = "SGgetMyBagArmingList|" + user_id + "|" + begin + "|" + lenght;
        if ((list = (ArrayList<MyArming>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<MyArming>)SanGuoDAO.getMyBagArmingList(user_id, begin, lenght);
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static ArrayList<MyGoodsBean> getMyGoodsList(final int user_id, final int begin, final int length) {
        ArrayList<MyGoodsBean> list = null;
        final String key = "SGgetMyGoodsList|" + user_id + "|" + begin + "|" + length;
        if ((list = (ArrayList<MyGoodsBean>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<MyGoodsBean>)SanGuoDAO.getMyGoodsList(user_id, begin, length);
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static void terminateMyGoodsache(final int roleid) {
        FluctuantCache.getInstance().terminateCacheObject("SGgetMyGoodsList|" + roleid + "|0|5");
        FluctuantCache.getInstance().terminateCacheObject("SGgetMyGoodsList|" + roleid + "|1|5");
        FluctuantCache.getInstance().terminateCacheObject("SGgetMyGoodsList|" + roleid + "|2|5");
        FluctuantCache.getInstance().terminateCacheObject("SGgetUserGridNum|" + roleid);
        FluctuantCache.getInstance().terminateCacheObject("SGgetUserAllGoods|" + roleid);
        FluctuantCache.getInstance().terminateCacheObject("SGgetUserAllArming|" + roleid);
    }
    
    public static void terminateUserTacticsListCache(final int roleid) {
        FluctuantCache.getInstance().terminateCacheObject("SGgetUserTacticList|" + roleid + "|0|5");
        FluctuantCache.getInstance().terminateCacheObject("SGgetUserTacticList|" + roleid + "|1|5");
        FluctuantCache.getInstance().terminateCacheObject("SGgetUserTacticList|" + roleid + "|2|5");
    }
    
    public static void terminateUserTacticsCache(final int id) {
        FluctuantCache.getInstance().terminateCacheObject("SGggetUserTactic|" + id);
    }
    
    public static int getRoleSilver(final int roleid) {
        return getRoleMoney(roleid);
    }
    
    public static int getRoleMoney(final int roleid) {
        return SanGuoDAO.getRoleSilver(roleid);
    }
    
    public static int getRoleGold(final int roleid) {
        return SanGuoDAO.getRoleGold(roleid);
    }
    
    public static boolean descreateRoleSilver(final int roleid, final int money) {
        return SanGuoDAO.descreateCoin(roleid, money, "update xiyou_user_role set silver = silver-? where id = ?");
    }
    
    public static boolean descreateRoleGold(final int roleid, final int money) {
        return SanGuoDAO.descreateCoin(roleid, money, "update xiyou_user_role set gold = gold-? where id = ?");
    }
    
    public static boolean increateRoleGold(final int roleid, final int money) {
        return SanGuoDAO.increateCoin(roleid, money, "update xiyou_user_role set gold = gold+? where id = ?");
    }
    
    public static boolean increateRoleSilver(final int roleid, final int money) {
        return SanGuoDAO.increateCoin(roleid, money, "update xiyou_user_role set silver = silver+? where id = ?");
    }
    
    public static ArmingIncAttValueTemp getUserArmingIncAttValue(final int roleid) {
        final ArmingIncAttValueTemp temp = new ArmingIncAttValueTemp();
        final User_Arming_Profile_Bean bean = ArmingLogic.getUserProfile(roleid);
        if (bean != null) {
            Arming_Bean arming = null;
            if (bean.getBody() > 0) {
                arming = ArmingLogic.getArmingBeanByID(bean.getBody(), roleid);
                if (arming != null) {
                    ArmingIncAttValue(arming, temp);
                }
            }
            if (bean.getFoot() > 0) {
                arming = ArmingLogic.getArmingBeanByID(bean.getFoot(), roleid);
                if (arming != null) {
                    ArmingIncAttValue(arming, temp);
                }
            }
            if (bean.getHead() > 0) {
                arming = ArmingLogic.getArmingBeanByID(bean.getHead(), roleid);
                if (arming != null) {
                    ArmingIncAttValue(arming, temp);
                }
            }
            if (bean.getLeft_hand() > 0) {
                arming = ArmingLogic.getArmingBeanByID(bean.getLeft_hand(), roleid);
                if (arming != null) {
                    ArmingIncAttValue(arming, temp);
                }
            }
            if (bean.getNeck() > 0) {
                arming = ArmingLogic.getArmingBeanByID(bean.getNeck(), roleid);
                if (arming != null) {
                    ArmingIncAttValue(arming, temp);
                }
            }
            if (bean.getRight_hand() > 0) {
                arming = ArmingLogic.getArmingBeanByID(bean.getRight_hand(), roleid);
                if (arming != null) {
                    ArmingIncAttValue(arming, temp);
                }
            }
            if (ArmingLogic.userArmingIsSuit(roleid) > 0) {
                arming = ArmingLogic.ArmingSuitEffect(ArmingLogic.userArmingIsSuit(roleid), roleid);
                if (arming != null) {
                    ArmingIncAttValue(arming, temp);
                }
            }
        }
        return temp;
    }
    
    public static void assignAttPoint(final String sid, final String act, final int type, final int point) {
        final Session ses = Session.getSession(sid);
        if (act != null && ses != null && !isFight(sid)) {
            AttPointTemp temp = null;
            if (act.equals("add")) {
                temp = (AttPointTemp)ses.getAttribute("attpointtemp");
                if (temp == null) {
                    temp = new AttPointTemp(getAttPoint(sid));
                    ses.setAttribute("attpointtemp", (Object)temp);
                }
                switch (type) {
                    case 1: {
                        temp.addHp_p(point);
                        break;
                    }
                    case 2: {
                        temp.addMp_p(point);
                        break;
                    }
                    case 3: {
                        temp.addAp_p(point);
                        break;
                    }
                    case 4: {
                        temp.addSp_p(point);
                        break;
                    }
                }
            }
            else if (act.equals("desc")) {
                if (point > 0 && point <= 3) {
                    temp = (AttPointTemp)ses.getAttribute("attpointtemp");
                    if (temp == null) {
                        temp = new AttPointTemp(getAttPoint(sid));
                        ses.setAttribute("attpointtemp", (Object)temp);
                    }
                    switch (type) {
                        case 1: {
                            temp.descHp_p(point);
                            break;
                        }
                        case 2: {
                            temp.descMp_p(point);
                            break;
                        }
                        case 3: {
                            temp.descAp_p(point);
                            break;
                        }
                        case 4: {
                            temp.descSp_p(point);
                            break;
                        }
                    }
                }
            }
            else if (act.equals("confirm")) {
                temp = (AttPointTemp)ses.removeAttribute("attpointtemp");
                if (temp != null && temp.getAssignP() <= loadUserRole(ses.getRoleid()).getAttpoint()) {
                    RoleLogic.insertPointLogs(ses.getRoleid(), getAttPoint(sid), loadUserRole(ses.getRoleid()).getAttpoint(), temp.getAssignP());
                    RoleLogic.addRoleAttPoint(ses.getRoleid(), temp.getAssignP(), temp.getAp_p(), temp.getSp_p(), temp.getHp_p(), temp.getMp_p());
                    ses.removeAttribute("attpointtemp");
                }
            }
            else if (act.equals("clear")) {
                ses.removeAttribute("attpointtemp");
            }
        }
    }
    
    public static void ArmingIncAttValue(final Arming_Bean bean, final ArmingIncAttValueTemp temp) {
        if (bean != null && temp != null) {
            if (bean.getSp() > 0) {
                temp.incSp(bean.getSp());
            }
            if (bean.getAp() > 0) {
                temp.incAp(bean.getAp());
            }
            if (bean.getDf() > 0) {
                temp.incDf(bean.getDf());
            }
            if (bean.getHp() > 0) {
                temp.incHp(bean.getHp());
            }
            if (bean.getMp() > 0) {
                temp.incMp(bean.getMp());
            }
            if (bean.getA_qx() > 0) {
                temp.incA_qx(bean.getA_qx());
            }
            if (bean.getA_jl() > 0) {
                temp.incA_jl(bean.getA_jl());
            }
            if (bean.getA_ll() > 0) {
                temp.incA_ll(bean.getA_ll());
            }
            if (bean.getA_mj() > 0) {
                temp.incA_mj(bean.getA_mj());
            }
            if (bean.getR_mz_f() > 0.0f) {
                temp.incR_mz(bean.getR_mz_f());
            }
            if (bean.getR_bj_f() > 0.0f) {
                temp.incR_bj(bean.getR_bj_f());
            }
            if (bean.getR_fj_f() > 0.0f) {
                temp.incR_fj(bean.getR_fj_f());
            }
            if (bean.getR_zm_f() > 0.0f) {
                temp.incR_zm(bean.getR_zm_f());
            }
            if (bean.getR_mf_f() > 0.0f) {
                temp.incR_mf(bean.getR_mf_f());
            }
            if (bean.getR_fz_f() > 0.0f) {
                temp.incR_fz(bean.getR_fz_f());
            }
            if (bean.getR_hb_f() > 0.0f) {
                temp.incR_hb(bean.getR_hb_f());
            }
            if (bean.getR_lj_f() > 0.0f) {
                temp.incR_lj(bean.getR_lj_f());
            }
            if (bean.getLj_count() > 0) {
                temp.incLj_count(bean.getLj_count());
            }
            if (bean.getWood() >= 0 && bean.getType() == 4) {
                temp.incWood(bean.getWood());
            }
            if (bean.getK_wl_f() > 0.0f) {
                temp.incK_wl(bean.getK_wl_f());
            }
            if (bean.getK_xi_f() > 0.0f) {
                temp.incK_xi(bean.getK_xi_f());
            }
            if (bean.getK_feng_f() > 0.0f) {
                temp.incK_feng(bean.getK_feng_f());
            }
            if (bean.getK_luan_f() > 0.0f) {
                temp.incK_luan(bean.getK_luan_f());
            }
            if (bean.getK_fa_f() > 0.0f) {
                temp.incK_fa(bean.getK_fa_f());
            }
            if (bean.getK_wei_f() > 0.0f) {
                temp.incK_wei(bean.getK_wei_f());
            }
            if (bean.getK_yao_f() > 0.0f) {
                temp.incK_yao(bean.getK_yao_f());
            }
            if (bean.getK_du_f() > 0.0f) {
                temp.incK_du(bean.getK_du_f());
            }
            if (bean.getK_ll() > 0) {
                temp.incK_ll(bean.getK_ll_f());
            }
            if (bean.getK_ss() > 0) {
                temp.incK_ss(bean.getK_ss_f());
            }
        }
    }
    
    public static void clearRoleCacheUserOffLine(final Session ses) {
        long time = (System.currentTimeMillis() - ses.getLastLogon()) / 60000L;
        if (time > 120L) {
            time = 120L;
        }
        final SiteUserInfo siteUserInfo = SiteLogic.userSiteInfo.get(ses.getRoleid());
        if (siteUserInfo != null) {
            SanGuoLogic.updateRolePostion(ses.getRoleid(), siteUserInfo.getX(), siteUserInfo.getY());
        }
        ArrayList<Integer> nlist = null;
        nlist = Mission.getNpcFLy();
        if (nlist != null && nlist.size() > 0) {
            for (final Integer id : nlist) {
                ses.removeAttribute(new StringBuilder().append(id).toString());
            }
        }
        RoleLogic.addUserActTime(ses.getRoleid(), (int)time);
        try {
            if (SanGuoUtil.getMerId() == 6) {
                final long skyid = RoleLogic.getMerchantUserByRoleid(ses.getRoleid());
                if (skyid > 0L && time > 0L) {
                    final int month = SanGuoUtil.MONTH + 1;
                    if (month >= 1 && month <= 12 && RoleDAO.updateSkyUserActTime(skyid, month, (int)time) <= 0) {
                        RoleDAO.addSkyUserActTime(skyid, month, (int)time);
                    }
                }
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        SiteLogic.userOfflineClear(ses.getRoleid());
        SiteLogic.removeUserWhere(ses.getRoleid());
        ses.removeAttribute("send17");
        ses.removeAttribute("pathhelp");
        SiteLogic.siteuser.remove(ses.getRoleid());
        SiteLogic.userwhere.remove(ses.getRoleid());
        final int userid = Tools.getInt(ses.getUserBean().getMerchant_user());
        if (userid > 0) {
            SynHandler.addLogout(userid, ses.getRoleid(), time, getLvl(ses.getSid()), getRoleType(ses.getSid()), getUserName(ses.getSid()), ses.getCid());
        }
        RoleLogic.setUserOffLine(ses.getUserId(), ses.getIp());
        final String lastActive = Util.formatTime(ses.getLastActive(), "yyyy-MM-dd HH:mm:ss");
        final String lastLogon = Util.formatTime(ses.getLastLogon(), "yyyy-MM-dd HH:mm:ss");
        RoleDAO.updateUserLastTime(ses.getUserId(), lastLogon, lastActive);
        final TeamSession team = TeamSession.getMyTeam(ses.getRoleid());
        if (team != null) {
            if (team.getCaptainId() == ses.getRoleid()) {
                TeamLogic.broadcastTeamMemberMess(team, "队长下线,队伍已解散!");
                final Enumeration e2 = team.getMembers();
                while (e2.hasMoreElements()) {
                    final TeamMember member = (TeamMember) e2.nextElement();
                    TeamSession.clearvalue("team|" + team.getCaptainId() + "|" + member.getId());
                    TeamLogic.clearchat("team|" + team.getCaptainId());
                }
                TeamSession.breakTeam(team.getKey());
            }
            else {
                final TeamMember m = team.getTeamMember(ses.getRoleid());
                if (m != null) {
                    TeamSession.clearvalue("team|" + team.getCaptainId() + "|" + ses.getRoleid());
                    TeamSession.fallOut(ses.getRoleid());
                    TeamLogic.broadcastTeamMess(team, "队友[" + m.getName() + "]下线,已退出队伍.");
                }
            }
        }
        ChatLogic.clearPrivateChats(ses.getRoleid());
        ChatLogic.clearLastChatTime(ses.getRoleid());
        if (!SanGuoUtil.isBookMarkUsable()) {
            RoleDAO.deleteSid(ses.getUserId());
        }
        final SectPkUser user = SectFightManager.getSectPkUser(ses.getRoleid());
        if (user != null) {
            try {
                SectFightManager.terminateOnline(user.getId());
                SectFightManager.removeSectPlayer(user.getSectid(), user.getId());
            }
            catch (Exception ex) {}
        }
        final ArrayList<UserInfo> list = SanGuoLogic.getMyAllFriend(ses.getRoleid());
        if (list != null) {
            for (final UserInfo bean : list) {
                SanGuoLogic.terminateMyAllFriendCache(bean.getId());
            }
        }
        try {
            SanGuoLogic.saveRecentContacts(ses);
        }
        catch (Exception e3) {
            e3.printStackTrace();
        }
        NPCLogic.clearRemoveFlyNpc(ses.getRoleid());
    }
    
    public static float getUpdateEfficiency(final String sid) {
        final Session ses = Session.getSession(sid);
        float mul = 0.0f;
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                if (isMobilePlayer(sid)) {
                    ++mul;
                }
                else {
                    mul += 0.4f;
                }
                int hyd = getHyd(sid);
                if (hyd > 100) {
                    hyd = 100;
                }
                if (hyd > 0) {
                    mul += hyd / 10 * 0.01f;
                }
                if (cache.getUserRole().getSpouse() > 0 && SiteLogic.getUserWhere(cache.getUserRole().getSpouse()) != null) {
                    mul += 0.02f;
                }
                final int shiFuID = SchoolLogic.getUserTeacher(ses.getRoleid());
                if (shiFuID > 0) {
                    if (SiteLogic.getUserWhere(shiFuID) != null) {
                        mul += 0.1f;
                    }
                    else {
                        mul += 0.05f;
                    }
                }
                final MyReligion_Bean bean = ReligionLogic.getUserReligion(ses.getRoleid());
                if (bean != null && bean.getStatus() > 0) {
                    mul += bean.getLevel() / 100.0f;
                }
                final int v = getTeamEfficiency(ses.getRoleid(), getLvl(sid));
                if (v > 0) {
                    mul += v / 100.0f;
                }
                final int vv = getMateEfficiency(ses.getRoleid());
                if (vv > 0) {
                    mul += vv / 100.0f;
                }
            }
        }
        return mul;
    }
    
    public static int getMateEfficiency(final int roleid) {
        final MateMemBean bean = MateLogic.getMateMemBeanByUserID(roleid);
        int v = 0;
        if (bean != null) {
            final ArrayList<MateMemBean> list = MateLogic.getMateMemList(bean.getMate_id());
            for (final MateMemBean mem : list) {
                if (SiteLogic.getUserWhere(mem.getUser_id()) != null) {
                    v += 2;
                }
            }
        }
        return v;
    }
    
    public static String[] getLvlUpEfficiency(final Session ses, final UserRole ur) {
        final int v = 0;
        final String[] aa = new String[3];
        int a = getExpEfficiencyDescr(ses.getSid());
        String str = "";
        int expE = 0;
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
            if (SanGuoUtil.tlz_add2 || FunctionSettingLogic.getHDStateFromMaster(116)) {
                expE += 2;
            }
            str = "充沛";
        }
        else if (ur.getToday_fight_c() < 300) {
            ur.setToday_fight_c(ur.getToday_fight_c() + 1);
            str = "正常";
            if (ur.getToday_fight_c() >= 300) {
                str = "疲劳";
            }
        }
        else {
            str = "疲劳";
            a = 0;
        }
        final VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
        if (vip != null && vip.getLevel() >= 4) {
            a += 10;
        }
        aa[0] = str;
        aa[1] = new StringBuilder(String.valueOf(expE * 100)).toString();
        aa[2] = new StringBuilder(String.valueOf(a)).toString();
        return aa;
    }
    
    public static int getTeamEfficiency(final int roleid, final int lvl) {
        int v = 0;
        final TeamSession team = TeamSession.getMyTeam(roleid);
        if (team != null && team.getMemberCount() > 1) {
            final Enumeration e = team.getMembers();
            while (e.hasMoreElements()) {
                final TeamMember member = (TeamMember) e.nextElement();
                if (member != null && roleid != member.getId() && Math.abs(member.getGrade() - lvl) <= 10) {
                    ++v;
                }
            }
        }
        return v;
    }
    
    public static int getExpEfficiencyDescr(final String sid) {
        final Session ses = Session.getSession(sid);
        final StringBuffer sb = new StringBuffer();
        int up = 0;
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                if (isMobilePlayer(ses.getSid())) {
                    up += 100;
                }
                else {
                    up += 40;
                }
                int hyd = getHyd(ses.getSid());
                if (hyd > 100) {
                    hyd = 100;
                }
                if (hyd > 0) {
                    up += Math.round(hyd / 10 * 0.01f * 100.0f);
                }
                if (cache.getUserRole().getSpouse() > 0 && SiteLogic.getUserWhere(cache.getUserRole().getSpouse()) != null) {
                    up += Math.round(2.0f);
                }
                final int shiFuID = SchoolLogic.getUserTeacher(ses.getRoleid());
                if (shiFuID > 0) {
                    if (SiteLogic.getUserWhere(shiFuID) != null) {
                        up += Math.round(10.0f);
                    }
                    else {
                        up += Math.round(5.0f);
                    }
                }
                final MyReligion_Bean bean = ReligionLogic.getUserReligion(ses.getRoleid());
                if (bean != null && bean.getStatus() > 0) {
                    up += Math.round(bean.getLevel() / 100.0f * 100.0f);
                }
                final int vv = getMateEfficiency(ses.getRoleid());
                if (vv > 0) {
                    up += Math.round(vv / 100.0f * 100.0f);
                }
                if (!SanGuoUtil.isHFCid(ses.getCid())) {
                    up += 5;
                }
            }
        }
        return up;
    }
    
    public static boolean allowFight(final String sid) {
        final Session ses = Session.getSessionBySid(sid);
        if (ses != null) {
            long lastfightitme = 0L;
            if (ses.getAttribute("lastfighttime") != null) {
                lastfightitme = (long)ses.getAttribute("lastfighttime");
                if (System.currentTimeMillis() - lastfightitme <= 500.0) {
                    return false;
                }
                ses.setAttribute("lastfighttime", (Object)System.currentTimeMillis());
            }
            else {
                ses.setAttribute("lastfighttime", (Object)System.currentTimeMillis());
            }
        }
        return true;
    }
    
    public static JydBean getPlayerJydExpHour(final int roleid) {
        return GoodsDAO.getPlayerJydExpHour(roleid);
    }
    
    public static int getHyd(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                final int rr = cache.getUserRole().getHyd();
                if (rr > 100) {
                    return 100;
                }
                return rr;
            }
        }
        return 0;
    }
    
    public static int getX(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                final int rr = cache.getUserRole().getX();
                return rr;
            }
        }
        return 0;
    }
    
    public static int getY(final String sid) {
        final Session ses = Session.getSession(sid);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(sid);
            if (cache != null && cache.getUserRole() != null) {
                final int rr = cache.getUserRole().getY();
                return rr;
            }
        }
        return 0;
    }
    
    public static int updateUserRole_Weight(final int roleid, final int weight) {
        final Session ses = Session.getSession(roleid);
        if (ses != null) {
            final UserManager cache = (UserManager)ses.getAttribute(SanGuoUtil.USER_MANAGER);
            if (cache != null && cache.getUserRole() != null) {
                cache.getUserRole().setWeight(weight);
            }
        }
        return 1;
    }
    
    public static int getUserRole_Weight(final int roleid) {
        int weight = -1;
        final Session ses = Session.getSession(roleid);
        if (ses != null) {
            final UserManager cache = (UserManager)ses.getAttribute(SanGuoUtil.USER_MANAGER);
            if (cache != null && cache.getUserRole() != null) {
                weight = cache.getUserRole().getWeight();
            }
        }
        return weight;
    }
    
    public static Long getPyId(final int role_id) {
        final Session ses = Session.getSession(role_id);
        if (ses != null) {
            final Long pyId = (Long)ses.getAttribute("PYQ_ID");
            if (pyId != null && pyId != 0L) {
                return pyId;
            }
        }
        return null;
    }
    
    public static String getPyName(final int role_id) {
        final Session ses = Session.getSession(role_id);
        if (ses != null) {
            return (String)ses.getAttribute("PYQ_NAME");
        }
        return null;
    }
    
    public static PYQ_GamePlayerInfo getPyUserInfo(final int role_id) {
        final Session ses = Session.getSession(role_id);
        if (ses != null) {
            return (PYQ_GamePlayerInfo)ses.getAttribute("PYQ_USERINFO");
        }
        return null;
    }
    
    public static void setCloes_Sinew_Button(final Session ses) {
        final UserManager cache = (UserManager)ses.getAttribute(SanGuoUtil.USER_MANAGER);
        cache.getUserRole().setSinew_button(1);
    }
    
    public static boolean getUserTlzButton(final String sid) {
        final UserRole ur = getUserManagerCache(sid).getUserRole();
        return ur.getSinew_button() == 1;
    }
    
    public static boolean descreateRoleBalanceGold(final int roleid, final int money) {
        return SanGuoDAO.descreateCoin(roleid, money, "update xiyou_bank_account_gold set gold = gold-? where user_id = ?");
    }
    
    public static boolean descreateRoleBalanceSilver(final int roleid, final int money) {
        return SanGuoDAO.descreateCoin(roleid, money, "update xiyou_bank_account set balance = balance-? where user_id = ?");
    }
    
    public static boolean setNewSite(final int userid) {
        return RoleDAO.setNewSite(userid, 30, 336, 228);
    }
    
    public static int getLvl(final int role_id) {
        final Session ses = Session.getSession(role_id);
        if (ses != null) {
            final UserManager cache = getUserManagerCache(ses.getSid());
            if (cache != null && cache.getUserRole() != null) {
                return cache.getUserRole().getLvl();
            }
        }
        return 1;
    }
    
    public static void updateRolePower(final Session ses) {
        if (ses == null) {
            return;
        }
        final UserManager cache = getUserManagerCache(ses.getSid());
        if (cache == null || cache.getUserRole() == null) {
            return;
        }
        int power = getLvl(ses.getSid());
        final ArrayList<CortegeBean> fightCorteges = CortegeLogic.getPlayerFightCortege(ses.getRoleid());
        for (final CortegeBean cortegeBean : fightCorteges) {
            power += cortegeBean.getLvl();
        }
        final HorseBean hourse = HorseLogic.getMyRideHorse(ses.getRoleid());
        if (hourse != null) {
            power += hourse.getLvl();
        }
        power *= 100;
        final ArrayList<UserSkill> skills = SkillLogic.getRoleSkill(ses.getRoleid(), 0, 5);
        for (final UserSkill userSkill : skills) {
            power += userSkill.getUseCount();
        }
        cache.getUserRole().setPower(power);
        RoleDAO.updateRolePower(ses.getRoleid(), power);
    }
}
