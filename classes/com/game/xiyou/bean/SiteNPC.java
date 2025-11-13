 package com.game.xiyou.bean;
 
 import java.util.ArrayList;
 
 public class SiteNPC extends NPCBean
 {
   private int siteid;
   private int num;
   private int type_id;
   private int b_rand;
   private int e_rand;
   private ArrayList<NPCBean> xy = new ArrayList();
   private ArrayList<NPCBean> teamnpc = new ArrayList();
   private int rand;
   private int id;
   private int start_state;
   private int end_state;
   private int mission_id;
 
   public int getMission_id()
   {
     return this.mission_id;
   }
 
   public void setMission_id(int mission_id) {
     this.mission_id = mission_id;
   }
 
   public int getEnd_state() {
     return this.end_state;
   }
 
   public void setEnd_state(int end_state) {
     this.end_state = end_state;
   }
 
   public int getStart_state() {
     return this.start_state;
   }
 
   public void setStart_state(int start_state) {
     this.start_state = start_state;
   }
 
   public int getId()
   {
     return this.id;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public int getRand() {
     return this.rand;
   }
 
   public void setRand(int rand) {
     this.rand = rand;
   }
 
   public void setTeamnpc(ArrayList<NPCBean> teamnpc) {
     this.teamnpc = teamnpc;
   }
 
   public int getSiteid() {
     return this.siteid;
   }
 
   public int getNum() {
     return this.num;
   }
 
   public int getType_id() {
     return this.type_id;
   }
 
   public int getB_rand() {
     return this.b_rand;
   }
 
   public int getE_rand() {
     return this.e_rand;
   }
 
   public ArrayList<NPCBean> getXy() {
     return this.xy;
   }
 
   public ArrayList<NPCBean> getTeamnpc() {
     return this.teamnpc;
   }
 
   public void setSiteid(int siteid) {
     this.siteid = siteid;
   }
 
   public void setNum(int num) {
     this.num = num;
   }
 
   public void setType_id(int type_id) {
     this.type_id = type_id;
   }
 
   public void setB_rand(int b_rand) {
     this.b_rand = b_rand;
   }
 
   public void setE_rand(int e_rand) {
     this.e_rand = e_rand;
   }
 
   public void setXy(ArrayList xy) {
     this.xy = xy;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.SiteNPC
 * JD-Core Version:    0.6.2
 */