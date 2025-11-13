 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.skymobi.SkymobiMain;
 import com.skymobi.service.currency.DirectChargeService;
 import java.io.PrintStream;
 
 public class Sky_Module
   implements Runnable
 {
   public static Sky_Module sky_model = null;
 
   public void run()
   {
     try
     {
       String[] args = { "ModuleID=0x" + Integer.toHexString(16672), 
         "ModuleInstID=0x" + Integer.toHexString(SanGuoUtil.SAMPLE_DST_ID) };
 
       System.out.println("xx     :       ModuleInstID=0x" + Integer.toHexString(SanGuoUtil.SAMPLE_DST_ID));
 
       SanguoService xiyouService = new SanguoService();
 
       DirectChargeService directChargeService = new DirectChargeService();
       CardOrderService orderService = new CardOrderService();
       directChargeService.setNoticeProcessor(orderService);
 
       Object[] skymobiServices = { xiyouService, directChargeService };
 
       System.out.println("Sky_Module Start !");
       new SkymobiMain(args, skymobiServices, new int[] { 16672 });
       System.out.println("Sky_Module Start !    OK");
     } catch (Exception e) {
       e.printStackTrace();
     }
   }
 
   public Sky_Module() throws Exception
   {
   }
 
   public static void startModule() {
     if (sky_model == null)
     {
       System.out.println("startModule .......");
       try {
         sky_model = new Sky_Module();
         sky_model.run();
       }
       catch (Exception e) {
         e.printStackTrace();
       }
 
       System.out.println("startModule .......<<<<<<<<<<<<<<<<<<");
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.Sky_Module
 * JD-Core Version:    0.6.2
 */