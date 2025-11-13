 package com.game.xiyou.sky_module;
 
 import com.skymobi.handler.SkymobiHandler;
 import com.skymobi.message.SkymobiMessage;
 import com.skymobi.service.SkymobiService;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 
 public class SanguoService
 {
   private static final Logger logger = LoggerFactory.getLogger(SanguoService.class);
 
   @SkymobiService
   public SkymobiMessage handleXiyou(SkymobiHandler handler, SanguoRequest req)
   {
     try
     {
       SanguoResponse rtn_response = new SanguoResponse();
 
       rtn_response.setHallState(req.getHallState());
 
       RequestProcess.process(req, rtn_response, handler);
 
       return rtn_response;
     }
     catch (Exception e) {
       e.printStackTrace();
     }return new SanguoErrorResponse(req.getHallState(), 999);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.SanguoService
 * JD-Core Version:    0.6.2
 */