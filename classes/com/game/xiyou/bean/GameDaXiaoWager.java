 package com.game.xiyou.bean;
 
 public class GameDaXiaoWager
 {
   private int roleId;
   private int rndNum;
   private int wager;
   private int bonues;
   private int type;
   private int result;
 
   public int getType()
   {
     return this.type;
   }
 
   public void setType(int type)
   {
     this.type = type;
   }
 
   public int getRndNum()
   {
     return this.rndNum;
   }
 
   public void setRndNum(int rndNum)
   {
     this.rndNum = rndNum;
   }
 
   public int getWager()
   {
     return this.wager;
   }
 
   public void setWager(int wager)
   {
     this.wager = wager;
   }
 
   public void addWager(int wager)
   {
     this.wager += wager;
   }
 
   public int getRoleId()
   {
     return this.roleId;
   }
 
   public void setRoleId(int roleId)
   {
     this.roleId = roleId;
   }
 
   public int getWagerBonues()
   {
     return this.bonues;
   }
 
   public int getWagerResult()
   {
     return this.result;
   }
 
   public void setWagerResult(int result)
   {
     this.result = result;
   }
 
   public int wagerSettle(int dice1, int dice2, int dice3)
   {
     if ((dice1 == dice2) && (dice2 == dice3))
     {
       if (5 == this.type)
       {
         this.bonues = (this.wager * 10);
         this.result = 2;
         return this.bonues;
       }
     }
     else
     {
       if (dice1 + dice2 + dice3 <= 10)
       {
         if (this.type == 1)
         {
           this.bonues = (this.wager * 2);
           this.result = 2;
           return this.bonues;
         }
 
       }
       else if (this.type == 2)
       {
         this.bonues = (this.wager * 2);
         this.result = 2;
         return this.bonues;
       }
 
       if ((dice1 + dice2 + dice3) % 2 != 0)
       {
         if (this.type == 3)
         {
           this.bonues = (this.wager * 2);
           this.result = 2;
           return this.bonues;
         }
 
       }
       else if (this.type == 4)
       {
         this.bonues = (this.wager * 2);
         this.result = 2;
         return this.bonues;
       }
     }
 
     this.bonues = 0;
     this.result = 1;
     return this.bonues;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.GameDaXiaoWager
 * JD-Core Version:    0.6.2
 */