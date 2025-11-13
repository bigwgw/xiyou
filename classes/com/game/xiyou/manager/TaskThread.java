 package com.game.xiyou.manager;
 
 import com.game.xiyou.HDUtil;
 import com.game.xiyou.IDCard;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.GameChiBi;
 import com.game.xiyou.bean.HeadInfo;
 import com.game.xiyou.bean.Order_Bean;
 import com.game.xiyou.bean.PhoneValidation;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.YearBean;
 import com.game.xiyou.db.BankDAO;
 import com.game.xiyou.db.CortegeDAO;
 import com.game.xiyou.db.GameDAO;
 import com.game.xiyou.db.GoodsDAO;
 import com.game.xiyou.db.HDDAO;
 import com.game.xiyou.db.InnDAO;
 import com.game.xiyou.db.MateDAO;
 import com.game.xiyou.db.MissionDAO;
 import com.game.xiyou.db.NPCDAO;
 import com.game.xiyou.db.ReligionDAO;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.db.SanGuoDAO;
 import com.game.xiyou.db.SchoolDAO;
 import com.game.xiyou.db.StrangerMessDAO;
 import com.game.xiyou.db.TitleDAO;
 import com.game.xiyou.db.VipDAO;
 import com.game.xiyou.fight.FbManager;
 import com.game.xiyou.fight.GameDaXiao;
 import com.game.xiyou.hd.HD;
 import com.game.xiyou.ht.FB_GM_DAO;
 import com.game.xiyou.logic.ArmingShopLogic;
 import com.game.xiyou.logic.BankLogic;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.FbLogic;
 import com.game.xiyou.logic.FightHelperLogic;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.GoodsTradeLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.HDLogic;
 import com.game.xiyou.logic.HouseLogic;
 import com.game.xiyou.logic.MAF_Religion_Logic;
 import com.game.xiyou.logic.MAF_Single_Logic;
 import com.game.xiyou.logic.MailLogic;
 import com.game.xiyou.logic.MarryLogic;
 import com.game.xiyou.logic.MateLogic;
 import com.game.xiyou.logic.Mercenary_Logic;
 import com.game.xiyou.logic.Mine_Logic;
 import com.game.xiyou.logic.Mission;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.PawnshopLogic;
 import com.game.xiyou.logic.PubLogic;
 import com.game.xiyou.logic.ReligionLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SanGuoKillLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.SchoolLogic;
 import com.game.xiyou.logic.SectFightLogic;
 import com.game.xiyou.logic.SiteLogic;
 import com.game.xiyou.logic.TeamSession;
 import com.game.xiyou.logic.TitleLogic;
 import com.game.xiyou.logic.TopMasterLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.UserHeadInfo;
 import com.game.xiyou.logic.VipLogic;
 import com.game.xiyou.logic.YamenLogic;
 import com.game.xiyou.mtk.db.MTK_DAO;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.game.xiyou.mtk.logic.xyLogin_Logic;
 import com.game.xiyou.sky_module.ChannelPassport;
 import com.game.xiyou.sky_module.RequestActivity;
 import com.game.xiyou.sky_module.RequestInn;
 import com.game.xiyou.sky_module.SkyFEED_Logic;
 import com.mag8.cache.engine.FluctuantCache;
 import com.mag8.cache.engine.PermanentCache;
 import com.sjgo5.forum.Util;
 import java.io.PrintStream;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.Date;
 import java.util.Enumeration;
 import java.util.HashMap;
 import java.util.Hashtable;
 
 public class TaskThread
   implements Runnable
 {
   public static final int SLEEP_TIME = 5000;
   public static long LAST_Zudui_Info_TIME;
   public static final int THREE_Ten_TIME = 600000;
   public static final int THREE_MINUTE_TIME = 180000;
   public static final int AUCTION_TIME = 60000;
   public static long LAST_SAVE_TIME;
   public static long LAST_CHECK_TIME;
   public static long LAST_AUCTION_TIME;
   public static boolean insert_active = true;
 
   public static long last_time = 0L;
 
   SimpleDateFormat footformatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
 
   public static boolean EVERYDAY_5H_RUN_FLAG = false;
   public static int EVERYDAY_5H_RUN = 5;
 
   public static Calendar calendar = null;
   private boolean keep_running;
   public static Date now_date = new Date();
 
   public TaskThread() {
     LAST_SAVE_TIME = System.currentTimeMillis();
     LAST_Zudui_Info_TIME = System.currentTimeMillis();
     this.keep_running = true;
     now_date = new Date();
     MTK_Logic.znq_send_message = this.footformatter.format(Calendar.getInstance().getTime());
   }
 
   public void run() {
     System.out.println("Start TaskThread..............A..");
     try
     {
       SanGuoLogic.setKang_Rank();
     } catch (Exception e) {
       e.printStackTrace();
     }
 
     try
     {
       if (!FbManager.b) {
         FbManager.usermap = FbLogic.selectAllGoonFb();
         FbManager.fightcase = FbLogic.selectAllFbCase(1);
 
         FbManager.b = true;
       }
     } catch (Exception e) {
       e.printStackTrace();
     }
 
     try
     {
       FunctionSettingLogic.intiSetting();
     }
     catch (Exception e) {
       e.printStackTrace();
     }
 
     if (SanGuoUtil.isTK()) {
       PubLogic.yanqing_need_gold = 90;
     }
 
     try
     {
       GameChiBi.init();
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
 
     while (this.keep_running)
     {
       now_date = new Date();
       calendar = Calendar.getInstance();
       try {
         SanGuoKillLogic.updatxiyoukillstate();
       } catch (Exception e) {
         e.printStackTrace();
       }
       try {
         SanGuoUtil.initDay();
       } catch (Exception e) {
         e.printStackTrace();
       }
 
       long time1 = System.currentTimeMillis();
       try
       {
         RoleLogic.updateLockState();
       } catch (Exception e) {
         e.printStackTrace();
       }
 
       try
       {
         GameDAO.updateDaxiaoState();
       } catch (Exception e) {
         e.printStackTrace();
       }
 
       try
       {
         GameChiBi.run();
       }
       catch (Exception e)
       {
         e.printStackTrace();
       }
 
       try
       {
         GameDaXiao.init();
         GameDaXiao.run();
       }
       catch (Exception e)
       {
         e.printStackTrace();
       }
 
       try
       {
         SectFightLogic.dealCMQZ();
       } catch (Exception e) {
         e.printStackTrace();
       }
       try {
         if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC")) && 
           (SanGuoUtil.DB_NAME.equals("jdbc/xiyou_main"))) {
           if (SanGuoUtil.HOUR == 0) {
             if (insert_active) {
               ArrayList list = RoleLogic.getCidList();
               for (int i = 0; i < list.size(); i++) {
                 int cid = ((Integer)list.get(i)).intValue();
                 if (cid > 0) {
                   int count = RoleDAO.getDay_Active_By_Cid(((Integer)list.get(i)).intValue());
                   RoleDAO.insertUserActiveByCid(cid, count);
                 }
               }
               insert_active = false;
             }
           }
           else insert_active = true;
         }
       }
       catch (Exception localException1)
       {
       }
       if (System.currentTimeMillis() - LAST_Zudui_Info_TIME > 600000L) {
         try {
           TeamSession.chat_info();
         } catch (Exception e) {
           e.printStackTrace();
         }
         HD.hdNpcList.clear();
         HD.npcList.clear();
         try
         {
           if (HD.validations.size() > 0) {
             Enumeration enumeration = HD.validations.keys();
             while (enumeration.hasMoreElements()) {
               Integer key = (Integer)enumeration.nextElement();
               PhoneValidation validation = (PhoneValidation)HD.validations.get(key);
               if (System.currentTimeMillis() - validation.getSave_time() > 600000L)
               {
                 HD.validations.remove(key);
               }
             }
           }
         } catch (Exception e) {
           e.printStackTrace();
         }
         LAST_Zudui_Info_TIME = System.currentTimeMillis();
       }
       if (System.currentTimeMillis() - LAST_SAVE_TIME > 180000L)
       {
         now_date = new Date();
         try
         {
           SanGuoLogic.user_SID_ht.clear();
         } catch (Exception localException2) {
         }
         for (Enumeration e = Session.getSessions(); e.hasMoreElements(); ) {
           Session sess = (Session)e.nextElement();
           if (sess != null) {
             try
             {
               SiteLogic.checkSiteUser(sess.getSid(), sess.getRoleid(), User.getUserCurSiteId(sess.getSid()));
               SanGuoLogic.user_SID_ht.put(new Integer(sess.getRoleid()), sess.getSid());
 
               SanGuoLogic.insertRoleSiteLog(sess.getRoleid(), User.getUserCurSiteId(sess.getSid()), User.getUserFromSiteId(sess.getSid()), 0);
               if (User.getRoleId(sess.getSid()) == sess.getRoleid()) {
                 SanGuoLogic.updateRolePostion(sess.getRoleid(), User.getX(sess.getSid()), User.getY(sess.getSid()));
               }
 
               UserRole ur = User.getUserManagerCache(sess.getSid()).getUserRole();
               long time = (System.currentTimeMillis() - sess.getLastLogon()) / 60000L;
               time += ur.getDay_last_act_time();
 
               int n_val = 0;
 
               if (ur.getLvl() >= 15)
               {
                 n_val = ur.getLvl();
               }
 
               YearBean yb = null;
               yb = TitleLogic.getUserYear(ur.getId());
               if (new Date().getHours() + 8 > 0) {
                 if (ur.getJl_times() < 1) {
                   if ((time > 30L) && 
                     (yb != null) && (yb.getOnline() < 2)) {
                     TitleDAO.addUserYear(ur.getId(), 1, 2);
                     ChatLogic.addPrivateChat(1000, "系统", ur.getId(), "", 
                       "恭喜您在线半个小时,获得2年修行年限,希望您再接再厉!");
                     ur.setJl_times(1);
                     boolean msg_t = false;
                     if (ur.getJl_times() < 0)
                     {
                       msg_t = true;
                     }
 
                     if (n_val > 0)
                     {
                       ur.setSub_sinew(ur.getSub_sinew() + n_val);
 
                       RoleLogic.updateUserAddSub_Sinew(ur.getId(), n_val);
                       if (msg_t)
                       {
                         ChatLogic.addPrivateChat(1000, "系统", ur.getId(), "", 
                           "您昨天没有领取体力值，今天在线半小时后可以领取今天可领体力值与昨天未领体力的一半.");
                       }
                       else
                       {
                         ChatLogic.addPrivateChat(1000, "系统", ur.getId(), "", 
                           "您今天在线达到半小时,可以到长安方丈领取体力值奖励.");
                       }
                     }
 
                   }
 
                 }
                 else if (ur.getJl_times() < 2) {
                   if ((time > 60L) && 
                     (yb != null) && (yb.getOnline() < 4)) {
                     TitleDAO.addUserYear(ur.getId(), 1, 2);
                     ChatLogic.addPrivateChat(1000, "系统", ur.getId(), "", 
                       "恭喜您在线一个小时,获得2年修行年限,希望您再接再厉!");
                     ur.setJl_times(2);
 
                     RoleLogic.updateUserJL_Times(ur.getId(), 2);
 
                     int hyd = User.getHyd(sess.getSid());
 
                     if (hyd < 100) {
                       int add_hyd_val = 100 - hyd;
                       if (add_hyd_val > 10) {
                         add_hyd_val = 10;
                       }
 
                       hyd += add_hyd_val;
 
                       if (hyd > 100) {
                         hyd = 100;
                       }
 
                       User.setRoleHyd(sess.getRoleid(), hyd);
 
                       User.setCacheHyd(sess.getSid(), hyd);
 
                       ChatLogic.addPrivateChat(1000, "系统", ur.getId(), "", 
                         "您今日达到1小时在线时间,获得10活力值,当前活力值" + hyd + ",可享受" + hyd / 10 + "%经验值加成");
                       if ((FunctionSettingLogic.getHDStateFromMaster(133)) && (time >= 60L) && ((ur.getLvl() >= 35) || (ur.getRoletype() > 10)) && (MTK_DAO.save_online1H(ur.getId(), SanGuoUtil.DAY_OF_MONTH) != -9)) {
                         ChatLogic.addSystemMessage(ur.getId(), Util.filterString("恭喜您光棍节期间在线时间满1小时,连续3天可获得金蛋一枚"));
                         FluctuantCache.getInstance().terminateCacheObject("MTK_get_online1H_list|" + ur.getId());
                       }
 
                     }
 
                   }
 
                 }
                 else if ((ur.getJl_times() < 3) && (time > 90L)) {
                   if ((yb != null) && (yb.getOnline() < 6)) {
                     ur.setJl_times(3);
                     RoleLogic.updateUserJL_Times(ur.getId(), 3);
                     TitleDAO.addUserYear(ur.getId(), 1, 2);
                     ChatLogic.addPrivateChat(1000, "系统", ur.getId(), "", 
                       "恭喜您在线一个半小时,获得2年修行年限,希望您再接再厉!");
                   }
 
                 }
                 else if ((ur.getJl_times() < 4) && (time > 120L)) {
                   if ((yb != null) && (yb.getOnline() < 8)) {
                     ur.setJl_times(4);
                     RoleLogic.updateUserJL_Times(ur.getId(), 4);
                     TitleDAO.addUserYear(ur.getId(), 1, 2);
                     ChatLogic.addPrivateChat(1000, "系统", ur.getId(), "", 
                       "恭喜您在线二个小时,获得2年修行年限,您已经完成了今天的在线修行!");
                   }
                 }
                 else if ((ur.getJl_times() < 5) && (time >= 120L)) {
                   try
                   {
                     HDUtil.sendOnlineReward(time, ur);
                   } catch (Exception e2) {
                     e2.printStackTrace();
                   }
 
                 }
 
               }
 
             }
             catch (Exception localException3)
             {
             }
 
           }
 
         }
 
         LAST_SAVE_TIME = System.currentTimeMillis();
       }
 
       try
       {
         Enumeration e = UserHeadInfo.getInfo();
         if (e != null)
           while (e.hasMoreElements()) {
             ArrayList list = (ArrayList)e.nextElement();
             if (list != null)
               for (int i = 0; i < list.size(); i++) {
                 HeadInfo bean = (HeadInfo)list.get(i);
                 if (System.currentTimeMillis() - bean.getStarttime() > bean.getExptime()) {
                   list.remove(i);
                   i--;
                 }
               }
           }
       }
       catch (Exception ex)
       {
         ex.printStackTrace();
       }
 
       if (System.currentTimeMillis() - LAST_AUCTION_TIME > 60000L) {
         try {
           int min = SanGuoUtil.MINUTE;
           int hor = SanGuoUtil.HOUR;
           if ((SanGuoUtil.SUBAREA_ID < 2000) && (
             (hor == 9) || (hor == 12) || (hor == 21))) {
             if (min >= 30) {
               if (SanGuoUtil.GAME_URL_MES) {
                 SanGuoUtil.GAME_URL_MES = false;
                 ChatLogic.sendWordChat("欢迎游玩！谨防被骗！！");
               }
             }
             else SanGuoUtil.GAME_URL_MES = true;
           }
 
         }
         catch (Exception e)
         {
           e.printStackTrace();
         }
         try {
           if ((SanGuoUtil.HOUR > 20) && (SanGuoUtil.HOUR < 24) && 
             (FunctionSettingLogic.getHDStateFromMaster(130)))
             RequestActivity.sendGoldRainInit();
         }
         catch (Exception e)
         {
           e.printStackTrace();
         }
         try
         {
           if (HD.playerBlessings.size() > 0) {
             Enumeration enumeration = HD.playerBlessings.keys();
             if (enumeration.hasMoreElements()) {
               Integer key = (Integer)enumeration.nextElement();
               String content = (String)HD.playerBlessings.get(key);
               HD.playerBlessings.remove(key);
               ChatLogic.addAreaChat(1, 1001, HDUtil.getHDName(6), content);
             }
           }
         }
         catch (Exception e) {
           e.printStackTrace();
         }
 
         try
         {
           MAF_Single_Logic.init();
           MAF_Single_Logic.run();
         }
         catch (Exception e)
         {
           e.printStackTrace();
         }
 
         try
         {
           MAF_Religion_Logic.init();
           MAF_Religion_Logic.run();
         }
         catch (Exception e)
         {
           e.printStackTrace();
         }
 
         try
         {
           Mercenary_Logic.deleteExpireMercenary();
         }
         catch (Exception e)
         {
           e.printStackTrace();
         }
 
         if (SanGuoUtil.is_sgznq3()) {
           try {
             MTK_Logic.updat_mainarea_jq_num();
           }
           catch (Exception e) {
             e.printStackTrace();
           }
           if (MTK_Logic.znqjq_isOpen()) {
             try {
               MTK_Logic.send_znqSysMessage();
             } catch (Exception e) {
               e.printStackTrace();
             }
           }
         }
 
         try
         {
           GoodsTradeLogic.system_dotrade();
         } catch (Exception e) {
           e.printStackTrace();
         }
 
         if ((SanGuoUtil.APP_NAME.equals("HYTC")) && (SanGuoUtil.SUBAREA_ID == 51)) {
           try
           {
             ChannelPassport.check_PP_pay();
           } catch (Exception e) {
             e.printStackTrace();
           }
 
         }
 
         try
         {
           Date date = CortegeLogic.getHDhasSendCortegeRoleForLast();
           if (date != null) {
             if (System.currentTimeMillis() - date.getTime() > 43200000L) {
               PermanentCache.getInstance().terminateCacheObject("getHDhasSendCortegeRoleForLast|1");
             }
             if (System.currentTimeMillis() - date.getTime() > 1800000L)
               Goods_Logic.deleteusergoods402();
           }
         }
         catch (Exception e) {
           e.printStackTrace();
         }
 
         try
         {
           TopMasterLogic.check_send_msg();
         } catch (Exception e) {
           e.printStackTrace();
         }
         try
         {
           HDLogic.GGK_KJ();
         } catch (Exception e) {
           e.printStackTrace();
         }
 
         if (SanGuoDAO.check_Task_LastTime_Min())
         {
           try
           {
             if (FunctionSettingLogic.getHDStateFromMaster(133))
             {
               if ((now_date.getHours() >= 22) && (!MTK_Logic.today_has_auto_kj))
               {
                 MTK_Logic.auto_Lottery_kj();
 
                 MTK_Logic.today_has_auto_kj = true;
               }
               else
               {
                 MTK_Logic.clear_MasterLotteryMsgs_Buf();
 
                 MTK_Logic.buy_role_buf_list.clear();
               }
             }
           }
           catch (Exception e)
           {
             e.printStackTrace();
           }
 
           try
           {
             MailLogic.dealOutTimeAttache();
           } catch (Exception e) {
             e.printStackTrace();
           }
 
           try
           {
             HouseLogic.check_ywt_task();
           } catch (Exception e) {
             e.printStackTrace();
           }
 
           try
           {
             HouseLogic.check_skill_task();
           } catch (Exception e) {
             e.printStackTrace();
           }
 
           try
           {
             MarryLogic.check_xylh_sq();
           } catch (Exception e) {
             e.printStackTrace();
           }
 
           try
           {
             PubLogic.checkAuctionsState();
           } catch (Exception e) {
             e.printStackTrace();
           }
 
           try
           {
             ReligionLogic.do_task();
           } catch (Exception e) {
             e.printStackTrace();
           }
 
           try
           {
             MateLogic.check_quit();
           } catch (Exception e) {
             e.printStackTrace();
           }
           try
           {
             HouseLogic.check_Barrack_task();
           } catch (Exception e) {
             e.printStackTrace();
           }
           try
           {
             PawnshopLogic.auto_finish_bargain();
           }
           catch (Exception e) {
             e.printStackTrace();
           }
           try
           {
             PawnshopLogic.check_pawn_timeout();
           }
           catch (Exception e) {
             e.printStackTrace();
           }
 
           try
           {
             StrangerMessDAO.scanStrangerMessSet();
           } catch (Exception e) {
             e.printStackTrace();
           }
 
           if (SanGuoDAO.check_Task_LastTime_1H())
           {
             SanGuoUtil.CHECK_VIP_UPDATE_TIME -= 1;
             try
             {
               int hours = new Date().getHours();
               if ((SanGuoUtil.CHECK_VIP_UPDATE_TIME <= 6) && ((hours < 19) || (hours > 22))) {
                 FluctuantCache.getInstance().terminateCacheObject("getAllPayGoldVIPUser|1");
                 ArrayList list = VipLogic.getAllPayGoldVIPUser();
                 if (list != null) {
                   for (int i = 0; i < list.size(); i++) {
                     int id = ((Integer)list.get(i)).intValue();
                     if (id > 0) {
                       VipLogic.checkNeedkUpOrCreateVipRole(id);
                     }
                   }
                 }
                 SanGuoUtil.CHECK_VIP_UPDATE_TIME = 7;
               }
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               SanGuoLogic.clear_1H_Buf();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               BankDAO.save_ally_online_log();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               if (SanGuoUtil.isMainServer())
                 RoleDAO.clearUserTemp();
             }
             catch (Exception localException4)
             {
             }
             try
             {
               if (HouseLogic.Has_Barrack_XL_ZM_BJ) {
                 Date now_date = new Date();
                 if ((now_date.getDay() == 5) && (Integer.parseInt(Util.formatTime(now_date.getTime(), "HH")) == 20))
                 {
                   ChatLogic.sendWordChat(
                     "本周六、日两天离恨天修炼执行半价优惠,请您勿失良机!");
                 }
               }
             }
             catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               SchoolLogic.task_update_MR_log();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             if (SanGuoUtil.has_SEND_FEED)
             {
               try
               {
                 SkyFEED_Logic.createFeedActivity();
               } catch (Exception e) {
                 e.printStackTrace();
               }
             }
 
             SanGuoDAO.updateTaskTime_1H();
           }
 
           if ((Goods_Logic.Has_scBoy) || (FunctionSettingLogic.getHDStateFromMaster(122))) {
             int hor = Integer.parseInt(Util.formatTime(new Date().getTime(), "HH"));
 
             if (hor >= 10)
             {
               if (GoodsDAO.check_Task_LastTime_60Min()) {
                 int r = 0;
                 try {
                   r = Goods_Logic.check_SanCaiBoy();
                 }
                 catch (Exception e) {
                   e.printStackTrace();
                 }
                 if (r == 1)
                 {
                   GoodsDAO.updateTaskTime_60Min();
                 }
               }
             }
 
           }
 
           if ((SanGuoDAO.check_Task_LastTime_H5()) && (!SanGuoUtil.SYS_IS_BUSY))
           {
             SanGuoUtil.SYS_IS_BUSY = true;
             RequestInn.yzmphone.clear();
 
             MTK_Logic.today_has_auto_kj = false;
             try
             {
               if (VipDAO.check_maxviplvl_update_for4()) {
                 FunctionSettingLogic.changeFunctionState(4, 17);
                 if (FunctionSettingLogic.getSetting(17) == 4) {
                   SanGuoUtil.VIP_LVL_LIMIT = 4;
                   VipDAO.updateVipCreateDayState();
                 }
               }
               if (VipDAO.check_maxviplvl_update_for5()) {
                 FunctionSettingLogic.changeFunctionState(5, 17);
                 if (FunctionSettingLogic.getSetting(17) == 5) {
                   SanGuoUtil.VIP_LVL_LIMIT = 5;
                   VipDAO.updateVipCreateDayState();
                 }
               }
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               CortegeDAO.deleteLuckeyUserUnGetCortege();
             } catch (Exception e) {
               e.printStackTrace();
             }
             try
             {
               TitleDAO.clearUserYear();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               ReligionLogic.check_offline_master();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               YamenLogic.check_offline_user();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               ArmingShopLogic.check_sh_sell_arming();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               GoodsDAO.clear_SCBOY_LIST();
               GoodsDAO.updateTaskTime_SCBOY_CLEAR();
             }
             catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               FB_GM_DAO.clearFbPrizeLogs();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               Mine_Logic.day_clear();
               Mine_Logic.day_clear_can_count();
             } catch (Exception e) {
               e.printStackTrace();
             }
             try
             {
               CortegeLogic.day_cortegesort4clear();
             }
             catch (Exception e) {
               e.printStackTrace();
             }
             try
             {
               SchoolDAO.day_clear_role_get_td_tlz_prize_count();
             }
             catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               CortegeLogic.getAllSort4Cortege();
             }
             catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               NPCDAO.updateSetUserPickPeentoZero();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               SanGuoDAO.del_LOG_DAY_H5();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               SanGuoLogic.setKang_Rank();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               MateDAO.check_Mate_state0();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               CortegeDAO.check_Zhen();
 
               CortegeDAO.updateDAY_ZCD();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               IDCard.errCount.clear();
               IDCard.stopCheck.clear();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             SanGuoUtil.bsList.clear();
             try
             {
               SanGuoDAO.updateDay_Role_CHARM();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             HDLogic.deletePayBackGoldCard();
 
             if (!HDUtil.isActStart(86, 0)) {
               HDLogic.clearTpLogs();
             }
 
             try
             {
               RoleLogic.day_sinew();
               for (Enumeration e = Session.getSessions(); e.hasMoreElements(); ) {
                 Session sess = (Session)e.nextElement();
                 if (sess != null)
                   try {
                     UserRole ur = User.getUserManagerCache(sess.getSid()).getUserRole();
                     ur.setJl_times(0);
                     ur.setDay_last_act_time(0);
                     sess.setLogicActive();
 
                     ur.setToday_fight_c(0);
                     ur.setToday_get_sinew(0);
                     ur.setToday_use_tld(0);
					 ur.setToday_use_swtld(0);
                   } catch (Exception e1) {
                     e1.printStackTrace();
                   }
               }
             }
             catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               SanGuoDAO.check_user_arming_lvl();
             }
             catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               if (SanGuoUtil.MONEY_CHECK)
                 BankDAO.checkUserMoneyInfo();
             }
             catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               SanGuoDAO.check_user_FJ_lvl();
             }
             catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               SanGuoDAO.check_FJ_POS_COUNT();
             }
             catch (Exception e) {
               e.printStackTrace();
             }
             try
             {
               MissionDAO.deleteMissionTime();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               FluctuantCache.getInstance().terminate();
             }
             catch (Exception e)
             {
               e.printStackTrace();
             }
 
             try
             {
               if (SanGuoUtil.isMainServer())
                 SanGuoDAO.deleteSmsLog();
             }
             catch (Exception e) {
               e.printStackTrace();
             }
             try
             {
               xyLogin_Logic.yzmSend.clear();
               xyLogin_Logic.yzmLog.clear();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             Goods_Logic.clearTempGoodsInfo();
 
             SanGuoUtil.SYS_IS_BUSY = false;
 
             SanGuoDAO.updateTaskTime_H5();
           }
           try
           {
             if ((!EVERYDAY_5H_RUN_FLAG) && (calendar.get(11) == EVERYDAY_5H_RUN))
             {
               NPCLogic.initMissionLiveTime();
               EVERYDAY_5H_RUN_FLAG = true;
             } else if ((EVERYDAY_5H_RUN_FLAG) && (calendar.get(11) != EVERYDAY_5H_RUN))
             {
               EVERYDAY_5H_RUN_FLAG = false;
             }
           } catch (Exception e) {
             e.printStackTrace();
           }
 
           if ((SanGuoDAO.check_Task_LastTime()) && (!SanGuoUtil.SYS_IS_BUSY))
           {
             SanGuoUtil.SYS_IS_BUSY = true;
 
             HDUtil.FREE_SEND_GOLD_GET_TIMES = 0;
             HDUtil.FREE_SEND_GOLD_GET_TIMES_NEW = new int[] { 0,0,0,0,0,0,0 };
             Date now_date = new Date();
             try
             {
               NPCLogic.removNpc = new Hashtable();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               SanGuoDAO.updateRoleBetaGoldState();
             } catch (Exception e) {
               e.printStackTrace();
             }
             try
             {
               if (FunctionSettingLogic.getHDStateFromMaster(96))
                 HDLogic.clearActivityGoods();
             }
             catch (Exception e) {
               e.printStackTrace();
             }
             try {
               if ((SanGuoUtil.DAY_OF_MONTH == 26) && (SanGuoUtil.MONTH == 4) && (SanGuoUtil.YEAR == 2020))
               {
                 int rtn = HDDAO.del_znq_lj();
                 if (rtn == -1)
                 {
                   System.out.println("周年庆礼券清除出现异常");
                 }
                 int rtn2 = HDDAO.del_znq_inn_lj();
                 if (rtn2 == -1)
                 {
                   System.out.println("周年庆馆驿礼券清除出现异常");
                 }
               }
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               Mission.changeMissionConEventIdEveryDay();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               Mission.clearAllUserMissionEveryDay();
             } catch (Exception e) {
               e.printStackTrace();
             }
             try
             {
               SanGuoDAO.updateDay_Role_HYD();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               TitleLogic.clearUserCortegeRate();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               BankDAO.clearUserJinQuanCount_DB();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               ReligionDAO.check_leave_mem_3day();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             SanGuoUtil.sendPhone = new Hashtable();
             try
             {
               YamenLogic.day_Exp_loop();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               RoleDAO.clearRolePkFlag(2);
 
               InnDAO.reloadHouse();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               GoodsDAO.clearAllJydTodayUse();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               BankLogic.save_zjtj_log();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               CortegeDAO.check_1166_2DAY();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             if (HouseLogic.Has_Barrack_XL_ZM_BJ) {
               try {
                 if ((now_date.getDay() == 6) || (now_date.getDay() == 0)) {
                   FunctionSettingLogic.changeFunctionState(1, 2);
                   HouseLogic.Has_Barrack_XL_BJ = true;
                 } else {
                   FunctionSettingLogic.changeFunctionState(0, 2);
                   HouseLogic.Has_Barrack_XL_BJ = false;
                 }
               } catch (Exception e) {
                 e.printStackTrace();
               }
             }
 
             try
             {
               GoodsDAO.clearAllUserCureCount();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               Mine_Logic.clearUserQBCount_DB();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             if (!SanGuoUtil.getAppname().equals("sky")) {
               FightHelperLogic.clearFightDrop();
               FightHelperLogic.clearFightTry();
             }
 
             try
             {
               ArrayList list = BankDAO.getGoldBuyRecordTimeOut72Hours();
               int type = 1;
               for (int i = 0; i < list.size(); i++) {
                 BankDAO.cancel_Order(((Order_Bean)list.get(i)).getUser_id(), ((Order_Bean)list.get(i)).getId(), type);
               }
             }
             catch (Exception e)
             {
               e.printStackTrace();
             }
             try
             {
               ArrayList list = BankDAO.getGoldSellRecordTimeOut72Hours();
 
               int type = 2;
               for (int i = 0; i < list.size(); i++)
               {
                 BankDAO.cancel_Order(((Order_Bean)list.get(i)).getUser_id(), ((Order_Bean)list.get(i)).getId(), type);
               }
             }
             catch (Exception e) {
               e.printStackTrace();
             }
 
             SanGuoUtil.errCount = new HashMap();
             SanGuoUtil.lockTime = new HashMap();
 
             SanGuoUtil.SYS_IS_BUSY = false;
 
             SanGuoDAO.updateTaskTime();
           }
 
           if (SanGuoDAO.check_Task_LastTime_Week())
           {
             try
             {
               ReligionDAO.do_Week();
 
               ReligionDAO.check_Rel_money_del();
             }
             catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               GameDAO.clearBillbord();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               YamenLogic.week_check_Official();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               GameDAO.emptyWeekRecord();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               RoleLogic.week_sinew();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             try
             {
               SanGuoDAO.updateTaskTime_Week();
             } catch (Exception e) {
               e.printStackTrace();
             }
 
             if (!SanGuoUtil.getAppname().equals("sky")) {
               FightHelperLogic.clearFightLogs();
             }
 
           }
 
           if (SanGuoDAO.check_Task_LastTime_Month())
           {
             SanGuoDAO.clearKillNum();
             try
             {
               RoleDAO.clear70UPPay_Count();
             } catch (Exception e) {
               e.printStackTrace();
             }
             try
             {
               SanGuoDAO.updateTaskTime_Month();
             } catch (Exception e) {
               e.printStackTrace();
             }
           }
 
           SanGuoDAO.updateTaskTime_Min();
         }
 
         LAST_AUCTION_TIME = System.currentTimeMillis();
 
         SanGuoUtil.SYS_IS_BUSY = false;
       }
 
       last_time = System.currentTimeMillis();
       try {
         Thread.sleep(5000L);
       } catch (InterruptedException ie) {
         ie.printStackTrace();
       }
     }
   }
 
   public void stop() {
     this.keep_running = false;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.manager.TaskThread
 * JD-Core Version:    0.6.2
 */