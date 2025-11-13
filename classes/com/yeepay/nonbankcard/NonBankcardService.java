 package com.yeepay.nonbankcard;
 
 import com.yeepay.Configuration;
 import com.yeepay.DigestUtil;
 import com.yeepay.HttpUtils;
 import java.util.HashMap;
 import java.util.List;
 import java.util.Map;
 import org.apache.commons.logging.Log;
 import org.apache.commons.logging.LogFactory;
 
 public class NonBankcardService
 {
   private static Log log = LogFactory.getLog(NonBankcardService.class);
   private static String p0_Cmd = "ChargeCardDirect";
   private static String decodeCharset = "GBK";
   private static String p1_MerId = Configuration.getInstance().getValue("p1_MerId");
   private static String keyValue = Configuration.getInstance().getValue("keyValue");
   private static String annulCardReqURL = Configuration.getInstance().getValue("annulCardReqURL");
 
   private static String annulCardReqDESMode = "1";
 
   private static String NEEDRESPONSE = "1";
 
   public static NonBankcardPaymentResult pay(String p2_Order, String p3_Amt, String p4_verifyAmt, String p5_Pid, String p6_Pcat, String p7_Pdesc, String p8_Url, String pa_MP, String pa7_cardAmt, String pa8_cardNo, String pa9_cardPwd, String pd_FrpId, String pr_NeedResponse, String pz_userId, String pz1_userRegTime)
   {
     if ((pa8_cardNo == null) || (pa8_cardNo.equals("")) || (pa9_cardPwd == null) || (pa9_cardPwd.equals(""))) {
       log.error("pa7_cardNo or pa8_cardPwd is empty.");
       throw new RuntimeException("pa7_cardNo or pa8_cardPwd is empty.");
     }
 
     String hmac = "";
     hmac = DigestUtil.getHmac(new String[] { p0_Cmd, 
       p1_MerId, 
       p2_Order, 
       p3_Amt, 
       p4_verifyAmt, 
       p5_Pid, 
       p6_Pcat, 
       p7_Pdesc, 
       p8_Url, 
       pa_MP, 
       pa7_cardAmt, 
       pa8_cardNo, 
       pa9_cardPwd, 
       pd_FrpId, 
       pr_NeedResponse, 
       pz_userId, 
       pz1_userRegTime }, keyValue);
 
     Map reqParams = new HashMap();
     reqParams.put("p0_Cmd", p0_Cmd);
     reqParams.put("p1_MerId", p1_MerId);
     reqParams.put("p2_Order", p2_Order);
     reqParams.put("p3_Amt", p3_Amt);
     reqParams.put("p4_verifyAmt", p4_verifyAmt);
     reqParams.put("p5_Pid", p5_Pid);
     reqParams.put("p6_Pcat", p6_Pcat);
     reqParams.put("p7_Pdesc", p7_Pdesc);
     reqParams.put("p8_Url", p8_Url);
     reqParams.put("pa_MP", pa_MP);
     reqParams.put("pa7_cardAmt", pa7_cardAmt);
     reqParams.put("pa8_cardNo", pa8_cardNo);
     reqParams.put("pa9_cardPwd", pa9_cardPwd);
     reqParams.put("pd_FrpId", pd_FrpId);
     reqParams.put("pr_NeedResponse", pr_NeedResponse);
     reqParams.put("pz_userId", pz_userId);
     reqParams.put("pz1_userRegTime", pz1_userRegTime);
     reqParams.put("hmac", hmac);
     List responseStr = null;
     try
     {
       log.debug("Begin http communications,request params[" + reqParams + 
         "]");
       responseStr = HttpUtils.URLPost(annulCardReqURL, reqParams);
       log.debug("End http communications.responseStr:" + responseStr);
     } catch (Exception e) {
       log.error(e.getMessage());
       throw new RuntimeException(e.getMessage());
     }
     if (responseStr.size() == 0) {
       log.error("no response.");
       throw new RuntimeException("no response.");
     }
 
     NonBankcardPaymentResult rs = new NonBankcardPaymentResult();
 
     for (int t = 0; t < responseStr.size(); t++) {
       String currentResult = (String)responseStr.get(t);
       log.debug("responseStr[" + t + "]:" + currentResult);
       if ((currentResult != null) && (!currentResult.equals("")))
       {
         int i = currentResult.indexOf("=");
         log.debug("i=" + i);
         int j = currentResult.length();
         if (i >= 0) {
           log.debug("find =.");
           String sKey = currentResult.substring(0, i);
           String sValue = currentResult.substring(i + 1);
           if (sKey.equals("r0_Cmd")) {
             rs.setR0_Cmd(sValue);
           } else if (sKey.equals("r1_Code")) {
             rs.setR1_Code(sValue);
           } else if (sKey.equals("r6_Order")) {
             rs.setR6_Order(sValue);
           } else if (sKey.equals("rq_ReturnMsg")) {
             rs.setRq_ReturnMsg(sValue);
           } else if (sKey.equals("hmac")) {
             rs.setHmac(sValue);
           } else {
             log.error("throw exception:" + currentResult);
             throw new RuntimeException(currentResult);
           }
         } else {
           log.error("throw exception:" + currentResult);
           throw new RuntimeException(currentResult);
         }
       }
     }
     if (!rs.getR1_Code().equals("1")) {
       log.error("errorCode:" + rs.getR1_Code() + ";errorMessage:" + 
         rs.getRq_ReturnMsg());
       throw new RuntimeException("errorCode:" + rs.getR1_Code() + 
         ";errorMessage:" + rs.getRq_ReturnMsg());
     }
     String newHmac = "";
     newHmac = DigestUtil.getHmac(new String[] { rs.getR0_Cmd(), 
       rs.getR1_Code(), rs.getR6_Order(), 
       rs.getRq_ReturnMsg() }, keyValue);
 
     if (!newHmac.equals(rs.getHmac())) {
       log.error("交易签名被篡改");
       throw new RuntimeException("交易签名被篡改");
     }
     return rs;
   }
 
   public static void verifyCallback(String r0_Cmd, String r1_Code, String p1_MerId, String p2_Order, String p3_Amt, String p4_FrpId, String p5_CardNo, String p6_confirmAmount, String p7_realAmount, String p8_cardStatus, String p9_MP, String pb_BalanceAmt, String pc_BalanceAct, String hmac)
   {
     log.debug("Recv payment result:[r0_Cmd=" + r0_Cmd + 
       ";r1_Code=" + r1_Code + 
       ";p1_MerId=" + p1_MerId + 
       ";p2_Order=" + p2_Order + 
       ";p3_Amt=" + p3_Amt + 
       ";p4_FrpId=" + p4_FrpId + 
       ";p5_CardNo=" + p5_CardNo + 
       ";p6_confirmAmount=" + p6_confirmAmount + 
       ";p7_realAmount=" + p7_realAmount + 
       ";p8_cardStatus=" + p8_cardStatus + 
       ";p9_MP=" + p9_MP + 
       ";pb_BalanceAmt=" + pb_BalanceAmt + 
       ";pc_BalanceAct=" + pc_BalanceAct + 
       ";hmac=" + hmac);
 
     String newHmac = DigestUtil.getHmac(new String[] { r0_Cmd, 
       r1_Code, 
       p1_MerId, 
       p2_Order, 
       p3_Amt, 
       p4_FrpId, 
       p5_CardNo, 
       p6_confirmAmount, 
       p7_realAmount, 
       p8_cardStatus, 
       p9_MP, 
       pb_BalanceAmt, 
       pc_BalanceAct }, keyValue);
     if (!hmac.equals(newHmac)) {
       String errorMessage = "交易签名被篡改!";
       log.debug(errorMessage);
       throw new RuntimeException(errorMessage);
     }
   }
 
   public static String generationTestCallback(String p2_Order, String p3_Amt, String P4_verifyAmount, String p5_Pid, String p6_Pcat, String p7_Pdesc, String p8_Url, String pa_MP, String pa7_cardAmt, String pa8_cardNo, String pa9_cardPwd, String pd_FrpId, String pr_NeedResponse, String pz_userId, String pz1_userRegTime)
   {
     String callback = "";
     Map reqParams = new HashMap();
     reqParams.put("p0_Cmd", p0_Cmd);
     reqParams.put("p1_MerId", p1_MerId);
     reqParams.put("p2_Order", p2_Order);
     reqParams.put("p3_Amt", p3_Amt);
     reqParams.put("P4_verifyAmount", P4_verifyAmount);
     reqParams.put("p5_Pid", p5_Pid);
     reqParams.put("p6_Pcat", p6_Pcat);
     reqParams.put("p7_Pdesc", p7_Pdesc);
     reqParams.put("p8_Url", p8_Url);
     reqParams.put("pa_MP", pa_MP);
     reqParams.put("pa7_cardAmt", pa7_cardAmt);
     reqParams.put("pa8_cardNo", pa8_cardNo);
     reqParams.put("pa9_cardPwd", pa9_cardPwd);
     reqParams.put("pd_FrpId", pd_FrpId);
     reqParams.put("pr_NeedResponse", pr_NeedResponse);
     reqParams.put("pz_userId", pz_userId);
     reqParams.put("pz1_userRegTime", pz1_userRegTime);
     List responseStr = null;
     try
     {
       log.debug("Begin http communications,request params[" + reqParams + 
         "]");
       responseStr = HttpUtils.URLPost("http://tech.yeepay.com:8080/robot/generationCallback.action", reqParams);
       log.debug("End http communications.responseStr:" + responseStr);
     } catch (Exception e) {
       log.error(e.getMessage());
       throw new RuntimeException(e.getMessage());
     }
     if (responseStr.size() == 0) {
       log.error("no response.");
       throw new RuntimeException("no response.");
     }
     for (int t = 0; t < responseStr.size(); t++) {
       String currentResult = (String)responseStr.get(t);
       log.debug("responseStr[" + t + "]:" + currentResult);
       if ((currentResult != null) && (!currentResult.equals("")))
       {
         callback = (String)responseStr.get(t);
       }
     }
     return callback;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.yeepay.nonbankcard.NonBankcardService
 * JD-Core Version:    0.6.2
 */