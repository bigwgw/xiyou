 package com.game.xiyou.pay;
 
 import com.game.xiyou.HttpUtils;
 import com.game.xiyou.MD5;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.JinQuanBean;
 import com.game.xiyou.db.BankDAO;
 import com.game.xiyou.logic.BankLogic;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.GoodsTradeLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.sjgo5.wapportal.util.Tools;
 import java.io.PrintStream;
 
 public class JinQuanService
 {
   public static String JinQuanGetCardReqUrl = SanGuoUtil.getDZReqUrl();
   public static String JinQuanChargeReqUrl = SanGuoUtil.getDHReqUrl();
   public static String JinQuanMD5Key = "iadwefo89knqeli0wqe92";
   public static int merId = SanGuoUtil.getMerId();
   public static int NEED_GOLD = 10500;
   public static Object lock = new Object();
 
   public static String jinJuanDuiHuan(int userId, String sid)
   {
     try
     {
       if ((User.getLvl(sid) < 50) && (User.getRoleType(sid) < 10)) {
         return "50级以上才能打造金券";
       }
 
       long unixTime = System.currentTimeMillis() / 1000L;
       int subareaId = SanGuoUtil.SUBAREA_ID;
       if (TempLogic.getUserGold(userId) < NEED_GOLD) {
         return "对不起，您的金砖不足" + NEED_GOLD + "，不能打造金券";
       }
 
       String orderId = String.valueOf(Tools.getLong(PayUtil.getOrderId()));
       BankDAO.insertJinQuan(orderId, userId, "", 100);
       String str = merId + subareaId + userId + orderId + unixTime + JinQuanMD5Key;
       String md5String = MD5.MD5Encode(str);
       String postData = "merId=" + merId + "&subareaId=" + subareaId + "&userId=" + userId + "&orderId=" + orderId + "&unixTime=" + String.valueOf(unixTime) + "&md5String=" + md5String;
       String resp = "";
       try {
         resp = HttpUtils.URLPost(JinQuanGetCardReqUrl, postData);
       } catch (Exception e) {
         e.printStackTrace();
       }
       String systemMess = "";
       int respStatus = Tools.getInt(resp);
       switch (respStatus) {
       case 100:
         if (TempLogic.getUserGold(userId) >= NEED_GOLD)
         {
           int n = TempLogic.userAddGold(userId, -NEED_GOLD, 141, 0, 0);
           if (n == 1) {
             systemMess = "金券正在打造中，扣除了10500金砖，请稍候!";
           } else {
             respStatus = -1;
             systemMess = "系统繁忙，请稍等片刻再重新操作";
           }
         } else {
           systemMess = "对不起，您的金砖不足" + NEED_GOLD + "，不能打造金券";
         }
         break;
       case 1011:
         systemMess = "对不起，你提交请求过于频繁，请稍等片刻再继续操作";
         break;
       default:
         systemMess = "提交请求失败(错误码:" + resp + ")，请重新操作，如有问题请与客服联系";
       }
 
       if (respStatus > 0) {
         BankLogic.updateJinQuanStatusByOrderId(orderId, "", respStatus, userId, 100);
         ChatLogic.addSystemMessage(userId, systemMess);
       }
       return systemMess;
     } catch (Exception e) {
       e.printStackTrace();
     }
     return "兑换失败,请稍后再试";
   }
 
   public static String jinJuanDuiHuan_new(int userId, String sid, int rmb)
   {
     return "不能打造金券";
   }
 
   public static boolean jinQuanGetCardCallBack_new(String result)
   {
     synchronized (lock) {
       boolean r = false;
       String subareaId = SanGuoUtil.getCallBack("subareaId", result);
       String userId = SanGuoUtil.getCallBack("userId", result);
       String orderId = SanGuoUtil.getCallBack("orderId", result);
       String money = SanGuoUtil.getCallBack("money", result);
       String cardNum = SanGuoUtil.getCallBack("cardNum", result);
       String password = SanGuoUtil.getCallBack("password", result);
       String rmb = SanGuoUtil.getCallBack("rmb", result);
       try
       {
         JinQuanBean bean = BankDAO.getJinQuanInfoByOrderId(orderId);
         if (bean != null)
         {
           BankLogic.updateJinQuanStatus(orderId, cardNum, password, 0, Integer.valueOf(userId).intValue(), Integer.parseInt(rmb));
 
           int gid = GoodsTradeLogic.getJinQuanIDByRmb(Integer.valueOf(rmb).intValue());
           if (gid > 0) {
             Goods_Logic.userAddGoods(Integer.valueOf(userId).intValue(), gid, 1, 116);
             ChatLogic.addSystemMessage(Integer.valueOf(userId).intValue(), "恭喜您成功打造面额为" + money + "金砖的金券,请到钱庄查看金券详细信息");
             r = true;
           }
         } else {
           System.out.println("orderId=" + orderId + " 已处理 bean=" + bean);
         }
       }
       catch (Exception e) {
         e.printStackTrace();
       }
       return r;
     }
   }
 
   public static String jinQuanGetCardCallBack(int merId, int subareaId, int userId, String orderId, int money, String cardNum, String password, String md5String)
   {
     synchronized (lock) {
       String str = merId + subareaId + userId + orderId + money + cardNum + password + JinQuanMD5Key;
       String validate_string = MD5.MD5Encode(str);
       try {
         if ((md5String != null) && (md5String.equals(validate_string)))
         {
           JinQuanBean bean = BankDAO.getJinQuanInfoByOrderId(orderId);
           if ((bean != null) && (bean.getStatus() == 100))
           {
             Goods_Logic.userAddGoods(userId, 376, 1, 116);
 
             ChatLogic.addSystemMessage(userId, "恭喜您成功打造面额为" + money + "金砖的金券,请到钱庄查看金券详细信息");
           } else {
             System.out.println("orderId=" + orderId + " 已处理 bean=" + bean);
           }
         } else {
           System.out.println("验证失败");
         }
       } catch (Exception e) {
         e.printStackTrace();
       }
       return "success";
     }
   }
 
   public static String jinJuanCharge(int userId, String cardNum, String password)
   {
     try
     {
       if (!SanGuoUtil.JINQUAN) {
         return "对不起,暂时不能使用金券充值";
       }
       if (User.getLvl(Session.getSession(userId).getSid()) < 30) {
         return "30级以上才能使用金券进行充值";
       }
       if ((cardNum == null) || (cardNum.equals(""))) {
         return "请输入卡号";
       }
       if ((password == null) || (password.equals(""))) {
         return "请输入密码";
       }
       if (BankDAO.getUserJinQuanCount_DB(userId) >= 10) {
         return "您今天输入卡号密码失败次数已经达到10次,无法继续为您服务了";
       }
 
       String orderId = String.valueOf(Tools.getLong(PayUtil.getOrderId()));
       BankDAO.insertJinQuanChargeLogs(orderId, userId, "", cardNum, password);
       long unixTime = System.currentTimeMillis() / 1000L;
       int subareaId = SanGuoUtil.SUBAREA_ID;
       String privateField = "";
       String str = merId + subareaId + userId + orderId + cardNum + password + unixTime + privateField + JinQuanMD5Key;
       String md5String = MD5.MD5Encode(str);
       String postData = "merId=" + merId + "&subareaId=" + subareaId + "&userId=" + userId + "&orderId=" + orderId + "&cardNum=" + cardNum + "&password=" + password + "&privateField=" + 
         privateField + "&unixTime=" + String.valueOf(unixTime) + "&md5String=" + md5String;
       String resp = HttpUtils.URLPost(JinQuanChargeReqUrl, postData);
       int respStatus = Tools.getInt(resp);
       String systemMess = "";
       switch (respStatus) {
       case 100:
         systemMess = "已成功提交处理请求，系统将在2分钟内返回处理结果,请稍后!";
         break;
       case 1011:
         systemMess = "对不起，你提交请求过于频繁，请稍等片刻再继续操作";
         break;
       case 1016:
         systemMess = "对不起，你输入的卡号有误，请重新输入";
         break;
       case 1017:
         systemMess = "对不起，你输入的密码有误，请重新输入";
         break;
       default:
         systemMess = "提交请求失败(错误码:" + resp + ")，请重新操作，如有问题请与客服联系";
       }
 
       if (respStatus != 100) {
         BankDAO.addUserJinQuanCount_DB(userId);
       }
       BankDAO.insertMakeJinJuanLog(userId, "", orderId, cardNum, respStatus);
 
       BankDAO.updateJinQuanChargeStatus(orderId, Tools.getInt(resp));
       return systemMess;
     } catch (Exception e) {
       e.printStackTrace();
     }
     return "兑换失败,请稍后再试";
   }
 
   public static String jinJuanCharge_new(int userId, String cardNum, String password)
   {
     if ((SanGuoUtil.JINQUAN) || (FunctionSettingLogic.getHDStateFromMaster(SanGuoUtil.BANK_JINQUAN)))
       try {
         if (User.getLvl(Session.getSession(userId).getSid()) < 30) {
           return "30级以上才能使用金券进行充值";
         }
         if ((cardNum == null) || (cardNum.equals(""))) {
           return "请输入卡号";
         }
         if ((password == null) || (password.equals(""))) {
           return "请输入密码";
         }
         if (BankDAO.getUserJinQuanCount_DB(userId) >= 10) {
           return "您今天输入卡号密码失败次数已经达到10次,无法继续为您服务了";
         }
 
         int count = BankDAO.jinQuanOperateCount(userId, 3);
         if (count < 0) {
           return "充值失败，请重新再试";
         }
         if (count >= 5) {
           return "对不起,您使用的的金券数量已经到达上限,请您明天再来";
         }
 
         String orderId = String.valueOf(Tools.getLong(PayUtil.getOrderId()));
         BankDAO.insertJinQuanChargeLogs(orderId, userId, "", cardNum, password);
         long unixTime = System.currentTimeMillis() / 1000L;
         int subareaId = SanGuoUtil.SUBAREA_ID;
         String privateField = "";
         String str = merId + subareaId + userId + orderId + cardNum + password + unixTime + privateField + JinQuanMD5Key;
         String md5String = MD5.MD5Encode(str);
         String postData = "merId=" + merId + "&subareaId=" + subareaId + "&userId=" + userId + "&orderId=" + orderId + "&cardNum=" + cardNum + "&password=" + password + "&privateField=" + 
           privateField + "&unixTime=" + String.valueOf(unixTime) + "&md5String=" + md5String;
         String resp = HttpUtils.URLPost(JinQuanChargeReqUrl, postData);
         String payResult = "";
         String systemMess = "";
         if (resp != null)
         {
           payResult = SanGuoUtil.getCallBack("payResult", resp);
           if ((payResult != null) && (payResult.equals("1"))) {
             if (jinQuanChargeCallBack_new(resp))
               systemMess = "恭喜您兑换金砖成功!";
             else
               systemMess = "兑换金砖失败,您可联系客服了解详细情况";
           }
           else if ((payResult != null) && (payResult.equals("1066"))) {
             systemMess = "金券系统维护升级中，给您带来的不便敬请谅解！";
           } else {
             BankDAO.addUserJinQuanCount_DB(userId);
 
             BankDAO.insertMakeJinJuanLog(Integer.valueOf(userId).intValue(), "", orderId, cardNum, 1016);
 
             systemMess = "兑换金砖失败,请您确定该卡是否使用过后重新兑换";
           }
 
           BankDAO.updateJinQuanChargeStatus(orderId, Integer.valueOf(payResult).intValue());
         }
         return "兑换金砖失败,请您稍后再试";
       }
       catch (Exception e)
       {
         e.printStackTrace();
 
         return "兑换失败,请稍后再试";
       }
     return "对不起,暂时不能打造金券";
   }
 
   public static boolean jinQuanChargeCallBack_new(String resp)
   {
     synchronized (lock) {
       String payResult = SanGuoUtil.getCallBack("payResult", resp);
       String orderId = SanGuoUtil.getCallBack("orderId", resp);
       String userId = SanGuoUtil.getCallBack("userId", resp);
       String money = SanGuoUtil.getCallBack("money", resp);
       boolean r = false;
       try
       {
         if (payResult.equals("1"))
         {
           JinQuanBean bean = BankDAO.getJinQuanChargeLogsByOrderId(orderId);
           if ((bean != null) && (bean.getStatus() == 0)) {
             BankDAO.updateJinQuanChargeStatus(orderId, 1);
             try
             {
               JinQuanBean jinQuan = BankDAO.getJinQuanInfoByCardNum(bean.getCardnum());
               if (jinQuan != null)
                 BankLogic.updateJinQuanStatusByOrderId(jinQuan.getOrderId(), bean.getCardnum(), 3, Integer.valueOf(userId).intValue(), 100);
               else
                 BankDAO.insertMakeJinJuanLog(Integer.valueOf(userId).intValue(), "", orderId, bean.getCardnum(), 3);
             }
             catch (Exception e) {
               e.printStackTrace();
             }
 
             int n = TempLogic.userAddGold(Integer.valueOf(userId).intValue(), Integer.valueOf(money).intValue(), 141, 0, 0);
             if (n == 1) {
               r = true;
               ChatLogic.addSystemMessage(Integer.valueOf(userId).intValue(), "恭喜您，使用金券成功兑换" + money + "金砖");
             }
           } else {
             System.out.println("orderId=" + orderId + " 已处理");
           }
         }
         else {
           JinQuanBean bean = BankDAO.getJinQuanChargeLogsByOrderId(orderId);
           if (bean != null) {
             BankDAO.insertMakeJinJuanLog(Integer.valueOf(userId).intValue(), "", orderId, bean.getCardnum(), 1012);
           }
           ChatLogic.addSystemMessage(Integer.valueOf(userId).intValue(), "金券兑换失败，该金券已经被使用过");
         }
       } catch (Exception e) {
         e.printStackTrace();
       }
       return r;
     }
   }
 
   public static String jinQuanChargeCallBack(int merId, int subareaId, int userId, String orderId, int money, int payResult, String privateFiled, String md5String) {
     synchronized (lock) {
       if (privateFiled == null) {
         privateFiled = "";
       }
       String str = merId + subareaId + userId + orderId + money + payResult + privateFiled + JinQuanMD5Key;
       String validate_string = MD5.MD5Encode(str);
       try {
         if ((md5String != null) && (md5String.equals(validate_string))) {
           if (payResult == 1)
           {
             JinQuanBean bean = BankDAO.getJinQuanChargeLogsByOrderId(orderId);
             if ((bean != null) && (bean.getStatus() == 100)) {
               BankDAO.updateJinQuanChargeStatus(orderId, 1);
               JinQuanBean jinQuan = BankDAO.getJinQuanInfoByCardNum(bean.getCardnum());
               if ((jinQuan != null) && (jinQuan.getStatus() == 1))
               {
                 boolean a = BankLogic.updateJinQuanStatusByOrderId(jinQuan.getOrderId(), bean.getCardnum(), 3, userId, 100);
                 if (a)
                 {
                   PayDAO.insertPay(userId, 10000, 100, 10, 1, 0, 0, bean.getCardnum(), bean.getPassword());
 
                   int n = TempLogic.userAddGold(userId, money, 141, 0, 0);
 
                   Goods_Logic.userAddGoods(userId, 376, -1, 116);
                   ChatLogic.addSystemMessage(userId, "恭喜您，使用金券成功兑换" + money + "金砖");
                 }
               }
             } else {
               System.out.println("orderId=" + orderId + " 已处理");
             }
           } else {
             JinQuanBean bean = BankDAO.getJinQuanChargeLogsByOrderId(orderId);
             if (bean != null) {
               BankDAO.insertMakeJinJuanLog(userId, "", orderId, bean.getCardnum(), 1012);
             }
             ChatLogic.addSystemMessage(userId, "金券兑换失败，该金券已经被使用过");
           }
         }
         else System.out.println("验证失败"); 
       }
       catch (Exception e)
       {
         e.printStackTrace();
       }
       return "success";
     }
   }
 
   public static int addJinquanForKefu(int userId, int rmb)
   {
     try
     {
       if (merId == 0) {
         return 4;
       }
       long unixTime = System.currentTimeMillis() / 1000L;
       int subareaId = SanGuoUtil.SUBAREA_ID;
 
       String orderId = String.valueOf(Tools.getLong(PayUtil.getOrderId()));
       try {
         BankDAO.insertMakeJinJuanLog(userId, "", orderId, "", 5);
       } catch (Exception e) {
         e.printStackTrace();
       }
       BankDAO.insertJinQuan(orderId, userId, "", rmb);
       String str = merId + subareaId + userId + orderId + unixTime + rmb + JinQuanMD5Key;
       String md5String = MD5.MD5Encode(str);
       String postData = "merId=" + merId + "&subareaId=" + subareaId + "&userId=" + userId + "&orderId=" + orderId + "&unixTime=" + String.valueOf(unixTime) + "&rmb=" + rmb + "&md5String=" + md5String;
       String resp = "";
       try {
         resp = HttpUtils.URLPost(JinQuanGetCardReqUrl, postData);
       } catch (Exception e) {
         e.printStackTrace();
       }
       if (resp != null) {
         String reresult = SanGuoUtil.getCallBack("result", resp);
         if ((reresult != null) && (reresult.equals("1"))) {
           if (jinQuanGetCardCallBackForKefu(resp)) {
             return 2;
           }
           return 3;
         }
 
         if (Integer.valueOf(reresult).intValue() != 0) {
           BankLogic.updateJinQuanStatusByOrderId(orderId, "", Integer.valueOf(reresult).intValue(), userId, 100);
           return Integer.valueOf(reresult).intValue();
         }
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     return 3;
   }
 
   public static boolean jinQuanGetCardCallBackForKefu(String result)
   {
     synchronized (lock) {
       boolean r = false;
       String subareaId = SanGuoUtil.getCallBack("subareaId", result);
       String userId = SanGuoUtil.getCallBack("userId", result);
       String orderId = SanGuoUtil.getCallBack("orderId", result);
       String money = SanGuoUtil.getCallBack("money", result);
       String cardNum = SanGuoUtil.getCallBack("cardNum", result);
       String password = SanGuoUtil.getCallBack("password", result);
       String rmb = SanGuoUtil.getCallBack("rmb", result);
       try
       {
         JinQuanBean bean = BankDAO.getJinQuanInfoByOrderId(orderId);
         if (bean != null)
         {
           BankLogic.updateJinQuanStatus(orderId, cardNum, password, 0, Integer.valueOf(userId).intValue(), Integer.parseInt(rmb));
 
           int gid = GoodsTradeLogic.getJinQuanIDByRmb(Integer.parseInt(rmb));
           if (gid > 0) {
             Goods_Logic.userAddGoods(Integer.valueOf(userId).intValue(), gid, 1, 99);
             ChatLogic.addSystemMessage(Integer.valueOf(userId).intValue(), "已为您添加" + money + "金砖的金券,请到钱庄查看金券详细信息");
             r = true;
           }
         } else {
           System.out.println("orderId=" + orderId + " 已处理 bean=" + bean);
         }
       }
       catch (Exception e) {
         e.printStackTrace();
       }
       return r;
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.pay.JinQuanService
 * JD-Core Version:    0.6.2
 */