 package com.game.xiyou.bean;
 
 public class UserSetting
 {
   private int showimgmode;
   private int fightshowmode;
   private int showhelpmode = 1;
   private int menu_item1;
   private int menu_item2;
   private int menu_item3;
   private int recv_stranger_mess;
 
   public int getShowimgmode()
   {
     return this.showimgmode;
   }
 
   public int getFightshowmode() {
     return this.fightshowmode;
   }
 
   public int getMenu_item1() {
     return this.menu_item1;
   }
 
   public int getMenu_item2() {
     return this.menu_item2;
   }
 
   public int getMenu_item3() {
     return this.menu_item3;
   }
 
   public void setShowimgmode(int showimgmode) {
     this.showimgmode = showimgmode;
   }
 
   public void setFightshowmode(int fightshowmode) {
     this.fightshowmode = fightshowmode;
   }
 
   public void setMenu_item1(int menu_item1) {
     this.menu_item1 = menu_item1;
   }
 
   public void setMenu_item2(int menu_item2) {
     this.menu_item2 = menu_item2;
   }
 
   public void setMenu_item3(int menu_item3) {
     this.menu_item3 = menu_item3;
   }
 
   public int getShowhelpmode() {
     return this.showhelpmode;
   }
 
   public int getRecv_stranger_mess() {
     return this.recv_stranger_mess;
   }
 
   public void setShowhelpmode(int showhelpmode) {
     this.showhelpmode = showhelpmode;
   }
 
   public void setRecv_stranger_mess(int recv_stranger_mess) {
     this.recv_stranger_mess = recv_stranger_mess;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.UserSetting
 * JD-Core Version:    0.6.2
 */