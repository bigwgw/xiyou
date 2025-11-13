 package com.game.xiyou.bean;
 
 import java.util.ArrayList;
 
 public class PrivateChat
 {
   private boolean hasNew;
   private ArrayList<ChatRecord> record;
   private int userid;
   private String name;
 
   public PrivateChat()
   {
     this.record = new ArrayList();
   }
 
   public boolean hasNew() {
     return this.hasNew;
   }
 
   public ArrayList<ChatRecord> getRecord() {
     return this.record;
   }
 
   public int getUserid() {
     return this.userid;
   }
 
   public String getName()
   {
     return this.name;
   }
 
   public void setHasNew(boolean hasNew) {
     this.hasNew = hasNew;
   }
 
   public void setUserid(int userid) {
     this.userid = userid;
   }
 
   public void setName(String name)
   {
     this.name = name;
   }
 
   public void add(ChatRecord chat, boolean isNew) {
     if (this.record.size() >= 10)
       try {
         this.record.remove(0);
       } catch (ArrayIndexOutOfBoundsException localArrayIndexOutOfBoundsException) {
       }
     this.hasNew = isNew;
     this.record.add(chat);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.PrivateChat
 * JD-Core Version:    0.6.2
 */