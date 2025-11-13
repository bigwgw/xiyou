 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.bean.RequestDebugInfo;
 import java.io.PrintStream;
 import java.util.Enumeration;
 import java.util.Hashtable;
 import java.util.Random;
 
 public class RequestDebug
 {
   public static boolean OPEN = false;
   public static boolean REMOVE = true;
   public static Hashtable<String, RequestDebugInfo> c = new Hashtable();
 
   public static String getKey() {
     if (!OPEN) {
       return "";
     }
     return String.valueOf(System.currentTimeMillis()) + "_" + getRan(3);
   }
 
   private static String getRan(int len) {
     String charlist = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-_";
     Random rand = new Random();
     String str = new String();
     for (int i = 0; i < len; i++) {
       str = str + 
         charlist.charAt(rand.nextInt(charlist.length()));
     }
 
     return str;
   }
 
   public static void startRequest(String key, int actId, String req) {
     if (!OPEN) {
       return;
     }
     RequestDebugInfo d = new RequestDebugInfo();
     d.setActId(actId);
     d.setStartTime(System.currentTimeMillis());
     d.setReq(req);
     d.setPrint(false);
     d.setKey(key);
     c.put(key, d);
     Enumeration e = c.elements();
     while (e.hasMoreElements()) {
       RequestDebugInfo r = (RequestDebugInfo)e.nextElement();
       if ((r != null) && (!r.isPrint()) && (System.currentTimeMillis() - r.getStartTime() > 5000L)) {
         r.setPrint(true);
         System.out.println(r.getActId() + "  " + (System.currentTimeMillis() - r.getStartTime()) / 1000L + " sec.  req=" + r.getReq() + "   r_key=" + r.getKey());
       }
     }
   }
 
   public static void endRequest(String key) {
     if (!OPEN) {
       return;
     }
     if (REMOVE) {
       if (c.containsKey(key)) {
         RequestDebugInfo r = (RequestDebugInfo)c.get(key);
         if ((r != null) && (System.currentTimeMillis() - r.getStartTime() > 5000L)) {
           System.out.println(r.getActId() + " resp  " + (System.currentTimeMillis() - r.getStartTime()) / 1000L + " sec.  req=" + r.getReq() + "   r_key=" + r.getKey());
         }
         c.remove(key);
       }
     }
     else if (c.containsKey(key))
       ((RequestDebugInfo)c.get(key)).setEndTime(System.currentTimeMillis());
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestDebug
 * JD-Core Version:    0.6.2
 */