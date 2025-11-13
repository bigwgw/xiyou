 package com.game.xiyou.sky_module;
 
 import java.util.HashMap;
 import java.util.Map;
 
 public class SkyFeedMsg_Bean
 {
   int level = 99;
 
   String formatBody = "";
 
   long skyid = 0L;
 
   Map<String, Object> map = new HashMap();
 
   String category = null;
 
   public String getCategory()
   {
     return this.category;
   }
 
   public void setCategory(String category) {
     this.category = category;
   }
 
   public String getFormatBody() {
     return this.formatBody;
   }
 
   public void setFormatBody(String formatBody) {
     this.formatBody = formatBody;
   }
 
   public int getLevel() {
     return this.level;
   }
 
   public void setLevel(int level) {
     this.level = level;
   }
 
   public Map<String, Object> getMap() {
     return this.map;
   }
 
   public void setMap(Map<String, Object> map) {
     this.map = map;
   }
 
   public long getSkyid() {
     return this.skyid;
   }
 
   public void setSkyid(long skyid) {
     this.skyid = skyid;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.SkyFeedMsg_Bean
 * JD-Core Version:    0.6.2
 */