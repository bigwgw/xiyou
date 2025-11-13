 package com.game.xiyou.bean;
 
 import java.util.ArrayList;
 
 public class GameDaXiaoUser
 {
   private int roleId;
   private int hip;
   private int bonues;
   private int wageredRndCnt;
   private int lastWagerRndNum = -1;
   private static Object wagerListLock = new Object();
   private ArrayList<GameDaXiaoWager> wagerList = new ArrayList();
 
   public int getRoleId() {
     return this.roleId;
   }
 
   public void setRoleId(int roleId) {
     this.roleId = roleId;
   }
 
   public int getHip()
   {
     return this.hip;
   }
 
   public void setHip(int hip) {
     this.hip = hip;
   }
 
   public void addHip(int hip)
   {
     this.hip += hip;
   }
 
   public void decreaseHip(int hip)
   {
     if (this.hip < hip)
     {
       return;
     }
     this.hip -= hip;
   }
 
   public int getWageredRndCnt()
   {
     return this.wageredRndCnt;
   }
 
   public void addWager(GameDaXiaoWager wager)
   {
     if (wager.getRndNum() != this.lastWagerRndNum)
     {
       this.wageredRndCnt += 1;
       this.lastWagerRndNum = wager.getRndNum();
     }
 
     synchronized (wagerListLock)
     {
       this.wagerList.add(wager);
     }
   }
 
   public int getWagerListSize()
   {
     int size = 0;
     synchronized (wagerListLock)
     {
       size = this.wagerList.size();
     }
 
     return size;
   }
 
   public ArrayList<GameDaXiaoWager> getWagerList()
   {
     ArrayList rtnList = new ArrayList();
 
     synchronized (wagerListLock)
     {
       for (GameDaXiaoWager curWager : this.wagerList)
       {
         rtnList.add(0, curWager);
       }
     }
 
     return rtnList;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.GameDaXiaoUser
 * JD-Core Version:    0.6.2
 */