 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class Jgdy2StageTimes
 {
   private int turn;
   private Date turn1Date;
   private Date turn2Date;
   private Date turn3Date;
   private int state;
 
   public void setTurn(int turn)
   {
     this.turn = turn;
   }
 
   public void setTurn1Date(Date turn1Date) {
     this.turn1Date = turn1Date;
   }
 
   public void setTurn2Date(Date turn2Date) {
     this.turn2Date = turn2Date;
   }
 
   public void setTurn3Date(Date turn3Date) {
     this.turn3Date = turn3Date;
   }
 
   public void setState(int state) {
     this.state = state;
   }
 
   public int getTurn() {
     return this.turn;
   }
 
   public Date getTurn1Date() {
     return this.turn1Date;
   }
 
   public Date getTurn2Date() {
     return this.turn2Date;
   }
 
   public Date getTurn3Date() {
     return this.turn3Date;
   }
 
   public int getState() {
     return this.state;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.Jgdy2StageTimes
 * JD-Core Version:    0.6.2
 */