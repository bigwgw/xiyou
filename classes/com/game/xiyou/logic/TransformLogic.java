 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.HorseBean;
 import com.game.xiyou.bean.TransformTQBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.db.HelpDAO;
 import com.game.xiyou.db.HorseDAO;
 import com.game.xiyou.db.MarryDAO;
 import com.game.xiyou.db.MissionDAO;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.db.SkillDAO;
 import com.game.xiyou.db.TransformDAO;
 import com.game.xiyou.fight.SkillEffect;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.logic.MTK_TransformLogic;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 
 public class TransformLogic
 {
   public static int[][][] skill = { new int[0][], { { 1, 7, 10 }, { 1, 7, 9 } }, 
     { { 5, 6, 12 }, { 5, 6, 11 } }, 
     { { 8, 3, 14 }, { 8, 3, 13 } } };
 
   public static int[][][] transfromskill = { new int[0][], { { 1, 7, 15, 9 }, { 1, 7, 15, 10 } }, 
     { { 5, 6, 16, 12 }, { 5, 6, 16, 11 } }, 
     { { 8, 3, 17, 14 }, { 8, 3, 17, 13 } } };
 
   public static String[][] PLAYER_ROLE = { { "" }, { "须弥山金甲战神", "雷音寺护法尊者", "云霄洞欢喜罗汉", "斗战星君", "琼花宫守护战神", "龙吉公主" }, 
     { "黑风山混世魔王", "血河池幽冥鬼王", "吸血鬼王", "九尾妖狐", "落珈山灵猫", "白发魔女" }, 
     { "东方岁星竹节真君", "佑圣真君", "三坛海会大神", "河洛女神", "荆棘岭杏仙", "九天玄女" } };
 
   public static String[][] PLAYER_ROLE_INFO = { { "" }, { "手持刑天戟,万夫莫敌", "与幽冥鬼王势同水火", "燃灯古佛的嫡传弟子", "刑天的义妹,一手如来神掌出神入化", "一条麒麟臂能搏杀巨龙", "东华大帝君的幼女" }, 
     { "五雷法,能毁天灭地", "掌管幽灵界十万鬼卒", "万疆之祖,所到之处赤地千里", "涂山后裔,兼习雷火风水四法", "亦正亦邪,能使用妖瞳发动幻术", "坐镇浮屠山,得到火神祝融的亲传" }, 
     { "神兽之首,法力无边", "天师之首,曾孤身一人歼灭六大魔王", "统领天地海三界散仙", "掌管银河,统领银河八万神兵天将", "万花之王,擅用媚术迷人心智", "天界金仙,曾相助皇帝战败蚩尤" } };
 
   private static String fj1_zz = "";
 
   private static String fj1_zz_gc = "";
 
   private static String user1_zz = "";
 
   private static String user2_zz = "";
 
   public static boolean playerSkillSld(int roleid)
   {
     ArrayList<UserSkill> userSkill = SkillLogic.getRoleSkillAll(roleid);
     for (UserSkill bean : userSkill) {
       if ((bean.getEffecttype() == SkillEffect.EFFECTTYPE_HUAJING) || (bean.getUseCount() >= 30000)) {
         return true;
       }
     }
     return false;
   }
 
   public static boolean cortegeSkillSld(int cortegeid) {
     ArrayList<UserSkill> skilllist = SkillDAO.getCortegeAllSkill(cortegeid);
     for (UserSkill skill : skilllist) {
       if ((skill != null) && ((skill.getEffecttype() == SkillEffect.EFFECTTYPE_HUAJING) || (skill.getUseCount() >= 30000))) {
         return true;
       }
     }
     return false;
   }
 
   public static boolean cortege2TranSkillSldCheck(int cortegeid)
   {
     ArrayList<UserSkill> skilllist = SkillDAO.getCortegeAllSkill(cortegeid);
     for (UserSkill skill : skilllist) {
       if ((skill != null) && (skill.getEffecttype() == SkillEffect.EFFECTTYPE_HUAJING) && (skill.getGrade() == 2) && (skill.getUseCount() >= 20000)) {
         return true;
       }
     }
     return false;
   }
 
   public static int getChangeType(int curtype, int changetype)
   {
     String a = String.valueOf(curtype) + String.valueOf(changetype);
     try {
       return Integer.valueOf(a).intValue();
     } catch (Exception e) {
       e.printStackTrace();
     }
     return 0;
   }
 
   public static String cortegeTransformLogic(String sid, int cortegeid, int changeType)
   {
     String result = "";
     Session ses = Session.getSessionBySid(sid);
     if (ses != null) {
       CortegeBean cortegeBean = CortegeLogic.getMyCortege(ses.getRoleid(), cortegeid);
       if (cortegeBean == null) {
         result = "你没有该仙宠.";
       }
       else if (User.getTransformTimes(cortegeBean.getRoletype()) == 0)
         result = cortege1TransformLogic(sid, cortegeBean, changeType);
       else if (User.getTransformTimes(cortegeBean.getRoletype()) == 1) {
         result = cortege2TransformLogic(sid, cortegeBean, changeType);
       }
     }
 
     return result;
   }
 
   public static String cortege1TransformLogic(String sid, CortegeBean cortegeBean, int changeType)
   {
     synchronized (fj1_zz) {
       String result = "";
       Session ses = Session.getSessionBySid(sid);
       if (ses != null) {
         if (User.isFight(ses.getSid())) {
           result = "您有一场战斗正在进行，请战斗结束后再操作";
         } else if (cortegeBean == null) {
           result = "你没有该仙宠.";
         } else if ((changeType < 1) || (changeType > 3)) {
           result = "职业选择错误,请重新选择.";
         } else if (User.getTransformTimes(cortegeBean.getRoletype()) > 0) {
           result = "该仙宠已经转过职.";
         } else if (cortegeBean.getLvl() < 100) {
           result = "仙宠级别达到100级才可以转职";
         } else if (cortegeBean.getSort() == 5) {
           result = "普通仙宠不能转职";
         } else if (User.getTransformTimes(User.getRoleType(sid)) == 0) {
           result = "只有主将转职过才可以对仙宠进行转职";
         } else if (!cortegeSkillSld(cortegeBean.getId())) {
           result = "仙宠至少有一个技能熟练度达到3万才可以转职";
         } else if (TransformDAO.getPlayserThisWeekTransformCortege(ses.getRoleid()) > 0) {
           result = "本周你已经转职过仙宠,一周只能转职一次.";
         } else {
           int newRoleType = getChangeType(cortegeBean.getRoletype(), changeType);
           if (newRoleType > 0) {
             if (TransformDAO.updateCortegeRoleType(cortegeBean.getId(), newRoleType, 0.1F)) {
               int oldsex = 0;
               if (cortegeBean.getSex() == 0)
                 oldsex = 0;
               else {
                 oldsex = 1;
               }
 
               boolean r = MTK_TransformLogic.insertCortegeSkill(
                 cortegeBean.getId(), cortegeBean.getName(), 
                 cortegeBean.getRoletype(), oldsex);
 
               TransformDAO.deleteCortegeSkill(cortegeBean.getId());
               TransformDAO.insertCortegeTransformLogs(ses.getRoleid(), cortegeBean.getId());
               CortegeLogic.terminateCortegeList(ses.getRoleid());
               SkillLogic.terminateCortegeSkill(cortegeBean.getId());
 
               result = "恭喜你,成功将仙宠转职成为0级" + com.game.xiyou.Constant.roleyname[changeType] + "!";
             } else {
               result = "转职失败,请重新操作";
             }
           }
           else result = "转职失败,请重新操作";
         }
       }
 
       return result;
     }
   }
 
   public static String cortege2TransformLogic(String sid, CortegeBean cortegeBean, int changeType)
   {
     synchronized (fj1_zz_gc) {
       String result = "";
       Session ses = Session.getSessionBySid(sid);
       if (ses != null) {
         if (User.isFight(sid)) {
           result = "您有一场战斗正在进行，请战斗结束后再操作";
         } else if (cortegeBean == null) {
           result = "你没有该仙宠.";
         } else if ((changeType < 1) || (changeType > 3)) {
           result = "职业选择错误,请重新选择.";
         } else if (User.getTransformTimes(cortegeBean.getRoletype()) == 0) {
           result = "1转后的仙宠才可以2转.";
         } else if (User.getTransformTimes(cortegeBean.getRoletype()) == 2) {
           result = "该仙宠已经2转过.";
         } else if (cortegeBean.getSort() == 5) {
           result = "常人仙宠不能转职";
         } else if (cortegeBean.getLvl() < 120) {
           result = "仙宠级别达到120级才可以转职";
         } else if (User.getTransformTimes(User.getRoleType(sid)) < 2) {
           result = "只有主将2转过才可以对仙宠进行2转.";
         } else if (!cortege2TranSkillSldCheck(cortegeBean.getId())) {
           result = "仙宠至少有一个技能化境2且熟练度满才能2转";
         } else if (TransformDAO.getPlayserThisWeekTransformCortege(ses.getRoleid()) > 0) {
           result = "本周你已经转职过仙宠,一周只能转职一次.";
         } else {
           int newRoleType = getChangeType(cortegeBean.getRoletype(), changeType);
           if (newRoleType > 0) {
             if (TransformDAO.updateCortegeRoleType(cortegeBean.getId(), newRoleType, 0.1F)) {
               CortegeLogic.terminateCortegeList(ses.getRoleid());
               CortegeLogic.terminateCortege(cortegeBean.getId());
               int oldsex = 0;
               if (cortegeBean.getSex() == 0)
                 oldsex = 0;
               else {
                 oldsex = 1;
               }
 
               boolean r = MTK_TransformLogic.insertCortegeSkill(
                 cortegeBean.getId(), cortegeBean.getName(), 
                 cortegeBean.getRoletype(), oldsex);
 
               TransformDAO.deleteCortegeSkill(cortegeBean.getId());
               TransformDAO.insertCortegeTransformLogs(ses.getRoleid(), cortegeBean.getId());
               CortegeLogic.terminateCortegeList(ses.getRoleid());
               SkillLogic.terminateCortegeSkill(cortegeBean.getId());
               result = "恭喜你,成功将仙宠转职为[2转0级" + com.game.xiyou.Constant.roleyname[changeType] + "]!";
             } else {
               result = "转职失败,请重新操作";
             }
           }
           else result = "转职失败,请重新操作";
         }
       }
 
       return result;
     }
   }
 
   public static String playerTransformLogic(String sid, int changeType, int headIndex)
   {
     String result = "";
     Session ses = Session.getSessionBySid(sid);
     if (ses != null)
     {
       if (User.getTransformTimes(User.getRoleType(sid)) == 0)
         result = player1TransformLogic(sid, changeType, headIndex);
       else if (User.getTransformTimes(User.getRoleType(sid)) == 1) {
         result = player2TransformLogic(sid, changeType, headIndex);
       }
     }
     return result;
   }
 
   public static String player1TransformLogic(String sid, int changeType, int headIndex)
   {
     synchronized (user1_zz) {
       String result = "";
       Session ses = Session.getSessionBySid(sid);
       if (ses != null) {
         if (SanGuoUtil.SYS_IS_BUSY) {
           return "当前系统繁忙,请稍后再试!";
         }
         UserRole att = User.roleLogic(ses.getUserId(), ses.getRoleid());
         int[] a = getRoleRndHeader(changeType, headIndex);
         int changeSex = a[3];
         if (User.isFight(sid)) {
           result = "您有一场战斗正在进行，请战斗结束后再操作";
         } else if (att == null) {
           result = "没有该角色.";
         } else if ((changeType < 1) || (changeType > 3)) {
           result = "职业选择错误,请重新选择.";
         } else if ((changeSex != 0) && (changeSex != 1)) {
           result = "性别选择错误,请重新选择.";
         } else if (User.getTransformTimes(att.getRoletype()) > 0) {
           result = "该角色已经转过职.";
         } else if (((att.getLvl() < 100) && (!SanGuoUtil.TRANSFORM_TQ)) || ((att.getLvl() < 90) && (SanGuoUtil.TRANSFORM_TQ))) {
           if (SanGuoUtil.TRANSFORM_TQ)
             result = "角色级别达到90级才可以提前转职";
           else
             result = "角色级别达到100级才可以转职";
         }
         else if (!playerSkillSld(ses.getRoleid())) {
           result = "角色至少有一个技能熟练度达到3万才可以转职";
         } else {
           int newRoleType = getChangeType(att.getRoletype(), changeType);
           if (newRoleType > 0)
           {
             if ((SanGuoUtil.TRANSFORM_TQ) && (att.getLvl() < 100)) {
               if (TempLogic.userAddGold(ses.getRoleid(), -5888, 152, 0, 0) != 1)
                 return "您没有足够的金砖进行提前转职";
               if (!TransformDAO.ifUserTransformTQ(ses.getRoleid(), 1, 0)) {
                 TransformDAO.insertUserTranformTQ(ses.getRoleid(), 1, att.getLvl(), att.getExp(), -5888);
               }
 
             }
 
             int hp_p = 30; int mp_p = 30; int sp_p = 30; int ap_p = 30; int attpoint = 120; int sp = 0; int ap = 0;
             int mp = User.getMaxMp(ses.getRoleid(), newRoleType, 30, mp_p);
             int hp = User.getMaxHp(ses.getRoleid(), newRoleType, 30, hp_p);
             if (TransformDAO.updateRoleRoleType(ses.getRoleid(), newRoleType, changeSex, 30, SanGuoLogic.getCurLvlNeedExpCount(30), hp, hp_p, mp, mp_p, sp, sp_p, ap, ap_p, attpoint, 
               ""))
             {
               HelpDAO.update_Role_Icon2(ses.getRoleid(), a[0], a[1], a[2]);
 
               int spouse = User.getRoleSpouse(sid);
               if (spouse > 0) {
                 UserRole ur = User.loadUserRole(spouse);
                 if ((ur != null) && (ur.getSex() == changeSex))
                 {
                   MarryDAO.setSpouse(ses.getRoleid(), 0);
                   MarryDAO.setSpouse(spouse, 0);
 
                   ChatLogic.addPrivateChat(1000, "系统", spouse, "", "您的配偶" + User.getRoleName(sid) + "已经转职成为" + (changeSex == 0 ? "女" : "男") + "性,您们之间的夫妻关系自动解除.");
                 }
 
               }
 
               boolean r = MTK_TransformLogic.insertRoleSkilltemp(ses.getRoleid(), att.getRoletype(), att.getSex());
 
               MTK_TransformLogic.cleargetTransformUserSkill(ses.getRoleid());
               MTK_TransformLogic.send_msg(ses.getRoleid(), att.getName(), changeType, (changeSex == 0 ? "女" : "男") + com.game.xiyou.Constant.roleyname[(changeType % 10)]);
               TitleLogic.increateUserHistory(ses.getRoleid(), 101, "转职为" + (changeSex == 0 ? "女" : "男") + com.game.xiyou.Constant.roleyname[changeType]);
               MTK_TransformLogic.setRoleTitle(ses.getRoleid(), changeType % 10);
 
               TransformDAO.deleteUserSkill(ses.getRoleid());
               SkillLogic.terminateSkillList(ses.getRoleid());
 
               TransformDAO.deleteUserProfile(ses.getRoleid());
               ArmingLogic.clearUserArmingProBuf(ses.getRoleid());
 
               MTK_TransformLogic.setCortegeRest(ses.getRoleid());
 
               SkillLogic.insertRoleSkill(ses.getRoleid(), transfromskill[(newRoleType % 10)][changeSex][0]);
               SkillLogic.insertRoleSkill(ses.getRoleid(), transfromskill[(newRoleType % 10)][changeSex][1]);
               SkillLogic.insertRoleSkill(ses.getRoleid(), transfromskill[(newRoleType % 10)][changeSex][2]);
               SkillLogic.insertRoleSkill(ses.getRoleid(), transfromskill[(newRoleType % 10)][changeSex][3]);
 
               Mission.deleteUserMission(ses.getRoleid());
               MissionDAO.deleteDialogPrizeLogByMissionID(ses.getRoleid());
               Goods_Logic.userAddGoods(ses.getRoleid(), 420, 1, 25);
               RoleDAO.deleteUpgradeLogs(ses.getRoleid());
               if ((SanGuoUtil.TRANSFORM_TQ) && (TransformDAO.ifUserTransformTQ(ses.getRoleid(), 1, 0))) {
                 TransformDAO.updateTransformTQState(ses.getRoleid(), 1, 2);
               }
               User.reloadUserRole(ses.getSid());
               result = "恭喜你,成功转职成为30级" + (changeSex == 0 ? "女" : "男") + com.game.xiyou.Constant.roleyname[changeType] + "!";
               ChatLogic.addSystemMessage(ses.getRoleid(), result);
             } else {
               if ((SanGuoUtil.TRANSFORM_TQ) && (TransformDAO.ifUserTransformTQ(ses.getRoleid(), 1, 0))) {
                 TransformDAO.insertUserTranformTQERROR(ses.getRoleid(), 1, 1, 0);
               }
               result = "转职失败,请重新操作";
             }
           } else {
             result = "转职失败,请重新操作";
           }
         }
       }
       return result;
     }
   }
 
   public static String player2TransformLogic(String sid, int changeType, int headIndex)
   {
     synchronized (user2_zz) {
       String result = "";
       Session ses = Session.getSessionBySid(sid);
       if (ses != null) {
         if (SanGuoUtil.SYS_IS_BUSY) {
           return "当前系统繁忙,请稍后再试!";
         }
         if (!SanGuoUtil.CAN_ZZ_ROLE) {
           return "2转还未开放,敬请期待";
         }
         UserRole att = User.roleLogic(ses.getUserId(), ses.getRoleid());
         int[] a = getRoleRndHeader(changeType, headIndex);
         int changeSex = a[3];
         if (User.isFight(sid)) {
           result = "您有一场战斗正在进行，请战斗结束后再操作";
         } else if (att == null) {
           result = "没有该角色.";
         } else if ((changeType < 1) || (changeType > 3)) {
           result = "职业选择错误,请重新选择.";
         } else if ((changeSex != 0) && (changeSex != 1)) {
           result = "性别选择错误,请重新选择.";
         } else if (User.getTransformTimes(att.getRoletype()) == 0) {
           result = "角色得需要1转后才可能2转.";
         } else if (User.getTransformTimes(att.getRoletype()) == 2) {
           result = "该角色已经2转了.";
         } else if (((SanGuoUtil.TRANSFORM_TQ) && (att.getLvl() < 110)) || ((!SanGuoUtil.TRANSFORM_TQ) && (att.getLvl() < 120))) {
           if (SanGuoUtil.TRANSFORM_TQ)
             result = "角色级别达到110级才可以提前2转";
           else
             result = "角色级别达到120级才可以2转";
         }
         else if (!player2TransSkillCheck(ses.getRoleid())) {
           result = "角色至少1项技能达到化境2且熟练度满才可以2转";
         } else {
           int newRoleType = getChangeType(att.getRoletype(), changeType);
           if (newRoleType > 0)
           {
             if ((SanGuoUtil.TRANSFORM_TQ) && (att.getLvl() < 120)) {
               if (TempLogic.userAddGold(ses.getRoleid(), -5888, 152, 0, 0) != 1)
                 return "您没有足够的金砖进行提前转职";
               if (!TransformDAO.ifUserTransformTQ(ses.getRoleid(), 2, 0)) {
                 TransformDAO.insertUserTranformTQ(ses.getRoleid(), 2, att.getLvl(), att.getExp(), -5888);
               }
 
             }
 
             int hp_p = 30; int mp_p = 30; int sp_p = 30; int ap_p = 30; int attpoint = 120; int sp = 0; int ap = 0;
             int mp = User.getMaxMp(ses.getRoleid(), newRoleType, 30, mp_p);
             int hp = User.getMaxHp(ses.getRoleid(), newRoleType, 30, hp_p);
             if (TransformDAO.updateRoleRoleType(ses.getRoleid(), newRoleType, changeSex, 30, SanGuoLogic.getCurLvlNeedExpCount(30), hp, hp_p, mp, mp_p, sp, sp_p, ap, ap_p, attpoint, 
               ""))
             {
               HelpDAO.update_Role_Icon2(ses.getRoleid(), a[0], a[1], a[2]);
 
               int spouse = User.getRoleSpouse(sid);
               if (spouse > 0) {
                 UserRole ur = User.loadUserRole(spouse);
                 if ((ur != null) && (ur.getSex() == changeSex))
                 {
                   MarryDAO.setSpouse(ses.getRoleid(), 0);
                   MarryDAO.setSpouse(spouse, 0);
 
                   ChatLogic.addPrivateChat(1000, "系统", spouse, "", "您的配偶" + User.getRoleName(sid) + "已经转职成为" + (changeSex == 0 ? "女" : "男") + "性,您们之间的夫妻关系自动解除.");
                 }
               }
 
               boolean r = MTK_TransformLogic.insertRoleSkilltemp(ses.getRoleid(), att.getRoletype(), att.getSex());
               MTK_TransformLogic.cleargetTransformUserSkill(ses.getRoleid());
               MTK_TransformLogic.send_msg(ses.getRoleid(), att.getName(), changeType, (changeSex == 0 ? "女" : "男") + com.game.xiyou.Constant.roleyname[(changeType % 10)]);
               TitleLogic.increateUserHistory(ses.getRoleid(), 101, "转职为" + (changeSex == 0 ? "女" : "男") + com.game.xiyou.Constant.roleyname[changeType]);
               MTK_TransformLogic.setRoleTitle(ses.getRoleid(), changeType % 10);
 
               TransformDAO.deleteUserSkill(ses.getRoleid());
               SkillLogic.terminateSkillList(ses.getRoleid());
               User.reloadUserRole(sid);
 
               TransformDAO.deleteUserProfile(ses.getRoleid());
               ArmingLogic.clearUserArmingProBuf(ses.getRoleid());
 
               MTK_TransformLogic.setCortegeRest(ses.getRoleid());
 
               SkillLogic.insertRoleSkill(ses.getRoleid(), transfromskill[(newRoleType % 10)][changeSex][0]);
               SkillLogic.insertRoleSkill(ses.getRoleid(), transfromskill[(newRoleType % 10)][changeSex][1]);
               SkillLogic.insertRoleSkill(ses.getRoleid(), transfromskill[(newRoleType % 10)][changeSex][2]);
               SkillLogic.insertRoleSkill(ses.getRoleid(), transfromskill[(newRoleType % 10)][changeSex][3]);
 
               Mission.deleteUserMission(ses.getRoleid());
               MissionDAO.deleteDialogPrizeLogByMissionID(ses.getRoleid());
               Goods_Logic.userAddGoods(ses.getRoleid(), 420, 1, 25);
               RoleDAO.deleteUpgradeLogs(ses.getRoleid());
 
               if ((SanGuoUtil.TRANSFORM_TQ) && (TransformDAO.ifUserTransformTQ(ses.getRoleid(), 2, 0))) {
                 TransformDAO.updateTransformTQState(ses.getRoleid(), 2, 2);
               }
               User.reloadUserRole(ses.getRoleid());
               result = "恭喜你,成功转职成为[2转30级" + (changeSex == 0 ? "女" : "男") + com.game.xiyou.Constant.roleyname[changeType] + "]!";
             } else {
               if ((SanGuoUtil.TRANSFORM_TQ) && (TransformDAO.ifUserTransformTQ(ses.getRoleid(), 2, 0))) {
                 TransformDAO.insertUserTranformTQERROR(ses.getRoleid(), 2, 1, 0);
               }
               result = "转职失败,请重新操作";
             }
           } else {
             result = "转职失败,请重新操作";
           }
         }
       }
       return result;
     }
   }
 
   public static boolean player2TransSkillCheck(int roleid) {
     ArrayList<UserSkill> userSkill = SkillLogic.getRoleSkillAll(roleid);
     for (UserSkill bean : userSkill) {
       if ((bean.getEffecttype() == SkillEffect.EFFECTTYPE_HUAJING) && (bean.getGrade() == 2) && (bean.getUseCount() >= 20000)) {
         return true;
       }
     }
     return false;
   }
 
   public static synchronized String horseTransform(String sid, int horseid) {
     String str = "";
     Session ses = Session.getSessionBySid(sid);
     if (ses != null) {
       HorseBean bean = HorseDAO.getMyHorseById(ses.getRoleid(), horseid);
       if (bean == null) {
         str = "你没有该坐骑.";
       } else if (User.getTransformTimes(User.getRoleType(sid)) <= bean.getTransform()) {
         str = "只有主将转职过才可以对坐骑进行转职.";
       }
       else if (bean.getLvl() == HorseLogic.getHorseLimitLvl(bean.getTransform())) {
         if (bean.getTransform() == 0)
           str = horse1Transform(sid, bean, ses.getRoleid());
         else if (bean.getTransform() == 1) {
           str = horse2Transform(sid, bean, ses.getRoleid());
         }
         FluctuantCache.getInstance().terminateCacheObject("getHorseById|" + bean.getId());
       }
     }
     else {
       str = "登录后再操作.";
     }
     return str;
   }
 
   public static synchronized String horse1Transform(String sid, HorseBean bean, int roleid) {
     String str = "";
     if (User.getTransformTimes(User.getRoleType(sid)) == 0) {
       str = "只有主将转职过才可以对坐骑进行转职。";
     } else if (bean.getTransform() > 0) {
       str = "坐骑已经转职过了.";
     } else {
       TransformDAO.updateHorseTransform(bean.getId(), 1, 0.1F);
 
       HorseLogic.terminateHorseCache(roleid, bean.getId());
       str = bean.getName() + "转职成功!";
     }
     return str;
   }
 
   public static synchronized String horse2Transform(String sid, HorseBean bean, int roleid)
   {
     String str = "";
     if (User.getTransformTimes(User.getRoleType(sid)) <= 1) {
       str = "只有主将2转过才可以对坐骑进行2转.";
     } else if (bean.getTransform() > 1) {
       str = "坐骑已经2转过了.";
     } else {
       TransformDAO.updateHorseTransform(bean.getId(), 2, 0.1F);
 
       HorseLogic.terminateHorseCache(roleid, bean.getId());
 
       str = bean.getName() + "2转成功!";
     }
     return str;
   }
 
   public static int[] getRoleRndHeader(int roleType, int headIndex) {
     int[] a = new int[4];
     switch (roleType)
     {
     case 1:
       switch (headIndex)
       {
       case 1:
         a[0] = 1;
         a[1] = 1;
         a[2] = 1;
         a[3] = 1;
         break;
       case 2:
         a[0] = 2;
         a[1] = 2;
         a[2] = 1;
         a[3] = 1;
         break;
       case 3:
         a[0] = 3;
         a[1] = 3;
         a[2] = 1;
         a[3] = 1;
         break;
       case 4:
         a[0] = 4;
         a[1] = 4;
         a[2] = 1;
         a[3] = 0;
         break;
       case 5:
         a[0] = 5;
         a[1] = 5;
         a[2] = 1;
         a[3] = 0;
         break;
       case 6:
         a[0] = 6;
         a[1] = 6;
         a[2] = 1;
         a[3] = 0;
       }
 
       break;
     case 3:
       switch (headIndex)
       {
       case 1:
         a[0] = 7;
         a[1] = 7;
         a[2] = 6;
         a[3] = 1;
         break;
       case 2:
         a[0] = 8;
         a[1] = 8;
         a[2] = 6;
         a[3] = 1;
         break;
       case 3:
         a[0] = 9;
         a[1] = 9;
         a[2] = 6;
         a[3] = 1;
         break;
       case 4:
         a[0] = 10;
         a[1] = 10;
         a[2] = 6;
         a[3] = 0;
         break;
       case 5:
         a[0] = 11;
         a[1] = 11;
         a[2] = 6;
         a[3] = 0;
         break;
       case 6:
         a[0] = 12;
         a[1] = 12;
         a[2] = 6;
         a[3] = 0;
       }
 
       break;
     case 2:
       switch (headIndex)
       {
       case 1:
         a[0] = 13;
         a[1] = 13;
         a[2] = 11;
         a[3] = 1;
         break;
       case 2:
         a[0] = 14;
         a[1] = 14;
         a[2] = 11;
         a[3] = 1;
         break;
       case 3:
         a[0] = 15;
         a[1] = 15;
         a[2] = 11;
         a[3] = 1;
         break;
       case 4:
         a[0] = 16;
         a[1] = 16;
         a[2] = 11;
         a[3] = 0;
         break;
       case 5:
         a[0] = 17;
         a[1] = 17;
         a[2] = 11;
         a[3] = 0;
         break;
       case 6:
         a[0] = 18;
         a[1] = 18;
         a[2] = 11;
         a[3] = 0;
       }
 
       break;
     }
 
     return a;
   }
 
   public static int getUserNeedTranformExp(int roleid, int zztimes, int nowlvl, int nowexp)
   {
     int exp = 0;
     if ((zztimes == 1) && (nowlvl < 100))
       exp = SanGuoLogic.getCurLvlNeedExpCount(nowlvl + 1) - nowexp;
     else if ((zztimes == 2) && (nowlvl < 120)) {
       exp = SanGuoLogic.getCurLvlNeedExpCount(nowlvl + 1) - nowexp;
     }
 
     return exp;
   }
 
   public static int getUserNeedTransformLvl(int roleid, int zztimes, int nowlvl)
   {
     int lvl = 0;
     if (zztimes == 1)
       lvl = nowlvl - 100;
     else if (zztimes == 2) {
       lvl = nowlvl - 120;
     }
     return lvl;
   }
 
   public static int addTransformTQExp(int roleid, int roletype, int exp)
   {
     TransformTQBean ttq = null;
     if (SanGuoUtil.TRANSFORM_TQ) {
       ttq = TransformDAO.getTransformTQUser(roleid, User.getTransformTimes(roletype), 2);
       if (ttq != null) {
         return addTransformTQExpDo(roleid, User.getTransformTimes(roletype), exp, ttq.getNowexp(), ttq.getNowlvl(), 3);
       }
     }
     return 0;
   }
 
   public static int addTransformTQExpDo(int roleid, int zztimes, int exp, int nowexp, int nowlvl, int type)
   {
     int flag = -1;
     if (TransformDAO.addTransformTQExp(roleid, zztimes, exp)) {
       int lvl = SanGuoLogic.getLvlByCurExp(nowexp + exp);
       if (lvl > nowlvl) {
         TransformDAO.addTransformTQLvl(roleid, zztimes, lvl);
       }
       if (((zztimes == 1) && (lvl >= 100)) || ((zztimes == 2) && (lvl >= 120))) {
         TransformDAO.updateTransformTQState(roleid, zztimes, 3);
         return 99;
       }
       flag = 1;
     } else {
       TransformDAO.insertUserTranformTQERROR(roleid, zztimes, type, exp);
     }
     return flag;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.TransformLogic
 * JD-Core Version:    0.6.2
 */