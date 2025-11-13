package com.game.xiyou.fight;

import com.game.xiyou.logic.*;
import com.game.xiyou.bean.*;
import java.util.*;

public class TreasureSessionManager
{
    private static Hashtable onlineSession;
    private static Object lock;
    private static int turnId;
    public static int gameBeginTime;
    public static int gameEndTime;
    public static int turnLastTime;
    public static long turnBeginTime;
    public static int MAX_TURN_WIN_TIMES;
    public static int PK_NUM_WIN;
    public static String BEGIN_STR_TIME;
    public static boolean broadcast;
    
    static {
        TreasureSessionManager.onlineSession = new Hashtable();
        TreasureSessionManager.lock = new Object();
        TreasureSessionManager.MAX_TURN_WIN_TIMES = 20;
        TreasureSessionManager.PK_NUM_WIN = 1;
        TreasureSessionManager.gameBeginTime = 9;
        TreasureSessionManager.BEGIN_STR_TIME = " 09:00:00";
        TreasureSessionManager.gameEndTime = 1;
        TreasureSessionManager.turnLastTime = 2;
    }
    
    public static void init() {
        TreasureSessionManager.broadcast = false;
        TreasureSessionManager.onlineSession.clear();
    }
    
    public static PlunderUser getPlunderUser(final int roleid) {
        if (TreasureSessionManager.onlineSession.containsKey(roleid)) {
            return (PlunderUser) TreasureSessionManager.onlineSession.get(roleid);
        }
        return null;
    }
    
    public static int waitFight(final String sid, final int siteid, final int npcid) {
        final UserManager cache = User.getUserManagerCache(sid);
        PlunderUser user = null;
        if (!isOpen()) {
        	 System.out.println("等待中6");
            return 6;
        }
        if (cache != null) {
            if (TreasureSessionManager.onlineSession.containsKey(cache.getRoleId())) {
                user = (PlunderUser) TreasureSessionManager.onlineSession.get(cache.getRoleId());
            }
            if (user != null) {
                user.setLastonlinetime(System.currentTimeMillis());
            }
            else {
                if (SanGuoLogic.isUserPlunderWin(TreasureSessionManager.turnId, cache.getRoleId())) {
                	 System.out.println("等待中8");
                    return 8;
                }
                final SitePlunder sitePlunder = SanGuoLogic.getSitePlunder(siteid, npcid);
                if (sitePlunder != null) {
                    if (User.getLvl(sid) <= sitePlunder.getPlunderGrade() * 10 || User.getLvl(sid) > sitePlunder.getPlunderGrade() * 10 + 10) {
                    	 System.out.println("等待中10");
                        return 10;
                    }
                    if (getPlayerNumByPlunderGrade(sitePlunder.getPlunderGrade()) + sitePlunder.getWintimes() * 2 >= TreasureSessionManager.MAX_TURN_WIN_TIMES * 2) {
                    	 System.out.println("等待中9");
                        return 9;
                    }
                    user = new PlunderUser();
                    user.setId(cache.getRoleId());
                    user.setGrade(cache.getLvl());
                    user.setName(cache.getName());
                    user.setSid(sid);
                    user.setSite(siteid);
                    user.setPlunderGrade(sitePlunder.getPlunderGrade());
                    user.setNpcid(npcid);
                    putTreasureOnline(user);
                }
            }
            try {
                if (!user.isFight() && !User.isFight(sid)) {
                    autoFight(user);
                    System.out.println("自动战斗");
                }
            }
            catch (Exception e) {
                e.printStackTrace();
            }
            
            System.out.println(user.isFight() ? "等待中6" : "等待中2");
            return user.isFight() ? 6 : 2;
        }
        System.out.println("等待中2");
        return 2;
    }
    
    public static int getPlayerNumByPlunderGrade(final int grade) {
        int num = 0;
        final Enumeration e = getOnlineSessions();
        while (e.hasMoreElements()) {
            final PlunderUser onlineuser = (PlunderUser) e.nextElement();
            if (onlineuser != null && onlineuser.getPlunderGrade() == grade) {
                ++num;
            }
        }
        return num;
    }
    
    public static void autoFight(final PlunderUser myuser) {
        if (isOpen()) {
            final Enumeration e = getOnlineSessions();
            while (e.hasMoreElements()) {
                final PlunderUser onlineuser = (PlunderUser) e.nextElement();
                if (myuser.getId() != onlineuser.getId() && !onlineuser.isFight() && onlineuser.getPlunderGrade() == myuser.getPlunderGrade()) {
                    final PlayerPk fight = FightLogic.initPlayerPlunderPK(myuser.getSid(), onlineuser.getSid());
                    if (fight == null) {
                        continue;
                    }
                    myuser.setFight(true);
                    onlineuser.setFight(true);
                }
            }
        }
    }
    
    public static void putTreasureOnline(final PlunderUser user) {
        if (user != null) {
            user.setLastonlinetime(System.currentTimeMillis());
            TreasureSessionManager.onlineSession.put(user.getId(), user);
        }
    }
    
