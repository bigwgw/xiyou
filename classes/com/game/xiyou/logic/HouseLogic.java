 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.db.HouseDAO;
 import com.game.xiyou.db.RoleDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 import java.util.Date;
 
 public class HouseLogic
 {
   public static final int JN_BOOK_ID = 131;
   public static final int MJ_BOOK_ID = 147;
   public static boolean Has_Barrack_XL_BJ = false;
   public static boolean Has_Barrack_XL_ZM_BJ = false;
 
   public static boolean Has_JNBOOK_DUB = false;
   public static boolean Has_XFBOOK_DUB = false;
 
   public static int do_skill_close_xl(int user_id, int lvl, int count, int gold, int house_lvl, int need_time)
   {
     int r = 0;
     int l_time = getUser_Skill_XL_Time(user_id);
     if (l_time > -1) return -l_time;
 
     r = HouseDAO.do_skill_close_xl(user_id, lvl, count, house_lvl, need_time);
 
     if (r == 1)
     {
       TempLogic.userAddGold(user_id, -count * gold, 20, lvl, count);
     }
 
     return r;
   }
 
   public static void check_skill_task()
   {
     HouseDAO.check_skill_task();
   }
 
   public static int getUser_Skill_XL_Time(int user_id)
   {
     int r = HouseDAO.getUserSkillXL_Last_time(user_id);
 
     return r;
   }
 
   public static int do_use_JNBook(String sid, int user_id, int gid, int cid, int skill_id, int count)
   {
     int add = -7;
 
     UserRole ur = User.getUserManagerCache(sid).getUserRole();
 
     int xg = 100;
     Date now_date = new Date();
     if ((Has_JNBOOK_DUB) || (FunctionSettingLogic.getHDStateFromMaster(119)))
     {
       xg = 200;
     }
 
     if (cid == -9)
     {
       UserSkill ucs = SkillLogic.getUserSkillBySkillid(user_id, skill_id);
 
       if (ucs.getEffecttype() == 0)
       {
         if (ucs.getGrade() * 6000 > ucs.getUseCount())
         {
           add = ucs.getGrade() * 6000 - ucs.getUseCount();
           if (add > xg * count) {
             add = xg * count;
           } else {
             count = add / xg;
             if (add > xg * count) {
               count++;
             }
           }
           if (Goods_Logic.userAddGoods(user_id, gid, -count, 2) == 1) {
             SkillLogic.increateUserSkillUseCount(user_id, skill_id, add);
 
             if ((ur != null) && (ur.getMr_t_rid() > 0))
             {
               switch (ucs.getGrade())
               {
               case 1:
                 SchoolLogic.add_MR_T_SML_s1(ur, add);
                 break;
               case 2:
                 SchoolLogic.add_MR_T_SML_s2(ur, add);
                 break;
               case 3:
                 SchoolLogic.add_MR_T_SML_s3(ur, add);
                 break;
               case 4:
                 SchoolLogic.add_MR_T_SML_s4(ur, add);
                 break;
               case 5:
                 SchoolLogic.add_MR_T_SML_s5(ur, add);
               default:
                 break;
               }
             }
           } else { return -9; }
 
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
           if (add > xg * count) {
             add = xg * count;
           } else {
             count = add / xg;
             if (add > xg * count) {
               count++;
             }
           }
           if (Goods_Logic.userAddGoods(user_id, gid, -count, 2) == 1) {
             SkillLogic.increateUserSkillUseCount(user_id, skill_id, add);
 
             if ((ur != null) && (ur.getMr_t_rid() > 0))
             {
               switch (ucs.getGrade())
               {
               case 1:
                 SchoolLogic.add_MR_T_SML_s1(ur, add);
                 break;
               case 2:
                 SchoolLogic.add_MR_T_SML_s2(ur, add);
                 break;
               case 3:
                 SchoolLogic.add_MR_T_SML_s3(ur, add);
                 break;
               case 4:
                 SchoolLogic.add_MR_T_SML_s4(ur, add);
                 break;
               case 5:
                 SchoolLogic.add_MR_T_SML_s5(ur, add);
               default:
                 break;
               }
             }
           } else { return -9; }
 
         }
         else
         {
           return -7;
         }
       }
 
     }
     else
     {
       CortegeBean cortege = CortegeLogic.getCortege(cid);
       if (cortege.getSort() == 4)
         xg = SanGuoUtil.floatToint(xg * 1.5F);
       else if (cortege.getSort() == 5) {
         xg *= 2;
       }
       UserSkill ucs = SkillLogic.getCortegeSkillBySkillid(cid, skill_id);
       if (ucs.getEffecttype() == 0)
       {
         if (ucs.getGrade() * 6000 > ucs.getUseCount())
         {
           add = ucs.getGrade() * 6000 - ucs.getUseCount();
           if (add > xg * count) {
             add = xg * count;
           } else {
             count = add / xg;
             if (add > xg * count) {
               count++;
             }
           }
           if (Goods_Logic.userAddGoods(user_id, gid, -count, 2) == 1) {
             SkillLogic.increateCortegeSkillUseCount(cid, skill_id, add);
             SkillLogic.terminateCortegeSkillL(cid);
           } else {
             return -9;
           }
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
           if (add > xg * count) {
             add = xg * count;
           } else {
             count = add / xg;
             if (add > xg * count) {
               count++;
             }
           }
           if (Goods_Logic.userAddGoods(user_id, gid, -count, 2) == 1) {
             SkillLogic.increateCortegeSkillUseCount(cid, skill_id, add);
             SkillLogic.terminateCortegeSkillL(cid);
           } else {
             return -9;
           }
         }
         else
         {
           return -7;
         }
       }
     }
     return add;
   }
 
   public static int do_ywt_close_xl(int user_id, int lvl, int count, int gold, int house_lvl, int need_time, CortegeBean cb)
   {
     int r = 0;
     int l_time = getUser_ywt_XL_Time(user_id);
     if (l_time > -1) return -l_time;
 
     int ywt_lvl = house_lvl - 2;
 
     if ((lvl == 1) && ((ywt_lvl < 1) || (cb.getSort() > 4))) return 5;
     if ((lvl == 2) && ((ywt_lvl < 2) || (cb.getSort() > 3))) return 5;
     if ((lvl == 3) && ((ywt_lvl < 3) || (cb.getSort() > 3))) return 5;
 
     HouseDAO.update_FJ_state(cb.getId());
 
     r = HouseDAO.do_ywt_close_xl(user_id, lvl, count, house_lvl, need_time, cb.getId());
 
     if (r == 1)
     {
       TempLogic.userAddGold(user_id, -count * gold, 22, 0, 0);
     }
 
     return r;
   }
 
   public static void check_ywt_task()
   {
     HouseDAO.check_ywt_task();
   }
 
   public static int getUser_ywt_XL_Time(int user_id)
   {
     int r = HouseDAO.getUserYWTXL_Last_time(user_id);
 
     return r;
   }
 
   public static int getUserYWTXL_cortegeid(int user_id)
   {
     int r = HouseDAO.getUserYWTXL_cortegeid(user_id);
 
     return r;
   }
 
   public static synchronized int do_barrack_xl(int user_id, int lvl, int hor, int gold, String sid)
   {
     int r = 0;
     int l_time = getUser_Barrack_XL_Time(user_id);
     if (l_time > -1) return -l_time;
     if (hasUserBarrackXL_TODAY(user_id)) return 7;
 
     UserRole ur = User.getUserManagerCache(sid).getUserRole();
     if ((ur == null) || (ur.getSinew() < hor * 20))
     {
       return 5;
     }
 
     r = HouseDAO.do_barrack_xl(user_id, lvl, hor);
 
     if (r == 1)
     {
       ur.setSinew(ur.getSinew() - hor * 20);
       RoleDAO.do_add_sinew(user_id, -hor * 20);
 
       TempLogic.userAddGold(user_id, -gold, 25, lvl, hor);
 
       clearXLUserList();
     }
 
     return r;
   }
 
   public static synchronized int do_barrack_xl2(int user_id, int lvl, String sid)
   {
     int r = 0;
     int l_time = getUser_Barrack_XL_Time(user_id);
     if (l_time > -1) return -l_time;
     if (hasUserBarrackXL_TODAY(user_id)) return 7;
 
     r = HouseDAO.do_barrack_xl(user_id, lvl, 1);
 
     if (r == 1)
     {
       Goods_Logic.userAddGoods(user_id, 384, -1, 2);
 
       clearXLUserList();
     }
 
     return r;
   }
 
   public static void check_Barrack_task()
   {
     HouseDAO.check_Barrack_task();
   }
 
   public static int can_Barrack_XL(int user_id)
   {
     int r = 1;
     int l_time = getUser_Barrack_XL_Time(user_id);
     if (l_time > -1) return -l_time;
     if (hasUserBarrackXL_TODAY(user_id)) return 7;
 
     return 1;
   }
 
   public static int getUser_Barrack_XL_Time(int user_id)
   {
     int r = HouseDAO.getUserBarrackXL_Last_time(user_id);
 
     return r;
   }
 
   public static boolean hasUserBarrackXL_TODAY(int user_id)
   {
     boolean r = HouseDAO.hasUserBarrackXL_TODAY(user_id);
 
     return r;
   }
 
   public static ArrayList<UserRole> getXLUserList()
   {
     ArrayList list = null;
     String key = "SGgetXLUserList";
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = HouseDAO.getXLUserList();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<UserRole> getXL_End_UserList()
   {
     ArrayList list = null;
     String key = "SGgetXL_End_UserList";
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = HouseDAO.getXL_end_UserList();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void clearXLUserList()
   {
     String key = "";
     key = "SGgetXLUserList";
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetXL_End_UserList";
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int getGQ60_UseXFBookCount(int c_id)
   {
     Integer count = null;
     String key = "SGgetGQ60_UseXFBookCount|" + c_id;
     if ((count = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       count = HouseDAO.getGQ60_UseXFBookCount(c_id);
       FluctuantCache.getInstance().putCacheObject(key, count);
     }
     return count.intValue();
   }
 
   public static void addUseXFBookCount(int c_id, int count)
   {
     for (int i = 0; i < count; i++) {
       HouseDAO.addUseXFBookCount(c_id);
     }
     clearGQ60_UseXFBookCount(c_id);
   }
 
   public static void clearGQ60_UseXFBookCount(int c_id)
   {
     String key = "";
     key = "SGgetGQ60_UseXFBookCount|" + c_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.HouseLogic
 * JD-Core Version:    0.6.2
 */