 package com.game.xiyou.bean;
 
 public class SiteMissionDialog
 {
   private int mission_id;
   private int site_id;
   private int start_state;
   private int end_state;
   private int type;
   private String dialog;
 
   public int getType()
   {
     return this.type;
   }
   public void setType(int type) {
     this.type = type;
   }
 
   public String getDialog()
   {
     return this.dialog;
   }
   public void setDialog(String dialog) {
     this.dialog = dialog;
   }
   public int getEnd_state() {
     return this.end_state;
   }
   public void setEnd_state(int end_state) {
     this.end_state = end_state;
   }
   public int getMission_id() {
     return this.mission_id;
   }
   public void setMission_id(int mission_id) {
     this.mission_id = mission_id;
   }
   public int getSite_id() {
     return this.site_id;
   }
   public void setSite_id(int site_id) {
     this.site_id = site_id;
   }
   public int getStart_state() {
     return this.start_state;
   }
   public void setStart_state(int start_state) {
     this.start_state = start_state;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.SiteMissionDialog
 * JD-Core Version:    0.6.2
 */