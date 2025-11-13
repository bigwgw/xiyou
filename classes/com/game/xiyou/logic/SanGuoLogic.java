 package com.game.xiyou.logic;
 
 import com.game.xiyou.Constant;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.AllyBean;
 import com.game.xiyou.bean.ArenaTime;
 import com.game.xiyou.bean.ArmingBean;
 import com.game.xiyou.bean.Contacts;
 import com.game.xiyou.bean.CorpsBean;
 import com.game.xiyou.bean.DuelBean;
 import com.game.xiyou.bean.FightResult;
 import com.game.xiyou.bean.GM_Deal_Msg;
 import com.game.xiyou.bean.GM_Msg;
 import com.game.xiyou.bean.GM_Msg_Case;
 import com.game.xiyou.bean.HD_send_cortege;
 import com.game.xiyou.bean.LastPunlder;
 import com.game.xiyou.bean.MAF_Player;
 import com.game.xiyou.bean.MapPosBean;
 import com.game.xiyou.bean.MateMemBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.OffMessage;
 import com.game.xiyou.bean.PrivateChat;
 import com.game.xiyou.bean.Role;
 import com.game.xiyou.bean.SitePlunder;
 import com.game.xiyou.bean.SkillGradeProfile;
 import com.game.xiyou.bean.SubAreaBean;
 import com.game.xiyou.bean.UserInfo;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.db.SanGuoDAO;
 import com.game.xiyou.fight.TreasureSessionManager;
 import com.game.xiyou.manager.Session;
 import com.mag8.cache.engine.FluctuantCache;
 import com.mag8.cache.engine.PermanentCache;
 import com.sjgo5.forum.bean.UserBean;
 import java.math.BigDecimal;
 import java.util.ArrayList;
 import java.util.Collections;
 import java.util.Enumeration;
 import java.util.Hashtable;
 
 public class SanGuoLogic
 {
   public static Hashtable<Integer, String> hd_list = new Hashtable();
 
   public static Hashtable<Integer, Integer> user_PV_ht = new Hashtable();
   public static Hashtable<Integer, String> user_SID_ht = new Hashtable();
   public static boolean save_user_PV = false;
   public static long user_PV_Clear_Time = System.currentTimeMillis();
 
   public static ArrayList<Role>[] top_kang_lists = new ArrayList[10];
 
   private static Object lock = new Object();
   private static String[] systemname = { "客服", "系统", "管理" };
   private static String[] aa = { "买", "卖", "售", "购" };
 
   public static final String[] KANG_NAME = { "抗物理", "抗玄击", "抗定身", "抗乱魂", "抗封印", "抗飞砂", "抗真火", "抗雷霆", "抗万毒", "抗舍生" };
 
   public static void setKang_Rank()
   {
     ArrayList list = SanGuoDAO.getRoleLvlTOP200ForKangRank();
 
     Collections.sort(list, new RoleKangC_Kwl());
     top_kang_lists[0] = ((ArrayList)list.clone());
 
     Collections.sort(list, new RoleKangC_Kxhp());
     top_kang_lists[1] = ((ArrayList)list.clone());
 
     Collections.sort(list, new RoleKangC_Kwk());
     top_kang_lists[2] = ((ArrayList)list.clone());
 
     Collections.sort(list, new RoleKangC_Krl());
     top_kang_lists[3] = ((ArrayList)list.clone());
 
     Collections.sort(list, new RoleKangC_Kfjn());
     top_kang_lists[4] = ((ArrayList)list.clone());
 
     Collections.sort(list, new RoleKangC_Kfs());
     top_kang_lists[5] = ((ArrayList)list.clone());
 
     Collections.sort(list, new RoleKangC_Kyh());
     top_kang_lists[6] = ((ArrayList)list.clone());
 
     Collections.sort(list, new RoleKangC_Kll());
     top_kang_lists[7] = ((ArrayList)list.clone());
 
     Collections.sort(list, new RoleKangC_Kd());
     top_kang_lists[8] = ((ArrayList)list.clone());
 
     Collections.sort(list, new RoleKangC_Kss());
     top_kang_lists[9] = ((ArrayList)list.clone());
   }
 
   public static ArrayList<UserInfo> getTongJiList(int begin, int length)
   {
     return SanGuoDAO.getTongJiList(begin, length);
   }
 
   public static String getSIDbyRoleID(int role_id)
   {
     String rtn = (String)user_SID_ht.get(new Integer(role_id));
 
     return rtn;
   }
 
   public static int getUserDuelFailCount(int roleid, int duelid) {
     return SanGuoDAO.getUserDuelFailCount(roleid, duelid);
   }
 
   public static void updateRolePostion(int roleid, int x, int y) {
     SanGuoDAO.updateRolePostion(roleid, x, y);
   }
 
   public static void clearUserPV()
   {
     user_PV_ht.clear();
     user_PV_Clear_Time = System.currentTimeMillis();
   }
 
   public static ArrayList<Integer> getAllRoleId() {
     return SanGuoDAO.getAllRoleId();
   }
 
   public static boolean insertWapPushPay(String miscmid) {
     return insertWapPushPayLogs(miscmid, "");
   }
 
   private static boolean insertWapPushPayLogs(String miscmid, String phone) {
     return SanGuoDAO.insertWapPushPay(miscmid, phone);
   }
 
   public static int getUserLastAccessArea(int user_id) {
     return SanGuoDAO.getUserLastAccessArea(user_id);
   }
 
   public static boolean updateLastAccessArea(int userid, int subarea) {
     return SanGuoDAO.updateLastAccessArea(userid, subarea);
   }
 
   public static boolean insertWapPushPayPhone(String phone) {
     return insertWapPushPayLogs("", phone);
   }
 
   public static int getUserPushCountByPhone(String phone) {
     return SanGuoDAO.getUserPushCountByPhone(phone);
   }
 
   public static int getUserPushCount(String miscmid) {
     return SanGuoDAO.getUserPushCount(miscmid);
   }
 
   public static boolean isDeleteFriend(int myid, int fid) {
     return SanGuoDAO.isDeleteFriend(myid, fid);
   }
 
   public static int getUserSmsCount(String phone) {
     return SanGuoDAO.getUserSmsCount(phone);
   }
 
   public static int getWapPushIndexFrom186() {
     return SanGuoDAO.getWapPushIndexFrom186();
   }
 
   public static int getTempRegisterIndex() {
     synchronized (lock) {
       return SanGuoDAO.getTempRegisterIndex();
     }
   }
 
   public static boolean insertSystemMessage(String message) {
     return SanGuoDAO.insertSystemMessage(message);
   }
 
   public static boolean isManager(int userid) {
     for (int i = 0; i < Constant.managerUserId.length; i++) {
       if (Constant.managerUserId[i] == userid) {
         return true;
       }
     }
     return false;
   }
 
   public static int[] getPlayerDuelWinInfo(int duelid, int winer) {
     return SanGuoDAO.getPlayerDuelWinInfo(duelid, winer);
   }
 
   public static ArrayList<FightResult> getArenaPlayerMonthWin(int year, int month) {
     ArrayList list = null;
     String key = "getArenaPlayerMonthWin|" + year + "|" + month;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = SanGuoDAO.getArenaPlayerMonthWin(year, month);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static SubAreaBean getSubAreaById(int id) {
     SubAreaBean bean = null;
     String key = "getSubAreaById|" + id;
     if ((bean = (SubAreaBean)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = SanGuoDAO.getSubAreaById(id);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static SubAreaBean getSubAreaByPayflag(String payflag) {
     SubAreaBean bean = null;
     String key = "getSubAreaByPayflag|" + payflag;
     if ((bean = (SubAreaBean)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = SanGuoDAO.getSubAreaByPayflag(payflag);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static boolean insertUser(String phone, String password, String ip, int cid, int active) {
     return SanGuoDAO.insertUser(phone, password, ip, cid, active);
   }
 
   public static boolean insertUser_For_Else(String phone, String password, String ip, int cid, int active) {
     return SanGuoDAO.insertUser_For_Else(phone, password, ip, cid, active);
   }
 
   public static boolean insertUser_For_Java(String phone, String password, String ip, int cid, int active, int mem, String intro) {
     return SanGuoDAO.insertUser_For_Java(phone, password, ip, cid, active, mem, intro);
   }
 
   public static boolean insertUserFromMainServer(String phone, String password, String ip, int cid, int active) {
     return SanGuoDAO.insertUserFromMainServer(phone, password, ip, cid, active);
   }
 
   public static ArrayList<OffMessage> getMyOffMessage(int roleid)
   {
     return SanGuoDAO.getMyOffMessage(roleid);
   }
 
   public static ArrayList<OffMessage> getMyMessage(int roleid, int fuserid) {
     return SanGuoDAO.getMyMessage(roleid, fuserid);
   }
 
   public static boolean deleteKeFuOffMessage(int from_rid) {
     return SanGuoDAO.deleteKeFuOffMessage(from_rid);
   }
 
   public static boolean deleteOffMessage(int to_rid) {
     return SanGuoDAO.deleteOffMessage(to_rid);
   }
 
   public static boolean updateMessageOffState(int to_rid) {
     return SanGuoDAO.updateMessageOffState(to_rid);
   }
 
   public static boolean insertMessage(int from_rid, String from_username, int to_rid, String message) {
     return SanGuoDAO.insertMessage(from_rid, from_username, to_rid, "", message, 0);
   }
 
   public static ArrayList<OffMessage> getSystemMessage(int id) {
     return SanGuoDAO.getSystemMessage(id);
   }
 
   public static boolean insertOffmessage(int from_rid, String from_username, int to_rid, String message) {
     return SanGuoDAO.insertMessage(from_rid, from_username, to_rid, "", message, 1);
   }
 
   public static LastPunlder getLastPlunder() {
     return SanGuoDAO.selectLastPlunder();
   }
 
   public static int insertPlunder() {
     return SanGuoDAO.insertPlunder();
   }
 
   public static boolean clearPlunderSiteWinTimes()
   {
     return SanGuoDAO.clearPlunderSiteWinTimes();
   }
 
   public static boolean isUserPlunderFail(int plunderid, int roleid) {
     return SanGuoDAO.isUserPlunderFail(plunderid, roleid);
   }
 
   public static SitePlunder getSitePlunder(int site, int npcid)
   {
     return SanGuoDAO.getSitePlunder(site, npcid);
   }
 
   public static int getPlunderWinTimes(int plunderid, int roleid)
   {
     return SanGuoDAO.getPlunderWinTimes(plunderid, roleid);
   }
 
   public static boolean increatePlunderSiteWinTimes(int siteid, int npcid) {
     return SanGuoDAO.increatePlunderSiteWinTimes(siteid, npcid);
   }
 
   public static boolean isUserPlunderWin(int plunderid, int roleid) {
     if (getPlunderWinTimes(plunderid, roleid) >= TreasureSessionManager.PK_NUM_WIN) {
       return true;
     }
     return false;
   }
 
   public static boolean insertPlunderPkFight(int plunderid, int p1, String n1, int p2, String n2, int winer) {
     return SanGuoDAO.insertPlunderPkFight(plunderid, p1, n1, p2, n2, winer);
   }
 
   public static boolean insertDuelFight(int duelid, int p1, String n1, int p2, String n2, int winer, int winexp, String descr) {
     return SanGuoDAO.insertDuelFight(duelid, p1, n1, p2, n2, winer, winexp, descr);
   }
 
   public static ArrayList<FightResult> getChiBiPlayerFightLogs(int fightid, int side, int begin, int length) {
     return SanGuoDAO.getChiBiPlayerFightLogs(fightid, side, begin, length);
   }
 
   public static boolean insertChiBiPkFight(int fightid, int p1, String n1, int p2, String n2, int winer, int winer_side, int jf, int fail_jf) {
     return SanGuoDAO.insertChiBiPkFight(fightid, p1, n1, p2, n2, winer, winer_side, jf, fail_jf);
   }
 
   public static boolean insertArenaPkFight(int arenaid, int p1, String n1, int p2, String n2, int winer, int jf) {
     return SanGuoDAO.insertArenaPkFight(arenaid, p1, n1, p2, n2, winer, jf);
   }
 
   public static void clearCache() {
     FluctuantCache.getInstance().terminate();
     PermanentCache.getInstance().terminate();
   }
 
   public static boolean phoneExist(String phone) {
     int id = getUidByPhone(phone);
     if ((id == -1) || (id > 0)) {
       return true;
     }
     return false;
   }
 
   public static boolean phoneExistFromMainServer(String phone)
   {
     int id = getUidByPhoneFromMainServer(phone);
     if ((id == -1) || (id > 0)) {
       return true;
     }
     return false;
   }
 
   public static boolean deleteUser(int id)
   {
     return SanGuoDAO.deleteUser(id);
   }
 
   public static boolean bindUserPhone(int userid, String phone) {
     return SanGuoDAO.bindUserPhone(userid, phone);
   }
 
   public static int getUidByPhone(String phone) {
     return SanGuoDAO.getUidByPhone(phone);
   }
 
   public static int getUidByPhoneFromMainServer(String phone) {
     return SanGuoDAO.getUidByPhoneFromMainServer(phone);
   }
 
   public static UserInfo getUserInfoFromFJ(String sid)
   {
     return SanGuoDAO.getUserInfoFromFJ(sid);
   }
 
   public static boolean createAccount(String phone, String pass) {
     return SanGuoDAO.createAccount(phone, pass);
   }
 
   public static boolean insertFightLogs(int player1, int player2, int type, int win, int bet) {
     return SanGuoDAO.insertFightLogs(player1, player2, type, win, bet);
   }
 
   public static AllyBean getAllyBean(int id) {
     AllyBean bean = null;
     String key = "getAllyBean|" + id;
     if ((bean = (AllyBean)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = SanGuoDAO.getAllyBean(id);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static CorpsBean getCorpsInfo(int corpsid)
   {
     CorpsBean bean = null;
     String key = "getCorpsInfo|" + corpsid;
     if ((bean = (CorpsBean)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = SanGuoDAO.getCorpsInfo(corpsid);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static String updateUserUsername(String newusername, String oldusername, String pass) {
     if ((newusername == null) || (newusername.trim().length() == 0) || (newusername.length() > 20))
       return "请输入新帐号";
     if ((pass == null) || (pass.trim().length() == 0) || (pass.length() > 20))
       return "请输入密码";
     if (SanGuoDAO.getUidByPhone(newusername) > 0)
       return "该帐户已存在,请重新输入.";
     if (!SanGuoUtil.isNumericWord(newusername)) {
       return "请输入数字或英文字母.";
     }
     newusername = newusername.trim();
     pass = pass.trim();
     if (SanGuoDAO.updateUserUsername(newusername, oldusername, pass)) {
       return null;
     }
     return "密码错误,帐户修改失败！";
   }
 
   public static String updateUserPassword(int userid, String curpass, String newpass)
   {
     if ((curpass == null) || (curpass.length() == 0) || (curpass.length() > 20))
       return "请输入当前密码";
     if ((newpass == null) || (newpass.length() == 0) || (newpass.length() > 20)) {
       return "请输入新的密码";
     }
     if (SanGuoDAO.updateUserPassword(userid, curpass, newpass)) {
       RoleDAO.deleteSid(userid);
       return null;
     }
     return "当前密码错误,密码修改失败";
   }
 
   public static int getUserLastSysMessId(int roleid)
   {
     return SanGuoDAO.getUserLastSysMessId(roleid);
   }
 
   public static void updateUserLastSysMessageId(int uid) {
     SanGuoDAO.updateUserLastSysMessageId(uid, getSystemMessageLastId());
   }
 
   public static int getSystemMessageLastId() {
     Integer id = null;
     String key = "getSystemMessageLastId";
     if ((id = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       id = Integer.valueOf(SanGuoDAO.getSystemMessageLastId());
       FluctuantCache.getInstance().putCacheObject(key, id);
     }
     return id.intValue();
   }
 
   public static int getFightNum(int roleCurLvl) {
     Integer exp = null;
     String key = "getFightNum|" + roleCurLvl;
     if ((exp = (Integer)PermanentCache.getInstance().getCacheObject(key)) == null) {
       exp = Integer.valueOf(Formulary.getFightNum(roleCurLvl));
       PermanentCache.getInstance().putCacheObject(key, exp);
     }
     return exp.intValue();
   }
 
   public static int getNextLvlNeedExpCount(int roleCurLvl)
   {
     Integer exp = null;
     String key = "getNextLvlNeedExpCount|" + roleCurLvl;
     if ((exp = (Integer)PermanentCache.getInstance().getCacheObject(key)) == null) {
       exp = Integer.valueOf(Formulary.getNextLvlNeedExpCount(roleCurLvl + 1));
       PermanentCache.getInstance().putCacheObject(key, exp);
     }
     return exp.intValue();
   }
 
   public static int getCortegeTalentLvlLimit(int roletype, int curLvl)
   {
     int lvl = curLvl;
     if (roletype < 10)
       lvl = curLvl;
     else if (roletype < 100)
       lvl = 120;
     else if (roletype < 1000)
       lvl = 140;
     else if (roletype < 10000) {
       lvl = 160;
     }
     return lvl;
   }
 
   public static int getLvlByCurExp(int curExp)
   {
     return Formulary.getLvlByCurExp(curExp);
   }
 
   public static int getLvlByTalentExp(int taExp)
   {
     return Formulary.getLvlByTalentExp(taExp);
   }
 
   public static int getCurLvlNeedExpCount(int roleCurLvl)
   {
     Integer exp = null;
     String key = "getCurLvlNeedExpCount|" + roleCurLvl;
     if ((exp = (Integer)PermanentCache.getInstance().getCacheObject(key)) == null) {
       exp = Integer.valueOf(Formulary.getNextLvlNeedExpCount(roleCurLvl));
       PermanentCache.getInstance().putCacheObject(key, exp);
     }
     return exp.intValue();
   }
 
   public static int getStandarExp(int roleCurLvl) {
     Integer exp = null;
     String key = "getStandarExp|" + roleCurLvl;
     if ((exp = (Integer)PermanentCache.getInstance().getCacheObject(key)) == null) {
       exp = Integer.valueOf(Formulary.getStandarExp(roleCurLvl));
       PermanentCache.getInstance().putCacheObject(key, exp);
     }
     return exp.intValue();
   }
 
   public static int getUpLvlExp(int roleCurLvl) {
     Integer exp = null;
     String key = "getUpLvlExp|" + roleCurLvl;
     if ((exp = (Integer)PermanentCache.getInstance().getCacheObject(key)) == null) {
       exp = Integer.valueOf(Formulary.getUpdateNeedExp(roleCurLvl));
       PermanentCache.getInstance().putCacheObject(key, exp);
     }
     return exp.intValue();
   }
 
   public static int getUpTalentLvlExp(int talentLvl) {
     Integer exp = null;
     String key = "getUpTalentLvlExp|" + talentLvl;
     if ((exp = (Integer)PermanentCache.getInstance().getCacheObject(key)) == null) {
       exp = Integer.valueOf(Formulary.getTalentUpdateNeedExp(talentLvl));
       PermanentCache.getInstance().putCacheObject(key, exp);
     }
     return exp.intValue();
   }
 
   public static void insertRoleSiteLog(int roleid, int site_id, int from_side, int from_side2)
   {
     if (!SanGuoDAO.insertRoleCurSite(roleid, site_id, from_side, from_side2))
       SanGuoDAO.updateRoleSite(roleid, site_id, from_side, from_side2);
   }
 
   public static SkillGradeProfile getSkillProfileByGrade(int skillid, int grade)
   {
     SkillGradeProfile bean = null;
     String key = "SGgetSkillProfileByGrade|" + skillid + "|" + grade;
     if ((bean = (SkillGradeProfile)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = SanGuoDAO.getSkillProfileByGrade(skillid, grade);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static void terminateSkillCache(int userid, int skillid)
   {
     FluctuantCache.getInstance().terminateCacheObject("SGgetUserSkillBySkillid|" + userid + "|" + skillid);
   }
 
   public static MapPosBean changeRolePostion(int roleid, int exitid, Session ses)
   {
     String pos = exitid;
     MapPosBean posbean = SanGuoDAO.getPosBeanByEid(pos);
 
     if (posbean.getB_lvl() <= User.getLvl(ses.getSid()))
     {
       SanGuoDAO.updateRolePostion(roleid, posbean.getX(), posbean.getY());
     }
 
     return posbean;
   }
 
   public static ArrayList<SitePlunder> getAllSitePlunder()
   {
     ArrayList list = null;
     String key = "getAllSitePlunder";
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = SanGuoDAO.getAllSitePlunder();
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void broadcastOnlinePlayer(int blvl, int elvl, String content, int site_id) {
     for (Enumeration e = Session.getSessions(); e.hasMoreElements(); ) {
       Session sess = (Session)e.nextElement();
       if ((sess != null) && (
         ((blvl == 0) && (elvl == 0)) || ((User.getLvl(sess.getSid()) > 15) && (User.getLvl(sess.getSid()) <= elvl) && 
         (sess.getRoleid() > 0) && (Mine_Logic.getUserQBCount(sess.getRoleid()) < 3))))
       {
         ChatLogic.addSystemMessage(sess.getRoleid(), content);
 
         UserHeadInfo.addHeadInfo(sess.getRoleid(), "'宝藏'已开放", 300, 2, "", 0, 0, 0, 0, 0, 0, 
           "进入抢宝", 201, 9, site_id, 0, 0, 0);
       }
     }
   }
 
   public static ArrayList<ArmingBean> getTreasureArming(int begin, int length)
   {
     ArrayList list = null;
     String key = "getTreasureArming|" + begin;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = SanGuoDAO.getTreasureArming(begin, length);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static int getKillNpcNum(int userid, int npcid)
   {
     return SanGuoDAO.getKillNpcNum(userid, npcid);
   }
 
   public static boolean descreatePlayerKillNpcNum(int userid, int npcid, int num) {
     return SanGuoDAO.descreatePlayerKillNpcNum(userid, npcid, num);
   }
 
   public static boolean increatePlayerKillNpcNum(int userid, int npcid, int num) {
     if (!SanGuoDAO.increatePlayerKillNpcNum(userid, npcid, num)) {
       SanGuoDAO.insertPlayerKillNpcLogs(userid, npcid, num);
     }
     return true;
   }
 
   public static boolean increatePlayerUseKoeNum(int userid, int goodsid, int num) {
     if (!SanGuoDAO.increatePlayerUseKoeNum(userid, goodsid, num)) {
       SanGuoDAO.insertPlayerUseKoeLogs(userid, goodsid, num);
     }
     return true;
   }
 
   public static ArrayList<UserBean> searchName(String name, int begin, int length)
   {
     return RoleDAO.searchName(name, begin, length);
   }
 
   public static String presentSilver(String sid, int touserid, int count) {
     String message = null;
     Session ses = Session.getSession(sid);
     if (ses != null) {
       if (User.getLvl(sid) >= 5) {
         if ((count > 0) && (count <= 10000)) {
           if (User.getRoleSilver(ses.getRoleid()) > count)
           {
             if (TempLogic.userAddMoney(ses.getRoleid(), -count, 61, 0, 0) == 1)
             {
               TempLogic.userAddMoney(touserid, count, 61, 0, 0);
               message = "成功向ID:" + touserid + "赠送" + count + "铜钱.";
             } else {
               message = "赠送失败，请重新操作.";
             }
           }
           else message = "你没有这么多铜钱可以赠送.";
         }
         else
           message = "超出范围!单次赠送铜钱数量在0-10000之间.";
       }
       else {
         message = "等级4级以上才能赠送铜钱！";
       }
     }
     return message;
   }
 
   public static int getMyAllOnlineFriendCount(int roleid) {
     Integer num = null;
     String key = "getMyAllOnlineFriendCount|" + roleid;
     if ((num = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       num = Integer.valueOf(RoleDAO.getOnlinFrienCount(roleid));
       FluctuantCache.getInstance().putCacheObject(key, num);
     }
     return num.intValue();
   }
   public static ArrayList<PrivateChat> getStranger(int userid) {
     ArrayList list = getMyAllFriend(userid);
     ArrayList stranger = new ArrayList();
     Hashtable chatList = ChatLogic.getPrivateChat(userid);
 
     if (chatList != null) {
       for (Enumeration e = chatList.elements(); e.hasMoreElements(); ) {
         PrivateChat chat = (PrivateChat)e.nextElement();
         boolean add = true;
         if (chat.getUserid() != userid) {
           for (UserInfo bean : list) {
             if (chat.getUserid() == bean.getId()) {
               add = false;
               break;
             }
           }
           if (add) {
             stranger.add(chat);
           }
         }
       }
     }
     return stranger;
   }
 
   public static ArrayList<Contacts> getRecentContactsCache(Session ses)
   {
     UserRole role = ses.getUserRole();
     if (role != null)
     {
       return role.getRecent();
     }
 
     return null;
   }
 
   public static ArrayList<Contacts> getRecentContacts(Session ses)
   {
     UserRole role = ses.getUserRole();
     ArrayList list = role.getRecent();
 
     if (list == null)
     {
       role.loadRecent();
       list = role.getRecent();
       return list;
     }
 
     return list;
   }
 
   public static void updateRecentContacts(Session ses, int peeruserid)
   {
     if (1000 == peeruserid)
     {
       return;
     }
 
     ArrayList recent_list = getRecentContacts(ses);
     if ((recent_list != null) && (recent_list.size() != 0))
     {
       for (Contacts it : recent_list) {
         if (it.getId() == peeruserid) {
           recent_list.remove(it);
           break;
         }
       }
     }
 
     Contacts contact = new Contacts();
     contact.setId(peeruserid);
     recent_list.add(0, contact);
   }
 
   public static void saveRecentContacts(Session ses)
   {
     ArrayList recent_list = new ArrayList();
 
     recent_list = getRecentContactsCache(ses);
     if ((recent_list == null) || (recent_list.size() == 0))
     {
       return;
     }
     SanGuoDAO.clearRecentContacts(ses.getUserId());
     SanGuoDAO.saveRecentContacts(ses.getUserId(), recent_list);
   }
 
   public static ArrayList<UserInfo> getMyAllOfflinFriend(int userid)
   {
     ArrayList list = getMyAllFriend(userid);
     ArrayList online = new ArrayList();
     for (UserInfo bean : list) {
       if (SiteLogic.getUserWhere(bean.getId()) == null) {
         online.add(bean);
       }
     }
     return online;
   }
 
   public static ArrayList<UserInfo> getMyAllOnlinFriend(int userid) {
     ArrayList list = getMyAllFriend(userid);
     ArrayList online = new ArrayList();
     for (UserInfo bean : list) {
       if (SiteLogic.getUserWhere(bean.getId()) != null) {
         online.add(bean);
       }
     }
     return online;
   }
 
   public static boolean increateHyd(int roleid, int friend_id, int hyd)
   {
     terminateMyAllFriendCache(roleid);
     return SanGuoDAO.increateHyd(roleid, friend_id, hyd);
   }
 
   public static boolean clearHyd(int roleid, int friend_id)
   {
     terminateMyAllFriendCache(roleid);
     return SanGuoDAO.clearHyd(roleid, friend_id);
   }
 
   public static boolean isMyMate(int roleid, int userid) {
     MateMemBean bean = MateLogic.getMateMemBeanByUserID(roleid);
     if (bean != null) {
       ArrayList list = MateLogic.getMateMemList(bean.getMate_id());
       for (MateMemBean aa : list) {
         if (aa.getUser_id() == userid) {
           return true;
         }
       }
     }
     return false;
   }
 
   public static UserInfo getMyFriend(int roleid, int friendid) {
     ArrayList list = getMyAllFriend(roleid);
     if (list.size() > 0) {
       for (UserInfo bean : list) {
         if (bean.getId() == friendid) {
           return bean;
         }
       }
     }
     return null;
   }
 
   public static boolean isMyFriend(int roleid, int friendid) {
     ArrayList list = getMyAllFriend(roleid);
     if (list.size() > 0) {
       for (UserInfo bean : list) {
         if (bean.getId() == friendid) {
           return true;
         }
       }
     }
     return false;
   }
 
   public static boolean allowSend(String content) {
     boolean f = false;
     String aaaa = "";
     for (int i = 0; i < aa.length; i++) {
       aaaa = aa[i];
       f = false;
       for (int j = 0; j < aaaa.length(); j++) {
         if (content.indexOf(aaaa.substring(j, j + 1)) >= 0) {
           f = true;
         } else {
           f = false;
           break;
         }
       }
       if (f) {
         return false;
       }
     }
     return true;
   }
 
   public static boolean allowName(String name) {
     boolean f = false;
     String aaaa = "";
     for (int i = 0; i < systemname.length; i++) {
       aaaa = systemname[i];
       f = false;
       for (int j = 0; j < aaaa.length(); j++) {
         if (name.indexOf(aaaa.substring(j, j + 1)) >= 0) {
           f = true;
         } else {
           f = false;
           break;
         }
       }
       if (f) {
         return false;
       }
     }
     return true;
   }
 
   public static boolean existUserName(String name) {
     if (getUserIdByName(name) > 0) {
       return true;
     }
     return false;
   }
 
   public static int getUserIdByName(String name) {
     return SanGuoDAO.getUserIdByName(name);
   }
 
   public static ArrayList<UserInfo> searchFrienByName(String searchkey, int begin, int length) {
     if ((searchkey != null) && (searchkey.trim().length() > 0)) {
       return SanGuoDAO.searchFrienByName(searchkey, begin, length);
     }
     return null;
   }
 
   public static boolean deletePlayerEnmity(int roleid, int enmity)
   {
     terminateMyEnmityCache(roleid);
     return SanGuoDAO.deletePlayerEnmity(roleid, enmity);
   }
 
   public static boolean insertPlayerEnmity(int roleid, int enmity) {
     terminateMyEnmityCache(roleid);
     return SanGuoDAO.insertPlayerEnmity(roleid, enmity);
   }
 
   public static void terminateMyEnmityCache(int roleid) {
     FluctuantCache.getInstance().terminateCacheObject("getMyEnmity|" + roleid);
   }
 
   public static boolean isMyEnmity(int myRoleid, int roleid) {
     ArrayList list = getMyAllEnmity(myRoleid);
     for (UserInfo userinfo : list) {
       if (userinfo.getId() == roleid) {
         return true;
       }
     }
     return false;
   }
 
   public static ArrayList<UserInfo> getMyAllEnmity(int roleid) {
     ArrayList list = null;
     String key = "getMyEnmity|" + roleid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = SanGuoDAO.getMyAllEnmity(roleid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<UserInfo> getMyAllFriend(int userid) {
     ArrayList list = null;
     String key = "getMyAllFriend|" + userid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = SanGuoDAO.getMyAllFriend(userid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void terminateMyAllFriendCache(int userid) {
     FluctuantCache.getInstance().terminateCacheObject("getMyAllOnlineFriendCount|" + userid);
     FluctuantCache.getInstance().terminateCacheObject("getMyAllFriend|" + userid);
     FluctuantCache.getInstance().terminateCacheObject("getMyAllOnlinFriend|" + userid);
   }
 
   public static boolean agreeAddFriend(String sid, int appuserid) {
     boolean oper_mk = false;
 
     Session ses = Session.getSession(sid);
     if (ses != null)
     {
       oper_mk = SanGuoDAO.updateFriendState(appuserid, ses.getRoleid());
       if (oper_mk) {
         UserHeadInfo.addHeadInfo_Type1(appuserid, "你已成功加" + ses.getUserBean().getName() + "为好友");
         terminateMyAllFriendCache(appuserid);
       }
     }
     return oper_mk;
   }
 
   public static void refuseAddFriend(String sid, int appuserid) {
     Session ses = Session.getSession(sid);
     if (ses != null)
       SanGuoDAO.deleteAddFriendApply(appuserid, ses.getRoleid());
   }
 
   public static boolean deleteFriend(int user_id, int friend_id)
   {
     terminateMyAllFriendCache(user_id);
     return SanGuoDAO.deleteFriend(user_id, friend_id);
   }
 
   public static void applyAddFriend(String sid, int friend) {
     Session ses = Session.getSession(sid);
     if (ses != null) {
       String content = "";
       if (isMyFriend(friend, ses.getRoleid()))
         content = "///" + SanGuoUtil.getContentUrl("1.同意", new StringBuilder("friend1.jsp?para=&amp;userid=").append(ses.getRoleid()).append("&amp;typeid=1").toString()) + "///" + 
           SanGuoUtil.getContentUrl("2.拒绝", new StringBuilder("friend1.jsp?para=&amp;userid=").append(ses.getRoleid()).append("&amp;typeid=2").toString());
       else {
         content = "///" + SanGuoUtil.getContentUrl("1.同意并加对方为好友", new StringBuilder("friend1.jsp?para=&amp;userid=").append(ses.getRoleid()).append("&amp;typeid=3").toString()) + "///" + 
           SanGuoUtil.getContentUrl("2.同意", new StringBuilder("friend1.jsp?para=&amp;userid=").append(ses.getRoleid()).append("&amp;typeid=1").toString()) + "///" + 
           SanGuoUtil.getContentUrl("3.拒绝", new StringBuilder("friend1.jsp?para=&amp;userid=").append(ses.getRoleid()).append("&amp;typeid=2").toString());
       }
 
       UserHeadInfo.addHeadInfo_Type3(friend, "玩家" + ses.getUserBean().getName() + "请求加你为好友.你是否同意?", "取消", 710, ses.getRoleid(), 2, 0, 0, 0, "同意", 710, ses.getRoleid(), 1, 0, 0, 0);
 
       SanGuoDAO.insertIntoFriend(ses.getRoleid(), friend);
     }
   }
 
   public static int getArenaFightFailCount(int roleid, int arenaid) {
     return SanGuoDAO.getArenaFightFailCount(roleid, arenaid);
   }
 
   public static boolean isPlayerArenaFight(int arenaid, int p1, int p2) {
     return SanGuoDAO.isPlayerArenaFight(arenaid, p1, p2);
   }
 
   public static int getArenaFightWinCount(int roleid, int arenaid) {
     return SanGuoDAO.getArenaFightWinCount(roleid, arenaid);
   }
 
   public static boolean increatePlayerFightJf_1(int arenaid, int player, int inc_jf) {
     return SanGuoDAO.increatePlayerFightJf_1(arenaid, player, inc_jf);
   }
 
   public static boolean increatePlayerFightJf(int arenaid, int player, int inc_jf) {
     return SanGuoDAO.increatePlayerFightJf(arenaid, player, inc_jf);
   }
 
   public static int getChiBiPlayerFightCount(int fightid, int playerid) {
     return SanGuoDAO.getChiBiPlayerFightCount(fightid, playerid);
   }
 
   public static ArrayList<HD_send_cortege> getChiBiPlayerFightCount3(int fightid) {
     return SanGuoDAO.getChiBiPlayerFightCount3(fightid);
   }
 
   public static ArrayList<HD_send_cortege> getChiBiPlayerFightCount3_2(int fightid) {
     return SanGuoDAO.getChiBiPlayerFightCount3_2(fightid);
   }
 
   public static ArrayList<HD_send_cortege> getChiBiPlayerFightCount3time(int fightid) {
     ArrayList list = new ArrayList();
     ArrayList list1 = getChiBiPlayerFightCount3(fightid);
     ArrayList list2 = getChiBiPlayerFightCount3_2(fightid);
     if (list1 != null) {
       list = new ArrayList(list1);
     }
     if (list2 != null) {
       for (int i = 0; i < list2.size(); i++) {
         HD_send_cortege hd = (HD_send_cortege)list2.get(i);
         if (list.size() > 0) {
           boolean ff = true;
           for (HD_send_cortege bean : list) {
             if (bean.getRoleid() == hd.getRoleid()) {
               bean.setCount(bean.getCount() + hd.getCount());
               ff = false;
               break;
             }
           }
           if (ff)
             list.add(hd);
         }
         else {
           list.add(hd);
         }
       }
     }
     return list;
   }
 
   public static int getArenaPlayerFightCount(int arenaid, int playerid)
   {
     return SanGuoDAO.getArenaPlayerFightCount(arenaid, playerid);
   }
 
   public static ArrayList<HD_send_cortege> getArenaPlayerFightCount3(int arenaid) {
     return SanGuoDAO.getArenaPlayerFightCount3(arenaid);
   }
 
   public static ArrayList<HD_send_cortege> getArenaPlayerFightCount3_2(int arenaid) {
     return SanGuoDAO.getArenaPlayerFightCount3_2(arenaid);
   }
 
   public static ArrayList<HD_send_cortege> getArenaPlayerFightCount3time(int arenaid) {
     ArrayList list = new ArrayList();
     ArrayList list1 = getArenaPlayerFightCount3(arenaid);
     ArrayList list2 = getArenaPlayerFightCount3_2(arenaid);
     if (list1 != null) {
       list = new ArrayList(list1);
     }
     if (list2 != null) {
       for (int i = 0; i < list2.size(); i++) {
         HD_send_cortege hd = (HD_send_cortege)list2.get(i);
         if (list.size() > 0) {
           boolean ff = true;
           for (HD_send_cortege bean : list) {
             if (bean.getRoleid() == hd.getRoleid()) {
               bean.setCount(bean.getCount() + hd.getCount());
               ff = false;
               break;
             }
           }
           if (ff)
             list.add(hd);
         }
         else {
           list.add(hd);
         }
       }
     }
     return list;
   }
 
   public static ArrayList<String[]> getRandArenaPlayer(int arenaid)
   {
     return SanGuoDAO.getRandArenaPlayer(arenaid);
   }
 
   public static ArrayList<ArenaTime> getArenaTimeList(int begin, int length) {
     return SanGuoDAO.getArenaTimeList(begin, length);
   }
 
   public static ArrayList<FightResult> getDuelFightLogs(int duelid, int begin, int length) {
     return SanGuoDAO.getDuelFightLogs(duelid, begin, length);
   }
 
   public static ArrayList<FightResult> getArenaFightMonthDetail(int player, int begin, int length) {
     return SanGuoDAO.getArenaFightMonthDetail(player, begin, length);
   }
 
   public static ArrayList<FightResult> getChiBiPlayerFightLogsDetail(int fightid, int player, int begin, int length) {
     return SanGuoDAO.getChiBiPlayerFightLogsDetail(fightid, player, begin, length);
   }
 
   public static ArrayList<FightResult> getArenaFightDetail(int arenaid, int player, int begin, int length) {
     return SanGuoDAO.getArenaFightDetail(arenaid, player, begin, length);
   }
 
   public static FightResult getArenaOrder(int arenaid, int playerid) {
     return SanGuoDAO.getArenaOrder(arenaid, playerid);
   }
 
   public static FightResult getAreanWinCount(int arenaid, int playerid) {
     FightResult bean = null;
     String key = "getAreanWinCount|" + arenaid + "|" + playerid;
     if ((bean = (FightResult)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = SanGuoDAO.getAreanWinCount(arenaid, playerid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static int getChiBiSieWinTimes(int fightid, int winer_side) {
     return SanGuoDAO.getChiBiSieWinTimes(fightid, winer_side);
   }
 
   public static ArrayList<FightResult> getChiBiResultBySide(int fightid, int side) {
     return SanGuoDAO.getChiBiResultBySide(fightid, side);
   }
 
   public static ArrayList<FightResult> getChiBiResult(int fightid, int begin, int length) {
     return SanGuoDAO.getChiBiResult(fightid, begin, length);
   }
 
   public static ArrayList<FightResult> getChiBiPlayerJf(int fightid) {
     return SanGuoDAO.getChiBiPlayerJf(fightid);
   }
 
   public static ArrayList<FightResult> getAreanWin(int arenaid, int begin, int length) {
     return SanGuoDAO.getAreanWin(arenaid, begin, length);
   }
 
   public static void increateChiBiPlayerJf(int fightid, int player, int inc_jf, String playername, int side) {
     if (!SanGuoDAO.increateChiBiPlayerFightJf(fightid, player, inc_jf))
       SanGuoDAO.insertChiBiFightPlayer(fightid, player, playername, inc_jf, side);
   }
 
   public static void increateAreaPlayerTimes(int arenaid, int player, String playername)
   {
     if (!SanGuoDAO.updateAreaPlayerTimes(arenaid, player))
       SanGuoDAO.insertArenaFightPlayer(arenaid, player, playername, SanGuoUtil.getRan(10));
   }
 
   public static boolean updateArenaFinishState(int id)
   {
     return SanGuoDAO.updateArenaFinishState(id);
   }
 
   public static boolean updateChiBiFinishState(int id) {
     return SanGuoDAO.updateChiBiFinishState(id);
   }
 
   public static boolean updateDuelFinishState(int id) {
     return SanGuoDAO.updateDuelFinishState(id);
   }
 
   public static boolean insertDuel() {
     return SanGuoDAO.insertDuel();
   }
 
   public static boolean insertChiBiTime() {
     return SanGuoDAO.insertChiBiTime();
   }
 
   public static boolean insertArena() {
     return SanGuoDAO.insertArena();
   }
 
   public static DuelBean getDuelTime() {
     return SanGuoDAO.getDuelTime();
   }
 
   public static ArenaTime getChiBiTime() {
     return SanGuoDAO.getChiBiTime();
   }
 
   public static ArenaTime getArenaTime() {
     return SanGuoDAO.getArenaTime();
   }
 
   public static void terminateFightCache()
   {
     FluctuantCache.getInstance().terminateCacheObject("getFightListList|0");
     FluctuantCache.getInstance().terminateCacheObject("getFightListList|1");
   }
 
   public static float addf(float v1, float v2)
   {
     BigDecimal b1 = new BigDecimal(v1);
 
     BigDecimal b2 = new BigDecimal(v2);
 
     return b1.add(b2).floatValue();
   }
 
   public static String getCoding(int userid)
   {
     String coding = SanGuoDAO.getUserCoding(userid, 0);
     if (coding.length() == 0) {
       coding = SanGuoDAO.getRandCoding();
       if (!SanGuoDAO.updateAct(userid, 0, coding)) {
         coding = "";
       }
     }
     if (coding.length() > 0) {
       return "你的激活码是" + coding;
     }
     return "出错,请重新操作！";
   }
 
   public static String act1(int roleid, int lvl, String coding)
   {
     boolean a = false;
     int acttype = 0;
     if ((lvl >= 20) && (lvl < 30))
       acttype = 1;
     else if (lvl >= 30) {
       acttype = 2;
     }
     if (acttype > 0) {
       a = SanGuoDAO.allowUserGet(roleid, acttype);
       if (a) {
         if (SanGuoDAO.isValidCoding(coding)) {
           if (SanGuoDAO.updateAct(roleid, acttype, coding)) {
             if (acttype == 1) {
               TempLogic.userAddGold(roleid, 20, 42, 0, 0);
               return "恭喜您,成功领取新手礼包,获得20金砖.";
             }if (acttype == 2) {
               TempLogic.userAddGold(roleid, 80, 42, 0, 0);
               return "恭喜您,成功领取新手礼包,获得80金砖.";
             }
           }
         }
         else return "对不起,你输入的激活码错误.";
       }
       else
         return "对不起,你已领过新手礼包.";
     }
     else {
       return "对不起,你目前还没达到领取礼包的级别要求,等你练到20级后再来领取吧.";
     }
     return "出错,请重新操作.";
   }
 
   public static ArrayList<MyGoodsBean> getGoodsRank(int goodsid) {
     ArrayList list = null;
     String key = "getGoodsRank|" + goodsid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       SanGuoDAO.insertGoodsRankTemp(goodsid);
       list = SanGuoDAO.getGoodsRank(goodsid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<MapPosBean> getMapInfo(int siteid) {
     ArrayList list = new ArrayList();
     String key = "getMapInfo|" + siteid;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = SanGuoDAO.getPosBeanBySiteid(siteid);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void clear_1H_Buf()
   {
     for (int lvl = 0; lvl < 130; lvl++)
     {
       String key = "getRateByLvl|" + lvl;
       PermanentCache.getInstance().terminateCacheObject(key);
     }
 
     for (int npc_id = 1; npc_id < 3000; npc_id++)
     {
       String key = "SGgetBestCortegeInfo|" + npc_id;
       PermanentCache.getInstance().terminateCacheObject(key);
     }
 
     for (int hyd = 0; hyd < 130; hyd++)
     {
       String key = "getRateByHyd_sex0|" + hyd;
       PermanentCache.getInstance().terminateCacheObject(key);
     }
 
     for (int money = 0; money < 600; money++)
     {
       String key = "getRateByCF_W|" + money;
       PermanentCache.getInstance().terminateCacheObject(key);
     }
   }
 
   public static ArrayList<Integer> getYXHD_role_list()
   {
     ArrayList list = new ArrayList();
     String key = "SGgetYXHD_role_list";
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(
       key)) == null) {
       list = SanGuoDAO.getYXHD_role_list();
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static boolean is_YXHD_role(int roleid)
   {
     ArrayList list = getYXHD_role_list();
     if ((list != null) && (list.size() > 0)) {
       for (Integer tmp_id : list)
       {
         if (tmp_id.intValue() == roleid)
         {
           return true;
         }
       }
     }
     return false;
   }
 
   public static boolean addMyQuestToUndeal(int roleid, String from_username, String message)
   {
     return SanGuoDAO.addMyQuestToUndeal(roleid, from_username, message);
   }
 
   public static ArrayList<GM_Deal_Msg> getUndealMSGList()
   {
     return SanGuoDAO.getUndealMSGList();
   }
 
   public static ArrayList<GM_Deal_Msg> getMyUndealList(int roleid)
   {
     return SanGuoDAO.getMyUndealList(roleid);
   }
 
   public static ArrayList<GM_Msg_Case> getMyCaseList(int roleid)
   {
     return SanGuoDAO.getMyCaseList(roleid);
   }
 
   public static ArrayList<GM_Msg_Case> getMyDealingCaseList(int roleid)
   {
     return SanGuoDAO.getMyDealingCaseList(roleid);
   }
 
   public static int getFinishState(int case_id)
   {
     return SanGuoDAO.getFinishState(case_id);
   }
 
   public static ArrayList<GM_Msg> getMyCaseDetails(int case_id)
   {
     return SanGuoDAO.getMyCaseDetails(case_id);
   }
 
   public static GM_Msg_Case getMyCase(int case_id)
   {
     return SanGuoDAO.getMyCase(case_id);
   }
 
   public static boolean addMoreDealQuest(int case_id, String message)
   {
     return SanGuoDAO.addMoreDealQuest(case_id, message);
   }
 
   public static boolean updateHasNew(int case_id)
   {
     return SanGuoDAO.updateHasNew(case_id);
   }
 
   public static boolean delMyDealQuest(int case_id)
   {
     return SanGuoDAO.delMyDealedQuest(case_id);
   }
 
   public static boolean delMyDealQuestForGM(int case_id)
   {
     return SanGuoDAO.delMyDealingQuestForGM(case_id);
   }
 
   public static boolean delMyUndealQuestById(int id)
   {
     return SanGuoDAO.delMyUndealQuestById(id);
   }
 
   public static boolean commentMyQuest(int case_id, int comment_lvl)
   {
     if (SanGuoDAO.hasComment(case_id, comment_lvl)) {
       return SanGuoDAO.commentMyQuest(case_id, comment_lvl + 10);
     }
     return SanGuoDAO.commentMyQuest(case_id, comment_lvl);
   }
 
   public static boolean newQuestNoSyn(int id)
   {
     return SanGuoDAO.newQuestNoSyn(id);
   }
 
   public static int roleBetaGoldInfo(int roleid)
   {
     int state = 0;
     if (!SanGuoDAO.insertRoleBetaGold(roleid)) {
       state = SanGuoDAO.roleBetaGoldInfo(roleid);
     }
     return state;
   }
 
   public static boolean updateRoleBetaGoldState(int roleid) {
     return SanGuoDAO.updateRoleBetaGoldState(roleid);
   }
 
   public static int[] getUserDownloadSiteCount(int roleid) {
     int[] aa = (int[])null;
     String key = "getUserDownloadSiteCount|" + roleid;
     if ((aa = (int[])FluctuantCache.getInstance().getCacheObject(key)) == null) {
       aa = SanGuoDAO.getUserDownloadSiteCount(roleid);
       FluctuantCache.getInstance().putCacheObject(key, aa);
     }
     return aa;
   }
 
   public static boolean insertUserDownloadSiteCount(int roleid, int count) {
     FluctuantCache.getInstance().terminateCacheObject("getUserDownloadSiteCount|" + roleid);
     return SanGuoDAO.insertUserDownloadSiteCount(roleid, count);
   }
 
   public static boolean updateUserDownloadSiteCount(int roleid, int count) {
     FluctuantCache.getInstance().terminateCacheObject("getUserDownloadSiteCount|" + roleid);
     return SanGuoDAO.updateUserDownloadSiteCount(roleid, count);
   }
 
   public static boolean updateUserDownloadFinishPrizeCount(int roleid) {
     FluctuantCache.getInstance().terminateCacheObject("getUserDownloadSiteCount|" + roleid);
     return SanGuoDAO.updateUserDownloadFinishPrizeCount(roleid);
   }
 
   public static void broadcastOnlinePlayerQiangBao(int blvl, int elvl, int site_id) {
     for (Enumeration e = Session.getSessions(); e.hasMoreElements(); ) {
       Session sess = (Session)e.nextElement();
       int trueblvl = 0;
       if (blvl > 0) {
         trueblvl = blvl / 10;
       }
       if ((sess != null) && (
         ((blvl == 0) && (elvl == 0)) || ((User.getLvl(sess.getSid()) > blvl) && (User.getLvl(sess.getSid()) <= elvl) && (User.getLvl(sess.getSid()) >= 15) && 
         (sess.getRoleid() > 0) && (Mine_Logic.getUserQBCount(sess.getRoleid()) < 3))))
       {
         ArrayList headinfolist = UserHeadInfo.getHeadInfo(sess.getRoleid());
         long time = 0L;
         try {
           time = ((Long)sess.getAttribute("qiangbaotime")).longValue();
         } catch (Exception e2) {
           time = 0L;
         }
         if (trueblvl <= 3) {
           if (System.currentTimeMillis() - time > 6600000L) {
             UserHeadInfo.addHeadInfo_Type2(sess.getRoleid(), "'抢宝'已开放", "进入", 1437, 22, 0, 0, 0, 0);
             sess.setAttribute("qiangbaotime", Long.valueOf(System.currentTimeMillis()));
           }
         } else if ((trueblvl > 3) && (trueblvl <= 6)) {
           if (System.currentTimeMillis() - time > 6600000L) {
             UserHeadInfo.addHeadInfo_Type2(sess.getRoleid(), "'抢宝'已开放", "进入", 1437, 85, 0, 0, 0, 0);
             sess.setAttribute("qiangbaotime", Long.valueOf(System.currentTimeMillis()));
           }
         } else if (trueblvl == 7) {
           if (System.currentTimeMillis() - time > 6600000L) {
             UserHeadInfo.addHeadInfo_Type2(sess.getRoleid(), "'抢宝'已开放", "进入", 1437, 76, 0, 0, 0, 0);
             sess.setAttribute("qiangbaotime", Long.valueOf(System.currentTimeMillis()));
           }
         } else if (trueblvl == 8) {
           if (System.currentTimeMillis() - time > 6600000L) {
             UserHeadInfo.addHeadInfo_Type2(sess.getRoleid(), "'抢宝'已开放", "进入", 1437, 76, 0, 0, 0, 0);
             sess.setAttribute("qiangbaotime", Long.valueOf(System.currentTimeMillis()));
           }
         } else if ((trueblvl == 9) && 
           (System.currentTimeMillis() - time > 6600000L)) {
           UserHeadInfo.addHeadInfo_Type2(sess.getRoleid(), "'抢宝'已开放", "进入", 1437, 75, 0, 0, 0, 0);
           sess.setAttribute("qiangbaotime", Long.valueOf(System.currentTimeMillis()));
         }
       }
     }
   }
 
   public static int getUserDuelWinCount(int roleid, int duelid)
   {
     return SanGuoDAO.getUserDuelWinCount(roleid, duelid);
   }
 
   public static ArrayList<MAF_Player> getArenaPlayerMonthWinForMAF(int year, int month) {
     ArrayList list = null;
     String key = "getArenaPlayerMonthWin|" + year + "|" + month;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = SanGuoDAO.getArenaPlayerMonthWinForMAF(year, month);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.SanGuoLogic
 * JD-Core Version:    0.6.2
 */