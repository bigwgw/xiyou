 package com.game.xiyou.bean;
 
 import java.util.ArrayList;
 
 public class BoutLogs
 {
   private int type;
   private String content;
   public static final int PRIVATE = 0;
   public static final int PUBLIC = 1;
   private int attId;
   private int recId;
   private String attName;
   private String recName;
   private int attObjectType;
   private int recObjectType;
   private String recMasterName;
   private String attMasterName;
   private int attMasterId;
   private int recMasterId;
   private int attobjectside;
   private int wood = 0;
   private int talent = 0;
   private String talent_name = "";
   private int attIndexID;
   private int recIndexID;
   private ArrayList<int[]> roleAttChang;
   private int act_type;
   private int act_att;
   private String act_att_name = "";
 
   public BoutLogs(String content, int type)
   {
     this.content = content;
     this.type = type;
   }
 
   public int getAttId()
   {
     return this.attId;
   }
 
   public String getAttName()
   {
     return this.attName;
   }
 
   public String getContent() {
     return this.content;
   }
 
   public int getType() {
     return this.type;
   }
 
   public int getRecId() {
     return this.recId;
   }
 
   public String getRecName() {
     return this.recName;
   }
 
   public int getAttObjectType() {
     return this.attObjectType;
   }
 
   public int getRecObjectType() {
     return this.recObjectType;
   }
 
   public String getRecMasterName() {
     return this.recMasterName;
   }
 
   public String getAttMasterName() {
     return this.attMasterName;
   }
 
   public int getAttMasterId() {
     return this.attMasterId;
   }
 
   public int getRecMasterId() {
     return this.recMasterId;
   }
 
   public void setAttId(int attId)
   {
     this.attId = attId;
   }
 
   public void setAttName(String attName)
   {
     this.attName = attName;
   }
 
   public void setContent(String content) {
     this.content = content;
   }
 
   public void setType(int type) {
     this.type = type;
   }
 
   public void setRecId(int recId) {
     this.recId = recId;
   }
 
   public void setRecName(String recName) {
     this.recName = recName;
   }
 
   public void setAttObjectType(int attObjectType) {
     this.attObjectType = attObjectType;
   }
 
   public void setRecObjectType(int recObjectType) {
     this.recObjectType = recObjectType;
   }
 
   public void setRecMasterName(String recMasterName) {
     this.recMasterName = recMasterName;
   }
 
   public void setAttMasterName(String attMasterName) {
     this.attMasterName = attMasterName;
   }
 
   public void setAttMasterId(int attMasterId) {
     this.attMasterId = attMasterId;
   }
 
   public void setRecMasterId(int recMasterId) {
     this.recMasterId = recMasterId;
   }
 
   public int getAct_att() {
     return this.act_att;
   }
 
   public void setAct_att(int act_att) {
     this.act_att = act_att;
   }
 
   public String getAct_att_name() {
     if (this.act_att_name == null) {
       this.act_att_name = "";
     }
     return this.act_att_name;
   }
 
   public void setAct_att_name(String act_att_name) {
     this.act_att_name = act_att_name;
   }
 
   public int getAct_type() {
     return this.act_type;
   }
 
   public void setAct_type(int act_type) {
     this.act_type = act_type;
   }
 
   public int getAttIndexID() {
     return this.attIndexID;
   }
 
   public void setAttIndexID(int attIndexID) {
     this.attIndexID = attIndexID;
   }
 
   public int getRecIndexID() {
     return this.recIndexID;
   }
 
   public void setRecIndexID(int recIndexID) {
     this.recIndexID = recIndexID;
   }
 
   public ArrayList<int[]> getRoleAttChang() {
     return this.roleAttChang;
   }
 
   public void setRoleAttChang(ArrayList<int[]> roleAttChang) {
     this.roleAttChang = roleAttChang;
   }
 
   public int getAttobjectside() {
     return this.attobjectside;
   }
 
   public void setAttobjectside(int attobjectside) {
     this.attobjectside = attobjectside;
   }
 
   public int getWood() {
     return this.wood;
   }
 
   public void setWood(int wood) {
     this.wood = wood;
   }
 
   public int getTalent() {
     return this.talent;
   }
 
   public void setTalent(int talent) {
     this.talent = talent;
   }
 
   public String getTalent_name() {
     return this.talent_name;
   }
 
   public void setTalent_name(String talentName) {
     this.talent_name = talentName;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.BoutLogs
 * JD-Core Version:    0.6.2
 */