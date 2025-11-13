 package com.yeepay.nonbankcard;
 
 import com.yeepay.Configuration_new;
 import com.yeepay.DigestUtil_new;
 import com.yeepay.HttpUtils_new;
 import java.util.HashMap;
 import java.util.Map;
 import net.sf.json.JSONObject;
 import org.apache.commons.logging.Log;
 import org.apache.commons.logging.LogFactory;
 
 public class NonBankcardService_new
 {
   private static String bizType = "PROFESSION";
   private static String merchantNo = Configuration_new.getInstance().getValue("merchantNo");
   private static String keyValue = Configuration_new.getInstance().getValue("keyValue");
   private static String annulCardReqURL = Configuration_new.getInstance().getValue("annulCardReqURL");
   private static String queryCardReqURL = Configuration_new.getInstance().getValue("queryCardReqURL");
 
   private static final Log log = LogFactory.getLog(NonBankcardService_new.class);
 
   public static NonBankcardPaymentResult_new pay(String merchantOrderNo, String requestAmount, String Url, String cardAmt, String cardNo, String cardPwd, String cardCode, String productName, String productType, String productDesc, String extInfo)
   {
     if ((cardNo == null) || (cardNo.equals("")) || (cardPwd == null) || (cardPwd.equals(""))) {
       log.error("cardNo or cardPwd is empty.");
       throw new RuntimeException("cardNo or cardPwd is empty.");
     }
 
     String hmac = "";
     hmac = DigestUtil_new.getHmac(new String[] { bizType, 
       merchantNo, 
       merchantOrderNo, 
       requestAmount, 
       Url, 
       cardAmt, 
       cardNo, 
       cardPwd, 
       cardCode, 
       productName, 
       productType, 
       productDesc, 
       extInfo }, keyValue);
     Map reqParams = new HashMap();
     reqParams.put("bizType", bizType);
     reqParams.put("merchantNo", merchantNo);
     reqParams.put("merchantOrderNo", merchantOrderNo);
     reqParams.put("requestAmount", requestAmount);
     reqParams.put("url", Url);
     reqParams.put("cardAmt", cardAmt);
     reqParams.put("cardNo", cardNo);
     reqParams.put("cardPwd", cardPwd);
     reqParams.put("cardCode", cardCode);
 
     reqParams.put("productName", productName);
     reqParams.put("productType", productType);
     reqParams.put("productDesc", productDesc);
     reqParams.put("extInfo", extInfo);
     reqParams.put("hmac", hmac);
     String responseStr = null;
     try
     {
       log.info("Begin http communications,request params[" + reqParams + 
         "]");
       responseStr = HttpUtils_new.URLPost(annulCardReqURL, reqParams);
       log.info("End http communications.responseStr:" + responseStr);
     } catch (Exception e) {
       log.info(e.getMessage());
       throw new RuntimeException(e.getMessage());
     }
     if ((responseStr == null) || ("".equals(responseStr))) {
       log.error("no response.");
       throw new RuntimeException("no response.");
     }
 
     NonBankcardPaymentResult_new rs = new NonBankcardPaymentResult_new();
 
     JSONObject resultJson = JSONObject.fromObject(responseStr);
     rs.setMessage(resultJson.get("message").toString());
     rs.setHmac(resultJson.get("hmac").toString());
     rs.setMerchantOrderNo(resultJson.get("merchantOrderNo").toString());
     rs.setBizType(resultJson.get("bizType").toString());
     rs.setCode(resultJson.get("code").toString());
 
     if (!rs.getCode().equals("000000")) {
       log.error("errorCode:" + rs.getCode() + ";errorMessage:" + 
         rs.getMessage());
       throw new RuntimeException("errorCode:" + rs.getCode() + 
         ";errorMessage:" + rs.getMessage());
     }
     String newHmac = "";
     newHmac = DigestUtil_new.getHmac(new String[] { rs.getBizType(), rs.getMerchantOrderNo(), rs.getCode(), rs.getMessage() }, keyValue);
 
     if (!newHmac.equals(rs.getHmac())) {
       log.error("交易签名被篡改");
       throw new RuntimeException("交易签名被篡改");
     }
     return rs;
   }
 
   public static void verifyCallback(String bizType, String result, String merchantNo, String merchantOrderNo, String successAmount, String cardCode, String noticeType, String extInfo, String cardNo, String cardStatus, String cardReturnInfo, String cardIsbalance, String cardBalance, String cardSuccessAmount, String hmac)
   {
     log.debug("Recv payment result:[bizType=" + bizType + 
       ";result=" + result + 
       ";merchantNo=" + merchantNo + 
       ";merchantOrderNo=" + merchantOrderNo + 
       ";successAmount=" + successAmount + 
       ";cardCode=" + cardCode + 
       ";noticeType=" + noticeType + 
       ";extInfo=" + extInfo + 
       ";cardNo=" + cardNo + 
       ";cardStatus=" + cardStatus + 
       ";cardReturnInfo=" + cardReturnInfo + 
       ";cardIsbalance=" + cardIsbalance + 
       ";cardBalance=" + cardBalance + 
       ";cardSuccessAmount=" + cardSuccessAmount + 
       ";hmac=" + hmac);
 
     String newHmac = DigestUtil_new.getHmac(new String[] { bizType, 
       result, 
       merchantNo, 
       merchantOrderNo, 
       successAmount, 
       cardCode, 
       noticeType, 
       extInfo, 
       cardNo, 
       cardStatus, 
       cardReturnInfo, 
       cardIsbalance, 
       cardBalance, 
       cardSuccessAmount }, keyValue);
     if (!hmac.equals(newHmac)) {
       String errorMessage = "交易签名被篡改!";
       log.debug(errorMessage);
       throw new RuntimeException(errorMessage);
     }
   }
 
   public static Map<String, String> queryByOrder(String merchantOrderNo)
   {
     Map reqParams = new HashMap();
     Map result = new HashMap();
     String queryHmac = DigestUtil_new.getHmac(new String[] { merchantNo, merchantOrderNo }, keyValue);
     reqParams.put("merchantOrderNo", merchantOrderNo);
     reqParams.put("merchantNo", merchantNo);
     reqParams.put("hmac", queryHmac);
     String responseStr = null;
     try
     {
       log.debug("Begin http communications,request params[" + reqParams + 
         "]");
       responseStr = HttpUtils_new.URLPost(queryCardReqURL, reqParams);
       log.debug("End http communications.responseStr:" + responseStr);
     } catch (Exception e) {
       log.error(e.getMessage());
       throw new RuntimeException(e.getMessage());
     }
 
     JSONObject resultJson = JSONObject.fromObject(responseStr);
     result.put("code", resultJson.get("code").toString());
     JSONObject json = resultJson.getJSONObject("data");
 
     if ((!json.isNullObject()) && ("000000".equals(resultJson.get("code").toString())))
     {
       result.put("bizType", json.getString("bizType").toString());
       result.put("result", json.getString("result").toString());
       result.put("merchantNo", json.getString("merchantNo").toString());
       result.put("merchantOrderNo", json.getString("merchantOrderNo").toString());
       result.put("successAmount", json.getString("successAmount").toString());
       result.put("cardCode", json.getString("cardCode").toString());
       result.put("noticeType", json.getString("noticeType").toString());
       result.put("extInfo", json.getString("extInfo").toString());
       result.put("cardNo", json.getString("cardNo").toString());
       result.put("cardStatus", json.getString("cardStatus").toString());
       result.put("cardReturnInfo", json.getString("cardReturnInfo").toString());
       result.put("cardIsbalance", json.getString("cardIsbalance").toString());
       result.put("cardBalance", json.getString("cardBalance").toString());
       result.put("cardSuccessAmount", json.getString("cardSuccessAmount").toString());
       String hmac = json.getString("hmac").toString();
       String newHmac = DigestUtil_new.getHmac(new String[] { json.getString("bizType").toString(), 
         json.getString("result").toString(), 
         json.getString("merchantNo").toString(), 
         json.getString("merchantOrderNo").toString(), 
         json.getString("successAmount").toString(), 
         json.getString("cardCode").toString(), 
         json.getString("noticeType").toString(), 
         json.getString("extInfo").toString(), 
         json.getString("cardNo").toString(), 
         json.getString("cardStatus").toString(), 
         json.getString("cardReturnInfo").toString(), 
         json.getString("cardIsbalance").toString(), 
         json.getString("cardBalance").toString(), 
         json.getString("cardSuccessAmount").toString() }, keyValue);
       if (!hmac.equals(newHmac)) {
         String errorMessage = "交易签名被篡改!";
         result.put("hmacError", errorMessage);
         log.debug(errorMessage);
         throw new RuntimeException(errorMessage);
       }
     }
 
     return result;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.yeepay.nonbankcard.NonBankcardService_new
 * JD-Core Version:    0.6.2
 */