 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.LoanAccBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.LoanDAO;
 import com.mag8.cache.engine.FluctuantCache;
 
 public class LoanLogic
 {
   public static final int[] limit_credit = { 0, 0, 0, 0, 0, 3000, 4000, 5000, 6000, 7000, 8000, 8000, 8000, 8000 };
 
   private static String syn_jjz = "";
 
   public static LoanAccBean getUserLoanInfo(int role_id)
   {
     LoanAccBean laBean = null;
     String key = "SGgetUserLoanInfo|" + role_id;
     if ((laBean = (LoanAccBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       laBean = LoanDAO.getUserLoanInfo(role_id);
       FluctuantCache.getInstance().putCacheObject(key, laBean);
     }
 
     return laBean;
   }
 
   public static int do_LoanGold(int role_id, int loan_Gold)
   {
     synchronized (syn_jjz)
     {
       UserRole ur = TempLogic.getUserRoleBuf(role_id);
       if (ur.getLvl() < 50) return -6;
 
       if (!PawnshopLogic.check_User_Has_Pay_1000g(role_id)) return -7;
 
       if ((loan_Gold < 100) || (loan_Gold >= 10000))
       {
         return -5;
       }
 
       LoanAccBean laBean = getUserLoanInfo(role_id);
 
       if (laBean == null)
       {
         create_loan_acc(role_id);
         laBean = getUserLoanInfo(role_id);
 
         if (laBean == null) return -9;
 
       }
 
       if (laBean.getCredit() - laBean.getLoan_gold() > 0)
       {
         int sxf_gold = loan_Gold / 100;
 
         int r = LoanDAO.save_Loan_Log(role_id, loan_Gold + sxf_gold, 1);
         if (r == 1)
         {
           r = LoanDAO.do_LoanGold(role_id, loan_Gold + sxf_gold);
           if (r == 1)
           {
             TempLogic.userAddGold(role_id, loan_Gold, 70, 0, 0);
             clearUserLoan(role_id);
             return r;
           }
 
           return r;
         }
 
         return r;
       }
 
       return -8;
     }
   }
 
   public static int create_loan_acc(int role_id)
   {
     int r = LoanDAO.create_loan_acc(role_id);
     clearUserLoan(role_id);
     return r;
   }
 
   public static int do_repay(int role_id, int lvl)
   {
     LoanAccBean laBean = getUserLoanInfo(role_id);
     if (laBean == null)
     {
       return -9;
     }
 
     if (TempLogic.getUserGold(role_id) < laBean.getLoan_gold())
     {
       return -6;
     }
 
     int r = LoanDAO.save_Loan_Log(role_id, laBean.getLoan_gold(), 2);
     if (r == 1)
     {
       r = LoanDAO.do_RepayGold(role_id);
       if (r == 1)
       {
         TempLogic.userAddGold(role_id, -laBean.getLoan_gold(), 71, 0, 0);
 
         if (laBean.getDay() < 3)
         {
           if (limit_credit[(lvl / 10)] > laBean.getCredit())
           {
             LoanDAO.add_Credit(role_id, 10);
           }
           clearUserLoan(role_id);
           return 2;
         }
         clearUserLoan(role_id);
         return 1;
       }
 
       return r;
     }
 
     return r;
   }
 
   public static void clearUserLoan(int role_id)
   {
     String key = "";
 
     key = "SGgetUserLoanInfo|" + role_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.LoanLogic
 * JD-Core Version:    0.6.2
 */