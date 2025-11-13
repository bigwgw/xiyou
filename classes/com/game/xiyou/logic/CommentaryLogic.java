 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.Commentary;
 import com.game.xiyou.db.CommentaryDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import com.sjgo5.forum.Util;
 import java.util.ArrayList;
 
 public class CommentaryLogic
 {
   public static Commentary getthisCommentary(int id)
   {
     return CommentaryDAO.getthisCommentaryDAO(id);
   }
 
   public static ArrayList<Integer> getCommentaryVoters(int id)
   {
     String key = "getCommentaryVoters|" + id;
     ArrayList list = null;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = CommentaryDAO.getCommentaryVotersDAO(id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static boolean isVote(int id, int role_id)
   {
     boolean flag = false;
     ArrayList list = getCommentariesVote(role_id);
     if (list != null) {
       for (int i = 0; i < list.size(); i++) {
         if (id == ((Integer)list.get(i)).intValue()) {
           flag = true;
         }
       }
     }
     return flag;
   }
 
   public static ArrayList<Integer> getCommentariesVote(int role_id)
   {
     ArrayList list = null;
     String key = "getCommentariesVote|" + role_id;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = CommentaryDAO.getCommentariesVoteDAO(role_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<Commentary> getCommentaries(int role_id)
   {
     ArrayList list = null;
     String key = "getCommentaries|" + role_id;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = CommentaryDAO.getCommentariesDAO(role_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void removeCommentary(int id, int role_id)
   {
     int balance = TempLogic.getUserGold(role_id);
     if (balance >= 1) {
       boolean flag = CommentaryDAO.deleteCommentaryDAO(id);
       CommentaryDAO.deleteCommentaryVoteDAO(id);
       if (flag) {
         TempLogic.userAddGold(role_id, -10, 39, 0, 0);
       }
       String key = "getCommentaries|" + role_id;
       FluctuantCache.getInstance().terminateCacheObject(key);
     }
   }
 
   public static void insertCommentary(int role_id, String commentary, int hrole_id)
   {
     int balance = TempLogic.getUserGold(hrole_id);
     if (balance >= 10) {
       boolean flag = CommentaryDAO.insertCommentaryDAO(role_id, 
         commentary);
       if (flag) {
         TempLogic.userAddGold(hrole_id, -10, 39, 0, 0);
         if (role_id != hrole_id) {
           String name = TempLogic.getUserName(hrole_id);
           ChatLogic.addPrivateChat(1000, "系统", role_id, "", 
             Util.filterString("您的好友" + name + "对您进行了评价，评价内容为：" + 
             commentary));
         }
       }
       String key = "getCommentaries|" + role_id;
       FluctuantCache.getInstance().terminateCacheObject(key);
     }
   }
 
   public static void insertCommentaryVote(int id, int role_id, int hrole_id)
   {
     CommentaryDAO.insertCommentaryVoteDAO(id, role_id);
 
     CommentaryDAO.updateHotDAO(id);
     String key3 = "getCommentaryVoters|" + id;
     FluctuantCache.getInstance().terminateCacheObject(key3);
     String key1 = "getCommentariesVote|" + role_id;
     FluctuantCache.getInstance().terminateCacheObject(key1);
     String key2 = "getCommentaries|" + hrole_id;
     FluctuantCache.getInstance().terminateCacheObject(key2);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.CommentaryLogic
 * JD-Core Version:    0.6.2
 */