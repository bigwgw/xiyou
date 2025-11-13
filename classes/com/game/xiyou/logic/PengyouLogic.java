 package com.game.xiyou.logic;
 
 import com.game.android.servlet.PengyouServlet;
 import com.game.xiyou.bean.CityBean;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.PYQMsg;
 import com.game.xiyou.bean.PYQ_GamePlayerInfo;
 import com.game.xiyou.bean.PYQ_MyGameQuan;
 import com.game.xiyou.bean.PYQ_OtherUserBean;
 import com.game.xiyou.bean.ProvinceBean;
 import com.game.xiyou.db.PengyouDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import com.mag8.cache.engine.PermanentCache;
 import java.util.ArrayList;
 import java.util.Enumeration;
 import java.util.Hashtable;
 import java.util.List;
 
 public class PengyouLogic
 {
   public static Hashtable<Integer, String> proviceList = new Hashtable();
   public static Hashtable<Integer, String> cityList = new Hashtable();
 
   public static Hashtable<Long, ArrayList<PYQ_GamePlayerInfo>> searchList = new Hashtable();
 
   public static String getProviceName(int proviceid)
   {
     String proviceName = "null";
     if (proviceList.size() == 0) {
       List provice = getAllProvinceList();
       for (ProvinceBean bean : provice) {
         proviceList.put(Integer.valueOf(bean.getProvid()), bean.getProvName());
       }
     }
     if ((proviceList.size() > 0) && (proviceList.containsKey(Integer.valueOf(proviceid)))) {
       proviceName = (String)proviceList.get(Integer.valueOf(proviceid));
     }
     return proviceName;
   }
 
   public static String getCityName(int proviceid, int cityid)
   {
     String cityName = "null";
     if ((cityList.size() == 0) || ((cityList.size() > 0) && (!cityList.containsKey(Integer.valueOf(cityid))))) {
       List city = getAllCityByProvid(proviceid);
       for (CityBean bean : city) {
         cityList.put(Integer.valueOf(bean.getCityid()), bean.getCityName());
       }
     }
     if ((cityList.size() > 0) && (cityList.containsKey(Integer.valueOf(cityid)))) {
       cityName = (String)cityList.get(Integer.valueOf(cityid));
     }
     return cityName;
   }
 
   public static List<ProvinceBean> getAllProvinceList()
   {
     List list = null;
     String key = "getAllProvinceList";
     if ((list = (List)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = PengyouDAO.getAllProvinceList();
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static List<CityBean> getAllCityByProvid(int provid)
   {
     List list = null;
     String key = "getAllCityByProvid|" + provid;
     if ((list = (List)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = PengyouDAO.getAllCityByProvid(provid);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static List<PYQ_OtherUserBean> getGameFriendList(long pyId)
   {
     List list = null;
     String key = "getGameFriendList|" + pyId;
     if ((list = (List)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = PengyouServlet.getGameFriendList(pyId);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static PYQ_OtherUserBean getPengyouUserInfo(long pyId)
   {
     PYQ_OtherUserBean bean = null;
     String key = "getPengyouUserInfo|" + pyId;
     if ((bean = (PYQ_OtherUserBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = PengyouServlet.getPengyouUserInfo(pyId);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static int isMyFriend(long myPyId, long otherPyId)
   {
     List list = getGameFriendList(myPyId);
     long id;
     if ((list != null) && (list.size() > 0)) {
       for (PYQ_OtherUserBean p : list) {
         id = p.getId();
         if (id == otherPyId) {
           return 1;
         }
       }
     }
 
     List list2 = getGameApplyFriendList(myPyId);
     if ((list2 != null) && (list2.size() > 0)) {
       for (PYQMsg p : list2) {
         if (p.getType() == 1) {
           if (p.getToId() == otherPyId) {
             return 2;
           }
         }
         else if (p.getFromId() == otherPyId) {
           return 3;
         }
       }
     }
 
     return 0;
   }
 
   public static String rebindingRole(long pyId, int roleid, int lvl, int roleType)
   {
     clearPengyouUserInfoCache(pyId);
     return PengyouServlet.rebindingRole(pyId, roleid, lvl, roleType);
   }
 
   public static String addFriend(long id, long friendpyId)
   {
     String rtn = PengyouServlet.addGameFriend(1, id, friendpyId);
     FluctuantCache.getInstance().terminateCacheObject("getGameApplyFriendList|" + id);
     FluctuantCache.getInstance().terminateCacheObject("getGameApplyFriendList|" + friendpyId);
     return rtn;
   }
 
   public static String deleteFriend(long id, long friendpyId)
   {
     String rtn = PengyouServlet.addGameFriend(2, id, friendpyId);
     terminalPYQCache(id);
     terminalPYQCache(friendpyId);
     return rtn;
   }
 
   public static String agreeAddFriend(long fromId, long toId)
   {
     String rtn = PengyouServlet.addGameFriend(3, fromId, toId);
     terminalPYQCache(fromId);
     terminalPYQCache(toId);
     return rtn;
   }
 
   public static String refuseAddFriend(long fromId, long toId)
   {
     String rtn = PengyouServlet.addGameFriend(4, fromId, toId);
     FluctuantCache.getInstance().terminateCacheObject("getGameApplyFriendList|" + fromId);
     FluctuantCache.getInstance().terminateCacheObject("getGameApplyFriendList|" + toId);
     return rtn;
   }
 
   public static String addBlackFriend(long id, long friendpyId)
   {
     String rtn = PengyouServlet.addGameFriend(5, id, friendpyId);
     terminalPYQCache(id);
     return rtn;
   }
 
   public static String delBlackFriend(long id, long friendpyId)
   {
     String rtn = PengyouServlet.addGameFriend(6, id, friendpyId);
     terminalPYQCache(id);
     return rtn;
   }
 
   public static String delApplyFriend(long id, long friendpyId)
   {
     String rtn = PengyouServlet.addGameFriend(7, id, friendpyId);
     terminalPYQCache(id);
     return rtn;
   }
 
   public static boolean isMyYXQBlackList(long myId, long otherId)
   {
     List list = getYXQBlackList(myId);
     if ((list != null) && (list.size() > 0)) {
       for (int i = 0; i < list.size(); i++) {
         String[] ss = (String[])list.get(i);
         if ((ss[0] != null) && (otherId.equals(ss[0].trim()))) {
           return true;
         }
       }
     }
     return false;
   }
 
   public static String sendPYQMsg(long fromId, String fromName, long toId, String toName, int type, String content)
   {
     PYQMsg msg = new PYQMsg();
     msg.setFromId(fromId);
     msg.setFromName(fromName);
     msg.setToId(toId);
     msg.setToName(toName);
     msg.setType(type);
     msg.setContent(content);
     return PengyouServlet.sendPYQMsg(msg);
   }
 
   public static ArrayList<PYQMsg> receivePYQMsg(long pyId)
   {
     return PengyouServlet.receivePYQMsg(pyId);
   }
 
   public static void sendMessageNotice(String fromName, long fromId, long toId, int roleid, int type, int status, String content)
   {
     String msg = "";
     switch (type) {
     case 1:
       clearPengyouCache(toId);
       msg = "(好友)" + fromName + ":" + content;
       break;
     case 2:
       msg = "(游戏圈)" + fromName + ":" + content;
       break;
     case 3:
       msg = "(陌生人)" + fromName + ":" + content;
       break;
     case 4:
       if (status == 1) {
         terminalPYQCache(toId);
       }
       clearWaitingProcessCache(toId);
       msg = "(朋友圈)" + fromName + ":" + content;
       break;
     case 5:
       msg = "(游戏圈)" + fromName + "邀请您加入游戏圈!";
       break;
     }
 
     if (type == 4)
       ChatLogic.addSystemMessage(roleid, msg);
     else
       ChatLogic.addPrivateChat(roleid, fromName, 1008, User.getPyName(roleid), content);
   }
 
   public static String getPengYouName(long pyId)
   {
     String name = null;
     String key = "getPengYouName|" + pyId;
     name = (String)FluctuantCache.getInstance().getCacheObject(key);
     if ((name == null) || (name.equals(""))) {
       PYQ_OtherUserBean gamePlayerInfo = PengyouServlet.getPengyouUserInfo(pyId);
       if (gamePlayerInfo != null) {
         name = gamePlayerInfo.getUserName();
       }
     }
     return name;
   }
 
   public static List<String[]> getYXQBlackList(long pyId)
   {
     List list = null;
     String key = "getYXQBlackList|" + pyId;
     if ((list = (List)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = PengyouServlet.getYXQBlackList(pyId);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static List<PYQMsg> getGameApplyFriendList(long pyId)
   {
     List list = null;
     String key = "getGameApplyFriendList|" + pyId;
     if ((list = (List)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = PengyouServlet.getGameApplyFriendList(pyId);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static String createGameQuan(Long pyId, String yxqName)
   {
     return PengyouServlet.createGameQuan(pyId, yxqName);
   }
 
   public static List<PYQ_MyGameQuan> getMyGameYouXiQuanList(Long pyId)
   {
     return PengyouServlet.getMyGameYouXiQuanList(pyId);
   }
 
   public static PYQ_MyGameQuan getGameYouxiQuanInfo(int qId)
   {
     return PengyouServlet.getGameYouxiQuanInfo(qId);
   }
 
   public static void terminalPYQCache(long pyId)
   {
     FluctuantCache.getInstance().terminateCacheObject("getGameFriendList|" + pyId);
     FluctuantCache.getInstance().terminateCacheObject("getGameApplyFriendList|" + pyId);
     FluctuantCache.getInstance().terminateCacheObject("getYXQBlackList|" + pyId);
   }
 
   public static void clearPengyouNearUserList(int proviceid, int city, int sex)
   {
     FluctuantCache.getInstance().terminateCacheObject("getPengyouNearList|" + proviceid + "|" + city + "|0");
     FluctuantCache.getInstance().terminateCacheObject("getPengyouNearList|" + proviceid + "|" + city + "|" + sex);
   }
 
   public static void clearPengyouCache(long pyId) {
     FluctuantCache.getInstance().terminateCacheObject("getGameFriendList|" + pyId);
   }
 
   public static void clearPengyouUserInfoCache(long pyId) {
     FluctuantCache.getInstance().terminateCacheObject("getPengyouUserInfo|" + pyId);
   }
 
   public static void clearWaitingProcessCache(long pyId) {
     FluctuantCache.getInstance().terminateCacheObject("getGameApplyFriendList|" + pyId);
   }
 
   public static ArrayList<CortegeBean> getPengyouPlayerFightCorteges(long otherId)
   {
     ArrayList list = null;
     String key = "PYQ_getPengyouPlayerFightCorteges|" + otherId;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = PengyouServlet.getPengyouPlayerFightCorteges(otherId);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static CortegeBean getPengyouPlayerCortegeInfo(int otherId, int cortegeId)
   {
     ArrayList list = getPengyouPlayerFightCorteges(otherId);
     CortegeBean cortegeBean = null;
     if (list.size() > 0) {
       for (CortegeBean bean : list) {
         if (bean.getId() == cortegeId) {
           cortegeBean = bean;
           break;
         }
       }
     }
     return cortegeBean;
   }
 
   public static int isGetYXQPrize(long pyId, int type)
   {
     int r = PengyouServlet.sendYXQAward(1, pyId, 0, type);
     return r;
   }
 
   public static boolean sendYXQAward(long pyId, int type, int roleid)
   {
     int rtn = PengyouServlet.sendYXQAward(2, pyId, roleid, type);
     return rtn == 1;
   }
 
   public static int getProviceId(String province)
   {
     int proviceid = 0;
     if (proviceList.size() == 0) {
       List provice = getAllProvinceList();
       for (ProvinceBean bean : provice) {
         proviceList.put(Integer.valueOf(bean.getProvid()), bean.getProvName());
       }
     }
     Enumeration enumeration = proviceList.keys();
     while (enumeration.hasMoreElements()) {
       Integer key = (Integer)enumeration.nextElement();
       String provinceStr = (String)proviceList.get(key);
       if (province.contains(provinceStr)) {
         proviceid = key.intValue();
         break;
       }
     }
     return proviceid;
   }
 
   public static int getCityId(String city, int proviceid)
   {
     int cityId = 0;
     List cityList = getAllCityByProvid(proviceid);
     for (CityBean bean : cityList) {
       if (city.contains(bean.getCityName())) {
         cityId = bean.getCityid();
         break;
       }
     }
     return cityId;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.PengyouLogic
 * JD-Core Version:    0.6.2
 */