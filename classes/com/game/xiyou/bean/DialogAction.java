 package com.game.xiyou.bean;
 
 public class DialogAction
 {
   private int dialogid;
   private String content;
   private int nextState;
   private String undoContent;
   private int shownpcname;
 
   public int getDialogid()
   {
     return this.dialogid;
   }
 
   public String getContent() {
     return this.content;
   }
 
   public int getNextState() {
     return this.nextState;
   }
 
   public String getUndoContent()
   {
     return this.undoContent;
   }
 
   public boolean isShownpcname() {
     if (this.shownpcname == 0) {
       return true;
     }
     return false;
   }
 
   public void setDialogid(int dialogid) {
     this.dialogid = dialogid;
   }
 
   public void setContent(String content) {
     this.content = content;
   }
 
   public void setNextState(int nextState) {
     this.nextState = nextState;
   }
 
   public void setUndoContent(String undoContent)
   {
     this.undoContent = undoContent;
   }
 
   public void setShownpcname(int shownpcname) {
     this.shownpcname = shownpcname;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.DialogAction
 * JD-Core Version:    0.6.2
 */