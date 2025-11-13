 package com.game.xiyou.bean;
 
 public class DialogReply
 {
   private int dialog_id;
   private int missionid;
   private int replyid;
   private String content;
   private int nextState;
   private int npc_id = 0;
   private int act_id = 0;
   private int p1;
   private int p2;
   private int p3;
   private int p4;
   private int p5;
   private int state;
 
   public int getState()
   {
     return this.state;
   }
 
   public void setState(int state) {
     this.state = state;
   }
 
   public int getP1() {
     return this.p1;
   }
 
   public void setP1(int p1) {
     this.p1 = p1;
   }
 
   public int getP2() {
     return this.p2;
   }
 
   public void setP2(int p2) {
     this.p2 = p2;
   }
 
   public int getP3() {
     return this.p3;
   }
 
   public void setP3(int p3) {
     this.p3 = p3;
   }
 
   public int getP4() {
     return this.p4;
   }
 
   public void setP4(int p4) {
     this.p4 = p4;
   }
 
   public int getP5() {
     return this.p5;
   }
 
   public void setP5(int p5) {
     this.p5 = p5;
   }
 
   public int getAct_id() {
     return this.act_id;
   }
 
   public void setAct_id(int act_id) {
     this.act_id = act_id;
   }
 
   public int getReplyid() {
     return this.replyid;
   }
 
   public String getContent() {
     return this.content;
   }
 
   public int getNextState() {
     return this.nextState;
   }
 
   public void setReplyid(int replyid) {
     this.replyid = replyid;
   }
 
   public void setContent(String content) {
     this.content = content;
   }
 
   public void setNextState(int nextState) {
     this.nextState = nextState;
   }
 
   public int getMissionid() {
     return this.missionid;
   }
 
   public void setMissionid(int missionid) {
     this.missionid = missionid;
   }
 
   public int getNpc_id() {
     return this.npc_id;
   }
 
   public void setNpc_id(int npcId) {
     this.npc_id = npcId;
   }
 
   public int getDialog_id() {
     return this.dialog_id;
   }
 
   public void setDialog_id(int dialogId) {
     this.dialog_id = dialogId;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.DialogReply
 * JD-Core Version:    0.6.2
 */