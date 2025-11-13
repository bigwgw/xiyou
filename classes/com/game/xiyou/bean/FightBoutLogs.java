 package com.game.xiyou.bean;
 
 import java.util.ArrayList;
 
 public class FightBoutLogs
 {
   private ArrayList<BoutLogs> content;
   private int bout;
 
   public FightBoutLogs(int bout)
   {
     this.bout = bout;
     this.content = new ArrayList();
   }
 
   public ArrayList getContent() {
     return this.content;
   }
 
   public int getBout() {
     return this.bout;
   }
 
   public void appContent(BoutLogs log) {
     this.content.add(log);
   }
 
   public void setBout(int bout) {
     this.bout = bout;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.FightBoutLogs
 * JD-Core Version:    0.6.2
 */