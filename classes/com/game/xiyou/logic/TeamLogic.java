 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.ChatRecord;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.TeamMember;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.manager.Session;
 import com.sjgo5.forum.Util;
 import com.sjgo5.forum.bean.UserBean;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.Enumeration;
 import java.util.Hashtable;
 
 public class TeamLogic
 {
   private static Hashtable chats = new Hashtable();
   private static long rid = 0L;
 
   public static boolean allowInvieJoin(int inviteuser, int userid) { boolean allow = false;
     TeamSession s = TeamSession.getMyTeam(inviteuser);
     if ((s == null) || (s.getCaptainId() == inviteuser)) {
       s = TeamSession.getMyTeam(userid);
       if (s == null) {
         allow = true;
       }
     }
     return allow;
   }
 
   public static int enterFight(String sid)
   {
     return 0;
   }
 
   public static TeamSession createTeam(String sid) {
     Session ses = Session.getSession(sid);
     TeamSession team = null;
     if (ses != null) {
       team = TeamSession.getMyTeam(ses.getRoleid());
       if (team == null) {
         team = new TeamSession(ses.getRoleid(), User.getRoleName(sid), User.getLvl(sid), User.getSex(sid), User.getRoleType(sid), "");
       }
     }
     return team;
   }
 
   public static void applyJoin(String sid, String key) {
     Session ses = Session.getSession(sid);
     if (ses != null)
       TeamSession localTeamSession = TeamSession.getTeam(key);
   }
 
   public static String inviteJoin(String sid, int userid)
   {
     String message = null;
     Session ses = Session.getSession(sid);
     if (ses != null) {
       TeamSession team = createTeam(sid);
       if (allowInvieJoin(ses.getRoleid(), userid)) {
         if (User.loadUserRole(userid).getLvl() >= 15)
         {
           UserHeadInfo.addHeadInfo_Type3(userid, ses.getUserBean().getName() + "邀请你加入队伍,加入队伍后双方会有经验贡献", 
             "加入队伍", 4208, team.getCaptainId(), userid, 1, 0, 0, 
             "拒绝加入", 4208, team.getCaptainId(), userid, 0, 0, 0);
 
           message = "邀请加入队伍请求已发送给对方，请等待对方确认！";
         } else {
           message = "对方要大于15级才能加入队伍！";
         }
       }
       else message = "对方跟你不在同一场景或已加入队伍了！";
     }
 
     return message;
   }
 
   public static void fallOut(String sid)
   {
     Session ses = Session.getSession(sid);
     if (ses != null) {
       TeamSession team = TeamSession.getMyTeam(ses.getRoleid());
       if (team != null) {
         TeamSession.fallOut(ses.getRoleid());
         UserHeadInfo.addHeadInfo_Type1(team.getCaptainId(), User.getRoleName(sid) + "已离开队伍！");
       }
     }
   }
 
   public static void expelMembers(String sid, int playerid)
   {
     Session ses = Session.getSession(sid);
     if (ses != null) {
       TeamSession team = TeamSession.getMyTeam(ses.getRoleid());
       if ((team != null) && (team.getCaptainId() == ses.getRoleid()))
         for (Enumeration e = team.getMembers(); e.hasMoreElements(); ) {
           TeamMember member = (TeamMember)e.nextElement();
           if ((member != null) && (playerid == member.getId())) {
             TeamSession.fallOut(playerid);
             break;
           }
         }
     }
   }
 
   public static void broadcastTeamMess(TeamSession team, String content)
   {
     for (Enumeration e = team.getMembers(); e.hasMoreElements(); ) {
       TeamMember member = (TeamMember)e.nextElement();
       if (member != null)
       {
         UserHeadInfo.addHeadInfo_Type1(member.getId(), content);
       }
     }
   }
 
   public static void broadcastTeamMemberMess(TeamSession team, String content) { for (Enumeration e = team.getMembers(); e.hasMoreElements(); ) {
       TeamMember member = (TeamMember)e.nextElement();
       if ((member != null) && 
         (member.getId() != team.getCaptainId()))
         UserHeadInfo.addHeadInfo_Type1(member.getId(), content);
     }
   }
 
   public static String breakTeam(String sid, String key)
   {
     String message = null;
     Session ses = Session.getSession(sid);
     if (ses != null) {
       TeamSession team = TeamSession.getTeam(key);
       if ((team != null) && (team.getCaptainId() == ses.getRoleid())) {
         broadcastTeamMemberMess(team, "队长[" + team.getCaptainName() + "]已解散队伍！");
         TeamSession.breakTeam(key);
         message = "队伍已解散！";
       } else {
         message = "只有队长才能解散队伍.";
       }
     }
     return message;
   }
   public static void sendFightMessage(String sid) {
     Session ses = Session.getSession(sid);
     if (ses != null) {
       TeamSession team = TeamSession.getMyTeam(ses.getRoleid());
       if (team != null) {
         SiteBean captainWhere = SiteLogic.getUserWhere(team.getCaptainId());
         if ((team != null) && (team.getCaptainId() == ses.getRoleid()))
           for (Enumeration e = team.getMembers(); e.hasMoreElements(); ) {
             TeamMember member = (TeamMember)e.nextElement();
 
             if ((member != null) && (member.getId() != team.getCaptainId()) && (captainWhere.getId() != SiteLogic.getUserWhere(member.getId()).getId()))
               UserHeadInfo.addHeadInfo(member.getId(), "", "队伍正在[" + captainWhere.getName() + "]战斗,赶快去加入战斗.");
           }
       }
     }
   }
 
   public static void addTeamChat(int CaptainId, int fuserid, String fname, int tuserid, String tname, String content)
   {
     if ((content != null) && (content.trim().length() > 0))
       addChat("team|" + CaptainId, fuserid, fname, tuserid, tname, content);
   }
 
   private static void addChat(String key, int fuserid, String fname, int tuserid, String tname, String content)
   {
     ArrayList list = (ArrayList)chats.get(key);
     if (list == null) {
       list = new ArrayList();
       chats.put(key, list);
     }
     if (list.size() >= 100) {
       list.remove(0);
     }
     ChatRecord chat = new ChatRecord(fuserid, fname, tuserid, tname, 
       content, Util.formatTime(new Date().getTime(), "HH:mm"), System.currentTimeMillis());
     list.add(chat);
     chat.setId(++rid);
     chats.put(key + "|" + "lasttime", Long.valueOf(System.currentTimeMillis()));
   }
 
   public static void clearchat(String key)
   {
     ArrayList list = (ArrayList)chats.get(key);
     if (list != null)
       chats.remove(key);
   }
 
   private static ArrayList<ChatRecord> getChat(String key) {
     return (ArrayList)chats.get(key);
   }
 
   public static ArrayList<ChatRecord> getTeamChat(int CaptainId, int begin, int length)
   {
     ArrayList temp = getChat("team|" + CaptainId);
 
     ArrayList list = new ArrayList();
     if (temp != null) {
       for (int i = temp.size() - 1 - begin * length; (i >= 0) && 
         (length > 0); 
         length--) {
         list.add((ChatRecord)temp.get(i));
 
         i--;
       }
     }
 
     return list;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.TeamLogic
 * JD-Core Version:    0.6.2
 */