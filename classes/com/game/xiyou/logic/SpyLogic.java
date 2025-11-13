 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.SpyDAO;
 import java.util.ArrayList;
 import java.util.Hashtable;
 
 public class SpyLogic
 {
   public static Hashtable<Integer, ArrayList<Integer>> chtx_ht = new Hashtable();
 
   public static void addGZ(int t_uid, int uid)
   {
     ArrayList list = null;
     if (chtx_ht.containsKey(new Integer(t_uid)))
     {
       list = (ArrayList)chtx_ht.get(new Integer(t_uid));
       list.add(new Integer(uid));
       chtx_ht.put(new Integer(t_uid), list);
     }
     else
     {
       list = new ArrayList();
       list.add(new Integer(uid));
       chtx_ht.put(new Integer(t_uid), list);
     }
   }
 
   public static void checkUserLC(int t_uid)
   {
     ArrayList list = null;
     if (chtx_ht.containsKey(new Integer(t_uid)))
     {
       list = (ArrayList)chtx_ht.get(new Integer(t_uid));
 
       UserRole ur = TempLogic.getUserRoleBuf(t_uid);
 
       for (Integer u_int : list)
       {
         if (u_int != null)
         {
           ChatLogic.addPrivateChat(1000, "系统", u_int.intValue(), "", "您追踪的玩家" + ur.getName() + "已出城,欲知详细位置请速联系千里眼.");
         }
 
       }
 
       chtx_ht.remove(new Integer(t_uid));
     }
   }
 
   public static UserRole search_Role_By_ID(String id)
   {
     int rid = 0;
     UserRole ur = null;
     try {
       rid = Integer.parseInt(id);
     }
     catch (Exception localException)
     {
     }
 
     if (rid > 1050)
     {
       ur = TempLogic.getUserRoleBuf(rid);
     }
 
     return ur;
   }
 
   public static UserRole search_Role_By_Name(String name)
   {
     int rid = 0;
     UserRole ur = null;
 
     rid = SpyDAO.search_RoleID_By_Name(name);
 
     if (rid > 1050)
     {
       ur = TempLogic.getUserRoleBuf(rid);
     }
 
     return ur;
   }
 
   public static UserRole search_Role(String name)
   {
     UserRole ur = null;
 
     ur = search_Role_By_ID(name);
 
     if (ur == null)
     {
       ur = search_Role_By_Name(name);
     }
 
     return ur;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.SpyLogic
 * JD-Core Version:    0.6.2
 */