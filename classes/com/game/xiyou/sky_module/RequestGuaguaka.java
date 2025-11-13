 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.HDNpcBean;
 import com.game.xiyou.logic.HDLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GuaGuaKaLog;
 import com.game.xiyou.mtk.bean.GuaGuaKa_Info;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class RequestGuaguaka
 {
   public static String[] prizes_name = { "封神榜", "救命毫毛", "10级银矿", "10级金矿", "直升一级卡", 
     "50w经验", "30w经验", "10w经验", "五级灵珠50", "四级灵珠50", "特级仙宠金丹30", "高级仙宠金丹30", "初级仙宠金丹30", 
     "9888金砖", "7888金砖", "5888金砖", "3888金砖", "2666金砖", "1300金砖", "1000金砖" };
 
   public static int send_jjsz_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       HDNpcBean npcBean = HDLogic.getHDNpcInfoById(9);
       if (npcBean == null) {
         RequestProcess.sendSiteInfo(req, rps, ses);
         return 1;
       }
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
       gpPack.setPage_id(6013);
 
       gpPack.setPage_type(1);
 
       gpPack.setTitle(npcBean.getName());
 
       gpPack.setImgId(0);
 
       gpPack.setPage_style(3);
 
       gpPack.setRtn_act_id(0);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       GuaGuaKa_Info ggk_info = MTK_Logic.get_guaguaka_info(ses.getRoleid());
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       gpibean.setContent("110255");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setIs_NewLine(0);
       gpibean.setContent("   " + npcBean.getTitle());
       gpPack.list.add(gpibean);
 
       if (ggk_info == null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("领取刮刮卡");
         gpibean.setIs_NewLine(1);
         gpibean.setAct_id(6014);
         gpPack.list.add(gpibean);
       }
 
       if (ggk_info != null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("您目前持有的刮刮卡是" + prizes_name[ggk_info.getCard_type()] + ",请留意开奖时间以免错过机会");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (User.getLvl(ses.getSid()) < 30)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(12);
           gpibean.setContent("参加刮刮卡开奖活动");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(12);
           gpibean.setContent("需要达到30级,请您多多努力啊.");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
       else
       {
         GuaGuaKaLog ggk_bean2 = MTK_Logic.get_guaguaka_log(req.getAccount_id());
         if (ggk_bean2 != null)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您在" + ggk_bean2.getSubarea_name() + "区的角色");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(ggk_bean2.getRole_name() + "(" + ggk_bean2.getRole_id() + ")");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("已经领取了刮刮卡.");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("奖品列表");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(6015);
       gpPack.list.add(gpibean);
 
       RequestActivity.HDExplain(gpibean, gpPack, npcBean.getDescr());
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     }
 
     return 1;
   }
 
   public static int send_get_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
       gpPack.setPage_id(6014);
 
       gpPack.setPage_type(1);
 
       gpPack.setTitle("领取刮刮卡");
 
       gpPack.setPage_style(3);
 
       gpPack.setRtn_act_id(6013);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       int r = MTK_Logic.do_get_guaguaka(req, ses);
       GuaGuaKaLog ggk_bean = null;
 
       if (r == -2)
       {
         ggk_bean = MTK_Logic.get_guaguaka_log(req.getAccount_id());
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("您的账号已经领取过刮刮卡了,不能重复领取.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您当前的刮刮卡在" + ggk_bean.getSubarea_name() + "." + ggk_bean.getRole_name() + "(" + ggk_bean.getRole_id() + ")账号中.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if ((ggk_bean.getSubarea_id() == SanGuoUtil.getSubAreaId()) && (ggk_bean.getRole_id() == ses.getRoleid()))
         {
           GuaGuaKa_Info ggk_info = MTK_Logic.get_guaguaka_info(ses.getRoleid());
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("您的持有的是" + prizes_name[ggk_info.getCard_type()] + "刮刮卡,请留意开奖时间以免错过机会.");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
       else if (r == -9)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("系统忙,请稍后再试.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if ((r >= 0) && (r < prizes_name.length))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("恭喜您抽中:" + prizes_name[r] + "刮刮卡");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("开奖说明：");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("1.敬请关注开奖活动时间,届时激活幸运号码,数字最高的3个玩家可以获得刮刮卡上的奖品");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("2.请务必于开奖时间以前达到30级的开奖活动参与资格!");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("系统忙,请稍后再试.(" + r + ")");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     }
 
     return 1;
   }
 
   public static int send_prize_list_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
       gpPack.setPage_id(6015);
 
       gpPack.setPage_type(2);
 
       gpPack.setTitle("奖品列表");
 
       gpPack.setPage_style(3);
 
       gpPack.setRtn_act_id(6013);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       for (int i = 0; i < prizes_name.length; i++)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent(prizes_name[i]);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     }
 
     return 1;
   }
 
   public static int send_help_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       HDNpcBean npcBean = HDLogic.getHDNpcInfoById(10);
       if (npcBean == null) {
         RequestProcess.sendSiteInfo(req, rps, ses);
         return 1;
       }
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
       gpPack.setPage_id(6019);
 
       gpPack.setPage_type(1);
 
       gpPack.setTitle("活动介绍");
 
       gpPack.setPage_style(3);
 
       gpPack.setRtn_act_id(6016);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       RequestActivity.HDExplain(gpibean, gpPack, npcBean.getDescr());
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     }
 
     return 1;
   }
 
   public static int send_wait_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
       gpPack.setPage_id(6017);
 
       gpPack.setPage_type(1);
 
       gpPack.setTitle("刮开刮刮卡");
 
       gpPack.setPage_style(3);
 
       gpPack.setRtn_act_id(6016);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       if (User.getLvl(req.getSid()) < 30)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(12);
         gpibean.setContent("级别不够!");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("需要30级才能刮开刮刮卡获取幸运号码");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("晚上20-21点开奖,如果级别不够将丧失获奖资格,请尽快升至30级.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("未到开奖时间");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("需要在晚20-21点，活动的开奖时间才可以获取幸运号码，请您牢记开奖时间切勿错过.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     }
 
     return 1;
   }
 
   public static int send_kjsz_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       HDNpcBean npcBean = HDLogic.getHDNpcInfoById(10);
       if (npcBean == null) {
         RequestProcess.sendSiteInfo(req, rps, ses);
         return 1;
       }
 
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
       gpPack.setPage_id(6016);
 
       gpPack.setPage_type(1);
 
       gpPack.setTitle(npcBean.getName());
 
       gpPack.setImgId(0);
 
       gpPack.setPage_style(3);
 
       gpPack.setRtn_act_id(0);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setIs_NewLine(1);
       gpibean.setContent("   " + npcBean.getTitle());
       gpPack.list.add(gpibean);
 
       if (!SanGuoUtil.SKY_ZNQ_KJED)
       {
         GuaGuaKa_Info ggk_info = MTK_Logic.get_guaguaka_info(ses.getRoleid());
 
         if ((ggk_info != null) && (ggk_info.getState() == 0))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("刮开刮刮卡");
           gpibean.setIs_NewLine(1);
           gpibean.setAct_id(6017);
           gpPack.list.add(gpibean);
         }
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("我的刮刮卡");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(6018);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("活动介绍");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(6019);
       gpPack.list.add(gpibean);
 
       if ((SanGuoUtil.SKY_ZNQ_KJING) || (SanGuoUtil.SKY_ZNQ_KJED))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(99);
         gpibean.setContent("");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (SanGuoUtil.SKY_ZNQ_KJING)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("目前获奖数字最高的3位玩家是:");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("恭喜以下三位幸运玩家获得本次活动的刮刮卡大奖！");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         ArrayList list = MTK_Logic.get_ggk_list();
         if ((list != null) && (list.size() > 0))
         {
           for (int i = 0; i < list.size(); i++)
           {
             GuaGuaKa_Info ggk_b = (GuaGuaKa_Info)list.get(i);
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(ggk_b.getName());
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(780);
             gpibean.setP1(ggk_b.getRole_id());
             gpibean.setP2(6016);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("(号码" + ggk_b.getNum() + ")");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
 
         }
 
       }
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     }
 
     return 1;
   }
 
   public static int send_jhGGK_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       if (!SanGuoUtil.SKY_ZNQ_KJING)
       {
         return send_wait_page(req, rps, ses);
       }
 
       GuaGuaKa_Info ggk_info = MTK_Logic.get_guaguaka_info(ses.getRoleid());
 
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
       gpPack.setPage_id(6017);
 
       gpPack.setPage_type(1);
 
       gpPack.setTitle("刮开刮刮卡");
 
       gpPack.setPage_style(3);
 
       gpPack.setRtn_act_id(6016);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       if (ggk_info.getState() == 0)
       {
         if (User.getLvl(ses.getSid()) >= 30)
         {
           int r = MTK_Logic.do_jh_ggk(ses.getRoleid());
           if (r == 1)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("您已经刮开刮刮卡,获得幸运数字" + ggk_info.getNum() + ",请您耐心等待,到活动结束时,如果您的幸运号是分区最高的3个之一,将可以联系客服兑换刮刮卡上的奖品.");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           else if (r == -2)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("您的刮刮卡已经刮开,请等待活动结束.");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           else
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("系统忙,请稍后再试");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("您的等级不足30级,必须到达30级才能刮开刮刮卡.");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("您的刮刮卡已刮开,请等待活动结束.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     }
 
     return 1;
   }
 
   public static int send_myGGK_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       GuaGuaKa_Info ggk_info = MTK_Logic.get_guaguaka_info(ses.getRoleid());
 
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
       gpPack.setPage_id(6018);
 
       gpPack.setPage_type(1);
 
       gpPack.setTitle("我的刮刮卡");
 
       gpPack.setPage_style(3);
 
       gpPack.setRtn_act_id(6016);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       if (ggk_info != null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent(prizes_name[ggk_info.getCard_type()] + "刮刮卡");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (ggk_info.getState() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("状态:未刮开");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else if (ggk_info.getState() == 1)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("状态:已刮开");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("幸运数字:" + ggk_info.getNum());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           if (SanGuoUtil.SKY_ZNQ_KJED)
           {
             if (checkIsTop3(ses.getRoleid()))
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("恭喜您的幸运号码进入前3名获得兑奖资格,您可以联系客服兑换您刮刮卡上的奖品.");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
             else
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("您的号码没能排进前3名,但您获得了100金砖纪念奖一份!");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取100金砖纪念奖");
               gpibean.setIs_NewLine(1);
               gpibean.setAct_id(6020);
               gpPack.list.add(gpibean);
             }
           }
 
         }
         else if (ggk_info.getState() == 2)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("状态:已领奖");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("幸运数字:" + ggk_info.getNum());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("说明：需要在晚上20-21点参加刮刮卡活动,届时全区幸运号码最高的3名玩家将获得兑换刮刮卡上的奖品.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         GuaGuaKaLog ggk_bean = MTK_Logic.get_guaguaka_log(req.getAccount_id());
         if (ggk_bean != null)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您当前的刮刮卡在" + ggk_bean.getSubarea_name() + "." + ggk_bean.getRole_name() + "(" + ggk_bean.getRole_id() + ")账号中.请登陆该角色进行刮刮卡活动.");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您没持有刮刮卡");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     }
 
     return 1;
   }
 
   public static int send_lj_100G_page(SanguoRequest req, SanguoResponse rps, Session ses) {
     try {
       if (!SanGuoUtil.SKY_ZNQ_KJED) {
         RequestProcess.sendMsgBox(rps, "活动已结束!");
         RequestProcess.sendSiteInfo(req, rps, ses);
         return 1;
       }
       GuaGuaKa_Info ggk_info = MTK_Logic.get_guaguaka_info(ses.getRoleid());
 
       if (ggk_info == null) return 1;
 
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
       gpPack.setPage_id(6020);
 
       gpPack.setPage_type(1);
 
       gpPack.setTitle("我的刮刮卡");
 
       gpPack.setPage_style(3);
 
       gpPack.setRtn_act_id(6016);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       if (ggk_info.getState() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您的刮刮卡未被刮开,无法领奖");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (ggk_info.getState() == 2)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您已经领取了刮刮卡奖励,不能重复领取");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (ggk_info.getState() == 1)
       {
         int r = MTK_Logic.do_lj_100_ggk(ses.getRoleid());
         if (r == 1)
         {
           TempLogic.userAddGold(ses.getRoleid(), 100, 42, 0, 0);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("恭喜您成功领取了刮刮卡纪念奖获得100金砖！");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("系统忙,请您稍后再试.");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     }
 
     return 1;
   }
 
   public static boolean checkIsTop3(int role_id)
   {
     ArrayList list = MTK_Logic.get_ggk_list();
 
     if ((list != null) && (list.size() >= 3))
     {
       for (int i = 0; i < 3; i++)
       {
         GuaGuaKa_Info bean = (GuaGuaKa_Info)list.get(i);
         if (bean.getRole_id() == role_id)
         {
           return true;
         }
       }
     }
 
     return false;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestGuaguaka
 * JD-Core Version:    0.6.2
 */