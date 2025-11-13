package com.game.xiyou.sky_module;

import com.game.xiyou.Constant;
import com.game.xiyou.SanGuoUtil;
import com.game.xiyou.bean.Arming_Bean;
import com.game.xiyou.bean.Goods_Bean;
import com.game.xiyou.bean.MyGoodsBean;
import com.game.xiyou.bean.SiteBean;
import com.game.xiyou.bean.StoneBean;
import com.game.xiyou.bean.UserRole;
import com.game.xiyou.bean.VipRoleInfo;
import com.game.xiyou.db.ArmingDAO;
import com.game.xiyou.db.BankDAO;
import com.game.xiyou.logic.ArmingLogic;
import com.game.xiyou.logic.ArmingShopLogic;
import com.game.xiyou.logic.BdSilverLogic;
import com.game.xiyou.logic.BourseLogic;
import com.game.xiyou.logic.ChatLogic;
import com.game.xiyou.logic.ForgeLogic;
import com.game.xiyou.logic.Goods_Logic;
import com.game.xiyou.logic.TempLogic;
import com.game.xiyou.logic.User;
import com.game.xiyou.logic.VipLogic;
import com.game.xiyou.manager.Session;
import com.game.xiyou.mtk.bean.GLN_List_Page_Item_Bean;
import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
import com.game.xiyou.mtk.bean.GLN_TAB;
import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
public class RequestMarket
{
    private static byte[] bug_goods;
    
    static {
        RequestMarket.bug_goods = new byte[1];
    }
    
