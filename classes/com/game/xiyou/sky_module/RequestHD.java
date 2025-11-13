 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.HDUtil;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.HDNpcBean;
 import com.game.xiyou.bean.HDPhoneBean;
 import com.game.xiyou.bean.HD_User_Bean;
 import com.game.xiyou.bean.HD_User_Log;
 import com.game.xiyou.bean.LotteryMTKBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.NpcSort;
 import com.game.xiyou.bean.PayBackGoldBean;
 import com.game.xiyou.bean.SkillBean;
 import com.game.xiyou.bean.TPMainBean;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.VoteCountBean;
 import com.game.xiyou.bean.ZNQ_JQBean;
 import com.game.xiyou.db.GoodsDAO;
 import com.game.xiyou.db.HDDAO;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.HDLogic;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.TitleLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.manager.TaskThread;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GuaGuaKaLog;
 import com.game.xiyou.mtk.bean.YDCard_Info;
 import com.game.xiyou.mtk.bean.YXHD_Bean;
 import com.game.xiyou.mtk.db.MTK_DAO;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.game.xiyou.pay.PayDAO;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import java.text.ParseException;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.HashMap;
 import java.util.Random;
 import java.util.Vector;
 
public class RequestHD
{
    public static int lottery_time_1;
    public static int lottery_time_2;
    public static int lottery_time_c;
    
    static {
        RequestHD.lottery_time_1 = 20;
        RequestHD.lottery_time_2 = 21;
        RequestHD.lottery_time_c = 18;
    }
    
