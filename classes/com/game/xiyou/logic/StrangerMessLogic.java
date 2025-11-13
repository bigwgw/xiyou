 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.StrangerAddBean;
 import com.game.xiyou.bean.StrangerMsgBean;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.StrangerMessDAO;
 import com.game.xiyou.manager.Session;
 import java.util.Enumeration;
 import java.util.Hashtable;
 
 public class StrangerMessLogic
 {
   public static int getUserStrangerMsgSet(int roleid)
   {
     StrangerMsgBean bean = StrangerMessDAO.getStrangerMSGSetByRoleId(roleid);
     if (bean != null) {
       return bean.getSet();
     }
     return 1;
   }
 
   public static int setUserStrangerMsgSet(int roleid, int type) {
     if (StrangerMessDAO.getStrangerMSGSetByRoleId(roleid) != null)
       StrangerMessDAO.updateStrangerMsgSet(roleid, type);
     else
       StrangerMessDAO.insertStrangerMsgSet(roleid, type);
     return 1;
   }
 
   public static boolean isAllowRecvStrangerMess(int roleid) {
     int msgset = getUserStrangerMsgSet(roleid);
     if (msgset > 1) {
       return false;
     }
     return true;
   }
 
   public static boolean isAllowRecvFriendMess(int roleid) {
     int msgset = getUserStrangerMsgSet(roleid);
     if (msgset > 2) {
       return false;
     }
     return true;
   }
 
   public static int getUserStrangerAddSet(int roleid) {
     StrangerAddBean bean = StrangerMessDAO.getStrangerADDSetByRoleId(roleid);
     if (bean != null) {
       return bean.getSet();
     }
     return 0;
   }
 
   public static int setUserStrangerAddSet(int roleid, int type) {
     if (StrangerMessDAO.getStrangerADDSetByRoleId(roleid) != null)
       StrangerMessDAO.updateStrangerAddSet(roleid, type);
     else
       StrangerMessDAO.insertStrangerAddSet(roleid, type);
     return 1;
   }
 
   public static boolean isAllowFriendAdd(int roleid) {
     int addset = getUserStrangerAddSet(roleid);
     if (addset > 0) {
       return false;
     }
     return true;
   }
 
   public static int getChannelFilterSet(String sid) {
     Session ses = Session.getSession(sid);
     String key = "chfilter";
     String key2 = "chfiltertime";
     if ((ses != null) && (ses.getAttribute(key) != null)) {
       if (((Long)ses.getAttribute(key2)).longValue() > System.currentTimeMillis() - 1800000L) {
         return ((Integer)ses.getAttribute(key)).intValue();
       }
       ses.removeAttribute(key2);
       ses.removeAttribute(key);
       return 0;
     }
 
     return 0;
   }
 
   public static void setChannelFilterSet(String sid, int channel_id) {
     Session ses = Session.getSession(sid);
     String key = "chfilter";
     String key2 = "chfiltertime";
     if (ses != null) {
       ses.setAttribute(key, new Integer(channel_id));
       ses.setAttribute(key2, Long.valueOf(System.currentTimeMillis()));
     }
   }
 
   public static void setChannelUserFilter(String sid, int userid, int act, int lvl) {
     Session ses = Session.getSession(sid);
     String key = "chuserfilter";
     Hashtable list = new Hashtable();
     if (ses != null) {
       if (ses.getAttribute(key) != null)
         list = (Hashtable)ses.getAttribute(key);
       if ((!list.containsKey(Integer.valueOf(userid))) && (act == 1)) {
         list.put(Integer.valueOf(userid), Long.valueOf(System.currentTimeMillis()));
         ses.setAttribute(key, list);
         if (lvl >= 45)
         {
           lockRoleChat(userid);
         }
       } else if ((list.containsKey(Integer.valueOf(userid))) && (act == 2)) {
         list.remove(Integer.valueOf(userid));
         ses.setAttribute(key, list);
         if (lvl >= 45)
         {
           lockRoleChat(userid);
         }
       }
     }
   }
 
   public static void lockRoleChat(int userid)
   {
     int lockchat = 0;
     for (Enumeration e = Session.getSessions(); e.hasMoreElements(); ) {
       Session sess = (Session)e.nextElement();
       if (sess != null)
       {
         UserManager uM = User.getUserManagerCache(sess.getSid());
         if (uM != null)
         {
           UserRole ur = uM.getUserRole();
           if ((ur != null) && (ur.getLvl() >= 45)) {
             Hashtable list = (Hashtable)sess.getAttribute("chuserfilter");
             if (list != null)
             {
               if ((list.containsKey(Integer.valueOf(userid))) && (((Long)list.get(Integer.valueOf(userid))).longValue() > System.currentTimeMillis() - 3600000L))
               {
                 lockchat++;
               }
             }
           }
         }
       }
     }
     if ((lockchat >= 20) && (RoleLogic.allowChat(userid)))
     {
       RoleLogic.lockRoleChat(1001, userid, 120, "1小时内被达到20个高于45级的在线玩家进行了屏蔽");
     }
   }
 
   public static boolean isUserChannelFiltered(String sid, int userid) {
     Session ses = Session.getSession(sid);
     String key = "chuserfilter";
     Hashtable list = new Hashtable();
     if (ses != null) {
       if (ses.getAttribute(key) != null) {
         list = (Hashtable)ses.getAttribute(key);
       }
       if ((list.containsKey(Integer.valueOf(userid))) && (((Long)list.get(Integer.valueOf(userid))).longValue() > System.currentTimeMillis() - 3600000L))
         return true;
       if (list.containsKey(Integer.valueOf(userid))) {
         list.remove(Integer.valueOf(userid));
         ses.setAttribute(key, list);
         return false;
       }
       return false;
     }
 
     return false;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.StrangerMessLogic
 * JD-Core Version:    0.6.2
 */