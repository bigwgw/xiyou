 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.GoodsTradeBean;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.HouseBean;
 import com.game.xiyou.bean.JinQuanBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.StoneBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.ArmingDAO;
 import com.game.xiyou.db.CortegeDAO;
 import com.game.xiyou.db.GoodsDAO;
 import com.game.xiyou.db.GoodsTradeDAO;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.manager.Session;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.Hashtable;
 
 public class GoodsTradeLogic
 {
   private static int RecB_Wait_state = 0;
   private static int RecA_Wait_state = 1;
   private static int Suc_state = 2;
 
   private static int A_CANCLE_state_B_disagree = 10;
   private static int A_CANCLE_state_B_agree = 11;
   private static int B_CANCLE_state_B_disagree = 12;
   private static int B_CANCLE_state_B_agree = 13;
   public static final int JQ_TRADE = 4;
   public static final int JQ_DELETE = 6;
   public static Hashtable attachments;
 
   public void addcache(GoodsTradeBean bean)
   {
     String key = bean.getSell_roleid() + "|" + bean.getBuy_roleid();
     if (attachments.containsKey(key)) {
       attachments.remove(key);
       attachments.put(key, bean);
     } else {
       attachments.put(key, bean);
     }
   }
 
   public static ArrayList<GoodsTradeBean> getnotfinishedtrade(int userid)
   {
     ArrayList list = null;
     list = GoodsTradeDAO.getnotfinishedtrade(userid);
 
     return list;
   }
 
   public static void clearnotfinishedtrade(int userid) {
     String key = "getnotfinishedtrade|" + userid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static ArrayList<GoodsTradeBean> getProposeTrade(int userid)
   {
     ArrayList list = getnotfinishedtrade(userid);
     ArrayList listtemp = new ArrayList();
     for (int i = 0; i < list.size(); i++)
     {
       if ((((GoodsTradeBean)list.get(i)).getSell_roleid().equals(String.valueOf(userid))) && (
         (((GoodsTradeBean)list.get(i)).getState() == 0) || (((GoodsTradeBean)list.get(i)).getState() == 1) || (((GoodsTradeBean)list.get(i)).getState() == 2))) {
         listtemp.add((GoodsTradeBean)list.get(i));
       }
 
     }
 
     return listtemp;
   }
 
   public static ArrayList<GoodsTradeBean> getReceivetrade(int userid) {
     ArrayList list = getnotfinishedtrade(userid);
     ArrayList listtemp = new ArrayList();
     for (int i = 0; i < list.size(); i++) {
       if ((((GoodsTradeBean)list.get(i)).getBuy_roleid().equals(String.valueOf(userid))) && ((((GoodsTradeBean)list.get(i)).getState() == 0) || (((GoodsTradeBean)list.get(i)).getState() == 1) || (((GoodsTradeBean)list.get(i)).getState() == 2))) {
         listtemp.add((GoodsTradeBean)list.get(i));
       }
     }
     return listtemp;
   }
 
   public static GoodsTradeBean gettradeinfo(int tradeid)
   {
     return GoodsTradeDAO.gettradeinfo(tradeid);
   }
 
   public static ArrayList<GoodsTradeBean> gettradehistory(int userid)
   {
     ArrayList list = null;
     String key = "gettradehistory|" + userid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = GoodsTradeDAO.gettradehistory(userid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static synchronized String trade_do(int userid, int thingid, int thingtype, String thingname, int thingnum, int silver, String content, int buyroleid)
   {
     if (buyroleid > 0) {
       if (userid != buyroleid) {
         if (content.equals(null)) content.equals("");
 
         if (thingtype == 1) {
           MyGoodsBean mgb = Goods_Logic.getMyGoods(userid, thingid);
           if ((mgb == null) || (mgb.getNum() < thingnum)) {
             return "你的" + thingname + "数量不够!";
           }
         }
         if (thingtype == 2) {
           Arming_Bean myarming = ArmingLogic.getArmingBeanByID(thingid, userid);
           if (myarming == null) {
             return "你没有" + thingname + "装备!";
           }
         }
         if (thingtype == 3) {
           CortegeBean bean = CortegeLogic.getMyCortege(userid, thingid);
           if ((bean == null) || (bean.getState() != 0)) {
             return "你没有" + thingname;
           }
         }
         if (thingtype == 5) {
           StoneBean stonebean = ArmingLogic.getStoneBeanByID(thingid, userid);
           if (stonebean == null) {
             return "你没有" + thingname;
           }
         }
         if ((silver > 0) && 
           (TempLogic.getUserMoney(userid) < silver)) {
           return "你的银两数量不够";
         }
 
         boolean f = false;
         boolean f1 = false;
         if (thingtype == 1) {
           MyGoodsBean mygoods = GoodsDAO.getMyGoods(userid, thingid);
           if ((mygoods != null) || (mygoods.getNum() >= thingnum)) {
             String jqMessage = isHanFengJinquan(userid, thingid, buyroleid);
             if (jqMessage != null) {
               return jqMessage;
             }
             if (Goods_Logic.userAddGoods(userid, thingid, -thingnum, 109) == 1)
             {
               f = true;
             }
             else return "物品扣除失败!"; 
           }
           else
           {
             return "没有此物品!";
           }
         }
         if (thingtype == 2) {
           Arming_Bean myarming = ArmingLogic.getArmingBeanByID(thingid, userid);
           if (myarming != null) {
             ArmingLogic.updateArmingUser(userid, 1000, thingid, thingtype);
             f = true;
           } else {
             return "装备扣除失败!";
           }
         }
         if (thingtype == 3) {
           if (CortegeLogic.updateCortegeRoleID(userid, 1000, thingid))
             f = true;
           else {
             return "仙宠扣除失败!";
           }
         }
         if (thingtype == 5) {
           StoneBean stonebean = ArmingLogic.getStoneBeanByID(thingid, userid);
           if (stonebean != null) {
             int d_r = ArmingDAO.delUserStone(userid, thingid);
             if (d_r == 1)
             {
               ArmingDAO.userAddStone(1000, thingid);
 
               ArmingDAO.save_stone_log(userid, thingid, stonebean.getLevel(), 25);
               ArmingLogic.clearUserStoneBufByUser(userid);
               ArmingLogic.clearUserStoneBufByUser(1000);
               f = true;
             } else {
               return "宝石扣除失败!";
             }
           } else {
             return "没有此宝石!";
           }
         }
         if (silver > 0) {
           if (TempLogic.userAddMoney(userid, -silver, 109, 0, 0) == 1)
             f = true;
           else {
             return "银两扣除失败!";
           }
         }
         if (f) {
           int id = GoodsTradeDAO.send_trade(userid, thingid, thingtype, thingname, thingnum, silver, content, buyroleid);
           if (id > 0) {
             GoodsTradeDAO.insert_trade_log(userid, id, 0);
             String text = User.loadUserRole(userid).getName() + "申请用" + thingname + "和你交换";
             UserHeadInfo.addHeadInfo_Type2(buyroleid, text, "查看", 4520, id, 1, 0, 0, 0);
           }
         }
         else
         {
           return "请确认交换的物品和银两";
         }
       } else {
         return "不能和自己发起交换";
       }
     }
     else return "收件人ID不能为空.";
 
     return "交换申请发送成功,等待对方确认";
   }
 
   public static String Receive_trade_do(int tradeid, int userid, int thingid, int thingtype, String thingname, int thingnum, int silver, int state, int sell_roleid)
   {
     if (thingtype == 1) {
       MyGoodsBean mgb = Goods_Logic.getMyGoods(userid, thingid);
       if ((mgb == null) || (mgb.getNum() < thingnum)) {
         return "你的" + thingname + "数量不够!";
       }
     }
     if (thingtype == 2) {
       Arming_Bean myarming = ArmingLogic.getArmingBeanByID(thingid, userid);
       if (myarming == null) {
         return "你没有" + thingname + "装备!";
       }
     }
     if (thingtype == 3) {
       CortegeBean bean = CortegeLogic.getMyCortege(userid, thingid);
       if ((bean == null) || (bean.getState() != 0)) {
         return "你没有" + thingname;
       }
     }
     if (thingtype == 5) {
       StoneBean stonebean = ArmingLogic.getStoneBeanByID(thingid, userid);
       if (stonebean == null) {
         return "你没有" + thingname;
       }
     }
     if ((silver > 0) && 
       (TempLogic.getUserMoney(userid) < silver)) {
       return "你的银两数量不够";
     }
 
     boolean f = false;
     if (thingtype == 1) {
       MyGoodsBean mygoods = Goods_Logic.getMyGoods(userid, thingid);
       if (mygoods != null) {
         String jqMessage = isHanFengJinquan(userid, thingid, sell_roleid);
         if (jqMessage != null) {
           return jqMessage;
         }
         if (Goods_Logic.userAddGoods(userid, thingid, -thingnum, 109) == 1)
         {
           f = true;
         }
       }
     }
     if (thingtype == 2) {
       Arming_Bean myarming = ArmingLogic.getArmingBeanByID(thingid, userid);
       if (myarming != null) {
         ArmingLogic.updateArmingUser(userid, 1000, thingid, thingtype);
         f = true;
       }
     }
     if ((thingtype == 3) && 
       (CortegeLogic.updateCortegeRoleID(userid, 1000, thingid))) {
       f = true;
     }
 
     if (thingtype == 5) {
       StoneBean stonebean = ArmingLogic.getStoneBeanByID(thingid, userid);
       if (stonebean != null) {
         int d_r = ArmingDAO.delUserStone(userid, thingid);
         if (d_r == 1)
         {
           ArmingDAO.userAddStone(1000, thingid);
 
           ArmingDAO.save_stone_log(userid, thingid, stonebean.getLevel(), 25);
           ArmingLogic.clearUserStoneBufByUser(userid);
           ArmingLogic.clearUserStoneBufByUser(1000);
           f = true;
         }
       }
     }
     if ((silver > 0) && 
       (TempLogic.userAddMoney(userid, -silver, 109, 0, 0) == 1)) {
       f = true;
     }
 
     if (f) {
       int rtn = GoodsTradeDAO.update_Recvive_trade(tradeid, state, thingid, thingtype, thingname, thingnum, silver);
       if (rtn > 0)
       {
         String text = User.loadUserRole(userid).getName() + "用" + thingname + "和您交换";
 
         UserHeadInfo.addHeadInfo_Type2(sell_roleid, text, "查看", 4509, 0, 0, 0, 0, 0);
       }
 
     }
     else
     {
       return "请确认交换的物品和银两";
     }
 
     return "订单已提交请等待对方确认";
   }
 
   public static int update_trade_state(int tradeid, int state)
   {
     return GoodsTradeDAO.update_trade_state(tradeid, state);
   }
 
   public static int system_dotrade()
   {
     ArrayList list = GoodsTradeDAO.get_success_trade();
     for (int i = 0; i < list.size(); i++) {
       try {
         GoodsTradeBean bean = (GoodsTradeBean)list.get(i);
 
         if (System.currentTimeMillis() - bean.getCreation_date().getTime() > 300000L)
         {
           HouseBean hb = InnLogic.getUserHouse(Integer.parseInt(bean.getSell_roleid()));
           String name = "童子";
           if (hb != null) {
             name = hb.getName();
           }
           if ((bean.getState() == 0) || (bean.getState() == 1)) {
             takeAttachment(Integer.parseInt(bean.getSell_roleid()), 
               bean.getSell_thing_id(), 
               bean.getSell_thing_num(), 
               bean.getSell_thing_type(), bean.getState());
             if (bean.getSell_silver() > 0) {
               TempLogic.userAddMoney(Integer.parseInt(bean.getSell_roleid()), bean.getSell_silver(), 111, 0, 0);
               ChatLogic.addSystemMessage(Integer.parseInt(bean.getSell_roleid()), "在规定时间内未完成交换,系统退回了您的" + (
                 bean.getSell_thing_num() > 0 ? bean.getSell_thing_num() + "个" : "") + (
                 bean.getSell_thing_type() == 3 ? "仙宠:" + bean.getSell_thing_name() : bean.getSell_thing_name()) + 
                 ",银两" + bean.getSell_silver() + (
                 (bean.getSell_thing_type() == 1) || (bean.getSell_thing_type() == 2) ? "如果您负重不足,请到" + name + "查收!" : ""));
             } else {
               ChatLogic.addSystemMessage(Integer.parseInt(bean.getSell_roleid()), "在规定时间内未完成交换,系统退回了您的" + (
                 bean.getSell_thing_num() > 0 ? bean.getSell_thing_num() + "个" : "") + (
                 bean.getSell_thing_type() == 3 ? "仙宠:" + bean.getSell_thing_name() : bean.getSell_thing_name()) + (
                 (bean.getSell_thing_type() == 1) || (bean.getSell_thing_type() == 2) ? "如果您负重不足，请到" + name + "查收!物品将直接返还到" + name + "处" : new StringBuilder("物品请到").append(name).append("处查收").toString()));
             }
 
             int buy_roleid = Integer.parseInt(bean.getBuy_roleid());
             int sell_roleid = Integer.parseInt(bean.getSell_roleid());
 
             back_user_jinquan(0, sell_roleid, bean.getSell_thing_id());
 
             back_user_jinquan(0, buy_roleid, bean.getBuy_thing_id());
             update_trade_state(bean.getId(), 20);
           }
           if (bean.getState() == 1) {
             takeAttachment(Integer.parseInt(bean.getBuy_roleid()), 
               bean.getBuy_thing_id(), 
               bean.getBuy_thing_num(), 
               bean.getBuy_thing_type(), bean.getState());
             if (bean.getBuy_silver() > 0) {
               TempLogic.userAddMoney(Integer.parseInt(bean.getBuy_roleid()), bean.getBuy_silver(), 111, 0, 0);
               ChatLogic.addSystemMessage(Integer.parseInt(bean.getBuy_roleid()), "在规定时间内未完成交换,系统退回了您的" + (
                 bean.getBuy_thing_num() > 0 ? bean.getBuy_thing_num() + "个" : "") + (
                 bean.getBuy_thing_type() == 3 ? "仙宠:" + bean.getBuy_thing_name() : bean.getBuy_thing_name()) + 
                 ",银两" + bean.getBuy_silver() + (
                 (bean.getSell_thing_type() == 1) || (bean.getSell_thing_type() == 2) ? "如果您负重不足,请到" + name + "查收!" : ""));
             } else {
               ChatLogic.addSystemMessage(Integer.parseInt(bean.getBuy_roleid()), "在规定时间内未完成交换,系统退回了你的" + (
                 bean.getBuy_thing_num() > 0 ? bean.getBuy_thing_num() + "个" : "") + (
                 bean.getBuy_thing_type() == 3 ? "仙宠:" + bean.getBuy_thing_name() : bean.getBuy_thing_name()) + (
                 (bean.getSell_thing_type() == 1) || (bean.getSell_thing_type() == 2) ? "如果您负重不足,请到" + name + "查收!物品装备将直接返还到" + name + "处" : new StringBuilder("物品请到").append(name).append("处查收").toString()));
             }
 
             int buy_roleid = Integer.parseInt(bean.getBuy_roleid());
             int sell_roleid = Integer.parseInt(bean.getSell_roleid());
 
             back_user_jinquan(0, sell_roleid, bean.getSell_thing_id());
 
             back_user_jinquan(0, buy_roleid, bean.getBuy_thing_id());
 
             update_trade_state(bean.getId(), 21);
           }
           if (bean.getState() == 2) {
             takeAttachment(Integer.parseInt(bean.getSell_roleid()), 
               bean.getBuy_thing_id(), 
               bean.getBuy_thing_num(), 
               bean.getBuy_thing_type(), bean.getState());
             if (bean.getBuy_silver() > 0) {
               TempLogic.userAddMoney(Integer.parseInt(bean.getSell_roleid()), bean.getBuy_silver(), 109, 0, 0);
               ChatLogic.addSystemMessage(Integer.parseInt(bean.getSell_roleid()), "您收到与" + 
                 User.loadUserRole(Integer.parseInt(bean.getBuy_roleid())).getName() + "交换的" + (bean.getBuy_thing_num() > 0 ? bean.getBuy_thing_num() + "个" : "") + (
                 bean.getBuy_thing_type() == 3 ? "仙宠:" + bean.getBuy_thing_name() : bean.getBuy_thing_name()) + 
                 "和补银" + bean.getBuy_silver() + "两" + (
                 (bean.getSell_thing_type() == 1) || (bean.getSell_thing_type() == 2) ? "如果您负重不足或正在战斗,请到" + name + "查收!" : ""));
             } else {
               ChatLogic.addSystemMessage(Integer.parseInt(bean.getSell_roleid()), "您收到与" + 
                 User.loadUserRole(Integer.parseInt(bean.getBuy_roleid())).getName() + "交换的" + (bean.getBuy_thing_num() > 0 ? bean.getBuy_thing_num() + "个" : "") + (
                 bean.getBuy_thing_type() == 3 ? "仙宠:" + bean.getBuy_thing_name() : bean.getBuy_thing_name()) + (
                 (bean.getSell_thing_type() == 1) || (bean.getSell_thing_type() == 2) ? "如果您负重不足或正在战斗,请到" + name + "查收!" : ""));
             }
 
             takeAttachment(Integer.parseInt(bean.getBuy_roleid()), 
               bean.getSell_thing_id(), 
               bean.getSell_thing_num(), 
               bean.getSell_thing_type(), bean.getState());
             if (bean.getSell_silver() > 0) {
               TempLogic.userAddMoney(Integer.parseInt(bean.getBuy_roleid()), bean.getSell_silver(), 109, 0, 0);
               ChatLogic.addSystemMessage(Integer.parseInt(bean.getBuy_roleid()), "您收到与" + 
                 User.loadUserRole(Integer.parseInt(bean.getSell_roleid())).getName() + "交换的" + (bean.getSell_thing_num() > 0 ? bean.getSell_thing_num() + "个" : "") + (
                 bean.getSell_thing_type() == 3 ? "仙宠:" + bean.getSell_thing_name() : bean.getSell_thing_name()) + 
                 "和补银" + bean.getSell_silver() + "两" + (
                 (bean.getSell_thing_type() == 1) || (bean.getSell_thing_type() == 2) ? "如果您负重不足或正在战斗,请到" + name + "查收!" : ""));
             }
             else {
               ChatLogic.addSystemMessage(Integer.parseInt(bean.getBuy_roleid()), "您收到与" + 
                 User.loadUserRole(Integer.parseInt(bean.getSell_roleid())).getName() + "交换的" + (bean.getSell_thing_num() > 0 ? bean.getSell_thing_num() + "个" : "") + (
                 bean.getSell_thing_type() == 3 ? "仙宠:" + bean.getSell_thing_name() : bean.getSell_thing_name()) + (
                 (bean.getSell_thing_type() == 1) || (bean.getSell_thing_type() == 2) ? "如果您负重不足或正在战斗,请到" + name + "查收!" : ""));
             }
 
             int buy_roleid = Integer.parseInt(bean.getBuy_roleid());
             int sell_roleid = Integer.parseInt(bean.getSell_roleid());
 
             back_user_jinquan(buy_roleid, sell_roleid, bean.getSell_thing_id());
 
             back_user_jinquan(sell_roleid, buy_roleid, bean.getBuy_thing_id());
 
             update_trade_state(bean.getId(), 22);
           }
         }
       } catch (Exception e) {
         e.printStackTrace();
       }
     }
 
     return 1;
   }
 
   public static String takeAttachment(int userid, int thingid, int thingnum, int thingtype, int state)
   {
     String message = null;
     int rtn = 0;
     int WeightSpace = User.loadUserRole(userid).getMaxWeight() - User.loadUserRole(userid).getWeight();
     if (thingtype == 1) {
       Goods_Bean gb = Goods_Logic.getGoodsInfo(thingid);
 
       if (WeightSpace >= gb.getWeight() * thingnum) {
         if (gb != null) {
           if ((state == 0) || (state == 1))
           {
             if (getJinQuanTypeByThingid(gb.getId()) > 0)
               Goods_Logic.userAddGoods(userid, thingid, thingnum, 109);
             else
               InnLogic.reBackMailToUserInn(userid, thingid, thingnum, 110);
           }
           else {
             String sid = "";
             try {
               sid = Session.getSession(userid).getSid();
             } catch (Exception e) {
               sid = "";
             }
             if ((!sid.equals("")) && (sid.length() > 0)) {
               if (User.isFight(sid)) {
                 if (getJinQuanTypeByThingid(gb.getId()) > 0)
                   Goods_Logic.userAddGoods(userid, thingid, thingnum, 109);
                 else
                   InnLogic.reBackMailToUserInn(userid, thingid, thingnum, 110);
               }
               else
                 rtn = Goods_Logic.userAddGoods(userid, thingid, thingnum, 109);
             }
             else {
               rtn = Goods_Logic.userAddGoods(userid, thingid, thingnum, 109);
             }
           }
         }
 
       }
       else if (gb != null) {
         if (getJinQuanTypeByThingid(gb.getId()) > 0)
           Goods_Logic.userAddGoods(userid, thingid, thingnum, 109);
         else {
           rtn = update_inn(userid, thingid, thingnum, thingtype);
         }
       }
     }
     else if (thingtype == 2) {
       Arming_Bean arming = ArmingLogic.getArmingBeanByID(thingid);
       if (arming != null)
         if (WeightSpace >= arming.getWeight() * thingnum) {
           if (arming != null)
             ArmingLogic.updateArmingUser(1000, userid, thingid, arming.getType());
         }
         else {
           ArmingLogic.updateArmingUser(1000, userid, thingid, arming.getType());
           rtn = update_inn(userid, thingid, thingnum, arming.getType());
         }
     }
     else if (thingtype == 3) {
       CortegeBean bean = CortegeLogic.getMyCortege(1000, thingid);
       if (bean != null) {
         CortegeLogic.updateCortegeRoleID(1000, userid, thingid);
         if (bean.getSort() < 5)
         {
           if ((bean.getSort() < 4) && (bean.getLvl() > 40))
           {
             CortegeDAO.updateCortegeZCD(thingid, 0);
           }
 
           CortegeDAO.updateCortegeMqd(thingid, SanGuoUtil.floatToint(bean.getMqd() * 0.9F));
         }
       }
     } else if (thingtype == 5) {
       StoneBean stonebean = ArmingLogic.getStoneBeanByID(thingid, 1000);
       if (stonebean != null) {
         ArmingDAO.delUserStone(1000, thingid);
         ArmingDAO.userAddStone(userid, thingid);
         ArmingLogic.clearUserStoneBufByUser(userid);
         ArmingLogic.clearUserStoneBufByUser(1000);
 
         ArmingDAO.save_stone_log(userid, thingid, stonebean.getLevel(), 27);
       }
 
     }
 
     return message;
   }
 
   public static int update_inn(int user_id, int goodsid, int count, int thingtype)
   {
     int ret = 0;
 
     if (thingtype == 1)
       ret = GoodsTradeDAO.updateInnUserGoods(user_id, goodsid, count, 1);
     else if (thingtype == 2)
     {
       ArmingLogic.SaveUserArming(user_id, goodsid);
     }
 
     if (ret == 102)
     {
       return ret;
     }
 
     return ret;
   }
 
   public static String isHanFengJinquan(int userid, int thingid, int buyroleid)
   {
     int type = getJinQuanTypeByThingid(thingid);
     if (type > 0) {
       try {
         if (User.getLvl(Session.getSession(userid).getSid()) < 30) {
           return "30级以上才能进行金券交易";
         }
         Session ses = Session.getSession(buyroleid);
         UserRole att = null;
         if (ses == null)
           att = RoleDAO.getUserRole(buyroleid);
         else {
           att = ses.getUserRole();
         }
         if (att == null) {
           return "没有该玩家";
         }
         if (att.getLvl() < 30) {
           return "对方没有达到30级,不能接收金券";
         }
         JinQuanBean jqBean = BankLogic.getJinQuanInfoByRoleId(userid, 4, type);
         if (jqBean != null) {
           if (jqBean.getId() < 0) {
             return "对不起,请稍后再试";
           }
           return "您有一张同类型的汉风券正在交易中，请稍候";
         }
 
         JinQuanBean bean = BankLogic.getJinQuanInfoByRoleId(userid, 0, type);
         if (bean == null) {
           return "已激活或上锁的金券不能交易";
         }
         if (bean.getId() < 0) {
           return "对不起,请稍后再试";
         }
         if (!BankLogic.updateJinQuanStatusByOrderId(bean.getOrderId(), bean.getCardnum(), 4, userid, type))
           return "系统繁忙,请稍候再试";
       }
       catch (Exception e) {
         return "系统繁忙,请稍候再试";
       }
     }
     return null;
   }
 
   public static int getJinQuanTypeByThingid(int thingid)
   {
     int type = 0;
     if (thingid == 427)
       type = 100;
     else if (thingid == 424)
       type = 10;
     else if (thingid == 425)
       type = 30;
     else if (thingid == 426) {
       type = 50;
     }
     return type;
   }
 
   public static int getJinQuanIDByRmb(int rmb)
   {
     int thingid = 0;
     if (rmb == 100)
       thingid = 427;
     else if (rmb == 10)
       thingid = 424;
     else if (rmb == 30)
       thingid = 425;
     else if (rmb == 50) {
       thingid = 426;
     }
     return thingid;
   }
 
   public static void back_user_jinquan(int buyRoleid, int sellRoleid, int thingid)
   {
     int type = getJinQuanTypeByThingid(thingid);
     if (type > 0) {
       JinQuanBean jqBean = BankLogic.getJinQuanInfoByRoleId(sellRoleid, 4, type);
       if (jqBean != null)
         BankLogic.addJinQuan(jqBean.getId(), sellRoleid, buyRoleid, 0);
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.GoodsTradeLogic
 * JD-Core Version:    0.6.2
 */