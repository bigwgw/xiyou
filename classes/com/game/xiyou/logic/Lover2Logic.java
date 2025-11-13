 package com.game.xiyou.logic;
 
 import com.game.xiyou.HttpUtils;
 import com.game.xiyou.MD5;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.db.RoleDAO;
 import com.sjgo5.forum.bean.UserBean;
 import com.sjgo5.wapportal.util.Tools;
 import java.io.IOException;
 import java.util.ArrayList;
 import java.util.Hashtable;
 import java.util.List;
 
 public class Lover2Logic
 {
   public static Hashtable message = new Hashtable();
   public static ArrayList<String[]> list = new ArrayList();
   public static Object lock = new Object();
 
   public static void addMessage(int roleid, int count) { message.put(Integer.valueOf(roleid), Integer.valueOf(count)); }
 
   public static int getMessage(int roleid)
   {
     if (message.containsKey(Integer.valueOf(roleid))) {
       return ((Integer)message.get(Integer.valueOf(roleid))).intValue();
     }
     return 0;
   }
 
   public static void clearMessage(int roleid)
   {
     if (message.containsKey(Integer.valueOf(roleid)))
       message.remove(Integer.valueOf(roleid));
   }
 
   public static void addContent(int roleid, String content)
   {
     String username = RoleDAO.getMerchantUserByRoleid(roleid);
     if (!SanGuoUtil.isMainServer()) {
       UserBean ub = RoleLogic.getUserBeanByIdFrom186(Tools.getInt(username));
       if (ub != null) {
         username = ub.getMerchant_user();
       }
     }
     addContent(username, content);
   }
 
   public static void addContent(String username, String content) {
     synchronized (lock) {
       if ((username != null) && (username.length() > 0)) {
         String[] a = { username, content };
         list.add(a);
       }
     }
   }
 
   public static void sendContent()
   {
     try
     {
       synchronized (lock) {
         for (int i = 0; i < list.size(); i++) {
           String[] a = (String[])list.get(i);
 
           List res = HttpUtils.URLGet("http://lover2.cn/netsend/xiyou_view.jsp?username=" + a[0] + "&verify_string=" + 
             MD5.MD5Encode(new StringBuilder(String.valueOf(a[0])).append(SanGuoUtil.LOVER2_KEY).toString()) + "&content=" + a[1]);
           list.remove(i);
           i--;
         }
       }
     } catch (IOException e) {
       e.printStackTrace();
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.Lover2Logic
 * JD-Core Version:    0.6.2
 */