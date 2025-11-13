 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.SkillBean;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.fight.SkillEffect;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.SkillLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_List_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_TAB;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class RequestMySkill
 {
   public static int send_skill_user_skill(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int type = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(2050);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("技能");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
     gpPack.setPage_tab(1);
     gpPack.setPage_action(1);
 
     gpPack.setRtn_act_id(1000);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (type != 0) {
       gpPack.setPage_tab(type);
     }
 
     gpPack.list = RequestTab.skill(req, rps, ses);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_skill_skillinfo(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int skillid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(2051);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(2050);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     UserSkill skill = SkillLogic.getUserSkillBySkillid(ses.getRoleid(), skillid);
 
     if (skill != null) {
       gpPack.setTitle(skill.getName());
 
       if (skill.getEffecttype() == SkillEffect.EFFECTTYPE_HUAJING) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("级别:" + skill.getGrade() + "级化境");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("级别:" + skill.getGrade() + "级");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("熟练度:" + skill.getUseCount());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       MyGoodsBean mgb = null;
       int gid = 0;
       if (skill.getGrade() == 1) {
         mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 131);
         gid = 131;
       }
       if (skill.getGrade() == 2) {
         mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 132);
         gid = 132;
       }
       if (skill.getGrade() == 3) {
         mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 133);
         gid = 133;
       }
       if (skill.getGrade() == 4) {
         mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 134);
         gid = 134;
       }
       if (skill.getGrade() == 5) {
         mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 135);
         gid = 135;
       }
       if (skill.getEffecttype() == 1) {
         mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 135);
         gid = 135;
       }
       if (mgb == null) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("提高熟练度");
         gpibean.setAct_id(1103);
         gpibean.setP1(gid);
         gpibean.setP2(1);
         gpibean.setP3(4);
         gpibean.setP4(skillid);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("提高熟练度");
         gpibean.setAct_id(2009);
         gpibean.setP1(gid);
         gpibean.setP2(-9);
         gpibean.setP3(skillid);
         gpibean.setP4(9);
         gpibean.setP5(1);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       if (skill.getEffecttype() == SkillEffect.EFFECTTYPE_HUAJING) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("消耗法力:一次" + SkillLogic.getHuaJingSkillNeedMp(User.getRoleType(ses.getSid()), skill.getGrade(), skill.getUseCount()));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("消耗法力:一次" + SkillLogic.getSkillNeedMp(User.getRoleType(ses.getSid()), skill.getGrade(), skill.getUseCount()));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("当前效果:" + SkillEffect.getCurSkillEffect(skill.getSkillid(), skill.getGrade(), skill.getUseCount(), skill.getEffecttype(), User.getRoleType(ses.getSid()), User.getMp(ses.getSid())));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       if (skill.getSkillid() == 1)
       {
         int ap = User.getAp(ses.getSid());
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("加成效果:" + SanGuoUtil.floatToint(ap * 0.5F));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else if (skill.getTypeid() == 2)
       {
         int mp_p = User.getMp_p(ses.getSid());
         if (mp_p > 320) {
           mp_p = 320;
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("慧根加成:" + Math.round(20.0F * (mp_p / 320.0F)) + "%");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else if (skill.getTypeid() == 3) {
         int mp_p = User.getMp_p(ses.getSid());
         String str = SkillEffect.getCurSkillEffect(skill.getSkillid(), 
           skill.getGrade(), skill.getUseCount(), skill.getEffecttype(), User.getRoleType(ses.getSid()), 
           User.getMp(ses.getSid()));
         int hurt = 0;
         try {
           hurt = Integer.valueOf(str).intValue();
         } catch (Exception e) {
           hurt = 0;
         }
         if (mp_p > 320) {
           mp_p = 320;
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("慧根加成:" + SanGuoUtil.floatToint(hurt * (0.2F * (mp_p / 320.0F))));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果:" + skill.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("技能效果:");
 
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       ArrayList list = gpPack.getList();
       gpPack.setList(send_skill_jnxg(req, rps, ses, list, skillid));
     } else {
       flag = false;
       RequestProcess.sendMsgBox(rps, "你没学该技能");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static ArrayList<GLN_Page_Item_Bean> send_skill_jnxg(SanguoRequest req, SanguoResponse rps, Session ses, ArrayList<GLN_Page_Item_Bean> list, int skillid)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     if (skillid == 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("0");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
     } else if (skillid == 1)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1级效果=对单一目标造成600-2600伤害,自身损血1-2000");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2级效果=对单一目标造成1600-5600伤害,自身损血1-4000");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3级效果=对单一目标造成2800-8800伤害,自身损血1-6000");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("4级效果=对单一目标造成4200-12200伤害,自身损血1-8000");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("5级效果=对单一目标造成6000-16000伤害,自身损血1-10000");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("化境效果:对单一目标造成伤害17000-22000,自身损血1-12500");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("介绍:佛门禅宗秘术，虽威力惊人但也会有损自身气血，非到万不得已，不可轻易使用。");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("说明:自己损血对敌人进行强力打击，忽略对方防御力及物理抗性，熟练度越高自身损血越多威力越大，自己攻击力的一半也将附加增大技能的伤害效果。熟练度越高威力越大，会受到“抗舍生”抗性的抵抗降低伤害效果。");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
     }
     else if (skillid == 2) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("0");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
     } else if (skillid == 3) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1级效果=对每个目标造成400-900伤害");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2级效果=对每个目标造成900-1900伤害");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3级效果=对每个目标造成1100-2600伤害");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("4级效果=对每个目标造成2000-4000伤害");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("5级效果=对每个目标造成2500-5000伤害");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3目标:3级技能,技能熟练度达到5000");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("4目标:5级技能,技能熟练度达到15000");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("化境效果:对每个目标造成5500-8000伤害");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("注:熟练度越高威力越大,会受到'抗飞砂'抗性的影响降低伤害效果");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
     }
     else if (skillid == 4) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("0");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
     } else if (skillid == 5) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1级效果=对每个目标的计策成功率50-55%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2级效果=对每个目标的计策成功率50-60%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3级效果=对每个目标的计策成功率50-65%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("4级效果=对每个目标的计策成功率50-70%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("5级效果=对每个目标的计策成功率50-75%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("化境效果:对每个目标的计策成功率80-90%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2目标:2级技能,技能熟练度达到1500");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3目标:3级技能,技能熟练度达到5000");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("注:熟练度越高越容易使敌人中咒，会受到“抗定身”抗性的抵抗降低咒语成功率.");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
     } else if (skillid == 6) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1级效果=1目标，3回合，各目标计策成功率30-35%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2级效果=2目标，3回合，各目标计策成功率30-40%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3级效果=3目标，4回合，各目标计策成功率30-45%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("4级效果=4目标，4回合，各目标计策成功率30-50%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("5级效果=4目标，5回合，各目标计策成功率30-55%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("化境效果:4目标，5回合，各目标计策成功率60-65%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("注:熟练度越高隐藏数据的成功率越高.");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
     }
     else if (skillid == 7) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1级效果=速度提升0-1.6%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2级效果=速度提升1.6-3.2%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3级效果=速度提升3.2-4.8%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("4级效果=速度提升4.8-6.4%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("5级效果=速度提升6.4-8%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("化境效果:速度提升8-10%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("注:熟练度越高提升效果越明显");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
     }
     else if (skillid == 8) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1级效果=对每个目标造成400-900伤害");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2级效果=对每个目标造成900-1900伤害");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3级效果=对每个目标造成1100-2600伤害");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("4级效果=对每个目标造成2000-4000伤害");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("5级效果=对每个目标造成2500-5000伤害");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("化境效果:对每个目标造成5500-8000伤害");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3目标:3级技能,技能熟练度达到5000");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("4目标:5级技能,技能熟练度达到15000");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("注:熟练度越高威力越大,会受到'抗真火'抗性的影响降低伤害效果");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
     } else if (skillid == 9)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1级效果=伤害50并额外损耗目标11-14%的气血和法力值");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2级效果=伤害100并额外损耗目标12-18%的气血和法力值");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3级效果=伤害150并额外损耗目标13-22%的气血和法力值");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("4级效果=伤害200并额外损耗目标14-26%的气血和法力值");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("5级效果=伤害250并额外损耗目标15-30%的气血和法力值");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("化境效果:伤害300并额外损耗目标31-33%的气血和法力值");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3目标:4级技能,技能熟练度达到10000");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("注:熟练度越高威力越大，按比例发挥威力的技能，越早使用效果越明显");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
     }
     else if (skillid == 10) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1级效果=伤害100并额外损耗目标17-21%的气血和法力值");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2级效果=伤害200并额外损耗目标19-27%的气血和法力值");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3级效果=伤害300并额外损耗目标21-33%的气血和法力值");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("4级效果=伤害400并额外损耗目标23-39%的气血和法力值");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("5级效果=伤害500并额外损耗目标25-45%的气血和法力值");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("化境效果:伤害600并额外损耗每目标47-50%的气血和法力值");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("注:熟练度越高威力越大，按比例发挥威力的技能，越早使用效果越明显");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
     } else if (skillid == 11) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1级效果=计策成功率60-65%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2级效果=计策成功率60-70%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3级效果=计策成功率60-75%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("4级效果=计策成功率60-80%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("5级效果=计策成功率60-85%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("化境效果:对每个目标的计策成功率90-100%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("注:熟练度越高越容易使敌人中咒，会受到“抗乱魂”抗性的抵抗降低咒语成功率.");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
     }
     else if (skillid == 12) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1级效果=计策成功率60-65%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2级效果=计策成功率60-70%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3级效果=计策成功率60-75%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("4级效果=计策成功率60-80%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("5级效果=计策成功率60-85%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("化境效果:对每个目标的计策成功率90-100%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("注:熟练度越高越容易使敌人中计，会受到“抗封印”抗性的抵抗降低咒语成功率.");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
     }
     else if (skillid == 13) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1级效果=对单一目标造成600-1800伤害");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2级效果=对单一目标造成1600-4000伤害");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3级效果=对单一目标造成2800-6400伤害");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("4级效果=对单一目标造成4200-9000伤害");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("5级效果=对单一目标造成6000-12000伤害");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("化境效果:对单一目标造成13000-18000伤害");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("注:熟练度越高威力越大,会受到'抗雷霆'抗性的影响降低伤害效果.");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
     }
     else if (skillid == 14) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1级效果=毒2回合,每回合对每目标造成200-450伤害,其后每回合衰减25%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2级效果=毒2回合,每回合对每目标造成450-950伤害,其后每回合衰减25%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3级效果=毒3回合,每回合对每目标造成550-1300伤害,其后每回合衰减25%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("4级效果=毒3回合,每回合对每目标造成1000-2000伤害,其后每回合衰减25%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("5级效果=毒3回合,每回合对每目标造成1250-2500伤害,其后每回合衰减25%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("化境效果:每回合对每目标造成3000-4000伤害,其后每回合衰减25%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3目标:3级技能,技能熟练度达到5000");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("4目标:5级技能,技能熟练度达到15000");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("注:熟练度越高威力越大,会受到'抗万毒'抗性的影响降低伤害效果.");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
     }
     else if (skillid == 15) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1级效果=使2目标获得200防御力附加1-3%抗物理和1-2%抗法术");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2级效果=使2目标获得400防御力附加1-6%抗物理和1-4%抗法术");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3级效果=使3目标获得600防御力附加1-9%抗物理和1-6%抗法术");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("4级效果=使3目标获得800防御力附加1-12%抗物理和1-8%抗法术");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("5级效果=使4目标获得1000防御力附加1-15%抗物理和1-10%抗法术");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("化境效果=使4目标获得1000防御力附加15-20%抗物理和12-15%抗法术");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("注:熟练度越高抗性越强,有效降低仙人技能成功率和妖魔的法术伤害.");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
     }
     else if (skillid == 16) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1级效果=解除计策成功率25-30%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2级效果=解除计策成功率25-35%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3级效果=解除计策成功率25-40%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("4级效果=解除计策成功率25-45%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("5级效果=解除计策成功率25-50%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("化境效果=解除计策成功率55-60%");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("注:熟练度越高越解除计策成功率就越高.");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
     }
     else if (skillid == 17)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1级效果=对主目标造成600-1800伤害,其他目标受到400-900溅射伤害");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2级效果=对主目标造成1600-4000伤害,其他目标受到900-1900溅射伤害");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3级效果=对主目标造成2800-6400伤害,其他目标受到1100-2600溅射伤害");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("4级效果=对主目标造成4200-9000伤害,其他目标受到2000-4000溅射伤害");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("5级效果=对主目标造成6000-12000伤害,其他目标受到2500-5000溅射伤害");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("化境效果=对主目标造成13000-18000伤害,其他目标受到5500-8000溅射伤害");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("注:熟练度越高威力越大,会受到'抗雷霆'抗性的影响降低伤害效果.");
       gpibean.setIs_NewLine(1);
       list.add(gpibean);
     }
 
     return list;
   }
 
   public static int send_skill_jnsm(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(2052);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("技能说明");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(2050);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("每个技能共分5级,每级的熟练度上限为6000,熟练度总上限为30000.熟练度越高技能效果越明显.当玩家达到90级并且达到熟练度上限时则此技能达到化境阶段,技能效果达到巅峰.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("金刚技能介绍");
     gpibean.setAct_id(2055);
     gpibean.setP1(1);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("仙人技能介绍");
     gpibean.setAct_id(2055);
     gpibean.setP1(2);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("妖魔技能介绍");
     gpibean.setAct_id(2055);
     gpibean.setP1(3);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_skill_jnjs(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int typeid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(2055);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
     gpPack.setPage_tab(1);
     gpPack.setPage_action(1);
 
     gpPack.setRtn_act_id(2052);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if ((typeid > 3) || (typeid < 1))
       typeid = 1;
     else {
       gpPack.setPage_tab(typeid);
     }
 
     tab = new GLN_TAB();
     tab.setPage_id(1);
     tab.setPage_type(1);
     tab.setPage_style(3);
     tab.setTitle("金刚技能");
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("佛光普照(男)");
     gpibean.setAct_id(2054);
     gpibean.setP1(10);
     gpibean.setP2(typeid);
     gpibean.setIs_NewLine(1);
     tab.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("如来神掌(女)");
     gpibean.setAct_id(2054);
     gpibean.setP1(9);
     gpibean.setP2(typeid);
     gpibean.setIs_NewLine(1);
     tab.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("金刚护体");
     gpibean.setAct_id(2054);
     gpibean.setP1(15);
     gpibean.setP2(typeid);
     gpibean.setIs_NewLine(1);
     tab.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("舍生取义");
     gpibean.setAct_id(2054);
     gpibean.setP1(1);
     gpibean.setP2(typeid);
     gpibean.setIs_NewLine(1);
     tab.list.add(gpibean);
 
     tablist.add(tab);
 
     tab = new GLN_TAB();
     tab.setPage_id(2);
     tab.setPage_type(1);
     tab.setPage_style(3);
     tab.setTitle("仙人技能");
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("乱魂咒(男)");
     gpibean.setAct_id(2054);
     gpibean.setP1(11);
     gpibean.setP2(typeid);
     gpibean.setIs_NewLine(1);
     tab.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("封印咒(女)");
     gpibean.setAct_id(2054);
     gpibean.setP1(12);
     gpibean.setP2(typeid);
     gpibean.setIs_NewLine(1);
     tab.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("隐身咒");
     gpibean.setAct_id(2054);
     gpibean.setP1(6);
     gpibean.setP2(typeid);
     gpibean.setIs_NewLine(1);
     tab.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("定身咒");
     gpibean.setAct_id(2054);
     gpibean.setP1(5);
     gpibean.setP2(typeid);
     gpibean.setIs_NewLine(1);
     tab.list.add(gpibean);
 
     tablist.add(tab);
 
     tab = new GLN_TAB();
     tab.setPage_id(3);
     tab.setPage_type(1);
     tab.setPage_style(3);
     tab.setTitle("妖魔技能");
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("雷霆万钧(男)");
     gpibean.setAct_id(2054);
     gpibean.setP1(13);
     gpibean.setP2(typeid);
     gpibean.setIs_NewLine(1);
     tab.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("万毒攻心(女)");
     gpibean.setAct_id(2054);
     gpibean.setP1(14);
     gpibean.setP2(typeid);
     gpibean.setIs_NewLine(1);
     tab.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("飞砂走石");
     gpibean.setAct_id(2054);
     gpibean.setP1(3);
     gpibean.setP2(typeid);
     gpibean.setIs_NewLine(1);
     tab.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("三昧真火");
     gpibean.setAct_id(2054);
     gpibean.setP1(8);
     gpibean.setP2(typeid);
     gpibean.setIs_NewLine(1);
     tab.list.add(gpibean);
 
     tablist.add(tab);
 
     gpPack.list = tablist;
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_skill_jnxx(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int skillid = req.getP1();
     int typeid = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(2054);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SkillBean bean = SkillLogic.getSkillInfo(skillid);
     if (bean != null) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("名称:" + bean.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String str = "";
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       if (bean.getSkillid() > 9) {
         str = "350" + bean.getSkillid();
         gpibean.setContent(str + "1");
       } else {
         str = "3500" + bean.getSkillid();
         gpibean.setContent(str + "1");
       }
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpPack.setTitle(bean.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("  " + bean.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("技能效果列表");
 
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       ArrayList list = gpPack.getList();
       gpPack.setList(send_skill_jnxg(req, rps, ses, list, skillid));
     }
     else {
       flag = false;
       RequestProcess.sendMsgBox(rps, "没有该技能");
     }
     gpPack.setRtn_act_id(2055);
     gpPack.setRtn_p1(bean.getTypeid());
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestMySkill
 * JD-Core Version:    0.6.2
 */