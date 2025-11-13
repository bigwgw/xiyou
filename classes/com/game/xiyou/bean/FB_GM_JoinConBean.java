 package com.game.xiyou.bean;
 
 import java.io.Serializable;
 
 public class FB_GM_JoinConBean
   implements Serializable
 {
   private static final long serialVersionUID = 1L;
   private int id;
   private int fb_id;
   private int con_type;
   private int con_id;
   private String npc_name;
   private int npc_id;
   private int con_num;
   private int recover;
 
   public int getNpc_id()
   {
     return this.npc_id;
   }
   public void setNpc_id(int npcId) {
     this.npc_id = npcId;
   }
   public int getId() {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
   public int getFb_id() {
     return this.fb_id;
   }
   public void setFb_id(int fbId) {
     this.fb_id = fbId;
   }
   public int getCon_type() {
     return this.con_type;
   }
   public void setCon_type(int conType) {
     this.con_type = conType;
   }
   public int getCon_id() {
     return this.con_id;
   }
   public void setCon_id(int conId) {
     this.con_id = conId;
   }
   public int getCon_num() {
     return this.con_num;
   }
   public void setCon_num(int conNum) {
     this.con_num = conNum;
   }
   public int getRecover() {
     return this.recover;
   }
   public void setRecover(int recover) {
     this.recover = recover;
   }
   public void setNpc_name(String npc_name) {
     this.npc_name = npc_name;
   }
   public String getNpc_name() {
     return this.npc_name;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.FB_GM_JoinConBean
 * JD-Core Version:    0.6.2
 */