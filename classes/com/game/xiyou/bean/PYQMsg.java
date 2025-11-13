 package com.game.xiyou.bean;
 
 public class PYQMsg
 {
   private long fromId;
   private long toId;
   private String fromName;
   private String toName;
   private int type;
   private int status;
   private String content;
   private String creationDate;
   private boolean is_new;
 
   public long getFromId()
   {
     return this.fromId;
   }
   public void setFromId(long fromId) {
     this.fromId = fromId;
   }
   public long getToId() {
     return this.toId;
   }
   public void setToId(long toId) {
     this.toId = toId;
   }
   public int getType() {
     return this.type;
   }
   public void setType(int type) {
     this.type = type;
   }
   public int getStatus() {
     return this.status;
   }
   public void setStatus(int status) {
     this.status = status;
   }
   public String getContent() {
     return this.content;
   }
   public void setContent(String content) {
     this.content = content;
   }
 
   public String getFromName() {
     return this.fromName;
   }
   public void setFromName(String fromName) {
     this.fromName = fromName;
   }
   public String getToName() {
     return this.toName;
   }
   public void setToName(String toName) {
     this.toName = toName;
   }
 
   public boolean isIs_new() {
     return this.is_new;
   }
   public void setIs_new(boolean isNew) {
     this.is_new = isNew;
   }
   public String getCreationDate() {
     return this.creationDate;
   }
   public void setCreationDate(String creationDate) {
     this.creationDate = creationDate;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.PYQMsg
 * JD-Core Version:    0.6.2
 */