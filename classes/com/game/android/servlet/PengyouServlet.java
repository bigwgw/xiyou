 package com.game.android.servlet;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.PYQMsg;
 import com.game.xiyou.bean.PYQ_ChatRecord;
 import com.game.xiyou.bean.PYQ_GamePlayerInfo;
 import com.game.xiyou.bean.PYQ_MyGameQuan;
 import com.game.xiyou.bean.PYQ_OtherUserBean;
 import com.game.xiyou.logic.PengyouLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.sjgo5.forum.bean.UserBean;
 import com.sjgo5.wapportal.util.Tools;
 import java.io.BufferedReader;
 import java.io.BufferedWriter;
 import java.io.IOException;
 import java.io.InputStreamReader;
 import java.io.OutputStreamWriter;
 import java.io.UnsupportedEncodingException;
 import java.net.HttpURLConnection;
 import java.net.URL;
 import java.net.URLEncoder;
 import java.util.ArrayList;
 import java.util.List;
 import net.sf.json.JSONArray;
 import net.sf.json.JSONObject;
 
 public class PengyouServlet
 {
   public static final int ADD_FRIEND = 1;
   public static final int DEL_FRIEND = 2;
   public static final int AGREE_FRIEND = 3;
   public static final int REFUSE_FRIEND = 4;
   public static final int ADD_BLACK = 5;
   public static final int DEL_BLACK = 6;
   public static final int DEL_APPLY_FRIEND = 7;
   public static int pfId = SanGuoUtil.getMerId();
 
   public static final String PENGYOUSERVLET = SanGuoUtil.getPengYouServletUrl();
   public static final String HD_PENGYOUSERVLET = SanGuoUtil.getHdPengYouServletUrl();
   public static final int LOGON_PENGYOUID = 1000;
   public static final int GAME_PLAYER_INFO = 1001;
   public static final int GAME_PLAYER_LIST = 1002;
   public static final int GAME_FRIEND_LIST = 1003;
   public static final int ADD_GAME_FRIEND = 1004;
   public static final int SEARCH_GAME_PLAYER = 1005;
   public static final int FRIEND_APPLY_LIST = 1006;
   public static final int GET_IP_ADDRESS = 1007;
   public static final int UPDATE_USER_INFO = 1008;
   public static final int REBINDING_ROLE = 1009;
   public static final int SEND_PYQ_MSG = 1010;
   public static final int RECEIVE_PYQ_MSG = 1011;
   public static final int CHAT_LOG_LIST = 1012;
   public static final int BLACK_LIST = 1013;
   public static final int REMEMBER_USER_LOGIN = 1014;
   public static final int REMEMBER_USER_OFF = 1015;
   public static final int PLAYER_CORTEGES = 1016;
   public static final int UPDATE_PLAYER_CORTEGES = 1017;
   public static final int CREATE_GAME_QUAN = 1020;
   public static final int GAME_QUAN_INFO = 1022;
   public static final int GAME_QUAN_LIST = 1023;
   public static final int MY_GAME_QUAN_LIST = 1026;
   public static final int SEND_YXQ_MSG = 1027;
   public static final int RECEIVE_YXQ_MSG = 1028;
   public static final int IS_GET_YXQ_PRIZE = 1032;
   public static final int SEND_YXQ_AWARD = 1033;
 
   public static String reqLogonInfo(long gameId, int roleid, int lvl, int proviceid, int cityid, String userName, int sex, String icon, int roleType)
   {
     StringBuffer buffer = new StringBuffer();
     buffer.append("instruct=").append(1000);
     buffer.append("&gameId=").append(gameId);
     buffer.append("&roleId=").append(roleid);
     buffer.append("&roleType=").append(roleType);
     buffer.append("&roleLvl=").append(lvl);
     buffer.append("&userName=").append(getStringToEncoder(userName));
     buffer.append("&sex=").append(sex);
     buffer.append("&province=").append(proviceid);
     buffer.append("&city=").append(cityid);
     buffer.append("&icon=").append(icon);
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(PENGYOUSERVLET, buffer);
     }
     catch (IOException e)
     {
       e.printStackTrace();
     }
     if ((sTotalString != null) && (!sTotalString.equals("")) && (sTotalString.length() > 0)) {
       JSONObject json = JSONObject.fromObject(sTotalString);
       if (json != null) {
         int ret = json.getInt("ret");
         String systemMess = "";
         switch (ret) {
         case 1:
           systemMess = "注册成功！";
           break;
         case -5:
           systemMess = "注册失败！";
           break;
         case -6:
           systemMess = "参数错误！";
           break;
         case -7:
           systemMess = "平台ID错误！";
           break;
         case -9:
           systemMess = "该账号已经注册过！";
           break;
         case -8:
         case -4:
         case -3:
         case -2:
         case -1:
         case 0:
         default:
           systemMess = "错误码(" + ret + "),请联系客服!";
         }
 
         return systemMess;
       }
     }
     return "系统繁忙，请稍后再试！";
   }
 
   public static String updateUserInfo(long pyId, int lvl, int proviceid, int cityid, String userName, int age, int sex, String icon, int roleType)
   {
     StringBuffer buffer = new StringBuffer();
     buffer.append("instruct=").append(1008);
     buffer.append("&pyId=").append(pyId);
     buffer.append("&roleLvl=").append(lvl);
     buffer.append("&roleType=").append(roleType);
     buffer.append("&userName=").append(getStringToEncoder(userName));
     buffer.append("&sex=").append(sex);
     buffer.append("&province=").append(proviceid);
     buffer.append("&city=").append(cityid);
     buffer.append("&age=").append(age);
     buffer.append("&icon=").append(icon);
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(PENGYOUSERVLET, buffer);
     } catch (IOException e) {
       e.printStackTrace();
     }
     if ((sTotalString != null) && (!sTotalString.equals("")) && (sTotalString.length() > 0)) {
       JSONObject json = JSONObject.fromObject(sTotalString);
       String systemMess = "";
       if (json != null) {
         int ret = json.getInt("ret");
         switch (ret) {
         case 1:
           systemMess = "修改成功！";
           break;
         case -6:
           systemMess = "参数错误！";
           break;
         case -7:
           systemMess = "平台ID错误！";
           break;
         default:
           systemMess = "错误码(" + ret + "),请联系客服!";
         }
 
         return systemMess;
       }
     }
     return "系统繁忙，请稍后再试！";
   }
 
   public static ArrayList<PYQ_OtherUserBean> getPengyouNearList(int provice, int city, int sex, long pyId)
   {
     StringBuffer buffer = new StringBuffer();
     buffer.append("instruct=").append(1002);
     buffer.append("&provice=").append(provice);
     buffer.append("&city=").append(city);
     buffer.append("&sex=").append(sex);
     buffer.append("&pyId=").append(pyId);
 
     ArrayList playerList = new ArrayList();
 
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(PENGYOUSERVLET, buffer);
     } catch (IOException e) {
       e.printStackTrace();
     }
     if ((sTotalString != null) && (!sTotalString.equals("")) && (sTotalString.length() > 0)) {
       JSONObject jsonObject = JSONObject.fromObject(sTotalString);
       JSONArray list = jsonObject.getJSONArray("1002");
       if ((list != null) && (list.size() > 0)) {
         gamePlayerList(list, playerList);
       }
     }
     return playerList;
   }
 
   public static List<PYQ_OtherUserBean> getGameFriendList(long pyId)
   {
     StringBuffer buffer = new StringBuffer();
     buffer.append("instruct=").append(1003);
     buffer.append("&pyId=").append(pyId);
 
     List playerList = new ArrayList();
 
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(PENGYOUSERVLET, buffer);
     } catch (IOException e) {
       e.printStackTrace();
     }
     if ((sTotalString != null) && (!sTotalString.equals("")) && (sTotalString.length() > 0)) {
       JSONObject jsonObject = JSONObject.fromObject(sTotalString);
       JSONArray list = jsonObject.getJSONArray("1003");
       if ((list != null) && (list.size() > 0)) {
         gamePlayerList(list, playerList);
       }
     }
     return playerList;
   }
 
   public static List<PYQMsg> getGameApplyFriendList(long pyId)
   {
     StringBuffer buffer = new StringBuffer();
     buffer.append("instruct=").append(1006);
     buffer.append("&pyId=").append(pyId);
 
     List playerList = new ArrayList();
 
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(PENGYOUSERVLET, buffer);
     } catch (IOException e) {
       e.printStackTrace();
     }
     if ((sTotalString != null) && (!sTotalString.equals("")) && (sTotalString.length() > 0)) {
       JSONObject jsonObject = JSONObject.fromObject(sTotalString);
       if (jsonObject != null) {
         JSONArray list = null;
         try {
           list = jsonObject.getJSONArray("1006");
         } catch (Exception e) {
           list = null;
         }
 
         if ((list != null) && (list.size() > 0)) {
           for (int i = 0; i < list.size(); i++) {
             JSONObject json = list.getJSONObject(i);
             PYQMsg bean = new PYQMsg();
             try {
               bean.setFromId(json.getLong("fromId"));
               bean.setToId(json.getLong("toId"));
               bean.setFromName(json.getString("fromName"));
               bean.setToName(json.getString("toName"));
               bean.setType(json.getInt("type"));
             } catch (Exception e) {
               e.printStackTrace();
               continue;
             }
             playerList.add(bean);
           }
         }
       }
     }
     return playerList;
   }
 
   public static ArrayList<PYQ_OtherUserBean> searchGamePlayer(int province, String userName, int refurbish)
   {
     StringBuffer buffer = new StringBuffer();
     buffer.append("instruct=").append(1005);
     buffer.append("&province=").append(province);
     buffer.append("&userName=").append(getStringToEncoder(userName));
     buffer.append("&refurbish=").append(refurbish);
 
     ArrayList playerList = new ArrayList();
 
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(PENGYOUSERVLET, buffer);
     } catch (IOException e) {
       e.printStackTrace();
     }
     if ((sTotalString != null) && (!sTotalString.equals("")) && (sTotalString.length() > 0)) {
       JSONObject jsonObject = JSONObject.fromObject(sTotalString);
       JSONArray list = jsonObject.getJSONArray("1005");
       if ((list != null) && (list.size() > 0)) {
         gamePlayerList(list, playerList);
       }
     }
     return playerList;
   }
 
   public static List<PYQ_OtherUserBean> gamePlayerList(JSONArray list, List<PYQ_OtherUserBean> playerList)
   {
     for (int i = 0; i < list.size(); i++) {
       JSONObject json = list.getJSONObject(i);
       PYQ_OtherUserBean bean = new PYQ_OtherUserBean();
       try {
         bean.setId(json.getLong("id"));
         bean.setProvince(json.getInt("province"));
         bean.setCity(json.getInt("city"));
         bean.setSex(json.getInt("sex"));
         bean.setUserName(json.getString("userName"));
         bean.setRoleLvl(json.getInt("roleLvl"));
         bean.setRoleType(json.getInt("roleType"));
       } catch (Exception e) {
         e.printStackTrace();
         continue;
       }
       playerList.add(bean);
     }
     return playerList;
   }
 
   public static String addGameFriend(int type, long fromId, long toId)
   {
     StringBuffer buffer = new StringBuffer();
     buffer.append("instruct=").append(1004);
     buffer.append("&type=").append(type);
     buffer.append("&fromId=").append(fromId);
     buffer.append("&toId=").append(toId);
 
     String rtnStr = "";
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(PENGYOUSERVLET, buffer);
     } catch (IOException e) {
       e.printStackTrace();
     }
     if ((sTotalString != null) && (!sTotalString.equals("")) && (sTotalString.length() > 0)) {
       JSONObject jsonObject = JSONObject.fromObject(sTotalString);
       if (jsonObject != null) {
         int ret = jsonObject.getInt("ret");
         switch (ret) {
         case 1:
           PengyouLogic.clearPengyouCache(fromId);
           PengyouLogic.clearPengyouCache(toId);
           if (type == 1)
             rtnStr = "申请成功,请耐心等待对方回应!";
           else if (type == 2)
             rtnStr = "删除好友成功!";
           else if (type == 3)
             rtnStr = "恭喜您多了一位好友，赶快去找他聊天吧!";
           else if (type == 4)
             rtnStr = "您成功拒绝了对方!";
           else if (type == 5)
             rtnStr = "您成功把对方加入黑名单!";
           else if (type == 6)
             rtnStr = "成功将玩家移除了黑名单!";
           else if (type == 7)
             rtnStr = "成功删除申请中的好友!";
           else {
             rtnStr = "操作成功!";
           }
           break;
         case -13:
           rtnStr = "您已申请添加对方为好友,请耐心等待对方回应!";
           break;
         case -16:
           rtnStr = "对方已经是您的好友!";
           break;
         case -17:
           rtnStr = "对方已申请添加您对方为好友,去好友处回应Ta吧!";
           break;
         case -19:
           rtnStr = "该申请不存在!!";
           break;
         default:
           rtnStr = "错误码(" + ret + "),请联系客服!";
         }
       }
     }
 
     return rtnStr;
   }
 
   public static PYQ_OtherUserBean getPengyouUserInfo(long pyId)
   {
     StringBuffer buffer = new StringBuffer();
     buffer.append("instruct=").append(1001);
     buffer.append("&pyId=").append(pyId);
     PYQ_OtherUserBean bean = null;
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(PENGYOUSERVLET, buffer);
     } catch (IOException e) {
       e.printStackTrace();
     }
     if ((sTotalString != null) && (!sTotalString.equals("")) && (sTotalString.length() > 0)) {
       JSONObject json = JSONObject.fromObject(sTotalString);
       if (json != null) {
         int ret = 0;
         try {
           ret = json.getInt("ret");
         } catch (Exception localException) {
         }
         if (ret != -11) {
           bean = (PYQ_OtherUserBean)JSONObject.toBean(json, PYQ_OtherUserBean.class);
         }
       }
     }
     return bean;
   }
 
   public static PYQ_GamePlayerInfo createGameQuan(long gameId, long pyId, int type)
   {
     StringBuffer buffer = new StringBuffer();
     buffer.append("instruct=").append(1020);
     buffer.append("&type=").append(type);
     buffer.append("&gameId=").append(gameId);
     buffer.append("&pyId=").append(pyId);
     PYQ_GamePlayerInfo bean = null;
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(PENGYOUSERVLET, buffer);
     } catch (IOException e) {
       e.printStackTrace();
     }
     if ((sTotalString != null) && (!sTotalString.equals("")) && (sTotalString.length() > 0)) {
       JSONObject json = JSONObject.fromObject(sTotalString);
       if (json != null) {
         int ret = 0;
         try {
           ret = json.getInt("ret");
         }
         catch (Exception localException) {
         }
         if (ret != -11) {
           bean = (PYQ_GamePlayerInfo)JSONObject.toBean(json, PYQ_GamePlayerInfo.class);
         }
       }
     }
     return bean;
   }
 
   public static String doVisitPengyouServlet(String strUrl, StringBuffer buffer)
     throws IOException
   {
     buffer.append("&pfId=").append(pfId);
     buffer.append("&roleAreaId=").append(SanGuoUtil.getSubAreaId());
 
     StringBuffer sb = new StringBuffer();
     String totalURL = null;
     HttpURLConnection con = null;
     BufferedReader bin = null;
     BufferedWriter bout = null;
     totalURL = strUrl;
 
     URL url = new URL(totalURL);
     con = (HttpURLConnection)url.openConnection();
     con.setDoInput(true);
     con.setDoOutput(true);
     con.setAllowUserInteraction(false);
     con.setUseCaches(false);
     con.setConnectTimeout(5000);
     con.setRequestMethod("POST");
     con.setRequestProperty("Content-Type", "application/x-www-form-urlencoded;charset=GBK");
     bout = new BufferedWriter(new OutputStreamWriter(con.getOutputStream()));
     bout.write(buffer.toString());
     bout.flush();
     bout.close();
     bin = new BufferedReader(new InputStreamReader(con.getInputStream()));
     while (true) {
       String line = bin.readLine();
       if (line == null) {
         break;
       }
       sb.append(line);
     }
 
     return sb.toString();
   }
 
   public static String rebindingRole(long pyId, int roleid, int lvl, int roleType)
   {
     String result = "";
     StringBuffer buffer = new StringBuffer();
     buffer.append("instruct=").append(1009);
     buffer.append("&pyId=").append(pyId);
     buffer.append("&roleId=").append(roleid);
     buffer.append("&roleLvl=").append(lvl);
     buffer.append("&roleType=").append(roleType);
 
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(PENGYOUSERVLET, buffer);
     }
     catch (IOException e) {
       e.printStackTrace();
     }
     if ((sTotalString != null) && (!sTotalString.equals("")) && (sTotalString.length() > 0)) {
       JSONObject json = JSONObject.fromObject(sTotalString);
       if (json != null) {
         int ret = 0;
         try {
           ret = json.getInt("ret");
         }
         catch (Exception localException) {
         }
         switch (ret) {
         case 1:
           result = "恭喜您，绑定成功！";
           break;
         case -15:
           result = "不好意思，每个月只能更改绑定一次哦！";
           break;
         default:
           result = "错误码(" + ret + "),请联系客服!";
         }
       }
     }
 
     return result;
   }
 
   public static String sendPYQMsg(PYQMsg msg)
   {
     String result = "";
     if (msg == null) {
       return "消息发送失败！";
     }
     StringBuffer buffer = new StringBuffer();
     buffer.append("instruct=").append(1010);
     buffer.append("&fromId=").append(msg.getFromId());
     buffer.append("&fromName=").append(getStringToEncoder(msg.getFromName()));
     buffer.append("&toId=").append(msg.getToId());
     buffer.append("&toName=").append(getStringToEncoder(msg.getToName()));
     buffer.append("&type=").append(msg.getType());
     buffer.append("&content=").append(getStringToEncoder(msg.getContent()));
 
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(PENGYOUSERVLET, buffer);
     }
     catch (IOException e) {
       e.printStackTrace();
     }
     if ((sTotalString != null) && (!sTotalString.equals("")) && (sTotalString.length() > 0)) {
       JSONObject json = JSONObject.fromObject(sTotalString);
       if (json != null) {
         int ret = 0;
         try {
           ret = json.getInt("ret");
         }
         catch (Exception localException) {
         }
         switch (ret) {
         case 1:
           break;
         default:
           result = "错误码(" + ret + "),请联系客服!";
         }
       }
     }
 
     return result;
   }
 
   public static ArrayList<PYQMsg> receivePYQMsg(long pyId)
   {
     StringBuffer buffer = new StringBuffer();
     ArrayList msgs = new ArrayList();
     buffer.append("instruct=").append(1011);
     buffer.append("&pyId=").append(pyId);
 
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(PENGYOUSERVLET, buffer);
     }
     catch (IOException e) {
       e.printStackTrace();
     }
 
     if ((sTotalString != null) && (!sTotalString.equals("")) && (sTotalString.length() > 0)) {
       JSONObject json = JSONObject.fromObject(sTotalString);
       if (json != null) {
         JSONArray list = json.getJSONArray("1011");
         if ((list != null) && (list.size() > 0)) {
           for (int i = 0; i < list.size(); i++)
           {
             JSONObject obj = list.getJSONObject(i);
 
             PYQMsg msg = new PYQMsg();
             msg.setFromId(obj.getLong("fromId"));
             msg.setToId(obj.getLong("toId"));
             msg.setType(obj.getInt("type"));
             msg.setStatus(obj.getInt("status"));
             msg.setIs_new(obj.getBoolean("is_new"));
             msg.setContent(obj.getString("content"));
             msg.setCreationDate(obj.getString("creationDate"));
             msg.setFromName(obj.getString("fromName"));
             msg.setToName(obj.getString("toName"));
             msgs.add(msg);
           }
         }
       }
     }
     return msgs;
   }
 
   public static List<PYQMsg> getPengYouChatList(long fromId, long toId)
   {
     StringBuffer buffer = new StringBuffer();
     List msgs = null;
     buffer.append("instruct=").append(1012);
     buffer.append("&fromId=").append(fromId);
     buffer.append("&toId=").append(toId);
 
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(PENGYOUSERVLET, buffer);
     }
     catch (IOException e) {
       e.printStackTrace();
     }
 
     if ((sTotalString != null) && (!sTotalString.equals("")) && (sTotalString.length() > 0)) {
       JSONObject json = JSONObject.fromObject(sTotalString);
       if (json != null) {
         JSONArray list = json.getJSONArray("1012");
         if ((list != null) && (list.size() > 0)) {
           msgs = new ArrayList();
           for (int i = 0; i < list.size(); i++)
           {
             JSONObject obj = list.getJSONObject(i);
 
             PYQMsg msg = new PYQMsg();
             msg.setFromId(obj.getLong("fromId"));
             msg.setToId(obj.getLong("toId"));
             msg.setFromName(obj.getString("fromName"));
             msg.setToName(obj.getString("toName"));
             msg.setType(obj.getInt("type"));
             msg.setIs_new(obj.getBoolean("is_new"));
             msg.setContent(obj.getString("content"));
             msg.setCreationDate(obj.getString("creationDate"));
 
             msgs.add(msg);
           }
         }
       }
     }
     return msgs;
   }
 
   public static List<String[]> getYXQBlackList(long pyId)
   {
     StringBuffer buffer = new StringBuffer();
     List playerList = new ArrayList();
     buffer.append("instruct=").append(1013);
     buffer.append("&pyId=").append(pyId);
 
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(PENGYOUSERVLET, buffer);
     }
     catch (IOException e) {
       e.printStackTrace();
     }
     if ((sTotalString != null) && (!sTotalString.equals("")) && (sTotalString.length() > 0)) {
       JSONObject jsonObject = JSONObject.fromObject(sTotalString);
       if (jsonObject != null) {
         JSONArray list = jsonObject.getJSONArray("1013");
         if ((list != null) && (list.size() > 0)) {
           for (int i = 0; i < list.size(); i++) {
             JSONObject json = list.getJSONObject(i);
             String[] ss = new String[3];
             try {
               ss[0] = json.getLong("blackId");
               ss[1] = json.getString("userName");
               ss[2] = json.getInt("state");
             } catch (Exception e) {
               e.printStackTrace();
               continue;
             }
             playerList.add(ss);
           }
         }
       }
     }
     return playerList;
   }
 
   public static PYQ_GamePlayerInfo rememberUserLoginInn(Session ses)
   {
     ses.removeAttribute("PYQ_ID");
     ses.removeAttribute("PYQ_NAME");
     ses.removeAttribute("PYQ_USERINFO");
 
     String gameId = ses.getUserBean().getMerchant_user();
 
     StringBuffer buffer = new StringBuffer();
     buffer.append("instruct=").append(1014);
     buffer.append("&gameId=").append(gameId);
     buffer.append("&roleId=").append(ses.getRoleid());
     buffer.append("&roleLvl=").append(User.getLvl(ses.getRoleid()));
     buffer.append("&roleType=").append(User.getRoleType(ses.getSid()));
 
     PYQ_GamePlayerInfo bean = null;
 
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(PENGYOUSERVLET, buffer);
     } catch (IOException e) {
       e.printStackTrace();
     }
     if ((sTotalString != null) && (!sTotalString.equals("")) && (sTotalString.length() > 0)) {
       JSONObject json = JSONObject.fromObject(sTotalString);
       if (json != null) {
         bean = (PYQ_GamePlayerInfo)JSONObject.toBean(json, PYQ_GamePlayerInfo.class);
         if ((bean != null) && (bean.getId() > 0L)) {
           ses.setAttribute("PYQ_ID", Long.valueOf(bean.getId()));
           ses.setAttribute("PYQ_NAME", bean.getUserName());
           ses.setAttribute("PYQ_USERINFO", bean);
         }
       }
     }
     return bean;
   }
 
   public static void rememberUserLoginOff(Session ses)
   {
     String gameId = ses.getUserBean().getMerchant_user();
     long pyId = User.getPyId(ses.getRoleid()).longValue();
 
     StringBuffer buffer = new StringBuffer();
     buffer.append("instruct=").append(1015);
     buffer.append("&gameId=").append(gameId);
     buffer.append("&roleId=").append(ses.getRoleid());
     buffer.append("&pyId=").append(pyId);
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(PENGYOUSERVLET, buffer);
     }
     catch (IOException e) {
       e.printStackTrace();
     }
     if ((sTotalString != null) && (!sTotalString.equals(""))) sTotalString.length();
   }
 
   public static String createGameQuan(Long pyId, String yxqName)
   {
     StringBuffer buffer = new StringBuffer();
     buffer.append("instruct=").append(1020);
     buffer.append("&pyId=").append(pyId);
     buffer.append("&name=").append(getStringToEncoder(yxqName));
 
     String result = "";
 
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(PENGYOUSERVLET, buffer);
     }
     catch (IOException e) {
       e.printStackTrace();
     }
     if ((sTotalString != null) && (!sTotalString.equals("")) && (sTotalString.length() > 0)) {
       JSONObject json = JSONObject.fromObject(sTotalString);
       if (json != null) {
         int ret = 0;
         try {
           ret = json.getInt("ret");
         } catch (Exception localException) {
         }
         switch (ret) {
         case 1:
           result = "创建成功！";
           break;
         default:
           result = "错误码(" + ret + "),请联系客服!";
         }
       }
     }
 
     return result;
   }
 
   public static List<PYQ_MyGameQuan> getMyGameYouXiQuanList(Long pyId) {
     StringBuffer buffer = new StringBuffer();
     List list = new ArrayList();
     buffer.append("instruct=").append(1026);
     buffer.append("&pyId=").append(pyId);
 
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(PENGYOUSERVLET, buffer);
     }
     catch (IOException e) {
       e.printStackTrace();
     }
     if ((sTotalString != null) && (!sTotalString.equals("")) && (sTotalString.length() > 0)) {
       JSONObject jsonObject = JSONObject.fromObject(sTotalString);
       if (jsonObject != null) {
         JSONArray arrayList = jsonObject.getJSONArray("1026");
         if ((arrayList != null) && (arrayList.size() > 0)) {
           for (int i = 0; i < arrayList.size(); i++) {
             JSONObject json = arrayList.getJSONObject(i);
             try {
               PYQ_MyGameQuan gameQuan = new PYQ_MyGameQuan();
               gameQuan.setId(json.getLong("id"));
               gameQuan.setName(json.getString("name"));
               gameQuan.setStatus(json.getInt("status"));
               list.add(gameQuan);
             } catch (Exception e) {
               e.printStackTrace();
             }
           }
         }
       }
     }
 
     return list;
   }
 
   public static PYQ_MyGameQuan getGameYouxiQuanInfo(int qId)
   {
     StringBuffer buffer = new StringBuffer();
     buffer.append("instruct=").append(1022);
     buffer.append("&q_id=").append(qId);
     PYQ_MyGameQuan bean = null;
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(PENGYOUSERVLET, buffer);
     }
     catch (IOException e) {
       e.printStackTrace();
     }
     if ((sTotalString != null) && (!sTotalString.equals("")) && (sTotalString.length() > 0)) {
       JSONObject json = JSONObject.fromObject(sTotalString);
       if (json != null) {
         bean = (PYQ_MyGameQuan)JSONObject.toBean(json, PYQ_MyGameQuan.class);
       }
     }
     return bean;
   }
 
   public static List<PYQ_ChatRecord> getGameQuanChat(int qId, int begin, int length) {
     StringBuffer buffer = new StringBuffer();
     buffer.append("instruct=").append(1028);
     buffer.append("&q_id=").append(qId);
     buffer.append("&begin=").append(begin);
     buffer.append("&length=").append(length);
 
     List list = new ArrayList();
 
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(PENGYOUSERVLET, buffer);
     }
     catch (IOException e) {
       e.printStackTrace();
     }
     if ((sTotalString != null) && (!sTotalString.equals("")) && (sTotalString.length() > 0)) {
       JSONObject jsonObject = JSONObject.fromObject(sTotalString);
       if (jsonObject != null) {
         JSONArray arrayList = jsonObject.getJSONArray("1028");
         if ((arrayList != null) && (arrayList.size() > 0)) {
           for (int i = 0; i < arrayList.size(); i++) {
             JSONObject json = arrayList.getJSONObject(i);
             try {
               PYQ_ChatRecord chatRecord = new PYQ_ChatRecord();
               chatRecord.setFromId(json.getLong("fromId"));
               chatRecord.setFromName(json.getString("fromName"));
               chatRecord.setContent(json.getString("content"));
               chatRecord.setCreation_date(json.getString("creation_date"));
               list.add(chatRecord);
             } catch (Exception e) {
               e.printStackTrace();
             }
           }
         }
       }
     }
 
     return list;
   }
 
   public static String sendYXQMsg(long q_id, long fromId, String fromName, String content)
   {
     String result = "";
 
     StringBuffer buffer = new StringBuffer();
     buffer.append("instruct=").append(1027);
     buffer.append("&q_id=").append(q_id);
     buffer.append("&fromId=").append(fromId);
     buffer.append("&fromName=").append(getStringToEncoder(fromName));
     buffer.append("&content=").append(getStringToEncoder(content));
 
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(PENGYOUSERVLET, buffer);
     }
     catch (IOException e) {
       e.printStackTrace();
     }
     if ((sTotalString != null) && (!sTotalString.equals("")) && (sTotalString.length() > 0)) {
       JSONObject json = JSONObject.fromObject(sTotalString);
       if (json != null) {
         int ret = 0;
         try {
           ret = json.getInt("ret");
         }
         catch (Exception localException) {
         }
         switch (ret) {
         case 1:
           result = "发送成功！";
           break;
         default:
           result = "错误码(" + ret + "),请联系客服!";
         }
       }
     }
 
     return result;
   }
 
   public static ArrayList<CortegeBean> getPengyouPlayerFightCorteges(long otherId)
   {
     StringBuffer buffer = new StringBuffer();
     buffer.append("instruct=").append(1016);
     buffer.append("&pyId=").append(otherId);
 
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(PENGYOUSERVLET, buffer);
     }
     catch (IOException e) {
       e.printStackTrace();
     }
     ArrayList list = new ArrayList();
 
     if ((sTotalString != null) && (!sTotalString.equals("")) && (sTotalString.length() > 0)) {
       JSONObject jsonObject = JSONObject.fromObject(sTotalString);
       if (jsonObject != null) {
         JSONArray arrayList = jsonObject.getJSONArray("1016");
         if ((arrayList != null) && (arrayList.size() > 0)) {
           for (int i = 0; i < arrayList.size(); i++) {
             JSONObject json = arrayList.getJSONObject(i);
             try {
               CortegeBean bean = new CortegeBean();
               bean.setId(json.getInt("id"));
               bean.setName(json.getString("name"));
               bean.setPic(json.getString("pic"));
               bean.setHp_ini(json.getInt("hp_ini"));
               bean.setAp_ini(json.getInt("ap_ini"));
               bean.setSp_ini(json.getInt("sp_ini"));
               bean.setMp_ini(json.getInt("mp_ini"));
               bean.setLvl(json.getInt("lvl"));
               bean.setSort(json.getInt("sort"));
               bean.setCzl(Tools.getFloat(json.getString("czl")));
               bean.setRoletype(json.getInt("roletype"));
               bean.setDescr(json.getString("descr"));
               list.add(bean);
             } catch (Exception e) {
               e.printStackTrace();
             }
           }
         }
       }
     }
 
     return list;
   }
 
   public static void updatePlayerCortege(CortegeBean bean, long pyId, int pos) {
     StringBuffer buffer = new StringBuffer();
     buffer.append("instruct=").append(1017);
     buffer.append("&pyId=").append(pyId);
     buffer.append("&cortege_id=").append(bean.getId());
     buffer.append("&roletype=").append(bean.getRoletype());
     buffer.append("&name=").append(getStringToEncoder(bean.getName()));
     buffer.append("&pic=").append(bean.getPic());
     buffer.append("&lvl=").append(bean.getLvl());
     buffer.append("&hp_ini=").append(bean.getHp_ini());
     buffer.append("&mp_ini=").append(bean.getMp_ini());
     buffer.append("&ap_ini=").append(bean.getAp_ini());
     buffer.append("&sp_ini=").append(bean.getSp_ini());
     buffer.append("&czl=").append(bean.getCzl());
     buffer.append("&pos=").append(pos);
     buffer.append("&sort=").append(bean.getSort());
 
     String type = "";
     if (bean.getId() > 0) {
       int[] ppa = { bean.getHp_p(), bean.getMp_p(), bean.getAp_p(), bean.getSp_p() };
       int[] ppa_t = { 0, 1, 2, 3 };
       for (int j = 0; j < ppa.length; j++)
       {
         for (int i = 0; i < ppa.length; i++)
         {
           if ((j != i) && (ppa[j] > ppa[i]))
           {
             int t = ppa[i];
             ppa[i] = ppa[j];
             ppa[j] = t;
 
             t = ppa_t[i];
             ppa_t[i] = ppa_t[j];
             ppa_t[j] = t;
           }
 
         }
 
       }
 
       if (ppa[0] == bean.getLvl() * 5)
       {
         switch (ppa_t[0])
         {
         case 0:
           type = "气血型";
           break;
         case 1:
           type = "精力型";
           break;
         case 2:
           type = "攻击型";
           break;
         case 3:
           type = "速度型";
         default:
           break;
         }
       }
       else {
         String[] t_name = { "血", "精", "攻", "速" };
         type = t_name[ppa_t[0]] + t_name[ppa_t[1]] + "型";
       }
     }
 
     buffer.append("&descr=").append(getStringToEncoder(type));
 
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(PENGYOUSERVLET, buffer);
     } catch (IOException e) {
       e.printStackTrace();
     }
   }
 
   public static String getStringToEncoder(String str)
   {
     try {
       str = URLEncoder.encode(str, "utf-8");
     } catch (UnsupportedEncodingException e1) {
       e1.printStackTrace();
     }
     return str;
   }
 
   public static int[] getIpAdress(String ip) {
     int[] addressId = (int[])null;
 
     StringBuffer buffer = new StringBuffer();
     buffer.append("instruct=").append(1007);
     buffer.append("&ip=").append(ip);
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(PENGYOUSERVLET, buffer);
       if ((sTotalString != null) && (!sTotalString.equals("")) && (sTotalString.length() > 0)) {
         JSONObject json = JSONObject.fromObject(sTotalString);
         if (json != null) {
           int ret = json.getInt("ret");
           if (ret == 1) {
             addressId = new int[3];
             String area = json.getString("area");
             if (area != null) {
               String[] str = (String[])null;
               String province = "";
               String city = "";
 
               if ((area.contains("省")) && (area.contains("市"))) {
                 str = area.split("省");
                 province = str[0];
                 city = str[1];
                 int proviceid = PengyouLogic.getProviceId(province);
                 if (proviceid > 0) {
                   int cityid = PengyouLogic.getCityId(city, proviceid);
                   addressId[0] = proviceid;
                   addressId[1] = cityid;
                 }
 
               }
 
             }
 
           }
 
         }
 
       }
 
     }
     catch (IOException e)
     {
       e.printStackTrace();
     }
 
     return addressId;
   }
 
   public static int sendYXQAward(int instruct, long pyId, int roleid, int type)
   {
     StringBuffer buffer = new StringBuffer();
     if (instruct == 1) {
       buffer.append("instruct=").append(1032);
     } else {
       buffer.append("instruct=").append(1033);
       buffer.append("&role_id=").append(roleid);
     }
     buffer.append("&pyId=").append(pyId);
     buffer.append("&type=").append(type);
 
     String sTotalString = "";
     try {
       sTotalString = doVisitPengyouServlet(HD_PENGYOUSERVLET, buffer);
     } catch (IOException e) {
       e.printStackTrace();
     }
     if ((sTotalString != null) && (!sTotalString.equals("")) && (sTotalString.length() > 0)) {
       JSONObject json = JSONObject.fromObject(sTotalString);
       if (json != null) {
         int ret = 0;
         try {
           ret = json.getInt("rtn");
         } catch (Exception localException) {
         }
         return ret;
       }
     }
     return 0;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.android.servlet.PengyouServlet
 * JD-Core Version:    0.6.2
 */