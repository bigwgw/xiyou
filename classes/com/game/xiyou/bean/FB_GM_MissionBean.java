 package com.game.xiyou.bean;
 
 import java.io.Serializable;
 
 public class FB_GM_MissionBean
   implements Serializable
 {
   private static final long serialVersionUID = 1L;
   private int id;
   private String name;
   private int type;
   private String descr;
   private int lvl;
 
   public int getId()
   {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
   public String getName() {
     return this.name;
   }
   public void setName(String name) {
     this.name = name;
   }
   public int getType() {
     return this.type;
   }
   public void setType(int type) {
     this.type = type;
   }
   public String getDescr() {
     return this.descr;
   }
   public void setDescr(String descr) {
     this.descr = descr;
   }
   public int getLvl() {
     return this.lvl;
   }
   public void setLvl(int lvl) {
     this.lvl = lvl;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.FB_GM_MissionBean
 * JD-Core Version:    0.6.2
 */