 package com.yeepay.nonbankcard;
 
 public class NonBankcardPaymentResult
 {
   private String r0_Cmd;
   private String r1_Code;
   private String r6_Order;
   private String rq_ReturnMsg;
   private String hmac;
 
   public String getR0_Cmd()
   {
     return this.r0_Cmd;
   }
   public void setR0_Cmd(String cmd) {
     this.r0_Cmd = cmd;
   }
   public String getR1_Code() {
     return this.r1_Code;
   }
   public void setR1_Code(String code) {
     this.r1_Code = code;
   }
   public String getR6_Order() {
     return this.r6_Order;
   }
   public void setR6_Order(String order) {
     this.r6_Order = order;
   }
   public String getRq_ReturnMsg() {
     return this.rq_ReturnMsg;
   }
   public void setRq_ReturnMsg(String rq_ReturnMsg) {
     this.rq_ReturnMsg = rq_ReturnMsg;
   }
   public String getHmac() {
     return this.hmac;
   }
   public void setHmac(String hmac) {
     this.hmac = hmac;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.yeepay.nonbankcard.NonBankcardPaymentResult
 * JD-Core Version:    0.6.2
 */