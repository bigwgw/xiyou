 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.Constant;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.CortegeCimelia;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.MailBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.NPCBean;
 import com.game.xiyou.bean.NpcSort;
 import com.game.xiyou.bean.Role;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.TalentBean;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.bean.VipRoleInfo;
 import com.game.xiyou.db.BankDAO;
 import com.game.xiyou.fight.SkillEffect;
 import com.game.xiyou.logic.ArmingLogic;
 import com.game.xiyou.logic.CortegeArmingLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.Formulary;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.HouseLogic;
 import com.game.xiyou.logic.LockLogic;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.PayYHJ_Logic;
 import com.game.xiyou.logic.PubLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.SkillLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.TransformLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.VipLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_List_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.ReqListBean;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.game.xiyou.sky_module.pack.Special_Other_User_Info;
 import java.io.PrintStream;
 import java.math.BigDecimal;
 import java.text.DecimalFormat;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.HashMap;
 import java.util.List;
 import java.util.Map;
public class RequestAdjutant
{
    private static final int CORTEGE_ARMING_ACT_TYPE_SHOW = 0;
    private static final int CORTEGE_ARMING_ACT_TYPE_ADD = 1;
    private static final int CORTEGE_ARMING_ACT_TYPE_REMOVE = 2;
    private static byte[] synArming;
    
    static {
        RequestAdjutant.synArming = new byte[1];
    }
    
