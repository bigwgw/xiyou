 package com.game.xiyou.logic;
 
 import com.game.xiyou.db.SanGuoDAO;
 
 public class MoneyLogic
 {
   public static int SYSTEM_NUM = 1000;
 
   public static int PAY_TRADE = 1;
   public static int BUY_GOODS_TRADE = 2;
   public static int SMS_PAY_TRADE = 3;
 
   public static int GOLD_MONEY = 1;
   public static int COPPER_MONEY = 2;
 
   public static boolean addTradeLog(int user_id, int opuserid, int tradetype, int moneytype, int money) {
     return SanGuoDAO.insertTradeLogs(user_id, opuserid, tradetype, moneytype, money);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.MoneyLogic
 * JD-Core Version:    0.6.2
 */