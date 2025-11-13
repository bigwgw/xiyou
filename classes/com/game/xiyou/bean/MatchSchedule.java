 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class MatchSchedule
 {
   private int match_id;
   private int times;
   private int round;
   private int state;
   private Date begin;
   private Date end;
   private int serverid;
   private long deviation;
   private int game_mode;
   private String serverurl;
   public static final int GAME_MODE_INDEPENDENT = 0;
   public static final int GAME_MODE_MIGRATION = 1;
 
   public String getServerurl()
   {
     return this.serverurl;
   }
 
   public void setServerurl(String serverurl) {
     this.serverurl = serverurl;
   }
 
   public int getId()
   {
     return this.match_id;
   }
 
   public void setId(int id)
   {
     this.match_id = id;
   }
 
   public int getTimes()
   {
     return this.times;
   }
 
   public void setTimes(int times)
   {
     this.times = times;
   }
 
   public int getRnd()
   {
     return this.round;
   }
 
   public void setRnd(int rnd)
   {
     this.round = rnd;
   }
 
   public int getState()
   {
     return this.state;
   }
 
   public void setState(int state)
   {
     this.state = state;
   }
 
   public Date getBegin()
   {
     return this.begin;
   }
 
   public void setBegin(Date begin)
   {
     this.begin = begin;
   }
 
   public Date getEnd()
   {
     return this.end;
   }
 
   public void setEnd(Date end)
   {
     this.end = end;
   }
 
   public int getServer()
   {
     return this.serverid;
   }
 
   public void setServer(int srvid)
   {
     this.serverid = srvid;
   }
 
   public long getDeviation()
   {
     return this.deviation;
   }
 
   public void setDeviation(long t)
   {
     this.deviation = t;
   }
 
   public int getGame_mode()
   {
     return this.game_mode;
   }
 
   public void setGame_mode(int gameMode)
   {
     this.game_mode = gameMode;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.MatchSchedule
 * JD-Core Version:    0.6.2
 */