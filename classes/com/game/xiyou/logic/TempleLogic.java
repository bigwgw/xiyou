 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.db.SanGuoDAO;
 import com.game.xiyou.db.TempleDAO;
 import com.game.xiyou.manager.Session;
 import com.mag8.cache.engine.FluctuantCache;
 
 public class TempleLogic
 {
   public static byte[] jiingshuSyn = new byte[1];
 
   public static int getTempleMoneyByDis(int dis)
   {
     Integer money = null;
     String key = "SGgetTempleMoneyByDis|" + dis;
     if ((money = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       money = TempleDAO.getTempleMoneyByDis(dis);
       FluctuantCache.getInstance().putCacheObject(key, money);
     }
     return money.intValue();
   }
 
   public static int do_yz(int user, int dis, int pkF, int needMoney)
   {
     TempLogic.userAddMoney(user, -needMoney, 42, 0, 0);
 
     addTempleMoneyByDis(needMoney, dis);
 
     User.setRolePKFlag(user, pkF - 1);
 
     User.reloadUserRole(user);
 
     clearTempleMoneyBufByDis(dis);
     return 1;
   }
 
   public static void addTempleMoneyByDis(int money, int dis)
   {
     TempleDAO.addTempleMoneyByDis(money, dis);
   }
 
   public static void clearTempleMoneyBufByDis(int dis) {
     String key = "SGgetTempleMoneyByDis|" + dis;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static String do_buyjingshu(String sid, int roleid, int gid, int cid)
   {
     synchronized (jiingshuSyn) {
       Session ses = Session.getSessionBySid(sid);
       int count = 0;
       if (ses != null)
       {
         if (TempLogic.getUserGold(ses.getRoleid()) < 280) {
           return "您没有280金砖,无法求取仙丹.";
         }
 
         count = User.redistribution_without_goods(roleid, gid, sid, cid);
 
         TempLogic.userAddGold(roleid, -280, 6, gid, 1);
 
         SanGuoDAO.insertBuyJingShuLogs(ses.getRoleid(), gid);
 
         FluctuantCache.getInstance().terminateCacheObject("getPlayerAllCortege|" + roleid);
       }
       String str = "";
       String ss = "";
       if (gid == 242) {
         str = "塑身丹";
         ss = "体质";
       } else if (gid == 243) {
         str = "换血丹";
         ss = "慧根";
       } else if (gid == 244) {
         str = "重生丹";
         ss = "力量";
       } else if (gid == 245) {
         str = "转世丹";
         ss = "敏捷";
       }
       return "您供奉280金砖,成功洗出了" + ss + "点" + count + "点.";
     }
   }
 
   public static String do_buyfsf(String sid)
   {
     Session ses = Session.getSessionBySid(sid);
     Goods_Bean mgb = Goods_Logic.getGoodsInfo(78);
     if ((ses != null) && (mgb != null)) {
       if (User.getLvl(sid) < 30) {
         return "您要达到30级以上才能购买半价救命毫毛.";
       }
       if (SanGuoDAO.getPlayerTempleBuyGoodsTimes(ses.getRoleid(), mgb.getId()) >= 1) {
         return "您已经购买过半价救命毫毛!";
       }
       if (TempLogic.getUserGold(ses.getRoleid()) < mgb.getPrice() / 2) {
         return "您没有" + mgb.getPrice() / 2 + "金砖,无法购买半价救命毫毛.";
       }
       if (Goods_Logic.userAddGoods(ses.getRoleid(), mgb.getId(), 1, 1) == 1)
       {
         SanGuoDAO.insertTeampleBuyGoodsLogs(ses.getRoleid(), mgb.getId());
 
         TempLogic.userAddGold(ses.getRoleid(), 0 - mgb.getPrice() / 2, 6, 78, 1);
       }
       return "您成功购买了1个" + mgb.getName() + "花费了" + mgb.getPrice() / 2 + "个金砖";
     }
     return "出错";
   }
 
   public static String do_changejingshu(String sid, int gid, int cgid1, int cgid2) {
     Session ses = Session.getSessionBySid(sid);
     if (ses != null) {
       if (cgid1 == cgid2) {
         MyGoodsBean a = Goods_Logic.getMyGoods(ses.getRoleid(), cgid1);
         if ((a == null) || (a.getNum() < 2)) {
           return "对不起,你没有足够的经书用来兑换";
         }
         if (Goods_Logic.userAddGoods(ses.getRoleid(), gid, 1, 17) == 1)
           Goods_Logic.userAddGoods(ses.getRoleid(), cgid1, -2, 17);
       }
       else {
         MyGoodsBean a = Goods_Logic.getMyGoods(ses.getRoleid(), cgid1);
         MyGoodsBean b = Goods_Logic.getMyGoods(ses.getRoleid(), cgid2);
         if ((a == null) || (a.getNum() < 1) || (b == null) || (b.getNum() < 1)) {
           return "对不起,你没有足够的经书用来兑换.";
         }
         if (Goods_Logic.userAddGoods(ses.getRoleid(), gid, 1, 17) == 1) {
           Goods_Logic.userAddGoods(ses.getRoleid(), cgid1, -1, 17);
           Goods_Logic.userAddGoods(ses.getRoleid(), cgid2, -1, 17);
         }
       }
     }
     String str = "";
     if (gid == 242)
       str = "大藏经";
     else if (gid == 243)
       str = "洗髓经";
     else if (gid == 244)
       str = "金刚经";
     else if (gid == 245) {
       str = "易筋经";
     }
     return "成功兑换" + str + "一本.";
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.TempleLogic
 * JD-Core Version:    0.6.2
 */