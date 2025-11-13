 package com.game.xiyou.bean;
 
 public class FunctionNpcInfoSetting extends FunctionState
 {
   private int id;
   private String hdname;
   private String name;
   private String img;
   private String descr;
   private String time;
   private String subject;
   private String explain;
   private String page_explain;
 
   public int getId()
   {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
   public String getName() {
     if ((this.name == null) || (this.name.equals(""))) {
       this.name = "活动使者";
     }
     return this.name;
   }
   public void setName(String name) {
     this.name = name;
   }
   public String getImg() {
     if ((this.img == null) || (this.img.equals(""))) {
       this.img = "kefu.sgp";
     }
     return this.img;
   }
   public void setImg(String img) {
     this.img = img;
   }
   public String getDescr() {
     return this.descr;
   }
   public void setDescr(String descr) {
     this.descr = descr;
   }
   public String getTime() {
     return this.time;
   }
   public void setTime(String time) {
     this.time = time;
   }
   public String getSubject() {
     return this.subject;
   }
   public void setSubject(String subject) {
     this.subject = subject;
   }
   public String getExplain() {
     return this.explain;
   }
   public void setExplain(String explain) {
     this.explain = explain;
   }
   public String getHdname() {
     return this.hdname;
   }
   public void setHdname(String hdname) {
     this.hdname = hdname;
   }
   public String getPage_explain() {
     return this.page_explain;
   }
   public void setPage_explain(String pageExplain) {
     this.page_explain = pageExplain;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.FunctionNpcInfoSetting
 * JD-Core Version:    0.6.2
 */