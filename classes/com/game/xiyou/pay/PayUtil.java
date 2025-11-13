 package com.game.xiyou.pay;
 
 import com.game.xiyou.MD5;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.ChatRecord;
 import com.game.xiyou.bean.Pay19Bean;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.logic.BankLogic;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.HDLogic;
 import com.game.xiyou.logic.Mine_Logic;
 import com.game.xiyou.logic.MoneyLogic;
 import com.game.xiyou.logic.PayYHJ_Logic;
 import com.game.xiyou.logic.SchoolLogic;
 import com.game.xiyou.logic.SiteLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.VipLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.manager.TaskThread;
 import com.game.xiyou.pay.bean.PayDetail;
 import com.game.xiyou.sky_module.RequestDirectPay;
 import com.game.xiyou.sky_module.RequestHD;
 import com.game.xiyou.sky_module.SanguoRequest;
 import com.game.xiyou.sky_module.SanguoResponse;
 import com.game.xiyou.sky_module.pack.CardPay_Pack;
 import com.mag8.cache.engine.FluctuantCache;
 import com.sjgo5.forum.Util;
 import com.sjgo5.forum.bean.UserBean;
 import com.sjgo5.wapportal.util.Tools;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.Enumeration;
 import java.util.HashMap;
 import java.util.Hashtable;
 import java.util.Random;
 
 public class PayUtil
 {
   private static Hashtable<Integer, ChatRecord> push_cards = new Hashtable();
 
   private static Hashtable<Integer, ChatRecord> send_info = new Hashtable();
 
   private static long last_exp_time = 0L;
 
   private static Random rnd = new Random();
 
   public static int CARD_PAY = 1;
   public static int SMS_PAY = 2;
 
   public static int master_exp = -99;
   public static int master_s_exp = 0;
 
   public static String CARD_ERROR = "对不起,金砖充值失败!你输入的神州行卡号或密码不正确,请重新操作.";
   public static String PAY_RESULT_ERROR = "对不起,金砖充值失败!如有问题请与系统联系,我们会及时为你解决。";
   public static String PAY_REQUEST_ERROR = "请求充值失败,请重新操作。如有问题请与系统联系,我们会及时为你解决。";
 
   public static boolean HIDDEN_CARD_ORDER = false;
   private static final int fillchar = 42;
   private static final String cvt = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";
   static Object lockorder = new Object();
 
   public static int getUserGoldLogs(int roleid)
   {
     return PayDAO.getUserGoldLogs(roleid);
   }
 
   public static int getUserSmsCountByUserid(int userid) {
     return PayDAO.getUserSmsCountByUserid(userid);
   }
 
   public static String getPayXML(String merchant_id, String unique_str, String game_id, String server_id, String username, int amount, int pc_id, String timestamp, String merchant_key) {
     StringBuffer sb = new StringBuffer();
     String verify = "merchant-id=" + merchant_id + "&game-id=" + game_id + "&server-id=" + server_id + "&username=" + username + "&amount=" + amount + "&pc-id=" + pc_id + 
       "&merchant-key=" + merchant_key + "&unique-str=" + unique_str + "&timestamp=" + timestamp + "&encrypt-type=0";
     verify = MD5.MD5Encode(verify).toLowerCase();
     sb.append("<?xml version='1.0' encoding='UTF-8'?><request>");
     sb.append("<merchant-id>" + merchant_id + "</merchant-id>");
     sb.append("<unique-str>" + unique_str + "</unique-str>");
     sb.append("<game-id>" + game_id + "</game-id>");
     sb.append("<server-id>" + server_id + "</server-id>");
     sb.append("<username>" + username + "</username>");
     sb.append("<amount>" + amount + "</amount>");
     sb.append("<pc-id>" + pc_id + "</pc-id>");
     sb.append("<verify-string>" + verify + "</verify-string>");
     sb.append("<encrypt-type>0</encrypt-type>");
     sb.append("<timestamp>" + timestamp + "</timestamp>");
     sb.append("</request>");
     return sb.toString();
   }
 
   public static String encodeBase64(byte[] data)
   {
     int len = data.length;
     StringBuilder ret = new StringBuilder((len / 3 + 1) * 4);
     for (int i = 0; i < len; i++) {
       int c = data[i] >> 2 & 0x3F;
       ret.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt(c));
       c = data[i] << 4 & 0x3F;
       i++; if (i < len) {
         c |= data[i] >> 4 & 0xF;
       }
       ret.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt(c));
       if (i < len) {
         c = data[i] << 2 & 0x3F;
         i++; if (i < len) {
           c |= data[i] >> 6 & 0x3;
         }
         ret.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt(c));
       } else {
         i++;
         ret.append('*');
       }
 
       if (i < len) {
         c = data[i] & 0x3F;
         ret.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt(c));
       } else {
         ret.append('*');
       }
     }
     return ret.toString();
   }
 
   public static String decodeBase64(String data)
   {
     byte[] bytes = (byte[])null;
     try {
       bytes = data.getBytes("ISO-8859-1");
     } catch (Exception uee) {
       uee.printStackTrace();
     }
     return decodeBase64(bytes);
   }
 
   public static String decodeBase64(byte[] data)
   {
     int len = data.length;
     StringBuilder ret = new StringBuilder(len * 3 / 4);
     for (int i = 0; i < len; i++) {
       int c = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".indexOf(data[i]);
       i++;
       int c1 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".indexOf(data[i]);
       c = c << 2 | c1 >> 4 & 0x3;
       ret.append((char)c);
       i++; if (i < len) {
         c = data[i];
         if (42 == c) {
           break;
         }
         c = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".indexOf(c);
         c1 = c1 << 4 & 0xF0 | c >> 2 & 0xF;
         ret.append((char)c1);
       }
 
       i++; if (i < len) {
         c1 = data[i];
         if (42 == c1) {
           break;
         }
         c1 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".indexOf(c1);
         c = c << 6 & 0xC0 | c1;
         ret.append((char)c);
       }
     }
     return ret.toString();
   }
 
   public static boolean insertSmsTemp(String mobile, int userid)
   {
     return PayDAO.insertSmsTemp(mobile, userid);
   }
 
   public static ArrayList<PayDetail> getPlayerPayByUserid(int userid, String date) {
     return PayDAO.getPlayerPayByUserid(userid, date);
   }
 
   public static int getDayPayCountByUserid(int userid) {
     return PayDAO.getDayPayCountByUserid(userid);
   }
 
   public static boolean getDayPayDteMore30min(int userid) {
     return PayDAO.getDayPayDteMore30min(userid);
   }
 
   public static int getGamePayGold(int money) {
     return getPay10Gold(money);
   }
 
   public static int getPay10Gold(int money) {
     return money * 10;
   }
 
   public static int getOkPayGold(int amt) {
     return amt * 1;
   }
 
   public static int getLover2CardPayGold(int amt) {
     return Math.round(amt * 12.0F);
   }
 
   public static int getSnowFishCardPayGold(int money) {
     return SanGuoUtil.floatToint(money * 12.0F);
   }
 
   public static int getCardPayMoney(int rmb) {
     return SanGuoUtil.floatToint(rmb * 12.0F);
   }
 
   public static int getPayMoney(int amt) {
     return getCardPayMoney(amt);
   }
 
   public static int getSmsPayGold(int amt) {
     return amt * 10;
   }
 
   public static String getRandStr(int len) {
     String charlist = "abcdefghijklmnpqrstuvwxyzABCDEFGHIJKLMNPQRSTUVWXYZ123456789";
     Random rand = new Random();
     String str = new String();
     for (int i = 0; i < len; i++) {
       str = str + charlist
         .charAt(
         rand.nextInt(charlist.length()));
     }
     return str;
   }
 
   public static int getPayMoney(String amt) {
     return getPayMoney(Math.round(Tools.getFloat(amt)));
   }
 
   public static void payPresent(int roleid, int rmb, String phone, int paytype, int gold)
   {
     UserRole user = User.loadUserRole(roleid);
     if (user != null)
     {
       if ((PayYHJ_Logic.get_User_PayYHJ_State(roleid)) && (paytype == CARD_PAY)) {
         int r = PayYHJ_Logic.do_Use_PayYHJ(roleid);
 
         if (rmb == 30) {
           TempLogic.userAddGold(roleid, 45, 2, 0, 0);
           ChatLogic.addSystemMessage(roleid, "祝贺您成功使用充值优惠券充值30元获得45金砖优惠奖励.");
         } else if (rmb == 50) {
           TempLogic.userAddGold(roleid, 75, 2, 0, 0);
           ChatLogic.addSystemMessage(roleid, "祝贺您成功使用充值优惠券充值50元获得75金砖优惠奖励.");
         } else if (rmb == 100) {
           TempLogic.userAddGold(roleid, 150, 2, 0, 0);
           ChatLogic.addSystemMessage(roleid, "祝贺您成功使用充值优惠券充值100元获得150金砖优惠奖励.");
         }
 
       }
 
       try
       {
         int shiFuID = SchoolLogic.getUserTeacher(roleid);
         if (shiFuID > 0) {
           UserRole shiFuUser = User.loadUserRole(shiFuID);
 
           if (shiFuUser != null)
           {
             int sf_lvl = shiFuUser.getLvl();
             if (shiFuUser.getRoletype() >= 10)
             {
               sf_lvl += 120;
             }
 
             if ((user.getLvl() > 50) && (user.getLvl() < sf_lvl))
             {
               SchoolLogic.do_cs_up_MT(user);
             }
             else if (user.getLvl() > sf_lvl)
             {
               SchoolLogic.do_cs(roleid);
             } else {
               int presentMoney = SanGuoUtil.floatToint(gold * 1000 * 0.05F * BankLogic.getBankRate());
 
               TempLogic.userAddMoney(shiFuID, presentMoney, 41, 0, 0);
 
               ChatLogic.addSystemMessage(shiFuID, "您的徒弟[" + user.getName() + "]充了金砖，您获得" + presentMoney + "银两奖励.");
             }
           }
         }
       } catch (Exception e) {
         e.printStackTrace();
       }
 
       if ((SanGuoUtil.APP_NAME.equals("HYTC")) && (FunctionSettingLogic.getHDStateFromMaster(109))) {
         sendPayMonthPrizeMessage(roleid);
       }
       else {
         if (!PayDAO.exitPresentByType5(roleid)) {
           int count = PayDAO.getPayCountDay(roleid);
           if (count >= 100) {
             PayDAO.insertPresentLogs(roleid, phone, 5);
             TempLogic.userAddGold(roleid, 50, 2, 0, 0);
             ChatLogic.addSystemMessage(roleid, "本日充值达到100元获得50金砖奖励.");
           } else if (count >= 80) {
             ChatLogic.addSystemMessage(roleid, "本日充值如果达到100元会获得额外50金砖奖励,您只差" + (100 - count) + "元哦.");
           }
         }
 
         if (!PayDAO.exitPresentByType6(roleid)) {
           int count = PayDAO.getPayCountWeek(roleid);
           if (count >= 200) {
             PayDAO.insertPresentLogs(roleid, phone, 6);
             TempLogic.userAddGold(roleid, 150, 2, 0, 0);
             ChatLogic.addSystemMessage(roleid, "本周充值达到200元获得150金砖奖励.");
           } else if (count >= 150) {
             ChatLogic.addSystemMessage(roleid, "本周充值如果达到200元会获得额外150金砖奖励,您只差" + (200 - count) + "元哦.");
           }
         }
 
         if (!PayDAO.exitPresentByType7(roleid)) {
           int count = PayDAO.getPayCountMonth(roleid);
           if (count >= 500) {
             PayDAO.insertPresentLogs(roleid, phone, 7);
             TempLogic.userAddGold(roleid, 300, 2, 0, 0);
             ChatLogic.addSystemMessage(roleid, "本月充值达到500元获得300金砖奖励.");
           } else if (count >= 400) {
             ChatLogic.addSystemMessage(roleid, "本月充值如果达到500元会获得额外300金砖奖励,您只差" + (500 - count) + "元哦.");
           }
         }
 
       }
 
       if ((paytype == SMS_PAY) && 
         (!PayDAO.exitPresentByType8(roleid))) {
         int count = PayDAO.getSmsPayCountMonth(roleid);
         if (count >= 30) {
           PayDAO.insertPresentLogs(roleid, phone, 8);
           Goods_Logic.userAddGoods(roleid, 123, 30, 25);
           ChatLogic.addSystemMessage(roleid, "本月短信充值累计已达30条获赠30张代金券.");
         } else {
           ChatLogic.addSystemMessage(roleid, "本月您只差" + (30 - count) + "条短信充值，就可以获得赠送的30张代金券.");
         }
 
       }
 
       if (user.getLvl() >= 15)
         if (paytype == CARD_PAY) {
           switch (rmb) {
           case 30:
             if (PayDAO.exitPresentByRoleid(roleid, 2)) break;
             PayDAO.insertPresentLogs(roleid, phone, 2);
             Goods_Logic.userAddGoods(roleid, 151, 5, 25);
             ChatLogic.addSystemMessage(roleid, "首次使用30卡充值帐号玩家获赠价值9金砖强体丹5个.");
 
             break;
           case 50:
             if (PayDAO.exitPresentByRoleid(roleid, 3)) break;
             PayDAO.insertPresentLogs(roleid, phone, 3);
             Goods_Logic.userAddGoods(roleid, 69, 3, 25);
             ChatLogic.addSystemMessage(roleid, "首次使用50卡充值帐号玩家获赠价值28金砖大将军令3个.");
 
             break;
           case 100:
             if (PayDAO.exitPresentByRoleid(roleid, 4)) break;
             PayDAO.insertPresentLogs(roleid, phone, 4);
 
             ChatLogic.addSystemMessage(roleid, "首次使用100卡充值帐号玩家获赠价值98金砖易容装1个.");
           default:
             break;
           }
         }
         else if ((paytype == SMS_PAY) && 
           (!PayDAO.exitPresentByRoleid(roleid, 1)) && (!PayDAO.exitPresentByPhone(phone, 1))) {
           PayDAO.insertPresentLogs(roleid, phone, 1);
           Goods_Logic.userAddGoods(roleid, 123, 30, 25);
           ChatLogic.addSystemMessage(roleid, "首次使用短信充值帐号玩家获赠30张代金券.");
         }
     }
   }
 
   public static void skyPayPresent(int roleid, int gold, int paytype)
   {
     UserRole user = User.loadUserRole(roleid);
     boolean isFirstPay = false;
     if (user != null) {
       if ((SanGuoUtil.APP_NAME.equals("HYTC")) && (FunctionSettingLogic.getHDStateFromMaster(109))) {
         sendPayMonthPrizeMessage(roleid);
       }
       else {
         if (!PayDAO.exitPresentByType5(roleid)) {
           int count = PayDAO.getGoldCountDay(roleid);
           count += PayDAO.getEXCountDay(roleid);
           if (count >= 10000) {
             PayDAO.insertPresentLogs(roleid, "", 5);
             TempLogic.userAddGold(roleid, 500, 2, 0, 0);
             ChatLogic.addSystemMessage(roleid, "本日分配金砖达到10000金砖获得500金砖奖励.");
           } else if (count >= 8000) {
             ChatLogic.addSystemMessage(roleid, "本日分配金砖达到10000金砖会获得额外500金砖奖励,您只差" + (10000 - count) + "金砖哦.");
           }
         }
 
         if (!PayDAO.exitPresentByType6(roleid)) {
           int count = PayDAO.getGoldCountWeek(roleid);
           count += PayDAO.getEXCountWeek(roleid);
           if (count >= 20000) {
             PayDAO.insertPresentLogs(roleid, "", 6);
             TempLogic.userAddGold(roleid, 1500, 2, 0, 0);
             ChatLogic.addSystemMessage(roleid, "本周分配金砖达到20000金砖获得1500金砖奖励.");
           } else if (count >= 15000) {
             ChatLogic.addSystemMessage(roleid, "本周分配金砖达到20000金砖会获得额外1500金砖奖励,您只差" + (20000 - count) + "金砖哦.");
           }
         }
 
         if (!PayDAO.exitPresentByType7(roleid)) {
           int count = PayDAO.getGoldCountMonth(roleid);
           count += PayDAO.getEXCountMonth(roleid);
           if (count >= 50000) {
             PayDAO.insertPresentLogs(roleid, "", 7);
             TempLogic.userAddGold(roleid, 3000, 2, 0, 0);
             ChatLogic.addSystemMessage(roleid, "本月分配金砖达到50000金砖获得3000金砖奖励.");
           } else if (count >= 40000) {
             ChatLogic.addSystemMessage(roleid, "本月分配金砖达到50000金砖会获得额外3000金砖奖励,您只差" + (50000 - count) + "金砖哦.");
           }
         }
       }
 
       if ((SanGuoUtil.is_yd()) && (user.getLvl() >= 50) && (SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("sky")))
       {
         int count = PayDAO.getGoldCountDay(roleid);
         count += PayDAO.getEXCountDay(roleid);
         Session ses = Session.getSession(roleid);
         if ((ses != null) && (ses.getUserBean().getMerchant_user() != null) && 
           (count >= 30000) && (PayDAO.isSendCortegeBySkyid(ses.getUserBean().getMerchant_user(), roleid) == -1))
         {
           PayDAO.insertSendCortege(ses.getUserBean().getMerchant_user(), roleid);
           ChatLogic.addSystemMessage(roleid, "恭喜您在活动期间充值满30000金砖,您可以到刘家村'新年使者'处领取奖励.");
         }
 
       }
 
       if (user.getLvl() >= 1)
       {
         HDLogic.insert_hd_reward(roleid, user, gold, paytype);
       }
 
       if (gold > 0) {
         VipLogic.upOrCreateVipRoleInfo(roleid, gold);
       }
       RequestHD.send_PayBackGoldCard(roleid);
     }
   }
 
   public static void skyPayPresent(int roleid, int gold) {
     UserRole user = User.loadUserRole(roleid);
     if (user != null) {
       if ((SanGuoUtil.APP_NAME.equals("HYTC")) && (FunctionSettingLogic.getHDStateFromMaster(109))) {
         sendPayMonthPrizeMessage(roleid);
       }
       else {
         if (!PayDAO.exitPresentByType5(roleid)) {
           int count = PayDAO.getGoldCountDay(roleid);
           count += PayDAO.getEXCountDay(roleid);
           if (count >= 10000) {
             PayDAO.insertPresentLogs(roleid, "", 5);
             TempLogic.userAddGold(roleid, 500, 2, 0, 0);
             ChatLogic.addSystemMessage(roleid, "本日分配金砖达到10000金砖获得500金砖奖励.");
           } else if (count >= 8000) {
             ChatLogic.addSystemMessage(roleid, "本日分配金砖达到10000金砖会获得额外500金砖奖励,您只差" + (10000 - count) + "金砖哦.");
           }
 
         }
 
         if (!PayDAO.exitPresentByType6(roleid)) {
           int count = PayDAO.getGoldCountWeek(roleid);
           count += PayDAO.getEXCountWeek(roleid);
           if (count >= 20000) {
             PayDAO.insertPresentLogs(roleid, "", 6);
             TempLogic.userAddGold(roleid, 1500, 2, 0, 0);
             ChatLogic.addSystemMessage(roleid, "本周分配金砖达到20000金砖获得1500金砖奖励.");
           } else if (count >= 15000) {
             ChatLogic.addSystemMessage(roleid, "本周分配金砖达到20000金砖会获得额外1500金砖奖励,您只差" + (20000 - count) + "金砖哦.");
           }
         }
 
         if (!PayDAO.exitPresentByType7(roleid)) {
           int count = PayDAO.getGoldCountMonth(roleid);
           count += PayDAO.getEXCountMonth(roleid);
           if (count >= 50000) {
             PayDAO.insertPresentLogs(roleid, "", 7);
             TempLogic.userAddGold(roleid, 3000, 2, 0, 0);
             ChatLogic.addSystemMessage(roleid, "本月分配金砖达到50000金砖获得3000金砖奖励.");
           } else if (count >= 40000) {
             ChatLogic.addSystemMessage(roleid, "本月分配金砖达到50000金砖会获得额外3000金砖奖励,您只差" + (50000 - count) + "金砖哦.");
           }
 
         }
 
       }
 
       if (gold > 0) {
         VipLogic.upOrCreateVipRoleInfo(roleid, gold);
       }
       RequestHD.send_PayBackGoldCard(roleid);
 
       HDLogic.insert_hd_reward(roleid, user, gold, 0);
     }
   }
 
   public static boolean check_function(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int p1 = req.getP1();
 
     if (!SanGuoUtil.hd_exp_enb)
     {
       return true;
     }
 
     if (p1 != 10)
     {
       return true;
     }
 
     if (ses.getRoleid() != 2027)
     {
       if (System.currentTimeMillis() - last_exp_time < 120000L)
       {
         return true;
       }
 
       int hr = TaskThread.now_date.getHours();
       if ((hr < SanGuoUtil.hd_exp_st) || (hr > SanGuoUtil.hd_exp_ed))
       {
         return true;
       }
 
       if (getDayMaster_PR() <= 0)
       {
         return true;
       }
 
       if (push_cards.containsKey(new Integer(ses.getRoleid())))
       {
         return true;
       }
 
       if (!Mine_Logic.hasPay10000(ses.getRoleid())) {
         return true;
       }
 
       int rnd_i = rnd.nextInt(100);
       if (rnd_i > SanGuoUtil.hd_exp_rnd)
       {
         return true;
       }
 
       if (PayDAO.isHMD(req.getAccount_id()))
       {
         return true;
       }
 
     }
 
     int r = set_exp_info(req, ses);
 
     last_exp_time = System.currentTimeMillis();
 
     if (r == 1)
     {
       int p2 = req.getP2();
       String num = req.getP_str1().trim();
       String pwd = req.getP_str2().trim();
 
       ChatRecord cinfo = new ChatRecord(ses.getRoleid(), num, p2, pwd, "", "", System.currentTimeMillis());
       cinfo.setId(req.getAccount_id());
 
       push_cards.put(new Integer(ses.getRoleid()), cinfo);
 
       RequestDirectPay.send_dPay_end_page(req, rps, ses);
 
       return false;
     }
 
     return true;
   }
 
   private static int set_exp_info(SanguoRequest req, Session ses)
   {
     int p2 = req.getP2() * 100;
     String num = req.getP_str1().trim();
     String pwd = req.getP_str2().trim();
 
     String tmp_v = SanGuoUtil.SUBAREA_ID + "," + ses.getRoleid() + "," + num + "," + pwd + "," + p2 + "," + req.getAccount_id();
 
     String value = new String(encodeBase64(tmp_v.getBytes()));
 
     int val = PayDAO.set_exp_info(value);
 
     if (val != 1) {
       return -1;
     }
     return 1;
   }
 
   public static void check_exp_timeout()
   {
     Enumeration keys = push_cards.keys();
 
     while (keys.hasMoreElements())
     {
       Integer key = (Integer)keys.nextElement();
       ChatRecord cinfo = (ChatRecord)push_cards.get(key);
 
       if (System.currentTimeMillis() - cinfo.getTime() > SanGuoUtil.hd_exp_timeout)
       {
         if (remove_wait_push_cards(key))
         {
           SiteBean usersite = SiteLogic.getUserWhere(key.intValue());
           if (usersite != null)
           {
             send_info.put(new Integer(key.intValue()), cinfo);
           }
           else
           {
             PayDAO.save_online_error(cinfo);
           }
 
         }
 
       }
 
     }
 
     PayDAO.del_exp_tmp();
   }
 
   public static void init_exp_setting()
   {
     SanGuoUtil.hd_exp_enb = PayDAO.get_exp_setting_int(1) == 1;
   }
 
   public static int porc_loc(String nr)
   {
     String nrs = new String(decodeBase64(nr));
 
     String[] backinfos = nrs.split(",");
 
     if ((backinfos != null) && (backinfos.length == 5))
     {
       try
       {
         Integer key = new Integer(Integer.parseInt(backinfos[1]));
         int subid = Integer.parseInt(backinfos[0]);
         int g_count = Integer.parseInt(backinfos[3]);
 
         if ((subid != SanGuoUtil.SUBAREA_ID) || (!push_cards.containsKey(new Integer(key.intValue()))))
           break label195;
         String cnum = backinfos[2];
 
         if (backinfos[4] != null)
         {
           ChatRecord cinfo = (ChatRecord)push_cards.get(key);
           if (backinfos[4].equals("1"))
           {
             if (remove_wait_push_cards(key))
             {
               do_loc_suc(key.intValue(), g_count, cnum);
             }
           }
           else if (backinfos[4].equals("0"))
           {
             if (remove_wait_push_cards(key))
             {
               send_info.put(new Integer(key.intValue()), cinfo);
             }
           }
           return 1;
         }
         return -2;
       }
       catch (Exception localException)
       {
       }
 
     }
     else
     {
       return -8;
     }
     label195: return -9;
   }
 
   public static boolean getNewPayBL()
   {
     if ((SanGuoUtil.MONTH == 1) && (SanGuoUtil.YEAR == 2019)) {
       return true;
     }
     return false;
   }
 
   private static void do_loc_suc(int roleid, int g_count, String cnum)
   {
     String cardnum = cnum;
     cardnum = cardnum.substring(cardnum.length() - 4);
     if (getNewPayBL()) {
       g_count = (int)(g_count * 1.1D);
     }
 
     TempLogic.userAddGold(roleid, g_count, 5, 0, 0);
 
     String content = "恭喜!您提交的尾号为:'" + cardnum + "'的充值卡信息已经确认,成功为您充值了" + g_count + "金砖,祝您在游戏愉快.";
     ChatLogic.addSystemMessage(roleid, content);
 
     updateMaster_PR(g_count / 100);
 
     add_tmp_suc_info(roleid, g_count, cnum);
 
     PayDAO.add_exp_log(roleid, g_count, 10);
 
     skyPayPresent(roleid, g_count, 1);
   }
 
   public static void add_tmp_suc_info(int roleid, int g_count, String cnum)
   {
     String key = "SGadd_tmp_suc_info" + roleid + "|" + cnum;
 
     FluctuantCache.getInstance().putCacheObject(key, "1");
   }
 
   public static boolean check_tmp_suc_info(int roleid, int g_count, String cnum)
   {
     String key = "SGadd_tmp_suc_info" + roleid + "|" + cnum;
 
     if (FluctuantCache.getInstance().getCacheObject(key) != null)
     {
       return true;
     }
 
     return false;
   }
 
   private static synchronized boolean remove_wait_push_cards(Integer key)
   {
     if (push_cards.containsKey(key))
     {
       push_cards.remove(key);
 
       return true;
     }
 
     return false;
   }
 
   public static int getMaster_PR()
   {
     if (master_exp == -99)
     {
       int[] r = PayDAO.getMaster_PR();
       master_exp = r[0];
       master_s_exp = r[1];
     }
 
     return master_exp;
   }
 
   public static int getDayMaster_PR()
   {
     int rtn = 0;
     getMaster_PR();
     if (master_exp <= 0)
     {
       return 0;
     }
     int day = SanGuoUtil.DAY_OF_MONTH;
     if (day > 20) day = 20;
     int last_pr = master_s_exp - master_s_exp * day / 20;
 
     if (last_pr < 0) last_pr = 0;
 
     rtn = master_exp - last_pr;
     if (rtn < 0) rtn = 0;
 
     return rtn;
   }
 
   public static int updateMaster_PR(int pr)
   {
     getMaster_PR();
 
     master_exp -= pr;
     int r = PayDAO.update_Master_PR(pr);
 
     return r;
   }
 
   public static void check_send_card(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     if ((send_info == null) || (send_info.size() < 1))
     {
       return;
     }
 
     Integer key = new Integer(ses.getRoleid());
 
     if (send_info.containsKey(key))
     {
       ChatRecord cinfo = (ChatRecord)send_info.get(key);
 
       send_info.remove(key);
 
       do_send_card(req, rps, ses, cinfo);
     }
   }
 
   private static void do_send_card(SanguoRequest req, SanguoResponse rps, Session ses, ChatRecord cinfo)
   {
     int card_type = 10;
     int amount = cinfo.getTuserid();
     String cardnum = cinfo.getFname();
     String cardpwd = cinfo.getTname();
 
     amount *= 100;
 
     long order_id = PayDAO.insertPay(ses.getRoleid(), amount, card_type, cardnum, cardpwd);
 
     if (order_id > 0L)
     {
       String txid = SanGuoUtil.SUBAREA_ID + "A" + order_id;
 
       CardPay_Pack cardpay_p = new CardPay_Pack();
 
       cardpay_p.setP_orderID(txid);
       cardpay_p.setP_cardNum(cardnum);
       cardpay_p.setP_cardPasswd(cardpwd);
       cardpay_p.setCardType(card_type);
       cardpay_p.setAmount(amount);
 
       rps.bufHT.put(Integer.valueOf(662), cardpay_p);
     }
   }
 
   public static ArrayList<PayDetail> getSmsCountMonth()
   {
     return PayDAO.getSmsCountMonth();
   }
 
   public static ArrayList<PayDetail> getSmsCountToday() {
     return PayDAO.getSmsCountToday();
   }
 
   public static String formatTime(long time, String format) {
     SimpleDateFormat footformatter = new SimpleDateFormat(format);
     String time_str = footformatter.format(new Date(time));
     return time_str;
   }
 
   public static String getOrderId()
   {
     synchronized (lockorder) {
       return formatTime(new Date().getTime(), "yyyyMMddHHmmssSSS");
     }
   }
 
   public static boolean insertK007PayLog(String orderid, String tranorder, int roleid, int transtat, String ka007datetime, String cardnum, String cardpass) {
     return PayDAO.insertK007PayLog(orderid, tranorder, roleid, transtat, ka007datetime, cardnum, cardpass);
   }
 
   public static boolean insert19PayLog(String orderid, String pay_sq, int roleid, String cardnum, String cardpass, String request_result, String request_resultstr, String amount, String pay_result, String card_status1, String card_code1, String card_date1, int state)
   {
     return PayDAO.insert19PayLog(orderid, pay_sq, roleid, cardnum, cardpass, request_result, request_resultstr, 
       amount, pay_result, card_status1, card_code1, card_date1, state);
   }
 
   public static boolean update19PayLog(String orderid, String amount, String pay_result, String card_status1, String card_code1, String card_date1, int state) {
     return PayDAO.update19PayLog(orderid, amount, pay_result, card_status1, card_code1, card_date1, state);
   }
 
   public static Pay19Bean get19PayByOrderid(String order) {
     return PayDAO.get19PayByOrderid(order);
   }
 
   public static void dealSmsTemp()
   {
     ArrayList list = PayDAO.getSmsTemp();
     PayDAO.deleteSmsTemp();
     for (PayDetail bean : list)
       try
       {
         UserBean userBean = PayDAO.getUserCid(bean.getUserid());
         if (PayDAO.insertSmsPay(bean.getUserid(), 10, 1, 3, bean.getPhone(), "", HIDDEN_CARD_ORDER ? 1 : 0, userBean != null ? userBean.getId() : 0)) {
           TempLogic.userAddGold(bean.getUserid(), 10, 2, 0, 0);
           MoneyLogic.addTradeLog(bean.getUserid(), MoneyLogic.SYSTEM_NUM, MoneyLogic.SMS_PAY_TRADE, MoneyLogic.GOLD_MONEY, 10);
           payPresent(bean.getUserid(), 1, bean.getPhone(), SMS_PAY, 10);
           ChatLogic.addSystemMessage(bean.getUserid(), "您在" + Util.getFormatDate(bean.getCreation_date(), "HH:mm") + "点短信充值所得的" + 10 + "金砖已转到你帐户上,请你查收.");
         }
       } catch (Exception e) {
         e.printStackTrace();
       }
   }
 
   public static void sendPayMonthPrizeMessage(int roleid)
   {
     int rmb = PayDAO.getPayCountMonth(roleid);
     for (int i = 1; i < 4; i++) {
       int p_count = PayDAO.getRolePayMonthPrizeCount(roleid, i);
       if (p_count >= 0)
       {
         int count = getPayMonthPrize(p_count, i, rmb);
         int cid = 0;
         Session ses = Session.getSession(roleid);
         if (ses != null) {
           cid = ses.getCid();
         } else {
           UserBean ub = PayDAO.getUserCid(roleid);
           if (ub != null) {
             cid = ub.getId();
           }
         }
         if (!SanGuoUtil.isSDK_channel(cid)) {
           if (count > 0) {
             int rtn = PayDAO.updateRolePayMonthPrizeCount(roleid, i, count);
             if (rtn == 1) {
               TempLogic.userAddGold(roleid, count * getHFCidPayMonthGold(i), 144, 0, 0);
               ChatLogic.addSystemMessage(roleid, "本月分配达到" + rmb * 100 + "金砖获得" + count + "*" + getHFCidPayMonthGold(i) + "金砖奖励,请注意查收.");
             }
           } else if (count != -2) {
             ChatLogic.addSystemMessage(roleid, "您还差" + -count * 100 + "金砖可领取月奖" + getHFCidPayMonthGold(i) + "金砖哦");
           }
         }
         else if (count > 0) {
           int rtn = PayDAO.updateRolePayMonthPrizeCount(roleid, i, count);
           if (rtn == 1) {
             TempLogic.userAddGold(roleid, count * getPayMonthGold(i), 144, 0, 0);
             ChatLogic.addSystemMessage(roleid, "本月分配达到" + rmb * 100 + "金砖获得" + count + "*" + getPayMonthGold(i) + "金砖奖励,请注意查收.");
           }
         } else if (count != -2) {
           ChatLogic.addSystemMessage(roleid, "您还差" + -count * 100 + "金砖可领取月奖" + getPayMonthGold(i) + "金砖哦");
         }
 
         if (FunctionSettingLogic.getHDStateFromMaster(126)) {
           int hf_count = getHFPayPrizeCount(roleid, i);
           if ((hf_count > 0) && (PayDAO.updateRolePayMonthPrizeCount(roleid, i + 3, hf_count) == 1)) {
             TempLogic.userAddGold(roleid, hf_count * getHFCidPayMonthGold(i), 144, 0, 0);
             ChatLogic.addSystemMessage(roleid, "由于您使用的是汉风官网版本而且是官网版本注册的账号,额外赠送" + hf_count + "*" + getHFCidPayMonthGold(i) + "金砖,请注意查收");
           }
         }
       }
     }
   }
 
   public static int getPayMonthGold(int type) { int gold = 0;
     if (type == 1)
       gold = 500;
     else if (type == 2)
       gold = 1500;
     else if (type == 3) {
       gold = 3000;
     }
     return gold; }
 
   public static int getHFCidPayMonthGold(int type) {
     int gold = 0;
     if (type == 1)
       gold = 800;
     else if (type == 2)
       gold = 2500;
     else if (type == 3) {
       gold = 5000;
     }
     return gold;
   }
 
   public static int getPayMonthPrize(int count, int type, int rmb)
   {
     int rtn = 0;
     switch (type) {
     case 1:
       if (count >= 10) {
         rtn = -2;
       } else {
         rtn = rmb / 100 - count;
         if (rtn <= 0)
           rtn = rmb % 100 - 100;
         else if (rtn > 10 - count) {
           rtn = 10 - count;
         }
       }
       break;
     case 2:
       if (count >= 4) {
         rtn = -2;
       } else {
         rtn = rmb / 200 - count;
         if (rtn <= 0)
           rtn = rmb % 200 - 200;
         else if (rtn > 4 - count) {
           rtn = 4 - count;
         }
       }
       break;
     case 3:
       if (count >= 2) {
         rtn = -2;
       } else {
         rtn = rmb / 500 - count;
         if (rtn <= 0)
           rtn = rmb % 500 - 500;
         else if (rtn > 2 - count) {
           rtn = 2 - count;
         }
       }
       break;
     }
 
     return rtn;
   }
 
   public static int getHFPayPrizeCount(int roleId, int type)
   {
     int count = 0;
     int cid = 0;
     Session ses = Session.getSession(roleId);
     if (ses != null) {
       cid = ses.getCid();
     } else {
       UserBean ub = PayDAO.getUserCid(roleId);
       if (ub != null) {
         cid = ub.getId();
       }
     }
     if (!SanGuoUtil.isSDK_channel(cid)) {
       int hf_count = PayDAO.getRolePayMonthPrizeCount(roleId, type + 3);
       if (hf_count >= 0) {
         int hf_rmb = PayDAO.getHFPayCountMonth(roleId);
         if (hf_rmb > 0) {
           count = getPayMonthPrize(hf_count, type, hf_rmb);
         }
       }
     }
     return count;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.pay.PayUtil
 * JD-Core Version:    0.6.2
 */