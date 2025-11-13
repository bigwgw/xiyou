 package com.game.xiyou.bean;
 
 import java.util.Enumeration;
 import java.util.Hashtable;
 
 public class MailBean
 {
   private int toid;
   private String content;
   private Hashtable attachments;
   private String tousername;
   private int fromid;
   private String fromusername;
   private int state;
   private String creation_date;
   private int id;
   private String count;
   private String touser;
 
   public MailBean()
   {
     this.attachments = new Hashtable();
   }
 
   public MailBean(String touser, String count, String content) {
     this.touser = touser;
     this.count = count;
     this.content = content;
     this.attachments = new Hashtable();
   }
 
   public int getToid()
   {
     return this.toid;
   }
 
   public String getContent() {
     return this.content;
   }
 
   public String getTousername() {
     return this.tousername;
   }
 
   public int getFromid() {
     return this.fromid;
   }
 
   public String getFromusername() {
     return this.fromusername;
   }
 
   public int getState() {
     return this.state;
   }
 
   public String getCreation_date() {
     return this.creation_date;
   }
 
   public int getId() {
     return this.id;
   }
 
   public int getAttachCount() {
     return this.attachments.size();
   }
 
   public Hashtable getAttachments() {
     return this.attachments;
   }
 
   public String getTouser() {
     return this.touser;
   }
 
   public Enumeration getAttachment() {
     return this.attachments.elements();
   }
 
   public void setToid(int toid) {
     this.toid = toid;
   }
 
   public void setContent(String content) {
     this.content = content;
   }
 
   public void setTousername(String tousername) {
     this.tousername = tousername;
   }
 
   public void setFromid(int fromid) {
     this.fromid = fromid;
   }
 
   public void setFromusername(String fromusername) {
     this.fromusername = fromusername;
   }
 
   public void setState(int state) {
     this.state = state;
   }
 
   public void setCreation_date(String creation_date) {
     this.creation_date = creation_date;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public void setTouser(String touser) {
     this.touser = touser;
   }
 
   public void deleteAttachment(int thingtype, int thingid) {
     String key = thingtype + "|" + thingid;
     this.attachments.remove(key);
   }
   public void cleareAttachment() {
     this.attachments.clear();
   }
 
   public int getAttachmentNum(Attachment attachment) {
     String key = attachment.getThingtype() + "|" + attachment.getThingid();
     if (this.attachments.containsKey(key)) {
       Attachment a = (Attachment)this.attachments.get(key);
       return a.getNum();
     }
     return 0;
   }
 
   public void addAttachment(Attachment attachment) {
     String key = attachment.getThingtype() + "|" + attachment.getThingid();
     if (this.attachments.containsKey(key)) {
       if (attachment.getThingtype() == 1) {
         Attachment a = (Attachment)this.attachments.get(key);
         if (a.getMoney() + attachment.getMoney() > 0) {
           a.setMoney(a.getMoney() + attachment.getMoney());
           a.setNum(a.getNum() + attachment.getNum());
         }
       }
     }
     else this.attachments.put(key, attachment);
   }
 
   public String getCount()
   {
     return this.count;
   }
 
   public void setCount(String count) {
     this.count = count;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.MailBean
 * JD-Core Version:    0.6.2
 */