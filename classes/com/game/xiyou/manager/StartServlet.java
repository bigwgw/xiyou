 package com.game.xiyou.manager;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.sky_module.Sky_Module;
 import java.io.IOException;
 import javax.servlet.ServletException;
 import javax.servlet.http.HttpServlet;
 import javax.servlet.http.HttpServletRequest;
 import javax.servlet.http.HttpServletResponse;
 
 public class StartServlet extends HttpServlet
 {
   private static final String CONTENT_TYPE = "text/html; charset=GBK";
   private static Janitor janitor;
   private static TaskThread taskthread;
   private static NPCThread npcthread;
 
   public void init()
     throws ServletException
   {
     try
     {
       if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC")))
       {
         SanGuoUtil.initThread(".");
       }
       else
       {
         try
         {
           Sky_Module.startModule();
         }
         catch (Exception e)
         {
           e.printStackTrace();
         }
 
         SanGuoUtil.initThread(".");
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     }
   }
 
   public void doGet(HttpServletRequest request, HttpServletResponse response)
     throws ServletException, IOException
   {
   }
 
   public void destroy()
   {
     if ((SanGuoUtil.getAppname() == null) || (!SanGuoUtil.getAppname().equals("HYTC")))
     {
       Session.stopSessions();
       janitor.stop();
       taskthread.stop();
       npcthread.stop();
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.manager.StartServlet
 * JD-Core Version:    0.6.2
 */