 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.DialogAction;
 import com.game.xiyou.bean.DialogFinishCon;
 import com.game.xiyou.bean.DialogPrize;
 import com.game.xiyou.bean.DialogReply;
 import com.game.xiyou.bean.FbCacheBean;
 import com.game.xiyou.bean.FbCaseBean;
 import com.game.xiyou.bean.FbCaseMission;
 import com.game.xiyou.bean.FbCasePlayerBean;
 import com.game.xiyou.bean.FbMissionBean;
 import com.game.xiyou.bean.FbMissionPrizeBean;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.MissionBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.NPCBean;
 import com.game.xiyou.bean.NpcDialog;
 import com.game.xiyou.bean.NpcDialogPass;
 import com.game.xiyou.bean.PathHelp;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.SiteMissionDialog;
 import com.game.xiyou.bean.SiteNPC;
 import com.game.xiyou.bean.SkillBean;
 import com.game.xiyou.bean.StoneBean;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserMission;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.User_Arming_Profile_Bean;
 import com.game.xiyou.db.ArmingDAO;
 import com.game.xiyou.db.ArmingShopDAO;
 import com.game.xiyou.db.CortegeDAO;
 import com.game.xiyou.db.FbDAO;
 import com.game.xiyou.db.MissionDAO;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.db.SanGuoDAO;
 import com.game.xiyou.db.SkillDAO;
 import com.game.xiyou.fight.FbManager;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.sky_module.RequestProcess;
 import com.game.xiyou.sky_module.SanguoResponse;
 import com.mag8.cache.engine.FluctuantCache;
 import com.mag8.cache.engine.PermanentCache;
 import com.sjgo5.wapportal.util.Tools;
 import java.util.ArrayList;
 import java.util.Enumeration;
 import java.util.HashMap;
 import java.util.Hashtable;
 import java.util.Iterator;
 import java.util.List;
 import java.util.Random;
 
 public class Mission
 {
   public static Random rd = new Random();
   public static int[] dialog3042 = { 1, 17 };
   public static int[] dialog3043 = { 1215, 43, 44, 45 };
   public static int[] dialog3044 = { 14, 16, 18, 20, 24 };
   public static int[] dialog3045 = { 71, 74 };
   public static int[] dialog3046 = { 1216, 46, 47, 48 };
   public static int[] dialog3048 = { 58, 48, 38 };
   public static int[] dialog3049 = { 1217, 49, 50, 51 };
   public static int[] dialog3051 = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11 };
 
   public static int[] dialog3144 = { 53, 54, 55, 56 };
   public static int[] dialog3146 = { 59, 49, 39 };
   public static int[] dialog3147 = { 57, 58, 59, 60 };
   public static int[] dialog3148 = { 34, 35, 36 };
   public static int[] dialog3149 = { 61, 62, 63, 64 };
   public static int[] dialog3150 = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11 };
   public static int[] dialog3151 = { 75, 109 };
   public static int[] dialog3152 = { 1245, 1246, 1247, 1248 };
   public static int[] dialog3154 = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11 };
 
   public static int[] dialog3423 = { 956, 958, 959, 960 };
   public static int[] dialog3424 = { 32, 154, 155, 156, 157 };
   public static int[] dialog3427 = { 40, 50, 60 };
   public static int[] dialog3429 = { 1249, 1250, 1251, 1252 };
   public static int[] dialog3431 = { 693, 691 };
   public static int[] dialog3432 = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11 };
   public static int[] dialog3433 = { 68, 157, 82 };
   public static int[] dialog3434 = { 1338, 1339, 1340, 1341 };
 
   public static int FB_MISSION_TYPE = 5;
 
   static int[] mainMissionId = { 213, 212, 20, 52, 53, 54, 55, 131, 137, 138, 146, 128, 117, 154, 153, 160, 163, 164, 165, 166, 170, 196, 197, 198, 202, 213, 238, 240, 242 };
 
   public static int[] goodsInfo = { 131, 132, 133, 134, 135, 
     147, 148, 149, 362, 363, 364, 365, 366, 431, 432, 466, 467 };
 
   private static byte[] prize_player = new byte[1];
 
   public static void setRandEventId(int dialog_id, int type, int[] array)
   {
     int cur_eventid = getEventByDialogAndTypeId(dialog_id, type);
     int next_event_id = cur_eventid;
     while (cur_eventid == next_event_id) {
       next_event_id = array[rd.nextInt(array.length)];
     }
     MissionDAO.updateFinishConEventId(dialog_id, type, next_event_id);
   }
 
   public static void changeMissionConEventIdEveryDay() {
     setRandEventId(3423, 3, dialog3423);
     setRandEventId(3424, 11, dialog3424);
     setRandEventId(3427, 5, dialog3427);
     setRandEventId(3429, 3, dialog3429);
     setRandEventId(3431, 11, dialog3431);
     setRandEventId(3432, 15, dialog3432);
     setRandEventId(3433, 5, dialog3433);
     setRandEventId(3434, 3, dialog3434);
 
     setRandEventId(3042, 5, dialog3042);
     setRandEventId(3043, 3, dialog3043);
     setRandEventId(3044, 11, dialog3044);
     setRandEventId(3045, 5, dialog3045);
     setRandEventId(3046, 3, dialog3046);
     setRandEventId(3048, 5, dialog3048);
     setRandEventId(3049, 3, dialog3049);
     setRandEventId(3051, 15, dialog3051);
 
     setRandEventId(3144, 3, dialog3144);
     setRandEventId(3146, 5, dialog3146);
     setRandEventId(3147, 3, dialog3147);
     setRandEventId(3148, 11, dialog3148);
     setRandEventId(3149, 3, dialog3149);
     setRandEventId(3150, 15, dialog3150);
     setRandEventId(3151, 5, dialog3151);
     setRandEventId(3152, 3, dialog3152);
     setRandEventId(3154, 15, dialog3154);
 
     PermanentCache.getInstance().terminate();
   }
 
   public static void clearAllUserMissionEveryDay()
   {
     MissionDAO.updatePaohuanMissionState(34, -1);
     MissionDAO.updatePaohuanMissionState(52, -1);
     MissionDAO.updatePaohuanMissionState(53, -1);
   }
 
   public static boolean isMainMission(int missionid)
   {
     for (int id : mainMissionId) {
       if (id == missionid) {
         return true;
       }
     }
     return false;
   }
 
   public static NpcDialog npcHasDialog(Session ses, int site, int sitenpcid)
   {
     ArrayList dialist = new ArrayList();
     NpcDialog dialog = null;
 
     if (ses != null) {
       SiteNPC npc = NPCLogic.getSiteNpcInfo(site, sitenpcid);
       if (npc != null)
       {
         dialist = getNpcDialogList(ses, npc.getNpcid(), 0, 0);
         if ((dialist != null) && (dialist.size() > 0)) {
           for (int i = 0; i < dialist.size(); i++) {
             dialog = (NpcDialog)dialist.get(i);
             UserMission usermission = getUserMission(ses.getRoleid(), npc.getNpcid(), dialog.getMissionId());
             DialogAction dialogAction = null;
             MissionBean bean = getMissionInfo(dialog.getMissionId());
             if (bean.getType() == 2)
               dialogAction = getDialogAction1(dialog.getId(), ses.getRoleid());
             else {
               dialogAction = getDialogAction(dialog.getId());
             }
 
             boolean isShowDialog = isShowDialog(ses, 
               dialog.getId());
             boolean isNextOrReply = false;
             ArrayList list = getDialogReply(dialog.getId());
             if (dialogAction != null) {
               if (list != null)
                 isNextOrReply = (dialogAction.getNextState() != 0) || (list.size() > 0);
               else {
                 isNextOrReply = dialogAction.getNextState() != 0;
               }
 
             }
 
             if (usermission != null) {
               if ((usermission.getMissionstate() == dialog.getStart_state()) && (dialog.getFly_type_in() > 0)) {
                 dialog.setFly_in(true);
               }
               if (dialog.getFly_type_out() > 0) {
                 ses.setAttribute(Integer.toString(dialog.getNpcid()), dialog);
               }
             }
             if (isShowDialog) {
               dialog.setIsShowDialog(1);
             }
             if (isNextOrReply) {
               dialog.setDialogNextOrReply(2);
             }
             if ((isShowDialog(ses, dialog.getId())) && 
               (dialogAction != null)) {
               if (list != null) {
                 if ((dialogAction.getNextState() != 0) || (list.size() > 0)) {
                   dialog.setDialogstate(NpcDialog.NEXT_STATE);
                   break;
                 }
               }
               else if (dialogAction.getNextState() != 0) {
                 dialog.setDialogstate(NpcDialog.NEXT_STATE);
                 break;
               }
             }
           }
         }
       }
 
     }
 
     return dialog;
   }
 
   public static String isFinishFightNpcMission(int roleid, int npcid)
   {
     ArrayList<UserMission> usermissionlist = getUserAllMission(roleid);
     NpcDialog dialog = null;
     ArrayList<DialogFinishCon> list = null;
     for (UserMission mission : usermissionlist) {
       if (mission.getMissionstate() > 0) {
         dialog = getNPCStateDialog(mission.getMissionid(), mission.getMissionstate());
         if (dialog != null)
           list = getFinishDialogCon(dialog.getId());
         else if ((dialog = getSiteStateDialog(mission.getMissionid(), mission.getMissionstate())) != null) {
           list = getSiteFinishDialogCon(dialog.getId());
         }
         if ((list != null) && (dialog != null)) {
           for (DialogFinishCon bean : list) {
             if ((bean != null) && (bean.getTypeid() == 3) && (bean.getEventid() == npcid)) {
               int killnum = SanGuoLogic.getKillNpcNum(roleid, bean.getEventid());
               if (killnum >= bean.getNum()) {
                 if ((dialog.getState_finish_message() != null) && (dialog.getState_finish_message().length() > 0)) {
                   Session ses = Session.getSession(roleid);
                   ses.setAttribute("fightfinishmission", Integer.valueOf(dialog.getNpcid()));
                   return dialog.getState_finish_message();
                 }
               } else {
                 NPCBean info = NPCLogic.getNpcInfo(bean.getEventid());
                 if (info != null) {
                   return "已经打败" + killnum + "个" + info.getName() + ",还差" + (bean.getNum() - killnum) + "个就可以回去交任务了.";
                 }
               }
             }
           }
         }
       }
     }
     return null;
   }
 
   public static NpcDialog getNpcDialog(String sid, int site, int sitenpcid, int missionid, int count, int base_id)
   {
     NpcDialog dialog = null;
     Session ses = Session.getSession(sid);
     if (ses != null) {
       SiteNPC npc = NPCLogic.getSiteNpcInfo(site, sitenpcid);
       if (npc != null) {
         if ((count > 1) && (base_id == 0)) {
           missionid = 0;
         }
         if (base_id != 0) {
           missionid = base_id;
         }
         dialog = getNpcDialog(ses, npc.getNpcid(), missionid, count);
         if ((dialog != null) && (dialog.getId() > 0)) {
           DialogAction dialogAction = null;
           MissionBean bean = getMissionInfo(dialog.getMissionId());
           if (bean.getType() == 2)
             dialogAction = getDialogAction1(dialog.getId(), ses.getRoleid());
           else {
             dialogAction = getDialogAction(dialog.getId());
           }
 
           dialog.setShownpcname(dialogAction.isShownpcname());
 
           if ((missionid >= 0) || (count < 2)) {
             String prizemessage = "";
             if (((npc.getType_id() == 10) && (base_id != 0)) || ((npc.getType_id() != 10) && (isFinishDialog(ses, dialog.getId(), base_id, count))))
             {
               if (dialogAction.getNextState() != 0) {
                 if ((npc.getType_id() != 10) || (missionid != 0)) {
                   boolean isupdate = false;
                   if (count < 2) {
                     isupdate = updateUserMissionState(ses.getRoleid(), dialog.getMissionId(), dialogAction.getNextState(), npc.getNpcid());
                   }
                   else if (npc.getType_id() == 10) {
                     if ((missionid == dialog.getMissionId()) && (base_id != 0)) {
                       isupdate = updateUserMissionState(ses.getRoleid(), dialog.getMissionId(), dialogAction.getNextState(), npc.getNpcid());
                     }
                   }
                   else if ((missionid == dialog.getMissionId()) && (missionid != 0)) {
                     isupdate = updateUserMissionState(ses.getRoleid(), dialog.getMissionId(), dialogAction.getNextState(), npc.getNpcid());
                   }
 
                   if (isupdate) {
                     prizemessage = processDialogPrize(sid, ses.getRoleid(), dialog.getId());
                   }
                 }
 
                 if (dialogAction.getNextState() < 0)
                 {
                   MissionBean mb = getMissionInfo(dialog.getMissionId());
                   if ((mb != null) && (!mb.getName().equals("")))
                   {
                     ses.setAttribute("mis_end_name", mb.getName());
                   }
                 }
 
                 terminateCacheUnDoneMission(ses.getRoleid());
                 terminateCacheUnDoneMission1(ses.getRoleid(), 2);
               }
               else if ((base_id != 0) && (getDialogReply(dialog.getId()) == null)) {
                 return null;
               }
 
               String prizemessage1 = finishDialogPrize(sid, ses.getRoleid(), dialog.getId());
               dialog.setDialogReply(getDialogReply(dialog.getId()));
               dialog.appendContent(dialogAction.getContent());
               if (prizemessage1.length() > 0) {
                 dialog.appendContent("!@#");
                 dialog.appendContent(prizemessage1);
               }
             }
             else {
               boolean isfight = isFightWithNpc(npc.getNpcid(), dialog.getId(), ses.getRoleid());
               if (isfight)
                 dialog.setFightNpc(isfight);
               else {
                 dialog.appendContent(dialogAction.getUndoContent());
               }
             }
             if (prizemessage.length() > 0) {
               dialog.appendContent("!@#");
               dialog.appendContent(prizemessage);
             }
           }
         }
       }
     }
     return dialog;
   }
 
   private static NpcDialog getNpcDialog(Session ses, int npcid, int misid, int count)
   {
     NpcDialog dialog = null;
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if ((FbManager.OPEN_FB) && (site.getArea_id() == 9))
     {
       dialog = getNpcDialogByFb(ses, npcid);
 
       return dialog;
     }
 
     int userid = ses.getRoleid();
     ArrayList<MissionBean> npcmissionlist = getNpcMission(npcid);
     for (int i = 0; i < npcmissionlist.size(); i++) {
       MissionBean bean = (MissionBean)npcmissionlist.get(i);
       if (bean.getType() == 2) {
         FluctuantCache.getInstance().terminateCacheObject("SGgetNpcMission|" + npcid);
         npcmissionlist = getNpcMission(npcid);
         break;
       }
     }
     ArrayList<UserMission> usermissionlist = null;
     if (npcmissionlist.size() > 0) {
       usermissionlist = getUserAllMission(userid);
       Hashtable temp = new Hashtable();
       for (MissionBean npcmission : npcmissionlist) {
         temp.put(Integer.valueOf(npcmission.getId()), Integer.valueOf(npcmission.getId()));
       }
       int tempUsermissionState = 0;
 
       for (MissionBean npcmission : npcmissionlist)
       {
         if ((usermissionlist != null) && (usermissionlist.size() > 0)) {
           for (UserMission usermission : usermissionlist) {
             if (npcmission.getId() == usermission.getMissionid())
             {
               temp.remove(Integer.valueOf(npcmission.getId()));
               if (misid != 0) {
                 if (usermission.getMissionid() == misid)
                   dialog = setNpcDialog(userid, npcid, npcmission.getId(), usermission.getMissionstate());
               }
               else {
                 dialog = setNpcDialog(userid, npcid, npcmission.getId(), usermission.getMissionstate());
               }
 
               tempUsermissionState = usermission.getMissionstate();
             }
 
             if (dialog != null)
             {
               break;
             }
           }
         }
         if (dialog != null)
         {
           break;
         }
 
       }
 
       if ((dialog != null) && (tempUsermissionState == 1000)) {
         NpcDialog tempNpcDialog = null;
         for (Enumeration e = temp.elements(); e.hasMoreElements(); ) {
           int missionid = ((Integer)e.nextElement()).intValue();
           UserMission usermission = getUserMission(userid, missionid);
           if (usermission != null) {
             tempNpcDialog = setNpcDialog(userid, npcid, missionid, 
               usermission.getMissionstate());
             if ((tempNpcDialog != null) && 
               (isShowDialog(ses, tempNpcDialog.getId()))) {
               dialog = tempNpcDialog;
               tempUsermissionState = usermission
                 .getMissionstate();
               break;
             }
           }
         }
 
       }
 
       if ((dialog == null) || (tempUsermissionState == 1000))
       {
         NpcDialog tempNpcDialog = null;
         for (Enumeration e = temp.elements(); e.hasMoreElements(); ) {
           int missionid = ((Integer)e.nextElement()).intValue();
           if (misid != 0) {
             if (missionid == misid) {
               tempNpcDialog = setNpcDialog(userid, npcid, missionid, 0);
               if ((tempNpcDialog != null) && 
                 (isShowDialog(ses, tempNpcDialog.getId()))) {
                 dialog = tempNpcDialog;
 
                 break;
               }
             }
           }
           else {
             tempNpcDialog = setNpcDialog(userid, npcid, missionid, 0);
             if ((tempNpcDialog != null) && 
               (isShowDialog(ses, tempNpcDialog.getId()))) {
               dialog = tempNpcDialog;
 
               break;
             }
 
           }
 
         }
 
       }
 
       temp = null;
     }
     return dialog;
   }
 
   private static ArrayList<NpcDialog> getNpcDialogList(Session ses, int npcid, int misid, int count)
   {
     ArrayList list = new ArrayList();
     NpcDialog dialog = null;
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if ((FbManager.OPEN_FB) && (site.getArea_id() == 9))
     {
       dialog = getNpcDialogByFb(ses, npcid);
       if (dialog != null) {
         list.add(dialog);
       }
       return list;
     }
 
     int userid = ses.getRoleid();
     ArrayList<MissionBean> npcmissionlist = getNpcMission(npcid);
     for (int i = 0; i < npcmissionlist.size(); i++) {
       MissionBean bean = (MissionBean)npcmissionlist.get(i);
       if (bean.getType() == 2) {
         FluctuantCache.getInstance().terminateCacheObject("SGgetNpcMission|" + npcid);
         npcmissionlist = getNpcMission(npcid);
         break;
       }
     }
     ArrayList usermissionlist = null;
     if (npcmissionlist.size() > 0) {
       usermissionlist = getUserAllMission(userid);
       Hashtable temp = new Hashtable();
       MissionBean paohuangMission = null;
       for (MissionBean npcmission : npcmissionlist) {
         if (npcmission.getType() == 2) {
           paohuangMission = npcmission;
         }
         temp.put(Integer.valueOf(npcmission.getId()), Integer.valueOf(npcmission.getId()));
       }
       int tempUsermissionState = 0;
       Iterator localIterator3;
       label411: for (Iterator localIterator2 = npcmissionlist.iterator(); localIterator2.hasNext(); 
         localIterator3.hasNext())
       {
         MissionBean npcmission = (MissionBean)localIterator2.next();
 
         if ((usermissionlist == null) || (usermissionlist.size() <= 0)) break label411;
         localIterator3 = usermissionlist.iterator(); 
        // continue;
         UserMission usermission = (UserMission)localIterator3.next();
         if (npcmission.getId() == usermission.getMissionid())
         {
           temp.remove(Integer.valueOf(npcmission.getId()));
           if (misid != 0) {
             if (usermission.getMissionid() == misid)
               dialog = setNpcDialog(userid, npcid, npcmission.getId(), usermission.getMissionstate());
           }
           else {
             dialog = setNpcDialog(userid, npcid, npcmission.getId(), usermission.getMissionstate());
           }
 
           tempUsermissionState = usermission.getMissionstate();
           if (dialog != null) {
             list.add(dialog);
           }
 
         }
 
       }
 
       if ((dialog != null) && (tempUsermissionState == 1000)) {
         NpcDialog tempNpcDialog = null;
         for (Enumeration e = temp.elements(); e.hasMoreElements(); ) {
           int missionid = ((Integer)e.nextElement()).intValue();
           UserMission usermission = getUserMission(userid, missionid);
           if (usermission != null) {
             tempNpcDialog = setNpcDialog(userid, npcid, missionid, 
               usermission.getMissionstate());
             if ((tempNpcDialog != null) && 
               (isShowDialog(ses, tempNpcDialog.getId()))) {
               dialog = tempNpcDialog;
               tempUsermissionState = usermission
                 .getMissionstate();
 
               list.add(tempNpcDialog);
             }
           }
         }
 
       }
 
       if ((dialog == null) || (tempUsermissionState == 1000))
       {
         NpcDialog tempNpcDialog = null;
         for (Enumeration e = temp.elements(); e.hasMoreElements(); ) {
           int missionid = ((Integer)e.nextElement()).intValue();
           if (misid != 0) {
             if (missionid == misid) {
               tempNpcDialog = setNpcDialog(userid, npcid, missionid, 0);
               if ((tempNpcDialog != null) && 
                 (isShowDialog(ses, tempNpcDialog.getId()))) {
                 dialog = tempNpcDialog;
 
                 list.add(tempNpcDialog);
               }
             }
           }
           else {
             tempNpcDialog = setNpcDialog(userid, npcid, missionid, 0);
             if ((tempNpcDialog != null) && 
               (isShowDialog(ses, tempNpcDialog.getId()))) {
               dialog = tempNpcDialog;
 
               list.add(tempNpcDialog);
             }
 
           }
 
         }
 
       }
 
       temp = null;
     }
 
     return list;
   }
 
   public static NpcDialog getSiteMissionDescr(int userid, int missionid) {
     NpcDialog dialog = null;
 
     UserMission mission = getUserMission(userid, missionid);
     if (mission != null) {
       dialog = getSiteStateDialog(missionid, mission.getMissionstate());
     }
     return dialog;
   }
 
   public static NpcDialog getMissionDescrForPaoHuan(int userid, int missionid) {
     NpcDialog dialog = null;
 
     UserMission mission = getUserMission(userid, missionid);
     if (mission != null) {
       dialog = getNPCStateDialog1(missionid, mission.getMissionstate(), userid);
     }
     return dialog;
   }
 
   public static NpcDialog getMissionDescr(int userid, int missionid) {
     NpcDialog dialog = null;
 
     UserMission mission = getUserMission(userid, missionid);
     if (mission != null) {
       dialog = getNPCStateDialog(missionid, mission.getMissionstate());
     }
     return dialog;
   }
 
   public static NpcDialog getMissionDescr1(int userid, int missionid) {
     NpcDialog dialog = null;
 
     UserMission mission = getUserMission(userid, missionid);
     if (mission != null) {
       dialog = getNPCStateDialog1(missionid, mission.getMissionstate());
     }
     return dialog;
   }
 
   public static String finishDialogCon(int roleid, int dialogid) {
     return finishDialogCon(roleid, getFinishDialogCon(dialogid));
   }
 
   public static String finishSiteDialogCon(int roleid, int dialogid) {
     return finishDialogCon(roleid, getSiteFinishDialogCon(dialogid));
   }
 
   public static String finishDialogCon(int roleid, ArrayList<DialogFinishCon> list) {
     StringBuffer sb = new StringBuffer();
     if (list != null) {
       for (DialogFinishCon bean : list) {
         switch (bean.getTypeid()) {
         case 1:
           Arming_Bean arming = ArmingLogic.getArmingClass(bean.getEventid());
           sb.append("装备上" + arming.getName() + ",");
           break;
         case 2:
           Arming_Bean armingBean = ArmingLogic.getArmingClass(bean.getEventid());
           sb.append("拥有" + bean.getNum() + "件" + armingBean.getName() + ",");
           break;
         case 3:
           NPCBean npcbean = NPCLogic.getNpcInfo(bean.getEventid());
           sb.append("击败" + bean.getNum() + "个" + npcbean.getName() + ",你目前击败了" + SanGuoLogic.getKillNpcNum(roleid, bean.getEventid()) + ",");
           break;
         case 4:
           sb.append("配置完机动点,");
           break;
         case 5:
           Goods_Bean goods = Goods_Logic.getGoodsInfo(bean.getEventid());
           if (goods != null) {
             sb.append("拥有" + bean.getNum() + "个" + goods.getName() + ",");
           }
           break;
         case 6:
           sb.append("拥有" + bean.getNum() + "点荣誉,");
           break;
         case 7:
           sb.append("级别大于" + bean.getNum() + "级");
           break;
         case 8:
           MissionBean a = getMissionInfo(bean.getEventid());
           if (a != null) {
             sb.append("完成" + a.getName() + "任务,");
           }
           break;
         case 9:
           break;
         case 10:
           break;
         case 11:
           NPCBean aa = NPCLogic.getNpcInfo(bean.getEventid());
           if (aa != null) {
             sb.append("拥有" + aa.getName() + "仙宠");
           }
           break;
         case 12:
           sb.append("拥有" + TitleLogic.getTitleName(bean.getEventid()) + "称号");
           break;
         case 13:
           SkillBean skill = SkillLogic.getSkillInfo(bean.getEventid());
           if (skill != null) {
             sb.append("技能[" + skill.getName() + "]熟练度要达到" + bean.getNum());
           }
           break;
         case 14:
           sb.append("级别小于" + bean.getNum() + "级");
           break;
         case 15:
           sb.append("拥有" + bean.getNum() + "级" + StoneBean.TYPE_NAME[bean.getEventid()] + "一个,");
           break;
         case 16:
           sb.append("需要拥有" + bean.getNum() + "金砖,");
           break;
         case 17:
           sb.append("需要拥有" + bean.getNum() + "银两,");
           break;
         case 18:
           sb.append("需要拥有任何" + bean.getNum() + "级装备,");
           break;
         case 19:
           sb.append("需要拥有任何" + bean.getNum() + "级书籍,");
         case 20:
         }
       }
 
     }
 
     return sb.toString();
   }
 
   public static boolean isFightWithNpc(int npcid, int dialogid, int roleid) {
     ArrayList<DialogFinishCon> list = getFinishDialogCon(dialogid);
     if ((list != null) && (list.size() > 0)) {
       for (DialogFinishCon bean : list) {
         if ((bean.getTypeid() == 3) && (bean.getEventid() == npcid)) {
           if (FbManager.usermap.containsKey(Integer.valueOf(roleid))) {
             if (FbManager.getCaseKillNpcNum(((FbCacheBean)FbManager.usermap.get(Integer.valueOf(roleid))).getCid(), bean.getEventid()) >= bean.getNum()) {
               return false;
             }
           }
           else if (SanGuoLogic.getKillNpcNum(roleid, bean.getEventid()) >= bean.getNum()) {
             return false;
           }
 
           return true;
         }
       }
     }
     return false;
   }
 
   private static boolean playerWearArming(User_Arming_Profile_Bean arming, int arming_calss_id) {
     if (arming != null) {
       Arming_Bean ab = null;
       if (arming.getBody() != 0) {
         ab = ArmingLogic.getArmingBeanByID(arming.getBody());
         if ((ab != null) && (ab.getClass_id() == arming_calss_id)) {
           return true;
         }
       }
       if (arming.getFoot() != 0) {
         ab = ArmingLogic.getArmingBeanByID(arming.getFoot());
         if ((ab != null) && (ab.getClass_id() == arming_calss_id)) {
           return true;
         }
       }
       if (arming.getHead() != 0) {
         ab = ArmingLogic.getArmingBeanByID(arming.getHead());
         if ((ab != null) && (ab.getClass_id() == arming_calss_id)) {
           return true;
         }
       }
       if (arming.getLeft_hand() != 0) {
         ab = ArmingLogic.getArmingBeanByID(arming.getLeft_hand());
         if ((ab != null) && (ab.getClass_id() == arming_calss_id)) {
           return true;
         }
       }
       if (arming.getNeck() != 0) {
         ab = ArmingLogic.getArmingBeanByID(arming.getNeck());
         if ((ab != null) && (ab.getClass_id() == arming_calss_id)) {
           return true;
         }
       }
       if (arming.getRight_hand() != 0) {
         ab = ArmingLogic.getArmingBeanByID(arming.getRight_hand());
         if ((ab != null) && (ab.getClass_id() == arming_calss_id)) {
           return true;
         }
       }
     }
     return false;
   }
 
   public static boolean isShowDialog(Session ses, int dialogid)
   {
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if ((FbManager.OPEN_FB) && (site.getArea_id() == 9))
     {
       MissionBean mb = getMissionInfoByDialogid(dialogid);
       if ((mb != null) && (mb.getType() == FB_MISSION_TYPE) && 
         (FbManager.isDoingFb(ses.getRoleid()))) {
         FbCacheBean fbCase = (FbCacheBean)FbManager.usermap.get(Integer.valueOf(ses.getRoleid()));
         return isFbShowDialog(ses, dialogid, fbCase.getCid());
       }
     }
 
     ArrayList<DialogFinishCon> list = getFinishDialogCon(dialogid);
     int roleid = ses.getRoleid();
     if ((list != null) && (list.size() > 0)) {
       UserRole att = User.getUserManagerCache(ses.getSid()).getUserRole();
       User_Arming_Profile_Bean arming = null;
 
       for (DialogFinishCon bean : list) {
         switch (bean.getTypeid()) {
         case 1:
           if (arming == null) {
             arming = ArmingLogic.getUserProfile(roleid);
           }
           if (!playerWearArming(arming, bean.getEventid())) {
             return false;
           }
           break;
         case 2:
           Arming_Bean myarming = ArmingLogic.getUserArmingByClassId(bean.getEventid(), roleid);
           if (myarming == null) {
             return false;
           }
           break;
         case 3:
           if (SanGuoLogic.getKillNpcNum(roleid, bean.getEventid()) < bean.getNum()) {
             return false;
           }
           break;
         case 4:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if (att.getAttpoint() > 0) {
             return false;
           }
           break;
         case 5:
           MyGoodsBean goods = Goods_Logic.getMyGoods(roleid, bean.getEventid());
           if ((goods == null) || (goods.getNum() + goods.getBd_num() < bean.getNum())) {
             return false;
           }
           break;
         case 6:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if (att.getHonour() < bean.getNum()) {
             return false;
           }
           break;
         case 7:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if (att.getLvl() < bean.getNum()) {
             return false;
           }
           break;
         case 8:
           UserMission usermission = getUserMission(roleid, bean.getEventid());
           if ((bean.getNum() != 0) && ((usermission == null) || (usermission.getMissionstate() != bean.getNum()))) {
             return false;
           }
           break;
         case 9:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if (att.getBaseRoletype() != bean.getEventid()) {
             return false;
           }
           break;
         case 10:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if (att.getSex() != bean.getEventid()) {
             return false;
           }
           break;
         case 11:
           if (CortegeLogic.getCortegeByNpcBaseId(roleid, bean.getEventid()) == null) {
             return false;
           }
           break;
         case 12:
           if (!TitleLogic.haveTitle(roleid, bean.getEventid())) {
             return false;
           }
           break;
         case 13:
           if (!SkillLogic.checkRoleSkillProficiency(roleid, bean.getEventid(), bean.getNum())) {
             return false;
           }
           break;
         case 14:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if (att.getLvl() >= bean.getNum()) {
             return false;
           }
           break;
         case 15:
           StoneBean stonebean = ArmingLogic.getStoneBeanByType(bean.getEventid(), roleid, bean.getNum());
           if (stonebean == null) {
             return false;
           }
           break;
         case 16:
           if (User.getRoleGold(roleid) < bean.getNum()) {
             return false;
           }
           break;
         case 17:
           if (User.getRoleSilver(roleid) < bean.getNum()) {
             return false;
           }
           break;
         case 18:
           ArrayList arminglist = ForgeLogic.getUserArmingListbyLevel(bean.getNum(), roleid);
           if (arminglist.size() == 0) {
             return false;
           }
           break;
         case 19:
           ArrayList booklist = Goods_Logic.getUserBookListByLevel(roleid, bean.getNum());
           if (booklist.size() == 0) {
             return false;
           }
           break;
         case 20:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if ((att.getRoletype() < 10) || (att.getBaseRoletype() != bean.getEventid())) {
             return false;
           }
           break;
         }
       }
     }
     return true;
   }
 
   public static boolean isFinishDialog(Session ses, int dialogid, int base_id, int mcount)
   {
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if ((FbManager.OPEN_FB) && (site.getArea_id() == 9)) {
       MissionBean mb = getMissionInfoByDialogid(dialogid);
       if ((mb != null) && (mb.getType() == FB_MISSION_TYPE) && 
         (FbManager.isDoingFb(ses.getRoleid()))) {
         FbCacheBean fbCase = (FbCacheBean)FbManager.usermap.get(Integer.valueOf(ses.getRoleid()));
         return isFbFinishDialog(ses, dialogid, fbCase.getCid());
       }
     }
 
     if ((base_id == 0) && (mcount > 1)) {
       return false;
     }
     ArrayList<DialogFinishCon> list = getFinishDialogCon(dialogid);
     int roleid = ses.getRoleid();
     if ((list != null) && (list.size() > 0)) {
       UserRole att = User.getUserManagerCache(ses.getSid()).getUserRole();
       User_Arming_Profile_Bean arming = null;
 
       for (DialogFinishCon bean : list) {
         switch (bean.getTypeid()) {
         case 1:
           if (arming == null) {
             arming = ArmingLogic.getUserProfile(roleid);
           }
           if (!playerWearArming(arming, bean.getEventid())) {
             return false;
           }
           break;
         case 2:
           Arming_Bean myarming = ArmingLogic.getUserArmingByClassId(bean.getEventid(), roleid);
           if (myarming == null) {
             return false;
           }
           break;
         case 3:
           if (SanGuoLogic.getKillNpcNum(roleid, bean.getEventid()) < bean.getNum()) {
             return false;
           }
           break;
         case 4:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if (att.getAttpoint() > 0) {
             return false;
           }
           break;
         case 5:
           MyGoodsBean goods = Goods_Logic.getMyGoods(roleid, bean.getEventid());
           if ((goods == null) || (goods.getNum() + goods.getBd_num() < bean.getNum())) {
             return false;
           }
           break;
         case 6:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if (att.getHonour() < bean.getNum()) {
             return false;
           }
           break;
         case 7:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if (att.getLvl() < bean.getNum()) {
             return false;
           }
           break;
         case 8:
           UserMission usermission = getUserMission(roleid, bean.getEventid());
           if ((bean.getNum() != 0) && ((usermission == null) || (usermission.getMissionstate() != bean.getNum()))) {
             return false;
           }
           break;
         case 9:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if (att.getBaseRoletype() != bean.getEventid()) {
             return false;
           }
           break;
         case 10:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if (att.getSex() != bean.getEventid()) {
             return false;
           }
           break;
         case 11:
           if (CortegeLogic.getCortegeByNpcBaseId(roleid, bean.getEventid()) == null) {
             return false;
           }
           break;
         case 12:
           if (!TitleLogic.haveTitle(roleid, bean.getEventid())) {
             return false;
           }
           break;
         case 13:
           if (!SkillLogic.checkRoleSkillProficiency(roleid, bean.getEventid(), bean.getNum())) {
             return false;
           }
           break;
         case 14:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if (att.getLvl() >= bean.getNum()) {
             return false;
           }
           break;
         case 15:
           StoneBean stonebean = ArmingLogic.getStoneBeanByType(bean.getEventid(), roleid, bean.getNum());
           if (stonebean == null) {
             return false;
           }
           break;
         case 16:
           if (User.getRoleGold(roleid) < bean.getNum()) {
             return false;
           }
           break;
         case 17:
           if (User.getRoleSilver(roleid) < bean.getNum()) {
             return false;
           }
           break;
         case 18:
           ArrayList arminglist = ForgeLogic.getUserArmingListbyLevel(bean.getNum(), roleid);
           if (arminglist.size() == 0) {
             return false;
           }
           break;
         case 19:
           ArrayList booklist = Goods_Logic.getUserBookListByLevel(roleid, bean.getNum());
           if (booklist.size() == 0) {
             return false;
           }
           break;
         case 20:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if ((att.getRoletype() < 10) || (att.getBaseRoletype() != bean.getEventid())) {
             return false;
           }
           break;
         }
       }
 
       for (DialogFinishCon bean : list)
         if (bean.getWant() == 1)
         {
           CortegeBean cortege;
           List<Arming_Bean> arming_list;
           switch (bean.getTypeid()) {
           case 1:
             break;
           case 2:
             Arming_Bean myarming = ArmingLogic.getUserArmingByClassId(bean.getEventid(), roleid);
             if (myarming != null) {
               ArmingLogic.chuckArming(roleid, myarming.getType(), myarming.getId());
             }
             break;
           case 3:
             SanGuoLogic.descreatePlayerKillNpcNum(roleid, bean.getEventid(), bean.getNum());
             break;
           case 4:
             break;
           case 5:
             MyGoodsBean mygoods = Goods_Logic.getMyGoods(roleid, bean.getEventid());
             if (mygoods != null) {
               if (mygoods.getBd_num() > 0) {
                 if (mygoods.getBd_num() >= bean.getNum()) {
                   BdSilverLogic.userAddBinDingGoods(roleid, mygoods.getId(), -bean.getNum(), 61);
                 } else {
                   BdSilverLogic.userAddBinDingGoods(roleid, mygoods.getId(), -mygoods.getBd_num(), 61);
                   Goods_Logic.userAddGoods(roleid, mygoods.getId(), -(bean.getNum() - mygoods.getBd_num()), 61);
                 }
               }
               else Goods_Logic.userAddGoods(roleid, mygoods.getId(), -bean.getNum(), 61);
             }
 
             break;
           case 6:
             break;
           case 11:
             ArrayList cortegeList = CortegeLogic.getAllCortegeByNpcBaseId(roleid, bean.getEventid());
             if ((cortegeList != null) && (cortegeList.size() > 0))
             {
               int lvl = 0;
               int cid = 0;
               for (int i = 0; i < cortegeList.size(); i++)
               {
                 cortege = (CortegeBean)cortegeList.get(i);
 
                 if (!LockLogic.isLock(roleid, cortege.getId(), 1))
                 {
                   arming_list = CortegeArmingLogic.getCortegeArmingList(cortege.getId());
                   if ((arming_list != null) && (arming_list.size() > 0))
                   {
                     for (Arming_Bean armin : arming_list)
                     {
                       if (LockLogic.isLock(roleid, armin.getId(), 2))
                       {
                         break;
                       }
                     }
                   }
                   if (lvl == 0) {
                     lvl = cortege.getLvl();
                     cid = cortege.getId();
                   }
                   else if (lvl > cortege.getLvl()) {
                     lvl = cortege.getLvl();
                     cid = cortege.getId();
                   }
                 }
               }
               if ((lvl > 0) && (cid > 0))
                 CortegeLogic.updateCortegeRoleID(roleid, 1000, cid);
               else {
                 return false;
               }
 
             }
 
             break;
           case 15:
             StoneBean s_bean = ArmingLogic.getStoneBeanByType(bean.getEventid(), roleid, bean.getNum());
             if (s_bean != null) {
               ArmingDAO.delUserStone(roleid, s_bean.getId());
 
               ArmingDAO.update_delStone(s_bean.getId());
 
               ArmingDAO.save_stone_log(roleid, s_bean.getId(), s_bean.getLevel(), 28);
               ArmingLogic.clearUserStoneBufByUser(roleid);
               ArmingLogic.clearUserStoneBuf(roleid, s_bean.getId());
             }
             break;
           case 16:
             TempLogic.userAddGold(roleid, -bean.getNum(), 43, 0, 0);
             break;
           case 17:
             TempLogic.userAddMoney(roleid, -bean.getNum(), 43, 0, 0);
             break;
           case 18:
             ArrayList<Arming_Bean> arminglist = ForgeLogic.getUserArmingListbyLevel(bean.getNum(), roleid);
             cortege = (CortegeBean) arminglist.iterator(); if (((Iterator) cortege).hasNext()) { Arming_Bean arming_bean = (Arming_Bean)((Iterator) cortege).next();
               ArmingLogic.chuckArming(roleid, arming_bean.getType(), arming_bean.getId());
             }
 
             break;
           case 19:
             ArrayList booklist = Goods_Logic.getUserBookListByLevel(roleid, bean.getNum());
             arming_list = (List<Arming_Bean>) booklist.iterator(); if (((Iterator) arming_list).hasNext()) { MyGoodsBean mygoodsbean = (MyGoodsBean)((Iterator) arming_list).next();
               Goods_Logic.userAddGoods(roleid, mygoodsbean.getId(), -1, 61); } break;
           case 7:
           case 8:
           case 9:
           case 10:
           case 12:
           case 13:
           case 14: }  }  
     }return true;
   }
 
   public static boolean isFinishSiteDialogCon(Session ses, int dialogid) {
     ArrayList<DialogFinishCon> list = getSiteFinishDialogCon(dialogid);
     int roleid = ses.getRoleid();
     if ((list != null) && (list.size() > 0)) {
       UserRole att = User.getUserManagerCache(ses.getSid()).getUserRole();
       User_Arming_Profile_Bean arming = null;
 
       for (DialogFinishCon bean : list) {
         switch (bean.getTypeid()) {
         case 1:
           if (arming == null) {
             arming = ArmingLogic.getUserProfile(roleid);
           }
           if (!playerWearArming(arming, bean.getEventid())) {
             return false;
           }
           break;
         case 2:
           Arming_Bean myarming = ArmingLogic.getUserArmingByClassId(bean.getEventid(), roleid);
           if (myarming == null) {
             return false;
           }
           break;
         case 3:
           if (SanGuoLogic.getKillNpcNum(roleid, bean.getEventid()) < bean.getNum()) {
             return false;
           }
           break;
         case 4:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if (att.getAttpoint() > 0) {
             return false;
           }
           break;
         case 5:
           MyGoodsBean mygoods = Goods_Logic.getMyGoods(roleid, bean.getEventid());
           if ((mygoods == null) || (mygoods.getNum() + mygoods.getBd_num() < bean.getNum())) {
             return false;
           }
           break;
         case 6:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if (att.getHonour() < bean.getNum()) {
             return false;
           }
           break;
         case 7:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if (att.getLvl() < bean.getNum()) {
             return false;
           }
           break;
         case 8:
           UserMission usermission = getUserMission(roleid, bean.getEventid());
           if ((bean.getNum() != 0) && ((usermission == null) || (usermission.getMissionstate() != bean.getNum()))) {
             return false;
           }
           break;
         case 9:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if (att.getBaseRoletype() != bean.getEventid()) {
             return false;
           }
           break;
         case 10:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if (att.getSex() != bean.getEventid()) {
             return false;
           }
           break;
         case 11:
           CortegeBean cortegeBean = CortegeDAO.getCortegeByNpcBaseId(roleid, bean.getEventid());
           SanguoResponse rps = new SanguoResponse();
           if (cortegeBean != null)
           {
             if (LockLogic.isLock(roleid, cortegeBean.getId(), 1))
             {
               RequestProcess.sendMsgBox(rps, "您的副将已经上锁,请您解锁后再提交任务.");
               return false;
             }
             List<Arming_Bean> arming_list = CortegeArmingLogic.getCortegeArmingList(cortegeBean.getId());
             if (arming_list != null)
             {
               for (Arming_Bean armin : arming_list)
               {
                 if (LockLogic.isLock(roleid, armin.getId(), 2))
                 {
                   RequestProcess.sendMsgBox(rps, "您的副将身上带有加锁的装备,请您解锁或卸下该装备再提交任务");
                   return false;
                 }
               }
             }
           }
           else
           {
             return false;
           }
           break;
         case 12:
           if (!TitleLogic.haveTitle(roleid, bean.getEventid())) {
             return false;
           }
           break;
         case 13:
           if (!SkillLogic.checkRoleSkillProficiency(roleid, bean.getEventid(), bean.getNum())) {
             return false;
           }
           break;
         case 14:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if (att.getLvl() >= bean.getNum()) {
             return false;
           }
           break;
         case 15:
           StoneBean stonebean = ArmingLogic.getStoneBeanByType(bean.getEventid(), roleid, bean.getNum());
           if (stonebean == null) {
             return false;
           }
           break;
         case 16:
           if (User.getRoleGold(roleid) < bean.getNum()) {
             return false;
           }
           break;
         case 17:
           if (User.getRoleSilver(roleid) < bean.getNum()) {
             return false;
           }
           break;
         case 18:
           ArrayList arminglist = ForgeLogic.getUserArmingListbyLevel(bean.getNum(), roleid);
           if (arminglist.size() == 0) {
             return false;
           }
           break;
         case 19:
           ArrayList booklist = Goods_Logic.getUserBookListByLevel(roleid, bean.getNum());
           if (booklist.size() == 0) {
             return false;
           }
           break;
         case 20:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if ((att.getRoletype() < 10) || (att.getBaseRoletype() != bean.getEventid())) {
             return false;
           }
           break;
         }
       }
     }
     return true;
   }
 
   public static boolean needFinishSiteDialogCon(Session ses, int dialogid) {
     ArrayList<DialogFinishCon> list = getSiteFinishDialogCon(dialogid);
     int roleid = ses.getRoleid();
     if ((list != null) && (list.size() > 0)) {
       UserRole att = User.getUserManagerCache(ses.getSid()).getUserRole();
       User_Arming_Profile_Bean arming = null;
 
       for (DialogFinishCon bean : list) {
         switch (bean.getTypeid()) {
         case 1:
           if (arming == null) {
             arming = ArmingLogic.getUserProfile(roleid);
           }
           if (!playerWearArming(arming, bean.getEventid())) {
             return false;
           }
           break;
         case 2:
           Arming_Bean myarming = ArmingLogic.getUserArmingByClassId(bean.getEventid(), roleid);
           if (myarming == null) {
             return false;
           }
           break;
         case 3:
           if (SanGuoLogic.getKillNpcNum(roleid, bean.getEventid()) < bean.getNum()) {
             return false;
           }
           break;
         case 4:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if (att.getAttpoint() > 0) {
             return false;
           }
           break;
         case 5:
           MyGoodsBean mygoods = Goods_Logic.getMyGoods(roleid, bean.getEventid());
           if ((mygoods == null) || (mygoods.getNum() + mygoods.getBd_num() < bean.getNum())) {
             return false;
           }
           break;
         case 6:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if (att.getHonour() < bean.getNum()) {
             return false;
           }
           break;
         case 7:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if (att.getLvl() < bean.getNum()) {
             return false;
           }
           break;
         case 8:
           UserMission usermission = getUserMission(roleid, bean.getEventid());
           if ((bean.getNum() != 0) && ((usermission == null) || (usermission.getMissionstate() != bean.getNum()))) {
             return false;
           }
           break;
         case 9:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if (att.getBaseRoletype() != bean.getEventid()) {
             return false;
           }
           break;
         case 10:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if (att.getSex() != bean.getEventid()) {
             return false;
           }
           break;
         case 11:
           if (CortegeLogic.getCortegeByNpcBaseId(roleid, bean.getEventid()) == null) {
             return false;
           }
           break;
         case 12:
           if (!TitleLogic.haveTitle(roleid, bean.getEventid())) {
             return false;
           }
           break;
         case 13:
           if (!SkillLogic.checkRoleSkillProficiency(roleid, bean.getEventid(), bean.getNum())) {
             return false;
           }
           break;
         case 14:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if (att.getLvl() >= bean.getNum()) {
             return false;
           }
           break;
         case 15:
           StoneBean stonebean = ArmingLogic.getStoneBeanByType(bean.getEventid(), roleid, bean.getNum());
           if (stonebean == null) {
             return false;
           }
           break;
         case 16:
           if (User.getRoleGold(roleid) < bean.getNum()) {
             return false;
           }
           break;
         case 17:
           if (User.getRoleSilver(roleid) < bean.getNum()) {
             return false;
           }
           break;
         case 18:
           ArrayList arminglist = ForgeLogic.getUserArmingListbyLevel(bean.getNum(), roleid);
           if (arminglist.size() == 0) {
             return false;
           }
           break;
         case 19:
           ArrayList booklist = Goods_Logic.getUserBookListByLevel(roleid, bean.getNum());
           if (booklist.size() == 0) {
             return false;
           }
           break;
         case 20:
           if (att == null) {
             att = User.loadUserRole(roleid);
           }
           if ((att.getRoletype() < 10) || (att.getBaseRoletype() != bean.getEventid())) {
             return false;
           }
           break;
         }
       }
     }
     return true;
   }
 
   public static boolean reCoverSiteDialogThing(int userid, int dialogid) {
     ArrayList<DialogFinishCon> list = getSiteFinishDialogCon(dialogid);
     if ((list != null) && (list.size() > 0)) {
       for (DialogFinishCon bean : list) {
         if (bean.getWant() == 1) {
           switch (bean.getTypeid()) {
           case 1:
             break;
           case 2:
             Arming_Bean myarming = ArmingLogic.getUserArmingByClassId(bean.getEventid(), userid);
             if (myarming != null) {
               ArmingLogic.chuckArming(userid, myarming.getType(), myarming.getId());
             }
             break;
           case 3:
             SanGuoLogic.descreatePlayerKillNpcNum(userid, bean.getEventid(), bean.getNum());
             break;
           case 4:
             break;
           case 5:
             MyGoodsBean mygoods = Goods_Logic.getMyGoods(userid, bean.getEventid());
             if (mygoods != null) {
               if (mygoods.getBd_num() > 0) {
                 if (mygoods.getBd_num() >= bean.getNum()) {
                   BdSilverLogic.userAddBinDingGoods(userid, mygoods.getId(), -bean.getNum(), 61);
                 } else {
                   BdSilverLogic.userAddBinDingGoods(userid, mygoods.getId(), -mygoods.getBd_num(), 61);
                   Goods_Logic.userAddGoods(userid, mygoods.getId(), -(bean.getNum() - mygoods.getBd_num()), 61);
                 }
               }
               else Goods_Logic.userAddGoods(userid, mygoods.getId(), -bean.getNum(), 61);
             }
 
             break;
           case 6:
           }
 
         }
 
       }
 
     }
 
     return true;
   }
 
   public static String finishDialogPrize(String sid, int userid, int dialogid)
   {
     ArrayList list = getDialogFinishPrize(dialogid);
     return prizePlayer(sid, userid, list, dialogid);
   }
 
   public static String siteFinishDialogPrize(String sid, int userid, int dialogid)
   {
     ArrayList list = getSiteDialogFinishPrize(dialogid);
     return prizePlayer(sid, userid, list, dialogid);
   }
 
   public static String processDialogPrize(String sid, int userid, int dialogid)
   {
     ArrayList list = getDialogProcessPrize(dialogid);
     return prizePlayer(sid, userid, list, dialogid);
   }
 
   public static String processDialogPrizeInfro(int dialogid) {
     ArrayList list = getDialogProcessPrize(dialogid);
     return prizePlayerIntro(list);
   }
 
   public static boolean ifGoodsInfo(int gid)
   {
     boolean flag = false;
     for (int g : goodsInfo) {
       if (g == gid) {
         flag = true;
         break;
       }
     }
     return flag;
   }
 
   public static String prizePlayer(String sid, int userid, ArrayList<DialogPrize> list, int dialogid)
   {
     synchronized (prize_player) {
       Session ses = Session.getSession(sid);
       if (ses == null) {
         return "";
       }
       int mission_id = getMissionIDByDialogID(dialogid);
       if (mission_id <= 0) {
         return "";
       }
       StringBuffer m = new StringBuffer();
       if ((list != null) && (list.size() > 0)) {
         for (DialogPrize bean : list) {
           boolean can_get = false;
           if (FbLogic.getFBIDByMission(mission_id) > 0) {
             can_get = true;
           } else {
             int request_count = MissionDAO.getDialogPrizeRequestCount(userid, dialogid, bean.getPrizetype(), bean.getPrizeevent());
             if (request_count == 0) {
               can_get = true;
               MissionDAO.addDialogPrizeLog(userid, mission_id, dialogid, bean.getPrizetype(), bean.getPrizeevent());
             } else {
               if ((request_count > 3) && (User.getLvl(userid) < 60) && (User.getRoleType(sid) < 10) && 
                 (VipLogic.getRoleVipLvlByRoleid(userid) < 0)) {
                 RoleLogic.lockRoleLogon(1000, userid, -1, "系统自动封号D" + dialogid + "C" + request_count);
                 return "";
               }
 
               MissionDAO.updateDialogPrizeLog(userid, dialogid, bean.getPrizetype(), bean.getPrizeevent());
               continue;
             }
           }
           switch (bean.getPrizetype()) {
           case 1:
             User.increateRoleExp(userid, bean.getPrizenum());
             User.setCacheExp(sid, User.getExp(sid) + bean.getPrizenum());
             m.append("奖励" + bean.getPrizenum() + "点经验.");
 
             if (User.playerUpgrade(sid)) {
               User.reloadUserRole(sid);
             }
 
             break;
           case 2:
             Goods_Bean goods = Goods_Logic.getGoodsInfo(bean.getPrizeevent());
             if ((goods != null) && ((goods.getWeight() == 0) || (TempLogic.getUserSpace(sid) >= goods.getWeight() * bean.getPrizenum()))) {
               Goods_Logic.userAddGoods(userid, bean.getPrizeevent(), bean.getPrizenum(), 62);
               if ((bean.getPrizenum() > 2) && (ifGoodsInfo(bean.getPrizeevent()))) {
                 RoleLogic.lockRoleLogon(1000, userid, -1, "系统自动封号D" + dialogid + "M" + mission_id + "," + bean.getPrizeevent() + "," + bean.getPrizenum());
                 return "";
               }
 
               m.append("奖励" + goods.getName() + bean.getPrizenum() + "个.");
             }
             break;
           case 3:
             Arming_Bean ab = ArmingLogic.getArmingClass(bean.getPrizeevent());
             if ((ab != null) && (TempLogic.getUserSpace(sid) >= ab.getWeight())) {
               int a_id = ArmingShopDAO.create_Arming_For_User(ab, 1, userid, 5);
               ArmingLogic.clearUserArmingsBuf(userid);
 
               m.append("奖励" + ab.getName() + bean.getPrizenum() + "件.");
 
               if ((User.getLvl(sid) <= 20) && (a_id > 0))
               {
                 ArmingDAO.eqArming(userid, ab.getType(), a_id);
                 ArmingLogic.clearUserArmingProBuf(userid);
                 ArmingLogic.clearUserArmingsBuf(userid, ab.getType());
               }
 
             }
 
             break;
           case 4:
             if (SanGuoUtil.ifPlayerCanGetBinDingSilver(userid)) {
               BdSilverLogic.userAddBdSliver(userid, bean.getPrizenum(), 40, 0, 0);
               m.append("奖励" + bean.getPrizenum() + "个绑定银");
             } else {
               TempLogic.userAddMoney(userid, bean.getPrizenum()*2, 40, 0, 0);
               m.append("奖励" + bean.getPrizenum()*2 + "个银两");
             }
 
             break;
           case 5:
             break;
           case 6:
             SkillBean skillbean = SkillLogic.getSkillInfo(bean.getPrizeevent());
             if (skillbean != null) {
               m.append("奖励" + skillbean.getName() + "技能.");
               SkillLogic.insertRoleSkill(userid, bean.getPrizeevent());
             }
             break;
           case 7:
             TitleLogic.increateUserTitle(userid, bean.getPrizeevent());
             m.append("奖励" + TitleLogic.getTitleName(bean.getPrizeevent()) + "称号.");
             break;
           case 8:
             SkillLogic.upgradeRoleSkill(userid, bean.getPrizeevent());
             SkillBean info = SkillLogic.getSkillInfo(bean.getPrizeevent());
             if (info != null) {
               m.append("奖励" + info.getName() + "技能升级.");
             }
             break;
           case 9:
             NPCBean npc = NPCLogic.getNpcInfo(bean.getPrizeevent());
             if (npc != null) {
               m.append("奖励" + npc.getName() + "仙宠.");
               int id = CortegeLogic.insertCortege(userid, bean.getPrizeevent(), 4);
               CortegeLogic.setCortegeFight(id, sid);
             }
             break;
           case 10:
             m.append(getFbBonus(userid, bean.getPrizenum()));
             break;
           case 11:
             NPCBean anpc = NPCLogic.getNpcInfo(bean.getPrizeevent());
             if (anpc != null) {
               m.append("奖励拥有飞砂走石技能的" + anpc.getName() + "仙宠.");
               int id = CortegeLogic.insertCortege(userid, bean.getPrizeevent(), 4);
               if (id > 0) {
                 SkillDAO.insertCortegeSkill(id, 3, 3, 1, 1000);
                 CortegeLogic.setCortegeFight(id, sid);
               }
             }
 
             break;
           case 12:
             int standarExp = SanGuoLogic.getStandarExp(User.getLvl(sid)) * bean.getPrizenum();
             User.increateRoleExp(userid, standarExp);
             User.setCacheExp(sid, User.getExp(sid) + standarExp);
             m.append("奖励" + bean.getPrizenum() + "倍标准经验值" + standarExp + "点.");
             break;
           case 13:
             SanGuoDAO.deleteKillNpcLogs(userid, bean.getPrizeevent());
             break;
           case 15:
             User.getUserRole(sid).setMis_mode(bean.getPrizeevent());
             int mymode = User.getMyModeid(sid);
             if (mymode != 0) {
               User.getUserRole(sid).setModeid(mymode);
             }
             break;
           case 16:
             User.getUserRole(sid).setMis_mode(0);
           case 14:
           }
         }
       }
       return m.toString();
     }
   }
 
   public static String prizePlayerIntro(ArrayList<DialogPrize> list) {
     StringBuffer m = new StringBuffer();
     if ((list != null) && (list.size() > 0)) {
       for (DialogPrize bean : list) {
         switch (bean.getPrizetype()) {
         case 1:
           m.append(bean.getPrizenum() + "点经验,");
           break;
         case 2:
           Goods_Bean goods = Goods_Logic.getGoodsInfo(bean
             .getPrizeevent());
           if (goods != null) {
             m.append(goods.getName() + bean.getPrizenum() + 
               "个,");
           }
           break;
         case 3:
           Arming_Bean ab = ArmingLogic.getArmingClass(bean
             .getPrizeevent());
           if (ab != null) {
             m.append(ab.getName() + bean.getPrizenum() + 
               "件,");
           }
           break;
         case 4:
           m.append(bean.getPrizenum() + "[/n],");
           break;
         case 6:
           SkillBean skillbean = SkillLogic.getSkillInfo(bean
             .getPrizeevent());
           if (skillbean != null) {
             m.append(skillbean.getName() + "技能,");
           }
           break;
         case 7:
           m.append(TitleLogic.getTitleName(bean.getPrizeevent()) + 
             "称号,");
           break;
         case 8:
           SkillBean info = SkillLogic.getSkillInfo(bean.getPrizeevent());
           if (info != null) {
             m.append(info.getName() + "技能升级,");
           }
           break;
         case 9:
           NPCBean npc = NPCLogic.getNpcInfo(bean.getPrizeevent());
           if (npc != null) {
             m.append(npc.getName() + "仙宠,");
           }
           break;
         case 10:
           m.append("神秘奖励,");
           break;
         case 11:
           NPCBean anpc = NPCLogic.getNpcInfo(bean.getPrizeevent());
           if (anpc != null) {
             m.append("拥有飞砂走石技能的" + anpc.getName() + "仙宠,");
           }
           break;
         case 12:
           m.append(bean.getPrizenum() + "倍标准经验值,");
           break;
         case 13:
           m.append(bean.getPrizenum() + ",");
           break;
         case 14:
           m.append(bean.getPrizenum() + "级宝石一个!,");
         case 5:
         case 15:
         }
       }
 
     }
 
     String retstr = m.toString();
     if (!retstr.equals("")) {
       retstr = "完成任务将获得" + retstr;
       retstr = retstr.substring(0, retstr.lastIndexOf(","));
     }
     return retstr;
   }
 
   public static String getFbBonus(int roleid, int fbid)
   {
     if (fbid > 100) {
       return MissionDAO.getFBBonusExt(roleid, fbid);
     }
     int randnum = new Random().nextInt(1000);
     if (randnum < 50)
       return MissionDAO.getFBBonus(roleid, fbid);
     if ((randnum >= 50) && (randnum < 350)) {
       Goods_Logic.userAddGoods(roleid, 124, 1, 62);
       return "恭喜您获得2000两代金券1个!";
     }if ((randnum >= 350) && (randnum < 650)) {
       Goods_Logic.userAddGoods(roleid, 154, 1, 62);
       return "恭喜您获得奇珍原石1个!";
     }if ((randnum >= 650) && (randnum < 800)) {
       Goods_Logic.userAddGoods(roleid, 68, 1, 62);
       return "恭喜您获得收妖银葫1个!";
     }if ((randnum >= 800) && (randnum < 1000)) {
       Goods_Logic.userAddGoods(roleid, 87, 1, 62);
       return "恭喜您获得微光宝盒1个!";
     }
     return "您这次什么也没得到,明天再来吧!";
   }
 
   public static int push10PaoHuanMission(int role_id)
   {
     int randnum = new Random().nextInt(3);
     if (randnum == 0) {
       updateUserMissionState(role_id, 229, 1, 1769);
       return 229;
     }
     if (randnum == 1) {
       updateUserMissionState(role_id, 230, 1, 1775);
       return 230;
     }
     if (randnum == 2) {
       updateUserMissionState(role_id, 231, 1, 1782);
       return 231;
     }
     return 0;
   }
 
   public static int push10PaoHuanMission2(int role_id) {
     int randnum = new Random().nextInt(3);
     if (randnum == 0) {
       updateUserMissionState(role_id, 232, 1, 1769);
       return 232;
     }
     if (randnum == 1) {
       updateUserMissionState(role_id, 233, 1, 1775);
       return 233;
     }
     if (randnum == 2) {
       updateUserMissionState(role_id, 234, 1, 1782);
       return 234;
     }
     return 0;
   }
 
   private static NpcDialog setNpcDialog(int roleid, int npcid, int missionid, int missionstate)
   {
     NpcDialog dialog = null;
     MissionBean mission = getMissionInfo(missionid);
     if (mission.getType() == 2) {
       FluctuantCache.getInstance().terminateCacheObject("getNpcAllDialogByRoleid|" + npcid + "|" + missionid + "|" + roleid);
     }
     ArrayList<NpcDialog> list = getNpcAllDialogByRoleid(roleid, npcid, missionid);
     if ((list != null) && (list.size() > 0)) {
       for (NpcDialog bean : list) {
         if ((missionstate >= bean.getStart_state()) && 
           (missionstate <= bean.getEnd_state())) {
           dialog = new NpcDialog();
           dialog.setEnd_state(bean.getEnd_state());
           dialog.setId(bean.getId());
           dialog.setMissionId(bean.getMissionId());
           dialog.setStart_state(bean.getStart_state());
           dialog.setFly_type_in(bean.getFly_type_in());
           dialog.setFly_type_out(bean.getFly_type_out());
           dialog.setFly_id(bean.getFly_id());
           dialog.setNpcid(bean.getNpcid());
           break;
         }
       }
     }
     return dialog;
   }
 
   public static ArrayList<NpcDialog> getNpcAllDialogByRoleid(int roleid, int npcid, int missionid)
   {
     ArrayList list = null;
     String key = "getNpcAllDialogByRoleid|" + npcid + "|" + missionid + "|" + 
       roleid;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = MissionDAO.getNpcDialog(npcid, missionid, roleid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<Integer> getNpcFLy() {
     ArrayList list = null;
     String key = "getNpcFLy|";
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = MissionDAO.getNpcFLy();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static boolean updateUserMissionState(int userid, int missionid, int missionstate, int npc_id)
   {
     if (FbManager.OPEN_FB) {
       Session ses = Session.getSession(userid);
       if (ses != null) {
         SiteBean site = User.getUserCurSite(ses.getSid());
         if (site.getArea_id() == 9) {
           MissionBean mb = getMissionInfo(missionid);
           if ((mb != null) && (mb.getType() == FB_MISSION_TYPE)) {
             if (FbManager.isDoingFb(userid)) {
               updateCaseMissionState(userid, missionid, missionstate, npc_id);
             }
             return true;
           }
         }
       }
     }
     boolean f = false;
     boolean ff = false;
     if ((missionstate == -1) && ((missionid == 34) || (missionid == 52) || (missionid == 53))) {
       UserMission paohuan = getUserMission(userid, missionid);
       if ((paohuan != null) && 
         (paohuan.getMissionstate() != -1)) {
         AccomplishmentLogic.updateAccomplishment(userid, 26, 0, 1);
       }
     }
 
     if (npc_id > 0)
       f = MissionDAO.updateUserMission(userid, missionid, missionstate, npc_id);
     else {
       f = MissionDAO.updateUserMission(userid, missionid, missionstate);
     }
     if (!f) {
       ff = MissionDAO.insertUserMission(userid, missionid, missionstate, npc_id);
       if ((missionid == 34) || (missionid == 52) || (missionid == 53)) {
         MissionDAO.clearDialogPrizeLogByMissionID(userid, missionid);
       }
     }
     Session ses = Session.getSession(userid);
     if ((missionid == 17) && (missionstate == -1)) {
       User.updateRoleHomePlace(userid, 5);
       User.setUserHomePlace(ses.getSid(), 5);
     }
     if ((missionid == 61) && ((missionstate > 3) || (missionstate == -1))) {
       String key = "getUserMissionForNPC555|61|" + userid + "|" + 3;
       FluctuantCache.getInstance().terminateCacheObject(key);
     }
     ses.setAttribute("sendHelpTxt", Integer.valueOf(1));
     terminateCacheUnDoneMission(userid);
     terminateCacheUnDoneMission1(userid, 2);
     if (missionstate == -1) {
       ses.removeAttribute("automatic_Routing");
       NPCLogic.deleteUserAlsoPick(userid);
     }
     FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + userid);
     return ff;
   }
 
   public static void deleteUserMission(int userid, int missionid) {
     MissionDAO.deleteUserMission(userid, missionid);
     FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + userid);
   }
 
   public static UserMission getUserMission(int userid, int missionid) {
     return MissionDAO.getUserMission(userid, missionid);
   }
 
   public static ArrayList<DialogFinishCon> getSiteFinishDialogCon(int dialogid) {
     ArrayList list = null;
     String key = "getSiteFinishDialogCon|" + dialogid;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = MissionDAO.getSiteFinishDialogCon(dialogid);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<SiteMissionDialog> getSiteMissionDialog(int siteid) {
     ArrayList list = null;
     String key = "getSiteMissionDialog|" + siteid;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = MissionDAO.getSiteMissionDialog(siteid);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<DialogFinishCon> getFinishDialogCon(int dialogid)
   {
     ArrayList list = null;
     String key = "SGgetFinishDialogCon|" + dialogid;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = MissionDAO.getFinishDialogCon(dialogid);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static int getEventByDialogAndTypeId(int dialogid, int typeid) {
     ArrayList<DialogFinishCon> list = getFinishDialogCon(dialogid);
     for (DialogFinishCon bean : list) {
       if (bean.getTypeid() == typeid) {
         return bean.getEventid();
       }
     }
     return 0;
   }
 
   public static ArrayList<DialogPrize> getSiteDialogFinishPrize(int dialogid) {
     ArrayList list = null;
     String key = "getSiteDialogFinishPrize|" + dialogid;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = MissionDAO.getSiteDialogFinishPrize(dialogid);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void terminateCacheFinishPrizeObject(int dialogid) {
     PermanentCache.getInstance().terminateCacheObject("SGgetDialogFinishPrize|" + dialogid);
   }
 
   public static ArrayList<DialogPrize> getDialogFinishPrize(int dialogid)
   {
     ArrayList list = null;
     String key = "SGgetDialogFinishPrize|" + dialogid;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = MissionDAO.getDialogFinishPrize(dialogid);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<DialogPrize> getDialogProcessPrize(int dialogid)
   {
     ArrayList list = null;
     String key = "SGgetDialogProcessPrize|" + dialogid;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = MissionDAO.getDialogProcessPrize(dialogid);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<MissionBean> getNpcMission(int npcid)
   {
     ArrayList list = null;
     boolean flag = false;
     String key = "SGgetNpcMission|" + npcid;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = MissionDAO.getNpcMission(npcid);
       PermanentCache.getInstance().putCacheObject(key, list);
       flag = true;
     }
 
     return list;
   }
 
   public static ArrayList<DialogReply> getSiteDialogReply(int dialogid)
   {
     ArrayList list = null;
     String key = "getSiteDialogReply|" + dialogid;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = MissionDAO.getSiteDialogReply(dialogid);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<DialogReply> getDialogReply(int dialogid)
   {
     ArrayList list = null;
     String key = "SGgetDialogReply|" + dialogid;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = MissionDAO.getDialogReply(dialogid);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<UserMission> getUserAllUnDoneMission(int userid)
   {
     ArrayList list = null;
     String key = "getUserAllUnDoneMission|" + userid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = MissionDAO.getUserAllUnDoneMission(userid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<UserMission> getUserAllUnDoneMission1(int userid, int type) {
     ArrayList list = null;
     String key = "getUserAllUnDoneMission|" + userid + "|" + type;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = MissionDAO.getUserAllUnDoneMission1(userid, type);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void terminateCacheUnDoneMission(int userid) {
     FluctuantCache.getInstance().terminateCacheObject("getUserAllUnDoneMission|" + userid);
   }
 
   public static void terminateCacheUnDoneMission1(int userid, int type)
   {
     FluctuantCache.getInstance().terminateCacheObject("getUserAllUnDoneMission|" + userid + "|" + type);
   }
 
   public static NpcDialog getSiteStateDialog(int mission, int startstate)
   {
     NpcDialog bean = null;
     String key = "getSiteStateDialog|" + mission + "|" + startstate;
     if ((bean = (NpcDialog)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = MissionDAO.getSiteStateDialog(mission, startstate);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static NpcDialog getNPCStateDialog(int mission, int startstate, int role_id)
   {
     NpcDialog bean = MissionDAO.getStateDialog(mission, startstate, role_id);
     return bean;
   }
 
   public static NpcDialog getNPCStateDialog(int mission, int startstate)
   {
     NpcDialog bean = null;
     String key = "SGgetNPCStateDialog|" + mission + "|" + startstate;
     if ((bean = (NpcDialog)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = MissionDAO.getStateDialog(mission, startstate);
       if (bean != null) {
         bean.setDescr(replaceDescr(bean.getDescr()));
         bean.setState_finish_message(replaceDescr(bean.getState_finish_message()));
       }
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static NpcDialog getNPCStateDialog1(int mission, int startstate) {
     NpcDialog bean = null;
     String key = "SGgetNPCStateDialog|" + mission + "|" + startstate;
     if ((bean = (NpcDialog)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = MissionDAO.getStateDialog1(mission, startstate);
       if (bean != null) {
         bean.setDescr(replaceDescr(bean.getDescr()));
         bean.setState_finish_message(replaceDescr(bean.getState_finish_message()));
       }
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static NpcDialog getNPCStateDialog1(int mission, int startstate, int roleid) {
     NpcDialog bean = null;
 
     bean = MissionDAO.getStateDialog(mission, startstate, roleid);
     if (bean != null) {
       bean.setDescr(replaceDescr(bean.getDescr()));
       bean.setState_finish_message(replaceDescr(bean.getState_finish_message()));
     }
 
     return bean;
   }
 
   public static String replaceDescr(String descr)
   {
     if ((descr != null) && (descr.length() > 0) && (descr.indexOf("%d=") > 0)) {
       int dialogid = Tools.getInt(descr.substring(descr.indexOf("%d=") + 3, descr.indexOf("%t=")));
       int typeid = Tools.getInt(descr.substring(descr.indexOf("%t=") + 3).trim());
       descr = descr.substring(0, descr.indexOf("%d="));
       if ((dialogid > 0) && (typeid > 0)) {
         ArrayList<DialogFinishCon> list = getFinishDialogCon(dialogid);
         for (DialogFinishCon finishCon : list) {
           if (finishCon.getTypeid() == typeid) {
             if (typeid == 5) {
               Goods_Bean goods = Goods_Logic.getGoodsInfo(finishCon.getEventid());
               if (goods == null) break;
               descr = descr.replaceAll("%num", String.valueOf(finishCon.getNum()));
               descr = descr.replaceAll("%name", goods.getName()); break;
             }
             if (typeid == 11) {
               NPCBean npcBean = NPCLogic.getNpcInfo(finishCon.getEventid());
               if (npcBean == null) break;
               descr = descr.replaceAll("%num", String.valueOf(finishCon.getNum()));
               descr = descr.replaceAll("%name", npcBean.getName()); break;
             }
             if (typeid == 15) {
               descr = descr.replaceAll("%num", String.valueOf(finishCon.getNum()));
               descr = descr.replaceAll("%name", StoneBean.TYPE_NAME[finishCon.getEventid()]); break;
             }if (typeid != 3) break;
             NPCBean npcBean = NPCLogic.getNpcInfo(finishCon.getEventid());
             if (npcBean == null) break;
             descr = descr.replaceAll("%num", String.valueOf(finishCon.getNum()));
             descr = descr.replaceAll("%name", npcBean.getName());
 
             break;
           }
         }
       }
     }
     return descr;
   }
 
   public static MissionBean getMissionInfo(int id) {
     MissionBean bean = null;
     String key = "SGgetMissionInfo|" + id;
     if ((bean = (MissionBean)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = MissionDAO.getMissionInfo(id);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static NpcDialog getSiteDialog(String sid, int site_id)
   {
     Session ses = Session.getSession(sid);
     NpcDialog dialog = null;
     if (ses != null) {
       ArrayList<NpcDialog> list = getSiteDialog(site_id);
       ArrayList<UserMission> usermission = null;
       if (list.size() > 0) {
         usermission = getUserAllMission(ses.getRoleid());
       }
       boolean a = false;
 
       for (NpcDialog bean : list) {
         a = false;
 
         if (isFinishSiteDialogCon(ses, bean.getId()))
         {
           for (UserMission mission : usermission) {
             if (mission.getMissionid() == bean.getMissionId()) {
               a = true;
               if ((bean.getStart_state() > mission.getMissionstate()) || (bean.getEnd_state() < mission.getMissionstate())) break;
               dialog = bean;
 
               break;
             }
           }
           if ((!a) && (bean.getStart_state() == 0)) {
             dialog = bean;
           }
           if (dialog != null) {
             break;
           }
         }
       }
       if (dialog != null) {
         dialog.setDialogReply(getSiteDialogReply(dialog.getId()));
         String str = siteFinishDialogPrize(sid, ses.getRoleid(), dialog.getId());
         if ((str != null) && (str.length() > 0)) {
           dialog.setDescr(dialog.getDescr() + str);
         }
         if (dialog.getNext_state_id() > 0) {
           reCoverSiteDialogThing(ses.getRoleid(), dialog.getId());
           updateUserMissionState(ses.getRoleid(), dialog.getMissionId(), dialog.getNext_state_id(), 0);
           ses.setAttribute("sendMissionHelp", Integer.valueOf(1));
         }
       }
     }
     return dialog;
   }
 
   public static ArrayList<NpcDialog> getSiteDialog(int site_id)
   {
     ArrayList list = null;
     String key = "getSiteDialog|" + site_id;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = MissionDAO.getSiteDialog(site_id);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<UserMission> getUserAllMission(int userid) {
     ArrayList<UserMission> list = null;
     boolean flag = false;
     String key = "getUserAllMission|" + userid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = MissionDAO.getUserAllMission(userid);
       FluctuantCache.getInstance().putCacheObject(key, list);
       flag = true;
     }
     if ((!flag) && (list != null)) {
       for (UserMission bean : list) {
         MissionBean mbean = getMissionInfo(bean.getMissionid());
         if (mbean.getType() == 2) {
           FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + 
             userid);
           getUserAllMission(userid);
         }
       }
     }
     return list;
   }
 
   public static NpcDialogPass getNPCDialogPass(int dialog_id) {
     NpcDialogPass dia = null;
     String key = "getNPCDialogPass|" + dialog_id;
     if ((dia = (NpcDialogPass)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       dia = MissionDAO.getNPCDialogPass(dialog_id);
       FluctuantCache.getInstance().putCacheObject(key, dia);
     }
     return dia;
   }
 
   public static PathHelp getAllPathHelp(int missionid, int mission_state) {
     PathHelp bean = null;
     String key = "getNPCDialogPass|" + missionid + "|" + mission_state;
     if ((bean = (PathHelp)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = MissionDAO.getAllPathHelp(missionid, mission_state);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
 
     return bean;
   }
 
   public static UserMission getUserMission(int userid, int npcid, int missionid) {
     UserMission usermission = null;
     usermission = MissionDAO.getUserMission(userid, missionid);
     return usermission;
   }
 
   public static UserMission getUserMissionForNPC555(int userid, int missionstate, int missionid) {
     UserMission usermission = null;
     String key = "getUserMissionForNPC555|" + missionid + "|" + userid + "|" + missionstate;
     if ((usermission = (UserMission)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       usermission = MissionDAO.getUserMissionForNPC555(userid, missionid, missionstate);
       FluctuantCache.getInstance().putCacheObject(key, usermission);
     }
     return usermission;
   }
 
   public static DialogAction getDialogAction(int dialogid)
   {
     DialogAction bean = null;
     String key = "SGgetDialogAction|" + dialogid;
     if ((bean = (DialogAction)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = MissionDAO.getDialogAction(dialogid);
       if (bean != null) {
         bean.setContent(replaceDescr(bean.getContent()));
         bean.setUndoContent(replaceDescr(bean.getUndoContent()));
       }
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static DialogAction getDialogAction1(int dialogid, int roleid) {
     DialogAction bean = null;
     String key = "SGgetDialogAction|" + dialogid;
 
     bean = MissionDAO.getDialogAction1(dialogid, roleid);
     if (bean != null) {
       bean.setContent(replaceDescr(bean.getContent()));
       bean.setUndoContent(replaceDescr(bean.getUndoContent()));
     }
 
     return bean;
   }
 
   public static String createPaohuan5(int role_id) {
     String str = MissionDAO.createPaohuan5(role_id);
     terminateCacheUnDoneMission(role_id);
     terminateCacheUnDoneMission1(role_id, 2);
     FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + 
       role_id);
     return str;
   }
   public static String createPaohuan10(int role_id) {
     String str = MissionDAO.createPaohuan10(role_id);
     terminateCacheUnDoneMission(role_id);
     terminateCacheUnDoneMission1(role_id, 2);
     FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + 
       role_id);
     return str;
   }
   public static String createPaohuan30(int role_id) {
     String str = MissionDAO.createPaohuan30(role_id);
     terminateCacheUnDoneMission(role_id);
     terminateCacheUnDoneMission1(role_id, 2);
     FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + 
       role_id);
     return str;
   }
   public static String deletePaohuan(int role_id) {
     String str = MissionDAO.deletePaohuan(role_id);
     terminateCacheUnDoneMission(role_id);
     terminateCacheUnDoneMission1(role_id, 2);
     FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + 
       role_id);
     return str;
   }
 
   public static boolean isPlayerCurMissionKillNpc(int roleid, int npcid, int exceptMid)
   {
     ArrayList<UserMission> list = getUserAllMission(roleid);
     NpcDialog dialog = null;
     ArrayList<DialogFinishCon> finishList = null;
     for (UserMission bean : list) {
       if (bean.getMissionid() != exceptMid) {
         dialog = getNPCStateDialog(bean.getMissionid(), bean.getMissionstate(), roleid);
         if (dialog != null) {
           finishList = getFinishDialogCon(dialog.getId());
           if ((finishList != null) && (finishList.size() > 0)) {
             for (DialogFinishCon dfc : finishList) {
               if ((dfc.getTypeid() == 3) && (dfc.getEventid() == npcid)) {
                 return true;
               }
             }
           }
         }
       }
     }
     return false;
   }
 
   public static void deleteUserMission(int userid) {
     MissionDAO.deleteUserMission(userid);
     FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + userid);
   }
 
   public static NpcDialog getMissionDescr2(int cid, int missionid)
   {
     NpcDialog dialog = null;
 
     FbCaseMission mission = FbDAO.selectFbCaseMission(cid, missionid);
     if (mission != null) {
       dialog = getNPCStateDialog3(missionid, mission.getMission_state(), cid);
     }
     return dialog;
   }
 
   public static NpcDialog getNPCStateDialog3(int mission, int startstate, int userid) {
     NpcDialog bean = null;
     String key = "SGgetNPCStateDialog|" + mission + "|" + startstate;
     if ((bean = (NpcDialog)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = MissionDAO.getStateDialog(mission, startstate);
       if (bean != null)
       {
         bean.setDescr(replaceDescr(bean.getDescr()));
         bean.setState_finish_message(replaceDescr(bean.getState_finish_message()));
       }
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static String finishDialogConFB(int roleid, int dialogid)
   {
     if (FbManager.OPEN_FB) {
       MissionBean mb = getMissionInfoByDialogid(dialogid);
       if ((mb != null) && (mb.getType() == FB_MISSION_TYPE) && 
         (FbManager.isDoingFb(roleid))) {
         FbCacheBean fbCase = (FbCacheBean)FbManager.usermap.get(Integer.valueOf(roleid));
         return finishFbDialogCon(roleid, getFinishDialogCon(dialogid, roleid), fbCase.getCid());
       }
     }
 
     return finishDialogCon(roleid, getFinishDialogCon(dialogid, roleid));
   }
 
   public static String finishSiteDialogConFB(int roleid, int dialogid)
   {
     if (FbManager.OPEN_FB) {
       MissionBean mb = getMissionInfoByDialogid(dialogid);
       if ((mb != null) && (mb.getType() == FB_MISSION_TYPE) && 
         (FbManager.isDoingFb(roleid))) {
         FbCacheBean fbCase = (FbCacheBean)FbManager.usermap.get(Integer.valueOf(roleid));
         return finishFbDialogCon(roleid, getSiteFinishDialogCon(dialogid), fbCase.getCid());
       }
     }
 
     return finishDialogCon(roleid, getSiteFinishDialogCon(dialogid));
   }
 
   public static MissionBean getMissionInfoByDialogid(int id)
   {
     MissionBean bean = null;
     String key = "getMissionInfoByDialogid|" + id;
     if ((bean = (MissionBean)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = MissionDAO.getMissionInfoByDialogid(id);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static ArrayList<DialogFinishCon> getFinishDialogCon(int dialogid, int roleid)
   {
     ArrayList list = null;
     String key = "SGgetFinishDialogCon|" + dialogid;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = MissionDAO.getFinishDialogCon(dialogid);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
 
     return list;
   }
 
   public static String finishFbDialogCon(int roleid, ArrayList<DialogFinishCon> list, int fbcaseid) {
     StringBuffer sb = new StringBuffer();
     if (list != null) {
       for (DialogFinishCon bean : list) {
         switch (bean.getTypeid()) {
         case 3:
           NPCBean npcbean = NPCLogic.getNpcInfo(bean.getEventid());
           sb.append("击败" + bean.getNum() + "个" + npcbean.getName() + ",目前击败了" + FbManager.getCaseKillNpcNum(fbcaseid, bean.getEventid()) + ",");
         }
       }
     }
 
     return sb.toString();
   }
 
   public static void updateCaseMissionState(int userid, int missionid, int missionstate, int npc_id)
   {
     FbCacheBean fbCase = (FbCacheBean)FbManager.usermap.get(Integer.valueOf(userid));
     if (fbCase != null)
     {
       HashMap map = FbLogic.selectMissionPrize(fbCase.getFbid(), missionid);
       boolean f = false;
       boolean a = true;
       Session ses = Session.getSession(userid);
       int siteid = User.getUserCurSiteId(ses.getSid());
       HashMap ma = FbLogic.selectFbMission(fbCase.getFbid());
       FluctuantCache.getInstance().terminateCacheObject("selectFbMissionId|" + fbCase.getFbid());
       if ((map.containsKey(Integer.valueOf(missionid))) && ((missionstate == -1) || (missionstate == 1000))) {
         FbMissionPrizeBean fb = (FbMissionPrizeBean)map.get(Integer.valueOf(missionid));
         boolean flag = true;
         if (fb.getLimitime() > 0) {
           String start = ((FbCaseBean)FbManager.fightcase.get(Integer.valueOf(fbCase.getCid()))).getStart();
           long c = System.currentTimeMillis() - SanGuoUtil.stringToLong(start);
           if ((c > fb.getLimitime() * 60000) && (fb.getLimitime() * 60000 > 0)) {
             flag = false;
           }
 
           if (flag)
           {
             Iterator localIterator;
             switch (fb.getType()) {
             case 1:
               if (fb.getObj() == 1) {
                 int rid = FbDAO.selectKillNpcUser(fbCase.getCid(), fb.getNpcid());
                 FbLogic.updatePlayCaseScore(fbCase.getCid(), rid, fb.getPrize());
                 ChatLogic.addAreaChat(siteid, rid, "系统", TempLogic.getUserRoleBuf(rid).getName() + "完成了任务'" + ((FbMissionBean)ma.get(Integer.valueOf(missionid))).getMission_name() + "',获得功勋奖励" + fb.getPrize());
               } else {
                 ArrayList list = FbDAO.selectFbCasePlayer2(fbCase.getCid());
                 for (localIterator = list.iterator(); localIterator.hasNext(); ) { int rid = ((Integer)localIterator.next()).intValue();
                   FbLogic.updatePlayCaseScore(fbCase.getCid(), rid, fb.getPrize());
                 }
                 ChatLogic.addAreaChat(siteid, userid, "系统", "任务'" + ((FbMissionBean)ma.get(Integer.valueOf(missionid))).getMission_name() + "'完成,获得功勋奖励" + fb.getPrize());
               }
               break;
             case 2:
               if (fb.getObj() == 1) {
                 int rid = FbDAO.selectKillNpcUser(fbCase.getCid(), fb.getNpcid());
                 RoleDAO.do_add_sinew(rid, fb.getPrize());
                 User.reloadUserRole(rid);
                 FluctuantCache.getInstance().terminateCacheObject("SGgetUserRoleBuf|" + rid);
                 ChatLogic.addAreaChat(siteid, rid, "系统", TempLogic.getUserRoleBuf(rid).getName() + "完成了任务'" + ((FbMissionBean)ma.get(Integer.valueOf(missionid))).getMission_name() + "',获得体力值奖励" + fb.getPrize());
               } else {
                 ArrayList list = FbDAO.selectFbCasePlayer2(fbCase.getCid());
                 for (localIterator = list.iterator(); localIterator.hasNext(); ) { int rid = ((Integer)localIterator.next()).intValue();
                   RoleDAO.do_add_sinew(rid, fb.getPrize());
                   User.reloadUserRole(rid);
                   FluctuantCache.getInstance().terminateCacheObject("SGgetUserRoleBuf|" + rid);
                 }
                 ChatLogic.addAreaChat(siteid, userid, "系统", "任务'" + ((FbMissionBean)ma.get(Integer.valueOf(missionid))).getMission_name() + "'完成,获得体力值奖励" + fb.getPrize());
               }
 
               break;
             }
 
             a = false;
           }
         }
       }
 
       if (npc_id > 0) {
         if ((ses != null) && ((missionstate == -1) || (missionstate == 1000)) && (a)) {
           ChatLogic.addAreaChat(siteid, userid, "系统", "完成了任务'" + ((FbMissionBean)ma.get(Integer.valueOf(missionid))).getMission_name() + "'");
           ArrayList list = FbLogic.selectFbCasePlayerByCid2(fbCase.getCid());
           for (int i = list.size() - 1; i >= 0; i--) {
             ChatLogic.addAreaChat(siteid, userid, "系统", ((FbCasePlayerBean)list.get(i)).getRname() + ":" + ((FbCasePlayerBean)list.get(i)).getScore() + "战功");
           }
         }
         f = FbManager.updateFbCaseMission(fbCase.getCid(), missionid, missionstate, npc_id, userid);
       } else {
         if ((ses != null) && ((missionstate == -1) || (missionstate == 1000)) && (a)) {
           ChatLogic.addAreaChat(siteid, userid, "系统", "完成了任务'" + ((FbMissionBean)ma.get(Integer.valueOf(missionid))).getMission_name() + "'");
           ArrayList list = FbLogic.selectFbCasePlayerByCid2(fbCase.getCid());
           for (int i = list.size() - 1; i >= 0; i--) {
             ChatLogic.addAreaChat(siteid, userid, "系统", ((FbCasePlayerBean)list.get(i)).getRname() + ":" + ((FbCasePlayerBean)list.get(i)).getScore() + "战功");
           }
         }
         f = FbManager.updateFbCaseMission(fbCase.getCid(), missionid, missionstate, userid);
       }
       if (!f)
       {
         FbManager.insertFbCaseMission(fbCase.getCid(), npc_id, missionid, missionstate);
       }
       ses.setAttribute("sendHelpTxt", Integer.valueOf(100));
       FluctuantCache.getInstance().terminateCacheObject("selectFbCaseMission|" + fbCase.getCid());
     }
   }
 
   private static NpcDialog getNpcDialogByFb(Session ses, int npcid)
   {
     if (!FbManager.isDoingFb(ses.getRoleid())) {
       return null;
     }
     FbCacheBean fbCase = (FbCacheBean)FbManager.usermap.get(Integer.valueOf(ses.getRoleid()));
     NpcDialog dialog = null;
     ArrayList<MissionBean> npcmissionlist = getNpcMission(npcid);
     ArrayList<FbCaseMission> caseMission = null;
     if ((npcmissionlist != null) && (npcmissionlist.size() > 0)) {
       caseMission = FbManager.selectFbCaseMission(fbCase.getCid());
       Hashtable temp = new Hashtable();
 
       for (MissionBean npcmission : npcmissionlist)
       {
         if (npcmission.getType() == FB_MISSION_TYPE)
         {
           temp.put(Integer.valueOf(npcmission.getId()), Integer.valueOf(npcmission.getId()));
           if ((caseMission != null) && (caseMission.size() > 0)) {
             for (FbCaseMission cMission : caseMission) {
               if (npcmission.getId() == cMission.getMission_id())
               {
                 temp.remove(Integer.valueOf(npcmission.getId()));
 
                 dialog = setNpcDialog(ses.getRoleid(), npcid, npcmission.getId(), 
                   cMission.getMission_state());
               }
 
               if (dialog != null)
               {
                 break;
               }
             }
           }
           if (dialog != null) {
             break;
           }
         }
       }
       if (dialog == null) {
         for (Enumeration e = temp.elements(); e.hasMoreElements(); ) {
           int missionid = ((Integer)e.nextElement()).intValue();
           dialog = setNpcDialog(ses.getRoleid(), npcid, missionid, 0);
           if (dialog != null) {
             if (isFbShowDialog(ses, dialog.getId(), fbCase.getCid())) {
               break;
             }
             dialog = null;
           }
         }
       }
 
       temp = null;
     }
     return dialog;
   }
 
   public static boolean isFbShowDialog(Session ses, int dialogid, int fbcaseid)
   {
     ArrayList<DialogFinishCon> list = getFinishDialogCon(dialogid, ses.getRoleid());
     if ((list != null) && (list.size() > 0))
     {
       for (DialogFinishCon bean : list) {
         switch (bean.getTypeid()) {
         case 3:
           if (FbManager.getCaseKillNpcNum(fbcaseid, bean.getEventid()) < bean.getNum()) {
             return false;
           }
           break;
         case 8:
           FbCaseMission fbc = FbDAO.selectFbCaseMission(fbcaseid, bean.getEventid());
           if ((bean.getNum() != 0) && ((fbc == null) || (fbc.getMission_state() != bean.getNum()))) {
             return false;
           }
           break;
         }
       }
     }
     return true;
   }
 
   public static boolean isFbFinishDialog(Session ses, int dialogid, int fbcaseid)
   {
     ArrayList<DialogFinishCon> list = getFinishDialogCon(dialogid, 0);
     if ((list != null) && (list.size() > 0)) {
       for (DialogFinishCon bean : list) {
         switch (bean.getTypeid()) {
         case 3:
           if (FbManager.getCaseKillNpcNum(fbcaseid, bean.getEventid()) < bean.getNum()) {
             return false;
           }
           break;
         case 8:
           FbCaseMission fbc = FbDAO.selectFbCaseMission(fbcaseid, bean.getEventid());
           if ((bean.getNum() != 0) && ((fbc == null) || (fbc.getMission_state() != bean.getNum()))) {
             return false;
           }
           break;
         }
       }
 
       for (DialogFinishCon bean : list) {
         if (bean.getWant() == 1) {
           switch (bean.getTypeid()) {
           case 3:
             FbDAO.descCaseKillNpcNum(fbcaseid, bean.getEventid(), bean.getNum());
           }
         }
       }
     }
 
     return true;
   }
 
   public static String isFinishFightNpcMissionFB(int roleid, int npcid)
   {
     ArrayList usermissionlist = FbDAO.selectFbCaseMission(((FbCacheBean)FbManager.usermap.get(Integer.valueOf(roleid))).getCid());
     NpcDialog dialog = null;
     ArrayList list = null;
     Iterator localIterator2;
     label319: for (Iterator localIterator1 = usermissionlist.iterator(); localIterator1.hasNext(); 
       localIterator2.hasNext())
     {
       FbCaseMission mission = (FbCaseMission)localIterator1.next();
       if ((mission.getMission_state() <= 0) || (mission.getMission_state() >= 1000)) break label319;
       dialog = getMissionDescr2(((FbCacheBean)FbManager.usermap.get(Integer.valueOf(roleid))).getCid(), mission.getMission_id());
       if (dialog != null)
         list = getFinishDialogCon(dialog.getId(), roleid);
       else if ((dialog = getSiteStateDialog(mission.getMission_id(), mission.getMission_state(), roleid)) != null) {
         list = getSiteFinishDialogCon(dialog.getId());
       }
       if ((list == null) || (dialog == null)) break label319;
       localIterator2 = list.iterator();  DialogFinishCon bean = (DialogFinishCon)localIterator2.next();
       if ((bean != null) && (bean.getTypeid() == 3) && (bean.getEventid() == npcid)) {
         int killnum = FbManager.getCaseKillNpcNum(((FbCacheBean)FbManager.usermap.get(Integer.valueOf(roleid))).getCid(), bean.getEventid());
         if (killnum >= bean.getNum()) {
           if ((dialog.getState_finish_message() != null) && (dialog.getState_finish_message().length() > 0))
             return dialog.getState_finish_message();
         }
         else {
           NPCBean info = NPCLogic.getNpcInfo(bean.getEventid());
           if (info != null) {
             return "击败" + bean.getNum() + "个" + info.getName() + ",目前击败了" + killnum;
           }
         }
 
       }
 
     }
 
     return null;
   }
 
   public static NpcDialog getSiteStateDialog(int mission, int startstate, int userid)
   {
     NpcDialog bean = null;
     String key = "getSiteStateDialog|" + mission + "|" + startstate;
     if ((bean = (NpcDialog)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = MissionDAO.getSiteStateDialog(mission, startstate);
 
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
 
     return bean;
   }
   public static int getMissionIDByDialogID(int dialog_id) {
     Integer mission_id = null;
     String key = "getMissionIDByDialogID|" + dialog_id;
     if ((mission_id = (Integer)PermanentCache.getInstance().getCacheObject(key)) == null) {
       mission_id = Integer.valueOf(MissionDAO.getMissionIDByDialogID(dialog_id));
       PermanentCache.getInstance().putCacheObject(key, mission_id);
     }
     return mission_id.intValue();
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.Mission
 * JD-Core Version:    0.6.2
 */