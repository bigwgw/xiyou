 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.City_Bean;
 import com.game.xiyou.bean.Official_Bean;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.UserInfo;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.YamenDAO;
 import com.game.xiyou.manager.Session;
 import com.mag8.cache.engine.FluctuantCache;
 import com.mag8.cache.engine.PermanentCache;
 import com.sjgo5.forum.Util;
 import java.util.ArrayList;
 import java.util.Enumeration;
 import java.util.Hashtable;
 
 public class YamenLogic
 {
   public static final int ADD_EXP = 100;
   public static final int TS_EXP = -100;
   public static final int EXP_MAX = 50000;
   public static final float WEEK_JIAN_EXP_RATE = 0.98F;
   public static final int[] OFFICIAL_LVL_COUNT_LIST = { 1, 2, 4, 10, 20, 30, 40, 50, 200, 500 };
 
   public static final int[] OFFICIAL_LVL_NEED_EXP = { 0, 0, 100, 1000, 3000, 4000, 8000, 12000, 16000, 25000, 35000, 48000 };
 
   public static final String[] OFFICIAL_NAMES = { "市民", "市民", "里长", "亭长", "乡长", "县史", "主簿", "县丞", "县尉", "功曹", "县长", "县令" };
   public static final String YQ_STRING = "朝廷使者邀请您到xx定居,定居后您将成为xx居民.";
   public static final String[] OFFICIAL_LVL_FL_STR = { "无", "无", "200两", "500两", "1500两", "2金砖", "3金砖", "5金砖", "6金砖", "10金砖", "14金砖", "20金砖" };
 
   public static final String[] OFFICIAL_LVL_FL_STR_67 = { "无", "无", "200两", "500两", "1500两", "20金砖", "30金砖", "50金砖", "60金砖", "100金砖", "140金砖", "200金砖" };
 
   private static Hashtable<Integer, Integer> fc_Tmp_HashT = null;
 
   public static int getDistBySite(int site)
   {
     Integer dist = null;
     String key = "SGgetDisName|" + dist;
     if ((dist = (Integer)PermanentCache.getInstance().getCacheObject(key)) == null) {
       dist = YamenDAO.getDistBySite(site);
       PermanentCache.getInstance().putCacheObject(key, dist);
     }
     return dist.intValue();
   }
 
   public static String getDisName(int dist)
   {
     return ReligionLogic.getDisName(dist);
   }
 
   public static String getOfficialFL(int official_lvl)
   {
     if (SanGuoUtil.isTK())
     {
       return OFFICIAL_LVL_FL_STR_67[official_lvl];
     }
 
     return OFFICIAL_LVL_FL_STR[official_lvl];
   }
 
   public static int do_DengJi(int userid, int site, int p_user, int type)
   {
     Official_Bean ob = getUserOfficial(userid);
 
     if ((ob != null) && (ob.getSite_id() == site))
     {
       return -3;
     }
 
     int r = check_DengJi(ob, site);
 
     if (type == 0)
     {
       if (r != 1) return r;
 
     }
     else if ((r != 1) && (r != -7)) return r;
 
     YamenDAO.del_Down_Parent(userid);
 
     int y_site = 0;
     Official_Bean ofb = getUserOfficial(userid);
     if (ofb != null)
     {
       y_site = ofb.getSite_id();
     }
 
     String site_name = SiteLogic.getSiteInfo(site).getName();
 
     if (y_site != site)
     {
       if ((ofb != null) && (ofb.getParent() > 0))
       {
         add_Exploit(ofb.getParent(), -100);
 
         YamenDAO.ts_C_Count(ofb.getParent());
 
         ChatLogic.addPrivateChat(1000, "系统", ofb.getParent(), "", Util.filterString(ofb.getName() + "已定居" + site_name + "与您的引荐关系已解除,你为此损失功勋100."));
       }
 
       YamenDAO.del_Offical(userid, y_site);
     }
 
     r = YamenDAO.addDengJi(userid, site, p_user);
 
     User.reloadUserRole(userid);
 
     if (r == 1)
     {
       clearOfficialBufByUser(userid);
 
       TitleLogic.increateUserHistory(userid, 1, "在" + site_name + "定居");
 
       UserRole p_role = TempLogic.getUserRoleBuf(p_user);
       if (p_role != null)
       {
         ChatLogic.addPrivateChat(1000, "系统", userid, "", Util.filterString("您已成功定居" + site_name + "," + p_role.getName() + "是您的引荐人,今后您如有问题需要咨询可以在[友]菜单的[其他]中找到官府使者,他会辅导您进行游戏."));
       }
 
       if (p_user != 0)
       {
         add_Exploit(p_user, 100);
 
         YamenDAO.add_C_Count(p_user);
 
         String uName = TempLogic.getUserName(userid);
         Official_Bean pob = getUserOfficial(p_user);
         int pgx = 0;
         if (pob != null) pgx = pob.getExploit();
 
         ChatLogic.addPrivateChat(1000, "系统", p_user, "", Util.filterString(uName + "已受您引荐成功定居" + site_name + ",您获得" + 100 + "功勋值,今后请您多费心对其进行指导尽到引荐人的职责."));
       }
 
     }
 
     return r;
   }
 
   public static int do_D_DengJi(int userid, int id, int type)
   {
     int[] info = YamenDAO.getDJYJ_Info(id);
 
     if ((info == null) || (info[0] != userid)) return -8;
 
     Official_Bean ob = getUserOfficial(userid);
 
     if ((ob != null) && (ob.getSite_id() == info[2]))
     {
       return -3;
     }
 
     int r = check_DengJi(ob, info[2]);
 
     if (type == 0)
     {
       if (r != 1) return r;
 
     }
     else if ((r != 1) && (r != -7)) return r;
 
     YamenDAO.del_Down_Parent(userid);
 
     int y_site = 0;
     Official_Bean ofb = getUserOfficial(userid);
     if (ofb != null)
     {
       y_site = ofb.getSite_id();
     }
 
     String site_name = SiteLogic.getSiteInfo(info[2]).getName();
 
     if (y_site != info[2])
     {
       if ((ofb != null) && (ofb.getParent() > 0))
       {
         add_Exploit(ofb.getParent(), -100);
 
         YamenDAO.ts_C_Count(ofb.getParent());
 
         ChatLogic.addPrivateChat(1000, "系统", ofb.getParent(), "", Util.filterString(ofb.getName() + "已定居" + site_name + "与您的引荐关系已解除,你为此损失功勋100."));
       }
 
       YamenDAO.del_Offical(userid, y_site);
     }
 
     r = YamenDAO.addDengJi(userid, info[2], info[1]);
 
     User.reloadUserRole(userid);
 
     if (r == 1)
     {
       clearOfficialBufByUser(userid);
 
       TitleLogic.increateUserHistory(userid, 1, "在" + site_name + "定居");
 
       String p_role_name = RoleLogic.getRoleName(info[1]);
       if (p_role_name != null)
       {
         ChatLogic.addPrivateChat(1000, "系统", userid, "", Util.filterString("您已成功定居" + site_name + "," + p_role_name + "是您的引荐人,今后您如有问题需要咨询可以在[友]菜单的[其他]中找到官府使者,他会辅导您进行游戏."));
       }
 
       if (info[1] != 0)
       {
         add_Exploit(info[1], 100);
 
         YamenDAO.add_C_Count(info[1]);
 
         String uName = RoleLogic.getRoleName(userid);
         Official_Bean pob = getUserOfficial(info[1]);
         int pgx = 0;
         if (pob != null) pgx = pob.getExploit();
 
         ChatLogic.addPrivateChat(1000, "系统", info[1], "", Util.filterString(uName + "已受您引荐成功定居" + site_name + ",您获得" + 100 + "功勋值,今后请您多费心对其进行指导尽到引荐人的职责."));
       }
 
       YamenDAO.delDJYJ(id);
       clearOfficialBufByUser(userid);
 
       r = info[2];
     }
 
     return r;
   }
 
   public static int do_RenZhi(int userid, int site)
   {
     Official_Bean ob = getUserOfficial(userid);
     if (ob == null)
     {
       return -2;
     }
     if (ob.getSite_id() != site)
     {
       return -3;
     }
 
     if (ob.getOfficial() > 0)
     {
       return -5;
     }
 
     int r = YamenDAO.do_RenZhi(userid, site);
 
     clearOfficialBufByUser(userid);
     return r;
   }
 
   public static void do_CiGuan(int user_id)
   {
     YamenDAO.del_Down_Parent(user_id);
     YamenDAO.do_CiGuan(user_id);
   }
 
   public static int add_Exploit(int userid, int exp)
   {
     YamenDAO.add_Exploit(userid, exp);
     clearOfficialBufByUser(userid);
 
     return 1;
   }
 
   public static void week_check_Official()
   {
     YamenDAO.week_Jian_Exp();
   }
 
   public static int day_check_Official()
   {
     boolean isTk = SanGuoUtil.isTK();
 
     ArrayList site_list = YamenDAO.getAllYamen();
 
     for (int i = 0; i < site_list.size(); i++)
     {
       int site = ((Integer)site_list.get(i)).intValue();
 
       ArrayList list = YamenDAO.getTopOfficialBySite(site);
 
       YamenDAO.delAllOfficialLvl(site);
 
       int cr = 0;
       int[] lvl_int = getOFFICIAL_LVL_INT_LIST();
       for (int j = 0; j < list.size(); j++)
       {
         Official_Bean ob = (Official_Bean)list.get(j);
 
         if (ob.getOfficial() > 1)
         {
           if (isTk)
           {
             switch (ob.getOfficial()) {
             case 2:
               TempLogic.userAddMoney(ob.getId(), 200, 27, 0, 0);
               break;
             case 3:
               TempLogic.userAddMoney(ob.getId(), 500, 27, 0, 0);
               break;
             case 4:
               TempLogic.userAddMoney(ob.getId(), 1500, 27, 0, 0);
               break;
             case 5:
               TempLogic.userAddGold(ob.getId(), 20, 5, 0, 0);
               break;
             case 6:
               TempLogic.userAddGold(ob.getId(), 30, 5, 0, 0);
               break;
             case 7:
               TempLogic.userAddGold(ob.getId(), 50, 5, 0, 0);
               break;
             case 8:
               TempLogic.userAddGold(ob.getId(), 60, 5, 0, 0);
               break;
             case 9:
               TempLogic.userAddGold(ob.getId(), 100, 5, 0, 0);
 
               break;
             case 10:
               TempLogic.userAddGold(ob.getId(), 140, 5, 0, 0);
 
               break;
             case 11:
               TempLogic.userAddGold(ob.getId(), 200, 5, 0, 0);
             }
 
             ChatLogic.addPrivateChat(1000, "系统", ob.getId(), "", Util.filterString("已发放本日俸禄" + OFFICIAL_LVL_FL_STR_67[ob.getOfficial()] + "."));
           }
           else
           {
             switch (ob.getOfficial()) {
             case 2:
               TempLogic.userAddMoney(ob.getId(), 200, 27, 0, 0);
               break;
             case 3:
               TempLogic.userAddMoney(ob.getId(), 500, 27, 0, 0);
               break;
             case 4:
               TempLogic.userAddMoney(ob.getId(), 1500, 27, 0, 0);
               break;
             case 5:
               TempLogic.userAddGold(ob.getId(), 2, 5, 0, 0);
               break;
             case 6:
               TempLogic.userAddGold(ob.getId(), 3, 5, 0, 0);
               break;
             case 7:
               TempLogic.userAddGold(ob.getId(), 5, 5, 0, 0);
               break;
             case 8:
               TempLogic.userAddGold(ob.getId(), 6, 5, 0, 0);
               break;
             case 9:
               TempLogic.userAddGold(ob.getId(), 10, 5, 0, 0);
 
               break;
             case 10:
               TempLogic.userAddGold(ob.getId(), 14, 5, 0, 0);
 
               break;
             case 11:
               TempLogic.userAddGold(ob.getId(), 20, 5, 0, 0);
             }
 
             ChatLogic.addPrivateChat(1000, "系统", ob.getId(), "", Util.filterString("已发放本日俸禄" + OFFICIAL_LVL_FL_STR[ob.getOfficial()] + "."));
           }
 
         }
 
         if (cr < lvl_int.length) {
           try
           {
             while ((cr < lvl_int.length - 1) && (!checkOfficial_Lvl_By_exp(ob.getExploit(), lvl_int[cr])))
             {
               cr++;
             }
 
             YamenDAO.updatea_official_lvl(ob.getId(), lvl_int[cr]);
 
             if (ob.getOfficial() < lvl_int[cr])
             {
               ChatLogic.addPrivateChat(1000, "系统", ob.getId(), "", Util.filterString("恭喜,朝廷为表彰功勋,晋升您为" + OFFICIAL_NAMES[lvl_int[cr]] + "!///您现在每天的俸禄为" + getOfficialFL(lvl_int[cr]) + "///您当前功勋值" + ob.getExploit()));
               TitleLogic.increateUserHistory(ob.getId(), 1, "晋升为" + SiteLogic.getSiteInfo(site).getName() + OFFICIAL_NAMES[lvl_int[cr]]);
 
               if (lvl_int[cr] > 1)
               {
                 TitleLogic.increateUserTitle(ob.getId(), lvl_int[cr] + 29);
               }
             }
             else if (ob.getOfficial() > lvl_int[cr])
             {
               ChatLogic.addPrivateChat(1000, "系统", ob.getId(), "", Util.filterString("因长期无所作为,朝廷降您为" + OFFICIAL_NAMES[lvl_int[cr]] + ".///您现在每天的俸禄为" + getOfficialFL(lvl_int[cr]) + "///您当前功勋值" + ob.getExploit()));
               TitleLogic.increateUserHistory(ob.getId(), 1, "降为" + SiteLogic.getSiteInfo(site).getName() + OFFICIAL_NAMES[lvl_int[cr]]);
               TitleLogic.deleteUserTitle(ob.getId(), ob.getOfficial() + 29);
               if (lvl_int[cr] > 1)
               {
                 TitleLogic.increateUserTitle(ob.getId(), lvl_int[cr] + 29);
               }
 
             }
 
             cr++;
           }
           catch (Exception e) {
             e.printStackTrace();
           }
 
         }
 
         clearOfficialBufByUser(ob.getId());
       }
     }
 
     return 1;
   }
 
   private static int[] getOFFICIAL_LVL_INT_LIST()
   {
     int sum = 0;
     for (int i = 0; i < OFFICIAL_LVL_COUNT_LIST.length; i++)
     {
       sum += OFFICIAL_LVL_COUNT_LIST[i];
     }
 
     int[] rtn = new int[sum];
 
     int cr = 0;
     for (int i = 0; i < OFFICIAL_LVL_COUNT_LIST.length; i++)
     {
       int lvl = 11 - i;
       int count = OFFICIAL_LVL_COUNT_LIST[i];
 
       for (int j = 0; j < count; j++)
       {
         rtn[cr] = lvl;
         cr++;
       }
 
     }
 
     return rtn;
   }
 
   public static int day_Exp_loop()
   {
     day_check_Official();
 
     return 1;
   }
 
   private static void setFC(int u_id, int site, int exp)
   {
     if (exp < 1) return;
 
     Official_Bean ob = getUserOfficial(u_id);
     if (ob == null) return;
     if ((ob.getOfficial() > 0) && (ob.getSite_id() == site))
     {
       add_Exploit(u_id, exp);
 
       if (fc_Tmp_HashT.containsKey(new Integer(u_id)))
       {
         int ex = ((Integer)fc_Tmp_HashT.get(new Integer(u_id))).intValue();
         fc_Tmp_HashT.put(new Integer(u_id), new Integer(ex + exp));
       }
       else
       {
         fc_Tmp_HashT.put(new Integer(u_id), new Integer(exp));
       }
 
       if (((int)(exp * 0.2D) > 0) && (ob.getParent() > 0))
       {
         setFC(ob.getParent(), site, (int)(exp * 0.2D));
       }
     }
   }
 
   private static boolean checkOfficial_Lvl_By_exp(int exp, int lvl)
   {
     if (exp >= OFFICIAL_LVL_NEED_EXP[lvl])
     {
       return true;
     }
 
     return false;
   }
 
   private static int check_DengJi(Official_Bean ob, int site)
   {
     int r = 1;
 
     City_Bean cb = getCity_Bean(site);
     if (!cb.canDJ())
     {
       return -12;
     }
 
     if (ob == null) return 1;
 
     if ((InnLogic.getUserHouse(ob.getId()) != null) && (ob.getSite_id() != site))
     {
       return -6;
     }
 
     if ((ob.getOfficial() > 0) && (ob.getSite_id() != site)) return -7;
 
     return r;
   }
 
   public static ArrayList<UserInfo> getMyAllFriendCanYJ_T(int user_id)
   {
     ArrayList list = SanGuoLogic.getMyAllFriend(user_id);
 
     ArrayList rtn_list = new ArrayList();
 
     for (int i = 0; i < list.size(); i++)
     {
       Official_Bean ob = getUserOfficial(((UserInfo)list.get(i)).getId());
       if ((ob == null) && (((UserInfo)list.get(i)).getGrade() >= 15))
       {
         rtn_list.add((UserInfo)list.get(i));
       }
     }
 
     return rtn_list;
   }
 
   public static ArrayList<UserInfo> getMyAllFriendCanYJ(int userid)
   {
     return getMyAllFriendCanYJ_T(userid);
   }
 
   public static ArrayList<UserRole> getMyAllCanYJ()
   {
     ArrayList al = new ArrayList();
     int count = 0;
     for (Enumeration e = Session.getSessions(); (count < 30) && (e.hasMoreElements()); ) {
       Session sess = (Session)e.nextElement();
       if (sess != null) {
         UserManager um = User.getUserManagerCache(sess.getSid());
         if (um != null)
         {
           UserRole ur = User.getUserManagerCache(sess.getSid()).getUserRole();
           if (ur.getLvl() >= 15)
           {
             if (getUserOfficial(ur.getId()) == null)
             {
               al.add(ur);
               count++;
             }
           }
         }
       }
 
     }
 
     return al;
   }
 
   public static int checkCanYJ(int id)
   {
     int r = 1;
     if (id == 0) return -3;
 
     Official_Bean ob = getUserOfficial(id);
 
     if (ob != null) return -1;
 
     UserRole user = User.loadUserRole(id);
     if ((user == null) || (user.getLvl() < 15)) return -2;
 
     return r;
   }
 
   public static int searchByID(String id)
   {
     int r = 0;
     try
     {
       r = Integer.parseInt(id);
     }
     catch (Exception localException)
     {
     }
     return r;
   }
 
   public static int searchByName(String name)
   {
     int r = 0;
 
     YamenDAO.searchByName(name);
 
     return r;
   }
 
   public static int send_YQ(int userid, int add_user, int site, String content, String para)
   {
     String name = RoleLogic.getRoleName(userid);
 
     int yj_id = YamenDAO.saveDJYJ(add_user, userid, site);
 
     String player_url = SanGuoUtil.getContentUrl(name, "playerinfo.jsp?para=&amp;userid=" + userid);
 
     String siteName = "朝廷使者邀请您到xx定居,定居后您将成为xx居民.".replaceAll("xx", SiteLogic.getSiteInfo(site).getName());
 
     UserHeadInfo.addHeadInfo_Type3(add_user, name + "退出与您的结义关系,请问您对此的态度", 
       "同意", 711, yj_id, 0, 0, 0, 0, "取消", 712, yj_id, 0, 0, 0, 0);
 
     return 1;
   }
 
   public static int del_parent(int userid, int p_user, String name)
   {
     int r = YamenDAO.del_parent(userid, p_user);
 
     if (r == 1)
     {
       add_Exploit(p_user, -100);
 
       YamenDAO.ts_C_Count(p_user);
 
       ChatLogic.addPrivateChat(1000, "系统", p_user, "", Util.filterString("犹豫您没有尽到辅导义务," + name + "与您解除了引荐关系.你为此损失功勋100."));
     }
 
     return r;
   }
 
   public static void check_offline_user()
   {
     YamenDAO.check_offline_user();
   }
 
   public static Official_Bean getUserOfficial(int userid)
   {
     Official_Bean rb = null;
     String key = "SGgetUserOfficial|" + userid;
     if ((rb = (Official_Bean)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       rb = YamenDAO.getUserOfficial(userid);
 
       if (rb == null)
       {
         rb = new Official_Bean();
         rb.setSite_id(-1);
       }
 
       FluctuantCache.getInstance().putCacheObject(key, rb);
     }
 
     if ((rb != null) && (rb.getSite_id() == -1))
     {
       return null;
     }
 
     return rb;
   }
 
   public static City_Bean getCity_Bean(int site)
   {
     City_Bean rb = null;
     String key = "SGgetCity_Bean|" + site;
     if ((rb = (City_Bean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       rb = YamenDAO.getCity_Bean(site);
       FluctuantCache.getInstance().putCacheObject(key, rb);
     }
     return rb;
   }
 
   public static void clearOfficialBufByUser(int userid)
   {
     String key = "SGgetUserOfficial|" + userid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearCityBufBySite(int site)
   {
     String key = "SGgetCity_Bean|" + site;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.YamenLogic
 * JD-Core Version:    0.6.2
 */