 package com.game.xiyou;
 
 import java.io.PrintStream;
 import javax.crypto.Mac;
 import javax.crypto.spec.SecretKeySpec;
 import net.sf.json.JSONObject;
 
 public class MidasUtils
 {
   public static String getSig(JSONObject params)
   {
     String stringA = "";
     if (params.get("amt") != null)
       stringA = stringA + "amt=" + params.get("amt") + "&appid=" + params.get("appid");
     else {
       stringA = stringA + "appid=" + params.get("appid");
     }
     if (params.get("bill_no") != null) {
       stringA = stringA + "&bill_no=" + params.get("bill_no");
     }
     stringA = stringA + "&offer_id=" + params.get("offer_id") + "&openid=" + params.get("openid");
     stringA = stringA + "&pf=" + params.get("pf");
     if (params.get("present_counts") != null) {
       stringA = stringA + "&present_counts=" + params.get("present_counts");
     }
     stringA = stringA + "&ts=" + params.get("ts") + "&zone_id=1";
     String stringSignTemp = stringA + 
       SanGuoUtil.wxsgame_org_loc + 
       params.get("method") + 
       "&method=POST&secret=" + 
       params.get("secret");
     System.out.println("stringSignTemp:" + stringSignTemp);
 
     String sig = hmac_sha256(stringSignTemp, params.get("secret").toString());
     return sig;
   }
 
   public static String getMpSig(JSONObject params)
   {
     String stringA = "access_token=" + params.get("access_token");
     if (params.get("amt") != null) {
       stringA = stringA + "&amt=" + params.get("amt");
     }
     stringA = stringA + "&appid=" + params.get("appid");
     if (params.get("bill_no") != null) {
       stringA = stringA + "&bill_no=" + params.get("bill_no");
     }
     stringA = stringA + "&offer_id=" + params.get("offer_id") + "&openid=" + params.get("openid");
     stringA = stringA + "&pf=" + params.get("pf");
     if (params.get("present_counts") != null) {
       stringA = stringA + "&present_counts=" + params.get("present_counts");
     }
     stringA = stringA + "&sig=" + params.get("sig") + "&ts=" + params.get("ts") + "&zone_id=1";
 
     String stringSignTemp = stringA + 
       SanGuoUtil.wxsgame_org_loc + 
       params.get("method") + 
       "&method=POST&session_key=" + 
       params.get("session_key");
     System.out.println("stringSignTemp:" + stringSignTemp);
 
     String sig = hmac_sha256(stringSignTemp, params.get("session_key").toString());
     return sig;
   }
 
   public static JSONObject removeParams(JSONObject params)
   {
     params.remove("secret");
     params.remove("access_token");
     params.remove("session_key");
     params.remove("method");
     return params;
   }
 
   private static String hmac_sha256(String message, String secret)
   {
     String hash = "";
     try {
       Mac sha256_HMAC = Mac.getInstance("HmacSHA256");
       SecretKeySpec secret_key = new SecretKeySpec(secret.getBytes(), "HmacSHA256");
       sha256_HMAC.init(secret_key);
       byte[] bytes = sha256_HMAC.doFinal(message.getBytes());
       hash = byteArrayToHexString(bytes);
       System.out.println(hash);
     } catch (Exception e) {
       System.out.println("Error HmacSHA256 ===========" + e.getMessage());
     }
     return hash;
   }
 
   private static String byteArrayToHexString(byte[] b) {
     StringBuilder hs = new StringBuilder();
 
     for (int n = 0; (b != null) && (n < b.length); n++) {
       String stmp = Integer.toHexString(b[n] & 0xFF);
       if (stmp.length() == 1)
         hs.append('0');
       hs.append(stmp);
     }
     return hs.toString().toLowerCase();
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.MidasUtils
 * JD-Core Version:    0.6.2
 */