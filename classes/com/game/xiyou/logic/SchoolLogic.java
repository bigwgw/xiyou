 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.BaiShiBean;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.SmlBean;
 import com.game.xiyou.bean.UserInfo;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.db.SanGuoDAO;
 import com.game.xiyou.db.SchoolDAO;
 import com.game.xiyou.manager.Session;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 import java.util.Enumeration;
 import java.util.Hashtable;
 
 public class SchoolLogic
 {
   public static final int MIN_ST_LEVEL = 20;
   public static final int MAX_BS_LEVEL = 50;
   public static Hashtable<Integer, SmlBean> MR_GX_HT = new Hashtable();
 
   public static byte[] do_sml_skill = new byte[1];
 
   public static byte[] do_sml_exp = new byte[1];
 
   public static ArrayList<BaiShiBean> getBaiShiList(int type)
   {
     ArrayList abl = null;
     String key = "SGgetBaiShiList|" + type;
     if ((abl = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       abl = SchoolDAO.getBaiShiList(type);
       FluctuantCache.getInstance().putCacheObject(key, abl);
     }
     return abl;
   }
 
   public static ArrayList<BaiShiBean> getBaiShiListByLevel(int user_id, int level, int type)
   {
     ArrayList abl = getBaiShiList(type);
     ArrayList rtn = new ArrayList();
 
     for (int i = 0; i < abl.size(); i++)
     {
       if (SiteLogic.getUserWhere(((BaiShiBean)abl.get(i)).getId()) != null)
       {
         if (type == 0)
         {
           if (level > ((BaiShiBean)abl.get(i)).getLvl())
           {
             if (user_id != ((BaiShiBean)abl.get(i)).getUserid()) {
               rtn.add((BaiShiBean)abl.get(i));
             }
           }
 
         }
         else if (level < ((BaiShiBean)abl.get(i)).getLvl())
         {
           if (user_id != ((BaiShiBean)abl.get(i)).getUserid()) {
             rtn.add((BaiShiBean)abl.get(i));
           }
         }
       }
     }
 
     return rtn;
   }
 
   public static ArrayList<UserRole> getTIE_RP_TIE(int t_id, int type)
   {
     ArrayList abl = null;
     String key = "SGgetTIE_RP_TIE|" + t_id + "|" + type;
     if ((abl = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       abl = SchoolDAO.getTIE_RP_TIE(t_id, type);
       FluctuantCache.getInstance().putCacheObject(key, abl);
     }
     return abl;
   }
 
   public static BaiShiBean getBaiShiByUser(int user_id, int type)
   {
     BaiShiBean bb = null;
     String key = "SGgetBaiShiByUser|" + user_id + "|" + type;
     if ((bb = (BaiShiBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bb = SchoolDAO.getBaiShiByUser(user_id, type);
       FluctuantCache.getInstance().putCacheObject(key, bb);
     }
     return bb;
   }
 
   public static int do_bs(int user_id, int t_user_id)
   {
     int td_count = SchoolDAO.getUserTD_Count(t_user_id);
 
     UserRole t_ur = User.loadUserRole(t_user_id);
     String t_name = t_ur.getName();
     int t_lvl = t_ur.getLvl();
     int can_td_c2 = getMaxSTCountByLevel(t_lvl);
 
     if (td_count >= can_td_c2)
     {
       return -6;
     }
 
     boolean today_has_st = SchoolDAO.get_today_has_st(t_user_id);
     if (today_has_st)
     {
       return -5;
     }
 
     if (getUserTeacher(t_user_id) == user_id) {
       return -2;
     }
 
     if (getUserTeacher(user_id) != 0)
     {
       SchoolDAO.del_TIE(user_id, 0);
       SchoolDAO.del_RP_By_RpUSER(user_id, 1);
       clearRPBuf(t_user_id, 1);
       clearRPBuf(user_id, 0);
       return -1;
     }
 
     int r = SchoolDAO.do_bs(user_id, t_user_id);
 
     if (r == 1)
     {
       SchoolDAO.del_TIE(user_id, 0);
       SchoolDAO.del_RP_By_RpUSER(user_id, 1);
 
       SanGuoDAO.deleteAddFriendApply(user_id, t_user_id);
       SanGuoDAO.deleteAddFriendApply(t_user_id, user_id);
 
       if (!SanGuoLogic.isMyFriend(user_id, t_user_id))
       {
         SchoolDAO.insertFriend(user_id, t_user_id);
       }
       if (!SanGuoLogic.isMyFriend(t_user_id, user_id))
       {
         SchoolDAO.insertFriend(t_user_id, user_id);
       }
 
       SanGuoLogic.terminateMyAllFriendCache(user_id);
       SanGuoLogic.terminateMyAllFriendCache(t_user_id);
 
       String s_name = RoleLogic.getRoleName(user_id);
 
       ChatLogic.addPrivateChat(1000, "系统", user_id, "", "您与" + t_name + "成功结为师徒关系,师父在线,您可获得10%经验值加成,师父不在线,您可获得5%经验值加成");
       ChatLogic.addPrivateChat(1000, "系统", t_user_id, "", "您与" + s_name + "成功结为师徒关系,明日起弟子在50级内升级,您将获得与徒弟级别相等的体力值奖励,弟子30级后升级,您将获得与徒弟升级同样的银两奖励!");
 
       td_count = SchoolDAO.getUserTD_Count(t_user_id);
 
       int can_td_c = getMaxSTCountByLevel(t_lvl);
       if (can_td_c < 2) can_td_c = 2;
       if (td_count >= can_td_c)
       {
         SchoolDAO.del_TIE(t_user_id, 1);
         SchoolDAO.del_RP_By_RpUSER(t_user_id, 0);
         if (td_count == 5)
           ChatLogic.addPrivateChat(1000, "系统", t_user_id, "", "您已有" + can_td_c + "个徒弟,已达收徒上限,收徒贴自动撤销.");
         else {
           ChatLogic.addPrivateChat(1000, "系统", t_user_id, "", "您已有" + can_td_c + "个徒弟,收徒贴自动撤销,通过提高等级可以继续收徒");
         }
 
       }
 
       clearBufByUser(t_user_id, 1);
       clearUserTeacherBuf(user_id);
       clearTeacherUserBuf(t_user_id);
       clearRPBuf(t_user_id, 1);
 
       AccomplishmentLogic.updateAccomplishment(user_id, 10, 0, 0);
       AccomplishmentLogic.updateAccomplishment(t_user_id, 11, 0, 0);
     }
 
     return r;
   }
 
   public static int do_cs(int user_id)
   {
     int t_user = getUserTeacher(user_id);
     if (t_user == 0)
     {
       return -1;
     }
 
     int r = SchoolDAO.do_cs(user_id);
 
     if (r == 1)
     {
       String s_name = RoleLogic.getRoleName(user_id);
       String t_name = RoleLogic.getRoleName(t_user);
 
       ChatLogic.addPrivateChat(1000, "系统", user_id, "", "您已出师，与" + t_name + "的师徒关系已解除");
 
       int st_state = SchoolDAO.getBS_State(user_id);
 
       if (st_state == 0)
       {
         ChatLogic.addPrivateChat(1000, "系统", t_user, "", "您的徒弟" + s_name + "已经青出于蓝,超过了您的实力,现出徒自立门户!");
       }
       else if (st_state == 2)
       {
         UserRole ur = TempLogic.getUserRoleBuf(user_id);
         int money = ur.getLvl() * 1000;
         ChatLogic.addPrivateChat(1000, "系统", t_user, "", "您的徒弟" + s_name + "已经青出于蓝,超过了您的实力,现出徒自立门户!为了答谢师尊长久的照顾之恩,特献上" + money + "两谢礼一份,师尊珍重!");
         TempLogic.userAddMoney(t_user, money, 39, 0, 0);
 
         ur.setMr_t_rid(0);
         RoleDAO.update_mr_t_rid(user_id, 0);
       }
 
       clearUserTeacherBuf(user_id);
       clearTeacherUserBuf(t_user);
       clearRPBuf(t_user, 1);
     }
 
     return r;
   }
 
   public static int do_cs_up_MT(UserRole ur)
   {
     if (ur == null)
     {
       return 1;
     }
 
     int user_id = ur.getId();
 
     int t_user = getUserTeacher(user_id);
     if (t_user == 0)
     {
       return -1;
     }
 
     int st_state = SchoolDAO.getBS_State(user_id);
     if (st_state == 2)
     {
       return 0;
     }
 
     int days = SchoolDAO.getBS_Days(user_id);
 
     if (days < 10)
     {
       return 0;
     }
 
     int r = SchoolDAO.do_cs_to_MR(user_id);
 
     if (r == 1)
     {
       String s_name = RoleLogic.getRoleName(user_id);
       String t_name = RoleLogic.getRoleName(t_user);
 
       ChatLogic.addPrivateChat(1000, "系统", t_user, "", "您的徒弟" + s_name + "经过努力修炼和您的精心教导,已经达到50级,正式成为您的门人,并在以后为您贡献大量的经验奖励,您恢复了1个收徒名额,可以继续收徒了。");
 
       ChatLogic.sendWordChat("'" + t_name + "'高徒'" + s_name + "',实力进境迅猛,正式升格为门人,恭喜'" + t_name + "'桃李满天下!");
 
       ur.setMr_t_rid(t_user);
       RoleDAO.update_mr_t_rid(user_id, t_user);
 
       MyGoodsBean mgb = Goods_Logic.getMyGoods(t_user, 283);
       if ((mgb == null) || (mgb.getNum() < 1))
       {
         Goods_Logic.userAddGoods(t_user, 283, 1, 4);
 
         SmlBean sml = get_MR_T_SML_info(t_user);
         if (sml == null)
         {
           SchoolDAO.insert_MR_T_SML_info(t_user, 0, 0, 0, 0, 0, 0);
         }
 
       }
 
       clearUserTeacherBuf(user_id);
       clearTeacherUserBuf(t_user);
 
       clearRPBuf(t_user, 1);
     }
 
     return r;
   }
 
   public static int do_jcgx_T(int user_id, int t_user, int type)
   {
     if (t_user != getUserTeacher(user_id))
     {
       return -77;
     }
 
     if ((t_user <= 0) || (user_id <= 0))
     {
       return -77;
     }
 
     int r = SchoolDAO.do_cs(user_id);
 
     if (r == 1)
     {
       String s_name = RoleLogic.getRoleName(user_id);
       String t_name = RoleLogic.getRoleName(t_user);
 
       if (type == 1)
       {
         int kj = 0;
 
         UserInfo aa = SanGuoLogic.getMyFriend(user_id, t_user);
         if (aa != null)
         {
           kj = aa.getHyd() / 10;
           if (kj > 100) kj = 100;
           if (kj < 0) kj = 0;
 
           User.increateRoleHonour(user_id, -kj);
         }
 
         ChatLogic.addPrivateChat(1000, "系统", user_id, "", "您已与" + t_name + "解除师徒关系");
         ChatLogic.addPrivateChat(1000, "系统", t_user, "", "您的徒弟" + s_name + "已与您解除师徒关系.");
       }
       else
       {
         ChatLogic.addPrivateChat(1000, "系统", user_id, "", "您的师傅" + t_name + "已与您解除师徒关系");
         ChatLogic.addPrivateChat(1000, "系统", t_user, "", "您已与" + s_name + "解除师徒关系");
       }
 
       clearUserTeacherBuf(user_id);
       clearTeacherUserBuf(t_user);
       clearRPBuf(t_user, 1);
     }
 
     return r;
   }
 
   public static int del_TIE(int user_id, int type)
   {
     int r = SchoolDAO.del_TIE(user_id, type);
 
     return r;
   }
 
   public static int do_RP(int user_id, int t_s_user_id, int type)
   {
     if (type == 1)
     {
       if (getUserTeacher(user_id) != 0)
       {
         return -1;
       }
     }
 
     String r_name = RoleLogic.getRoleName(user_id);
 
     int r = SchoolDAO.do_RP(user_id, t_s_user_id, type);
 
     if (type == 0)
     {
       ChatLogic.addPrivateChat(1000, "系统", t_s_user_id, "", r_name + "回复了您的拜师帖,请回到老夫子查看");
     }
     else
     {
       ChatLogic.addPrivateChat(1000, "系统", t_s_user_id, "", r_name + "回复了您的招徒帖,请回到老夫子查看");
     }
 
     clearRPBuf(t_s_user_id, type);
     return r;
   }
 
   public static int del_RP_By_RpUSERandTID(int user_id, int t_s_user_id, int type)
   {
     int r = SchoolDAO.del_RP_By_RpUSERandTID(user_id, t_s_user_id, type);
 
     clearRPBuf(t_s_user_id, type);
     return r;
   }
 
   public static int do_FB_BST(int user_id, String content, int type)
   {
     if (type == 0)
     {
       if (getUserTeacher(user_id) != 0)
       {
         return -2;
       }
 
     }
 
     int r = SchoolDAO.do_FB_BST(user_id, content, type);
 
     clearBufByUser(user_id, type);
 
     return r;
   }
 
   public static int do_Update_BST(int user_id, String content, int type)
   {
     int r = SchoolDAO.do_Update_BST(user_id, content, type);
 
     clearBufByUser(user_id, type);
 
     return r;
   }
 
   public static int getUserTeacher(int user_id)
   {
     Integer t_id = null;
     String key = "SGgetUserTeacher|" + user_id;
     if ((t_id = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       t_id = SchoolDAO.getUserTeacher(user_id);
       FluctuantCache.getInstance().putCacheObject(key, t_id);
     }
     return t_id.intValue();
   }
 
   public static boolean hasRP(int user_id, int t_user, int type)
   {
     return SchoolDAO.hasRP(user_id, t_user, type);
   }
 
   public static ArrayList<UserRole> getCZTNewUserByLevel(int level)
   {
     ArrayList list = new ArrayList();
 
     for (Enumeration e = Session.getSessions(); e.hasMoreElements(); ) {
       Session sess = (Session)e.nextElement();
       if ((sess != null) && 
         (User.getLvl(sess.getSid()) < level))
       {
         UserManager m = User.getUserManagerCache(sess.getSid());
         if (m != null)
         {
           UserRole ur = m.getUserRole();
 
           if (getUserTeacher(ur.getId()) == 0)
           {
             list.add(ur);
           }
         }
       }
 
     }
 
     return list;
   }
 
   public static void clearBufByUser(int user_id, int type)
   {
     String key = "SGgetBaiShiList|" + type;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetBaiShiByUser|" + user_id + "|" + type;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearRPBuf(int t_id, int type)
   {
     String key = "SGgetTIE_RP_TIE|" + t_id + "|" + type;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearUserTeacherBuf(int user_id)
   {
     String key = "SGgetUserTeacher|" + user_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearTeacherUserBuf(int t_user_id)
   {
     String key = "SGgetUserList_By_T|" + t_user_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetMRList_By_T|" + t_user_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int getMaxSTCountByLevel(int level)
   {
     int rtn = 0;
 
     if (level >= 20)
     {
       rtn = 2;
     }
     if (level >= 30)
     {
       rtn = 3;
     }
     if (level >= 40)
     {
       rtn = 4;
     }
     if (level >= 50)
     {
       rtn = 5;
     }
 
     return rtn;
   }
 
   public static ArrayList<UserRole> getUserList_By_T(int t_userid)
   {
     ArrayList abl = null;
     String key = "SGgetUserList_By_T|" + t_userid;
     if ((abl = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       abl = SchoolDAO.getUserList_By_T(t_userid);
       FluctuantCache.getInstance().putCacheObject(key, abl);
     }
     return abl;
   }
 
   public static ArrayList<UserRole> getMRList_By_T(int t_userid)
   {
     ArrayList abl = null;
     String key = "SGgetMRList_By_T|" + t_userid;
     if ((abl = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       abl = SchoolDAO.getMRList_By_T(t_userid);
       FluctuantCache.getInstance().putCacheObject(key, abl);
     }
     return abl;
   }
 
   public static int update_SML(UserRole ur)
   {
     int t_rid = ur.getMr_t_rid();
     if (t_rid == 0) return 0;
 
     SmlBean add_sml = SchoolDAO.get_MR_yday_info(ur.getId());
 
     if (add_sml != null)
     {
       add_sml.setExp((int)(add_sml.getExp() * 0.05D));
       add_sml.setS1((int)(add_sml.getS1() * 0.05D));
       add_sml.setS2((int)(add_sml.getS2() * 0.05D));
       add_sml.setS3((int)(add_sml.getS3() * 0.05D));
       add_sml.setS4((int)(add_sml.getS4() * 0.05D));
       add_sml.setS5((int)(add_sml.getS5() * 0.05D));
 
       if (add_sml.getExp() + add_sml.getS1() + add_sml.getS2() + add_sml.getS3() + add_sml.getS4() + add_sml.getS5() <= 0)
       {
         return 0;
       }
 
       SmlBean sml = get_MR_T_SML_info(t_rid);
       if (sml == null)
       {
         if (add_sml.getExp() > 999999)
         {
           add_sml.setExp(999999);
         }
 
         if (add_sml.getS1() > 9999)
         {
           add_sml.setS1(9999);
         }
 
         if (add_sml.getS2() > 9999)
         {
           add_sml.setS2(9999);
         }
 
         if (add_sml.getS3() > 9999)
         {
           add_sml.setS3(9999);
         }
 
         if (add_sml.getS4() > 9999)
         {
           add_sml.setS4(9999);
         }
 
         if (add_sml.getS5() > 9999)
         {
           add_sml.setS5(9999);
         }
 
         SchoolDAO.insert_MR_T_SML_info(t_rid, add_sml.getExp(), add_sml.getS1(), add_sml.getS2(), add_sml.getS3(), add_sml.getS4(), add_sml.getS5());
       }
       else
       {
         if (sml.getExp() + add_sml.getExp() > 999999)
         {
           add_sml.setExp(999999 - sml.getExp());
         }
 
         if (sml.getS1() + add_sml.getS1() > 9999)
         {
           add_sml.setS1(9999 - sml.getS1());
         }
 
         if (sml.getS2() + add_sml.getS2() > 9999)
         {
           add_sml.setS2(9999 - sml.getS2());
         }
 
         if (sml.getS3() + add_sml.getS3() > 9999)
         {
           add_sml.setS3(9999 - sml.getS3());
         }
 
         if (sml.getS4() + add_sml.getS4() > 9999)
         {
           add_sml.setS4(9999 - sml.getS4());
         }
 
         if (sml.getS5() + add_sml.getS5() > 9999)
         {
           add_sml.setS5(9999 - sml.getS5());
         }
 
         clearSML_Buf(t_rid);
 
         SchoolDAO.inceart_MR_T_SML_info(t_rid, add_sml.getExp(), add_sml.getS1(), add_sml.getS2(), add_sml.getS3(), add_sml.getS4(), add_sml.getS5());
       }
 
       SchoolDAO.insert_MR_T_SML_Logs(ur.getId(), t_rid, add_sml.getExp(), add_sml.getS1(), add_sml.getS2(), add_sml.getS3(), add_sml.getS4(), add_sml.getS5());
 
       clearSML_MRGX_List_Buf(t_rid);
 
       String msg = "您的徒弟" + ur.getName() + "进步神速,您获得";
 
       boolean has_V = false;
       if (add_sml.getExp() > 0)
       {
         msg = msg + add_sml.getExp() + "经验奖励";
         has_V = true;
       }
       if (add_sml.getS1() > 0)
       {
         if (has_V) msg = msg + ",";
         msg = msg + add_sml.getS1() + "一级技能熟练度奖励";
         has_V = true;
       }
       if (add_sml.getS2() > 0)
       {
         if (has_V) msg = msg + ",";
         msg = msg + add_sml.getS2() + "二级技能熟练度奖励";
         has_V = true;
       }
       if (add_sml.getS3() > 0)
       {
         if (has_V) msg = msg + ",";
         msg = msg + add_sml.getS3() + "三级技能熟练度奖励";
         has_V = true;
       }
       if (add_sml.getS4() > 0)
       {
         if (has_V) msg = msg + ",";
         msg = msg + add_sml.getS4() + "四级技能熟练度奖励";
         has_V = true;
       }
       if (add_sml.getS5() > 0)
       {
         if (has_V) msg = msg + ",";
         msg = msg + add_sml.getS5() + "五级技能熟练度奖励";
         has_V = true;
       }
       msg = msg + ".";
 
       if (has_V)
       {
         UserHeadInfo.addHeadInfo_Type2(t_rid, msg, 
           "查看", 1061, 283, 0, 0, 0, 0);
         ChatLogic.addPrivateChat(1000, "系统", t_rid, "", msg);
       }
 
     }
 
     return 1;
   }
 
   public static int add_MR_T_SML_Exp(UserRole ur, int exp)
   {
     if (exp <= 0) return 0;
 
     Integer key = new Integer(ur.getId());
     SmlBean sml_log = (SmlBean)MR_GX_HT.get(key);
     if (sml_log == null)
     {
       sml_log = new SmlBean();
       MR_GX_HT.put(key, sml_log);
     }
 
     sml_log.setExp(sml_log.getExp() + exp);
 
     return 1;
   }
 
   public static int add_MR_T_SML_s1(UserRole ur, int s1)
   {
     Integer key = new Integer(ur.getId());
     SmlBean sml_log = (SmlBean)MR_GX_HT.get(key);
     if (sml_log == null)
     {
       sml_log = new SmlBean();
       MR_GX_HT.put(key, sml_log);
     }
 
     sml_log.setS1(sml_log.getS1() + s1);
 
     return 1;
   }
 
   public static int add_MR_T_SML_s2(UserRole ur, int s2)
   {
     Integer key = new Integer(ur.getId());
     SmlBean sml_log = (SmlBean)MR_GX_HT.get(key);
     if (sml_log == null)
     {
       sml_log = new SmlBean();
       MR_GX_HT.put(key, sml_log);
     }
 
     sml_log.setS2(sml_log.getS2() + s2);
 
     return 1;
   }
 
   public static int add_MR_T_SML_s3(UserRole ur, int s3)
   {
     Integer key = new Integer(ur.getId());
     SmlBean sml_log = (SmlBean)MR_GX_HT.get(key);
     if (sml_log == null)
     {
       sml_log = new SmlBean();
       MR_GX_HT.put(key, sml_log);
     }
 
     sml_log.setS3(sml_log.getS3() + s3);
 
     return 1;
   }
 
   public static int add_MR_T_SML_s4(UserRole ur, int s4)
   {
     Integer key = new Integer(ur.getId());
     SmlBean sml_log = (SmlBean)MR_GX_HT.get(key);
     if (sml_log == null)
     {
       sml_log = new SmlBean();
       MR_GX_HT.put(key, sml_log);
     }
 
     sml_log.setS4(sml_log.getS4() + s4);
 
     return 1;
   }
 
   public static int add_MR_T_SML_s5(UserRole ur, int s5)
   {
     Integer key = new Integer(ur.getId());
     SmlBean sml_log = (SmlBean)MR_GX_HT.get(key);
     if (sml_log == null)
     {
       sml_log = new SmlBean();
       MR_GX_HT.put(key, sml_log);
     }
 
     sml_log.setS5(sml_log.getS5() + s5);
 
     return 1;
   }
 
   public static void task_update_MR_log()
   {
     Enumeration keys = MR_GX_HT.keys();
 
     while (keys.hasMoreElements())
     {
       Integer key = (Integer)keys.nextElement();
       SmlBean sml_log = (SmlBean)MR_GX_HT.get(key);
 
       SchoolDAO.insert_SML_Add_Logs(key.intValue(), sml_log.getExp(), sml_log.getS1(), sml_log.getS2(), 
         sml_log.getS3(), sml_log.getS4(), sml_log.getS5());
 
       MR_GX_HT.remove(key);
     }
   }
 
   public static SmlBean get_MR_T_SML_info(int t_rid)
   {
     SmlBean sml = null;
 
     String key = "SGgetSML_exp|" + t_rid;
     if ((sml = (SmlBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       sml = SchoolDAO.get_SML_info(t_rid);
       FluctuantCache.getInstance().putCacheObject(key, sml);
     }
     return sml;
   }
 
   public static void clearSML_Buf(int t_rid)
   {
     String key = "SGgetSML_exp|" + t_rid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static ArrayList<SmlBean> get_SML_MRGX_List(int t_rid)
   {
     ArrayList list = null;
 
     String key = "SGget_SML_MRGX_List|" + t_rid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = SchoolDAO.get_SML_MRGX_List(t_rid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void clearSML_MRGX_List_Buf(int t_rid)
   {
     String key = "SGget_SML_MRGX_List|" + t_rid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int do_zh_SML_SKILL(int user_id, int skill_lvl, int cid, int skill_id, int zh_val)
   {
     synchronized (do_sml_skill) {
       int add = -7;
 
       int s1 = 0;
       int s2 = 0;
       int s3 = 0;
       int s4 = 0;
       int s5 = 0;
 
       UserSkill ucs = SkillLogic.getCortegeSkillBySkillid(cid, skill_id);
       if (ucs.getEffecttype() == 0)
       {
         if (ucs.getGrade() * 6000 > ucs.getUseCount())
         {
           add = ucs.getGrade() * 6000 - ucs.getUseCount();
           if (add > zh_val) add = zh_val;
 
           SkillLogic.increateCortegeSkillUseCount(cid, skill_id, add);
           SkillLogic.terminateCortegeSkillL(cid);
         }
         else
         {
           return -7;
         }
       }
       else if (ucs.getEffecttype() <= 2)
       {
         if (20000 > ucs.getUseCount())
         {
           add = 20000 - ucs.getUseCount();
           if (add > zh_val) add = zh_val;
 
           SkillLogic.increateCortegeSkillUseCount(cid, skill_id, add);
           SkillLogic.terminateCortegeSkillL(cid);
         }
         else
         {
           return -7;
         }
       }
 
       if (add > 0)
       {
         switch (skill_lvl) {
         case 1:
           s1 = -add;
           break;
         case 2:
           s2 = -add;
           break;
         case 3:
           s3 = -add;
           break;
         case 4:
           s4 = -add;
           break;
         case 5:
           s5 = -add;
         }
 
         SchoolDAO.inceart_MR_T_SML_info(user_id, 0, s1, s2, s3, s4, s5);
         clearSML_Buf(user_id);
       }
 
       return add;
     }
   }
 
   public static int do_zh_SML_EXP(int user_id, CortegeBean cb, int zh_val)
   {
     synchronized (do_sml_exp) {
       int add = -7;
 
       int max_exp = Formulary.getNextLvlNeedExpCount(User.getFJLvlLimit(cb.getRoletype()));
 
       int add_exp = max_exp - cb.getExp();
 
       if (add_exp > zh_val) {
         add_exp = zh_val;
       }
 
       int curexp = cb.getExp();
       cb.setExp(cb.getExp() + add_exp);
 
       int hp = cb.getHp(); int mp = cb.getMp();
 
       int lvl = SanGuoLogic.getLvlByCurExp(cb.getExp());
       if (lvl > cb.getLvl()) {
         float czl = 0.0F;
         if (cb.getLvl() < 20)
           czl = cb.getCzl() - 0.2F;
         else if ((cb.getLvl() >= 20) && (cb.getLvl() < 50)) {
           czl = cb.getCzl() - 0.1F;
         }
         hp = Formulary.calcNpcMaxHp(cb.getId(), cb.getLvl() + 1, cb.getHp_p() + 1, czl, cb.getHp_ini());
         mp = Formulary.calcNpcMaxMp(cb.getLvl() + 1, cb.getMp_p() + 1, czl, cb.getMp_ini());
 
         int upLvl = lvl - cb.getLvl();
         for (int i = 0; i < upLvl; i++) {
           cb.setAttpoint(cb.getAttpoint() + 4);
           cb.setAp_p(cb.getAp_p() + 1);
           cb.setSp_p(cb.getSp_p() + 1);
           cb.setHp_p(cb.getHp_p() + 1);
           cb.setMp_p(cb.getMp_p() + 1);
         }
         CortegeLogic.insertUpgradeLogs(cb.getId(), cb.getLvl(), curexp, lvl, cb.getExp(), 1);
       }
 
       CortegeLogic.cortegeUpLvl(cb.getId(), cb.getAttpoint(), mp, hp, cb.getAp_p(), cb.getSp_p(), cb.getHp_p(), 
         cb.getMp_p(), lvl, cb.getExp(), cb.getMqd());
 
       CortegeLogic.terminateCortegeList(user_id);
 
       add = add_exp;
 
       if (add > 0)
       {
         SchoolDAO.inceart_MR_T_SML_info(user_id, -add, 0, 0, 0, 0, 0);
         clearSML_Buf(user_id);
       }
 
       return add;
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.SchoolLogic
 * JD-Core Version:    0.6.2
 */