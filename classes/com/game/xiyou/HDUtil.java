 package com.game.xiyou;
 
 import com.game.xiyou.bean.ActTimeBean;
 import com.game.xiyou.bean.FunctionState;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.HDPrizeBean;
 import com.game.xiyou.bean.NPCBean;
 import com.game.xiyou.bean.SiteNPC;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.HDDAO;
 import com.game.xiyou.hd.HD;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.HDLogic;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.db.MTK_DAO;
 import com.sjgo5.forum.Util;
 import java.text.ParseException;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.Hashtable;
 
 public class HDUtil
 {
   public static final int PAY_REWARD = 1;
   public static final int PAY_REWARD2 = 146;
   public static final int FIRST_PAY = 2;
   public static final int WORK_MEDAL = 3;
   public static final int DROP_OUT_GOODS = 4;
   public static final int FIGHT_CHANGE = 5;
   public static final int BLESS_DECLARAT = 6;
   public static final int SEND_CJ_MPCARD = 7;
   public static final int SEND_CJ_KBCARD = 8;
   public static final int GGK_CJ = 9;
   public static final int GGK_KJ = 10;
   public static final int SEND_GOLD = 11;
   public static final int ONLINE_REW = 12;
   public static final int FIGHT_NS = 13;
   public static final int ONLINE_REW_CON_DAY = 14;
   public static final int DUB_FLOWER = 15;
   public static final int MARRY_PRIZE = 16;
   public static final int FIGHT_XG = 17;
   public static final int ONLINE_GET_PRIZE = 18;
   public static final int RANDOM_GOLD = 19;
   public static final int HUAN_BAO_NPC = 20;
   public static final int AUTO_FULL_HMP = 21;
   public static final int YRJ_NPC = 22;
   public static final int CJ_SEND_JINQUAN = 23;
   public static final int MQJ_HD = 24;
   public static final int DWJ_HD = 25;
   public static final int FIGHT_WK = 26;
   public static final int HORSE_BJ = 27;
   public static final int ST_CJ_GOLD = 29;
   public static final int ST_TLZ = 32;
   public static final int FIGHT_HSS = 33;
   public static final int FIGHT_SBX = 34;
   public static final int NG_GUAI = 41;
   public static final int TURKEY = 43;
   public static final int KQPRIZE = 44;
   public static final int KQ_RELIGION_PRIZE = 45;
   public static final int PAY_SENG_PRIZE = 83;
   public static final int SEND_HUAFEI = 84;
   public static final int CLEAR_HD_GOODS = 96;
   public static final int PAY_MONTH_PRIZE = 109;
   public static final int JINQUAN_CHIP = 110;
   public static final int HUAFEI_CHIP = 111;
   public static final int CONNUM_HUAFEI = 112;
   public static final int KUANIAN_JINQUAN = 113;
   public static final int GSDS = 114;
   public static final int DUB_TLZ_HD_SWITCH_ID = 115;
   public static final int TLZ_ADD2 = 116;
   public static final int TEMPLE_ZC_HD = 117;
   public static final int XFS_XGXB = 118;
   public static final int JNS_XGXB = 119;
   public static final int YQFJ_BJ = 120;
   public static final int HAS_BARRACK_XL_BJ_HD = 121;
   public static final int SC_BOY = 122;
   public static final int XFS_XGWB = 125;
   public static final int PAY_MONTH_DUB_PRIZE = 126;
   public static final int PAY_MONTH_SEND_FLOW = 127;
   public static final int CJ_SEND_FLOW = 128;
   public static final int HAS_PHONE_LOGON = 129;
   public static final int SEND_GOLD_RAIN = 130;
   public static final int PHONE_LOGON_PRIZE = 131;
   public static final int ZNQ_NPC_2 = 132;
   public static final int SELL_GOODS = 133;
   public static final int PB_PS_PAY = 135;
   public static final int SM_RZ = 136;
   public static final int SM_RZ_DAY = 137;
   public static final int SM_RZ_PRIZE = 138;
   public static final int PAY_DAY_PRIZE = 139;
   public static final int CLOSE_GAMBLE = 140;
   public static final int NO_RATE = 141;
   public static final int HAS_IP_CHECK = 142;
   public static final int YZM_ALTER_PASS = 143;
   public static final int PAY_BACK_GOLD_LOG_TYPE = 158;
   public static final int SHARE_GAME = 144;
   public static final int FIGHT_WYG = 145;
   public static final String[] lc_name = { "个", "把", "只", "张", "匹", "口", "棵", "粒", "碗" };
 
   public static long last_check_master_time = 0L;
   public static Date master_time;
   public static int FREE_SEND_GOLD_TIMER = 0;
   public static int FREE_SEND_GOLD_LAST_COUNT = 0;
   public static int FREE_SEND_GOLD_GET_TIMES = 0;
   public static int[] FREE_SEND_GOLD_GET_TIMES_NEW = {0,0,0,0,0,0,0};
 
   private static Hashtable<Integer, Integer> activityNpclist = new Hashtable();
 
   public static String getMatchTimeLong(int actid, int day) {
     String message = "";
     ActTimeBean amBean = HDLogic.getActMatchTime(actid, day);
     if (amBean != null) {
       String showtimestr = SanGuoUtil.getLeavingTime(Util.formatTime(amBean.getStarttime().getTime(), "yyyy-MM-dd HH:mm:ss"));
       switch (actid) {
       case 133:
         if (!showtimestr.equals(""))
           message = "现在不能购买,距离购买和砸奖时间还剩" + showtimestr;
         else {
           message = "今天砸金蛋活动时间已结束";
         }
         break;
       default:
         break;
       }
     } else {
       message = "系统繁忙,请稍后再试";
     }
     return message;
   }
 
   public static boolean isActStart(int actid, int day)
   {
     ActTimeBean amBean = null;
     if (day > 0)
       amBean = HDLogic.getActMatchTime(actid, day);
     else {
       amBean = HDLogic.getActMatchTimeById(actid);
     }
     if ((amBean != null) && 
       (System.currentTimeMillis() > amBean.getStarttime().getTime()) && (System.currentTimeMillis() < amBean.getEndtime().getTime())) {
       return true;
     }
 
     return false;
   }
 
   public static boolean isNewRole(String sid, int roleid, int act_id)
   {
     SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
     Date date = null;
 
     UserRole role = User.getUserManagerCache(sid).getUserRole();
     try {
       date = df.parse(role.getCreation_date());
     } catch (ParseException e1) {
       e1.printStackTrace();
     }
     ArrayList<ActTimeBean> tbList = HDLogic.getActMatchTimeListById(act_id, 1);
     if ((tbList != null) && (tbList.size() > 0)) {
       for (ActTimeBean atBean : tbList) {
         if ((date.getTime() > atBean.getStarttime().getTime()) && (date.getTime() < atBean.getEndtime().getTime())) {
           return true;
         }
       }
     }
     return false;
   }
 
   public static void sendOnlineReward(long time, UserRole ur)
   {
     int actid = 18;
     int roleid = ur.getId();
     int lvl = ur.getLvl();
     if (FunctionSettingLogic.getHDStateFromMaster(actid)) {
       HDPrizeBean pb = HDLogic.getHDPrizeByActID(actid);
       int rtn = addHDReward(pb, actid, ur, 0);
       if (rtn == 1) {
         ur.setJl_times(5);
         RoleLogic.updateUserJL_Times(ur.getId(), 5);
         User.reloadUserRole(roleid);
         if (pb.getTime() > 0) {
           Goods_Bean gb = Goods_Logic.getGoodsInfo(pb.getGid());
           if (gb != null) {
             String name = getHDName(actid);
             ChatLogic.addSystemMessage(roleid, "恭喜您连续在线达到" + pb.getTime() + "分钟,可以去刘家村,高老庄,东海找" + name + "领取" + gb.getName() + pb.getCount() + lc_name[pb.getCtype()]);
           }
         }
       }
     }
     else if (FunctionSettingLogic.getHDStateFromMaster(12))
     {
       HDPrizeBean bean = HDLogic.getHDPrize(0, 12);
       if ((bean != null) && (lvl >= bean.getLvl()) && (time > bean.getTime()))
       {
         Goods_Bean gBean = Goods_Logic.getGoodsInfo(bean.getGid());
         if (gBean != null)
         {
           if (!HDLogic.isGetReward(roleid, 12))
           {
             int rtn = HDLogic.insertActivityBonus(roleid, 1, 12);
             if (rtn == 1)
             {
               Goods_Logic.userAddGoods(roleid, bean.getGid(), bean.getCount(), 90);
               ChatLogic.addPrivateChat(1000, "系统", roleid, "", "恭喜您在线" + bean.getTime() + "分钟,获赠" + bean.getCount() + lc_name[bean.getCtype()] + gBean.getName());
             }
           }
         }
       }
     }
 
     if ((time >= 120L) && (lvl >= 30) && (FunctionSettingLogic.getHDStateFromMaster(14)) && (MTK_DAO.save_online2H(roleid, SanGuoUtil.DAY_OF_MONTH) != -9))
     {
       ChatLogic.addSystemMessage(roleid, Util.filterString("恭喜您春节期间在线时间满2小时,连续5天可在春节使者处领取饺子一个."));
     } else if ((time >= 120L) && ((lvl >= 35) || (ur.getRoletype() > 10)) && (FunctionSettingLogic.getHDStateFromMaster(132)) && (MTK_DAO.save_online2H(roleid, SanGuoUtil.DAY_OF_MONTH) != -9))
       ChatLogic.addSystemMessage(roleid, Util.filterString("恭喜您周年庆期间在线时间满2小时,连续5天可获得周年庆礼盒一个"));
   }
 
   public static int addHDReward(HDPrizeBean pb, int actid, UserRole ur, int gold)
   {
     if (pb != null) {
       int roleid = ur.getId();
       if (pb.getPtype() == 1) {
           int count = HDLogic.getPlayerRewardLogsToday(roleid, actid);
           if (count >= 1) {
             return 2;
           }
           if (count < 0)
             return -1;
         }
         else if (pb.getPtype() == 2) {
           int count = HDLogic.getPlayerActivityRewardLogs(roleid, actid);
           if (count > 0) {
             return 2;
           }
           if (count < 0)
             return -1;
         } else {
           if (pb.getPtype() == 3)
             return 1;
           if (pb.getPtype() == 4) {
             int count = HDLogic.getPlayerRewardLogsToday(roleid, actid);
             if (count >= pb.getMaxcount()) {
               return 2;
             }
             if (count < 0)
               return -1;
           }
         }
       if ((ur.getLvl() >= pb.getLvl()) || ((User.getTransformTimes(ur.getRoletype()) > 0) && (pb.getLvl() <= 40))) {
         if ((pb.getSex() != 2) && 
           (ur.getSex() != pb.getSex())) {
           return 3;
         }
 
         if (ur.getHyd() < pb.getHyd()) {
           return 6;
         }
         if (pb.getRandom() > 0) {
           int rand = SanGuoUtil.getRan(100);
           if (rand > pb.getRandom()) {
             return 4;
           }
         }
         if (pb.getTime() > 0) {
           Session ses = Session.getSession(ur.getId());
           if (ses != null) {
             long time = (System.currentTimeMillis() - ses.getLastLogon()) / 60000L;
             time += ur.getDay_last_act_time();
             if ((time < pb.getTime()) && (ur.getJl_times() < 5))
               return 5;
           }
           else {
             return -1;
           }
         }
         if ((pb.getGold() > 0) && (gold > 0) && 
           (gold < pb.getGold())) {
           return 10;
         }
 
         if (pb.getGid() > 0) {
           Goods_Bean gb = Goods_Logic.getGoodsInfo(pb.getGid());
           if (gb == null) {
             return 8;
           }
           if (pb.getCount() <= 0) {
             return 9;
           }
         }
         return 1;
       }
       return 7;
     }
 
     return 0;
   }
 
   public static String addRewardBugLog(int bug, HDPrizeBean pb, Session ses)
   {
     String bugStr = "";
     String name = "";
     if (pb.getGid() > 0) {
       Goods_Bean gb = Goods_Logic.getGoodsInfo(pb.getGid());
       if (gb != null) {
         name = gb.getName();
       }
     }
     switch (bug) {
     case 2:
       bugStr = "您已经成功领取" + name + "奖励";
       break;
     case 3:
       if (pb.getSex() == 0)
         bugStr = "亲,女生才可以领取奖励哟";
       else if (pb.getSex() == 1) {
         bugStr = "亲,男生才可以领取奖励哟";
       }
       break;
     case 4:
       bugStr = "不好意思,您没有获得奖励";
       break;
     case 5:
       long time = (System.currentTimeMillis() - ses.getLastLogon()) / 60000L;
       UserRole ur = User.getUserManagerCache(ses.getSid()).getUserRole();
       time += ur.getDay_last_act_time();
       bugStr = "您当前连续在线时间是" + time + "分钟,还差" + (pb.getTime() - time) + "分钟可以领取" + name + pb.getCount() + "个";
       break;
     case 6:
       bugStr = "活力值" + pb.getHyd() + "以上,可以获得" + name + "奖励";
       break;
     case 7:
       bugStr = pb.getLvl() + "级以上的玩家,可以获得" + name + "奖励";
       break;
     case 8:
       bugStr = "对不起,没有该物品";
       break;
     case 9:
       bugStr = "奖品数量为O";
       break;
     case 10:
       bugStr = "您的金砖不足";
       break;
     case -1:
       bugStr = "系统繁忙";
       break;
     case 0:
     case 1:
     }
     return bugStr;
   }
 
   public static boolean isActivitysNpc(int npcid)
   {
     if (getActivitysNpcType(npcid) > 0) {
       return true;
     }
     return false;
   }
 
   public static int getActivitysNpcType(int npcid)
   {
     int type = 0;
     if (activityNpclist.size() == 0) {
       for (int i = 1433; i <= 1453; i++) {
         activityNpclist.put(Integer.valueOf(i), Integer.valueOf(13));
       }
       for (int i = 1611; i <= 1629; i++) {
         activityNpclist.put(Integer.valueOf(i), Integer.valueOf(26));
       }
       for (int i = 1670; i <= 1708; i++) {
         activityNpclist.put(Integer.valueOf(i), Integer.valueOf(33));
       }
       for (int i = 1744; i <= 1762; i++) {
         activityNpclist.put(Integer.valueOf(i), Integer.valueOf(41));
       }
       for (int i = 1766; i <= 1788; i++) {
         activityNpclist.put(Integer.valueOf(i), Integer.valueOf(43));
       }
       for (int i = 1908; i <= 1932; i++) {
         activityNpclist.put(Integer.valueOf(i), Integer.valueOf(145));
       }
     }
     if ((activityNpclist != null) && (activityNpclist.containsKey(Integer.valueOf(npcid)))) {
       type = ((Integer)activityNpclist.get(Integer.valueOf(npcid))).intValue();
     }
     return type;
   }
 
   public static String getActivityNpcName(int type)
   {
     String name = "";
     switch (type) {
     case 13:
       name = "小年兽";
       break;
     case 26:
       name = "倭寇";
       break;
     case 33:
       name = "黑十三";
       break;
     case 41:
       name = "南瓜怪";
       break;
     case 43:
       name = "火鸡";
       break;
     case 145:
       name = "瘟疫怪";
       break;
     default:
       name = "它..";
     }
 
     return name;
   }
 
   public static boolean addCortegeExp(int userlvl, int cortegeLvl, int roletype)
   {
     int addexplvl = userlvl + 10;
     if (cortegeLvl >= addexplvl) {
       return false;
     }
     if (((roletype < 10) && (cortegeLvl >= 10) && (cortegeLvl < 100)) || ((roletype > 10) && (cortegeLvl > 0) && (cortegeLvl < 120))) {
       return true;
     }
     return false;
   }
 
   public static int useCortegeGoodsExp(int fightcount, int cortegelvl)
   {
     return SanGuoLogic.getStandarExp(cortegelvl) * fightcount;
   }
 
   public static int getFightCountByGid(int gid)
   {
     int fightcount = 0;
     switch (gid) {
     case 330:
     case 491:
       fightcount = 20;
       break;
     case 287:
     case 309:
     case 313:
     case 406:
     case 440:
     case 442:
     case 458:
       fightcount = 100;
       break;
     case 329:
     case 443:
       fightcount = 200;
       break;
     case 273:
     case 276:
     case 284:
     case 310:
     case 403:
     case 421:
     case 437:
     case 468:
     case 472:
     case 475:
     case 478:
     case 492:
       fightcount = 300;
       break;
     case 455:
       fightcount = 800;
       break;
     case 444:
       fightcount = 500;
       break;
     case 274:
     case 277:
     case 285:
     case 311:
     case 404:
     case 422:
     case 438:
     case 469:
     case 473:
     case 476:
     case 479:
     case 493:
       fightcount = 700;
       break;
     case 429:
       fightcount = 800;
       break;
     case 445:
       fightcount = 1000;
       break;
     case 275:
     case 278:
     case 286:
     case 312:
     case 405:
     case 423:
     case 430:
     case 439:
     case 456:
     case 470:
     case 474:
     case 477:
     case 480:
     case 494:
       fightcount = 1500;
       break;
     case 457:
       fightcount = 3000;
       break;
     case 431:
       fightcount = 3000;
       break;
     case 483:
       fightcount = 100;
       break;
     case 484:
       fightcount = 450;
       break;
     case 485:
       fightcount = 1100;
       break;
     case 486:
       fightcount = 2400;
       break;
     }
 
     return fightcount;
   }
 
   public static int fightXG(int sex)
   {
     if ((sex != 1) && (FunctionSettingLogic.getHDStateFromMaster(17)))
     {
       return 4;
     }
     return 0;
   }
 
   public static boolean isActivitysNpcTeam(SiteNPC npcBean, int npcid, String sid)
   {
     int teamid = 0;
     switch (npcid) {
     case 1433:
       teamid = NPCLogic.getNSNpc(User.getLvl(sid));
       break;
     case 1611:
       teamid = NPCLogic.getWKNpc(User.getLvl(sid));
       break;
     case 1670:
       teamid = NPCLogic.getHSSNpc(User.getLvl(sid));
       break;
     case 1671:
       teamid = NPCLogic.getSBXNpc(User.getLvl(sid));
       break;
     case 1744:
       teamid = NPCLogic.getNGGNpc(User.getLvl(sid));
       break;
     case 1765:
       teamid = NPCLogic.getTurkeyNpc(User.getLvl(sid));
       break;
     case 1907:
       teamid = NPCLogic.getWygNpc(User.getLvl(sid));
       break;
     }
 
     if (teamid > 0) {
       NPCBean ns = NPCLogic.getNpcInfo(teamid);
       if (ns != null) {
         npcBean.setId(teamid);
         npcBean.setXulie(ns.getXulie());
       }
       npcBean.setType_id(4);
       return true;
     }
     return false;
   }
 
   public static String getHDName(int act_id)
   {
     String hdName = "活动使者";
     if (HD.hdNpcList.size() == 0) {
       HDDAO.getAllHDName();
     }
     if ((HD.hdNpcList.size() > 0) && (HD.hdNpcList.containsKey(Integer.valueOf(act_id)))) {
       hdName = ((FunctionState)HD.hdNpcList.get(Integer.valueOf(act_id))).getName();
     }
     return hdName;
   }
 
   public static void loadHdInfo() {
     if ((HD.hdNpcList.size() == 0) || (HD.npcList.size() == 0))
       HDDAO.getAllHDName();
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.HDUtil
 * JD-Core Version:    0.6.2
 */