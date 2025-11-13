 package com.game.xiyou.bean;
 
 import java.io.Serializable;
 
 public class FB_GM_MainBean
   implements Serializable
 {
   private static final long serialVersionUID = 1L;
   private int id;
   private int type;
   private String name;
   private int status;
   private int players_limit;
   private int time_limit;
   private int lvl;
   private String title;
   private int site_id;
   private int x;
   private int y;
 
   public int getId()
   {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
   public int getType() {
     return this.type;
   }
   public void setType(int type) {
     this.type = type;
   }
   public String getName() {
     return this.name;
   }
   public void setName(String name) {
     this.name = name;
   }
   public int getStatus() {
     return this.status;
   }
   public void setStatus(int status) {
     this.status = status;
   }
   public int getPlayers_limit() {
     return this.players_limit;
   }
   public void setPlayers_limit(int playersLimit) {
     this.players_limit = playersLimit;
   }
   public int getTime_limit() {
     return this.time_limit;
   }
   public void setTime_limit(int timeLimit) {
     this.time_limit = timeLimit;
   }
   public int getLvl() {
     return this.lvl;
   }
   public void setLvl(int lvl) {
     this.lvl = lvl;
   }
   public String getTitle() {
     return this.title;
   }
   public void setTitle(String title) {
     this.title = title;
   }
   public int getSite_id() {
     return this.site_id;
   }
   public void setSite_id(int siteId) {
     this.site_id = siteId;
   }
   public int getX() {
     return this.x;
   }
   public void setX(int x) {
     this.x = x;
   }
   public int getY() {
     return this.y;
   }
   public void setY(int y) {
     this.y = y;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.FB_GM_MainBean
 * JD-Core Version:    0.6.2
 */