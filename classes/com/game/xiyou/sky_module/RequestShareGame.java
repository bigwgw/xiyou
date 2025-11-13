 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.NpcSort;
 import com.game.xiyou.bean.ShareBean;
 import com.game.xiyou.bean.TalentBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.db.CortegeDAO;
 import com.game.xiyou.db.ShareGameDAO;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.Formulary;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SkillLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.ReqListBean;
 import com.game.xiyou.sky_module.pack.ShareGame_Pack;
 import com.game.xiyou.sky_module.pack.SharePage;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class RequestShareGame
 {
   public static int send_share_game_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     if (!FunctionSettingLogic.getHDStateFromMaster(144)) {
       RequestProcess.sendMsgBox(rps, "该功能暂未开放,敬请期待!");
       return 1;
     }
     if (req.getP1() != 1)
     {
       if (req.getP1() != 2)
       {
         if (req.getP1() == 3) {
           UserRole ur = User.loadUserRole(ses.getRoleid());
           int cid = req.getP2();
           CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
 
           if ((ur != null) && (cortege != null)) {
             int sky_id = RoleLogic.getMerchantUserByRoleid(ses.getRoleid());
             if (sky_id == 0) {
               RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试.");
               return 1;
             }
             TalentBean talent = CortegeLogic.getTalent(cortege.getUpgrade_npc_id(), cortege.getId());
             if (talent == null) {
               talent = new TalentBean();
               talent.setTalent_name("无");
             }
             String param = cortege.getResourceid() + "|等级:" + cortege.getLvl() + "|气血:" + cortege.getHp() + 
               "|法力:" + cortege.getMp() + 
               "|攻击:" + Formulary.calcNpcMaxAp(cortege.getId(), cortege.getLvl(), 
               cortege.getAp_p(), cortege.getCzl(), cortege.getAp_ini()) + 
               "|防御:" + Formulary.calcNpcDf(cortege.getHp_p(), cortege.getLvl()) + 
               "|天赋:" + talent.getTalent_name();
             int share_id = ShareGameDAO.createShareGame(sky_id, SanGuoUtil.SUBAREA_ID, ses.getRoleid(), 
               "[汉风西游]你的小伙伴运气大爆发获得金仙，快来围观吧", param, cid, 1);
             if (share_id > 0)
             {
               String url = "http://111.13.47.42/xiyou_main/share/share.jsp?share_id=" + share_id;
               ShareGame_Pack pack = new ShareGame_Pack();
               pack.setAct_id(6616);
               pack.setShare_id(String.valueOf(share_id));
               pack.setUrl(url);
               pack.setContent("[汉风西游]你的小伙伴运气大爆发获得金仙，快来围观吧");
               pack.setPic("http://111.13.47.42/xiyou_main/share/share.png");
               rps.bufHT.put(Integer.valueOf(6616), pack);
             } else {
               RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试.");
               return 1;
             }
           }
         }
       }
     }
     return 1;
   }
 
   public static int send_share_game_page_state(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     if (!FunctionSettingLogic.getHDStateFromMaster(144)) {
       RequestProcess.sendMsgBox(rps, "该功能暂未开放,敬请期待!");
       return 1;
     }
     String share_id = req.getP_str1();
     int type = req.getP1();
     int state = req.getP2();
     int platform = req.getP3();
 
     ShareGameDAO.updateShareInfoById(Integer.parseInt(String.valueOf(share_id)), type, state, platform);
     if (state == 1)
     {
       ShareBean sbean = ShareGameDAO.selectShareById(Integer.parseInt(share_id));
       if (sbean.getShareType() == 1) {
         CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), sbean.getCortegeid());
         if (cortege.getLvl() == 0)
         {
           CortegeDAO.updateCortegeMqd(sbean.getCortegeid(), 100);
           RequestProcess.sendMsgBox(rps, "分享成功.");
           req.setP1(3);
           req.setP2(cortege.getId());
           send_share_game_page(req, rps, ses);
         } else {
           CortegeDAO.updateCortegeZCD(sbean.getCortegeid(), 0);
           RequestProcess.sendMsgBox(rps, "分享失败0");
         }
       }
     } else if (state == 0) {
       RequestProcess.sendMsgBox(rps, "分享失败.");
     } else if (state == 2) {
       RequestProcess.sendMsgBox(rps, "分享取消.");
     }
     return 1;
   }
 
   public static int send_share_game_info(SanguoRequest req, SanguoResponse rps, Session ses) {
     int type = req.getP1();
     int id = req.getP2();
 
     boolean flag = true;
     switch (type) {
     case 1:
       CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), id);
       if (cortege != null) {
         SharePage pack = new SharePage();
         pack.setPagetype(type);
         pack.setIscortege(1);
         pack.setModeid(cortege.getResourceid());
         pack.setPage("仙宠信息");
         pack.setRoleid(cortege.getId());
         pack.setName(cortege.getName());
         pack.setDescr(cortege.getDescr());
         TalentBean talent = CortegeLogic.getTalent(cortege.getUpgrade_npc_id(), cortege.getId());
         if (talent == null)
           pack.setTailentName("天赋:无");
         else {
           pack.setTailentName("天赋:" + talent.getTalent_name());
         }
         pack.setLvl(cortege.getLvl());
         pack.setRoletype(cortege.getRoletype());
         pack.setTitle(NPCLogic.getNpcSort(cortege.getSort()).getName());
         pack.setRtn_act(0);
         pack.setHeader(cortege.getHeader());
         pack.setOnline(9);
         pack.setHp(cortege.getHp_p());
         pack.setMp(cortege.getMp_p());
         pack.setAp(cortege.getAp_p());
         pack.setSp(cortege.getSp_p());
         pack.setStyle(2);
         pack.setWood(cortege.getWood());
         if (cortege.getSort() == 4) {
           pack.setR(250);
           pack.setG(0);
           pack.setB(0);
         } else if (cortege.getSort() == 5) {
           pack.setR(180);
           pack.setG(180);
           pack.setB(180);
         } else if (cortege.getSort() == 3) {
           pack.setR(250);
           pack.setG(180);
           pack.setB(0);
         }
         ReqListBean content = new ReqListBean();
         ArrayList conlist = new ArrayList();
 
         content = new ReqListBean();
         content.setType(0);
         content.setContent("气血:" + cortege.getHp());
         conlist.add(content);
 
         content = new ReqListBean();
         content.setType(0);
         content.setContent("法力:" + cortege.getMp());
         conlist.add(content);
 
         content = new ReqListBean();
         content.setType(0);
         content.setContent("攻击:" + Formulary.calcNpcMaxAp(cortege.getId(), cortege.getLvl(), cortege.getAp_p(), cortege.getCzl(), cortege.getAp_ini()));
         conlist.add(content);
 
         content = new ReqListBean();
         content.setType(0);
         content.setContent("防御:" + Formulary.calcNpcDf(cortege.getHp_p(), cortege.getLvl()));
         conlist.add(content);
 
         int sp = Formulary.calcNpcMaxSp1(cortege.getId(), cortege.getCzl(), cortege.getSp_p(), cortege.getSp_ini());
 
         UserSkill skillbean = SkillLogic.getCortegeSkillID(cortege.getId());
         if ((skillbean != null) && ((skillbean.getSkillid() == 6) || (skillbean.getSkillid() == 11) || (skillbean.getSkillid() == 12) || (skillbean.getSkillid() == 5) || (skillbean.getSkillid() == 16))) {
           content = new ReqListBean();
           content.setType(0);
           content.setContent("速度:" + sp + "(-" + SanGuoUtil.floatToint(sp * 0.1F) + ")");
           conlist.add(content);
         } else {
           content = new ReqListBean();
           content.setType(0);
           content.setContent("速度:" + sp);
           conlist.add(content);
         }
 
         pack.setModeidTalent(talent.getResourceid());
 
         content = new ReqListBean();
         content.setType(0);
         content.setContent("忠诚度:" + cortege.getZcd());
         conlist.add(content);
 
         pack.setConlist(conlist);
 
         ArrayList actionlist = new ArrayList();
         content = new ReqListBean();
         content.setName("转发炫耀");
         content.setAct_id(6616);
         content.setP1(3);
         content.setP2(id);
         content.setP3(0);
         content.setP4(0);
         content.setP5(0);
         content.setContent("默契度+100");
         actionlist.add(content);
 
         content = new ReqListBean();
         content.setName("继续召唤");
         content.setAct_id(6070);
         content.setP1(432);
         content.setP2(0);
         content.setP3(0);
         content.setP4(0);
         content.setP5(0);
         content.setContent("消耗唤神符*1");
         actionlist.add(content);
         pack.setActionlist(actionlist);
 
         if (flag) {
           rps.bufHT.put(Integer.valueOf(6619), pack);
         }
       }
       break;
     }
 
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestShareGame
 * JD-Core Version:    0.6.2
 */