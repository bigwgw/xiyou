 package com.game.xiyou.fight;
 
 import com.game.xiyou.Constant;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.PlayerPkWait;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.BankDAO;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.SiteLogic;
 import com.game.xiyou.logic.TeamSession;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.UserHeadInfo;
 import com.game.xiyou.manager.Session;
 import com.sjgo5.forum.bean.UserBean;
 import java.util.ArrayList;
 import java.util.Enumeration;
 import java.util.Hashtable;
 import java.util.Random;
 
 public class FightSessionManager
 {
   private static Hashtable sessions = new Hashtable();
   private static Hashtable pkwait = new Hashtable();
   private static Hashtable qcwait = new Hashtable();
   private static Hashtable cpcwait = new Hashtable();
   private static Hashtable playerSession = new Hashtable();
   private static Object lock = new Object();
 
   public static String getPlayerFightKey(int roleid) {
     if (playerSession.containsKey(Integer.valueOf(roleid))) {
       return (String)playerSession.get(Integer.valueOf(roleid));
     }
     return "";
   }
 
   public static void putPlayerKey(int roleid, String key) {
     if ((key == null) || (key.length() == 0))
       clearPlayerKey(roleid);
     else
       playerSession.put(Integer.valueOf(roleid), key);
   }
 
   public static void clearPlayerKey(int roleid)
   {
     if (playerSession.containsKey(Integer.valueOf(roleid)))
       playerSession.remove(Integer.valueOf(roleid));
   }
 
   public static void clearCPCInvite(int roleid)
   {
     if (cpcwait.containsKey(Integer.valueOf(roleid)))
       cpcwait.remove(Integer.valueOf(roleid));
   }
 
   public static void clearQCInvite(int roleid)
   {
     if (qcwait.containsKey(Integer.valueOf(roleid)))
       qcwait.remove(Integer.valueOf(roleid));
   }
 
   public static void clearPkInvite(int roleid)
   {
     if (pkwait.containsKey(Integer.valueOf(roleid)))
       pkwait.remove(Integer.valueOf(roleid));
   }
 
   public static int initSfBjPkInvite(String sid, int pkPlayer, int goodsid, int siteid)
   {
     int state = 0;
     Session ses = Session.getSessionBySid(sid);
     if (ses != null) {
       if (!checkPkMe(sid)) {
         if (User.getPkFlag(sid) < 5) {
           if (User.getHp(sid) > 0) {
             if (!User.isFight(sid))
             {
               Session invitePlayerSession = null;
               if (((invitePlayerSession = Session.getSession(pkPlayer)) != null) && (User.getPkFlag(invitePlayerSession.getSid()) > -5)) {
                 SiteBean inviteSite = SiteLogic.getUserWhere(pkPlayer);
                 SiteBean mySite = SiteLogic.getUserWhere(ses.getRoleid());
 
                 if ((inviteSite == mySite) && (inviteSite.getType_id() == 6))
                 {
                   MyGoodsBean goods = Goods_Logic.getMyGoods(ses.getRoleid(), goodsid);
                   if ((goods != null) && (goods.getNum() > 0)) {
                     UserRole ur = User.loadUserRole(pkPlayer);
                     if ((ur != null) && (ur.getLvl() >= 20))
                     {
                       clearPkInvite(ses.getRoleid());
 
                       PlayerPkWait a = new PlayerPkWait();
                       a.setRoleid(ses.getRoleid());
                       a.setSid(ses.getSid());
                       a.setInviteRoleId(pkPlayer);
                       a.setLastActive(System.currentTimeMillis());
                       a.setSiteid(siteid);
                       if (goodsid == 257)
                       {
                         a.setSfbj(true);
                       }
                       else if (goodsid == 323)
                       {
                         a.setWsfbj(true);
                       }
                       pkwait.put(Integer.valueOf(ses.getRoleid()), a);
                     } else {
                       state = 7;
                     }
                   } else {
                     state = 10;
                   }
 
                 }
                 else if (inviteSite.getType_id() != 6) {
                   state = 60;
                 } else {
                   state = 6;
                 }
 
               }
               else
               {
                 state = 9;
               }
             } else {
               state = 2;
             }
           }
           else state = 1;
         }
         else
           state = 8;
       }
       else {
         state = 5;
       }
     }
     return state;
   }
 
   public static int initePkInvite(String sid, int invitePlayer, int siteid)
   {
     int state = 0;
     Session ses = Session.getSessionBySid(sid);
     if (ses != null) {
       if (User.getLvl(sid) >= 20) {
         if (!checkPkMe(sid)) {
           if (User.getPkFlag(sid) < 5) {
             if (User.getHp(sid) > 0) {
               if (!User.isFight(sid))
               {
                 Session invitePlayerSession = null;
                 if (((invitePlayerSession = Session.getSession(invitePlayer)) != null) && (User.getPkFlag(invitePlayerSession.getSid()) > -5)) {
                   SiteBean inviteSite = SiteLogic.getUserWhere(invitePlayer);
                   SiteBean mySite = SiteLogic.getUserWhere(ses.getRoleid());
                   if ((inviteSite == mySite) && (inviteSite.getId() != 50))
                   {
                     UserRole ur = User.loadUserRole(invitePlayer);
                     if ((ur != null) && (ur.getLvl() >= 20)) {
                       boolean pking = false;
                       if (User.isFight(invitePlayerSession.getSid()))
                       {
                         FightBase fight = getBoutFight(User.getFightKey(invitePlayerSession.getSid()));
                         if ((fight != null) && 
                           (fight.getFightMode() != 0) && 
                           (fight.getFightMode() != 1) && 
                           (fight.getFightMode() != 10))
                         {
                           return 200;
                         }
 
                       }
 
                       clearPkInvite(ses.getRoleid());
 
                       PlayerPkWait a = new PlayerPkWait();
                       a.setRoleid(ses.getRoleid());
                       a.setSid(ses.getSid());
                       a.setInviteRoleId(invitePlayer);
                       a.setLastActive(System.currentTimeMillis());
                       a.setSiteid(siteid);
                       pkwait.put(Integer.valueOf(ses.getRoleid()), a);
 
                       if (User.isFight(invitePlayerSession.getSid())) {
                         FightBase fight = getBoutFight(User.getFightKey(invitePlayerSession.getSid()));
                         if ((fight != null) && (
                           (fight.getFightMode() == 0) || (fight.getFightMode() == 1) || (fight.getFightMode() == 10))) {
                           fight.setForceOver(true);
 
                           fight = null;
 
                           sessions.remove(User.getFightKey(invitePlayerSession.getSid()));
                           clearPlayerKey(invitePlayer);
                         }
                       }
                     } else {
                       state = 7;
                     }
                   } else {
                     state = 6;
                   }
                 } else {
                   state = 9;
                 }
 
               }
               else
               {
                 state = 2;
               }
             }
             else state = 1;
           }
           else
             state = 8;
         }
         else
           state = 5;
       }
       else {
         state = 10;
       }
     }
     return state;
   }
 
   public static int initeQcInvite(String sid, int invitePlayer, int siteid, int bet)
   {
     int state = 0;
     Session ses = Session.getSessionBySid(sid);
     if (ses != null) {
       if (User.getHp(sid) > 0) {
         if ((bet == 0) || ((bet > 0) && (User.getRoleSilver(ses.getRoleid()) >= bet))) {
           if (!User.isFight(sid)) {
             if (SiteLogic.getUserWhere(invitePlayer) != null)
             {
               if ((qcwait.containsKey(Integer.valueOf(ses.getRoleid()))) || (qcwait.containsKey(Integer.valueOf(invitePlayer)))) {
                 for (Enumeration e = qcwait.elements(); e.hasMoreElements(); ) {
                   PlayerPkWait pkWait = (PlayerPkWait)e.nextElement();
                   if (pkWait != null) {
                     if (pkWait.getInviteRoleId() == invitePlayer) {
                       return 9;
                     }
                     if (pkWait.getInviteRoleId() == ses.getRoleid()) {
                       return 4;
                     }
                   }
                 }
               }
               clearQCInvite(ses.getRoleid());
 
               PlayerPkWait a = new PlayerPkWait();
               a.setRoleid(ses.getRoleid());
               a.setBet(bet);
               a.setSid(ses.getSid());
               a.setInviteRoleId(invitePlayer);
               a.setLastActive(System.currentTimeMillis());
               a.setSiteid(siteid);
               Session invitePlayerSession = Session.getSession(invitePlayer);
 
               qcwait.put(Integer.valueOf(ses.getRoleid()), a);
               UserHeadInfo.addHeadInfo_Type3(invitePlayer, User.getLvl(sid) + "级" + Constant.roleyname[User.getBaseRoleType(sid)] + 
                 ses.getUserBean().getName() + "想与你切磋,是否同意?", "同意", 706, 0, 0, a.getRoleid(), bet, 0, "拒绝", 706, 1, 0, a.getRoleid(), bet, 0);
             }
             else
             {
               state = 8;
             }
           }
           else state = 2;
         }
         else
           state = 5;
       }
       else {
         state = 1;
       }
     }
     return state;
   }
 
   public static int initeCPCInvite(String sid, int invitePlayer, int siteid, int bet)
   {
     int state = 0;
     Session ses = Session.getSessionBySid(sid);
     if (ses != null) {
       if (User.getHp(sid) > 0) {
         if ((bet == 0) || ((bet > 0) && (User.getRoleSilver(ses.getRoleid()) >= bet))) {
           if (!User.isFight(sid)) {
             TeamSession team = TeamSession.getMyTeam(ses.getRoleid());
             if (team == null) {
               ArrayList list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
               if (list.size() > 0) {
                 if (SiteLogic.getUserWhere(invitePlayer) != null)
                 {
                   list = CortegeLogic.getPlayerAllCortege(invitePlayer);
                   if (list.size() > 0) {
                     if (SiteLogic.getUserWhere(invitePlayer).getId() == SiteLogic.getUserWhere(ses.getRoleid()).getId())
                     {
                       TempLogic.userAddMoney(ses.getRoleid(), -bet, 52, 0, 0);
 
                       clearCPCInvite(ses.getRoleid());
 
                       PlayerPkWait a = new PlayerPkWait();
                       a.setRoleid(ses.getRoleid());
                       a.setBet(bet);
                       a.setSid(ses.getSid());
                       a.setInviteRoleId(invitePlayer);
                       a.setLastActive(System.currentTimeMillis());
                       a.setSiteid(siteid);
                       cpcwait.put(Integer.valueOf(ses.getRoleid()), a);
 
                       UserHeadInfo.addHeadInfo_Type3(invitePlayer, ses.getUserBean().getName() + "想与你武神斗,赌注为:" + bet + "银两！是否同意?", 
                         "同意", 707, 0, 0, 0, 0, 0, "拒绝", 707, 1, 0, 0, 0, 0);
                     }
                     else
                     {
                       state = 6;
                     }
                   }
                   else state = 10;
 
                 }
                 else
                 {
                   state = 11;
                 }
               }
               else state = 9; 
             }
             else
             {
               state = 3;
             }
           } else {
             state = 2;
           }
         }
         else state = 5;
       }
       else {
         state = 1;
       }
     }
     return state;
   }
 
   public static int waitEnterQc(String sid)
   {
     Session ses = Session.getSessionBySid(sid);
     if (ses != null) {
       PlayerPkWait a = null;
       if (!qcwait.containsKey(Integer.valueOf(ses.getRoleid()))) {
         if (getBoutFight(User.getFightKey(sid)) == null) {
           return 200;
         }
         return 2;
       }
 
       a = (PlayerPkWait)qcwait.get(Integer.valueOf(ses.getRoleid()));
       if (a.getState() == 1)
       {
         clearQCInvite(a.getRoleid());
         return 7;
       }
     }
 
     return 0;
   }
 
   public static int waitEnterCpC(String sid)
   {
     Session ses = Session.getSessionBySid(sid);
     if (ses != null) {
       PlayerPkWait a = null;
       if (!cpcwait.containsKey(Integer.valueOf(ses.getRoleid()))) {
         if (getBoutFight(User.getFightKey(sid)) == null) {
           return 200;
         }
         return 2;
       }
 
       a = (PlayerPkWait)cpcwait.get(Integer.valueOf(ses.getRoleid()));
       if (a.getState() == 1)
       {
         TempLogic.userAddMoney(a.getRoleid(), a.getBet(), 51, 0, 0);
 
         clearCPCInvite(a.getRoleid());
         return 7;
       }
     }
 
     return 0;
   }
 
   public static int waitEnterPk(String sid)
   {
     Session ses = Session.getSessionBySid(sid);
     if ((ses != null) && 
       (!pkwait.containsKey(Integer.valueOf(ses.getRoleid())))) {
       if (getBoutFight(User.getFightKey(sid)) == null) {
         return 200;
       }
       return 2;
     }
 
     return 0;
   }
 
   public static int dealQcMe(String sid, int state, int roleid)
   {
     Session ses = Session.getSessionBySid(sid);
     if (ses != null) {
       for (Enumeration e = qcwait.elements(); e.hasMoreElements(); ) {
         PlayerPkWait a = (PlayerPkWait)e.nextElement();
         if ((a.getInviteRoleId() == ses.getRoleid()) && (a.getRoleid() == roleid)) {
           if (state == 0)
           {
             if (BankDAO.getUserAllMoneyInfo(ses.getRoleid()).getSilver() + a.getBet() > Constant.getsilverlimit(roleid)) {
               a.setState(1);
               a.setInviteRoleId(0);
               return 4;
             }
 
             if ((a.getBet() == 0) || (User.getRoleSilver(ses.getRoleid()) >= a.getBet()))
             {
               if ((a.getBet() == 0) || (User.getRoleSilver(a.getRoleid()) >= a.getBet()))
               {
                 TempLogic.userAddMoney(ses.getRoleid(), -a.getBet(), 51, 0, 0);
                 TempLogic.userAddMoney(a.getRoleid(), -a.getBet(), 51, 0, 0);
 
                 FightLogic.initPlayerQc(a.getSid(), sid, a.getSiteid(), a.getBet());
 
                 clearQCInvite(a.getRoleid());
                 return 2;
               }
               a.setState(1);
               a.setInviteRoleId(0);
               return 5;
             }
 
             a.setState(1);
             a.setInviteRoleId(0);
             return 1;
           }
 
           a.setState(1);
           a.setInviteRoleId(0);
           return 3;
         }
       }
     }
 
     return 0;
   }
 
   public static int dealCPCMe(String sid, int state)
   {
     Session ses = Session.getSessionBySid(sid);
     if (ses != null) {
       for (Enumeration e = cpcwait.elements(); e.hasMoreElements(); ) {
         PlayerPkWait a = (PlayerPkWait)e.nextElement();
         if (a.getInviteRoleId() == ses.getRoleid()) {
           if (state == 0)
           {
             if ((a.getBet() == 0) || (User.getRoleSilver(ses.getRoleid()) >= a.getBet()))
             {
               TempLogic.userAddMoney(ses.getRoleid(), -a.getBet(), 51, 0, 0);
 
               FightLogic.initCortegeVsCortegeFight(a.getSid(), sid, a.getSiteid());
 
               clearCPCInvite(a.getRoleid());
               return 2;
             }
             a.setState(1);
             a.setInviteRoleId(0);
             return 1;
           }
 
           a.setState(1);
           a.setInviteRoleId(0);
           return 3;
         }
       }
     }
 
     return 0;
   }
 
   public static boolean checkPkMe(String sid)
   {
     Session ses = Session.getSessionBySid(sid);
     if (ses != null) {
       for (Enumeration e = pkwait.elements(); e.hasMoreElements(); ) {
         PlayerPkWait a = (PlayerPkWait)e.nextElement();
         if (a.getInviteRoleId() == ses.getRoleid()) {
           Session player1 = Session.getSession(a.getSid());
           if ((player1 == null) || (player1.getRoleid() != a.getRoleid())) {
             clearPkInvite(a.getRoleid());
             return false;
           }
 
           PlayerPk fight = FightLogic.initPlayerPK(a.getSid(), sid, a.getSiteid());
 
           if (fight != null) {
             if (a.isSfbj()) {
               MyGoodsBean goods = Goods_Logic.getMyGoods(a.getRoleid(), 257);
               if ((goods != null) && (goods.getNum() > 0)) {
                 Goods_Logic.userAddGoods(a.getRoleid(), 257, -1, 70);
               }
               else {
                 clearPkInvite(a.getRoleid());
                 return false;
               }
             }
             else if (a.isWsfbj()) {
               MyGoodsBean goods = Goods_Logic.getMyGoods(a.getRoleid(), 323);
               if ((goods != null) && (goods.getNum() > 0)) {
                 Goods_Logic.userAddGoods(a.getRoleid(), 323, -1, 70);
               }
               else {
                 clearPkInvite(a.getRoleid());
                 return false;
               }
             }
             fight.isWsfbj = a.isWsfbj();
           }
 
           clearPkInvite(a.getRoleid());
           return true;
         }
 
       }
 
     }
 
     return false;
   }
 
   private static String getKey() {
     String key = "";
     while (containKey(key = createKey(6)));
     return key;
   }
 
   private static String createKey(int len) {
     String charlist = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-_";
     Random rand = new Random();
     String str = new String();
     for (int i = 0; i < len; i++) {
       str = str + charlist.charAt(
         rand.nextInt(charlist.length()));
     }
     return str;
   }
 
   private static boolean containKey(String key) {
     if (sessions.containsKey(key)) {
       return true;
     }
     return false;
   }
 
   public static String putBoutFight(FightBase fight) {
     synchronized (lock) {
       String key = getKey();
       sessions.put(key, fight);
       return key;
     }
   }
 
   public static FightBase getBoutFight(String key) {
     if ((key == null) || (key.length() == 0)) {
       return null;
     }
     return (FightBase)sessions.get(key);
   }
 
   public static Enumeration getPkWaitSessions() {
     return pkwait.elements();
   }
 
   public static Enumeration getQcWaitSessions() {
     return qcwait.elements();
   }
 
   public static Enumeration getCPCWaitSessions() {
     return cpcwait.elements();
   }
 
   public static Enumeration getSessions() {
     return sessions.elements();
   }
 
   public static int getSessionCount() {
     return sessions.size();
   }
 
   public static void terminateQcWait(int roleid) {
     qcwait.remove(Integer.valueOf(roleid));
   }
 
   public static void terminateCPCWait(int roleid) {
     cpcwait.remove(Integer.valueOf(roleid));
   }
 
   public static void terminatePkWait(int roleid) {
     pkwait.remove(Integer.valueOf(roleid));
   }
 
   public static void terminate(String key) {
     sessions.remove(key);
   }
 
   public static boolean newOrOldQC(int roleid, int money, Session ses)
   {
     for (Enumeration e = qcwait.elements(); e.hasMoreElements(); ) {
       PlayerPkWait a = (PlayerPkWait)e.nextElement();
       if ((a.getInviteRoleId() == ses.getRoleid()) && 
         (a.getRoleid() == roleid) && 
         (a.getBet() == money)) {
         return false;
       }
 
     }
 
     return true;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.fight.FightSessionManager
 * JD-Core Version:    0.6.2
 */