    public static int send_market_index(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        gpPack.setPage_id(1260);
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
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(62);
        gpibean.setContent("云游商人");
        gpibean.setAct_id(1261);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(62);
        gpibean.setContent("铁匠铺");
        gpibean.setAct_id(1262);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(62);
        gpibean.setContent("武器店");
        gpibean.setAct_id(1263);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(62);
        gpibean.setContent("跳蚤市场");
        gpibean.setAct_id(1264);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(62);
        gpibean.setContent("当铺");
        gpibean.setAct_id(2075);
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_shop_zh_shop_index(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        boolean flag = true;
        gpPack.setPage_id(1261);
        gpPack.setPage_type(2);
        gpPack.setTitle("云游商人");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        if (site.existShop()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(62);
            gpibean.setContent("购买物品");
            gpibean.setAct_id(1265);
            gpibean.setP1(4);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(62);
            gpibean.setContent("物品回收");
            gpibean.setAct_id(1266);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        else {
            flag = false;
            RequestProcess.send_to_site(req, rps, ses, site);
        }
        if (site.getId() != 2) {
            gpPack.setRtn_act_id(1260);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_shop_zh_goods_list(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
        GLN_TAB tab = new GLN_TAB();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
        ArrayList<GLN_Page_Item_Bean> itemlist = new ArrayList<GLN_Page_Item_Bean>();
        GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
        final ArrayList<GLN_TAB> tablist = new ArrayList<GLN_TAB>();
        final int type = req.getP1();
        boolean flag = true;
        gpPack.setPage_id(1265);
        gpPack.setPage_type(2);
        gpPack.setTitle("云游商人");
        gpPack.setImgId(0);
        gpPack.setPage_style(2);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        int buy_type = req.getP2();
        if (buy_type < 1 || buy_type > 2) {
            buy_type = 1;
        }
        final SiteBean site = User.getUserCurSite(ses.getSid());
        if (site.existShop()) {
            if (!SanGuoUtil.playerCanUseBinDingSilver(ses)) {
                tab = new GLN_TAB();
                tab.setPage_type(5);
                tab.setPage_style(3);
                ArrayList<Goods_Bean> list = new ArrayList<Goods_Bean>();
                if (type == 4) {
                    list = (ArrayList<Goods_Bean>)BourseLogic.getShopGoodsList(type, site.getId(), 3);
                }
                if (list.size() == 0) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean2 = new GLN_Page_Item_Bean();
                    itemlist = new ArrayList<GLN_Page_Item_Bean>();
                    gpibean2.setType(10);
                    gpibean2.setContent("暂时没有商品.");
                    gpibean2.setIs_NewLine(1);
                    itemlist.add(gpibean2);
                    gpibean.setItem((ArrayList)itemlist);
                    gpibean.setShow(1);
                    gpibean.setSrc_id(0);
                    gpibean.setRoletype(0);
                    gpibean.setName(" ");
                    gpibean.setDescr(" ");
                    gpibean.setR(0);
                    gpibean.setG(0);
                    gpibean.setB(0);
                    tab.list.add(gpibean);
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
                        gpibean2 = new GLN_Page_Item_Bean();
                        itemlist = new ArrayList<GLN_Page_Item_Bean>();
                        gpibean2.setType(10);
                        gpibean2.setContent("更多");
                        gpibean2.setIs_NewLine(1);
                        itemlist.add(gpibean2);
                        gpibean.setItem((ArrayList)itemlist);
                        act = new GLN_List_Page_Item_Bean();
                        act.setName("更多");
                        act.setAct_id(1265);
                        act.setP1(type);
                        act.setP5(pageid + 1);
                        gpibean.button.add(act);
                        gpibean.setShow(1);
                        gpibean.setSrc_id(0);
                        gpibean.setRoletype(0);
                        gpibean.setName(" ");
                        gpibean.setDescr(" ");
                        gpibean.setR(0);
                        gpibean.setG(0);
                        gpibean.setB(0);
                        tab.list.add(gpibean);
                    }
                    int i;
                    for (int pAGE_COUNT = 80, start = i = pAGE_COUNT * pageid; i < start + pAGE_COUNT && i < list.size(); ++i) {
                        final Goods_Bean bean = list.get(i);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean2 = new GLN_Page_Item_Bean();
                        itemlist = new ArrayList<GLN_Page_Item_Bean>();
                        gpibean2.setType(10);
                        gpibean2.setContent(String.valueOf(bean.getName()) + "(" + bean.getBuy_price() + ")");
                        gpibean2.setIs_NewLine(1);
                        itemlist.add(gpibean2);
                        gpibean.setItem((ArrayList)itemlist);
                        act = new GLN_List_Page_Item_Bean();
                        act.setName("详细");
                        act.setAct_id(1267);
                        act.setP1(bean.getId());
                        act.setP2(type);
                        gpibean.button.add(act);
                        act = new GLN_List_Page_Item_Bean();
                        act.setName("购买");
                        act.setAct_id(1268);
                        act.setP1(bean.getId());
                        act.setP2(type);
                        gpibean.button.add(act);
                        gpibean.setShow(1);
                        gpibean.setSrc_id(bean.getPic() + 200000);
                        gpibean.setRoletype(0);
                        gpibean.setName(bean.getName());
                        gpibean.setDescr(bean.getDescr());
                        gpibean.setR(250);
                        gpibean.setG(180);
                        gpibean.setB(0);
                        tab.list.add(gpibean);
                    }
                }
                tablist.add(tab);
                gpPack.list = tablist;
            }
            else {
                gpPack.setPage_tab(buy_type);
                gpPack.list = RequestTab.send_shop_zh_goods_list(req, rps, ses, type);
            }
        }
        else {
            flag = false;
            RequestProcess.send_to_site(req, rps, ses, site);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_shop_zh_direct_buy(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int goodsid = req.getP1();
        final int type = req.getP2();
        boolean flag = true;
        gpPack.setPage_id(1268);
        gpPack.setPage_type(1);
        gpPack.setTitle("云游商人");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1265);
        gpPack.setRtn_p1(type);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        if (site.existShop()) {
            final Goods_Bean bean = BourseLogic.getGoodsBean(goodsid, site.getId());
            if (bean == null) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "对不起,物品不存在!");
            }
            else {
                final int weight = bean.getWeight();
                if (req.getP3() == 99) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(15);
                    gpibean.setContent("携带绑定银:" + BdSilverLogic.getUserBinDingMoney(ses.getRoleid()) + "两");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                else {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(15);
                    gpibean.setContent("携带银:" + TempLogic.getUserMoney(ses.getRoleid()) + "两");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("物品:" + bean.getName());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("当前价:" + bean.getBuy_price() + "两");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("等级:" + bean.getLevel());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("负重:+" + bean.getWeight());
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("介绍:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(20);
                gpibean.setContent("   " + bean.getDescr());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("购买数量:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(35);
                gpibean.setContent("1");
                gpibean.setP1(3);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(53);
                gpibean.setContent("确定购买");
                gpibean.setAct_id(1269);
                gpibean.setP1(goodsid);
                gpibean.setP2(weight);
                gpibean.setP3(req.getP3());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        else {
            flag = false;
            RequestProcess.send_to_site(req, rps, ses, site);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_shop_zh_direct_buy_do(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final int goodsid = req.getP1();
        final int weight = req.getP2();
        int count = 0;
        try {
            count = Integer.parseInt(req.getP_str1().trim());
        }
        catch (Exception ex) {}
        boolean flag = true;
        gpPack.setPage_id(1269);
        gpPack.setPage_type(1);
        gpPack.setTitle("云游商人");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1265);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        if (site.existShop()) {
            final int user_id = ses.getRoleid();
            if (TempLogic.getUserSpace(ses.getSid()) < weight * count) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "您的负重不够,无法携带想要购买的物品");
            }
            else {
                if (count > 0 && count <= 999) {
                    int user_money = 0;
                    if (req.getP3() == 99) {
                        user_money = BdSilverLogic.getUserBinDingMoney(user_id);
                    }
                    else {
                        user_money = TempLogic.getUserMoney(user_id);
                    }
                    final String rtn = direct_buy(user_id, site.getId(), goodsid, count, user_money, 3, req.getP3());
                    flag = false;
                    req.setP1(4);
                    RequestProcess.sendMsgBox(rps, rtn);
                    return 2;
                }
                flag = false;
                RequestProcess.sendMsgBox(rps, "输入数量错误,请返回重新输入");
            }
        }
        else {
            flag = false;
            RequestProcess.send_to_site(req, rps, ses, site);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_shop_zh_goods_detail(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int goodsid = req.getP1();
        final int type = req.getP2();
        boolean flag = true;
        gpPack.setPage_id(1267);
        gpPack.setPage_type(1);
        gpPack.setTitle("云游商人");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1265);
        gpPack.setRtn_p1(type);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        if (site.existShop()) {
            final Goods_Bean bean = BourseLogic.getGoodsBean(goodsid, site.getId());
            if (bean == null || type != 4) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "对不起,物品不存在!");
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("名称:" + bean.getName());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(80);
                gpibean.setContent(new StringBuilder().append(200000 + bean.getPic()).toString());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("当前价格:" + bean.getBuy_price() + "两");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("等级:" + bean.getLevel());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("重量:" + bean.getWeight());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("介绍:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(20);
                gpibean.setContent("   " + bean.getDescr());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(53);
                gpibean.setContent("购买");
                gpibean.setAct_id(1268);
                gpibean.setP1(goodsid);
                gpibean.setP2(type);
                gpibean.setP3(req.getP3());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        else {
            flag = false;
            RequestProcess.send_to_site(req, rps, ses, site);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_shop_zh_sell_goods_sel(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        boolean flag = true;
        gpPack.setPage_id(1266);
        gpPack.setPage_type(9);
        gpPack.setTitle("云游商人");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        if (site.existShop()) {
            ArrayList<MyGoodsBean> list = null;
            list = (ArrayList<MyGoodsBean>)BourseLogic.getUserSellGoodsList(ses.getRoleid(), 3, site.getId());
            if (list.size() == 0) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "暂时没有可供应的商品");
            }
            else {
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
                    gpibean.setAct_id(1266);
                    gpibean.setP5(pageid + 1);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                int i;
                for (int pAGE_COUNT = 100, start = i = pAGE_COUNT * pageid; i < start + pAGE_COUNT; ++i) {
                    if (i >= list.size()) {
                        break;
                    }
                    final MyGoodsBean bean = list.get(i);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(String.valueOf(bean.getName()) + "(" + bean.getNum() + "个)");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("    ");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(62);
                    gpibean.setContent("选定");
                    gpibean.setAct_id(1270);
                    gpibean.setP1(bean.getId());
                    gpibean.setP2(2);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
        }
        else {
            flag = false;
            RequestProcess.send_to_site(req, rps, ses, site);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_shop_zh_sell_goods(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int goodsid = req.getP1();
        final int type = req.getP2();
        boolean flag = true;
        gpPack.setPage_id(1270);
        gpPack.setPage_type(1);
        gpPack.setTitle("云游商人");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        if (site.existShop()) {
            final Goods_Bean bean = BourseLogic.getGoodsBean(goodsid, site.getId());
            if (bean != null) {
                final int weight = bean.getWeight();
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("物品:" + bean.getName());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(80);
                gpibean.setContent(new StringBuilder().append(200000 + bean.getPic()).toString());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("当前价格:" + bean.getHs_price() + "两");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("回收数量:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(35);
                gpibean.setContent("1");
                gpibean.setP1(3);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(53);
                gpibean.setContent("确定回收");
                gpibean.setAct_id(1271);
                gpibean.setP1(goodsid);
                gpibean.setP2(type);
                gpibean.setP3(weight);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                flag = false;
                RequestProcess.sendMsgBox(rps, "所选商品不存在!");
            }
        }
        else {
            flag = false;
            RequestProcess.send_to_site(req, rps, ses, site);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_shop_zh_create_order_do(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final int goodsid = req.getP1();
        final int type = req.getP2();
        int count = 0;
        try {
            count = Integer.parseInt(req.getP_str1().trim());
        }
        catch (Exception ex) {}
        boolean flag = true;
        gpPack.setPage_id(1271);
        gpPack.setPage_type(1);
        gpPack.setTitle("云游商人");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        if (site.existShop()) {
            final int user_id = ses.getRoleid();
            final Goods_Bean bean = BourseLogic.getGoodsBean(goodsid, site.getId());
            final int price = bean.getHs_price();
            int rtn = 0;
            if (count <= 0 || count > 999) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "您输入数量错误,请返回重新输入");
            }
            else if (type == 2) {
                rtn = sell_goods(user_id, site.getId(), goodsid, count, price, 2, 3, ses.getSid());
                if (rtn == 1) {
                    flag = false;
                    req.setP1(0);
                    req.setP2(0);
                    req.setP3(0);
                    req.setP_str1("");
                    RequestProcess.sendMsgBox(rps, "您已成功以单价" + price + "两回收了" + count + "个" + bean.getName() + "!得到货款" + price * count);
                    return 2;
                }
                if (rtn == -2) {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "您输入的数量大于您的所携带的数量,请返回重新输入");
                }
            }
        }
        else {
            flag = false;
            RequestProcess.send_to_site(req, rps, ses, site);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static String direct_buy(final int user_id, final int site, final int gid, final int count, final int user_money, final int shop_type, final int buy_type) {
        synchronized (RequestMarket.bug_goods) {
            String rtn = "";
            final Session ses = Session.getSession(user_id);
            if (ses == null) {
                // monitorexit(RequestMarket.bug_goods)
                return "提交失败,请重试";
            }
            if (ses.getAttribute("lastbuytime") != null) {
                final long lastbuytime = (System.currentTimeMillis() - (long)ses.getAttribute("lastbuytime")) / 1000L;
                if (lastbuytime < 3L) {
                    // monitorexit(RequestMarket.bug_goods)
                    return "操作过于频繁,请稍后再试!";
                }
            }
            long laststalltime = 0L;
            try {
                laststalltime = (long)ses.getAttribute("stallbuytime");
            }
            catch (Exception ex) {}
            if (System.currentTimeMillis() - laststalltime < 10000L) {
                // monitorexit(RequestMarket.bug_goods)
                return "操作过于频繁,请稍后再试!";
            }
            final Goods_Bean gb = Goods_Logic.getGoodsInfo(gid);
            if (user_money < 0) {
                // monitorexit(RequestMarket.bug_goods)
                return "您的资金不足.";
            }
            // monitorenter(intern = new StringBuilder(String.valueOf(ses.getRoleid())).toString().intern())
            try {
                if (buy_type == 99) {
                    if (BdSilverLogic.getUserBinDingMoney(user_id) < gb.getBuy_price() * count) {
                        // monitorexit(intern)
                        // monitorexit(RequestMarket.bug_goods)
                        return "您的绑定银余额不足无法购买!";
                    }
                }
                else if (TempLogic.getUserMoney(user_id) < gb.getBuy_price() * count) {
                    // monitorexit(intern)
                    // monitorexit(RequestMarket.bug_goods)
                    return "您的现金余额不足无法购买!";
                }
                if (gb == null) {
                    // monitorexit(intern)
                    // monitorexit(RequestMarket.bug_goods)
                    return rtn = "所选物品不存在";
                }
                if (!BourseLogic.can_Buy_Goods(gid, site)) {
                    // monitorexit(intern)
                    // monitorexit(RequestMarket.bug_goods)
                    return "所选商品不存在.";
                }
                final Goods_Bean goods = BourseLogic.getGoodsBean(gid, site);
                final String goodsname = goods.getName();
                ses.setAttribute("lastbuytime", (Object)System.currentTimeMillis());
                if (buy_type == 99) {
                    BdSilverLogic.userAddBdSliver(user_id, 0 - gb.getBuy_price() * count, 1, gid, count);
                    BdSilverLogic.userAddBinDingGoods(user_id, gid, count, 1);
                    rtn = "您已成功.以单价" + gb.getBuy_price() + "两购买了" + count + "个" + goodsname + ",";
                    rtn = String.valueOf(rtn) + "您还剩下绑定银" + BdSilverLogic.getUserBinDingMoney(user_id) + "两";
                }
                else {
                    TempLogic.userAddMoney(user_id, 0 - gb.getBuy_price() * count, 1, gid, count);
                    Goods_Logic.userAddGoods(user_id, gid, count, 1);
                    rtn = "您已成功.以单价" + gb.getBuy_price() + "两购买了" + count + "个" + goodsname + ",";
                    rtn = String.valueOf(rtn) + "您还剩下" + TempLogic.getUserMoney(user_id) + "两";
                }
                BourseLogic.clearOrderBuf(gid, site);
                BourseLogic.clearOrderBufByUser(user_id, site, shop_type);
            }
            // monitorexit(intern)
            finally {}
            // monitorexit(RequestMarket.bug_goods)
            return rtn;
        }
    }
    
    public static int sell_goods(final int user_id, final int site, final int gid, final int count, final int price, final int type, final int shop_type, final String sid) {
        int rtn = -5;
        final Session ses = Session.getSession(sid);
        if (ses == null) {
            return rtn;
        }
        if (ses.getAttribute("lastselltime") != null) {
            final long lastbuytime = (System.currentTimeMillis() - (long)ses.getAttribute("lastselltime")) / 1000L;
            if (lastbuytime < 3L) {
                return -4;
            }
        }
        final StringBuilder sb = new StringBuilder(String.valueOf(ses.getRoleid()));
        synchronized (sb.toString().intern()) {
            if (type == 2 && Goods_Logic.getUserGoodsCount(user_id, gid) < count) {
                // monitorexit(sb.toString().intern())
                return -2;
            }
            try {
                final int r = Goods_Logic.userAddGoods(user_id, gid, -count, 30);
                if (r != 1) {
                    // monitorexit(sb.toString().intern())
                    return -2;
                }
                TempLogic.userAddMoney(user_id, count * price, 1, gid, count);
                ses.setAttribute("lastselltime", (Object)System.currentTimeMillis());
                rtn = 1;
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }
        // monitorexit(sb.toString().intern())
        BourseLogic.clearOrderBuf(gid, site);
        BourseLogic.clearOrderBufByUser(user_id, site, shop_type);
        return rtn;
    }
    
    public static int send_forging_index(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        boolean flag = true;
        gpPack.setPage_id(1262);
        gpPack.setPage_type(9);
        gpPack.setTitle("铁匠铺");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        if (site.existForge()) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(62);
            gpibean.setContent("打造装备");
            gpibean.setAct_id(1272);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(62);
            gpibean.setContent("回收宝石");
            gpibean.setAct_id(1273);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(62);
            gpibean.setContent("合成宝石");
            gpibean.setAct_id(1274);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(62);
            gpibean.setContent("合成矿石");
            gpibean.setAct_id(1275);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(62);
            gpibean.setContent("购买矿石");
            gpibean.setAct_id(1276);
            gpibean.setP1(5);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(62);
            gpibean.setContent("物品回收");
            gpibean.setAct_id(1277);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        else {
            flag = false;
            RequestProcess.send_to_site(req, rps, ses, site);
        }
        if (site.getId() != 2) {
            gpPack.setRtn_act_id(1260);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_forging_type(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
        final GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final GLN_List_Page_Item_Bean bean = new GLN_List_Page_Item_Bean();
        int type = req.getP1();
        final boolean flag = true;
        gpPack.setPage_id(1272);
        gpPack.setPage_type(9);
        gpPack.setTitle("打造装备");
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
        if (type < 1 || type > 6) {
            type = 4;
        }
        if (type != 0) {
            gpPack.setPage_tab(type);
        }
        final SiteBean site = User.getUserCurSite(ses.getSid());
        gpPack.list = RequestTab.forging_tab(req, rps, ses);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_forging_type2(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        int type = req.getP1();
        boolean flag = true;
        gpPack.setPage_id(1278);
        gpPack.setPage_type(9);
        gpPack.setTitle("打造装备");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1272);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        if (site.existForge()) {
            if (type > 6 || type < 1) {
                type = 1;
            }
            if (type == 4 || type == 5 || type == 6) {
                req.setP1(type);
                req.setP2(6);
                return 2;
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("请选择打造" + ArmingShopLogic.type_names[type - 1] + "的类型:");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(62);
            gpibean.setContent("气血型");
            gpibean.setAct_id(1279);
            gpibean.setP1(type);
            gpibean.setP2(2);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(62);
            gpibean.setContent("法力型");
            gpibean.setAct_id(1279);
            gpibean.setP1(type);
            gpibean.setP2(3);
            gpibean.setIs_NewLine(2);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(62);
            gpibean.setContent("力量型");
            gpibean.setAct_id(1279);
            gpibean.setP1(type);
            gpibean.setP2(1);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(62);
            gpibean.setContent("敏捷型");
            gpibean.setAct_id(1279);
            gpibean.setP1(type);
            gpibean.setP2(4);
            gpibean.setIs_NewLine(2);
            gpPack.list.add(gpibean);
            if (type != 1) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(62);
                gpibean.setContent("平衡型");
                gpibean.setAct_id(1279);
                gpibean.setP1(type);
                gpibean.setP2(5);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        else {
            flag = false;
            RequestProcess.send_to_site(req, rps, ses, site);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_forging_list(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        int type = req.getP1();
        final int base = req.getP2();
        boolean flag = true;
        gpPack.setPage_id(1279);
        gpPack.setPage_type(9);
        gpPack.setTitle("打造装备");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1272);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        if (site.existArm()) {
            if (type > 6 || type < 1) {
                type = 1;
            }
            final ArrayList<Arming_Bean> list = (ArrayList<Arming_Bean>)ForgeLogic.getArmingList(type, base);
            if (list.size() == 0) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "暂时没有此类装备可以打造");
            }
            else {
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
                    gpibean.setAct_id(1279);
                    gpibean.setP1(type);
                    gpibean.setP2(base);
                    gpibean.setP5(pageid + 1);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                int i;
                for (int pAGE_COUNT = 100, start = i = pAGE_COUNT * pageid; i < pAGE_COUNT + start; ++i) {
                    if (i >= list.size()) {
                        break;
                    }
                    final Arming_Bean bean = list.get(i);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(bean.getName());
                    gpibean.setAct_id(1280);
                    gpibean.setP1(bean.getId());
                    gpibean.setP2(type);
                    gpibean.setP3(base);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("   ");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(62);
                    gpibean.setContent("打造");
                    gpibean.setAct_id(1281);
                    gpibean.setP1(bean.getId());
                    gpibean.setP2(type);
                    gpibean.setP3(base);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
        }
        else {
            flag = false;
            RequestProcess.send_to_site(req, rps, ses, site);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_forging_detail(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int armingid = req.getP1();
        final int type = req.getP2();
        final int base = req.getP3();
        boolean flag = true;
        gpPack.setPage_id(1280);
        gpPack.setPage_type(1);
        gpPack.setTitle("打造装备");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1272);
        gpPack.setRtn_p1(type);
        gpPack.setRtn_p2(base);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        if (site.existForge()) {
            final Arming_Bean ab = ForgeLogic.getArmingDetail(armingid);
            if (ab != null) {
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
                gpibean.setContent("名称:" + ab.getName());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("等级:" + ab.getLevel());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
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
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("五行:随机");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("效果:" + ab.getXG());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("负重:" + ab.getWeight());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                String str_need = ab.getNeed(ses.getSid());
                str_need = str_need.replace("<br/>", "");
                if (!str_need.equals("")) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("佩带所需条件:" + str_need);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                final int price = ForgeLogic.getForgePrice(ab.getLevel());
                String str = new String();
                if (ab.getType() == 2 || ab.getType() == 3) {
                    str = "打造" + ab.getName() + "需花费" + price + "银两,消耗1个" + ab.getLevel() + "级铁";
                }
                if (ab.getType() == 1 || ab.getType() == 6) {
                    str = "打造" + ab.getName() + "需花费" + price + "银两,消耗1个" + ab.getLevel() + "级银";
                }
                if (ab.getType() == 4 || ab.getType() == 5) {
                    str = "打造" + ab.getName() + "需花费" + price + "银两,消耗1个" + ab.getLevel() + "级金";
                }
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(12);
                gpibean.setContent(str);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(62);
                gpibean.setContent("确定打造");
                gpibean.setAct_id(1282);
                gpibean.setP1(armingid);
                gpibean.setP2(type);
                gpibean.setP3(base);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        else {
            flag = false;
            RequestProcess.send_to_site(req, rps, ses, site);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_forging_detail2(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final int armingid = req.getP1();
        final int type = req.getP2();
        final int base = req.getP3();
        boolean flag = true;
        gpPack.setPage_id(1281);
        gpPack.setPage_type(1);
        gpPack.setTitle("打造装备");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        if (site.existForge()) {
            final Arming_Bean ab = ForgeLogic.getArmingDetail(armingid);
            if (ab != null) {
                final int price = ForgeLogic.getForgePrice(ab.getLevel());
                String str = new String();
                if (ab.getType() == 2 || ab.getType() == 3) {
                    str = "打造" + ab.getName() + "需花费" + price + "银两,消耗1个" + ab.getLevel() + "级铁";
                }
                if (ab.getType() == 1 || ab.getType() == 6) {
                    str = "打造" + ab.getName() + "需花费" + price + "银两,消耗1个" + ab.getLevel() + "级银";
                }
                if (ab.getType() == 4 || ab.getType() == 5) {
                    if (ab.getType() == 4) {
                        str = "打造" + ab.getName() + "需花费" + price + "银两,消耗1个" + ab.getLevel() + "级金,随机五行";
                    }
                    else {
                        str = "打造" + ab.getName() + "需花费" + price + "银两,消耗1个" + ab.getLevel() + "级金";
                    }
                }
                flag = false;
                RequestProcess.sendMsgBox_Sel(rps, str, "确定打造", 1282, armingid, type, base, 0, 0);
            }
        }
        else {
            flag = false;
            RequestProcess.send_to_site(req, rps, ses, site);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static synchronized int send_forging_make(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int armingid = req.getP1();
        final int type = req.getP2();
        final int base = req.getP3();
        boolean flag = true;
        gpPack.setPage_id(1282);
        gpPack.setPage_type(1);
        gpPack.setTitle("铁匠铺");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1272);
        gpPack.setRtn_p1(type);
        gpPack.setRtn_p2(base);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        if (site.existForge()) {
            final Arming_Bean ab = ForgeLogic.getArmingDetail(armingid);
            if (ab != null) {
                if (ab.getId() >= 545 && ab.getId() <= 574) {
                    RequestProcess.sendMsgBox(rps, "您的操作有误，请您正常游戏，您的ID已经记录到黑名单中");
                    return 1;
                }
                final int temp = Goods_Logic.createTempGoodsInfo(ses.getRoleid(), ab.getId());
                if (temp == 0) {
                    RequestProcess.sendMsgBox(rps, "您的操作有误，请稍后再试");
                    return 1;
                }
                if (ses.getAttribute("forging_arming_time") != null) {
                    final long time = (System.currentTimeMillis() - (long)ses.getAttribute("forging_arming_time")) / 1000L;
                    if (time < 5L) {
                        RequestProcess.sendMsgBox(rps, String.valueOf(5L - time) + "秒后才可继续打造装备!");
                        return 1;
                    }
                }
                ses.setAttribute("forging_arming_time", (Object)System.currentTimeMillis());
                final int new_id = ForgeLogic.forgeMakeArming(ab.getId(), 1, ses.getRoleid(), ses.getSid(), new Random().nextInt(5));
                Goods_Logic.deleteTempGoodsInfo(ses.getRoleid(), ab.getId());
                final int price = ForgeLogic.getForgePrice(ab.getLevel());
                String goodsname = new String();
                if (ab.getType() == 2 || ab.getType() == 3) {
                    goodsname = "铁矿";
                }
                if (ab.getType() == 1 || ab.getType() == 6) {
                    goodsname = "银矿";
                }
                if (ab.getType() == 4 || ab.getType() == 5) {
                    goodsname = "金矿";
                }
                if (new_id > 0) {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "装备打造成功,消耗了1个" + ab.getLevel() + "级" + goodsname + "和" + price + "银两");
                    req.setP1(type);
                    req.setP2(base);
                    send_forging_type(req, rps, ses);
                }
                else {
                    if (new_id == -1) {
                        flag = false;
                        RequestProcess.sendMsgBox(rps, "您没有1个" + ab.getLevel() + "级" + goodsname + ",无法打造" + ab.getName());
                    }
                    if (new_id == -2) {
                        flag = false;
                        RequestProcess.sendMsgBox(rps, "您的负重不够,无法打造" + ab.getName());
                    }
                    if (new_id == -3) {
                        flag = false;
                        RequestProcess.sendMsgBox(rps, "您没有" + price + "银两,无法打造" + ab.getName());
                    }
                    if (new_id == -4) {
                        flag = false;
                        RequestProcess.sendMsgBox(rps, "目前铁匠铺繁忙,请稍后再来");
                    }
                    if (new_id == -100) {
                        flag = false;
                        RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放");
                    }
                }
            }
        }
        else {
            flag = false;
            RequestProcess.send_to_site(req, rps, ses, site);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_forge_stone_sell(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
        int page = req.getP3();
        final boolean flag = true;
        gpPack.setPage_id(1273);
        gpPack.setPage_type(9);
        gpPack.setTitle("回收宝石");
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
        if (page < 1 || page > 2) {
            page = 1;
        }
        if (page != 0) {
            gpPack.setPage_tab(page);
        }
        gpPack.list = RequestTab.stone_tab(req, rps, ses);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_forge_stone_sell_do(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final int aid = req.getP1();
        final int qr = req.getP2();
        boolean flag = true;
        gpPack.setPage_id(1283);
        gpPack.setPage_type(1);
        gpPack.setTitle("回收宝石");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        final StoneBean ab = ArmingLogic.getStoneBeanByID(aid, ses.getRoleid());
        if (qr == 9 && ab != null) {
            RequestProcess.sendMsgBox(rps, ArmingLogic.do_sell_stone(aid, ses, ab.getLevel()));
            return 2;
        }
        if (site.existForge()) {
            if (qr != 9) {
                if (ab != null) {
                    final int sell_price = ArmingLogic.get_stone_sell_price(ab.getLevel());
                    final String str = "出售价为:" + sell_price + "两,确定要出售" + ab.getName() + "吗?";
                    flag = false;
                    RequestProcess.sendMsgBox_Sel(rps, str, "确定出售", 1283, aid, 9, 0, 0, 0);
                }
                else {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "宝石不存在");
                }
            }
        }
        else {
            flag = false;
            RequestProcess.send_to_site(req, rps, ses, site);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_forgeing_stone(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
        final GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final GLN_List_Page_Item_Bean bean = new GLN_List_Page_Item_Bean();
        int type = req.getP3();
        final boolean flag = true;
        gpPack.setPage_id(1274);
        gpPack.setPage_type(1);
        gpPack.setTitle("合成宝石");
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
        if (type < 1 || type > 2) {
            type = 2;
            req.setP3(type);
        }
        if (type != 0) {
            gpPack.setPage_tab(type);
        }
        gpPack.list = RequestTab.stone_tab(req, rps, ses);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_forging_stone_help(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int retype = req.getP1();
        gpPack.setPage_id(1285);
        gpPack.setPage_type(1);
        gpPack.setTitle("合成宝石>规则说明");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        if (retype == 1) {
            gpPack.setRtn_act_id(1274);
        }
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("1.转职70级以上玩家可以开启宝石合成功能.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("2.两块同等级宝石可以合成一块高一级别宝石,合成会有损坏率,合成的宝石等级越高损坏可能性越低.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("3.两块同样属性的同种宝石合成的高一级同样宝石且属性确定.如:抗物理5翡翠+抗物理5翡翠=抗物理6翡翠.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("4.两块同样属性的不同种宝石合成的高一级宝石属性确定,但种类不确定.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("5.两块同种宝石属性不同的合成,产生高一级别同种宝石，随机属性一种.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        gpibean = new GLN_Page_Item_Bean();
        gpibean.setType(10);
        gpibean.setContent("6.两块不同种类不同属性宝石合成,随机产生高一级别宝石一块.");
        gpibean.setIs_NewLine(1);
        gpPack.list.add(gpibean);
        rps.bufHT.put(600, gpPack);
        return 1;
    }
    
    public static int send_forging_stone_confirm(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final int s1 = req.getP1();
        final int s2 = req.getP2();
        final int cc = req.getP3();
        int sh_sid = req.getP4();
        boolean flag = true;
        gpPack.setPage_id(1286);
        gpPack.setPage_type(1);
        gpPack.setTitle("合成宝石");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1274);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(2);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        int r = 0;
        if (cc != 99) {
            r = cc;
            if (flag) {
                rps.bufHT.put(600, gpPack);
            }
            return 1;
        }
        if (SanGuoUtil.SYS_IS_BUSY) {
            return RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
        }
        if (ses.getAttribute("forging_stone_time") != null) {
            final long time = (System.currentTimeMillis() - (long)ses.getAttribute("forging_stone_time")) / 1000L;
            if (time < 5L) {
                RequestProcess.sendMsgBox(rps, String.valueOf(5L - time) + "秒后才可继续合成宝石!");
                return 1;
            }
        }
        final VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
        if ((User.getTransformTimes(User.getRoleType(ses.getSid())) == 0 || User.getLvl(ses.getSid()) < 70) && ((vip != null && vip.getLevel() < 6) || vip == null)) {
            r = -6;
        }
        else {
            StoneBean sbean1 = null;
            StoneBean sbean2 = null;
            if (s1 > 0) {
                sbean1 = ArmingLogic.getStoneBeanByID(s1, ses.getRoleid());
            }
            if (s2 > 0) {
                sbean2 = ArmingLogic.getStoneBeanByID(s2, ses.getRoleid());
            }
            final Random rnd = new Random();
            int shl = 0;
            int need_money = 200;
            if (sbean1 != null) {
                need_money = (sbean1.getLevel() + 1) * 100;
            }
            switch (sbean1.getLevel()) {
                case 1: {
                    shl = 45;
                    break;
                }
                case 2: {
                    shl = 40;
                    break;
                }
                case 3: {
                    shl = 35;
                    break;
                }
                case 4: {
                    shl = 30;
                    break;
                }
                case 5: {
                    shl = 25;
                    break;
                }
                case 6: {
                    shl = 20;
                    break;
                }
                case 7: {
                    shl = 15;
                    break;
                }
                case 8: {
                    shl = 10;
                    break;
                }
                case 9: {
                    shl = 5;
                    break;
                }
                case 10: {
                    shl = 0;
                    break;
                }
            }
            if (sbean1 == null || sbean2 == null || s1 == s2) {
                r = -7;
            }
            else if (need_money > TempLogic.getUserMoney(User.getRoleId(ses.getSid()))) {
                r = -5;
            }
            else if (sbean1.getLevel() > 10 || sbean2.getLevel() > 10 || sbean1.getLevel() != sbean2.getLevel()) {
                r = -8;
            }
            else if ((vip != null && vip.getLevel() == 6 && sbean1.getLevel() < 8) || (vip != null && vip.getLevel() == 7 && sbean1.getLevel() < 9) || (vip != null && vip.getLevel() == 8 && sbean1.getLevel() < 10) || (User.getTransformTimes(User.getRoleType(ses.getSid())) > 0 && User.getLvl(ses.getSid()) >= 70 && sbean1.getLevel() < 7)) {
                if (rnd.nextInt(100) <= shl) {
                    String name = "";
                    if (rnd.nextInt(100) % 2 == 1) {
                        sh_sid = sbean1.getId();
                        name = sbean1.getName();
                        ArmingDAO.save_stone_log(ses.getRoleid(), sh_sid, sbean1.getLevel(), 30);
                    }
                    else {
                        sh_sid = sbean2.getId();
                        name = sbean1.getName();
                        ArmingDAO.save_stone_log(ses.getRoleid(), sh_sid, sbean2.getLevel(), 30);
                    }
                    RequestProcess.sendMsgBox(rps, "很遗憾的告诉您合成宝石失败损失[" + name + "]宝石一块!");
                    ArmingLogic.delUserStone(sh_sid, User.getRoleId(ses.getSid()));
                    req.setP1(0);
                    req.setP2(0);
                    req.setP3(2);
                    req.setP4(0);
                    return 2;
                }
                StoneBean sbean_new = null;
                int next_lvl = sbean1.getLevel() + 1;
                if (sbean1.getLevel() >= 10) {
                    final int upll = rnd.nextInt(100);
                    if (upll < 70) {
                        next_lvl = 10;
                    }
                    else if (upll < 85) {
                        next_lvl = 11;
                    }
                    else if (upll < 95) {
                        next_lvl = 12;
                    }
                    else {
                        next_lvl = 13;
                    }
                }
                if (sbean1.getType() == sbean2.getType()) {
                    if (sbean1.getK_type() == sbean2.getK_type()) {
                        sbean_new = ArmingLogic.create_stone_for_user(User.getRoleId(ses.getSid()), sbean1.getType(), next_lvl, sbean1.getK_type(), 2);
                        if (sbean_new != null) {
                            r = 1;
                        }
                        else {
                            r = -9;
                        }
                    }
                    else {
                        sbean_new = ArmingLogic.create_stone_for_user(User.getRoleId(ses.getSid()), sbean1.getType(), next_lvl, 2);
                        if (sbean_new != null) {
                            r = 1;
                        }
                        else {
                            r = -9;
                        }
                    }
                }
                else if (sbean1.getK_type() == sbean2.getK_type()) {
                    int type = sbean1.getType();
                    if (rnd.nextInt(2) == 0) {
                        type = sbean2.getType();
                    }
                    sbean_new = ArmingLogic.create_stone_for_user(User.getRoleId(ses.getSid()), type, next_lvl, sbean1.getK_type(), 2);
                    if (sbean_new != null) {
                        r = 1;
                    }
                    else {
                        r = -9;
                    }
                }
                else {
                    sbean_new = ArmingLogic.create_Rnd_stone_for_user(User.getRoleId(ses.getSid()), next_lvl, 2);
                    if (sbean_new != null) {
                        r = 1;
                    }
                    else {
                        r = -9;
                    }
                }
                if (r == 1) {
                    ses.setAttribute("forging_stone_time", (Object)System.currentTimeMillis());
                    ArmingLogic.chuckStone(User.getRoleId(ses.getSid()), sbean1.getId());
                    ArmingDAO.save_stone_log(ses.getRoleid(), sbean1.getId(), sbean1.getLevel(), 30);
                    ArmingLogic.chuckStone(User.getRoleId(ses.getSid()), sbean2.getId());
                    ArmingDAO.save_stone_log(ses.getRoleid(), sbean2.getId(), sbean2.getLevel(), 30);
                    TempLogic.userAddMoney(User.getRoleId(ses.getSid()), 0 - need_money, 19, sbean_new.getId(), 1);
                    if (next_lvl > 10) {
                        ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "获得" + sbean_new.getK_Val() + "点" + StoneBean.K_TYPE_NAME[sbean_new.getK_type()] + StoneBean.TYPE_NAME[sbean_new.getType()] + "一块!");
                    }
                    RequestProcess.sendMsgBox(rps, "恭喜您合成宝石成功获得" + sbean_new.getK_Val() + "点" + StoneBean.K_TYPE_NAME[sbean_new.getK_type()] + StoneBean.TYPE_NAME[sbean_new.getType()] + "一块!");
                    req.setP1(0);
                    req.setP2(0);
                    req.setP3(2);
                    req.setP4(sbean_new.getId());
                    return 2;
                }
            }
            else {
                if (User.getTransformTimes(User.getRoleType(ses.getSid())) > 0 && User.getLvl(ses.getSid()) >= 70 && sbean1.getLevel() > 6) {
                    RequestProcess.sendMsgBox(rps, "转职70级以上只能合成6级和6级以下宝石");
                }
                if (vip != null && vip.getLevel() == 6 && sbean1.getLevel() > 8) {
                    RequestProcess.sendMsgBox(rps, "VIP6级只能合成7级和7级以下宝石");
                }
                if (vip != null && vip.getLevel() == 7 && sbean1.getLevel() > 9) {
                    RequestProcess.sendMsgBox(rps, "VIP7级只能合成8级和8级以下宝石");
                }
                if (vip != null && vip.getLevel() == 8 && sbean1.getLevel() > 10) {
                    RequestProcess.sendMsgBox(rps, "VIP8级只能合成9级和9级以下宝石");
                }
            }
        }
        switch (r) {
            case -5: {
                flag = false;
                RequestProcess.sendMsgBox(rps, "你的银两不足");
                break;
            }
            case -6: {
                flag = false;
                if (SanGuoUtil.getAppname() != null && SanGuoUtil.getAppname().equals("HYTC") && req.getCid() != 10 && req.getCid() != 11) {
                    RequestProcess.sendMsgBox(rps, "只有70级以上的转职角色才能使用合成宝石.您也可以选择成为VIP6就可直接合成宝石,vip6级以上更有更多惊喜");
                    break;
                }
                RequestProcess.sendMsgBox(rps, "只有70级以上的转职角色才能使用合成宝石.");
                break;
            }
            case -7: {
                flag = false;
                RequestProcess.sendMsgBox(rps, "所选宝石不存在");
                break;
            }
            case -8: {
                flag = false;
                RequestProcess.sendMsgBox(rps, "所选宝石无法合成");
                break;
            }
            case -9: {
                flag = false;
                RequestProcess.sendMsgBox(rps, "系统忙,请稍候再试");
                break;
            }
        }
        req.setP1(0);
        req.setP2(0);
        req.setP3(2);
        req.setP4(0);
        return 2;
    }
    
    public static int send_forging_stone_select(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int s1 = req.getP1();
        final int s2 = req.getP2();
        final int pos = req.getP3();
        boolean flag = true;
        gpPack.setPage_id(1284);
        gpPack.setPage_type(9);
        gpPack.setTitle("合成宝石");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1274);
        gpPack.setRtn_p1(s1);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(2);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        if (site.existForge()) {
            StoneBean sbean1 = null;
            int lvl = 0;
            if (s1 > 0) {
                sbean1 = ArmingLogic.getStoneBeanByID(s1, ses.getRoleid());
                if (sbean1 != null) {
                    lvl = sbean1.getLevel();
                }
            }
            final ArrayList<StoneBean> list2 = (ArrayList<StoneBean>)ArmingLogic.getUserStoneList(User.getRoleId(ses.getSid()));
            final ArrayList<StoneBean> list3 = new ArrayList<StoneBean>();
            for (int i = 0; i < list2.size(); ++i) {
                if (lvl > 0) {
                    if (list2.get(i).getLevel() == lvl && sbean1.getId() != list2.get(i).getId()) {
                        list3.add(list2.get(i));
                    }
                }
                else if (list2.get(i).getLevel() <= 10) {
                    list3.add(list2.get(i));
                }
            }
            if (list3.size() == 0) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "您没有宝石可以合成");
            }
            else {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("选择宝石:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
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
                    gpibean.setType(62);
                    gpibean.setContent("更多");
                    gpibean.setAct_id(1284);
                    gpibean.setP1(s1);
                    gpibean.setP2(s2);
                    gpibean.setP3(pos);
                    gpibean.setP5(pageid + 1);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                int j;
                for (int pAGE_COUNT = 100, start = j = pAGE_COUNT * pageid; j < pAGE_COUNT + start; ++j) {
                    if (j >= list3.size()) {
                        break;
                    }
                    final StoneBean bean = list3.get(j);
                    if (s1 == 0) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(76);
                        gpibean.setContent(String.valueOf(bean.getLevel()) + "级" + bean.getName() + "(" + StoneBean.XG_TYPE_NAME[bean.getK_type()] + bean.getK_Val() + ")");
                        gpibean.setAct_id(1064);
                        gpibean.setP1(bean.getId());
                        gpibean.setP2(3);
                        gpibean.setP3(9);
                        gpibean.setP4(s1);
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("    ");
                        gpibean.setIs_NewLine(2);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(62);
                        gpibean.setContent("选择");
                        gpibean.setAct_id(1274);
                        gpibean.setP1(bean.getId());
                        gpibean.setP3(2);
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                    else {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(76);
                        gpibean.setContent(String.valueOf(bean.getLevel()) + "级" + bean.getName() + "(" + StoneBean.XG_TYPE_NAME[bean.getK_type()] + bean.getK_Val() + ")");
                        gpibean.setAct_id(1064);
                        gpibean.setP1(bean.getId());
                        gpibean.setP2(3);
                        gpibean.setP3(9);
                        gpibean.setP4(s1);
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("    ");
                        gpibean.setIs_NewLine(2);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(62);
                        gpibean.setContent("选择");
                        gpibean.setAct_id(1274);
                        gpibean.setP1(s1);
                        gpibean.setP2(bean.getId());
                        gpibean.setP3(2);
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                }
            }
        }
        else {
            flag = false;
            RequestProcess.send_to_site(req, rps, ses, site);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_forging_merge(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
        final GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final GLN_List_Page_Item_Bean bean = new GLN_List_Page_Item_Bean();
        int page = req.getP4();
        final boolean flag = true;
        gpPack.setPage_id(1275);
        gpPack.setPage_type(1);
        gpPack.setTitle("合成矿石");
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
        if (page < 1 || page > 2) {
            page = 1;
        }
        if (page != 0) {
            gpPack.setPage_tab(page);
        }
        gpPack.list = RequestTab.merge_tab(req, rps, ses);
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_forging_merge_select_first(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        boolean flag = true;
        gpPack.setPage_id(1287);
        gpPack.setPage_type(9);
        gpPack.setTitle("合成矿石");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1275);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(2);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        if (site.existForge()) {
            final ArrayList<MyGoodsBean> list2 = (ArrayList<MyGoodsBean>)Goods_Logic.getUserGoodsList(ses.getRoleid(), 5);
            final ArrayList<MyGoodsBean> list3 = new ArrayList<MyGoodsBean>();
            for (int i = 0; i < list2.size(); ++i) {
                if (list2.get(i).getLevel() < 10) {
                    list3.add(list2.get(i));
                }
            }
            if (list3.size() == 0) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "您没有矿石可以合成");
            }
            else {
                int N = 0;
                if (list3.size() % 80 > 0) {
                    N = list3.size() / 80;
                    ++N;
                }
                else {
                    N = list3.size() / 80;
                }
                int pageid = req.getP5();
                if (pageid >= N) {
                    pageid = 0;
                }
                if (N > 1) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(62);
                    gpibean.setContent("更多");
                    gpibean.setAct_id(1287);
                    gpibean.setP5(pageid + 1);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                int j;
                for (int pAGE_COUNT = 80, start = j = pAGE_COUNT * pageid; j < start + pAGE_COUNT; ++j) {
                    if (j >= list3.size()) {
                        break;
                    }
                    final MyGoodsBean bean = list3.get(j);
                    if (bean.getId() != 154 && bean.getId() != 155 && bean.getId() != 156) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(76);
                        gpibean.setContent(bean.getName());
                        gpibean.setAct_id(1290);
                        gpibean.setP1(bean.getId());
                        gpibean.setP2(1);
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("(" + bean.getNum() + ")");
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
                        gpibean.setAct_id(1275);
                        gpibean.setP1(bean.getId());
                        gpibean.setP3(1);
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                    }
                }
            }
        }
        else {
            flag = false;
            RequestProcess.send_to_site(req, rps, ses, site);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_forging_merge_select_second(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int first = req.getP1();
        final int level = req.getP2();
        final int type = req.getP3();
        boolean flag = true;
        gpPack.setPage_id(1288);
        gpPack.setPage_type(9);
        gpPack.setTitle("合成矿石");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1275);
        gpPack.setRtn_p1(first);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(2);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        if (site.existForge()) {
            final ArrayList<MyGoodsBean> list = (ArrayList<MyGoodsBean>)Goods_Logic.getUserGoodsList(ses.getRoleid(), 5);
            int count = 0;
            boolean show_list = false;
            if (list.size() == 0) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "您没有相匹配的矿石可以合成");
            }
            else {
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
                    gpibean.setAct_id(1288);
                    gpibean.setP1(first);
                    gpibean.setP2(level);
                    gpibean.setP3(type);
                    gpibean.setP5(pageid + 1);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                int i;
                for (int pAGE_COUNT = 100, start = i = pAGE_COUNT * pageid; i < start + pAGE_COUNT && i < list.size(); ++i) {
                    final MyGoodsBean bean = list.get(i);
                    if (bean.getId() == first && bean.getNum() > 1) {
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(76);
                        gpibean.setContent(bean.getName());
                        gpibean.setAct_id(1290);
                        gpibean.setP1(bean.getId());
                        gpibean.setP2(2);
                        gpibean.setP3(first);
                        gpibean.setP4(level);
                        gpibean.setP5(type);
                        gpibean.setIs_NewLine(1);
                        gpPack.list.add(gpibean);
                        gpibean = new GLN_Page_Item_Bean();
                        gpibean.setType(10);
                        gpibean.setContent("(" + (bean.getNum() - 1) + ")");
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
                        gpibean.setAct_id(1275);
                        gpibean.setP1(first);
                        gpibean.setP2(bean.getId());
                        gpibean.setP3(1);
                        gpibean.setIs_NewLine(0);
                        gpPack.list.add(gpibean);
                        ++count;
                        show_list = true;
                    }
                }
            }
            int type2 = 0;
            int type3 = 0;
            if (type == 1) {
                type2 = 2;
                type3 = 3;
            }
            if (type == 2) {
                type2 = 1;
                type3 = 6;
            }
            if (type == 3) {
                type2 = 4;
                type3 = 5;
            }
            final ArrayList<Arming_Bean> list2 = (ArrayList<Arming_Bean>)ForgeLogic.getUserArmingListbyLevel(type2, type3, level, ses.getRoleid());
            for (int j = 0; j < list2.size(); ++j) {
                final Arming_Bean bean2 = list2.get(j);
                final Arming_Bean ab1 = ArmingLogic.getArmingBeanByID(bean2.getId(), ses.getRoleid());
                if (!bean2.getName().equals("小刀") && !ab1.getDesc().endsWith("[绑定]")) {
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(bean2.getName());
                    gpibean.setAct_id(1291);
                    gpibean.setP1(bean2.getId());
                    gpibean.setP2(5);
                    gpibean.setP3(first);
                    gpibean.setP4(level);
                    gpibean.setP5(type);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("(1)");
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
                    gpibean.setAct_id(1275);
                    gpibean.setP1(first);
                    gpibean.setP2(bean2.getId());
                    gpibean.setP3(2);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                    show_list = true;
                }
            }
            if (!show_list) {
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("您没有矿石可以合成");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        else {
            flag = false;
            RequestProcess.send_to_site(req, rps, ses, site);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_forge_goods_info(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int gid = req.getP1();
        final int retype = req.getP2();
        final int first = req.getP3();
        final int level = req.getP4();
        final int type = req.getP5();
        boolean flag = true;
        gpPack.setPage_id(1290);
        gpPack.setPage_type(1);
        gpPack.setTitle("合成矿石");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        if (retype == 2) {
            gpPack.setRtn_act_id(1288);
            gpPack.setRtn_p1(first);
            gpPack.setRtn_p2(level);
            gpPack.setRtn_p3(type);
        }
        else {
            gpPack.setRtn_act_id(1287);
        }
        final MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
        if (mgb != null) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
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
    
    public static int send_forge_arming_info(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int gid = req.getP1();
        final int first = req.getP3();
        final int level = req.getP4();
        final int type = req.getP5();
        boolean flag = true;
        gpPack.setPage_id(1291);
        gpPack.setPage_type(1);
        gpPack.setTitle("合成矿石");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1288);
        gpPack.setRtn_p1(first);
        gpPack.setRtn_p2(level);
        gpPack.setRtn_p3(type);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final Arming_Bean ab = ArmingLogic.getArmingBeanByID(gid, ses.getRoleid());
        if (ab != null) {
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("名称:" + ab.getName());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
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
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("负重:" + ab.getWeight());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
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
        }
        else {
            flag = false;
            RequestProcess.sendMsgBox(rps, "您没有这个装备");
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_forging_merge_confirm(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final int first = req.getP1();
        final int second = req.getP2();
        final int action = req.getP3();
        boolean flag = true;
        gpPack.setPage_id(1289);
        gpPack.setPage_type(1);
        gpPack.setTitle("合成矿石");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1275);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(2);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        if (site.existForge()) {
            if (first < 38 || first > 66 || first == 47 || first == 57) {
                RequestProcess.sendMsgBox(rps, "您的操作有误，请您正常游戏，您的ID已经记录到黑名单中");
                return 1;
            }
            final Goods_Bean mgb = Goods_Logic.getGoodsInfo(first + 1);
            boolean cc = false;
            if (action == 1) {
                if (first == second) {
                    cc = true;
                }
            }
            else {
                final Arming_Bean bean = ArmingLogic.getArmingBeanByID(second, ses.getRoleid());
                if (mgb.getLevel() - 1 == bean.getLevel() && !bean.getName().equals("小刀")) {
                    cc = true;
                }
            }
            if (mgb.getType() == 5 && cc) {
                final int rtn = ForgeLogic.forgeMergeArming(first, second, action, ses.getRoleid(), ses.getSid());
                if (rtn == -1) {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "您的银两不够!不能合成" + mgb.getName());
                }
                if (rtn == -2) {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "您的矿石或者装备不够!不能合成" + mgb.getName());
                }
                if (rtn == -3) {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "合成矿石功能稍后开放");
                }
                if (rtn == -4) {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "操作过于频繁,请稍后再试");
                }
                if (rtn == -9) {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试");
                }
                if (rtn == 100) {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放！");
                }
                if (rtn == 1) {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "矿石合成成功!得到1个" + mgb.getName());
                    req.setP1(0);
                    req.setP2(0);
                    req.setP3(0);
                    return 2;
                }
            }
            else {
                flag = false;
                RequestProcess.sendMsgBox(rps, "您的矿石不足!");
            }
        }
        else {
            flag = false;
            RequestProcess.send_to_site(req, rps, ses, site);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_forge_goods_list(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int type = req.getP1();
        boolean flag = true;
        gpPack.setPage_id(1276);
        gpPack.setPage_type(9);
        gpPack.setTitle("铁匠铺");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        if (site.existForge()) {
            ArrayList<Goods_Bean> list = null;
            if (type == 6) {
                list = (ArrayList<Goods_Bean>)BourseLogic.getShopGoodsList(type, site.getId(), 2);
            }
            else {
                list = (ArrayList<Goods_Bean>)BourseLogic.getShopGoodsList(type, site.getId(), 2);
            }
            if (list.size() == 0) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "暂时没有商品");
            }
            else {
                if (type == 6) {
                    gpPack.setTitle("购买宝石");
                }
                else {
                    gpPack.setTitle("购买矿石");
                }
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
                    gpibean.setAct_id(1276);
                    gpibean.setP1(type);
                    gpibean.setP5(pageid + 1);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                int i;
                for (int pAGE_COUNT = 100, start = i = pAGE_COUNT * pageid; i < start + pAGE_COUNT; ++i) {
                    if (i >= list.size()) {
                        break;
                    }
                    final Goods_Bean bean = list.get(i);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(76);
                    gpibean.setContent(String.valueOf(bean.getName()) + "(" + bean.getBuy_price() + ")");
                    gpibean.setAct_id(1292);
                    gpibean.setP1(bean.getId());
                    gpibean.setP2(type);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("    ");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(62);
                    gpibean.setContent("购买");
                    gpibean.setAct_id(1293);
                    gpibean.setP1(bean.getId());
                    gpibean.setP2(type);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
        }
        else {
            flag = false;
            RequestProcess.send_to_site(req, rps, ses, site);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_forge_goods_detail(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int goodsid = req.getP1();
        final int type = req.getP2();
        boolean flag = true;
        gpPack.setPage_id(1292);
        gpPack.setPage_type(1);
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1275);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(2);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        final Goods_Bean bean = BourseLogic.getGoodsBean(goodsid, site.getId());
        if (bean == null) {
            flag = false;
            RequestProcess.sendMsgBox(rps, "对不起,物品不存在!");
        }
        else {
            if (type == 6) {
                gpPack.setTitle("购买宝石");
            }
            else {
                gpPack.setTitle("购买矿石");
            }
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("名称:" + bean.getName());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("当前价格:" + bean.getBuy_price() + "两");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("等级:" + bean.getLevel());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(10);
            gpibean.setContent("介绍:");
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(20);
            gpibean.setContent("   " + bean.getDescr());
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
            gpibean = new GLN_Page_Item_Bean();
            gpibean.setType(53);
            gpibean.setContent("购买");
            gpibean.setAct_id(1293);
            gpibean.setP1(goodsid);
            gpibean.setP2(type);
            gpibean.setIs_NewLine(1);
            gpPack.list.add(gpibean);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_forge_direct_buy(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int goodsid = req.getP1();
        final int type = req.getP2();
        boolean flag = true;
        gpPack.setPage_id(1293);
        gpPack.setPage_type(1);
        gpPack.setTitle("购买矿石");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(1275);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(2);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        if (site.existForge()) {
            final Goods_Bean bean = BourseLogic.getGoodsBean(goodsid, site.getId());
            if (bean == null) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "对不起,物品不存在!");
            }
            else {
                final int weight = bean.getWeight();
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(15);
                gpibean.setContent("携带银:" + TempLogic.getUserMoney(ses.getRoleid()) + "两");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("物品:" + bean.getName());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("当前价:" + bean.getBuy_price() + "两");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("等级:" + bean.getLevel());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("负重:+" + bean.getWeight());
                gpibean.setIs_NewLine(2);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("介绍:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(20);
                gpibean.setContent("   " + bean.getDescr());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("购买数量:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(35);
                gpibean.setContent("1");
                gpibean.setP1(3);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(53);
                gpibean.setContent("确定购买");
                gpibean.setAct_id(1294);
                gpibean.setP1(goodsid);
                gpibean.setP2(weight);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
        }
        else {
            flag = false;
            RequestProcess.send_to_site(req, rps, ses, site);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_forge_direct_buy_do(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int goodsid = req.getP1();
        final int weight = req.getP2();
        int count = 0;
        try {
            count = Integer.parseInt(req.getP_str1().trim());
        }
        catch (Exception ex) {}
        boolean flag = true;
        gpPack.setPage_id(1294);
        gpPack.setPage_type(1);
        gpPack.setTitle("铁匠铺");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        if (site.existForge()) {
            final int user_id = ses.getRoleid();
            if (TempLogic.getUserSpace(ses.getSid()) < weight * count && weight > 0) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "您的负重不够,无法携带想要购买的物品");
            }
            else {
                if (count > 0 && count <= 999) {
                    final int user_money = TempLogic.getUserMoney(user_id);
                    final String rtn = direct_buy(user_id, site.getId(), goodsid, count, user_money, 2, 0);
                    flag = false;
                    RequestProcess.sendMsgBox(rps, rtn);
                    return 2;
                }
                flag = false;
                RequestProcess.sendMsgBox(rps, "输入数量错误,请返回重新输入");
            }
            if (flag) {
                rps.bufHT.put(600, gpPack);
            }
            return 1;
        }
        flag = false;
        RequestProcess.sendMsgBox(rps, "对不起,此地没有铁匠铺!");
        return 2;
    }
    
    public static int send_forge_sell_goods_sel(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        boolean flag = true;
        gpPack.setPage_id(1277);
        gpPack.setPage_type(9);
        gpPack.setTitle("回收");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        if (site.existForge()) {
            ArrayList<MyGoodsBean> list = null;
            list = (ArrayList<MyGoodsBean>)BourseLogic.getUserSellGoodsList(ses.getRoleid(), 2, site.getId());
            if (list.size() == 0) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "暂时没有可供应的商品");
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
                    gpibean.setAct_id(1277);
                    gpibean.setP5(pageid + 1);
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                }
                int i;
                for (int pAGE_COUNT = 80, start = i = pAGE_COUNT * pageid; i < start + pAGE_COUNT; ++i) {
                    if (i >= list.size()) {
                        break;
                    }
                    final MyGoodsBean bean = list.get(i);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent(String.valueOf(bean.getName()) + "(" + bean.getNum() + ")");
                    gpibean.setIs_NewLine(1);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(10);
                    gpibean.setContent("  ");
                    gpibean.setIs_NewLine(2);
                    gpPack.list.add(gpibean);
                    gpibean = new GLN_Page_Item_Bean();
                    gpibean.setType(62);
                    gpibean.setContent("选定");
                    gpibean.setAct_id(1295);
                    gpibean.setP1(bean.getId());
                    gpibean.setP2(2);
                    gpibean.setIs_NewLine(0);
                    gpPack.list.add(gpibean);
                }
            }
        }
        else {
            flag = false;
            RequestProcess.send_to_site(req, rps, ses, site);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_forge_sell_goods(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
        final int goodsid = req.getP1();
        final int type = req.getP2();
        boolean flag = true;
        gpPack.setPage_id(1295);
        gpPack.setPage_type(1);
        gpPack.setTitle("");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        int g_type = 0;
        if (site.existForge()) {
            String tStr = "";
            if (type == 2) {
                tStr = "回收";
                gpPack.setTitle("回收");
            }
            final Goods_Bean bean = BourseLogic.getGoodsBean(goodsid, site.getId());
            if (bean != null) {
                g_type = bean.getType();
                final int weight = bean.getWeight();
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("物品:" + bean.getName());
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent("当前价格:" + bean.getHs_price() + "两");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(10);
                gpibean.setContent(String.valueOf(tStr) + "数量:");
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(35);
                gpibean.setContent("1");
                gpibean.setP1(3);
                gpibean.setIs_NewLine(0);
                gpPack.list.add(gpibean);
                gpibean = new GLN_Page_Item_Bean();
                gpibean.setType(62);
                gpibean.setContent("确定" + tStr);
                gpibean.setAct_id(1296);
                gpibean.setP1(goodsid);
                gpibean.setP2(type);
                gpibean.setP3(weight);
                gpibean.setIs_NewLine(1);
                gpPack.list.add(gpibean);
            }
            else {
                flag = false;
                RequestProcess.sendMsgBox(rps, "所选商品不存在!");
            }
        }
        else {
            flag = false;
            RequestProcess.send_to_site(req, rps, ses, site);
        }
        if (type == 1) {
            gpPack.setRtn_act_id(1276);
            gpPack.setRtn_p1(g_type);
        }
        else {
            gpPack.setRtn_act_id(1277);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
    
    public static int send_forge_create_order_do(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
        final int goodsid = req.getP1();
        final int type = req.getP2();
        final int weight = req.getP3();
        int count = 0;
        try {
            count = Integer.parseInt(req.getP_str1().trim());
        }
        catch (Exception ex) {}
        boolean flag = true;
        gpPack.setPage_id(1296);
        gpPack.setPage_type(1);
        gpPack.setTitle("铁匠铺");
        gpPack.setImgId(0);
        gpPack.setPage_style(9);
        gpPack.setRtn_act_id(0);
        gpPack.setRtn_p1(0);
        gpPack.setRtn_p2(0);
        gpPack.setRtn_p3(0);
        gpPack.setRtn_p4(0);
        gpPack.setRtn_p5(0);
        final SiteBean site = User.getUserCurSite(ses.getSid());
        if (site.existForge()) {
            final int user_id = ses.getRoleid();
            final Goods_Bean bean = BourseLogic.getGoodsBean(goodsid, site.getId());
            final int price = bean.getHs_price();
            int rtn = 0;
            if (count <= 0) {
                flag = false;
                RequestProcess.sendMsgBox(rps, "输入数量错误,请返回重新输入");
            }
            else if (type == 2) {
                if (SanGuoUtil.MONEY_CHECK && BankDAO.getUserAllMoneyInfo(ses.getRoleid()).getSilver() + price * count > Constant.getsilverlimit(ses.getRoleid())) {
                    RequestProcess.sendMsgBox(rps, "您的银两携带过多,建议暂时不要交易,以免被盗损失.");
                    return 1;
                }
                rtn = sell_goods(user_id, site.getId(), goodsid, count, price, 2, 2, ses.getSid());
                if (rtn == 1) {
                    flag = false;
                    req.setP1(0);
                    req.setP2(0);
                    req.setP3(0);
                    req.setP_str1("");
                    RequestProcess.sendMsgBox(rps, "您已成功以单价" + price + "两回收了" + count + "个" + bean.getName() + "!得到货款" + price * count);
                    return 2;
                }
                if (rtn == -2) {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "您输入的数量大于您的所携带的数量,请返回重新输入");
                }
                else if (rtn == -5) {
                    flag = false;
                    RequestProcess.sendMsgBox(rps, "提交失败,请稍后再试");
                }
            }
        }
        else {
            flag = false;
            RequestProcess.send_to_site(req, rps, ses, site);
        }
        if (flag) {
            rps.bufHT.put(600, gpPack);
        }
        return 1;
    }
}
