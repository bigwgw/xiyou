 package com.game.xiyou.logic;
 
 import com.game.xiyou.MD5;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.LoginInfo;
 import com.game.xiyou.bean.LogoutInfo;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.pay.PayDAO;
 import com.game.xiyou.pay.bean.PayDetail;
 import java.io.BufferedReader;
 import java.io.BufferedWriter;
 import java.io.InputStreamReader;
 import java.io.OutputStreamWriter;
 import java.io.UnsupportedEncodingException;
 import java.net.HttpURLConnection;
 import java.net.URL;
 import java.net.URLEncoder;
 import java.util.ArrayList;
 
 public class SynHandler
 {
   public static ArrayList<LoginInfo> loginInfoList = new ArrayList();
   public static ArrayList<LogoutInfo> logoutInfoList = new ArrayList();
   public static ArrayList<LogoutInfo> upGradeList = new ArrayList();
   public static ArrayList<LoginInfo> cardPayList = new ArrayList();
 
   public static String GAME_PORTAL_URL = "http://111.13.48.75/game_portal/";
   public static int GAME_ID = 30;
   public static final int SYNCHRONIZED_DATE = 102;
 
   public static void run()
   {
     try
     {
       updateLoginAll();
     } catch (Exception localException1) {
     }
     try {
       updateLogoutAll();
     } catch (Exception localException2) {
     }
     try {
       updateCardPayAll();
     } catch (Exception localException3) {
     }
     try {
       updateUpgradeAll();
     }
     catch (Exception localException4)
     {
     }
   }
 
   public static String URLEncode(String url)
   {
     try
     {
       url = URLEncoder.encode(url, "utf-8");
     } catch (UnsupportedEncodingException localUnsupportedEncodingException) {
     }
     return url;
   }
 
   public static void addLogin(int user_id, int roleid, int lvl, int roletype, String rolename, int cid) {
     if (FunctionSettingLogic.getHDStateFromMaster(102))
     {
       LoginInfo bean = new LoginInfo();
       bean.setGame_id(GAME_ID);
       bean.setLvl(lvl);
       bean.setRoleid(roleid);
       bean.setRolename(rolename);
       bean.setRoletype(roletype);
       bean.setSubarea(SanGuoUtil.getSubAreaId());
       bean.setUser_id(user_id);
       bean.setCid(cid);
       loginInfoList.add(bean);
     }
   }
 
   public static void addLogout(int user_id, int roleid, long onlinetimes, int lvl, int roletype, String rolename, int cid)
   {
     if (FunctionSettingLogic.getHDStateFromMaster(102))
     {
       LogoutInfo bean = new LogoutInfo();
       bean.setGame_id(GAME_ID);
       bean.setRoleid(roleid);
       bean.setSubarea(SanGuoUtil.getSubAreaId());
       bean.setUser_id(user_id);
       bean.setOnlinetimes(onlinetimes);
       bean.setLvl(lvl);
       bean.setRoletype(roletype);
       bean.setName(rolename);
       bean.setCid(cid);
       logoutInfoList.add(bean);
     }
   }
 
   public static void addUpGradeAct(int user_id, int roleid, int lvl, int roletype, String rolename)
   {
     if (FunctionSettingLogic.getHDStateFromMaster(102)) {
       LogoutInfo bean = new LogoutInfo();
       bean.setGame_id(GAME_ID);
       bean.setRoleid(roleid);
       bean.setSubarea(SanGuoUtil.getSubAreaId());
       bean.setUser_id(user_id);
       bean.setLvl(lvl);
       bean.setRoletype(roletype);
       bean.setName(rolename);
       upGradeList.add(bean);
     }
   }
 
   public static void addCardPayAct(long orderid) {
     if (FunctionSettingLogic.getHDStateFromMaster(102))
       try {
         PayDetail or = PayDAO.getPay(orderid);
         if ((or != null) && (or.getState() == 1)) {
           UserRole ur = RoleDAO.getUserRole(or.getUserid());
           if (ur != null)
             addCardPayAct(ur.getUserid(), or.getUserid(), or.getRmb(), RoleLogic.getRoleName(or.getUserid()), or.getPaytype(), or.getMoney(), or.getCid(), 
               or.getCreation_date(), orderid);
         }
       }
       catch (Exception e) {
         e.printStackTrace();
       }
   }
 
   public static void addCardPayAct(int user_id, int roleid, int rmb, String name, int payType, int money, int cid, String createDate, long orderid)
   {
     if (FunctionSettingLogic.getHDStateFromMaster(102)) {
       LoginInfo bean = new LoginInfo();
       bean.setGame_id(GAME_ID);
       bean.setRoleid(roleid);
       bean.setSubarea(SanGuoUtil.getSubAreaId());
       bean.setUser_id(user_id);
       bean.setRmb(rmb);
       bean.setRolename(name);
       bean.setPayType(payType);
       bean.setMoney(money);
       bean.setCid(cid);
       bean.setCreateDate(createDate);
       bean.setOrderid(orderid);
       cardPayList.add(bean);
     }
   }
 
   public static void updateUpgradeAll()
   {
     if ((FunctionSettingLogic.getHDStateFromMaster(102)) && (upGradeList.size() > 0))
       try {
         StringBuffer sbf = new StringBuffer();
         for (int i = 0; i < upGradeList.size(); i++) {
           LogoutInfo bean = (LogoutInfo)upGradeList.get(i);
           String sign = MD5.MD5Encode("key=HUIYUE-HF-SANGUO&user_id=" + bean.getUser_id() + "&subarea=" + bean.getSubarea() + "&roleid=" + bean.getRoleid() + "&lvl=" + bean.getLvl());
           String content = "user_id:" + bean.getUser_id() + "`B5&game_id:" + bean.getGame_id() + "`B5&subarea:" + bean.getSubarea() + "`B5&roleid:" + bean.getRoleid() + "`B5&lvl:" + 
             bean.getLvl() + "`B5&roletype:" + bean.getRoletype() + "`B5&rolename:" + URLEncoder.encode(bean.getName(), "utf-8") + "`B5&sign:" + sign;
 
           sbf.append(content + "`B1!");
         }
         upGradeList.clear();
         rtn = URLPostForSynHandler(GAME_PORTAL_URL + "/updateUpgradeAll.jsp", sbf.toString());
       }
       catch (Exception e)
       {
         String rtn;
         e.printStackTrace();
       }
   }
 
   public static void updateCardPayAll()
   {
     if ((FunctionSettingLogic.getHDStateFromMaster(102)) && (cardPayList.size() > 0))
       try {
         StringBuffer sbf = new StringBuffer();
         for (int i = 0; i < cardPayList.size(); i++) {
           LoginInfo bean = (LoginInfo)cardPayList.get(i);
           String sign = MD5.MD5Encode("key=HUIYUE-HF-SANGUO&user_id=" + bean.getUser_id() + "&subarea=" + bean.getSubarea() + "&roleid=" + bean.getRoleid() + "&rmb=" + bean.getRmb() + 
             "&cid=" + bean.getCid());
           String content = "user_id:" + bean.getUser_id() + "`B5&game_id:" + bean.getGame_id() + "`B5&subarea:" + bean.getSubarea() + "`B5&roleid:" + bean.getRoleid() + "`B5&rmb:" + 
             bean.getRmb() + "`B5&sign:" + sign + "`B5&rolename:" + URLEncoder.encode(bean.getRolename(), "utf-8") + "`B5&payType:" + bean.getPayType() + "`B5&money:" + 
             bean.getMoney() + "`B5&orderid:" + bean.getOrderid() + "`B5&cid:" + bean.getCid() + "`B5&createDate:" + URLEncoder.encode(bean.getCreateDate(), "utf-8");
 
           sbf.append(content + "`B1!");
         }
 
         cardPayList.clear();
         rtn = URLPostForSynHandler(GAME_PORTAL_URL + "/updateCardPayAll.jsp", sbf.toString());
       }
       catch (Exception e)
       {
         String rtn;
         e.printStackTrace();
       }
   }
 
   public static void updateLoginAll()
   {
     if ((FunctionSettingLogic.getHDStateFromMaster(102)) && (loginInfoList.size() > 0))
       try
       {
         StringBuffer sbf = new StringBuffer();
         for (int i = 0; i < loginInfoList.size(); i++) {
           LoginInfo bean = (LoginInfo)loginInfoList.get(i);
           String content = "user_id:" + bean.getUser_id() + "`B5&game_id:" + bean.getGame_id() + "`B5&subarea:" + bean.getSubarea() + "`B5&roleid:" + bean.getRoleid() + "`B5&lvl:" + 
             bean.getLvl() + "`B5&roletype:" + bean.getRoletype() + "`B5&rolename:" + URLEncoder.encode(bean.getRolename(), "utf-8") + "`B5&cid:" + bean.getCid();
           sbf.append(content + "`B1!");
         }
         loginInfoList.clear();
         rtn = URLPostForSynHandler(GAME_PORTAL_URL + "/updatelastloginAll.jsp", sbf.toString());
       }
       catch (Exception e)
       {
         String rtn;
         e.printStackTrace();
       }
   }
 
   public static void updateLogoutAll()
   {
     if ((FunctionSettingLogic.getHDStateFromMaster(102)) && (logoutInfoList.size() > 0))
       try
       {
         StringBuffer sbf = new StringBuffer();
         for (int i = 0; i < logoutInfoList.size(); i++) {
           LogoutInfo bean = (LogoutInfo)logoutInfoList.get(i);
           String content = "user_id:" + bean.getUser_id() + "`B5&game_id:" + bean.getGame_id() + "`B5&subarea:" + bean.getSubarea() + "`B5&roleid:" + bean.getRoleid() + "`B5&onlinetimes:" + 
             bean.getOnlinetimes() + "`B5&lvl:" + bean.getLvl() + "`B5&roletype:" + bean.getRoletype() + "`B5&rolename:" + URLEncoder.encode(bean.getName(), "utf-8") + 
             "`B5&cid:" + bean.getCid();
 
           sbf.append(content + "`B1!");
         }
         logoutInfoList.clear();
         rtn = URLPostForSynHandler(GAME_PORTAL_URL + "/updatelastlogoutAll.jsp", sbf.toString());
       }
       catch (Exception e)
       {
         String rtn;
         e.printStackTrace();
       }
   }
 
   public static String URLPostForSynHandler(String strUrl, String para)
     throws Exception
   {
     StringBuffer sb = new StringBuffer();
     String totalURL = null;
     HttpURLConnection con = null;
     BufferedReader bin = null;
     BufferedWriter bout = null;
     totalURL = strUrl;
     try
     {
       URL url = new URL(totalURL);
       con = (HttpURLConnection)url.openConnection();
       con.setDoInput(true);
       con.setDoOutput(true);
       con.setAllowUserInteraction(false);
       con.setUseCaches(false);
       con.setConnectTimeout(3000);
       con.setReadTimeout(3000);
       con.setRequestMethod("POST");
       con.setRequestProperty("Content-Type", "application/x-www-form-urlencoded;charset=GBK");
       bout = new BufferedWriter(new OutputStreamWriter(con.getOutputStream()));
       bout.write(para);
       bout.flush();
       bout.close();
       bin = new BufferedReader(new InputStreamReader(con.getInputStream()));
 
       String line = bin.readLine();
       if (line != null)
       {
         sb.append(line);
       }
     }
     finally {
       try {
         bout.close();
       } catch (Exception localException) {
       }
       try {
         bin.close();
       } catch (Exception localException1) {
       }
       try {
         con.disconnect();
       }
       catch (Exception localException2)
       {
       }
     }
     return sb.toString();
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.SynHandler
 * JD-Core Version:    0.6.2
 */