    public static int send_yxhd_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
    	RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
        return 1;
    }
    
    public static int send_yxhd_BM(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
    	RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
        return 1;
    }
    
    public static int send_yxhd_getCard(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
    	RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
        return 1;
    }
    
    public static int send_item_user_goods_SKY_CZcard(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
    	RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
        return 1;
    }
    
    public static int send_SKY_CZcard_QR(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
    	RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
        return 1;
    }
    
    public static int send_item_user_goods_YXHD_10CZcard(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
    	RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
        return 1;
    }
    
    public static int send_YXHD_10card_QR_1(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
    	RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
        return 1;
    }
    
    public static int send_skyhd_npcinfo(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int npcid = req.getP1();
        final int backtype = req.getP2();
        final int teamid = req.getP3();
        final boolean flag = true;
        gpPack.setPage_id(714);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        final String npcImg = "nz_32.sgp";
        gpPack.setImgPath(npcImg);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpPack.setTitle("话费使者");
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("级别:未知");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("技能:无");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("介绍:");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(20);
        gpibean.setContent("   负责新人冲击送话费活动的报名和颁奖.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpPack.setRtn_act_id(0);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_skyhd_npcinfo_lbsz(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int npcid = req.getP1();
        final int backtype = req.getP2();
        final int teamid = req.getP3();
        final boolean flag = true;
        gpPack.setPage_id(714);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        final String npcImg = "nz_31.sgp";
        gpPack.setImgPath(npcImg);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpPack.setTitle("环保大使");
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("级别:未知");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("技能:无");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("介绍:");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(20);
        gpibean.setContent("   负责回收树苗发放神秘礼品.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpPack.setRtn_act_id(0);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_lbj_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            gpPack.setPage_id(4606);
            gpPack.setPage_type(1);
            gpPack.setTitle("环保大使");
            gpPack.setImgId(0);
            final String npcImg = "nz_31.sgp";
            gpPack.setImgPath(npcImg);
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
            gpibean.setContent("铭志于树");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(13);
            gpibean.setContent("寄情于林");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            final UserRole ur = User.getUserManagerCache(ses.getSid()).getUserRole();
            if (ur.getJl_times() >= 5) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("您今日已经兑换3次植树礼品.");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                final MyGoodsBean mygoods = Goods_Logic.getMyGoods(ses.getRoleid(), 314);
                int tree_count = 0;
                if (mygoods != null) {
                    tree_count = mygoods.getNum();
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(15);
                gpibean.setContent("您目前持有树苗:" + tree_count + "棵");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("兑换'神秘植树礼品'");
                gpibean.setIs_NewLine(1);
                gpibean.setAct_id(4608);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("活动说明：");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("植树节期间打怪有机会获得'小树苗'.");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("10个树苗去找环保大使兑换随机礼品，每天最多兑换3次.");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_lbj_get(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        String msg = "";
        final MyGoodsBean mygoods = Goods_Logic.getMyGoods(ses.getRoleid(), 314);
        final UserRole ur = User.getUserManagerCache(req.getSid()).getUserRole();
        boolean can_get = false;
        int can_id = 0;
        for (int i = 220; i < 223; ++i) {
            if (!PayDAO.exitPresentByRoleid_Today(ses.getRoleid(), i)) {
                can_get = true;
                can_id = i;
                break;
            }
        }
        if (can_get) {
            if (mygoods != null && mygoods.getNum() >= 10) {
                int randnum = 0;
                String goods_name = "";
                randnum = new Random().nextInt(200);
                if (randnum < 60) {
                    TempLogic.userAddMoney(ses.getRoleid(), 2000, 21, 0, 0);
                    goods_name = "2000银两.";
                }
                else if (randnum < 80) {
                    TempLogic.userAddMoney(ses.getRoleid(), 5000, 21, 0, 0);
                    goods_name = "5000银两.";
                }
                else if (randnum < 82) {
                    TempLogic.userAddMoney(ses.getRoleid(), 50000, 21, 0, 0);
                    goods_name = "50000银两.";
                    ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "兑换小树苗,获得'50000银两'");
                }
                else if (randnum < 142) {
                    User.increateRoleExp(ses.getRoleid(), 10000);
                    User.reloadUserRole(ses.getSid());
                    User.playerUpgrade(ses.getSid());
                    User.reloadUserRole(ses.getSid());
                    goods_name = "10000经验";
                }
                else if (randnum < 162) {
                    User.increateRoleExp(ses.getRoleid(), 20000);
                    User.reloadUserRole(ses.getSid());
                    User.playerUpgrade(ses.getSid());
                    User.reloadUserRole(ses.getSid());
                    goods_name = "20000经验";
                }
                else if (randnum < 164) {
                    User.increateRoleExp(ses.getRoleid(), 100000);
                    User.reloadUserRole(ses.getSid());
                    User.playerUpgrade(ses.getSid());
                    User.reloadUserRole(ses.getSid());
                    goods_name = "100000经验";
                }
                else if (randnum < 168) {
                    TempLogic.userAddGold(ses.getRoleid(), 5, 51, 0, 0);
                    goods_name = "5金砖";
                }
                else if (randnum < 172) {
                    Goods_Logic.userAddGoods(ses.getRoleid(), 147, 1, 34);
                    goods_name = "1个初级仙宠金丹";
                }
                else if (randnum < 176) {
                    Goods_Logic.userAddGoods(ses.getRoleid(), 148, 1, 34);
                    goods_name = "1个高级仙宠金丹.";
                }
                else if (randnum < 178) {
                    Goods_Logic.userAddGoods(ses.getRoleid(), 149, 1, 34);
                    goods_name = "1个特级仙宠金丹.";
                    ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "兑换小树苗,获得一个'特级仙宠金丹'");
                }
                else if (randnum < 180) {
                    Goods_Logic.userAddGoods(ses.getRoleid(), 135, 1, 34);
                    goods_name = "1个五级灵珠";
                    ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "兑换小树苗,获得一本'五级灵珠'");
                }
                else if (randnum < 184) {
                    Goods_Logic.userAddGoods(ses.getRoleid(), 68, 1, 34);
                    goods_name = "1个收药银葫";
                }
                else if (randnum < 185) {
                    Goods_Logic.userAddGoods(ses.getRoleid(), 69, 1, 34);
                    goods_name = "1个收仙金葫";
                    ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "兑换小树苗,获得一本'收仙金葫'");
                }
                else if (randnum < 189) {
                    Goods_Logic.userAddGoods(ses.getRoleid(), 79, 1, 34);
                    goods_name = "1个微光之钥";
                }
                else if (randnum <= 191) {
                    Goods_Logic.userAddGoods(ses.getRoleid(), 80, 1, 34);
                    goods_name = "1个星光之钥";
                }
                else if (randnum <= 192) {
                    Goods_Logic.userAddGoods(ses.getRoleid(), 81, 1, 34);
                    goods_name = "1个月光之钥";
                    ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "兑换小树苗,获得一个'月光之钥'");
                }
                else if (randnum <= 196) {
                    Goods_Logic.userAddGoods(ses.getRoleid(), 157, 1, 34);
                    goods_name = "1个原石宝锤";
                }
                else if (randnum <= 197) {
                    Goods_Logic.userAddGoods(ses.getRoleid(), 158, 1, 34);
                    goods_name = "1个精石宝锤";
                }
                else if (randnum <= 198) {
                    Goods_Logic.userAddGoods(ses.getRoleid(), 159, 1, 34);
                    goods_name = "1个灵石宝锤";
                    ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "兑换小树苗,获得一个'灵石宝锤'");
                }
                else if (randnum <= 199) {
                    Goods_Logic.userAddGoods(ses.getRoleid(), 78, 1, 34);
                    goods_name = "1个救命毫毛";
                    ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "兑换小树苗,获得一个'救命毫毛'");
                }
                else if (randnum <= 200) {
                    Goods_Logic.userAddGoods(ses.getRoleid(), 257, 1, 34);
                    goods_name = "1个诛仙剑";
                    ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "兑换小树苗,获得一个'诛仙宝剑'");
                }
                msg = "恭喜您成功用10棵树苗兑换获得了" + goods_name;
                Goods_Logic.userAddGoods(ses.getRoleid(), 314, -10, 2);
                PayDAO.insertPresentLogs(ses.getRoleid(), "", can_id);
                if (can_id == 222) {
                    ur.setJl_times(7);
                    RoleLogic.updateUserJL_Times(ur.getId(), 7);
                    msg = String.valueOf(msg) + ",您今日已经兑换满3次树苗,感谢您参加植树节活动.";
                }
            }
            else {
                msg = "兑换礼品需要10棵'树苗'.";
            }
        }
        else {
            msg = "您今日已经对换过3次不能继续兑换.";
        }
        RequestProcess.sendMsgBox(rps, msg);
        return send_lbj_page(req, rps, ses);
    }
    
    public static int send_lbj_page2(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            gpPack.setPage_id(4606);
            gpPack.setPage_type(1);
            gpPack.setTitle("环保大使");
            gpPack.setImgId(0);
            final String npcImg = "nz_31.sgp";
            gpPack.setImgPath(npcImg);
            gpPack.setPage_style(3);
            gpPack.setRtn_act_id(0);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(12);
            gpibean.setContent("铭志于树");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(12);
            gpibean.setContent("寄情于林");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (User.getLvl(ses.getSid()) >= 30) {
                if (PayDAO.exitPresentByRoleid_Today(ses.getRoleid(), 217)) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("您的元宵已领取过了.");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                else {
                    final UserRole ur = User.getUserManagerCache(req.getSid()).getUserRole();
                    if (ur.getHyd() >= 100) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(57);
                        gpibean.setContent("领取元宵");
                        gpibean.setIs_NewLine(1);
                        gpibean.setAct_id(4608);
                        gpPack.list.add(gpibean);
                    }
                    else {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(15);
                        gpibean.setContent("活力值满100的玩家才可免费领取'元宵'.");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(15);
                        gpibean.setContent("您也可通过充值获得'高级奖励元宵'!");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                }
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(15);
                gpibean.setContent("今日30级以上满活力值用户可免费领取'元宵'");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("活动说明：");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("1.体力值战斗增加2倍效果(含仙宠)");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("2.散财童子降临西游");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("3.免费赠送元宵，活动期间所有30级以上，活力值100的玩家可以领取元宵1个，使用后可增加50次战斗经验值");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("4.4.充值吃送元宵，元宵节活动期间，玩家充值即可获赠可增加经验值的美味元宵，如果是首次充值并符合得到元宵奖励的玩家，获得元宵同时更可额外获赠2个强体丹(绑定)");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent(" (1)当天充值3000金砖者可获赠枣泥元宵1个，使用后可增加200次战斗经验值.");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent(" (2)当天充值5000金砖者可获得精品元宵1个，使用后可增加次500次战斗经验值.");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent(" (3)当天充值10000金砖者可获得贡品元宵1个，使用后可增加1000次战斗经验值.");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_lbj_get2(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        String msg = "";
        if (User.getLvl(ses.getSid()) >= 30) {
            final UserRole ur = User.getUserManagerCache(req.getSid()).getUserRole();
            if (ur.getHyd() >= 100) {
                if (!PayDAO.exitPresentByRoleid_Today(ses.getRoleid(), 217)) {
                    msg = "恭喜您成功领取了'元宵'";
                    PayDAO.insertPresentLogs(ses.getRoleid(), "", 217);
                    Goods_Logic.userAddGoods(ses.getRoleid(), 309, 1, 90);
                }
                else {
                    msg = "您今日的元宵已经领取过了";
                }
            }
            else {
                msg = "活力值满100才可领取免费'元宵'";
            }
        }
        else {
            msg = "只有满30级的玩家才能领取'元宵'";
        }
        RequestProcess.sendMsgBox(rps, msg);
        return send_lbj_page(req, rps, ses);
    }
    
    public static int send_lbj_help_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            gpPack.setPage_id(4607);
            gpPack.setPage_type(1);
            gpPack.setTitle("活动说明");
            gpPack.setImgId(0);
            gpPack.setPage_style(3);
            gpPack.setRtn_act_id(4606);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("1.体力值战斗增加2倍效果(含仙宠)");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("2.散财童子降临西游");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("3.免费赠送元宵，活动期间所有30级以上，活力值100的玩家可以领取元宵1个，使用后可增加50次战斗经验值");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("4.4.充值吃送元宵，元宵节活动期间，玩家充值即可获赠可增加经验值的美味元宵，如果是首次充值并符合得到元宵奖励的玩家，获得元宵同时更可额外获赠2个强体丹(绑定)");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(20);
            gpibean.setContent(" (1)当天充值3000金砖者可获赠枣泥元宵1个，使用后可增加200次战斗经验值.");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(20);
            gpibean.setContent(" (2)当天充值5000金砖者可获得精品元宵1个，使用后可增加次500次战斗经验值.");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(20);
            gpibean.setContent(" (3)当天充值10000金砖者可获得贡品元宵1个，使用后可增加1000次战斗经验值.");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_jjsz_npcinfo(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int npcid = req.getP1();
        final int backtype = req.getP2();
        final int teamid = req.getP3();
        final boolean flag = true;
        gpPack.setPage_id(714);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        final String npcImg = "nz_32.sgp";
        gpPack.setImgPath(npcImg);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpPack.setTitle("周年庆使者");
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("级别:未知");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("技能:无");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("介绍:");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(20);
        gpibean.setContent("   西游周年庆使者,发放周年庆金蛋,给大家带来好运！");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpPack.setRtn_act_id(0);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_jjsz_page_cx(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            gpPack.setPage_id(4410);
            gpPack.setPage_type(1);
            gpPack.setTitle("春节使者");
            gpPack.setImgId(0);
            gpPack.setPage_style(7);
            gpPack.setRtn_act_id(0);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            final UserRole ur = User.getUserManagerCache(ses.getSid()).getUserRole();
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent(" ");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (!MTK_Logic.exHD_PresentByRoleid(ses.getRoleid(), 203)) {
                if (ur.getHyd() >= 100) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("您的活力值达到100,今日可领取奖励饺子 ");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(57);
                    gpibean.setContent("领取奖励饺子");
                    gpibean.setIs_NewLine(1);
                    gpibean.setAct_id(4451);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("您的活力值不满100,无法领取奖励饺子. ");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(15);
                    gpibean.setContent("大年三十 充值也能得饺子,吃饺子得意外惊喜 ");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("(1)当天充值3000金砖者可获赠饺子1个");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("(2)当天充值5000金砖者可获赠饺子2个");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("(3)当天充值10000金砖者可获赠饺子5个");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("我的饺子");
            gpibean.setIs_NewLine(1);
            gpibean.setAct_id(4412);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(55);
            gpibean.setContent("活动介绍");
            gpibean.setIs_NewLine(1);
            gpibean.setAct_id(4415);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(55);
            gpibean.setContent("奖品列表");
            gpibean.setIs_NewLine(1);
            gpibean.setAct_id(4416);
            gpPack.list.add(gpibean);
            if (TaskThread.now_date.getHours() > RequestHD.lottery_time_1 && TaskThread.now_date.getHours() <= RequestHD.lottery_time_2) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(55);
                gpibean.setContent("大奖得主");
                gpibean.setIs_NewLine(1);
                gpibean.setAct_id(4418);
                gpPack.list.add(gpibean);
            }
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_jjsz_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            gpPack.setPage_id(4410);
            gpPack.setPage_type(1);
            gpPack.setTitle("周年庆使者");
            gpPack.setImgId(0);
            gpPack.setPage_style(7);
            gpPack.setRtn_act_id(0);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            final int ol2h_days = MTK_Logic.get_online2H_days(ses.getRoleid());
            if (ol2h_days >= 5) {
                if (MTK_Logic.exHD_PresentByRoleid(ses.getRoleid(), 319)) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("奖励金蛋已领取 ");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("恭喜您周年庆旗舰2小时在线满5天.");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(57);
                    gpibean.setContent("领取奖励金蛋");
                    gpibean.setIs_NewLine(1);
                    gpibean.setAct_id(4451);
                    gpPack.list.add(gpibean);
                }
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("您目前" + ol2h_days + "天在线满2小时  ");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(55);
                gpibean.setContent("查看");
                gpibean.setIs_NewLine(0);
                gpibean.setAct_id(4452);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(15);
                gpibean.setContent("周年庆期间满5天在线2小时,就可获得奖励金蛋哦！");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (SanGuoUtil.SUBAREA_ID <= 5 && SanGuoUtil.is_318()) {
                final UserRole ur = User.getUserManagerCache(req.getSid()).getUserRole();
                if (ur != null && ur.getLvl() >= 20 && ur.getCreation_date_t().getTime() < 1271520000000L) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(15);
                    gpibean.setContent("感谢您一年以来对西游OL的支持.");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(57);
                    gpibean.setContent("领取一周年答谢金蛋");
                    gpibean.setIs_NewLine(1);
                    gpibean.setAct_id(4451);
                    gpibean.setP2(99);
                    gpPack.list.add(gpibean);
                }
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("我的金蛋");
            gpibean.setIs_NewLine(1);
            gpibean.setAct_id(4412);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(55);
            gpibean.setContent("活动介绍");
            gpibean.setIs_NewLine(1);
            gpibean.setAct_id(4415);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(55);
            gpibean.setContent("奖品列表");
            gpibean.setIs_NewLine(1);
            gpibean.setAct_id(4416);
            gpPack.list.add(gpibean);
            if (TaskThread.now_date.getHours() > RequestHD.lottery_time_1 && TaskThread.now_date.getHours() <= RequestHD.lottery_time_2) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(55);
                gpibean.setContent("大奖得主");
                gpibean.setIs_NewLine(1);
                gpibean.setAct_id(4418);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(55);
            gpibean.setContent("兑换礼券");
            gpibean.setIs_NewLine(1);
            gpibean.setAct_id(4453);
            gpPack.list.add(gpibean);
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_jjsz_dh_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            final int act = req.getP1();
            gpPack.setPage_id(4453);
            gpPack.setPage_type(2);
            gpPack.setTitle("兑换礼券");
            gpPack.setImgId(0);
            gpPack.setPage_style(7);
            gpPack.setRtn_act_id(4410);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(15);
            gpibean.setContent("周年庆活动期间,体力值打怪,将有机会获得周年庆礼券,每凑够10个即可免费兑换金蛋1个,在每天晚上的开蛋时间即可参与抽取百万大奖喽！");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (act == 9) {
                final MyGoodsBean mygoods = Goods_Logic.getMyGoods(ses.getRoleid(), 315);
                if (mygoods != null && mygoods.getNum() >= 10) {
                    final int r = MTK_Logic.add_User_Lottery_By_jl(ses.getRoleid(), 0, 318);
                    if (r == 1) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("恭喜您成功兑换获得一枚周年庆金蛋");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        Goods_Logic.userAddGoods(ses.getRoleid(), 315, -10, 2);
                    }
                    else {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(15);
                        gpibean.setContent("系统忙,请您稍后再试");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("十张礼券才可兑换一枚金蛋,您目前数量不足请继续努力.");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("礼券可在活动期间打怪随机获得.");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
            }
            else {
                final MyGoodsBean mygoods = Goods_Logic.getMyGoods(ses.getRoleid(), 315);
                if (mygoods != null && mygoods.getNum() > 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("您拥有" + mygoods.getNum() + "张周年庆礼券");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    if (mygoods.getNum() >= 10) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(55);
                        gpibean.setContent("兑换一张礼券");
                        gpibean.setIs_NewLine(1);
                        gpibean.setAct_id(4453);
                        gpibean.setP1(9);
                        gpPack.list.add(gpibean);
                    }
                    else {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("十张礼券可兑换一枚金蛋,您目前数量不足请继续努力.");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(15);
                    gpibean.setContent("您当前没有周年庆礼券.");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
            }
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_2H_online_logs_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            final int act = req.getP1();
            gpPack.setPage_id(4452);
            gpPack.setPage_type(2);
            gpPack.setTitle("在线记录");
            gpPack.setImgId(0);
            gpPack.setPage_style(7);
            gpPack.setRtn_act_id(4410);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(15);
            gpibean.setContent("周年庆期间在线2小时满5天,可领取奖励金蛋.");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            final Vector<Integer> ol2h_list = (Vector<Integer>)MTK_Logic.get_online2H_list(ses.getRoleid());
            for (int i = 18; i <= 28; ++i) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(String.valueOf(i) + "日");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                if (ol2h_list.contains(new Integer(i))) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(15);
                    gpibean.setContent("在线满2小时");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(12);
                    gpibean.setContent("未满足");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                }
            }
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_get_free_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
    	RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
        return 1;
    }
    
    public static int send_jjsz_my_lottery_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            gpPack.setPage_id(4412);
            gpPack.setPage_type(1);
            gpPack.setTitle("我的金蛋");
            gpPack.setImgId(0);
            gpPack.setPage_style(7);
            gpPack.setRtn_act_id(4410);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            final int l_count = MTK_Logic.get_master_lottery_count();
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("剩余" + l_count + "个");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("购买");
            gpibean.setIs_NewLine(0);
            gpibean.setAct_id(4413);
            gpPack.list.add(gpibean);
            int type;
            if (TaskThread.now_date.getHours() <= RequestHD.lottery_time_c) {
                type = (SanGuoUtil.MONTH + 1) * 100 + SanGuoUtil.DAY_OF_MONTH - 1;
            }
            else {
                type = (SanGuoUtil.MONTH + 1) * 100 + SanGuoUtil.DAY_OF_MONTH;
            }
            final ArrayList<LotteryMTKBean> my_list = (ArrayList<LotteryMTKBean>)MTK_Logic.getUserLotteryList(ses.getRoleid(), type);
            boolean has_free = false;
            if (my_list.size() > 0) {
                for (final LotteryMTKBean l_info : my_list) {
                    if (l_info.getState() < 1) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(15);
                        gpibean.setContent("周年庆金蛋");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(57);
                        gpibean.setContent("砸开");
                        gpibean.setIs_NewLine(2);
                        gpibean.setAct_id(4414);
                        gpibean.setP1(l_info.getId());
                        gpPack.list.add(gpibean);
                        if (l_info.getState() >= 0) {
                            continue;
                        }
                        has_free = true;
                    }
                    else {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(15);
                        gpibean.setContent("号码" + (SanGuoUtil.SUBAREA_ID * 10000 + l_info.getId()));
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("   ");
                        gpibean.setIs_NewLine(2);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(55);
                        gpibean.setContent("查看");
                        gpibean.setIs_NewLine(0);
                        gpibean.setAct_id(4417);
                        gpibean.setP1(l_info.getId());
                        gpPack.list.add(gpibean);
                    }
                }
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(15);
                gpibean.setContent("您当前没有周年庆金蛋.");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (has_free) {
                final UserRole ur = User.getUserManagerCache(req.getSid()).getUserRole();
                if (ur != null && ur.getLvl() >= 25) {
                    MTK_Logic.update_25Lottery(ses.getRoleid());
                }
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(20);
            gpibean.setContent("注：每天的金蛋必须在20-22点砸开.");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(20);
            gpibean.setContent("前一天的砸奖记录保留至第二天18点之前,到时间即清空.");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_jjsz_getPresent_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            final int act = req.getP1();
            final int type = req.getP2();
            gpPack.setPage_id(4451);
            gpPack.setPage_type(1);
            gpPack.setTitle("领取奖励金蛋");
            gpPack.setImgId(0);
            gpPack.setPage_style(7);
            gpPack.setRtn_act_id(4410);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            if (type == 99 && SanGuoUtil.SUBAREA_ID <= 5) {
                gpPack.setTitle("领取答谢金蛋");
                if (MTK_Logic.exHD_PresentByRoleid(ses.getRoleid(), 318)) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(15);
                    gpibean.setContent("您已领取了答谢奖励金蛋,不能重复领取.");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                else {
                    final int r = MTK_Logic.add_User_Lottery_By_jl(ses.getRoleid(), 0, 318);
                    if (r == 1) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(15);
                        gpibean.setContent("恭喜您成功领取了一枚金蛋,祝您幸运常伴,得中大奖!");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        MTK_Logic.add_HD_Present_logs(ses.getRoleid(), 318, 0);
                    }
                    else {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(15);
                        gpibean.setContent("系统忙,请您稍后再试");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                }
            }
            else {
                final int ol2h_days = MTK_Logic.get_online2H_days(ses.getRoleid());
                if (User.getLvl(ses.getSid()) < 35) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(15);
                    gpibean.setContent("连续5天在线达2小时的35级以上玩家,才能领取奖励金蛋.您可以购买幸运金蛋来获取大奖.");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                else if (ol2h_days < 5) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(15);
                    gpibean.setContent("连续5天在线达2小时,才能领取.");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                else if (MTK_Logic.exHD_PresentByRoleid(ses.getRoleid(), 319)) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(15);
                    gpibean.setContent("您已领取了奖励金蛋,不能重复领取.");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                else {
                    final int r2 = MTK_Logic.add_User_Lottery_By_jl(ses.getRoleid(), 0, 319);
                    if (r2 == 1) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(15);
                        gpibean.setContent("恭喜您成功领取了一枚金蛋,祝您幸运常伴,得中大奖!");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        MTK_Logic.add_HD_Present_logs(ses.getRoleid(), 319, 0);
                    }
                    else {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(15);
                        gpibean.setContent("系统忙,请您稍后再试");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                }
            }
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_jjsz_buy_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            final int act = req.getP1();
            gpPack.setPage_id(4413);
            gpPack.setPage_type(1);
            gpPack.setTitle("购买金蛋");
            gpPack.setImgId(0);
            gpPack.setPage_style(7);
            gpPack.setRtn_act_id(4412);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            final UserRole ur = User.getUserManagerCache(req.getSid()).getUserRole();
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            if (ur != null && ur.getLvl() < 25) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(15);
                gpibean.setContent("您的等级小于25级,不能购买金蛋");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else if (TaskThread.now_date.getHours() < RequestHD.lottery_time_1 || TaskThread.now_date.getHours() > RequestHD.lottery_time_2) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(15);
                gpibean.setContent("现在不能购买,20-22点为购买和砸奖时间");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                final int l_count = MTK_Logic.get_master_lottery_count();
                if (l_count == 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(15);
                    gpibean.setContent("目前金蛋已经售空,每天20点补充新的金蛋您再尝试.");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                else {
                    final int type = (SanGuoUtil.MONTH + 1) * 100 + SanGuoUtil.DAY_OF_MONTH;
                    final ArrayList<LotteryMTKBean> my_list = (ArrayList<LotteryMTKBean>)MTK_Logic.getUserLotteryList(ses.getRoleid(), type);
                    if (my_list.size() >= 10) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(15);
                        gpibean.setContent("您本期已购买了10枚金蛋,请下期继续购买.");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                    else if (MTK_Logic.buy_role_buf_list.contains(new Integer(ses.getRoleid()))) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(15);
                        gpibean.setContent("您刚刚购买过金蛋,每5分钟只能购买1枚,请稍后再买");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                    else if (act == 1) {
                        final int r = MTK_Logic.do_buy_Lottery(ses.getRoleid());
                        if (r == 1) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(15);
                            gpibean.setContent("恭喜您成功购买了一枚金蛋,祝您幸运常伴,得中大奖!");
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                        }
                        else if (r == -5) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(15);
                            gpibean.setContent("您的金砖数量不足,每个金蛋需要100金");
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                        }
                        else {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(15);
                            gpibean.setContent("系统忙,请您稍后再试");
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                        }
                    }
                    else {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(15);
                        gpibean.setContent("每枚金蛋需要100金,祝您幸运常伴,得中大奖!");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(57);
                        gpibean.setContent("确认购买");
                        gpibean.setIs_NewLine(1);
                        gpibean.setAct_id(4413);
                        gpibean.setP1(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(55);
                        gpibean.setContent("取消");
                        gpibean.setIs_NewLine(2);
                        gpibean.setAct_id(4412);
                        gpPack.list.add(gpibean);
                    }
                }
            }
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_jjsz_detail_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            final int jj_id = req.getP1();
            gpPack.setPage_id(4417);
            gpPack.setPage_type(1);
            gpPack.setTitle("我的金蛋");
            gpPack.setImgId(0);
            gpPack.setPage_style(7);
            gpPack.setRtn_act_id(4412);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            final LotteryMTKBean l_info = MTK_Logic.getLotteryInfo(ses.getRoleid(), jj_id);
            if (l_info != null) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("号码:" + (SanGuoUtil.SUBAREA_ID * 10000 + l_info.getId()));
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                if (l_info.getState() < 1) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(15);
                    gpibean.setContent("未开奖");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(15);
                    gpibean.setContent("已中得'" + l_info.getNr_Name() + "'");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(15);
                gpibean.setContent("系统忙,请稍后再试.");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_jjsz_kj_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            final int jj_id = req.getP1();
            gpPack.setPage_id(4414);
            gpPack.setPage_type(1);
            gpPack.setTitle("砸金蛋");
            gpPack.setImgId(0);
            gpPack.setPage_style(7);
            gpPack.setRtn_act_id(4412);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            final UserRole ur = User.getUserManagerCache(req.getSid()).getUserRole();
            if (ur != null && ur.getLvl() < 25) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(15);
                gpibean.setContent("必须达到25级才能砸开金蛋,请您努力加油!");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else if (TaskThread.now_date.getHours() < RequestHD.lottery_time_1 || TaskThread.now_date.getHours() > RequestHD.lottery_time_2) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(15);
                gpibean.setContent("现在不能开奖,20-22点为砸金蛋开奖时间");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else if (ur != null) {
                final LotteryMTKBean l_info = MTK_DAO.getLotteryInfo(ses.getRoleid(), jj_id);
                if (l_info != null && l_info.getState() < 1) {
                    final int nr = MTK_Logic.do_kj_Lottery(jj_id, ses.getRoleid(), l_info.getType(), ses, ur.getName());
                    if (nr < 0) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(15);
                        gpibean.setContent("系统忙,请稍后再试");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                    else {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(15);
                        gpibean.setContent("恭喜您砸金蛋中得'" + LotteryMTKBean.nr_name[nr] + "'");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(15);
                    gpibean.setContent("系统忙,请稍后再试");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
            }
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_jjsz_help_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            final int jj_id = req.getP1();
            gpPack.setPage_id(4415);
            gpPack.setPage_type(1);
            gpPack.setTitle("活动说明");
            gpPack.setImgId(0);
            gpPack.setPage_style(7);
            gpPack.setRtn_act_id(4410);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("1.18-28日,每天20-22点,登录西游即可参加砸金蛋大型活动！共狂送50部手机,1000张充值卡以及大量道具经验金砖,每天金蛋总量十分紧张,玩家们提前做好准备,礼品多多速抢啊！！！(具体规则见砸金蛋活动专贴)");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("2.18-28日,连续5天在线达2小时的35级以上玩家,获赠金蛋1个");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("3.去年18日开服当天即加入西游,满一周年的老玩家,更可额外获赠金蛋1个,感谢您长期以来对幻三的热线支持.");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("4.金蛋必须在当天20-22点砸开.");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_jjsz_plist_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            final int jj_id = req.getP1();
            gpPack.setPage_id(4416);
            gpPack.setPage_type(2);
            gpPack.setTitle("奖品列表");
            gpPack.setImgId(0);
            gpPack.setPage_style(7);
            gpPack.setRtn_act_id(4410);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            for (int i = LotteryMTKBean.nr_name_list.length - 1; i > 0; --i) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(15);
                gpibean.setContent(LotteryMTKBean.nr_name_list[i]);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_jjsz_zjlist_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            final int jj_id = req.getP1();
            gpPack.setPage_id(4418);
            gpPack.setPage_type(2);
            gpPack.setTitle("大奖得主列表");
            gpPack.setImgId(0);
            gpPack.setPage_style(7);
            gpPack.setRtn_act_id(4410);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            final ArrayList<String[]> list = (ArrayList<String[]>)MTK_Logic.getMasterLotteryMsgs();
            for (final String[] msg : list) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(msg[0]);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(15);
                gpibean.setContent(msg[1]);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_zqHD_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            gpPack.setPage_id(4130);
            gpPack.setPage_type(1);
            gpPack.setTitle("新人活动使者");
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
            gpibean.setType(15);
            gpibean.setContent("报名参加新人王大赛");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            String tmp_str = "";
            if (SanGuoUtil.DAY_OF_MONTH <= 3 && SanGuoUtil.MONTH == 11) {
                tmp_str = "第一届(1-3日注册玩家)";
            }
            else if (SanGuoUtil.DAY_OF_MONTH <= 6 && SanGuoUtil.MONTH == 11) {
                tmp_str = "第二届(4日-6日注册玩家)";
            }
            else if (SanGuoUtil.DAY_OF_MONTH <= 9 && SanGuoUtil.MONTH == 11) {
                tmp_str = "第三届(7日-9日注册玩家)";
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent(tmp_str);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (MTK_Logic.get_zqhd_bm_type_ByRoleid(ses.getRoleid()) == -1) {
                if (!tmp_str.equals("")) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(57);
                    gpibean.setContent("报名");
                    gpibean.setIs_NewLine(1);
                    gpibean.setAct_id(4132);
                    gpPack.list.add(gpibean);
                }
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("领奖");
                gpibean.setIs_NewLine(1);
                gpibean.setAct_id(4138);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("活动说明");
            gpibean.setIs_NewLine(1);
            gpibean.setAct_id(4135);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("奖品列表:");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("2000K币奖励");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            int sy_count = 1000;
            final int card_count = MTK_Logic.getZQCARD_COUNT();
            sy_count = 3000 - card_count;
            if (sy_count < 0) {
                sy_count = 0;
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(75);
            gpibean.setContent("剩余" + sy_count + "张");
            gpibean.setIs_NewLine(0);
            gpibean.setAct_id(4133);
            gpPack.list.add(gpibean);
            final ArrayList<GuaGuaKaLog> list = (ArrayList<GuaGuaKaLog>)MTK_Logic.get_zqhd_cardGetList();
            if (list != null && list.size() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(22);
                gpibean.setContent("已领奖玩家列表(" + card_count + "人)");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                for (int i = 0; i < 50 && i < list.size(); ++i) {
                    final GuaGuaKaLog log = list.get(i);
                    final String tmpS = String.valueOf(log.getTimeS()) + ":[" + log.getSubarea_name() + "]" + log.getRole_name() + "(" + log.getRole_id() + ")";
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(tmpS);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
            }
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_HD_help(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final int p1 = req.getP1();
            final int p2 = req.getP2();
            final HDNpcBean bean = HDLogic.getHDNpcInfoById(p1);
            if (bean == null || bean.getState() != 1) {
                RequestProcess.sendSiteInfo(req, rps, ses);
                return 1;
            }
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            gpPack.setPage_id(4135);
            gpPack.setPage_type(2);
            gpPack.setTitle("活动说明");
            gpPack.setImgId(0);
            gpPack.setPage_style(3);
            gpPack.setRtn_act_id(p2);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            final GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            HDExplain(gpibean, gpPack, bean.getDescr());
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_zqHD_help(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            gpPack.setPage_id(4135);
            gpPack.setPage_type(2);
            gpPack.setTitle("活动说明");
            gpPack.setImgId(0);
            gpPack.setPage_style(3);
            gpPack.setRtn_act_id(4130);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("1.新人王冲级大赛只有新注册的用户才能参加");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("2.活动共3届,分别在12月1日、4日、7日各开启一轮单独的比赛,分批进行比赛是为了让后加入游戏的玩家也有公平较量的机会,大家站在同一起跑线.");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("3.每3天内注册的新玩家为1届,每届的活动最先到达35级的1000名可以获赠2000K币");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("4.总价值6万元的K币,奖品领完为止!");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("5.本次活动代表汉风游戏回馈玩家的绝对诚意,无抽奖,不靠运气只靠实力争取!");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("6.活动过程全透明,每个玩家领取奖励的记录全公开,任何玩家可以找得奖人验证是否真实发奖.");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_zqHD_BM(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            int to_day_type = -1;
            String tmp_str = "";
            String tmp_str2 = "";
            Date zqhd_limit_date = new Date(110, 11, 1);
            if (SanGuoUtil.DAY_OF_MONTH <= 3 && SanGuoUtil.MONTH == 11) {
                tmp_str = "第一届(1日-3日注册玩家)";
                tmp_str2 = "1日";
                to_day_type = 1;
                zqhd_limit_date = new Date(110, 11, 1);
            }
            else if (SanGuoUtil.DAY_OF_MONTH <= 6 && SanGuoUtil.MONTH == 11) {
                tmp_str = "第二届(4日-6日注册玩家)";
                tmp_str2 = "4日";
                to_day_type = 2;
                zqhd_limit_date = new Date(110, 11, 4);
            }
            else if (SanGuoUtil.DAY_OF_MONTH <= 9 && SanGuoUtil.MONTH == 11) {
                tmp_str = "第三届(7日-9日注册玩家)";
                tmp_str2 = "9日";
                to_day_type = 3;
                zqhd_limit_date = new Date(110, 11, 7);
            }
            final UserRole ur = User.getUserManagerCache(req.getSid()).getUserRole();
            if (ur.getCreation_date_t().before(zqhd_limit_date)) {
                RequestProcess.sendMsgBox(rps, "本奖励为" + tmp_str2 + "以后新用户的冲级活动,您不能参与.");
                return 1;
            }
            if (to_day_type < 0) {
                RequestProcess.sendMsgBox(rps, "本活动报名时间已经结束");
                return 1;
            }
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            gpPack.setPage_id(4132);
            gpPack.setPage_type(1);
            gpPack.setTitle("活动报名");
            gpPack.setImgId(0);
            gpPack.setPage_style(3);
            gpPack.setRtn_act_id(4130);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent(tmp_str);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("    恭喜您已抢得参赛资格,成功报名参加第" + to_day_type + "届新人王冲级大赛!赶快升级吧!");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("    最先达到35级的3000名玩家都将获得2000K币奖励,相信以您的实力必将中奖.");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            MTK_Logic.add_zqhd_bm(ses.getRoleid(), to_day_type);
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_zqHD_LQ(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
    	RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
        return 1;
    }
    
    public static int send_zqHD_Card_list(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            gpPack.setPage_id(4138);
            gpPack.setPage_type(2);
            gpPack.setTitle("新人冲级大赛");
            gpPack.setImgId(0);
            gpPack.setPage_style(3);
            gpPack.setRtn_act_id(4130);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            final int[] t_c = MTK_Logic.getZQCARD_COUNT_Type();
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("第一届剩余:" + (1000 - t_c[1]) + "份");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("第二届剩余:" + (1000 - t_c[2]) + "份");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("第三届剩余:" + (1000 - t_c[3]) + "份");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_item_user_goods_30CZcard(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
    	RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
        return 1;
    }
    
    public static int send_CZ_30card_PW(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
    	RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
        return 1;
    }
    
    public static int send_CZ_30card_QR_1(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
    	RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
        return 1;
    }
    
    public static int send_CZ_30card_QR_2(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
    	RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
        return 1;
    }
    
    public static int send_CZ_30card_HELP(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
    	RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
        return 1;
    }
    
    public static int send_gsds_npcinfo(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        gpPack.setPage_id(714);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        final String npcImg = "gsds.sgp";
        gpPack.setImgPath(npcImg);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpPack.setTitle("国术大师");
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("级别:未知");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("技能:无");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("介绍:");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(20);
        gpibean.setContent("  国术大师驾临西游传授独门秘笈,每次帮玩家提高1000技能熟练度,每个玩家或仙宠最多学习10次.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpPack.setRtn_act_id(0);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_gsds_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            gpPack.setPage_id(4120);
            gpPack.setPage_type(1);
            gpPack.setTitle("菩提老祖");
            gpPack.setImgId(0);
            final String npcImg = "gsds.sgp";
            gpPack.setImgPath(npcImg);
            gpPack.setPage_style(3);
            gpPack.setRtn_act_id(0);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent(" ");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(15);
            gpibean.setContent("大觉金仙没垢姿，西方妙相祖菩提。");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(15);
            gpibean.setContent("不生不灭三三行，全气全神万万慈。");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(15);
            gpibean.setContent("空寂自然随变化，真如本性任为之。");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(15);
            gpibean.setContent("与天同寿庄严体，历劫明心大法师。");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(12);
            gpibean.setContent("菩提老祖驾临长安传授独门秘笈！");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(12);
            gpibean.setContent("每次帮玩家提高1000技能熟练度,每个玩家或仙宠最多学习10次");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (SanGuoUtil.has_gsds || FunctionSettingLogic.getHDStateFromMaster(114)) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("提高1级技能(250金砖)");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(66);
                gpibean.setContent("学习");
                gpibean.setIs_NewLine(0);
                gpibean.setAct_id(4122);
                gpibean.setP1(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("提高2级技能(250金砖)");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(66);
                gpibean.setContent("学习");
                gpibean.setIs_NewLine(0);
                gpibean.setAct_id(4122);
                gpibean.setP1(2);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("提高3级技能(250金砖)");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(66);
                gpibean.setContent("学习");
                gpibean.setIs_NewLine(0);
                gpibean.setAct_id(4122);
                gpibean.setP1(3);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("提高4级技能(320金砖)");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(66);
                gpibean.setContent("学习");
                gpibean.setIs_NewLine(0);
                gpibean.setAct_id(4122);
                gpibean.setP1(4);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("提高5级技能(400金砖)");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(66);
                gpibean.setContent("学习");
                gpibean.setIs_NewLine(0);
                gpibean.setAct_id(4122);
                gpibean.setP1(5);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("提高化境技能(400金砖)");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(66);
                gpibean.setContent("学习");
                gpibean.setIs_NewLine(0);
                gpibean.setAct_id(4122);
                gpibean.setP1(6);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(15);
                gpibean.setContent("此次菩提老祖传授仙法活动圆满结束，请等待下次活动的开启");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static synchronized int send_gsds_page2(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            gpPack.setPage_id(4122);
            gpPack.setPage_type(1);
            gpPack.setTitle("菩提老祖");
            gpPack.setPage_style(3);
            gpPack.setRtn_act_id(4120);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            final int type = req.getP1();
            int state = req.getP2();
            final int skillid = req.getP3();
            final int cid = req.getP4();
            if (!SanGuoUtil.has_gsds && !FunctionSettingLogic.getHDStateFromMaster(114)) {
                RequestProcess.sendMsgBox(rps, "菩提老祖传授仙法活动已结束，请等待下次活动的开启");
                return 1;
            }
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            if (state == 1) {
                final String msg_s = TitleLogic.updateUserSkillForTeach(ses.getRoleid(), skillid);
                RequestProcess.sendMsgBox(rps, msg_s);
            }
            else if (state == 2) {
                final String msg_s = TitleLogic.updateCortegeSkillForTeach(ses.getRoleid(), cid, skillid);
                RequestProcess.sendMsgBox(rps, msg_s);
            }
            ArrayList<SkillBean> list = new ArrayList<SkillBean>();
            if (type > 0 && type <= 6) {
                list = (ArrayList<SkillBean>)TitleLogic.getUserSkillForTeach(ses.getRoleid(), type);
            }
            if (list.size() == 0) {
                if (type == 6) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("您和您的仙宠都还没有可以学习的化境技能！");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("您和您的仙宠都还没有可以学习的" + type + "级技能！");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
            }
            else {
                for (int i = 0; i < list.size(); ++i) {
                    final SkillBean sb = list.get(i);
                    if (sb.getShortname().equals("自身")) {
                        state = 1;
                    }
                    else {
                        state = 2;
                    }
                    int scid = 0;
                    try {
                        scid = Integer.parseInt(sb.getPic());
                    }
                    catch (Exception ex) {}
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(String.valueOf(sb.getShortname()) + "." + sb.getName() + ((sb.getTypeid() == 1) ? "化境" : ""));
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(sb.getDescr());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(66);
                    gpibean.setContent("学习");
                    gpibean.setIs_NewLine(0);
                    gpibean.setAct_id(4122);
                    gpibean.setP1(type);
                    gpibean.setP2(state);
                    gpibean.setP3(sb.getSkillid());
                    gpibean.setP4(scid);
                    gpPack.list.add(gpibean);
                }
            }
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_gm_npcinfo(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int npcid = req.getP1();
        final int backtype = req.getP2();
        final int teamid = req.getP3();
        final boolean flag = true;
        gpPack.setPage_id(714);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        final String npcImg = "kefu.sgp";
        gpPack.setImgPath(npcImg);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpPack.setTitle("西游客服");
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("级别:未知");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("技能:无");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("介绍:");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(20);
        gpibean.setContent("   西游在线美女客服,为您及时回答游戏问题！");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpPack.setRtn_act_id(0);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_znq_jq(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        /*final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int type = req.getP1();
        final int act = req.getP2();
        final int jqid = req.getP3();
        boolean flag = true;
        gpPack.setPage_id(4123);
        if (type == 1) {
            gpPack.setPage_type(1);
        }
        else {
            gpPack.setPage_type(1);
        }
        gpPack.setTitle("周年庆奖券");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(1058);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (type == 1) {
            final ArrayList<ZNQ_JQBean> list = (ArrayList<ZNQ_JQBean>)MTK_Logic.getznq_award(ses.getRoleid());
            if (list.size() == 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("还没有获得周年庆奖券,在充值卡充值的时候，有机会获得周年庆奖券1张!");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            int Open = 0;
            for (int i = 0; i < list.size(); ++i) {
                final ZNQ_JQBean bean = list.get(i);
                if (bean.getState() == 1) {
                    Open = 1;
                }
            }
            if (Open > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("已抽出周年庆奖品列表：");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            int DontOpen = 0;
            for (int j = 0; j < list.size(); ++j) {
                final ZNQ_JQBean bean2 = list.get(j);
                if (bean2.getState() == 1) {
                    if (bean2.getAwardid() == 317) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(15);
                        gpibean.setContent(String.valueOf(j + 1) + ".现金1000元");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                    if (bean2.getAwardid() == 318) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(15);
                        gpibean.setContent(String.valueOf(j + 1) + ".现金500元");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                    if (bean2.getAwardid() == 319) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(15);
                        gpibean.setContent(String.valueOf(j + 1) + ".现金200元");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                    if (bean2.getAwardid() == 289) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(15);
                        gpibean.setContent(String.valueOf(j + 1) + ".精美国产手机");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                    if (bean2.getAwardid() == 320) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(15);
                        gpibean.setContent(String.valueOf(j + 1) + ".100元充值卡");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                    if (bean2.getAwardid() == 321) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(15);
                        gpibean.setContent(String.valueOf(j + 1) + ".50元充值卡");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                    if (bean2.getAwardid() == 322) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(15);
                        gpibean.setContent(String.valueOf(j + 1) + ".30元充值卡");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                    if (bean2.getAwardid() == 73) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(15);
                        gpibean.setContent(String.valueOf(j + 1) + ".礼盒");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                }
                else {
                    ++DontOpen;
                }
            }
            if (DontOpen > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("未抽出的周年庆奖券:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                for (int j = 0; j < list.size(); ++j) {
                    final ZNQ_JQBean bean2 = list.get(j);
                    if (bean2.getState() == 0) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(15);
                        gpibean.setContent("周年庆奖券");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(57);
                        gpibean.setContent("抽奖");
                        gpibean.setIs_NewLine(2);
                        gpibean.setAct_id(4123);
                        gpibean.setP1(2);
                        gpibean.setP3(bean2.getJqid());
                        gpPack.list.add(gpibean);
                    }
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("还没有抽取周年庆奖品,赶快去抽奖吧!,注：每天20-22点之间为开奖时间,请您届时在线参与抽奖。");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        if (type == 2) {
            if (!MTK_Logic.znqjq_isOpen()) {
                RequestProcess.sendMsgBox(rps, "每天开奖时间为20-22点，请您明天再来执行抽奖。");
                return 1;
            }
            flag = false;
            RequestProcess.sendMsgBox_Sel(rps, "确定抽奖?", "确定", 4123, 2, 1, jqid, 0, 0);
            if (act == 1) {
                final int r = MTK_Logic.send_award(SanGuoUtil.getSubAreaId(), SanGuoUtil.getSubarea_Name(), ses.getRoleid(), User.loadUserRole(ses.getRoleid()).getName(), req.getSkyId(), jqid);
                if (r < 0) {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "周年庆奖券已经使用过了!");
                }
                if (r > 0) {
                    if (r == 317) {
                        RequestProcess.sendMsgBox(rps, "你已经成功抽到奖品1000元");
                    }
                    else if (r == 318) {
                        RequestProcess.sendMsgBox(rps, "你已经成功抽到奖品500元");
                    }
                    else if (r == 319) {
                        RequestProcess.sendMsgBox(rps, "你已经成功抽到奖品200元");
                    }
                    else if (r == 320) {
                        RequestProcess.sendMsgBox(rps, "你已经成功抽到100元充值卡");
                    }
                    else if (r == 321) {
                        RequestProcess.sendMsgBox(rps, "你已经成功抽到50元充值卡");
                    }
                    else if (r == 322) {
                        RequestProcess.sendMsgBox(rps, "你已经成功抽到30元充值卡");
                    }
                    else if (r == 289) {
                        RequestProcess.sendMsgBox(rps, "你已经成功抽到精美国产手机");
                    }
                    else if (r == 73) {
                        RequestProcess.sendMsgBox(rps, "你已经成功抽到周年庆礼盒");
                    }
                    req.setP1(1);
                    send_znq_jq(req, rps, ses);
                    return 1;
                }
            }
        }
        final ArrayList<ZNQ_JQBean> mainarea_award_list = (ArrayList<ZNQ_JQBean>)MTK_Logic.select_mainarea_award();
        if (mainarea_award_list.size() > 5) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(66);
            gpibean.setContent("更多");
            gpibean.setAct_id(4124);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        for (int k = 0; k < mainarea_award_list.size() && k < 5; ++k) {
            final ZNQ_JQBean bean3 = mainarea_award_list.get(k);
            if (bean3 != null) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(String.valueOf(k + 1) + "." + bean3.getSubname() + bean3.getRolename() + "中奖物品：" + MTK_Logic.get_awardname_by_id(bean3.getAwardid()));
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;*/
    	RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
        return 1;
    }
    
    public static int send_mainarea_award(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        gpPack.setPage_id(4124);
        gpPack.setPage_type(2);
        gpPack.setTitle("周年庆奖券");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(4123);
        gpPack.setRtn_p1(1);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final ArrayList<ZNQ_JQBean> list = (ArrayList<ZNQ_JQBean>)MTK_Logic.select_mainarea_award();
        int N = 0;
        if (list.size() % 50 > 0) {
            N = list.size() / 50;
            ++N;
        }
        else {
            N = list.size() / 50;
        }
        int pageid = req.getP5();
        if (pageid >= N) {
            pageid = 0;
        }
        if (N > 1) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(66);
            gpibean.setContent("更多");
            gpibean.setAct_id(4124);
            gpibean.setP5(pageid + 1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        int i;
        for (int pAGE_COUNT = 50, start = i = pAGE_COUNT * pageid; i < start + pAGE_COUNT && i < list.size(); ++i) {
            final ZNQ_JQBean bean = list.get(i);
            if (bean != null) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(String.valueOf(i + 1) + "." + bean.getSubname() + "-" + bean.getRolename());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(15);
                gpibean.setContent(MTK_Logic.get_awardname_by_id(bean.getAwardid()));
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
            }
        }
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_znq_award_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            final int type = req.getP1();
            gpPack.setPage_id(4125);
            gpPack.setPage_type(1);
            gpPack.setTitle("抽奖使者");
            gpPack.setImgId(0);
            gpPack.setPage_style(7);
            gpPack.setRtn_act_id(0);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            if (type == 0) {
                gpPack.setRtn_act_id(0);
                gpPack.setRtn_p1(0);
            }
            else {
                gpPack.setRtn_act_id(4125);
                gpPack.setRtn_p1(0);
            }
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            if (type == 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("  周年庆期间，充值送好礼，10万元现金大奖回馈用户");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                int surplus_count = 0;
                int now_count = MTK_Logic.get_mainarea_jqnum();
                if (now_count > 50000) {
                    now_count = 50000;
                    surplus_count = 50000 - now_count;
                }
                else {
                    surplus_count = 50000 - now_count;
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(15);
                gpibean.setContent("剩余奖券数量" + surplus_count);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent(" 抢! ");
                gpibean.setAct_id(4125);
                gpibean.setP1(5);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                final ArrayList<ZNQ_JQBean> list = (ArrayList<ZNQ_JQBean>)MTK_Logic.getznq_award(ses.getRoleid());
                if (list.size() > 0) {
                    for (int i = 0; i < list.size(); ++i) {
                        final ZNQ_JQBean bean = list.get(i);
                        if (bean.getState() == 0) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(55);
                            gpibean.setContent("我的奖券");
                            gpibean.setIs_NewLine(1);
                            gpibean.setAct_id(4123);
                            gpibean.setP1(1);
                            gpPack.list.add(gpibean);
                            break;
                        }
                    }
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(55);
                gpibean.setContent("奖品列表");
                gpibean.setIs_NewLine(1);
                gpibean.setAct_id(4125);
                gpibean.setP1(2);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(55);
                gpibean.setContent("大奖得主");
                gpibean.setIs_NewLine(0);
                gpibean.setAct_id(4125);
                gpibean.setP1(4);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("剩余奖品：");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                final int num1 = MTK_Logic.get_awardid_num(317);
                if (num1 == 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("现金1000元,1名");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                final int num2 = MTK_Logic.get_awardid_num(318);
                if (2 - num2 > 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("现金500元," + (2 - num2) + "名");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                final int num3 = MTK_Logic.get_awardid_num(319);
                if (5 - num3 > 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("现金200元," + (5 - num3) + "名");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                final int num4 = MTK_Logic.get_awardid_num(289);
                if (10 - num4 > 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("精美国产手机," + (10 - num4) + "名");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                final int num5 = MTK_Logic.get_awardid_num(320);
                if (150 - num5 > 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("100元充值卡," + (150 - num5) + "张");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                final int num6 = MTK_Logic.get_awardid_num(321);
                if (500 - num6 > 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("50元充值卡," + (500 - num6) + "张");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                final int num7 = MTK_Logic.get_awardid_num(322);
                if (2000 - num7 > 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("30元充值卡张," + (2000 - num7) + "张");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
            }
            if (type == 2) {
                gpPack.setTitle("奖品列表");
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("礼品列表如下:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("一等奖： 现金1000元,1名");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("二等奖： 现金500元,2名");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("三等奖： 现金200元,5名");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("四等奖：精美国产手机,10名");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("五等奖：100元充值卡150张");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("六等奖：50元充值卡500张");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("七等奖：30元充值卡张2000张");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (type == 4) {
                gpPack.setTitle("中奖列表");
                final ArrayList<ZNQ_JQBean> list2 = (ArrayList<ZNQ_JQBean>)MTK_Logic.select_mainarea_award_orderby_awardid();
                int N = 0;
                if (list2.size() % 50 > 0) {
                    N = list2.size() / 50;
                    ++N;
                }
                else {
                    N = list2.size() / 50;
                }
                int pageid = req.getP5();
                if (pageid >= N) {
                    pageid = 0;
                }
                int j;
                for (int pAGE_COUNT = 50, start = j = pAGE_COUNT * pageid; j < start + pAGE_COUNT && j < list2.size(); ++j) {
                    final ZNQ_JQBean bean2 = list2.get(j);
                    if (bean2 != null) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent(String.valueOf(j + 1) + "." + bean2.getSubname() + "-" + bean2.getRolename());
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(15);
                        gpibean.setContent(MTK_Logic.get_awardname_by_id(bean2.getAwardid()));
                        gpibean.setIs_NewLine(2);
                        gpPack.list.add(gpibean);
                    }
                }
                if (N > 1) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(66);
                    gpibean.setContent("更多");
                    gpibean.setAct_id(4125);
                    gpibean.setP1(type);
                    gpibean.setP5(pageid + 1);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
            }
            if (type == 5) {
                gpPack.setTitle("奖券说明");
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("  自25日开始，所有30级以上玩家，在使用充值卡充值的时候，可以获得周年庆奖券1张，中奖率100%。所有实物礼品最终全部发放完活动终止。");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(12);
                gpibean.setContent("注：每天20-22点之间为开奖时间，请您届时在线参与抽奖");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent(" 马上充值 ");
                gpibean.setAct_id(3011);
                gpibean.setP1(10);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_znq_award_npcinfo(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        gpPack.setPage_id(714);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        final String npcImg = "nz_32.sgp";
        gpPack.setImgPath(npcImg);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpPack.setTitle("抽奖使者");
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("级别:未知");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("技能:无");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("介绍:");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(20);
        gpibean.setContent("   西游周年庆奖券,'抽奖使者',发放周年庆奖券的中奖奖品,给大家带来好运！");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpPack.setRtn_act_id(0);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_yrj_npcinfo(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        gpPack.setPage_id(714);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        final String npcImg = "yrds.sgp";
        gpPack.setImgPath(npcImg);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpPack.setTitle("愚人大使");
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("级别:未知");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("技能:无");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("介绍:");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(20);
        gpibean.setContent("   负责'恶搞令'兑换'伪诛仙剑',让你整蛊不断.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpPack.setRtn_act_id(0);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_yrj_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            final int type = req.getP1();
            gpPack.setPage_id(4126);
            gpPack.setPage_type(1);
            gpPack.setTitle("愚人大使");
            gpPack.setImgId(0);
            final String npcImg = "yrds.sgp";
            gpPack.setImgPath(npcImg);
            gpPack.setPage_style(7);
            gpPack.setRtn_act_id(0);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            gpPack.setRtn_act_id(0);
            gpPack.setRtn_p1(0);
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(15);
            gpibean.setContent("你愚我乐");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(15);
            gpibean.setContent("整蛊不断");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(15);
            gpibean.setContent("");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("恶搞令兑换诛仙剑(伪)可以让你在游戏里有一次无限制恶搞的机会,千万不要错过啊.");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent(" 马上兑换 ");
            gpibean.setAct_id(4126);
            gpibean.setP1(2);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(20);
            gpibean.setContent("  每10个可以兑换一个诛仙剑(伪),此道具可以在城内向其他玩家发起恶作剧pk.");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (type != 0 && type == 2) {
                final MyGoodsBean mygoods = Goods_Logic.getMyGoods(ses.getRoleid(), 324);
                if (mygoods != null && mygoods.getNum() >= 10) {
                    final int r = Goods_Logic.userAddGoods(ses.getRoleid(), 324, -10, 2);
                    if (r == 1) {
                        Goods_Logic.userAddGoods(ses.getRoleid(), 323, 1, 2);
                        RequestProcess.sendMsgBox(rps, "恭喜您成功兑换伪诛仙剑,赶紧进行您愚人节的恶作剧pk吧.");
                    }
                    else {
                        RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
                    }
                }
                else {
                    RequestProcess.sendMsgBox(rps, "您还没有凑齐10个恶搞令,快快打怪收集吧!");
                }
            }
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_mqj_npcinfo(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        gpPack.setPage_id(714);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        final String npcImg = "mama.sgp";
        gpPack.setImgPath(npcImg);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpPack.setTitle("母亲节大使");
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("级别:未知");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("技能:无");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("介绍:");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(20);
        gpibean.setContent("   负责'康乃馨'兑换'温馨礼品");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpPack.setRtn_act_id(0);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_mqj_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            final int type = req.getP1();
            boolean flag = true;
            final HDNpcBean bean = HDLogic.getHDNpcInfoById(24);
            if (bean == null) {
                RequestProcess.sendMsgBox(rps, "缺少NPC对话内容信息");
                RequestProcess.sendSiteInfo(req, rps, ses);
                return 1;
            }
            if (!bean.isOpen()) {
                RequestProcess.sendMsgBox(rps, "活动已结束!");
                RequestProcess.sendSiteInfo(req, rps, ses);
                return 1;
            }
            gpPack.setPage_id(6057);
            gpPack.setPage_type(2);
            gpPack.setPage_style(3);
            gpPack.setTitle(bean.getName());
            gpPack.setImgId(0);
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
            gpibean.setContent("   " + bean.getTitle());
            gpPack.list.add(gpibean);
            final MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 327);
            if (mgb != null && mgb.getNum() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(15);
                gpibean.setContent("已有数量:" + mgb.getNum() + "支");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(15);
                gpibean.setContent("已有数量:0支");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            int day = 0;
            if (TaskThread.now_date != null) {
                day = SanGuoUtil.DAY_OF_MONTH;
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("收集10支康乃馨与母亲节大使,兑换温馨礼品,每天最多兑换3次,已兑换了" + GoodsDAO.getkangnaixinTime(ses.getRoleid(), 0, day) + "次");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(53);
            gpibean.setContent(" 马上兑换 ");
            gpibean.setAct_id(6057);
            gpibean.setP1(2);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(20);
            gpibean.setContent("  打怪有几率掉落康乃馨");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (type != 0 && type == 2) {
                flag = false;
                final String str = Goods_Logic.openkangnaixin(ses.getRoleid());
                RequestProcess.sendMsgBox(rps, str);
                req.setP1(0);
                send_mqj_page(req, rps, ses);
                return 1;
            }
            if (flag) {
                rps.bufHT.put(600, gpPack);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_toupiao_npcinfo(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        gpPack.setPage_id(714);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        final String npcImg = "kefu.sgp";
        gpPack.setImgPath(npcImg);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpPack.setTitle("投票大使");
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("级别:未知");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("技能:无");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("介绍:");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(20);
        gpibean.setContent("   母亲节活动期间可以有一次投票机会,投给自己支持的专区");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpPack.setRtn_act_id(0);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_toupiao_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int act = req.getP1();
        final int id = req.getP2();
        gpPack.setPage_id(4128);
        gpPack.setPage_type(1);
        gpPack.setTitle("投票活动");
        gpPack.setImgId(0);
        gpPack.setImgPath("");
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (act == 1) {
            MTK_Logic.updateVoteCount(ses.getRoleid(), id);
            RequestProcess.sendMsgBox(rps, "恭喜你投票成功");
        }
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("每个30级以上玩家，活动期间可以有一次投票机会，投给自己支持的专区");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        final ArrayList<VoteCountBean> list = (ArrayList<VoteCountBean>)MTK_Logic.getVoteCount();
        for (int i = 0; i < list.size(); ++i) {
            final VoteCountBean bean = list.get(i);
            if (bean != null) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(String.valueOf(i + 1) + "." + bean.getName() + "(" + bean.getTime() + ")");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                if (!MTK_DAO.is_Vote(ses.getRoleid())) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("   ");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                    if (User.loadUserRole(ses.getRoleid()).getLvl() >= 30) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(57);
                        gpibean.setContent("投票");
                        gpibean.setAct_id(4128);
                        gpibean.setP1(1);
                        gpibean.setP2(bean.getId());
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                }
            }
        }
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_hd_npcinfo(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        gpPack.setPage_id(714);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        final String npcImg = "quyuan.sgp";
        gpPack.setImgPath(npcImg);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpPack.setTitle("粽子使者");
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("级别:未知");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("技能:无");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("介绍:");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(20);
        gpibean.setContent("  端午期间,粽子使者负责回收红枣和吃粽子送战斗经验哦!");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpPack.setRtn_act_id(0);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_hd_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final int actid = 25;
        final int pageid = 6066;
        final HDNpcBean npcbean = HDLogic.getHDNpcInfoById(actid);
        if (npcbean == null) {
            RequestProcess.sendMsgBox(rps, "缺少NPC对话内容信息");
            RequestProcess.sendSiteInfo(req, rps, ses);
            return 1;
        }
        if (!npcbean.isOpen()) {
            RequestProcess.sendMsgBox(rps, "活动已结束!");
            RequestProcess.sendSiteInfo(req, rps, ses);
            return 1;
        }
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int gid = req.getP1();
        final int act = req.getP2();
        gpPack.setPage_id(pageid);
        gpPack.setPage_type(1);
        gpPack.setTitle(npcbean.getName());
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(20);
        gpibean.setIs_NewLine(1);
        gpibean.setContent("   " + npcbean.getTitle());
        gpPack.list.add(gpibean);
        final MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 330);
        final MyGoodsBean mgb2 = Goods_Logic.getMyGoods(ses.getRoleid(), 276);
        final MyGoodsBean mgb3 = Goods_Logic.getMyGoods(ses.getRoleid(), 277);
        final MyGoodsBean mgb4 = Goods_Logic.getMyGoods(ses.getRoleid(), 278);
        if (act == 1) {
            RequestProcess.sendMsgBox_Sel(rps, "确定使用?", "使用", 4609, gid, 6066, 0, 0, 0);
            return 1;
        }
        if (act == 2) {
            RequestProcess.sendMsgBox_Sel(rps, "确定使用?", "使用", 4610, gid, 6066, 0, 0, 0);
            return 1;
        }
        if (mgb != null) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent(String.valueOf(mgb.getName()) + "(" + mgb.getNum() + ")");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(66);
            gpibean.setContent("使用");
            gpibean.setIs_NewLine(2);
            gpibean.setAct_id(6066);
            gpibean.setP1(mgb.getId());
            gpibean.setP2(1);
            gpPack.list.add(gpibean);
        }
        if (mgb2 != null) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent(String.valueOf(mgb2.getName()) + "(" + mgb2.getNum() + ")");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(66);
            gpibean.setContent("使用");
            gpibean.setIs_NewLine(2);
            gpibean.setAct_id(6066);
            gpibean.setP1(mgb2.getId());
            gpibean.setP2(2);
            gpPack.list.add(gpibean);
        }
        if (mgb3 != null) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent(String.valueOf(mgb3.getName()) + "(" + mgb3.getNum() + ")");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(66);
            gpibean.setContent("使用");
            gpibean.setIs_NewLine(2);
            gpibean.setAct_id(6066);
            gpibean.setP1(mgb3.getId());
            gpibean.setP2(2);
            gpPack.list.add(gpibean);
        }
        if (mgb4 != null) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent(String.valueOf(mgb4.getName()) + "(" + mgb4.getNum() + ")");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(66);
            gpibean.setContent("使用");
            gpibean.setIs_NewLine(2);
            gpibean.setAct_id(6066);
            gpibean.setP1(mgb4.getId());
            gpibean.setP2(2);
            gpPack.list.add(gpibean);
        }
        HDExplain(gpibean, gpPack, npcbean.getDescr());
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(53);
        gpibean.setContent("活动说明");
        gpibean.setIs_NewLine(1);
        gpibean.setAct_id(6012);
        gpibean.setP1(actid);
        gpibean.setP2(pageid);
        gpPack.list.add(gpibean);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_61_npcinfo(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        gpPack.setPage_id(714);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        final String npcImg = "kefu.sgp";
        gpPack.setImgPath(npcImg);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpPack.setTitle("六一使者");
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("级别:未知");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("技能:无");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("介绍:");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(20);
        gpibean.setContent("   6月1-3日,负责六一儿童节活动的详细说明,及活动物品的使用");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpPack.setRtn_act_id(0);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_61_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int act = req.getP1();
        gpPack.setPage_id(4160);
        gpPack.setPage_type(1);
        gpPack.setTitle("六一使者");
        gpPack.setImgId(0);
        final String npcImg = "";
        gpPack.setImgPath(npcImg);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("6.1活动时间：6.1-6.3日");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("1.散财童子降临");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("2.活动期间玩家体力值加倍赠送");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("3.6月1日当天体力值打怪有机会掉落小玩具,可以给10级以上仙宠使用,增加150倍的标准经验值");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("4.30级以上首次使用充值卡玩家者,除获得常规首次充值奖励外,还可获得额外赠送收仙金葫1个，微光之钥3个");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("5.6月1日当天国术大师降临");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_cj_hd_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
    	RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
        return 1;
    }
    
    public static int user_kb_card(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
    	RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
        return 1;
    }
    
    public static int send_cj_mpcard_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
    	RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
        return 1;
    }
    
    public static int send_item_user_goods_MP5_CZcard(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
    	RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
        return 1;
    }
    
    public static int mp5_Card_d_pay(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
    	RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
        return 1;
    }
    
    public static int mp5_Card_d_pay_do(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
    	RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
        return 1;
    }
    
    public static int duihuan_zxj_new(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int act = req.getP1();
        final String count = req.getP_str1();
        int amount = 0;
        if (count != null) {
            amount = Integer.parseInt(count);
        }
        boolean flag = true;
        gpPack.setPage_id(4003);
        gpPack.setPage_type(1);
        gpPack.setTitle("兑换诛仙剑(伪)");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (act == 1) {
            final MyGoodsBean egaoling = Goods_Logic.getMyGoods(ses.getRoleid(), 324);
            if (amount <= 0) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "兑换数量不能为0,请您重新输入");
            }
            else if (amount * 10 > egaoling.getNum()) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "兑换数量超过上限,请您重新输入");
            }
            else {
                Goods_Logic.userAddGoods(ses.getRoleid(), 323, amount, 90);
                Goods_Logic.userAddGoods(ses.getRoleid(), 324, -(amount * 10), 90);
                RequestProcess.sendMsgBox(rps, "恭喜您成功兑换诛仙剑(伪)" + amount + "枚");
            }
        }
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(20);
        gpibean.setContent("4月至,恶搞到,诛仙剑(伪)带您嗨在愚人季");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(20);
        gpibean.setContent("兑换说明：10个恶搞令可兑换一个诛仙剑(伪)");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("请输入兑换数量：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("0");
        gpibean.setP1(21);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(53);
        gpibean.setContent(" 确定 ");
        gpibean.setAct_id(4003);
        gpibean.setP1(1);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(20);
        gpibean.setContent("4月1日菩提老祖开科传授仙法,可每次帮玩家提高1000技能熟练度，每个玩家或仙宠最多学习10次");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(20);
        gpibean.setContent("1-3日活动期间，体力值打怪掉落恶搞令(1/10)，每10个可以兑换一个诛仙剑(伪)，此道具可以在城内向其他玩家发起恶作剧pk，被pk的玩家会受到和pk一样的提示，但战斗结束后，收到提示信息，告知此为恶作剧，并不会有真实损失。活动结束后，未兑换的恶搞令和未使用的诛仙剑(伪)会消失。");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int duihuan_zxj(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int act = req.getP1();
        String count = "";
        int amount = 0;
        if (!req.getP_str1().equals(null) && !req.getP_str1().equals("")) {
            count = req.getP_str1();
            amount = Integer.valueOf(count);
        }
        gpPack.setPage_id(4003);
        gpPack.setPage_type(1);
        gpPack.setTitle("兑换诛仙剑(伪)");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        MyGoodsBean egaoling = Goods_Logic.getMyGoods(ses.getRoleid(), 324);
        if (act == 1) {
            if (amount <= 0 || amount > 10) {
                RequestProcess.sendMsgBox(rps, "兑换数量不能为0或超过10,请您重新输入");
                return 2;
            }
            if (egaoling == null || amount * 10 > egaoling.getNum()) {
                if (egaoling == null) {
                    RequestProcess.sendMsgBox(rps, "您目没有恶搞令，还无法兑换哦！");
                }
                else {
                    RequestProcess.sendMsgBox(rps, "您目前只有" + egaoling.getNum() + "个恶搞令，还无法兑换哦！");
                }
                return 2;
            }
            Goods_Logic.userAddGoods(ses.getRoleid(), 323, amount, 90);
            Goods_Logic.userAddGoods(ses.getRoleid(), 324, -(amount * 10), 90);
            RequestProcess.sendMsgBox(rps, "恭喜您成功兑换诛仙剑(伪)" + amount + "枚");
        }
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(12);
        gpibean.setContent("       4月至,恶搞到");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(12);
        gpibean.setContent("   诛仙剑(伪)带您嗨在愚人季");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(20);
        gpibean.setContent("兑换说明：10个恶搞令可兑换一个诛仙剑(伪)");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        egaoling = Goods_Logic.getMyGoods(ses.getRoleid(), 324);
        if (egaoling != null) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(20);
            gpibean.setContent("您目前拥有恶搞令：" + egaoling.getNum() + "枚");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        else {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(20);
            gpibean.setContent("您还没有恶搞令,快去打怪获取吧");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(20);
        gpibean.setContent("请输入兑换数量：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(35);
        gpibean.setContent("1");
        gpibean.setP1(10);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(56);
        gpibean.setContent("确定兑换");
        gpibean.setAct_id(4003);
        gpibean.setP1(1);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int huodong_jieshao(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int act = req.getP1();
        String count = "";
        int amount = 0;
        if (!req.getP_str1().equals(null) && !req.getP_str1().equals("")) {
            count = req.getP_str1();
            amount = Integer.valueOf(count);
        }
        gpPack.setPage_id(4003);
        gpPack.setPage_type(1);
        gpPack.setTitle("兑换诛仙剑(伪)");
        gpPack.setImgId(0);
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(12);
        gpibean.setContent("活动时间：1-3日");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(12);
        gpibean.setContent("1.1-3日，散财童子金砖散不停");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(20);
        gpibean.setContent("2.1-3日，所有玩家体力值加倍赠送");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(20);
        gpibean.setContent("3.4月1日菩提老祖开科传授仙法,可每次帮玩家提高1000技能熟练度，每个玩家或仙宠最多学习10次");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(20);
        gpibean.setContent("4.1-3日活动期间，体力值打怪掉落恶搞令，每10个可以兑换一个诛仙剑(伪)，此道具可以在城内向其他玩家发起恶作剧pk，被pk的玩家会受到和pk一样的提示，但战斗结束后，收到提示信息，告知此为恶作剧，并不会有真实损失。活动结束后，未兑换的恶搞令和未使用的诛仙剑(伪)会消失。");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_hd_phone_cj_npc_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            final int actid = 98;
            final int pageid = 6058;
            final HDNpcBean bean = HDLogic.getHDNpcInfoById(actid);
            if (bean == null) {
                RequestProcess.sendMsgBox(rps, "缺少NPC对话内容信息");
                RequestProcess.sendSiteInfo(req, rps, ses);
                return 1;
            }
            if (!bean.isOpen()) {
                RequestProcess.sendMsgBox(rps, "活动已结束!");
                RequestProcess.sendSiteInfo(req, rps, ses);
                return 1;
            }
            final int p1 = req.getP1();
            if (p1 > 0) {
                String phone = null;
                try {
                    phone = req.getP_str1().trim();
                }
                catch (Exception ex) {}
                final String msg = HDLogic.insertPlayerPhone((int)req.getAccount_id(), ses, phone);
                if (msg != null) {
                    if (msg.equals("entryPhone")) {
                        RequestProcess.sendMsgBox_Sel_Type3(rps, "您没有绑定手机号,无法参加活动,请赶快绑定手机号吧", "取消", pageid, 0, 0, 0, 0, 0, "确定", 14451, 0, 0, 0, 0, 0);
                    }
                    else {
                        RequestProcess.sendMsgBox(rps, msg);
                    }
                }
                req.setP1(0);
                return send_hd_phone_cj_npc_page(req, rps, ses);
            }
            gpPack.setPage_id(pageid);
            gpPack.setPage_type(1);
            gpPack.setTitle(bean.getName());
            gpPack.setImgId(0);
            gpPack.setPage_style(7);
            gpPack.setRtn_act_id(0);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            HDSubject(gpibean, gpPack, bean.getTitle(), bean.getHdtime());
            final int applyCount = HDLogic.getApplyPhoneRoleNum();
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(17);
            gpibean.setContent(String.valueOf(applyCount) + "人已经参与活动");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            final HDPhoneBean hpBean = HDLogic.getRolePhoneInfoByRoleid(ses.getRoleid());
            if (hpBean != null) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("您尾数为" + hpBean.getPhone().substring(hpBean.getPhone().length() - 4, hpBean.getPhone().length()) + "的手机号已经报名成功了哦");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(20);
                gpibean.setContent("请在下面输入您的手机号码,报名参与本次赢手机大奖活动");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(35);
                gpibean.setContent("");
                gpibean.setP1(11);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("我要报名");
                gpibean.setP1(1);
                gpibean.setAct_id(6058);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(53);
            gpibean.setContent("奖品展示");
            gpibean.setIs_NewLine(1);
            gpibean.setAct_id(6059);
            gpibean.setP1(pageid);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(53);
            gpibean.setContent("活动详情");
            gpibean.setIs_NewLine(2);
            gpibean.setAct_id(4136);
            gpibean.setP1(actid);
            gpibean.setP2(pageid);
            gpPack.list.add(gpibean);
            HDExplain(gpibean, gpPack, bean.getDescr());
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_hd_phone_show_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            final int pageid = req.getP1();
            gpPack.setPage_id(6059);
            gpPack.setPage_type(1);
            gpPack.setTitle("高清手机");
            gpPack.setImgId(0);
            gpPack.setImgPath("gqsj.sgp");
            gpPack.setPage_style(7);
            gpPack.setRtn_act_id(pageid);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(99);
            gpibean.setContent("");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            final String str = "【汉风价格】699元|【品牌型号】CF109|【操作系统】Android 安卓4.0.4|【内存容量】机身内存512MB，支持32GTF卡扩展|【数据传输】USB数据线传输，蓝牙2.0数据传输 |【上网功能】WAP浏览器，GPRS下载，GPRS流量计数器 WIFI无线上网 |【音乐播放】支持MP3/WAV/WMA等众多音乐格式. 后台播放,机身外置扬声器,超大声外放及循环播放|【影片播放】支持3GP，MP4，AVI视频文件格式|【照相功能】300万高清照像，相册，双摄像头 |【摄像功能】支持有声摄像，时间根据内存大小而定";
            final String[] strarray = str.split("\\|");
            for (int i = 0; i < strarray.length; ++i) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(strarray[i]);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_hd_phone_kj_npc_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            final int actid = 97;
            final int pageid = 6062;
            final HDNpcBean bean = HDLogic.getHDNpcInfoById(actid);
            if (bean == null) {
                RequestProcess.sendMsgBox(rps, "缺少NPC对话内容信息");
                RequestProcess.sendSiteInfo(req, rps, ses);
                return 1;
            }
            if (!bean.isOpen()) {
                RequestProcess.sendMsgBox(rps, "活动已结束!");
                RequestProcess.sendSiteInfo(req, rps, ses);
                return 1;
            }
            final int p1 = req.getP1();
            if (p1 > 0) {
                final String msg = HDLogic.send_award(ses, (int)req.getAccount_id());
                RequestProcess.sendMsgBox(rps, msg);
                req.setP1(0);
                return send_hd_phone_kj_npc_page(req, rps, ses);
            }
            gpPack.setPage_id(pageid);
            gpPack.setPage_type(1);
            gpPack.setTitle(bean.getName());
            gpPack.setImgId(0);
            gpPack.setPage_style(7);
            gpPack.setRtn_act_id(0);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            HDSubject(gpibean, gpPack, bean.getTitle(), bean.getHdtime());
            final HDPhoneBean hpBean = HDLogic.getRolePhoneInfoByRoleid(ses.getRoleid());
            if (hpBean != null) {
                if (hpBean.getState() == 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(20);
                    gpibean.setContent("天灵灵,地灵灵");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(53);
                    gpibean.setContent("我要抽奖");
                    gpibean.setIs_NewLine(1);
                    gpibean.setAct_id(6062);
                    gpibean.setP1(1);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(12);
                    gpibean.setContent("您已成功抽奖，谢谢参与");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("您没有资格参与本次抽奖活动");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(53);
            gpibean.setContent("奖品展示");
            gpibean.setIs_NewLine(1);
            gpibean.setAct_id(6059);
            gpibean.setP1(pageid);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(53);
            gpibean.setContent("获奖名单");
            gpibean.setIs_NewLine(1);
            gpibean.setAct_id(6063);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(53);
            gpibean.setContent("活动说明");
            gpibean.setIs_NewLine(1);
            gpibean.setAct_id(4136);
            gpibean.setP1(actid);
            gpibean.setP2(pageid);
            gpPack.list.add(gpibean);
            HDExplain(gpibean, gpPack, bean.getDescr());
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_phone_player_list(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        gpPack.setPage_id(6063);
        gpPack.setPage_type(2);
        gpPack.setTitle("获奖名单");
        gpPack.setImgId(0);
        gpPack.setPage_style(7);
        gpPack.setRtn_act_id(6062);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final ArrayList<String[]> list = (ArrayList<String[]>)HDLogic.getPlayerMasterPhoneMsgs();
        if (list != null && list.size() > 0) {
            for (final String[] str : list) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(str[0]);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(str[1]);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        else {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("暂时没有获奖名单");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static void HDSubject(GLN_Page_Item_Bean gpibean, final GLN_Page_Pack gpPack, final String subject, final String hdTime) {
        if (subject != null && subject.length() > 0) {
            final String[] hdsubject = subject.split("\\|");
            for (int i = 0; i < hdsubject.length; ++i) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(16);
                gpibean.setContent(hdsubject[i]);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(17);
        gpibean.setContent("活动时间:" + hdTime + "日");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(99);
        gpibean.setContent(" ");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
    }
    
    public static void HDExplain(GLN_Page_Item_Bean gpibean, final GLN_Page_Pack gpPack, final String explain) {
        if (explain != null && explain.length() > 0) {
            final String[] hd_explain = explain.split("\\|");
            for (int i = 0; i < hd_explain.length; ++i) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(hd_explain[i]);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
    }
    
    public static void HDDescr(GLN_Page_Item_Bean gpibean, final GLN_Page_Pack gpPack, final String descr) {
        if (descr != null && descr.length() > 0) {
            final String[] hdsubject = descr.split("\\|");
            for (int i = 0; i < hdsubject.length; ++i) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(20);
                gpibean.setContent(hdsubject[i]);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
    }
    
    public static int send_new_player_present(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int p1 = req.getP1();
        final String id = req.getP_str1().trim();
        boolean flag = true;
        final String lbname = "公会礼包";
        gpPack.setPage_id(6051);
        gpPack.setPage_type(1);
        gpPack.setTitle(lbname);
        gpPack.setImgId(0);
        gpPack.setPage_style(7);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (p1 == 1) {
            try {
                final String name = User.getRoleName(ses.getSid());
                RequestProcess.sendMsgBox(rps, HDLogic.sendNewPlayerPresent(req.getAccount_id(), ses.getRoleid(), name, id));
            }
            catch (Exception ex) {}
            flag = false;
            req.setP1(0);
            return send_new_player_present(req, rps, ses);
        }
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(16);
        gpibean.setContent("西游送新年礼包");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(16);
        gpibean.setContent("海量大礼想着您");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(16);
        gpibean.setContent("活动时间:即日起");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(99);
        gpibean.setContent("");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        if (HDLogic.getNewPlayerPresentBySg_Userid((int)req.getAccount_id())) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("您已经成功领取过了哦");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        else {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(20);
            gpibean.setContent("请输入您的兑换码");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(30);
            gpibean.setContent("");
            gpibean.setP1(10);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(57);
            gpibean.setContent("确认");
            gpibean.setP1(1);
            gpibean.setAct_id(6082);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_use_fj_xfs(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final int gid = req.getP1();
            final int cid = req.getP2();
            final int type = req.getP3();
            req.setP1(0);
            req.setP2(0);
            req.setP3(0);
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            final int actid = 125;
            final int page_id = 6500;
            final HDNpcBean bean = HDLogic.getHDNpcInfoById(actid);
            if (bean == null) {
                RequestProcess.sendMsgBox(rps, "缺少NPC对话内容信息");
                RequestProcess.sendSiteInfo(req, rps, ses);
                return 1;
            }
            if (!bean.isOpen()) {
                RequestProcess.sendMsgBox(rps, "活动已结束!");
                RequestProcess.sendSiteInfo(req, rps, ses);
                return 1;
            }
            gpPack.setPage_id(page_id);
            gpPack.setPage_type(1);
            gpPack.setTitle(bean.getName());
            gpPack.setPage_style(3);
            gpPack.setRtn_act_id(0);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(20);
            gpibean.setIs_NewLine(1);
            gpibean.setContent("   " + bean.getTitle());
            gpPack.list.add(gpibean);
            if (cid > 0) {
                int gold = 0;
                if (gid == 147) {
                    gold = 60;
                }
                else if (gid == 148) {
                    gold = 80;
                }
                else if (gid == 149) {
                    gold = 100;
                }
                if (type == 1) {
                    RequestProcess.sendMsgBox(rps, HDLogic.useCortegeBook(ses.getSid(), ses.getRoleid(), cid, gid));
                    req.setP1(gid);
                    return send_user_fj_list(req, rps, ses);
                }
                RequestProcess.sendMsgBox_Sel_Type3(rps, "您确定要消耗" + gold + "金砖购买并使用吗？", "确定", page_id, gid, cid, 1, 0, 0, "取消", page_id, gid, 0, 0, 0, 0);
                return 1;
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(62);
                gpibean.setContent("使用初级仙宠金丹");
                gpibean.setAct_id(6501);
                gpibean.setP1(147);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(62);
                gpibean.setContent("使用高级仙宠金丹");
                gpibean.setAct_id(6501);
                gpibean.setP1(148);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(62);
                gpibean.setContent("使用特级仙宠金丹");
                gpibean.setAct_id(6501);
                gpibean.setP1(149);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                HDExplain(gpibean, gpPack, bean.getDescr());
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(53);
                gpibean.setContent("活动说明");
                gpibean.setIs_NewLine(1);
                gpibean.setAct_id(6012);
                gpibean.setP1(actid);
                gpibean.setP2(6500);
                gpPack.list.add(gpibean);
                rps.bufHT.put(600, gpPack);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static int send_user_fj_list(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        try {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            final int gid = req.getP1();
            req.setP1(0);
            final int page_id = 6500;
            gpPack.setRtn_act_id(page_id);
            if (gid == 147 || gid == 148 || gid == 149) {
                final Goods_Bean gb = Goods_Logic.getGoodsInfo(gid);
                if (gb != null) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("使用" + gb.getName());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(15);
                    gpibean.setContent("今日活动仙宠可以享受20次五倍仙宠金丹效果.");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    final ArrayList<CortegeBean> list2 = (ArrayList<CortegeBean>)CortegeLogic.getPlayerAllCortege(ses.getRoleid());
                    final ArrayList<CortegeBean> list3 = new ArrayList<CortegeBean>();
                    for (final CortegeBean bean : list2) {
                        if (gid == 147 && bean.getLvl() >= 0 && bean.getLvl() < 41) {
                            if (bean.getSort() != 3 && bean.getSort() != 4 && bean.getSort() != 5 && bean.getSort() != 2) {
                                continue;
                            }
                            list3.add(bean);
                        }
                        else if (gid == 148 && bean.getLvl() > 40 && bean.getLvl() < 71) {
                            if (bean.getSort() != 3 && bean.getSort() != 4 && bean.getSort() != 5 && bean.getSort() != 2) {
                                continue;
                            }
                            list3.add(bean);
                        }
                        else {
                            if (gid != 149 || bean.getLvl() <= 70 || bean.getLvl() >= User.getFJLvlLimit(bean.getRoletype()) || (bean.getSort() != 3 && bean.getSort() != 4 && bean.getSort() != 5 && bean.getSort() != 2)) {
                                continue;
                            }
                            list3.add(bean);
                        }
                    }
                    if (list3.size() == 0) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("没有可以使用" + gb.getName() + "的仙宠");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                    else {
                        int N = 0;
                        if (list3.size() % 100 > 0) {
                            N = list3.size() / 100;
                            ++N;
                        }
                        else {
                            N = list3.size() / 100;
                        }
                        int pageid = req.getP5();
                        if (pageid >= N) {
                            pageid = 0;
                        }
                        if (N > 1) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(57);
                            gpibean.setContent("更多");
                            gpibean.setAct_id(6501);
                            gpibean.setP1(gid);
                            gpibean.setP5(pageid + 1);
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                        }
                        final int pAGE_COUNT = 100;
                        final int start = pAGE_COUNT * pageid;
                        if (list3.size() > 0) {
                            for (int i = start; i < start + pAGE_COUNT && i < list3.size(); ++i) {
                                final CortegeBean cb = list3.get(i);
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(10);
                                gpibean.setContent(String.valueOf(cb.getLvl()) + "级" + cb.getName() + "(" + NPCLogic.getNpcSort(cb.getSort()).getName() + ")");
                                gpibean.setIs_NewLine(1);
                                gpPack.list.add(gpibean);
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(57);
                                gpibean.setContent("选择");
                                gpibean.setAct_id(page_id);
                                gpibean.setP1(gid);
                                gpibean.setP2(cb.getId());
                                gpibean.setIs_NewLine(0);
                                gpPack.list.add(gpibean);
                            }
                        }
                    }
                }
            }
            rps.bufHT.put(600, gpPack);
        }
        catch (Exception e) {
            e.printStackTrace();
            return -9;
        }
        return 1;
    }
    
    public static boolean isPayBackGoldCard() {
        try {
            final ArrayList<String> list = (ArrayList<String>)HDLogic.selectPayBackGoldSetting();
            if (list != null && list.size() > 1) {
                final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                final long timeStart = sdf.parse(list.get(0)).getTime();
                final long timeEnd = sdf.parse(list.get(1)).getTime();
                if (timeStart < System.currentTimeMillis() && timeEnd > System.currentTimeMillis()) {
                    return true;
                }
            }
        }
        catch (ParseException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public static boolean isUseBackGoldCard() {
        try {
            final ArrayList<String> list = (ArrayList<String>)HDLogic.selectPayBackGoldSetting();
            if (list != null && list.size() > 3) {
                final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                final long timeStart = sdf.parse(list.get(2)).getTime();
                final long timeEnd = sdf.parse(list.get(3)).getTime();
                if (timeStart < System.currentTimeMillis() && timeEnd > System.currentTimeMillis()) {
                    return true;
                }
            }
        }
        catch (ParseException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public static boolean isUseGoldBackGold() {
        try {
            final ArrayList<String> list = (ArrayList<String>)HDLogic.selectPayBackGoldSetting();
            if (list != null && list.size() > 5) {
                final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                final long timeStart = sdf.parse(list.get(4)).getTime();
                final long timeEnd = sdf.parse(list.get(5)).getTime();
                if (timeStart < System.currentTimeMillis() && timeEnd > System.currentTimeMillis()) {
                    return true;
                }
            }
        }
        catch (ParseException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public static boolean isGetUseGoldBackGold() {
        try {
            final ArrayList<String> list = (ArrayList<String>)HDLogic.selectPayBackGoldSetting();
            if (list != null && list.size() > 7) {
                final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                final long timeStart = sdf.parse(list.get(6)).getTime();
                final long timeEnd = sdf.parse(list.get(7)).getTime();
                if (timeStart < System.currentTimeMillis() && timeEnd > System.currentTimeMillis()) {
                    return true;
                }
            }
        }
        catch (ParseException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public static boolean isD11NpcShow() {
        try {
            final ArrayList<String> list = (ArrayList<String>)HDLogic.selectPayBackGoldSetting();
            if (list != null && list.size() > 1) {
                final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                final long timeStart = sdf.parse(list.get(0)).getTime();
                final long timeEnd = sdf.parse(list.get(list.size() - 1)).getTime();
                if (timeStart < System.currentTimeMillis() && timeEnd > System.currentTimeMillis()) {
                    return true;
                }
            }
        }
        catch (ParseException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public static int send_PayBackGoldCard(final int roleid) {
        if (isPayBackGoldCard()) {
            if (HDLogic.selectPayBackGoldCardToday(roleid) != null) {
                return 1;
            }
            final Random rand = new Random();
            final int num = rand.nextInt(100);
            int payNum = 0;
            int backNum = 0;
            if (SanGuoUtil.DAY_OF_MONTH == 11 && SanGuoUtil.MONTH == 10) {
                payNum = 100;
                backNum = 3000;
            }
            else if (num < 5) {
                payNum = 10;
                backNum = 100;
            }
            else if (num < 10) {
                payNum = 10;
                backNum = 200;
            }
            else if (num < 20) {
                payNum = 10;
                backNum = 300;
            }
            else if (num < 25) {
                payNum = 30;
                backNum = 300;
            }
            else if (num < 30) {
                payNum = 30;
                backNum = 600;
            }
            else if (num < 40) {
                payNum = 30;
                backNum = 1000;
            }
            else if (num < 45) {
                payNum = 50;
                backNum = 500;
            }
            else if (num < 50) {
                payNum = 50;
                backNum = 1000;
            }
            else if (num < 70) {
                payNum = 50;
                backNum = 1500;
            }
            else if (num < 75) {
                payNum = 100;
                backNum = 1000;
            }
            else if (num < 80) {
                payNum = 100;
                backNum = 2000;
            }
            else {
                payNum = 100;
                backNum = 3000;
            }
            HDLogic.insertPayBackGoldCard(roleid, payNum, backNum, 158);
            ChatLogic.addSystemMessage(roleid, "恭喜您获得充" + payNum + "元,返" + backNum + "金砖兑换券一张,可在双十一使者处查看");
            final Session ses = Session.getSession(roleid);
            if (ses != null) {
                ses.setAttribute("HD11_11", (Object)"1");
            }
        }
        return 1;
    }
    
    public static int send_UsePayGoldCard(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final StringBuilder sb = new StringBuilder(String.valueOf(ses.getRoleid()));
        synchronized (sb.toString().intern()) {
            long lastacttime = 0L;
            try {
                lastacttime = (long)ses.getAttribute("HD_UsePayGoldCard");
            }
            catch (Exception ex) {}
            if (System.currentTimeMillis() - lastacttime <= 3000L) {
                RequestProcess.sendMsgBox(rps, "操作太快,请稍后再试");
                // monitorexit(sb.toString().intern())
                return -1;
            }
            ses.setAttribute("HD_UsePayGoldCard", (Object)System.currentTimeMillis());
            if (!isUseBackGoldCard()) {
                RequestProcess.sendMsgBox(rps, "活动已结束");
                // monitorexit(sb.toString().intern())
                return -1;
            }
            final int id = req.getP1();
            final PayBackGoldBean bean = HDLogic.selectPayBackGoldCardById(id, ses.getRoleid());
            if (bean == null || bean.getState() != 0) {
                RequestProcess.sendMsgBox(rps, "金券已失效.");
                // monitorexit(sb.toString().intern())
                return 1;
            }
            final int cardAllNum = HDLogic.selectPayBackGoldAllNumByRid(ses.getRoleid());
            final int addGoldLog = HDLogic.getUserGoldLogsByType(ses.getRoleid(), 158);
            if (addGoldLog > cardAllNum) {
                RoleLogic.lockRoleLogon(1000, ses.getRoleid(), -1, "双11充值返金卡超过最大数量，请核对充值情况或者通知技术人员处理");
                // monitorexit(sb.toString().intern())
                return -1;
            }
            final ArrayList<String> setlist = (ArrayList<String>)HDLogic.selectPayBackGoldSetting();
            final int changeSum = HDLogic.getUserChangeSum(ses.getRoleid());
            final int payAllNum = HDLogic.getUserPayAllRMBNum(ses.getRoleid(), (String)setlist.get(2), (String)setlist.get(3));
            final int canUseNum = payAllNum - changeSum;
            if (canUseNum < bean.getPay()) {
                RequestProcess.sendMsgBox(rps, "充值额度不足.");
                // monitorexit(sb.toString().intern())
                return -1;
            }
            if (HDLogic.updatePayBackGoldCardState(id, ses.getRoleid()) == 1) {
                if (HDLogic.insertPayBackGoldCardLOG(id, ses.getRoleid(), bean.getPay(), bean.getGold()) == 1) {
                    TempLogic.userAddGold(ses.getRoleid(), bean.getGold(), 158, 0, 0);
                    RequestProcess.sendMsgBox(rps, "恭喜您成功获得" + bean.getGold() + "金砖");
                }
                else {
                    RequestProcess.sendMsgBox(rps, "兑换失败，请联系客服查看");
                }
            }
            else {
                RequestProcess.sendMsgBox(rps, "兑换失败，请联系客服查看");
            }
        }
        // monitorexit(sb.toString().intern())
        return 1;
    }
    
    public static int send_PayBackCardNPC(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final int id = req.getP1();
        final int gold = req.getP2();
        final int pay = req.getP3();
        final int type = req.getP4();
        final ArrayList<String> setlist = (ArrayList<String>)HDLogic.selectPayBackGoldSetting();
        if (setlist == null) {
            RequestProcess.sendMsgBox(rps, "活动已结束");
            return 1;
        }
        int changeSum = HDLogic.getUserChangeSum(ses.getRoleid());
        final int payAllNum = HDLogic.getUserPayAllRMBNum(ses.getRoleid(), (String)setlist.get(2), (String)setlist.get(3));
        if (type == 1 && gold > 0 && pay > 0) {
            req.setP5(payAllNum - changeSum);
            send_UsePayGoldCard(req, rps, ses);
            changeSum = HDLogic.getUserChangeSum(ses.getRoleid());
        }
        final StringBuilder sb = new StringBuilder(String.valueOf(ses.getRoleid()));
        synchronized (sb.toString().intern()) {
            if (type == 2 && isGetUseGoldBackGold()) {
                final int back = -TempLogic.getD11BackGoldNum(ses.getRoleid(), (String)setlist.get(4), (String)setlist.get(5)) / 2;
                if (HDLogic.insertGBGLogs(ses.getRoleid(), back) == 1) {
                    TempLogic.userAddGold(ses.getRoleid(), back, 159, 0, 0);
                }
            }
        }
        // monitorexit(sb.toString().intern())
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        gpPack.setPage_id(6624);
        gpPack.setPage_type(1);
        gpPack.setTitle("双十一金券使者");
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (isPayBackGoldCard() || isUseBackGoldCard()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(53);
            gpibean.setContent("活动说明");
            gpibean.setIs_NewLine(1);
            gpibean.setAct_id(6625);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(12);
            if (isPayBackGoldCard()) {
                gpibean.setContent("9到11日充值后可以使用兑换券");
            }
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            final ArrayList<PayBackGoldBean> list = (ArrayList<PayBackGoldBean>)HDLogic.selectPayBackGoldCard(ses.getRoleid());
            for (final PayBackGoldBean bean : list) {
                if (bean.getState() == 0) {
                    if (isUseBackGoldCard()) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("充值" + bean.getPay() + "元,返" + bean.getGold() + "金砖");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(53);
                        gpibean.setContent("使用");
                        gpibean.setIs_NewLine(0);
                        gpibean.setAct_id(6624);
                        gpibean.setP1(bean.getId());
                        gpibean.setP2(bean.getGold());
                        gpibean.setP3(bean.getPay());
                        gpibean.setP4(1);
                        gpPack.list.add(gpibean);
                    }
                    else {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("充值" + bean.getPay() + "元,兑换" + bean.getGold() + "金砖     待用");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                }
            }
            for (final PayBackGoldBean bean : list) {
                if (bean.getState() == 1) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("充值" + bean.getPay() + "元,兑换" + bean.getGold() + "金砖");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(15);
                    gpibean.setContent("已使用");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
        }
        if (isUseGoldBackGold() || isGetUseGoldBackGold()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(12);
            gpibean.setContent("双11购物节当天，宝库购买道具、房子升级、军训、坐骑升级喂养，副将宴请，以上所消费金砖返利50%，12-14号可在双十一使者处领取");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            final int back2 = -TempLogic.getD11BackGoldNum(ses.getRoleid(), (String)setlist.get(4), (String)setlist.get(5)) / 2;
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("可领取返利金砖:" + back2);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (isGetUseGoldBackGold() && back2 > 0) {
                if (HDLogic.selectGBGLogs(ses.getRoleid()) == 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(53);
                    gpibean.setContent("领取");
                    gpibean.setIs_NewLine(0);
                    gpibean.setAct_id(6624);
                    gpibean.setP4(2);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("已领取");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
        }
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_PayBackCard_Helper(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        gpPack.setPage_id(6625);
        gpPack.setPage_type(1);
        gpPack.setTitle("活动说明");
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(6624);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("玩家在11月1日至11日期间，每日进行充值(不少于1元)，就可以获得一张随机的充值额外奖励金砖券(每日限一次)，此券可以在11月9-11日激活使用。");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("金券使用方法：11月9-11日期间充值金券对应金额可以使用金券，获得额外金砖奖励");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(12);
        gpibean.setContent("注：使用金券需要在11月9-11日期间进行充值，9日之前的充值只获取兑换券，不做奖励金额累计");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_TP_Subarea(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final int tpid = req.getP1();
        final int type = req.getP2();
        if (!HDUtil.isActStart(86, 0)) {
            RequestProcess.sendMsgBox(rps, "活动已结束!");
            return 1;
        }
        if (User.loadUserRole(ses.getRoleid()).getLvl() < 30) {
            RequestProcess.sendMsgBox(rps, "本活动限29级以上用户参加");
            return 1;
        }
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        gpPack.setPage_id(6626);
        gpPack.setPage_type(1);
        gpPack.setTitle("投票选分区");
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("新区名称，由你选择");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        if (HDLogic.selectTpLogsByRid(ses.getRoleid()) == 0) {
            if (type == 1) {
                HDLogic.insertTpLogs(ses.getRoleid());
                HDLogic.updateTpMain(tpid);
            }
            final ArrayList<TPMainBean> list = (ArrayList<TPMainBean>)HDLogic.selectTpMain(type);
            if (list != null) {
                for (final TPMainBean bean : list) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(bean.getName());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    if (type == 1) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("  " + bean.getN() + "票");
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                    else {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(53);
                        gpibean.setContent("投票");
                        gpibean.setIs_NewLine(0);
                        gpibean.setAct_id(6626);
                        gpibean.setP1(bean.getId());
                        gpibean.setP2(1);
                        gpPack.list.add(gpibean);
                    }
                }
            }
        }
        else {
            final ArrayList<TPMainBean> list = (ArrayList<TPMainBean>)HDLogic.selectTpMain(1);
            if (list != null) {
                for (final TPMainBean bean : list) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(bean.getName());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("  " + bean.getN() + "票");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
        }
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static synchronized int send_upgame_prize(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        if (SanGuoUtil.getMerId() != 7) {
            return 1;
        }
        if (!SanGuoUtil.has_UPGAME || !HDUtil.isActStart(87, 0) || HDLogic.selectUpGame() > 2000) {
            RequestProcess.sendMsgBox(rps, "活动已结束!");
            return 1;
        }
        final int p1 = req.getP1();
        final int cln = Integer.parseInt(req.getCln_ver());
        final int base_cln = 355;
        if (p1 == 1 && HDLogic.selectUpdateGamePrize(req.getSg_userid()) == 0) {
            if (Integer.parseInt(req.getCln_ver()) != base_cln) {
                RequestProcess.sendMsgBox(rps, "请在官网17hf.cn下载最新客户端");
                return 1;
            }
            if (User.loadUserRole(ses.getRoleid()).getLvl() < 50) {
                RequestProcess.sendMsgBox(rps, "本活动限50级以上用户参加");
                return 1;
            }
            if (HDLogic.addUpdateGamePrize(req.getSg_userid()) == 1) {
                RequestProcess.sendMsgBox(rps, "领取成功");
                Goods_Logic.userAddGoods(ses.getRoleid(), 73, 1, 90);
            }
            else {
                RequestProcess.sendMsgBox(rps, "已经领取过礼盒");
            }
        }
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        gpPack.setPage_id(6635);
        gpPack.setPage_type(1);
        gpPack.setTitle("更新使者");
        gpPack.setPage_style(3);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("由于支付宝安全性升级，使用支付宝充值需要到官网17hf.cn下载最新客户端，50级以上玩家在更新后，每个账号可领取礼盒一次，数量有限，领完结束，请大家尽快领取。");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        if (User.getLvl(ses.getRoleid()) > 49) {
            if (cln == base_cln) {
                if (HDLogic.selectUpdateGamePrize(req.getSg_userid()) == 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(53);
                    gpibean.setContent("领取");
                    gpibean.setIs_NewLine(0);
                    gpibean.setAct_id(6635);
                    gpibean.setP1(1);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("已经领过该礼包");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("请到官网17hf.cn下载最新安装包");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        else {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("当前等级不足50级");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(12);
        gpibean.setContent("（注：单个账号只能领取一次）");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
}