    public static int send_user_cortege(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
        final GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int cid = req.getP1();
        final int act = req.getP2();
        boolean flag = true;
        gpPack.setPage_id(1100);
        gpPack.setPage_type(2);
        gpPack.setTitle("仙宠");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (act != 0 && cid > 0) {
            if (act == 1) {
                CortegeLogic.preCortegePos(cid, ses.getRoleid());
            }
            else if (act == 2) {
                CortegeLogic.nextCortegePos(cid, ses.getRoleid());
            }
            else if (act == 3) {
                if (!User.isFight(ses.getSid())) {
                    CortegeLogic.setCortegeRest(cid, ses.getRoleid());
                }
                else {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "你正在战斗中不能操作仙宠");
                }
            }
            else if (act == 4) {
                if (!User.isFight(ses.getSid())) {
                    final CortegeBean cortegeBean = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
                    int state = 0;
                    if ((state = CortegeLogic.setCortegeFight(cid, ses.getSid())) != 0) {
                        flag = false;
                        String str = "";
                        if (state == 1) {
                            str = "您没有该仙宠";
                        }
                        else if (state == 2) {
                            final VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
                            if (vip != null) {
                                if (vip.getLevel() < 1) {
                                    str = "高于自己10级的仙宠不能出战,如果您成为vip1,可设置30级以内的仙宠参战";
                                }
                                else if (vip.getLevel() < 4) {
                                    str = "高于自己10级的仙宠不能出战,如果您成为vip4,可设置40级以内的仙宠参战";
                                }
                            }
                            else if (cortegeBean.getLvl() <= 40) {
                                str = "高于自己10级的仙宠不能出战,如果您成为vip1,可设置30级以内的仙宠参战";
                            }
                            else {
                                str = "高于自己10级的仙宠不能出战";
                            }
                        }
                        else if (state == 3) {
                            str = "转职后的仙宠只能转职主将才能使用";
                        }
                        else if (state == 4) {
                            str = "包括主将在内只允许2名仙族出战";
                        }
                        else if (state == 5) {
                            str = "请重新登录后再操作";
                        }
                        else if (state == 6) {
                            str = "您的队伍中已经有" + cortegeBean.getName() + "参战";
                        }
                        else if (state == 7) {
                            str = "您还没有二转,不能带二转过的副将参战";
                        }
                        else {
                            final VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
                            if (vip != null) {
                                if (User.getLvl(ses.getSid()) < 20 && ses.isSetcorfight() && vip.getLevel() < 2) {
                                    str = "成为vip2可同时设置2个仙宠参战,不需要升级到20才能设置2个仙宠参战";
                                    ses.setSetcorfight(false);
                                }
                                else if (User.getLvl(ses.getSid()) < 40 && ses.isSetcorfight() && vip.getLevel() < 3) {
                                    str = "成为vip可同时设置3个仙宠参战,不需要升级到40级才能设置3个仙宠参战";
                                    ses.setSetcorfight(false);
                                }
                            }
                            else if (User.getLvl(ses.getSid()) < 40 && ses.isSetcorfight()) {
                                str = "成为vip可设置2-3个仙宠参战,不需要升级到20或40级才能设置2-3个仙宠参战";
                                ses.setSetcorfight(false);
                            }
                        }
                        RequestProcess.sendMsgBox(rps, str);
                    }
                    else if (cortegeBean != null && cortegeBean.getZcd() < 70) {
                        flag = false;
                        final VipRoleInfo vip2 = VipLogic.getUserVipInfo(ses.getRoleid());
                        String str2 = "您的仙宠忠诚度太低,他有可能拒绝为您出战!";
                        if (vip2 != null) {
                            if (User.getLvl(ses.getSid()) < 20 && ses.isSetcorfight() && vip2.getLevel() < 2) {
                                str2 = "您的仙宠忠诚度太低,他有可能拒绝为您出战!成为vip2可同时设置2个仙宠参战,不需要升级到20才能设置2个仙宠参战";
                                ses.setSetcorfight(false);
                            }
                            else if (User.getLvl(ses.getSid()) < 40 && ses.isSetcorfight() && vip2.getLevel() < 3) {
                                str2 = "您的仙宠忠诚度太低,他有可能拒绝为您出战!成为vip可同时设置3个仙宠参战,不需要升级到40级才能设置3个仙宠参战";
                                ses.setSetcorfight(false);
                            }
                        }
                        else if (User.getLvl(ses.getSid()) < 40 && ses.isSetcorfight()) {
                            str2 = "您的仙宠忠诚度太低,他有可能拒绝为您出战!成为vip可设置2-3个仙宠参战,不需要升级到20或40级才能设置2-3个仙宠参战";
                            ses.setSetcorfight(false);
                        }
                        RequestProcess.sendMsgBox(rps, str2);
                        req.setP1(0);
                        req.setP2(0);
                        return 2;
                    }
                }
                else {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "你正在战斗中不能操作仙宠");
                }
            }
        }
        gpPack.list = RequestTab.my_cortege_list(req, rps, ses);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        final SiteBean site = User.getUserCurSite(ses.getSid());
        RequestProcess.process_SEND_MAP_CORTEGE(req, rps, ses, site);
        return 1;
    }
    
    public static int send_user_cortege1(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int cid = req.getP1();
        final int act = req.getP2();
        boolean flag = true;
        gpPack.setPage_id(2072);
        gpPack.setPage_type(2);
        gpPack.setTitle("仙宠");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (act != 0 && cid > 0) {
            if (act == 1) {
                CortegeLogic.preCortegePos(cid, ses.getRoleid());
            }
            else if (act == 2) {
                CortegeLogic.nextCortegePos(cid, ses.getRoleid());
            }
            else if (act == 3) {
                if (!User.isFight(ses.getSid())) {
                    CortegeLogic.setCortegeRest(cid, ses.getRoleid());
                }
                else {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "你正在战斗中不能操作仙宠");
                }
            }
            else if (act == 4) {
                if (!User.isFight(ses.getSid())) {
                    final CortegeBean cortegeBean = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
                    int state = 0;
                    if ((state = CortegeLogic.setCortegeFight(cid, ses.getSid())) != 0) {
                        flag = false;
                        String str = "";
                        if (state == 1) {
                            str = "您没有该仙宠";
                        }
                        else if (state == 2) {
                            str = "高于自己10级的仙宠不能出战";
                        }
                        else if (state == 3) {
                            str = "转职后的仙宠只能转职主将才能使用";
                        }
                        else if (state == 4) {
                            str = "包括主将在内只允许2名仙族出战";
                        }
                        else if (state == 5) {
                            str = "请重新登录后再操作";
                        }
                        else if (state == 6) {
                            str = "您的队伍中已经有" + cortegeBean.getName() + "参战";
                        }
                        RequestProcess.sendMsgBox(rps, str);
                    }
                    else if (cortegeBean != null && cortegeBean.getZcd() < 70) {
                        flag = false;
                        RequestProcess.sendMsgBox(rps, "您的仙宠忠诚度太低,他有可能拒绝为您出战!");
                        req.setP1(0);
                        req.setP2(0);
                        return 2;
                    }
                }
                else {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "你正在战斗中不能操作仙宠");
                }
            }
        }
        final ArrayList<CortegeBean> list = (ArrayList<CortegeBean>)CortegeLogic.getPlayerAllCortege(ses.getRoleid());
        if (list.size() > 0) {
            int i = 0;
            for (final CortegeBean bean : list) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setContent("(" + bean.getLvl() + "级)" + bean.getName());
                gpibean.setAct_id(1009);
                gpibean.setP1(bean.getId());
                gpibean.setIs_NewLine(1);
                if (bean.getPos() > 0) {
                    gpibean.setType(76);
                }
                else if (User.getTransformTimes(bean.getRoletype()) == 0 || User.getTransformTimes(User.getRoleType(ses.getSid())) > 0) {
                    gpibean.setType(78);
                }
                else {
                    gpibean.setType(76);
                }
                gpPack.list.add(gpibean);
                ++i;
                if (bean.getPos() > 0) {
                    if (i > 1) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(73);
                        gpibean.setContent("↑");
                        gpibean.setAct_id(2072);
                        gpibean.setP1(bean.getId());
                        gpibean.setP2(1);
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                    if (i < CortegeLogic.getPlayerFightCortege(ses.getRoleid()).size()) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(73);
                        gpibean.setContent("↓");
                        gpibean.setAct_id(2072);
                        gpibean.setP1(bean.getId());
                        gpibean.setP2(2);
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("    ");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(62);
                    gpibean.setContent("休");
                    gpibean.setAct_id(2072);
                    gpibean.setP1(bean.getId());
                    gpibean.setP2(3);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
                else if (User.getTransformTimes(bean.getRoletype()) == 0 || User.getTransformTimes(User.getRoleType(ses.getSid())) > 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("    ");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(62);
                    gpibean.setContent("战");
                    gpibean.setAct_id(2072);
                    gpibean.setP1(bean.getId());
                    gpibean.setP2(4);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("    ");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("(休)");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
        }
        else {
            flag = false;
            RequestProcess.sendMsgBox(rps, "你没有仙宠随行");
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_chat_cortegeinfo(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final Special_Other_User_Info pack = new Special_Other_User_Info();
        final int cid = req.getP1();
        boolean flag = true;
        final MailBean mailbean = (MailBean)ses.getAttribute("mailinfo");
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
            } else if (cortege.getSort() == 2) {
                pack.setR(182);
                pack.setG(7);
                pack.setB(193);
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
            String zz_tmp = "";
            if (User.getTransformTimes(cortege.getRoletype()) > 0) {
                zz_tmp = "(转)";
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
            float czl = cortege.getCzl();
            double doubleCzl = Double.parseDouble(Float.toString(czl));
            content.setContent("成长率:" + String.format("%.2f", doubleCzl));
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
            String ss = "";
            final Arming_Bean ab = CortegeLogic.cortegeeffect(cid);
            final int[] a = new int[10];
            if (cortege != null) {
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
                    for (int l = 1; l < a.length; ++l) {
                        if (a[index1] < a[l]) {
                            index1 = l;
                        }
                    }
                    if (a[index1] != 0) {
                        ss = String.valueOf(effect[index1]) + a[index1];
                    }
                    a[index1] = 0;
                    int index2 = 0;
                    for (int m = 1; m < a.length; ++m) {
                        if (a[index2] < a[m]) {
                            index2 = m;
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
                    content = new ReqListBean();
                    content.setType(0);
                    content.setContent("抗性:" + ss);
                    conlist.add(content);
                }
            }
            pack.setConlist(conlist);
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
    
    public static int send_mycortegeinfo(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        Special_Other_User_Info pack = new Special_Other_User_Info();
        final int cid = req.getP1();
        final int act = req.getP2();
        final int js = req.getP3();
        final int backtype = req.getP4();
        final int accept_flag = req.getP5();
        pack.setRtn_act(backtype);
        boolean flag = true;
        final boolean show_mes = false;
        String message = "";
        if (act != 0 && cid > 0) {
            if (!User.isFight(ses.getSid())) {
                if (act == 3) {
                    CortegeLogic.setCortegeRest(cid, ses.getRoleid());
                }
                else if (act == 4) {
                    final CortegeBean cortegeBean = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
                    int state = 0;
                    if ((state = CortegeLogic.setCortegeFight(cid, ses.getSid())) != 0) {
                        flag = false;
                        String str = "";
                        if (state == 1) {
                            str = "您没有该仙宠";
                        }
                        else if (state == 2) {
                            final VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
                            if (vip != null) {
                                if (vip.getLevel() < 1) {
                                    str = "高于自己10级的仙宠不能出战,如果您成为vip1,可设置30级以内的仙宠参战";
                                }
                                else if (vip.getLevel() < 4) {
                                    str = "高于自己10级的仙宠不能出战,如果您成为vip4,可设置40级以内的仙宠参战";
                                }
                                else if (vip.getLevel() < 6) {
                                    str = "高于自己10级的仙宠不能出战,如果您成为vip6,可设置50级以内的仙宠参战";
                                }
                                else if (vip.getLevel() < 7) {
                                    str = "高于自己10级的仙宠不能出战,如果您成为vip7,可设置60级以内的仙宠参战";
                                }
                                else if (vip.getLevel() < 8) {
                                    str = "高于自己10级的仙宠不能出战,如果您成为vip8,可设置70级以内的仙宠参战";
                                }
                            }
                            else if (cortegeBean.getLvl() <= 40) {
                                str = "高于自己10级的仙宠不能出战,如果您成为vip1,可设置30级以内的仙宠参战";
                            }
                            else {
                                str = "高于自己10级的仙宠不能出战";
                            }
                        }
                        else if (state == 3) {
                            str = "转职后的仙宠只能转职主将才能使用";
                        }
                        else if (state == 4) {
                            str = "包括主将在内只允许2名仙族出战";
                        }
                        else if (state == 5) {
                            str = "请重新登录后再操作";
                        }
                        else if (state == 6) {
                            str = "您的队伍中已经有" + cortegeBean.getName() + "参战";
                        }
                        else {
                            final VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
                            if (vip != null) {
                                if (User.getLvl(ses.getSid()) < 20 && ses.isSetcorfight() && vip.getLevel() < 2) {
                                    str = "成为vip2可同时设置2个仙宠参战,不需要升级到20才能设置2个仙宠参战";
                                    ses.setSetcorfight(false);
                                }
                                else if (User.getLvl(ses.getSid()) < 40 && ses.isSetcorfight() && vip.getLevel() < 3) {
                                    str = "成为vip可同时设置3个仙宠参战,不需要升级到40级才能设置3个仙宠参战";
                                    ses.setSetcorfight(false);
                                }
                            }
                            else if (User.getLvl(ses.getSid()) < 40 && ses.isSetcorfight()) {
                                str = "成为vip可设置2-3个仙宠参战,不需要升级到20或40级才能设置2-3个仙宠参战";
                                ses.setSetcorfight(false);
                            }
                        }
                        RequestProcess.sendMsgBox(rps, str);
                    }
                    else if (cortegeBean != null && cortegeBean.getZcd() < 70) {
                        flag = false;
                        final VipRoleInfo vip2 = VipLogic.getUserVipInfo(ses.getRoleid());
                        String str2 = "您的仙宠忠诚度太低,他有可能拒绝为您出战!";
                        if (vip2 != null) {
                            if (User.getLvl(ses.getSid()) < 20 && ses.isSetcorfight() && vip2.getLevel() < 2) {
                                str2 = "您的仙宠忠诚度太低,他有可能拒绝为您出战!成为vip2可同时设置2个仙宠参战,不需要升级到20才能设置2个仙宠参战";
                                ses.setSetcorfight(false);
                            }
                            else if (User.getLvl(ses.getSid()) < 40 && ses.isSetcorfight() && vip2.getLevel() < 3) {
                                str2 = "您的仙宠忠诚度太低,他有可能拒绝为您出战!成为vip可同时设置3个仙宠参战,不需要升级到40级才能设置3个仙宠参战";
                                ses.setSetcorfight(false);
                            }
                        }
                        else if (User.getLvl(ses.getSid()) < 40 && ses.isSetcorfight()) {
                            str2 = "您的仙宠忠诚度太低,他有可能拒绝为您出战!成为vip可设置2-3个仙宠参战,不需要升级到20或40级才能设置2-3个仙宠参战";
                            ses.setSetcorfight(false);
                        }
                        RequestProcess.sendMsgBox(rps, str2);
                        req.setP1(cid);
                        req.setP2(0);
                        return 2;
                    }
                }
            }
            else {
                message = "你正在战斗中不能操作仙宠.";
            }
        }
        if (message.length() > 0) {
            flag = false;
            RequestProcess.sendMsgBox(rps, message);
            if (show_mes) {
                return 2;
            }
        }
        CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
        if (cortege == null) {
            final SiteBean site = User.getUserCurSite(req.getSid());
            RequestProcess.send_to_site(req, rps, ses, site);
            return 1;
        }
        final int r = 0;
        if (js == 2) {
            final String tmp = PubLogic.calcLoyaltyIncrement(ses.getRoleid(), cid);
            if (tmp == null) {
                RequestProcess.sendMsgBox(rps, "不需要奖赏");
            }
            else if (accept_flag == 0) {
                RequestProcess.sendMsgBox_Sel_Type3(rps, tmp, "奖赏", 1009, req.getP1(), req.getP2(), req.getP3(), req.getP4(), 1, "取消", 1009, req.getP1(), req.getP2(), 0, req.getP4(), 0);
            }
            else {
                if (SanGuoUtil.MONEY_CONTROL && BankDAO.getUserTodayUseSilver(ses.getRoleid()) > Constant.getsilverlimit(ses.getRoleid())) {
                    RequestProcess.sendMsgBox(rps, "您今天的银两操作量已达到上限,无法再进行该操作.");
                    return 1;
                }
                PubLogic.do_js(ses.getRoleid(), cid);
                cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
                String str2 = "";
                if (cortege.getZcd() >= 100) {
                    str2 = "您的仙宠忠诚度已满";
                }
                else {
                    str2 = "您的银两不足奖励到100点忠诚，已奖励到" + cortege.getZcd() + "点忠诚度";
                }
                RequestProcess.sendMsgBox(rps, str2);
            }
        }
        if (cortege != null) {
            pack = new Special_Other_User_Info();
            pack.setIscortege(1);
            pack.setModeid(cortege.getResourceid());
            pack.setPage("仙宠信息");
            pack.setRoleid(cortege.getId());
            pack.setName(cortege.getName());
            pack.setLvl(cortege.getLvl());
            pack.setRoletype(cortege.getRoletype());
            pack.setTitle(NPCLogic.getNpcSort(cortege.getSort()).getName());
            pack.setRtn_act(backtype);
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
            } else if (cortege.getSort() == 2) {
                pack.setR(182);
                pack.setG(7);
                pack.setB(193);
              }
            ReqListBean content = new ReqListBean();
            final ArrayList<ReqListBean> actionlist = new ArrayList<ReqListBean>();
            final ArrayList<ReqListBean> conlist = new ArrayList<ReqListBean>();
            final int lost_time = cortege.get_lost_time();
            String zz_tmp = "";
            if (User.getTransformTimes(cortege.getRoletype()) > 0) {
                zz_tmp = "(转)";
            }
            content = new ReqListBean();
            content.setType(0);
            content.setContent("属性点:" + cortege.getAttpoint());
            if (cortege.getAttpoint() == 0) {
                content.setAct_name("查看");
                content.setAct_id(720);
                content.setP1(cortege.getId());
                conlist.add(content);
            }
            else {
                content.setAct_name("分配");
                content.setAct_id(720);
                content.setP1(cortege.getId());
                conlist.add(content);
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
                    if (cortege.getSort() == 5) {
                        SkillLogic.getSkillUseMaxCount(bean, cortege.getLvl());
                    }
                    if (bean.getEffecttype() == SkillEffect.EFFECTTYPE_HUAJING) {
                        content.setContent("技能" + ++i + ":(化境" + bean.getGrade() + ")" + bean.getName());
                    }
                    else {
                        content.setContent("技能" + ++i + ":(" + bean.getGrade() + "级)" + bean.getName());
                    }
                    content.setAct_name("查看");
                    content.setAct_id(1106);
                    content.setP1(cid);
                    content.setP2(bean.getSkillid());
                    conlist.add(content);
                    MyGoodsBean mgb = null;
                    int gid = 0;
                    if (bean.getGrade() == 1) {
                        mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 131);
                        gid = 131;
                    }
                    if (bean.getGrade() == 2) {
                        mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 132);
                        gid = 132;
                    }
                    if (bean.getGrade() == 3) {
                        mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 133);
                        gid = 133;
                    }
                    if (bean.getGrade() == 4) {
                        mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 134);
                        gid = 134;
                    }
                    if (bean.getGrade() >= 5 || bean.getEffecttype() == 1) {
                        mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 135);
                        gid = 135;
                    }
                    if (mgb == null) {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("熟练度:" + bean.getUseCount());
                        content.setAct_name("提高熟练度");
                        content.setAct_id(1103);
                        content.setP1(gid);
                        content.setP2(1);
                        content.setP3(6);
                        content.setP4(cid);
                        conlist.add(content);
                    }
                    else {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("熟练度:" + bean.getUseCount());
                        content.setAct_name("提高熟练度");
                        content.setAct_id(2009);
                        content.setP1(gid);
                        content.setP2(cid);
                        content.setP3(bean.getSkillid());
                        content.setP4(9);
                        conlist.add(content);
                    }
                }
            }
            else {
                content = new ReqListBean();
                content.setType(0);
                content.setContent("技能:无");
                conlist.add(content);
            }
            if (cortege.getLvl() == User.getFJLvlLimit(cortege.getRoletype()) && cortege.getState() != 2) {
                if (SanGuoUtil.hasZhuan && User.getRoleType(ses.getSid()) > 10 && cortege.getRoletype() < 10) {
                    content = new ReqListBean();
                    content.setType(0);
                    content.setContent("升级:转职");
                    content.setAct_name("转职");
                    content.setAct_id(1101);
                    content.setP1(cid);
                    conlist.add(content);
                }
                else if (SanGuoUtil.CAN_ZZ_ROLE && User.getRoleType(ses.getSid()) > 100 && cortege.getRoletype() < 100) {
                    content = new ReqListBean();
                    content.setType(0);
                    content.setContent("升级:转职");
                    content.setAct_name("转职");
                    content.setAct_id(1101);
                    content.setP1(cid);
                    conlist.add(content);
                }
                else {
                    content = new ReqListBean();
                    content.setType(0);
                    content.setContent("级别上限");
                    conlist.add(content);
                }
            }
            else {
                content = new ReqListBean();
                content.setType(0);
                content.setContent("还需" + (SanGuoLogic.getNextLvlNeedExpCount(cortege.getLvl()) - cortege.getExp()) + "经验");
                if (cortege.getLvl() < 50 && cortege.getState() != 2) {
                    int gid2 = 0;
                    if (cortege.getLvl() < 41) {
                        gid2 = 147;
                    }
                    else {
                        gid2 = 148;
                    }
                    MyGoodsBean mgb2 = null;
                    mgb2 = Goods_Logic.getMyGoods(ses.getRoleid(), gid2);
                    if (mgb2 != null) {
                        content.setAct_name("迅速升级");
                        content.setAct_id(2029);
                        content.setP1(gid2);
                        content.setP2(1);
                        content.setP3(cid);
                    }
                    else {
                        content.setAct_name("迅速升级");
                        content.setAct_id(1103);
                        content.setP1(gid2);
                        content.setP2(1);
                        content.setP3(5);
                        content.setP4(cid);
                    }
                }
                conlist.add(content);
            }
            content = new ReqListBean();
            content.setType(0);
            content.setContent("默契度:" + cortege.getMqd());
            if (cortege.getMqd() < 200000) {
                content.setAct_name("宴请");
                content.setAct_id(1104);
                content.setP1(cortege.getId());
            }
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
            for (int j = 0; j < count; ++j) {
                final ArrayList<CortegeCimelia> list = (ArrayList<CortegeCimelia>)CortegeLogic.getCortegeBooks(cid, 0);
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
                        content.setAct_id(1107);
                        content.setP1(cid);
                        content.setP2(bean2.getLoc_id());
                        conlist.add(content);
                    }
                }
                else {
                    final Arming_Bean arming = CortegeArmingLogic.getCortegeArmingByLocID(cid, j + 1);
                    if (arming != null) {
                        if (arming.getLoc_id() > 3) {
                            System.out.println("CORTEGE ARMING DEBUG:RequestAdjutant.send_mycortegeinfo:invalid arming loc id.");
                        }
                        else {
                            content = new ReqListBean();
                            content.setType(0);
                            content.setContent("宝物:" + arming.getName());
                            content.setAct_name("查看");
                            content.setAct_id(4483);
                            content.setP1(0);
                            content.setP2(cid);
                            content.setP3(arming.getId());
                            content.setP5(1009);
                            conlist.add(content);
                        }
                    }
                    else {
                        content = new ReqListBean();
                        content.setType(0);
                        content.setContent("宝物:无");
                        content.setAct_name("装备");
                        content.setAct_id(1108);
                        content.setP1(0);
                        content.setP2(cid);
                        content.setP3(j + 1);
                        conlist.add(content);
                    }
                }
            }
            pack.setConlist(conlist);
            ReqListBean action = new ReqListBean();
            if (CortegeLogic.isCortegeFight(cortege.getId(), ses.getRoleid()) && cortege.getState() != 2) {
                action = new ReqListBean();
                action.setName("设置休息");
                action.setAct_id(1009);
                action.setP1(cid);
                action.setP2(3);
                actionlist.add(action);
            }
            else if ((User.getTransformTimes(cortege.getRoletype()) == 0 || User.getTransformTimes(User.getRoleType(ses.getSid())) > 0) && cortege.getState() != 2) {
                action = new ReqListBean();
                action.setName("设置参战");
                action.setAct_id(1009);
                action.setP1(cid);
                action.setP2(4);
                actionlist.add(action);
            }
            action = new ReqListBean();
            action.setName("战斗能力");
            action.setAct_id(1109);
            action.setP1(cortege.getId());
            actionlist.add(action);
            if (cortege.getState() != 5) {
                action = new ReqListBean();
                action.setName("初值培养");
                action.setAct_id(1110);
                action.setP1(cortege.getId());
                actionlist.add(action);
            }
            action = new ReqListBean();
            action.setName("仙宠生平");
            action.setAct_id(1111);
            action.setP1(cortege.getId());
            actionlist.add(action);
            if (cortege.getState() != 5 && cortege.getState() != 2) {
                action = new ReqListBean();
                action.setName("解雇仙宠");
                action.setAct_id(1112);
                action.setP1(cortege.getId());
                actionlist.add(action);
            }
            if (cortege.getSort() == 3||cortege.getSort() == 2) {
                action = new ReqListBean();
                action.setName("变身天赋");
                action.setAct_id(8600);
                action.setP1(cortege.getId());
                action.setP4(req.getAct_id());
                actionlist.add(action);
            }
            action = new ReqListBean();
            action.setName("其它仙宠");
            action.setAct_id(1100);
            actionlist.add(action);
            action = new ReqListBean();
            action.setName("忠诚" + cortege.getZcd());
            action.setAct_id(1009);
            action.setP1(cortege.getId());
            action.setP3(2);
            actionlist.add(action);
            pack.setActionlist(actionlist);
            if (backtype == 1) {
                pack.setRtn_act(1396);
            }
            else if (backtype == 10) {
                pack.setRtn_act(1398);
            }
            else if (backtype == 2) {
                pack.setRtn_act(1397);
            }
            else if (backtype == 3) {
                pack.setRtn_act(1419);
                pack.setP1(cid);
            }
            else if (backtype == 4) {
                pack.setRtn_act(1420);
                pack.setP1(cid);
            }
            else if (backtype == 5) {
                pack.setRtn_act(1485);
            }
            else if (backtype == 6) {
                pack.setRtn_act(1486);
            }
            else if (backtype != 7) {
                if (backtype == 8) {
                    pack.setRtn_act(1399);
                }
                else if (backtype == 9) {
                    pack.setRtn_act(1191);
                }
                else if (backtype == 13) {
                    pack.setRtn_act(1480);
                    pack.setP1(1);
                }
                else if (backtype == 14) {
                    pack.setRtn_act(1480);
                    pack.setP1(2);
                }
                else if (backtype == 15) {
                    pack.setRtn_act(1055);
                    pack.setP1(4);
                }
                else {
                    pack.setRtn_act(1100);
                }
            }
        }
        if (flag) {
            rps.bufHT.put(780, pack);
        }
        return 1;
    }
    
    public static int send_use_jnbook_do(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final int gid = req.getP1();
        final int cid = req.getP2();
        final int skillid = req.getP3();
        final int qr = req.getP4();
        final int backtype = req.getP5();
        int count = 0;
        try {
            count = Integer.parseInt(req.getP_str1().trim());
        }
        catch (Exception ex) {}
        if (count <= 0 || count > 10) {
            RequestProcess.sendMsgBox(rps, "输入错误,请重新输入");
            return 1;
        }
        final MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
        if (mgb != null && count > mgb.getNum()) {
            RequestProcess.sendMsgBox(rps, "数量不足,请重新输入");
            return 1;
        }
        UserSkill skillbean = null;
        int book_lvl = 1;
        int r = 0;
        if (mgb != null) {
            if (cid == -9) {
                skillbean = SkillLogic.getUserSkillBySkillid(ses.getRoleid(), skillid);
            }
            else {
                skillbean = SkillLogic.getCortegeSkillBySkillid(cid, skillid);
            }
            final CortegeBean cb = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
            book_lvl = mgb.getId() - 131 + 1;
            if (qr == 9 && mgb != null && skillbean != null && (skillbean.getEffecttype() == 0 || book_lvl == 5) && gid >= 131 && gid <= 135 && (cid == -9 || cb != null) && (book_lvl == skillbean.getGrade() || (skillbean.getEffecttype() == 1 && book_lvl == 5))) {
                r = HouseLogic.do_use_JNBook(ses.getSid(), ses.getRoleid(), gid, cid, skillid, count);
            }
        }
        if (mgb != null && skillbean != null && (skillbean.getEffecttype() == 0 || book_lvl == 5) && gid >= 131 && gid <= 135) {
            if (qr == 9) {
                switch (r) {
                    case -7: {
                        RequestProcess.sendMsgBox(rps, "您所选的技能当前熟练度已满,不需要使用" + mgb.getName());
                        break;
                    }
                    case -9: {
                        RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
                        break;
                    }
                    default: {
                        if (r <= 0) {
                            break;
                        }
                        if (skillbean.getEffecttype() == 1) {
                            if (cid == -9) {
                                RequestProcess.sendMsgBox(rps, "您的化境技能" + skillbean.getName() + "已提高" + r + "熟练度，现熟练度为" + (skillbean.getUseCount() + r));
                                break;
                            }
                            RequestProcess.sendMsgBox(rps, "化境技能" + skillbean.getName() + "已提高" + r + "熟练度，现熟练度为" + (skillbean.getUseCount() + r));
                            break;
                        }
                        else {
                            if (cid == -9) {
                                RequestProcess.sendMsgBox(rps, "您的" + skillbean.getGrade() + "级技能" + skillbean.getName() + "已提高" + r + "熟练度，现熟练度为" + (skillbean.getUseCount() + r));
                                break;
                            }
                            RequestProcess.sendMsgBox(rps, String.valueOf(skillbean.getGrade()) + "级技能" + skillbean.getName() + "已提高" + r + "熟练度，现熟练度为" + (skillbean.getUseCount() + r));
                            break;
                        }
                    }
                }
            }
        }
        else {
            RequestProcess.sendMsgBox(rps, "您没有这个物品");
        }
        if (backtype == 1) {
            req.setP1(skillid);
            req.setP2(0);
            req.setP3(0);
            req.setP4(0);
            req.setP5(0);
            RequestMySkill.send_skill_skillinfo(req, rps, ses);
        }
        else if (backtype == 2) {
            req.setP1(cid);
            req.setP2(skillid);
            req.setP3(0);
            req.setP4(0);
            req.setP5(0);
            send_cortege_skillinfo(req, rps, ses);
        }
        else {
            req.setP1(cid);
            req.setP2(0);
            req.setP3(0);
            req.setP4(0);
            req.setP5(0);
            send_mycortegeinfo(req, rps, ses);
        }
        return 1;
    }
    
    public static int send_cortege_transfer(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int cid = req.getP1();
        final int act = req.getP2();
        final int changetype = req.getP3();
        boolean flag = true;
        gpPack.setPage_id(1101);
        gpPack.setPage_type(1);
        gpPack.setTitle("选择转职职业");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        if (req.getP5() > 0) {
            gpPack.setRtn_act_id(req.getP5());
        }
        else {
            gpPack.setRtn_act_id(1100);
        }
        gpPack.setRtn_p1(cid);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (act == 0) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("请选择转职职业:");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(76);
            gpibean.setContent("神功盖世的金刚");
            gpibean.setAct_id(1101);
            gpibean.setP1(cid);
            gpibean.setP2(1);
            gpibean.setP3(1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(76);
            gpibean.setContent("慧根高强的妖魔");
            gpibean.setAct_id(1101);
            gpibean.setP1(cid);
            gpibean.setP2(1);
            gpibean.setP3(3);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(76);
            gpibean.setContent("运筹帷幄的仙人");
            gpibean.setAct_id(1101);
            gpibean.setP1(cid);
            gpibean.setP2(1);
            gpibean.setP3(2);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        else if (act == 1) {
            flag = false;
            req.setP1(cid);
            req.setP2(0);
            req.setP3(0);
            req.setP4(0);
            RequestProcess.sendMsgBox(rps, TransformLogic.cortegeTransformLogic(ses.getSid(), cid, changetype));
            send_mycortegeinfo(req, rps, ses);
            return 1;
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_treasure_goods_info(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int gid = req.getP1();
        final int type = req.getP2();
        final int backtype = req.getP3();
        final int backstr = req.getP4();
        boolean flag = true;
        gpPack.setPage_id(1103);
        gpPack.setPage_type(1);
        gpPack.setTitle("购买宝物");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(1120);
        gpPack.setRtn_p1(type);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (backtype == 6) {
            gpPack.setRtn_act_id(1009);
            gpPack.setRtn_p1(backstr);
        }
        if (backtype == 5) {
            gpPack.setRtn_act_id(1009);
            gpPack.setRtn_p1(backstr);
        }
        if (backtype == 4) {
            gpPack.setRtn_act_id(2051);
            gpPack.setRtn_p1(backstr);
        }
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("您现有" + TempLogic.getUserGold(ses.getRoleid()) + "金砖");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        final Goods_Bean mgb = Goods_Logic.getGoodsInfo(gid);
        if (mgb != null) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("名称:" + mgb.getName());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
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
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("价格:" + mgb.getPrice() + "金砖");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(53);
            gpibean.setContent("购买");
            gpibean.setAct_id(1121);
            gpibean.setP1(gid);
            gpibean.setP2(backtype);
            gpibean.setP4(backstr);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        else {
            flag = false;
            RequestProcess.sendMsgBox(rps, "系统没有这个物品");
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_yanqingMqd(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int cid = req.getP1();
        final int act = req.getP3();
        boolean flag = true;
        gpPack.setPage_id(1104);
        gpPack.setPage_type(1);
        gpPack.setTitle("宴请仙宠");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(1009);
        gpPack.setRtn_p1(cid);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
        if (cortege != null) {
            if (act != 0 && act == 1) {
                flag = false;
                RequestProcess.sendMsgBox(rps, PubLogic.do_FJyanqingMqd(ses.getRoleid(), cid));
            }
            else {
                int need_gold = PubLogic.yanqing_need_gold;
                if (PubLogic.yqfj_BJ || FunctionSettingLogic.getHDStateFromMaster(120)) {
                    need_gold = PubLogic.yanqing_need_gold / 2;
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("您是否要宴请仙宠提高默契度?每次宴请消耗" + need_gold + "金砖，可增加1000默契度.");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(62);
                gpibean.setContent("确定");
                gpibean.setAct_id(1104);
                gpibean.setP1(cid);
                gpibean.setP3(1);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(62);
                gpibean.setContent("取消");
                gpibean.setAct_id(1009);
                gpibean.setP1(cid);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("当前您仙宠的默契度可以提高的战斗效果为");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("命中率:" + Math.round(0.15f * (cortege.getMqd() / 200000.0f) * 100.0f) + "%(最高15%)");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("暴击率:" + Math.round(0.1f * (cortege.getMqd() / 200000.0f) * 100.0f) + "%(最高10%)");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("反击率:" + Math.round(0.1f * (cortege.getMqd() / 200000.0f) * 100.0f) + "%(最高10%)");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("致命率:" + Math.round(0.05f * (cortege.getMqd() / 200000.0f) * 100.0f) + "%(最高5%)");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("法术暴:" + Math.round(0.15f * (cortege.getMqd() / 200000.0f) * 100.0f) + "%(最高15%)");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("躲避率:" + Math.round(0.1f * (cortege.getMqd() / 200000.0f) * 100.0f) + "%(最高10%)");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(62);
        gpibean.setContent("战斗能力说明");
        gpibean.setAct_id(1113);
        gpibean.setP1(cid);
        gpibean.setP2(3);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("默契度：可以提高仙宠的战斗能力，如仙宠邮寄或交易会损失掉10%默契度.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("默契度的提高：每次战斗可以提高1默契度，仙宠每次升级可以提高100默契度，仙宠死亡一次损失默契度20，宴请每次可以提高1000默契度，默契度的上限是20万.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_equiped(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int cid = req.getP1();
        final int locid = req.getP2();
        int goodsid = req.getP3();
        final boolean flag = true;
        gpPack.setPage_id(1107);
        gpPack.setPage_type(1);
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(1009);
        gpPack.setRtn_p1(cid);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final ArrayList<CortegeCimelia> list = (ArrayList<CortegeCimelia>)CortegeLogic.getCortegeBooks(cid, locid);
        final CortegeCimelia bean = list.get(0);
        final int book_id = bean.getBook_id();
        final int current_chapter = bean.getCurrent_chapter();
        final int limit_chapter = bean.getLimit_chapter();
        final int current_value = bean.getCurrent_value();
        final int limit_value = bean.getLimit_value();
        final Map<String, Object> map = (Map<String, Object>)CortegeLogic.reverseCortegeBookUtil(book_id, limit_chapter);
        final String bookname = (String) map.get("bookname");
        final String effect = (String) map.get("effect");
        final String description = (String) map.get("description");
        goodsid = (int) map.get("goodsid");
        final Goods_Bean mgb = Goods_Logic.getGoodsInfo(goodsid);
        gpPack.setTitle(bookname);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("宝物:" + bookname);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("章节:" + current_chapter + "章/" + limit_chapter + "章");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(62);
        gpibean.setContent("合书");
        gpibean.setAct_id(1114);
        gpibean.setP1(cid);
        gpibean.setP2(locid);
        gpibean.setP3(limit_chapter);
        gpibean.setP4(book_id);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("领悟度:" + current_value + "/" + limit_value);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(62);
        gpibean.setContent("学习");
        gpibean.setAct_id(1115);
        gpibean.setP1(cid);
        gpibean.setP2(locid);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("效果:增加");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(76);
        gpibean.setContent(effect);
        gpibean.setAct_id(1065);
        gpibean.setP2(cid);
        gpibean.setP3(2);
        gpibean.setP4(locid);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent(new StringBuilder().append(current_chapter * 3).toString());
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(62);
        gpibean.setContent("古籍修炼说明");
        gpibean.setAct_id(1067);
        gpibean.setP2(1);
        gpibean.setP3(cid);
        gpibean.setP4(locid);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(62);
        gpibean.setContent("没收");
        gpibean.setAct_id(1116);
        gpibean.setP1(cid);
        gpibean.setP2(locid);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("(可回收书籍但失去修炼效果)");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("介绍:");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(20);
        gpibean.setContent("   " + description);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_upgrade_list(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int cid = req.getP1();
        final int locid = req.getP2();
        final int lc = req.getP3();
        final int bid = req.getP4();
        boolean flag = true;
        gpPack.setPage_id(1114);
        gpPack.setPage_type(1);
        gpPack.setTitle("宝物");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(1107);
        gpPack.setRtn_p1(cid);
        gpPack.setRtn_p2(locid);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final int temp_limit_chapter = lc;
        final int temp_book_id = bid;
        final ArrayList<MyGoodsBean> list = (ArrayList<MyGoodsBean>)CortegeLogic.getBooks(ses.getRoleid(), temp_limit_chapter, temp_book_id);
        final String msg = CortegeLogic.checkupgrade(locid, cid, 1);
        final Map<String, Object> map3 = (Map<String, Object>)CortegeLogic.reverseCortegeBookUtil(temp_book_id, temp_limit_chapter);
        final String tempbookname = (String) map3.get("bookname");
        if (msg != null) {
            flag = false;
            RequestProcess.sendMsgBox(rps, msg);
        }
        else if (list.size() == 0) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "您没有" + tempbookname + "更高级的书籍");
        }
        else {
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
                gpibean.setAct_id(1114);
                gpibean.setP1(cid);
                gpibean.setP2(locid);
                gpibean.setP3(lc);
                gpibean.setP4(bid);
                gpibean.setP5(pageid + 1);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            int i;
            for (int pAGE_COUNT = 80, start = i = pAGE_COUNT * pageid; i < start + pAGE_COUNT && i < list.size(); ++i) {
                final MyGoodsBean bean = list.get(i);
                final Map<String, Integer> map4 = (Map<String, Integer>)CortegeLogic.CortegeBookUtil(bean.getId());
                final int limit_chapter = map4.get("limit_chapter");
                final int book_id = map4.get("book_id");
                final Map<String, Object> map5 = (Map<String, Object>)CortegeLogic.reverseCortegeBookUtil(book_id, limit_chapter);
                final String bookname = (String) map5.get("bookname");
                final int num = bean.getNum();
                final String chaptername = (String) map5.get("chaptername");
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(String.valueOf(bookname) + "第" + chaptername + "章");
                gpibean.setAct_id(1134);
                gpibean.setP1(cid);
                gpibean.setP2(bean.getId());
                gpibean.setP3(locid);
                gpibean.setP4(lc);
                gpibean.setP5(bid);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("(" + num + ")");
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(62);
                gpibean.setContent("合成");
                gpibean.setAct_id(1132);
                gpibean.setP1(cid);
                gpibean.setP2(locid);
                gpibean.setP3(bean.getId());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_learn_list(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int cid = req.getP1();
        final int locid = req.getP2();
        boolean flag = true;
        gpPack.setPage_id(1115);
        gpPack.setPage_type(1);
        gpPack.setTitle("宝物");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(1107);
        gpPack.setRtn_p1(cid);
        gpPack.setRtn_p2(locid);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final ArrayList<MyGoodsBean> list = (ArrayList<MyGoodsBean>)CortegeLogic.getBooks(ses.getRoleid(), 0, 0);
        final ArrayList<CortegeCimelia> list2 = (ArrayList<CortegeCimelia>)CortegeLogic.getCortegeBooks(cid, locid);
        final CortegeCimelia cc = list2.get(0);
        final int tempbook_id = cc.getBook_id();
        final String msg = CortegeLogic.checkupgrade(locid, cid, 2);
        if (msg != null) {
            flag = false;
            RequestProcess.sendMsgBox(rps, msg);
        }
        else if (list.size() == 0) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "您没有符合要求的装备...");
        }
        else {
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
                gpibean.setAct_id(1115);
                gpibean.setP1(cid);
                gpibean.setP2(locid);
                gpibean.setP5(pageid + 1);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            int i;
            for (int pAGE_COUNT = 80, start = i = pAGE_COUNT * pageid; i < pAGE_COUNT + start && i < list.size(); ++i) {
                final MyGoodsBean bean = list.get(i);
                final Map<String, Integer> map1 = (Map<String, Integer>)CortegeLogic.CortegeBookUtil(bean.getId());
                final int limit_chapter = map1.get("limit_chapter");
                final int book_id = map1.get("book_id");
                final int num = bean.getNum();
                final int value = map1.get("value");
                final Map<String, Object> map2 = (Map<String, Object>)CortegeLogic.reverseCortegeBookUtil(book_id, limit_chapter);
                final String bookname = (String) map2.get("bookname");
                final String chaptername = (String) map2.get("chaptername");
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(bookname);
                gpibean.setAct_id(1134);
                gpibean.setP1(cid);
                gpibean.setP2(bean.getId());
                gpibean.setP3(locid);
                gpibean.setP4(1);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                if (book_id != 9) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("第" + chaptername + "章");
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(62);
                gpibean.setContent("学习");
                gpibean.setAct_id(1133);
                gpibean.setP1(cid);
                gpibean.setP2(locid);
                gpibean.setP3(bean.getId());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                if (tempbook_id == book_id || book_id == 9) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(new StringBuilder().append(value).toString());
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(new StringBuilder().append(value * 50 / 100).toString());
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
    
    public static int send_description(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int type = req.getP1();
        final int backtype = req.getP2();
        final int backstr1 = req.getP3();
        final int backstr2 = req.getP4();
        final int backstr3 = req.getP5();
        gpPack.setPage_id(1067);
        gpPack.setPage_type(1);
        gpPack.setTitle("古籍修炼说明");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (backtype == 2) {
            gpPack.setRtn_act_id(1060);
            gpPack.setRtn_p1(backstr2);
            gpPack.setRtn_p2(type);
            gpPack.setRtn_p3(backstr1);
            gpPack.setRtn_p4(backstr3);
        }
        if (backtype == 1) {
            gpPack.setRtn_act_id(1107);
            gpPack.setRtn_p1(backstr1);
            gpPack.setRtn_p2(backstr2);
        }
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("1.古籍装备给仙宠以后,仙宠通过学习领悟可以获得相应的抗性,每领悟1章古籍可以获得3抗性");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("2.通过合书可以提高所装备古籍的章节上限,如当前为1章/5章,如“合书”选择合并一本10章,则成为1章/10章.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("3.通过学习可以提高对目前古籍的领悟度从而提高所享受的抗性,如当前为1章/2章,可享受3点抗性,如通过学习吸收其他书籍的领悟度,则可以提升到2章/2章,即可享受6点抗性.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("4.将仙宠所装备的古籍没收后,可以回收古籍的章节上限,但是会损失掉仙宠的领悟,以后将此古籍赏赐其他仙宠后需重新学习.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("5.每个仙宠最多可以装备3件宝物,30级可装备1宝物,60级可装备2宝物,90级可装备3宝物.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("6.使用与当前古籍同样的书籍进行学习可以获得书籍的全部领悟力,如使用其他抗性书籍则可吸收50%的领悟力");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_confiscateconfirm(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int cid = req.getP1();
        final int locid = req.getP2();
        boolean flag = true;
        gpPack.setPage_id(1116);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        flag = false;
        final String str = "确定要没收?没收后可回收此古籍的章节上限但会损失掉所有领悟,以后装备给其他仙宠需重新学习";
        RequestProcess.sendMsgBox_Sel(rps, str, "确定", 1135, cid, locid, 0, 0, 0);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_cortege_confiscate(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int cid = req.getP1();
        final int locid = req.getP2();
        final boolean flag = true;
        gpPack.setPage_id(1135);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
        final int user_id = ses.getRoleid();
        if (LockLogic.isLock(ses.getRoleid(), cid, 2) && ses.getAttribute("checked_tmp_lock") == null) {
            ses.setAttribute("tmp_unlock_p1", (Object)req.getP1());
            ses.setAttribute("tmp_unlock_p2", (Object)req.getP2());
            ses.setAttribute("tmp_unlock_p3", (Object)req.getP3());
            ses.setAttribute("tmp_unlock_p4", (Object)req.getP4());
            ses.setAttribute("tmp_unlock_p5", (Object)req.getP5());
            ses.setAttribute("tmp_unlock_rtn1", (Object)0);
            ses.setAttribute("tmp_unlock_rtn2", (Object)0);
            ses.setAttribute("tmp_unlock_rtn3", (Object)0);
            ses.setAttribute("tmp_unlock_rtn4", (Object)0);
            ses.setAttribute("tmp_unlock_rtn5", (Object)0);
            req.setP5(1135);
            req.setP4(0);
            req.setP3(2);
            req.setP2(cid);
            req.setP1(0);
            RequestInn.send_inn_tmp_unlock(req, rps, ses);
            return 1;
        }
        ses.removeAttribute("checked_tmp_lock");
        if (cortege != null) {
            CortegeLogic.RemoveBook(locid, cid, user_id);
        }
        req.setP1(cid);
        req.setP2(0);
        req.setP3(0);
        req.setP4(0);
        send_mycortegeinfo(req, rps, ses);
        return 1;
    }
    
    public static void send_cimelia_list(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int list_type = req.getP1();
        final int cid = req.getP2();
        final int locid = req.getP3();
        int pageid = req.getP5();
        gpPack.setPage_id(1108);
        gpPack.setPage_type(2);
        gpPack.setTitle("宝物列表");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(1009);
        gpPack.setRtn_p1(cid);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final List<Arming_Bean> arming_list = (List<Arming_Bean>)ArmingLogic.getInnUserArmingList(ses.getRoleid());
        if (arming_list.size() <= 0) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("您没有可用的装备");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            rps.bufHT.put(600, gpPack);
            return;
        }
        int N = 0;
        if (arming_list.size() % 80 > 0) {
            N = arming_list.size() / 80;
            ++N;
        }
        else {
            N = arming_list.size() / 80;
        }
        if (pageid >= N) {
            pageid = 0;
        }
        int i;
        for (int pAGE_COUNT = 80, start = i = pAGE_COUNT * pageid; i < pAGE_COUNT + start && i < arming_list.size(); ++i) {
            final Arming_Bean arming = arming_list.get(i);
            if (arming == null) {
                System.out.println("CORTEGE ARMING DEBUG:RequestAdjutant.send_cimelia_list:walk arming list failed.");
            }
            else if (1 != arming.getIs_lock()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(arming.getName());
                gpibean.setIs_NewLine(1);
                gpibean.setAct_id(4483);
                gpibean.setP1(0);
                gpibean.setP2(cid);
                gpibean.setP3(arming.getId());
                gpibean.setP4(locid);
                gpibean.setP5(1108);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("     ");
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("装备");
                gpibean.setIs_NewLine(0);
                gpibean.setAct_id(4483);
                gpibean.setP1(1);
                gpibean.setP2(cid);
                gpibean.setP3(arming.getId());
                gpibean.setP4(locid);
                gpibean.setP5(0);
                gpPack.list.add(gpibean);
            }
        }
        if (N > 1) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(62);
            gpibean.setContent("更多");
            gpibean.setAct_id(1108);
            gpibean.setP1(list_type);
            gpibean.setP2(cid);
            gpibean.setP3(locid);
            gpibean.setP5(pageid + 1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        rps.bufHT.put(600, gpPack);
    }
    
    public static int send_cortege_att(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int cid = req.getP1();
        final boolean flag = true;
        gpPack.setPage_id(1109);
        gpPack.setPage_type(1);
        gpPack.setTitle("战斗能力");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(1009);
        gpPack.setRtn_p1(cid);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
        final Arming_Bean ab = CortegeLogic.cortegeeffect(cid);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(76);
        gpibean.setContent("战斗能力说明");
        gpibean.setAct_id(1113);
        gpibean.setP1(cid);
        gpibean.setP2(1);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        if (cortege != null) {
            final Role role = NPCLogic.getNpcRoleType(cortege.getRoletype());
            if (role != null) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("命中率:" + Math.round(role.getMzl() * 100.0f + 0.15f * (cortege.getMqd() / 200000.0f) * 100.0f) + "%");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("暴击率:" + Math.round(role.getWlbjl() * 100.0f + 0.1f * (cortege.getMqd() / 200000.0f) * 100.0f) + "%");
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("反击率:" + Math.round(role.getFjl() * 100.0f + 0.1f * (cortege.getMqd() / 200000.0f) * 100.0f) + "%");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("致命率:" + Math.round(role.getZml() * 100.0f + 0.05f * (cortege.getMqd() / 200000.0f) * 100.0f) + "%");
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("法术暴:" + Math.round(role.getFsbjl() * 100.0f + 0.15f * (cortege.getMqd() / 200000.0f) * 100.0f) + "%");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("反震率:" + Math.round(role.getFzl() * 100.0f) + "%");
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("躲避率:" + Math.round(role.getDsl() * 100.0f + 0.1f * (cortege.getMqd() / 200000.0f) * 100.0f) + "%");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("抗物理:" + Math.round(ab.getK_wl() + role.getKwldj() * 100.0f) + "%");
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("连击率:" + Math.round(ab.getR_lj() + role.getLjl() * 100.0f) + "%");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("连击数:2-" + Math.round(ab.getLj_count() + 4));
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("抗玄击:" + Math.round(role.getKxhp() * 100.0f + ab.getK_xi()) + "%");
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
    
    public static int send_mycortege_py(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int cid = req.getP1();
        final int pyid = req.getP2();
        final boolean flag = true;
        gpPack.setPage_id(1110);
        gpPack.setPage_type(1);
        gpPack.setTitle("仙宠初值培养");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(1009);
        gpPack.setRtn_p1(cid);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
        NPCBean npc = NPCLogic.getNpcInfo(cortege.getNpc_id());
        if (cortege != null && cortege.getRoleid() == ses.getRoleid()) {
            MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 349);
            if (pyid != 0) {
                final int r = 0;
                if (mgb == null || mgb.getNum() < 1) {
                    req.setP1(cid);
                    req.setP2(0);
                    return 2;
                }
                if (LockLogic.isLock(ses.getRoleid(), cid, 1)) {
                    req.setP1(cid);
                    req.setP2(0);
                    return 3;
                }
                if (pyid == 1 && req.getP3() == 1) {
                    RequestProcess.sendMsgBox_Sel(rps, "成长率已经是最优，你确定还要培养吗?", "确定", 11100, cid, 1, 0, 0, 0);
                    return 1;
                }
                if (pyid == 2 && req.getP3() == 1) {
                    RequestProcess.sendMsgBox_Sel(rps, "气血已经是最优，你确定还要培养吗?", "确定", 11100, cid, 2, 0, 0, 0);
                    return 1;
                }
                if (pyid == 3 && req.getP3() == 1) {
                    RequestProcess.sendMsgBox_Sel(rps, "法力已经是最优，你确定还要培养吗?", "确定", 11100, cid, 3, 0, 0, 0);
                    return 1;
                }
                if (pyid == 4 && req.getP3() == 1) {
                    RequestProcess.sendMsgBox_Sel(rps, "攻击已经是最优，你确定还要培养吗?", "确定", 11100, cid, 4, 0, 0, 0);
                    return 1;
                }
                if (pyid == 5 && req.getP3() == 1) {
                    RequestProcess.sendMsgBox_Sel(rps, "敏捷已经是最优，你确定还要培养吗?", "确定", 11100, cid, 5, 0, 0, 0);
                    return 1;
                }
                PubLogic.do_py(ses.getRoleid(), cid, pyid);
                cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
                mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 349);
            }
            int jjlc = 0;
            if (mgb != null) {
                jjlc = mgb.getNum();
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(15);
            gpibean.setContent("您现在有" + jjlc + "个炼妖石");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            npc = NPCLogic.getNpcInfo(cortege.getNpc_id());
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("仙宠:" + cortege.getName());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("我的仙宠");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("最优");
            gpibean.setIs_NewLine(2);
            gpPack.list.add(gpibean);
            boolean ff = false;
            if (CortegeLogic.isAllreadyAdd(ses.getRoleid(), cortege.getNpc_base_id()).equals("true")) {
                ff = true;
            }
            if (cortege.getSort() == 4 || cortege.getSort() == 3|| cortege.getSort() == 2) {
                ff = true;
            }
            float czl_max = 0.0f;
            float czl_min = 0.0f;
            if (cortege.getSort() == 5) {
                if (cortege.getLvl() < 20) {
                    czl_max = Float.valueOf(new DecimalFormat("#.00").format(Math.round((npc.getCzl_ini_max() - 0.2f) * 100.0f) / 100.0f));
                    czl_min = Float.valueOf(new DecimalFormat("#.00").format(Math.round((npc.getCzl_ini_min() - 0.2f) * 100.0f) / 100.0f));
                }
                else if (cortege.getLvl() < 50 && cortege.getLvl() >= 20) {
                    czl_max = Float.valueOf(new DecimalFormat("#.00").format(Math.round((npc.getCzl_ini_max() - 0.1f) * 100.0f) / 100.0f));
                    czl_min = Float.valueOf(new DecimalFormat("#.00").format(Math.round((npc.getCzl_ini_min() - 0.1f) * 100.0f) / 100.0f));
                }
                else {
                    czl_max = npc.getCzl_ini_max();
                    czl_min = npc.getCzl_ini_min();
                }
            }
            else {
                czl_max = npc.getCzl_ini_max();
                czl_min = npc.getCzl_ini_min();
            }
            if (czl_max > czl_min) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("成长率:" + cortege.getCzl());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                if (ff) {
                    if (cortege.isZhen()) {
                        czl_max += 0.05f;
                    }
                    if (User.getTransformTimes(cortege.getRoletype()) > 0) {
                        czl_max += 0.1f * User.getTransformTimes(cortege.getRoletype());
                    }
                    czl_max = Float.valueOf(new DecimalFormat("#.00").format(czl_max));
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(new StringBuilder(String.valueOf(czl_max)).toString());
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("封");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("       ");
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(62);
                gpibean.setContent("培养");
                gpibean.setAct_id(11100);
                gpibean.setP1(cid);
                gpibean.setP2(1);
                if (cortege.getCzl() == czl_max && ff) {
                    gpibean.setP3(1);
                }
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("成长率:" + cortege.getCzl());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(new StringBuilder(String.valueOf(npc.getCzl_ini_max())).toString());
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
            }
            if (npc.getHp_ini_max() > npc.getHp_ini_min()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("气血:" + cortege.getHp_ini());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                if (ff) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(new StringBuilder(String.valueOf(npc.getHp_ini_max())).toString());
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("封");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("       ");
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(62);
                gpibean.setContent("培养");
                gpibean.setAct_id(11100);
                gpibean.setP1(cid);
                gpibean.setP2(2);
                if (cortege.getHp_ini() == npc.getHp_ini_max() && ff) {
                    gpibean.setP3(1);
                }
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("气血:" + cortege.getHp_ini());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(new StringBuilder(String.valueOf(npc.getHp_ini_max())).toString());
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
            }
            if (npc.getMp_ini_max() > npc.getMp_ini_min()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("法力:" + cortege.getMp_ini());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                if (ff) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(new StringBuilder(String.valueOf(npc.getMp_ini_max())).toString());
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("封");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("       ");
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(62);
                gpibean.setContent("培养");
                gpibean.setAct_id(11100);
                gpibean.setP1(cid);
                gpibean.setP2(3);
                if (cortege.getMp_ini() == npc.getMp_ini_max() && ff) {
                    gpibean.setP3(1);
                }
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("法力:" + cortege.getMp_ini());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(new StringBuilder(String.valueOf(npc.getMp_ini_max())).toString());
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
            }
            if (npc.getAp_ini_max() > npc.getAp_ini_min()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("攻击:" + cortege.getAp_ini());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                if (ff) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(new StringBuilder(String.valueOf(npc.getAp_ini_max())).toString());
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("封");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("       ");
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(62);
                gpibean.setContent("培养");
                gpibean.setAct_id(11100);
                gpibean.setP1(cid);
                gpibean.setP2(4);
                if (cortege.getAp_ini() == npc.getAp_ini_max() && ff) {
                    gpibean.setP3(1);
                }
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("攻击:" + cortege.getAp_ini());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(new StringBuilder(String.valueOf(npc.getAp_ini_max())).toString());
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
            }
            if (npc.getSp_ini_max() > npc.getSp_ini_min()) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("敏捷:" + cortege.getSp_ini());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                if (ff) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(new StringBuilder(String.valueOf(npc.getSp_ini_max())).toString());
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("封");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("       ");
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(62);
                gpibean.setContent("培养");
                gpibean.setAct_id(11100);
                gpibean.setP1(cid);
                gpibean.setP2(5);
                if (cortege.getSp_ini() == npc.getSp_ini_max() && ff) {
                    gpibean.setP3(1);
                }
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("敏捷:" + cortege.getSp_ini());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(new StringBuilder(String.valueOf(npc.getSp_ini_max())).toString());
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
            }
            final CortegeBean bestcortege = CortegeLogic.getBestCortegeInfo(npc.getBase_npc_id());
            if (bestcortege.getId() != 0 && TempLogic.getUserName(bestcortege.getRoleid()) != null && TempLogic.getUserName(bestcortege.getRoleid()).length() > 1) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("真" + bestcortege.getName() + "拥有者:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(TempLogic.getUserName(bestcortege.getRoleid()));
                gpibean.setAct_id(780);
                gpibean.setP1(bestcortege.getRoleid());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(12);
            gpibean.setContent("您如果想开启最优数据,您必须先在山海经收集此类型仙宠");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(62);
            gpibean.setContent("查看我的其它仙宠");
            gpibean.setAct_id(1100);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_cortege_sp(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int cid = req.getP1();
        gpPack.setPage_id(1111);
        gpPack.setPage_type(1);
        gpPack.setTitle("生平");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(1009);
        gpPack.setRtn_p1(cid);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
        if (cortege != null) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent(cortege.getDescr());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_deletecortege(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int cid = req.getP1();
        final int act = req.getP2();
        String act2 = null;
        if (act == 1) {
            act2 = "delete";
        }
        boolean flag = true;
        gpPack.setPage_id(1112);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
        if (cortege != null) {
            if (act2 == null) {
                final String str = "你确定要解雇[" + cortege.getName() + "]仙宠吗?";
                flag = false;
                RequestProcess.sendMsgBox_Sel(rps, str, "确定", 1112, cid, 1, 0, 0, 0);
            }
            else {
                if (LockLogic.isLock(ses.getRoleid(), cid, 1)) {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "您的仙宠已经上锁，需解锁以后才可执行此操作");
                    return 1;
                }
                final List<Arming_Bean> arming_list = (List<Arming_Bean>)CortegeArmingLogic.getCortegeArmingList(cid);
                if (arming_list != null) {
                    for (final Arming_Bean arming : arming_list) {
                        if (LockLogic.isLock(ses.getRoleid(), arming.getId(), 2)) {
                            RequestProcess.sendMsgBox(rps, "您的仙宠装备了上锁的装备，需解锁装备或解除装备以后才可执行此操作");
                            return 1;
                        }
                    }
                }
                CortegeLogic.deleteCortege(ses.getRoleid(), cid);
                flag = false;
                RequestProcess.sendMsgBox(rps, "成功解雇仙宠");
                final ArrayList<CortegeBean> list = (ArrayList<CortegeBean>)CortegeLogic.getPlayerAllCortege(ses.getRoleid());
                if (list.size() != 0) {
                    return 2;
                }
                SiteBean site = null;
                site = User.getUserCurSite(ses.getSid());
                RequestProcess.send_to_site(req, rps, ses, site);
            }
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_mycortege_py_er(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int cid = req.getP1();
        gpPack.setPage_id(1119);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(1110);
        gpPack.setRtn_p1(cid);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("您没有炼妖石,无法培养仙宠.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("您可以去[功能]项的[");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(76);
        gpibean.setContent("商城");
        gpibean.setAct_id(1120);
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("]购买");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_best_npc_cortege(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int cid = req.getP1();
        final int npcid = req.getP2();
        gpPack.setPage_id(1118);
        gpPack.setPage_type(1);
        gpPack.setTitle("最优初始数据");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(1110);
        gpPack.setRtn_p1(cid);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final NPCBean npc = NPCLogic.getNpcInfo(npcid);
        if (npc != null) {
            final CortegeBean cortege = CortegeLogic.getBestCortegeInfo(npc.getBase_npc_id());
            if (cortege.getId() != 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("真" + cortege.getName() + "拥有者:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                if (TempLogic.getUserName(cortege.getRoleid()) != null && TempLogic.getUserName(cortege.getRoleid()).length() > 1) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(TempLogic.getUserName(cortege.getRoleid()));
                    gpibean.setAct_id(780);
                    gpibean.setP1(cortege.getRoleid());
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("最优初始数据");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("成长率:" + cortege.getCzl());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("气血:" + cortege.getHp_ini());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("法力:" + cortege.getMp_ini());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("攻击:" + cortege.getAp_ini());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("敏捷:" + cortege.getSp_ini());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            final int iszhuan = User.getTransformTimes(cortege.getRoletype());
            final float goodCzl = npc.getCzl_ini_max();
            float zhuanhouCzl = 0.0f;
            String fjzhuan_str = "";
            switch (iszhuan) {
                case 1: {
                    fjzhuan_str = "(一转)";
                    zhuanhouCzl = 0.1f;
                    break;
                }
                case 2: {
                    fjzhuan_str = "(二转)";
                    zhuanhouCzl = 0.2f;
                    break;
                }
                case 3: {
                    fjzhuan_str = "(三转)";
                    zhuanhouCzl = 0.3f;
                    break;
                }
            }
            if (fjzhuan_str.length() > 0) {
                final float curCzl = goodCzl + zhuanhouCzl + 0.059f;
                final BigDecimal b = new BigDecimal(curCzl);
                final float czl = b.setScale(2, 4).floatValue();
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(12);
                gpibean.setContent("成长率转职加成0.1，真称号加成0.05");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(12);
                gpibean.setContent("真" + cortege.getName() + fjzhuan_str + "数据");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(12);
                gpibean.setContent("成长率:" + czl);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                final float czl2 = goodCzl + 0.059f;
                final BigDecimal b = new BigDecimal(czl2);
                final float weizhuanCzl = b.setScale(2, 4).floatValue();
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(12);
                gpibean.setContent("真称号加成0.05");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(12);
                gpibean.setContent("真" + cortege.getName() + fjzhuan_str + "数据");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(12);
                gpibean.setContent("成长率:" + weizhuanCzl);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(12);
            gpibean.setContent("气血:" + cortege.getHp_ini());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(12);
            gpibean.setContent("法力:" + cortege.getMp_ini());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(12);
            gpibean.setContent("攻击:" + cortege.getAp_ini());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(12);
            gpibean.setContent("敏捷:" + cortege.getSp_ini());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_nlsm(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int cid = req.getP1();
        final int type = req.getP2();
        gpPack.setPage_id(1113);
        gpPack.setPage_type(1);
        gpPack.setTitle("战斗能力说明");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        if (type == 1) {
            gpPack.setRtn_act_id(1109);
            gpPack.setRtn_p1(cid);
        }
        if (type == 2) {
            gpPack.setRtn_act_id(1006);
            gpPack.setRtn_p1(0);
        }
        if (type == 3) {
            gpPack.setRtn_act_id(1104);
            gpPack.setRtn_p1(cid);
        }
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("命中率:有效击中敌人的可能性,命中率越高越不容易失手");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("暴击率:暴击敌人时,可以打出平时正常攻击力1.5倍的伤害效果");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("致命率:此攻击出现时,可在自己常规攻击力基础上额外伤害敌人HP当前血量的20%.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("法暴率:出现法术暴击时，法术伤害能力为平时1.5倍");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("反震率:被攻击目标激发反震时,会使敌人受到跟自己一样的伤害");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("躲避率:躲避使敌人攻击落空的技能,此比例越高,敌人越容易打空");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_cortege_skillinfo(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int cid = req.getP1();
        final int skillid = req.getP2();
        boolean flag = true;
        gpPack.setPage_id(1106);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(1009);
        gpPack.setRtn_p1(cid);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
        final UserSkill skill = SkillLogic.getCortegeSkillBySkillid(cid, skillid);
        if (cortege != null && skill != null) {
            gpPack.setTitle(skill.getName());
            int use_count = 0;
            if (cortege.getSort() == 5) {
                use_count = SkillLogic.getSkillUseMaxCount(skill, cortege.getLvl());
                if (use_count > skill.getUseCount()) {
                    use_count = skill.getUseCount();
                }
            }
            else {
                use_count = skill.getUseCount();
            }
            if (skill.getEffecttype() == SkillEffect.EFFECTTYPE_HUAJING) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("级别:化境");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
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
            if (skill.getGrade() == 5 || skill.getEffecttype() == 1) {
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
                gpibean.setP3(6);
                gpibean.setP4(cid);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(62);
                gpibean.setContent("提高熟练度");
                gpibean.setAct_id(2009);
                gpibean.setP1(gid);
                gpibean.setP2(cid);
                gpibean.setP3(skill.getSkillid());
                gpibean.setP4(9);
                gpibean.setP5(1106);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("熟练度越高威力越大");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (skill.getEffecttype() == SkillEffect.EFFECTTYPE_HUAJING) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("消耗法力:一次" + SkillLogic.getHuaJingSkillNeedMp(cortege.getRoletype(), skill.getGrade(), skill.getUseCount()));
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("消耗法力:一次" + SkillLogic.getSkillNeedMp(cortege.getRoletype(), skill.getGrade(), skill.getUseCount()));
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("当前效果:" + SkillEffect.getCurSkillEffect(skill.getSkillid(), skill.getGrade(), use_count, skill.getEffecttype(), cortege.getRoletype(), cortege.getMp()));
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            final int ap = Formulary.calcNpcMaxAp(cortege.getId(), cortege.getLvl(), cortege.getAp_p(), cortege.getCzl(), cortege.getAp_ini());
            if (skill.getSkillid() == 1) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("加成效果:" + SanGuoUtil.floatToint(ap * 0.5f));
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else if (skill.getTypeid() == 2) {
                int mp_p = cortege.getMp_p();
                if (mp_p > 320) {
                    mp_p = 320;
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("慧根加成:" + Math.round(20.0f * (mp_p / 320.0f)) + "%");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else if (skill.getTypeid() == 3) {
                int mp_p = cortege.getMp_p();
                final String st = SkillEffect.getCurSkillEffect(skill.getSkillid(), skill.getGrade(), skill.getUseCount(), skill.getEffecttype(), User.getRoleType(ses.getSid()), User.getMp(ses.getSid()));
                int hurt = 0;
                try {
                    hurt = Integer.valueOf(st);
                }
                catch (Exception e) {
                    hurt = 0;
                }
                if (mp_p > 320) {
                    mp_p = 320;
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("慧根加成:" + SanGuoUtil.floatToint(hurt * (0.2f * (mp_p / 320.0f))));
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("效果:");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent(" " + skill.getDescr());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        else {
            flag = false;
            RequestProcess.sendMsgBox(rps, "仙宠没学该技能");
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_learn_good_info(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int cid = req.getP1();
        final int gid = req.getP2();
        final int locid = req.getP3();
        final int backtype = req.getP4();
        final int backstr = req.getP5();
        boolean flag = true;
        gpPack.setPage_id(1134);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (backtype == 1) {
            gpPack.setRtn_act_id(1115);
            gpPack.setRtn_p1(cid);
            gpPack.setRtn_p2(locid);
        }
        else {
            gpPack.setRtn_act_id(1114);
            gpPack.setRtn_p1(cid);
            gpPack.setRtn_p2(locid);
            gpPack.setRtn_p3(backtype);
            gpPack.setRtn_p4(backstr);
        }
        final MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
        if (mgb != null) {
            gpPack.setTitle(mgb.getName());
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("名称:" + mgb.getName());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (mgb.getAdd_mp() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("法力值:+" + mgb.getAdd_mp());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (mgb.getAdd_mp_rate() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("法力值:+" + mgb.getAdd_mp_rate());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (mgb.getAdd_hp() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("气血值:+" + mgb.getAdd_hp());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            if (mgb.getAdd_hp_rate() > 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("气血值:+" + mgb.getAdd_hp_rate());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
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
                    gpibean.setContent("效果:增加" + effect);
                    gpibean.setIs_NewLine(1);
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
                switch (gid) {
                    case 242: {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("效果:可洗10点体质");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        break;
                    }
                    case 243: {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("效果:可洗10点慧根");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        break;
                    }
                    case 244: {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("效果:可洗10点力量");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        break;
                    }
                    case 245: {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("效果:可洗10点敏捷");
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        break;
                    }
                }
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("等级:" + mgb.getLevel());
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
            final int defaultHpGoodsId = User.getDefaultHpGoods(ses.getSid());
            final int defaultMpGoodsId = User.getDefaultMpGoods(ses.getSid());
            if (((mgb.getType() != 1 && mgb.getType() != 2) || gid == defaultHpGoodsId || gid == defaultMpGoodsId) && mgb.getId() == 241) {
                if (PayYHJ_Logic.get_UserHasYHJ(ses.getRoleid())) {
                    final Date limit_date = PayYHJ_Logic.get_User_PayYHJ_LimitDate(ses.getRoleid());
                    final SimpleDateFormat df = new SimpleDateFormat("yyyy.MM.dd");
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("失效日期:" + df.format(limit_date));
                    gpibean.setIs_NewLine(1);
                    gpibean.setP1(gid);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("激活状态:" + (PayYHJ_Logic.get_User_PayYHJ_State(ses.getRoleid()) ? "已激活" : "未激活"));
                    gpibean.setIs_NewLine(1);
                    gpibean.setP1(gid);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("此优惠券已经过期失效,将被自动销毁");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    Goods_Logic.userAddGoods(ses.getRoleid(), 241, -10, 26);
                }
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
    
    public static int send_cortege_learn(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final int cid = req.getP1();
        final int locid = req.getP2();
        final int goodsid = req.getP3();
        gpPack.setPage_id(1133);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        CortegeLogic.CortegerLearnBook(locid, cid, ses.getRoleid(), goodsid);
        req.setP1(cid);
        req.setP2(locid);
        req.setP3(0);
        return 2;
    }
    
    public static int send_cortege_combination(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final int cid = req.getP1();
        final int locid = req.getP2();
        final int goodsid = req.getP3();
        gpPack.setPage_id(1132);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final int user_id = ses.getRoleid();
        CortegeLogic.CortegeCombinBook(user_id, locid, cid, goodsid);
        req.setP1(cid);
        req.setP2(locid);
        req.setP3(0);
        return 2;
    }
    
    public static int send_cortege_cortegeequip(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        synchronized (RequestAdjutant.synArming) {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            final int cid = req.getP1();
            final int locid = req.getP2();
            final int goodsid = req.getP3();
            gpPack.setPage_id(1117);
            gpPack.setPage_type(1);
            gpPack.setTitle("");
            gpPack.setImgId(0);
            gpPack.setPage_style(2);
            gpPack.setRtn_act_id(0);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            final int user_id = ses.getRoleid();
            final CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
            if (cortege != null) {
                int count = 0;
                if (cortege.getLvl() < 30) {
                    count = 0;
                }
                else if (cortege.getLvl() >= 30 && cortege.getLvl() < 70) {
                    count = 1;
                }
                else if (cortege.getLvl() >= 70 && cortege.getLvl() < 90) {
                    count = 2;
                }
                else if (cortege.getLvl() >= 90) {
                    count = 3;
                }
                if (User.getTransformTimes(cortege.getRoletype()) > 0) {
                    count = 3;
                }
                if (count > 0 && locid > 0 && locid <= 3) {
                    CortegeLogic.EquipBook(user_id, locid, cid, goodsid);
                }
            }
            req.setP1(cid);
            req.setP2(0);
            req.setP3(0);
            req.setP4(0);
            // monitorexit(RequestAdjutant.synArming)
            return 2;
        }
    }
    
    public static int Shape_changed_info(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        Special_Other_User_Info pack = new Special_Other_User_Info();
        final int cid = req.getP1();
        final int backtype = req.getP4();
        final boolean flag = true;
        final CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
        if (cortege == null) {
            final SiteBean site = User.getUserCurSite(req.getSid());
            RequestProcess.send_to_site(req, rps, ses, site);
            return 1;
        }
        if (cortege != null) {
            TalentBean talent = new TalentBean();
            talent = CortegeLogic.getTalent(cortege.getUpgrade_npc_id(), cortege.getId());
            pack = new Special_Other_User_Info();
            pack.setRtn_act(backtype);
            pack.setP1(cid);
            pack.setIscortege(1);
            pack.setModeid(talent.getResourceid());
            pack.setPage("变身天赋");
            pack.setRoleid(cortege.getId());
            pack.setName(talent.getName());
            pack.setLvl(cortege.getLvl());
            pack.setRoletype(cortege.getRoletype());
            pack.setTitle(NPCLogic.getNpcSort(cortege.getSort()).getName());
            pack.setRtn_act(1009);
            pack.setP1(cid);
            pack.setHeader(talent.getHeader());
            pack.setOnline(9);
            pack.setHp(cortege.getHp_p());
            pack.setMp(cortege.getMp_p());
            pack.setAp(cortege.getAp_p());
            pack.setSp(cortege.getSp_p());
            pack.setStyle(3);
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
            } else if (cortege.getSort() == 2) {
                pack.setR(182);
                pack.setG(7);
                pack.setB(193);
              }
            ReqListBean content = new ReqListBean();
            final ArrayList<ReqListBean> actionlist = new ArrayList<ReqListBean>();
            final ArrayList<ReqListBean> conlist = new ArrayList<ReqListBean>();
            content = new ReqListBean();
            content.setType(0);
            content.setContent(String.valueOf(talent.getTalent_lvl()) + "级:当前天赋经验" + talent.getTalent_exp());
            conlist.add(content);
            final int roletype = cortege.getRoletype();
            int time = 0;
            if (roletype > 1000) {
                time = 3;
            }
            else if (roletype > 100) {
                time = 2;
            }
            else if (roletype > 10) {
                time = 1;
            }
            else {
                time = 0;
            }
            final int max_hp = Formulary.calcNpcMaxHp(0, cortege.getLvl(), cortege.getHp_p(), cortege.getCzl(), cortege.getHp_ini());
            float change = 0.0f;
            change = 0.1f * cortege.getLvl() / 100.0f + 0.15f * (1.0f - cortege.getHp() / max_hp) + 0.1f * cortege.getMqd() / 200000.0f + 0.15f * (talent.getTalent_lvl() / 100.0f) + 0.05f * time;
            final int ch = SanGuoUtil.floatToint(change * 100.0f);
            content = new ReqListBean();
            content.setType(0);
            content.setContent("当前变身几率0-" + ch + "%");
            content.setAct_name("几率说明");
            content.setAct_id(9001);
            content.setP1(cortege.getId());
            content.setP4(req.getAct_id());
            conlist.add(content);
            final float talent_effect = getTalent_effect(talent.getTalent_id(), talent.getTalent_lvl());
            final String talent_effectname = getTalent_effect_name(talent.getTalent_id());
            content = new ReqListBean();
            content.setType(0);
            content.setContent(String.valueOf(talent.getTalent_name()) + ":" + talent_effectname + SanGuoUtil.floatToint(talent_effect * 100.0f) + "%");
            content.setAct_name("说明");
            content.setAct_id(9002);
            content.setP1(cortege.getId());
            content.setP2(talent.getTalent_id());
            content.setP4(req.getAct_id());
            conlist.add(content);
            float up_czl = cortege.getCzl() + 0.1f * (talent.getTalent_lvl() / 100);
            up_czl = Float.valueOf(new DecimalFormat("#.00").format(Math.round(up_czl * 100.0f) / 100.0f));
            final int up_maxhp = Formulary.calcNpcMaxHp(cortege.getId(), cortege.getLvl(), cortege.getHp_p(), up_czl, cortege.getHp_ini());
            final int up_maxmp = Formulary.calcNpcMaxMp(cortege.getLvl(), cortege.getMp_p(), up_czl, cortege.getMp_ini());
            final int up_sp = Formulary.calcNpcMaxSp(cortege.getId(), up_czl, cortege.getSp_p(), cortege.getSp_ini());
            final int up_ap = Formulary.calcNpcMaxAp(cortege.getId(), cortege.getLvl(), cortege.getAp_p(), up_czl, cortege.getAp_ini());
            final int maxhp = Formulary.calcNpcMaxHp(cortege.getId(), cortege.getLvl(), cortege.getHp_p(), cortege.getCzl(), cortege.getHp_ini());
            final int maxmp = Formulary.calcNpcMaxMp(cortege.getLvl(), cortege.getMp_p(), cortege.getCzl(), cortege.getMp_ini());
            final int sp = Formulary.calcNpcMaxSp(cortege.getId(), cortege.getCzl(), cortege.getSp_p(), cortege.getSp_ini());
            final int ap = Formulary.calcNpcMaxAp(cortege.getId(), cortege.getLvl(), cortege.getAp_p(), cortege.getCzl(), cortege.getAp_ini());
            content = new ReqListBean();
            content.setType(0);
            content.setContent("成长:" + cortege.getCzl() + "->" + up_czl);
            conlist.add(content);
            content = new ReqListBean();
            content.setType(0);
            content.setContent("气血:" + maxhp + "  ->  " + up_maxhp);
            conlist.add(content);
            content = new ReqListBean();
            content.setType(0);
            content.setContent("法力:" + maxmp + "  ->  " + up_maxmp);
            conlist.add(content);
            content = new ReqListBean();
            content.setType(0);
            content.setContent("攻击:" + ap + "  ->  " + up_ap);
            conlist.add(content);
            content = new ReqListBean();
            content.setType(0);
            content.setContent("速度:" + sp + "  ->  " + up_sp);
            conlist.add(content);
            pack.setConlist(conlist);
            ReqListBean action = new ReqListBean();
            action = new ReqListBean();
            action.setName("变身说明");
            action.setAct_id(9003);
            action.setP1(cortege.getId());
            action.setP4(req.getAct_id());
            actionlist.add(action);
            action = new ReqListBean();
            action.setName("天赋修炼");
            action.setAct_id(9004);
            action.setP1(cortege.getId());
            action.setP4(req.getAct_id());
            actionlist.add(action);
            pack.setActionlist(actionlist);
        }
        if (flag) {
            rps.bufHT.put(780, pack);
        }
        return 1;
    }
    
    public static int send_Shape_changed_odds(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final int reback = req.getP4();
        final int cid = req.getP1();
        gpPack.setPage_id(9001);
        gpPack.setPage_type(1);
        gpPack.setTitle("变身几率说明");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(reback);
        gpPack.setRtn_p1(cid);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("1.金仙的级别越高变身几率越高。");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("2.战斗时剩余气血越少变身几率越高。");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("3.默契度越高变身几率越高。");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("4.变身天赋修炼级别越高变身几率越高。");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_Shape_changed_talent(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final int reback = req.getP4();
        final int cid = req.getP1();
        final int talent_id = req.getP2();
        gpPack.setPage_id(9002);
        gpPack.setPage_type(1);
        gpPack.setTitle("天赋效果说明");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(reback);
        gpPack.setRtn_p1(cid);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("天蓬元帅：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("偷袭天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("忽视目标一定比例的躲避率、防御力和物理抗性。");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("卷帘大将：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("护体天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("将受到气血伤害的一定比例转化为法力损失，以提高生存能力。");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("黑熊原身：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("伤害天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("增加物理攻击造成的伤害度，对方抗物理越低时越明显。");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("黄鼠原身：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("残废天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("使目标被攻击后进入残废状态，3回合内物理伤害大幅降低。");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("八部天龙：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("法连天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("法术攻击时有几率出现二次攻击，也会消耗双倍法力。");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("千年白骨：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("挪移天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("受到的伤害一定比例转移给随机目标");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("奎木狼：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("流血天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("物理攻击可以使被攻击人连续3回合损失攻击伤害力一定比例的气血。");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("魔化金角：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("吸血天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("物理攻击时附加吸气血效果，吸血威力为实际物理攻击伤害效果的一定比例。");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("魔化银角：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("吸法天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("物理攻击附加吸收法力效果，吸法威力为实际物理攻击伤害效果的一定比例。");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("九头蛇怪：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("复活天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("在九头蛇怪原身状态下，将其击倒以后，在回合末尾会自动复活并恢复一定气血。");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("罗刹女：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("风行天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("使飞沙走石法术伤害力大幅强化。");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("圣婴大王：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("火行天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("使三昧真火法术伤害力大幅强化。");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("独角兕：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("禁法天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("物理攻击有几率使目标被攻击后进入禁法状态，之后3回合无法使用法术指令");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("百眼魔君：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("眩目天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("百眼魔君使用雷霆万钧时，有几率使对手眩晕，跳过本回合操作指令");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("金毛吼：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("法暴天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("法术攻击时有几率威力加倍，也会消耗双倍精力");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("玄鸟圣神：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("反震天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("会使对玄鸟圣神造成伤害的攻击者，自身也受到严重的反震伤害");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("托塔天王：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("封印天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("以七宝玲珑塔之力，物理攻击有几率附加封印效果，命中敌人会被封印3回合");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("三头六臂：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("眩晕天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("乾坤圈物理攻击有几率击晕目标，使目标跳过本回合操作");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("蝎子王：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("蝎毒天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("天生致命蝎毒，万毒攻心技能毒性大幅提高");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("小如来：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("仙控天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("有几率大幅提升仙法控制成功率，也会消耗双倍精力");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("金毛狮王：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("合击天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("攻击时有几率触发1位队友一起攻击目标");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("金鼻象王：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("双击天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("物理攻击时有几率同时伤害两个目标");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("金翅大鹏：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("玄击天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("变身时，使用佛光普照技能威力提升");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("美猴王：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("混乱天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("物理攻击有几率附加混乱效果");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("九头狮子：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("魔伤天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("变身时，魔族法术威力大幅提高");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("镇元大仙：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("仙伤天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("使受到镇元大仙仙族法术控制的敌人，每回合附带气血伤害");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("女娲圣神：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("治疗天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("每回合自动治疗一个气血最低的队友");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("平天大圣：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("力竭天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("物理攻击使对手进入力竭状态，3回合内速度降低，级别越高减速效果越强(不能叠加)");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("二郎真君：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("失法天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("物理攻击有一定几率令对手失法，剩余法力值成为0");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("齐天大圣：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("玄伤天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("物理攻击附加玄击伤害");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("千年白骨：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("转移天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("受到的伤害一定比例转移给随机目标");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("蜘蛛精：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("五毒天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("攻击敌人除对主目标造成物理伤害以外，还会对其他全部敌人目标造成中毒伤害");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("盘丝大仙：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("毒封天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("使用万毒攻心，有机会令技能指向的主目标封印");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("紫霞仙子：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("玄击天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("变身时，使用如来神掌技能威力提升");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("菩提祖师：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("爆雷天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("使用雷霆万钧威力大幅提高");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("金蝉子：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("仙控天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("有几率大幅提升仙法控制成功率,也会消耗双倍精力");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(15);
        gpibean.setContent("孙悟空(魔)：");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(22);
        gpibean.setContent("舍生天赋：");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("使用舍生取义技能威力大幅提高");
        gpibean.setIs_NewLine(0);
        gpPack.list.add(gpibean);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_Shape_changed_state(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final int reback = req.getP4();
        final int cid = req.getP1();
        gpPack.setPage_id(9003);
        gpPack.setPage_type(1);
        gpPack.setTitle("变身说明");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(reback);
        gpPack.setRtn_p1(cid);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("1.金仙变身系统以自动触发模式执行，触发详细介绍请看几率说明。");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("2.每次变身效果触发后持续3回合(含本回合)，效果生效为本回合最初，即玩家开始指挥之前就进行变身。");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("3.变身中的金仙成长率提高，提高幅度为0.001*变身天赋修炼级别。");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_talent(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final int reback = req.getP4();
        final int cid = req.getP1();
        gpPack.setPage_id(9004);
        gpPack.setPage_type(1);
        gpPack.setTitle("天赋修炼说明");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(reback);
        gpPack.setRtn_p1(cid);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("1.通过修炼金仙的变身天赋系统，可以增加变身几率、提高变身属性以及强化天赋效果。");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("2.设置金仙参战，每次体力值战斗可以增加1天赋点。");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("3.体力值战斗的时候也有几率随机掉落天赋丹，可以给金仙使用来增加天赋点。");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("4.天赋丹分金木水火土五中属性，金仙吸收同五行天赋丹可随机增加80-120天赋点，吸收不同五行天赋丹会随机增加50-90天赋点。");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("5.变身天赋系统100级封顶。");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int cortege_desc(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
        final GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final GLN_List_Page_Item_Bean bean = new GLN_List_Page_Item_Bean();
        int type = req.getP1();
        gpPack.setPage_id(11000);
        gpPack.setPage_type(1);
        gpPack.setTitle("仙宠说明");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(1100);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (type < 1 || type > 5) {
            type = 1;
        }
        if (type != 0) {
            gpPack.setPage_tab(type);
        }
        gpPack.list = RequestTab.cortege_desc(req, rps, ses);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static float getTalent_effect(final int talent_id, final int talent_lvl) {
        float talent_effect = 0.0f;
        switch (talent_id) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 21:
            case 22:
            case 27: {
                if (talent_lvl <= 100) {
                    talent_effect = 0.4f * talent_lvl / 100.0f;
                    break;
                }
                if (talent_lvl > 100 && talent_lvl <= 120) {
                    talent_effect = 0.4f + 0.2f * (talent_lvl - 100) / 20.0f;
                    break;
                }
                if (talent_lvl > 120 && talent_lvl <= 140) {
                    talent_effect = 0.6f + 0.2f * (talent_lvl - 120) / 20.0f;
                    break;
                }
                if (talent_lvl > 140 && talent_lvl <= 160) {
                    talent_effect = 0.8f + 0.2f * (talent_lvl - 140) / 20.0f;
                    break;
                }
                break;
            }
            case 8:
            case 9:
            case 29: {
                if (talent_lvl <= 100) {
                    talent_effect = 0.2f * talent_lvl / 100.0f;
                    break;
                }
                if (talent_lvl > 100 && talent_lvl <= 120) {
                    talent_effect = 0.2f + 0.1f * (talent_lvl - 100) / 20.0f;
                    break;
                }
                if (talent_lvl > 120 && talent_lvl <= 140) {
                    talent_effect = 0.3f + 0.1f * (talent_lvl - 120) / 20.0f;
                    break;
                }
                if (talent_lvl > 140 && talent_lvl <= 160) {
                    talent_effect = 0.4f + 0.1f * (talent_lvl - 140) / 20.0f;
                    break;
                }
                break;
            }
            case 7:
            case 18:
            case 24:
            case 32: {
                if (talent_lvl <= 100) {
                    talent_effect = 0.3f * talent_lvl / 100.0f;
                    break;
                }
                if (talent_lvl > 100 && talent_lvl <= 120) {
                    talent_effect = 0.3f + 0.15f * (talent_lvl - 100) / 20.0f;
                    break;
                }
                if (talent_lvl > 120 && talent_lvl <= 140) {
                    talent_effect = 0.45f + 0.15f * (talent_lvl - 120) / 20.0f;
                    break;
                }
                if (talent_lvl > 140 && talent_lvl <= 160) {
                    talent_effect = 0.6f + 0.15f * (talent_lvl - 140) / 20.0f;
                    break;
                }
                break;
            }
            case 10:
            case 20:
            case 26:
            case 28: {
                if (talent_lvl <= 100) {
                    talent_effect = 0.1f * talent_lvl / 100.0f;
                    break;
                }
                if (talent_lvl > 100 && talent_lvl <= 120) {
                    talent_effect = 0.1f + 0.05f * (talent_lvl - 100) / 20.0f;
                    break;
                }
                if (talent_lvl > 120 && talent_lvl <= 140) {
                    talent_effect = 0.15f + 0.05f * (talent_lvl - 120) / 20.0f;
                    break;
                }
                if (talent_lvl > 140 && talent_lvl <= 160) {
                    talent_effect = 0.2f + 0.05f * (talent_lvl - 140) / 20.0f;
                    break;
                }
                break;
            }
            case 4:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 17:
            case 19:
            case 25: {
                if (talent_lvl <= 100) {
                    talent_effect = 0.15f * talent_lvl / 100.0f;
                    break;
                }
                if (talent_lvl > 100 && talent_lvl <= 120) {
                    talent_effect = 0.15f + 0.05f * (talent_lvl - 100) / 20.0f;
                    break;
                }
                if (talent_lvl > 120 && talent_lvl <= 140) {
                    talent_effect = 0.2f + 0.05f * (talent_lvl - 120) / 20.0f;
                    break;
                }
                if (talent_lvl > 140 && talent_lvl <= 160) {
                    talent_effect = 0.25f + 0.05f * (talent_lvl - 140) / 20.0f;
                    break;
                }
                break;
            }
            case 16: {
                if (talent_lvl <= 100) {
                    talent_effect = 0.5f * talent_lvl / 100.0f;
                    break;
                }
                if (talent_lvl > 100 && talent_lvl <= 120) {
                    talent_effect = 0.5f + 0.25f * (talent_lvl - 100) / 20.0f;
                    break;
                }
                if (talent_lvl > 120 && talent_lvl <= 140) {
                    talent_effect = 0.75f + 0.25f * (talent_lvl - 120) / 20.0f;
                    break;
                }
                if (talent_lvl > 140 && talent_lvl <= 160) {
                    talent_effect = 1.0f + 0.25f * (talent_lvl - 140) / 20.0f;
                    break;
                }
                break;
            }
            case 23:
            case 33: {
                if (talent_lvl <= 100) {
                    talent_effect = 0.06f * talent_lvl / 100.0f;
                    break;
                }
                if (talent_lvl > 100 && talent_lvl <= 120) {
                    talent_effect = 0.06f + 0.03f * (talent_lvl - 100) / 20.0f;
                    break;
                }
                if (talent_lvl > 120 && talent_lvl <= 140) {
                    talent_effect = 0.09f + 0.03f * (talent_lvl - 120) / 20.0f;
                    break;
                }
                if (talent_lvl > 140 && talent_lvl <= 160) {
                    talent_effect = 0.12f + 0.03f * (talent_lvl - 140) / 20.0f;
                    break;
                }
                break;
            }
            case 30: {
                if (talent_lvl <= 100) {
                    talent_effect = 0.3f * talent_lvl / 100.0f;
                    break;
                }
                if (talent_lvl > 100 && talent_lvl <= 120) {
                    talent_effect = 0.3f + 0.1f * (talent_lvl - 100) / 20.0f;
                    break;
                }
                if (talent_lvl > 120 && talent_lvl <= 140) {
                    talent_effect = 0.4f + 0.05f * (talent_lvl - 120) / 20.0f;
                    break;
                }
                if (talent_lvl > 140 && talent_lvl <= 160) {
                    talent_effect = 0.45f + 0.05f * (talent_lvl - 140) / 20.0f;
                    break;
                }
                break;
            }
            case 31:
            case 34:
            case 35: {
                if (talent_lvl <= 100) {
                    talent_effect = 0.3f * talent_lvl / 100.0f;
                    break;
                }
                if (talent_lvl > 100 && talent_lvl <= 120) {
                    talent_effect = 0.3f + 0.1f * (talent_lvl - 100) / 20.0f;
                    break;
                }
                if (talent_lvl > 120 && talent_lvl <= 140) {
                    talent_effect = 0.4f + 0.1f * (talent_lvl - 120) / 20.0f;
                    break;
                }
                if (talent_lvl > 140 && talent_lvl <= 160) {
                    talent_effect = 0.5f + 0.1f * (talent_lvl - 140) / 20.0f;
                    break;
                }
                break;
            }
        }
        return talent_effect;
    }
    
    public static String getTalent_effect_name(final int talent_id) {
        String name = "";
        switch (talent_id) {
            case 1: {
                name = "忽视防御";
                break;
            }
            case 2: {
                name = "伤害强化";
                break;
            }
            case 3: {
                name = "伤害降低";
                break;
            }
            case 4: {
                name = "法术连击";
                break;
            }
            case 5: {
                name = "法力护体";
                break;
            }
            case 6: {
                name = "伤害转移";
                break;
            }
            case 7: {
                name = "流血";
                break;
            }
            case 8: {
                name = "吸血";
                break;
            }
            case 9: {
                name = "吸法";
                break;
            }
            case 10: {
                name = "复活";
                break;
            }
            case 11: {
                name = "风行";
                break;
            }
            case 12: {
                name = "火行";
                break;
            }
            case 13: {
                name = "禁法";
                break;
            }
            case 14: {
                name = "眩目";
                break;
            }
            case 15: {
                name = "法暴";
                break;
            }
            case 16: {
                name = "反震";
                break;
            }
            case 17: {
                name = "封印";
                break;
            }
            case 19: {
                name = "蝎毒";
                break;
            }
            case 20: {
                name = "仙控";
                break;
            }
            case 21: {
                name = "合击";
                break;
            }
            case 22: {
                name = "双击";
                break;
            }
            case 23: {
                name = "玄击";
                break;
            }
            case 24: {
                name = "混乱";
                break;
            }
            case 25: {
                name = "魔伤";
                break;
            }
            case 26: {
                name = "仙伤";
                break;
            }
            case 27: {
                name = "治疗";
                break;
            }
            case 28: {
                name = "力竭";
                break;
            }
            case 29: {
                name = "失法";
                break;
            }
            case 30: {
                name = "玄伤";
                break;
            }
            case 31: {
                name = "五毒";
                break;
            }
            case 32: {
                name = "毒封";
                break;
            }
            case 33: {
                name = "玄击";
                break;
            }
            case 34: {
                name = "爆雷";
                break;
            }
            case 35: {
                name = "舍生";
                break;
            }
        }
        return name;
    }
    
    public static int cortege_py_true(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int cid = req.getP1();
        final int pyid = req.getP2();
        final boolean flag = true;
        gpPack.setPage_id(1110);
        gpPack.setPage_type(1);
        gpPack.setTitle("仙宠初值培养");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(1110);
        gpPack.setRtn_p1(cid);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
        NPCBean npc = NPCLogic.getNpcInfo(cortege.getNpc_id());
        if (cortege != null && cortege.getRoleid() == ses.getRoleid()) {
            MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 349);
            if (pyid != 0) {
                final int r = 0;
                if (mgb == null || mgb.getNum() < 1) {
                    req.setP1(cid);
                    req.setP2(0);
                    return 2;
                }
                if (LockLogic.isLock(ses.getRoleid(), cid, 1)) {
                    req.setP1(cid);
                    req.setP2(0);
                    return 3;
                }
                if (pyid == 1 && req.getP3() == 1) {
                    RequestProcess.sendMsgBox_Sel(rps, "成长率已经是最优，你确定还要培养吗?", "确定", 11100, cid, 1, 0, 0, 0);
                    return 1;
                }
                if (pyid == 2 && req.getP3() == 1) {
                    RequestProcess.sendMsgBox_Sel(rps, "气血已经是最优，你确定还要培养吗?", "确定", 11100, cid, 2, 0, 0, 0);
                    return 1;
                }
                if (pyid == 3 && req.getP3() == 1) {
                    RequestProcess.sendMsgBox_Sel(rps, "法力已经是最优，你确定还要培养吗?", "确定", 11100, cid, 3, 0, 0, 0);
                    return 1;
                }
                if (pyid == 4 && req.getP3() == 1) {
                    RequestProcess.sendMsgBox_Sel(rps, "攻击已经是最优，你确定还要培养吗?", "确定", 11100, cid, 4, 0, 0, 0);
                    return 1;
                }
                if (pyid == 5 && req.getP3() == 1) {
                    RequestProcess.sendMsgBox_Sel(rps, "敏捷已经是最优，你确定还要培养吗?", "确定", 11100, cid, 5, 0, 0, 0);
                    return 1;
                }
                PubLogic.do_py(ses.getRoleid(), cid, pyid);
                cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
                mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 349);
            }
            int jjlc = 0;
            if (mgb != null) {
                jjlc = mgb.getNum();
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(15);
            gpibean.setContent("您现在有" + jjlc + "个炼妖石");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            npc = NPCLogic.getNpcInfo(cortege.getNpc_id());
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("仙宠:" + cortege.getName());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("我的仙宠");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("最优");
            gpibean.setIs_NewLine(2);
            gpPack.list.add(gpibean);
            boolean ff = false;
            if (CortegeLogic.isAllreadyAdd(ses.getRoleid(), cortege.getNpc_base_id()).equals("true")) {
                ff = true;
            }
            if (cortege.getSort() == 4 || cortege.getSort() == 3) {
                ff = true;
            }
            float czl_max = 0.0f;
            float czl_min = 0.0f;
            if (cortege.getSort() == 5) {
                if (cortege.getLvl() < 20) {
                    czl_max = Float.valueOf(new DecimalFormat("#.00").format(Math.round((npc.getCzl_ini_max() - 0.2f) * 100.0f) / 100.0f));
                    czl_min = Float.valueOf(new DecimalFormat("#.00").format(Math.round((npc.getCzl_ini_min() - 0.2f) * 100.0f) / 100.0f));
                }
                else if (cortege.getLvl() < 50 && cortege.getLvl() >= 20) {
                    czl_max = Float.valueOf(new DecimalFormat("#.00").format(Math.round((npc.getCzl_ini_max() - 0.1f) * 100.0f) / 100.0f));
                    czl_min = Float.valueOf(new DecimalFormat("#.00").format(Math.round((npc.getCzl_ini_min() - 0.1f) * 100.0f) / 100.0f));
                }
                else {
                    czl_max = npc.getCzl_ini_max();
                    czl_min = npc.getCzl_ini_min();
                }
            }
            else {
                czl_max = npc.getCzl_ini_max();
                czl_min = npc.getCzl_ini_min();
            }
            if (pyid == 1) {
                if (czl_max > czl_min) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("成长率:" + cortege.getCzl());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    if (ff) {
                        if (cortege.isZhen()) {
                            czl_max += 0.05f;
                        }
                        if (User.getTransformTimes(cortege.getRoletype()) == 1) {
                            czl_max += 0.1f;
                        }
                        czl_max = Float.valueOf(new DecimalFormat("#.00").format(czl_max));
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent(new StringBuilder(String.valueOf(czl_max)).toString());
                        gpibean.setIs_NewLine(2);
                        gpPack.list.add(gpibean);
                    }
                    else {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("封");
                        gpibean.setIs_NewLine(2);
                        gpPack.list.add(gpibean);
                    }
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("       ");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(62);
                    gpibean.setContent("培养");
                    gpibean.setAct_id(11100);
                    gpibean.setP1(cid);
                    gpibean.setP2(1);
                    if (cortege.getCzl() == czl_max && ff) {
                        gpibean.setP3(1);
                    }
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("成长率:" + cortege.getCzl());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(new StringBuilder(String.valueOf(npc.getCzl_ini_max())).toString());
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                }
            }
            if (pyid == 2) {
                if (npc.getHp_ini_max() > npc.getHp_ini_min()) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("气血:" + cortege.getHp_ini());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    if (ff) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent(new StringBuilder(String.valueOf(npc.getHp_ini_max())).toString());
                        gpibean.setIs_NewLine(2);
                        gpPack.list.add(gpibean);
                    }
                    else {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("封");
                        gpibean.setIs_NewLine(2);
                        gpPack.list.add(gpibean);
                    }
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("       ");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(62);
                    gpibean.setContent("培养");
                    gpibean.setAct_id(11100);
                    gpibean.setP1(cid);
                    gpibean.setP2(2);
                    if (cortege.getHp_ini() == npc.getHp_ini_max() && ff) {
                        gpibean.setP3(1);
                    }
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("气血:" + cortege.getHp_ini());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(new StringBuilder(String.valueOf(npc.getHp_ini_max())).toString());
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                }
            }
            if (pyid == 3) {
                if (npc.getMp_ini_max() > npc.getMp_ini_min()) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("法力:" + cortege.getMp_ini());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    if (ff) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent(new StringBuilder(String.valueOf(npc.getMp_ini_max())).toString());
                        gpibean.setIs_NewLine(2);
                        gpPack.list.add(gpibean);
                    }
                    else {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("封");
                        gpibean.setIs_NewLine(2);
                        gpPack.list.add(gpibean);
                    }
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("       ");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(62);
                    gpibean.setContent("培养");
                    gpibean.setAct_id(11100);
                    gpibean.setP1(cid);
                    gpibean.setP2(3);
                    if (cortege.getMp_ini() == npc.getMp_ini_max() && ff) {
                        gpibean.setP3(1);
                    }
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("法力:" + cortege.getMp_ini());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(new StringBuilder(String.valueOf(npc.getMp_ini_max())).toString());
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                }
            }
            if (pyid == 4) {
                if (npc.getAp_ini_max() > npc.getAp_ini_min()) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("攻击:" + cortege.getAp_ini());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    if (ff) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent(new StringBuilder(String.valueOf(npc.getAp_ini_max())).toString());
                        gpibean.setIs_NewLine(2);
                        gpPack.list.add(gpibean);
                    }
                    else {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("封");
                        gpibean.setIs_NewLine(2);
                        gpPack.list.add(gpibean);
                    }
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("       ");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(62);
                    gpibean.setContent("培养");
                    gpibean.setAct_id(11100);
                    gpibean.setP1(cid);
                    gpibean.setP2(4);
                    if (cortege.getAp_ini() == npc.getAp_ini_max() && ff) {
                        gpibean.setP3(1);
                    }
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("攻击:" + cortege.getAp_ini());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(new StringBuilder(String.valueOf(npc.getAp_ini_max())).toString());
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                }
            }
            if (pyid == 5) {
                if (npc.getSp_ini_max() > npc.getSp_ini_min()) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("敏捷:" + cortege.getSp_ini());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    if (ff) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent(new StringBuilder(String.valueOf(npc.getSp_ini_max())).toString());
                        gpibean.setIs_NewLine(2);
                        gpPack.list.add(gpibean);
                    }
                    else {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("封");
                        gpibean.setIs_NewLine(2);
                        gpPack.list.add(gpibean);
                    }
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("       ");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(62);
                    gpibean.setContent("培养");
                    gpibean.setAct_id(11100);
                    gpibean.setP1(cid);
                    gpibean.setP2(5);
                    if (cortege.getSp_ini() == npc.getSp_ini_max() && ff) {
                        gpibean.setP3(1);
                    }
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("敏捷:" + cortege.getSp_ini());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(new StringBuilder(String.valueOf(npc.getSp_ini_max())).toString());
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                }
            }
            final CortegeBean bestcortege = CortegeLogic.getBestCortegeInfo(npc.getBase_npc_id());
            if (bestcortege.getId() != 0 && TempLogic.getUserName(bestcortege.getRoleid()) != null && TempLogic.getUserName(bestcortege.getRoleid()).length() > 1) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("真" + bestcortege.getName() + "拥有者:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(TempLogic.getUserName(bestcortege.getRoleid()));
                gpibean.setAct_id(780);
                gpibean.setP1(bestcortege.getRoleid());
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(12);
            gpibean.setContent("您如果想开启最优数据,您必须先在山海经收集此类型仙宠");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(62);
            gpibean.setContent("查看我的其它仙宠");
            gpibean.setAct_id(1100);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_arming_info(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        synchronized (RequestAdjutant.synArming) {
            final GLN_Page_Pack gpPack = new GLN_Page_Pack();
            GLN_Page_Item_Bean gpibean = null;
            boolean flag = true;
            final int act_type = req.getP1();
            final int cortege_id = req.getP2();
            final int arming_id = req.getP3();
            final int loc_id = req.getP4();
            int accept_flag = 0;
            final int last_page = req.getP5();
            gpPack.setPage_id(4483);
            gpPack.setPage_type(1);
            gpPack.setTitle("物品介绍");
            gpPack.setImgId(0);
            gpPack.setPage_style(2);
            gpPack.setRtn_act_id(0);
            gpPack.setRtn_p1(0);
            gpPack.setRtn_p2(0);
            gpPack.setRtn_p3(0);
            gpPack.setRtn_p4(0);
            gpPack.setRtn_p5(0);
            switch (act_type) {
                case 0: {
                    gpPack.setRtn_act_id(last_page);
                    if (1108 == last_page) {
                        gpPack.setRtn_p1(1);
                        gpPack.setRtn_p2(cortege_id);
                        gpPack.setRtn_p3(loc_id);
                        gpPack.setRtn_p4(0);
                        gpPack.setRtn_p5(0);
                        break;
                    }
                    if (1009 == last_page) {
                        gpPack.setRtn_p1(cortege_id);
                        gpPack.setRtn_p2(0);
                        gpPack.setRtn_p3(0);
                        gpPack.setRtn_p4(0);
                        gpPack.setRtn_p5(0);
                        break;
                    }
                    System.out.println("CORTEGE ARMING DEBUG:RequestAdjutant.send_arming_info:invalid last page.");
                    break;
                }
                case 1: {
                    if (SanGuoUtil.SYS_IS_BUSY) {
                        RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
                        // monitorexit(RequestAdjutant.synArming)
                        return 1;
                    }
                    final CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cortege_id);
                    if (cortege == null) {
                        flag = false;
                        req.setP1(cortege_id);
                        req.setP2(0);
                        req.setP3(0);
                        req.setP4(0);
                        req.setP5(0);
                        RequestProcess.sendMsgBox(rps, "系统繁忙,请您稍后再试");
                        // monitorexit(RequestAdjutant.synArming)
                        return 2;
                    }
                    final int rtn = CortegeLogic.checkCortegeArmingAndBook(ses.getRoleid(), cortege_id, cortege.getLvl(), cortege.getRoletype());
                    if (rtn == -1) {
                        flag = false;
                        req.setP1(cortege_id);
                        req.setP2(0);
                        req.setP3(0);
                        req.setP4(0);
                        req.setP5(0);
                        RequestProcess.sendMsgBox(rps, "仙宠身上装备异常,请重新装备");
                        // monitorexit(RequestAdjutant.synArming)
                        return 2;
                    }
                    if (rtn == -2) {
                        flag = false;
                        req.setP1(cortege_id);
                        req.setP2(0);
                        req.setP3(0);
                        req.setP4(0);
                        req.setP5(0);
                        RequestProcess.sendMsgBox(rps, "系统繁忙,请您稍后再试");
                        // monitorexit(RequestAdjutant.synArming)
                        return 2;
                    }
                    if (rtn == 1) {
                        CortegeArmingLogic.equip(ses.getRoleid(), cortege_id, arming_id, loc_id);
                        req.setP1(cortege_id);
                        req.setP2(0);
                        req.setP3(0);
                        req.setP4(0);
                        req.setP5(0);
                        send_mycortegeinfo(req, rps, ses);
                        // monitorexit(RequestAdjutant.synArming)
                        return 1;
                    }
                }
                case 2: {
                    if (SanGuoUtil.SYS_IS_BUSY) {
                        RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
                        // monitorexit(RequestAdjutant.synArming)
                        return 1;
                    }
                    if (LockLogic.isLock(ses.getRoleid(), cortege_id, 1) && ses.getAttribute("checked_tmp_lock") == null) {
                        ses.setAttribute("tmp_unlock_p1", (Object)req.getP1());
                        ses.setAttribute("tmp_unlock_p2", (Object)req.getP2());
                        ses.setAttribute("tmp_unlock_p3", (Object)req.getP3());
                        ses.setAttribute("tmp_unlock_p4", (Object)req.getP4());
                        ses.setAttribute("tmp_unlock_p5", (Object)req.getP5());
                        ses.setAttribute("tmp_unlock_rtn1", (Object)0);
                        ses.setAttribute("tmp_unlock_rtn2", (Object)0);
                        ses.setAttribute("tmp_unlock_rtn3", (Object)0);
                        ses.setAttribute("tmp_unlock_rtn4", (Object)0);
                        ses.setAttribute("tmp_unlock_rtn5", (Object)0);
                        req.setP5(4483);
                        req.setP4(0);
                        req.setP3(1);
                        req.setP2(cortege_id);
                        req.setP1(0);
                        RequestInn.send_inn_tmp_unlock(req, rps, ses);
                        // monitorexit(RequestAdjutant.synArming)
                        return 1;
                    }
                    accept_flag = req.getP5();
                    if (accept_flag == 0) {
                        RequestProcess.sendMsgBox_Sel_Type3(rps, "没收装备会使该仙宠忠诚度降为0", "确定", 4483, 2, cortege_id, arming_id, loc_id, 1, "取消", 4483, 0, cortege_id, arming_id, loc_id, 0);
                        // monitorexit(RequestAdjutant.synArming)
                        return 1;
                    }
                    ses.removeAttribute("checked_tmp_lock");
                    CortegeArmingLogic.remove(ses.getRoleid(), cortege_id, arming_id);
                    req.setP1(cortege_id);
                    req.setP2(0);
                    req.setP3(0);
                    req.setP4(0);
                    req.setP5(0);
                    send_mycortegeinfo(req, rps, ses);
                    // monitorexit(RequestAdjutant.synArming)
                    return 1;
                }
                default: {
                    System.out.println("CORTEGE ARMING DEBUG:RequestAdjutant.send_arming_info:invalid act type = " + act_type);
                    break;
                }
            }
            final Arming_Bean arming = ArmingLogic.getArmingBeanByID(arming_id);
            if (arming == null) {
                RequestProcess.sendMsgBox(rps, "您没有这个物品");
                rps.bufHT.put(600, gpPack);
                // monitorexit(RequestAdjutant.synArming)
                return 1;
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("名称:" + arming.getName());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("等级:" + arming.getLevel());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("负重:" + arming.getWeight());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            if (!arming.getXG().equals("")) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("效果:" + arming.getXG());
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
            gpibean.setContent("   " + arming.getDesc());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            final int s_bsk = 3 - arming.getXq_count();
            if (s_bsk == 0) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(12);
                gpibean.setContent("注：宝石镶嵌不会出现相同id,请不要购买异常装备,避免蒙受损失。");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                if (arming.getXq_1() != 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("宝石1id:" + arming.getXq_1());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                if (arming.getXq_2() != 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("宝石2id:" + arming.getXq_2());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                if (arming.getXq_3() != 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("宝石3id:" + arming.getXq_3());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("宝石孔:已满");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                if (arming.getXq_count() > 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(12);
                    gpibean.setContent("注：宝石镶嵌不会出现相同id,请不要购买异常装备,避免蒙受损失。");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                if (arming.getXq_1() != 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("宝石1id:" + arming.getXq_1());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                if (arming.getXq_2() != 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("宝石2id:" + arming.getXq_2());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                if (arming.getXq_3() != 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("宝石3id:" + arming.getXq_3());
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                if (arming.getXq_count() > 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("剩余宝石孔:" + s_bsk);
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
            if (arming.getC_user() != 0) {
                final String user_name = RoleLogic.getRoleName(arming.getC_user());
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("制作人:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(76);
                gpibean.setContent(user_name);
                gpibean.setIs_NewLine(0);
                gpibean.setAct_id(1020);
                gpibean.setP1(arming.getC_user());
                gpPack.list.add(gpibean);
            }
            final Arming_Bean cortege_arming = CortegeArmingLogic.getCortegeArmingByAID(cortege_id, arming_id);
            if (cortege_arming == null) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("装备");
                gpibean.setIs_NewLine(1);
                gpibean.setAct_id(4483);
                gpibean.setP1(1);
                gpibean.setP2(cortege_id);
                gpibean.setP3(arming_id);
                gpibean.setP4(loc_id);
                gpPack.list.add(gpibean);
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(57);
                gpibean.setContent("没收");
                gpibean.setIs_NewLine(1);
                gpibean.setAct_id(4483);
                gpibean.setP1(2);
                gpibean.setP2(cortege_id);
                gpibean.setP3(arming_id);
                gpibean.setP4(loc_id);
                gpPack.list.add(gpibean);
            }
            if (flag) {
                rps.bufHT.put(600, gpPack);
            }
            // monitorexit(RequestAdjutant.synArming)
            return 1;
        }
    }
}
