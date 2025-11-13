 package com.game.xiyou.logic;
 
 import com.game.xiyou.db.PayYHJDAO;
 import java.util.Date;
 
 public class PayYHJ_Logic
 {
   public static final int HYJ_ID = 241;
 
   public static int add_User_PayYHJ(int user_id)
   {
     int r = PayYHJDAO.add_User_PayYHJ(user_id);
 
     if (r == 1)
     {
       if (Goods_Logic.getUserGoodsCount(user_id, 241) == 0)
       {
         Goods_Logic.userAddGoods(user_id, 241, 1, 6);
       }
     }
 
     return r;
   }
 
   public static int update_User_PayYHJ_State(int user_id, int state)
   {
     int r = PayYHJDAO.update_User_PayYHJ_State(user_id, state);
 
     return r;
   }
 
   public static boolean get_User_PayYHJ_State(int user_id)
   {
     return PayYHJDAO.getUserPayYHJ_State(user_id);
   }
 
   public static Date get_User_PayYHJ_LimitDate(int user_id)
   {
     return PayYHJDAO.get_User_PayYHJ_LimitDate(user_id);
   }
 
   public static Date get_User_PayYHJ_Last_3Day(int user_id)
   {
     return PayYHJDAO.get_User_PayYHJ_LimitDate(user_id);
   }
 
   public static boolean get_UserHasYHJ(int user_id)
   {
     return PayYHJDAO.get_UserHasYHJ(user_id);
   }
 
   public static boolean get_HasUseYHJLog(int user_id)
   {
     return PayYHJDAO.get_HasUseYHJLog(user_id);
   }
 
   public static int do_Use_PayYHJ(int user_id)
   {
     int r = PayYHJDAO.del_User_PayYHJ(user_id);
     Goods_Logic.userAddGoods(user_id, 241, -10, 2);
 
     PayYHJDAO.add_Use_PayYHJ_Log(user_id);
 
     return r;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.PayYHJ_Logic
 * JD-Core Version:    0.6.2
 */