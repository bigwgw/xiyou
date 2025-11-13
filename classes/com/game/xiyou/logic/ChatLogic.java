 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.ChatActionBean;
 import com.game.xiyou.bean.ChatInfo;
 import com.game.xiyou.bean.ChatRecord;
 import com.game.xiyou.bean.LockRoleBean;
 import com.game.xiyou.bean.OffMessage;
 import com.game.xiyou.bean.PrivateChat;
 import com.game.xiyou.bean.UserInfo;
 import com.game.xiyou.db.ChatDAO;
 import com.game.xiyou.manager.Session;
 import com.mag8.cache.engine.FluctuantCache;
 import com.mag8.cache.engine.PermanentCache;
 import com.sjgo5.forum.Util;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.Enumeration;
 import java.util.Hashtable;
 import javax.servlet.http.HttpServletResponse;
 public class ChatLogic
 {
   private static Hashtable userLastView = new Hashtable();
 
   private static Hashtable privatechats = new Hashtable();
 
   private static Hashtable chats = new Hashtable();
 
   private static long rid = 0L;
 
   public static int Chat_Timeout = 0;
 
   public static int Chat_NeedLvl = 5;
 
   public static int Chat_lvl_limit = 20;
 
   public static void insertChatActionLog(int id, int send_role_id, int receive_role_id)
   {
     ChatDAO.insertChatActionLogDAO(id, send_role_id, receive_role_id);
   }
 
   public static ArrayList<ChatActionBean> getChatAction()
   {
     ArrayList list = null;
     String key = "getChatAction";
     if ((list = (ArrayList)PermanentCache.getInstance()
       .getCacheObject(key)) == null) {
       list = ChatDAO.getChatActionDAO();
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static long getArenachatlast(int roleid) {
     return getUserLastChatView(roleid, "Arenachatlast");
   }
 
   public static long getPrivatechatlast(int roleid) {
     return getUserLastChatView(roleid, "Privatechatlast");
   }
 
   public static long getWordchatlast(int roleid) {
     return getUserLastChatView(roleid, "Wordchatlast");
   }
 
   public static long getCorpschatlast(int roleid) {
     return getUserLastChatView(roleid, "Corpschatlast");
   }
 
   public static long getRelegionchatlast(int roleid) {
     return getUserLastChatView(roleid, "Relegionchatlast");
   }
 
   public static long getTeamchatlast(int roleid) {
     return getUserLastChatView(roleid, "Teamchatlast");
   }
 
   public static long getScenechatlast(int roleid) {
     return getUserLastChatView(roleid, "Scenechatlast");
   }
 
   public static long getWordHightchatlast(int roleid) {
     return getUserLastChatView(roleid, "WordHightchatlast");
   }
 
   public static long getLastSendChatTime(int roleid) {
     return getUserLastChatView(roleid, "LastSendChatTime");
   }
 
   public static long getCommercechatlast(int roleid) {
     return getUserLastChatView(roleid, "Commercechatlast");
   }
 
   private static long getUserLastChatView(int roleid, String key) {
     try {
       return ((Long)userLastView.get(key + "|" + roleid)).longValue(); } catch (NullPointerException e) {
     }
     return 0L;
   }
 
   public static void setCommercechatlast(int roleid)
   {
     setUserLastChatView(roleid, "Commercechatlast");
   }
 
   public static void setArenachatlast(int roleid) {
     setUserLastChatView(roleid, "Arenachatlast");
   }
 
   public static void setPrivatechatlast(int roleid) {
     setUserLastChatView(roleid, "Privatechatlast");
   }
 
   public static void setWordchatlast(int roleid) {
     setUserLastChatView(roleid, "Wordchatlast");
   }
 
   public static void setCorpschatlast(int roleid) {
     setUserLastChatView(roleid, "Corpschatlast");
   }
 
   public static void setRelegionchatlast(int roleid) {
     setUserLastChatView(roleid, "Relegionchatlast");
   }
 
   public static void setTeamchatlast(int roleid) {
     setUserLastChatView(roleid, "Teamchatlast");
   }
 
   public static void setScenechatlast(int roleid) {
     setUserLastChatView(roleid, "Scenechatlast");
   }
 
   public static void setWordHightchatlast(int roleid) {
     setUserLastChatView(roleid, "WordHightchatlast");
   }
 
   private static void setUserLastChatView(int roleid, String key) {
     userLastView.put(key + "|" + roleid, Long.valueOf(System.currentTimeMillis()));
   }
 
   public static void clearLastChatTime(int roleid) {
     if (userLastView.containsKey("chatinfo|" + roleid))
       userLastView.remove("chatinfo|" + roleid);
   }
 
   public static void setLastChatTime(int roleid)
   {
     ChatInfo info = null;
     if (userLastView.containsKey("chatinfo|" + roleid)) {
       info = (ChatInfo)userLastView.get("chatinfo|" + roleid);
     } else {
       info = new ChatInfo();
       userLastView.put("chatinfo|" + roleid, info);
     }
     info.setLastchattime(System.currentTimeMillis());
   }
 
   public static void setLastChatContent(int roleid, String content) {
     ChatInfo info = null;
     if (userLastView.containsKey("chatinfo|" + roleid)) {
       info = (ChatInfo)userLastView.get("chatinfo|" + roleid);
     } else {
       info = new ChatInfo();
       userLastView.put("chatinfo|" + roleid, info);
     }
     info.setLastchatconten(content);
   }
 
   public static ChatInfo getChatInfo(int roleid) {
     if (userLastView.containsKey("chatinfo|" + roleid)) {
       return (ChatInfo)userLastView.get("chatinfo|" + roleid);
     }
     return null;
   }
 
   public static void addWordChatForGMCln(String content)
   {
     addChat("wordchat", 1001, "系统", 0, "", content);
 
     chats.put("wordHightLevelChat|lasttime", Long.valueOf(System.currentTimeMillis()));
   }
 
   public static void addWorldChat(String content, int add_type, int addid, String descr)
   {
     if ((content != null) && (content.trim().length() > 0))
       addChat("wordchat", 1000, "系统", 0, "", content, add_type, addid, descr);
   }
 
   public static void addPrivateChat(int fuserid, String fname, int tuserid, String tname, String content, String date)
   {
     if ((content != null) && (content.trim().length() > 0))
     {
       ChatRecord chat = new ChatRecord(fuserid, fname, tuserid, tname, 
         content, date);
       addPrivateChat("PrivateChat|" + fuserid, chat, tuserid, true);
       if ((fuserid == 1000) || (fuserid == 1001) || (User.getLvl(fuserid) >= Chat_lvl_limit) || (Mine_Logic.hasPay(fuserid)))
         if ((tuserid == 1001) || (tuserid == 1008) || 
           (SiteLogic.getUserWhere(tuserid) == null)) {
           SanGuoLogic.insertOffmessage(fuserid, fname, tuserid, content);
         } else {
           addPrivateChat("PrivateChat|" + tuserid, chat, fuserid, true);
           SanGuoLogic.insertMessage(fuserid, fname, tuserid, content);
         }
     }
   }
 
   public static void addPrivateChat_s(int fuserid, String fname, int tuserid, String tname, String content, String date)
   {
     if ((content != null) && (content.trim().length() > 0))
     {
       ChatRecord chat = new ChatRecord(fuserid, fname, tuserid, tname, 
         content, date);
 
       if ((tuserid == 1001) || 
         (SiteLogic.getUserWhere(tuserid) == null)) {
         SanGuoLogic.insertOffmessage(fuserid, fname, tuserid, content);
       } else {
         addPrivateChat("PrivateChat|" + tuserid, chat, fuserid, true);
         SanGuoLogic.insertMessage(fuserid, fname, tuserid, content);
       }
     }
   }
 
   public static void addPrivateChat(int fuserid, String fname, int tuserid, String tname, String content)
   {
     addPrivateChat(fuserid, fname, tuserid, tname, content, 
       Util.formatTime(new Date().getTime(), "HH:mm"));
   }
 
   public static void sendSysMessToAllPlayer(String content)
   {
     SanGuoLogic.insertSystemMessage(content);
     FluctuantCache.getInstance().terminateCacheObject(
       "getSystemMessageLastId");
     for (Enumeration e = Session.getSessions(); e.hasMoreElements(); ) {
       Session sess = (Session)e.nextElement();
       if (sess != null) {
         addToCachePrivateChat(1000, "系统信息", sess.getRoleid(), "", 
           content, Util.formatTime(new Date().getTime(), 
           "HH:mm"), true);
 
         SanGuoLogic.updateUserLastSysMessageId(sess.getRoleid());
       }
     }
   }
 
   public static void addSystemMessage(int tuserid, String content)
   {
     addPrivateChat(1000, "系统信息", tuserid, "", content);
   }
 
   private static void addPrivateChat(String key, ChatRecord chat, int frienduserid, boolean isnew)
   {
     Hashtable mychats = null;
     if (privatechats.containsKey(key)) {
       mychats = (Hashtable)privatechats.get(key);
     }
     if (mychats == null) {
       mychats = new Hashtable();
       privatechats.put(key, mychats);
     }
     PrivateChat privatechat = (PrivateChat)mychats.get(Integer.valueOf(frienduserid));
     if (privatechat == null) {
       privatechat = new PrivateChat();
       if (chat.getFuserid() == frienduserid)
         privatechat.setName(chat.getFname());
       else {
         privatechat.setName(chat.getTname());
       }
       privatechat.setUserid(frienduserid);
       mychats.put(Integer.valueOf(frienduserid), privatechat);
     }
     privatechat.add(chat, isnew);
   }
 
   public static void addToCachePrivateChat(int fuserid, String fname, int tuserid, String tname, String content, String date, boolean isnew)
   {
     if ((content != null) && (content.trim().length() > 0)) {
       content = SanGuoUtil.replaceChatFace(content);
       ChatRecord chat = new ChatRecord(fuserid, fname, tuserid, tname, 
         content, date);
       addPrivateChat("PrivateChat|" + tuserid, chat, fuserid, isnew);
     }
   }
 
   public static void clearPrivateChats(int roleid) {
     if (privatechats.containsKey("PrivateChat|" + roleid))
       privatechats.remove("PrivateChat|" + roleid);
   }
 
   public static Hashtable getPrivateChat(int roleid)
   {
     if (privatechats.containsKey("PrivateChat|" + roleid)) {
       return (Hashtable)privatechats.get("PrivateChat|" + roleid);
     }
     return null;
   }
 
   public static int getNewPrivateMessUserId(int roleid) {
     int fuserid = 0;
     Hashtable mychats = null;
     if (privatechats.containsKey("PrivateChat|" + roleid)) {
       mychats = (Hashtable)privatechats.get("PrivateChat|" + roleid);
     }
     if (mychats != null) {
       for (Enumeration e = mychats.elements(); e.hasMoreElements(); ) {
         PrivateChat chat = (PrivateChat)e.nextElement();
         if (chat.hasNew()) {
           fuserid = chat.getUserid();
           break;
         }
       }
     }
     return fuserid;
   }
 
   public static void initPrivateMessage(int roleid, int fuserid, String name)
   {
     if (roleid != 1001) {
       ArrayList<OffMessage> messageList = SanGuoLogic.getMyMessage(
         roleid, fuserid);
       if (messageList.size() > 0)
       {
         for (OffMessage mess : messageList)
           if (mess.getTo_rid() == roleid)
             addToCachePrivateChat(mess.getFrom_rid(), 
               mess.getFrom_username(), mess.getTo_rid(), 
               name, mess.getMessage(), Util.getFormatDate(
               mess.getCreation_date(), "HH:mm"), 
               mess.getOffmessage() == 1);
           else
             addToCachePrivateChat(mess.getTo_rid(), "我", 
               mess.getFrom_rid(), name, mess.getMessage(), 
               Util.getFormatDate(mess.getCreation_date(), 
               "HH:mm"), false);
       }
     }
   }
 
   public static ArrayList<ChatRecord> getPrivateChat(int roleid, int frienduserid)
   {
     Hashtable mychats = null;
     ArrayList chats = null;
     if (privatechats.containsKey("PrivateChat|" + roleid)) {
       mychats = (Hashtable)privatechats.get("PrivateChat|" + roleid);
     }
     if ((mychats != null) && (mychats.containsKey(Integer.valueOf(frienduserid)))) {
       PrivateChat chat = (PrivateChat)mychats.get(Integer.valueOf(frienduserid));
       chats = chat.getRecord();
       chat.setHasNew(false);
     }
     return chats;
   }
 
   public static ArrayList<ChatRecord> getTeamChat(String teamkey, int begin, int length)
   {
     ArrayList temp = getChat("teamchat|" + teamkey);
     ArrayList list = new ArrayList();
     if (temp != null) {
       for (int i = temp.size() - 1 - begin * length; (i >= 0) && 
         (length > 0); 
         length--) {
         list.add((ChatRecord)temp.get(i));
 
         i--;
       }
     }
 
     return list;
   }
 
   public static void clearTeamChats(String key) {
     if (chats.containsKey("teamchat|" + key)) {
       chats.remove("teamchat|" + key);
       chats.remove("teamchat|" + key + "|" + "lasttime");
     }
   }
 
   public static long getTeamLastChat(String teamkey)
   {
     try {
       return ((Long)chats.get("teamchat|" + teamkey + "|" + "lasttime")).longValue(); } catch (NullPointerException e) {
     }
     return 0L;
   }
 
   public static ArrayList<ChatRecord> getCorpsChat(int corps, int begin, int length)
   {
     ArrayList temp = getChat("corpschat|" + corps);
     ArrayList list = new ArrayList();
     if (temp != null) {
       for (int i = temp.size() - 1 - begin * length; (i >= 0) && 
         (length > 0); 
         length--) {
         list.add((ChatRecord)temp.get(i));
 
         i--;
       }
     }
 
     return list;
   }
 
   public static long getCorpsLastChat(int corps) {
     try {
       return ((Long)chats.get("corpschat|" + corps + "|" + "lasttime")).longValue(); } catch (NullPointerException e) {
     }
     return 0L;
   }
 
   public static boolean sendWordChat(String content)
   {
     addChat("wordchat", 1000, "系统", 0, "", content);
     return true;
   }
 
   public static ArrayList<ChatRecord> getWordChat(int begin, int length) {
     ArrayList temp = getChat("wordchat");
     ArrayList list = new ArrayList();
     if (temp != null) {
       for (int i = temp.size() - 1 - begin * length; (i >= 0) && 
         (length > 0); 
         length--) {
         list.add((ChatRecord)temp.get(i));
 
         i--;
       }
     }
 
     return list;
   }
 
   public static long getWordHightLevelLastChat() {
     try {
       return ((Long)chats.get("wordHightLevelChat|lasttime")).longValue(); } catch (NullPointerException e) {
     }
     return 0L;
   }
 
   public static long getWordLastChat()
   {
     try {
       return ((Long)chats.get("wordchat|lasttime")).longValue(); } catch (NullPointerException e) {
     }
     return 0L;
   }
 
   public static void addAreaChat(int area, int fuserid, String fname, String content, int add_type, int addid, String descr)
   {
     if ((content != null) && (content.trim().length() > 0))
     {
       area = 3;
 
       addChat("areachat|" + area, fuserid, fname, 0, "", content, add_type, addid, descr);
     }
   }
 
   public static void addAreaChat(int area, int fuserid, String fname, String content)
   {
     if ((content != null) && (content.trim().length() > 0))
     {
       if (area == 0) {
         area = 1;
       }
 
       addChat("areachat|" + area, fuserid, fname, 0, "", content);
     }
   }
 
   public static String allowChat(int roleid, String content) {
     ChatInfo info = getChatInfo(roleid);
     if (info == null) {
       info = new ChatInfo();
       userLastView.put("chatinfo|" + roleid, info);
     }
     if (System.currentTimeMillis() - info.getLastMinute() > 60000L) {
       info.setLastMinute(System.currentTimeMillis());
       info.setTimes(0);
     }
     if (System.currentTimeMillis() - info.getLastchattime() > 10000L) {
       if (info.getTimes() < 5) {
         if (RoleLogic.allowChat(roleid)) {
           if ((content != null) && (info.getLastchatconten() != null) && 
             (!content.equals(info.getLastchatconten())))
           {
             setLastChatTime(roleid);
             setLastChatContent(roleid, content);
             info.setTimes(info.getTimes() + 1);
           } else {
             return "";
           }
         } else {
           LockRoleBean bean = 
             RoleLogic.getLockChatInfo(roleid);
           return "您因言语不当或在公共频道发布买卖信息被禁言" + 
             bean.getTime() + 
             "分钟，还有" + 
             RoleLogic.getLockEndTime(bean.getLockdate(), bean
             .getTime()) + "禁言结束";
         }
       }
       else return "请不要说话太快";
     }
     else {
       return "请不要说话太快";
     }
     return null;
   }
 
   public static ArrayList<ChatRecord> getSceneChat(int area, int begin, int length, int siteid)
   {
     area = 3;
 
     ArrayList temp = getChat("areachat|" + area);
 
     if (Chat_Timeout > 0)
     {
       long timeout_limit = 30000L;
       switch (Chat_Timeout)
       {
       case 1:
         timeout_limit = 10000L;
         break;
       case 2:
         timeout_limit = 20000L;
         break;
       case 3:
         timeout_limit = 30000L;
         break;
       case 4:
         timeout_limit = 60000L;
         break;
       case 5:
         timeout_limit = 120000L;
         break;
       case 6:
         timeout_limit = 300000L;
       }
 
       if (temp != null) {
         ArrayList ch = new ArrayList();
         for (int i = 0; i < temp.size(); i++) {
           ChatRecord cr = (ChatRecord)temp.get(i);
           if ((cr.getFuserid() != 1000) && (ch.contains(cr.getContent())))
             temp.remove(i);
           else {
             ch.add(cr.getContent());
           }
           if (ch.size() > 10) {
             ch.remove(0);
           }
           if (System.currentTimeMillis() - cr.getTime() > timeout_limit)
           {
             temp.remove(i);
           }
 
         }
 
       }
 
     }
 
     ArrayList list = new ArrayList();
     if (temp != null)
     {
       for (int i = temp.size() - 1 - begin * length; i >= 0; i--) {
         ChatRecord cr = (ChatRecord)temp.get(i);
         if (siteid != 44) {
           if (cr.getFuserid() != 1000)
             list.add(cr);
         }
         else {
           list.add(cr);
         }
         if (list.size() >= length) {
           break;
         }
       }
     }
     return list;
   }
 
   public static String addCommerceChat(int fuserid, String fname, String content, int addtype, int addid, String descr)
   {
     if ((content != null) && (content.trim().length() > 0))
     {
       addChat("CommerceChat", fuserid, fname, 0, "", content, addtype, addid, descr);
     }
 
     return null;
   }
 
   public static String addCommerceChat(int fuserid, String fname, String content)
   {
     if ((content != null) && (content.trim().length() > 0))
     {
       addChat("CommerceChat", fuserid, fname, 0, "", content);
     }
 
     return null;
   }
 
   public static void addArenaChat(int fuserid, String fname, String content) {
     if ((content != null) && (content.trim().length() > 0))
       addChat("arenachat", fuserid, fname, 0, "", content);
   }
 
   public static void addReligionChat(int religionid, int fuserid, String fname, String content)
   {
     if ((content != null) && (content.trim().length() > 0))
       addChat("religion|" + religionid, fuserid, fname, 0, "", content);
   }
 
   public static void addReligionChat(int religionid, int fuserid, String fname, String content, int addtype, int addid, String descr)
   {
     if ((content != null) && (content.trim().length() > 0))
       addChat("religion|" + religionid, fuserid, fname, 0, "", content, addtype, addid, descr);
   }
 
   public static ArrayList<ChatRecord> getReligionChat(int religionid, int begin, int length)
   {
     ArrayList temp = getChat("religion|" + religionid);
 
     if (Chat_Timeout > 0)
     {
       long timeout_limit = 30000L;
       switch (Chat_Timeout)
       {
       case 1:
         timeout_limit = 10000L;
         break;
       case 2:
         timeout_limit = 20000L;
         break;
       case 3:
         timeout_limit = 30000L;
         break;
       case 4:
         timeout_limit = 60000L;
         break;
       case 5:
         timeout_limit = 120000L;
         break;
       case 6:
         timeout_limit = 300000L;
       }
 
       if (temp != null) {
         for (int i = 0; i < temp.size(); i++) {
           ChatRecord cr = (ChatRecord)temp.get(i);
           if (System.currentTimeMillis() - cr.getTime() > timeout_limit)
           {
             temp.remove(i);
           }
         }
 
       }
 
     }
 
     ArrayList list = new ArrayList();
     if (temp != null) {
       for (int i = temp.size() - 1 - begin * length; (i >= 0) && 
         (length > 0); 
         length--) {
         list.add((ChatRecord)temp.get(i));
 
         i--;
       }
     }
 
     return list;
   }
 
   public static void deleteCommerceChat(long id) {
     ArrayList temp = getChat("CommerceChat");
     for (int i = 0; i < temp.size(); i++) {
       ChatRecord bean = (ChatRecord)temp.get(i);
       if (bean.getId() == id) {
         temp.remove(i);
         break;
       }
     }
   }
 
   public static void deleteAreaChat(long id) {
     ArrayList temp = getChat("arenachat");
     for (int i = 0; i < temp.size(); i++) {
       ChatRecord bean = (ChatRecord)temp.get(i);
       if (bean.getId() == id) {
         temp.remove(i);
         break;
       }
     }
   }
 
   public static void broadcastOnlinePlayer(int blvl, int elvl, String content) {
     for (Enumeration e = Session.getSessions(); e.hasMoreElements(); ) {
       Session sess = (Session)e.nextElement();
       if ((sess != null) && (
         ((blvl == 0) && (elvl == 0)) || ((User.getLvl(sess.getSid()) > blvl) && (User.getLvl(sess.getSid()) <= elvl) && 
         (sess.getRoleid() > 0))))
         addSystemMessage(sess.getRoleid(), content);
     }
   }
 
   public static void broadcastOnlinePlayer(ArrayList<UserInfo> user, String content)
   {
     for (UserInfo bean : user) {
       Session sess = Session.getSession(bean.getId());
       if (sess != null)
         addSystemMessage(bean.getId(), content);
     }
   }
 
   public static void deleteSceneChat(int area, long id)
   {
     if (area == 0) {
       area = 1;
     }
 
     ArrayList temp = getChat("areachat|" + area);
     for (int i = 0; i < temp.size(); i++) {
       ChatRecord bean = (ChatRecord)temp.get(i);
       if (bean.getId() == id) {
         temp.remove(i);
         break;
       }
     }
   }
 
   public static ArrayList<ChatRecord> getCommerceChat(int begin, int length) {
     ArrayList temp = getChat("CommerceChat");
 
     if (Chat_Timeout > 0)
     {
       long timeout_limit = 30000L;
       switch (Chat_Timeout)
       {
       case 1:
         timeout_limit = 10000L;
         break;
       case 2:
         timeout_limit = 20000L;
         break;
       case 3:
         timeout_limit = 30000L;
         break;
       case 4:
         timeout_limit = 60000L;
         break;
       case 5:
         timeout_limit = 120000L;
         break;
       case 6:
         timeout_limit = 300000L;
       }
 
       if (temp != null) {
         ArrayList ch = new ArrayList();
         for (int i = 0; i < temp.size(); i++) {
           ChatRecord cr = (ChatRecord)temp.get(i);
           if ((cr.getFuserid() != 1000) && (ch.contains(cr.getContent())))
             temp.remove(i);
           else {
             ch.add(cr.getContent());
           }
           if (ch.size() > 10) {
             ch.remove(0);
           }
           if (System.currentTimeMillis() - cr.getTime() > timeout_limit)
           {
             temp.remove(i);
           }
         }
 
       }
 
     }
 
     ArrayList list = new ArrayList();
     if (temp != null) {
       for (int i = temp.size() - 1 - begin * length; (i >= 0) && 
         (length > 0); 
         length--) {
         list.add((ChatRecord)temp.get(i));
 
         i--;
       }
     }
 
     return list;
   }
 
   public static ArrayList<ChatRecord> getArenaChat(int begin, int length) {
     ArrayList temp = getChat("arenachat");
     ArrayList list = new ArrayList();
     if (temp != null) {
       for (int i = temp.size() - 1 - begin * length; (i >= 0) && 
         (length > 0); 
         length--) {
         list.add((ChatRecord)temp.get(i));
 
         i--;
       }
     }
 
     return list;
   }
 
   public static long getReligionLastChat(int religionid) {
     try {
       return 
         ((Long)chats
         .get("religion|" + religionid + "|" + "lasttime")).longValue();
     } catch (NullPointerException e) {
     }
     return 0L;
   }
 
   public static long getSceneLastChat(int scene)
   {
     try {
       return ((Long)chats.get("areachat|" + scene + "|" + "lasttime")).longValue(); } catch (NullPointerException e) {
     }
     return 0L;
   }
 
   public static int getMessageSize()
   {
     try {
       return Mine_Logic.minemessage.size(); } catch (NullPointerException e) {
     }
     return 0;
   }
 
   public static long getArenaLastChat()
   {
     try {
       return ((Long)chats.get("arenachat|lasttime")).longValue(); } catch (NullPointerException e) {
     }
     return 0L;
   }
 
   public static long getCommerceLastChat()
   {
     try {
       return ((Long)chats.get("CommerceChat|lasttime")).longValue(); } catch (NullPointerException e) {
     }
     return 0L;
   }
 
   private static void addChat(String key, int fuserid, String fname, int tuserid, String tname, String content, int add_type, int addid, String descr)
   {
     ArrayList list = (ArrayList)chats.get(key);
     if (list == null) {
       list = new ArrayList();
       chats.put(key, list);
     }
     if (list.size() >= 40) {
       list.remove(0);
     }
     ChatRecord chat = new ChatRecord(fuserid, fname, tuserid, tname, 
       content, Util.formatTime(new Date().getTime(), "HH:mm"), System.currentTimeMillis(), add_type, addid, descr);
     list.add(chat);
     chat.setId(++rid);
     chats.put(key + "|" + "lasttime", Long.valueOf(System.currentTimeMillis()));
   }
 
   private static void addChat(String key, int fuserid, String fname, int tuserid, String tname, String content)
   {
     content = content.replace("*", ""); addChat(key, fuserid, fname, 
       tuserid, tname, content, 0, 0, "");
   }
 
   private static ArrayList<ChatRecord> getChat(String key)
   {
     return (ArrayList)chats.get(key);
   }
 
   public static void setChat(String key, ArrayList<ChatRecord> newchat) {
     ArrayList list = (ArrayList)chats.get(key);
     if ((list != null) && (list.size() > 0)) {
       chats.remove(key);
       chats.put(key, newchat);
     } else {
       chats.put(key, newchat);
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.ChatLogic
 * JD-Core Version:    0.6.2
 */