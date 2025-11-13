 package com.game.xiyou.sky_module;
 
 import com.skymobi.buffer.SkymobiBuffer;
 import com.skymobi.message.SkymobiProtocolMessage;
 
 public class SanguoErrorResponse extends SkymobiProtocolMessage
 {
   private int hallState;
   private int error_code = 0;
 
   public SanguoErrorResponse()
   {
     setMsgCode(16674);
   }
 
   public SanguoErrorResponse(int hallState, int error_code)
   {
     this();
     this.error_code = error_code;
     this.hallState = hallState;
   }
 
   protected void encodeBody(SkymobiBuffer out)
   {
     out.putUnsignedShort(this.hallState);
     out.putUnsignedShort(this.error_code);
   }
 
   public String toString()
   {
     return String.format("hallState=%d, error_code=%d", new Object[] { Integer.valueOf(this.hallState), Integer.valueOf(this.error_code) });
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.SanguoErrorResponse
 * JD-Core Version:    0.6.2
 */