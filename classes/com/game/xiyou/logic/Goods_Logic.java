 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.HeadBean;
 import com.game.xiyou.bean.MyBagBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.User_gold_volume;
 import com.game.xiyou.db.GoodsDAO;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.db.MTK_DAO;
 import com.mag8.cache.engine.FluctuantCache;
 import com.sjgo5.forum.Util;
 import com.sjgo5.forum.bean.UserBean;
 import java.util.ArrayList;
 import java.util.Enumeration;
 import java.util.Hashtable;
 import java.util.Random;
 
 public class Goods_Logic
 {
   public static final int XIANHUA_ID = 71;
   public static final int JIUCAI_ID = 72;
   public static final int qishierbian_ID = 420;
   public static final int BAG_BIG_ID = 108;
   public static final int BAG_ID = 109;
   public static final int BAG_BIG_WEIGHT = 100;
   public static final int BAG_WEIGHT = 50;
   public static final int BAG_BIG_TIME = 864000000;
   public static final int BAG_TIME = 864000000;
   public static final int SCBOY_USER_COUNT = 10;
   public static final int SCBOY_GOLD_COUNT = 10;
   public static final int SCBOY_GOLD_COUNT_67 = 100;
   public static final int SCBOY_MIN_LEVEL = 15;
   public static final int crxfs1 = 302;
   public static final int crxfs2 = 303;
   public static final int crxfs3 = 304;
   public static final int crxfs4 = 305;
   public static final int crxfs5 = 306;
   public static final int zdjy100 = 100;
   public static final int zdjy150 = 150;
   public static final int zdjy200 = 200;
   public static final int zdjy250 = 250;
   public static final int zdjy300 = 300;
   private static Random rnd = new Random();
 
   public static boolean Has_scBoy = false;
 
   public static int getJydExpMul(int roleid) {
     return GoodsDAO.getJydExpMul(roleid);
   }
 
   public static ArrayList<MyGoodsBean> getUserBookListByLevel(int user, int level)
   {
     ArrayList<MyGoodsBean> list = getUserGoodsListByTypeLevel(user, 4, 
       level);
     ArrayList list1 = new ArrayList();
     for (MyGoodsBean bean : list) {
       if ((bean.getId() >= 160) && (bean.getId() <= 239)) {
         list1.add(bean);
       }
     }
     return list1;
   }
 
   public static ArrayList<MyGoodsBean> getUserGoodsListByTypeLevel(int user, int type, int level)
   {
     return GoodsDAO.getUserGoodsListByTypeLevel(user, type, level);
   }
 
   public static int getCortegeJydExpMul(int roleid) {
     return GoodsDAO.getCortegeJydExpMul(roleid);
   }
 
   public static ArrayList<MyGoodsBean> getTreasureGoodsList()
   {
     ArrayList list = null;
 
     String key = "getTreasureGoodsList";
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = GoodsDAO.getTreasureGoodsList();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
 
     return list;
   }
 
   public static void increateCortegeJydHour(int roleid, int maxhour)
   {
     if (GoodsDAO.getCortegeJydExpMul(roleid) > 0)
       GoodsDAO.increateCortegeJydHour(roleid, maxhour);
     else if (!GoodsDAO.updateCortegeJydLogs(roleid, maxhour)) {
       GoodsDAO.insertIntoCortegeJydLogs(roleid, 1, maxhour);
     }
     FluctuantCache.getInstance().terminateCacheObject(
       "getCortegeJydExpMul|" + roleid);
   }
 
   public static int do_user_tld(int roleid, String sid, int gid)
   {
     UserRole ur = User.getUserManagerCache(sid).getUserRole();
 
     if (ur == null)
     {
       return -9;
     }
 
     if (ur.getToday_use_tld() >= 3)
     {
       return -8;
     }
 
     if (ur.getLvl() < 15)
     {
       return -5;
     }
 
     if (userAddGoods(roleid, gid, -1, 2) != 1) {
       return -9;
     }
 
     int limit_s = 200;
 
     if (ur.getLvl() > 20)
     {
       limit_s += (ur.getLvl() - 20) / 10 * 30;
     }
 
     if (ur.getSinew() < limit_s)
     {
       int add_s = 50;
       if (ur.getSinew() + 50 > limit_s)
       {
         add_s = limit_s - ur.getSinew();
       }
 
       int r = RoleDAO.addRole_use_tlz(roleid, add_s);
 
       if (r == 1)
       {
         ur.setSinew(ur.getSinew() + add_s);
         ur.setToday_use_tld(ur.getToday_use_tld() + 1);
         return add_s;
       }
 
       return -9;
     }
 
     return -7;
   }
 
   public static ArrayList<MyGoodsBean> getUserGoodsList(int userid, int type)
   {
     ArrayList list = null;
 
     String key = "SGgetUserGoodsList|" + userid + "|" + type;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = GoodsDAO.getUserGoodsList(userid, type);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
 
     return list;
   }
 
   public static ArrayList<MyGoodsBean> getUserPhysicList(int userid, int type)
   {
     ArrayList list = null;
 
     String key = "SGgetUserPhysicList|" + userid + "|" + type;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = GoodsDAO.getUserPhysicList(userid, type);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
 
     return list;
   }
 
   public static MyGoodsBean getMyGoods(int user_id, int goodsid) {
     MyGoodsBean mgb = null;
 
     String key = "SGgetMyGoods|" + user_id + "|" + goodsid;
     if ((mgb = (MyGoodsBean)FluctuantCache.getInstance().getCacheObject(
       key)) == null) {
       mgb = GoodsDAO.getMyGoods(user_id, goodsid);
 
       if (mgb == null) {
         mgb = new MyGoodsBean();
         mgb.setId(-1);
       }
 
       FluctuantCache.getInstance().putCacheObject(key, mgb);
     }
 
     if ((mgb != null) && (mgb.getId() == -1) && (mgb.getNum() <= 0)) {
       return null;
     }
 
     return mgb;
   }
 
   public static int getMyBag_Wei(int user_id)
   {
     MyBagBean mgb = getMyBag(user_id);
 
     int wei = 0;
 
     if (mgb != null) {
       wei = mgb.get_Wei();
     }
 
     return wei;
   }
 
   public static void increateUserGoods(int user_id, int goodsid, int num)
   {
     Goods_Bean goods = getGoodsInfo(goodsid);
     if ((goods != null) && 
       (!GoodsDAO.insertUserGoods(user_id, goods.getType(), goodsid, 
       num)))
       GoodsDAO.updateUserGoods(user_id, goodsid, num, 
         GoodsDAO.INCREATE_USER_GOODS);
   }
 
   public static Goods_Bean getGoodsInfo(int id)
   {
     Goods_Bean bean = null;
     String key = "SGgetGoodsInfo|" + id;
     if ((bean = (Goods_Bean)FluctuantCache.getInstance().getCacheObject(
       key)) == null) {
       bean = GoodsDAO.getGoodsBean(id);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static String openBaoxiang(int user_id) {
     return GoodsDAO.openBaoxiang(user_id);
   }
   public static String open_hongbao(int user_id) {
     return GoodsDAO.open_hongbao(user_id);
   }
   public static String open_jiangquan(int user_id) {
     return GoodsDAO.open_jiangquan(user_id);
   }
 
   public static String duihuanyumao(int user_id) {
     return GoodsDAO.duihuanyumao(user_id);
   }
   public static String openZongZi(int user_id) {
     UserRole ur = null;
     String str = new String();
     MyGoodsBean mgb = getMyGoods(user_id, 256);
     if (mgb == null)
       return "您没有西游粽子了!";
     ur = User.loadUserRole(user_id);
     int exp = SanGuoLogic.getStandarExp(ur.getLvl()) * 200;
     User.increateRoleExp(user_id, exp);
     Session ses = Session.getSession(user_id);
     if (ses != null) {
       String sid = ses.getSid();
       User.setCacheExp(sid, User.getExp(sid) + exp);
     }
     userAddGoods(user_id, 256, -1, 10);
     str = "你吃了一个西游粽子得到了" + exp + "经验!祝您端午节快乐!";
     return str;
   }
   public static String openGaoBaoxiang(int user_id) {
     return GoodsDAO.openGaoBaoxiang(user_id);
   }
 
   public static String openTeBaoxiang(int user_id) {
     return GoodsDAO.openTeBaoxiang(user_id);
   }
 
   public static String openXingFuShuiDi(int user_id) {
     return GoodsDAO.openXingFuShuiDi(user_id);
   }
 
   public static String openCaFuShuiDi(int user_id) {
     return GoodsDAO.openCaiFuShuiDi(user_id);
   }
 
   public static String openkangnaixin(int user_id) {
     return GoodsDAO.openkangnaixin(user_id);
   }
 
   public static int userAddGoods(int uid, int gid, int count, int type)
   {
     if ((type == 1) && ((gid == 154) || (gid == 155) || (gid == 156) || (gid == 423) || (gid == 432) || (gid == 290) || (gid == 395))) {
       return 1;
     }
 
     String key = "SGuserAddGoods|" + uid + "|" + gid + "|" + count;
 
     if ((count > 0) && ((type == 31) || (type == 52)))
     {
       Long lTime = null;
 
       if ((lTime = (Long)FluctuantCache.getInstance().getCacheObject(key)) != null)
       {
         if (System.currentTimeMillis() - lTime.longValue() < 3000L)
         {
           return -1;
         }
       }
     }
 
     if ((gid != 126) && (gid != 127) && (gid != 150)) {
       if (count > 0) {
         increateUserGoods(uid, gid, count);
 
         FluctuantCache.getInstance().putCacheObject(key, new Long(System.currentTimeMillis()));
       }
       else if (count < 0) {
         MyGoodsBean mgb = GoodsDAO.getMyGoods(uid, gid);
 
         if (mgb == null) {
           return -1;
         }
 
         if (mgb.getNum() + mgb.getBd_num() == -count)
         {
           if (!GoodsDAO.deleteUserGoods(uid, gid, -count))
             return -1;
         }
         else
         {
           if (mgb.getNum() <= 0)
           {
             GoodsDAO.deleteUserGoods(uid, gid, -count);
             GoodsDAO.saveErr_Log_Goods(uid, gid, count, mgb.getNum());
             clearUserGoods(uid);
             clearUserGoodsByID(uid, gid);
             return -1;
           }
           if (mgb.getNum() < -count)
           {
             GoodsDAO.saveErr_Log_Goods(uid, gid, count, mgb.getNum());
             clearUserGoods(uid);
             clearUserGoodsByID(uid, gid);
             return -1;
           }
           if (!GoodsDAO.updateUserGoodsJ(uid, gid, -count))
           {
             clearUserGoods(uid);
             clearUserGoodsByID(uid, gid);
             return -1;
           }
 
         }
 
       }
 
       GoodsDAO.saveLog_Goods(uid, gid, count, type);
       if ((gid >= 362) && (gid <= 366) && (count == 1)) {
         key = "getUserLogGoods|" + uid;
         FluctuantCache.getInstance().terminateCacheObject(key);
       }
       if ((gid >= 448) && (type == 6)) {
         key = "getUserSuiPianLog|" + uid + "|" + 0;
         FluctuantCache.getInstance().terminateCacheObject(key);
 
         key = "getUserSuiPianLog|" + uid + "|" + 1;
         FluctuantCache.getInstance().terminateCacheObject(key);
       }
 
       GoodsDAO.updateUserWeight(uid);
       clearUserGoods(uid);
       clearUserGoodsByID(uid, gid);
     }
 
     return 1;
   }
 
   public static int getUserGoodsCount(int rid, int goods_id)
   {
     MyGoodsBean mgb = getMyGoods(rid, goods_id);
     if (mgb != null) {
       if (mgb.getNum() < 0) {
         return 0;
       }
       return mgb.getNum();
     }
 
     return 0;
   }
 
   public static void chuckGoods(int user_id, int type, int gid)
   {
     if (gid <= 0) {
       return;
     }
 
     MyGoodsBean ab = getMyGoods(user_id, gid);
     if (ab != null)
       userAddGoods(user_id, gid, -1, 5);
   }
 
   public static String useGoods_Physic(int rid, int gid, int fj, String sid)
   {
     MyGoodsBean mgb = getMyGoods(rid, gid);
 
     if ((mgb == null) || ((mgb.getNum() < 1) && (mgb.getBd_num() < 1))) {
       return "物品数量不足.";
     }
 
     int hp = 0;
     int mp = 0;
 
     if (fj == 0)
     {
       if ((mgb.getType() >= 1) && (mgb.getType() <= 3))
       {
         if (mgb.getAdd_hp() > 0) {
           int addHp = mgb.getAdd_hp();
           if (addHp + User.getHp(sid) > User.getMaxHp(sid)) {
             addHp = User.getMaxHp(sid) - User.getHp(sid);
           }
 
           hp = User.increateRoleHp(rid, addHp);
         }
         else if (mgb.getAdd_hp_rate() > 0) {
           int addHp = mgb.getAdd_hp_rate() * User.getMaxHp(sid) / 100;
           if (addHp + User.getHp(sid) > User.getMaxHp(sid)) {
             addHp = User.getMaxHp(sid) - User.getHp(sid);
           }
 
           hp = User.increateRoleHp(rid, addHp);
         }
 
         if (mgb.getAdd_mp() > 0) {
           int addMp = mgb.getAdd_mp();
           if (addMp + User.getMp(sid) > User.getMaxMp(sid)) {
             addMp = User.getMaxMp(sid) - User.getMp(sid);
           }
 
           mp = User.increateRoleMp(rid, addMp);
         }
         else if (mgb.getAdd_mp_rate() > 0) {
           int addMp = mgb.getAdd_mp_rate() * User.getMaxMp(sid) / 100;
           if (addMp + User.getMp(sid) > User.getMaxMp(sid)) {
             addMp = User.getMaxMp(sid) - User.getMp(sid);
           }
 
           mp = User.increateRoleMp(rid, addMp);
         }
 
         String rtn = "";
 
         if ((hp == 0) && (mp == 0)) {
           rtn = "您现不需治疗";
         }
         else
         {
           if (mgb.getBd_num() > 0)
             BdSilverLogic.userAddBinDingGoods(rid, gid, -1, 2);
           else {
             userAddGoods(rid, gid, -1, 2);
           }
 
           rtn = "成功使用" + mgb.getName();
 
           if (hp > 0) {
             rtn = rtn + ",气血恢复" + hp;
           }
           if (mp > 0) {
             rtn = rtn + ",法力恢复" + mp;
           }
         }
 
         return rtn;
       }
     }
     else {
       CortegeBean bean = CortegeLogic.getMyCortege(rid, fj);
 
       if (bean == null) {
         return "选择仙宠不存在";
       }
 
       int max_hp = Formulary.calcNpcMaxHp(bean.getId(), bean.getLvl(), bean.getHp_p(), 
         bean.getCzl(), bean.getHp_ini());
       int max_mp = Formulary.calcNpcMaxMp(bean.getLvl(), bean.getMp_p(), 
         bean.getCzl(), bean.getMp_ini());
 
       if ((mgb.getType() >= 1) && (mgb.getType() <= 3))
       {
         if (mgb.getAdd_hp() > 0) {
           int addHp = mgb.getAdd_hp();
           if (addHp + bean.getHp() > max_hp) {
             addHp = max_hp - bean.getHp();
           }
 
           CortegeLogic.updateCortegeAtt(fj, bean.getMp(), bean
             .getHp() + 
             addHp, bean.getExp(), bean.getMqd());
           hp = addHp;
         }
         else if (mgb.getAdd_hp_rate() > 0) {
           int addHp = mgb.getAdd_hp_rate() * max_hp / 100;
           if (addHp + bean.getHp() > max_hp) {
             addHp = max_hp - bean.getHp();
           }
 
           CortegeLogic.updateCortegeAtt(fj, bean.getMp(), bean
             .getHp() + 
             addHp, bean.getExp(), bean.getMqd());
           hp = addHp;
         }
 
         if (mgb.getAdd_mp() > 0) {
           int addMp = mgb.getAdd_mp();
           if (addMp + bean.getMp() > max_mp) {
             addMp = max_mp - bean.getMp();
           }
 
           CortegeLogic.updateCortegeAtt(fj, bean.getMp() + addMp, 
             bean.getHp(), bean.getExp(), bean.getMqd());
           mp = addMp;
         }
         else if (mgb.getAdd_mp_rate() > 0) {
           int addMp = mgb.getAdd_mp_rate() * max_mp / 100;
           if (addMp + bean.getMp() > max_mp) {
             addMp = max_mp - bean.getMp();
           }
 
           CortegeLogic.updateCortegeAtt(fj, bean.getMp() + addMp, 
             bean.getHp(), bean.getExp(), bean.getMqd());
           mp = addMp;
         }
 
         String rtn = "";
 
         if ((hp == 0) && (mp == 0)) {
           rtn = "您现不需治疗";
         }
         else {
           if (mgb.getBd_num() > 0)
             BdSilverLogic.userAddBinDingGoods(rid, gid, -1, 2);
           else {
             userAddGoods(rid, gid, -1, 2);
           }
           rtn = "成功使用" + mgb.getName();
 
           if (hp > 0) {
             rtn = rtn + ",气血恢复" + hp;
           }
           if (mp > 0) {
             rtn = rtn + ",法力恢复" + mp;
           }
         }
 
         CortegeLogic.terminateCortegeList(rid);
 
         return rtn;
       }
 
     }
 
     return "现在无法使用此物品.";
   }
 
   public static ArrayList<HeadBean> getHeadsBySex(int sex)
   {
     ArrayList list = null;
 
     String key = "getHeadsBySex|" + sex;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = GoodsDAO.getHeadsBySex(sex);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
 
     return list;
   }
 
   public static ArrayList<HeadBean> getHeadsBySexNew(int sex, int zz)
   {
     ArrayList list = null;
 
     String key = "getHeadsBySexNew|" + sex + "|" + zz;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = GoodsDAO.getHeadsBySexNew(sex, zz);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
 
     return list;
   }
 
   public static HeadBean getHeadsByID(int id)
   {
     ArrayList list = getHeadsBySex(0);
     for (int i = 0; i < list.size(); i++) {
       if (((HeadBean)list.get(i)).getId() == id) {
         return (HeadBean)list.get(i);
       }
     }
     list = getHeadsBySex(1);
     for (int i = 0; i < list.size(); i++) {
       if (((HeadBean)list.get(i)).getId() == id) {
         return (HeadBean)list.get(i);
       }
     }
 
     return null;
   }
 
   public static MyBagBean getMyBag(int user_id)
   {
     MyBagBean mgb = null;
 
     String key = "SGgetMyBag|" + user_id;
     if ((mgb = (MyBagBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       mgb = GoodsDAO.getMyBag(user_id);
       FluctuantCache.getInstance().putCacheObject(key, mgb);
     }
 
     return mgb;
   }
 
   public static int do_Use_Bag(int user_id, int gid, int use_good_type)
   {
     int r = 0;
 
     r = GoodsDAO.do_Use_Bag(user_id, gid);
 
     if (use_good_type == 99)
       BdSilverLogic.userAddBinDingGoods(user_id, gid, -1, 2);
     else {
       userAddGoods(user_id, gid, -1, 2);
     }
 
     clearUserBagByID(user_id);
 
     return r;
   }
 
   public static int check_SanCaiBoy()
   {
     int gold_count = 10;
 
     gold_count = 100;
 
     Hashtable scBoy_USER_LIST = GoodsDAO.sel_SCBOY_LIST();
 
     ArrayList list = new ArrayList();
     for (Enumeration e = Session.getSessions(); e.hasMoreElements(); ) {
       Session sess = (Session)e.nextElement();
       if (sess != null) {
         try
         {
           if ((sess.getRoleid() != 1000) && 
             (sess.getRoleid() != 1001) && 
             (sess.getRoleid() != 1078) && 
             (sess.getRoleid() != 1051) && 
             (User.getLvl(sess.getSid()) >= 15) && 
             (System.currentTimeMillis() - sess.getLastLogon() > 1800000L) && 
             (User.getHyd(sess.getSid()) > 30) && 
             (!scBoy_USER_LIST.containsKey(new Integer(sess
             .getUserId())))) {
             list.add(sess);
           }
         }
         catch (Exception localException)
         {
         }
       }
 
     }
 
     String names = "";
 
     if (list.size() > 10) {
       for (int i = 0; i < 10; i++) {
         if (list.size() < 1) {
           break;
         }
         int j = rnd.nextInt(list.size());
         Session sess = (Session)list.get(j);
 
         GoodsDAO.add_SCBOY_LIST(sess.getUserId());
 
         list.remove(j);
 
         TempLogic.userAddGold(sess.getRoleid(), gold_count, 21, 
           0, 0);
 
         ChatLogic.addPrivateChat(1000, "系统", sess.getRoleid(), "", 
           Util.filterString("恭喜您成为散财童子活动幸运者,获得" + gold_count + 
           "金砖,祝愿幸运常伴您!"));
 
         if (names.length() > 1) {
           names = names + ",";
         }
         names = names + sess.getUserBean().getName();
       }
 
       int index = GoodsDAO.check_Task_SCBOY_INDEX() + 1;
 
       int l_gold = (10 - index) * gold_count * 10;
 
       if (l_gold > 0)
         ChatLogic.sendWordChat("散财童子今日第" + index + 
           "次散下金砖,本次幸运者为:" + names + ",今日还余" + l_gold + 
           "金砖将散下,期待下次中奖者是您!");
       else {
         ChatLogic.sendWordChat("散财童子今日第" + index + 
           "次散下金砖,本次幸运者为:" + names + ",今日金砖已经全部散下,明日十点将再次降临!");
       }
 
       return 1;
     }
     return 0;
   }
 
   public static synchronized int do_SanCaiBoy_ForUser(int role_id, int type, String nr)
   {
     if (SanGuoUtil.isTK())
     {
       return do_SanCaiBoy_ForUser_SKY(role_id, type, nr);
     }
 
     Hashtable scBoy_USER_LIST = GoodsDAO.sel_SCBOY_LIST();
 
     ArrayList list = new ArrayList();
     for (Enumeration e = Session.getSessions(); e.hasMoreElements(); ) {
       Session sess = (Session)e.nextElement();
       if (sess != null) {
         try
         {
           if ((sess.getRoleid() != 1000) && 
             (sess.getRoleid() != 1001) && 
             (sess.getRoleid() != 1078) && 
             (sess.getRoleid() != 1051) && 
             (User.getLvl(sess.getSid()) >= 15) && 
             (System.currentTimeMillis() - sess.getLastLogon() > 0L) && 
             (User.getHyd(sess.getSid()) > 50) && 
             (!scBoy_USER_LIST.containsKey(new Integer(sess
             .getUserId())))) {
             list.add(sess);
           }
         }
         catch (Exception localException)
         {
         }
       }
 
     }
 
     String names = "";
     String role_name = TempLogic.getUserName(role_id);
 
     if (list.size() > 10)
     {
       if (type == 1)
         TempLogic.userAddGold(role_id, -100, 27, 0, 0);
       else if (type == 3)
         TempLogic.userAddGold(role_id, -50, 27, 0, 0);
       else {
         TempLogic.userAddMoney(role_id, -100000, 47, 0, 0);
       }
 
       for (int i = 0; i < 10; i++) {
         if (list.size() < 1) {
           break;
         }
         int j = rnd.nextInt(list.size());
         Session sess = (Session)list.get(j);
 
         GoodsDAO.add_SCBOY_LIST(sess.getUserId());
 
         list.remove(j);
 
         if (type == 1) {
           TempLogic.userAddGold(sess.getRoleid(), 10, 27, role_id, 0);
 
           ChatLogic.addPrivateChat(1000, "系统", sess.getRoleid(), "", 
             Util.getFormatString(role_name + ":" + 
             nr + ",特召唤散财童子,您幸运中奖获得10金砖,您可对其表示感谢"));
         }
         else if (type == 3) {
           TempLogic.userAddGold(sess.getRoleid(), 5, 27, role_id, 0);
 
           ChatLogic.addPrivateChat(1000, "系统", sess.getRoleid(), "", 
             Util.getFormatString(role_name + ":" + 
             nr + ",特召唤散财童子,您幸运中奖获得5金砖,您可对其表示感谢"));
         }
         else {
           TempLogic.userAddMoney(sess.getRoleid(), 10000, 47, 
             role_id, 0);
 
           ChatLogic.addPrivateChat(1000, "系统", sess.getRoleid(), "", 
             Util.getFormatString(role_name + ":" + 
             nr + 
             ",特召唤散财童子,您幸运中奖获得银两10000两,您可对其表示感谢"));
         }
 
         if (names.length() > 1) {
           names = names + ",";
         }
         names = names + sess.getUserBean().getName();
       }
 
       if (type == 1)
         ChatLogic.sendWordChat(role_name + ":" + nr + 
           " 特召唤散财童子为众生撒下100块金砖,本次幸运者为:" + names);
       else if (type == 3)
         ChatLogic.sendWordChat(role_name + ":" + nr + 
           " 特召唤散财童子为众生撒下50块金砖,本次幸运者为:" + names);
       else {
         ChatLogic.sendWordChat(role_name + ":" + nr + 
           " 特召唤散财童子为众生撒下10万银两,本次幸运者为:" + names);
       }
 
       return 1;
     }
     return 0;
   }
 
   public static synchronized int do_SanCaiBoy_ForUser_SKY(int role_id, int type, String nr)
   {
     Hashtable scBoy_USER_LIST = GoodsDAO.sel_SCBOY_LIST();
 
     ArrayList list = new ArrayList();
     for (Enumeration e = Session.getSessions(); e.hasMoreElements(); ) {
       Session sess = (Session)e.nextElement();
       if (sess != null) {
         try
         {
           if ((sess.getRoleid() != 1000) && 
             (sess.getRoleid() != 1001) && 
             (sess.getRoleid() != 1078) && 
             (sess.getRoleid() != 1051) && 
             (User.getLvl(sess.getSid()) >= 15) && 
             (System.currentTimeMillis() - sess.getLastLogon() > 0L) && 
             (User.getHyd(sess.getSid()) > 50) && 
             (!scBoy_USER_LIST.containsKey(new Integer(sess
             .getUserId())))) {
             list.add(sess);
           }
         }
         catch (Exception localException)
         {
         }
       }
 
     }
 
     String names = "";
     String role_name = TempLogic.getUserName(role_id);
 
     if (list.size() > 10)
     {
       if (type == 1) {
         if (TempLogic.getUserGold(role_id) < 1000)
         {
           return 0;
         }
         TempLogic.userAddGold(role_id, -1000, 27, 0, 0);
       } else if (type == 3) {
         if (TempLogic.getUserGold(role_id) < 500)
         {
           return 0;
         }
         TempLogic.userAddGold(role_id, -500, 27, 0, 0);
       } else {
         if (TempLogic.getUserMoney(role_id) < 100000)
         {
           return 0;
         }
         TempLogic.userAddMoney(role_id, -100000, 47, 0, 0);
       }
 
       for (int i = 0; i < 10; i++) {
         if (list.size() < 1) {
           break;
         }
         int j = rnd.nextInt(list.size());
         Session sess = (Session)list.get(j);
 
         GoodsDAO.add_SCBOY_LIST(sess.getUserId());
 
         list.remove(j);
 
         if (type == 1) {
           TempLogic.userAddGold(sess.getRoleid(), 100, 27, role_id, 0);
 
           ChatLogic.addPrivateChat(1000, "系统", sess.getRoleid(), "", 
             Util.getFormatString(role_name + ":" + 
             nr + ",特召唤散财童子,您幸运中奖获得100金砖,您可对其表示感谢"));
         }
         else if (type == 3) {
           TempLogic.userAddGold(sess.getRoleid(), 50, 27, role_id, 0);
 
           ChatLogic.addPrivateChat(1000, "系统", sess.getRoleid(), "", 
             Util.getFormatString(role_name + ":" + 
             nr + ",特召唤散财童子,您幸运中奖获得50金砖,您可对其表示感谢"));
         }
         else {
           TempLogic.userAddMoney(sess.getRoleid(), 10000, 47, 
             role_id, 0);
 
           ChatLogic.addPrivateChat(1000, "系统", sess.getRoleid(), "", 
             Util.getFormatString(role_name + ":" + 
             nr + 
             ",特召唤散财童子,您幸运中奖获得银两10000两,您可对其表示感谢"));
         }
 
         if (names.length() > 1) {
           names = names + ",";
         }
         names = names + sess.getUserBean().getName();
       }
 
       if (type == 1)
         ChatLogic.sendWordChat(role_name + ":" + nr + 
           " 特召唤散财童子为众生撒下1000块金砖,本次幸运者为:" + names);
       else if (type == 3)
         ChatLogic.sendWordChat(role_name + ":" + nr + 
           " 特召唤散财童子为众生撒下500块金砖,本次幸运者为:" + names);
       else {
         ChatLogic.sendWordChat(role_name + ":" + nr + 
           " 特召唤散财童子为众生撒下10万银两,本次幸运者为:" + names);
       }
 
       return 1;
     }
     return 0;
   }
 
   public static void clearUserGoods(int user, int type)
   {
     String key = "";
     switch (type) {
     case 1:
       key = "SGgetUserGoodsList|" + user + "|1";
       FluctuantCache.getInstance().terminateCacheObject(key);
       key = "SGgetUserGoodsList|" + user + "|2";
       FluctuantCache.getInstance().terminateCacheObject(key);
       key = "SGgetUserGoodsList|" + user + "|3";
       FluctuantCache.getInstance().terminateCacheObject(key);
       break;
     case 4:
       key = "SGgetUserGoodsList|" + user + "|4";
       FluctuantCache.getInstance().terminateCacheObject(key);
       key = "SGgetUserGoodsList|" + user + "|7";
       FluctuantCache.getInstance().terminateCacheObject(key);
       key = "SGgetUserGoodsList|" + user + "|8";
       FluctuantCache.getInstance().terminateCacheObject(key);
       break;
     case 5:
       key = "SGgetUserGoodsList|" + user + "|5";
       FluctuantCache.getInstance().terminateCacheObject(key);
       key = "SGgetUserGoodsList|" + user + "|6";
       FluctuantCache.getInstance().terminateCacheObject(key);
     case 2:
     case 3:
     }
   }
 
   public static void clearUserGoods(int user) {
     String key = "";
 
     key = "SGgetUserGoodsList|" + user + "|1";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetUserGoodsList|" + user + "|2";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetUserGoodsList|" + user + "|3";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetUserGoodsList|" + user + "|4";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetUserGoodsList|" + user + "|7";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetUserGoodsList|" + user + "|8";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetUserGoodsList|" + user + "|5";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetUserGoodsList|" + user + "|6";
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetUserPhysicList|" + user + "|1";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetUserPhysicList|" + user + "|2";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetUserPhysicList|" + user + "|3";
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearUserGoodsByID(int user, int gid)
   {
     String key = "";
 
     key = "SGgetMyGoods|" + user + "|" + gid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearUserBagByID(int user)
   {
     String key = "";
 
     key = "SGgetMyBag|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static boolean checkUser_Has_yllh_log(int user_id)
   {
     return GoodsDAO.checkUser_Has_yllh_log(user_id);
   }
 
   public static void add_yllh_log(int user_id)
   {
     GoodsDAO.add_yllh_log(user_id);
   }
 
   public static User_gold_volume select_User_gold_Volume(int roleid, int state)
   {
     User_gold_volume bean = null;
 
     String key = "select_User_gold_Volume|" + roleid + "|" + state;
     if ((bean = (User_gold_volume)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = MTK_DAO.select_User_gold_Volume(roleid, state);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
 
     return bean;
   }
 
   public static int getUserLogGoods(int roleid) {
     int count = 0;
 
     String key = "getUserLogGoods|" + roleid;
     if (FluctuantCache.getInstance().getCacheObject(key) == null) {
       count = GoodsDAO.getUserLogGoods(roleid);
       FluctuantCache.getInstance().putCacheObject(key, Integer.valueOf(count));
     }
     else if ((count = ((Integer)FluctuantCache.getInstance()
       .getCacheObject(key)).intValue()) == 0)
     {
       count = GoodsDAO.getUserLogGoods(roleid);
       FluctuantCache.getInstance().putCacheObject(key, Integer.valueOf(count));
     }
 
     return count;
   }
 
   public static int getUserSuiPianLog(int roleid, int day)
   {
     int count = 0;
     String key = "getUserSuiPianLog|" + roleid + "|" + day;
     if (FluctuantCache.getInstance().getCacheObject(key) == null) {
       count = GoodsDAO.getUserSuiPianLog(roleid, day);
       FluctuantCache.getInstance().putCacheObject(key, Integer.valueOf(count));
     }
     else if ((count = ((Integer)FluctuantCache.getInstance()
       .getCacheObject(key)).intValue()) == 0)
     {
       count = GoodsDAO.getUserSuiPianLog(roleid, day);
       FluctuantCache.getInstance().putCacheObject(key, Integer.valueOf(count));
     }
 
     return count;
   }
 
   public static int updateGidUser(int fuserid, int toroleid, int gid, int gm_id, int count)
   {
     if (count > 0) {
       int gcount = getUserGoodsCount(fuserid, gid);
       if (count > gcount) {
         return -2;
       }
       int rtn = userAddGoods(fuserid, gid, -count, 115);
       if (rtn == 1) {
         if (userAddGoods(toroleid, gid, count, 115) != 1)
           return -1;
       }
       else {
         return -1;
       }
       GoodsDAO.addGood_logs(fuserid, toroleid, gid, gm_id, count);
       return 1;
     }
     return 0;
   }
 
   public static void deleteusergoods402() {
     GoodsDAO.deleteusergoods402();
   }
 
   public static int createTempGoodsInfo(int roleid, int goods)
   {
     return GoodsDAO.createTempGoodsInfo(roleid, goods);
   }
 
   public static void deleteTempGoodsInfo(int roleid, int goods)
   {
     GoodsDAO.deleteTempGoodsInfo(roleid, goods);
   }
 
   public static void clearTempGoodsInfo()
   {
     GoodsDAO.clearTempGoodsInfo();
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.Goods_Logic
 * JD-Core Version:    0.6.2
 */