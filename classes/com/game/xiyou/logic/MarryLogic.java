 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.MarryBean;
 import com.game.xiyou.bean.UserInfo;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.MarryDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import com.sjgo5.forum.Util;
 import java.util.ArrayList;
 
 public class MarryLogic
 {
   public static final int MIN_MARRY_HYD = 2000;
 
   public static ArrayList<UserRole> getMyAllOnlinFriendCanMarry(int userid, int user_sex)
   {
     ArrayList rb = null;
     String key = "SGgetMyAllOnlinFriendCanMarry|" + userid;
     if ((rb = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       rb = MarryDAO.getCanMarryByUser(userid, (user_sex + 1) % 2);
       FluctuantCache.getInstance().putCacheObject(key, rb);
     }
 
     ArrayList abl2 = new ArrayList();
     for (int i = 0; i < rb.size(); i++)
     {
       if (SiteLogic.getUserWhere(((UserRole)rb.get(i)).getId()) != null)
       {
         abl2.add((UserRole)rb.get(i));
       }
 
     }
 
     return abl2;
   }
 
   public static int addYQ(int user_id, int marry_id, int site_id)
   {
     int rtn = 0;
     rtn = MarryDAO.addYQ(user_id, marry_id, site_id);
     clearMarryBufByQH(marry_id);
     return rtn;
   }
 
   public static int cancelYQ(MarryBean mb)
   {
     int rtn = 0;
     rtn = MarryDAO.cancelYQ(mb.getUser_id());
 
     if (rtn == 1) ChatLogic.addPrivateChat(1000, "系统", mb.getMarry_user_id(), "", mb.getUser_name() + "取消了向您的求婚.");
 
     clearMarryBufByQH(mb.getMarry_user_id());
     clearMarryBufByUser(mb.getUser_id());
     return rtn;
   }
 
   public static int do_Mary(MarryBean mb)
   {
     int rtn = 1;
 
     MarryDAO.setSpouse(mb.getUser_id(), mb.getMarry_user_id());
     MarryDAO.setSpouse(mb.getMarry_user_id(), mb.getUser_id());
 
     ChatLogic.addPrivateChat(1000, "系统", mb.getUser_id(), "", mb.getMarry_user_name() + "同意了您的求婚,并与您喜结连理.");
 
     ArrayList list = getMarryInfoByQH(mb.getMarry_user_id());
     for (int i = 0; i < list.size(); i++)
     {
       MarryBean bean = (MarryBean)list.get(i);
       if (bean.getUser_id() != mb.getUser_id()) {
         ChatLogic.addPrivateChat(1000, "系统", mb.getUser_id(), "", mb.getMarry_user_name() + "拒绝了您的求婚.");
       }
     }
     ArrayList list2 = getMarryInfoByQH(mb.getUser_id());
     for (int i = 0; i < list2.size(); i++)
     {
       MarryBean bean = (MarryBean)list2.get(i);
       if (bean.getUser_id() != mb.getMarry_user_id()) {
         ChatLogic.addPrivateChat(1000, "系统", mb.getUser_id(), "", mb.getMarry_user_name() + "拒绝了您的求婚.");
       }
 
     }
 
     MarryDAO.del_QH(mb.getMarry_user_id());
     MarryDAO.del_QH(mb.getUser_id());
 
     clearMarryBufByQH(mb.getMarry_user_id());
     clearMarryBufByQH(mb.getUser_id());
 
     clearMarryBufByUser(mb.getUser_id());
     clearMarryBufByUser(mb.getMarry_user_id());
 
     TitleLogic.increateUserHistory(mb.getUser_id(), 1, "与" + mb.getMarry_user_name() + "喜结连理");
     TitleLogic.increateUserHistory(mb.getMarry_user_id(), 1, "与" + mb.getUser_name() + "喜结连理");
 
     ChatLogic.sendWordChat("恭喜" + mb.getUser_name() + "与" + mb.getMarry_user_name() + "喜结连理,祝他们白头偕老,永结同心");
 
     if (FunctionSettingLogic.getHDStateFromMaster(16))
     {
       if (!HDLogic.isGetReward(mb.getUser_id(), 16))
       {
         int ret = HDLogic.insertActivityBonus(mb.getUser_id(), 1, 16);
         if (ret == 1) {
           Goods_Logic.userAddGoods(mb.getUser_id(), 73, 1, 90);
           ChatLogic.addPrivateChat(1000, "系统", mb.getUser_id(), "", Util.filterString("恭喜您获得情人节活动奖励礼盒一个"));
         }
       }
       if (!HDLogic.isGetReward(mb.getMarry_user_id(), 16))
       {
         int ret = HDLogic.insertActivityBonus(mb.getMarry_user_id(), 1, 16);
         if (ret == 1) {
           Goods_Logic.userAddGoods(mb.getMarry_user_id(), 73, 1, 90);
           ChatLogic.addPrivateChat(1000, "系统", mb.getMarry_user_id(), "", Util.filterString("恭喜您获得情人节活动奖励礼盒一个"));
         }
 
       }
 
     }
 
     ArrayList listf1 = SanGuoLogic.getMyAllFriend(mb.getMarry_user_id());
     for (int i = 0; i < listf1.size(); i++)
     {
       if (((UserInfo)listf1.get(i)).getId() != mb.getUser_id())
         ChatLogic.addPrivateChat(1000, "系统", ((UserInfo)listf1.get(i)).getId(), "", "您的朋友" + mb.getUser_name() + "与" + mb.getMarry_user_name() + "喜结连理");
     }
     ArrayList listf2 = SanGuoLogic.getMyAllFriend(mb.getUser_id());
     for (int i = 0; i < listf2.size(); i++)
     {
       if (((UserInfo)listf2.get(i)).getId() != mb.getMarry_user_id()) {
         ChatLogic.addPrivateChat(1000, "系统", ((UserInfo)listf2.get(i)).getId(), "", "您的朋友" + mb.getMarry_user_name() + "与" + mb.getUser_name() + "喜结连理");
       }
     }
     clearMarryBufByQH(mb.getMarry_user_id());
     clearMarryBufByUser(mb.getUser_id());
 
     return rtn;
   }
 
   public static int do_qzlh(UserRole user, UserRole m_user)
   {
     int rtn = 1;
 
     if ((user == null) || (m_user == null))
     {
       return -3;
     }
 
     MarryDAO.setSpouse(user.getId(), 0);
     MarryDAO.setSpouse(m_user.getId(), 0);
 
     SanGuoLogic.clearHyd(user.getId(), m_user.getId());
     SanGuoLogic.clearHyd(m_user.getId(), user.getId());
 
     TempLogic.userAddMoney(user.getId(), -100000, 23, 0, 0);
 
     MarryDAO.del_xylh(user.getId(), m_user.getId());
 
     ChatLogic.addPrivateChat(1000, "系统", m_user.getId(), "", "您的配偶" + user.getName() + "与您强制解除了婚姻关系,恭喜您恢复了自由身");
 
     return rtn;
   }
 
   public static int do_xylh(UserRole user, UserRole m_user)
   {
     int rtn = 1;
 
     if ((user == null) || (m_user == null))
     {
       return -3;
     }
     if (MarryDAO.has_xylh(user.getId()))
     {
       return -5;
     }
 
     rtn = MarryDAO.do_xylh(user.getId(), m_user.getId());
 
     if (rtn == 1)
     {
       UserHeadInfo.addHeadInfo_Type3(m_user.getId(), user.getName() + "申请与您离婚,是否同意离婚？", "同意", 708, 9, 0, 0, 0, 0, "取消", 708, 1, 0, 0, 0, 0);
 
       TempLogic.userAddMoney(user.getId(), -10000, 23, 0, 0);
     }
 
     return rtn;
   }
 
   public static int do_xylh_ty(UserRole user, UserRole m_user)
   {
     int rtn = 1;
 
     if ((user == null) || (m_user == null))
     {
       return -3;
     }
 
     MarryDAO.setSpouse(user.getId(), 0);
     MarryDAO.setSpouse(m_user.getId(), 0);
 
     SanGuoLogic.clearHyd(user.getId(), m_user.getId());
     SanGuoLogic.clearHyd(m_user.getId(), user.getId());
 
     MarryDAO.del_xylh(m_user.getId(), user.getId());
 
     ChatLogic.addPrivateChat(1000, "系统", m_user.getId(), "", user.getName() + "同意了您的协议离婚,婚姻关系已解除,恭喜您恢复了自由身");
 
     return rtn;
   }
 
   public static int do_xylh_fj(UserRole user, UserRole m_user)
   {
     int rtn = 1;
 
     if ((user == null) || (m_user == null))
     {
       return -3;
     }
 
     ChatLogic.addPrivateChat(1000, "系统", m_user.getId(), "", user.getName() + "拒绝了您的离婚申请,您可以缴纳10万两与她强制离婚");
 
     MarryDAO.del_xylh(m_user.getId(), user.getId());
 
     TempLogic.userAddMoney(m_user.getId(), 10000, 23, 0, 0);
 
     return rtn;
   }
 
   public static int do_xylh_gq(UserRole user, UserRole m_user)
   {
     int rtn = 1;
 
     MarryDAO.setSpouse(user.getId(), 0);
     MarryDAO.setSpouse(m_user.getId(), 0);
 
     SanGuoLogic.clearHyd(user.getId(), m_user.getId());
     SanGuoLogic.clearHyd(m_user.getId(), user.getId());
 
     MarryDAO.del_xylh(user.getId(), m_user.getId());
 
     ChatLogic.addPrivateChat(1000, "系统", user.getId(), "", "您提出与" + m_user.getName() + "的协议离婚由于对方两周内没有答复离婚自动生效,婚姻关系已解除,恭喜您恢复了自由身");
 
     ChatLogic.addPrivateChat(1000, "系统", m_user.getId(), "", "由于您没有在两周内答复" + user.getName() + "提出的离婚申请离婚自动生效,婚姻关系已解除,恭喜您恢复了自由身");
 
     return rtn;
   }
 
   public static void check_xylh_sq()
   {
     MarryDAO.check_xylh_sq();
   }
 
   public static MarryBean getMarryInfoByUser(int userid)
   {
     MarryBean mb = null;
     String key = "SGgetMarryInfoByUser|" + userid;
     if ((mb = (MarryBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       mb = MarryDAO.getMarryInfoByUser(userid);
       FluctuantCache.getInstance().putCacheObject(key, mb);
     }
     return mb;
   }
 
   public static ArrayList<MarryBean> getMarryInfoByQH(int userid)
   {
     ArrayList rb = null;
     String key = "SGgetMarryInfoByQH|" + userid;
     if ((rb = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       rb = MarryDAO.getMarryInfoByQH(userid);
       FluctuantCache.getInstance().putCacheObject(key, rb);
     }
     return rb;
   }
 
   public static boolean checkFrd(int c_user, int a_user)
   {
     boolean rtn = false;
     rtn = MarryDAO.checkFrd(c_user, a_user);
 
     return rtn;
   }
 
   public static void clearMarryBufByUser(int user)
   {
     String key = "SGgetMyAllOnlinFriendCanMarry|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetMarryInfoByUser|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearMarryBufByQH(int user)
   {
     String key = "SGgetMarryInfoByQH|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.MarryLogic
 * JD-Core Version:    0.6.2
 */