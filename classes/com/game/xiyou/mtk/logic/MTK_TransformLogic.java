 package com.game.xiyou.mtk.logic;
 
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.MateMemBean;
 import com.game.xiyou.bean.SkillBean;
 import com.game.xiyou.bean.TitleBean;
 import com.game.xiyou.bean.TransFormSkillBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.db.TitleDAO;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.MateLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SkillLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.TitleLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.mtk.db.MTK_TransformDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import com.mag8.cache.engine.PermanentCache;
 import java.util.ArrayList;
 
 public class MTK_TransformLogic
 {
   public static final float totalProficiency = 30000.0F;
 
   public static int getpoint(int skillid)
   {
     int totalpoint = 0;
     switch (skillid) {
     case 1:
       totalpoint = 10;
       break;
     case 15:
       totalpoint = 10;
       break;
     case 9:
       totalpoint = 5;
       break;
     case 10:
       totalpoint = 5;
       break;
     case 7:
       totalpoint = 10;
       break;
     case 5:
       totalpoint = 10;
       break;
     case 11:
       totalpoint = 10;
       break;
     case 12:
       totalpoint = 10;
       break;
     case 6:
       totalpoint = 10;
       break;
     case 16:
       totalpoint = 3;
       break;
     case 3:
       totalpoint = 10;
       break;
     case 8:
       totalpoint = 10;
       break;
     case 13:
       totalpoint = 10;
       break;
     case 14:
       totalpoint = 10;
       break;
     case 17:
       totalpoint = 2;
     case 2:
     case 4:
     }return totalpoint;
   }
 
   public static boolean insertRoleSkilltemp(int roleid, int oldroletype, int oldsex)
   {
     ArrayList list = MTK_TransformDAO.getUserSkill(roleid);
     ArrayList listtemp = new ArrayList();
     ArrayList listskill = getskilllist(oldroletype, oldsex);
 
     for (int i = 0; i < listskill.size(); i++) {
       int skillid = ((Integer)listskill.get(i)).intValue();
       boolean k = false;
       for (int j = 0; j < list.size(); j++) {
         TransFormSkillBean bean = (TransFormSkillBean)list.get(j);
         if (skillid == 6) {
           if (bean.getSkillid() == 6) {
             listtemp.add(bean);
             k = true;
             break;
           }
           if (bean.getSkillid() == 18) {
             listtemp.add(bean);
             k = true;
             break;
           }
         } else if (skillid == 7) {
           if (bean.getSkillid() == 7) {
             listtemp.add(bean);
             k = true;
             break;
           }
           if (bean.getSkillid() == 19) {
             listtemp.add(bean);
             k = true;
             break;
           }
         }
         else if (bean.getSkillid() == skillid) {
           listtemp.add(bean);
           k = true;
           break;
         }
 
       }
 
       if (!k) {
         TransFormSkillBean bean1 = new TransFormSkillBean();
         bean1.setSkillid(skillid);
         bean1.setSkillname(SkillLogic.getSkillInfo(skillid).getName());
         bean1.setProficiency(0);
         bean1.setEffecttype(0);
         listtemp.add(bean1);
       }
     }
 
     int totalpoint = 0;
     boolean n = false;
     for (int i = 0; i < listtemp.size(); i++) {
       TransFormSkillBean bean = (TransFormSkillBean)listtemp.get(i);
       totalpoint = getpoint(bean.getSkillid());
       if (bean.getEffecttype() > 0) {
         n = MTK_TransformDAO.insertRoleSkill(roleid, bean.getSkillid(), bean.getSkillname(), oldroletype, 30000, totalpoint);
       }
       else if (bean.getProficiency() >= 30000.0F) {
         n = MTK_TransformDAO.insertRoleSkill(roleid, bean.getSkillid(), bean.getSkillname(), oldroletype, bean.getProficiency(), totalpoint);
       } else {
         float usecount = bean.getProficiency();
         float total = 30000.0F;
         int point = (int)(usecount / total * totalpoint);
         n = MTK_TransformDAO.insertRoleSkill(roleid, bean.getSkillid(), bean.getSkillname(), oldroletype, bean.getProficiency(), point);
       }
 
     }
 
     return n;
   }
 
   public static TransFormSkillBean getTransformUserSkillByRoleidAndSkillid(int roleid, int skillid, int roletype) {
     TransFormSkillBean bean = null;
     String key = "getTransformUserSkillByRoleidAndSkillid |" + roleid + "|" + skillid + "|" + roletype;
     if ((bean = (TransFormSkillBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = MTK_TransformDAO.getSkillidinfoByRoleidAndSkillid(roleid, skillid, roletype);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static void clearUserSkill(int roleid, int skillid, int roletype)
   {
     String key = "getTransformUserSkillByRoleidAndSkillid |" + roleid + "|" + skillid + "|" + roletype;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static ArrayList<TransFormSkillBean> getTransformUserSkill(int roleid)
   {
     ArrayList list = null;
     String key = "getTransformUserSkill|" + roleid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = MTK_TransformDAO.getTransformUserSkill(roleid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void cleargetTransformUserSkill(int roleid)
   {
     String key = "getTransformUserSkill|" + roleid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
   public static ArrayList<TransFormSkillBean> get30000skill(int roleid) {
     ArrayList list = MTK_TransformDAO.getTransformUserSkill(roleid);
     ArrayList list30000 = new ArrayList();
     for (int i = 0; i < list.size(); i++) {
       if (((TransFormSkillBean)list.get(i)).getProficiency() >= 30000.0F) {
         list30000.add((TransFormSkillBean)list.get(i));
       }
     }
     return list30000;
   }
 
   public static ArrayList<TransFormSkillBean> getlessthan30000skill(int roleid) {
     ArrayList list = MTK_TransformDAO.getTransformUserSkill(roleid);
     ArrayList listlessthan30000 = new ArrayList();
     for (int i = 0; i < list.size(); i++) {
       if (((TransFormSkillBean)list.get(i)).getProficiency() < 30000.0F) {
         listlessthan30000.add((TransFormSkillBean)list.get(i));
       }
     }
     return listlessthan30000;
   }
 
   public static synchronized String updateUserSkill_proficiency(int roleid, int fromskillid, int toskillid, int proficiency, int point, int roletype) {
     UserSkill bean = SkillLogic.getUserSkillBySkillid(roleid, fromskillid);
     if (bean.getUseCount() < proficiency) {
       return "你拥有技能的熟练度不够此次转化的技能熟练度";
     }
     SkillLogic.increateUserSkillUseCount(roleid, fromskillid, -proficiency);
     MTK_TransformDAO.updateSkill_proficiency(roleid, toskillid, proficiency, point, roletype);
     clearUserSkill(roleid, toskillid, roletype);
     cleargetTransformUserSkill(roleid);
     SkillLogic.terminateSkillList(roleid);
     return "成功转化技能熟练度";
   }
 
   public static String getkangxingbyRoleid(int roleid, int skillid)
   {
     String str = "";
     TransFormSkillBean bean = getTransformUserSkillByRoleidAndSkillid(roleid, skillid, 0);
 
     switch (skillid) {
     case 1:
       str = bean.getProp_point() + "%的攻击力成长";
       break;
     case 15:
       str = bean.getProp_point() + "点抗物理性";
 
       break;
     case 9:
       str = bean.getProp_point() + "点抗玄击";
 
       break;
     case 10:
       str = bean.getProp_point() + "点抗玄击";
 
       break;
     case 5:
       str = bean.getProp_point() + "点抗定身";
 
       break;
     case 11:
       str = bean.getProp_point() + "点抗乱魂";
 
       break;
     case 12:
       str = bean.getProp_point() + "点抗封印";
 
       break;
     case 16:
       str = bean.getProp_point() + "点抗定身,抗封印,抗乱魂";
 
       break;
     case 3:
       str = bean.getProp_point() + "点抗飞砂";
 
       break;
     case 8:
       str = bean.getProp_point() + "点抗真火";
 
       break;
     case 13:
       str = bean.getProp_point() + "点抗雷霆";
 
       break;
     case 14:
       str = bean.getProp_point() + "点抗万毒";
 
       break;
     case 17:
       str = bean.getProp_point() + "点抗飞砂,抗真火,抗万毒,抗雷霆";
 
       break;
     case 7:
       str = bean.getProp_point() + "%的速度成长";
       break;
     case 6:
       str = bean.getProp_point() + "%的气血成长";
     case 2:
     case 4:
     }
     return str;
   }
 
   public static boolean insertCortegeSkill(int cortegeid, String cortegename, int oldroletype, int oldsex)
   {
     ArrayList list = SkillLogic.getCortegeAllSkill(cortegeid);
     ArrayList listtemp = new ArrayList();
     ArrayList listskill = getskilllist(oldroletype, oldsex);
     for (int i = 0; i < listskill.size(); i++) {
       int skillid = ((Integer)listskill.get(i)).intValue();
       boolean k = false;
       for (int j = 0; j < list.size(); j++) {
         UserSkill bean = (UserSkill)list.get(j);
         if (skillid == 6) {
           if (bean.getSkillid() == 6) {
             listtemp.add(bean);
             k = true;
             break;
           }
           if (bean.getSkillid() == 18) {
             listtemp.add(bean);
             k = true;
             break;
           }
         } else if (skillid == 7) {
           if (bean.getSkillid() == 7) {
             listtemp.add(bean);
             k = true;
             break;
           }
           if (bean.getSkillid() == 19) {
             listtemp.add(bean);
             k = true;
             break;
           }
         }
         else if (bean.getSkillid() == skillid) {
           listtemp.add(bean);
           k = true;
           break;
         }
       }
 
       if (!k) {
         UserSkill bean1 = new UserSkill();
         bean1.setSkillid(skillid);
         bean1.setName(SkillLogic.getSkillInfo(skillid).getName());
         bean1.setUseCount(0);
         listtemp.add(bean1);
       }
 
     }
 
     int totalpoint = 0;
     boolean r = false;
     for (int i = 0; i < listtemp.size(); i++) {
       UserSkill CortegeBean = (UserSkill)listtemp.get(i);
       if (CortegeBean != null) {
         totalpoint = getpoint(CortegeBean.getSkillid());
         if (CortegeBean.getEffecttype() > 0) {
           r = MTK_TransformDAO.InsertCortegeSkill(cortegeid, cortegename, CortegeBean.getSkillid(), CortegeBean.getName(), oldroletype, 30000, totalpoint);
         }
         else if (CortegeBean.getUseCount() >= 30000.0F) {
           r = MTK_TransformDAO.InsertCortegeSkill(cortegeid, cortegename, CortegeBean.getSkillid(), CortegeBean.getName(), oldroletype, CortegeBean.getUseCount(), totalpoint);
         } else {
           float usecount = CortegeBean.getUseCount();
           float total = 30000.0F;
           int point = (int)(usecount / total * totalpoint);
           r = MTK_TransformDAO.InsertCortegeSkill(cortegeid, cortegename, CortegeBean.getSkillid(), CortegeBean.getName(), oldroletype, CortegeBean.getUseCount(), point);
         }
       }
     }
 
     return r;
   }
 
   public static ArrayList<TransFormSkillBean> getTransformCortegeinfoByid(int Cortegeid)
   {
     ArrayList list = null;
     String key = "getTransformCortegeinfoByid |" + Cortegeid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = MTK_TransformDAO.getTransformCortegeinfoByid(Cortegeid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void cleargetTransformCortegeinfoByid(int Cortegeid)
   {
     String key = "getTransformCortegeinfoByid |" + Cortegeid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
   public static TransFormSkillBean getTransformCortegeSkillByCortegeidAndSkillid(int Cortegeid, int skillid, int roletype) {
     TransFormSkillBean bean = null;
     String key = "getTransformCortegeSkillByCortegeidAndSkillid |" + Cortegeid + "|" + skillid + "|" + roletype;
     if ((bean = (TransFormSkillBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = MTK_TransformDAO.getTransformCortegeSkillByCortegeidAndSkillid(Cortegeid, skillid, roletype);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static String getkangxingbyCortegeid(int Cortegeid, int skillid)
   {
     String str = "";
     TransFormSkillBean bean = getTransformCortegeSkillByCortegeidAndSkillid(Cortegeid, skillid, 1);
     if (bean != null)
     {
       switch (skillid) {
       case 1:
         str = bean.getProp_point() + "%的攻击力成长";
         break;
       case 15:
         str = bean.getProp_point() + "点抗物理";
         break;
       case 9:
         str = bean.getProp_point() + "点抗玄击";
         break;
       case 10:
         str = bean.getProp_point() + "点抗玄击";
         break;
       case 5:
         str = bean.getProp_point() + "点抗定身";
         break;
       case 11:
         str = bean.getProp_point() + "点抗乱魂";
         break;
       case 12:
         str = bean.getProp_point() + "点抗封印";
         break;
       case 16:
         str = bean.getProp_point() + "点抗定身,抗封印,抗乱魂";
         break;
       case 3:
         str = bean.getProp_point() + "点抗飞砂";
         break;
       case 8:
         str = bean.getProp_point() + "点抗真火";
         break;
       case 13:
         str = bean.getProp_point() + "点抗雷霆";
         break;
       case 14:
         str = bean.getProp_point() + "点抗万毒";
         break;
       case 17:
         str = bean.getProp_point() + "点抗飞砂,抗真火,抗万毒,抗雷霆";
         break;
       case 7:
         str = bean.getProp_point() + "%的速度成长";
         break;
       case 6:
         str = bean.getProp_point() + "%的气血成长";
       case 2:
       case 4:
       }
     }
     return str;
   }
 
   public static synchronized String updateCortegeSkill_proficiency(int fromcortegeid, int tocortegeid, int fromskillid, int toskillid, int proficiency, int point, int roletype)
   {
     TransFormSkillBean bean = MTK_TransformDAO.getCortegeSkillidinfoByCortegeidAndSkillid(fromcortegeid, fromskillid);
 
     if (bean.getProficiency() < proficiency) {
       return "你拥有技能的熟练度不够此次转化的技能熟练度";
     }
     SkillLogic.increateCortegeSkillUseCount(fromcortegeid, fromskillid, -proficiency);
     MTK_TransformDAO.update_CortegeSkill_proficiency(tocortegeid, toskillid, proficiency, point, roletype);
     clearCortegeSkill(tocortegeid, toskillid, roletype);
     cleargetTransformCortegeSkillbycortegeid(tocortegeid);
     cleargetTransformCortegeinfoByid(tocortegeid);
     return "成功转化技能熟练度";
   }
 
   public static void clearCortegeSkill(int Cortegeid, int skillid, int roletype)
   {
     String key = "getTransformCortegeSkillByCortegeidAndSkillid |" + Cortegeid + "|" + skillid + "|" + roletype;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static float getAp(int roleid, float maxap) {
     UserRole ur = TempLogic.getUserRoleBuf(roleid);
     if (ur != null)
     {
       if (ur.getRoletype() > 10) {
         ArrayList list = getTransformUserSkill(roleid);
         for (int i = 0; i < list.size(); i++) {
           TransFormSkillBean bean = (TransFormSkillBean)list.get(i);
 
           switch (bean.getSkillid()) {
           case 7:
             maxap += maxap * bean.getProp_point() / 100.0F;
           }
         }
       }
 
     }
 
     return maxap;
   }
 
   public static float getHp(int roleid, float maxHp) {
     UserRole ur = TempLogic.getUserRoleBuf(roleid);
     if (ur != null)
     {
       if (ur.getRoletype() > 10) {
         ArrayList list = getTransformUserSkill(roleid);
         for (int i = 0; i < list.size(); i++) {
           TransFormSkillBean bean = (TransFormSkillBean)list.get(i);
 
           switch (bean.getSkillid()) {
           case 6:
             maxHp += maxHp * bean.getProp_point() / 100.0F;
           }
         }
       }
 
     }
 
     return maxHp;
   }
 
   public static float getSp(int roleid, float maxSp)
   {
     UserRole ur = TempLogic.getUserRoleBuf(roleid);
     if ((ur != null) && 
       (ur.getRoletype() > 10)) {
       ArrayList list = getTransformUserSkill(roleid);
       for (int i = 0; i < list.size(); i++) {
         TransFormSkillBean bean = (TransFormSkillBean)list.get(i);
 
         switch (bean.getSkillid()) {
         case 7:
           maxSp += maxSp * bean.getProp_point() / 100.0F;
         }
       }
 
     }
 
     return maxSp;
   }
 
   public static int getCortegetypeByID(int cortegeid) {
     Integer cortegetype = null;
     String key = "getCortegetypeByID|" + cortegeid;
     if ((cortegetype = (Integer)PermanentCache.getInstance().getCacheObject(key)) == null) {
       cortegetype = Integer.valueOf(MTK_TransformDAO.getCortegeByID(cortegeid));
       PermanentCache.getInstance().putCacheObject(key, cortegetype);
     }
     return cortegetype.intValue();
   }
 
   public static ArrayList<TransFormSkillBean> getTransformCortegeSkillbycortegeid(int Cortegeid) {
     ArrayList list = null;
     String key = "getTransformCortegeSkillbycortegeid |" + Cortegeid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = MTK_TransformDAO.getTransformCortegeSkillbycortegeid(Cortegeid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void cleargetTransformCortegeSkillbycortegeid(int Cortegeid)
   {
     String key = "getTransformCortegeSkillbycortegeid |" + Cortegeid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static float getCortegeAp(int cortege_id, float maxAp)
   {
     return maxAp;
   }
   public static float getCortegeHp(int cortege_id, float maxHp) {
     int roletype = getCortegetypeByID(cortege_id);
     if (User.getTransformTimes(roletype) > 0) {
       ArrayList list = getTransformCortegeSkillbycortegeid(cortege_id);
       for (int i = 0; i < list.size(); i++) {
         if (((TransFormSkillBean)list.get(i)).getSkillid() == 6) {
           maxHp += maxHp * ((TransFormSkillBean)list.get(i)).getProp_point() / 100.0F;
         }
       }
     }
 
     return maxHp;
   }
   public static float getCortegeSp(int cortege_id, float maxSp) {
     int roletype = getCortegetypeByID(cortege_id);
     if (User.getTransformTimes(roletype) > 0) {
       ArrayList list = getTransformCortegeSkillbycortegeid(cortege_id);
       for (int i = 0; i < list.size(); i++) {
         if (((TransFormSkillBean)list.get(i)).getSkillid() == 7) {
           maxSp += maxSp * ((TransFormSkillBean)list.get(i)).getProp_point() / 100.0F;
         }
       }
     }
 
     return maxSp;
   }
 
   public static void send_msg(int roleid, String toname, int changeSex, String str)
   {
     MateMemBean bean = MateLogic.getMateMemBeanByUserID(roleid);
     if (bean != null) {
       ArrayList list = MateLogic.getMateMemList(bean.getMate_id());
       for (int i = 0; i < list.size(); i++) {
         MateMemBean aa = (MateMemBean)list.get(i);
         if (roleid != aa.getUser_id()) {
           String content = "您的结拜兄弟“" + toname + "”已经返老还童转职为" + str + ",快向他表示祝贺吧";
           ChatLogic.addSystemMessage(aa.getUser_id(), content);
         }
       }
     }
 
     int Spouse = User.loadUserRole(roleid).getSpouse();
 
     if (Spouse > 0) {
       UserRole ur = User.loadUserRole(Spouse);
       if ((ur != null) && (ur.getSex() != changeSex))
       {
         ChatLogic.addPrivateChat(1000, "系统", Spouse, "", "您的配偶“" + toname + "”已经返老还童转职为" + str);
       }
     }
   }
 
   public static void setRoleTitle(int roleid, int changeType)
   {
     RoleLogic.terminateCachegetRoleType(roleid);
     int catalog_id = 1;
     int title_id = 0;
     ArrayList list = TitleDAO.getUserTitleList(roleid);
     for (int i = 0; i < list.size(); i++)
     {
       TitleBean bean = (TitleBean)list.get(i);
       catalog_id = bean.getTitlecatalog();
       if ((catalog_id == 1) || (catalog_id == 2) || (catalog_id == 3)) {
         title_id = bean.getId();
         TitleLogic.deleteUserTitle(roleid, title_id);
       }
     }
   }
 
   public static void setCortegeRest(int roleid)
   {
     ArrayList list = CortegeLogic.getPlayerAllCortege(roleid);
     for (CortegeBean bean : list)
       if (bean.getPos() == 3)
         CortegeLogic.setCortegeRest(bean.getId(), roleid);
   }
 
   public static ArrayList<Integer> getskilllist(int roletye, int sex)
   {
     ArrayList list = new ArrayList();
     if (roletye % 10 == 1) {
       list.add(0, Integer.valueOf(1));
       list.add(1, Integer.valueOf(7));
       list.add(2, Integer.valueOf(15));
       if (sex == 1)
         list.add(3, Integer.valueOf(10));
       else
         list.add(3, Integer.valueOf(9));
     }
     else if (roletye % 10 == 2) {
       list.add(0, Integer.valueOf(5));
       list.add(1, Integer.valueOf(6));
       list.add(2, Integer.valueOf(16));
       if (sex == 1)
         list.add(3, Integer.valueOf(11));
       else
         list.add(3, Integer.valueOf(12));
     }
     else if (roletye % 10 == 3) {
       list.add(0, Integer.valueOf(3));
       list.add(1, Integer.valueOf(8));
       list.add(2, Integer.valueOf(17));
       if (sex == 1)
         list.add(3, Integer.valueOf(13));
       else {
         list.add(3, Integer.valueOf(14));
       }
     }
     return list;
   }
 
   public static String getskillnamebyskillid(int skillid)
   {
     String str = "";
     switch (skillid) {
     case 1:
       str = "抗舍生";
       break;
     case 15:
       str = "抗物理";
       break;
     case 9:
     case 10:
       str = "抗玄击";
       break;
     case 19:
       str = "攻击力";
       break;
     case 7:
       str = "速度";
       break;
     case 5:
       str = "抗定身";
       break;
     case 11:
       str = "抗乱魂";
       break;
     case 12:
       str = "抗封印";
       break;
     case 6:
       str = "气血";
       break;
     case 16:
       str = "抗定乱封";
       break;
     case 3:
       str = "抗飞砂";
       break;
     case 8:
       str = "抗真火";
       break;
     case 13:
       str = "抗雷霆";
       break;
     case 14:
       str = "抗万毒";
       break;
     case 17:
       str = "抗风火毒雷";
     case 2:
     case 4:
     case 18: } return str;
   }
 
   public static synchronized String updateCortegeSkill_ByRoleSkill(int roleid, int fromskillid, int tocortegeid, int toskillid, int proficiency, int point, int roletype)
   {
     UserSkill bean = SkillLogic.getUserSkillBySkillid(roleid, fromskillid);
     if (bean.getUseCount() < proficiency) {
       return "你拥有技能的熟练度不够此次转化的技能熟练度";
     }
     SkillLogic.increateUserSkillUseCount(roleid, fromskillid, -proficiency);
     MTK_TransformDAO.update_CortegeSkill_proficiency(tocortegeid, toskillid, proficiency, point, roletype);
     clearCortegeSkill(tocortegeid, toskillid, roletype);
     cleargetTransformCortegeSkillbycortegeid(tocortegeid);
     cleargetTransformCortegeinfoByid(tocortegeid);
     SkillLogic.terminateSkillList(roleid);
     return "成功转化技能熟练度";
   }
 
   public static synchronized String UpdateRoleSkillProByCidSkill(int fromcortegeid, int toroleid, int fromskillid, int toskillid, int proficiency, int point, int roletype)
   {
     TransFormSkillBean bean = MTK_TransformDAO.getCortegeSkillidinfoByCortegeidAndSkillid(fromcortegeid, fromskillid);
 
     if (bean.getProficiency() < proficiency) {
       return "你拥有技能的熟练度不够此次转化的技能熟练度";
     }
 
     SkillLogic.increateCortegeSkillUseCount(fromcortegeid, fromskillid, -proficiency);
 
     MTK_TransformDAO.updateSkill_proficiency(toroleid, toskillid, proficiency, point, roletype);
 
     clearUserSkill(toroleid, toskillid, roletype);
 
     cleargetTransformUserSkill(toroleid);
     SkillLogic.terminateSkillList(toroleid);
     return "成功转化技能熟练度";
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.mtk.logic.MTK_TransformLogic
 * JD-Core Version:    0.6.2
 */