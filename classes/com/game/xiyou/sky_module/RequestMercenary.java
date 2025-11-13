 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.bean.NPCMercenary;
 import com.game.xiyou.bean.NpcSkill;
 import com.game.xiyou.bean.NpcSort;
 import com.game.xiyou.bean.PlayerMercenary;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.Formulary;
 import com.game.xiyou.logic.Mercenary_Logic;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.SkillLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.ReqListBean;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.game.xiyou.sky_module.pack.Special_Other_User_Info;
 import java.util.ArrayList;
 import java.util.HashMap;
 import java.util.List;
 
 public class RequestMercenary
 {
   public static int send_camp(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
     boolean flag = true;
     int act_type = req.getP1();
     int npc_id = req.getP2();
     int accept_flag = req.getP3();
     int state = req.getP4();
 
     gpPack.setPage_id(4480);
     gpPack.setPage_type(2);
     gpPack.setPage_style(3);
     gpPack.setTitle("神兵大营");
     gpPack.setImgId(0);
 
     gpPack.setRtn_act_id(0);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if ((act_type != 0) && (npc_id > 0)) {
       switch (act_type)
       {
       case 1:
         String strRps = null;
         if (accept_flag == 0)
         {
           NPCMercenary m = Mercenary_Logic.getNpcMercenaryByNpcId(npc_id);
           if (m == null)
           {
             strRps = "对不起，没有该神兵可以雇佣";
             RequestProcess.sendMsgBox(rps, strRps);
           }
           else {
             String str = "雇用该佣兵要花费" + m.getGold() + "金砖";
             flag = false;
             RequestProcess.sendMsgBox_Sel(rps, str, "确定", 4480, 1, npc_id, 1, 0, 0);
           }
         }
         else {
           strRps = Mercenary_Logic.employ(ses.getRoleid(), npc_id);
           RequestProcess.sendMsgBox(rps, strRps);
         }break;
       case 2:
         if (state == 2) {
           PlayerMercenary pm = Mercenary_Logic.getPlayerMercenaryFightingNpcInfo(ses.getRoleid());
           if (pm != null)
           {
             RequestProcess.sendMsgBox(rps, "您已经有1位神兵出战,不能设置1位以上的神兵出战");
             break;
           }
           List cortege_list = CortegeLogic.getPlayerFightCortege(ses.getRoleid());
           if (cortege_list.size() >= 3)
           {
             RequestProcess.sendMsgBox(rps, "您已经有3位副将出战,神兵将不会出战");
           }
         }
         Mercenary_Logic.updatePlayerMercenaryState(ses.getRoleid(), npc_id, state);
         break;
       }
 
     }
 
     gpPack.list = RequestTab.mercenary_tab(req, rps, ses);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_mercenary_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     Special_Other_User_Info pack = new Special_Other_User_Info();
     int cid = req.getP1();
 
     boolean flag = true;
     if (cid > 0) {
       try {
         NPCMercenary mercenary = Mercenary_Logic.getNpcMercenaryByNpcId(cid);
         if (mercenary != null) {
           pack.setIscortege(1);
           pack.setModeid(mercenary.getResourceid());
           pack.setPage("神兵信息");
           pack.setRoleid(cid);
           pack.setName(mercenary.getName());
           pack.setLvl(mercenary.getLvl());
           pack.setRoletype(mercenary.getRoletype());
           pack.setTitle(NPCLogic.getNpcSort(mercenary.getSort()).getName());
           pack.setHeader(mercenary.getHeader());
           pack.setOnline(9);
           pack.setHp(mercenary.getHp_p());
           pack.setMp(mercenary.getMp_p());
           pack.setAp(mercenary.getAp_p());
           pack.setSp(mercenary.getSp_p());
           pack.setStyle(2);
           pack.setWood(mercenary.getWood());
           pack.setRtn_act(4480);
           pack.setP1(0);
           pack.setP2(0);
           pack.setP3(0);
           pack.setP4(0);
           pack.setP5(0);
 
           if (mercenary.getSort() == 4) {
             pack.setR(250);
             pack.setG(0);
             pack.setB(0);
           } else if (mercenary.getSort() == 5) {
             pack.setR(180);
             pack.setG(180);
             pack.setB(180);
           } else if (mercenary.getSort() == 3) {
             pack.setR(250);
             pack.setG(180);
             pack.setB(0);
           }
           ReqListBean content = new ReqListBean();
           ArrayList conlist = new ArrayList();
 
           int max_hp = Formulary.calcMercenaryMaxHp(mercenary.getLvl(), mercenary.getHp_p(), mercenary.getCzl(), 
             mercenary.getHp_ini_max());
           content = new ReqListBean();
           content.setType(0);
           content.setContent("气血:" + mercenary.getHp() + "/" + max_hp);
           conlist.add(content);
 
           int max_mp = Formulary.calcNpcMaxMp(mercenary.getLvl(), mercenary.getMp_p(), mercenary.getCzl(), mercenary
             .getMp_ini_max());
           content = new ReqListBean();
           content.setType(0);
           content.setContent("法力:" + mercenary.getMp() + "/" + max_mp);
           conlist.add(content);
 
           int ap = Formulary.calcMercenaryMaxAp(mercenary.getLvl(), mercenary.getAp_p(), mercenary.getCzl(), mercenary
             .getAp_ini_max());
           content = new ReqListBean();
           content.setType(0);
           content.setContent("攻击:" + ap);
           conlist.add(content);
 
           content = new ReqListBean();
           content.setType(0);
           content.setContent("防御:" + Formulary.calcNpcDf(mercenary.getHp_p(), mercenary.getLvl()));
           conlist.add(content);
 
           int sp = Formulary.calcMercenaryMaxSp(mercenary.getCzl(), mercenary.getSp_p(), mercenary.getSp_ini_max());
           content = new ReqListBean();
           content.setType(0);
           content.setContent("速度:" + sp);
           conlist.add(content);
 
           UserSkill skill = null;
           List skill_id_list = NPCLogic.getMissionNpcSkillId(mercenary.getNpcid());
           if (skill_id_list != null)
           {
             if (skill_id_list.size() > 0) {
               for (NpcSkill skill_id : skill_id_list)
               {
                 skill = SkillLogic.getNpcSkillBySkillid(mercenary.getNpcid(), skill_id.getSkillid());
                 if (skill != null) {
                   content = new ReqListBean();
                   content.setType(0);
                   content.setContent("技能:(" + skill.getGrade() + "级)" + skill.getName());
                   conlist.add(content);
                 }
               }
             }
             else
             {
               content = new ReqListBean();
               content.setType(0);
               content.setContent("技能:无");
               conlist.add(content);
             }
 
           }
 
           int[] ppa = { mercenary.getHp_p(), mercenary.getMp_p(), mercenary.getAp_p(), mercenary.getSp_p() };
           int[] ppa_t = { 0, 1, 2, 3 };
 
           for (int j = 0; j < ppa.length; j++)
           {
             for (int z = 0; z < ppa.length; z++)
             {
               if ((j != z) && (ppa[j] > ppa[z]))
               {
                 int t = ppa[z];
                 ppa[z] = ppa[j];
                 ppa[j] = t;
 
                 t = ppa_t[z];
                 ppa_t[z] = ppa_t[j];
                 ppa_t[j] = t;
               }
             }
 
           }
 
           if (ppa[0] == mercenary.getLvl() * 5)
           {
             switch (ppa_t[0])
             {
             case 0:
               content = new ReqListBean();
               content.setType(0);
               content.setContent("战斗风格:气血型");
               conlist.add(content);
               break;
             case 1:
               content = new ReqListBean();
               content.setType(0);
               content.setContent("战斗风格:法力型");
               conlist.add(content);
               break;
             case 2:
               content = new ReqListBean();
               content.setType(0);
               content.setContent("战斗风格:攻击型");
               conlist.add(content);
               break;
             case 3:
               content = new ReqListBean();
               content.setType(0);
               content.setContent("战斗风格:速度型");
               conlist.add(content);
             default:
               break;
             }
           }
           else {
             String[] t_name = { "血", "法", "攻", "速" };
             content = new ReqListBean();
             content.setType(0);
             if (ppa_t[0] == mercenary.getLvl())
               content.setContent("战斗风格:无");
             else {
               content.setContent("战斗风格:" + t_name[ppa_t[0]] + t_name[ppa_t[1]] + "型");
             }
             conlist.add(content);
           }
 
           content = new ReqListBean();
           content.setType(0);
           content.setContent("行为:" + mercenary.getDescr());
           conlist.add(content);
           pack.setConlist(conlist);
         }
         else {
           flag = false;
           RequestProcess.sendMsgBox(rps, "没有该神兵");
         }
       } catch (Exception e) {
         e.printStackTrace();
       }
     }
     else {
       flag = false;
       RequestProcess.sendMsgBox(rps, "请重新查看神兵详细");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(780), pack);
     }
     return 1;
   }
 
   public static int send_mercenary_help_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     gpPack.setPage_id(4482);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("神兵介绍");
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(13);
     gpibean.setIs_NewLine(1);
     gpibean.setContent("神兵功能简介：");
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(13);
     gpibean.setIs_NewLine(1);
     gpibean.setContent("1.每个神兵都有自己独特的能力,且自行战斗,不受玩家控制.");
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(13);
     gpibean.setIs_NewLine(1);
     gpibean.setContent("2.神兵只出现在对野怪的战斗中,若阵亡，下次战斗自动复活并补满气血.");
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(13);
     gpibean.setIs_NewLine(1);
     gpibean.setContent("3.15级以上40级以下玩家可以雇佣神兵哦.");
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestMercenary
 * JD-Core Version:    0.6.2
 */