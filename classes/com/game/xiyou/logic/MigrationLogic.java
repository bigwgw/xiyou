 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.Armingsuit;
 import com.game.xiyou.bean.Attachment;
 import com.game.xiyou.bean.Commentary;
 import com.game.xiyou.bean.CommentaryVote;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.CortegeCimelia;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.HorseBean;
 import com.game.xiyou.bean.HouseBean;
 import com.game.xiyou.bean.HousePractice;
 import com.game.xiyou.bean.JinQuanBean;
 import com.game.xiyou.bean.LoanAccBean;
 import com.game.xiyou.bean.LockRoleBean;
 import com.game.xiyou.bean.MigrationFriendRelation;
 import com.game.xiyou.bean.MigrationMate;
 import com.game.xiyou.bean.MigrationMateMem;
 import com.game.xiyou.bean.MigrationRolePair;
 import com.game.xiyou.bean.MigrationTSRelation;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.MyReligion_Bean;
 import com.game.xiyou.bean.Order_Bean;
 import com.game.xiyou.bean.PawnBargain;
 import com.game.xiyou.bean.PawnBean;
 import com.game.xiyou.bean.PlayerMercenary;
 import com.game.xiyou.bean.Religion_Bean;
 import com.game.xiyou.bean.SHJ_role_list;
 import com.game.xiyou.bean.SmlBean;
 import com.game.xiyou.bean.StallThingBean;
 import com.game.xiyou.bean.StoneBean;
 import com.game.xiyou.bean.TalentBean;
 import com.game.xiyou.bean.TitleBean;
 import com.game.xiyou.bean.TrainRcd;
 import com.game.xiyou.bean.TransFormSkillBean;
 import com.game.xiyou.bean.TransformTQBean;
 import com.game.xiyou.bean.UserMission;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.bean.User_Arming_Profile_Bean;
 import com.game.xiyou.bean.VIPUserPrizeState;
 import com.game.xiyou.bean.VipRoleBag;
 import com.game.xiyou.bean.VipRoleGetCortege;
 import com.game.xiyou.bean.VipRoleGetPrize;
 import com.game.xiyou.bean.VipRoleGold;
 import com.game.xiyou.bean.VipRoleLevel;
 import com.game.xiyou.bean.YearBean;
 import com.game.xiyou.bean.shj_prize;
 import com.game.xiyou.db.ArmingDAO;
 import com.game.xiyou.db.MailDAO;
 import com.game.xiyou.db.MigrationDAO;
 import com.game.xiyou.db.SkillDAO;
 import com.game.xiyou.mtk.bean.GuaGuaKa_Info;
 import com.game.xiyou.pay.bean.PayDetail;
 import com.mag8.cache.engine.PermanentCache;
 import com.sjgo5.forum.bean.UserBean;
 import java.io.PrintStream;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.Date;
 import java.util.Enumeration;
 import java.util.Hashtable;
 import java.util.List;
 
 public class MigrationLogic
 {
   private static final int CHANNEL_ID_SKY = 1;
   private static int last_user_id = 0;
   private static String targetConStr = null;
 
   public static boolean isStart = false;
 
   public static UserBean getUser(String conStr, int channel_id, String channel_user_id)
   {
     return MigrationDAO.getUser(conStr, channel_id, channel_user_id);
   }
 
   public static UserBean getUser_HYTC(String conStr, int channel_id, String channel_user_id) {
     return MigrationDAO.getUser_HYTC(conStr, channel_id, channel_user_id);
   }
 
   public static UserBean getUser(String conStr, int role_id) {
     return MigrationDAO.getUser(conStr, role_id);
   }
 
   public static UserBean getUser_HYTC(String conStr, int role_id) {
     return MigrationDAO.getUser_HYTC(conStr, role_id);
   }
 
   public static List<UserRole> getUserAllRole(String conStr, int user_id) {
     return MigrationDAO.getUserAllRole(conStr, user_id);
   }
 
   public static List<UserRole> getAllRoleByLastLogon(String last_logon) {
     return MigrationDAO.getAllRoleByLastLogon(last_logon);
   }
 
   public static List<Integer> getAllRoleIdByLastLogon(String last_logon) {
     return MigrationDAO.getAllRoleIdByLastLogon(last_logon);
   }
 
   public static int migration(int area_id, String last_logon)
   {
     if (isStart) {
       return 0;
     }
     isStart = true;
     if (area_id == SanGuoUtil.getSubAreaId()) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.migration:invalid area id.");
       return 1;
     }
 
     targetConStr = SubAreaLogic.getSubAreaConStrById(area_id);
     if (targetConStr == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.migration:SubAreaLogic.getSubAreaConStrById");
       return 1;
     }
 
     returnMailAttachment();
 
     finish_pawn_bargain();
     cancel_pawn_sell();
 
     del_stall_all_things();
 
     List role_list = getAllRoleIdByLastLogon(last_logon);
     if (role_list == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.migration:getAllRoleByLastLogon failed.");
       return 1;
     }
 
     for (Integer role : role_list) {
       transferRole(role.intValue());
     }
 
     System.out.println("MIGRATION INFO:tarnsfer role completed.");
     try {
       transferBuyGoldOrder();
     } catch (Exception e) {
       System.out.print("transferBuyGoldOrder  failed!!");
       e.printStackTrace();
     }
     try {
       transferSellGoldOrder();
     } catch (Exception e) {
       System.out.print("transferSellGoldOrder  failed!!");
       e.printStackTrace();
     }
     try {
       transferRoleHistory();
     } catch (Exception e) {
       System.out.print("transferRoleHistory  failed!!");
       e.printStackTrace();
     }
     try {
       transferRoleTitle();
     } catch (Exception e) {
       System.out.print("transferRoleTitle  failed!!");
       e.printStackTrace();
     }
     try {
       transferRoleLoan();
     } catch (Exception e) {
       System.out.print("transferRoleLoan  failed!!");
       e.printStackTrace();
     }
     try {
       transferPayLog();
     } catch (Exception e) {
       System.out.print("transferPayLog  failed!!");
       e.printStackTrace();
     }
     try {
       transferCommentary();
     } catch (Exception e) {
       System.out.print("transferCommentary  failed!!");
       e.printStackTrace();
     }
     try {
       transferMateRelation();
     } catch (Exception e) {
       System.out.print("transferMateRelation  failed!!");
       e.printStackTrace();
     }
     try {
       transferFriendRelation();
     } catch (Exception e) {
       System.out.print("transferFriendRelation  failed!!");
       e.printStackTrace();
     }
     try {
       transferMarriageAndMr();
     } catch (Exception e) {
       System.out.print("transferMarriage  failed!!");
       e.printStackTrace();
     }
     try {
       transferTSRelation();
     } catch (Exception e) {
       System.out.print("transferTSRelation  failed!!");
       e.printStackTrace();
     }
     try {
       transferSMLList();
     } catch (Exception e) {
       System.out.print("transferSMLList  failed!!");
       e.printStackTrace();
     }
     try {
       transferSMLLogList();
     } catch (Exception e) {
       System.out.print("transferSMLLogList  failed!!");
       e.printStackTrace();
     }
     try {
       transferSMLAddLogList();
     } catch (Exception e) {
       System.out.print("transferSMLAddLogList  failed!!");
       e.printStackTrace();
     }
     try {
       transferReligion();
     } catch (Exception e) {
       System.out.print("transferReligion  failed!!");
       e.printStackTrace();
     }
     try {
       transferTrain();
     } catch (Exception e) {
       System.out.print("transferTrain  failed!!");
       e.printStackTrace();
     }
     try {
       transferMercenary();
     } catch (Exception e) {
       System.out.print("transferMercenary  failed!!");
       e.printStackTrace();
     }
     try {
       transferLockuser();
     } catch (Exception e) {
       System.out.print("transferLockuser  failed!!");
       e.printStackTrace();
     }
     try {
       transferMission();
     } catch (Exception e) {
       System.out.print("transferBuyGoldOrder  failed!!");
       e.printStackTrace();
     }
     try
     {
       updateRoleJinQuanCardInfo(area_id);
     } catch (Exception e) {
       System.out.print("updateRoleJinQuanCardInfo  failed!!");
       e.printStackTrace();
     }
     try
     {
       if ((FunctionSettingLogic.getHDStateFromMaster(9)) || (FunctionSettingLogic.getHDStateFromMaster(10)))
         updateRoleGuaGuaInfo();
       else
         System.out.print("updateRoleGuaGuaInfo  failed!!");
     }
     catch (Exception e)
     {
       System.out.println("MIGRATION INFO updateRoleGuaGuaInfo failed.");
       e.printStackTrace();
     }
 
     return 0;
   }
 
   private static void updateRoleGuaGuaInfo() {
     MigrationRolePair pair = null;
     List list = MigrationDAO.getRoleGuaGuaInfoList();
     if ((list == null) || (list.size() == 0)) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.updateRolePayPrizeInfo:getRolePayPrizeList failed.");
       return;
     }
 
     for (GuaGuaKa_Info bean : list) {
       pair = getRolePair(bean.getRole_id());
       if (pair == null) {
         bean.setRole_id(0);
       }
       else
         bean.setRole_id(pair.getTarget_role_id());
     }
     MigrationDAO.insertRoleGuaGuaKaInfo(targetConStr, list);
   }
 
   private static void updateRoleJinQuanCardInfo(int newAreadId)
   {
     MigrationRolePair pair = null;
     List role_jinquan = getGoldCardInfo();
     if (role_jinquan == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.transferRoleJinQuan:getRoleJinQuan failed.");
       return;
     }
 
     for (JinQuanBean jinQuan : role_jinquan) {
       pair = getRolePair(jinQuan.getUserid());
       if (pair == null) {
         jinQuan.setUserid(0);
       }
       else
         jinQuan.setUserid(pair.getTarget_role_id());
     }
     updateUserGoldCardInfo(newAreadId, role_jinquan);
     System.out.println("MIGRATION INFO:transfer Role JinQuanGoldInfo completed.");
   }
 
   public static void updateUserGoldCardInfo(int newAreaId, List<JinQuanBean> roleJinquan)
   {
     MigrationDAO.updateUserGoldCardInfo(newAreaId, roleJinquan);
   }
 
   public static List<JinQuanBean> getGoldCardInfo() {
     return MigrationDAO.getGoldCardInfo(SanGuoUtil.SUBAREA_ID);
   }
 
   public static int ggk_migration(String tarCon, String last_logon, int from_area_id, int to_area_id)
   {
     targetConStr = tarCon;
     if (targetConStr == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.migration:SubAreaLogic.getSubAreaConStrById");
       return 1;
     }
     try
     {
       if ((FunctionSettingLogic.getHDStateFromMaster(9)) || (FunctionSettingLogic.getHDStateFromMaster(10)))
         updateRoleGuaGuaInfo();
       else
         System.out.print("updateRoleGuaGuaInfo NOT OPEN!");
     }
     catch (Exception e)
     {
       System.out.println("MIGRATION INFO updateRoleGuaGuaInfo failed.");
       e.printStackTrace();
     }
 
     return 0;
   }
 
   public static void transferRole(int roleid)
   {
     UserRole role = MigrationDAO.getRoleById(roleid);
     if (role == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.transfer:MigrationDAO.getRoleById failed. role id = " + roleid);
       return;
     }
     transferRole(role);
   }
 
   public static final int daysBetween(Date early, Date late) {
     Calendar calst = Calendar.getInstance();
     Calendar caled = Calendar.getInstance();
     calst.setTime(early);
     caled.setTime(late);
 
     calst.set(11, 0);
     calst.set(12, 0);
     calst.set(13, 0);
     caled.set(11, 0);
     caled.set(12, 0);
     caled.set(13, 0);
 
     int days = ((int)(caled.getTime().getTime() / 1000L) - 
       (int)(calst
       .getTime().getTime() / 1000L)) / 3600 / 24;
     return days;
   }
 
   public static void transferRole(UserRole role) {
     int iRet = 0;
     UserBean target_user = null;
     try {
       if (role.getLvl() < 30) {
         SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
         Date d1 = new Date();
         String time2 = role.getLast_logon();
         Date d2 = sdf.parse(time2);
         int days = daysBetween(d2, d1);
         if (days > 30) {
           VipRoleGold vipgold = getRoleVIPGold(role.getId());
           if (vipgold == null)
             return;
         }
       }
     }
     catch (Exception e) {
       e.printStackTrace();
 
       UserBean local_user = null;
       if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC")))
         local_user = getUser_HYTC(SanGuoUtil.DB_NAME, role.getId());
       else {
         local_user = getUser(SanGuoUtil.DB_NAME, role.getId());
       }
       if ((local_user == null) || (local_user.getMerchant_user() == null) || (local_user.getMerchant_user().length() == 0)) {
         System.out.println("MIGRATION DEBUG:MigrationLogic.transfer:RoleDAO.getMerchantUserByRoleid failed. role id = " + role.getId());
         return;
       }
 
       if (last_user_id != local_user.getId()) {
         if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC"))) {
           target_user = getUser_HYTC(targetConStr, local_user.getV1(), local_user.getMerchant_user());
           if (target_user == null) {
             iRet = MigrationDAO.insertUser(targetConStr, local_user.getV1(), local_user.getMerchant_user());
             if (iRet != 0) {
               System.out.println("MIGRATION DEBUG:MigrationLogic.transfer:MigrationDAO.insertUser_HYTC failed.");
               return;
             }
 
             target_user = getUser_HYTC(targetConStr, local_user.getV1(), local_user.getMerchant_user());
             if (target_user == null)
               System.out.println("MIGRATION DEBUG:MigrationLogic.transfer:MigrationDAO.getUser_HYTC failed.");
           }
         }
         else
         {
           target_user = getUser(targetConStr, 1, local_user.getMerchant_user());
           if (target_user == null) {
             iRet = MigrationDAO.insertUser(targetConStr, 1, local_user.getMerchant_user());
             if (iRet != 0) {
               System.out.println("MIGRATION DEBUG:MigrationLogic.transfer:MigrationDAO.insertUser failed.");
               return;
             }
 
             target_user = getUser(targetConStr, 1, local_user.getMerchant_user());
             if (target_user == null) {
               System.out.println("MIGRATION DEBUG:MigrationLogic.transfer:MigrationDAO.getUser failed.");
               return;
             }
           }
         }
         last_user_id = target_user.getId();
       }
 
       if ((role.getName() != null) && (role.getName().length() > 0) && (!role.getName().equals("西游新手")) && (MigrationDAO.searchRoleName(targetConStr, role.getName()))) {
         role.setName("*" + role.getName());
       }
       iRet = insertUserRole(targetConStr, last_user_id, role);
       if (iRet == 0) {
         System.out.println("MIGRATION DEBUG:MigrationLogic.transfer:insertUserRole failed. role id = " + role.getId());
         return;
       }
 
       insertRolePair(role.getId(), iRet);
       transferRoleHousePractice(targetConStr, role.getId(), iRet);
       transferRoleTransforSkillList(targetConStr, role.getId(), iRet);
       transferRoleBankSliverAccount(targetConStr, role.getId(), iRet);
       transferRoleBankGoldAccount(targetConStr, role.getId(), iRet);
       transferRoleHouse(targetConStr, role.getId(), iRet);
       transferRoleSkillList(targetConStr, role.getId(), iRet);
       transferRoleArmingList(targetConStr, role.getId(), iRet);
       transferRoleGoodList(targetConStr, role.getId(), iRet);
       transferRoleHorseList(targetConStr, role.getId(), iRet);
       transferRoleStoneList(targetConStr, role.getId(), iRet);
       transferRoleInnGoodList(targetConStr, role.getId(), iRet);
       transferRoleCortegeList(targetConStr, role.getId(), iRet);
       transferRolexiuxing(targetConStr, role.getId(), iRet);
       transferRoleshanhaijing(targetConStr, role.getId(), iRet);
       transferRoleVIP(targetConStr, role.getId(), iRet);
       transferRoleTaoZhuang(targetConStr, role.getId(), iRet);
       if (SanGuoUtil.TRANSFORM_TQ)
         transferTransformTQLog(targetConStr, role.getId(), iRet);
     }
   }
 
   private static void transferRoleVIP(String target_conStr, int local_role_id, int target_role_id)
   {
     VipRoleGold vipgold = getRoleVIPGold(local_role_id);
     VipRoleLevel viplevel = getRoleVIPlevel(local_role_id);
     VipRoleBag vipbag = getRoleVIPBag(local_role_id);
     VIPUserPrizeState vipprizestate = getRoleVIPPrizeState(local_role_id);
     ArrayList vipgetprize = getRoleVIPGetPrize(local_role_id);
     if ((vipgold == null) && (viplevel == null) && (vipprizestate == null) && (vipgetprize == null) && (vipbag == null)) {
       return;
     }
 
     if (vipgold != null) {
       vipgold.setRoleid(target_role_id);
       insertRoleVIPGold(vipgold);
     }
 
     if (viplevel != null) {
       viplevel.setRoleid(target_role_id);
       insertRoleVIPLevel(viplevel);
     }
 
     if (vipbag != null) {
       vipbag.setRoleid(target_role_id);
       insertRoleVIPBag(vipbag);
     }
 
     if (vipprizestate != null) {
       vipprizestate.setRoleid(target_role_id);
       insertRoleVIPPrizeState(vipprizestate);
     }
 
     if (vipgetprize != null) {
       for (VipRoleGetPrize bean : vipgetprize) {
         bean.setRoleid(target_role_id);
         insertRoleVIPGetPrize(bean);
       }
 
     }
 
     ArrayList vipgetcortegelist = getRoleVipGetCortege(local_role_id);
     if (vipgetcortegelist != null)
       for (VipRoleGetCortege vip : vipgetcortegelist) {
         vip.setRoleid(target_role_id);
         if ((vip.getState() == 1) && (vip.getCortegeid() != 0))
           MigrationDAO.insertVipRoleGetCortege(target_conStr, vip, -1);
         else
           MigrationDAO.insertVipRoleGetCortege(target_conStr, vip, 0);
       }
   }
 
   private static void transferRoleTaoZhuang(String target_conStr, int local_role_id, int target_role_id)
   {
     ArrayList suit = getRoleArmingSuitlist(local_role_id);
     if (suit == null) {
       return;
     }
     for (Armingsuit bean : suit) {
       bean.setRoleid(target_role_id);
       insertRoleArmingSuit(bean);
     }
   }
 
   private static void transferRoleHousePractice(String target_conStr, int local_role_id, int target_role_id)
   {
     HousePractice practice = getRoleHousePractice(local_role_id);
     if (practice == null) {
       return;
     }
 
     practice.setUser_id(target_role_id);
     insertRoleHousePractice(practice);
   }
 
   private static void transferRolexiuxing(String target_conStr, int local_role_id, int target_role_id)
   {
     YearBean roleyear = getRolexiuxing(local_role_id);
     if (roleyear == null) {
       return;
     }
 
     roleyear.setRole_id(target_role_id);
     insertRoleYear(roleyear);
   }
 
   private static void transferRoleshanhaijing(String target_conStr, int local_role_id, int target_role_id)
   {
     ArrayList roleshjlist = getRoleshanhaijing(local_role_id);
     shj_prize roleshj = getRoleshanhaijingPrize(local_role_id);
     if ((roleshj == null) && (roleshjlist == null)) {
       return;
     }
 
     if (roleshjlist != null) {
       for (int i = 0; i < roleshjlist.size(); i++) {
         SHJ_role_list shj = (SHJ_role_list)roleshjlist.get(i);
         shj.setRoleid(target_role_id);
         insertRoleSHJ(shj);
       }
     }
 
     if (roleshj != null) {
       roleshj.setRoleid(target_role_id);
       insertRoleSHJPrize(roleshj);
     }
   }
 
   private static void transferRoleTransforSkillList(String target_conStr, int local_role_id, int target_role_id)
   {
     List transFormSkill_list = getRoleTransformSkillList(local_role_id);
     if (transFormSkill_list == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.transferRoleCortegeList:getCortegeTransformSkillList failed. role id = " + 
         local_role_id);
       return;
     }
 
     for (TransFormSkillBean skill : transFormSkill_list) {
       skill.setRoleid(target_role_id);
     }
 
     insertRoleTransformSkillList(transFormSkill_list);
   }
 
   private static void transferRoleBankSliverAccount(String target_conStr, int local_role_id, int target_role_id)
   {
     int balance = BankLogic.getBalance(local_role_id);
     if (balance <= 0) {
       return;
     }
 
     MigrationDAO.insertRoleBankSliverAccount(target_conStr, target_role_id, balance);
   }
 
   private static void transferRoleBankGoldAccount(String target_conStr, int local_role_id, int target_role_id)
   {
     int balance = BankLogic.getBalance_gold(local_role_id);
     if (balance <= 0) {
       return;
     }
 
     MigrationDAO.insertRoleBankGoldAccount(target_conStr, target_role_id, balance);
   }
 
   private static void transferRoleHouse(String target_conStr, int local_role_id, int target_role_id)
   {
     HouseBean role_house = MigrationDAO.getRoleHouse(local_role_id);
     if (role_house != null)
       MigrationDAO.insertRoleHouse(target_conStr, target_role_id, 0, role_house);
   }
 
   private static void transferRoleCortegeList(String target_conStr, int local_role_id, int target_role_id)
   {
     ArrayList cortege_list = MigrationDAO.getRoleCortegeList(local_role_id);
     if (cortege_list == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.transferRoleCortegeList:MigrationDAO.getRoleAllCortege failed. role id = " + 
         local_role_id);
       return;
     }
 
     for (CortegeBean cortege : cortege_list) {
       int new_cid = MigrationDAO.insertRoleCortege(target_conStr, target_role_id, cortege);
       if (new_cid <= 0) {
         System.out.println("MIGRATION DEBUG:MigrationLogic.transferRoleCortegeList:MigrationDAO.insertRoleCortege failed. role id = " + 
           target_role_id + " cortege id = " + cortege.getId());
       }
       else
       {
         ArrayList skill_list = MigrationDAO.getCortegeSkill(cortege.getId());
         if (skill_list != null) {
           for (UserSkill cortegeSkill : skill_list) {
             MigrationDAO.insertCortegeSkill(target_conStr, new_cid, cortegeSkill);
           }
 
         }
 
         ArrayList cimelia_list = MigrationDAO.getCortegeBooks(cortege.getId());
         if (cimelia_list != null) {
           for (CortegeCimelia cimelia : cimelia_list) {
             MigrationDAO.insertCortegeCimelia(target_conStr, new_cid, cimelia);
           }
 
         }
 
         List transFormSkill_list = getCortegeTransformSkillList(cortege.getId());
         if (transFormSkill_list != null) {
           for (TransFormSkillBean skill : transFormSkill_list) {
             skill.setCortegeid(new_cid);
           }
 
           insertCortegeTransformSkillList(transFormSkill_list);
         }
 
         TalentBean talent = getCortegeTransformTalentList(cortege.getId());
         if (talent != null) {
           insertCortegeTransformTalen(new_cid, talent);
         }
 
         List arming_list = CortegeArmingLogic.getCortegeArmingList(cortege.getId());
         if (arming_list != null)
         {
           for (Arming_Bean arming : arming_list) {
             int xq_1 = arming.getXq_1();
             int xq_2 = arming.getXq_2();
             int xq_3 = arming.getXq_3();
             if (xq_1 > 0) {
               StoneBean stoneBean = ArmingDAO.getStoneBeanByID(xq_1);
               if (stoneBean != null) {
                 xq_1 = MigrationDAO.insertStone(target_conStr, stoneBean);
               }
             }
             if (xq_2 > 0) {
               StoneBean stoneBean = ArmingDAO.getStoneBeanByID(xq_2);
               if (stoneBean != null) {
                 xq_2 = MigrationDAO.insertStone(target_conStr, stoneBean);
               }
             }
             if (xq_3 > 0) {
               StoneBean stoneBean = ArmingDAO.getStoneBeanByID(xq_3);
               if (stoneBean != null) {
                 xq_3 = MigrationDAO.insertStone(target_conStr, stoneBean);
               }
             }
 
             int new_arming_id = MigrationDAO.insertArmingInfo(target_conStr, arming, xq_1, xq_2, xq_3);
             if (new_arming_id <= 0) {
               System.out.println("MIGRATION DEBUG:MigrationLogic.transferRoleCortegeList:MigrationDAO.insertArmingInfo failed.");
             }
             else
             {
               if (LockLogic.isLock(local_role_id, arming.getId(), 2)) {
                 MigrationDAO.insertLock(target_conStr, target_role_id, new_arming_id, 2);
               }
 
               arming.setId(new_arming_id);
               arming.setUser_id(new_cid);
             }
           }
           insertCortegeArmingList(arming_list);
         }
 
         HousePractice practice = getCortegeHousePractice(cortege.getId());
         if (practice != null) {
           practice.setUser_id(target_role_id);
           practice.setC_id(new_cid);
           insertCortegeHousePractice(practice);
         }
 
         if (LockLogic.isLock(local_role_id, cortege.getId(), 2))
           MigrationDAO.insertLock(target_conStr, target_role_id, new_cid, 2);
       }
     }
   }
 
   private static void transferTransformTQLog(String target_conStr, int local_role_id, int target_role_id)
   {
     List ttq_list = MigrationDAO.getTransformTQList(local_role_id);
     if (ttq_list.size() > 0)
       for (TransformTQBean ttq : ttq_list)
         try {
           MigrationDAO.insertUserTranformTQ(target_conStr, target_role_id, ttq);
         } catch (Exception e) {
           System.out.println("MIGRATION DEBUG:MigrationLogic.transferTransformTQLog insertUserTranformTQ failed. role id = " + local_role_id);
           e.printStackTrace();
         }
   }
 
   private static void transferRoleInnGoodList(String target_conStr, int local_role_id, int target_role_id)
   {
     ArrayList inn_goods_list = MigrationDAO.getRoleInnGoods(local_role_id);
     if (inn_goods_list == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.transferRoleInnGoodList:ArmingDAO.getRoleInnGoods failed. role id = " + local_role_id);
       return;
     }
 
     for (MyGoodsBean good : inn_goods_list)
       MigrationDAO.insertRoleInnGoods(target_conStr, target_role_id, good);
   }
 
   private static void transferRoleStoneList(String target_conStr, int local_role_id, int target_role_id)
   {
     ArrayList stone_list = ArmingDAO.getUserStoneList(local_role_id);
     if (stone_list == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.transferRoleStoneList:ArmingDAO.getUserStoneList failed. role id = " + local_role_id);
       return;
     }
 
     for (StoneBean stone : stone_list) {
       int new_stone_id = MigrationDAO.insertStone(target_conStr, stone);
       if (new_stone_id > 0)
         MigrationDAO.insertRoleStone(target_conStr, target_role_id, new_stone_id);
     }
   }
 
   private static void transferRoleHorseList(String target_conStr, int local_role_id, int target_role_id)
   {
     ArrayList horse_list = MigrationDAO.getRoleHorseList(local_role_id);
     if (horse_list == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.transferRoleHorseList:MigrationDAO.getRoleHorse failed. role id = " + local_role_id);
       return;
     }
 
     for (HorseBean bean : horse_list)
       MigrationDAO.insertRoleHorse(target_conStr, target_role_id, bean);
   }
 
   private static void transferRoleGoodList(String target_conStr, int local_role_id, int target_role_id)
   {
     ArrayList role_goods_list = MigrationDAO.getRoleGoods(local_role_id);
     if (role_goods_list == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.transferRoleGoodList:MigrationDAO.getUserGoods failed. role id = " + local_role_id);
       return;
     }
 
     for (MyGoodsBean good : role_goods_list)
       MigrationDAO.insertRoleGoods(target_conStr, target_role_id, good);
   }
 
   private static void transferRoleArmingList(String target_conStr, int local_role_id, int target_role_id)
   {
     ArrayList role_arming_list = MigrationDAO.getRoleArmingList(local_role_id);
     if (role_arming_list == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.transferRoleArmingList:MigrationDAO.getRoleArming failed. role id = " + local_role_id);
       return;
     }
 
     User_Arming_Profile_Bean local_profile = getRoleArmingProfile(SanGuoUtil.DB_NAME, local_role_id);
     if (local_profile != null) {
       User_Arming_Profile_Bean target_profile = getRoleArmingProfile(target_conStr, target_role_id);
       if (target_profile == null) {
         insertRoleArmingProfile(target_conStr, target_role_id);
       }
     }
 
     for (Arming_Bean bean : role_arming_list) {
       int xq_1 = bean.getXq_1();
       int xq_2 = bean.getXq_2();
       int xq_3 = bean.getXq_3();
       if (xq_1 > 0) {
         StoneBean stoneBean = ArmingDAO.getStoneBeanByID(xq_1);
         if (stoneBean != null) {
           xq_1 = MigrationDAO.insertStone(target_conStr, stoneBean);
         }
       }
       if (xq_2 > 0) {
         StoneBean stoneBean = ArmingDAO.getStoneBeanByID(xq_2);
         if (stoneBean != null) {
           xq_2 = MigrationDAO.insertStone(target_conStr, stoneBean);
         }
       }
       if (xq_3 > 0) {
         StoneBean stoneBean = ArmingDAO.getStoneBeanByID(xq_3);
         if (stoneBean != null) {
           xq_3 = MigrationDAO.insertStone(target_conStr, stoneBean);
         }
       }
 
       int id = MigrationDAO.insertArmingInfo(target_conStr, bean, xq_1, xq_2, xq_3);
       if (id <= 0) {
         System.out.println("MIGRATION DEBUG:MigrationLogic.transferRoleArmingList:MigrationDAO.insertArmingInfo failed.");
       }
       else
       {
         if (LockLogic.isLock(local_role_id, bean.getId(), 2)) {
           MigrationDAO.insertLock(target_conStr, target_role_id, id, 2);
         }
 
         if (local_profile != null) {
           if (local_profile.getHead() == bean.getId())
             updateRoleArmingProfileHead(target_role_id, id);
           else if (local_profile.getNeck() == bean.getId())
             updateRoleArmingProfileNeck(target_role_id, id);
           else if (local_profile.getLeft_hand() == bean.getId())
             updateRoleArmingProfileLeftHand(target_role_id, id);
           else if (local_profile.getRight_hand() == bean.getId())
             updateRoleArmingProfileRightHand(target_role_id, id);
           else if (local_profile.getBody() == bean.getId())
             updateRoleArmingProfileBody(target_role_id, id);
           else if (local_profile.getFoot() == bean.getId()) {
             updateRoleArmingProfileFoot(target_role_id, id);
           }
         }
 
         bean.setUser_id(target_role_id);
         bean.setId(id);
         MigrationDAO.insertRoleArming(target_conStr, bean);
       }
     }
   }
 
   private static void transferRoleSkillList(String target_conStr, int local_role_id, int target_role_id)
   {
     List user_skill_list = SkillDAO.getUserSkillAll(local_role_id);
     if (user_skill_list == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.transferRoleSkillList:SkillDAO.getUserSkillAll failed. role id = " + local_role_id);
       return;
     }
 
     for (UserSkill skill : user_skill_list)
       MigrationDAO.insertRoleSkill(target_conStr, target_role_id, skill);
   }
 
   private static void transferMateRelation()
   {
     System.out.println("MIGRATION INFO:tarnsfer mate begin.");
     MigrationRolePair mem_pair = null;
     MigrationRolePair creator_pair = null;
 
     List mate_list = getMateList();
     if (mate_list == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.transferMateRelation:getMateList failed.");
       return;
     }
 
     for (MigrationMate mate : mate_list) {
       creator_pair = getRolePair(mate.getCreator_id());
       if (creator_pair != null)
       {
         mate.setCreator_id(creator_pair.getTarget_role_id());
         int new_mateid = insertMate(mate);
 
         List mem_list = getMateMemList(mate.getId());
         if ((mem_list != null) && (mem_list.size() != 0))
         {
           for (MigrationMateMem mem : mem_list) {
             mem_pair = getRolePair(mem.getRole_id());
             if (mem_pair == null) {
               mem.setRole_id(0);
             }
             else
             {
               mem.setMate_id(new_mateid);
               mem.setRole_id(mem_pair.getTarget_role_id());
             }
           }
           insertMateMemList(mem_list);
         }
       }
     }
     System.out.println("MIGRATION INFO:tarnsfer mate completed.");
   }
 
   private static void transferFriendRelation()
   {
     System.out.println("MIGRATION INFO:tarnsfer friend relation begin.");
     Hashtable role_pair_list = getRolePairList();
     for (Enumeration e = role_pair_list.elements(); e.hasMoreElements(); ) {
       MigrationRolePair pair = (MigrationRolePair)e.nextElement();
       if (pair != null)
       {
         List tmp_list = getFriendRelationList(pair.getLocal_role_id());
         if ((tmp_list != null) && (tmp_list.size() != 0))
         {
           for (MigrationFriendRelation mfr : tmp_list) {
             MigrationRolePair friend_pair = getRolePair(mfr.getFriend_id());
             if (friend_pair == null) {
               mfr.setFriend_id(0);
             }
             else {
               mfr.setRole_id(pair.getTarget_role_id());
               mfr.setFriend_id(friend_pair.getTarget_role_id());
             }
           }
           insertFriendRelationList(tmp_list);
         }
       }
     }
     System.out.println("MIGRATION INFO:tarnsfer friend relation completed.");
   }
 
   private static void transferMarriageAndMr()
   {
     System.out.println("MIGRATION INFO:tarnsfer marriage relation begin.");
     UserRole role = new UserRole();
     MigrationRolePair spouse_pair = null;
     MigrationRolePair mr_pair = null;
 
     Hashtable role_pair_list = getRolePairList();
     for (Enumeration e = role_pair_list.elements(); e.hasMoreElements(); ) {
       MigrationRolePair pair = (MigrationRolePair)e.nextElement();
       role = User.loadUserRole(pair.getLocal_role_id());
       int spouse_target_id = 0; int mr_target_id = 0;
       if (role.getSpouse() != 0) {
         spouse_pair = getRolePair(role.getSpouse());
         if (spouse_pair != null) {
           spouse_target_id = spouse_pair.getTarget_role_id();
         }
       }
       if (role.getMr_t_rid() != 0) {
         mr_pair = getRolePair(role.getMr_t_rid());
         if (mr_pair != null) {
           mr_target_id = mr_pair.getTarget_role_id();
         }
       }
       if ((spouse_target_id != 0) || (mr_target_id != 0))
       {
         MigrationDAO.updateRoleSpouseMr(targetConStr, pair.getTarget_role_id(), spouse_target_id, mr_target_id);
       }
     }
     System.out.println("MIGRATION INFO:tarnsfer marriage relation completed.");
   }
 
   private static void transferTSRelation()
   {
     System.out.println("MIGRATION INFO:tarnsfer teacher_student relation begin.");
     MigrationRolePair student_pair = null;
     MigrationRolePair teacher_pair = null;
     List relation_list = new ArrayList();
 
     List tmp_list = getTSRelationList();
     if (tmp_list == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.transferTSRelation:getFriendRelationList failed.");
       return;
     }
 
     for (MigrationTSRelation relation : tmp_list) {
       student_pair = getRolePair(relation.getStudent_id());
       if (student_pair == null) {
         relation.setStudent_id(0);
       }
       else
       {
         teacher_pair = getRolePair(relation.getTeacher_id());
         if (teacher_pair == null) {
           relation.setTeacher_id(0);
         }
         else
         {
           relation.setStudent_id(student_pair.getTarget_role_id());
           relation.setTeacher_id(teacher_pair.getTarget_role_id());
           relation_list.add(relation);
         }
       }
     }
     insertTSRelationList(relation_list);
     System.out.println("MIGRATION INFO:tarnsfer teacher_student relation completed.");
   }
 
   private static void transferReligion()
   {
     int iRet = 0;
     MigrationRolePair pair = null;
     Religion_Bean remote_religion = null;
     List religion_mem_list = null;
 
     List religion_list = getReligionList();
     if (religion_list == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.transferReligion:getReligionList failed.");
       return;
     }
 
     for (Religion_Bean religion : religion_list) {
       remote_religion = getReligionByName(religion.getName());
       if (remote_religion != null) {
         religion.setName("*" + religion.getName());
       }
 
       pair = getRolePair(religion.getUser_id());
       if (pair != null) {
         religion.setUser_id(pair.getTarget_role_id());
       }
 
       iRet = insertReligion(religion);
       if (iRet == 0) {
         System.out.println("MIGRATION DEBUG:MigrationLogic.transferReligion:insertReligion failed.");
       }
       else
       {
         religion_mem_list = getReligionMemList(religion.getId());
         if (religion_mem_list == null) {
           System.out.println("MIGRATION DEBUG:MigrationLogic.transferReligion:getReligionMemList failed.");
         }
         else
         {
           for (MyReligion_Bean religion_mem : religion_mem_list) {
             pair = getRolePair(religion_mem.getUser_id());
             if (pair == null) {
               religion_mem.setUser_id(0);
             }
             else
             {
               religion_mem.setUser_id(pair.getTarget_role_id());
               religion_mem.setId(iRet);
             }
           }
           insertReligionMemList(religion_mem_list);
         }
       }
     }
     System.out.println("MIGRATION INFO:tarnsfer religion relation completed.");
   }
 
   private static void transferTrain()
   {
     MigrationRolePair pair = null;
 
     List train_rcd_list = getTrainRoleList();
     if (train_rcd_list == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.transferTrain:getTrainRoleList failed.");
       return;
     }
 
     for (TrainRcd tr : train_rcd_list) {
       pair = getRolePair(tr.getRole_id());
       if (pair != null)
         tr.setRole_id(pair.getTarget_role_id());
       else {
         tr.setRole_id(0);
       }
     }
 
     insertTrainingRoleList(train_rcd_list);
     System.out.println("MIGRATION INFO:tarnsfer training role list completed.");
   }
 
   private static void transferMercenary()
   {
     MigrationRolePair pair = null;
 
     List player_mercenary_list = getPlayerMercenaryList();
     if (player_mercenary_list == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.transferMercenary:getPlayerMercenaryList failed.");
       return;
     }
 
     for (PlayerMercenary pm : player_mercenary_list) {
       pair = getRolePair(pm.getRoleid());
       if (pair == null) {
         pm.setRoleid(0);
         System.out.println("MIGRATION DEBUG:MigrationLogic.transferMercenary:getRolePair failed.");
       }
       else {
         pm.setRoleid(pair.getTarget_role_id());
       }
     }
     insertPlayerMercenaryList(player_mercenary_list);
     System.out.println("MIGRATION INFO:tarnsfer player mercenary completed.");
   }
 
   private static void transferMission()
   {
     System.out.println("MIGRATION INFO:tarnsfer role mission list begin.");
     List player_mission_list = new ArrayList();
     Hashtable role_pair_list = getRolePairList();
     for (Enumeration e = role_pair_list.elements(); e.hasMoreElements(); ) {
       MigrationRolePair pair = (MigrationRolePair)e.nextElement();
       if (pair != null)
       {
         List p = MigrationDAO.getPlayerMissionList(pair.getLocal_role_id());
         if ((p != null) && (p.size() != 0))
         {
           for (UserMission u : p) {
             u.setId(pair.getTarget_role_id());
           }
 
           insertPlayerMissionList(p);
         }
       }
     }
     System.out.println("MIGRATION INFO:tarnsfer role mission list completed.");
   }
 
   private static void transferLockuser()
   {
     MigrationRolePair pair = null;
 
     List player_lockuser_list = getPlayerLockuserList();
     if (player_lockuser_list == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.transferMission:getPlayerLockuserList failed.");
       return;
     }
 
     for (LockRoleBean um : player_lockuser_list) {
       pair = getRolePair(um.getLockroleid());
       if (pair == null) {
         um.setLockroleid(0);
       }
       else
       {
         um.setLockroleid(pair.getTarget_role_id());
       }
     }
     insertPlayerLockuserList(player_lockuser_list);
     System.out.println("MIGRATION INFO:transferLockuser list completed.");
   }
 
   private static List<LockRoleBean> getPlayerLockuserList()
   {
     return MigrationDAO.getPlayerLockuserList();
   }
 
   private static void transferCommentary() {
     System.out.println("MIGRATION INFO:tarnsfer commentary list begin.");
     int commentary_id = 0;
     MigrationRolePair pair = null;
 
     List commentary_list = getCommentaryList();
     if (commentary_list == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.transferCommentary:getCommentaryList failed.");
       return;
     }
 
     for (Commentary commentary : commentary_list) {
       pair = getRolePair(commentary.getRole_id());
       if (pair == null) {
         System.out.println("MIGRATION DEBUG:MigrationLogic.transferCommentary:getRolePair failed.");
       }
       else
       {
         commentary.setRole_id(pair.getTarget_role_id());
         commentary_id = insertCommentary(commentary);
         if (commentary_id != 0)
         {
           List vote_list = getCommentaryVoteList(commentary.getId());
           if ((vote_list != null) && (vote_list.size() != 0))
           {
             for (CommentaryVote vote : vote_list) {
               pair = getRolePair(vote.getRole_id());
               if (pair == null) {
                 vote.setRole_id(0);
               }
               else
               {
                 vote.setRole_id(pair.getTarget_role_id());
                 vote.setCommentary_id(commentary_id);
               }
             }
             insertCommentaryVoteList(vote_list);
           }
         }
       }
     }
     System.out.println("MIGRATION INFO:tarnsfer commentary list completed.");
   }
 
   private static void transferPayLog()
   {
     System.out.println("MIGRATION INFO:tarnsfer pay log list begin.");
     Hashtable role_pair_list = getRolePairList();
     for (Enumeration e = role_pair_list.elements(); e.hasMoreElements(); ) {
       MigrationRolePair pair = (MigrationRolePair)e.nextElement();
       if (pair != null)
       {
         List pay_log_list = getPayLogList(pair.getLocal_role_id());
         if ((pay_log_list != null) && (pay_log_list.size() != 0))
         {
           for (PayDetail pay_log : pay_log_list) {
             pay_log.setUserid(pair.getTarget_role_id());
           }
           insertPayLogList(pay_log_list);
         }
       }
     }
     System.out.println("MIGRATION INFO:tarnsfer pay log list completed.");
   }
 
   private static void transferRoleHistory()
   {
     System.out.println("MIGRATION INFO:transferRoleHistorylist begin.");
     Hashtable role_pair_list = getRolePairList();
     for (Enumeration e = role_pair_list.elements(); e.hasMoreElements(); ) {
       MigrationRolePair pair = (MigrationRolePair)e.nextElement();
       if (pair != null)
       {
         List event_list = getRoleHistoryList(pair.getLocal_role_id());
         if ((event_list != null) && (event_list.size() != 0))
         {
           for (HistoryBean hb : event_list) {
             hb.setRole_id(pair.getTarget_role_id());
           }
           insertRoleHistoryList(event_list);
         }
       }
     }
     System.out.println("MIGRATION INFO:transferRoleHistorylist completed.");
   }
 
   private static void transferBuyGoldOrder()
   {
     MigrationRolePair pair = null;
 
     List order_list = getBuyGoldOrderList();
     if (order_list == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.transferSellGoldOrder:getBuyGoldOrderList failed.");
       return;
     }
 
     for (Order_Bean order : order_list) {
       pair = getRolePair(order.getUser_id());
       if (pair == null) {
         order.setUser_id(0);
         System.out.println("MIGRATION DEBUG:MigrationLogic.transferSellGoldOrder:getRolePair failed.");
       }
       else
       {
         order.setUser_id(pair.getTarget_role_id());
       }
     }
     insertBuyGoldOrderList(order_list);
     System.out.println("MIGRATION INFO:transfer buy gold order list completed.");
   }
 
   private static void transferSellGoldOrder()
   {
     MigrationRolePair pair = null;
 
     List order_list = getSellGoldOrderList();
     if (order_list == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.transferSellGoldOrder:getSellGoldOrderList failed.");
       return;
     }
 
     for (Order_Bean order : order_list) {
       pair = getRolePair(order.getUser_id());
       if (pair == null) {
         order.setUser_id(0);
         System.out.println("MIGRATION DEBUG:MigrationLogic.transferSellGoldOrder:getRolePair failed.");
       }
       else
       {
         order.setUser_id(pair.getTarget_role_id());
       }
     }
     insertSellGoldOrderList(order_list);
     System.out.println("MIGRATION INFO:transfer sell gold order list completed.");
   }
 
   private static void transferRoleTitle()
   {
     System.out.println("MIGRATION INFO:transferRoleTitle begin.");
     Hashtable role_pair_list = getRolePairList();
     for (Enumeration e = role_pair_list.elements(); e.hasMoreElements(); ) {
       MigrationRolePair pair = (MigrationRolePair)e.nextElement();
       if (pair != null)
       {
         List role_title_list = getRoleTitleList(pair.getLocal_role_id());
         if ((role_title_list != null) && (role_title_list.size() != 0))
         {
           for (TitleBean role_title : role_title_list) {
             role_title.setUser_id(pair.getTarget_role_id());
           }
           insertRoleTitleList(role_title_list);
         }
       }
     }
     System.out.println("MIGRATION INFO:transfer role title list completed.");
   }
 
   private static void transferRoleLoan()
   {
     System.out.println("MIGRATION INFO:transfer role loan list begin.");
     MigrationRolePair pair = null;
 
     List role_loan_list = getRoleLoanList();
     if (role_loan_list == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.transferRoleLoan:getRoleLoanList failed.");
       return;
     }
 
     for (LoanAccBean role_loan : role_loan_list) {
       pair = getRolePair(role_loan.getRole_id());
       if (pair == null) {
         role_loan.setRole_id(0);
         System.out.println("MIGRATION DEBUG:MigrationLogic.transferRoleLoan:getRolePair failed.");
       }
       else
       {
         role_loan.setRole_id(pair.getTarget_role_id());
       }
     }
     insertRoleLoanList(role_loan_list);
     System.out.println("MIGRATION INFO:transfer role loan list completed.");
   }
 
   private static void transferSMLList()
   {
     MigrationRolePair pair = null;
 
     List sml_list = getSMLList();
     if (sml_list == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.transferSMLList:getSMLList failed.");
       return;
     }
 
     for (SmlBean role_loan : sml_list) {
       pair = getRolePair(role_loan.getT_rid());
       if (pair == null) {
         role_loan.setT_rid(0);
         System.out.println("MIGRATION DEBUG:MigrationLogic.transferSMLList:getRolePair failed.");
       }
       else
       {
         role_loan.setT_rid(pair.getTarget_role_id());
       }
     }
     insertSMLList(sml_list);
     System.out.println("MIGRATION INFO:transfer sml list completed.");
   }
 
   private static void transferSMLLogList()
   {
     MigrationRolePair pair = null;
 
     List sml_log_list = getSMLLogList();
     if (sml_log_list == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.transferSMLLogList:getSMLLogList failed.");
       return;
     }
 
     for (SmlBean role_loan : sml_log_list) {
       pair = getRolePair(role_loan.getRid());
       if (pair == null) {
         role_loan.setRid(0);
         System.out.println("MIGRATION DEBUG:MigrationLogic.transferSMLLogList:getRolePair failed.");
       }
       else {
         role_loan.setRid(pair.getTarget_role_id());
 
         pair = getRolePair(role_loan.getT_rid());
         if (pair == null) {
           role_loan.setT_rid(0);
           System.out.println("MIGRATION DEBUG:MigrationLogic.transferSMLLogList:getRolePair failed.");
         }
         else {
           role_loan.setT_rid(pair.getTarget_role_id());
         }
       }
     }
     insertSMLLogList(sml_log_list);
     System.out.println("MIGRATION INFO:transfer sml log list completed.");
   }
 
   private static void transferSMLAddLogList()
   {
     MigrationRolePair pair = null;
 
     List sml_add_log_list = getSMLAddLogList();
     if (sml_add_log_list == null) {
       System.out.println("MIGRATION DEBUG:MigrationLogic.transferSMLLogList:getSMLAddLogList failed.");
       return;
     }
 
     for (SmlBean sml_add_log : sml_add_log_list) {
       pair = getRolePair(sml_add_log.getRid());
       if (pair == null) {
         sml_add_log.setRid(0);
         System.out.println("MIGRATION DEBUG:MigrationLogic.transferSMLLogList:getRolePair failed.");
       }
       else {
         sml_add_log.setRid(pair.getTarget_role_id());
       }
     }
     insertSMLAddLogList(sml_add_log_list);
     System.out.println("MIGRATION INFO:transfer sml add log list completed.");
   }
 
   private static void insertFriendRelationList(List<MigrationFriendRelation> relation_list)
   {
     MigrationDAO.insertFriendRelationList(targetConStr, relation_list);
   }
 
   private static List<MigrationFriendRelation> getFriendRelationList(int role_id)
   {
     String key = "friend_relation_list|" + role_id;
 
     List friend_relation_list = (List)PermanentCache.getInstance().getCacheObject(key);
     if (friend_relation_list == null) {
       friend_relation_list = MigrationDAO.getFriendRelationList(role_id);
       PermanentCache.getInstance().putCacheObject(key, friend_relation_list);
     }
 
     return friend_relation_list;
   }
 
   private static void insertTSRelationList(List<MigrationTSRelation> relation_list) {
     MigrationDAO.insertTSRelationList(targetConStr, relation_list);
   }
 
   private static List<MigrationTSRelation> getTSRelationList()
   {
     String key = "TS_relation_list";
 
     List TS_relation_list = (List)PermanentCache.getInstance().getCacheObject(key);
     if (TS_relation_list == null) {
       TS_relation_list = MigrationDAO.getTSRelationList();
       PermanentCache.getInstance().putCacheObject(key, TS_relation_list);
     }
 
     return TS_relation_list;
   }
 
   private static int insertReligion(Religion_Bean religion) {
     return MigrationDAO.insertReligion(targetConStr, religion);
   }
 
   private static List<Religion_Bean> getReligionList() {
     String key = "religion_list";
 
     List religion_list = (List)PermanentCache.getInstance().getCacheObject(key);
     if (religion_list == null) {
       religion_list = MigrationDAO.getReligionList();
       PermanentCache.getInstance().putCacheObject(key, religion_list);
     }
 
     return religion_list;
   }
 
   private static Religion_Bean getReligionByName(String religion_name) {
     return MigrationDAO.getReligionByName(targetConStr, religion_name);
   }
 
   private static void insertReligionMemList(List<MyReligion_Bean> religion_mem_list) {
     MigrationDAO.insertReligionMemList(targetConStr, religion_mem_list);
   }
 
   private static List<MyReligion_Bean> getReligionMemList(int religion_id)
   {
     return MigrationDAO.getReligionMemList(religion_id);
   }
 
   private static void insertRolePair(int local_role_id, int target_role_id) {
     MigrationDAO.insertRolePair(local_role_id, target_role_id);
   }
 
   private static MigrationRolePair getRolePair(int local_role_id)
   {
     Hashtable role_pair_list = getRolePairList();
     if (role_pair_list == null) {
       return null;
     }
     if (role_pair_list.containsKey(Integer.valueOf(local_role_id))) {
       return (MigrationRolePair)role_pair_list.get(Integer.valueOf(local_role_id));
     }
     return null;
   }
 
   private static Hashtable getRolePairList()
   {
     String key = "role_pair_list";
 
     Hashtable role_pair_list = (Hashtable)PermanentCache.getInstance().getCacheObject(key);
     if (role_pair_list == null) {
       role_pair_list = MigrationDAO.getRolePairList();
       PermanentCache.getInstance().putCacheObject(key, role_pair_list);
     }
 
     return role_pair_list;
   }
 
   private static int insertUserRole(String conStr, int user_id, UserRole role)
   {
     return MigrationDAO.insertUserRole(conStr, user_id, role);
   }
 
   private static int insertTrainingRoleList(List<TrainRcd> train_list) {
     return MigrationDAO.insertTrainingRoleList(targetConStr, train_list);
   }
 
   private static List<TrainRcd> getTrainRoleList() {
     String key = "train_rcd_list";
 
     List train_rcd_list = (List)PermanentCache.getInstance().getCacheObject(key);
     if (train_rcd_list == null) {
       train_rcd_list = MigrationDAO.getTrainingRoleList();
       PermanentCache.getInstance().putCacheObject(key, train_rcd_list);
     }
 
     return train_rcd_list;
   }
 
   private static int insertPlayerMercenaryList(List<PlayerMercenary> player_mercenary_list) {
     return MigrationDAO.insertPlayerMercenaryList(targetConStr, player_mercenary_list);
   }
 
   private static List<PlayerMercenary> getPlayerMercenaryList() {
     String key = "player_mercenary_list";
 
     List player_mercenary_list = (List)PermanentCache.getInstance().getCacheObject(key);
     if (player_mercenary_list == null) {
       player_mercenary_list = MigrationDAO.getPlayerMercenaryList();
       PermanentCache.getInstance().putCacheObject(key, player_mercenary_list);
     }
 
     return player_mercenary_list;
   }
 
   private static int insertPlayerMissionList(List<UserMission> player_mission_list) {
     return MigrationDAO.insertPlayerMissionList(targetConStr, player_mission_list);
   }
 
   private static int insertPlayerLockuserList(List<LockRoleBean> player_lockuser_list) {
     return MigrationDAO.insertPlayerLockuserList(targetConStr, player_lockuser_list);
   }
 
   private static List<UserMission> getPlayerMissionList() {
     String key = "player_mission_list";
 
     List player_mission_list = (List)PermanentCache.getInstance().getCacheObject(key);
     if (player_mission_list == null) {
       player_mission_list = MigrationDAO.getPlayerMissionList();
       PermanentCache.getInstance().putCacheObject(key, player_mission_list);
     }
 
     return player_mission_list;
   }
 
   public static void returnMailAttachment() {
     boolean bRet = false;
     ArrayList list = MigrationDAO.getMailAttachment();
 
     for (Attachment attach : list)
     {
       bRet = MailDAO.deleteMailAttachment(attach.getMailid(), attach.getThingtype(), attach.getThingid());
       if (!bRet) {
         System.out.println("MIGRATION DEBUG:MigtationLogic.returnAttachment:MailDAO.deleteMailAttachment failed.");
       }
       else
       {
         switch (attach.getThingtype())
         {
         case 0:
           if (attach.getNum() >= 0) {
             TempLogic.userAddMoney(attach.getF_uid(), attach.getNum(), 37, 0, 0);
           }
           break;
         case 1:
           Goods_Bean goods = Goods_Logic.getGoodsInfo(attach.getThingid());
           if (goods != null) {
             Goods_Logic.userAddGoods(attach.getF_uid(), attach.getThingid(), attach.getNum(), 83);
           }
           break;
         case 2:
           Arming_Bean arming = ArmingLogic.getArmingBeanByID(attach.getThingid(), 1000);
           if (arming != null) {
             ArmingLogic.updateArmingUser(1000, attach.getF_uid(), attach.getThingid(), arming.getType());
           }
           break;
         case 3:
           CortegeBean bean = CortegeLogic.getCortege(attach.getThingid());
           if (bean != null) {
             CortegeLogic.updateCortegeRoleID(1000, attach.getF_uid(), attach.getThingid());
           }
           break;
         case 5:
           StoneBean stonebean = ArmingLogic.getStoneBeanByID(attach.getThingid(), 1000);
           if (stonebean != null) {
             ArmingDAO.delUserStone(1000, attach.getThingid());
             ArmingDAO.userAddStone(attach.getF_uid(), attach.getThingid());
             ArmingLogic.clearUserStoneBufByUser(attach.getF_uid());
             ArmingLogic.clearUserStoneBufByUser(1000);
           }
           break;
         case 4:
         default:
           System.out.println("MIGRATION DEBUG:MigtationLogic.returnAttachment:invalid attachment type.");
         }
       }
     }
 
     System.out.println("MIGRATION INFO:return mail attchment to sender completed.");
   }
 
   private static void finish_pawn_bargain()
   {
     List bargain_list = MigrationDAO.getPawnBargainList();
     if (bargain_list == null) {
       return;
     }
 
     for (PawnBargain bargain : bargain_list) {
       PawnshopLogic.finish_pawn_bargain(bargain.getSell_user_id(), bargain.getBuy_user_id());
     }
 
     System.out.println("MIGRATION INFO:finish pawn bargain.");
   }
 
   private static void cancel_pawn_sell()
   {
     List list = MigrationDAO.getPawnList();
     if (list == null) {
       return;
     }
 
     for (PawnBean pawn : list) {
       PawnshopLogic.pawn_do_cancel(pawn.getRole_id());
     }
 
     System.out.println("MIGRATION INFO:return pawn goods to seller complete.");
   }
 
   private static boolean del_stall_all_things()
   {
     int iRet = 0;
     boolean bRet = true;
     List thing_list = MigrationDAO.getStallThingList();
     for (StallThingBean thing : thing_list) {
       iRet = Stall_Logic.delStallThings(thing.getRole_id(), thing.getPosition());
       if (iRet == 1)
       {
         iRet = Stall_Logic.add_user_things(thing.getRole_id(), thing);
         if (iRet != 1) {
           bRet = false;
         }
       }
     }
 
     System.out.println("MIGRATION INFO:return stall goods to seller complete.");
     return bRet;
   }
 
   private static int insertMate(MigrationMate mate) {
     return MigrationDAO.insertMate(targetConStr, mate);
   }
 
   private static List<MigrationMate> getMateList() {
     String key = "mate_list";
 
     List mate_list = (List)PermanentCache.getInstance().getCacheObject(key);
     if (mate_list == null) {
       mate_list = MigrationDAO.getMateList();
       PermanentCache.getInstance().putCacheObject(key, mate_list);
     }
 
     return mate_list;
   }
 
   private static void insertMateMemList(List<MigrationMateMem> mate_mem_list) {
     MigrationDAO.insertMateMemList(targetConStr, mate_mem_list);
   }
 
   private static List<MigrationMateMem> getMateMemList(int mate_id)
   {
     return MigrationDAO.getMateMemList(mate_id);
   }
 
   private static int insertCommentary(Commentary commentary) {
     return MigrationDAO.insertCommentary(targetConStr, commentary);
   }
 
   private static List<Commentary> getCommentaryList() {
     return MigrationDAO.getCommentaryList();
   }
 
   private static void insertCommentaryVoteList(List<CommentaryVote> vote_list) {
     MigrationDAO.insertCommentaryVoteList(targetConStr, vote_list);
   }
 
   private static List<CommentaryVote> getCommentaryVoteList(int commentary_id)
   {
     return MigrationDAO.getCommentaryVoteList(commentary_id);
   }
 
   private static void insertPayLogList(List<PayDetail> pay_log_list) {
     MigrationDAO.insertPayLogList(targetConStr, pay_log_list);
   }
 
   private static List<PayDetail> getPayLogList(int role_id)
   {
     return MigrationDAO.getPayLogList(role_id);
   }
 
   private static void insertCortegeArmingList(List<Arming_Bean> arming_list) {
     MigrationDAO.insertCortegeArmingList(targetConStr, arming_list);
   }
 
   private static void insertCortegeTransformSkillList(List<TransFormSkillBean> skill_list)
   {
     MigrationDAO.insertCortegeTransformSkillList(targetConStr, skill_list);
   }
 
   private static void insertCortegeTransformTalen(int cid, TalentBean talent)
   {
     MigrationDAO.insertCortegeTransformTalen(targetConStr, cid, talent);
   }
 
   private static List<TransFormSkillBean> getCortegeTransformSkillList(int cortege_id)
   {
     return MigrationDAO.getCortegeTransformSkillList(cortege_id);
   }
 
   private static TalentBean getCortegeTransformTalentList(int cortege_id) {
     return MigrationDAO.getCortegeTransformTalentList(cortege_id);
   }
 
   private static void insertRoleTransformSkillList(List<TransFormSkillBean> skill_list) {
     MigrationDAO.insertRoleTransformSkillList(targetConStr, skill_list);
   }
 
   private static List<TransFormSkillBean> getRoleTransformSkillList(int role_id)
   {
     return MigrationDAO.getRoleTransformSkillList(role_id);
   }
 
   private static void insertCortegeHousePractice(HousePractice practice) {
     MigrationDAO.insertCortegeHousePractice(targetConStr, practice);
   }
 
   private static HousePractice getCortegeHousePractice(int cortege_id)
   {
     return MigrationDAO.getCortegeHousePractice(cortege_id);
   }
 
   private static void insertRoleHousePractice(HousePractice practice) {
     MigrationDAO.insertRoleHousePractice(targetConStr, practice);
   }
 
   private static void insertRoleArmingSuit(Armingsuit suit)
   {
     MigrationDAO.insertRoleArmingSuit(targetConStr, suit);
   }
 
   private static void insertRoleYear(YearBean roleyear)
   {
     MigrationDAO.insertRoleYear(targetConStr, roleyear);
   }
 
   private static void insertRoleSHJ(SHJ_role_list roleshj)
   {
     MigrationDAO.insertRoleSHJ(targetConStr, roleshj);
   }
 
   private static void insertRoleSHJPrize(shj_prize roleshj)
   {
     MigrationDAO.insertRoleSHJPrize(targetConStr, roleshj);
   }
 
   private static ArrayList<Armingsuit> getRoleArmingSuitlist(int role_id)
   {
     return MigrationDAO.getRoleArmingSuitlist(role_id);
   }
 
   private static HousePractice getRoleHousePractice(int role_id) {
     return MigrationDAO.getRoleHousePractice(role_id);
   }
 
   private static VipRoleGold getRoleVIPGold(int role_id) {
     return MigrationDAO.getRoleVIPGold(role_id);
   }
 
   private static VipRoleLevel getRoleVIPlevel(int role_id) {
     return MigrationDAO.getRoleVIPlevel(role_id);
   }
 
   private static VipRoleBag getRoleVIPBag(int role_id) {
     return MigrationDAO.getRoleVIPBag(role_id);
   }
 
   private static VIPUserPrizeState getRoleVIPPrizeState(int role_id) {
     return MigrationDAO.getRoleVIPPrizeState(role_id);
   }
 
   private static ArrayList<VipRoleGetPrize> getRoleVIPGetPrize(int role_id) {
     return MigrationDAO.getRoleVIPGetPrize(role_id);
   }
 
   private static ArrayList<VipRoleGetCortege> getRoleVipGetCortege(int role_id) {
     return MigrationDAO.getRoleVipGetCortege(role_id);
   }
 
   private static YearBean getRolexiuxing(int role_id) {
     return MigrationDAO.getRolexiuxing(role_id);
   }
 
   private static ArrayList<SHJ_role_list> getRoleshanhaijing(int role_id) {
     return MigrationDAO.getRoleshanhaijing(role_id);
   }
 
   private static shj_prize getRoleshanhaijingPrize(int role_id) {
     return MigrationDAO.getRoleshanhaijingPrize(role_id);
   }
 
   private static void insertRoleHistoryList(List<HistoryBean> event_list) {
     MigrationDAO.insertRoleHistoryList(targetConStr, event_list);
   }
 
   private static List<HistoryBean> getRoleHistoryList(int role_id)
   {
     return MigrationDAO.getRoleHistoryList(role_id);
   }
 
   private static void insertBuyGoldOrderList(List<Order_Bean> event_list) {
     MigrationDAO.insertBuyGoldOrderList(targetConStr, event_list);
   }
 
   private static List<Order_Bean> getBuyGoldOrderList()
   {
     return MigrationDAO.getBuyGoldOrderList();
   }
 
   private static void insertRoleVIPGold(VipRoleGold vip) {
     MigrationDAO.insertRoleVIPGold(targetConStr, vip);
   }
 
   private static void insertRoleVIPLevel(VipRoleLevel vip)
   {
     MigrationDAO.insertRoleVIPLevel(targetConStr, vip);
   }
 
   private static void insertRoleVIPBag(VipRoleBag vip)
   {
     MigrationDAO.insertRoleVIPBag(targetConStr, vip);
   }
 
   private static void insertRoleVIPPrizeState(VIPUserPrizeState vip)
   {
     MigrationDAO.insertRoleVIPPrizeState(targetConStr, vip);
   }
 
   private static void insertRoleVIPGetPrize(VipRoleGetPrize vip)
   {
     MigrationDAO.insertRoleVIPGetPrize(targetConStr, vip);
   }
 
   private static void insertSellGoldOrderList(List<Order_Bean> event_list)
   {
     MigrationDAO.insertSellGoldOrderList(targetConStr, event_list);
   }
 
   private static List<Order_Bean> getSellGoldOrderList()
   {
     return MigrationDAO.getSellGoldOrderList();
   }
 
   private static void insertRoleTitleList(List<TitleBean> role_title_list) {
     MigrationDAO.insertRoleTitleList(targetConStr, role_title_list);
   }
 
   private static List<TitleBean> getRoleTitleList(int role_id)
   {
     return MigrationDAO.getRoleTitleList(role_id);
   }
 
   private static void insertRoleLoanList(List<LoanAccBean> role_loan_list) {
     MigrationDAO.insertRoleLoanList(targetConStr, role_loan_list);
   }
 
   private static List<LoanAccBean> getRoleLoanList()
   {
     return MigrationDAO.getRoleLoanList();
   }
 
   private static void insertSMLList(List<SmlBean> sml_list) {
     MigrationDAO.insertSMLList(targetConStr, sml_list);
   }
 
   private static List<SmlBean> getSMLList()
   {
     return MigrationDAO.getSMLList();
   }
 
   private static void insertSMLLogList(List<SmlBean> sml_log_list) {
     MigrationDAO.insertSMLLogList(targetConStr, sml_log_list);
   }
 
   private static List<SmlBean> getSMLLogList()
   {
     return MigrationDAO.getSMLLogList();
   }
 
   private static void insertSMLAddLogList(List<SmlBean> sml_add_log_list) {
     MigrationDAO.insertSMLLogList(targetConStr, sml_add_log_list);
   }
 
   private static List<SmlBean> getSMLAddLogList()
   {
     return MigrationDAO.getSMLAddLogList();
   }
 
   private static void insertRoleArmingProfile(String conStr, int role_id) {
     MigrationDAO.insertRoleArmingProfile(conStr, role_id);
   }
 
   private static void updateRoleArmingProfileHead(int role_id, int arming_id)
   {
     MigrationDAO.updateRoleArmingProfileHead(targetConStr, role_id, arming_id);
   }
 
   private static void updateRoleArmingProfileNeck(int role_id, int arming_id)
   {
     MigrationDAO.updateRoleArmingProfileNeck(targetConStr, role_id, arming_id);
   }
 
   private static void updateRoleArmingProfileLeftHand(int role_id, int arming_id)
   {
     MigrationDAO.updateRoleArmingProfileLeftHand(targetConStr, role_id, arming_id);
   }
 
   private static void updateRoleArmingProfileRightHand(int role_id, int arming_id)
   {
     MigrationDAO.updateRoleArmingProfileRightHand(targetConStr, role_id, arming_id);
   }
 
   private static void updateRoleArmingProfileBody(int role_id, int arming_id)
   {
     MigrationDAO.updateRoleArmingProfileBody(targetConStr, role_id, arming_id);
   }
 
   private static void updateRoleArmingProfileFoot(int role_id, int arming_id)
   {
     MigrationDAO.updateRoleArmingProfileFoot(targetConStr, role_id, arming_id);
   }
 
   private static User_Arming_Profile_Bean getRoleArmingProfile(String conStr, int role_id)
   {
     return MigrationDAO.getRoleArmingProfile(conStr, role_id);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.MigrationLogic
 * JD-Core Version:    0.6.2
 */