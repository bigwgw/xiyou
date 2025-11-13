 package com.game.xiyou.manager;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.db.SanGuoDAO;
 import com.game.xiyou.logic.SynHandler;
 import com.sanguo.Constant;
 import java.util.Enumeration;
 
 public class Janitor
   implements Runnable
 {
   public static long LAST_LONLIN_LOG_TIME = 0L;
   public static final int TERMINATE_TIME = 600000;
   public static final int SLEEP_TIME = 15000;
   public static long last_time = 0L;
   private boolean keep_running;
 
   public Janitor()
   {
     this.keep_running = true;
     LAST_LONLIN_LOG_TIME = System.currentTimeMillis();
   }
 
   public void run()
   {
     while (this.keep_running) {
       Constant.setOlineCount(SanGuoUtil.AREA_THREAD_ID, Session.getSessionCount());
       for (Enumeration e = Session.getSessions(); e.hasMoreElements(); ) {
         Session sess = (Session)e.nextElement();
         if ((sess != null) && 
           (System.currentTimeMillis() - sess.getLastActive() > 600000L))
           try {
             sess.terminate();
           }
           catch (Exception localException1)
           {
           }
       }
       if ((System.currentTimeMillis() - LAST_LONLIN_LOG_TIME > SanGuoUtil.ONLINE_LOG_TIME) && 
         (SanGuoUtil.SAVE_ROLE_LOGON_LOG == 1))
       {
         SanGuoDAO.insertOlineLogs(SanGuoUtil.getOnlineCount());
         LAST_LONLIN_LOG_TIME = System.currentTimeMillis();
       }
 
       try
       {
         SynHandler.run();
       } catch (Exception ex) {
         ex.printStackTrace();
       }
 
       last_time = System.currentTimeMillis();
       try
       {
         Thread.sleep(15000L);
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
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.manager.Janitor
 * JD-Core Version:    0.6.2
 */