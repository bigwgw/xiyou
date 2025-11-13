 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.PawnBean;
 import com.game.xiyou.bean.StoneBean;
 import com.game.xiyou.db.ArmingDAO;
 import com.game.xiyou.db.ArmingShopDAO;
 import com.game.xiyou.db.PawnshopDAO;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.sky_module.SkyFEED_Logic;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 
 public class PawnshopLogic
 {
   public static boolean check_User_Has_Pay_1000g(int role_id)
   {
     Boolean hasPay = Boolean.valueOf(false);
     String key = "SGcheck_User_Has_Pay_1000g|" + role_id;
     if ((hasPay = (Boolean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       hasPay = Boolean.valueOf(PawnshopDAO.check_User_Has_Pay_1000g(role_id));
       FluctuantCache.getInstance().putCacheObject(key, hasPay);
     }
 
     return hasPay.booleanValue();
   }
 
   public static ArrayList<PawnBean> getPawnList()
   {
     ArrayList list = null;
     String key = "SGgetPawnList";
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = PawnshopDAO.getPawnList();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static PawnBean getPawnBy_RoleID(int role_id)
   {
     PawnBean pawnB = null;
     String key = "SGgetPawnBy_RoleID|" + role_id;
     if ((pawnB = (PawnBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       pawnB = PawnshopDAO.getPawnBy_RoleID(role_id);
 
       if (pawnB == null)
       {
         pawnB = new PawnBean();
         pawnB.setState(-9);
       }
 
       FluctuantCache.getInstance().putCacheObject(key, pawnB);
     }
 
     if ((pawnB != null) && (pawnB.getState() == -9))
     {
       return null;
     }
 
     return pawnB;
   }
 
   public static int add_user_things(int role_id, PawnBean pawnB)
   {
     int r = -9;
     switch (pawnB.getThing_type()) {
     case 2:
       Arming_Bean myarming = ArmingLogic.getArmingBeanByID(pawnB.getThing_id());
       if (myarming != null) {
         r = ArmingShopDAO.add_User_Arming(pawnB.getThing_id(), role_id, myarming.getWeight());
         ArmingLogic.clearUserArmingsBuf(role_id);
       }
       break;
     case 3:
       CortegeBean bean = CortegeLogic.getMyCortege(1000, pawnB.getThing_id());
       if (bean != null) {
         r = CortegeLogic.updateCortegeRoleID(1000, role_id, pawnB.getThing_id(), 3) ? 1 : -9;
       }
       break;
     case 5:
       StoneBean stonebean = ArmingLogic.getStoneBeanByID(pawnB.getThing_id());
       if (stonebean != null)
       {
         r = ArmingDAO.userAddStone(role_id, pawnB.getThing_id());
         ArmingLogic.clearUserStoneBufByUser(role_id);
 
         ArmingDAO.save_stone_log(role_id, pawnB.getThing_id(), stonebean.getLevel(), 20);
       }
       break;
     case 4:
     }
     return r;
   }
 
   public static int delPawnThings(int role_id)
   {
     PawnBean pawnBean = getPawnBy_RoleID(role_id);
     if (pawnBean.getState() == 0)
     {
       int r = PawnshopDAO.delPawnThings(role_id);
       clearUserPawn(role_id);
 
       return r;
     }
 
     return -7;
   }
 
   public static int addNewPawnThing(int role_id, int thing_type, int thing_id, String name)
   {
     int r = PawnshopDAO.addNewPawnThing(role_id, thing_type, thing_id, name);
     PawnshopDAO.updatePawnState(role_id, 0);
     clearUserPawn(role_id);
     clearPawnList();
     return r;
   }
 
   public static PawnBean creatNewPawn(int role_id)
   {
     PawnshopDAO.creatNewPawn(role_id);
     clearUserPawn(role_id);
 
     return getPawnBy_RoleID(role_id);
   }
 
   public static int set_pawn_buy_user(int pawn_id, int buy_user_id)
   {
     int r = 0;
     r = PawnshopDAO.set_pawn_buy_user(pawn_id, buy_user_id);
 
     clearUserPawn(pawn_id);
 
     return r;
   }
 
   public static int do_jishou(int role_id, int gold)
   {
     PawnBean pawnBean = getPawnBy_RoleID(role_id);
     if (pawnBean.getState() == 0)
     {
       int r = PawnshopDAO.do_jishou(role_id, gold);
 
       clearUserPawn(role_id);
       clearPawnList();
 
       return r;
     }
 
     return -9;
   }
 
   public static int pawn_do_buy(PawnBean pawnBean, int buy_roleid)
   {
     int r = 0;
 
     if ((pawnBean != null) && ((buy_roleid == pawnBean.getBuy_roleid()) || (pawnBean.getBuy_roleid() == 0)))
     {
       r = PawnshopDAO.updatePawnState(pawnBean.getRole_id(), 2);
 
       if (r == 1)
       {
         r = PawnshopDAO.insert_pawn_bargain(buy_roleid, pawnBean);
       }
       clearUserPawn(pawnBean.getRole_id());
       clearPawnList();
 
       return r;
     }
 
     return -9;
   }
 
   public static int pawn_do_cancel(int role_id)
   {
     int r = 0;
     PawnBean pawnBean = getPawnBy_RoleID(role_id);
     if ((pawnBean != null) && (pawnBean.getState() == 1))
     {
       r = PawnshopDAO.do_pawn_cancel(role_id);
 
       if (r == 1)
       {
         add_user_things(role_id, pawnBean);
       }
 
       clearUserPawn(pawnBean.getRole_id());
       clearPawnList();
 
       return r;
     }
 
     return -9;
   }
 
   public static void check_pawn_timeout()
   {
     PawnshopDAO.check_pawn_timeout();
   }
 
   public static void auto_finish_bargain()
   {
     PawnshopDAO.auto_finish_bargain();
   }
 
   public static void finish_pawn_bargain(int pawn_id, int buy_user_id)
   {
     PawnBean pawnBean = getPawnBy_RoleID(pawn_id);
     if ((pawnBean != null) && (pawnBean.getState() == 2))
     {
       int r = 0;
 
       r = PawnshopDAO.do_pawn_B_cancel(pawn_id);
       if (r == 1)
       {
         r = PawnshopDAO.update_pawn_bargain_state(buy_user_id, pawnBean.getRole_id(), pawnBean.getThing_id(), 1);
         if (r == 1)
         {
           add_user_things(buy_user_id, pawnBean);
 
           TempLogic.userAddGold(pawnBean.getRole_id(), pawnBean.getGold() * 97 / 100, 65, 0, 0);
 
           String name_sell = TempLogic.getUserName(pawnBean.getRole_id());
           String name_buy = TempLogic.getUserName(buy_user_id);
 
           ChatLogic.addPrivateChat(1000, "系统", pawn_id, "", "您寄售的商品已被" + name_buy + "购买，" + pawnBean.getThing_name() + ",收取3%手续费" + pawnBean.getGold() * 97 / 100 + "金已到帐.");
           ChatLogic.addPrivateChat(1000, "系统", buy_user_id, "", "您从" + name_sell + "购买的寄售商品" + pawnBean.getThing_name() + "已完成交易,商品成功发放请查收.");
 
           if (SanGuoUtil.has_SEND_FEED)
           {
             long skyid = 0L;
             try {
               skyid = Long.parseLong(RoleDAO.getMerchantUserByRoleid(pawn_id));
             } catch (Exception e) {
               e.printStackTrace();
             }
             SkyFEED_Logic.addUserFeed(skyid, 4, "${fromSkyid}在${appName}'当铺'成功寄售了" + pawnBean.getThing_name() + "获得" + pawnBean.getGold() * 97 / 100 + "金");
           }
 
         }
 
         clearUserPawn(pawn_id);
         clearPawnList();
       }
     }
   }
 
   public static int del_Buy_user(int pawn_id)
   {
     int r = 0;
     r = PawnshopDAO.del_Buy_user(pawn_id);
 
     clearUserPawn(pawn_id);
 
     return r;
   }
 
   public static void clearUserPawn(int role_id)
   {
     String key = "";
 
     key = "SGgetPawnBy_RoleID|" + role_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearPawnList()
   {
     String key = "";
 
     key = "SGgetPawnList";
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.PawnshopLogic
 * JD-Core Version:    0.6.2
 */