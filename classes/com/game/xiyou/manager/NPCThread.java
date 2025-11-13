 package com.game.xiyou.manager;
 
 import com.game.xiyou.bean.ArenaTime;
 import com.game.xiyou.bean.ArenaUser;
 import com.game.xiyou.bean.ChiBiUser;
 import com.game.xiyou.bean.DuelBean;
 import com.game.xiyou.bean.LastPunlder;
 import com.game.xiyou.bean.PlayerPkWait;
 import com.game.xiyou.bean.PlunderUser;
 import com.game.xiyou.bean.SectPkUser;
 import com.game.xiyou.fight.Act11FightManager;
 import com.game.xiyou.fight.ArenaSessionManager;
 import com.game.xiyou.fight.ChiBiFightManager;
 import com.game.xiyou.fight.DuelFightManager;
 import com.game.xiyou.fight.FbManager;
 import com.game.xiyou.fight.FightAtt;
 import com.game.xiyou.fight.FightBase;
 import com.game.xiyou.fight.FightSessionManager;
 import com.game.xiyou.fight.JgdyActivity;
 import com.game.xiyou.fight.Sect_qualification;
 import com.game.xiyou.fight.ShenQuanManager;
 import com.game.xiyou.fight.TreasureSessionManager;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.Lover2Logic;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.SectFightLogic;
 import java.io.PrintStream;
 import java.util.Date;
 import java.util.Enumeration;
 import java.util.Hashtable;
 
 public class NPCThread
   implements Runnable
 {
   public static final int SLEEP_TIME = 8000;
   private boolean keep_running;
   public static long last_time = 0L;
 
   public NPCThread() {
     this.keep_running = true;
   }
 
   public void run()
   {
     try
     {
       NPCLogic.initMissionNpc();
     } catch (Exception e) {
       e.printStackTrace();
     }
     try
     {
       SectFightLogic.initSectFightDate();
     } catch (Exception e) {
       e.printStackTrace();
     }
     try
     {
       SectFightLogic.initSectQualifyDate();
     } catch (Exception e) {
       e.printStackTrace();
     }
 
     while (this.keep_running)
     {
       try
       {
         Act11FightManager.changeState();
       } catch (Exception ex) {
         ex.printStackTrace();
       }
       try
       {
         try {
           for (Enumeration e = FightSessionManager.getSessions(); e.hasMoreElements(); ) {
             FightBase fight = (FightBase)e.nextElement();
             if (fight != null)
               try
               {
                 if (fight.isForceOver()) {
                   Hashtable players = fight.getPlayers();
                   for (Enumeration e1 = players.elements(); e1.hasMoreElements(); ) {
                     FightAtt playerAtt = (FightAtt)e1.nextElement();
                     String key = FightSessionManager.getPlayerFightKey(playerAtt.getRoleid());
                     if (fight.getKey() != null)
                     {
                       if (fight.getKey().equals(key)) {
                         FightSessionManager.clearPlayerKey(playerAtt.getRoleid());
                       } else {
                         System.out.println("============================================");
                         System.out.println(" playerAtt  roleid  =  " + playerAtt.getRoleid());
                       }
                       FightSessionManager.terminate(fight.getKey());
                     }
                     fight = null;
                   }
                 } else {
                   fight.checkTimeOut();
                 }
               } catch (Exception ex) {
                 ex.printStackTrace();
               }
           }
         }
         catch (Exception ex) {
           ex.printStackTrace();
         }
 
         for (Enumeration e = FightSessionManager.getPkWaitSessions(); e.hasMoreElements(); ) {
           PlayerPkWait a = (PlayerPkWait)e.nextElement();
           if (a != null) {
             try {
               if ((a != null) && (System.currentTimeMillis() - a.getLastActive() > 60000L))
                 FightSessionManager.terminatePkWait(a.getRoleid());
             }
             catch (Exception ex) {
               ex.printStackTrace();
             }
           }
         }
 
         for (Enumeration e = FightSessionManager.getQcWaitSessions(); e.hasMoreElements(); ) {
           PlayerPkWait a = (PlayerPkWait)e.nextElement();
           if (a != null) {
             try {
               if ((a != null) && (System.currentTimeMillis() - a.getLastActive() > 60000L))
                 FightSessionManager.terminateQcWait(a.getRoleid());
             }
             catch (Exception ex) {
               ex.printStackTrace();
             }
           }
         }
 
         for (Enumeration e = FightSessionManager.getCPCWaitSessions(); e.hasMoreElements(); ) {
           PlayerPkWait a = (PlayerPkWait)e.nextElement();
           if (a != null) {
             try {
               if ((a != null) && (System.currentTimeMillis() - a.getLastActive() > 60000L))
                 FightSessionManager.terminateCPCWait(a.getRoleid());
             }
             catch (Exception ex) {
               ex.printStackTrace();
             }
 
           }
 
         }
 
         for (Enumeration e = JgdyActivity.getOnlineSessions(); e.hasMoreElements(); ) {
           ChiBiUser user = (ChiBiUser)e.nextElement();
           if ((user != null) && (!user.isFight()) && (System.currentTimeMillis() - user.getLastonlinetime() > 20000L)) {
             try {
               JgdyActivity.terminateStage3Online(user.getId());
             } catch (Exception ex) {
               ex.printStackTrace();
             }
 
           }
 
         }
 
         ChiBiFightManager.isOpen();
 
         for (Enumeration e = ArenaSessionManager.getOnlineSessions(); e.hasMoreElements(); ) {
           ArenaUser user = (ArenaUser)e.nextElement();
           if ((user != null) && (!user.isFight()) && (System.currentTimeMillis() - user.getLastonlinetime() > 20000L)) {
             try {
               ArenaSessionManager.terminateOnline(user.getId());
             } catch (Exception ex) {
               ex.printStackTrace();
             }
           }
         }
 
         for (Enumeration e = TreasureSessionManager.getOnlineSessions(); e.hasMoreElements(); ) {
           PlunderUser user = (PlunderUser)e.nextElement();
           if ((user != null) && (!user.isFight()) && (System.currentTimeMillis() - user.getLastonlinetime() > 20000L)) {
             try {
               TreasureSessionManager.terminateOnline(user.getId());
             } catch (Exception ex) {
               ex.printStackTrace();
             }
 
           }
 
         }
 
         for (Enumeration e = Sect_qualification.getOnlineSessions(); e.hasMoreElements(); ) {
           SectPkUser user = (SectPkUser)e.nextElement();
           if ((user != null) && (!user.isFight()) && (System.currentTimeMillis() - user.getLastonlinetime() > 20000L)) {
             try {
               Sect_qualification.terminateOnline(user.getId());
             } catch (Exception ex) {
               ex.printStackTrace();
             }
           }
         }
         if (Sect_qualification.isFighting()) {
           try {
             Sect_qualification.autoFight();
           } catch (Exception ex) {
             ex.printStackTrace();
           }
         }
 
         try
         {
           SectFightLogic.changeQualifyState();
         } catch (Exception e) {
           e.printStackTrace();
         }
         try {
           SectFightLogic.changeState();
         } catch (Exception e) {
           e.printStackTrace();
         }
 
         if (ChiBiFightManager.isUpdateTime()) {
           ArenaTime time = SanGuoLogic.getChiBiTime();
           if (time != null) {
             try {
               ChiBiFightManager.setFightid(time.getId());
               ChiBiFightManager.setBeginTime(time.getBegin().getTime());
             } catch (Exception ex) {
               ex.printStackTrace();
             }
           }
         }
         if ((ChiBiFightManager.isOpen()) && (!ChiBiFightManager.isSendMessage())) {
           ChatLogic.sendWordChat("'大闹天宫'已经开战.");
           ChiBiFightManager.setSendMessage(true);
         }
         if ((ChiBiFightManager.isFightEnd()) && (!ChiBiFightManager.isUpdateTime()))
         {
           ChiBiFightManager.setBeginTime(0L);
 
           SanGuoLogic.updateChiBiFinishState(ChiBiFightManager.getChiBiFightid());
           try
           {
             ChiBiFightManager.prize();
           } catch (Exception e) {
             e.printStackTrace();
           }
           SanGuoLogic.insertChiBiTime();
           ChiBiFightManager.init();
         }
 
         if (ArenaSessionManager.isUpdateTime()) {
           ArenaTime time = SanGuoLogic.getArenaTime();
           if (time != null) {
             try {
               ArenaSessionManager.setArenaid(time.getId());
               ArenaSessionManager.setBeginTime(time.getBegin().getTime());
             } catch (Exception ex) {
               ex.printStackTrace();
             }
           }
         }
         if (ArenaSessionManager.isOpen()) {
           try {
             ArenaSessionManager.autoFight();
           } catch (Exception ex) {
             ex.printStackTrace();
           }
         }
         if ((ArenaSessionManager.isOpen()) && (!ArenaSessionManager.isSendMessage())) {
           ChatLogic.sendWordChat("'个人武神斗'已经开始比赛,赶快进入擂台战斗,争夺丰厚的奖品.");
           ArenaSessionManager.setSendMessage(true);
         }
         if ((ArenaSessionManager.isFightEnd()) && (!ArenaSessionManager.isUpdateTime())) {
           ArenaSessionManager.setBeginTime(0L);
           ArenaSessionManager.setSendMessage(false);
 
           SanGuoLogic.updateArenaFinishState(ArenaSessionManager.getArenaid());
           try
           {
             ArenaSessionManager.prize();
           } catch (Exception e) {
             e.printStackTrace();
           }
 
           SanGuoLogic.insertArena();
 
           ArenaSessionManager.setArenaid(0);
         }
 
         if (DuelFightManager.isUpdateTime()) {
           DuelBean time = SanGuoLogic.getDuelTime();
           if (time != null) {
             try {
               DuelFightManager.setDuelId(time.getId());
               DuelFightManager.setBeginTime(time.getBegin().getTime());
             } catch (Exception ex) {
               ex.printStackTrace();
             }
           }
         }
         if ((DuelFightManager.isOpen()) && (!DuelFightManager.isSendMessage())) {
           ChatLogic.sendWordChat("'修罗杀阵'开放时间已到,欢迎大家进入活动场景一决高低.获取经验值和随机惊喜!");
           DuelFightManager.setSendMessage(true);
         }
         if ((DuelFightManager.isFightEnd()) && (!DuelFightManager.isUpdateTime()))
         {
           SanGuoLogic.updateDuelFinishState(DuelFightManager.getDuelId());
 
           SanGuoLogic.insertDuel();
 
           DuelFightManager.init();
         }
 
         if (TreasureSessionManager.updateTime()) {
           try {
             int id = 0;
             if ((TreasureSessionManager.getTurnBeginTime() == 0L) || (TreasureSessionManager.getTurnId() == 0)) {
               LastPunlder bean = SanGuoLogic.getLastPlunder();
               if ((bean != null) && ((id = bean.getId()) > 0)) {
                 TreasureSessionManager.broadcast = false;
                 TreasureSessionManager.setTurnId(id);
                 TreasureSessionManager.setTurnBeginTime(bean.getLast_time().getTime());
 
                 TreasureSessionManager.broadcastTreasure2();
               }
             }
             if (id == 0) {
               id = SanGuoLogic.insertPlunder();
               if (id > 0) {
                 TreasureSessionManager.init();
                 TreasureSessionManager.setTurnId(id);
                 TreasureSessionManager.setTurnBeginTime(System.currentTimeMillis());
                 SanGuoLogic.clearPlunderSiteWinTimes();
 
                 TreasureSessionManager.broadcastTreasure2();
               }
             }
           } catch (Exception ex) {
             ex.printStackTrace();
           }
 
         }
 
         try
         {
           FbManager.fbChat();
         } catch (Exception e) {
           e.printStackTrace();
         }
 
         try
         {
           FbManager.checkTimeOver();
         } catch (Exception e) {
           e.printStackTrace();
         }
 
         try
         {
           FbManager.lostBloodSite();
         } catch (Exception e) {
           e.printStackTrace();
         }
       }
       catch (Exception ex) {
         ex.printStackTrace();
       }
       try {
         ShenQuanManager.run();
       } catch (Exception e) {
         e.printStackTrace();
       }
 
       try
       {
         SectFightLogic.changeQualifyState();
       }
       catch (Exception localException1)
       {
       }
 
       try
       {
         Lover2Logic.sendContent();
       } catch (Exception ex) {
         ex.printStackTrace();
       }
 
       last_time = System.currentTimeMillis();
       try
       {
         Thread.sleep(8000L);
       } catch (InterruptedException ie) {
         ie.printStackTrace();
       }
     }
   }
 
   public void stop()
   {
     this.keep_running = false;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.manager.NPCThread
 * JD-Core Version:    0.6.2
 */