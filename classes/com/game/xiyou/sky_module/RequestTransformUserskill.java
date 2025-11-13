 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.SkillBean;
 import com.game.xiyou.bean.TransFormSkillBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.LockLogic;
 import com.game.xiyou.logic.SkillLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.db.MTK_TransformDAO;
 import com.game.xiyou.mtk.logic.MTK_TransformLogic;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class RequestTransformUserskill
 {
   public static int send_transformskill_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int act = req.getP1();
     int cortegeid = req.getP2();
     int skillid = req.getP3();
     int roletype = req.getP5();
 
     boolean flag = true;
 
     gpPack.setPage_id(4534);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("抗性修补");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (act == 2) {
       if (cortegeid > 0) {
         CortegeBean bean = CortegeLogic.getCortegeByID(cortegeid);
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("您选择给" + bean.getName() + "修补" + 
           MTK_TransformLogic.getskillnamebyskillid(skillid) + 
           "能力");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("您选择给" + 
           User.loadUserRole(ses.getRoleid()).getName() + "修补" + 
           MTK_TransformLogic.getskillnamebyskillid(skillid) + 
           "能力");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您可选择兑换的技能熟练为:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       ArrayList userSkill = SkillLogic.getRoleSkillAll(ses
         .getRoleid());
       int count = 0;
       for (int j = 0; j < userSkill.size(); j++) {
         UserSkill UserSkillbean = (UserSkill)userSkill.get(j);
         if (((UserSkillbean.getGrade() >= 5) && 
           (UserSkillbean
           .getUseCount() > 24000)) || (
           (UserSkillbean.getEffecttype() > 0) && 
           (UserSkillbean
           .getUseCount() > 0))) {
           count++;
         }
       }
 
       ArrayList CortegeSkilllist = 
         MTK_TransformDAO.getCortegeALLSkillByRoleid(ses.getRoleid());
       for (int j = 0; j < CortegeSkilllist.size(); j++) {
         TransFormSkillBean CortegeSkill = (TransFormSkillBean)CortegeSkilllist.get(j);
         if (((CortegeSkill.getLvl() >= 5) && 
           (CortegeSkill
           .getProficiency() > 24000)) || (
           (CortegeSkill.getEffecttype() > 0) && 
           (CortegeSkill
           .getProficiency() > 0))) {
           count++;
         }
       }
 
       if (count > 0)
       {
         for (int j = 0; j < userSkill.size(); j++)
         {
           UserSkill UserSkillbean = (UserSkill)userSkill.get(j);
 
           if (((UserSkillbean.getGrade() >= 5) && 
             (UserSkillbean
             .getUseCount() > 24000)) || (
             (UserSkillbean.getEffecttype() > 0) && 
             (UserSkillbean
             .getUseCount() > 0))) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             if ((UserSkillbean.getEffecttype() > 0) && 
               (UserSkillbean.getUseCount() > 0))
               gpibean.setContent(User.loadUserRole(
                 ses.getRoleid()).getName() + 
                 UserSkillbean.getName() + 
                 "-" + 
                 UserSkillbean.getUseCount());
             else if ((UserSkillbean.getGrade() >= 5) && 
               (UserSkillbean.getUseCount() > 24000)) {
               gpibean.setContent(User.loadUserRole(
                 ses.getRoleid()).getName() + 
                 UserSkillbean.getName() + 
                 "-" + (
                 UserSkillbean.getUseCount() - 24000));
             }
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("       ");
             gpibean.setIs_NewLine(2);
             gpPack.list.add(gpibean);
 
             if (cortegeid > 0)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(57);
               gpibean.setAct_id(4537);
               gpibean.setContent("兑");
               gpibean.setP1(0);
               gpibean.setP2(UserSkillbean.getSkillid());
               gpibean.setP3(cortegeid);
               gpibean.setP4(skillid);
               gpibean.setP5(roletype);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
             else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(57);
               gpibean.setAct_id(4535);
               gpibean.setContent("兑");
               gpibean.setP1(UserSkillbean.getSkillid());
               gpibean.setP2(0);
               gpibean.setP3(skillid);
               gpibean.setP5(roletype);
 
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
 
           }
 
         }
 
         for (int j = 0; j < CortegeSkilllist.size(); j++)
         {
           TransFormSkillBean CortegeSkill = (TransFormSkillBean)CortegeSkilllist.get(j);
 
           if (((CortegeSkill.getLvl() >= 5) && 
             (CortegeSkill
             .getProficiency() > 24000)) || (
             (CortegeSkill.getEffecttype() > 0) && 
             (CortegeSkill
             .getProficiency() > 0))) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             if ((CortegeSkill.getEffecttype() > 0) && 
               (CortegeSkill.getProficiency() > 0))
               gpibean.setContent(CortegeSkill.getCortegename() + 
                 CortegeSkill.getSkillname() + "-" + 
                 CortegeSkill.getProficiency());
             else if ((CortegeSkill.getLvl() >= 5) && 
               (CortegeSkill.getProficiency() > 24000)) {
               gpibean.setContent(CortegeSkill.getCortegename() + 
                 CortegeSkill.getSkillname() + "-" + (
                 CortegeSkill.getProficiency() - 24000));
             }
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("       ");
             gpibean.setIs_NewLine(2);
             gpPack.list.add(gpibean);
 
             if (cortegeid > 0)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(57);
               gpibean.setAct_id(4537);
               gpibean.setContent("兑");
               gpibean.setP1(CortegeSkill.getCortegeid());
               gpibean.setP2(CortegeSkill.getSkillid());
               gpibean.setP3(cortegeid);
               gpibean.setP4(skillid);
               gpibean.setP5(roletype);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(57);
               gpibean.setAct_id(4535);
               gpibean.setContent("兑");
               gpibean.setP1(CortegeSkill.getSkillid());
               gpibean.setP2(CortegeSkill.getCortegeid());
               gpibean.setP3(skillid);
               gpibean.setP5(roletype);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
           }
         }
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("暂无可用来兑换的技能");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpPack.setRtn_act_id(4534);
 
       gpPack.setRtn_p1(1);
       gpPack.setRtn_p2(cortegeid);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
     }
     else if (act == 1) {
       if (cortegeid > 0) {
         if (LockLogic.isLock(ses.getRoleid(), cortegeid, 2)) {
           RequestProcess.sendMsgBox(rps, "您的副将已经上锁，需解锁以后才可执行此操作");
           return 1;
         }
 
         ArrayList list = MTK_TransformLogic.getTransformCortegeinfoByid(cortegeid);
 
         if (list.size() > 0) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("请选择要给" + ((TransFormSkillBean)list.get(0)).getCortegename() + 
             "修复的抗性或属性加成!");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("转职抗性修补：");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
           for (int i = 0; i < list.size(); i++)
           {
             TransFormSkillBean bean = (TransFormSkillBean)list.get(i);
             if (bean.getRoletype() <= 10)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(bean.getSkillname());
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(MTK_TransformLogic.getskillnamebyskillid(bean.getSkillid()));
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               if ((bean.getSkillid() == 16) || (bean.getSkillid() == 17))
                 gpibean.setContent("+" + bean.getProp_point() + 
                   "点");
               else {
                 gpibean.setContent("+" + bean.getProp_point() + 
                   "%");
               }
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
 
               if (bean.getProp_point() < 
                 MTK_TransformLogic.getpoint(bean.getSkillid()))
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(57);
                 gpibean.setAct_id(4534);
                 gpibean.setContent("修补");
                 gpibean.setP1(2);
                 gpibean.setP2(cortegeid);
                 gpibean.setP3(bean.getSkillid());
                 gpibean.setP5(bean.getRoletype());
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
 
             }
 
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           if (SanGuoUtil.CAN_ZZ_ROLE)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("二转抗性修补：");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
             for (int i = 0; i < list.size(); i++)
             {
               TransFormSkillBean bean = (TransFormSkillBean)list.get(i);
               if (bean.getRoletype() >= 10)
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent(bean.getSkillname());
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent(MTK_TransformLogic.getskillnamebyskillid(bean.getSkillid()));
                 gpibean.setIs_NewLine(0);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(15);
                 if ((bean.getSkillid() == 16) || (bean.getSkillid() == 17))
                   gpibean
                     .setContent("+" + bean.getProp_point() + 
                     "点");
                 else {
                   gpibean
                     .setContent("+" + bean.getProp_point() + 
                     "%");
                 }
                 gpibean.setIs_NewLine(0);
                 gpPack.list.add(gpibean);
 
                 if (bean.getProp_point() < 
                   MTK_TransformLogic.getpoint(bean.getSkillid()))
                 {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(57);
                   gpibean.setAct_id(4534);
                   gpibean.setContent("修补");
                   gpibean.setP1(2);
                   gpibean.setP2(cortegeid);
                   gpibean.setP3(bean.getSkillid());
                   gpibean.setP5(bean.getRoletype());
                   gpibean.setIs_NewLine(1);
                   gpPack.list.add(gpibean);
                 }
 
               }
 
             }
 
           }
 
         }
 
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("请选择要给" + 
           User.loadUserRole(ses.getRoleid()).getName() + 
           "修复的抗性或属性加成!");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         ArrayList list = 
           MTK_TransformLogic.getTransformUserSkill(ses.getRoleid());
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("一转抗性修补：");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         for (int i = 0; i < list.size(); i++) {
           TransFormSkillBean bean = (TransFormSkillBean)list.get(i);
           if (bean.getRoletype() <= 10)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(bean.getSkillname());
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(MTK_TransformLogic.getskillnamebyskillid(bean.getSkillid()));
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             if ((bean.getSkillid() == 16) || (bean.getSkillid() == 17))
               gpibean.setContent("+" + bean.getProp_point() + "点");
             else {
               gpibean.setContent("+" + bean.getProp_point() + "%");
             }
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             if (bean.getProp_point() < MTK_TransformLogic.getpoint(bean
               .getSkillid()))
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(57);
               gpibean.setAct_id(4534);
               gpibean.setContent("修补");
               gpibean.setP1(2);
               gpibean.setP2(0);
               gpibean.setP3(bean.getSkillid());
               gpibean.setP5(bean.getRoletype());
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
 
           }
 
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (SanGuoUtil.CAN_ZZ_ROLE) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("二转抗性修补：");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           for (int i = 0; i < list.size(); i++) {
             TransFormSkillBean bean = (TransFormSkillBean)list.get(i);
             if (bean.getRoletype() >= 10)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(bean.getSkillname());
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(MTK_TransformLogic.getskillnamebyskillid(bean.getSkillid()));
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               if ((bean.getSkillid() == 16) || (bean.getSkillid() == 17))
                 gpibean.setContent("+" + bean.getProp_point() + "点");
               else {
                 gpibean.setContent("+" + bean.getProp_point() + "%");
               }
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
 
               if (bean.getProp_point() < MTK_TransformLogic.getpoint(bean
                 .getSkillid()))
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(57);
                 gpibean.setAct_id(4534);
                 gpibean.setContent("修补");
                 gpibean.setP1(2);
                 gpibean.setP2(0);
                 gpibean.setP3(bean.getSkillid());
                 gpibean.setP5(bean.getRoletype());
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
 
             }
 
           }
 
         }
 
       }
 
     }
     else
     {
       ArrayList list = MTK_TransformLogic.getTransformUserSkill(ses.getRoleid());
       boolean mes = false;
       if (list.size() > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("主将抗性修补");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(User.loadUserRole(ses.getRoleid()).getName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setAct_id(4534);
         gpibean.setContent("修补");
         gpibean.setP1(1);
         gpibean.setP2(0);
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         mes = true;
       }
 
       ArrayList ZZ_list = new ArrayList();
       ArrayList listtemp = 
         CortegeLogic.getPlayerAllCortege(ses.getRoleid());
 
       for (int i = 0; i < listtemp.size(); i++) {
         if (((CortegeBean)listtemp.get(i)).getRoletype() > 10) {
           ZZ_list.add((CortegeBean)listtemp.get(i));
         }
       }
       if (ZZ_list.size() > 0) {
         mes = true;
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("仙宠抗性修补");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         for (int j = 0; j < ZZ_list.size(); j++) {
           CortegeBean bean = (CortegeBean)ZZ_list.get(j);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(bean.getName());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setAct_id(4534);
           gpibean.setContent("修补");
           gpibean.setP1(1);
           gpibean.setP2(bean.getId());
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
         }
 
       }
 
       if (!mes) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("暂时没有转职的主将和仙宠");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("说明:转职后的主、仙宠均可用5级及以上的技能熟练度来修补主将以及仙宠转职前的技能熟练度,以提高主将跟仙宠的抗性及属性加成！");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpPack.setRtn_act_id(0);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_transformskill_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int fromskillid = req.getP1();
     int cortegeid = req.getP2();
     int toskillid = req.getP3();
     int roletype = req.getP5();
     int act = req.getP4();
     int proficiency = 0;
 
     if (act == 1) {
       try {
         if ((req.getP_str1().trim().equals("")) || (req.getP_str1().trim() == null)) {
           RequestProcess.sendMsgBox(rps, "输入不合法,请重新输入!");
           return 1;
         }
         proficiency = Integer.parseInt(req.getP_str1().trim());
         if (proficiency <= 0) {
           RequestProcess.sendMsgBox(rps, "输入不合法,请重新输入!");
           return 1;
         }
       }
       catch (Exception e) {
         RequestProcess.sendMsgBox(rps, "输入不合法,请重新输入!");
         return 1;
       }
     }
 
     boolean flag = true;
 
     gpPack.setPage_id(4535);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("熟练度转化");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(4534);
 
     gpPack.setRtn_p1(2);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(toskillid);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (act == 1) {
       if (cortegeid > 0) {
         CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cortegeid);
         if (cortege != null)
         {
           TransFormSkillBean us = MTK_TransformDAO.getCortegeSkillidinfoByCortegeidAndSkillid(cortegeid, fromskillid);
           TransFormSkillBean TransFormSkiBean = MTK_TransformLogic.getTransformUserSkillByRoleidAndSkillid(ses.getRoleid(), toskillid, roletype);
 
           if (us.getEffecttype() > 0) {
             if (us.getProficiency() >= proficiency) {
               float usecount = TransFormSkiBean.getProficiency() + proficiency;
               if (usecount > 30000.0F) {
                 RequestProcess.sendMsgBox(rps, "你转化的熟练度过多,只需" + (int)(30000.0F - TransFormSkiBean.getProficiency()) + "熟练度");
                 return 1;
               }
               float total = 30000.0F;
               int point = (int)(usecount / total * MTK_TransformLogic.getpoint(toskillid));
               RequestProcess.sendMsgBox(rps, MTK_TransformLogic.UpdateRoleSkillProByCidSkill(cortegeid, ses.getRoleid(), fromskillid, toskillid, proficiency, point, roletype));
               req.setP1(1);
               req.setP2(0);
               req.setP3(toskillid);
               send_transformskill_index(req, rps, ses);
             } else {
               RequestProcess.sendMsgBox(rps, "你可以转化的熟练度不够");
             }
           }
           else if (us.getProficiency() - 24000 >= proficiency) {
             float usecount = TransFormSkiBean.getProficiency() + proficiency;
             if (usecount > 30000.0F) {
               RequestProcess.sendMsgBox(rps, "你转化的熟练度过多,只需" + (int)(30000.0F - TransFormSkiBean.getProficiency()) + "熟练度");
               return 1;
             }
             float total = 30000.0F;
             int point = (int)(usecount / total * MTK_TransformLogic.getpoint(toskillid));
             RequestProcess.sendMsgBox(rps, MTK_TransformLogic.UpdateRoleSkillProByCidSkill(cortegeid, ses.getRoleid(), fromskillid, toskillid, proficiency, point, roletype));
             req.setP1(1);
             req.setP2(0);
             req.setP3(toskillid);
             send_transformskill_index(req, rps, ses);
           } else {
             RequestProcess.sendMsgBox(rps, "你可以转化的熟练度不够");
           }
         }
         else
         {
           RequestProcess.sendMsgBox(rps, "你没有该副将.");
           return 1;
         }
       }
       else
       {
         UserSkill us = SkillLogic.getUserSkillBySkillid(ses.getRoleid(), fromskillid);
 
         TransFormSkillBean TransFormSkiBean = MTK_TransformLogic.getTransformUserSkillByRoleidAndSkillid(ses.getRoleid(), toskillid, roletype);
         SkillBean bean = SkillLogic.getSkillInfo(toskillid);
 
         if (us.getEffecttype() > 0) {
           if (us.getUseCount() >= proficiency) {
             float usecount = TransFormSkiBean.getProficiency() + proficiency;
             if (usecount > 30000.0F) {
               RequestProcess.sendMsgBox(rps, "你转化的熟练度过多,只需" + (int)(30000.0F - TransFormSkiBean.getProficiency()) + "熟练度");
               return 1;
             }
             float total = 30000.0F;
             int point = (int)(usecount / total * MTK_TransformLogic.getpoint(toskillid));
             RequestProcess.sendMsgBox(rps, MTK_TransformLogic.updateUserSkill_proficiency(ses.getRoleid(), fromskillid, toskillid, proficiency, point, roletype));
             req.setP1(1);
             req.setP2(0);
             req.setP3(toskillid);
             send_transformskill_index(req, rps, ses);
           } else {
             RequestProcess.sendMsgBox(rps, "你可以转化的熟练度不够");
           }
         }
         else if (us.getUseCount() - 24000 >= proficiency) {
           float usecount = TransFormSkiBean.getProficiency() + proficiency;
           if (usecount > 30000.0F) {
             RequestProcess.sendMsgBox(rps, "你转化的熟练度过多,只需" + (int)(30000.0F - TransFormSkiBean.getProficiency()) + "熟练度");
             return 1;
           }
           float total = 30000.0F;
           int point = (int)(usecount / total * MTK_TransformLogic.getpoint(toskillid));
           RequestProcess.sendMsgBox(rps, MTK_TransformLogic.updateUserSkill_proficiency(ses.getRoleid(), fromskillid, toskillid, proficiency, point, roletype));
           req.setP1(1);
           req.setP2(0);
           req.setP3(toskillid);
           send_transformskill_index(req, rps, ses);
         } else {
           RequestProcess.sendMsgBox(rps, "你可以转化的熟练度不够");
         }
 
       }
 
       return 1;
     }
 
     if (cortegeid > 0) {
       TransFormSkillBean us = MTK_TransformDAO.getCortegeSkillidinfoByCortegeidAndSkillid(cortegeid, fromskillid);
 
       CortegeBean bean = CortegeLogic.getMyCortege(ses.getRoleid(), cortegeid);
       if (bean != null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您选择用" + bean.getName() + us.getSkillname() + "的熟练度来修补" + User.loadUserRole(ses.getRoleid()).getName() + "的" + MTK_TransformLogic.getskillnamebyskillid(toskillid) + "能力，请输入您要兑换的熟练度:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(35);
         gpibean.setContent("");
         gpibean.setP1(5);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("确定");
         gpibean.setAct_id(4535);
         gpibean.setP1(fromskillid);
         gpibean.setP2(cortegeid);
         gpibean.setP3(toskillid);
         gpibean.setP4(1);
         gpibean.setP5(roletype);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("您没有该副将.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
     else {
       UserSkill us = SkillLogic.getUserSkillBySkillid(ses.getRoleid(), fromskillid);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您选择用您的" + us.getName() + "的熟练度来修补您的" + MTK_TransformLogic.getskillnamebyskillid(toskillid) + "能力，请输入您要兑换的熟练度:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("");
       gpibean.setP1(5);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("确定");
       gpibean.setAct_id(4535);
       gpibean.setP1(fromskillid);
       gpibean.setP2(0);
       gpibean.setP3(toskillid);
       gpibean.setP4(1);
       gpibean.setP5(roletype);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_cortegeTransformSkill_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(4536);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("熟练度转化");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1382);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList lessthan30000List = new ArrayList();
     ArrayList than30000List = new ArrayList();
     ArrayList ZZ_list = new ArrayList();
     ArrayList list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
 
     for (int i = 0; i < list.size(); i++) {
       if (((CortegeBean)list.get(i)).getRoletype() > 10) {
         ZZ_list.add((CortegeBean)list.get(i));
       }
     }
     if (ZZ_list.size() <= 0) {
       RequestProcess.sendMsgBox(rps, "你没有转职的副将");
       return 1;
     }
 
     if (lessthan30000List != null) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("转职前熟练度未满技能:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (lessthan30000List.size() <= 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("暂无");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       for (int i = 0; i < lessthan30000List.size(); i++) {
         TransFormSkillBean bean = (TransFormSkillBean)lessthan30000List.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
 
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         ArrayList CortegeSkilllist = MTK_TransformDAO.getCortegeALLSkillByRoleid(ses.getRoleid());
         int count = 0;
         for (int j = 0; j < CortegeSkilllist.size(); j++) {
           TransFormSkillBean CortegeSkill = (TransFormSkillBean)CortegeSkilllist.get(j);
           if (((CortegeSkill.getLvl() >= 5) && (CortegeSkill.getProficiency() > 30000)) || ((CortegeSkill.getEffecttype() > 0) && (CortegeSkill.getProficiency() > 0)))
           {
             count++;
           }
         }
         if (count > 0) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("选择以下技能补满" + bean.getSkillname() + "亏欠熟练度");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("没有化境技能熟练度可转");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         for (int j = 0; j < CortegeSkilllist.size(); j++)
         {
           TransFormSkillBean CortegeSkill = (TransFormSkillBean)CortegeSkilllist.get(j);
           if (((CortegeSkill.getLvl() >= 5) && (CortegeSkill.getProficiency() > 30000)) || ((CortegeSkill.getEffecttype() > 0) && (CortegeSkill.getProficiency() > 0)))
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setAct_id(4537);
             gpibean.setContent(CortegeSkill.getCortegename() + "技能" + CortegeSkill.getSkillname() + "(" + CortegeSkill.getProficiency() + ")");
             gpibean.setP1(CortegeSkill.getCortegeid());
             gpibean.setP2(CortegeSkill.getSkillid());
             gpibean.setP3(bean.getCortegeid());
             gpibean.setP4(bean.getSkillid());
 
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
         }
 
       }
 
     }
 
     if (than30000List != null)
     {
       if (than30000List.size() > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("转职前熟练度已满技能:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       for (int i = 0; i < than30000List.size(); i++) {
         TransFormSkillBean bean = (TransFormSkillBean)than30000List.get(i);
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(bean.getSkillname() + "(" + bean.getProficiency() + ")" + "共增加" + MTK_TransformLogic.getkangxingbyCortegeid(bean.getCortegeid(), bean.getSkillid()));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_cortegeTransformSkill_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int fromid = req.getP1();
     int fromskillid = req.getP2();
     int tocortegeid = req.getP3();
     int toskillid = req.getP4();
     int roletype = req.getP5();
     int act = req.getP5();
     int proficiency = 0;
 
     if (act > 10000) {
       roletype = act - 10000;
       act = 10000;
     }
 
     if (act == 10000) {
       try {
         if ((req.getP_str1().trim().equals("")) || (req.getP_str1().trim() == null)) {
           RequestProcess.sendMsgBox(rps, "输入不合法,请重新输入!");
           return 1;
         }
         proficiency = Integer.parseInt(req.getP_str1().trim());
         if (proficiency <= 0) {
           RequestProcess.sendMsgBox(rps, "输入不合法,请重新输入!");
           return 1;
         }
       }
       catch (Exception e) {
         RequestProcess.sendMsgBox(rps, "输入不合法,请重新输入!");
         return 1;
       }
     }
 
     boolean flag = true;
 
     gpPack.setPage_id(4537);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("熟练度转化");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(4534);
 
     gpPack.setRtn_p1(2);
     gpPack.setRtn_p2(tocortegeid);
     gpPack.setRtn_p3(toskillid);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if ((fromid > 0) && (CortegeLogic.getMyCortege(ses.getRoleid(), fromid) == null)) {
       RequestProcess.sendMsgBox(rps, "您选择的副将不存在.");
       return 1;
     }
     if (CortegeLogic.getMyCortege(ses.getRoleid(), tocortegeid) == null) {
       RequestProcess.sendMsgBox(rps, "你没有该副将.");
       return 1;
     }
 
     if (act == 10000)
     {
       if (fromid > 0) {
         TransFormSkillBean us = MTK_TransformDAO.getCortegeSkillidinfoByCortegeidAndSkillid(fromid, fromskillid);
         TransFormSkillBean TransFormSkiBean = MTK_TransformLogic.getTransformCortegeSkillByCortegeidAndSkillid(tocortegeid, toskillid, roletype);
         if (us.getEffecttype() > 0) {
           if (us.getProficiency() >= proficiency) {
             float usecount = TransFormSkiBean.getProficiency() + 
               proficiency;
 
             if (usecount > 30000.0F) {
               RequestProcess.sendMsgBox(rps, "你转化的熟练度过多,只需" + (int)(30000.0F - TransFormSkiBean.getProficiency()) + "熟练度");
               return 1;
             }
             float total = 30000.0F;
             int point = (int)(usecount / total * MTK_TransformLogic.getpoint(toskillid));
             RequestProcess.sendMsgBox(rps, MTK_TransformLogic.updateCortegeSkill_proficiency(fromid, tocortegeid, fromskillid, toskillid, proficiency, point, roletype));
 
             req.setP1(1);
             req.setP2(tocortegeid);
             req.setP3(toskillid);
             send_transformskill_index(req, rps, ses);
           } else {
             RequestProcess.sendMsgBox(rps, "你可以转化的熟练度不够");
           }
         }
         else if (us.getProficiency() - 24000 >= proficiency) {
           float usecount = TransFormSkiBean.getProficiency() + 
             proficiency;
           if (usecount > 30000.0F) {
             RequestProcess.sendMsgBox(rps, "你转化的熟练度过多,只需" + (int)(30000.0F - TransFormSkiBean.getProficiency()) + "熟练度");
             return 1;
           }
           float total = 30000.0F;
           int point = (int)(usecount / total * 
             MTK_TransformLogic.getpoint(toskillid));
           RequestProcess.sendMsgBox(rps, MTK_TransformLogic.updateCortegeSkill_proficiency(fromid, tocortegeid, fromskillid, toskillid, proficiency, point, roletype));
           req.setP1(1);
           req.setP2(tocortegeid);
           req.setP3(toskillid);
           send_transformskill_index(req, rps, ses);
         } else {
           RequestProcess.sendMsgBox(rps, "你可以转化的熟练度不够");
         }
       }
       else
       {
         UserSkill us = SkillLogic.getUserSkillBySkillid(ses.getRoleid(), fromskillid);
         TransFormSkillBean TransFormSkiBean = MTK_TransformLogic.getTransformCortegeSkillByCortegeidAndSkillid(tocortegeid, toskillid, roletype);
         if (us.getEffecttype() > 0) {
           if (us.getUseCount() >= proficiency) {
             float usecount = TransFormSkiBean.getProficiency() + proficiency;
             if (usecount > 30000.0F) {
               RequestProcess.sendMsgBox(rps, "你转化的熟练度过多,只需" + (int)(30000.0F - TransFormSkiBean.getProficiency()) + "熟练度");
               return 1;
             }
             float total = 30000.0F;
             int point = (int)(usecount / total * MTK_TransformLogic.getpoint(toskillid));
             RequestProcess.sendMsgBox(rps, MTK_TransformLogic.updateCortegeSkill_ByRoleSkill(ses.getRoleid(), fromskillid, tocortegeid, toskillid, proficiency, point, roletype));
             req.setP1(1);
             req.setP2(tocortegeid);
             req.setP3(toskillid);
             send_transformskill_index(req, rps, ses);
           } else {
             RequestProcess.sendMsgBox(rps, "你可以转化的熟练度不够");
           }
         }
         else if (us.getUseCount() - 24000 >= proficiency) {
           float usecount = TransFormSkiBean.getProficiency() + 
             proficiency;
           if (usecount > 30000.0F)
           {
             RequestProcess.sendMsgBox(
               rps, 
               "你转化的熟练度过多,只需" + 
               (int)(30000.0F - TransFormSkiBean
               .getProficiency()) + 
               "熟练度");
             return 1;
           }
           float total = 30000.0F;
           int point = (int)(usecount / total * 
             MTK_TransformLogic.getpoint(toskillid));
           RequestProcess.sendMsgBox(rps, 
             MTK_TransformLogic.updateCortegeSkill_ByRoleSkill(
             ses.getRoleid(), fromskillid, 
             tocortegeid, toskillid, proficiency, 
             point, roletype));
           req.setP1(1);
           req.setP2(tocortegeid);
           req.setP3(toskillid);
           send_transformskill_index(req, rps, ses);
         } else {
           RequestProcess.sendMsgBox(rps, "你可以转化的熟练度不够");
         }
 
       }
 
       return 1;
     }
 
     if (fromid > 0) {
       int cortegeid = fromid;
 
       CortegeBean bean = CortegeLogic.getMyCortege(ses.getRoleid(), cortegeid);
       if (bean != null)
       {
         TransFormSkillBean us = MTK_TransformDAO.getCortegeSkillidinfoByCortegeidAndSkillid(cortegeid, fromskillid);
         TransFormSkillBean TransFormSkiBean = MTK_TransformLogic.getTransformCortegeSkillByCortegeidAndSkillid(tocortegeid, toskillid, roletype);
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您选择用" + bean.getName() + us.getSkillname() + "的熟练度来修补" + TransFormSkiBean.getCortegename() + "的" + MTK_TransformLogic.getskillnamebyskillid(toskillid) + "能力，请输入您要兑换的熟练度:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(35);
         gpibean.setContent("");
         gpibean.setP1(5);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("确定");
         gpibean.setAct_id(4537);
         gpibean.setP1(fromid);
         gpibean.setP2(fromskillid);
         gpibean.setP3(tocortegeid);
         gpibean.setP4(toskillid);
         gpibean.setP5(10000 + roletype);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("您没有该副将.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
     else {
       UserSkill us = SkillLogic.getUserSkillBySkillid(ses.getRoleid(), fromskillid);
 
       TransFormSkillBean TransFormSkiBean = MTK_TransformLogic.getTransformCortegeSkillByCortegeidAndSkillid(tocortegeid, toskillid, roletype);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您选择用您的" + us.getName() + "的熟练度来修补" + TransFormSkiBean.getCortegename() + MTK_TransformLogic.getskillnamebyskillid(toskillid) + "能力，请输入您要兑换的熟练度:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("");
       gpibean.setP1(5);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("确定");
       gpibean.setAct_id(4537);
       gpibean.setP1(0);
       gpibean.setP2(fromskillid);
       gpibean.setP3(tocortegeid);
       gpibean.setP4(toskillid);
       gpibean.setP5(10000 + roletype);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestTransformUserskill
 * JD-Core Version:    0.6.2
 */