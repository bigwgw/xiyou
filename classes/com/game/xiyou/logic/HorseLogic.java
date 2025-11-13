 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.HorseBean;
 import com.game.xiyou.bean.HorseType;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.VipRoleInfo;
 import com.game.xiyou.db.HorseDAO;
 import com.game.xiyou.manager.Session;
 import com.mag8.cache.engine.FluctuantCache;
 import com.mag8.cache.engine.PermanentCache;
 import java.util.ArrayList;
 
 public class HorseLogic
 {
   public static final int RIDE = 1;
   public static final int REST = 0;
 
   public static int getHorseLimitLvl(int transform)
   {
     if (transform == 2)
     {
       return 140;
     }
     if (transform == 1)
     {
       return 120;
     }
 
     return 100;
   }
 
   public static HorseBean getMyRideHorse(int roleid)
   {
     if (!SanGuoUtil.has_horse)
     {
       return null;
     }
     HorseBean bean = null;
     String key = "getMyRideHorse|" + roleid;
     if ((bean = (HorseBean)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       ArrayList list = HorseDAO.getMyHorseByState(roleid, 1);
       if (list.size() > 0)
       {
         bean = (HorseBean)list.get(0);
       } else {
         bean = new HorseBean();
         bean.setId(-1000);
       }
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     if ((bean != null) && (bean.getId() == -1000)) {
       return null;
     }
     return bean;
   }
 
   public static ArrayList<HorseBean> getMyRestHorse(int roleid)
   {
     if (!SanGuoUtil.has_horse)
     {
       return null;
     }
 
     ArrayList list = null;
     String key = "getMyRestHorse|" + roleid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = HorseDAO.getMyHorseByState(roleid, 0);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<Integer> getMyShenShouTypeid(int roleid)
   {
     if (!SanGuoUtil.has_horse)
     {
       return null;
     }
 
     ArrayList list = null;
     String key = "getMyShenShouTypeid|" + roleid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = HorseDAO.getMyShenShouTypeid(roleid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<HorseBean> getMyHorse(int roleid)
   {
     if (!SanGuoUtil.has_horse)
     {
       return null;
     }
     ArrayList list = null;
     String key = "getMyHorse|" + roleid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = HorseDAO.getMyHorse(roleid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<HorseType> getHorseTypeByTypeid(int typeid)
   {
     ArrayList list = null;
     String key = "getHorseTypeByTypeid|" + typeid;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null)
     {
       list = HorseDAO.getHorseTypeByTypeid(typeid);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<HorseType> getHorseTypeList()
   {
     ArrayList list = null;
     String key = "getHorseTypeList|";
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null)
     {
       list = HorseDAO.getHorseTypeList();
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<HorseType> getHorseTypeList(int type)
   {
     ArrayList list = null;
     String key = "getHorseTypeList|" + type;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null)
     {
       list = HorseDAO.getHorseTypeList(type);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static HorseBean getHorseById(int horseid)
   {
     if (!SanGuoUtil.has_horse)
     {
       return null;
     }
     HorseBean bean = null;
     String key = "getHorseById|" + horseid;
     if ((bean = (HorseBean)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       bean = HorseDAO.getHorseById(horseid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static HorseBean getMyHorseByHorseType(int roleid, int horsetype)
   {
     if (!SanGuoUtil.has_horse)
     {
       return null;
     }
     HorseBean bean = null;
     String key = "getMyHorseByHorseType|" + roleid + "|" + horsetype;
     if ((bean = (HorseBean)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       bean = HorseDAO.getMyHorseByHorseType(roleid, horsetype);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static HorseBean getMyHorseByHorseType1(int roleid, int horsetype)
   {
     HorseBean bean = null;
     String key = "getMyHorseByHorseType|" + roleid + "|" + horsetype;
     if ((bean = (HorseBean)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       bean = HorseDAO.getMyHorseByHorseType(roleid, horsetype);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static HorseBean getMyVIPHorse(int roleid)
   {
     HorseBean bean = null;
     String key = "getMyVIPHorse|" + roleid;
     if ((bean = (HorseBean)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       bean = HorseDAO.getMyVIPHorse(roleid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static void terminateHorseCache(int roleid, int horseid)
   {
     FluctuantCache.getInstance().terminateCacheObject("getMyHorse|" + roleid);
     FluctuantCache.getInstance().terminateCacheObject("getMyVIPHorse|" + roleid);
     FluctuantCache.getInstance().terminateCacheObject("getMyRideHorse|" + roleid);
     FluctuantCache.getInstance().terminateCacheObject("getMyRestHorse|" + roleid);
     FluctuantCache.getInstance().terminateCacheObject("getHorseById|" + horseid);
     FluctuantCache.getInstance().terminateCacheObject("getMyShenShouTypeid|" + roleid);
     FluctuantCache.getInstance().terminateCacheObject("getMyHorseByHorseType|" + roleid + "|1");
     FluctuantCache.getInstance().terminateCacheObject("getMyHorseByHorseType|" + roleid + "|2");
     FluctuantCache.getInstance().terminateCacheObject("getMyHorseByHorseType|" + roleid + "|3");
     FluctuantCache.getInstance().terminateCacheObject("getMyHorseByHorseType|" + roleid + "|4");
     FluctuantCache.getInstance().terminateCacheObject("getMyHorseByHorseType|" + roleid + "|5");
     FluctuantCache.getInstance().terminateCacheObject("getMyHorseByHorseType|" + roleid + "|6");
     FluctuantCache.getInstance().terminateCacheObject("getMyHorseByHorseType|" + roleid + "|7");
     FluctuantCache.getInstance().terminateCacheObject("getMyHorseByHorseType|" + roleid + "|8");
     FluctuantCache.getInstance().terminateCacheObject("getMyHorseByHorseType|" + roleid + "|9");
     FluctuantCache.getInstance().terminateCacheObject("getMyHorseByHorseType|" + roleid + "|10");
   }
 
   public static void setHorseRest(int roleid, int horseid)
   {
     if (horseid > 0)
     {
       HorseDAO.updateHorseState(roleid, horseid, 0);
       terminateHorseCache(roleid, horseid);
     }
   }
 
   public static void setHorseRide(int roleid, int horseid)
   {
     if (horseid > 0)
     {
       HorseDAO.updateHorseState(roleid, 0);
       HorseDAO.updateHorseState(roleid, horseid, 1);
       terminateHorseCache(roleid, horseid);
     }
   }
 
   public static void horseUpgrade(int roleid, int horseid)
   {
     HorseBean bean = HorseDAO.getMyHorseById(roleid, horseid);
     if (bean != null)
     {
       int lvl = SanGuoLogic.getLvlByCurExp(bean.getExp());
       if (lvl > bean.getLvl())
       {
         HorseDAO.horseUpgrade(roleid, horseid, lvl);
         ChatLogic.addSystemMessage(roleid, "恭喜您的" + bean.getName() + "坐骑升到" + lvl + "级!");
         horseUpgrade(roleid, horseid);
       }
     }
   }
 
   public static String training(int roleid, int horseid)
   {
     String str = "";
     HorseBean bean = HorseDAO.getMyHorseById(roleid, horseid);
     int gold = 20;
     int money = 2000;
     int lvl = 0;
     int standarExp = 0;
 
     if (bean == null)
     {
       str = "您没有该坐骑.";
       return str;
     }
     UserRole user = TempLogic.getUserRoleBuf(roleid);
     if ((bean.getLvl() >= user.getLvl() + 10) && (
       ((User.getTransformTimes(user.getRoletype()) == 0) && (bean.getTypeid() <= 3)) || 
       ((User.getTransformTimes(user.getRoletype()) == 1) && (bean.getTypeid() == 4)) || 
       (User.getTransformTimes(user.getRoletype()) == bean.getTransform())))
     {
       str = "您的坐骑已经高于本人10级,暂时不能获得经验";
       return str;
     }
 
     if (bean.getLvl() >= 100)
     {
       str = "您的坐骑已经到达100级,暂时不能升级";
       return str;
     }
 
     if (HorseDAO.getHorseTrainingCount(roleid, horseid) >= 10)
     {
       str = "对不起,每天最多只能进行10次训练.";
       return str;
     }
 
     if ((SanGuoUtil.has_horse_train_half_price) || (FunctionSettingLogic.getHDStateFromMaster(27)))
     {
       gold /= 2;
       money /= 2;
     }
 
     if (1 == bean.getTypeid())
     {
       if (TempLogic.getUserMoney(roleid) < money)
       {
         str = "您没有" + money + "银两,无法训练.";
         return str;
       }
 
     }
     else if (TempLogic.getUserGold(roleid) < gold)
     {
       str = "您没有" + gold + "金砖,无法训练.";
       return str;
     }
 
     int p = 0;
     if (bean.getLvl() <= 40)
     {
       p = 150;
     }
     else if (bean.getLvl() <= 70)
     {
       p = 200;
     }
     else
     {
       p = 300;
     }
 
     lvl = bean.getLvl();
     if (lvl == 0)
     {
       standarExp = SanGuoLogic.getStandarExp(1) * p;
     }
     else
     {
       standarExp = SanGuoLogic.getStandarExp(lvl) * p;
     }
 
     if (standarExp <= 0)
     {
       str = "训练失败,请稍后重试";
       return str;
     }
 
     HorseDAO.insertHorseTrainingLogs(roleid, horseid);
 
     if (1 == bean.getTypeid())
     {
       TempLogic.userAddMoney(roleid, -money, 6, 78, 1);
 
       str = "本次训练消耗" + money + "银两,获得经验值" + standarExp;
     }
     else
     {
       TempLogic.userAddGold(roleid, -gold, 6, 78, 1);
 
       str = "本次训练消耗" + gold + "金砖,获得经验值" + standarExp;
     }
 
     increateExp(roleid, horseid, standarExp);
     return str;
   }
 
   public static void increateExp(int roleid, int horseid, int exp)
   {
     HorseBean bean = HorseDAO.getMyHorseById(roleid, horseid);
     if ((bean != null) && (bean.getLvl() < getHorseLimitLvl(bean.getTransform())))
     {
       HorseDAO.increateHorseExp(roleid, horseid, exp);
       terminateHorseCache(roleid, horseid);
       horseUpgrade(roleid, horseid);
       User.updateRolePower(Session.getSession(roleid));
       terminateHorseCache(roleid, horseid);
     }
   }
 
   public static String transform(int roleid, int roletype, int transformhorse)
   {
     String str = "";
     HorseBean bean = HorseDAO.getMyVIPHorse(roleid);
     HorseType type = getHorseType(transformhorse);
 
     if (!SanGuoUtil.has_horse)
     {
       return "请稍后再试，或联系客服解决";
     }
 
     VipRoleInfo vip = VipLogic.getUserVipInfo(roleid);
     if (vip == null) {
       str = "您还不是VIP用户，无法升级神兽坐骑";
       return str;
     }
     if (vip.getLevel() < 2) {
       str = "您还不是VIP2级用户，无法升级神兽坐骑";
       return str;
     }
 
     if (bean == null) {
       str = "你没有vip坐骑,不能升级为神兽坐骑";
       return str;
     }
     boolean canupdate = true;
     ArrayList list = getMyShenShouTypeid(roleid);
     if ((list != null) && (list.size() > 0)) {
       for (Integer id : list) {
         if (id.intValue() == transformhorse) {
           canupdate = false;
           break;
         }
       }
     }
     if (!canupdate) {
       str = "您已经拥有此神兽坐骑，无法升级为该神兽";
       return str;
     }
 
     if ((type != null) && (bean != null))
     {
       int needgold = 4980;
 
       if (bean.getTypeid() != 2)
       {
         str = "你没有vip坐骑,不能升级为神兽坐骑";
       }
       else if (bean.getLvl() < 30)
       {
         str = "等级达到30级的vip坐骑才能升级为神兽坐骑";
       }
       else if (type.getTypeid() != 3)
       {
         str = "升级出错,请重新操作.";
       }
       else if (TempLogic.getUserGold(roleid) < needgold)
       {
         str = "您没有" + needgold + "金砖,无法升级为神兽坐骑.";
       }
       else
       {
         TempLogic.userAddGold(roleid, -needgold, 6, 0, 0);
         HorseDAO.updateHorseType(roleid, bean.getId(), transformhorse);
         str = "您的坐骑成功飞升级为" + type.getName();
         terminateHorseCache(roleid, bean.getId());
       }
     }
     else
     {
       str = "升级出错,请重新操作.";
     }
     return str;
   }
 
   public static String insertHorseType1(int roleid, int roletype)
   {
     String str = "恭喜你,成功获取一匹新战马.";
     ArrayList list = getMyHorse(roleid);
     int trantimes = User.getTransformTimes(roletype);
     if (((trantimes == 0) && (list.size() < 4)) || ((trantimes > 0) && (list.size() < 8)))
     {
       if (getMyHorseByHorseType(roleid, 1) == null)
       {
         insertHorse(roleid, 1);
       }
       else
       {
         str = "你目前已拥有一匹战马,不能获取新战马.";
       }
     }
     else
     {
       str = "你目前拥有的坐骑已达到上限,不能再获取战马.";
     }
     return str;
   }
 
   public static void insertHorse(int roleid, int horse_type)
   {
     HorseType type = getHorseType(horse_type);
     if (type != null)
     {
       HorseDAO.insertHorse(roleid, 0, 0, 0, 0, 0, 0, 0, horse_type, type.getCzl_ini());
     }
 
     HorseBean horse = getMyHorseByHorseType1(roleid, horse_type);
     if (horse == null)
     {
       return;
     }
 
     terminateHorseCache(roleid, horse.getId());
   }
 
   public static String buyHorse(int roleId, int typeid, int roletype)
   {
     String rtnStr = null;
     if ((typeid < 1) || (typeid > 2)) {
       return "系统繁忙，请稍后再试";
     }
     ArrayList list = getHorseTypeList(typeid);
 
     HorseType type = null;
     if (list == null)
     {
       rtnStr = "没有您要领取的坐骑";
       return rtnStr;
     }
     for (int i = 0; i < list.size(); i++) {
       HorseType bean = (HorseType)list.get(i);
       if (bean.getRole_type() == roletype) {
         type = bean;
       }
     }
 
     if (type == null) {
       rtnStr = "没有您要领取的坐骑";
       return rtnStr;
     }
 
     HorseBean myHorse = getMyHorseByHorseType1(roleId, type.getId());
     boolean shenshou = HorseDAO.getMyShenShouHorse(roleId, 3);
     if (myHorse != null) {
       if (myHorse.getTypeid() == 1)
         rtnStr = "您已经领取过免费坐骑了";
       else {
         rtnStr = "您已经领取过vip坐骑了";
       }
       return rtnStr;
     }
     if (!shenshou) {
       rtnStr = "您已经有4个神兽坐骑了，无法再领取vip坐骑";
       return rtnStr;
     }
 
     if (1 == typeid)
     {
       if (type.getRole_type() == roletype) {
         insertHorse(roleId, type.getId());
         rtnStr = "恭喜您领取到了" + type.getName() + "坐骑";
         AccomplishmentLogic.updateAccomplishment(roleId, 24, 0, 0);
       } else {
         rtnStr = "您领取的坐骑与您的职业不匹配，请重新选择";
       }
 
       return rtnStr;
     }
     if (2 == typeid)
     {
       if (type.getRole_type() == roletype) {
         VipRoleInfo vip = VipLogic.getUserVipInfo(roleId);
         if ((vip != null) && (vip.getLevel() >= 2)) {
           insertHorse(roleId, type.getId());
           rtnStr = "恭喜您领取到了" + type.getName() + "坐骑";
           AccomplishmentLogic.updateAccomplishment(roleId, 25, 0, 0);
         }
         else if (vip == null) {
           rtnStr = "您还不是vip用户，无法领取免费vip坐骑";
         } else if (vip.getLevel() < 2) {
           rtnStr = "您还不是vip2级用户，无法领取免费vip坐骑";
         }
       }
       else {
         rtnStr = "您领取的坐骑与您的职业不匹配，请重新选择";
       }
       return rtnStr;
     }
 
     return "系统错误，请反馈给客服";
   }
 
   public static String lvlupHorse(int roleId, int id, int roletype)
   {
     int price = 0;
     String rtnStr = null;
 
     HorseType type = getHorseType(id);
     if (type == null)
     {
       rtnStr = "没有您要升级的战马";
       return rtnStr;
     }
 
     HorseBean myhorse = getMyVIPHorse(roleId);
 
     VipRoleInfo vip = VipLogic.getUserVipInfo(roleId);
     if (vip == null) {
       rtnStr = "您还不是VIP用户，无法升级神兽坐骑";
       return rtnStr;
     }
     if (vip.getLevel() < 2) {
       rtnStr = "您还不是VIP2级用户，无法升级神兽坐骑";
       return rtnStr;
     }
 
     if (myhorse == null) {
       rtnStr = "您没有可升级为神兽坐骑的VIP坐骑";
       return rtnStr;
     }
     if (myhorse.getLvl() < 30) {
       rtnStr = "您的VIP坐骑还不足30级，无法升级为神兽坐骑";
       return rtnStr;
     }
     if (TempLogic.getUserGold(roleId) < 4980) {
       rtnStr = "您的金砖不足4980金，无法升级为神兽坐骑";
       return rtnStr;
     }
 
     rtnStr = "恭喜您领取了一匹忠诚的坐骑";
     return rtnStr;
   }
 
   public static String buyzhuanzhihorse(int roleId, int id, int roletype)
   {
     int price = 9980;
     String rtnStr = null;
 
     HorseType type = getHorseType(id);
     if (type == null)
     {
       rtnStr = "没有您要购买的坐骑";
       return rtnStr;
     }
 
     HorseBean myhorse = getMyHorseByHorseType1(roleId, id);
     if (myhorse != null) {
       rtnStr = "您已经拥有此坐骑,无法重复购买";
       return rtnStr;
     }
 
     if (roletype < 10) {
       rtnStr = "您还未转职,无法购买转职坐骑";
       return rtnStr;
     }
     if (TempLogic.getUserGold(roleId) < 9980) {
       rtnStr = "您的金砖不足9980金，无法购买转职坐骑";
       return rtnStr;
     }
 
     TempLogic.userAddGold(roleId, -price, 6, 0, 0);
 
     insertHorse(roleId, type.getId());
     rtnStr = "恭喜您得到了" + type.getName() + "坐骑";
 
     return rtnStr;
   }
 
   public static HorseType getHorseType(int id)
   {
     HorseType bean = null;
     String key = "getHorseType|" + id;
     if ((bean = (HorseType)PermanentCache.getInstance().getCacheObject(key)) == null)
     {
       bean = HorseDAO.getHorseType(id);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static int getHorseHp(int horsetype, int lvl, int hp_p, float czl)
   {
     int maxhp = 0;
     HorseType type = getHorseType(horsetype);
     if ((type != null) && (type.isHpEffect()))
     {
       maxhp = Formulary.calcHorseHp(lvl, type.getHp_ini(), hp_p, czl);
     }
     return maxhp;
   }
 
   public static int getHorseMp(int horsetype, int lvl, int mp_p, float czl)
   {
     int maxmp = 0;
     HorseType type = getHorseType(horsetype);
     if ((type != null) && (type.isMpEffect()))
     {
       maxmp = Formulary.calcHorseMp(lvl, type.getMp_ini(), mp_p, czl);
     }
     return maxmp;
   }
 
   public static int getHorseAp(int horsetype, int lvl, int ap_p, float czl)
   {
     int maxap = 0;
     HorseType type = getHorseType(horsetype);
     if ((type != null) && (type.isApEffect()))
     {
       maxap = Formulary.calcHorseAp(lvl, type.getAp_ini(), ap_p, czl);
     }
     return maxap;
   }
 
   public static int getHorseSp(int horsetype, int sp_p, float czl)
   {
     int maxsp = 0;
     HorseType type = getHorseType(horsetype);
     if ((type != null) && (type.isSpEffect()))
     {
       maxsp = Formulary.calcHorseSp(type.getSp_ini(), sp_p, czl);
     }
     return maxsp;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.HorseLogic
 * JD-Core Version:    0.6.2
 */