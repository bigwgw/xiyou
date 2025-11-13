 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.bean.ChatRecord;
 import com.game.xiyou.bean.Role;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.TeamBean;
 import com.game.xiyou.bean.TeamEmpiricalValue;
 import com.game.xiyou.bean.TeamMember;
 import com.game.xiyou.bean.UserInfo;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.SchoolLogic;
 import com.game.xiyou.logic.SiteLogic;
 import com.game.xiyou.logic.TeamLogic;
 import com.game.xiyou.logic.TeamSession;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.UserHeadInfo;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import java.util.ArrayList;
 import java.util.Enumeration;
 import java.util.HashMap;
 
 public class RequestTeam
 {
   public static int send_team_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int act1 = req.getP1();
     int pageid = req.getP5();
     String act = "";
     if (act1 == 1) {
       act = "create";
     }
     boolean flag = true;
 
     gpPack.setPage_id(4199);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("组队");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     SiteBean site = User.getUserCurSite(ses.getSid());
     if ((act != null) && (act.equals("create")) && 
       (User.getLvl(ses.getSid()) >= 15)) {
       TeamLogic.createTeam(ses.getSid());
     }
 
     TeamSession team = TeamSession.getMyTeam(ses.getRoleid());
 
     if (team != null) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("队员群聊");
       gpibean.setAct_id(4210);
       gpibean.setP1(team.getCaptainId());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("其他队伍");
       gpibean.setAct_id(4211);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("刷新");
       gpibean.setAct_id(4199);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("队长:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent(team.getCaptainName());
       gpibean.setAct_id(780);
       gpibean.setP1(team.getCaptainId());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       ArrayList list = TeamSession.getTeamEmpiricalValue(team.getCaptainId(), team.getCaptainId());
       if (list != null) {
         int Allvalue = 0;
         for (TeamEmpiricalValue EV : list) {
           Allvalue += EV.getValue();
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(78);
         if (Allvalue == 0)
           gpibean.setContent("未贡献");
         else {
           gpibean.setContent("贡献" + Allvalue);
         }
         gpibean.setAct_id(4214);
         gpibean.setP1(team.getCaptainId());
         gpibean.setP2(team.getCaptainId());
         gpibean.setP3(Allvalue);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       if (ses.getRoleid() == team.getCaptainId()) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("解散");
         gpibean.setAct_id(4203);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
         TeamSession ts = new TeamSession();
         if (ts.member_in_team(team.getCaptainId(), ses.getRoleid())) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("追踪");
           gpibean.setAct_id(4215);
           gpibean.setP1(0);
           gpibean.setP2(SiteLogic.getUserWhere(team.getCaptainId()).getId());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
       }
 
       for (Enumeration e = team.getMembers(); e.hasMoreElements(); ) {
         TeamMember member = (TeamMember)e.nextElement();
         if ((member != null) && (member.getId() != team.getCaptainId()))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(member.getName());
           gpibean.setAct_id(780);
           gpibean.setP1(member.getId());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           ArrayList list1 = TeamSession.getTeamEmpiricalValue(team.getCaptainId(), member.getId());
           if (list1 != null) {
             int Allvalue = 0;
             for (TeamEmpiricalValue EV : list1) {
               Allvalue += EV.getValue();
             }
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(78);
             if (Allvalue == 0)
               gpibean.setContent("未贡献");
             else {
               gpibean.setContent("贡献" + Allvalue);
             }
             gpibean.setAct_id(4214);
             gpibean.setP1(team.getCaptainId());
             gpibean.setP2(member.getId());
             gpibean.setP3(Allvalue);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
 
           if (ses.getRoleid() == team.getCaptainId()) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("    ");
             gpibean.setIs_NewLine(2);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("开除");
             gpibean.setAct_id(4204);
             gpibean.setP1(member.getId());
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           } else if (ses.getRoleid() == member.getId()) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("    ");
             gpibean.setIs_NewLine(2);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("离队");
             gpibean.setAct_id(4205);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
         }
 
       }
 
       if (ses.getRoleid() == team.getCaptainId()) {
         if (team.getMemberCount() < 5) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(56);
           gpibean.setContent("好友邀请");
           gpibean.setAct_id(4201);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(56);
           gpibean.setContent("场景邀请");
           gpibean.setAct_id(4202);
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
         }
 
         int N = 0;
         for (Enumeration e = team.getApply_Members(); e.hasMoreElements(); ) {
           TeamMember member = (TeamMember)e.nextElement();
           if ((member != null) && (member.getId() != team.getCaptainId())) {
             N++;
             if (N == 1) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("加入申请:");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(member.getName());
             gpibean.setAct_id(780);
             gpibean.setP1(member.getId());
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("同意");
             gpibean.setAct_id(4209);
             gpibean.setP1(team.getCaptainId());
             gpibean.setP2(member.getId());
             gpibean.setP3(1);
             gpibean.setIs_NewLine(2);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("拒绝");
             gpibean.setAct_id(4209);
             gpibean.setP1(team.getCaptainId());
             gpibean.setP2(member.getId());
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
         }
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1.组队后不会减少自己本来应得的经验值,还可以享受团队成员向您分享额外经验值贡献");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2.您在战斗中也会对团队有额外经验值贡献");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3.队长收益会略高于普通队员");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (User.getLvl(ses.getSid()) >= 15) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(56);
       gpibean.setContent("建立队伍");
       gpibean.setAct_id(4199);
       gpibean.setP1(1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(56);
       gpibean.setContent("刷新");
       gpibean.setAct_id(4199);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("(建立队伍后此玩家成为队长)");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       ArrayList troopslist = TeamSession.get_troopsList(ses.getSid(), site.getId());
 
       int N = 0;
       if (troopslist.size() % 80 > 0)
       {
         N = troopslist.size() / 80;
         N++;
       } else {
         N = troopslist.size() / 80;
       }
 
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更多");
         gpibean.setAct_id(4199);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (troopslist != null) {
         int i = pageid * 80;
         do {
           TeamBean TB = (TeamBean)troopslist.get(i);
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent("(队)" + TB.getName());
           gpibean.setAct_id(4213);
           gpibean.setP1(TB.getId());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(" + TB.getMemberCount() + "/" + 5 + ")");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("      ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           if (TB.getMemberCount() < 5) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("加入");
             gpibean.setAct_id(4206);
             gpibean.setP1(TB.getId());
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
           i++; if (i >= 80 + pageid * 80) break;  } while (i < troopslist.size());
       }
 
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "大于15级才可以建立队伍");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_team_detail(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int CaptainId = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(4213);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("队伍详细");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(4199);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     TeamSession team = TeamSession.getMyTeam(CaptainId);
 
     if (team != null) {
       TeamSession ts = new TeamSession();
       if ((!ts.member_in_team(team.getCaptainId(), ses.getRoleid())) && 
         (team.getMemberCount() != 5)) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("加入队伍");
         gpibean.setAct_id(4206);
         gpibean.setP1(team.getCaptainId());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (ses.getRoleid() != team.getCaptainId())
       {
         if (ts.member_in_team(team.getCaptainId(), ses.getRoleid())) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("追踪队长");
           gpibean.setAct_id(4215);
           gpibean.setP1(0);
           gpibean.setP2(SiteLogic.getUserWhere(team.getCaptainId()).getId());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("(队)" + team.getCaptainName());
       gpibean.setAct_id(780);
       gpibean.setP1(team.getCaptainId());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       ArrayList list = TeamSession.getTeamEmpiricalValue(team.getCaptainId(), team.getCaptainId());
       if (list != null) {
         int Allvalue = 0;
         for (TeamEmpiricalValue EV : list) {
           Allvalue += EV.getValue();
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         if (Allvalue == 0) {
           gpibean.setContent("未贡献");
         }
         else {
           gpibean.setContent("贡:" + Allvalue);
         }
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       if (ses.getRoleid() != team.getCaptainId()) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("      ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("对话");
         gpibean.setAct_id(1023);
         gpibean.setP1(team.getCaptainId());
 
         gpibean.setP2(req.getAct_id());
 
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       for (Enumeration e = team.getMembers(); e.hasMoreElements(); ) {
         TeamMember member = (TeamMember)e.nextElement();
         if ((member != null) && (member.getId() != team.getCaptainId()))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(member.getName());
           gpibean.setAct_id(780);
           gpibean.setP1(member.getId());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           ArrayList list1 = TeamSession.getTeamEmpiricalValue(team.getCaptainId(), member.getId());
           if (list1 != null) {
             int Allvalue = 0;
             for (TeamEmpiricalValue EV : list1) {
               Allvalue += EV.getValue();
             }
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             if (Allvalue == 0)
               gpibean.setContent("未贡献");
             else {
               gpibean.setContent("贡献(" + Allvalue + ")");
             }
 
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
         }
       }
     } else {
       RequestProcess.sendMsgBox(rps, "队伍已经解散");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_breakTeam(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int act1 = req.getP1();
     String act = "";
     if (act1 == 1) {
       act = "break";
     }
 
     TeamSession team = TeamSession.getMyTeam(ses.getRoleid());
 
     if (act == null) {
       RequestProcess.sendMsgBox_Sel(rps, "你确定要解散队伍吗?", "确定", 4203, 1, 0, 0, 0, 0);
     }
     else if (team != null) {
       String tid = team.getKey();
       for (Enumeration e = team.getMembers(); e.hasMoreElements(); ) {
         TeamMember member = (TeamMember)e.nextElement();
         TeamSession.clearvalue("team|" + team.getCaptainId() + "|" + member.getId());
       }
       TeamLogic.clearchat("team|" + team.getCaptainId());
       RequestProcess.sendMsgBox(rps, TeamLogic.breakTeam(ses.getSid(), tid));
       req.setP1(0);
       send_team_index(req, rps, ses);
     } else {
       RequestProcess.sendMsgBox(rps, "该队伍已经退出");
     }
 
     return 1;
   }
 
   public static int send_team_teamMember(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int userid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(2041);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("队员");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     TeamSession team = TeamSession.getMyTeam(userid);
 
     if (team != null)
     {
       for (Enumeration e = team.getMembers(); e.hasMoreElements(); ) {
         TeamMember member = (TeamMember)e.nextElement();
         if (member != null)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(member.getName());
           gpibean.setAct_id(780);
           gpibean.setP1(member.getId());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(" + (member.getSex() == 0 ? "女" : "男"));
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(RoleLogic.getRoleType(member.getRoletype()).getName() + ")");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
     }
     else {
       flag = false;
       RequestProcess.sendMsgBox(rps, "队伍不存在!");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_team_onlinefriend(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int shiFuID = req.getP1();
     int pageid = req.getP5();
     boolean flag = true;
 
     gpPack.setPage_id(4201);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("好友邀请");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(4199);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     ArrayList onlinelist = SanGuoLogic.getMyAllOnlinFriend(ses.getRoleid());
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("好友邀请");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("场景邀请");
     gpibean.setAct_id(4202);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     int n = 0;
 
     if ((pageid == 0) && (shiFuID == 0)) {
       shiFuID = SchoolLogic.getUserTeacher(ses.getRoleid());
     }
     if ((shiFuID > 0) && (SiteLogic.getUserWhere(shiFuID) != null) && 
       (TeamSession.getMyTeam(shiFuID) == null)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent(RoleLogic.getRoleName(shiFuID));
       gpibean.setAct_id(780);
       gpibean.setP1(shiFuID);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("    ");
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("邀请");
       gpibean.setAct_id(4207);
       gpibean.setP1(shiFuID);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       n = 1;
     }
 
     int N = 0;
     if (onlinelist.size() % 100 > 0)
     {
       N = onlinelist.size() / 100;
       N++;
     } else {
       N = onlinelist.size() / 100;
     }
 
     if (pageid >= N) {
       pageid = 0;
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(2041);
       gpibean.setP1(shiFuID);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 100;
     int start = pAGE_COUNT * pageid;
 
     if (onlinelist.size() > 0) {
       for (int i = start; (i < start + pAGE_COUNT) && (i < onlinelist.size()); i++) {
         UserInfo bean = (UserInfo)onlinelist.get(i);
         if ((TeamSession.getMyTeam(bean.getId()) == null) && 
           (Math.abs(bean.getGrade() - User.getLvl(ses.getSid())) < 10) && (
           (shiFuID == 0) || (bean.getId() != shiFuID))) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName());
           gpibean.setAct_id(780);
           gpibean.setP1(bean.getId());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("    ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("邀请");
           gpibean.setAct_id(4207);
           gpibean.setP1(bean.getId());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           n = 1;
         }
 
       }
 
     }
 
     if (n == 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("当前没有适合组队的好友在线");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_team_siteplayer(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int pageid = req.getP5();
     boolean flag = true;
 
     gpPack.setPage_id(4202);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("场景邀请");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(4199);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     ArrayList list = SiteLogic.getSiteUser(ses.getRoleid(), pageid, 100);
     if (list.size() >= 100) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(2041);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (pageid > 0) {
       if ((list.size() < 100) && (list.size() > 0)) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更多");
         gpibean.setAct_id(2041);
         gpibean.setP5(0);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (list.size() == 0) {
         req.setP5(0);
         send_team_siteplayer(req, rps, ses);
         return 2;
       }
 
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("好友邀请");
     gpibean.setAct_id(4201);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("场景邀请");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     boolean changjing_Isanybody = false;
     if (list.size() > 0) {
       for (int i = 0; i < list.size(); i++) {
         String[] info = (String[])list.get(i);
 
         if ((!info[0].equals(String.valueOf(ses.getRoleid()))) && 
           (TeamSession.getMyTeam(Integer.valueOf(info[0]).intValue()) == null) && 
           (Math.abs(Integer.valueOf(info[2]).intValue() - User.getLvl(ses.getSid())) < 10))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(info[1]);
           gpibean.setAct_id(780);
           gpibean.setP1(Integer.parseInt(info[0]));
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("    ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("邀请");
           gpibean.setAct_id(4207);
           gpibean.setP1(Integer.parseInt(info[0]));
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           changjing_Isanybody = true;
         }
 
       }
 
     }
 
     if (!changjing_Isanybody) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("当前没有适合组队的玩家在线");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_team_expelmembers(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int userid = req.getP1();
     TeamSession team = TeamSession.getMyTeam(ses.getRoleid());
     if (team != null) {
       TeamLogic.expelMembers(ses.getSid(), userid);
       TeamSession.clearvalue("team|" + team.getCaptainId() + "|" + userid);
       UserHeadInfo.addHeadInfo_Type1(userid, "你已被队长" + team.getCaptainName() + "退出队伍!");
       RequestProcess.sendMsgBox(rps, "开除成功!");
       req.setP1(0);
       send_team_index(req, rps, ses);
     } else {
       RequestProcess.sendMsgBox(rps, "队伍不存在");
     }
     return 1;
   }
 
   public static int send_fallout(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int act = req.getP1();
 
     if (act != 1) {
       RequestProcess.sendMsgBox_Sel(rps, "你确定要离开队伍吗?", "确定", 4205, 1, 0, 0, 0, 0);
     }
     else
     {
       TeamSession team = TeamSession.getMyTeam(ses.getRoleid());
       if (team != null) {
         TeamLogic.fallOut(ses.getSid());
         TeamSession.clearvalue("team|" + team.getCaptainId() + "|" + ses.getRoleid());
         req.setP1(0);
         send_team_index(req, rps, ses);
       } else {
         RequestProcess.sendMsgBox(rps, "队伍不存在");
       }
     }
 
     return 1;
   }
 
   public static int send_applyjoin(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int CaptainId = req.getP1();
     String tid = "";
     SiteBean captainwhere = null;
     SiteBean site = User.getUserCurSite(ses.getSid());
     for (Enumeration e = TeamSession.getTeams(); e.hasMoreElements(); ) {
       TeamSession teamSession = (TeamSession)e.nextElement();
       if ((teamSession != null) && (teamSession.getMemberCount() < 5))
       {
         if (CaptainId == teamSession.getCaptainId()) {
           tid = teamSession.getKey();
         }
       }
     }
 
     TeamSession ts = new TeamSession();
     if (ts.isjoin(ses.getRoleid())) {
       RequestProcess.sendMsgBox(rps, "请先退出已加入的队伍");
       return 1;
     }
     if (User.getLvl(ses.getSid()) >= 15) {
       TeamSession team = TeamSession.getTeam(tid);
       if (team != null) {
         TeamSession.joinapplyTeam(ses.getRoleid(), User.getRoleName(ses.getSid()), User.getLvl(ses.getSid()), User.getSex(ses.getSid()), User.getRoleType(ses.getSid()), tid);
 
         UserHeadInfo.addHeadInfo_Type2(CaptainId, User.getRoleName(ses.getSid()) + "申请加入队伍!", "查看", 4199, 0, 0, 0, 0, 0);
         RequestProcess.sendMsgBox(rps, "已向队长发送申请请求！请耐心等待队长批准.");
       } else {
         RequestProcess.sendMsgBox(rps, "队伍已经不存在");
       }
     } else {
       RequestProcess.sendMsgBox(rps, "大于15级才可能组队");
     }
     return 1;
   }
 
   public static int send_invitejoin(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int userid = req.getP1();
     RequestProcess.sendMsgBox(rps, TeamLogic.inviteJoin(ses.getSid(), userid));
     return 1;
   }
 
   public static int send_team_jointeam(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int CaptainId = req.getP1();
     int roleid = req.getP2();
     int act1 = req.getP3();
     String tid = "";
     for (Enumeration e = TeamSession.getTeams(); e.hasMoreElements(); ) {
       TeamSession teamSession = (TeamSession)e.nextElement();
       if ((teamSession != null) && (teamSession.getMemberCount() < 5) && 
         (CaptainId == teamSession.getCaptainId())) {
         tid = teamSession.getKey();
       }
 
     }
 
     String act = "";
     if (act1 == 1) {
       act = "ok";
     }
 
     UserHeadInfo.cleearInfo(roleid);
     if ((act != null) && (act.equals("ok"))) {
       TeamSession team = TeamSession.getTeam(tid);
       if (team != null) {
         if (Session.getSession(roleid) != null)
           if (TeamSession.joinTeam(roleid, User.getRoleName(Session.getSession(roleid).getSid()), User.getLvl(Session.getSession(roleid).getSid()), User.getSex(Session.getSession(roleid).getSid()), User.getRoleType(Session.getSession(roleid).getSid()), tid)) {
             UserHeadInfo.addHeadInfo_Type1(team.getCaptainId(), User.getRoleName(Session.getSession(roleid).getSid()) + "已加入队伍.");
             RequestProcess.sendMsgBox(rps, "你已加入队伍");
           } else {
             RequestProcess.sendMsgBox(rps, "加入队伍失败");
           }
       }
       else
         RequestProcess.sendMsgBox(rps, "队伍不存在");
     }
     else
     {
       TeamSession team = TeamSession.getTeam(tid);
       if (team != null) {
         if (Session.getSession(roleid) != null) {
           TeamSession.refuseJoinTeam(roleid, User.getRoleName(Session.getSession(roleid).getSid()), tid);
           UserHeadInfo.addHeadInfo_Type1(team.getCaptainId(), User.getRoleName(Session.getSession(roleid).getSid()) + "拒绝加入队伍");
           RequestProcess.sendMsgBox(rps, "你已拒绝加入队伍");
         }
       }
       else RequestProcess.sendMsgBox(rps, "队伍不存在");
     }
 
     return 1;
   }
 
   public static int send_team_dealapplyjoin(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int CaptainId = req.getP1();
     int userid = req.getP2();
     int act1 = req.getP3();
 
     String tid = "";
     SiteBean captainwhere = null;
     SiteBean site = User.getUserCurSite(ses.getSid());
     for (Enumeration e = TeamSession.getTeams(); e.hasMoreElements(); ) {
       TeamSession teamSession = (TeamSession)e.nextElement();
       if ((teamSession != null) && (teamSession.getMemberCount() < 5))
       {
         if (CaptainId == teamSession.getCaptainId()) {
           tid = teamSession.getKey();
         }
       }
     }
 
     String act = "";
     if (act1 == 1) {
       act = "ok";
     }
     UserHeadInfo.cleearInfo(ses.getRoleid());
     UserRole role = User.loadUserRole(userid);
     if ((act != null) && (act.equals("ok"))) {
       if (role != null) {
         TeamSession ts = new TeamSession();
         if (!ts.isjoin(userid)) {
           TeamSession team = TeamSession.getTeam(tid);
           if (team != null) {
             if (TeamSession.joinTeam(userid, role.getName(), role.getLvl(), role.getSex(), role.getRoletype(), tid)) {
               TeamSession.removeapplyTeam(userid);
               UserHeadInfo.addHeadInfo_Type1(userid, "你已加入队伍.");
 
               RequestProcess.sendMsgBox(rps, "已批准");
               req.setP1(0);
               req.setP2(0);
               req.setP3(0);
               send_team_index(req, rps, ses);
             } else {
               RequestProcess.sendMsgBox(rps, "队伍最多5个队员");
             }
           }
           else
             RequestProcess.sendMsgBox(rps, "该队伍已经退出");
         }
         else
         {
           RequestProcess.sendMsgBox(rps, "该队员已加入其他队伍");
         }
       }
       else {
         RequestProcess.sendMsgBox(rps, "没有该玩家");
       }
     } else {
       TeamSession team = TeamSession.getTeam(tid);
       if (team != null) {
         TeamSession.refuseJoinTeam(userid, User.loadUserRole(CaptainId).getName(), tid);
         UserHeadInfo.addHeadInfo_Type1(userid, "你被队长[" + User.loadUserRole(CaptainId).getName() + "]拒绝加入队伍");
         TeamSession.removeapplyTeam(userid);
         RequestProcess.sendMsgBox(rps, "你已拒绝对方加入队伍");
         req.setP1(0);
         req.setP2(0);
         req.setP3(0);
         send_team_index(req, rps, ses);
       } else {
         RequestProcess.sendMsgBox(rps, "该队伍已经退出");
       }
     }
 
     return 1;
   }
 
   public static int send_team_group_chat(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int pageid = req.getP5();
     boolean flag = true;
 
     gpPack.setPage_id(4210);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("队员群聊");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(4199);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     TeamSession team = TeamSession.getMyTeam(ses.getRoleid());
 
     if (team != null) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("全队发言");
       gpibean.setAct_id(4212);
       gpibean.setP2(team.getCaptainId());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("刷新");
       gpibean.setAct_id(4210);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("我的队伍");
       gpibean.setAct_id(4199);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("其他队伍");
       gpibean.setAct_id(4211);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       int count = 0;
 
       for (Enumeration e = team.getMembers(); e.hasMoreElements(); ) {
         TeamMember member = (TeamMember)e.nextElement();
         if ((member != null) && (member.getId() != ses.getRoleid())) {
           count++;
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(member.getName());
           gpibean.setAct_id(780);
           gpibean.setP1(member.getId());
           if (count % 2 == 0)
             gpibean.setIs_NewLine(2);
           else {
             gpibean.setIs_NewLine(1);
           }
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(78);
           gpibean.setContent("信");
           gpibean.setAct_id(1023);
           gpibean.setP1(member.getId());
 
           gpibean.setP2(req.getAct_id());
 
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
       }
 
       ArrayList list = TeamLogic.getTeamChat(team.getCaptainId(), pageid, 50);
       if (list != null) {
         for (ChatRecord chat : list)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(" + chat.getDate() + ")");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           if (chat.getTuserid() == 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(chat.getFname());
             gpibean.setAct_id(780);
             gpibean.setP1(chat.getFuserid());
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(":" + MTK_Logic.strFilter(chat.getContent(), ""));
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
           else
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(chat.getFname() + ":" + MTK_Logic.strFilter(chat.getContent(), ""));
             gpibean.setAct_id(780);
             gpibean.setP1(chat.getFuserid());
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
 
         }
 
       }
 
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("此队伍已经解散");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_team_chat(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     String act = null;
     int act1 = req.getP1();
     int CaptainId = req.getP2();
     int roleid = req.getP3();
     if (act1 == 1)
     {
       act = "addchat";
     }
     String content = req.getP_str1();
 
     boolean flag = true;
 
     gpPack.setPage_id(4212);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(4210);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if ((act != null) && (act.equals("addchat"))) {
       if (roleid != 0)
         TeamLogic.addTeamChat(CaptainId, ses.getRoleid(), User.getUserName(ses.getSid()), roleid, User.loadUserRole(roleid).getName(), content);
       else {
         TeamLogic.addTeamChat(CaptainId, ses.getRoleid(), User.getUserName(ses.getSid()), 0, "", content);
       }
       send_team_group_chat(req, rps, ses);
       return 1;
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     if (roleid != 0)
       gpibean.setContent("对" + User.loadUserRole(roleid).getName() + "说:");
     else {
       gpibean.setContent("发言");
     }
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(30);
     gpibean.setContent("");
     gpibean.setP1(90);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("确定");
     gpibean.setAct_id(4212);
     gpibean.setP1(1);
     gpibean.setP2(CaptainId);
     gpibean.setP3(roleid);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_team_Empirical_Value(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int CaptainId = req.getP1();
     int roleid = req.getP2();
     int allvalue = req.getP3();
 
     boolean flag = true;
 
     gpPack.setPage_id(4214);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("贡献详细");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(4199);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     TeamSession team = TeamSession.getMyTeam(CaptainId);
     if (team != null) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(User.loadUserRole(roleid).getName() + "总贡献" + allvalue + "经验值");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       ArrayList list = TeamSession.getTeamEmpiricalValue(team.getCaptainId(), roleid);
       if (list != null)
       {
         for (int i = 0; (i < list.size()) && (i < 140); i++) {
           TeamEmpiricalValue EV = (TeamEmpiricalValue)list.get(i);
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(EV.getId() + ".(" + EV.getDate() + ")");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("贡献" + EV.getValue() + "经验值");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_team_other_troops(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int pageid = req.getP5();
     boolean flag = true;
 
     gpPack.setPage_id(4211);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("组队");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(4199);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     SiteBean site = User.getUserCurSite(ses.getSid());
     int n = 0;
     ArrayList troopslist = TeamSession.get_troopsList(ses.getSid(), site.getId());
 
     int N = 0;
     if (troopslist.size() % 80 > 0)
     {
       N = troopslist.size() / 80;
       N++;
     } else {
       N = troopslist.size() / 80;
     }
 
     if (pageid >= N) {
       pageid = 0;
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(4199);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (troopslist != null) {
       for (int i = pageid * 80; (i < 80 + pageid * 80) && (i < troopslist.size()); i++)
       {
         TeamBean TB = (TeamBean)troopslist.get(i);
         if (TB.getId() != ses.getRoleid()) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent("(队)" + TB.getName());
           gpibean.setAct_id(4213);
           gpibean.setP1(TB.getId());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(" + TB.getMemberCount() + "/" + 5 + ")");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("      ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           if (TB.getMemberCount() < 5) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("加入");
             gpibean.setAct_id(4206);
             gpibean.setP1(TB.getId());
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
           n = 1;
         }
       }
     }
 
     if (n == 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("没有其他队伍");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_team_move(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     int act = req.getP1();
     int new_siteid = req.getP2();
 
     gpPack.setPage_id(4215);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("组队");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(4199);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (new_siteid <= 0) {
       RequestProcess.sendMsgBox(rps, "您的操作有误，请重新操作");
     }
     if (act == 1) {
       if (TempLogic.getUserMoney(ses.getRoleid()) >= 1000) {
         TempLogic.userAddMoney(ses.getRoleid(), -1000, 100, 0, 0);
         SiteLogic.setUserCurSite(ses.getSid(), new_siteid, 5);
         SiteBean site = User.getUserCurSite(ses.getSid());
         RequestProcess.send_Site_Npc_List(req, rps, ses, site);
         RequestProcess.sendSiteInfo(req, rps, ses);
         RequestProcess.sendUserInfo(req, rps, ses);
         RequestProcess.sendChat_Short(req, rps, ses, site);
         RequestProcess.send_Site_user_List(req, rps, ses, site);
       } else {
         RequestProcess.sendMsgBox(rps, "你的银两不够1000银,不能跟踪队长");
       }
       return 1;
     }
     if (new_siteid == 493)
       RequestProcess.sendMsgBox(rps, "队长在阴阳道不让追踪");
     else if (User.getUserCurSite(ses.getSid()).getId() == new_siteid)
       RequestProcess.sendMsgBox(rps, "你和队长在同一地区,不需要追踪");
     else {
       RequestProcess.sendMsgBox_Sel(rps, "此次传送收取1000银两,你确定追踪队长?", "确定", 4215, 1, new_siteid, 0, 0, 0);
     }
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestTeam
 * JD-Core Version:    0.6.2
 */