 package com.game.xiyou;
 
 public class AllyProperties
 {
   public static String juu_key = getProperty("juu_key");
 
   public static String juu_gameid = getProperty("juu_gameid");
 
   public static String juu_serverid = getProperty("juu_serverid");
 
   public static String juu_id = getProperty("juu_id");
 
   public static String juu_online_interface = getProperty("juu_online_interface");
 
   public static String juu_bbs_url = getProperty("juu_bbs_url");
 
   public static String juu_logout_interface = getProperty("juu_logout_interface");
 
   public static String juu_recharge_url = getProperty("juu_recharge_url");
 
   public static String juu_sms_recharge_url = getProperty("juu_sms_recharge_url");
 
   public static String juu_returnback = getProperty("juu_returnback");
 
   public static String juu_bbs_fid = getProperty("juu_bbs_fid");
 
   public static String juu_topay_return_url = getProperty("juu_topay_return_url");
 
   public static String juu_sms_command = getProperty("juu_sms_command");
 
   public static String juu_sms_gameid = getProperty("juu_sms_gameid");
 
   public static String getProperty(String name) {
     String v = "";
     try {
       v = Configuration.getInstance().getValue(name);
     } catch (Exception localException) {
     }
     return v;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.AllyProperties
 * JD-Core Version:    0.6.2
 */