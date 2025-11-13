 package com.game.xiyou.bean;
 
 public class UserMission extends MissionBean
 {
   private int missionid;
   private int missionstate = 0;
   private int npc_id;
 
   public int getMissionid()
   {
     return this.missionid;
   }
 
   public int getMissionstate() {
     return this.missionstate;
   }
 
   public int getNpc_id() {
     return this.npc_id;
   }
 
   public void setMissionid(int missionid) {
     this.missionid = missionid;
   }
 
   public void setMissionstate(int missionstate) {
     this.missionstate = missionstate;
   }
 
   public void setNpc_id(int npc_id) {
     this.npc_id = npc_id;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.UserMission
 * JD-Core Version:    0.6.2
 */