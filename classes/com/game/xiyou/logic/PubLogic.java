 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.AuctionBean;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.CortegeCimelia;
 import com.game.xiyou.bean.CortegeJxBean;
 import com.game.xiyou.bean.MyAuctionBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.NPCBean;
 import com.game.xiyou.db.CortegeDAO;
 import com.game.xiyou.db.PubDAO;
 import com.game.xiyou.manager.Session;
 import com.mag8.cache.engine.FluctuantCache;
 import java.math.BigDecimal;
 import java.text.DecimalFormat;
 import java.util.ArrayList;
 import java.util.List;
 import java.util.Random;
 
 public class PubLogic
 {
   public static final int JIANGJUNLING_ID = 68;
   public static final int JIANGJUNLING_BANGDING_ID = 153;
   public static final int LIANYAOSHI = 349;
   public static final int XIANCHONGCHONGXIUDAN = 350;
   public static final int DAJIANGJUNLING_ID = 69;
   public static final int DAJIANGJUNLING_BANGDING_ID = 272;
   public static final int HUANSHENFU = 432;
   public static final int FENGSHENBANG = 447;
   public static final int HUFU_ID = 70;
   public static final int FJ_JYSHU = 83;
   public static final int FJ_GJJYSHU = 84;
   public static final int FJ_JYSHU_ADD = 5000;
   public static final int FJ_GJJYSHU_ADD = 10000;
   public static final int AUCTION_PRICE_TYPE1 = 598;
   public static final int AUCTION_PRICE_TYPE2 = 58;
   public static final int AUCTION_PRICE_TYPE3 = 9;
   public static final String[] RoleNames = { "", "武", "文", "艺" };
 
   public static final int[] JS_NEED = { 0, 500, 200, 100, 50, 20 };
 
   public static int open_lvl = 1;
   public static boolean yqfj_BJ = false;
 
   public static int yanqing_need_gold = 9;
   private static Random rnd = new Random();
 
   public static ArrayList<NPCBean> getZMFJList(int type, int order_type)
   {
     ArrayList list = null;
     String key = "SGgetZMFJList|" + type + "|" + order_type;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = PubDAO.getZMFJList(type, order_type);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static NPCBean getFJNPC_Sp(int nid)
   {
     NPCBean npcb = null;
     String key = "SGgetFJNPC_Sp|" + nid;
     if ((npcb = (NPCBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       npcb = PubDAO.getFJNPC_Sp(nid);
       FluctuantCache.getInstance().putCacheObject(key, npcb);
     }
     return npcb;
   }
 
   public static int do_zm(int userid, int gid)
   {
     int rtn = -5;
     if ((gid != 432) && (gid != 447)) {
       return rtn;
     }
     MyGoodsBean mgb = Goods_Logic.getMyGoods(userid, gid);
     if ((mgb == null) || (mgb.getNum() == 0)) {
       return -1;
     }
 
     int r_int = rnd.nextInt(100);
 
     if (gid == 432) {
       if (Goods_Logic.userAddGoods(userid, gid, -1, 53) == 1) {
         if (r_int < 2) {
           int npc_id = PubDAO.getRndZhaoMuNPCByType(3);
           rtn = CortegeLogic.insertCortegeByLevel(userid, npc_id, 0, 2);
         }
         else{
           int npc_id = PubDAO.getRndZhaoMuNPCByType(4);
           rtn = CortegeLogic.insertCortegeByLevel(userid, npc_id, 0, 2);
         }
       }
       else {
         rtn = -1;
       }
 
     }
 
     if (gid == 447) {
       if (Goods_Logic.userAddGoods(userid, gid, -1, 53) == 1) {
         if (r_int < 5) {
           int npc_id = PubDAO.getRndZhaoMuNPCByType(3);
           int id = 1;
           if (open_lvl > 1) {
             id = open_lvl - 1;
           }
           rtn = CortegeLogic.insertCortegeByLevel(userid, npc_id, 0, id);
         }
         else {
           int npc_id = PubDAO.getRndZhaoMuNPCByType(4);
           rtn = CortegeLogic.insertCortegeByLevel(userid, npc_id, 0, 2);
         }
       }
       else {
         rtn = -1;
       }
 
     }
 
     return rtn;
   }
 
   public static AuctionBean getNowAuctionBean(int type)
   {
     AuctionBean ab = null;
     String key = "SGgetNowAuctionBean|" + type;
     if ((ab = (AuctionBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       ab = PubDAO.getNowAuctionBean(type);
       FluctuantCache.getInstance().putCacheObject(key, ab);
     }
     return ab;
   }
 
   public static MyAuctionBean getMyAuctionBean(int aid, int userid)
   {
     MyAuctionBean ab = null;
     String key = "SGgetMyAuctionBean|" + aid + "|" + userid;
     if ((ab = (MyAuctionBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       ab = PubDAO.getMyAuctionBean(aid, userid);
       FluctuantCache.getInstance().putCacheObject(key, ab);
     }
     return ab;
   }
 
   public static int do_jm(int aid, int userid, int price, int qp_price, int type, String sid, int top_user)
   {
     int max = PubDAO.getMAXPrice(aid);
     if (max == 0) {
       max = qp_price;
     }
 
     if (price <= max) {
       return -2;
     }
 
     int y_p = 0;
     MyAuctionBean mab = getMyAuctionBean(aid, userid);
     if (mab != null) {
       y_p = mab.getCj_price();
     }
 
     if (TempLogic.getUserGold(userid) < price - y_p) {
       return -1;
     }
 
     int rtn = PubDAO.do_jm(aid, userid, price);
 
     if (rtn == 1)
     {
       ChatLogic.addPrivateChat(1000, "系统", top_user, "", User.getRoleName(sid) + "投注" + price + "今超过了您在馆驿的竞募价格.");
     }
 
     clearAuctionBuf(aid, userid, type);
     return rtn;
   }
 
   public static ArrayList<MyAuctionBean> getBidLog(int aid)
   {
     ArrayList list = null;
     String key = "SGgetBidLog|" + aid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = PubDAO.getBidLog(aid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<MyAuctionBean> getMyAuction(int userid)
   {
     ArrayList list = null;
     String key = "SGgetMyAuction|" + userid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = PubDAO.getMyAuction(userid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void checkAuctionsState()
   {
     PubDAO.checkAuctionsState();
   }
 
   public static void do_py(int userid, int cid, int pyid)
   {
     CortegeBean cortege = CortegeLogic.getMyCortege(userid, cid);
     if (cortege == null) {
       return;
     }
     NPCBean npc = NPCLogic.getNpcInfo(cortege.getNpc_id());
 
     int ri = 1;
     int bj = 2;
     switch (pyid) {
     case 1:
       float czl_max = npc.getCzl_ini_max();
       float czl_min = npc.getCzl_ini_min();
       if (cortege.getSort() == 5) {
         if (cortege.getLvl() < 20) {
           czl_max = Float.valueOf(new DecimalFormat("#.00").format(Math.round((npc.getCzl_ini_max() - 0.2F) * 100.0F) / 100.0F)).floatValue();
           czl_min = Float.valueOf(new DecimalFormat("#.00").format(Math.round((npc.getCzl_ini_min() - 0.2F) * 100.0F) / 100.0F)).floatValue();
         } else if ((cortege.getLvl() < 50) && (cortege.getLvl() >= 20)) {
           czl_max = Float.valueOf(new DecimalFormat("#.00").format(Math.round((npc.getCzl_ini_max() - 0.1F) * 100.0F) / 100.0F)).floatValue();
           czl_min = Float.valueOf(new DecimalFormat("#.00").format(Math.round((npc.getCzl_ini_min() - 0.1F) * 100.0F) / 100.0F)).floatValue();
         }
       }
       if (czl_max - czl_min <= 0.0F) {
         return;
       }
       int temp = rnd.nextInt(SanGuoUtil.floatToint((czl_max - czl_min) * 100.0F) + 1);
       float czl = add(czl_min, temp / 100.0F);
 
       if (czl == cortege.getCzl()) {
         czl = (float)(czl + 0.01D);
       }
       if (czl > czl_max) {
         czl = czl_max;
       }
 
       if (User.getTransformTimes(cortege.getRoletype()) > 0)
       {
         czl += 0.1F * User.getTransformTimes(cortege.getRoletype());
       }
 
       if (cortege.isZhen())
         cortege.setCzl(CortegeDAO.add(czl, 0.05F));
       else {
         cortege.setCzl(czl);
       }
 
       break;
     case 2:
       ri = rnd.nextInt(10) + 1;
       if (npc.getHp_ini_max() - npc.getHp_ini_min() <= 0) {
         return;
       }
       bj = (npc.getHp_ini_max() - npc.getHp_ini_min()) / 10;
 
       int hp = bj * ri + npc.getHp_ini_min();
       if (hp == cortege.getHp_ini()) {
         hp++;
         if (hp > npc.getHp_ini_max()) {
           hp = npc.getHp_ini_max();
         }
       }
 
       cortege.setHp_ini(hp);
       break;
     case 3:
       ri = rnd.nextInt(10) + 1;
       if (npc.getMp_ini_max() - npc.getMp_ini_min() <= 0) {
         return;
       }
       bj = (npc.getMp_ini_max() - npc.getMp_ini_min()) / 10;
 
       int mp = bj * ri + npc.getMp_ini_min();
       if (mp == cortege.getMp_ini()) {
         mp++;
         if (mp > npc.getMp_ini_max()) {
           mp = npc.getMp_ini_max();
         }
       }
 
       cortege.setMp_ini(mp);
       break;
     case 4:
       ri = rnd.nextInt(10) + 1;
       if (npc.getAp_ini_max() - npc.getAp_ini_min() <= 0) {
         return;
       }
       bj = (npc.getAp_ini_max() - npc.getAp_ini_min()) / 10;
 
       int ap = bj * ri + npc.getAp_ini_min();
       if (ap == cortege.getAp_ini()) {
         ap++;
         if (ap > npc.getAp_ini_max()) {
           ap = npc.getAp_ini_max();
         }
       }
 
       cortege.setAp_ini(ap);
       break;
     case 5:
       ri = rnd.nextInt(5) + 1;
       if (npc.getSp_ini_max() - npc.getSp_ini_min() <= 0) {
         return;
       }
       bj = (npc.getSp_ini_max() - npc.getSp_ini_min()) / 5;
 
       int sp = bj * ri + npc.getSp_ini_min();
       if (sp == cortege.getSp_ini()) {
         sp++;
         if (sp > npc.getSp_ini_max()) {
           sp = npc.getSp_ini_max();
         }
       }
 
       cortege.setSp_ini(sp);
     }
 
     if (cortege.getSort() == 5) {
       if (cortege.getLvl() < 20)
         cortege.setCzl(Float.valueOf(new DecimalFormat("#.00").format(Math.round((cortege.getCzl() + 0.2F) * 100.0F) / 100.0F)).floatValue());
       else if ((cortege.getLvl() < 50) && (cortege.getLvl() >= 20))
         cortege.setCzl(Float.valueOf(new DecimalFormat("#.00").format(Math.round((cortege.getCzl() + 0.1F) * 100.0F) / 100.0F)).floatValue());
       else {
         cortege.setCzl(cortege.getCzl());
       }
     }
 
     CortegeDAO.updateCortegeInti(cortege);
 
     Goods_Logic.userAddGoods(userid, 349, -1, 7);
   }
 
   public static String calcLoyaltyIncrement(int user_id, int cid)
   {
     int inc = 0;
     int t_money = 0;
     String tmp_str = null;
     CortegeBean cortege = CortegeLogic.getMyCortege(user_id, cid);
     if (cortege == null)
     {
       return null;
     }
 
     if (cortege.getZcd() >= 100)
     {
       return null;
     }
 
     t_money = (100 - cortege.getZcd()) * JS_NEED[cortege.getSort()];
     if (TempLogic.getUserMoney(user_id) < t_money)
     {
       inc = TempLogic.getUserMoney(user_id) / JS_NEED[cortege.getSort()];
     }
     else
     {
       inc = 100 - cortege.getZcd();
     }
 
     tmp_str = "忠诚度增加" + inc + "点," + "花费" + inc * JS_NEED[cortege.getSort()] + "银两";
     return tmp_str;
   }
 
   public static int do_js(int user_id, int cid)
   {
     int inc = 0;
     int t_money = 0;
     CortegeBean cortege = CortegeLogic.getMyCortege(user_id, cid);
     if (cortege == null)
     {
       return -1;
     }
 
     if (cortege.getZcd() >= 100)
     {
       return -2;
     }
 
     t_money = (100 - cortege.getZcd()) * JS_NEED[cortege.getSort()];
     int user_money = TempLogic.getUserMoney(user_id);
     boolean use_bd = false;
     if (SanGuoUtil.playerCanUseBinDingSilver(Session.getSession(user_id))) {
       int bd_money = BdSilverLogic.getUserBinDingMoney(user_id);
       if (bd_money > 0) {
         user_money += bd_money;
         use_bd = true;
       }
     }
     if (user_money < t_money)
     {
       inc = user_money / JS_NEED[cortege.getSort()];
     }
     else
     {
       inc = 100 - cortege.getZcd();
     }
     if (inc <= 0) {
       return -3;
     }
     int rtn = 0;
 
     if (use_bd) {
       int bd_money = BdSilverLogic.getUserBinDingMoney(user_id);
       if (bd_money > 0) {
         if (bd_money > inc * JS_NEED[cortege.getSort()]) {
           rtn = BdSilverLogic.userAddBdSliver(user_id, 
             -(inc * JS_NEED[cortege.getSort()]), 24, 0, 0);
         } else {
           rtn = BdSilverLogic.userAddBdSliver(user_id, -bd_money, 24, 0, 0);
 
           rtn = TempLogic.userAddMoney(user_id, -(inc * JS_NEED[cortege.getSort()] - bd_money), 24, 0, 0);
         }
       }
       else
       {
         rtn = TempLogic.userAddMoney(user_id, -(inc * JS_NEED[cortege.getSort()]), 24, 0, 0);
       }
     }
     else {
       rtn = TempLogic.userAddMoney(user_id, -(inc * JS_NEED[cortege.getSort()]), 24, 0, 0);
     }
     if (rtn == 1) {
       CortegeDAO.updateCortegeZCD(cid, cortege.getZcd() + inc);
     }
     CortegeLogic.terminateCortegeList(user_id);
     return 0;
   }
 
   public static String do_FJyanqingMqd(int user_id, int cid)
   {
     int need_gold = yanqing_need_gold;
 
     if ((yqfj_BJ) || (FunctionSettingLogic.getHDStateFromMaster(120)))
     {
       need_gold = yanqing_need_gold / 2;
     }
 
     int mqd = 1000;
     CortegeBean cortege = CortegeLogic.getMyCortege(user_id, cid);
     if (cortege == null) {
       return "你没有该仙宠.";
     }
     int today_cid = CortegeDAO.cortegeYanQingToday(user_id);
     if ((today_cid != 0) && (today_cid != cid)) {
       return "每天只能宴请同一个仙宠.";
     }
     if (CortegeDAO.cortegeYanQingCountToday(user_id, cid) >= 10) {
       return "每天只能对同一个仙宠宴请10次.";
     }
     if (cortege.getMqd() >= 200000) {
       return "默契度已达到最大值,不需要再宴请.";
     }
     if (TempLogic.getUserGold(user_id) < need_gold) {
       return "你金砖不足,不能宴请.";
     }
     if (cortege.getMqd() + mqd > 200000) {
       mqd = 200000 - cortege.getMqd();
     }
     if (CortegeDAO.updateCortegeMqd(cid, cortege.getMqd() + mqd)) {
       CortegeDAO.insertCortegeYanQing(user_id, cid);
       TempLogic.userAddGold(user_id, -need_gold, 60, 0, 0);
     }
     CortegeLogic.terminateCortegeList(user_id);
     return "宴请成功,扣减" + need_gold + "金砖,仙宠默契度增加" + mqd;
   }
 
   public static String js_need_str(int sort, int js)
   {
     int need = JS_NEED[sort] * js;
 
     return need + "两";
   }
 
   public static int do_FJjinxiu(int user_id, CortegeBean cortege, int gid)
   {
     if (cortege == null) {
       return -3;
     }
     if (cortege.getState() == 5) {
       return -5;
     }
     if (Goods_Logic.getUserGoodsCount(user_id, gid) < 1) {
       return -2;
     }
 
     int r = PubDAO.do_FJjinxiu(user_id, cortege.getId(), gid);
 
     if (r == 1) {
       Goods_Logic.userAddGoods(user_id, gid, -1, 55);
       clearJXBuf(user_id);
       CortegeLogic.terminateCortegeList(user_id);
     }
     return r;
   }
 
   public static int do_TQJXFJ(int user_id, CortegeBean cortege)
   {
     if (cortege == null) {
       return -3;
     }
     if (cortege.getState() != 5) {
       return -5;
     }
 
     String yname = cortege.getName();
 
     if (cortege.isZhen()) {
       try {
         int old_npc_id = cortege.getNpc_id();
         int base_npc_id = NPCLogic.getNpcInfo(old_npc_id).getBase_npc_id();
 
         CortegeDAO.updateZhenCortege(base_npc_id, 0);
       }
       catch (Exception e) {
         e.printStackTrace();
       }
 
     }
 
     int gid = PubDAO.getJXFJ_gid(cortege);
 
     int npc_id = get_JX_New_NPCID(gid);
 
     int r = setNew_NPC(cortege, npc_id);
 
     if (r == 1) {
       PubDAO.del_JXInfo(cortege.getId());
       int ss = PubDAO.updateStateST(user_id, cortege.getId());
 
       if (ss == 0)
         ChatLogic.addPrivateChat(1000, "系统", user_id, "", "您的仙宠" + yname + "完成进修,您得到仙宠" + cortege.getName() + ",原仙宠等级保留.");
       else {
         ChatLogic.addPrivateChat(1000, "系统", user_id, "", "您的仙宠" + yname + "完成进修,您得到仙宠" + cortege.getName() + ",原仙宠等级保留.由于您的随行仙宠数额已满此仙宠已经送往馆驿");
       }
 
     }
 
     clearJXBuf(user_id);
 
     return r;
   }
 
   private static int setNew_NPC(CortegeBean cortege, int npc_id)
   {
     NPCBean npc = NPCLogic.getNpcInfo(npc_id);
     int id = 0;
     if (npc != null)
     {
       int npc_lvl = cortege.getLvl();
 
       int hp_p = 0; int ap_p = 0; int sp_p = 0; int mp_p = 0; int hp_ini = 0; int ap_ini = 0; int sp_ini = 0; int mp_ini = 0; int hp = 0; int mp = 0; int ap = 0; int sp = 0;
       float czl = 0.0F;
 
       hp_p = cortege.getHp_p();
       ap_p = cortege.getAp_p();
       sp_p = cortege.getSp_p();
       mp_p = cortege.getMp_p();
 
       if (npc.getCzl_ini_max() - npc.getCzl_ini_min() > 0.0F) {
         int temp = rnd.nextInt(SanGuoUtil.floatToint((npc.getCzl_ini_max() - npc.getCzl_ini_min()) * 100.0F));
         czl = npc.getCzl_ini_min() + temp / 100.0F;
       }
 
       cortege.setName(npc.getName());
 
       hp_ini = rnd.nextInt(npc.getHp_ini_max() - npc.getHp_ini_min() + 1) + npc.getHp_ini_min();
       ap_ini = rnd.nextInt(npc.getAp_ini_max() - npc.getAp_ini_min() + 1) + npc.getAp_ini_min();
       sp_ini = rnd.nextInt(npc.getSp_ini_max() - npc.getSp_ini_min() + 1) + npc.getSp_ini_min();
       mp_ini = rnd.nextInt(npc.getMp_ini_max() - npc.getMp_ini_min() + 1) + npc.getMp_ini_min();
       hp = Formulary.calcNpcMaxHp(cortege.getId(), npc_lvl, hp_p, czl, hp_ini);
       mp = Formulary.calcNpcMaxMp(npc_lvl, mp_p, czl, mp_ini);
 
       id = PubDAO.setNew_NPC(cortege.getId(), npc_id, npc.getRoletype(), npc.getName(), hp_ini, mp_ini, ap_ini, sp_ini, hp_p, mp_p, ap_p, sp_p, hp, mp, czl);
 
       CortegeLogic.terminateCortegeList(cortege.getRoleid());
     }
 
     return id;
   }
 
   public static int do_FJCX(CortegeBean cortege)
   {
     int r = 0;
 
     float czl = 0.0F;
     if ((cortege.getLvl() >= 20) && (cortege.getLvl() < 50))
       czl = Float.valueOf(new DecimalFormat("#.00").format(Math.round((cortege.getCzl() - 0.1F) * 100.0F) / 100.0F)).floatValue();
     else if (cortege.getLvl() >= 50)
       czl = Float.valueOf(new DecimalFormat("#.00").format(Math.round((cortege.getCzl() - 0.2F) * 100.0F) / 100.0F)).floatValue();
     else {
       czl = cortege.getCzl();
     }
     if (cortege.getSort() == 5) {
       CortegeDAO.updateCortegePic(cortege.getId(), cortege.getNpc_base_id(), 0);
     }
 
     int hp = Formulary.calcNpcMaxHp(cortege.getId(), 0, 0, czl, cortege.getHp_ini());
     int mp = Formulary.calcNpcMaxMp(0, 0, cortege.getCzl(), cortege.getMp_ini());
 
     r = PubDAO.do_FJCX(cortege.getId(), hp, mp);
 
     CortegeLogic.terminateCortegeList(cortege.getRoleid());
     CortegeLogic.terminateCortege(cortege.getId());
     return r;
   }
 
   public static int get_JX_New_NPCID(int gid)
   {
     int npc_id = 0;
 
     int r_int = rnd.nextInt(10);
 
     if ((gid == 68) || (gid == 153)) {
       if (r_int == 0)
         npc_id = PubDAO.getRndNPCByType(4);
       else {
         npc_id = PubDAO.getRndNPCByType(5);
       }
     }
     else if (gid == 69) {
       if (r_int == 0)
         npc_id = PubDAO.getRndNPCByType(3);
       else if (r_int < 7)
         npc_id = PubDAO.getRndNPCByType(4);
       else {
         npc_id = PubDAO.getRndNPCByType(5);
       }
     }
     else if (gid == 70) {
       if (r_int == 0)
         npc_id = PubDAO.getRndNPCByType(2);
       else if (r_int < 7)
         npc_id = PubDAO.getRndNPCByType(3);
       else {
         npc_id = PubDAO.getRndNPCByType(4);
       }
     }
 
     return npc_id;
   }
 
   public static ArrayList<CortegeJxBean> getJXFJList(int user_id)
   {
     ArrayList list = null;
     String key = "SGgetJXFJList|" + user_id;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = PubDAO.getJXFJList(user_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static int do_user_FJJYS(int user_id, CortegeBean cortege, int gid, String sid)
   {
     int user_lvl = User.getLvl(sid);
 
     if (User.getTransformTimes(User.getRoleType(sid)) > 0) user_lvl = 100;
 
     int max_exp = Formulary.getNextLvlNeedExpCount(user_lvl + 9);
 
     int add_exp = max_exp - cortege.getExp();
     if (gid == 83) {
       if (add_exp > 5000)
         add_exp = 5000;
     }
     else if ((gid == 84) && 
       (add_exp > 10000)) {
       add_exp = 10000;
     }
 
     cortege.setExp(cortege.getExp() + add_exp);
 
     int hp = cortege.getHp(); int mp = cortege.getMp();
 
     int lvl = SanGuoLogic.getLvlByCurExp(cortege.getExp());
     if (lvl > cortege.getLvl())
     {
       float czl = 0.0F;
       if (cortege.getLvl() < 20)
         czl = cortege.getCzl() - 0.2F;
       else if ((cortege.getLvl() >= 20) && (cortege.getLvl() < 50)) {
         czl = cortege.getCzl() - 0.1F;
       }
 
       hp = Formulary.calcNpcMaxHp(cortege.getId(), cortege.getLvl() + 1, cortege.getHp_p() + 1, czl, cortege.getHp_ini());
       mp = Formulary.calcNpcMaxMp(cortege.getLvl() + 1, cortege.getMp_p() + 1, czl, cortege.getMp_ini());
 
       int upLvl = lvl - cortege.getLvl();
       for (int i = 0; i < upLvl; i++) {
         cortege.setAttpoint(cortege.getAttpoint() + 4);
         cortege.setAp_p(cortege.getAp_p() + 1);
         cortege.setSp_p(cortege.getSp_p() + 1);
         cortege.setHp_p(cortege.getHp_p() + 1);
         cortege.setMp_p(cortege.getMp_p() + 1);
 
         if (cortege.getMqd() + 100 > 200000)
           cortege.setMqd(200000);
         else {
           cortege.setMqd(cortege.getMqd() + 100);
         }
       }
 
     }
 
     CortegeLogic.cortegeUpLvl(cortege.getId(), cortege.getAttpoint(), mp, hp, cortege.getAp_p(), cortege.getSp_p(), cortege.getHp_p(), 
       cortege.getMp_p(), lvl, cortege.getExp(), cortege.getMqd());
 
     CortegeLogic.terminateCortegeList(user_id);
 
     Goods_Logic.userAddGoods(user_id, gid, -1, 2);
 
     return add_exp;
   }
 
   public static void clearAuctionBuf(int aid, int userid, int type)
   {
     String key = "SGgetNowAuctionBean|" + type;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetMyAuctionBean|" + aid + "|" + userid;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetBidLog|" + aid;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetMyAuction|" + userid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearAuctionBuf2(int aid, int type)
   {
     String key = "SGgetNowAuctionBean|" + type;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetBidLog|" + aid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearJXBuf(int user_id)
   {
     String key = "SGgetJXFJList|" + user_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static float add(float v1, float v2)
   {
     BigDecimal b1 = new BigDecimal(v1);
 
     BigDecimal b2 = new BigDecimal(v2);
 
     return b1.add(b2).floatValue();
   }
 
   public static void remove_FJCX_arming(int roleid, int cid)
   {
     List<Arming_Bean> arminglist = CortegeArmingLogic.getCortegeArmingList(cid);
     if ((arminglist != null) && (arminglist.size() > 0)) {
       for (Arming_Bean bean : arminglist) {
         try {
           CortegeArmingLogic.remove(roleid, cid, bean.getId());
         } catch (Exception e) {
           e.printStackTrace();
         }
       }
 
       ChatLogic.addSystemMessage(roleid, "仙宠重修之后系统自动卸下了仙宠身上的所有装备,卸下的装备已经归还到了您的身上,给您带来的不便,敬请谅解!");
     }
 
     ArrayList<CortegeCimelia> booklist = CortegeLogic.getCortegeBooks(cid, 0);
     if ((booklist != null) && (booklist.size() > 0)) {
       for (CortegeCimelia bean1 : booklist) {
         try {
           CortegeLogic.RemoveBook(bean1.getLoc_id(), cid, roleid);
         } catch (Exception e) {
           e.printStackTrace();
         }
       }
 
       ChatLogic.addSystemMessage(roleid, "仙宠重修之后系统自动卸下了仙宠身上的所有宝物,卸下的宝物已经归还到了您的身上,给您带来的不便,敬请谅解!");
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.PubLogic
 * JD-Core Version:    0.6.2
 */