    public static Enumeration getOnlineSessions() {
        return TreasureSessionManager.onlineSession.elements();
    }
    
    public static void broadcastTreasure2() {
        final ArrayList<SitePlunder> list = (ArrayList<SitePlunder>)SanGuoLogic.getAllSitePlunder();
        for (final SitePlunder bean : list) {
            final SiteBean sitebean = SiteLogic.getSiteInfo(bean.getSiteid());
            if (sitebean != null) {
                SanGuoLogic.broadcastOnlinePlayerQiangBao(bean.getPlunderGrade() * 10, bean.getPlunderGrade() * 10 + 10, sitebean.getId());
            }
        }
    }
    
    public static int getOnlineCount() {
        return TreasureSessionManager.onlineSession.size();
    }
    
    public static void terminateOnline(final int key) {
        TreasureSessionManager.onlineSession.remove(key);
    }
    
    public static void setTurnId(final int id) {
        TreasureSessionManager.turnId = id;
    }
    
    public static void setTurnBeginTime(final long time) {
        TreasureSessionManager.turnBeginTime = time;
    }
    
    public static boolean isOpen() {
        if (TreasureSessionManager.gameBeginTime > TreasureSessionManager.gameEndTime) {
            if ((Calendar.getInstance().get(11) >= TreasureSessionManager.gameBeginTime || Calendar.getInstance().get(11) < TreasureSessionManager.gameEndTime) && System.currentTimeMillis() - TreasureSessionManager.turnBeginTime < TreasureSessionManager.turnLastTime * 60 * 60 * 1000) {
                return true;
            }
        }
        else if (Calendar.getInstance().get(11) >= TreasureSessionManager.gameBeginTime && Calendar.getInstance().get(11) < TreasureSessionManager.gameEndTime && System.currentTimeMillis() - TreasureSessionManager.turnBeginTime < TreasureSessionManager.turnLastTime * 60 * 60 * 1000) {
            return true;
        }
        return false;
    }
    
    public static boolean updateTime() {
        if (TreasureSessionManager.gameBeginTime > TreasureSessionManager.gameEndTime) {
            if ((Calendar.getInstance().get(11) >= TreasureSessionManager.gameBeginTime || Calendar.getInstance().get(11) < TreasureSessionManager.gameEndTime) && System.currentTimeMillis() - TreasureSessionManager.turnBeginTime > TreasureSessionManager.turnLastTime * 60 * 60 * 1000) {
                return true;
            }
        }
        else if (Calendar.getInstance().get(11) >= TreasureSessionManager.gameBeginTime && Calendar.getInstance().get(11) < TreasureSessionManager.gameEndTime && System.currentTimeMillis() - TreasureSessionManager.turnBeginTime > TreasureSessionManager.turnLastTime * 60 * 60 * 1000) {
            return true;
        }
        return false;
    }
    
    public static void isTimeTobroadcastTreasure() {
        if (!TreasureSessionManager.broadcast) {
            if (TreasureSessionManager.gameBeginTime > TreasureSessionManager.gameEndTime) {
                if ((Calendar.getInstance().get(11) >= TreasureSessionManager.gameBeginTime || Calendar.getInstance().get(11) < TreasureSessionManager.gameEndTime) && System.currentTimeMillis() - TreasureSessionManager.turnBeginTime > TreasureSessionManager.turnLastTime * 60 * 60 * 1000 - 300000) {
                    broadcastTreasure();
                    TreasureSessionManager.broadcast = true;
                }
            }
            else if (Calendar.getInstance().get(11) >= TreasureSessionManager.gameBeginTime && Calendar.getInstance().get(11) < TreasureSessionManager.gameEndTime && System.currentTimeMillis() - TreasureSessionManager.turnBeginTime > TreasureSessionManager.turnLastTime * 60 * 60 * 1000 - 300000) {
                broadcastTreasure();
                TreasureSessionManager.broadcast = true;
            }
        }
    }
    
    public static int getTurnId() {
        return TreasureSessionManager.turnId;
    }
    
    public static long getTurnLastTime() {
        return TreasureSessionManager.turnLastTime;
    }
    
    public static long getTurnBeginTime() {
        return TreasureSessionManager.turnBeginTime;
    }
    
    public static void broadcastTreasure() {
        final ArrayList<SitePlunder> list = (ArrayList<SitePlunder>)SanGuoLogic.getAllSitePlunder();
        for (final SitePlunder bean : list) {
            final SiteBean sitebean = SiteLogic.getSiteInfo(bean.getSiteid());
            if (sitebean != null) {
                SanGuoLogic.broadcastOnlinePlayer(bean.getPlunderGrade() * 10 - 10, bean.getPlunderGrade() * 10, String.valueOf(sitebean.getName()) + "将于5分钟后开放,请各位玩家做好准备!", sitebean.getId());
            }
        }
    }
    
    public static boolean isRobTreasure(final int roleid) {
        return TreasureSessionManager.onlineSession.containsKey(roleid);
    }
}
