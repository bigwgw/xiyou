 package com.game.xiyou.bean;
 
 import java.util.ArrayList;
 
 public class NpcDialog
 {
   private int id;
   private int missionId;
   private int start_state;
   private int end_state;
   ArrayList<DialogReply> dialogReply;
   private String content;
   private String descr;
   private boolean fightNpc;
   private boolean shownpcname;
   private int next_state_id;
   private String state_finish_message;
   private int dialogstate;
   public static int FINISH_DIALOG = 1;
   public static int NEXT_STATE = 2;
   private int npcid;
   private int isShowDialog;
   private int dialogNextOrReply;
   private String paohuanDialog;
   private int fly_type_in;
   private int fly_type_out;
   private int fly_id;
   private boolean fly_in;
   private boolean fly_out;
 
   public boolean isFly_in()
   {
     return this.fly_in;
   }
 
   public void setFly_in(boolean fly_in) {
     this.fly_in = fly_in;
   }
 
   public boolean isFly_out() {
     return this.fly_out;
   }
 
   public void setFly_out(boolean fly_out) {
     this.fly_out = fly_out;
   }
 
   public int getFly_id() {
     return this.fly_id;
   }
 
   public void setFly_id(int fly_id) {
     this.fly_id = fly_id;
   }
 
   public int getFly_type_in() {
     return this.fly_type_in;
   }
 
   public void setFly_type_in(int fly_type_in) {
     this.fly_type_in = fly_type_in;
   }
 
   public int getFly_type_out() {
     return this.fly_type_out;
   }
 
   public void setFly_type_out(int fly_type_out) {
     this.fly_type_out = fly_type_out;
   }
 
   public int getNextState() {
     return this.isShowDialog | this.dialogNextOrReply;
   }
 
   public int getId() {
     return this.id;
   }
 
   public int getMissionId() {
     return this.missionId;
   }
 
   public int getStart_state() {
     return this.start_state;
   }
 
   public int getEnd_state() {
     return this.end_state;
   }
 
   public ArrayList<DialogReply> getDialogReply() {
     return this.dialogReply;
   }
 
   public String getContent() {
     return this.content;
   }
 
   public String getDescr() {
     return this.descr;
   }
 
   public boolean isFightNpc() {
     return this.fightNpc;
   }
 
   public boolean isShownpcname() {
     return this.shownpcname;
   }
 
   public int getNext_state_id() {
     return this.next_state_id;
   }
 
   public String getState_finish_message() {
     return this.state_finish_message;
   }
 
   public int getDialogstate() {
     return this.dialogstate;
   }
 
   public int getNpcid() {
     return this.npcid;
   }
 
   public String getPaohuanDialog() {
     return this.paohuanDialog;
   }
 
   public int getDialogNextOrReply() {
     return this.dialogNextOrReply;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public void setMissionId(int missionId) {
     this.missionId = missionId;
   }
 
   public void setStart_state(int start_state) {
     this.start_state = start_state;
   }
 
   public void setEnd_state(int end_state) {
     this.end_state = end_state;
   }
 
   public void setDialogReply(ArrayList dialogReply) {
     this.dialogReply = dialogReply;
   }
 
   public void setDescr(String descr) {
     this.descr = descr;
   }
 
   public void setFightNpc(boolean fightNpc) {
     this.fightNpc = fightNpc;
   }
 
   public void setShownpcname(boolean shownpcname) {
     this.shownpcname = shownpcname;
   }
 
   public void setNext_state_id(int next_state_id) {
     this.next_state_id = next_state_id;
   }
 
   public void setState_finish_message(String state_finish_message) {
     this.state_finish_message = state_finish_message;
   }
 
   public void setDialogstate(int dialogstate) {
     this.dialogstate = dialogstate;
   }
 
   public void setNpcid(int npcid) {
     this.npcid = npcid;
   }
 
   public void setIsShowDialog(int isShowDialog) {
     this.isShowDialog = isShowDialog;
   }
 
   public void setDialogNextOrReply(int dialogNextOrReply) {
     this.dialogNextOrReply = dialogNextOrReply;
   }
 
   public void setPaohuanDialog(String paohuanDialog) {
     this.paohuanDialog = paohuanDialog;
   }
 
   public void appendContent(String content) {
     if (this.content == null)
       this.content = content;
     else
       this.content += content;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.NpcDialog
 * JD-Core Version:    0.6.2
 */