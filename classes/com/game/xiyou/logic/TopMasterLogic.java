 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.TopMasterDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import com.sjgo5.forum.Util;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.Random;
 
 public class TopMasterLogic
 {
   private static final int[] BOOK_IDS = { 169, 179, 189, 199, 209, 219, 229, 239 };
 
   private static Random rnd = new Random();
 
   private static ArrayList<UserRole> td_list = new ArrayList();
   private static ArrayList<UserRole> book_list = new ArrayList();
   private static ArrayList<UserRole> stone_list = new ArrayList();
   private static long msg_timer = 0L;
   private static int msg_send_times = 0;
 
   public static boolean can_Vote()
   {
     Date now_Date = new Date();
     Date date = getEndDTime();
 
     if (date != null)
     {
       if (now_Date.getTime() < date.getTime())
       {
         return true;
       }
     }
 
     return false;
   }
 
   public static Date getEndDTime()
   {
     Date date = null;
     String key = "SGgetEndDTime|";
     if ((date = (Date)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       date = TopMasterDAO.getEndDTime();
       FluctuantCache.getInstance().putCacheObject(key, date);
     }
     return date;
   }
 
   public static ArrayList<UserRole> getVoteList()
   {
     ArrayList list = null;
     String key = "SGgetVoteListTopMaster";
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = TopMasterDAO.getVoteList();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static int getMasterVoteCount(int master_id)
   {
     Integer count = null;
     String key = "getMasterVoteCount|" + master_id;
     if ((count = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       count = TopMasterDAO.getMasterVoteCount(master_id);
       FluctuantCache.getInstance().putCacheObject(key, count);
     }
     return count.intValue();
   }
 
   public static int do_Vote(int vote_role, int master_id)
   {
     if (vote_role == master_id) return -3;
 
     int need_gold = getNeedGold();
 
     if (TempLogic.getUserGold(vote_role) >= need_gold)
     {
       UserRole ur = TempLogic.getUserRoleBuf(master_id);
 
       if (ur != null)
       {
         int r = TopMasterDAO.do_Vote(vote_role, master_id);
         if (r == 1)
         {
           TempLogic.userAddGold(vote_role, -need_gold, 72, 0, 0);
 
           clear_Buf(master_id);
 
           return 1;
         }
 
         return r;
       }
 
       return -7;
     }
 
     return -5;
   }
 
   public static int getNeedGold()
   {
     int need_gold = 2;
     if (SanGuoUtil.isTK())
     {
       need_gold = 20;
     }
     return need_gold;
   }
 
   public static void clear_Buf(int master_id)
   {
     String key = "SGgetVoteListTopMaster";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "getMasterVoteCount|" + master_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "getVoteTDTJListByMasterID|" + master_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void check_Prize()
   {
     Date endTime = getEndDTime();
     if ((endTime != null) && (new Date().getTime() > getEndDTime().getTime() + 600000L))
     {
       TopMasterDAO.del_endTime();
 
       String key = "SGgetEndDTime";
       FluctuantCache.getInstance().terminateCacheObject(key);
 
       do_Prize();
     }
   }
 
   public static void do_Prize()
   {
     td_list.clear();
     book_list.clear();
     stone_list.clear();
     msg_send_times = 0;
     msg_timer = 0L;
 
     ArrayList list = getVoteList();
 
     if (list != null)
     {
       for (int i = 0; i < list.size(); i++)
       {
         UserRole ur = (UserRole)list.get(i);
         if (i < 10)
         {
           if (i == 0)
           {
             TitleLogic.increateUserTitle(ur.getId(), 50);
             ChatLogic.addPrivateChat(1000, "系统", ur.getId(), "", 
               "恭喜您赢得天下名师活动,获得师出名门称号");
           }
 
           if ((i < 3) || (i > 5))
           {
             ArmingLogic.create_Rnd_stone_for_user(ur.getId(), 10, 4);
             stone_list.add(ur);
             ChatLogic.addPrivateChat(1000, "系统", ur.getId(), "", 
               "恭喜您获得天下名师活动奖励,10级宝石一块.");
           }
 
           do_Prize_td(ur.getId(), i);
         }
 
         if (ur.getGold() > 0)
         {
           TempLogic.userAddGold(ur.getId(), ur.getGold(), 73, 0, 0);
           ChatLogic.addPrivateChat(1000, "系统", ur.getId(), "", 
             "恭喜您获得天下名师活动奖励," + ur.getGold() + "金砖.");
         }
 
       }
 
     }
 
     String name = TempLogic.getUserName(((UserRole)list.get(0)).getId()) + ",";
 
     ChatLogic.sendWordChat("恭喜" + name + "(" + ((UserRole)list.get(0)).getGold() + "票)获得天下名师称号,所有为其投票的弟子获得师出名门称号");
 
     msg_send_times += 1;
     msg_timer = System.currentTimeMillis();
   }
 
   public static void do_Prize_td(int masterID, int top)
   {
     ArrayList list = TopMasterDAO.getVoteTDListByMasterID(masterID);
 
     for (int i = 0; i < list.size(); i++)
     {
       UserRole ur = (UserRole)list.get(i);
 
       switch (top)
       {
       case 0:
         TitleLogic.increateUserTitle(ur.getId(), 51);
 
         ChatLogic.addPrivateChat(1000, "系统", ur.getId(), "", 
           Util.filterString("恭喜您获得天下名师活动奖励，师出名门称号"));
 
         ArmingLogic.create_Rnd_stone_for_user(ur.getId(), 5, 4);
 
         ChatLogic.addPrivateChat(1000, "系统", ur.getId(), "", 
           Util.filterString("恭喜您获得天下名师活动奖励,5级宝石一块."));
         break;
       case 1:
         ArmingLogic.create_Rnd_stone_for_user(ur.getId(), 4, 4);
 
         ChatLogic.addPrivateChat(1000, "系统", ur.getId(), "", 
           Util.filterString("恭喜您获得天下名师活动奖励,4级宝石一块."));
         break;
       case 2:
         ArmingLogic.create_Rnd_stone_for_user(ur.getId(), 3, 4);
 
         ChatLogic.addPrivateChat(1000, "系统", ur.getId(), "", 
           Util.filterString("恭喜您获得天下名师活动奖励,3级宝石一块."));
         break;
       case 3:
       case 4:
       case 5:
         ArmingLogic.create_Rnd_stone_for_user(ur.getId(), 2, 4);
 
         ChatLogic.addPrivateChat(1000, "系统", ur.getId(), "", 
           Util.filterString("恭喜您获得天下名师活动奖励,2级宝石一块."));
         break;
       default:
         ChatLogic.addPrivateChat(1000, "系统", ur.getId(), "", 
           Util.filterString("恭喜您获得天下名师活动奖励,1级宝石一块."));
         ArmingLogic.create_Rnd_stone_for_user(ur.getId(), 1, 4);
       }
 
     }
 
     int st_count = 0;
     if (top == 0)
     {
       st_count = 3;
     }
     else if (top == 1)
     {
       st_count = 2;
     }
     else if (top == 2)
     {
       st_count = 1;
     }
 
     if (st_count > 0)
     {
       for (int i = 0; (i < st_count) && (list.size() > 0); i++)
       {
         int temp = rnd.nextInt(list.size());
         UserRole ur = (UserRole)list.get(temp);
 
         if ((ur != null) && (ur.getId() > 0))
         {
           ArmingLogic.create_Rnd_stone_for_user(ur.getId(), 10, 4);
 
           td_list.add(ur);
 
           ChatLogic.addPrivateChat(1000, "系统", ur.getId(), "", 
             Util.filterString("恭喜您获得天下名师活动奖励,10级宝石一块."));
           list.remove(temp);
         }
       }
     }
   }
 
   public static void check_send_msg()
   {
     if ((System.currentTimeMillis() - 120000L > msg_timer) && (msg_send_times < 4) && (book_list.size() > 0))
     {
       String name = "";
       switch (msg_send_times)
       {
       case 1:
         for (int i = 0; i < book_list.size(); i++)
         {
           name = name + TempLogic.getUserName(((UserRole)book_list.get(i)).getId()) + "(" + ((UserRole)book_list.get(i)).getGold() + "票),";
         }
 
         ChatLogic.sendWordChat("恭喜名师" + name + "每人获得随机古籍10章一本");
 
         break;
       case 2:
         for (int i = 0; i < stone_list.size(); i++)
         {
           name = name + TempLogic.getUserName(((UserRole)stone_list.get(i)).getId()) + "(" + ((UserRole)stone_list.get(i)).getGold() + "票),";
         }
 
         ChatLogic.sendWordChat("恭喜名师" + name + "每人获得随机10级宝石一块");
 
         break;
       case 3:
         for (int i = 0; i < td_list.size(); i++)
         {
           name = name + TempLogic.getUserName(((UserRole)td_list.get(i)).getId()) + ",";
         }
 
         ChatLogic.sendWordChat("恭喜高徒" + name + "每人获得随机10级宝石一块");
       }
 
       msg_send_times = msg_send_times + 1;
 
       msg_timer = System.currentTimeMillis();
     }
   }
 
   private static int getRndBook()
   {
     int rtn = rnd.nextInt(BOOK_IDS.length);
 
     return BOOK_IDS[rtn];
   }
 
   public static ArrayList<UserRole> getVoteTDTJListByMasterID(int masterID)
   {
     ArrayList list = null;
     String key = "getVoteTDTJListByMasterID|" + masterID;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = TopMasterDAO.getVoteTDTJListByMasterID(masterID);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.TopMasterLogic
 * JD-Core Version:    0.6.2
 */