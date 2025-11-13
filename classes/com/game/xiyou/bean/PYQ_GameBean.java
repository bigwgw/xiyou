 package com.game.xiyou.bean;
 
 import java.util.ArrayList;
 
 public class PYQ_GameBean
 {
   private ArrayList<PYQ_GamePlayerInfo> list;
   private int state;
 
   public ArrayList<PYQ_GamePlayerInfo> getList()
   {
     return this.list;
   }
   public void setList(ArrayList<PYQ_GamePlayerInfo> list) {
     this.list = list;
   }
   public int getState() {
     return this.state;
   }
   public void setState(int state) {
     this.state = state;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.PYQ_GameBean
 * JD-Core Version:    0.6.2
 */