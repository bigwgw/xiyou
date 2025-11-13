 package com.game.xiyou.bean;
 
 import java.util.Random;
 
 public class GameDaXiaoRnd
 {
   private int iRndNum;
   private int iDice1;
   private int iDice2;
   private int iDice3;
   private int iDaSum;
   private int iXiaoSum;
   private int iDanSum;
   private int iShuangSum;
   private int iBaoZiSum;
   private int iRndBonues;
   private boolean bRndEnd;
 
   public int getBaoZiSum()
   {
     return this.iBaoZiSum;
   }
 
   public int getDanSum() {
     return this.iDanSum;
   }
 
   public boolean isRndEnd() {
     return this.bRndEnd;
   }
 
   public void setRndEnd() {
     this.bRndEnd = true;
   }
 
   public int getShuangSum() {
     return this.iShuangSum;
   }
 
   public int getDaSum() {
     return this.iDaSum;
   }
 
   public int getXiaoSum() {
     return this.iXiaoSum;
   }
 
   public int getDice1() {
     return this.iDice1;
   }
 
   public int getDice2() {
     return this.iDice2;
   }
 
   public int getDice3() {
     return this.iDice3;
   }
 
   public int getRndNum() {
     return this.iRndNum;
   }
 
   public void setRndNum(int RndNum) {
     this.iRndNum = RndNum;
   }
 
   public int getRndBonues()
   {
     return this.iRndBonues;
   }
 
   public void setRndBonues(int bonues) {
     this.iRndBonues = bonues;
   }
 
   public void addRndBonues(int bonues)
   {
     this.iRndBonues += bonues;
   }
 
   public void addWagerSum(int type, int bet)
   {
     switch (type)
     {
     case 1:
       this.iXiaoSum += bet;
       break;
     case 2:
       this.iDaSum += bet;
       break;
     case 3:
       this.iDanSum += bet;
       break;
     case 4:
       this.iShuangSum += bet;
       break;
     case 5:
       this.iBaoZiSum += bet;
       break;
     }
   }
 
   public void dicing()
   {
     Random random = new Random();
 
     this.iDice1 = (random.nextInt(6) + 1);
     this.iDice2 = (random.nextInt(6) + 1);
     this.iDice3 = (random.nextInt(6) + 1);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.GameDaXiaoRnd
 * JD-Core Version:    0.6.2
 */