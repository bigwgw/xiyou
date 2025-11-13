 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.HeadInfo;
 import com.game.xiyou.bean.NpcDialog;
 import com.game.xiyou.bean.UserMission;
 import com.game.xiyou.fight.ArenaSessionManager;
 import com.game.xiyou.fight.ChiBiFightManager;
 import com.game.xiyou.fight.DuelFightManager;
 import com.game.xiyou.fight.GameDaXiao;
 import com.game.xiyou.fight.SectFightManager;
 import com.game.xiyou.fight.Sect_qualification;
 import com.game.xiyou.fight.ShenQuanManager;
 import com.game.xiyou.manager.Session;
 import com.sjgo5.forum.Util;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.Enumeration;
 import java.util.Hashtable;
 
 public class UserHeadInfo
 {
   private static Hashtable infos = new Hashtable();
 
   private static Hashtable msginfos = new Hashtable();
 
   public static Enumeration getInfo() {
     if (infos != null) {
       return infos.elements();
     }
     return null;
   }
 
   public static Enumeration getMsginfos() {
     if (msginfos != null) {
       return msginfos.elements();
     }
     return null;
   }
 
   public static void addHeadInfo(int touserid, String url, String title, int second)
   {
   }
 
   public static void addHeadInfo(int touserid, String url, String title)
   {
   }
 
   public static void addHeadInfo(int touserid, String title, int second)
   {
   }
 
   public static void addHeadInfo(int touserid, String content, int second, int type, String but_c_name, int act_c_id, int c_p1, int c_p2, int c_p3, int c_p4, int c_p5, String but_name, int act_id, int p1, int p2, int p3, int p4, int p5)
   {
     ArrayList list = null;
     if (infos.containsKey(Integer.valueOf(touserid))) {
       list = (ArrayList)infos.get(Integer.valueOf(touserid));
     } else {
       list = new ArrayList();
       infos.put(Integer.valueOf(touserid), list);
     }
     list.add(new HeadInfo(content, System.currentTimeMillis(), 1000 * second, type, 
       but_c_name, act_c_id, c_p1, c_p2, c_p3, c_p4, c_p5, 
       but_name, act_id, p1, p2, p3, p4, p5));
   }
 
   public static void addSendInfo(int touserid, String content, int second, int type, String but_c_name, int act_c_id, int c_p1, int c_p2, int c_p3, int c_p4, int c_p5, String but_name, int act_id, int p1, int p2, int p3, int p4, int p5)
   {
     Hashtable hash = null;
     ArrayList list = null;
     if (msginfos.containsKey(Integer.valueOf(touserid))) {
       list = (ArrayList)msginfos.get(Integer.valueOf(touserid));
     } else {
       list = new ArrayList();
       msginfos.put(Integer.valueOf(touserid), list);
     }
     list.add(new HeadInfo(content, System.currentTimeMillis(), 1000 * second, type, 
       but_c_name, act_c_id, c_p1, c_p2, c_p3, c_p4, c_p5, 
       but_name, act_id, p1, p2, p3, p4, p5));
   }
 
   public static void addHeadInfo_Type1(int touserid, String content, int second)
   {
     addHeadInfo(touserid, content, second, 1, "", 0, 0, 0, 0, 0, 0, "", 0, 0, 0, 0, 0, 0);
   }
 
   public static void addHeadInfo_Type1(int touserid, String content) {
     addHeadInfo(touserid, content, 1200, 1, "", 0, 0, 0, 0, 0, 0, "", 0, 0, 0, 0, 0, 0);
   }
 
   public static void addSendInfo_Type1(int touserid, String content) {
     addSendInfo(touserid, content, 1200, 1, "", 0, 0, 0, 0, 0, 0, "", 0, 0, 0, 0, 0, 0);
   }
 
   public static void addHeadInfo_Type3(int touserid, String content, String but_c_name, int act_c_id, int c_p1, int c_p2, int c_p3, int c_p4, int c_p5, String but_name, int act_id, int p1, int p2, int p3, int p4, int p5)
   {
     addHeadInfo(touserid, content, 1200, 3, but_c_name, act_c_id, c_p1, c_p2, c_p3, c_p4, c_p5, 
       but_name, act_id, p1, p2, p3, p4, p5);
   }
 
   public static void addSendInfo_Type3(int touserid, String content, String but_c_name, int act_c_id, int c_p1, int c_p2, int c_p3, int c_p4, int c_p5, String but_name, int act_id, int p1, int p2, int p3, int p4, int p5)
   {
     addSendInfo(touserid, content, 1200, 3, but_c_name, act_c_id, c_p1, c_p2, c_p3, c_p4, c_p5, 
       but_name, act_id, p1, p2, p3, p4, p5);
   }
 
   public static void addHeadInfo_Type2(int touserid, String content, String but_name, int act_id, int p1, int p2, int p3, int p4, int p5)
   {
     addHeadInfo(touserid, content, 1200, 2, "", 0, 0, 0, 0, 0, 0, 
       but_name, act_id, p1, p2, p3, p4, p5);
   }
 
   public static void addSendInfo_Type2(int touserid, String content, String but_name, int act_id, int p1, int p2, int p3, int p4, int p5)
   {
     addSendInfo(touserid, content, 1200, 2, but_name, act_id, p1, p2, p3, p4, p5, "", 0, 0, 0, 0, 0, 0);
   }
 
   public static HeadInfo getHeadInfo(int userid, int infoid) {
     ArrayList list = getHeadInfo(userid);
     HeadInfo info = null;
     if (list != null) {
       if ((list.size() > 0) && 
         (list.get(infoid) != null)) {
         info = (HeadInfo)list.remove(infoid);
       }
 
       if (list.size() == 0) {
         infos.remove(Integer.valueOf(userid));
       }
     }
     return info;
   }
 
   public static void cleearInfo(int userid) {
     if (infos.containsKey(Integer.valueOf(userid)))
       infos.remove(Integer.valueOf(userid));
   }
 
   public static void cleearMsgInfo(int userid)
   {
     if (msginfos.containsKey(Integer.valueOf(userid)))
       msginfos.remove(Integer.valueOf(userid));
   }
 
   public static boolean showInfo(int begin, int end)
   {
     int a = Integer.parseInt(Util.formatTime(new Date().getTime(), "HH"));
     if ((a >= begin) && (a < end)) {
       return true;
     }
     return false;
   }
 
   public static String getHeadShowInfo(int roleid, String username, String para) {
     StringBuffer sb = new StringBuffer();
     if (User.getLvl(para) >= 10)
     {
       DuelFightManager.isOpen();
 
       if (Sect_qualification.isFighting()) {
         addHeadInfo_Type2(roleid, "'派战资格赛'进行中", "进入", 1437, 41, 0, 0, 0, 0);
       }
 
       if (ArenaSessionManager.isOpen()) {
         addHeadInfo_Type2(roleid, "'武神斗'已开放", "进入", 1437, 42, 0, 0, 0, 0);
       }
 
       if (SectFightManager.isEnterTime()) {
         addHeadInfo_Type2(roleid, "'教派大战'进行中", "进入", 1437, 46, 0, 0, 0, 0);
       }
 
       GameDaXiao.isStart();
 
       if (ShenQuanManager.isOpen()) {
         addHeadInfo_Type2(roleid, "'妙手神拳'已开放", "进入", 1700, 0, 0, 0, 0, 0);
       }
       if (DuelFightManager.isOpen()) {
         addHeadInfo_Type2(roleid, "'修罗杀阵'进行中", "进入", 1437, 87, 0, 0, 0, 0);
       }
 
       if (ChiBiFightManager.isOpen()) {
         addHeadInfo_Type2(roleid, "'大闹天宫'进行中", "进入", 1437, 50, 0, 0, 0, 0);
       }
 
       GameDaXiao.isStart();
 
       MAF_Single_Logic.isRunning();
     }
 
     if ((User.getLvl(para) >= 30) && (showInfo(9, 10)))
     {
       addHeadInfo_Type2(roleid, "'挖宝'已开放", "进入", 1437, 44, 0, 0, 0, 0);
     }
 
     return sb.toString();
   }
 
   public static String getMainMissionWarning(String para) {
     Session ses = Session.getSessionBySid(para);
     if (ses != null) {
       ArrayList list = Mission.getUserAllUnDoneMission(ses.getRoleid());
       for (UserMission bean : list) {
         if (Mission.isMainMission(bean.getMissionid())) {
           NpcDialog dialog = Mission.getMissionDescr(ses.getRoleid(), bean.getMissionid());
           if (dialog != null) {
             return "<img src='tixing.gif' alt='*'/>" + SanGuoUtil.formatAll(dialog.getDescr(), "", para) + "<br/>";
           }
           dialog = Mission.getSiteMissionDescr(ses.getRoleid(), bean.getMissionid());
           if (dialog != null) {
             return "<img src='tixing.gif' alt='*'/>" + SanGuoUtil.formatAll(dialog.getDescr(), "", para) + "<br/>";
           }
         }
       }
     }
 
     return "";
   }
 
   public static ArrayList<HeadInfo> getHeadInfo(int userid) {
     if (infos.containsKey(Integer.valueOf(userid))) {
       return (ArrayList)infos.get(Integer.valueOf(userid));
     }
     return null;
   }
 
   public static ArrayList<HeadInfo> getSendInfo(int userid)
   {
     if (msginfos.containsKey(Integer.valueOf(userid))) {
       return (ArrayList)msginfos.get(Integer.valueOf(userid));
     }
     return null;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.UserHeadInfo
 * JD-Core Version:    0.6.2
 */