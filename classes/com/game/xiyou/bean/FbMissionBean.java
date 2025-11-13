 package com.game.xiyou.bean;
 
 public class FbMissionBean
 {
   private int fb_id;
   private int mission_id;
   private int case_id;
   private int npc_id;
   private int mission_state;
   private int role_id;
   private String mission_descr;
   private String mission_name;
 
   public String getMission_descr()
   {
     return this.mission_descr;
   }
   public void setMission_descr(String missionDescr) {
     this.mission_descr = missionDescr;
   }
   public String getMission_name() {
     return this.mission_name;
   }
   public void setMission_name(String missionName) {
     this.mission_name = missionName;
   }
   public int getFb_id() {
     return this.fb_id;
   }
   public void setFb_id(int fbId) {
     this.fb_id = fbId;
   }
   public int getMission_id() {
     return this.mission_id;
   }
   public void setMission_id(int missionId) {
     this.mission_id = missionId;
   }
   public int getCase_id() {
     return this.case_id;
   }
   public void setCase_id(int caseId) {
     this.case_id = caseId;
   }
   public int getNpc_id() {
     return this.npc_id;
   }
   public void setNpc_id(int npcId) {
     this.npc_id = npcId;
   }
   public int getMission_state() {
     return this.mission_state;
   }
   public void setMission_state(int missionState) {
     this.mission_state = missionState;
   }
   public int getRole_id() {
     return this.role_id;
   }
   public void setRole_id(int roleId) {
     this.role_id = roleId;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.FbMissionBean
 * JD-Core Version:    0.6.2
 */