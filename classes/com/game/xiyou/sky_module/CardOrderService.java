 package com.game.xiyou.sky_module;
 
 import com.skymobi.message.currency.DirectChargeNotice;
 import com.skymobi.message.currency.DirectChargeResult;
 import com.skymobi.service.currency.DirectChargeNoticeProcessor;
 
 public class CardOrderService
   implements DirectChargeNoticeProcessor
 {
   public DirectChargeResult dealNotice(DirectChargeNotice chargeNotice)
   {
     return RequestProcess.process_Card_Notice(chargeNotice);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.CardOrderService
 * JD-Core Version:    0.6.2
 */