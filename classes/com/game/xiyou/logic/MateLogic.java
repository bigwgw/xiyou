 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.MateBean;
 import com.game.xiyou.bean.MateMemBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.MateDAO;
 import com.game.xiyou.db.TitleDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 
 public class MateLogic
 {
   public static final int MIN_MATE_HYD = 1000;
 
   public static MateMemBean getMateMemBeanByUserID(int uid)
   {
     MateMemBean mmb = null;
     String key = "SGgetMateBeanByUserID|" + uid;
     if ((mmb = (MateMemBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       mmb = MateDAO.getMateMemBeanByUserID(uid);
 
       FluctuantCache.getInstance().putCacheObject(key, mmb);
     }
 
     return mmb;
   }
 
   public static MateBean getMateBeanByID(int mid)
   {
     MateBean mb = null;
     String key = "SGgetMateBeanByID|" + mid;
     if ((mb = (MateBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       mb = MateDAO.getMateBeanByID(mid);
       FluctuantCache.getInstance().putCacheObject(key, mb);
     }
     return mb;
   }
 
   public static ArrayList<MateMemBean> getMateMemList(int mate_id)
   {
     ArrayList abl = null;
     String key = "SGgetMateMemList|" + mate_id;
     if ((abl = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       abl = MateDAO.getMateMemList(mate_id);
       FluctuantCache.getInstance().putCacheObject(key, abl);
     }
     return abl;
   }
 
   public static ArrayList<MateBean> getMatesByFrd(int a_user, int site_id)
   {
     ArrayList abl = null;
 
     abl = MateDAO.getMatesByFrd(a_user, site_id);
 
     return abl;
   }
 
   public static ArrayList<UserRole> getFrdByUser(int user_id)
   {
     ArrayList abl = null;
     String key = "SGgetFrdByUser|" + user_id;
     if ((abl = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       abl = MateDAO.getFrdByUser(user_id);
       FluctuantCache.getInstance().putCacheObject(key, abl);
     }
 
     ArrayList abl2 = new ArrayList();
     for (int i = 0; i < abl.size(); i++)
     {
       if (SiteLogic.getUserWhere(((UserRole)abl.get(i)).getId()) != null)
       {
         abl2.add((UserRole)abl.get(i));
       }
 
     }
 
     return abl2;
   }
 
   public static int create_Mate(int user_id, int site, String name, int type)
   {
     int rtn = 0;
 
     rtn = MateDAO.create_Mate(user_id, site, name, type);
 
     addMateMem(user_id, rtn);
 
     return rtn;
   }
 
   public static int addMateMem(int user_id, int mate_id)
   {
     int rtn = 0;
     rtn = MateDAO.addMateMem(user_id, mate_id);
 
     clearMateBufByID(mate_id);
 
     return rtn;
   }
 
   public static int cancelMate(int mate_id, int user_id, int use_goods_type)
   {
     int rtn = 0;
 
     ArrayList list = getMateMemList(mate_id);
     for (int i = 0; i < list.size(); i++)
     {
       clearMateBufByUser(((MateMemBean)list.get(i)).getUser_id());
     }
 
     rtn = MateDAO.cancelMate(mate_id);
 
     if (use_goods_type == 99) {
       BdSilverLogic.userAddBinDingGoods(user_id, 75, 1, 3);
     }
     else {
       Goods_Logic.userAddGoods(user_id, 75, 1, 3);
     }
 
     clearMateBufByID(mate_id);
 
     return rtn;
   }
 
   public static int startMate(int mate_id, String place)
   {
     int rtn = 0;
 
     rtn = MateDAO.startMate(mate_id);
 
     ArrayList list = getMateMemList(mate_id);
 
     String name = "";
 
     String mate_name = "";
 
     for (int i = 0; i < list.size(); i++)
     {
       clearMateBufByUser(((MateMemBean)list.get(i)).getUser_id());
 
       name = name + ((MateMemBean)list.get(i)).getUser_name() + ",";
 
       TitleLogic.increateUserTitleForBrother(((MateMemBean)list.get(i)).getUser_id(), ((MateMemBean)list.get(i)).getMate_name());
 
       ChatLogic.addSystemMessage(((MateMemBean)list.get(i)).getUser_id(), "恭喜您获得" + ((MateMemBean)list.get(i)).getMate_name() + "的称号");
 
       mate_name = ((MateMemBean)list.get(i)).getMate_name();
     }
 
     if (name.length() > 5)
     {
       ChatLogic.sendWordChat(name + "在" + place + "结义金兰,从此人称" + "\"" + mate_name + "\"" + ",兄弟同心!共闯西游!");
     }
     clearMateBufByID(mate_id);
     return rtn;
   }
 
   public static int quitMate(int mate_id, int user_id)
   {
     int rtn = 0;
 
     rtn = MateDAO.quitMate(mate_id, user_id);
     TitleDAO.deletUserTitle(user_id, mate_id);
     clearMateBufByID(mate_id);
     clearMateBufByUser(user_id);
     return rtn;
   }
 
   public static boolean checkFrd(int c_user, int a_user)
   {
     boolean rtn = false;
     rtn = MateDAO.checkFrd(c_user, a_user);
 
     return rtn;
   }
 
   public static boolean checkFrdYQ(int user, int m_id)
   {
     boolean rtn = false;
     rtn = MateDAO.checkFrdYQ(user, m_id);
 
     return rtn;
   }
 
   public static int addYQ(int mate_id, int user_id, int site)
   {
     int rtn = 0;
     rtn = MateDAO.addYQ(mate_id, user_id);
 
     return rtn;
   }
 
   public static int memQuit(int mate_id, int user_id)
   {
     int rtn = 1;
 
     rtn = MateDAO.addMemQuit(mate_id, user_id);
 
     String name = TempLogic.getUserName(user_id);
     String player_url = SanGuoUtil.getContentUrl(name, "playerinfo.jsp?para=&amp;userid=" + user_id);
 
     ArrayList list = getMateMemList(mate_id);
     for (int i = 0; i < list.size(); i++)
     {
       MateMemBean mmb = (MateMemBean)list.get(i);
       if (mmb.getUser_id() != user_id)
       {
         UserHeadInfo.addHeadInfo_Type3(mmb.getUser_id(), name + "退出与您的结义关系,请问您对此的态度", 
           "谅解", 709, user_id, mmb.getMate_id(), 1, 0, 0, "气愤", 709, user_id, mmb.getMate_id(), 2, 0, 0);
       }
 
     }
 
     quitMate(mate_id, user_id);
 
     if (getMateMemList(mate_id).size() < 2)
     {
       rtn = MateDAO.cancelMate(mate_id);
     }
 
     return rtn;
   }
 
   public static int do_Quit_TP(int mate_id, int user_id, int q_user, int type)
   {
     if (MateDAO.has_Quit_TP(mate_id, user_id, q_user))
     {
       return -6;
     }
 
     MateDAO.addQuitTP(mate_id, user_id, q_user, type);
 
     if (type == 2)
     {
       if (getFDQuitCount(mate_id, q_user) == 0)
       {
         User.increateRoleHonour(q_user, -100);
       }
 
       MateDAO.addQuitFD(mate_id, q_user);
     }
 
     return 1;
   }
 
   public static void check_quit()
   {
     MateDAO.check_quit();
   }
 
   public static int getFDQuitCount(int mate_id, int user_id)
   {
     return MateDAO.getFDQuitCount(mate_id, user_id);
   }
 
   public static void clearMateBufByID(int mate_id)
   {
     String key = "SGgetMateMemList|" + mate_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetMateBeanByID|" + mate_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearMateBufByUser(int uid)
   {
     String key = "SGgetMateBeanByUserID|" + uid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.MateLogic
 * JD-Core Version:    0.6.2
 */