 package com.game.xiyou.bean;
 
 import net.sf.json.JSONException;
 import net.sf.json.JSONObject;
 
 public class GameParam
 {
   public static int gameId = 33;
   public static int cpId = 6;
   public static String channelId = "2";
   public static int serverId = 853;
   public static String signKey;
 
   public static JSONObject packJsonStr()
   {
     JSONObject jObject = new JSONObject();
     try {
       jObject.put("cpId", Integer.valueOf(cpId));
       jObject.put("gameId", Integer.valueOf(gameId));
       jObject.put("channelId", channelId);
       jObject.put("serverId", Integer.valueOf(serverId));
     } catch (JSONException e) {
       e.printStackTrace();
     }
     return jObject;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.GameParam
 * JD-Core Version:    0.6.2
 */