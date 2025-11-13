 package com.game.xiyou.sky_module;
 
 import com.alibaba.fastjson.JSON;
 import com.game.xiyou.IDCard;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.HDNpcBean;
 import com.game.xiyou.bean.IDCardBean;
 import com.game.xiyou.bean.IDCardInfoBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.IDCardDAO;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.HDLogic;
 import com.game.xiyou.logic.IDCardLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import java.text.ParseException;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.GregorianCalendar;
 import java.util.HashMap;
 import java.util.Hashtable;
 import java.util.regex.Matcher;
 import java.util.regex.Pattern;
 import org.apache.http.HttpResponse;
 import org.apache.http.util.EntityUtils;
 
 public class RequestIDCard
 {
   public static int send_idcard_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     gpPack.setPage_id(6612);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("实名认证");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(7);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int sg_userid = RoleLogic.getMerchantUserByRoleid(ses.getRoleid());
     if (sg_userid <= 0) {
       RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试!");
       return 1;
     }
 
     IDCardBean idcard = IDCardLogic.getIDCardBeanByUserid(sg_userid);
     if (idcard != null)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("姓名:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       try
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(12);
         StringBuilder sb = new StringBuilder(idcard.getName());
         sb.replace(1, 2, "*");
         gpibean.setContent(sb.toString());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } catch (Exception e) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(12);
         gpibean.setContent("**");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("身份证号码:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       try
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(12);
         gpibean.setContent(idcard.getIdcard().substring(0, 6) + 
           "********" + idcard.getIdcard().substring(14));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } catch (Exception e) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(12);
         gpibean.setContent("******************");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(22);
       gpibean.setContent("如遇到偏僻字等原因导致实名验证不通过，请联系客服录入");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("姓名:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(30);
       gpibean.setContent("");
       gpibean.setP1(20);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("身份证号码:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(30);
       gpibean.setContent("");
       gpibean.setP1(18);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(22);
       gpibean.setContent("同一身份证号最多实名5个游戏账号");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("提交");
       gpibean.setAct_id(6613);
       gpibean.setP1(0);
       gpibean.setP2(0);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(22);
     gpibean.setContent("注:根据《网络游戏管理暂行规定》要求，请您尽快实名注册。一经注册将无法修改,请谨慎填写真实信息");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_idcard_check_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     gpPack.setPage_id(6613);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("实名认证");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(7);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     String name = req.getP_str1();
     String idcard = req.getP_str2();
 
     int sg_userid = RoleLogic.getMerchantUserByRoleid(ses.getRoleid());
 
     if (sg_userid <= 0) {
       RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试!.");
       return 1;
     }
 
     if (IDCardLogic.selectIDCardUserNum(idcard) >= 5) {
       RequestProcess.sendMsgBox(rps, "每个身份证号最多实名5个账号，该身份证号已经不能实名");
       return 1;
     }
 
     if (IDCard.isStopCheck(sg_userid)) {
       RequestProcess.sendMsgBox(rps, "输入错误次数过多，请在一小时后再次尝试进行验证");
       return 1;
     }
 
     try
     {
       if (!IDCard.checkStringIsChinaese(name))
       {
         IDCard.addErrCount(sg_userid);
         RequestProcess.sendMsgBox(rps, "姓名输入错误,请检查后重新输入");
         return 1;
       }
 
       String rtn = checkIDCard(idcard, name);
       if (rtn.equals("SUCCESS")) {
         String strYear = idcard.substring(6, 10);
         int age = SanGuoUtil.YEAR - Integer.valueOf(strYear).intValue();
         if (IDCardDAO.addIDCard(sg_userid, name, idcard, age)) {
           RequestProcess.sendMsgBox(rps, "恭喜您实名认证成功");
 
           return send_idcard_page(req, rps, ses);
         }
       } else {
         IDCard.addErrCount(sg_userid);
         RequestProcess.sendMsgBox(rps, rtn);
         return 1;
       }
     }
     catch (Exception e) {
       e.printStackTrace();
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static synchronized int send_idcard_check_prize_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     HDNpcBean npcbean = HDLogic.getHDNpcInfoById(138);
     if (npcbean == null) {
       RequestProcess.sendMsgBox(rps, "缺少NPC对话内容信息");
       RequestProcess.sendSiteInfo(req, rps, ses);
       return 1;
     }
     if (!npcbean.isOpen()) {
       RequestProcess.sendMsgBox(rps, "活动已结束!");
       RequestProcess.sendSiteInfo(req, rps, ses);
       return 1;
     }
     int act = req.getP1();
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     gpPack.setPage_id(6614);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle(npcbean.getName());
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(20);
     gpibean.setIs_NewLine(1);
     gpibean.setContent("   " + npcbean.getTitle());
     gpPack.list.add(gpibean);
 
     RequestActivity.HDExplain(gpibean, gpPack, npcbean.getDescr());
 
     int cln_cid = req.getCid();
 
     int sg_userid = RoleLogic.getMerchantUserByRoleid(ses.getRoleid());
     if (sg_userid == 0) {
       RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试.");
       return 1;
     }
 
     int rtn = 0;
     if (act == 1) {
       try
       {
         IDCardBean idcard = 
           IDCardLogic.getIDCardBeanByUserid(sg_userid);
         if (idcard != null) {
           rtn = IDCardLogic.ifIDCardGetPrize(idcard.getIdcard()).intValue();
         } else {
           RequestProcess.sendMsgBox_Sel(rps, "您还未进行实名认证,认证后方可领取奖励.", 
             "现在就去", 6612, 0, sg_userid, 0, 0, 0);
           return 1;
         }
         if (rtn == 1) {
           RequestProcess.sendMsgBox(rps, "您已经领取过奖励了.");
           return 1;
         }if (rtn == 0) {
           UserRole ur = RoleDAO.getUserRole(ses.getRoleid());
           if ((ur.getLvl() >= 40) || (ur.getRoletype() > 10)) {
             if (IDCardDAO.updateIDCardPrize(sg_userid, 
               SanGuoUtil.SUBAREA_ID, ses.getRoleid())) {
               IDCardLogic.clearIDCardPrizeCache(idcard
                 .getIdcard());
               TempLogic.userAddMoney(ses.getRoleid(), 50000, 154, 
                 0, 0);
               ChatLogic.addSystemMessage(ur.getId(), 
                 "您成功领取了50000银两,祝您游戏愉快!");
               RequestProcess.sendMsgBox(rps, 
                 "您成功领取了50000银两,祝您游戏愉快!");
               RequestProcess.sendSiteInfo(req, rps, ses);
               return 1;
             }
             RequestProcess.sendMsgBox(rps, "领取失败,请稍后再试!");
           }
           else {
             RequestProcess.sendMsgBox(rps, "到达40级才可以领取奖励喔,赶快去升级吧!");
             return 1;
           }
         } else {
           RequestProcess.sendMsgBox(rps, "您不符合领取资格,无法领取奖励!");
           return 1;
         }
       } catch (Exception e) {
         RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试!");
         return 1;
       }
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     IDCardBean idcard = IDCardLogic.getIDCardBeanByUserid(sg_userid);
     if (idcard != null) {
       rtn = IDCardLogic.ifIDCardGetPrize(idcard.getIdcard()).intValue();
       if (rtn == 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("已领取50000银两");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("领取50000银两");
         gpibean.setIs_NewLine(1);
         gpibean.setAct_id(6614);
         gpibean.setP1(1);
         gpPack.list.add(gpibean);
       }
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("领取50000银两");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(6614);
       gpibean.setP1(1);
       gpPack.list.add(gpibean);
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("活动说明");
     gpibean.setIs_NewLine(1);
     gpibean.setAct_id(6012);
     gpibean.setP1(138);
     gpibean.setP2(6614);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static String checkIDCard(String realid, String realname)
   {
     String tipInfo = "";
     String state = "";
 
     if (realname.length() >= 2) {
       boolean access = true;
       String Ai = "";
 
       if ((realid.length() != 15) && (realid.length() != 18)) {
         tipInfo = "身份证号码长度应该为15位或18位.";
       }
       else {
         if (realid.length() == 18)
           Ai = realid.substring(0, 17);
         else if (realid.length() == 15) {
           Ai = realid.substring(0, 6) + "19" + 
             realid.substring(6, 15);
         }
         Pattern pattern = Pattern.compile("[0-9]*");
         Matcher isNum = pattern.matcher(Ai);
         if (!isNum.matches()) {
           tipInfo = "身份证15位号码都应为数字 ; 18位号码除最后一位外，都应为数字.";
         }
         else {
           String strYear = Ai.substring(6, 10);
           String strMonth = Ai.substring(10, 12);
           String strDay = Ai.substring(12, 14);
           Pattern pattern1 = 
             Pattern.compile("^((\\d{2}(([02468][048])|([13579][26]))[\\-\\/\\s]?((((0?[13578])|(1[02]))[\\-\\/\\s]?((0?[1-9])|([1-2][0-9])|(3[01])))|(((0?[469])|(11))[\\-\\/\\s]?((0?[1-9])|([1-2][0-9])|(30)))|(0?2[\\-\\/\\s]?((0?[1-9])|([1-2][0-9])))))|(\\d{2}(([02468][1235679])|([13579][01345789]))[\\-\\/\\s]?((((0?[13578])|(1[02]))[\\-\\/\\s]?((0?[1-9])|([1-2][0-9])|(3[01])))|(((0?[469])|(11))[\\-\\/\\s]?((0?[1-9])|([1-2][0-9])|(30)))|(0?2[\\-\\/\\s]?((0?[1-9])|(1[0-9])|(2[0-8]))))))?$");
           Matcher m = pattern1.matcher(strYear + "-" + strMonth + "-" + strDay);
           if (!m.matches()) {
             tipInfo = "身份证出生日期无效.";
           } else {
             GregorianCalendar gc = new GregorianCalendar();
             SimpleDateFormat s = new SimpleDateFormat("yyyy-MM-dd");
             try
             {
               if ((gc.get(1) - 
                 Integer.parseInt(strYear) > 150) || 
                 (gc.getTime().getTime() - s.parse(
                 strYear + "-" + strMonth + "-" + 
                 strDay).getTime() < 0L)) {
                 tipInfo = "身份证生日不在有效范围."; break label1515;
               }
               if ((Integer.parseInt(strMonth) > 12) || 
                 (Integer.parseInt(strMonth) == 0)) {
                 tipInfo = "身份证月份无效"; break label1515;
               }
               if ((Integer.parseInt(strDay) > 31) || 
                 (Integer.parseInt(strDay) == 0)) {
                 tipInfo = "身份证日期无效"; break label1515;
               }
 
               Hashtable hashtable = new Hashtable();
               hashtable.put("11", "北京");
               hashtable.put("12", "天津");
               hashtable.put("13", "河北");
               hashtable.put("14", "山西");
               hashtable.put("15", "内蒙古");
               hashtable.put("21", "辽宁");
               hashtable.put("22", "吉林");
               hashtable.put("23", "黑龙江");
               hashtable.put("31", "上海");
               hashtable.put("32", "江苏");
               hashtable.put("33", "浙江");
               hashtable.put("34", "安徽");
               hashtable.put("35", "福建");
               hashtable.put("36", "江西");
               hashtable.put("37", "山东");
               hashtable.put("41", "河南");
               hashtable.put("42", "湖北");
               hashtable.put("43", "湖南");
               hashtable.put("44", "广东");
               hashtable.put("45", "广西");
               hashtable.put("46", "海南");
               hashtable.put("50", "重庆");
               hashtable.put("51", "四川");
               hashtable.put("52", "贵州");
               hashtable.put("53", "云南");
               hashtable.put("54", "西藏");
               hashtable.put("61", "陕西");
               hashtable.put("62", "甘肃");
               hashtable.put("63", "青海");
               hashtable.put("64", "宁夏");
               hashtable.put("65", "新疆");
               hashtable.put("71", "台湾");
               hashtable.put("81", "香港");
               hashtable.put("82", "澳门");
               hashtable.put("91", "国外");
 
               if (hashtable.get(Ai.substring(0, 2)) == null) {
                 tipInfo = "身份证地区编码错误"; break label1515;
               }
               String[] VarifyCode = { "1", "0", 
                 "X", "9", "8", "7", "6", 
                 "5", "4", "3", "2" };
               String[] Wi = { "7", "9", "10", 
                 "5", "8", "4", "2", "1", 
                 "6", "3", "7", "9", "10", 
                 "5", "8", "4", "2" };
               int sum = 0;
               for (int i = 0; i < 17; i++)
               {
                 sum = sum + 
                   Integer.parseInt(
                   String.valueOf(Ai
                   .charAt(i))) * 
                   Integer.parseInt(Wi[i]);
               }
               int modValue = sum % 11;
               String strVerifyCode = VarifyCode[modValue];
               Ai = Ai + strVerifyCode;
               if ((realid.length() == 18) && 
                 (!Ai.equals(realid))) {
                 tipInfo = "身份证校验码无效，不是合法的身份证号码";
                 access = false;
               }
 
               if (!access)
                 break label1515;
               String n = 
                 IDCardDAO.selectCard(realid);
               if (realname.equals(n)) {
                 access = true;
                 tipInfo = "SUCCESS"; break label1515;
               }
 
               String host = "https://idcert.market.alicloudapi.com";
               String path = "/idcard";
               String method = "GET";
               String appcode = "eca4dd316e79430fb1ac97a2af882900";
               HashMap headers = new HashMap();
               headers.put(
                 "Authorization", 
                 "APPCODE " + 
                 appcode);
               HashMap querys = new HashMap();
               querys.put("idCard", realid);
               querys.put("name", realname);
               try
               {
                 HttpResponse res = IDCard.doGet(host, path, method, headers, querys);
 
                 IDCardInfoBean info = (IDCardInfoBean)JSON.parseObject(EntityUtils.toString(res.getEntity()), IDCardInfoBean.class);
                 if (info == null) break label1515;
                 state = info
                   .getStatus();
 
                 if ((state != null) && 
                   (state.equals("01")))
                 {
                   IDCardDAO.insertCard(realid, info.getName());
                   tipInfo = "SUCCESS";
                   access = true;
                 } else if ((state != null) && 
                   (state.equals("02"))) {
                   tipInfo = "姓名或身份证号输入错误！";
                   access = false;
                 } else if ((state != null) && 
                   (state.equals("202"))) {
                   tipInfo = "无法验证！";
                   access = false;
                 } else if ((state != null) && 
                   (state.equals("203"))) {
                   tipInfo = "异常情况！";
                   access = false;
                 } else if ((state != null) && 
                   (state.equals("204"))) {
                   tipInfo = "姓名格式不正确！";
                   access = false;
                 } else if ((state != null) && 
                   (state.equals("205"))) {
                   tipInfo = "身份证格式不正确！";
                   access = false;
                 } else {
                   tipInfo = "验证异常，请稍后再试！";
                   access = false;
                 }
               }
               catch (Exception e) {
                 e.printStackTrace();
               }
 
             }
             catch (NumberFormatException e)
             {
               e.printStackTrace();
             } catch (ParseException e) {
               e.printStackTrace();
             }
           }
         }
       }
     } else {
       tipInfo = "姓名输入错误";
     }
     label1515: return tipInfo;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestIDCard
 * JD-Core Version:    0.6.2
 */