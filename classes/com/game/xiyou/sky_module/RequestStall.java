package com.game.xiyou.sky_module;

import com.game.xiyou.manager.*;
import com.sjgo5.forum.*;
import com.game.xiyou.*;
import com.game.xiyou.sky_module.pack.*;
import com.game.xiyou.mtk.bean.*;
import com.game.xiyou.fight.*;
import com.game.xiyou.bean.*;
import java.util.*;
import com.game.xiyou.logic.*;
import com.game.xiyou.db.*;

public class RequestStall
{
    private static byte[] add_goods;
    public static String add_stall_addcortege;
    
    static {
        RequestStall.add_goods = new byte[1];
        RequestStall.add_stall_addcortege = "";
    }
    
    public static int send_stall_index(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
        final GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final GLN_List_Page_Item_Bean bean = new GLN_List_Page_Item_Bean();
        final int otype = req.getP1();
        final int upact = req.getP2();
        boolean flag = true;
        gpPack.setPage_id(1264);
        gpPack.setPage_type(2);
        gpPack.setTitle("市场");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setPage_tab(1);
        gpPack.setPage_action(1);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        int type = req.getP4();
        if (type == 1) {
            final StallBean myStall = Stall_Logic.getStallBy_RoleID(ses.getRoleid());
            int r1 = 0;
            if (upact == 8 && myStall != null && myStall.getState() > 0) {
                if (TempLogic.getUserMoney(ses.getRoleid()) >= 500) {
                    r1 = Stall_Logic.do_stall_up(ses.getRoleid());
                    if (r1 == 1) {
                        TempLogic.userAddMoney(ses.getRoleid(), -500, 63, 0, 0);
                    }
                }
                else {
                    r1 = -6;
                }
            }
        }
        final SiteBean site = User.getUserCurSite(ses.getSid());
        if (SanGuoUtil.SYS_IS_BUSY) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
        }
        else {
            if (type < 1 || type > 3) {
                type = 2;
            }
            if (type != 0) {
                gpPack.setPage_tab(type);
            }
            gpPack.list = RequestTab.stall_tab(req, rps, ses);
            if (gpPack.list == null || gpPack.list.size() == 0) {
                return 1;
            }
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_stall_search(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final boolean flag = true;
        gpPack.setPage_id(1305);
        gpPack.setPage_type(1);
        gpPack.setTitle("搜索");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1264);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("搜索商品名称:");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(30);
        gpibean.setContent("");
        gpibean.setP1(10);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(62);
        gpibean.setContent("搜索");
        gpibean.setAct_id(1309);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    private static boolean getSkillType(final String nr) {
        final String[] skill = { "舍生取义", "三昧真火", "飞砂走石", "定身咒", "隐身咒", "风驰电掣", "如来神掌", "佛光普照", "乱魂咒", "封印咒", "雷霆万钧", "万毒攻心", "石破惊天", "清神术", "金刚护体" };
        for (int i = 0; i < skill.length; ++i) {
            if (skill[i].contains(nr)) {
                return true;
            }
        }
        return false;
    }
    
    private static boolean getKangType(final String nr) {
        final String[] type = { "抗物理", "抗玄击", "抗围困", "抗扰乱", "抗封锁", "抗风沙", "抗妖火", "抗落雷", "抗毒术" };
        for (int i = 0; i < type.length; ++i) {
            if (type[i].contains(nr)) {
                return true;
            }
        }
        return false;
    }
    
    public static int send_stall_search_list(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        String nr = req.getP_str1();
        boolean flag = true;
        gpPack.setPage_id(1309);
        gpPack.setPage_type(2);
        gpPack.setTitle("搜索");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1305);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (nr != null) {
            nr = Util.filterString(nr);
            nr = nr.trim();
        }
        else {
            nr = "";
        }
        if (!nr.equals("")) {
            ses.setAttribute("str", (Object)nr);
        }
        if (nr.equals("") && ses.getAttribute("str") != null) {
            nr = (String)ses.getAttribute("str");
        }
        if (nr.equals("")) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "请输入搜索条件");
        }
        final boolean isSkillExist = getSkillType(nr);
        final boolean isArmExist = getKangType(nr);
        if (isSkillExist) {
            final ArrayList<StallThingBean> cortegeList = (ArrayList<StallThingBean>)StallDAO.getStallCortegeList();
            if (cortegeList.size() == 0) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "没有相关商品副将");
            }
            else {
                for (int i = 0; i < cortegeList.size(); ++i) {
                    final StallThingBean bean = cortegeList.get(i);
                    final int cid = bean.getThing_id();
                    final int stall_id = bean.getStall_id();
                    final ArrayList<UserSkill> cortegeSkillList = (ArrayList<UserSkill>)SkillLogic.getCortegeAllSkill(cid);
                    for (final UserSkill skill : cortegeSkillList) {
                        if (skill.getName().contains(nr) && bean.getCsType() == 1) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(bean.getThing_name());
                            gpibean.setAct_id(1310);
                            gpibean.setP1(cid);
                            gpibean.setP2(stall_id);
                            gpibean.setP3(4);
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("单价:" + bean.getSingleMoney() + "两");
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(53);
                            gpibean.setContent("购买");
                            gpibean.setAct_id(1032);
                            gpibean.setP1(bean.getStall_id());
                            gpibean.setP2(2);
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                        else {
                            if (!skill.getName().contains(nr) || bean.getCsType() != 2) {
                                continue;
                            }
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(bean.getThing_name());
                            gpibean.setAct_id(1310);
                            gpibean.setP1(cid);
                            gpibean.setP2(stall_id);
                            gpibean.setP3(4);
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("(包)");
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(53);
                            gpibean.setContent("购买");
                            gpibean.setAct_id(1032);
                            gpibean.setP1(bean.getStall_id());
                            gpibean.setP2(2);
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                    }
                }
            }
        }
        else if (isArmExist) {
            final ArrayList<StallThingBean> armList = (ArrayList<StallThingBean>)StallDAO.getStallArmList();
            if (armList.size() == 0) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "没有相关商品");
            }
            else {
                for (int i = 0; i < armList.size(); ++i) {
                    final StallThingBean stb = armList.get(i);
                    if (stb.getCsType() == 1) {
                        if (stb.getType() == 2) {
                            final int aid = stb.getThing_id();
                            final Arming_Bean ab = ArmingLogic.getArmingBeanByID(aid);
                            if (ab.getXG().contains(nr)) {
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(76);
                                gpibean.setContent(stb.getThing_name());
                                gpibean.setAct_id(1313);
                                gpibean.setP1(stb.getThing_id());
                                gpibean.setP2(i);
                                gpibean.setP3(4);
                                gpibean.setP4(stb.getStall_id());
                                gpibean.setIs_NewLine(1);
                                gpPack.list.add(gpibean);
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(10);
                                gpibean.setContent("(" + stb.getCount() + ") 单价:" + stb.getSingleMoney() + "两");
                                gpibean.setIs_NewLine(1);
                                gpPack.list.add(gpibean);
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(53);
                                gpibean.setContent("购买");
                                gpibean.setAct_id(1032);
                                gpibean.setP1(stb.getStall_id());
                                gpibean.setP2(2);
                                gpibean.setIs_NewLine(0);
                                gpPack.list.add(gpibean);
                            }
                        }
                        else if (stb.getType() == 5) {
                            final int stoneid = stb.getThing_id();
                            final StoneBean stone_bean = ArmingLogic.getStoneBeanByID(stoneid);
                            final String skxg = StoneBean.K_TYPE_NAME[stone_bean.getK_type()];
                            if (skxg.contains(nr)) {
                                String stonename = "";
                                if (stb.getMoney() >= 100000 && stb.getThing_name().length() >= 5) {
                                    stonename = String.valueOf(stb.getThing_name().substring(0, 3)) + "..";
                                }
                                else {
                                    stonename = stb.getThing_name();
                                }
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(76);
                                gpibean.setContent(stonename);
                                gpibean.setAct_id(2063);
                                gpibean.setP1(stb.getThing_id());
                                gpibean.setP2(i);
                                gpibean.setP3(4);
                                gpibean.setP4(stb.getStall_id());
                                gpibean.setIs_NewLine(1);
                                gpPack.list.add(gpibean);
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(10);
                                gpibean.setContent("(" + stb.getCount() + ") 单价:" + stb.getSingleMoney() + "两");
                                gpibean.setIs_NewLine(1);
                                gpPack.list.add(gpibean);
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(53);
                                gpibean.setContent("购买");
                                gpibean.setAct_id(1032);
                                gpibean.setP1(stb.getStall_id());
                                gpibean.setP2(stb.getPosition());
                                gpibean.setIs_NewLine(0);
                                gpPack.list.add(gpibean);
                            }
                        }
                    }
                    else if (stb.getCsType() == 2) {
                        if (stb.getType() == 2) {
                            final int aid = stb.getThing_id();
                            final Arming_Bean ab = ArmingLogic.getArmingBeanByID(aid);
                            if (ab.getXG().contains(nr)) {
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(76);
                                gpibean.setContent(stb.getThing_name());
                                gpibean.setAct_id(1313);
                                gpibean.setP1(stb.getThing_id());
                                gpibean.setP2(i);
                                gpibean.setP3(4);
                                gpibean.setP4(stb.getStall_id());
                                gpibean.setIs_NewLine(1);
                                gpPack.list.add(gpibean);
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(10);
                                gpibean.setContent("(包)");
                                gpibean.setIs_NewLine(0);
                                gpPack.list.add(gpibean);
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(53);
                                gpibean.setContent("购买");
                                gpibean.setAct_id(1032);
                                gpibean.setP1(stb.getStall_id());
                                gpibean.setP2(2);
                                gpibean.setIs_NewLine(0);
                                gpPack.list.add(gpibean);
                            }
                        }
                        else if (stb.getType() == 5) {
                            final int stoneid = stb.getThing_id();
                            final StoneBean stone_bean = ArmingLogic.getStoneBeanByID(stoneid);
                            final String skxg = StoneBean.K_TYPE_NAME[stone_bean.getK_type()];
                            if (skxg.contains(nr)) {
                                String stonename = "";
                                if (stb.getMoney() >= 100000 && stb.getThing_name().length() >= 5) {
                                    stonename = String.valueOf(stb.getThing_name().substring(0, 3)) + "..";
                                }
                                else {
                                    stonename = stb.getThing_name();
                                }
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(76);
                                gpibean.setContent(stonename);
                                gpibean.setAct_id(2063);
                                gpibean.setP1(stb.getThing_id());
                                gpibean.setP2(i);
                                gpibean.setP3(4);
                                gpibean.setP4(stb.getStall_id());
                                gpibean.setIs_NewLine(1);
                                gpPack.list.add(gpibean);
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(10);
                                gpibean.setContent("(包)");
                                gpibean.setIs_NewLine(0);
                                gpPack.list.add(gpibean);
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(53);
                                gpibean.setContent("购买");
                                gpibean.setAct_id(1032);
                                gpibean.setP1(stb.getStall_id());
                                gpibean.setP2(stb.getPosition());
                                gpibean.setIs_NewLine(0);
                                gpPack.list.add(gpibean);
                            }
                        }
                    }
                }
            }
        }
        else {
            final ArrayList<StallThingBean> list = (ArrayList<StallThingBean>)Stall_Logic.getSearchThings(nr, 0);
            if (list.size() == 0) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "没有相关商品");
            }
            else {
                for (int i = 0; i < list.size(); ++i) {
                    final StallThingBean stb = list.get(i);
                    if (stb.getCsType() == 1) {
                        if (stb.getType() == 3) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(stb.getThing_name());
                            gpibean.setAct_id(1310);
                            gpibean.setP1(stb.getThing_id());
                            gpibean.setP2(stb.getStall_id());
                            gpibean.setP3(4);
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("单价:" + stb.getSingleMoney() + "两");
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(53);
                            gpibean.setContent("购买");
                            gpibean.setAct_id(1032);
                            gpibean.setP1(stb.getStall_id());
                            gpibean.setP2(2);
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                        else if (stb.getType() == 1) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(stb.getThing_name());
                            gpibean.setAct_id(1312);
                            gpibean.setP1(stb.getThing_id());
                            gpibean.setP2(i);
                            gpibean.setP3(4);
                            gpibean.setP4(stb.getStall_id());
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("(" + stb.getCount() + ") 单价:" + stb.getSingleMoney() + "两");
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(53);
                            gpibean.setContent("购买");
                            gpibean.setAct_id(1032);
                            gpibean.setP1(stb.getStall_id());
                            gpibean.setP2(2);
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                        else if (stb.getType() == 2) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(stb.getThing_name());
                            gpibean.setAct_id(1313);
                            gpibean.setP1(stb.getThing_id());
                            gpibean.setP2(i);
                            gpibean.setP3(4);
                            gpibean.setP4(stb.getStall_id());
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("(" + stb.getCount() + ") 单价:" + stb.getSingleMoney() + "两");
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(53);
                            gpibean.setContent("购买");
                            gpibean.setAct_id(1032);
                            gpibean.setP1(stb.getStall_id());
                            gpibean.setP2(2);
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                        else if (stb.getType() == 5) {
                            String stonename2 = "";
                            if (stb.getSingleMoney() >= 100000 && stb.getThing_name().length() >= 5) {
                                stonename2 = String.valueOf(stb.getThing_name().substring(0, 3)) + ".";
                            }
                            else {
                                stonename2 = String.valueOf(stb.getThing_name()) + ".";
                            }
                            final StoneBean bean2 = ArmingLogic.getStoneBeanByID(stb.getThing_id());
                            final String tmpS = new StringBuilder().append(bean2.getK_Val()).toString();
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(String.valueOf(stonename2) + tmpS + StoneBean.XG_TYPE_NAME[bean2.getK_type()]);
                            gpibean.setAct_id(2063);
                            gpibean.setP1(stb.getThing_id());
                            gpibean.setP2(i);
                            gpibean.setP3(4);
                            gpibean.setP4(stb.getStall_id());
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent(String.valueOf(stb.getSingleMoney()) + "两");
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(53);
                            gpibean.setContent("购");
                            gpibean.setAct_id(1032);
                            gpibean.setP1(stb.getStall_id());
                            gpibean.setP2(stb.getPosition());
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                    }
                    else if (stb.getCsType() == 2) {
                        if (stb.getType() == 3) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(stb.getThing_name());
                            gpibean.setAct_id(1310);
                            gpibean.setP1(stb.getThing_id());
                            gpibean.setP2(stb.getStall_id());
                            gpibean.setP3(4);
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("(包)");
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(53);
                            gpibean.setContent("购买");
                            gpibean.setAct_id(1032);
                            gpibean.setP1(stb.getStall_id());
                            gpibean.setP2(2);
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                        else if (stb.getType() == 1) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(stb.getThing_name());
                            gpibean.setAct_id(1312);
                            gpibean.setP1(stb.getThing_id());
                            gpibean.setP2(i);
                            gpibean.setP3(4);
                            gpibean.setP4(stb.getStall_id());
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("(包)");
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(53);
                            gpibean.setContent("购买");
                            gpibean.setAct_id(1032);
                            gpibean.setP1(stb.getStall_id());
                            gpibean.setP2(2);
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                        else if (stb.getType() == 2) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(stb.getThing_name());
                            gpibean.setAct_id(1313);
                            gpibean.setP1(stb.getThing_id());
                            gpibean.setP2(i);
                            gpibean.setP3(4);
                            gpibean.setP4(stb.getStall_id());
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("(包)");
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(53);
                            gpibean.setContent("购买");
                            gpibean.setAct_id(1032);
                            gpibean.setP1(stb.getStall_id());
                            gpibean.setP2(2);
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                        else if (stb.getType() == 5) {
                            String stonename2 = "";
                            if (stb.getMoney() >= 100000 && stb.getThing_name().length() >= 5) {
                                stonename2 = String.valueOf(stb.getThing_name().substring(0, 3)) + "..";
                            }
                            else {
                                stonename2 = stb.getThing_name();
                            }
                            final StoneBean bean2 = ArmingLogic.getStoneBeanByID(stb.getThing_id());
                            final String tmpS = new StringBuilder().append(bean2.getK_Val()).toString();
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(String.valueOf(stonename2) + "(" + StoneBean.XG_TYPE_NAME[bean2.getK_type()] + tmpS + ")");
                            gpibean.setAct_id(2063);
                            gpibean.setP1(stb.getThing_id());
                            gpibean.setP2(i);
                            gpibean.setP3(4);
                            gpibean.setP4(stb.getStall_id());
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("(包)");
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(53);
                            gpibean.setContent("购买");
                            gpibean.setAct_id(1032);
                            gpibean.setP1(stb.getStall_id());
                            gpibean.setP2(stb.getPosition());
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                    }
                }
            }
        }
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(57);
        gpibean.setContent("返回跳蚤市场");
        gpibean.setAct_id(1264);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_stall_edit(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int act = req.getP1();
        final int pos = req.getP3();
        int money = 0;
        try {
            money = Integer.parseInt(req.getP_str1());
        }
        catch (Exception ex) {}
        if ((SanGuoUtil.MONEY_CHECK || SanGuoUtil.MONEY_CONTROL) && act == 1) {
            int sell_money = 0;
            if (money > 0) {
                sell_money = money;
            }
            else {
                final StallBean myStall = Stall_Logic.getStallBy_RoleID(ses.getRoleid());
                if (myStall != null) {
                    for (int i = 0; i < 5; ++i) {
                        if (i >= 0 && i < myStall.getThings().length) {
                            final StallThingBean stb = myStall.getThings()[i];
                            if (stb != null) {
                                if (stb.getMoney() > 1) {
                                    break;
                                }
                                if (stb.getSingleMoney() >= 1) {
                                    sell_money += stb.getSingleMoney() * stb.getCount();
                                }
                            }
                        }
                    }
                }
            }
            if (SanGuoUtil.MONEY_CONTROL && BankDAO.getUserTodayUseSilver(ses.getRoleid()) > Constant.getsilverlimit(ses.getRoleid())) {
                RequestProcess.sendMsgBox(rps, "您今天的银两操作量已达到上限，无法再进行该操作.");
                return 1;
            }
            if (SanGuoUtil.MONEY_CHECK && BankDAO.getUserAllMoneyInfo(ses.getRoleid()).getSilver() + sell_money > Constant.getsilverlimit(ses.getRoleid())) {
                RequestProcess.sendMsgBox(rps, "您的银两携带过多,建议暂时不要继续摆摊,以免被盗损失.");
                return 1;
            }
        }
        boolean flag = true;
        gpPack.setPage_id(1306);
        gpPack.setPage_type(1);
        gpPack.setTitle("市场");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1264);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        StallBean myStall = Stall_Logic.getStallBy_RoleID(ses.getRoleid());
        int r = 0;
        if (myStall != null) {
            switch (act) {
                case 1: {
                    int spcc = 0;
                    for (int j = 0; j < myStall.getThings().length; ++j) {
                        if (myStall.getThings()[j] != null) {
                            ++spcc;
                        }
                    }
                    if (spcc > 0) {
                        if (money > 0) {
                            r = Stall_Logic.do_chutan_dabao(ses.getRoleid(), money);
                        }
                        else {
                            boolean hasError = false;
                            boolean hasError2 = false;
                            for (int k = 0; k < 5; ++k) {
                                if (k >= 0 && k < myStall.getThings().length) {
                                    final StallThingBean stb2 = myStall.getThings()[k];
                                    if (stb2 != null) {
                                        if (stb2.getMoney() > 1) {
                                            hasError2 = true;
                                            break;
                                        }
                                        if (stb2.getSingleMoney() < 1) {
                                            hasError = true;
                                            break;
                                        }
                                    }
                                }
                            }
                            if (hasError) {
                                r = -7;
                            }
                            if (hasError2) {
                                r = -8;
                            }
                            if (!hasError && !hasError2) {
                                r = Stall_Logic.do_chutan(ses.getRoleid());
                            }
                        }
                        myStall = Stall_Logic.getStallBy_RoleID(ses.getRoleid());
                        break;
                    }
                    r = -6;
                    break;
                }
                case 3: {
                    if (User.isFight(ses.getSid())) {
                        RequestProcess.sendMsgBox(rps, "您正在战斗中,不能删除摊位物品.");
                        break;
                    }
                    long lastacttime = 0L;
                    try {
                        lastacttime = (long)ses.getAttribute("addStallGoods");
                    }
                    catch (Exception ex2) {}
                    if (System.currentTimeMillis() - lastacttime < 15000L) {
                        RequestProcess.sendMsgBox(rps, "操作太快,请稍后再试");
                        return 1;
                    }
                    long inntime = 0L;
                    try {
                        inntime = (long)ses.getAttribute("inntimestamp");
                    }
                    catch (Exception ex3) {}
                    if (System.currentTimeMillis() - inntime < 10000L) {
                        RequestProcess.sendMsgBox(rps, "操作太快,请稍后再试");
                        return 1;
                    }
                    ses.setAttribute("addStallGoods", (Object)System.currentTimeMillis());
                    ses.setAttribute("inntimestamp", (Object)System.currentTimeMillis());
                    r = Stall_Logic.del_stall_things(pos, ses);
                    break;
                }
            }
        }
        else {
            final int vip_lvl = VipLogic.getRoleVipLvlByRoleid(ses.getRoleid());
            if ((User.getLvl(ses.getSid()) >= 35 && Mine_Logic.hasPay(ses.getRoleid())) || vip_lvl > 0) {
                myStall = Stall_Logic.CreatNewStall(ses.getRoleid(), String.valueOf(User.getRoleName(ses.getSid())) + "的摊位");
            }
            else {
                r = -2;
            }
        }
        if (myStall != null) {
            switch (act) {
                case 1: {
                    if (r == 1) {
                        flag = false;
                        RequestProcess.sendMsgBox(rps, "成功出摊,如有人购买系统将自动帮您完成交易.");
                        req.setP1(0);
                        req.setP2(0);
                        req.setP3(0);
                        req.setP4(0);
                        req.setP_str1("");
                        send_stall_edit(req, rps, ses);
                        return 10;
                    }
                    if (r == -6) {
                        flag = false;
                        RequestProcess.sendMsgBox(rps, "您还没有选择出售的商品");
                        break;
                    }
                    if (r == -7) {
                        flag = false;
                        RequestProcess.sendMsgBox(rps, "单独出售商品价格不能小于1");
                        break;
                    }
                    if (r == -9) {
                        flag = false;
                        RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
                        break;
                    }
                    if (r == -8) {
                        flag = false;
                        RequestProcess.sendMsgBox(rps, "您的摊位有总价计算的商品，请撤下按单价出摊");
                        break;
                    }
                    break;
                }
                case 3: {
                    if (r == 1) {
                        flag = false;
                        RequestProcess.sendMsgBox(rps, "商品删除成功");
                        return 2;
                    }
                    if (r == -5) {
                        flag = false;
                        RequestProcess.sendMsgBox(rps, "您的负重不足,请清理身上物品后再撤销此商品.");
                        break;
                    }
                    if (r == -9) {
                        flag = false;
                        RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
                        break;
                    }
                    break;
                }
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("摊位名称:" + myStall.getName());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(62);
            gpibean.setContent("改名");
            gpibean.setAct_id(1315);
            gpibean.setIs_NewLine(0);
            gpPack.list.add(gpibean);
            if (myStall.getState() == 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(15);
                gpibean.setContent("(未出摊)");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else if (myStall.getType() == 2) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("打包价:" + myStall.getMoney() + "两");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            for (int l = 0; l < myStall.getThings().length; ++l) {
                final StallThingBean stb3 = myStall.getThings()[l];
                if (stb3 == null) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("[空]");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(62);
                    gpibean.setContent("选择");
                    gpibean.setAct_id(1316);
                    gpibean.setP1(l);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
                else if (myStall.getType() == 1) {
                    if (stb3.getType() == 3) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("[" + stb3.getThing_name() + "." + stb3.getSingleMoney() + "两]");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(62);
                        gpibean.setContent("改价");
                        gpibean.setAct_id(1317);
                        gpibean.setP1(3);
                        gpibean.setP2(l);
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(62);
                        gpibean.setContent("删除");
                        gpibean.setAct_id(1306);
                        gpibean.setP1(3);
                        gpibean.setP3(l);
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                    else {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("[" + stb3.getThing_name() + "(" + stb3.getCount() + ")单价:" + stb3.getSingleMoney() + "两]");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(62);
                        gpibean.setContent("改价");
                        gpibean.setAct_id(1317);
                        gpibean.setP2(l);
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(62);
                        gpibean.setContent("删除");
                        gpibean.setAct_id(1306);
                        gpibean.setP1(3);
                        gpibean.setP3(l);
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                }
                else if (myStall.getType() == 2) {
                    if (stb3.getType() == 3) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("[" + stb3.getThing_name() + "]");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(62);
                        gpibean.setContent("删除");
                        gpibean.setAct_id(1306);
                        gpibean.setP1(3);
                        gpibean.setP3(l);
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                    else {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("[" + stb3.getThing_name() + "(" + stb3.getCount() + ")]");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(62);
                        gpibean.setContent("删除");
                        gpibean.setAct_id(1306);
                        gpibean.setP1(3);
                        gpibean.setP3(l);
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                }
            }
            if (myStall.getState() == 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("打包价格:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(35);
                gpibean.setContent(String.valueOf(myStall.getMoney()));
                gpibean.setP1(8);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("(如果输入打包价格,此摊位的商品将不可单独出售,仅能已打包价格全部出售.)");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(53);
                gpibean.setContent("确定出摊");
                gpibean.setAct_id(1306);
                gpibean.setP1(1);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        else if (r == -2) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "只有充值过金砖的35级以上玩家才可以摆摊出售商品(温馨提示:VIP1玩家无视级别限制进行自由交易)");
        }
        else {
            flag = false;
            RequestProcess.sendMsgBox(rps, "操作失败,请稍后再试.");
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_stall_st(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final int qr = req.getP1();
        boolean flag = true;
        gpPack.setPage_id(1307);
        gpPack.setPage_type(1);
        gpPack.setTitle("撤摊");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final StallBean myStall = Stall_Logic.getStallBy_RoleID(ses.getRoleid());
        if (myStall != null) {
            if (qr == 9) {
                int all_weight = 0;
                for (int i = 0; i < myStall.getThings().length; ++i) {
                    final StallThingBean stb = myStall.getThings()[i];
                    if (stb != null) {
                        all_weight += stb.getWeight();
                    }
                }
                if (all_weight > TempLogic.getUserSpace(ses.getSid())) {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "您的负重不足,请清理身上物品后再撤摊");
                }
                else {
                    final boolean hasError = Stall_Logic.del_stall_all_things(ses);
                    if (!hasError) {
                        Stall_Logic.delStall(ses.getRoleid());
                        flag = false;
                        RequestProcess.sendMsgBox(rps, "您已成功撤摊");
                        req.setP1(0);
                        req.setP2(0);
                        send_stall_index(req, rps, ses);
                    }
                    else {
                        flag = false;
                        RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
                    }
                }
                gpPack.setRtn_act_id(1264);
            }
            else {
                flag = false;
                RequestProcess.sendMsgBox_Sel(rps, "是否决定撤摊？", "撤摊", 1307, 9, 0, 0, 0, 0);
            }
        }
        else {
            flag = false;
            RequestProcess.sendMsgBox(rps, "您已成功撤摊");
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_stall_log(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int stall_id = req.getP1();
        boolean flag = true;
        gpPack.setPage_id(1308);
        gpPack.setPage_type(2);
        gpPack.setTitle("市场");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final ArrayList<StallLogBean> list = (ArrayList<StallLogBean>)Stall_Logic.getStallLogList(stall_id);
        int N = 0;
        if (list.size() % 100 > 0) {
            N = list.size() / 100;
            ++N;
        }
        else {
            N = list.size() / 100;
        }
        int pageid = req.getP2();
        if (pageid >= N) {
            pageid = 0;
        }
        if (N > 1) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(62);
            gpibean.setContent("更多");
            gpibean.setAct_id(1308);
            gpibean.setP1(stall_id);
            gpibean.setP2(pageid + 1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        if (list != null && list.size() > 0) {
            for (int i = pageid * 100; i < 100 + pageid * 100; ++i) {
                if (i >= list.size()) {
                    break;
                }
                final StallLogBean bean = list.get(i);
                if (bean.getThing_type() >= 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(bean.getTimeDateFormat());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(bean.getBuy_name());
                    gpibean.setAct_id(780);
                    gpibean.setP1(bean.getBuy_id());
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("购买了" + bean.getCount() + "个" + bean.getThing_name());
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(bean.getTimeDateFormat());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(bean.getBuy_name());
                    gpibean.setAct_id(780);
                    gpibean.setP1(bean.getBuy_id());
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("打包购买了" + bean.getThing_name());
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
        }
        else {
            flag = false;
            RequestProcess.sendMsgBox(rps, "没有相关的成交记录");
        }
        if (stall_id == ses.getRoleid()) {
            gpPack.setRtn_act_id(1264);
        }
        else {
            gpPack.setRtn_act_id(1032);
            gpPack.setRtn_p1(stall_id);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_stall_info(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int stall_id = req.getP1();
        final int rtype = req.getP2();
        final int otype = req.getP3();
        final int act = req.getP4();
        final int in = req.getP5();
        boolean flag = true;
        final StallBean userStall = Stall_Logic.getStallBy_RoleID(stall_id);
        if (userStall == null || userStall.getState() == 0) {
            RequestProcess.sendMsgBox(rps, "该玩家未出摊");
            req.setP1(0);
            req.setP2(0);
            send_stall_index(req, rps, ses);
            return 1;
        }
        gpPack.setPage_id(1032);
        gpPack.setPage_type(1);
        gpPack.setTitle("市场");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1264);
        gpPack.setRtn_p1(otype);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(2);
        gpPack.setRtn_p5(0);
        if (1 == act) {
            final String tmpStr = Stall_Logic.insertFavoriteStall(ses.getRoleid(), userStall);
            RequestProcess.sendMsgBox(rps, tmpStr);
        }
        if (rtype == 1) {
            gpPack.setRtn_act_id(780);
            gpPack.setRtn_p1(stall_id);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(76);
            gpibean.setContent("去市场");
            gpibean.setAct_id(1264);
            gpibean.setP1(otype);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        else {
            gpPack.setRtn_act_id(1264);
            gpPack.setRtn_p1(otype);
        }
        if (userStall != null && userStall.getState() == 1) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("摊位名称:" + userStall.getName());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (userStall.getType() == 2) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("打包价:" + userStall.getMoney() + "两");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (stall_id != ses.getRoleid()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(75);
                gpibean.setContent(userStall.getRole_name());
                gpibean.setAct_id(780);
                gpibean.setP1(userStall.getRole_id());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(55);
                gpibean.setContent("聊");
                gpibean.setAct_id(1023);
                gpibean.setP1(userStall.getRole_id());
                gpibean.setP2(req.getAct_id());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(55);
                gpibean.setIs_NewLine(0);
                gpibean.setContent("收藏");
                gpibean.setAct_id(1032);
                gpibean.setP1(req.getP1());
                gpibean.setP2(req.getP2());
                gpibean.setP3(req.getP3());
                gpibean.setP4(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(12);
                gpibean.setContent("注意：请详细查看摊主名称、摊位名称和商品名称，避免上当!");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            for (int i = 0; i < userStall.getThings().length; ++i) {
                final StallThingBean stb = userStall.getThings()[i];
                if (stb != null) {
                    if (userStall.getType() == 1) {
                        if (stb.getType() == 3) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(String.valueOf(stb.getThing_name()) + "(" + stb.getLvl() + "级" + stb.getThing_type() + ")");
                            gpibean.setAct_id(2062);
                            gpibean.setP1(stb.getThing_id());
                            gpibean.setP2(0);
                            gpibean.setP3(stall_id);
                            gpibean.setP4(rtype);
                            gpibean.setP5(otype);
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent(String.valueOf(stb.getSingleMoney()) + "两");
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(57);
                            gpibean.setContent("购买");
                            gpibean.setAct_id(1311);
                            gpibean.setP1(stall_id);
                            gpibean.setP2(i);
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                        else if (stb.getType() == 1) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(stb.getThing_name());
                            gpibean.setAct_id(2060);
                            gpibean.setP1(stb.getThing_id());
                            gpibean.setP2(0);
                            gpibean.setP3(stall_id);
                            gpibean.setP4(rtype);
                            gpibean.setP5(otype);
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("(" + stb.getCount() + ")" + stb.getSingleMoney() + "两");
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(57);
                            gpibean.setContent("购买");
                            gpibean.setAct_id(1311);
                            gpibean.setP1(stall_id);
                            gpibean.setP2(i);
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                        else if (stb.getType() == 2) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(stb.getThing_name());
                            gpibean.setAct_id(2061);
                            gpibean.setP1(stb.getThing_id());
                            gpibean.setP2(0);
                            gpibean.setP3(stall_id);
                            gpibean.setP4(rtype);
                            gpibean.setP5(otype);
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("(" + stb.getCount() + ")" + stb.getSingleMoney() + "两");
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(57);
                            gpibean.setContent("购买");
                            gpibean.setAct_id(1311);
                            gpibean.setP1(stall_id);
                            gpibean.setP2(i);
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                        else if (stb.getType() == 5) {
                            String stonename = "";
                            if (stb.getMoney() >= 100000 && stb.getThing_name().length() >= 5) {
                                stonename = String.valueOf(stb.getThing_name().substring(0, 3)) + "..";
                            }
                            else {
                                stonename = stb.getThing_name();
                            }
                            final StoneBean bean = ArmingLogic.getStoneBeanByID(stb.getThing_id());
                            final String tmpS = new StringBuilder().append(bean.getK_Val()).toString();
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(String.valueOf(stb.getLvl()) + "级" + stonename + "(" + StoneBean.XG_TYPE_NAME[bean.getK_type()] + tmpS + ")");
                            gpibean.setAct_id(2063);
                            gpibean.setP1(stb.getThing_id());
                            gpibean.setP2(0);
                            gpibean.setP3(stall_id);
                            gpibean.setP4(rtype);
                            gpibean.setP5(otype);
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("(" + stb.getCount() + ")" + stb.getSingleMoney() + "两");
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(57);
                            gpibean.setContent("购买");
                            gpibean.setAct_id(1311);
                            gpibean.setP1(stall_id);
                            gpibean.setP2(i);
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                    }
                    else if (userStall.getType() == 2) {
                        if (stb.getType() == 3) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(stb.getThing_name());
                            gpibean.setAct_id(2062);
                            gpibean.setP1(stb.getThing_id());
                            gpibean.setP2(0);
                            gpibean.setP3(stall_id);
                            gpibean.setP4(rtype);
                            gpibean.setP5(otype);
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                        }
                        else if (stb.getType() == 1) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(stb.getThing_name());
                            gpibean.setAct_id(2060);
                            gpibean.setP1(stb.getThing_id());
                            gpibean.setP2(0);
                            gpibean.setP3(stall_id);
                            gpibean.setP4(rtype);
                            gpibean.setP5(otype);
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("(" + stb.getCount() + ")");
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                        else if (stb.getType() == 2) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(stb.getThing_name());
                            gpibean.setAct_id(2061);
                            gpibean.setP1(stb.getThing_id());
                            gpibean.setP2(0);
                            gpibean.setP3(stall_id);
                            gpibean.setP4(rtype);
                            gpibean.setP5(otype);
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("(" + stb.getCount() + ")");
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                        else if (stb.getType() == 5) {
                            String stonename = "";
                            if (stb.getMoney() >= 100000 && stb.getThing_name().length() >= 5) {
                                stonename = String.valueOf(stb.getThing_name().substring(0, 3)) + "..";
                            }
                            else {
                                stonename = stb.getThing_name();
                            }
                            final StoneBean bean = ArmingLogic.getStoneBeanByID(stb.getThing_id());
                            final String tmpS = new StringBuilder().append(bean.getK_Val()).toString();
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(76);
                            gpibean.setContent(String.valueOf(stb.getLvl()) + "级" + stonename + "(" + StoneBean.XG_TYPE_NAME[bean.getK_type()] + tmpS + ")");
                            gpibean.setAct_id(2063);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setP1(stb.getThing_id());
                            gpibean.setP2(0);
                            gpibean.setP3(stall_id);
                            gpibean.setP4(rtype);
                            gpibean.setP5(otype);
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("(" + stb.getCount() + ")");
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                        }
                    }
                }
            }
            if (userStall.getType() == 2) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(62);
                gpibean.setContent("打包购买");
                gpibean.setAct_id(1311);
                gpibean.setP1(userStall.getRole_id());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (userStall.getRole_id() != ses.getRoleid()) {
                Stall_Logic.add_pv(userStall.getRole_id());
            }
        }
        else {
            flag = false;
            RequestProcess.sendMsgBox(rps, "操作失败,请稍后再试");
        }
        if (userStall != null && userStall.getState() == 1) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(62);
            gpibean.setContent("摊主的成交记录");
            gpibean.setAct_id(1308);
            gpibean.setP1(userStall.getRole_id());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_stall_cortegeinfo(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final Special_Other_User_Info pack = new Special_Other_User_Info();
        final GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final Object oStr = ses.getAttribute("str");
        final int cid = req.getP1();
        final int type = req.getP2();
        final int retype = req.getP3();
        final int backstr1 = req.getP4();
        final int backstr2 = req.getP5();
        boolean flag = true;
        if (retype == 3) {
            pack.setRtn_act(1032);
            pack.setP1(type);
            pack.setP2(2);
        }
        else if (retype == 1) {
            pack.setRtn_act(1032);
            pack.setP1(type);
            pack.setP2(backstr1);
            pack.setP3(backstr2);
        }
        else if (retype == 2) {
            pack.setRtn_act(1316);
            pack.setP4(5);
        }
        else if (retype == 4) {
            pack.setRtn_act(1309);
            req.setP_str1((String)oStr);
        }
        else {
            pack.setRtn_act(1316);
            pack.setP4(5);
        }
        CortegeBean cortege = null;
        if (type == 1) {
            cortege = CortegeLogic.getCortege(cid);
        }
        else {
            cortege = CortegeLogic.getCortege(cid);
        }
        if (cortege != null) {
            pack.setIscortege(1);
            pack.setModeid(cortege.getResourceid());
            pack.setPage("仙宠信息");
            pack.setRoleid(cortege.getId());
            pack.setName(cortege.getName());
            pack.setLvl(cortege.getLvl());
            pack.setRoletype(cortege.getRoletype());
            pack.setTitle(NPCLogic.getNpcSort(cortege.getSort()).getName());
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
            }
            else if (cortege.getSort() == 5) {
                pack.setR(180);
                pack.setG(180);
                pack.setB(180);
            }
            else if (cortege.getSort() == 3) {
                pack.setR(250);
                pack.setG(180);
                pack.setB(0);
            }
            ReqListBean content = new ReqListBean();
            final ArrayList<ReqListBean> actionlist = new ArrayList<ReqListBean>();
            final ArrayList<ReqListBean> conlist = new ArrayList<ReqListBean>();
            String zz_tmp = "";
            if (User.getTransformTimes(cortege.getRoletype()) > 0) {
                zz_tmp = "(转)";
            }
            content = new ReqListBean();
            content.setType(0);
            content.setContent("气血:" + cortege.getHp() + "/" + Formulary.calcNpcMaxHp(cortege.getId(), cortege.getLvl(), cortege.getHp_p(), cortege.getCzl(), cortege.getHp_ini()));
            conlist.add(content);
            content = new ReqListBean();
            content.setType(0);
            content.setContent("法力:" + cortege.getMp() + "/" + Formulary.calcNpcMaxMp(cortege.getLvl(), cortege.getMp_p(), cortege.getCzl(), cortege.getMp_ini()));
            conlist.add(content);
            content = new ReqListBean();
            content.setType(0);
            content.setContent("攻击:" + Formulary.calcNpcMaxAp(cortege.getId(), cortege.getLvl(), cortege.getAp_p(), cortege.getCzl(), cortege.getAp_ini()));
            conlist.add(content);
            content = new ReqListBean();
            content.setType(0);
            content.setContent("防御:" + Formulary.calcNpcDf(cortege.getHp_p(), cortege.getLvl()));
            conlist.add(content);
            final int sp = Formulary.calcNpcMaxSp1(cortege.getId(), cortege.getCzl(), cortege.getSp_p(), cortege.getSp_ini());
            final UserSkill skillbean = SkillLogic.getCortegeSkillID(cortege.getId());
            if (skillbean != null && (skillbean.getSkillid() == 6 || skillbean.getSkillid() == 11 || skillbean.getSkillid() == 12 || skillbean.getSkillid() == 5 || skillbean.getSkillid() == 16)) {
                content = new ReqListBean();
                content.setType(0);
                content.setContent("速度:" + sp + "(-" + SanGuoUtil.floatToint(sp * 0.1f) + ")");
                conlist.add(content);
            }
            else {
                content = new ReqListBean();
                content.setType(0);
                content.setContent("速度:" + sp);
                conlist.add(content);
            }
            final ArrayList<UserSkill> cortegeSkillList = (ArrayList<UserSkill>)SkillLogic.getCortegeAllSkill(cortege.getId());
            if (cortegeSkillList != null && cortegeSkillList.size() > 0) {
                int i = 0;
                for (final UserSkill bean : cortegeSkillList) {
                    content = new ReqListBean();
                    content.setType(0);
                    if (bean.getEffecttype() == SkillEffect.EFFECTTYPE_HUAJING) {
                        content.setContent("技能" + ++i + ":(化境" + bean.getGrade() + ")" + bean.getName());
                    }
                    else {
                        content.setContent("技能" + ++i + ":(" + bean.getGrade() + "级)" + bean.getName());
                    }
                    conlist.add(content);
                    content = new ReqListBean();
                    content.setType(0);
                    content.setContent("熟练度:" + bean.getUseCount());
                    conlist.add(content);
                }
            }
            else {
                content = new ReqListBean();
                content.setType(0);
                content.setContent("技能:无");
                conlist.add(content);
            }
            String type_str = "";
            switch (cortege.getBaseRoletype()) {
                case 1: {
                    type_str = "佛";
                    break;
                }
                case 2: {
                    type_str = "仙";
                    break;
                }
                case 3: {
                    type_str = "妖";
                    break;
                }
            }
            final int[] ppa = { cortege.getHp_p(), cortege.getMp_p(), cortege.getAp_p(), cortege.getSp_p() };
            final int[] ppa_t = { 0, 1, 2, 3 };
            for (int j = 0; j < ppa.length; ++j) {
                for (int k = 0; k < ppa.length; ++k) {
                    if (j != k && ppa[j] > ppa[k]) {
                        int t = ppa[k];
                        ppa[k] = ppa[j];
                        ppa[j] = t;
                        t = ppa_t[k];
                        ppa_t[k] = ppa_t[j];
                        ppa_t[j] = t;
                    }
                }
            }
            if (ppa[0] == cortege.getLvl() * 5) {
                switch (ppa_t[0]) {
                    case 0: {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("战斗风格:气血型");
                        conlist.add(content);
                        break;
                    }
                    case 1: {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("战斗风格:法力型");
                        conlist.add(content);
                        break;
                    }
                    case 2: {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("战斗风格:攻击型");
                        conlist.add(content);
                        break;
                    }
                    case 3: {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("战斗风格:速度型");
                        conlist.add(content);
                        break;
                    }
                }
            }
            else {
                final String[] t_name = { "血", "法", "攻", "速" };
                content = new ReqListBean();
                content.setType(0);
                if (ppa_t[0] == cortege.getLvl()) {
                    content.setContent("战斗风格:无");
                }
                else {
                    content.setContent("战斗风格:" + t_name[ppa_t[0]] + t_name[ppa_t[1]] + "型");
                }
                conlist.add(content);
            }
            content = new ReqListBean();
            content.setType(0);
            content.setContent("成长率:" + cortege.getCzl());
            conlist.add(content);
            content = new ReqListBean();
            content.setType(12);
            content.setContent("初值与分点情况");
            conlist.add(content);
            String space = "";
            if (new StringBuilder(String.valueOf(cortege.getHp_ini())).toString().length() == 1) {
                space = "    ";
            }
            else if (new StringBuilder(String.valueOf(cortege.getHp_ini())).toString().length() == 2) {
                space = "   ";
            }
            else if (new StringBuilder(String.valueOf(cortege.getHp_ini())).toString().length() == 3) {
                space = "  ";
            }
            content = new ReqListBean();
            content.setType(0);
            content.setContent("气血:" + cortege.getHp_ini() + space + "体质点:" + cortege.getHp_p());
            conlist.add(content);
            if (new StringBuilder(String.valueOf(cortege.getMp_ini())).toString().length() == 1) {
                space = "    ";
            }
            else if (new StringBuilder(String.valueOf(cortege.getMp_ini())).toString().length() == 2) {
                space = "   ";
            }
            else if (new StringBuilder(String.valueOf(cortege.getMp_ini())).toString().length() == 3) {
                space = "  ";
            }
            content = new ReqListBean();
            content.setType(0);
            content.setContent("法力:" + cortege.getMp_ini() + space + "慧根点:" + cortege.getMp_p());
            conlist.add(content);
            if (new StringBuilder(String.valueOf(cortege.getAp_ini())).toString().length() == 1) {
                space = "    ";
            }
            else if (new StringBuilder(String.valueOf(cortege.getAp_ini())).toString().length() == 2) {
                space = "   ";
            }
            else if (new StringBuilder(String.valueOf(cortege.getAp_ini())).toString().length() == 3) {
                space = "  ";
            }
            content = new ReqListBean();
            content.setType(0);
            content.setContent("攻击:" + cortege.getAp_ini() + space + "力量点:" + cortege.getAp_p());
            conlist.add(content);
            if (new StringBuilder(String.valueOf(cortege.getSp_ini())).toString().length() == 1) {
                space = "    ";
            }
            else if (new StringBuilder(String.valueOf(cortege.getSp_ini())).toString().length() == 2) {
                space = "   ";
            }
            else if (new StringBuilder(String.valueOf(cortege.getSp_ini())).toString().length() == 3) {
                space = "  ";
            }
            content = new ReqListBean();
            content.setType(0);
            content.setContent("速度:" + cortege.getSp_ini() + space + "敏捷点:" + cortege.getSp_p());
            conlist.add(content);
            int count = 0;
            if (cortege.getLvl() < 30) {
                count = 0;
            }
            else if (cortege.getLvl() >= 30 && cortege.getLvl() < 60) {
                count = 1;
            }
            else if (cortege.getLvl() >= 60 && cortege.getLvl() < 90) {
                count = 2;
            }
            else if (cortege.getLvl() >= 90) {
                count = 3;
            }
            if (User.getTransformTimes(cortege.getRoletype()) > 0) {
                count = 3;
            }
            if (count > 0) {
                for (int l = 0; l < count; ++l) {
                    final ArrayList<CortegeCimelia> list = (ArrayList<CortegeCimelia>)CortegeLogic.getCortegeBooks(cid, l + 1);
                    if (list != null && list.size() != 0) {
                        final CortegeCimelia bean2 = list.get(0);
                        if (bean2.getLoc_id() > 3) {
                            System.out.println("CORTEGE ARMING DEBUG:RequestAdjutant.send_mycortegeinfo:invalid cimelia loc id.");
                        }
                        else {
                            final Map<String, Object> map = (Map<String, Object>)CortegeLogic.reverseCortegeBookUtil(bean2.getBook_id(), 0);
                            final String bookname = (String) map.get("bookname");
                            content = new ReqListBean();
                            content.setType(0);
                            content.setContent(bookname);
                            conlist.add(content);
                        }
                    }
                    else {
                        final Arming_Bean arming = CortegeArmingLogic.getCortegeArmingByLocID(cid, l + 1);
                        if (arming != null) {
                            if (arming.getLoc_id() > 3) {
                                System.out.println("CORTEGE ARMING DEBUG:RequestAdjutant.send_mycortegeinfo:invalid arming loc id.");
                            }
                            else {
                                content = new ReqListBean();
                                content.setType(0);
                                content.setContent("宝物:" + arming.getName());
                                conlist.add(content);
                            }
                        }
                        else {
                            content = new ReqListBean();
                            content.setType(0);
                            content.setContent("宝物:无");
                            conlist.add(content);
                        }
                    }
                }
            }
            final Arming_Bean ab = CortegeLogic.cortegeeffect(cid);
            final int[] a = new int[10];
            if (cortege != null) {
                String ss = "";
                final Role role = NPCLogic.getNpcRoleType(cortege.getRoletype());
                if (role != null) {
                    a[0] = Math.round(role.getKwldj() * 100.0f + ab.getK_wl());
                    a[1] = Math.round(role.getKfjn() * 100.0f + ab.getK_feng());
                    a[2] = Math.round(role.getKrl() * 100.0f + ab.getK_luan());
                    a[3] = Math.round(role.getKwk() * 100.0f + ab.getK_wei());
                    a[4] = Math.round(role.getKfs() * 100.0f + ab.getK_fa());
                    a[5] = Math.round(role.getKyh() * 100.0f + ab.getK_yao());
                    a[6] = Math.round(role.getKd() * 100.0f + ab.getK_du());
                    a[7] = Math.round(role.getKll() * 100.0f + ab.getK_ll());
                    a[8] = Math.round(role.getKxhp() * 100.0f);
                    a[9] = Math.round(role.getKss() * 100.0f + ab.getK_ss());
                    final String[] effect = { "抗物理", "抗封印", "抗乱魂", "抗定身", "抗飞砂", "抗真火", "抗万毒", "抗雷霆", "抗玄击", "抗舍生" };
                    int index1 = 0;
                    for (int m = 1; m < a.length; ++m) {
                        if (a[index1] < a[m]) {
                            index1 = m;
                        }
                    }
                    if (a[index1] != 0) {
                        ss = String.valueOf(effect[index1]) + a[index1];
                    }
                    a[index1] = 0;
                    int index2 = 0;
                    for (int i2 = 1; i2 < a.length; ++i2) {
                        if (a[index2] < a[i2]) {
                            index2 = i2;
                        }
                    }
                    if (a[index2] != 0) {
                        if (ss.length() > 0) {
                            ss = String.valueOf(ss) + "," + effect[index2] + a[index2];
                        }
                        else {
                            ss = String.valueOf(ss) + effect[index2] + a[index2];
                        }
                    }
                }
                content = new ReqListBean();
                content.setType(0);
                content.setContent("抗性:" + ss);
                conlist.add(content);
                if (cortege.getSort() == 3) {
                    TalentBean talent = new TalentBean();
                    talent = CortegeLogic.getTalent(cortege.getUpgrade_npc_id(), cortege.getId());
                    int talentid = 0;
                    try {
                        talentid = talent.getTalent_id();
                    }
                    catch (Exception ex) {}
                    if (talentid == 1) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：偷袭（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 2) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：伤害（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 3) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：残废（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 4) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：法连（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 5) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：护体（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 6) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：伤害转移（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 7) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：流血（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 8) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：吸血（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 9) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：吸法（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 10) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：复活（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 11) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：风行（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 12) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：火行（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 13) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：禁法（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 14) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：眩目（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 15) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：法暴（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 16) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：反震（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 17) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：封印（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 18) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：眩晕（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 19) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：蝎毒（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 20) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：仙控（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 21) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：合击（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 22) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：双击（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 23) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：玄击（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 24) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：混乱（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                }
            }
            pack.setConlist((ArrayList)conlist);
        }
        else {
            flag = false;
            RequestProcess.sendMsgBox(rps, "没有该仙宠");
        }
        if (flag) {
            rps.bufHT.put(780, pack);
        }
        return 1;
    }
    
    public static int send_stall_stallcortegeinfo(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final Special_Other_User_Info pack = new Special_Other_User_Info();
        final int cid = req.getP1();
        final int backstr1 = req.getP3();
        final int backstr2 = req.getP4();
        final int backstr3 = req.getP5();
        boolean flag = true;
        pack.setRtn_act(1032);
        pack.setP1(backstr1);
        pack.setP2(backstr2);
        pack.setP3(backstr3);
        CortegeBean cortege = null;
        cortege = CortegeLogic.getCortege(cid);
        if (cortege != null) {
            pack.setIscortege(1);
            pack.setModeid(cortege.getResourceid());
            pack.setPage("仙宠信息");
            pack.setRoleid(cortege.getId());
            pack.setName(cortege.getName());
            pack.setLvl(cortege.getLvl());
            pack.setRoletype(cortege.getRoletype());
            pack.setTitle(NPCLogic.getNpcSort(cortege.getSort()).getName());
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
            }
            else if (cortege.getSort() == 5) {
                pack.setR(180);
                pack.setG(180);
                pack.setB(180);
            }
            else if (cortege.getSort() == 3) {
                pack.setR(250);
                pack.setG(180);
                pack.setB(0);
            }
            String type_str = "";
            switch (cortege.getBaseRoletype()) {
                case 1: {
                    type_str = "佛";
                    break;
                }
                case 2: {
                    type_str = "仙";
                    break;
                }
                case 3: {
                    type_str = "妖";
                    break;
                }
            }
            String zz_tmp = "";
            if (User.getTransformTimes(cortege.getRoletype()) > 0) {
                zz_tmp = "(转)";
            }
            final int[] ppa = { cortege.getHp_p(), cortege.getMp_p(), cortege.getAp_p(), cortege.getSp_p() };
            final int[] ppa_t = { 0, 1, 2, 3 };
            for (int j = 0; j < ppa.length; ++j) {
                for (int i = 0; i < ppa.length; ++i) {
                    if (j != i && ppa[j] > ppa[i]) {
                        int t = ppa[i];
                        ppa[i] = ppa[j];
                        ppa[j] = t;
                        t = ppa_t[i];
                        ppa_t[i] = ppa_t[j];
                        ppa_t[j] = t;
                    }
                }
            }
            ReqListBean content = new ReqListBean();
            final ArrayList<ReqListBean> actionlist = new ArrayList<ReqListBean>();
            final ArrayList<ReqListBean> conlist = new ArrayList<ReqListBean>();
            content = new ReqListBean();
            content.setType(0);
            content.setContent("气血:" + cortege.getHp() + "/" + Formulary.calcNpcMaxHp(cortege.getId(), cortege.getLvl(), cortege.getHp_p(), cortege.getCzl(), cortege.getHp_ini()));
            conlist.add(content);
            content = new ReqListBean();
            content.setType(0);
            content.setContent("法力:" + cortege.getMp() + "/" + Formulary.calcNpcMaxMp(cortege.getLvl(), cortege.getMp_p(), cortege.getCzl(), cortege.getMp_ini()));
            conlist.add(content);
            content = new ReqListBean();
            content.setType(0);
            content.setContent("攻击:" + Formulary.calcNpcMaxAp(cortege.getId(), cortege.getLvl(), cortege.getAp_p(), cortege.getCzl(), cortege.getAp_ini()));
            conlist.add(content);
            content = new ReqListBean();
            content.setType(0);
            content.setContent("防御:" + Formulary.calcNpcDf(cortege.getHp_p(), cortege.getLvl()));
            conlist.add(content);
            final int sp = Formulary.calcNpcMaxSp1(cortege.getId(), cortege.getCzl(), cortege.getSp_p(), cortege.getSp_ini());
            final UserSkill skillbean = SkillLogic.getCortegeSkillID(cortege.getId());
            if (skillbean != null && (skillbean.getSkillid() == 6 || skillbean.getSkillid() == 11 || skillbean.getSkillid() == 12 || skillbean.getSkillid() == 5 || skillbean.getSkillid() == 16)) {
                content = new ReqListBean();
                content.setType(0);
                content.setContent("速度:" + sp + "(-" + SanGuoUtil.floatToint(sp * 0.1f) + ")");
                conlist.add(content);
            }
            else {
                content = new ReqListBean();
                content.setType(0);
                content.setContent("速度:" + sp);
                conlist.add(content);
            }
            final ArrayList<UserSkill> cortegeSkillList = (ArrayList<UserSkill>)SkillLogic.getCortegeAllSkill(cortege.getId());
            if (cortegeSkillList != null && cortegeSkillList.size() > 0) {
                int k = 0;
                for (final UserSkill bean : cortegeSkillList) {
                    content = new ReqListBean();
                    content.setType(0);
                    if (bean.getEffecttype() == SkillEffect.EFFECTTYPE_HUAJING) {
                        content.setContent("技能" + ++k + ":(化境)" + bean.getName());
                    }
                    else {
                        content.setContent("技能" + ++k + ":(" + bean.getGrade() + "级)" + bean.getName());
                    }
                    conlist.add(content);
                    content = new ReqListBean();
                    content.setType(0);
                    content.setContent("熟练度:" + bean.getUseCount());
                    conlist.add(content);
                }
            }
            else {
                content = new ReqListBean();
                content.setType(0);
                content.setContent("技能:无");
                conlist.add(content);
            }
            if (ppa[0] == cortege.getLvl() * 5) {
                switch (ppa_t[0]) {
                    case 0: {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("战斗风格:气血型");
                        conlist.add(content);
                        break;
                    }
                    case 1: {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("战斗风格:法力型");
                        conlist.add(content);
                        break;
                    }
                    case 2: {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("战斗风格:攻击型");
                        conlist.add(content);
                        break;
                    }
                    case 3: {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("战斗风格:速度型");
                        conlist.add(content);
                        break;
                    }
                }
            }
            else {
                final String[] t_name = { "血", "法", "攻", "速" };
                content = new ReqListBean();
                content.setType(0);
                if (ppa_t[0] == cortege.getLvl()) {
                    content.setContent("战斗风格:无");
                }
                else {
                    content.setContent("战斗风格:" + t_name[ppa_t[0]] + t_name[ppa_t[1]] + "型");
                }
                conlist.add(content);
            }
            content = new ReqListBean();
            content.setType(0);
            content.setContent("成长率:" + cortege.getCzl());
            conlist.add(content);
            content = new ReqListBean();
            content.setType(12);
            content.setContent("初值与分点情况");
            conlist.add(content);
            String space = "";
            if (new StringBuilder(String.valueOf(cortege.getHp_ini())).toString().length() == 1) {
                space = "    ";
            }
            else if (new StringBuilder(String.valueOf(cortege.getHp_ini())).toString().length() == 2) {
                space = "   ";
            }
            else if (new StringBuilder(String.valueOf(cortege.getHp_ini())).toString().length() == 3) {
                space = "  ";
            }
            content = new ReqListBean();
            content.setType(0);
            content.setContent("气血:" + cortege.getHp_ini() + space + "体质点:" + cortege.getHp_p());
            conlist.add(content);
            if (new StringBuilder(String.valueOf(cortege.getMp_ini())).toString().length() == 1) {
                space = "    ";
            }
            else if (new StringBuilder(String.valueOf(cortege.getMp_ini())).toString().length() == 2) {
                space = "   ";
            }
            else if (new StringBuilder(String.valueOf(cortege.getMp_ini())).toString().length() == 3) {
                space = "  ";
            }
            content = new ReqListBean();
            content.setType(0);
            content.setContent("法力:" + cortege.getMp_ini() + space + "慧根点:" + cortege.getMp_p());
            conlist.add(content);
            if (new StringBuilder(String.valueOf(cortege.getAp_ini())).toString().length() == 1) {
                space = "    ";
            }
            else if (new StringBuilder(String.valueOf(cortege.getAp_ini())).toString().length() == 2) {
                space = "   ";
            }
            else if (new StringBuilder(String.valueOf(cortege.getAp_ini())).toString().length() == 3) {
                space = "  ";
            }
            content = new ReqListBean();
            content.setType(0);
            content.setContent("攻击:" + cortege.getAp_ini() + space + "力量点:" + cortege.getAp_p());
            conlist.add(content);
            if (new StringBuilder(String.valueOf(cortege.getSp_ini())).toString().length() == 1) {
                space = "    ";
            }
            else if (new StringBuilder(String.valueOf(cortege.getSp_ini())).toString().length() == 2) {
                space = "   ";
            }
            else if (new StringBuilder(String.valueOf(cortege.getSp_ini())).toString().length() == 3) {
                space = "  ";
            }
            content = new ReqListBean();
            content.setType(0);
            content.setContent("速度:" + cortege.getSp_ini() + space + "敏捷点:" + cortege.getSp_p());
            conlist.add(content);
            int count = 0;
            if (cortege.getLvl() < 30) {
                count = 0;
            }
            else if (cortege.getLvl() >= 30 && cortege.getLvl() < 60) {
                count = 1;
            }
            else if (cortege.getLvl() >= 60 && cortege.getLvl() < 90) {
                count = 2;
            }
            else if (cortege.getLvl() >= 90) {
                count = 3;
            }
            if (User.getTransformTimes(cortege.getRoletype()) > 0) {
                count = 3;
            }
            if (count > 0) {
                for (int l = 0; l < count; ++l) {
                    final ArrayList<CortegeCimelia> list = (ArrayList<CortegeCimelia>)CortegeLogic.getCortegeBooks(cid, l + 1);
                    if (list != null && list.size() != 0) {
                        final CortegeCimelia bean2 = list.get(0);
                        if (bean2.getLoc_id() > 3) {
                            System.out.println("CORTEGE ARMING DEBUG:RequestAdjutant.send_mycortegeinfo:invalid cimelia loc id.");
                        }
                        else {
                            final Map<String, Object> map = (Map<String, Object>)CortegeLogic.reverseCortegeBookUtil(bean2.getBook_id(), 0);
                            final String bookname = (String) map.get("bookname");
                            content = new ReqListBean();
                            content.setType(0);
                            content.setContent(bookname);
                            conlist.add(content);
                        }
                    }
                    else {
                        final Arming_Bean arming = CortegeArmingLogic.getCortegeArmingByLocID(cid, l + 1);
                        if (arming != null) {
                            if (arming.getLoc_id() > 3) {
                                System.out.println("CORTEGE ARMING DEBUG:RequestAdjutant.send_mycortegeinfo:invalid arming loc id.");
                            }
                            else {
                                content = new ReqListBean();
                                content.setType(0);
                                content.setContent("宝物:" + arming.getName());
                                conlist.add(content);
                            }
                        }
                        else {
                            content = new ReqListBean();
                            content.setType(0);
                            content.setContent("宝物:无");
                            conlist.add(content);
                        }
                    }
                }
            }
            final Arming_Bean ab = CortegeLogic.cortegeeffect(cid);
            final int[] a = new int[10];
            if (cortege != null) {
                String ss = "";
                final Role role = NPCLogic.getNpcRoleType(cortege.getRoletype());
                if (role != null) {
                    a[0] = Math.round(role.getKwldj() * 100.0f + ab.getK_wl());
                    a[1] = Math.round(role.getKfjn() * 100.0f + ab.getK_feng());
                    a[2] = Math.round(role.getKrl() * 100.0f + ab.getK_luan());
                    a[3] = Math.round(role.getKwk() * 100.0f + ab.getK_wei());
                    a[4] = Math.round(role.getKfs() * 100.0f + ab.getK_fa());
                    a[5] = Math.round(role.getKyh() * 100.0f + ab.getK_yao());
                    a[6] = Math.round(role.getKd() * 100.0f + ab.getK_du());
                    a[7] = Math.round(role.getKll() * 100.0f + ab.getK_ll());
                    a[8] = Math.round(role.getKxhp() * 100.0f);
                    a[9] = Math.round(role.getKss() * 100.0f + ab.getK_ss());
                    final String[] effect = { "抗物理", "抗封印", "抗乱魂", "抗定身", "抗飞砂", "抗真火", "抗万毒", "抗雷霆", "抗玄击", "抗舍生" };
                    int index1 = 0;
                    for (int m = 1; m < a.length; ++m) {
                        if (a[index1] < a[m]) {
                            index1 = m;
                        }
                    }
                    if (a[index1] != 0) {
                        ss = String.valueOf(effect[index1]) + a[index1];
                    }
                    a[index1] = 0;
                    int index2 = 0;
                    for (int i2 = 1; i2 < a.length; ++i2) {
                        if (a[index2] < a[i2]) {
                            index2 = i2;
                        }
                    }
                    if (a[index2] != 0) {
                        if (ss.length() > 0) {
                            ss = String.valueOf(ss) + "," + effect[index2] + a[index2];
                        }
                        else {
                            ss = String.valueOf(ss) + effect[index2] + a[index2];
                        }
                    }
                }
                content = new ReqListBean();
                content.setType(0);
                content.setContent("抗性:" + ss);
                conlist.add(content);
                if (cortege.getSort() == 3) {
                    TalentBean talent = new TalentBean();
                    talent = CortegeLogic.getTalent(cortege.getUpgrade_npc_id(), cortege.getId());
                    int talentid = 0;
                    try {
                        talentid = talent.getTalent_id();
                    }
                    catch (Exception ex) {}
                    if (talentid == 1) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：偷袭（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 2) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：伤害（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 3) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：残废（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 4) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：法连（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 5) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：护体（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 6) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：伤害转移（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 7) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：流血（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 8) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：吸血（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 9) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：吸法（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 10) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：复活（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 11) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：风行（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 12) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：火行（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 13) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：禁法（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 14) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：眩目（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 15) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：法暴（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 16) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：反震（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 17) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：封印（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 18) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：眩晕（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 19) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：蝎毒（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 20) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：仙控（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 21) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：合击（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 22) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：双击（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 23) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：玄击（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                    else if (talentid == 24) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("天赋：混乱（" + talent.getTalent_lvl() + "级）");
                        conlist.add(content);
                    }
                }
            }
            pack.setConlist((ArrayList)conlist);
        }
        else {
            flag = false;
            RequestProcess.sendMsgBox(rps, "没有该仙宠");
        }
        if (flag) {
            rps.bufHT.put(780, pack);
        }
        return 1;
    }
    
    public static int send_stall_goods_info(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int gid = req.getP1();
        final int pos = req.getP2();
        final int retype = req.getP3();
        final int stall_id = req.getP4();
        final Object oStr = ses.getAttribute("str");
        boolean flag = true;
        gpPack.setPage_id(1312);
        gpPack.setPage_type(1);
        gpPack.setTitle("市场");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_p1(pos);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (retype == 3) {
            gpPack.setRtn_act_id(1032);
            gpPack.setRtn_p1(stall_id);
            gpPack.setRtn_p2(2);
        }
        else if (retype == 1) {
            gpPack.setRtn_act_id(1316);
            gpPack.setRtn_p4(3);
        }
        else if (retype == 2) {
            gpPack.setRtn_act_id(1316);
            gpPack.setRtn_p4(4);
        }
        else if (retype == 4) {
            gpPack.setRtn_act_id(1309);
            req.setP_str1((String)oStr);
        }
        else {
            gpPack.setRtn_act_id(1316);
        }
        final Goods_Bean mgb = Goods_Logic.getGoodsInfo(gid);
        if (mgb != null) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("名称:" + mgb.getName());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(80);
            gpibean.setContent(new StringBuilder().append(200000 + mgb.getPic()).toString());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            boolean show_kongxing = false;
            if (mgb.getAdd_mp() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("法力值:" + mgb.getAdd_mp());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                show_kongxing = true;
            }
            if (mgb.getAdd_mp_rate() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("法力值:" + mgb.getAdd_mp_rate());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                show_kongxing = true;
            }
            if (mgb.getAdd_hp() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("气血值:" + mgb.getAdd_hp());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                show_kongxing = true;
            }
            if (mgb.getAdd_hp_rate() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("气血值:" + mgb.getAdd_hp_rate());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                show_kongxing = true;
            }
            if (!show_kongxing) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("介绍:");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(20);
            gpibean.setContent("   " + mgb.getDescr());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (mgb.getId() >= 160 && mgb.getId() <= 240) {
                final Map<String, Integer> map1 = (Map<String, Integer>)CortegeLogic.CortegeBookUtil(mgb.getId());
                final int book_id = map1.get("book_id");
                final int value = map1.get("value");
                final int limit_chapter = map1.get("limit_chapter");
                final Map<String, Object> map2 = (Map<String, Object>)CortegeLogic.reverseCortegeBookUtil(book_id, limit_chapter);
                final String bookname = (String) map2.get("bookname");
                final String chaptername = (String) map2.get("chaptername");
                final String effect = (String) map2.get("effect");
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("宝物:" + bookname);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                if (chaptername != null) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("章节:" + chaptername);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("领悟值:" + value);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                if (chaptername != null) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("效果:增加");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(effect);
                    gpibean.setAct_id(1065);
                    gpibean.setP1(gid);
                    gpibean.setP2(pos);
                    gpibean.setP3(5);
                    gpibean.setP4(retype);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("效果:增加领悟值");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
            }
            else if (mgb.getId() >= 242 && mgb.getId() <= 245) {
                String str = null;
                switch (gid) {
                    case 242: {
                        str = "可洗10点体质";
                        break;
                    }
                    case 243: {
                        str = "可洗10点慧根";
                        break;
                    }
                    case 244: {
                        str = "可洗10点力量";
                        break;
                    }
                    case 245: {
                        str = "可洗10点敏捷";
                        break;
                    }
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("效果:" + str);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("等级:" + mgb.getLevel());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        else {
            flag = false;
            RequestProcess.sendMsgBox(rps, "您没有这个物品");
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_stall_stallgoods_info(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int gid = req.getP1();
        final int backstr1 = req.getP3();
        final int backstr2 = req.getP4();
        final int backstr3 = req.getP5();
        boolean flag = true;
        gpPack.setPage_id(2060);
        gpPack.setPage_type(1);
        gpPack.setTitle("市场");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1032);
        gpPack.setRtn_p1(backstr1);
        gpPack.setRtn_p2(backstr2);
        gpPack.setRtn_p3(backstr3);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final Goods_Bean mgb = Goods_Logic.getGoodsInfo(gid);
        if (mgb != null) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("名称:" + mgb.getName());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(80);
            gpibean.setContent(new StringBuilder().append(200000 + mgb.getPic()).toString());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            boolean show_kongxing = false;
            if (mgb.getAdd_mp() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("法力值:" + mgb.getAdd_mp());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                show_kongxing = true;
            }
            if (mgb.getAdd_mp_rate() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("法力值:" + mgb.getAdd_mp_rate());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                show_kongxing = true;
            }
            if (mgb.getAdd_hp() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("气血值:" + mgb.getAdd_hp());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                show_kongxing = true;
            }
            if (mgb.getAdd_hp_rate() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("气血值:" + mgb.getAdd_hp_rate());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                show_kongxing = true;
            }
            if (!show_kongxing) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("介绍:");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(20);
            gpibean.setContent("   " + mgb.getDescr());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (mgb.getId() >= 160 && mgb.getId() <= 240) {
                final Map<String, Integer> map1 = (Map<String, Integer>)CortegeLogic.CortegeBookUtil(mgb.getId());
                final int book_id = map1.get("book_id");
                final int value = map1.get("value");
                final int limit_chapter = map1.get("limit_chapter");
                final Map<String, Object> map2 = (Map<String, Object>)CortegeLogic.reverseCortegeBookUtil(book_id, limit_chapter);
                final String bookname = (String) map2.get("bookname");
                final String chaptername = (String) map2.get("chaptername");
                final String effect = (String) map2.get("effect");
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("宝物:" + bookname);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                if (chaptername != null) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("章节:" + chaptername);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("领悟值:" + value);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                if (chaptername != null) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("效果:增加");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(effect);
                    gpibean.setAct_id(1065);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("效果:增加领悟值");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
            }
            else if (mgb.getId() >= 242 && mgb.getId() <= 245) {
                String str = null;
                switch (gid) {
                    case 242: {
                        str = "可洗10点体质";
                        break;
                    }
                    case 243: {
                        str = "可洗10点慧根";
                        break;
                    }
                    case 244: {
                        str = "可洗10点力量";
                        break;
                    }
                    case 245: {
                        str = "可洗10点敏捷";
                        break;
                    }
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("效果:" + str);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("等级:" + mgb.getLevel());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        else {
            flag = false;
            RequestProcess.sendMsgBox(rps, "您没有这个物品");
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_stall_arming_info(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int aid = req.getP1();
        final Object oStr = ses.getAttribute("str");
        final int pos = req.getP2();
        final int retype = req.getP3();
        final int stall_id = req.getP4();
        boolean flag = true;
        gpPack.setPage_id(1313);
        gpPack.setPage_type(1);
        gpPack.setTitle("市场");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1316);
        gpPack.setRtn_p1(pos);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(2);
        gpPack.setRtn_p5(0);
        if (retype == 3) {
            gpPack.setRtn_act_id(1032);
            gpPack.setRtn_p1(stall_id);
            gpPack.setRtn_p2(2);
        }
        else if (retype == 4) {
            gpPack.setRtn_act_id(1309);
            req.setP_str1((String)oStr);
        }
        final Arming_Bean ab = ArmingLogic.getArmingBeanByID(aid);
        if (ab != null) {
            final String[] str = ab.getXG().split(",");
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("名称:" + ab.getName());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            String armingImg = ab.getPic();
            if (armingImg.indexOf("arming/hand/") > -1) {
                armingImg = armingImg.replaceAll("arming/hand/", "a_");
                armingImg = armingImg.replaceAll(".jpg", ".sgp");
            }
            else if (armingImg.indexOf(".jpg") > -1) {
                armingImg = armingImg.replaceAll(".jpg", ".sgp");
            }
            else {
                armingImg = "a_144.sgp";
            }
            gpPack.setImgPath(armingImg);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("负重:" + ab.getWeight());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (!ab.getXG().equals("")) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("效果:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                for (int i = 0; i < str.length; ++i) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(20);
                    gpibean.setContent("   " + str[i]);
                    if (i == 0) {
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                    else {
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                }
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("介绍:");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(20);
            gpibean.setContent("   " + ab.getDesc());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (ab.getType() == 4) {
                String woodName = "无";
                final int wood = ab.getWood();
                if (wood == 0) {
                    woodName = "金";
                }
                else if (wood == 1) {
                    woodName = "木";
                }
                else if (wood == 2) {
                    woodName = "土";
                }
                else if (wood == 3) {
                    woodName = "水";
                }
                else if (wood == 4) {
                    woodName = "火";
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("五行:" + woodName);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            String str_need = ab.getNeed(ses.getSid());
            str_need = str_need.replace("<br/>", "");
            if (!str_need.equals("")) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("佩带所需条件:" + str_need);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            final int s_bsk = 3 - ab.getXq_count();
            if (ab.getXq_count() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(12);
                gpibean.setContent("注：宝石镶嵌不会出现相同id,请不要购买异常装备,避免蒙受损失。");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (ab.getXq_1() != 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("宝石1id:" + ab.getXq_1());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (ab.getXq_2() != 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("宝石2id:" + ab.getXq_2());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (ab.getXq_3() != 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("宝石3id:" + ab.getXq_3());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (s_bsk == 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("宝石孔:已满");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("剩余宝石孔:" + s_bsk);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        else {
            flag = false;
            RequestProcess.sendMsgBox(rps, "没有该装备");
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_stall_stallarming_info(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int aid = req.getP1();
        final int backstr1 = req.getP3();
        final int backstr2 = req.getP4();
        final int backstr3 = req.getP5();
        boolean flag = true;
        gpPack.setPage_id(2061);
        gpPack.setPage_type(1);
        gpPack.setTitle("市场");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1032);
        gpPack.setRtn_p1(backstr1);
        gpPack.setRtn_p2(backstr2);
        gpPack.setRtn_p3(backstr3);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final Arming_Bean ab = ArmingLogic.getArmingBeanByID(aid);
        if (ab != null) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("名称:" + ab.getName());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            String armingImg = ab.getPic();
            if (armingImg.indexOf("arming/hand/") > -1) {
                armingImg = armingImg.replaceAll("arming/hand/", "a_");
                armingImg = armingImg.replaceAll(".jpg", ".sgp");
            }
            else if (armingImg.indexOf(".jpg") > -1) {
                armingImg = armingImg.replaceAll(".jpg", ".sgp");
            }
            else {
                armingImg = "a_144.sgp";
            }
            gpPack.setImgPath(armingImg);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("负重:" + ab.getWeight());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (!ab.getXG().equals("")) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("效果:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(20);
                gpibean.setContent("   " + ab.getXG());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("介绍:");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(20);
            gpibean.setContent("   " + ab.getDesc());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (ab.getType() == 4) {
                String woodName = "无";
                final int wood = ab.getWood();
                if (wood == 0) {
                    woodName = "金";
                }
                else if (wood == 1) {
                    woodName = "木";
                }
                else if (wood == 2) {
                    woodName = "土";
                }
                else if (wood == 3) {
                    woodName = "水";
                }
                else if (wood == 4) {
                    woodName = "火";
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("五行:" + woodName);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            String str_need = ab.getNeed(ses.getSid());
            str_need = str_need.replace("<br/>", "");
            if (!str_need.equals("")) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("佩带所需条件:" + str_need);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            final int s_bsk = 3 - ab.getXq_count();
            if (ab.getXq_count() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(12);
                gpibean.setContent("注：宝石镶嵌不会出现相同id,请不要购买异常装备,避免蒙受损失。");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (ab.getXq_1() != 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("宝石1id:" + ab.getXq_1());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (ab.getXq_2() != 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("宝石2id:" + ab.getXq_2());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (ab.getXq_3() != 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("宝石3id:" + ab.getXq_3());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (s_bsk == 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("宝石孔:已满");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("剩余宝石孔:" + s_bsk);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        else {
            flag = false;
            RequestProcess.sendMsgBox(rps, "没有该装备");
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_stall_stone_info(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int id = req.getP1();
        final int pos = req.getP2();
        final int retype = req.getP3();
        final int stall_id = req.getP4();
        final boolean flag = true;
        gpPack.setPage_id(1314);
        gpPack.setPage_type(1);
        gpPack.setTitle("市场");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1316);
        gpPack.setRtn_p1(pos);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(3);
        gpPack.setRtn_p5(0);
        if (retype == 3) {
            gpPack.setRtn_act_id(1032);
            gpPack.setRtn_p1(stall_id);
            gpPack.setRtn_p2(2);
        }
        final StoneBean stone_bean = ArmingLogic.getStoneBeanByID(id);
        if (stone_bean != null) {
            gpPack.setImgPath("is_" + stone_bean.getType() + ".sgp");
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("名称:" + stone_bean.getName());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("等级:" + stone_bean.getLevel());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            String tmpS = "+" + stone_bean.getK_Val();
            if (stone_bean.getK_type() >= 12 && stone_bean.getK_type() <= 15) {
                tmpS = String.valueOf(tmpS) + "点";
            }
            String kstr = "";
            if (stone_bean.getK_type() < 8) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("效果:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(StoneBean.K_TYPE_NAME[stone_bean.getK_type()]);
                gpibean.setAct_id(1318);
                gpibean.setP1(id);
                gpibean.setP2(pos);
                gpibean.setP4(1);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(tmpS);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else {
                kstr = String.valueOf(StoneBean.K_TYPE_NAME[stone_bean.getK_type()]) + tmpS;
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("效果" + kstr);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("介绍:");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(20);
            gpibean.setContent("   可镶嵌于" + stone_bean.getXQ_Str() + "上");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_stall_stallstone_info(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int id = req.getP1();
        final int backstr1 = req.getP3();
        final int backstr2 = req.getP4();
        final int backstr3 = req.getP5();
        final boolean flag = true;
        gpPack.setPage_id(1314);
        gpPack.setPage_type(1);
        gpPack.setTitle("市场");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1032);
        gpPack.setRtn_p1(backstr1);
        gpPack.setRtn_p2(backstr2);
        gpPack.setRtn_p3(backstr3);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (backstr1 == 4) {
            gpPack.setRtn_act_id(1309);
        }
        final StoneBean stone_bean = ArmingLogic.getStoneBeanByID(id);
        if (stone_bean != null) {
            gpPack.setImgPath("is_" + stone_bean.getType() + ".sgp");
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("名称:" + stone_bean.getName());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("等级:" + stone_bean.getLevel());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            String tmpS = "+" + stone_bean.getK_Val();
            if (stone_bean.getK_type() >= 12 && stone_bean.getK_type() <= 15) {
                tmpS = String.valueOf(tmpS) + "点";
            }
            String kstr = "";
            if (stone_bean.getK_type() < 8) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("效果:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(StoneBean.K_TYPE_NAME[stone_bean.getK_type()]);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(tmpS);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else {
                kstr = String.valueOf(StoneBean.K_TYPE_NAME[stone_bean.getK_type()]) + tmpS;
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("效果" + kstr);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("介绍:");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(20);
            gpibean.setContent("   可镶嵌于" + stone_bean.getXQ_Str() + "上");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_stall_change_name(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int qr = req.getP1();
        String name = "";
        if (!req.getP_str1().equals(null) && !req.getP_str1().equals("")) {
            name = req.getP_str1();
        }
        boolean flag = true;
        gpPack.setPage_id(1315);
        gpPack.setPage_type(1);
        gpPack.setTitle("市场");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1264);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final StallBean myStall = Stall_Logic.getStallBy_RoleID(ses.getRoleid());
        if (name != null) {
            name = Util.filterString(name);
        }
        if (myStall != null) {
            if (qr == 9) {
                if (SanGuoUtil.getAppname().equals("HYTC")) {
                    if (name.equals("")) {
                        if (ses.getAttribute("java_mystall") != null) {
                            name = String.valueOf(ses.getAttribute("java_mystall"));
                        }
                        else {
                            name = null;
                        }
                    }
                    else {
                        name = name.trim();
                    }
                }
                else {
                    name = name.trim();
                }
                if (name == null || name.length() > 8 || name.length() <= 3) {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "您输入的名称不合法,请重新输入.");
                }
                else {
                    name = name.replaceAll("\n", "");
                    name = name.replaceAll("\r", "");
                    if (Stall_Logic.updateStallName(ses.getRoleid(), name) == 1) {
                        flag = false;
                        ses.removeAttribute("java_mystall");
                        RequestProcess.sendMsgBox(rps, "您的摊位成功改名为:" + name);
                        req.setP1(0);
                        req.setP_str1("");
                        return 2;
                    }
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
                }
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("摊位名称:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                ses.setAttribute("java_mystall", (Object)myStall.getName());
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(30);
                gpibean.setContent(myStall.getName());
                gpibean.setP1(8);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(62);
                gpibean.setContent("确定");
                gpibean.setAct_id(1315);
                gpibean.setP1(9);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        else {
            flag = false;
            RequestProcess.sendMsgBox(rps, "您目前没有摊位");
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_stall_selectgoods(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
        final GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int pos = req.getP1();
        final boolean flag = true;
        gpPack.setPage_id(1316);
        gpPack.setPage_type(2);
        gpPack.setTitle("药品");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setPage_tab(1);
        gpPack.setPage_action(1);
        gpPack.setRtn_act_id(1264);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        int type = req.getP2();
        if (type < 1 || type > 5) {
            type = 1;
        }
        if (type != 0) {
            gpPack.setPage_tab(type);
        }
        gpPack.list = RequestTab.article_add_to_stall(req, rps, ses);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_stall_addgoods(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        synchronized (RequestStall.add_goods) {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            final int goodsid = req.getP1();
            final int pos = req.getP2();
            final int act1 = req.getP3();
            final int rtype = req.getP4();
            final int issetmoney = req.getP5();
            String act2 = null;
            if (act1 == 1) {
                act2 = "add";
            }
            int count = 0;
            int single_money = 0;
            try {
                single_money = Integer.parseInt(req.getP_str2().trim());
                if (single_money < 1 || single_money > 20000000) {
                    RequestProcess.sendMsgBox(rps, "商品单价须介于1两-2千万两之间");
                    // monitorexit(RequestStall.add_goods)
                    return 1;
                }
            }
            catch (Exception e) {
                if (issetmoney == 1) {
                    RequestProcess.sendMsgBox(rps, "商品单价须介于1两-2千万两之间");
                    // monitorexit(RequestStall.add_goods)
                    return 1;
                }
            }
            try {
                count = Integer.parseInt(req.getP_str1());
                if (count < 1 || count > 100) {
                    RequestProcess.sendMsgBox(rps, "物品数量应在1-100个");
                    // monitorexit(RequestStall.add_goods)
                    return 1;
                }
            }
            catch (Exception ex) {}
            boolean flag = true;
            gpPack.setPage_id(1325);
            gpPack.setPage_type(1);
            gpPack.setTitle("市场");
            gpPack.setImgId(0);
            gpPack.setPage_style(9);
            final MyGoodsBean goods = Goods_Logic.getMyGoods(ses.getRoleid(), goodsid);
            if (act2 != null && count > 0 && single_money > 0 && single_money * count < 20000000 && pos >= 0 && pos <= 5) {
                final StallBean myStall = Stall_Logic.getStallBy_RoleID(ses.getRoleid());
                if (myStall != null) {
                    if (goods != null && goods.getNum() >= count && goods.getPresent() == 0) {
                        long lastacttime = 0L;
                        try {
                            lastacttime = (long)ses.getAttribute("addStallGoods");
                        }
                        catch (Exception ex2) {}
                        if (System.currentTimeMillis() - lastacttime < 5000L) {
                            RequestProcess.sendMsgBox(rps, "操作太快,请稍后再试");
                            // monitorexit(RequestStall.add_goods)
                            return 1;
                        }
                        long inntime = 0L;
                        try {
                            inntime = (long)ses.getAttribute("inntimestamp");
                        }
                        catch (Exception ex3) {}
                        if (System.currentTimeMillis() - inntime < 10000L) {
                            RequestProcess.sendMsgBox(rps, "操作太快,请稍后再试");
                            // monitorexit(RequestStall.add_goods)
                            return 1;
                        }
                        ses.setAttribute("addStallGoods", (Object)System.currentTimeMillis());
                        ses.setAttribute("inntimestamp", (Object)System.currentTimeMillis());
                        if (ses.getAttribute("editStallGoods") == null) {
                            RequestProcess.sendMsgBox(rps, "违规操作,已被加入黑名单.");
                            // monitorexit(RequestStall.add_goods)
                            return 1;
                        }
                        ses.removeAttribute("editStallGoods");
                        // monitorenter(intern = new StringBuilder(String.valueOf(ses.getRoleid())).toString().intern())
                        try {
                            if (Goods_Logic.userAddGoods(ses.getRoleid(), goodsid, -count, 9) != 1 || Stall_Logic.addNewStallThing(goods.getLevel(), ses.getRoleid(), pos, 1, goodsid, count, single_money, goods.getWeight() * count, goods.getName()) != 1) {
                                if (goods.getName().lastIndexOf("(绑)") > -1) {
                                    act2 = "bangd";
                                }
                                else {
                                    act2 = "-9";
                                }
                            }
                        }
                        // monitorexit(intern)
                        finally {}
                        if (!act2.equals("-9")) {
                            req.setP1(0);
                            req.setP2(0);
                            req.setP3(0);
                            req.setP4(0);
                            req.setP5(0);
                            req.setP_str1("");
                            req.setP_str2("");
                            // monitorexit(RequestStall.add_goods)
                            return 2;
                        }
                    }
                    else {
                        act2 = "error";
                    }
                }
            }
            if (act2 == null) {
                if (goods != null) {
                    ses.setAttribute("editStallGoods", (Object)1);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("物品:" + goods.getName());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("总量:" + goods.getNum());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("出售数量:");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(35);
                    gpibean.setContent("1");
                    gpibean.setP1(3);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("出售单价:");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(35);
                    gpibean.setContent("0");
                    gpibean.setP1(8);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(57);
                    gpibean.setContent("确定");
                    gpibean.setAct_id(1325);
                    gpibean.setP1(goodsid);
                    gpibean.setP2(pos);
                    gpibean.setP3(1);
                    gpibean.setP5(1);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                else {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "没有该物品");
                }
                if (rtype == 2) {
                    gpPack.setRtn_act_id(1316);
                    gpPack.setRtn_p1(pos);
                    gpPack.setRtn_p2(4);
                }
                else {
                    gpPack.setRtn_act_id(1316);
                    gpPack.setRtn_p1(pos);
                }
            }
            else if (act2.equals("error")) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "你没有该物品或选择数量超出拥有数量");
                if (rtype == 2) {
                    gpPack.setRtn_act_id(1316);
                    gpPack.setRtn_p1(pos);
                    gpPack.setRtn_p2(4);
                }
                else {
                    gpPack.setRtn_act_id(1316);
                    gpPack.setRtn_p1(pos);
                }
            }
            else if (act2.equals("-9")) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "商品添加失败");
            }
            else {
                flag = false;
                RequestProcess.sendMsgBox(rps, "输入内容不合法");
                if (rtype == 2) {
                    gpPack.setRtn_act_id(1316);
                    gpPack.setRtn_p1(pos);
                    gpPack.setRtn_p2(4);
                }
                else if (act2.equals("bangd")) {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "绑定物品无法添加");
                }
                else {
                    gpPack.setRtn_act_id(1316);
                    gpPack.setRtn_p1(pos);
                }
            }
            if (flag) {
                rps.bufHT.put(600, gpPack);
            }
            // monitorexit(RequestStall.add_goods)
            return 1;
        }
    }
    
    public static int send_stall_selectarming(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int pos = req.getP1();
        final boolean flag = true;
        gpPack.setPage_id(1322);
        gpPack.setPage_type(2);
        gpPack.setTitle("装备");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1306);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(56);
        gpibean.setContent("药品");
        gpibean.setAct_id(1316);
        gpibean.setP1(pos);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(56);
        gpibean.setContent("矿石");
        gpibean.setAct_id(1323);
        gpibean.setP1(pos);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(56);
        gpibean.setContent("杂物");
        gpibean.setAct_id(1324);
        gpibean.setP1(pos);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(56);
        gpibean.setContent("仙宠");
        gpibean.setAct_id(1320);
        gpibean.setP1(pos);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        final ArrayList<Arming_Bean> list = (ArrayList<Arming_Bean>)ArmingLogic.getInnUserArmingList(ses.getRoleid());
        final ArrayList<Integer> lockList = (ArrayList<Integer>)LockDAO.getArmingDAO(ses.getRoleid());
        int N = 0;
        if (list.size() % 100 > 0) {
            N = list.size() / 100;
            ++N;
        }
        else {
            N = list.size() / 100;
        }
        int pageid = req.getP5();
        if (pageid >= N) {
            pageid = 0;
        }
        if (N > 1) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(62);
            gpibean.setContent("更多");
            gpibean.setAct_id(1322);
            gpibean.setP1(pos);
            gpibean.setP5(pageid + 1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        if (list.size() == 0) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("无装备");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        else {
            for (int i = pageid * 100; i < 100 + pageid * 100 && i < list.size(); ++i) {
                final Arming_Bean bean = list.get(i);
                if (!lockList.contains(bean.getId())) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(bean.getName());
                    gpibean.setAct_id(1313);
                    gpibean.setP1(bean.getId());
                    gpibean.setP2(pos);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("     ");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(62);
                    gpibean.setContent("添加");
                    gpibean.setAct_id(1326);
                    gpibean.setP1(bean.getId());
                    gpibean.setP2(pos);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_stall_addarming(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int armingid = req.getP1();
        final int pos = req.getP2();
        final int act1 = req.getP3();
        String act2 = null;
        if (act1 == 1) {
            act2 = "add";
        }
        int money = 0;
        try {
            money = Integer.parseInt(req.getP_str1().trim());
        }
        catch (Exception ex) {}
        boolean flag = true;
        gpPack.setPage_id(1326);
        gpPack.setPage_type(1);
        gpPack.setTitle("市场");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final Arming_Bean bean = ArmingLogic.getArmingBeanByID(armingid, ses.getRoleid());
        if (act2 != null && bean != null && money > 0 && money < 20000000 && pos >= 0 && pos <= 5 && bean.getIs_lock() == 0 && bean.getBd_arming() == 0) {
            final StallBean myStall = Stall_Logic.getStallBy_RoleID(ses.getRoleid());
            if (myStall != null) {
                if (LockLogic.isLock(ses.getRoleid(), armingid, 2)) {
                    req.setP1(armingid);
                    req.setP2(0);
                    req.setP_str1("");
                    return 2;
                }
                if (bean.getName().lastIndexOf("(绑)") > -1) {
                    RequestProcess.sendMsgBox(rps, "绑定装备无法添加,请重新添加.");
                    req.setP1(0);
                    req.setP2(0);
                    req.setP_str1("");
                    return 3;
                }
                final StringBuilder sb = new StringBuilder(String.valueOf(ses.getRoleid()));
                synchronized (sb.toString().intern()) {
                    if (ArmingShopDAO.de_User_Arming(armingid, ses.getRoleid()) == 1 && Stall_Logic.addNewStallThing(bean.getLevel(), ses.getRoleid(), pos, 2, armingid, 1, money, bean.getWeight(), bean.getName()) == 1) {
                        ArmingLogic.clearUserArmingBuf(ses.getRoleid(), armingid);
                        req.setP1(0);
                        req.setP2(0);
                        req.setP_str1("");
                        // monitorexit(sb.toString().intern())
                        return 3;
                    }
                }
                // monitorexit(sb.toString().intern())
            }
        }
        if (bean != null && (bean.getIs_lock() == 1 || bean.getBd_arming() == 1)) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "此装备不能出售");
        }
        else if (act2 == null) {
            if (bean != null) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("物品:" + bean.getName());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("数量:1");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("出售单价:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(35);
                gpibean.setContent("0");
                gpibean.setP1(8);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(62);
                gpibean.setContent("确定");
                gpibean.setAct_id(1326);
                gpibean.setP1(armingid);
                gpibean.setP2(pos);
                gpibean.setP3(1);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                flag = false;
                RequestProcess.sendMsgBox(rps, "没有该装备");
            }
            gpPack.setRtn_act_id(1316);
            gpPack.setRtn_p1(pos);
            gpPack.setRtn_p2(2);
        }
        else {
            flag = false;
            RequestProcess.sendMsgBox(rps, "输入内容不合法");
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_stall_selectgoods1(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int pos = req.getP1();
        final boolean flag = true;
        gpPack.setPage_id(1323);
        gpPack.setPage_type(2);
        gpPack.setTitle("矿石");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1306);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(56);
        gpibean.setContent("药品");
        gpibean.setAct_id(1316);
        gpibean.setP1(pos);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(56);
        gpibean.setContent("装备");
        gpibean.setAct_id(1322);
        gpibean.setP1(pos);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(56);
        gpibean.setContent("杂物");
        gpibean.setAct_id(1324);
        gpibean.setP1(pos);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(56);
        gpibean.setContent("仙宠");
        gpibean.setAct_id(1320);
        gpibean.setP1(pos);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        final ArrayList<StoneBean> list_Stone = (ArrayList<StoneBean>)ArmingLogic.getUserStoneList(ses.getRoleid());
        final ArrayList<MyGoodsBean> list = (ArrayList<MyGoodsBean>)Goods_Logic.getUserGoodsList(ses.getRoleid(), 5);
        final ArrayList<Integer> lockList = (ArrayList<Integer>)LockDAO.getStoneDAO(ses.getRoleid());
        int N = 0;
        if ((list.size() + list_Stone.size()) % 80 > 0) {
            N = list.size() / 80;
            ++N;
        }
        else {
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
            gpibean.setAct_id(1323);
            gpibean.setP1(pos);
            gpibean.setP5(pageid + 1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        final int pAGE_COUNT = 80;
        final int start = pAGE_COUNT * pageid;
        if (list.size() == 0 && list_Stone.size() == 0) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("你暂时没有矿石");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        else {
            int i = start;
            if (i < list_Stone.size()) {
                while (i < start + pAGE_COUNT) {
                    if (i >= list_Stone.size()) {
                        break;
                    }
                    final StoneBean bean = list_Stone.get(i);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(String.valueOf(bean.getLevel()) + "级" + bean.getName());
                    gpibean.setAct_id(1314);
                    gpibean.setP1(bean.getId());
                    gpibean.setP2(pos);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("     ");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(62);
                    gpibean.setContent("添加");
                    gpibean.setAct_id(1327);
                    gpibean.setP1(bean.getId());
                    gpibean.setP2(pos);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    ++i;
                }
            }
            while (i < start + pAGE_COUNT && i < list.size() + list_Stone.size()) {
                final MyGoodsBean bean2 = list.get(i - list_Stone.size());
                if (bean2.getPresent() == 0) {
                    if (!lockList.contains(bean2.getId())) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(76);
                        gpibean.setContent(bean2.getName());
                        gpibean.setAct_id(1312);
                        gpibean.setP1(bean2.getId());
                        gpibean.setP2(pos);
                        gpibean.setP3(2);
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("(" + bean2.getNum() + ")");
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("     ");
                        gpibean.setIs_NewLine(2);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(62);
                        gpibean.setContent("添加");
                        gpibean.setAct_id(1325);
                        gpibean.setP1(bean2.getId());
                        gpibean.setP2(pos);
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                }
                ++i;
            }
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_stall_addstone(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int stoneid = req.getP1();
        final int pos = req.getP2();
        final int act1 = req.getP3();
        String act2 = null;
        if (act1 == 1) {
            act2 = "add";
        }
        int money = 0;
        try {
            money = Integer.parseInt(req.getP_str1().trim());
        }
        catch (Exception ex) {}
        boolean flag = true;
        gpPack.setPage_id(1327);
        gpPack.setPage_type(1);
        gpPack.setTitle("市场");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final StoneBean bean = ArmingLogic.getStoneBeanByID(stoneid, ses.getRoleid());
        if (act2 != null && bean != null && money > 0 && money < 20000000 && pos >= 0 && pos <= 5) {
            final StallBean myStall = Stall_Logic.getStallBy_RoleID(ses.getRoleid());
            if (myStall != null) {
                final StringBuilder sb = new StringBuilder(String.valueOf(ses.getRoleid()));
                synchronized (sb.toString().intern()) {
                    if (ArmingLogic.delUserStone(stoneid, ses.getRoleid()) == 1 && Stall_Logic.addNewStallThing(bean.getLevel(), ses.getRoleid(), pos, 5, stoneid, 1, money, 0, String.valueOf(bean.getLevel()) + "级" + bean.getName()) == 1) {
                        ArmingDAO.save_stone_log(ses.getRoleid(), stoneid, bean.getLevel(), 19);
                        req.setP1(0);
                        req.setP2(0);
                        req.setP3(0);
                        req.setP_str1("");
                        // monitorexit(sb.toString().intern())
                        return 2;
                    }
                }
                // monitorexit(sb.toString().intern())
            }
        }
        if (act2 == null) {
            if (bean != null) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("物品:" + bean.getName());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("数量:1");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("出售单价:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(35);
                gpibean.setContent("0");
                gpibean.setP1(8);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(62);
                gpibean.setContent("确定");
                gpibean.setAct_id(1327);
                gpibean.setP1(stoneid);
                gpibean.setP2(pos);
                gpibean.setP3(1);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                flag = false;
                RequestProcess.sendMsgBox(rps, "没有该宝石");
            }
            gpPack.setRtn_act_id(1316);
            gpPack.setRtn_p1(pos);
            gpPack.setRtn_p2(3);
        }
        else {
            flag = false;
            RequestProcess.sendMsgBox(rps, "输入内容不合法");
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_stall_selectgoods2(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int pos = req.getP1();
        final boolean flag = true;
        gpPack.setPage_id(1324);
        gpPack.setPage_type(2);
        gpPack.setTitle("杂物");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1306);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(56);
        gpibean.setContent("药品");
        gpibean.setAct_id(1316);
        gpibean.setP1(pos);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(56);
        gpibean.setContent("装备");
        gpibean.setAct_id(1322);
        gpibean.setP1(pos);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(56);
        gpibean.setContent("矿石");
        gpibean.setAct_id(1323);
        gpibean.setP1(pos);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(56);
        gpibean.setContent("仙宠");
        gpibean.setAct_id(1320);
        gpibean.setP1(pos);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        final ArrayList<MyGoodsBean> list = (ArrayList<MyGoodsBean>)Goods_Logic.getUserGoodsList(ses.getRoleid(), 4);
        int N = 0;
        if (list.size() % 80 > 0) {
            N = list.size() / 80;
            ++N;
        }
        else {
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
            gpibean.setAct_id(1324);
            gpibean.setP1(pos);
            gpibean.setP5(pageid + 1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        final int pAGE_COUNT = 80;
        final int start = pAGE_COUNT * pageid;
        if (list.size() == 0) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("你暂时没有药品");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        else {
            for (int i = start; i < start + pAGE_COUNT && i < list.size(); ++i) {
                final MyGoodsBean bean = list.get(i);
                if (bean.getPresent() == 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(bean.getName());
                    gpibean.setAct_id(1312);
                    gpibean.setP1(bean.getId());
                    gpibean.setP2(pos);
                    gpibean.setP3(2);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("(" + bean.getNum() + ")");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("     ");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(62);
                    gpibean.setContent("添加");
                    gpibean.setAct_id(1325);
                    gpibean.setP1(bean.getId());
                    gpibean.setP2(pos);
                    gpibean.setP4(2);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_stall_selectcortege(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int pos = req.getP1();
        final boolean flag = true;
        gpPack.setPage_id(1320);
        gpPack.setPage_type(2);
        gpPack.setTitle("仙宠");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1306);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(56);
        gpibean.setContent("药品");
        gpibean.setAct_id(1316);
        gpibean.setP1(pos);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(56);
        gpibean.setContent("装备");
        gpibean.setAct_id(1322);
        gpibean.setP1(pos);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(56);
        gpibean.setContent("矿石");
        gpibean.setAct_id(1323);
        gpibean.setP1(pos);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(56);
        gpibean.setContent("杂物");
        gpibean.setAct_id(1324);
        gpibean.setP1(pos);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        final ArrayList<CortegeBean> list = (ArrayList<CortegeBean>)CortegeLogic.getPlayerAllCortege(ses.getRoleid());
        final ArrayList<Integer> lockList = (ArrayList<Integer>)LockDAO.getCortegesDAO(ses.getRoleid());
        if (list.size() > 0) {
            for (final CortegeBean bean : list) {
                if (bean.getPos() == 0) {
                    if (lockList.contains(bean.getId())) {
                        continue;
                    }
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(String.valueOf(bean.getName()) + "(" + bean.getLvl() + "级)");
                    gpibean.setAct_id(1310);
                    gpibean.setP1(bean.getId());
                    gpibean.setP2(pos);
                    gpibean.setP3(2);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("     ");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(62);
                    gpibean.setContent("添加");
                    gpibean.setAct_id(1328);
                    gpibean.setP1(bean.getId());
                    gpibean.setP2(pos);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
        }
        else {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("你还没有仙宠");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_stall_addcortege(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        synchronized (RequestStall.add_stall_addcortege) {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
            final int cortegeid = req.getP1();
            final int pos = req.getP2();
            final int act1 = req.getP3();
            String act2 = null;
            if (act1 == 1) {
                act2 = "add";
            }
            int money = 0;
            try {
                money = Integer.parseInt(req.getP_str1().trim());
            }
            catch (Exception ex) {}
            boolean flag = true;
            gpPack.setPage_id(1328);
            gpPack.setPage_type(1);
            gpPack.setTitle("市场");
            gpPack.setImgId(0);
            gpPack.setPage_style(9);
            gpPack.setRtn_act_id(0);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            final CortegeBean bean = CortegeLogic.getMyCortege(ses.getRoleid(), cortegeid);
            if (act2 != null && bean != null && money > 0 && money < 20000000) {
                final StallBean myStall = Stall_Logic.getStallBy_RoleID(ses.getRoleid());
                if (myStall != null && bean.getState() == 0) {
                    if (LockLogic.isLock(ses.getRoleid(), cortegeid, 1)) {
                        req.setP1(cortegeid);
                        req.setP2(0);
                        req.setP3(0);
                        req.setP_str1("");
                        // monitorexit(RequestStall.add_stall_addcortege)
                        return 2;
                    }
                    final List<Arming_Bean> arming_list = (List<Arming_Bean>)CortegeArmingLogic.getCortegeArmingList(cortegeid);
                    if (arming_list != null) {
                        for (final Arming_Bean arming : arming_list) {
                            if (LockLogic.isLock(ses.getRoleid(), arming.getId(), 2)) {
                                req.setP3(arming.getId());
                                // monitorexit(RequestStall.add_stall_addcortege)
                                return 2;
                            }
                        }
                    }
                    // monitorenter(intern = new StringBuilder(String.valueOf(ses.getRoleid())).toString().intern())
                    try {
                        if (CortegeLogic.updateCortegeRoleID(ses.getRoleid(), 1000, cortegeid, 2)) {
                            if (Stall_Logic.addNewStallThing(bean.getLvl(), ses.getRoleid(), pos, 3, cortegeid, 1, money, 0, String.valueOf(bean.getName()) + "(" + bean.getLvl() + "级)") == -9) {
                                CortegeLogic.updateCortegeRoleID(1000, ses.getRoleid(), cortegeid, 2);
                                RequestProcess.sendMsgBox(rps, "对不起,系统繁忙!请重新寄售副将.");
                                req.setP1(0);
                                req.setP2(0);
                                req.setP3(0);
                                req.setP_str1("");
                                // monitorexit(intern)
                                // monitorexit(RequestStall.add_stall_addcortege)
                                return 3;
                            }
                            req.setP1(0);
                            req.setP2(0);
                            req.setP3(0);
                            req.setP_str1("");
                            // monitorexit(intern)
                            // monitorexit(RequestStall.add_stall_addcortege)
                            return 3;
                        }
                        else {
                        }
                        // monitorexit(intern)
                    }
                    finally {}
                }
            }
            if (act2 == null) {
                if (bean != null) {
                    if (bean.getNpc_id() == 1166 || bean.getNpc_id() == 2071) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("该仙宠不能出售!");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                    else {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("物品:仙宠" + bean.getName());
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("数量:1");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("出售单价:");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(35);
                        gpibean.setContent("0");
                        gpibean.setP1(8);
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(53);
                        gpibean.setContent("确定");
                        gpibean.setAct_id(1328);
                        gpibean.setP1(cortegeid);
                        gpibean.setP2(pos);
                        gpibean.setP3(1);
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        if (bean.getSort() < 4 && bean.getLvl() >= 40) {
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(20);
                            gpibean.setContent("注:成功交易金仙后将损失此仙宠忠诚度.");
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                        }
                    }
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("没有该仙宠");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                gpPack.setRtn_act_id(1316);
                gpPack.setRtn_p1(pos);
                gpPack.setRtn_p2(5);
            }
            else {
                flag = false;
                RequestProcess.sendMsgBox(rps, "输入内容不合法");
            }
            if (flag) {
                rps.bufHT.put(600, gpPack);
            }
            // monitorexit(RequestStall.add_stall_addcortege)
            return 1;
        }
    }
    
    public static int send_stall_update_price(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int pos = req.getP2();
        final int qr = req.getP3();
        final int base_qr = req.getP4();
        int money = 0;
        try {
            money = Integer.parseInt(req.getP_str1().trim());
        }
        catch (Exception ex) {}
        boolean flag = true;
        gpPack.setPage_id(1317);
        gpPack.setPage_type(1);
        gpPack.setTitle("市场");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1264);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(pos);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        int r = 0;
        final StallBean myStall = Stall_Logic.getStallBy_RoleID(ses.getRoleid());
        StallThingBean stb = null;
        if (myStall == null) {
            RequestProcess.sendMsgBox(rps, "所选商品不存在");
            req.setP1(1);
            req.setP2(0);
            send_stall_index(req, rps, ses);
            return 1;
        }
        if (pos >= 0 && pos < myStall.getThings().length) {
            stb = myStall.getThings()[pos];
            if (stb != null && stb.getSingleMoney() != 0) {
                if (qr == 3) {
                    if (money > 0 && money < 20000000) {
                        r = Stall_Logic.update_price(ses.getRoleid(), pos, money);
                    }
                    else {
                        r = -3;
                    }
                }
            }
            else {
                RequestProcess.sendMsgBox(rps, "按照新出售规则,请重新以单价上架!");
            }
        }
        if (stb != null) {
            if (qr != 3) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("物品:" + stb.getThing_name());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("出售数量:" + stb.getCount());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("出售单价");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(35);
                gpibean.setContent(String.valueOf(stb.getMoney()));
                gpibean.setP1(8);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(53);
                gpibean.setContent("确认");
                gpibean.setAct_id(1317);
                gpibean.setP2(pos);
                gpibean.setP3(3);
                gpibean.setP4(qr);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else if (r == -3) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "输入内容不合法");
            }
            else if (r == -9) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "修改失败,请稍后再试");
            }
            else if (r == 1) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "价格修改成功");
                req.setP1(0);
                req.setP2(0);
                req.setP3(pos);
                req.setP_str1("");
                return 2;
            }
        }
        else {
            flag = false;
            RequestProcess.sendMsgBox(rps, "所选商品不存在");
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_stall_effectinfo(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int cid_or_id = req.getP1();
        final int type_pos = req.getP2();
        final int retype = req.getP3();
        final int retype2 = req.getP4();
        final boolean flag = true;
        gpPack.setPage_id(1318);
        gpPack.setPage_type(1);
        gpPack.setTitle("市场");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (retype2 == 1) {
            gpPack.setRtn_act_id(1314);
            gpPack.setRtn_p1(cid_or_id);
            gpPack.setRtn_p2(type_pos);
            gpPack.setRtn_p3(retype);
        }
        if (retype2 == 2) {
            gpPack.setRtn_act_id(1310);
            gpPack.setRtn_p1(cid_or_id);
            gpPack.setRtn_p2(type_pos);
            gpPack.setRtn_p3(retype);
        }
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("1.抗物理：可抵抗直接物理攻击,此抗性提高可降低玩家所受到的伤害.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("2.抗玄击：可抵抗如来神掌和佛光普照的效果,此抗性提高可降低玩家所受到的伤害.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("3.抗围困：可抵抗定身咒技能效果,此抗性提高可降低玩家中计几率.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("4.抗扰乱：可抵抗乱魂咒技能效果,此抗性提高可降低玩家中计几率.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("5.抗封锁：可抵抗封印咒技能效果,此抗性提高可降低玩家中计几率.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("6.抗飞砂：可抵抗飞砂走石技能效果,此抗性提高可降低玩家受到技能打击时的伤害.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("7.抗真火：可抵抗三昧真火技能效果,此抗性提高可降低玩家受到技能打击时的伤害.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("8.抗雷霆：可抵抗雷霆万钧技能效果,此抗性提高可降低玩家受到技能打击时的伤害.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("9.抗万毒：可抵抗万毒攻心技能效果,此抗性提高可降低玩家受到技能打击时的伤害.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_stall_cortege_att(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int cid = req.getP1();
        final int type = req.getP2();
        final int retype = req.getP3();
        final boolean flag = true;
        gpPack.setPage_id(1319);
        gpPack.setPage_type(2);
        gpPack.setTitle("战斗能力");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1310);
        gpPack.setRtn_p1(cid);
        gpPack.setRtn_p2(type);
        gpPack.setRtn_p3(retype);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final CortegeBean cortege = CortegeLogic.getCortege(cid);
        final Arming_Bean ab = CortegeLogic.cortegeeffect(cid);
        if (cortege != null) {
            final Role role = NPCLogic.getNpcRoleType(cortege.getRoletype());
            if (role != null) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("命中率:" + Math.round(role.getMzl() * 100.0f) + "%");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("暴击率:" + Math.round(role.getWlbjl() * 100.0f) + "%");
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("反击率:" + Math.round(role.getFjl() * 100.0f) + "%");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("致命率:" + Math.round(role.getZml() * 100.0f) + "%");
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("法术暴:" + Math.round(role.getFsbjl() * 100.0f) + "%");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("反震率:" + Math.round(role.getFjl() * 100.0f) + "%");
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("躲避率:" + Math.round(role.getDsl() * 100.0f) + "%");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("抗物理:" + Math.round(role.getKwldj() * 100.0f + ab.getK_wl()) + "%");
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("抗玄击:" + Math.round(role.getKxhp() * 100.0f) + "%");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("抗封印:" + Math.round(role.getKfjn() * 100.0f + ab.getK_feng()) + "%");
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("抗乱魂:" + Math.round(role.getKrl() * 100.0f + ab.getK_luan()) + "%");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("抗定身:" + Math.round(role.getKwk() * 100.0f + ab.getK_wei()) + "%");
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("抗飞砂:" + Math.round(role.getKfs() * 100.0f + ab.getK_fa()) + "%");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("抗真火:" + Math.round(role.getKyh() * 100.0f + ab.getK_yao()) + "%");
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("抗万毒:" + Math.round(role.getKd() * 100.0f + ab.getK_du()) + "%");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("抗雷霆:" + Math.round(role.getKll() * 100.0f + ab.getK_ll()) + "%");
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("抗舍生:" + Math.round(role.getKss() * 100.0f + ab.getK_ss()) + "%");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_stall_buy(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int stall_id = req.getP1();
        final int pos = req.getP2();
        boolean flag = true;
        gpPack.setPage_id(1311);
        gpPack.setPage_type(1);
        gpPack.setTitle("市场");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1032);
        gpPack.setRtn_p1(stall_id);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final StallBean userStall = Stall_Logic.getStallBy_RoleID(stall_id);
        if (userStall != null && userStall.getState() == 1) {
        	if (VipLogic.getRoleVipLvlByRoleid(ses.getRoleid()) < 3) {
        		 flag = false;
                 RequestProcess.sendMsgBox(rps, "VIP3以下玩家暂不支持交易");
        	}
            if (userStall.getRole_id() == ses.getRoleid()) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "您不能购买自己摊位的商品");
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(userStall.getName());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                if (userStall.getType() == 2) {
                    int all_weight = 0;
                    for (int i = 0; i < userStall.getThings().length; ++i) {
                        final StallThingBean stb = userStall.getThings()[i];
                        if (stb != null) {
                            all_weight += stb.getWeight();
                        }
                    }
                    if (all_weight > TempLogic.getUserSpace(ses.getSid())) {
                        flag = false;
                        RequestProcess.sendMsgBox(rps, "您的负重不足,请清理身上物品后再购买此商品.");
                    }
                    else {
                        for (int i = 0; i < userStall.getThings().length; ++i) {
                            final StallThingBean stb = userStall.getThings()[i];
                            if (stb != null) {
                                if (stb.getType() == 3) {
                                    gpibean = new GLN_Page_Item_Bean();
                                    gpibean.setType(10);
                                    gpibean.setContent(stb.getThing_name());
                                    gpibean.setIs_NewLine(1);
                                    gpPack.list.add(gpibean);
                                }
                                else if (stb.getType() == 1) {
                                    gpibean = new GLN_Page_Item_Bean();
                                    gpibean.setType(10);
                                    gpibean.setContent(stb.getThing_name());
                                    gpibean.setIs_NewLine(1);
                                    gpPack.list.add(gpibean);
                                    gpibean = new GLN_Page_Item_Bean();
                                    gpibean.setType(10);
                                    gpibean.setContent("(" + stb.getCount() + ")");
                                    gpibean.setIs_NewLine(0);
                                    gpPack.list.add(gpibean);
                                }
                                else if (stb.getType() == 2) {
                                    gpibean = new GLN_Page_Item_Bean();
                                    gpibean.setType(10);
                                    gpibean.setContent(stb.getThing_name());
                                    gpibean.setIs_NewLine(1);
                                    gpPack.list.add(gpibean);
                                    gpibean = new GLN_Page_Item_Bean();
                                    gpibean.setType(10);
                                    gpibean.setContent("(" + stb.getCount() + ")");
                                    gpibean.setIs_NewLine(0);
                                    gpPack.list.add(gpibean);
                                }
                                else if (stb.getType() == 5) {
                                    String stonename = "";
                                    if (stb.getMoney() >= 100000 && stb.getThing_name().length() >= 5) {
                                        stonename = String.valueOf(stb.getThing_name().substring(0, 3)) + "..";
                                    }
                                    else {
                                        stonename = stb.getThing_name();
                                    }
                                    final StoneBean bean = ArmingLogic.getStoneBeanByID(stb.getThing_id());
                                    final String tmpS = new StringBuilder().append(bean.getK_Val()).toString();
                                    gpibean = new GLN_Page_Item_Bean();
                                    gpibean.setType(10);
                                    gpibean.setContent(String.valueOf(stonename) + "(" + StoneBean.XG_TYPE_NAME[bean.getK_type()] + tmpS + ")");
                                    gpibean.setIs_NewLine(1);
                                    gpPack.list.add(gpibean);
                                    gpibean = new GLN_Page_Item_Bean();
                                    gpibean.setType(10);
                                    gpibean.setContent("(" + stb.getCount() + ")");
                                    gpibean.setIs_NewLine(0);
                                    gpPack.list.add(gpibean);
                                }
                            }
                        }
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("打包购买(价格:" + userStall.getMoney() + "两)");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("输入卖家价格完成交易");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(35);
                        gpibean.setContent("0");
                        gpibean.setP1(8);
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("两");
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(53);
                        gpibean.setContent("确定");
                        gpibean.setAct_id(1329);
                        gpibean.setP1(stall_id);
                        gpibean.setP2(pos);
                        gpibean.setP5(1);
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                    }
                }
                else if (userStall.getType() == 1 && pos >= 0 && pos < userStall.getThings().length) {
                    final StallThingBean stb2 = userStall.getThings()[pos];
                    if (stb2 != null && stb2.getThing_id() > 0 && stb2.getCount() > 0) {
                        if (stb2.getSingleMoney() == 0) {
                            if (stb2.getWeight() > TempLogic.getUserSpace(ses.getSid())) {
                                flag = false;
                                RequestProcess.sendMsgBox(rps, "您的负重不足,请清理身上物品后再购买此商品.");
                            }
                            else {
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(10);
                                gpibean.setContent(String.valueOf(stb2.getThing_name()) + "(价格:" + stb2.getMoney() + "两)");
                                gpibean.setIs_NewLine(1);
                                gpPack.list.add(gpibean);
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(10);
                                gpibean.setContent("输入卖家价格完成交易");
                                gpibean.setIs_NewLine(1);
                                gpPack.list.add(gpibean);
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(35);
                                gpibean.setContent("0");
                                gpibean.setP1(8);
                                gpibean.setIs_NewLine(1);
                                gpPack.list.add(gpibean);
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(10);
                                gpibean.setContent("两");
                                gpibean.setIs_NewLine(0);
                                gpPack.list.add(gpibean);
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(53);
                                gpibean.setContent("确定");
                                gpibean.setAct_id(1329);
                                gpibean.setP1(stall_id);
                                gpibean.setP2(pos);
                                gpibean.setP3(stb2.getThing_id());
                                gpibean.setP5(2);
                                gpibean.setIs_NewLine(1);
                                gpPack.list.add(gpibean);
                            }
                        }
                        else {
                            if (stb2.getType() == 5) {
                                String stonename2 = "";
                                if (stb2.getMoney() >= 100000 && stb2.getThing_name().length() >= 5) {
                                    stonename2 = String.valueOf(stb2.getThing_name().substring(0, 3)) + "..";
                                }
                                else {
                                    stonename2 = stb2.getThing_name();
                                }
                                final StoneBean bean2 = ArmingLogic.getStoneBeanByID(stb2.getThing_id());
                                final String tmpS2 = new StringBuilder().append(bean2.getK_Val()).toString();
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(10);
                                gpibean.setContent(String.valueOf(stb2.getLvl()) + "级" + stonename2 + "(" + StoneBean.XG_TYPE_NAME[bean2.getK_type()] + tmpS2 + ")(" + stb2.getCount() + "个)");
                                gpibean.setIs_NewLine(1);
                                gpPack.list.add(gpibean);
                            }
                            else {
                                gpibean = new GLN_Page_Item_Bean();
                                gpibean.setType(10);
                                gpibean.setContent(String.valueOf(stb2.getThing_name()) + "(" + stb2.getCount() + "个)");
                                gpibean.setIs_NewLine(1);
                                gpPack.list.add(gpibean);
                            }
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(12);
                            gpibean.setContent("单价:" + stb2.getSingleMoney() + "两");
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("输入购买的数量");
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(35);
                            gpibean.setContent("0");
                            gpibean.setP1(8);
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(10);
                            gpibean.setContent("个");
                            gpibean.setIs_NewLine(0);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(53);
                            gpibean.setContent("确定");
                            gpibean.setAct_id(1329);
                            gpibean.setP1(stall_id);
                            gpibean.setP2(pos);
                            gpibean.setP3(stb2.getThing_id());
                            gpibean.setP4(stb2.getSingleMoney());
                            gpibean.setP5(3);
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                            gpibean = new GLN_Page_Item_Bean();
                            gpibean.setType(12);
                            gpibean.setContent("注意：请认真查看商品单价银两数，然后输入您要购买的个数。");
                            gpibean.setIs_NewLine(1);
                            gpPack.list.add(gpibean);
                        }
                    }
                    else {
                        flag = false;
                        RequestProcess.sendMsgBox(rps, "操作失败,请稍后再试.");
                    }
                }
                else {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "操作失败,请稍后再试.");
                }
            }
        }
        else {
            flag = false;
            RequestProcess.sendMsgBox(rps, "操作失败,请稍后再试.");
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static synchronized int send_stall_buy_do(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int stall_id = req.getP1();
        final int pos = req.getP2();
        final int thing_id = req.getP3();
        final int single_money = req.getP4();
        final int type = req.getP5();
        int num = 0;
        try {
            num = Integer.parseInt(req.getP_str1().trim());
        }
        catch (Exception ex) {}
        boolean flag = true;
        gpPack.setPage_id(1329);
        gpPack.setPage_type(1);
        gpPack.setTitle("市场");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        synchronized (Stall_Logic.sync11) {
            final StallBean userStall = Stall_Logic.getStallBy_RoleID(stall_id);
            int r = 0;
            if (userStall == null || userStall.getState() != 1) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "商品已被他人购买.");
                req.setP1(0);
                req.setP2(0);
                req.setP4(2);
                send_stall_index(req, rps, ses);
                // monitorexit(Stall_Logic.sync11)
                return 1;
            }
            Label_2007: {
                if (userStall.getRole_id() == ses.getRoleid()) {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "您不能购买自己摊位的商品.");
                }
                else if (VipLogic.getRoleVipLvlByRoleid(ses.getRoleid()) < 1) {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "对不起,摊位商品暂不对VIP1以下玩家开放.");
                }
                else if (SanGuoUtil.SYS_IS_BUSY) {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(userStall.getName());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    if (userStall.getType() == 2) {
                        if (num == userStall.getMoney() && type == 1) {
                            // monitorenter(intern = new StringBuilder(String.valueOf(ses.getRoleid())).toString().intern())
                            try {
                                if (TempLogic.getUserMoney(ses.getRoleid()) >= num) {
                                    long laststalltime = 0L;
                                    try {
                                        laststalltime = (long)ses.getAttribute("stallbuytime");
                                    }
                                    catch (Exception ex2) {}
                                    if (System.currentTimeMillis() - laststalltime > 5000L) {
                                        r = TempLogic.userAddMoney(ses.getRoleid(), -userStall.getMoney(), 65, 0, 0);
                                        if (r == 1) {
                                            ses.setAttribute("stallbuytime", (Object)System.currentTimeMillis());
                                            TempLogic.userAddMoney(userStall.getRole_id(), userStall.getMoney(), 66, 0, 0);
                                            Stall_Logic.delStall(userStall.getRole_id());
                                            for (int i = 0; i < userStall.getThings().length; ++i) {
                                                if (userStall.getThings()[i] != null) {
                                                    Stall_Logic.add_user_things_for_buy(ses.getRoleid(), userStall.getThings()[i]);
                                                }
                                            }
                                            ChatLogic.addPrivateChat(1000, "系统", userStall.getRole_id(), "", Util.filterString("您摊位的商品成功打包售出,共赚得" + userStall.getMoney() + "两"));
                                            flag = false;
                                            RequestProcess.sendMsgBox(rps, "您成功以" + userStall.getMoney() + "两的总价购得" + userStall.getName() + "所有打包物品.");
                                            Stall_Logic.add_cj_log(userStall.getRole_id(), ses.getRoleid(), -1, 0, userStall.getMoney(), 0, User.getRoleName(ses.getSid()), userStall.getName());
                                            if (SanGuoUtil.has_SEND_FEED) {
                                                long skyid = 0L;
                                                try {
                                                    skyid = Long.parseLong(RoleDAO.getMerchantUserByRoleid(userStall.getRole_id()));
                                                }
                                                catch (Exception e) {
                                                    e.printStackTrace();
                                                }
                                                SkyFEED_Logic.addUserFeed(skyid, 4, "${fromSkyid}在${appName}" + SanGuoUtil.getSubarea_Name() + "的摊位成功打包售出,共赚得" + userStall.getMoney() + "两");
                                            }
                                            // monitorexit(intern)
                                            // monitorexit(Stall_Logic.sync11)
                                            return 2;
                                        }
                                    }
                                }
                                else {
                                    flag = false;
                                    RequestProcess.sendMsgBox(rps, "您的银两不足,无法购买此商品.");
                                }
                                // monitorexit(intern)
                                break Label_2007;
                            }
                            finally {}
                        }
                        flag = false;
                        RequestProcess.sendMsgBox(rps, "您输入价格与实际价格不符,请重新输入.");
                    }
                    else if (userStall.getType() == 1 && type == 2 && pos >= 0 && pos < userStall.getThings().length) {
                        final StallThingBean stb = userStall.getThings()[pos];
                        if (stb != null && stb.getThing_id() > 0 && stb.getThing_id() == thing_id) {
                            if (num == stb.getMoney()) {
                                // monitorenter(intern2 = new StringBuilder(String.valueOf(ses.getRoleid())).toString().intern())
                                try {
                                    if (TempLogic.getUserMoney(ses.getRoleid()) >= num) {
                                        long laststalltime2 = 0L;
                                        try {
                                            laststalltime2 = (long)ses.getAttribute("stallbuytime");
                                        }
                                        catch (Exception ex3) {}
                                        if (System.currentTimeMillis() - laststalltime2 > 5000L) {
                                            r = TempLogic.userAddMoney(ses.getRoleid(), -stb.getMoney(), 65, stb.getThing_id(), stb.getCount());
                                            if (r == 1) {
                                                ses.setAttribute("stallbuytime", (Object)System.currentTimeMillis());
                                                TempLogic.userAddMoney(userStall.getRole_id(), stb.getMoney(), 66, stb.getThing_id(), stb.getCount());
                                                r = Stall_Logic.delStallThingsForSell(userStall.getRole_id(), pos);
                                                Stall_Logic.add_user_things_for_buy(ses.getRoleid(), stb);
                                                ChatLogic.addPrivateChat(1000, "系统", userStall.getRole_id(), "", Util.filterString("您摊位的" + stb.getCount() + "个" + stb.getThing_name() + "成功售出,共赚得" + stb.getMoney() + "两"));
                                                Stall_Logic.checkStallNeedDel(userStall.getRole_id());
                                                flag = false;
                                                RequestProcess.sendMsgBox(rps, "您成功以" + stb.getMoney() + "两的总价购得" + stb.getCount() + "个" + stb.getThing_name());
                                                Stall_Logic.add_cj_log(userStall.getRole_id(), ses.getRoleid(), stb.getType(), stb.getThing_id(), stb.getMoney(), stb.getCount(), User.getRoleName(ses.getSid()), stb.getThing_name());
                                                if (SanGuoUtil.has_SEND_FEED) {
                                                    long skyid2 = 0L;
                                                    try {
                                                        skyid2 = Long.parseLong(RoleDAO.getMerchantUserByRoleid(userStall.getRole_id()));
                                                    }
                                                    catch (Exception e2) {
                                                        e2.printStackTrace();
                                                    }
                                                    SkyFEED_Logic.addUserFeed(skyid2, 4, "${fromSkyid}在${appName}" + SanGuoUtil.getSubarea_Name() + "的摊位成功售出了" + stb.getCount() + "个" + stb.getThing_name() + "共赚得" + stb.getMoney() + "两");
                                                }
                                                // monitorexit(intern2)
                                                // monitorexit(Stall_Logic.sync11)
                                                return 2;
                                            }
                                        }
                                        else {
                                            flag = false;
                                            RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试");
                                        }
                                    }
                                    else {
                                        flag = false;
                                        RequestProcess.sendMsgBox(rps, "您的银两不足,无法购买此商品.");
                                    }
                                    // monitorexit(intern2)
                                    break Label_2007;
                                }
                                finally {}
                            }
                            flag = false;
                            RequestProcess.sendMsgBox(rps, "您输入价格与实际价格不符,请重新输入.");
                        }
                        else {
                            flag = false;
                            RequestProcess.sendMsgBox(rps, "商品已被他人购买.");
                        }
                    }
                    else if (userStall.getType() == 1 && type == 3 && pos >= 0 && pos < userStall.getThings().length) {
                        final StallThingBean stb = userStall.getThings()[pos];
                        final int sWeight = stb.getWeight() / stb.getCount();
                        final int cWeight = sWeight * num;
                        if (stb != null && stb.getThing_id() > 0 && stb.getThing_id() == thing_id && stb.getSingleMoney() == single_money) {
                            if (num <= stb.getCount() && num > 0) {
                                if (cWeight <= TempLogic.getUserSpace(ses.getSid())) {
                                    if (TempLogic.getUserMoney(ses.getRoleid()) >= stb.getSingleMoney() * num) {
                                        r = TempLogic.userAddMoney(ses.getRoleid(), -stb.getSingleMoney() * num, 65, stb.getThing_id(), num);
                                        if (r == 1) {
                                            TempLogic.userAddMoney(userStall.getRole_id(), stb.getSingleMoney() * num, 66, stb.getThing_id(), num);
                                            if (num == stb.getCount()) {
                                                r = Stall_Logic.delStallThingsForSell(userStall.getRole_id(), pos);
                                            }
                                            else {
                                                r = Stall_Logic.descStallThingsForSell(userStall.getRole_id(), pos, num, cWeight);
                                            }
                                            stb.setCount(num);
                                            Stall_Logic.add_user_things_for_buy(ses.getRoleid(), stb);
                                            ChatLogic.addPrivateChat(1000, "系统", userStall.getRole_id(), "", Util.filterString("您摊位的" + num + "个" + stb.getThing_name() + "成功售出,共赚得" + stb.getSingleMoney() * num + "两"));
                                            Stall_Logic.checkStallNeedDel(userStall.getRole_id());
                                            flag = false;
                                            RequestProcess.sendMsgBox(rps, "您成功以" + stb.getSingleMoney() + "两的单价购得" + num + "个" + stb.getThing_name() + ",共计" + stb.getSingleMoney() * num + "两");
                                            Stall_Logic.add_cj_log(userStall.getRole_id(), ses.getRoleid(), stb.getType(), stb.getThing_id(), stb.getSingleMoney() * num, num, User.getRoleName(ses.getSid()), stb.getThing_name());
                                            if (SanGuoUtil.has_SEND_FEED) {
                                                long skyid = 0L;
                                                try {
                                                    skyid = Long.parseLong(RoleDAO.getMerchantUserByRoleid(userStall.getRole_id()));
                                                }
                                                catch (Exception e) {
                                                    e.printStackTrace();
                                                }
                                                SkyFEED_Logic.addUserFeed(skyid, 4, "${fromSkyid}在${appName}" + SanGuoUtil.getSubarea_Name() + "的摊位成功售出了" + num + "个" + stb.getThing_name() + "共赚得" + stb.getSingleMoney() * num + "两");
                                            }
                                            // monitorexit(Stall_Logic.sync11)
                                            return 2;
                                        }
                                    }
                                    else {
                                        flag = false;
                                        RequestProcess.sendMsgBox(rps, "您的银两不足,无法购买此商品.");
                                    }
                                }
                                else {
                                    flag = false;
                                    RequestProcess.sendMsgBox(rps, "您的负重不足,请清理身上物品后再购买此商品.");
                                }
                            }
                            else {
                                flag = false;
                                RequestProcess.sendMsgBox(rps, "您输入数量与实际数量不符,请重新输入.");
                            }
                        }
                        else {
                            flag = false;
                            RequestProcess.sendMsgBox(rps, "商品已被他人购买.");
                        }
                    }
                    else {
                        flag = false;
                        RequestProcess.sendMsgBox(rps, "商品已被他人购买.");
                    }
                }
            }
            if (r == 1) {
                gpPack.setRtn_act_id(1264);
            }
            else {
                gpPack.setRtn_act_id(1032);
                gpPack.setRtn_p1(stall_id);
            }
            if (flag) {
                rps.bufHT.put(600, gpPack);
            }
        }
        // monitorexit(Stall_Logic.sync11)
        return 1;
    }
    
    public static void send_favorite_stall(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final int iCnt = 0;
        final int act = req.getP1();
        final int stall_id = req.getP2();
        if (1 == act) {
            Stall_Logic.deleteFavoriteStall(ses.getRoleid(), stall_id);
            RequestProcess.sendMsgBox(rps, "删除收藏摊位成功");
        }
        req.setP1(0);
        req.setP2(0);
        req.setP3(0);
        req.setP4(3);
        req.setP5(0);
        send_stall_index(req, rps, ses);
    }
}
