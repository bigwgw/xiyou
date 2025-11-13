 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.CortegeJxBean;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.SkillBean;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.InnLogic;
 import com.game.xiyou.logic.LockLogic;
 import com.game.xiyou.logic.PubLogic;
 import com.game.xiyou.logic.SkillLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class RequestSkillSchool
 {
   public static int send_skillschool_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1382);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("学习技能");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     int havanewskill = 0;
 
     ArrayList list = SkillLogic.getRoleSkillAll(ses.getRoleid());
 
     ArrayList list2 = SkillLogic.getSkillListById(User.getRoleType(ses.getSid()) % 10, User.getSex(ses.getSid()), User.getRoleType(ses.getSid()));
 
     for (int i = 0; i < list.size(); i++)
     {
       UserSkill bean = (UserSkill)list.get(i);
       if ((User.getRoleType(ses.getSid()) % 10 == 1) && 
         (bean.getSkillid() == 7)) havanewskill = 1;
 
       if ((User.getRoleType(ses.getSid()) % 10 == 2) && 
         (bean.getSkillid() == 16)) havanewskill = 1;
 
       if ((User.getRoleType(ses.getSid()) % 10 == 3) && 
         (bean.getSkillid() == 17)) havanewskill = 1;
 
       if (bean.getEffecttype() == 1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getName());
         gpibean.setAct_id(1391);
         gpibean.setP1(bean.getSkillid());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("(化境)");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getName());
         gpibean.setAct_id(1391);
         gpibean.setP1(bean.getSkillid());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("(" + bean.getGrade() + "级)");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("升级");
         gpibean.setAct_id(1392);
         gpibean.setP1(bean.getSkillid());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         String str = "";
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(80);
         if (bean.getSkillid() > 9) {
           str = "350" + bean.getSkillid();
           gpibean.setContent(str + bean.getGrade());
         } else {
           str = "3500" + bean.getSkillid();
           gpibean.setContent(str + bean.getGrade());
         }
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
 
     for (int j = 0; j < list2.size(); j++)
     {
       int showflag = 1;
       SkillBean bean = (SkillBean)list2.get(j);
       for (int i = 0; i < list.size(); i++)
       {
         UserSkill bean2 = (UserSkill)list.get(i);
         if (bean2.getSkillid() == bean.getSkillid()) showflag = 0;
       }
       if ((showflag == 1) && (bean.getSkillid() != 1) && (bean.getSkillid() != 3) && (bean.getSkillid() != 5))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getName());
         gpibean.setAct_id(1393);
         gpibean.setP1(bean.getSkillid());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("学习");
         gpibean.setAct_id(1394);
         gpibean.setP1(bean.getSkillid());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         String str = "";
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(80);
         if (bean.getSkillid() > 9) {
           str = "350" + bean.getSkillid();
           gpibean.setContent(str + 1);
         } else {
           str = "3500" + bean.getSkillid();
           gpibean.setContent(str + 1);
         }
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if ((havanewskill == 0) && (User.getRoleType(ses.getSid()) > 10)) {
       if (User.getRoleType(ses.getSid()) % 10 == 1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("风驰电掣");
         gpibean.setAct_id(1393);
         gpibean.setP1(7);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("学习");
         gpibean.setAct_id(1394);
         gpibean.setP1(15);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(80);
         gpibean.setContent("35071");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (User.getRoleType(ses.getSid()) % 10 == 2)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("清神术");
         gpibean.setAct_id(1393);
         gpibean.setP1(16);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("学习");
         gpibean.setAct_id(1394);
         gpibean.setP1(16);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(80);
         gpibean.setContent("350161");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (User.getRoleType(ses.getSid()) % 10 == 3)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("石破惊天");
         gpibean.setAct_id(1393);
         gpibean.setP1(17);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("学习");
         gpibean.setAct_id(1394);
         gpibean.setP1(17);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(80);
         gpibean.setContent("350171");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (PubLogic.getJXFJList(ses.getRoleid()).size() > 0)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("仙宠进修");
       gpibean.setAct_id(1395);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("仙宠技能学习");
     gpibean.setAct_id(1396);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("仙宠技能升级");
     gpibean.setAct_id(1397);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("转职仙宠换职业");
     gpibean.setAct_id(1398);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("主/仙宠转化熟练度");
     gpibean.setAct_id(4534);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("主/仙宠转化熟练度说明:主仙宠均可用转职后的化境技能熟练度来补充转职之前的技能熟练度，以提高自己的抗性或属性加成！");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_skillschool_myskill_detail(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1391);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("我的技能");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1382);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     UserSkill us = SkillLogic.getUserSkillBySkillid(ses.getRoleid(), id);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("名称:" + us.getName());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     String str = "";
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(80);
     if (us.getSkillid() > 9) {
       str = "350" + us.getSkillid();
       gpibean.setContent(str + us.getGrade());
     } else {
       str = "3500" + us.getSkillid();
       gpibean.setContent(str + us.getGrade());
     }
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("级别:" + us.getGrade());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("熟练度:" + us.getUseCount());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("效果:" + us.getDescr());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_skillschool_skill_upgrade(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
 
     boolean flag1 = true;
 
     gpPack.setPage_id(1392);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("技能升级");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1382);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     UserSkill us = SkillLogic.getUserSkillBySkillid(ses.getRoleid(), id);
     if (us.getEffecttype() == 1) {
       return 1;
     }
 
     int flag = 0;
     int lvl = User.getLvl(ses.getSid());
     if ((id == 1) && (us.getGrade() == 1))
     {
       flag = 1;
       if (us.getUseCount() < 200)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到200无法升级!");
       }
       else if (lvl < 20)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到20级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
 
     if ((id == 1) && (us.getGrade() == 2))
     {
       flag = 1;
       if (us.getUseCount() < 500)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到500无法升级!");
       }
       else if (lvl < 30)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到30级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 1) && (us.getGrade() == 3))
     {
       flag = 1;
       if (us.getUseCount() < 2000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到2000无法升级!");
       }
       else if (lvl < 50)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到50级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 1) && (us.getGrade() == 4))
     {
       flag = 1;
       if (us.getUseCount() < 5000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到5000无法升级!");
       }
       else if (lvl < 70)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到70级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 15) && (us.getGrade() == 1))
     {
       flag = 1;
       if (us.getUseCount() < 200)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到200无法升级!");
       }
       else if (lvl < 20)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到20级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 15) && (us.getGrade() == 2))
     {
       flag = 1;
       if (us.getUseCount() < 500)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到500无法升级!");
       }
       else if (lvl < 30)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到30级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 15) && (us.getGrade() == 3))
     {
       flag = 1;
       if (us.getUseCount() < 2000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到2000无法升级!");
       }
       else if (lvl < 50)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到50级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 15) && (us.getGrade() == 4))
     {
       flag = 1;
       if (us.getUseCount() < 5000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到5000无法升级!");
       }
       else if (lvl < 70)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到70级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 7) && (us.getGrade() == 1))
     {
       flag = 1;
 
       if (us.getUseCount() < 200)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到200无法升级!");
       }
       else if (lvl < 20)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到20级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 7) && (us.getGrade() == 2))
     {
       flag = 1;
 
       if (us.getUseCount() < 500)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到500无法升级!<br/>!");
       }
       else if (lvl < 30)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到30级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
 
     }
 
     if ((id == 7) && (us.getGrade() == 3))
     {
       flag = 1;
 
       if (us.getUseCount() < 2000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到2000无法升级!");
       }
       else if (lvl < 50)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到50级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
 
     if ((id == 7) && (us.getGrade() == 4))
     {
       flag = 1;
 
       if (us.getUseCount() < 5000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到5000无法升级!");
       }
       else if (lvl < 70)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到70级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
 
     if ((id == 3) && (us.getGrade() == 1))
     {
       flag = 1;
 
       if (us.getUseCount() < 200)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到200无法升级!");
       }
       else if (lvl < 20)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到20级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
 
     }
 
     if ((id == 3) && (us.getGrade() == 2))
     {
       flag = 1;
 
       if (us.getUseCount() < 500)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到500无法升级!");
       }
       else if (lvl < 30)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到30级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 3) && (us.getGrade() == 3))
     {
       flag = 1;
 
       if (us.getUseCount() < 2000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到2000无法升级!");
       }
       else if (lvl < 50)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到50级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 3) && (us.getGrade() == 4))
     {
       flag = 1;
 
       if (us.getUseCount() < 5000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到5000无法升级!");
       }
       else if (lvl < 70)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到70级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 17) && (us.getGrade() == 1))
     {
       flag = 1;
 
       if (us.getUseCount() < 200)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到200无法升级!");
       }
       else if (lvl < 20)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到20级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 17) && (us.getGrade() == 2))
     {
       flag = 1;
 
       if (us.getUseCount() < 500)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到500无法升级!");
       }
       else if (lvl < 30)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到30级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
 
     }
 
     if ((id == 17) && (us.getGrade() == 3))
     {
       flag = 1;
 
       if (us.getUseCount() < 2000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到2000无法升级!");
       }
       else if (lvl < 50)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到50级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 17) && (us.getGrade() == 4))
     {
       flag = 1;
 
       if (us.getUseCount() < 5000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到5000无法升级!");
       }
       else if (lvl < 70)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到70级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 8) && (us.getGrade() == 1))
     {
       flag = 1;
 
       if (us.getUseCount() < 200)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到200无法升级!");
       }
       else if (lvl < 20)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到20级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
 
     }
 
     if ((id == 8) && (us.getGrade() == 2))
     {
       flag = 1;
 
       if (us.getUseCount() < 500)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到500无法升级!");
       }
       else if (lvl < 30)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到30级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
 
     }
 
     if ((id == 8) && (us.getGrade() == 3))
     {
       flag = 1;
 
       if (us.getUseCount() < 2000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到2000无法升级!");
       }
       else if (lvl < 50)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到50级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
 
     }
 
     if ((id == 8) && (us.getGrade() == 4))
     {
       flag = 1;
 
       if (us.getUseCount() < 5000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到5000无法升级!");
       }
       else if (lvl < 70)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到70级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
 
     if ((id == 5) && (us.getGrade() == 1))
     {
       flag = 1;
 
       if (us.getUseCount() < 200)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到200无法升级!");
       }
       else if (lvl < 20)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到20级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 5) && (us.getGrade() == 2))
     {
       flag = 1;
 
       if (us.getUseCount() < 500)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到500无法升级!");
       }
       else if (lvl < 30)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到30级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
 
     }
 
     if ((id == 5) && (us.getGrade() == 3))
     {
       flag = 1;
 
       if (us.getUseCount() < 2000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到2000无法升级!");
       }
       else if (lvl < 50)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到50级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
 
     if ((id == 5) && (us.getGrade() == 4))
     {
       flag = 1;
 
       if (us.getUseCount() < 5000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到5000无法升级!");
       }
       else if (lvl < 70)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到70级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 16) && (us.getGrade() == 1))
     {
       flag = 1;
       if (us.getUseCount() < 200)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到200无法升级!");
       }
       else if (lvl < 20)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到20级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 16) && (us.getGrade() == 2))
     {
       flag = 1;
       if (us.getUseCount() < 500)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到500无法升级!");
       }
       else if (lvl < 30)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到30级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 16) && (us.getGrade() == 3))
     {
       flag = 1;
       if (us.getUseCount() < 2000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到2000无法升级!");
       }
       else if (lvl < 50)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到50级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 16) && (us.getGrade() == 4))
     {
       flag = 1;
       if (us.getUseCount() < 5000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到5000无法升级!");
       }
       else if (lvl < 70)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到70级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 6) && (us.getGrade() == 1))
     {
       flag = 1;
 
       if (us.getUseCount() < 200)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到200无法升级!");
       }
       else if (lvl < 20)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到20级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
 
     if ((id == 6) && (us.getGrade() == 2))
     {
       flag = 1;
 
       if (us.getUseCount() < 500)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到500无法升级!");
       }
       else if (lvl < 30)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到30级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 6) && (us.getGrade() == 3))
     {
       flag = 1;
 
       if (us.getUseCount() < 2000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到2000无法升级!");
       }
       else if (lvl < 50)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到50级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 6) && (us.getGrade() == 4))
     {
       flag = 1;
       if (us.getUseCount() < 5000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到5000无法升级!");
       }
       else if (lvl < 70)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到70级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
 
     }
 
     if ((id == 9) && (us.getGrade() == 1))
     {
       flag = 1;
       if (us.getUseCount() < 200)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到200无法升级!");
       }
       else if (lvl < 20)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到20级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 9) && (us.getGrade() == 2))
     {
       flag = 1;
 
       if (us.getUseCount() < 500)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到500无法升级!");
       }
       else if (lvl < 30)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到30级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 9) && (us.getGrade() == 3))
     {
       flag = 1;
       if (us.getUseCount() < 2000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到2000无法升级!");
       }
       else if (lvl < 50)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到50级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 9) && (us.getGrade() == 4))
     {
       flag = 1;
       if (us.getUseCount() < 5000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到5000无法升级!");
       }
       else if (lvl < 70)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到70级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
 
     }
 
     if ((id == 10) && (us.getGrade() == 1))
     {
       flag = 1;
       if (us.getUseCount() < 200)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到200无法升级!");
       }
       else if (lvl < 20)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到20级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
 
     if ((id == 10) && (us.getGrade() == 2))
     {
       flag = 1;
 
       if (us.getUseCount() < 500)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到500无法升级!");
       }
       else if (lvl < 30)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到30级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 10) && (us.getGrade() == 3))
     {
       flag = 1;
       if (us.getUseCount() < 2000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到2000无法升级!");
       }
       else if (lvl < 50)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到50级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
 
     }
 
     if ((id == 10) && (us.getGrade() == 4))
     {
       flag = 1;
       if (us.getUseCount() < 5000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到5000无法升级!");
       }
       else if (lvl < 70)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到70级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 13) && (us.getGrade() == 1))
     {
       flag = 1;
 
       if (us.getUseCount() < 200)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到200无法升级!");
       }
       else if (lvl < 20)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到20级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 13) && (us.getGrade() == 2))
     {
       flag = 1;
 
       if (us.getUseCount() < 500)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到500无法升级!");
       }
       else if (lvl < 30)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到30级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
 
     if ((id == 13) && (us.getGrade() == 3))
     {
       flag = 1;
 
       if (us.getUseCount() < 2000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到2000无法升级!");
       }
       else if (lvl < 50)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到50级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
 
     if ((id == 13) && (us.getGrade() == 4))
     {
       flag = 1;
 
       if (us.getUseCount() < 5000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到5000无法升级!");
       }
       else if (lvl < 70)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到70级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
 
     if ((id == 14) && (us.getGrade() == 1))
     {
       flag = 1;
 
       if (us.getUseCount() < 200)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到200无法升级!");
       }
       else if (lvl < 20)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到20级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 14) && (us.getGrade() == 2))
     {
       flag = 1;
 
       if (us.getUseCount() < 500)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到500无法升级!");
       }
       else if (lvl < 30)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到30级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
 
     if ((id == 14) && (us.getGrade() == 3))
     {
       flag = 1;
 
       if (us.getUseCount() < 2000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到2000无法升级!");
       }
       else if (lvl < 50)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到50级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
 
     if ((id == 14) && (us.getGrade() == 4))
     {
       flag = 1;
 
       if (us.getUseCount() < 5000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到5000无法升级!");
       }
       else if (lvl < 70)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到70级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
 
     if ((id == 11) && (us.getGrade() == 1))
     {
       flag = 1;
 
       if (us.getUseCount() < 200)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到200无法升级!");
       }
       else if (lvl < 20)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到20级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
 
     if ((id == 11) && (us.getGrade() == 2))
     {
       flag = 1;
 
       if (us.getUseCount() < 500)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到500无法升级!");
       }
       else if (lvl < 30)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到30级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 11) && (us.getGrade() == 3))
     {
       flag = 1;
 
       if (us.getUseCount() < 2000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到2000无法升级!");
       }
       else if (lvl < 50)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到50级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 11) && (us.getGrade() == 4))
     {
       flag = 1;
 
       if (us.getUseCount() < 5000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到5000无法升级!");
       }
       else if (lvl < 70)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到70级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 12) && (us.getGrade() == 1))
     {
       flag = 1;
 
       if (us.getUseCount() < 200)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到200无法升级!");
       }
       else if (lvl < 20)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到20级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
 
     if ((id == 12) && (us.getGrade() == 2))
     {
       flag = 1;
 
       if (us.getUseCount() < 500)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到500无法升级!");
       }
       else if (lvl < 30)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到30级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 12) && (us.getGrade() == 3))
     {
       flag = 1;
 
       if (us.getUseCount() < 2000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到2000无法升级!");
       }
       else if (lvl < 50)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到50级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if ((id == 12) && (us.getGrade() == 4))
     {
       flag = 1;
 
       if (us.getUseCount() < 5000)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您的熟练度没有到5000无法升级!");
       }
       else if (lvl < 70)
       {
         flag1 = false;
         RequestProcess.sendMsgBox(rps, "您还没有到70级,无法升级技能!");
       }
       else
       {
         SkillLogic.upgradeRoleSkill(ses.getRoleid(), id);
         RequestProcess.sendMsgBox(rps, "恭喜您" + us.getName() + "技能升级到" + (us.getGrade() + 1) + "级");
         return 2;
       }
     }
     if (flag == 0)
     {
       flag1 = false;
       RequestProcess.sendMsgBox(rps, "您的技能等级已经是最高级了");
     }
 
     if (flag1) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_skillschool_skill_detail(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1393);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("技能");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1382);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     SkillBean sb = SkillLogic.getSkillInfo(id);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("名称:" + sb.getName());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     String str = "";
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(80);
     if (sb.getSkillid() > 9) {
       str = "350" + sb.getSkillid();
       gpibean.setContent(str + 1);
     } else {
       str = "3500" + sb.getSkillid();
       gpibean.setContent(str + 1);
     }
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("效果:" + sb.getDescr());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("学习技能");
     gpibean.setAct_id(1394);
     gpibean.setP1(id);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_skillschool_skill_study(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
 
     boolean flag1 = true;
 
     gpPack.setPage_id(1394);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("技能学习");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1382);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     int flag = 0;
 
     SkillBean bean = SkillLogic.getSkillInfo(id);
     if (id == 1)
     {
       flag = 1;
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("技能：" + bean.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String str = "";
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       if (bean.getSkillid() > 9) {
         str = "3501";
         gpibean.setContent(str + 1);
       } else {
         str = "35001";
         gpibean.setContent(str + 1);
       }
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果：" + bean.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent(" 学习 ");
       gpibean.setAct_id(2000);
       gpibean.setP1(id);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (id == 3)
     {
       flag = 1;
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("技能：" + bean.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String str = "";
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       if (bean.getSkillid() > 9) {
         str = "3503";
         gpibean.setContent(str + 1);
       } else {
         str = "35003";
         gpibean.setContent(str + 1);
       }
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果：" + bean.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent(" 学习 ");
       gpibean.setAct_id(2000);
       gpibean.setP1(id);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (id == 5)
     {
       flag = 1;
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("技能：" + bean.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String str = "";
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       if (bean.getSkillid() > 9) {
         str = "35005";
         gpibean.setContent(str + 1);
       } else {
         str = "35005";
         gpibean.setContent(str + 1);
       }
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果：" + bean.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent(" 学习 ");
       gpibean.setAct_id(2000);
       gpibean.setP1(id);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (id == 7)
     {
       flag = 1;
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("技能：" + bean.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String str = "";
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       if (bean.getSkillid() > 9) {
         str = "3507";
         gpibean.setContent(str + 1);
       } else {
         str = "35007";
         gpibean.setContent(str + 1);
       }
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果：" + bean.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent(" 学习 ");
       gpibean.setAct_id(2000);
       gpibean.setP1(id);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (id == 8)
     {
       flag = 1;
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("技能：" + bean.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String str = "";
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       if (bean.getSkillid() > 9) {
         str = "3508";
         gpibean.setContent(str + 1);
       } else {
         str = "35008";
         gpibean.setContent(str + 1);
       }
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果：" + bean.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent(" 学习 ");
       gpibean.setAct_id(2000);
       gpibean.setP1(id);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (id == 6)
     {
       flag = 1;
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("技能：" + bean.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String str = "";
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       if (bean.getSkillid() > 9) {
         str = "3506";
         gpibean.setContent(str + 1);
       } else {
         str = "35006";
         gpibean.setContent(str + 1);
       }
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果：" + bean.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent(" 学习 ");
       gpibean.setAct_id(2000);
       gpibean.setP1(id);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (id == 9)
     {
       flag = 1;
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("技能：" + bean.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String str = "";
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       if (bean.getSkillid() > 9) {
         str = "3509";
         gpibean.setContent(str + 1);
       } else {
         str = "35009";
         gpibean.setContent(str + 1);
       }
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果：" + bean.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent(" 学习 ");
       gpibean.setAct_id(2000);
       gpibean.setP1(id);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (id == 10)
     {
       flag = 1;
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("技能：" + bean.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String str = "";
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       if (bean.getSkillid() > 9) {
         str = "35010";
         gpibean.setContent(str + 1);
       } else {
         str = "350010";
         gpibean.setContent(str + 1);
       }
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果：" + bean.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent(" 学习 ");
       gpibean.setAct_id(2000);
       gpibean.setP1(id);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (id == 11)
     {
       flag = 1;
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("技能：" + bean.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String str = "";
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       if (bean.getSkillid() > 9) {
         str = "35011";
         gpibean.setContent(str + 1);
       } else {
         str = "350011";
         gpibean.setContent(str + 1);
       }
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果：" + bean.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent(" 学习 ");
       gpibean.setAct_id(2000);
       gpibean.setP1(id);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (id == 12)
     {
       flag = 1;
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("技能：" + bean.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String str = "";
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       if (bean.getSkillid() > 9) {
         str = "35012";
         gpibean.setContent(str + 1);
       } else {
         str = "350012";
         gpibean.setContent(str + 1);
       }
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果：" + bean.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent(" 学习 ");
       gpibean.setAct_id(2000);
       gpibean.setP1(id);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (id == 13)
     {
       flag = 1;
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("技能：" + bean.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String str = "";
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       if (bean.getSkillid() > 9) {
         str = "35013";
         gpibean.setContent(str + 1);
       } else {
         str = "350013";
         gpibean.setContent(str + 1);
       }
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果：" + bean.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent(" 学习 ");
       gpibean.setAct_id(2000);
       gpibean.setP1(id);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (id == 14)
     {
       flag = 1;
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("技能：" + bean.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String str = "";
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       if (bean.getSkillid() > 9) {
         str = "35014";
         gpibean.setContent(str + 1);
       } else {
         str = "350014";
         gpibean.setContent(str + 1);
       }
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果：" + bean.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent(" 学习 ");
       gpibean.setAct_id(2000);
       gpibean.setP1(id);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (id == 15)
     {
       flag = 1;
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("技能：" + bean.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String str = "";
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       if (bean.getSkillid() > 9) {
         str = "35015";
         gpibean.setContent(str + 1);
       } else {
         str = "350015";
         gpibean.setContent(str + 1);
       }
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果：" + bean.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent(" 学习 ");
       gpibean.setAct_id(2000);
       gpibean.setP1(id);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (id == 16)
     {
       flag = 1;
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("技能：" + bean.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String str = "";
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       if (bean.getSkillid() > 9) {
         str = "35016";
         gpibean.setContent(str + 1);
       } else {
         str = "350016";
         gpibean.setContent(str + 1);
       }
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果：" + bean.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent(" 学习 ");
       gpibean.setAct_id(2000);
       gpibean.setP1(id);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (id == 17)
     {
       flag = 1;
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("技能：" + bean.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String str = "";
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       if (bean.getSkillid() > 9) {
         str = "35017";
         gpibean.setContent(str + 1);
       } else {
         str = "350017";
         gpibean.setContent(str + 1);
       }
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果：" + bean.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent(" 学习 ");
       gpibean.setAct_id(2000);
       gpibean.setP1(id);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (flag == 0)
     {
       flag1 = false;
       RequestProcess.sendMsgBox(rps, "目前技能学校还无法学习这技能");
     }
 
     if (flag1) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_skillschool_cortege_upgrade(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1395);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("仙宠进修");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1382);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
     if (site.existSkill())
     {
       if (PubLogic.getJXFJList(ses.getRoleid()).size() > 0)
       {
         return 2;
       }
 
     }
     else
     {
       flag = false;
 
       RequestProcess.send_to_site(req, rps, ses, site);
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_skillschool_skill_cortege(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int cid = req.getP1();
 
     int action = req.getP2();
 
     int skillid = req.getP3();
 
     boolean flag = true;
 
     gpPack.setPage_id(1396);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("仙宠技能学习");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1382);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
     CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
     if ((cid != 0) && (action != 0) && (cortege != null)) {
       if (((action == 1) || (action == 2)) && (cortege.getRoletype() > 10) && (!SanGuoUtil.CAN_ZZ_ROLE)) {
         RequestProcess.sendMsgBox(rps, "请不要使用修改器,您已经进入黑名单,如有下次将被封号");
         return 1;
       }
       if (action == 1)
       {
         UserSkill skillbean = SkillLogic.getCortegeSkillID(cortege.getId());
         if (skillbean != null) {
           RequestProcess.sendMsgBox(rps, "您的角色已经加入黑名单中,请您正常游戏，再犯将封停您的账号");
           return 1;
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(SkillLogic.increateCortegeSkill(ses.getRoleid(), cid));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (action == 2)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(SkillLogic.changeCortegeSkill(ses.getRoleid(), cid));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (action == 3)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(SkillLogic.increateCortegeSkillByRole(ses.getRoleid(), cid));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (action == 4)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(SkillLogic.increateCortegeSkillByRole(ses.getRoleid(), cid));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (action == 5)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(SkillLogic.changeCortegeSkillByRole(ses.getRoleid(), cid, skillid));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }if (action == 6)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(SkillLogic.increateCortegeSkillByRole(ses.getRoleid(), cid));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     ArrayList list = InnLogic.getPlayerSkillCortege(ses.getRoleid(), 0);
 
     int N = 0;
     if (list.size() % 80 > 0)
     {
       N = list.size() / 80;
       N++;
     } else {
       N = list.size() / 80;
     }
 
     int pageid = req.getP5();
     if (pageid >= N) {
       pageid = 0;
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(1396);
       gpibean.setP1(cid);
       gpibean.setP2(action);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 80;
     int start = pAGE_COUNT * pageid;
 
     if (list.size() == 0)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您还没有10级以上的散仙或金仙可以学习技能");
     }
     else
     {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         CortegeBean bean = (CortegeBean)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getName());
         gpibean.setAct_id(1009);
         gpibean.setP1(bean.getId());
         gpibean.setP4(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(bean.getLvl() + "级");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("选择");
         gpibean.setAct_id(1400);
         gpibean.setP1(bean.getId());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_skillschool_skill_cortege_upgrade(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int cid = req.getP1();
     int action = req.getP2();
 
     int skillid = req.getP3();
     boolean flag = true;
 
     gpPack.setPage_id(1397);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("仙宠技能升级");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1382);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (action == 1)
     {
       if ((LockLogic.isLock(ses.getRoleid(), cid, 1)) && (ses.getAttribute("checked_tmp_lock") == null))
       {
         ses.setAttribute("tmp_unlock_p1", Integer.valueOf(req.getP1()));
         ses.setAttribute("tmp_unlock_p2", Integer.valueOf(req.getP2()));
         ses.setAttribute("tmp_unlock_p3", Integer.valueOf(req.getP3()));
         ses.setAttribute("tmp_unlock_p4", Integer.valueOf(req.getP4()));
         ses.setAttribute("tmp_unlock_p5", Integer.valueOf(req.getP5()));
 
         ses.setAttribute("tmp_unlock_rtn1", Integer.valueOf(0));
         ses.setAttribute("tmp_unlock_rtn2", Integer.valueOf(0));
         ses.setAttribute("tmp_unlock_rtn3", Integer.valueOf(0));
         ses.setAttribute("tmp_unlock_rtn4", Integer.valueOf(0));
         ses.setAttribute("tmp_unlock_rtn5", Integer.valueOf(0));
 
         req.setP5(1397);
         req.setP4(1397);
         req.setP3(1);
         req.setP2(cid);
         req.setP1(0);
 
         RequestInn.send_inn_tmp_unlock(req, rps, ses);
 
         return 1;
       }
       ses.removeAttribute("checked_tmp_lock");
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(SkillLogic.upgradeCortegeSkill2(ses.getRoleid(), cid, skillid));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     ArrayList list = InnLogic.getPlayerSkillCortege(ses.getRoleid(), 0);
 
     int N = 0;
     if (list.size() % 80 > 0)
     {
       N = list.size() / 80;
       N++;
     } else {
       N = list.size() / 80;
     }
 
     int pageid = req.getP5();
     if (pageid >= N) {
       pageid = 0;
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(1397);
       gpibean.setP1(cid);
       gpibean.setP2(action);
       gpibean.setP3(skillid);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 80;
     int start = pAGE_COUNT * pageid;
     if (list.size() == 0)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您还没有10级以上的散仙或金仙可以学习或者升级技能!");
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("每次升级仙宠技能需要50金砖");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         CortegeBean bean = (CortegeBean)list.get(i);
 
         ArrayList list2 = SkillLogic.getCortegeAllSkill(bean.getId());
         UserSkill skillbean = null;
         if (list2.size() > 0) {
           skillbean = (UserSkill)list2.get(0);
           for (int s = 0; s < list2.size(); s++) {
             UserSkill skillbean2 = (UserSkill)list2.get(s);
             if (skillbean2 != null) {
               if (skillbean2.getEffecttype() == 0) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(76);
                 gpibean.setContent(bean.getName());
                 gpibean.setAct_id(1009);
                 gpibean.setP1(bean.getId());
                 gpibean.setP4(2);
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent(skillbean2.getGrade() + "级" + skillbean2.getName());
                 gpibean.setIs_NewLine(0);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("     ");
                 gpibean.setIs_NewLine(2);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(62);
                 gpibean.setContent("升级");
                 gpibean.setAct_id(1397);
                 gpibean.setP1(bean.getId());
                 gpibean.setP2(1);
                 gpibean.setP3(skillbean2.getSkillid());
                 gpibean.setIs_NewLine(0);
                 gpPack.list.add(gpibean);
 
                 String str = "";
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(80);
                 if (skillbean2.getSkillid() > 9) {
                   str = "350" + skillbean2.getSkillid();
                   gpibean.setContent(str + skillbean2.getGrade());
                 } else {
                   str = "3500" + skillbean2.getSkillid();
                   gpibean.setContent(str + skillbean2.getGrade());
                 }
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               } else {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(76);
                 gpibean.setContent(bean.getName());
                 gpibean.setAct_id(1009);
                 gpibean.setP1(bean.getId());
                 gpibean.setP4(2);
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("化境" + skillbean2.getGrade() + "级" + skillbean2.getName());
                 gpibean.setIs_NewLine(0);
                 gpPack.list.add(gpibean);
               }
 
             }
 
           }
 
         }
 
         if (skillbean == null) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName());
           gpibean.setAct_id(1009);
           gpibean.setP1(bean.getId());
           gpibean.setP4(2);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("学习技能");
           gpibean.setAct_id(1400);
           gpibean.setP1(bean.getId());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_skillschool_select_cortege3(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int cid = req.getP1();
     int action = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(1398);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("转职仙宠换职业");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1382);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (action == 1)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(SkillLogic.ChenageZhuanzhiCortegeRoleType(ses.getRoleid(), cid));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     ArrayList list = InnLogic.getPlayerZhuanZhiCortege(ses.getRoleid(), 0);
 
     int N = 0;
     if (list.size() % 80 > 0)
     {
       N = list.size() / 80;
       N++;
     } else {
       N = list.size() / 80;
     }
 
     int pageid = req.getP5();
     if (pageid >= N) {
       pageid = 0;
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(1398);
       gpibean.setP1(cid);
       gpibean.setP2(action);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 80;
     int start = pAGE_COUNT * pageid;
     if (list.size() == 0)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您还没有转职仙宠可以转换职业");
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("转换职业会丢掉原来职业的所有技能和熟练度");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         CortegeBean bean = (CortegeBean)list.get(i);
         String rolename = new String();
         if (bean.getRoletype() % 10 == 1) rolename = "金刚";
         if (bean.getRoletype() % 10 == 2) rolename = "仙人";
         if (bean.getRoletype() % 10 == 3) rolename = "妖魔";
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getName());
         gpibean.setAct_id(1009);
         gpibean.setP1(bean.getId());
         gpibean.setP4(10);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(rolename);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("换职业");
         gpibean.setAct_id(1398);
         gpibean.setP1(bean.getId());
         gpibean.setP2(1);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_skillschool_cortege_upgrade_get(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1399);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("仙宠进修");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1395);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     ArrayList list = PubLogic.getJXFJList(ses.getRoleid());
 
     if (list.size() == 0)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有正在修炼金丹的仙宠");
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("正在修炼的仙宠:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       for (int i = 0; i < list.size(); i++)
       {
         CortegeJxBean bean = (CortegeJxBean)list.get(i);
 
         boolean isEnd = bean.getJx_end();
 
         String tmpStr = "正在修炼";
         if (isEnd)
         {
           tmpStr = "完成修炼";
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("[" + bean.getLvl() + "级]" + bean.getName());
         gpibean.setAct_id(1009);
         gpibean.setP1(bean.getId());
         gpibean.setP4(8);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(tmpStr);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         if (isEnd)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("领取");
           gpibean.setAct_id(1401);
           gpibean.setP1(bean.getId());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("修炼剩余剩余:" + bean.getJx_Time());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_skillschool_select_cortege(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int cid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1400);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("仙宠技能学习");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1396);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if ((LockLogic.isLock(ses.getRoleid(), cid, 1)) && (ses.getAttribute("checked_tmp_lock") == null))
     {
       ses.setAttribute("tmp_unlock_p1", Integer.valueOf(req.getP1()));
       ses.setAttribute("tmp_unlock_p2", Integer.valueOf(req.getP2()));
       ses.setAttribute("tmp_unlock_p3", Integer.valueOf(req.getP3()));
       ses.setAttribute("tmp_unlock_p4", Integer.valueOf(req.getP4()));
       ses.setAttribute("tmp_unlock_p5", Integer.valueOf(req.getP5()));
 
       ses.setAttribute("tmp_unlock_rtn1", Integer.valueOf(0));
       ses.setAttribute("tmp_unlock_rtn2", Integer.valueOf(0));
       ses.setAttribute("tmp_unlock_rtn3", Integer.valueOf(0));
       ses.setAttribute("tmp_unlock_rtn4", Integer.valueOf(0));
       ses.setAttribute("tmp_unlock_rtn5", Integer.valueOf(0));
 
       req.setP5(1400);
       req.setP4(1396);
       req.setP3(1);
       req.setP2(cid);
       req.setP1(0);
 
       RequestInn.send_inn_tmp_unlock(req, rps, ses);
 
       return 1;
     }
     ses.removeAttribute("checked_tmp_lock");
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
     if (cortege != null) {
       int is2zhuan = User.getTransformTimes(cortege.getRoletype());
       if (is2zhuan == 1)
       {
         return 2;
       }
       if (is2zhuan == 2)
       {
         return 3;
       }
       UserSkill skillbean = SkillLogic.getCortegeSkillID(cortege.getId());
 
       if (skillbean != null) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(cortege.getName() + "已经拥有" + skillbean.getGrade() + "级" + skillbean.getName() + ",您确定要重新学习战斗技能吗?重新学习会丢失原来的技能和熟练度,并且需要支付50金砖!");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确认重新学习");
         gpibean.setAct_id(1396);
         gpibean.setP1(cid);
         gpibean.setP2(2);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         if (cortege.getSex() == 0) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您确定要让" + cortege.getName() + "学习战斗技能吗?他有可能学到[舍生取义],[飞砂走石],[三昧真火],[定身咒],[隐身咒],[金刚护体],[如来神掌],[封印咒],[万毒攻心]中的一个!");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您确定要让" + cortege.getName() + "学习战斗技能吗?他有可能学到[舍生取义],[飞砂走石],[三昧真火],[定身咒],[隐身咒],[金刚护体],[佛光普照],[乱魂咒],[雷霆万钧]中的一个!");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("学习");
         gpibean.setAct_id(1396);
         gpibean.setP1(cid);
         gpibean.setP2(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_skillschool_cortege_upgrade_get_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int cid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1401);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("仙宠进修");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1395);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
     int r = 0;
     String c_name = "";
     if (cortege != null)
     {
       c_name = cortege.getName();
       if (cortege.getState() == 5)
       {
         r = PubLogic.do_TQJXFJ(ses.getRoleid(), cortege);
       }
     }
 
     if (cortege.getState() == 5)
     {
       String lvlStr = "普通";
       switch (r)
       {
       case 2:
         lvlStr = "英才";
         break;
       case 3:
         lvlStr = "将才";
         break;
       case 4:
         lvlStr = "帅才";
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您的仙宠" + c_name + ";完成进修,进修成为" + lvlStr + "仙宠,拥有了一个新的名字");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("察看我的仙宠");
       gpibean.setAct_id(1100);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "仙宠已不在进修!");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_skillschool_select_cortege2(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int cid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1402);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("仙宠技能学习");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1396);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
     if (cortege != null) {
       int role = cortege.getRoletype() % 10;
 
       if (cortege.getSex() == 0) {
         if (role == 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
 
           gpibean.setContent("您的仙宠为转职女金刚,可以学习[舍生取义],[风驰电掣],[如来神掌],[金刚护体]中的两个技能!");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         if (role == 3) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您的仙宠为转职女妖魔,可以学习[三昧真火],[飞砂走石],[万毒攻心],[石破惊天]中的两个技能!");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         if (role == 2) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
 
           gpibean.setContent("您的仙宠为转职女仙人,可以学习[定身咒],[隐身咒],[封印咒],[清神术]中的两个技能!");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
       else {
         if (role == 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
 
           gpibean.setContent("您的仙宠为转职男金刚,可以学习[舍生取义],[风驰电掣],[佛光普照],[金刚护体]中的两个技能!");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         if (role == 3) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您的仙宠为转职男妖魔,可以学习[三昧真火],[飞砂走石],[雷霆万钧],[石破惊天]中的两个技能!");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         if (role == 2) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
 
           gpibean.setContent("您的仙宠为转职男仙人,可以学习[定身咒],[隐身咒],[乱魂咒],[清神术]中的两个技能!");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
       ArrayList list = SkillLogic.getCortegeAllSkill(cortege.getId());
       if (list.size() == 1) {
         UserSkill us = (UserSkill)list.get(0);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(cortege.getName() + "已经拥有" + us.getGrade() + "级" + us.getName() + ",您确定要让" + cortege.getName() + "学习第二个战斗技能吗?");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确定学习第二个技能");
         gpibean.setAct_id(1396);
         gpibean.setP1(cid);
         gpibean.setP2(4);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您确定让" + cortege.getName() + "学习战斗技能吗?");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确定学习");
         gpibean.setAct_id(1396);
         gpibean.setP1(cid);
         gpibean.setP2(3);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (list.size() == 2) {
         UserSkill us = (UserSkill)list.get(0);
         UserSkill us2 = (UserSkill)list.get(1);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(cortege.getName() + "已经拥有" + us.getGrade() + "级" + us.getName() + "和" + us2.getGrade() + "级" + us2.getName() + ",您确定要重新学习战斗技能吗?重新学习会丢失" + us.getName() + "技能和熟练度,并且需要支付50金砖!");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确定重新学习" + us.getName());
         gpibean.setAct_id(1396);
         gpibean.setP1(cid);
         gpibean.setP2(5);
         gpibean.setP3(us.getSkillid());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确定重新学习" + us2.getName());
         gpibean.setAct_id(1396);
         gpibean.setP1(cid);
         gpibean.setP2(5);
         gpibean.setP3(us2.getSkillid());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int change_fight_skill(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int skillid = req.getP2();
     int act = req.getP3();
 
     boolean flag = true;
 
     gpPack.setPage_id(3900);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("战斗技能排序");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     ArrayList skill_list = new ArrayList();
     if (act == 1) {
       int base_id = 0;
       skill_list = SkillLogic.getRoleSkill(ses.getRoleid(), 0, 5);
       for (UserSkill bean : skill_list) {
         if (bean.getSkillid() == skillid) {
           base_id = bean.getId();
           bean.setId(id);
           break;
         }
       }
       for (UserSkill bean : skill_list) {
         if ((bean.getId() == id) && (bean.getSkillid() != skillid)) {
           bean.setId(base_id);
           break;
         }
       }
       SkillLogic.change_fight_skill(skill_list, ses.getRoleid());
 
       SkillLogic.terminateSkillList(ses.getRoleid());
     }
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     skill_list = SkillLogic.getRoleSkill(ses.getRoleid(), 0, 5);
     if ((skill_list != null) && (skill_list.size() > 0)) {
       int k = 1;
       for (UserSkill bean : skill_list)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(k);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         k++;
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(bean.getName() + "(" + bean.getUseCount() + "熟练度)");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
         if (skill_list.size() == 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您当前只有一个技能无法为战斗时的技能做排序");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         } else {
           for (int i = 0; i < skill_list.size(); i++) {
             if (i + 1 != bean.getId()) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent(i + 1);
               gpibean.setAct_id(3900);
               gpibean.setP1(i + 1);
               gpibean.setP2(bean.getSkillid());
               gpibean.setP3(1);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
           }
         }
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("战斗中技能的排序为当前顺序，如需要设置技能的排序顺序可选择技能后面的数字来设置。");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("例：我的第一个技能为 封印咒 ，当选择后方数字2时，战斗时封印咒会在技能排序的第二位。");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您暂时没有技能可排序，可到菩提处学习技能");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_skillschool_select_cortege4(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int cid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1407);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("技能学校>副将技能学习");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1396);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (site.existSkill()) {
       CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
       if (cortege != null) {
         int role = cortege.getRoletype() % 10;
 
         if (cortege.getSex() == 0)
         {
           if (role == 1)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
 
             gpibean.setContent("您的副将为转职女武士,可以学习[舍命一击],[凌波微步],[排山倒海],[固若金汤]中的三个技能!");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           if (role == 3)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("您的副将为转职女异人,可以学习[妖火燎原],[呼风唤雨],[巫蛊极毒],[毁天灭地]中的三个技能!");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           if (role == 2)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
 
             gpibean.setContent("您的副将为转职女文人,可以学习[画地为牢],[暗渡陈仓],[四面楚歌],[金蝉脱壳]中的三个技能!");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
         }
         else
         {
           if (role == 1)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
 
             gpibean.setContent("您的副将为转职男武士,可以学习[舍命一击],[凌波微步],[力劈华山],[固若金汤]中的三个技能!");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           if (role == 3)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("您的副将为转职男异人,可以学习[妖火燎原],[呼风唤雨],[五雷轰顶],[毁天灭地]中的三个技能!");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           if (role == 2)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
 
             gpibean.setContent("您的副将为转职男文人,可以学习[画地为牢],[暗渡陈仓],[趁火打劫],[金蝉脱壳]中的三个技能!");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
         }
 
         ArrayList list = SkillLogic.getCortegeAllSkill(cortege.getId());
         if (list.size() == 1) {
           UserSkill us = (UserSkill)list.get(0);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(cortege.getName() + "已经拥有" + us.getGrade() + "级" + us.getName() + ",您确定要让" + cortege.getName() + "学习第二个战斗技能吗?");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("确定学习第二个技能");
           gpibean.setAct_id(1396);
           gpibean.setP1(cid);
           gpibean.setP2(4);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         if (list.size() == 2) {
           UserSkill us = (UserSkill)list.get(0);
           UserSkill us2 = (UserSkill)list.get(1);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(cortege.getName() + "已经拥有" + us.getGrade() + "级" + us.getName() + "和" + us2.getGrade() + "级" + us2.getName() + ",您确定要让" + cortege.getName() + "学习第三个战斗技能吗?");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("确定学习第三个技能");
           gpibean.setAct_id(1396);
           gpibean.setP1(cid);
           gpibean.setP2(6);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         if (list.size() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您确定让" + cortege.getName() + "学习战斗技能吗?");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("确定学习");
           gpibean.setAct_id(1396);
           gpibean.setP1(cid);
           gpibean.setP2(3);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         if (list.size() == 3) {
           UserSkill us = (UserSkill)list.get(0);
           UserSkill us2 = (UserSkill)list.get(1);
           UserSkill us3 = (UserSkill)list.get(2);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(cortege.getName() + "已经拥有" + us.getGrade() + "级" + us.getName() + "和" + us2.getGrade() + "级" + us2.getName() + "以及" + us3.getGrade() + "级" + us3.getName() + ",您确定要重新学习战斗技能吗?重新学习会丢失该技能以及该技能的熟练度,并且需要支付50金砖!");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("确定重新学习" + us.getName());
           gpibean.setAct_id(1396);
           gpibean.setP1(cid);
           gpibean.setP2(5);
           gpibean.setP3(us.getSkillid());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("确定重新学习" + us2.getName());
           gpibean.setAct_id(1396);
           gpibean.setP1(cid);
           gpibean.setP2(5);
           gpibean.setP3(us2.getSkillid());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("确定重新学习" + us3.getName());
           gpibean.setAct_id(1396);
           gpibean.setP1(cid);
           gpibean.setP2(5);
           gpibean.setP3(us3.getSkillid());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
     }
     else {
       flag = false;
 
       RequestProcess.send_to_site(req, rps, ses, site);
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestSkillSchool
 * JD-Core Version:    0.6.2
 */