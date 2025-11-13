 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.TeamBean;
 import com.game.xiyou.bean.TeamEmpiricalValue;
 import com.game.xiyou.bean.TeamMember;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.manager.Session;
 import com.mag8.game.Util;
 import java.util.ArrayList;
 import java.util.Collections;
 import java.util.Date;
 import java.util.Enumeration;
 import java.util.Hashtable;
 import java.util.Random;
 
 public class TeamSession
 {
   private static Hashtable teams = new Hashtable();
   private static Hashtable memberIndex = new Hashtable();
   private static Object lock = new Object();
   private static int rid = 0;
   private Hashtable members = new Hashtable();
 
   private Hashtable apply_members = new Hashtable();
   private static Hashtable Empirical = new Hashtable();
   private String key;
   private int captainId;
   private String captainName;
   private String intro;
   private int captaingrade;
   private String fightkey;
   private int site;
 
   public TeamSession(int captainId, String captainName, int grade, int sex, int roletype, String intro)
   {
     if (!memberIndex.containsKey(Integer.valueOf(captainId))) {
       this.captainId = captainId;
       this.captainName = captainName;
       this.intro = intro;
       this.captaingrade = grade;
       this.key = addTeam(this);
       joinTeam(captainId, captainName, grade, sex, roletype, this.key);
     }
   }
 
   public TeamSession()
   {
   }
 
   public void setFightState(int roleid, boolean fight) {
     if (this.members.containsKey(Integer.valueOf(roleid))) {
       TeamMember member = (TeamMember)this.members.get(Integer.valueOf(roleid));
       member.setFight(fight);
     }
   }
 
   public void setAllMemeberFightState(boolean fight) {
     for (Enumeration e = getMembers(); e.hasMoreElements(); ) {
       TeamMember member = (TeamMember)e.nextElement();
       if (member != null)
         member.setFight(fight);
     }
   }
 
   public void breakTeam()
   {
     for (Enumeration e = getMembers(); e.hasMoreElements(); ) {
       TeamMember member = (TeamMember)e.nextElement();
       if (member != null) {
         memberIndex.remove(Integer.valueOf(member.getId()));
       }
     }
     ChatLogic.clearTeamChats(this.key);
     this.members.clear();
   }
 
   public Enumeration getMembers() {
     return this.members.elements();
   }
   public Enumeration getApply_Members() {
     return this.apply_members.elements();
   }
   public int getApply_MemberCount() {
     return this.apply_members.size();
   }
 
   public int getMemberCount() {
     return this.members.size();
   }
 
   public int getCaptainId() {
     return this.captainId;
   }
 
   public String getCaptainName() {
     return this.captainName;
   }
 
   public String getIntro() {
     return this.intro;
   }
 
   public String getKey() {
     return this.key;
   }
 
   public int getCaptaingrade() {
     return this.captaingrade;
   }
 
   public String getFightkey() {
     return this.fightkey;
   }
 
   private static String getTeamKey() {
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
     if (teams.containsKey(key)) {
       return true;
     }
     return false;
   }
 
   private static String addTeam(TeamSession team) {
     synchronized (lock) {
       String key = getTeamKey();
       teams.put(key, team);
       return key;
     }
   }
 
   public static TeamSession getTeam(String key) {
     if (key == null) {
       return null;
     }
     return (TeamSession)teams.get(key);
   }
 
   public static Enumeration getTeams() {
     return teams.elements();
   }
 
   public static int getTeamCount() {
     return teams.size();
   }
 
   public static TeamSession getMyTeam(int userid) {
     String key = (String)memberIndex.get(Integer.valueOf(userid));
     TeamSession team = null;
     if (key != null) {
       team = getTeam(key);
     }
     return team;
   }
 
   public static boolean joinTeam(int roleid, String roleName, int grade, int sex, int roletype, String key)
   {
     if (!memberIndex.containsKey(Integer.valueOf(roleid))) {
       TeamSession team = getTeam(key);
       if ((team != null) && (team.getMemberCount() < 5)) {
         team.members.put(Integer.valueOf(roleid), new TeamMember(roleid, roleName, grade, sex, roletype));
         memberIndex.put(Integer.valueOf(roleid), key);
         return true;
       }
     }
     return false;
   }
 
   public static boolean joinapplyTeam(int roleid, String roleName, int grade, int sex, int roletype, String key)
   {
     if (!memberIndex.containsKey(Integer.valueOf(roleid))) {
       TeamSession team = getTeam(key);
       if ((team != null) && (team.getMemberCount() < 5)) {
         team.apply_members.put(Integer.valueOf(roleid), new TeamMember(roleid, roleName, grade, sex, roletype));
 
         return true;
       }
     }
     return false;
   }
 
   public static boolean add_mpirical_value(int roleid, int value, String key)
   {
     if (memberIndex.containsKey(Integer.valueOf(roleid))) {
       TeamSession team = getTeam(key);
       if (team != null)
       {
         add_mpirical_value("team|" + team.getCaptainId() + "|" + roleid, value * 5 / 100);
 
         for (Enumeration e = team.getMembers(); e.hasMoreElements(); ) {
           TeamMember member = (TeamMember)e.nextElement();
           if ((member != null) && (member.getId() != roleid)) {
             if (member.getId() == team.getCaptainId()) {
               if (Session.getSession(member.getId()) != null) {
                 User.setCacheExp(Session.getSession(member.getId()).getSid(), User.getExp(Session.getSession(member.getId()).getSid()) + value * 6 / 100);
                 member.setValue(member.getValue() + value * 6 / 100);
               }
             }
             else if (Session.getSession(member.getId()) != null) {
               User.setCacheExp(Session.getSession(member.getId()).getSid(), User.getExp(Session.getSession(member.getId()).getSid()) + value * 5 / 100);
               member.setValue(member.getValue() + value * 5 / 100);
             }
 
           }
           else if (Session.getSession(member.getId()) != null) {
             member.setOthervalue(member.getOthervalue() + value * 5 / 100);
             member.setCaptainvalue(member.getCaptainvalue() + value * 6 / 100);
           }
         }
 
         return true;
       }
     }
     return false;
   }
 
   private static void add_mpirical_value(String key, int value)
   {
     ArrayList list = (ArrayList)Empirical.get(key);
     if (list == null) {
       list = new ArrayList();
       Empirical.put(key, list);
     }
     TeamEmpiricalValue EV = new TeamEmpiricalValue(value, Util.formatTime(new Date().getTime(), "HH:mm"));
     list.add(EV);
     EV.setId(++rid);
   }
 
   public static void clearvalue(String key)
   {
     ArrayList list = (ArrayList)Empirical.get(key);
     if (list != null)
       Empirical.remove(key);
   }
 
   private static ArrayList<TeamEmpiricalValue> getValue(String key)
   {
     return (ArrayList)Empirical.get(key);
   }
 
   public static ArrayList<TeamEmpiricalValue> getTeamEmpiricalValue(int CaptainId, int roleid) {
     ArrayList temp = getValue("team|" + CaptainId + "|" + roleid);
     ArrayList list = new ArrayList();
     if (temp != null)
     {
       for (int i = temp.size() - 1; i >= 0; i--) {
         list.add((TeamEmpiricalValue)temp.get(i));
       }
     }
     return list;
   }
 
   public static ArrayList<TeamBean> get_troopsList(String sid, int siteid) {
     SiteBean captainwhere = null;
     ArrayList list = new ArrayList();
     ArrayList list1 = new ArrayList();
     for (Enumeration e = getTeams(); e.hasMoreElements(); ) {
       TeamSession teamSession = (TeamSession)e.nextElement();
       if ((teamSession != null) && (teamSession.getMemberCount() < 5))
       {
         if (Math.abs(teamSession.getCaptaingrade() - User.getLvl(sid)) < 10) {
           TeamBean bean = new TeamBean();
           bean.setId(teamSession.getCaptainId());
           bean.setLvl(teamSession.getCaptaingrade());
           bean.setName(teamSession.getCaptainName());
           bean.setMemberCount(teamSession.getMemberCount());
           list.add(bean);
         }
       }
       else if (teamSession.getMemberCount() == 5)
       {
         TeamBean bean = new TeamBean();
         bean.setId(teamSession.getCaptainId());
         bean.setLvl(teamSession.getCaptaingrade());
         bean.setName(teamSession.getCaptainName());
         bean.setMemberCount(teamSession.getMemberCount());
         list1.add(bean);
       }
     }
     if ((list != null) && 
       (list.size() != 0)) {
       Collections.sort(list, new Team_troopsList());
       list = (ArrayList)list.clone();
     }
 
     list.addAll(list1);
 
     return list;
   }
 
   public static void chat_info()
   {
     Enumeration e2;
     for (Enumeration e = getTeams(); e.hasMoreElements(); 
       e2.hasMoreElements())
     {
       TeamSession teamSession = (TeamSession)e.nextElement();
       e2 = teamSession.getMembers(); continue;
       TeamMember member2 = (TeamMember)e2.nextElement();
       int roleid = member2.getId();
       for (Enumeration e1 = teamSession.getMembers(); e1.hasMoreElements(); ) {
         TeamMember member1 = (TeamMember)e1.nextElement();
         if ((member1 != null) && 
           (member1.getId() == roleid) && 
           (member1.getOthervalue() != 0)) {
           TeamLogic.addTeamChat(teamSession.getCaptainId(), 1000, "系统", roleid, User.loadUserRole(roleid).getName(), User.loadUserRole(roleid).getName() + "给队员贡献" + member1.getOthervalue());
         }
 
       }
 
       for (Enumeration e3 = teamSession.getMembers(); e3.hasMoreElements(); ) {
         TeamMember member3 = (TeamMember)e3.nextElement();
         if ((member3 != null) && 
           (member3.getId() != roleid) && 
           (member3.getValue() != 0)) {
           UserHeadInfo.addHeadInfo_Type2(member3.getId(), "在10分钟内" + User.loadUserRole(roleid).getName() + "已经总共为你贡献" + member3.getValue() + "经验值", "回复", 1023, roleid, 0, 0, 0, 0);
 
           member3.setValue(0);
         }
       }
     }
   }
 
   public static void removeapplyTeam(int userid)
   {
     for (Enumeration e = getTeams(); e.hasMoreElements(); ) {
       TeamSession team = (TeamSession)e.nextElement();
       if (team != null)
         team.apply_members.remove(Integer.valueOf(userid));
     }
   }
 
   public static void refuseJoinTeam(int roleid, String roleName, String key)
   {
     if (!memberIndex.containsKey(Integer.valueOf(roleid))) {
       TeamSession team = getTeam(key);
       team.apply_members.remove(Integer.valueOf(roleid));
     }
   }
 
   public TeamMember getTeamMember(int roleid) {
     if (this.members.containsKey(Integer.valueOf(roleid))) {
       return (TeamMember)this.members.get(Integer.valueOf(roleid));
     }
     return null;
   }
 
   public static void fallOut(int userid)
   {
     TeamSession team = getMyTeam(userid);
     if (team != null) {
       team.members.remove(Integer.valueOf(userid));
       memberIndex.remove(Integer.valueOf(userid));
     }
   }
 
   public static void breakTeam(String key)
   {
     TeamSession team = getTeam(key);
     if (team != null) {
       team.breakTeam();
       teams.remove(key);
     }
   }
 
   public void setFightkey(String fightkey) {
     this.fightkey = fightkey;
   }
 
   public boolean isjoin(int roleid) {
     if (!memberIndex.containsKey(Integer.valueOf(roleid))) {
       if (this.members.containsKey(Integer.valueOf(roleid))) {
         return true;
       }
       return false;
     }
 
     return true;
   }
   public boolean member_in_team(int getCaptainId, int roleid) {
     for (Enumeration e = getTeams(); e.hasMoreElements(); ) {
       TeamSession teamSession = (TeamSession)e.nextElement();
       if (teamSession.getCaptainId() == getCaptainId) {
         for (Enumeration e2 = teamSession.getMembers(); e2.hasMoreElements(); ) {
           TeamMember member2 = (TeamMember)e2.nextElement();
           if (member2.getId() == roleid) {
             return true;
           }
         }
       }
     }
     return false;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.TeamSession
 * JD-Core Version:    0.6.2
 */