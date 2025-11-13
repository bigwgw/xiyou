 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.skymobi.social.client.SkySocialClient;
 import java.util.Enumeration;
 import java.util.HashMap;
 import java.util.Hashtable;
 import java.util.Map;
 
 public class SkyFEED_Logic
 {
   public static Hashtable<Long, SkyFeedMsg_Bean> feed_infos = new Hashtable();
 
   public static void addUserFeed(long skyid, int lvl, String content)
   {
     if (!SanGuoUtil.has_SEND_FEED) return;
 
     Long key = new Long(skyid);
     boolean need_update = false;
     if (feed_infos.containsKey(key))
     {
       SkyFeedMsg_Bean bean = (SkyFeedMsg_Bean)feed_infos.get(key);
 
       if (lvl >= bean.getLevel())
       {
         need_update = true;
       }
     }
     else
     {
       need_update = true;
     }
 
     if (need_update)
     {
       Map map = new HashMap();
       map.put("fromSkyid", Long.valueOf(skyid));
 
       map.put("appName", "西游");
       map.put("appUrl", "http://w.51mrp.com/zx/xiyou?source=cacwap");
 
       SkyFeedMsg_Bean newbean = new SkyFeedMsg_Bean();
       newbean.setSkyid(skyid);
       newbean.setFormatBody(content);
       newbean.setMap(map);
       newbean.setCategory("hxsg");
 
       feed_infos.put(key, newbean);
     }
   }
 
   public static void createFeedActivity()
   {
     if ((SanGuoUtil.has_SEND_FEED) && (feed_infos != null) && (feed_infos.size() > 0))
     {
       Enumeration keys = feed_infos.keys();
       while (keys.hasMoreElements())
       {
         Long key = (Long)keys.nextElement();
 
         SkyFeedMsg_Bean bean = (SkyFeedMsg_Bean)feed_infos.get(key);
         try
         {
           SkySocialClient client = SkySocialClient.getClient(bean.getSkyid());
 
           client.createNormalActivity(bean.getSkyid(), bean.getCategory(), bean.getFormatBody(), bean.getMap());
         }
         catch (Exception e)
         {
           e.printStackTrace();
         }
 
         feed_infos.remove(key);
       }
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.SkyFEED_Logic
 * JD-Core Version:    0.6.2
 */