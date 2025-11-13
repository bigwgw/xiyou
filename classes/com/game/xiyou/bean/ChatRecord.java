 package com.game.xiyou.bean;
 
 public class ChatRecord
 {
   private String content;
   private String date;
   private int fuserid;
   private int tuserid;
   private String tname;
   private String fname;
   private long id;
   private long time;
   private int addtype;
   private int addid;
   private String descr = "";
 
   public String getDescr() {
     return this.descr;
   }
 
   public void setDescr(String descr) {
     this.descr = descr;
   }
 
   public long getTime() {
     return this.time;
   }
 
   public void setTime(long time) {
     this.time = time;
   }
 
   public ChatRecord(int fuserid, String fname, int tuserid, String tname, String content, String date, long time_m, int addtype, int addid, String descr) {
     this.fuserid = fuserid;
     this.fname = fname;
     this.tname = tname;
     this.tuserid = tuserid;
     this.content = content;
     this.date = date;
     this.time = time_m;
     this.addtype = addtype;
     this.addid = addid;
     this.descr = descr;
   }
 
   public ChatRecord(int fuserid, String fname, int tuserid, String tname, String content, String date, long time_m) {
     this.fuserid = fuserid;
     this.fname = fname;
     this.tname = tname;
     this.tuserid = tuserid;
     this.content = content;
     this.date = date;
     this.time = time_m;
   }
 
   public ChatRecord(int fuserid, String fname, int tuserid, String tname, String content, String date) {
     this.fuserid = fuserid;
     this.fname = fname;
     this.tname = tname;
     this.tuserid = tuserid;
     this.content = content;
     this.date = date;
     this.time = System.currentTimeMillis();
   }
 
   public String getContent() {
     return this.content.replace("*", "");
   }
 
   public String getDate() {
     return this.date;
   }
 
   public int getFuserid() {
     return this.fuserid;
   }
 
   public int getTuserid() {
     return this.tuserid;
   }
 
   public String getTname() {
     return this.tname;
   }
 
   public String getFname() {
     return this.fname;
   }
 
   public long getId() {
     return this.id;
   }
 
   public void setContent(String content) {
     this.content = content;
   }
 
   public void setDate(String date) {
     this.date = date;
   }
 
   public void setFuserid(int fuserid) {
     this.fuserid = fuserid;
   }
 
   public void setTuserid(int tuserid) {
     this.tuserid = tuserid;
   }
 
   public void setTname(String tname) {
     this.tname = tname;
   }
 
   public void setFname(String fname) {
     this.fname = fname;
   }
 
   public void setId(long id) {
     this.id = id;
   }
 
   public int getAddid() {
     return this.addid;
   }
 
   public void setAddid(int addid) {
     this.addid = addid;
   }
 
   public int getAddtype() {
     return this.addtype;
   }
 
   public void setAddtype(int addtype) {
     this.addtype = addtype;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.ChatRecord
 * JD-Core Version:    0.6.2
 */