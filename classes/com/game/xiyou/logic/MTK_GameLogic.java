 package com.game.xiyou.logic;
 
 import com.game.xiyou.db.GameDAO;
 import com.game.xiyou.db.MTK_GameDAO;
 import com.mag8.cache.engine.FluctuantCache;
 
 public class MTK_GameLogic
 {
   public static String create_caiquan_gold = "";
 
   private static String caiquan1 = "";
 
   public static void addChallenger(int user_id, int bet, int value)
   {
     synchronized (create_caiquan_gold) {
       if (TempLogic.getUserGold(user_id) > bet) {
         int ff = TempLogic.userAddGold(user_id, bet * -1, 18, 0, 0);
         if (ff > 0) {
           MTK_GameDAO.addChallenger(user_id, bet, value);
           String key = "getChallengerItem";
           FluctuantCache.getInstance().terminateCacheObject(key);
           String key1 = "getMyChallengerItem|" + user_id;
           FluctuantCache.getInstance().terminateCacheObject(key1);
         }
       }
     }
   }
 
   public static int selectChallengerCount(int type, int bet, int value, int roleId)
   {
     return MTK_GameDAO.selectChallengerCount(type, bet, value, roleId);
   }
 
   public static void addNpcChallenger(int user_id, int bet, int value)
   {
     MTK_GameDAO.addChallenger(user_id, bet, value);
     String key = "getChallengerItem";
     FluctuantCache.getInstance().terminateCacheObject(key);
     String key1 = "getMyChallengerItem|" + user_id;
     FluctuantCache.getInstance().terminateCacheObject(key1);
   }
 
   public static void AnswerChallenger(int Challenger_user_id, int Answer_user_id, int state, int bet, int bonus, int id, int c_value, int value)
   {
     synchronized (caiquan1) {
       String msg = "";
 
       int i = GameDAO.AnswerChallengerDAO(id, Answer_user_id, state);
       if (i > 0) {
         if (state == 1)
         {
           if (Challenger_user_id != 1000) {
             TempLogic.userAddGold(Challenger_user_id, bet + bonus, 18, 0, 0);
             GameDAO.insert_daxiao_record(Challenger_user_id, bet + bonus, 1);
           }
           TempLogic.userAddGold(Answer_user_id, bet * -1, 18, 0, 0);
           GameDAO.updateUserLog(Challenger_user_id, bonus, 1, 1);
           GameDAO.updateUserLog(Answer_user_id, bet, 2, -1);
           if (Challenger_user_id > 0) {
             AccomplishmentLogic.updateAccomplishment(Challenger_user_id, 29, 0, 1);
           }
           msg = RoleLogic.getRoleName(Answer_user_id) + "接受您的猜拳挑战,您出" + change(c_value) + ",对方出" + change(value) + ",您获胜,赚取" + bonus + "金";
         } else if (state == 2) {
           TempLogic.userAddGold(Answer_user_id, bonus, 18, 0, 0);
           GameDAO.insert_daxiao_record(Answer_user_id, bonus, 1);
           GameDAO.updateUserLog(Challenger_user_id, bet, 1, -1);
           GameDAO.updateUserLog(Answer_user_id, bonus, 2, 1);
           if (Answer_user_id > 0) {
             AccomplishmentLogic.updateAccomplishment(Answer_user_id, 29, 0, 1);
           }
           msg = RoleLogic.getRoleName(Answer_user_id) + "接受您的猜拳挑战,您出" + change(c_value) + ",对方出" + change(value) + ",您失败,输了" + bet + "金";
         } else if (state == 3)
         {
           if (Challenger_user_id != 1000) {
             TempLogic.userAddGold(Challenger_user_id, bet, 18, 0, 0);
           }
           GameDAO.updateUserLog(Challenger_user_id, 0, 1, 0);
           GameDAO.updateUserLog(Answer_user_id, 0, 2, 0);
           msg = RoleLogic.getRoleName(Answer_user_id) + "接受您的猜拳挑战,您出" + change(c_value) + ",对方出" + change(value) + ",平局";
         } else if (state == 4)
         {
           if (Challenger_user_id != 1000)
             TempLogic.userAddGold(Challenger_user_id, bet, 18, 0, 0);
         }
         else if (state == 5)
         {
           if (Challenger_user_id != 1000) {
             TempLogic.userAddGold(Challenger_user_id, bet, 18, 0, 0);
           }
         }
         ChatLogic.addPrivateChat(1000, "系统", Challenger_user_id, "", msg);
         GameDAO.updateChallengerState(Challenger_user_id, state, Answer_user_id);
         GameDAO.updateChallengerState(Challenger_user_id, state, Answer_user_id);
         String key = "getChallengerItem";
         FluctuantCache.getInstance().terminateCacheObject(key);
         String key1 = "getMyAnswerItem|" + Answer_user_id;
         FluctuantCache.getInstance().terminateCacheObject(key1);
 
         String key2 = "getMyChallengerItem|" + Challenger_user_id;
         FluctuantCache.getInstance().terminateCacheObject(key2);
       }
     }
   }
 
   public static String change(int value) { String str = "";
     if (value == 1)
       str = "石头";
     else if (value == 2)
       str = "剪刀";
     else if (value == 3) {
       str = "布";
     }
     return str;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.MTK_GameLogic
 * JD-Core Version:    0.6.2
 */