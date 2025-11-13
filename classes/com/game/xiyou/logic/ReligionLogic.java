 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.FightResult;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.MyReligion_Bean;
 import com.game.xiyou.bean.ReligionInviteLog;
 import com.game.xiyou.bean.ReligionInviteMinssion;
 import com.game.xiyou.bean.Religion_Bean;
 import com.game.xiyou.bean.StoneBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.GoodsDAO;
 import com.game.xiyou.db.MailDAO;
 import com.game.xiyou.db.ReligionDAO;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.mtk.logic.MTK_Util;
 import com.game.xiyou.sky_module.SkyFEED_Logic;
 import com.mag8.cache.engine.FluctuantCache;
 import com.mag8.cache.engine.PermanentCache;
 import com.sjgo5.forum.Util;
 import java.util.ArrayList;
 import java.util.Random;
 
 public class ReligionLogic
 {
   public static final int XIANG_AN_ID = 75;
   public static final int NEED_MONEY = 500000;
   public static final int[] MEM_LIMIT = { 1, 100, 150, 200, 250, 
     300 };
 
   public static final String[] KANG_NAMES = { "", "抗物理", "抗玄击", 
     "抗封印", "抗乱魂", "抗定身", "抗飞砂", "抗真火", "抗万毒", "抗雷霆", "抗舍生" };
 
   public static final int[] KANG_1 = { 20, 20, 20, 20, 20, 20 };
 
   public static final int[] KANG_2 = { 10, 10, 10, 10, 10, 10 };
   public static final int MIN_MEM_COUNT = 10;
   public static final int JZ_FL = 50000;
   public static final int HF_FL = 20000;
   public static final int DZ_FL = 10000;
   public static final int MAX_JY_COUNT = 10;
   public static final int[] LEVEL_UP_NEED_MONEY = { 0, 0, 1500000, 
     2000000, 2500000, 3000000 };
 
   public static final int[] LEVEL_UP_NEED_CREDIT = { 0, 0, 300, 
     1000, 2000, 3000 };
   public static final int RELIGION_STOKEN_ID = 400;
   private static Random rnd = new Random();
 
   private static String fb_sync = "";
 
   private static String cx_sync = "";
 
   private static String invite_sync = "";
 
   public static ArrayList<MyReligion_Bean> getMemListDistinction(int rid, int type)
   {
     String key = "getDistinctionStandard";
     Integer standard = Integer.valueOf(0);
     if ((standard = (Integer)PermanentCache.getInstance().getCacheObject(
       key)) == null) {
       standard = Integer.valueOf(RoleDAO.getDistinctionStandardDAO());
       PermanentCache.getInstance().putCacheObject(key, standard);
     }
     int lvl = 0;
     switch (type) {
     case 1:
       lvl = standard.intValue() - 10;
       break;
     case 2:
       lvl = standard.intValue() - 20;
       break;
     case 3:
       lvl = standard.intValue() - 30;
       break;
     }
 
     ArrayList list = null;
     String key2 = "getMemListDistinction|" + rid + "|" + lvl;
     if ((list = (ArrayList)PermanentCache.getInstance()
       .getCacheObject(key2)) == null) {
       list = ReligionDAO.getMemListDistinctionDAO(rid, lvl);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static int create_religion(int user_id, String name, String jy)
   {
     int rtn = 0;
 
     MyReligion_Bean mrb = getUserReligion(user_id);
     if ((mrb != null) && (mrb.getStatus() > 0)) {
       return -2;
     }
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(user_id, 75);
     if ((mgb == null) || ((mgb.getNum() < 1) && (mgb.getBd_num() < 1))) {
       return -1;
     }
 
     if ((TempLogic.getUserMoney(user_id) < 500000) && (!GoodsDAO.check_user_religion_token(user_id))) {
       return -3;
     }
 
     if (!ReligionDAO.checkName(name)) {
       return -5;
     }
 
     if (ReligionDAO.checkUserSQ(user_id)) {
       return -34;
     }
 
     rtn = ReligionDAO.create_religion(user_id, name, jy, mrb);
 
     if (mgb.getBd_num() > 1) {
       BdSilverLogic.userAddBinDingGoods(user_id, 75, -1, 2);
     }
     else {
       Goods_Logic.userAddGoods(user_id, 75, -1, 2);
     }
 
     if (GoodsDAO.check_user_religion_token(user_id))
       Goods_Logic.userAddGoods(user_id, 400, -1, 2);
     else {
       TempLogic.userAddMoney(user_id, -500000, 20, 0, 0);
     }
 
     ReligionDAO.save_Log(rtn, 1, User.loadUserRole(user_id).getName() + 
       "开创" + name);
 
     clearReligionListBuf();
     clearReligionBufByUser(user_id);
 
     return rtn;
   }
 
   public static ArrayList<Religion_Bean> getReligionList(int type, int isMem)
   {
     ArrayList abl = null;
     String key = "SGgetReligionList|" + type + "|" + isMem;
     if ((abl = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       abl = ReligionDAO.getReligionList(type, isMem);
       FluctuantCache.getInstance().putCacheObject(key, abl);
     }
     return abl;
   }
 
   public static MyReligion_Bean getUserReligion(int userid)
   {
     MyReligion_Bean rb = null;
     String key = "SGgetUserReligion|" + userid;
     if ((rb = (MyReligion_Bean)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       rb = ReligionDAO.getUserReligion(userid);
 
       if (rb == null) {
         rb = new MyReligion_Bean();
         rb.setId(-1);
       }
 
       FluctuantCache.getInstance().putCacheObject(key, rb);
     }
     if ((rb == null) || (rb.getId() == -1))
     {
       return null;
     }
     return rb;
   }
 
   public static Religion_Bean getReligionInfo(int rid)
   {
     Religion_Bean rb = null;
     String key = "SGgetReligionInfo|" + rid;
     if ((rb = (Religion_Bean)FluctuantCache.getInstance().getCacheObject(
       key)) == null) {
       rb = ReligionDAO.getReligionInfo(rid);
 
       FluctuantCache.getInstance().putCacheObject(key, rb);
     }
 
     return rb;
   }
 
   public static int updateJiaoYi(int rid, int user_id, String jy)
   {
     int rtn = 1;
     rtn = ReligionDAO.updateJiaoYi(rid, jy);
 
     clearReligionBufByID(rid);
     clearReligionBufByUser(user_id);
     return rtn;
   }
 
   public static ArrayList<UserRole> getZhunMem(int rid)
   {
     ArrayList abl = null;
     String key = "SGgetZhunMem|" + rid;
     if ((abl = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       abl = ReligionDAO.getZhunMem(rid);
       FluctuantCache.getInstance().putCacheObject(key, abl);
     }
     return abl;
   }
 
   public static ArrayList<UserRole> getZhunMemNew(int rid)
   {
     ArrayList abl = null;
     String key = "SGgetZhunMemNew|" + rid;
     if ((abl = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       abl = ReligionDAO.getZhunMem_new(rid);
       FluctuantCache.getInstance().putCacheObject(key, abl);
     }
     return abl;
   }
 
   public static ArrayList<MyReligion_Bean> getMemList(int rid, int dist)
   {
     ArrayList abl = null;
     String key = "SGgetMemList|" + rid + "|" + dist;
     if ((abl = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       abl = ReligionDAO.getMemList(rid, dist);
       FluctuantCache.getInstance().putCacheObject(key, abl);
     }
     return abl;
   }
 
   public static String getMaster_Name(int rid, int dist)
   {
     String mastername = "";
     ArrayList abl = getMemList(rid, dist);
     if (abl != null) {
       for (int i = 0; i < abl.size(); i++) {
         MyReligion_Bean bean = (MyReligion_Bean)abl.get(i);
         if (bean.getStatus() == 2) {
           mastername = bean.getUser_name();
           break;
         }
       }
     }
     return mastername;
   }
 
   public static void setMaster_Info_to_Bean(Religion_Bean r_bean)
   {
     if ((r_bean == null) || (r_bean.getId() <= 0)) return;
 
     ArrayList abl = getMemList(r_bean.getId(), 0);
     if (abl != null)
       for (int i = 0; i < abl.size(); i++) {
         MyReligion_Bean bean = (MyReligion_Bean)abl.get(i);
         if (bean.getStatus() == 2) {
           r_bean.setMaster_id(bean.getUser_id());
           r_bean.setMaster_name(bean.getUser_name());
           return;
         }
       }
   }
 
   public static String getDisName(int dist)
   {
     String abl = "";
     String key = "SGgetDisName|" + dist;
     if ((abl = (String)PermanentCache.getInstance().getCacheObject(key)) == null) {
       abl = ReligionDAO.getDisName(dist);
       PermanentCache.getInstance().putCacheObject(key, abl);
     }
     return abl;
   }
 
   public static int addMemSQ(int user_id, int id, int dist)
   {
     if (user_id < 1) {
       return -9;
     }
     int rtn = ReligionDAO.add_mem(id, user_id, 0, dist);
 
     clearReligionBufByID(id);
     clearReligionBufByUser(user_id);
     return rtn;
   }
 
   public static int setMin_lvl(int id, int lvl)
   {
     int rtn = ReligionDAO.setMin_lvl(id, lvl);
 
     clearReligionBufByID(id);
     return rtn;
   }
 
   public static int addMemSQ_new(int user_id, int id, int dist)
   {
     if (user_id < 1) {
       return -9;
     }
     if (hasMemSq(user_id, id)) {
       return -66;
     }
 
     int rtn = ReligionDAO.add_mem_new(id, user_id);
 
     clearReligionBufByID(id);
     clearReligionMemSQBufByUser(user_id, id);
     return rtn;
   }
 
   public static boolean hasMemSq(int user_id, int rid)
   {
     Boolean rtn = Boolean.valueOf(false);
     String key = "SGhasMemSq|" + user_id + "|" + rid;
     if ((rtn = (Boolean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       rtn = new Boolean(ReligionDAO.hasMemSq(user_id, rid));
       FluctuantCache.getInstance().putCacheObject(key, rtn);
     }
 
     return rtn.booleanValue();
   }
 
   public static void clearReligionMemSQBufByUser(int user_id, int rid)
   {
     String key = "SGhasMemSq|" + user_id + "|" + rid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int updateMemDist(int user_id, int dist)
   {
     int rtn = 0;
 
     MyReligion_Bean rb = getUserReligion(user_id);
     if ((rb != null) && 
       (rb.getDistrict() != dist)) {
       int statue = rb.getStatus();
       if (rb.getStatus() == 5) {
         statue = 1;
         TitleLogic.deleteUserTitle(user_id, 1000);
       }
 
       rtn = ReligionDAO.updateMemDist(user_id, dist, statue);
       clearReligionBufByID(rb.getId());
       clearReligionBufByUser(user_id);
     }
 
     return rtn;
   }
 
   public static int cancelMemSQ(int user_id, String r_name)
   {
     MyReligion_Bean rb = getUserReligion(user_id);
     int rtn = ReligionDAO.delete_mem(user_id);
 
     clearReligionBufByID(rb.getId());
     clearReligionBufByUser(user_id);
     return rtn;
   }
 
   public static int cancelMemSQ_New(int user_id, int r_id)
   {
     int rtn = ReligionDAO.delete_mem_new(user_id, r_id);
 
     clearReligionBufByID(r_id);
     clearReligionBufByUser(user_id);
     clearReligionMemSQBufByUser(user_id, r_id);
     return rtn;
   }
 
   public static int do_leave(int user_id, int rid)
   {
     MyReligion_Bean rb = getUserReligion(user_id);
 
     int rtn = 0;
 
     if (rb.getStatus() == 2)
     {
       rtn = ReligionDAO.rm_zw(user_id, rid, 1);
 
       ReligionDAO.save_Log(rid, 1, rb.getLeadTit() + rb.getUser_name() + 
         "退位让贤");
 
       ReligionDAO.auto_set_new_Master(rid, user_id);
 
       TitleLogic.deleteUserTitle(user_id, 1000);
     }
     else {
       rtn = ReligionDAO.leave_mem(user_id, 2);
 
       ReligionDAO.update_REL_MEM_COUNT(rid);
 
       ReligionDAO.update_REL_HYD(rid);
 
       TitleLogic.deleteUserTitle(user_id, 1000);
     }
 
     clearReligionBufByUser(user_id);
     clearReligionBufByID(rid);
 
     return rtn;
   }
 
   public static int do_master_leave(int user_id, int rid, int new_master)
   {
     MyReligion_Bean rb = getUserReligion(user_id);
 
     int rtn = 1;
 
     do_rm(new_master, 2, rid, user_id, 0);
 
     ReligionDAO.save_Log(rid, 1, rb.getLeadTit() + rb.getUser_name() + 
       "退位让贤");
 
     clearReligionBufByUser(user_id);
     clearReligionBufByUser(new_master);
     clearReligionBufByID(rid);
 
     return rtn;
   }
 
   public static int do_lqgz(int user_id)
   {
     MyReligion_Bean rb = getUserReligion(user_id);
     if ((rb == null) && (rb.getR_money() <= 0))
       return -9;
     int rtn = -9;
 
     rtn = ReligionDAO.updateREL_Mem_R_Money(rb.getId(), rb.getUser_id(), 0);
 
     if (rtn > -9) {
       rtn = rb.getR_money();
       TempLogic.userAddMoney(rb.getUser_id(), rb.getR_money(), 25, 0, 0);
       ReligionDAO.updateREL_Money_KouChu(rb.getId(), rb.getR_money());
       ChatLogic.addReligionChat(rb.getId(), 1000, "系统", 
         Util.filterString(rb.getUser_name() + "领取本周薪水" + rtn + "两"));
     }
 
     clearReligionBufByUser(user_id);
     clearReligionBufByID(rb.getId());
 
     return rtn;
   }
 
   public static int do_kick(int user_id, int rid, String name)
   {
     MyReligion_Bean rb = getUserReligion(user_id);
     if (rb != null) {
       int rtn = ReligionDAO.leave_mem(user_id, 3);
 
       ReligionDAO.update_REL_MEM_COUNT(rid);
 
       ReligionDAO.update_REL_HYD(rid);
 
       TitleLogic.deleteUserTitle(user_id, 1000);
 
       clearReligionBufByUser(user_id);
       clearReligionBufByID(rid);
 
       ChatLogic.addPrivateChat(1000, "系统", user_id, "", 
         Util.filterString("您被" + name + "开除出" + 
         rb.getName()));
 
       return rtn;
     }
     return -1;
   }
 
   public static int do_add_mem(int user_id, int r_id, int managerID)
   {
     int rtn = ReligionDAO.do_add_mem(user_id, r_id, managerID);
 
     clearReligionBufByID(r_id);
     clearReligionBufByUser(user_id);
     clearReligionBufByUser(managerID);
     clearReligionListBuf();
     if (rtn == 1) {
       MyReligion_Bean rb = getUserReligion(user_id);
 
       ChatLogic.addReligionChat(r_id, 1000, "系统", rb
         .getUser_name() + 
         "加入我派,以后兄弟同心共闯天下");
     }
 
     return rtn;
   }
 
   public static int do_add_mem_new(int user_id, int r_id, int managerID)
   {
     int rtn = ReligionDAO.do_add_mem_new(user_id, r_id, managerID);
 
     clearReligionBufByID(r_id);
     clearReligionBufByUser(user_id);
     clearReligionBufByUser(managerID);
     clearReligionListBuf();
     clearReligionMemSQBufByUser(user_id, r_id);
     if (rtn == 1) {
       MyReligion_Bean rb = getUserReligion(user_id);
 
       ChatLogic.addReligionChat(r_id, 1000, "系统", rb
         .getUser_name() + 
         "加入我派,以后兄弟同心共闯天下");
       AccomplishmentLogic.updateAccomplishment(user_id, 9, 0, 0);
     }
 
     return rtn;
   }
 
   public static ArrayList<MyReligion_Bean> getReligionMasterinfo(int rid)
   {
     if (rid != 0)
     {
       return ReligionDAO.getReligionManagerInfo(rid);
     }
 
     return new ArrayList();
   }
 
   public static int getJY_Count(int r_id)
   {
     int rtn = ReligionDAO.getJY_Count(r_id);
 
     return rtn;
   }
 
   public static void do_rm(int userid, int status, int r_id, int masterid, int dist)
   {
     String user_name = RoleLogic.getRoleName(userid);
     MyReligion_Bean mrb = getUserReligion(userid);
 
     if (status == 2)
     {
       ReligionDAO.rm_zw(masterid, r_id, 1);
 
       TitleLogic.deleteUserTitle(masterid, 1000);
       ReligionDAO.rm_zw(userid, r_id, 2);
 
       ReligionDAO.save_Log(r_id, 1, user_name + "荣升为" + mrb.getLeadTit());
 
       TitleLogic.increateUserTitleForReligion(userid, mrb.getName() + 
         mrb.getLeadTit());
 
       clearReligionBufByUser(userid);
       clearReligionBufByUser(masterid);
       clearReligionBufByID(r_id);
 
       ChatLogic.addReligionChat(r_id, userid, "系统", 
         Util.filterString(user_name + "荣升为" + mrb.getLeadTit()));
     } else if ((status == 3) || (status == 4))
     {
       int old_id = ReligionDAO.getMemByStatus(r_id, status, 0);
       ReligionDAO.rm_zw(old_id, r_id, 1);
 
       if (old_id > 0) {
         TitleLogic.increateUserTitleForReligionNormal(userid, mrb
           .getName());
       }
       ReligionDAO.rm_zw(userid, r_id, status);
 
       if (status == 3)
       {
         TitleLogic.increateUserTitleForReligion(userid, mrb.getName() + 
           "左护法");
 
         ChatLogic.addReligionChat(r_id, userid, "系统", 
           Util.filterString(mrb.getLeadTit() + "任命" + user_name + 
           "为左护法"));
       }
       else {
         TitleLogic.increateUserTitleForReligion(userid, mrb.getName() + 
           "右护法");
 
         ChatLogic.addReligionChat(r_id, userid, "系统", 
           Util.filterString(mrb.getLeadTit() + "任命" + user_name + 
           "为右护法"));
       }
 
       clearReligionBufByUser(userid);
       clearReligionBufByUser(old_id);
       clearReligionBufByID(r_id);
     }
     else if (status == 5)
     {
       int user_dist = dist;
       int old_id = ReligionDAO.getMemByStatus(r_id, status, user_dist);
 
       ReligionDAO.rm_zw(old_id, r_id, 1);
       if (old_id > 0)
         TitleLogic.increateUserTitleForReligionNormal(userid, mrb
           .getName());
       ReligionDAO.rm_zw(userid, r_id, status);
 
       ReligionDAO.updateMemDist(userid, user_dist, 5);
 
       TitleLogic.increateUserTitleForReligion(userid, mrb.getName() + 
         "舵主");
 
       clearReligionBufByUser(userid);
       clearReligionBufByUser(old_id);
       clearReligionBufByID(r_id);
 
       ChatLogic.addReligionChat(r_id, userid, "系统", mrb
         .getLeadTit() + 
         "任命" + user_name + "为" + getDisName(user_dist) + "舵主");
     } else if ((status == 6) && (getJY_Count(r_id) < 10))
     {
       if (userid > 0)
         TitleLogic.deleteUserTitle(userid, 1000);
       ReligionDAO.rm_zw(userid, r_id, status);
 
       clearReligionBufByUser(userid);
       clearReligionBufByID(r_id);
 
       TitleLogic.increateUserTitleForReligionNormal(userid, mrb.getName() + 
         "精英");
 
       ChatLogic.addReligionChat(r_id, userid, "系统", mrb
         .getLeadTit() + 
         "任命" + user_name + "为精英");
     }
     else if (status == 1)
     {
       ReligionDAO.rm_zw(userid, r_id, 1);
       if (userid > 0)
         TitleLogic.increateUserTitleForReligionNormal(userid, mrb
           .getName());
       clearReligionBufByUser(userid);
       clearReligionBufByID(r_id);
     }
   }
 
   public static int do_gx(int user_id, int id, int money, String user_name)
   {
     if ((TempLogic.getUserMoney(user_id) < money) || (money < 1)) {
       return -1;
     }
 
     TempLogic.userAddMoney(user_id, -money, 26, 0, 0);
 
     int rtn = ReligionDAO.do_gx(user_id, id, money);
 
     ChatLogic.addReligionChat(id, 1000, "系统", user_name + 
       "为教派贡献了" + money + "两");
 
     clearReligionBufByID(id);
     clearReligionBufByUser(user_id);
     return rtn;
   }
 
   public static int do_level_up(Religion_Bean bean) {
     int r = 0;
 
     r = ReligionDAO.do_level_up(bean.getId(), bean.getLevel() + 1);
 
     if (r == 1)
     {
       ReligionDAO.add_money(bean.getId(), 
         -LEVEL_UP_NEED_MONEY[
         (bean
         .getLevel() + 1)]);
 
       ReligionDAO.save_Log(bean.getId(), 1, "教派升级为" + (
         bean.getLevel() + 1) + "级");
 
       ChatLogic.addReligionChat(bean.getId(), 1000, "系统", 
         Util.filterString("教派成功升级为" + (bean.getLevel() + 1) + "级"));
 
       clearReligionBufByID(bean.getId());
     }
 
     return r;
   }
 
   public static int set_kang(int r_id, int type, int kang)
   {
     Religion_Bean bean = getReligionInfo(r_id);
 
     int rtn = 0;
     if ((bean.getKang1() == 0) && (bean.getKang1() == 0)) {
       rtn = ReligionDAO.set_kang(r_id, type, kang);
       rtn = ReligionDAO.set_tmp_kang(r_id, type, kang);
     } else {
       rtn = ReligionDAO.set_tmp_kang(r_id, type, kang);
     }
 
     clearReligionBufByID(r_id);
     return rtn;
   }
 
   public static int set_mem_kang(int user_id, int type, int kang)
   {
     int rtn = 0;
     rtn = ReligionDAO.set_mem_kang(user_id, type, kang);
 
     clearReligionBufByUser(user_id);
     return rtn;
   }
 
   public static String getLeadByName(String r_name)
   {
     if ((r_name == null) || (r_name.length() < 3)) {
       return "教主";
     }
     String st = r_name.substring(r_name.length() - 1);
 
     if (st.equals("宫"))
       return "帝君";
     if (st.equals("派"))
       return "盟主";
     if (st.equals("教"))
       return "教主";
     if (st.equals("门")) {
       return "掌门";
     }
 
     return "教主";
   }
 
   public static void do_task()
   {
     ReligionDAO.check24h_new_rel();
   }
 
   public static void Match_Final_Prize(int fight_id, int turn_id, int r_id, int top)
   {
     ArrayList logslist = null;
     int r_master = 0;
     ArrayList list = getMemList(r_id, 0);
     if ((list != null) && (list.size() > 0)) {
       for (int j = 0; j < list.size(); j++) {
         MyReligion_Bean mrb = (MyReligion_Bean)list.get(j);
         if (mrb.getStatus() == 2) {
           r_master = mrb.getUser_id();
           break;
         }
       }
 
     }
 
     switch (top) {
     case 1:
       ReligionDAO.update_credit(r_id, 100);
 
       ReligionDAO.save_Log(r_id, 1, "在教派大战中获得第一名");
 
       logslist = SectFightLogic.getPlayerSectWintimesOfWeek(fight_id, r_id);
 
       if ((logslist != null) && (logslist.size() > 0)) {
         int i = 0;
         do { FightResult result = (FightResult)logslist.get(i);
 
           Goods_Logic.userAddGoods(result.getWiner(), 149, 5, 72);
 
           ChatLogic.addPrivateChat(1000, "系统", result.getWiner(), "", 
             "您在本周教派大战为教派获取的战斗成绩列于前10名,奖励您特级仙宠金丹5颗,祝您再接再厉!");
 
           i++; if (i >= 10) break;  } while (i < logslist.size());
       }
 
       break;
     case 2:
       ReligionDAO.update_credit(r_id, 80);
 
       ReligionDAO.save_Log(r_id, 1, "在教派大战中获得第二名");
 
       logslist = SectFightLogic.getPlayerSectWintimesOfWeek(fight_id, r_id);
 
       if (logslist.size() > 0) {
         int i = 0;
         do { FightResult result = (FightResult)logslist.get(i);
 
           Goods_Logic.userAddGoods(result.getWiner(), 148, 5, 72);
 
           ChatLogic.addPrivateChat(1000, "系统", result.getWiner(), "", 
             "您在本周教派大战为教派获取的战斗成绩列于前10名,奖励您高级仙宠金丹5颗,祝您再接再厉!");
 
           i++; if (i >= 10) break;  } while (i < logslist.size());
       }
 
       break;
     case 3:
       ReligionDAO.update_credit(r_id, 50);
 
       ReligionDAO.save_Log(r_id, 1, "在教派大战中获得第三名");
 
       logslist = SectFightLogic.getPlayerSectWintimesOfWeek(fight_id, r_id);
 
       if (logslist.size() > 0) {
         int i = 0;
         do { FightResult result = (FightResult)logslist.get(i);
 
           Goods_Logic.userAddGoods(result.getWiner(), 147, 5, 72);
 
           ChatLogic.addPrivateChat(1000, "系统", result.getWiner(), "", 
             "您在本周教派大战为教派获取的战斗成绩列于前10名,奖励您初级仙宠金丹5颗,祝您再接再厉!");
 
           i++; if (i >= 10) break;  } while (i < logslist.size());
       }
 
       break;
     case 4:
       ReligionDAO.update_credit(r_id, 30);
     }
 
     clearReligionBufByID(r_id);
     ArrayList mem_list = ReligionDAO.getFight_Mem_List(
       fight_id, turn_id, r_id);
 
     for (int i = 0; i < mem_list.size(); i++)
     {
       MyReligion_Bean bean = (MyReligion_Bean)mem_list.get(i);
       int t = rnd.nextInt(2);
       int cl = rnd.nextInt(2);
       int user_id = bean.getUser_id();
 
       String str = "";
       StoneBean sbean = null;
       Goods_Bean gb_y = null;
       int gid = 0;
       int gid_y = 0;
       switch (top)
       {
       case 1:
         if (cl == 0) {
           sbean = ArmingLogic.create_Rnd_stone_for_user(user_id, 5, 12);
         }
         else {
           int kc = rnd.nextInt(3);
           Goods_Logic.userAddGoods(user_id, 41 + kc * 10, 1, 72);
           gid = 41 + kc * 10;
         }
 
         if (t == 0) {
           Goods_Logic.userAddGoods(user_id, 16, 10, 72);
           gid_y = 16;
         } else {
           Goods_Logic.userAddGoods(user_id, 32, 10, 72);
           gid_y = 32;
         }
 
         str = "";
         if (gid > 0) {
           Goods_Bean gb = Goods_Logic.getGoodsInfo(gid);
           if (gb != null)
             str = str + gb.getName() + ",";
         }
         else if (sbean != null) {
           str = str + sbean.getLevel() + "级" + sbean.getName() + ",";
         }
 
         gb_y = Goods_Logic.getGoodsInfo(gid_y);
         if (gb_y != null) {
           str = str + "10个" + gb_y.getName();
         }
 
         ChatLogic.addPrivateChat(1000, "系统", bean.getUser_id(), "", 
           "恭喜您的教派在教派大战中获得了冠军,获得奖品:" + str);
 
         if (SanGuoUtil.has_SEND_FEED)
         {
           long skyid = 0L;
           try {
             skyid = Long.parseLong(RoleDAO.getMerchantUserByRoleid(bean.getUser_id()));
           } catch (Exception e) {
             e.printStackTrace();
           }
           SkyFEED_Logic.addUserFeed(skyid, 7, "${fromSkyid}所在的教派在${appName}" + SanGuoUtil.getSubarea_Name() + "'教派大战'中获得了冠军");
         }
 
         break;
       case 2:
         if (cl == 0) {
           sbean = ArmingLogic.create_Rnd_stone_for_user(bean
             .getUser_id(), 4, 12);
         }
         else {
           int kc = rnd.nextInt(3);
           Goods_Logic.userAddGoods(user_id, 40 + kc * 10, 1, 72);
           gid = 40 + kc * 10;
         }
 
         if (t == 0) {
           Goods_Logic.userAddGoods(user_id, 15, 10, 72);
           gid_y = 15;
         } else {
           Goods_Logic.userAddGoods(user_id, 31, 10, 72);
           gid_y = 31;
         }
 
         str = "";
         if (gid > 0) {
           Goods_Bean gb = Goods_Logic.getGoodsInfo(gid);
           if (gb != null)
             str = str + gb.getName() + ",";
         }
         else if (sbean != null) {
           str = str + sbean.getLevel() + "级" + sbean.getName() + ",";
         }
 
         gb_y = Goods_Logic.getGoodsInfo(gid_y);
         if (gb_y != null) {
           str = str + "10个" + gb_y.getName();
         }
 
         ChatLogic.addPrivateChat(1000, "系统", bean.getUser_id(), "", 
           "恭喜您的教派在教派大战中获得了亚军,获得奖品:" + str);
 
         break;
       case 3:
         if (cl == 0) {
           sbean = ArmingLogic.create_Rnd_stone_for_user(bean
             .getUser_id(), 3, 12);
         }
         else {
           int kc = rnd.nextInt(3);
           Goods_Logic.userAddGoods(user_id, 39 + kc * 10, 1, 72);
           gid = 39 + kc * 10;
         }
         if (t == 0) {
           Goods_Logic.userAddGoods(user_id, 10, 10, 72);
           gid_y = 10;
         } else {
           Goods_Logic.userAddGoods(user_id, 26, 10, 72);
           gid_y = 26;
         }
 
         str = "";
         if (gid > 0) {
           Goods_Bean gb = Goods_Logic.getGoodsInfo(gid);
           if (gb != null)
             str = str + gb.getName() + ",";
         }
         else if (sbean != null) {
           str = str + sbean.getLevel() + "级" + sbean.getName() + ",";
         }
 
         gb_y = Goods_Logic.getGoodsInfo(gid_y);
         if (gb_y != null) {
           str = str + "10个" + gb_y.getName();
         }
 
         ChatLogic.addPrivateChat(1000, "系统", bean.getUser_id(), "", 
           "恭喜您的教派在教派大战中获得了季军,获得奖品:" + str);
 
         break;
       case 4:
         if (cl == 0) {
           sbean = ArmingLogic.create_Rnd_stone_for_user(bean
             .getUser_id(), 2, 12);
         }
         else {
           int kc = rnd.nextInt(3);
           Goods_Logic.userAddGoods(user_id, 38 + kc * 10, 1, 72);
           gid = 38 + kc * 10;
         }
         if (t == 0) {
           Goods_Logic.userAddGoods(user_id, 9, 10, 72);
           gid_y = 9;
         } else {
           Goods_Logic.userAddGoods(user_id, 25, 10, 72);
           gid_y = 25;
         }
 
         str = "";
         if (gid > 0) {
           Goods_Bean gb = Goods_Logic.getGoodsInfo(gid);
           if (gb != null)
             str = str + gb.getName() + ",";
         }
         else if (sbean != null) {
           str = str + sbean.getLevel() + "级" + sbean.getName() + ",";
         }
 
         gb_y = Goods_Logic.getGoodsInfo(gid_y);
         if (gb_y != null) {
           str = str + "10个" + gb_y.getName();
         }
 
         ChatLogic.addPrivateChat(1000, "系统", bean.getUser_id(), "", 
           "恭喜您的教派在教派大战中获得了第四名,获得奖品:" + str);
       }
     }
   }
 
   public static void Match_Prize(int fight_id, int turn_id, int r_id, boolean isWin)
   {
     if ((!isWin) && 
       (turn_id < 2)) {
       ReligionDAO.update_credit(r_id, 30);
     }
 
     ArrayList mem_list = ReligionDAO.getFight_Mem_List(
       fight_id, turn_id, r_id);
 
     for (int i = 0; i < mem_list.size(); i++) {
       MyReligion_Bean bean = (MyReligion_Bean)mem_list.get(i);
       int t = rnd.nextInt(2);
       int user_id = bean.getUser_id();
       Goods_Bean gb_y = null;
       int cl = rnd.nextInt(2);
       String str = "";
       StoneBean sbean = null;
       int gid = 0;
 
       if (!isWin)
       {
         if (cl == 0) {
           sbean = ArmingLogic.create_Rnd_stone_for_user(bean
             .getUser_id(), 1, 12);
         }
         else {
           int kc = rnd.nextInt(3);
           Goods_Logic.userAddGoods(user_id, 38 + kc * 10, 1, 72);
           gid = 38 + kc * 10;
         }
 
         str = "";
         if (gid > 0) {
           Goods_Bean gb = Goods_Logic.getGoodsInfo(gid);
           if (gb != null)
             str = str + gb.getName() + ",";
         }
         else if (sbean != null) {
           str = str + sbean.getLevel() + "级" + sbean.getName() + ",";
         }
 
       }
 
       if (!isWin)
       {
         if (t == 0) {
           Goods_Logic.userAddGoods(user_id, 7, 10, 72);
           gb_y = Goods_Logic.getGoodsInfo(7);
         } else {
           Goods_Logic.userAddGoods(user_id, 23, 10, 72);
           gb_y = Goods_Logic.getGoodsInfo(23);
         }
 
       }
       else if (t == 0) {
         Goods_Logic.userAddGoods(user_id, 8, 10, 72);
         gb_y = Goods_Logic.getGoodsInfo(8);
       } else {
         Goods_Logic.userAddGoods(user_id, 24, 10, 72);
         gb_y = Goods_Logic.getGoodsInfo(24);
       }
 
       if (isWin)
       {
         ChatLogic.addPrivateChat(1000, "系统", bean.getUser_id(), "", 
           "恭喜您的教派获得比赛胜利,您获得了10个" + 
           gb_y.getName() + ",祝愿您再接再厉!");
       }
       else
         ChatLogic.addPrivateChat(1000, "系统", bean.getUser_id(), "", 
           "感谢您参与教派大战,您获得了" + str + 
           "10个" + gb_y.getName() + ",欢迎您下周继续参加教派大战!");
     }
   }
 
   public static void check_offline_master()
   {
     ReligionDAO.check_offline_master();
   }
 
   public static ArrayList<Religion_Bean> getSearchReligion(String nr, int page)
   {
     if (nr.length() > 0)
     {
       return ReligionDAO.getSearchReligion(nr, page);
     }
 
     return null;
   }
 
   public static ArrayList<String> get_Logs(int r_id) {
     ArrayList abl = null;
     String key = "SGget_Logs|" + r_id;
     if ((abl = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       abl = ReligionDAO.get_Logs(r_id);
       FluctuantCache.getInstance().putCacheObject(key, abl);
     }
     return abl;
   }
 
   public static void clearReligionLogBufByID(int rid)
   {
     String key = "SGget_Logs|" + rid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearReligionBufByID(int rid)
   {
     String key = "SGgetReligionInfo|" + rid;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetZhunMem|" + rid;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetMemList|" + rid + "|0";
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetMemList|" + rid + "|1";
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetZhunMemNew|" + rid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearReligionListBuf()
   {
     String key = "SGgetReligionList|1|0";
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetReligionList|2|0";
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetReligionList|3|0";
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetReligionList|1|1";
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetReligionList|2|1";
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetReligionList|3|1";
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearReligionBufByUser(int user_id)
   {
     String key = "SGgetUserReligion|" + user_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int getMaster_id(int rid)
   {
     int master_id = 0;
 
     ArrayList abl = getMemList(rid, 0);
     if (abl == null)
     {
       return master_id;
     }
 
     for (int i = 0; i < abl.size(); i++)
     {
       MyReligion_Bean bean = (MyReligion_Bean)abl.get(i);
       if (bean.getStatus() == 2)
       {
         master_id = bean.getUser_id();
         break;
       }
     }
 
     return master_id;
   }
 
   public static ReligionInviteMinssion getReligionInviteMinssion(int r_id)
   {
     ReligionInviteMinssion bean = null;
     String key = "Religion_invite_minssion|" + r_id;
     if ((bean = (ReligionInviteMinssion)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = ReligionDAO.getReligionInviteMinssion(r_id);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static void clearGetReligionInviteMinssion(int r_id)
   {
     String key = "Religion_invite_minssion|" + r_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int updateReligionInviteMinssion(ReligionInviteMinssion bean)
   {
     int r = ReligionDAO.updateReligionInviteMinssion(bean);
     clearGetReligionInviteMinssion(bean.getReligion_id());
     return r;
   }
 
   private static int insertReligionInviteMinssion(ReligionInviteMinssion bean)
   {
     int r = ReligionDAO.insertReligionInviteMinssion(bean);
     clearGetReligionInviteMinssion(bean.getReligion_id());
     return r;
   }
 
   private static int delReligionInviteMinssion(int religion_id)
   {
     int r = ReligionDAO.delReligionInviteMinssion(religion_id);
     clearGetReligionInviteMinssion(religion_id);
     return r;
   }
 
   public static int do_fb(ReligionInviteMinssion bean, int type)
   {
     if (!SanGuoUtil.religion_invite) {
       return 0;
     }
     synchronized (fb_sync) {
       int r = 0;
       if (type == 0)
         r = insertReligionInviteMinssion(bean);
       else if (type == 1) {
         r = updateReligionInviteMinssion(bean);
       }
 
       if (bean.getPay_type() == 1)
         TempLogic.userAddGold(bean.getLeader_id(), -(bean.getMoney() * bean.getTotal_num()), 145, 0, 0);
       else if (bean.getPay_type() == 2) {
         TempLogic.userAddMoney(bean.getLeader_id(), -(bean.getMoney() * bean.getTotal_num()), 145, 0, 0);
       }
       ChatLogic.addReligionChat(bean.getReligion_id(), 1000, "系统", "教派发布了邀请入教的任务,详情请查看邮件");
 
       StringBuffer sb = new StringBuffer();
       sb.append("教派邀请任务:每邀请成功一人可获得" + bean.getMoney());
       if (bean.getPay_type() == 1)
         sb.append("金砖");
       else {
         sb.append("银两");
       }
       sb.append("共设" + bean.getTotal_num() + "份奖励;" + "查看高于" + bean.getMin_lvl() + "级且未加入任何军团的玩家资料时,点击邀请按钮可邀请其加入.");
 
       ArrayList list = getMemList(bean.getReligion_id(), 0);
       for (MyReligion_Bean role : list)
         if (role.getUser_id() != bean.getLeader_id())
         {
           MailDAO.insertIntoMail(bean.getLeader_id(), role.getUser_id(), sb.toString());
         }
       return r;
     }
   }
 
   public static int do_cx(ReligionInviteMinssion bean)
   {
     if (!SanGuoUtil.religion_invite) {
       return 0;
     }
 
     synchronized (cx_sync) {
       ReligionInviteMinssion temp = ReligionDAO.getReligionInviteMinssion(bean.getReligion_id());
       if ((temp == null) || (temp.getState() == 2)) {
         return 0;
       }
       int r = delReligionInviteMinssion(bean.getReligion_id());
       if (r == 0) {
         return r;
       }
       if (bean.getPay_type() == 1) {
         int gold = bean.getMoney() * (bean.getTotal_num() - bean.getNum());
         TempLogic.userAddGold(bean.getLeader_id(), gold, 145, 0, 0);
         ChatLogic.addSystemMessage(bean.getLeader_id(), "撤销任务成功,返还您" + gold + "金砖");
       } else if (bean.getPay_type() == 2) {
         int money = bean.getMoney() * (bean.getTotal_num() - bean.getNum());
         TempLogic.userAddMoney(bean.getLeader_id(), money, 145, 0, 0);
         ChatLogic.addSystemMessage(bean.getLeader_id(), "撤销任务成功,返还您" + money + "银两");
       }
       ReligionDAO.deleteInviteLog(bean.getReligion_id());
       return r;
     }
   }
 
   public static void do_yq(int roleid, int invite_id, int money, int r_id, String invite_name, String r_name)
   {
     ReligionDAO.insertInviteLog(roleid, invite_id, money, r_id, r_name, invite_name);
     clearGetInviteLogByRoleid(roleid);
   }
 
   public static ArrayList<ReligionInviteLog> getInviteLogByRoleid(int roleid)
   {
     ArrayList list = null;
     String key = "Religion_invite_log|" + roleid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = ReligionDAO.getInviteLogByRoleid(roleid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void clearGetInviteLogByRoleid(int roleid)
   {
     String key = "Religion_invite_log|" + roleid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int do_invite_mem_new_master(int user_id, int r_id, int log_id, int managerID)
   {
     synchronized (invite_sync) {
       ReligionInviteMinssion minssion = getReligionInviteMinssion(r_id);
       ReligionInviteLog log = ReligionDAO.getReligionInviteLog(log_id);
 
       if ((minssion == null) || (minssion.getState() != 1)) {
         return do_add_mem_new(user_id, r_id, managerID);
       }
       if (log == null) {
         return do_add_mem_new(user_id, r_id, managerID);
       }
 
       MyReligion_Bean myReligion_Bean = getUserReligion(log.getInvite_id());
       if ((!hasMemSq(user_id, r_id)) && (myReligion_Bean.getStatus() == 1)) {
         return -77;
       }
       int rtn = ReligionDAO.do_invite_mem_new(user_id, r_id, managerID, log.getInvite_id());
 
       if ((myReligion_Bean != null) && (myReligion_Bean.getId() == r_id) && 
         (minssion.getMoney() > 0)) {
         String str = "";
         if (minssion.getPay_type() == 1) {
           TempLogic.userAddGold(log.getInvite_id(), minssion.getMoney(), 145, 0, 0);
           str = "金砖";
         } else {
           TempLogic.userAddMoney(log.getInvite_id(), minssion.getMoney(), 145, 0, 0);
           str = "银两";
         }
         ChatLogic.addSystemMessage(log.getInvite_id(), "邀请" + RoleLogic.getRoleName(user_id) + "进入教派成功,获得" + 
           minssion.getMoney() + str + "奖励");
       }
 
       minssion.setNum(minssion.getNum() + 1);
       if (minssion.getNum() == minssion.getTotal_num()) {
         minssion.setState(3);
         ReligionDAO.deleteInviteLog(r_id);
       }
       updateReligionInviteMinssion(minssion);
 
       clearReligionBufByID(r_id);
       clearReligionBufByUser(user_id);
       clearReligionBufByUser(managerID);
       clearReligionListBuf();
       clearReligionMemSQBufByUser(user_id, r_id);
 
       clearGetInviteLogByRoleid(user_id);
 
       if (rtn == 1) {
         MyReligion_Bean rb = getUserReligion(user_id);
 
         ChatLogic.addReligionChat(r_id, 1000, "系统", "欢迎" + MTK_Util.filterString(new StringBuilder(String.valueOf(rb.getUser_name())).append("受").append(log.getInvite_name()).append("的邀请")
           .append("加入我派,以后兄弟同心共闯天下").toString()));
       }
 
       return rtn;
     }
   }
 
   public static void deleteInviteInfo(int id, int role_id)
   {
     ReligionDAO.deleteInviteInfo(id);
     clearGetInviteLogByRoleid(role_id);
   }
 
   public static void updateInviteState(int id, int role_id, int state) {
     ReligionDAO.updateInviteState(id, state);
     clearGetInviteLogByRoleid(role_id);
   }
 
   public static void updateSqType(int id, int r_id, int role_id) {
     ReligionDAO.updateSqType(id, r_id, role_id);
   }
 
   public static void do_jj(int roleid)
   {
     if (ReligionDAO.getInviteSettingInfo(roleid) == 0)
       ReligionDAO.insertReligionInviteSetting(roleid);
     else {
       ReligionDAO.updateReligionInviteSetting(roleid);
     }
     clearGetSetting(roleid);
   }
 
   public static int getSetting(int roleid)
   {
     Integer r = null;
     String key = "Religion_invite_setting|" + roleid;
     if ((r = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       r = Integer.valueOf(ReligionDAO.getSetting(roleid));
       FluctuantCache.getInstance().putCacheObject(key, r);
     }
     return r.intValue();
   }
 
   public static void clearGetSetting(int roleid)
   {
     String key = "Religion_invite_setting|" + roleid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void do_qxjj(int roleid)
   {
     ReligionDAO.updateReligionInviteState(roleid);
     clearGetSetting(roleid);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.ReligionLogic
 * JD-Core Version:    0.6.2
 */