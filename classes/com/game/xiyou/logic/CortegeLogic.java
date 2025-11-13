package com.game.xiyou.logic;

import com.mag8.cache.engine.*;
import com.game.xiyou.mtk.db.*;
import com.game.xiyou.manager.*;
import com.game.xiyou.*;
import com.game.xiyou.fight.*;
import com.game.xiyou.db.*;
import java.util.*;
import com.game.xiyou.bean.*;
import com.game.xiyou.mtk.bean.*;

public class CortegeLogic
{
    public static final int MQD_MAX_LIMIT = 200000;
    public static final float ZHEN_CZL_ADD = 0.05f;
    public static final float ZHEN_CZL_ADD2 = 0.05f;
    private static Random rd;
    public static Map<Integer, List<int[]>> bestcorteges;
    
    static {
        CortegeLogic.rd = new Random();
        CortegeLogic.bestcorteges = new HashMap<Integer, List<int[]>>();
    }
    
    public static int getBestCortegeIDFromSubArea(final int npc_id, final String dbname, final int area_id) {
        int best_id = 0;
        List<int[]> bestCorteges = null;
        try {
            if (CortegeLogic.bestcorteges.get(area_id) == null || CortegeLogic.bestcorteges.get(area_id).size() == 0) {
                bestCorteges = getBestCortegesIDFromSubArea(area_id, dbname);
                if (bestCorteges != null && bestCorteges.size() > 0) {
                    for (final int[] cortege : bestCorteges) {
                        if (npc_id == cortege[0]) {
                            best_id = cortege[1];
                            break;
                        }
                    }
                }
                CortegeLogic.bestcorteges.put(area_id, bestCorteges);
            }
            else {
                bestCorteges = CortegeLogic.bestcorteges.get(area_id);
                if (bestCorteges != null && bestCorteges.size() > 0) {
                    for (final int[] cortege : bestCorteges) {
                        if (npc_id == cortege[0]) {
                            best_id = cortege[1];
                            break;
                        }
                    }
                }
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return best_id;
    }
    
    public static ArrayList<int[]> getBestCortegesIDFromSubArea(final int area_id, final String dbname) {
        ArrayList<int[]> bestCorteges = null;
        final String key = "getBestCortegesIDFromSubArea" + area_id;
        if ((bestCorteges = (ArrayList<int[]>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            bestCorteges = (ArrayList<int[]>)CortegeDAO.getBestCortegesIDFromSubArea(dbname);
            PermanentCache.getInstance().putCacheObject(key, (Object)bestCorteges);
        }
        return bestCorteges;
    }
    
    public static void clearBestCortegesCache(final int area_id) {
        final String key = "getBestCortegesIDFromSubArea" + area_id;
        PermanentCache.getInstance().terminateCacheObject(key);
    }
    
    public static Arming_Bean cortegeeffect(final int cortege_id) {
        final Arming_Bean bean = new Arming_Bean();
        bean.setK_wl(0);
        bean.setK_wei(0);
        bean.setK_luan(0);
        bean.setK_feng(0);
        bean.setK_fa(0);
        bean.setK_yao(0);
        bean.setK_ll(0);
        bean.setK_du(0);
        bean.setK_ss(0);
        final ArrayList<CortegeCimelia> list = getCortegeBooks(cortege_id, 0);
        for (int i = 0; i < list.size(); ++i) {
            final CortegeCimelia cc = list.get(i);
            final int book_id = cc.getBook_id();
            final int current_chapter = cc.getCurrent_chapter();
            final int effect_value = current_chapter * 3;
            switch (book_id) {
                case 1: {
                    bean.setK_wl(effect_value + bean.getK_wl());
                    break;
                }
                case 2: {
                    bean.setK_ss(effect_value + bean.getK_ss());
                    break;
                }
                case 3: {
                    bean.setK_wei(effect_value + bean.getK_wei());
                    break;
                }
                case 4: {
                    bean.setK_luan(effect_value + bean.getK_luan());
                    break;
                }
                case 5: {
                    bean.setK_feng(effect_value + bean.getK_feng());
                    break;
                }
                case 6: {
                    bean.setK_fa(effect_value + bean.getK_fa());
                    break;
                }
                case 7: {
                    bean.setK_yao(effect_value + bean.getK_yao());
                    break;
                }
                case 8: {
                    bean.setK_ll(effect_value + bean.getK_ll());
                    break;
                }
                case 9: {
                    bean.setK_du(effect_value + bean.getK_du());
                    break;
                }
            }
        }
        final List<Arming_Bean> arming_list = (List<Arming_Bean>)CortegeArmingLogic.getCortegeArmingList(cortege_id);
        if (arming_list != null) {
            for (final Arming_Bean arming : arming_list) {
                final int[] xq = { arming.getXq_1(), arming.getXq_2(), arming.getXq_3() };
                for (int j = 0; j < xq.length; ++j) {
                    if (xq[j] != 0) {
                        final StoneBean stone = ArmingLogic.getStoneBeanByID(xq[j]);
                        if (stone == null) {
                            System.out.println("CORTEGE ARMING DEBUG:CortegeLogic.cortegeeffect:ArmingLogic.getStoneBeanByID failed.");
                        }
                        else if (stone.getK_type() <= 9) {
                            switch (stone.getK_type()) {
                                case 1: {
                                    bean.setK_wl(stone.getK_Val() + bean.getK_wl());
                                    break;
                                }
                                case 2: {
                                    bean.setK_ss(stone.getK_Val() + bean.getK_ss());
                                    break;
                                }
                                case 3: {
                                    bean.setK_wei(stone.getK_Val() + bean.getK_wei());
                                    break;
                                }
                                case 4: {
                                    bean.setK_luan(stone.getK_Val() + bean.getK_luan());
                                    break;
                                }
                                case 5: {
                                    bean.setK_feng(stone.getK_Val() + bean.getK_feng());
                                    break;
                                }
                                case 6: {
                                    bean.setK_fa(stone.getK_Val() + bean.getK_fa());
                                    break;
                                }
                                case 7: {
                                    bean.setK_yao(stone.getK_Val() + bean.getK_yao());
                                    break;
                                }
                                case 8: {
                                    bean.setK_ll(stone.getK_Val() + bean.getK_ll());
                                    break;
                                }
                                case 9: {
                                    bean.setK_du(stone.getK_Val() + bean.getK_du());
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
        final CortegeBean cortegebean = getCortegeByID(cortege_id);
        if (cortegebean != null && User.getTransformTimes(cortegebean.getRoletype()) > 0) {
            final ArrayList<TransFormSkillBean> list2 = (ArrayList<TransFormSkillBean>)MTK_TransformDAO.getTransformCortegeSkillbycortegeid(cortege_id);
            for (int k = 0; k < list2.size(); ++k) {
                final TransFormSkillBean bean2 = list2.get(k);
                switch (bean2.getSkillid()) {
                    case 1: {
                        bean.setK_ss(bean2.getProp_point() + bean.getK_ss());
                        break;
                    }
                    case 15: {
                        bean.setK_wl(bean2.getProp_point() + bean.getK_wl());
                        break;
                    }
                    case 9: {
                        bean.setK_xi(bean2.getProp_point() + bean.getK_xi());
                        break;
                    }
                    case 10: {
                        bean.setK_xi(bean2.getProp_point() + bean.getK_xi());
                        break;
                    }
                    case 5: {
                        bean.setK_wei(bean2.getProp_point() + bean.getK_wei());
                        break;
                    }
                    case 11: {
                        bean.setK_luan(bean2.getProp_point() + bean.getK_luan());
                        break;
                    }
                    case 12: {
                        bean.setK_feng(bean2.getProp_point() + bean.getK_feng());
                        break;
                    }
                    case 16: {
                        bean.setK_wei(bean2.getProp_point() + bean.getK_wei());
                        bean.setK_feng(bean2.getProp_point() + bean.getK_feng());
                        bean.setK_luan(bean2.getProp_point() + bean.getK_luan());
                        break;
                    }
                    case 3: {
                        bean.setK_fa(bean2.getProp_point() + bean.getK_fa());
                        break;
                    }
                    case 8: {
                        bean.setK_yao(bean2.getProp_point() + bean.getK_yao());
                        break;
                    }
                    case 13: {
                        bean.setK_ll(bean2.getProp_point() + bean.getK_ll());
                        break;
                    }
                    case 14: {
                        bean.setK_du(bean2.getProp_point() + bean.getK_du());
                        break;
                    }
                    case 17: {
                        bean.setK_fa(bean2.getProp_point() + bean.getK_fa());
                        bean.setK_yao(bean2.getProp_point() + bean.getK_yao());
                        bean.setK_ll(bean2.getProp_point() + bean.getK_ll());
                        bean.setK_du(bean2.getProp_point() + bean.getK_du());
                        break;
                    }
                }
            }
        }
        return bean;
    }
    
    public static Map<String, Object> reverseCortegeBookUtil(final int book_id, final int limit_chapter) {
        final Map<String, Object> map = new HashMap<String, Object>();
        final int goodsid = (book_id + 15) * 10 + limit_chapter - 1;
        final String[] booksname = { "战国策", "孟德新书", "孙子兵法", "三十六计", "太平要术", "无字天书", "奇门遁甲", "青囊书", "诸子百家" };
        final String[] num = { "一", "二", "三", "四", "五", "六", "七", "八", "九", "十" };
        final String[] effects = { "抗物理", "抗围困", "抗扰乱", "抗封锁", "抗飞砂", "抗真火", "抗雷霆", "抗万毒", "" };
        final String[] descriptions = { "全书按东周、西周、秦国、齐国、楚国、赵国、魏国、韩国、燕国、宋国、卫国、中山国依次分国编写，是先秦历史散文成就最高，影响最大的著作之一。", "是曹操总结半生军事生涯、在前人基础上总结并创新军事理论的成果。中国历史上有名的兵书，在《孟德新书》之后，整整几百年都没有出现新的名作。", "成书于春秋末期，是我国古代流传下来的最早、最完整、最著名的军事著作，在中国军事史上占有重要的地位，享有“兵学圣典”的美誉。", "根据我国古代卓越的军事思想和丰富的斗争经验总结而成的兵书，共分六套，即胜战计、敌战计、攻战计、混战计、并战计、败战计。前三套是处于优势所用之计，后三套是处于劣势所用之计。", "东汉末年张角入山采药，遇南华老仙授其《太平要术》，习后便能呼风唤雨，自称“太平道人”，“大贤良师”，创太平道，又名“黄老道”， 在巨鹿郡发起黄巾起义。", "传说是上古天神所著流落人间，天书是河图和洛书的总称，是中华人类最古老的文化遗产。", "奇门遁甲起源于四千六百多年前，轩辕黄帝所著，后後来经过周朝姜太公，汉代黄石老人，再传给张良。", "为华佗所著医书，记录了华佗一生行医的心得，遗憾的是大部分被烧毁掉没能流传后世。", "青囊书：为华佗所著医书，记录了华佗一生行医的心得，遗憾的是大部分被烧毁掉没能流传后世。", "诸子百家是对春秋战国时期各种学术派别的总称，最为流传的是：儒家、道家、阴阳家、法家、名家、墨家、杂家、农家、小说家 、纵横家。" };
        final String bookname = booksname[book_id - 1];
        final String description = descriptions[book_id - 1];
        final String effect = effects[book_id - 1];
        map.put("goodsid", goodsid);
        map.put("bookname", bookname);
        if (limit_chapter != 0) {
            map.put("chaptername", num[limit_chapter - 1]);
        }
        map.put("effect", effect);
        map.put("description", description);
        return map;
    }
    
    public static Map<String, Integer> CortegeBookUtil(final int letter_id) {
        final Map<String, Integer> map = new HashMap<String, Integer>();
        int book_id = 0;
        int value = 0;
        int limit_chapter = 0;
        int chapter = 0;
        int limit_value = 0;
        final int[] arrayvalue = { 20, 30, 45, 65, 100, 150, 220, 330, 500, 750 };
        if (letter_id >= 160 && letter_id <= 169) {
            book_id = 1;
        }
        else if (letter_id >= 170 && letter_id <= 179) {
            book_id = 2;
        }
        else if (letter_id >= 180 && letter_id <= 189) {
            book_id = 3;
        }
        else if (letter_id >= 190 && letter_id <= 199) {
            book_id = 4;
        }
        else if (letter_id >= 200 && letter_id <= 209) {
            book_id = 5;
        }
        else if (letter_id >= 210 && letter_id <= 219) {
            book_id = 6;
        }
        else if (letter_id >= 220 && letter_id <= 229) {
            book_id = 7;
        }
        else if (letter_id >= 230 && letter_id <= 239) {
            book_id = 8;
        }
        else if (letter_id == 240) {
            book_id = 9;
        }
        if (book_id == 9) {
            value = 100;
        }
        else {
            chapter = letter_id - (book_id + 15) * 10;
            value = arrayvalue[chapter];
            limit_chapter = chapter + 1;
            limit_value = (int)Math.pow(2.0, chapter + 1) * 10;
        }
        map.put("book_id", book_id);
        map.put("limit_chapter", limit_chapter);
        map.put("chapter", chapter);
        map.put("value", value);
        map.put("limit_value", limit_value);
        return map;
    }
    
    public static ArrayList<MyGoodsBean> getBooks(final int user_id, final int limit_chapter, final int book_id) {
        int minnum = 0;
        int maxnum = 0;
        if (book_id != 0) {
            minnum = (book_id + 15) * 10 + limit_chapter;
            maxnum = (book_id + 15) * 10 + 9;
        }
        return (ArrayList<MyGoodsBean>)CortegeDAO.getUserBooksList(user_id, minnum, maxnum);
    }
    
    public static void EquipBook(final int user_id, final int loc_id, final int cortege_id, final int letter_id) {
        boolean flag = false;
        flag = CortegeDAO.isexist(user_id, letter_id);
        if (flag) {
            final Map<String, Integer> map = CortegeBookUtil(letter_id);
            if (map.get("book_id") != 9) {
                final boolean br = CortegeDAO.EquipBookDAO(loc_id, cortege_id, (int)map.get("book_id"), (int)map.get("limit_chapter"));
                if (br) {
                    Goods_Logic.userAddGoods(user_id, letter_id, -1, 12);
                }
                final String key = "getCortegeBooks|" + cortege_id;
                FluctuantCache.getInstance().terminateCacheObject(key);
            }
        }
    }
    
    public static ArrayList<CortegeCimelia> getCortegeBooks(final int cortege_id, final int loc_id) {
        if (loc_id == 0) {
            ArrayList<CortegeCimelia> list = null;
            final String key = "getCortegeBooks|" + cortege_id;
            if ((list = (ArrayList<CortegeCimelia>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
                list = (ArrayList<CortegeCimelia>)CortegeDAO.getCortegeBooksDAO(cortege_id, 0);
                FluctuantCache.getInstance().putCacheObject(key, (Object)list);
            }
            return list;
        }
        return (ArrayList<CortegeCimelia>)CortegeDAO.getCortegeBooksDAO(cortege_id, loc_id);
    }
    
    public static void CortegeCombinBook(final int user_id, final int loc_id, final int cortege_id, final int letter_id) {
        boolean flag = false;
        flag = CortegeDAO.isexist(user_id, letter_id);
        if (flag) {
            final Map<String, Integer> map = CortegeBookUtil(letter_id);
            final int book_id = map.get("book_id");
            final ArrayList<CortegeCimelia> list = (ArrayList<CortegeCimelia>)CortegeDAO.getCortegeBooksDAO(cortege_id, loc_id);
            final CortegeCimelia bean = list.get(0);
            if (book_id == bean.getBook_id()) {
                int limit_value = 0;
                if (bean.getCurrent_value() == bean.getLimit_value()) {
                    limit_value = (int)Math.pow(2.0, bean.getCurrent_chapter() + 1) * 10;
                }
                final boolean br = CortegeDAO.CortegeCombinBookDAO((int)map.get("limit_chapter"), loc_id, cortege_id, limit_value);
                if (br) {
                    Goods_Logic.userAddGoods(user_id, letter_id, -1, 13);
                }
            }
        }
    }
    
    public static void CortegerLearnBook(final int loc_id, final int cortege_id, final int user_id, final int letter_id) {
        boolean flag = false;
        flag = CortegeDAO.isexist(user_id, letter_id);
        if (flag) {
            final ArrayList<CortegeCimelia> list = (ArrayList<CortegeCimelia>)CortegeDAO.getCortegeBooksDAO(cortege_id, loc_id);
            final CortegeCimelia bean = list.get(0);
            final Map<String, Integer> map = CortegeBookUtil(letter_id);
            int current_value = 0;
            if (bean.getBook_id() == map.get("book_id") || map.get("book_id") == 9) {
                current_value = map.get("value") + bean.getCurrent_value();
            }
            else {
                current_value = map.get("value") * 50 / 100 + bean.getCurrent_value();
            }
            int current_chapter = bean.getCurrent_chapter();
            int limit_value = bean.getLimit_value();
            final int limit_chapter = bean.getLimit_chapter();
            if (current_value >= limit_value) {
                if (current_chapter + 1 >= limit_chapter) {
                    current_value = limit_value;
                    current_chapter = limit_chapter;
                }
                else if (current_chapter != limit_chapter || current_value != limit_value) {
                    current_value -= limit_value;
                    ++current_chapter;
                    limit_value = (int)Math.pow(2.0, current_chapter + 1) * 10;
                }
            }
            if (current_chapter > limit_chapter) {
                current_chapter = limit_chapter;
                current_value = limit_value;
            }
            final boolean br = CortegeDAO.CortegerLearnBookDAO(current_chapter, current_value, limit_value, loc_id, cortege_id);
            if (br) {
                Goods_Logic.userAddGoods(user_id, letter_id, -1, 14);
            }
            final String key = "getCortegeBooks|" + cortege_id;
            FluctuantCache.getInstance().terminateCacheObject(key);
        }
    }
    
    public static String checkupgrade(final int loc_id, final int cortege_id, final int type) {
        String msg = null;
        final ArrayList<CortegeCimelia> list = (ArrayList<CortegeCimelia>)CortegeDAO.getCortegeBooksDAO(cortege_id, loc_id);
        final CortegeCimelia bean = list.get(0);
        if (bean.getLimit_chapter() == 10 && type == 1) {
            msg = "已到最高级,不能合成了";
        }
        else if (bean.getCurrent_chapter() >= bean.getLimit_chapter() && bean.getCurrent_value() >= bean.getLimit_value() && type == 2) {
            msg = "领悟值已满,不能学习了";
        }
        return msg;
    }
    
    public static void RemoveBook(final int loc_id, final int cortege_id, final int user_id) {
        final ArrayList<CortegeCimelia> list = (ArrayList<CortegeCimelia>)CortegeDAO.getCortegeBooksDAO(cortege_id, loc_id);
        final CortegeCimelia bean = list.get(0);
        final int book_id = bean.getBook_id();
        final int limit_chapter = bean.getLimit_chapter();
        final int goodsid = (book_id + 15) * 10 + limit_chapter - 1;
        final boolean br = CortegeDAO.RemoveBookDAO(loc_id, cortege_id);
        if (br) {
            Goods_Logic.userAddGoods(user_id, goodsid, 1, 15);
        }
        final String key = "getCortegeBooks|" + cortege_id;
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static boolean updateCortegeRoleIDByNPCBaseId(final int from_roleid, final int to_roleid, final int npcbaseID) {
        terminateCortegeList(from_roleid);
        terminateCortegeList(to_roleid);
        return CortegeDAO.updateCortegeRoleIDByNPCBaseId(from_roleid, to_roleid, npcbaseID);
    }
    
    public static CortegeBean getCortegeByNpcBaseId(final int roleid, final int base_npc_id) {
        return CortegeDAO.getCortegeByNpcBaseId(roleid, base_npc_id);
    }
    
    public static boolean cortegeUpLvl(final int cortegeid, final int attpoint, final int mp, final int hp, final int ap_p, final int sp_p, final int hp_p, final int mp_p, final int lvl, final int exp, final int mqd) {
        final CortegeBean cb = getCortegeByID(cortegeid);
        if (cb != null) {
            terminateCortegeList(cb.getRoleid());
        }
        boolean up = false;
        if (cb != null) {
            if (cb.getSort() == 5 && lvl > cb.getLvl()) {
                if (cb.getNpc_id() != 958) {
                    CortegeDAO.updateCortegePic(cortegeid, cb.getNpc_base_id(), lvl);
                }
                up = CortegeDAO.updateCortegeSkill(cb.getRoleid(), cortegeid, lvl);
                String newstr2 = new String();
                if (cb.getLvl() < lvl) {
                    if (lvl == 20 && cb.getNpc_id() != 958) {
                        newstr2 = "您的仙宠" + cb.getName() + "已经修炼到20级,进化为第二阶段造型,各数据均大幅提高并已经领悟到一个独特技能，请继续修炼到35级将再次进化!";
                    }
                    if (lvl == 35) {
                        if (cb.getNpc_id() != 958) {
                            if (up) {
                                newstr2 = "您的仙宠" + cb.getName() + "已经修炼到35级,各数据均大幅提高,技能提升1级,熟练度+1500,请继续修炼到50级将再进化到最终造型!";
                            }
                            else {
                                newstr2 = "您的仙宠" + cb.getName() + "已经修炼到35级,各数据均大幅提高,熟练度+1500,请继续修炼到50级将再进化到最终造型!";
                            }
                        }
                        else {
                            newstr2 = "您的仙宠" + cb.getName() + "已经修炼到35级,各数据均大幅提高,熟练度+1500!";
                        }
                    }
                    if (lvl == 50) {
                        if (up) {
                            newstr2 = "您的仙宠" + cb.getName() + "已经修炼到50级,进化为最终造型,技能提升1级,熟练度+2000,请继续修炼到70级将获得更多实力成长!";
                        }
                        else {
                            newstr2 = "您的仙宠" + cb.getName() + "已经修炼到50级,进化为最终造型,熟练度+2000,请继续修炼到70级将获得更多实力成长!";
                        }
                    }
                    if (lvl == 70) {
                        if (up) {
                            newstr2 = "您的仙宠" + cb.getName() + "已经修炼到70级,技能提升1级,熟练度+2500,请继续修炼到90级将获得更多实力成长!";
                        }
                        else {
                            newstr2 = "您的仙宠" + cb.getName() + "已经修炼到70级,熟练度+2500,请继续修炼到90级将获得更多实力成长!";
                        }
                    }
                    if (lvl == 90) {
                        if (up) {
                            newstr2 = "您的仙宠" + cb.getName() + "已经修炼到90级,技能提升1级,熟练度+3000,请继续修炼使您的仙宠获得更强的能力吧!";
                        }
                        else {
                            newstr2 = "您的仙宠" + cb.getName() + "已经修炼到90级,熟练度+3000,请继续修炼使您的仙宠获得更强的能力吧!";
                        }
                    }
                    if (!newstr2.equals("")) {
                        ChatLogic.addPrivateChat(1000, "系统信息", cb.getRoleid(), "", newstr2);
                    }
                }
            }
            final boolean ff = CortegeDAO.cortegeUpLvl(cortegeid, attpoint, mp, hp, ap_p, sp_p, hp_p, mp_p, lvl, exp, mqd);
            User.updateRolePower(Session.getSession(cb.getRoleid()));
            return ff;
        }
        return false;
    }
    
    public static void deleteCortege(final int roleid, final int cortegeid) {
        terminateCortegeList(roleid);
        CortegeDAO.updateCortegeRoleID(-1, cortegeid);
        CortegeDAO.addCortegeZS_Log(roleid, -1, cortegeid, 3);
        terminateCortegeList(roleid);
    }
    
    public static boolean updateCortegeRoleID(final int froleid, final int toroleid, final int cortegeid, final int type) {
        if (CortegeDAO.updateCortegeRoleID(toroleid, cortegeid)) {
            if (toroleid != 1000) {
                final int followCortege = getPlayerFollowCortegeNum(toroleid);
                if (followCortege >= 10 && InnLogic.updateCortegeState(cortegeid, 2, toroleid) == 1) {
                    ChatLogic.addSystemMessage(toroleid, "由于你随行仙宠数量已达到10个,您的仙宠已被存放到童子处.");
                }
            }
            CortegeDAO.addCortegeZS_Log(froleid, toroleid, cortegeid, type);
            terminateCortegeList(toroleid);
            terminateCortegeList(froleid);
            return true;
        }
        return false;
    }
    
    public static boolean updateCortegeRoleID(final int froleid, final int toroleid, final int cortegeid) {
        if (CortegeDAO.updateCortegeRoleID(toroleid, cortegeid)) {
            if (toroleid != 1000) {
                final int followCortege = getPlayerFollowCortegeNum(toroleid);
                if (followCortege > 10 && InnLogic.updateCortegeState(cortegeid, 2, toroleid) == 1) {
                    ChatLogic.addSystemMessage(toroleid, "由于你随行仙宠数量已达到10个,您的仙宠已被放到童子处.");
                }
            }
            CortegeDAO.addCortegeZS_Log(froleid, toroleid, cortegeid, 1);
            terminateCortegeList(toroleid);
            terminateCortegeList(froleid);
            return true;
        }
        return false;
    }
    
    public static void terminateCortege(final int cid) {
        FluctuantCache.getInstance().terminateCacheObject("getCortegeByID_Buf|" + cid);
    }
    
    public static void terminateCortegeList(final int roleid) {
        FluctuantCache.getInstance().terminateCacheObject("getPlayerAllCortege|" + roleid);
        FluctuantCache.getInstance().terminateCacheObject("getUserCortegeSort3|" + roleid);
        FluctuantCache.getInstance().terminateCacheObject("getPlayerFightCortege|" + roleid);
        FluctuantCache.getInstance().terminateCacheObject("getPlayerFollowCortege|" + roleid);
        FluctuantCache.getInstance().terminateCacheObject("getPlayerAllCortegeBySort|" + roleid + "|0");
        FluctuantCache.getInstance().terminateCacheObject("getPlayerAllCortegeBySort|" + roleid + "|1");
        FluctuantCache.getInstance().terminateCacheObject("getPlayerAllCortegeBySort|" + roleid + "|2");
        FluctuantCache.getInstance().terminateCacheObject("getPlayerAllCortegeBySort|" + roleid + "|3");
        FluctuantCache.getInstance().terminateCacheObject("getPlayerAllCortegeBySort|" + roleid + "|4");
        FluctuantCache.getInstance().terminateCacheObject("getPlayerAllCortegeBySort|" + roleid + "|5");
        FluctuantCache.getInstance().terminateCacheObject("getPlayerFollowCortegeBySort|" + roleid + "|0");
        FluctuantCache.getInstance().terminateCacheObject("getPlayerFollowCortegeBySort|" + roleid + "|1");
        FluctuantCache.getInstance().terminateCacheObject("getPlayerFollowCortegeBySort|" + roleid + "|2");
        FluctuantCache.getInstance().terminateCacheObject("getPlayerFollowCortegeBySort|" + roleid + "|3");
        FluctuantCache.getInstance().terminateCacheObject("getPlayerFollowCortegeBySort|" + roleid + "|4");
        FluctuantCache.getInstance().terminateCacheObject("getPlayerFollowCortegeBySort|" + roleid + "|5");
    }
    
    public static void assignCortegeAttPoint(final String sid, final String act, final int type, final CortegeBean cortege, final int point) {
        final Session ses = Session.getSession(sid);
        if (cortege != null && act != null && ses != null && !User.isFight(sid)) {
            AttPointTemp temp = null;
            if (act.equals("add")) {
                temp = (AttPointTemp)ses.getAttribute("cortegeattpointtemp");
                if (temp == null) {
                    temp = new AttPointTemp(cortege.getAttpoint());
                    ses.setAttribute("cortegeattpointtemp", (Object)temp);
                }
                switch (type) {
                    case 1: {
                        temp.addHp_p(point);
                        break;
                    }
                    case 2: {
                        temp.addMp_p(point);
                        break;
                    }
                    case 3: {
                        temp.addAp_p(point);
                        break;
                    }
                    case 4: {
                        temp.addSp_p(point);
                        break;
                    }
                }
            }
            else if (act.equals("desc")) {
                if (point > 0 && point <= 3) {
                    temp = (AttPointTemp)ses.getAttribute("cortegeattpointtemp");
                    if (temp == null) {
                        temp = new AttPointTemp(cortege.getAttpoint());
                        ses.setAttribute("cortegeattpointtemp", (Object)temp);
                    }
                    switch (type) {
                        case 1: {
                            temp.descHp_p(point);
                            break;
                        }
                        case 2: {
                            temp.descMp_p(point);
                            break;
                        }
                        case 3: {
                            temp.descAp_p(point);
                            break;
                        }
                        case 4: {
                            temp.descSp_p(point);
                            break;
                        }
                    }
                }
            }
            else if (act.equals("confirm")) {
                temp = (AttPointTemp)ses.getAttribute("cortegeattpointtemp");
                if (temp != null && temp.getAssignP() <= cortege.getAttpoint()) {
                    CortegeDAO.addCortegeAttPoint(cortege.getId(), temp.getAssignP(), temp.getAp_p(), temp.getSp_p(), temp.getHp_p(), temp.getMp_p());
                    ses.removeAttribute("cortegeattpointtemp");
                }
            }
            else if (act.equals("clear")) {
                ses.removeAttribute("cortegeattpointtemp");
            }
        }
    }
    
    public static int insertCortege(final int role_id, final int npc_id, final int type) {
        final NPCBean npc = NPCLogic.getNpcInfo(npc_id);
        int id = 0;
        if (npc != null) {
            final int index = npc.getName().indexOf("元神");
            int npc_lvl = 0;
            if (index == -1) {
                npc_lvl = npc.getLvl();
            }
            if (npc.getSort() == 4 || npc.getSort() == 3) {
                npc_lvl = 0;
            }
            int pointV = npc_lvl * 8;
            int hp_p = 0;
            int ap_p = 0;
            int sp_p = 0;
            int mp_p = 0;
            int hp_ini = 0;
            int ap_ini = 0;
            int sp_ini = 0;
            int mp_ini = 0;
            int hp = 0;
            int mp = 0;
            final int ap = 0;
            final int sp = 0;
            float czl = 0.0f;
            hp_p = npc_lvl;
            ap_p = npc_lvl;
            sp_p = npc_lvl;
            mp_p = npc_lvl;
            pointV /= 2;
            while (pointV-- > 0) {
                switch (CortegeLogic.rd.nextInt(4)) {
                    default: {
                        continue;
                    }
                    case 0: {
                        ++hp_p;
                        continue;
                    }
                    case 1: {
                        ++ap_p;
                        continue;
                    }
                    case 2: {
                        ++sp_p;
                        continue;
                    }
                    case 3: {
                        ++mp_p;
                        continue;
                    }
                }
            }
            if (npc.getCzl_ini_max() - npc.getCzl_ini_min() > 0.0f) {
                final int temp = CortegeLogic.rd.nextInt(SanGuoUtil.floatToint((npc.getCzl_ini_max() - npc.getCzl_ini_min()) * 100.0f));
                czl = npc.getCzl_ini_min() + temp / 100.0f;
            }
            hp_ini = CortegeLogic.rd.nextInt(npc.getHp_ini_max() - npc.getHp_ini_min() + 1) + npc.getHp_ini_min();
            ap_ini = CortegeLogic.rd.nextInt(npc.getAp_ini_max() - npc.getAp_ini_min() + 1) + npc.getAp_ini_min();
            sp_ini = CortegeLogic.rd.nextInt(npc.getSp_ini_max() - npc.getSp_ini_min() + 1) + npc.getSp_ini_min();
            mp_ini = CortegeLogic.rd.nextInt(npc.getMp_ini_max() - npc.getMp_ini_min() + 1) + npc.getMp_ini_min();
            hp = Formulary.calcNpcMaxHp(0, npc_lvl, hp_p, czl - 0.2f, hp_ini);
            mp = Formulary.calcNpcMaxMp(npc_lvl, mp_p, czl - 0.2f, mp_ini);
            if (getPlayerCortegeNum(role_id) == 0) {
                ChatLogic.addSystemMessage(role_id, "恭喜您获得第一个仙宠,仙宠是您在西游中忠诚的助手,协助您勇猛作战,您可以点击“仙宠”菜单设置仙宠参战.");
            }
            final String name = npc.getName().replaceAll("元神", "");
            final int followCortege = getPlayerFollowCortegeNum(role_id);
            id = CortegeDAO.insertCortege(role_id, npc_id, npc.getRoletype(), name, npc_lvl, SanGuoLogic.getCurLvlNeedExpCount(npc_lvl), 100, 0, 0, hp_ini, mp_ini, ap_ini, sp_ini, hp_p, mp_p, ap_p, sp_p, hp, mp, czl, (followCortege < 10) ? 0 : 2);
            if (followCortege >= 10) {
                final HouseBean hb = InnLogic.getUserHouse(role_id);
                String str = "";
                if (hb == null) {
                    str = "童子";
                }
                else {
                    str = hb.getName();
                }
                ChatLogic.addSystemMessage(role_id, "由于你随行仙宠数量已达到10个,你招降的仙宠已被放到" + str + "处.");
            }
            int npcid = 0;
            if (npc.getBase_npc_id() == 0) {
                npcid = npc.getNpcid();
            }
            else {
                npcid = npc.getBase_npc_id();
            }
            addNPCTalent(npcid, id);
            GoodsDAO.saveLog_FJ(role_id, id, type);
            terminateCortegeList(role_id);
            if (type == 1 && (npc.getSort() == 3 || npc.getSort() == 4)) {
                if (npc.getSort() == 4) {
                    AccomplishmentLogic.updateAccomplishment(role_id, 19, 0, 1);
                }
                else {
                    AccomplishmentLogic.updateAccomplishment(role_id, 20, 0, 1);
                }
            }
        }
        return id;
    }
    
    public static int insertCortegeByLevel(final int role_id, final int npc_id, final int level, final int type) {
        final NPCBean npc = NPCLogic.getNpcInfo(npc_id);
        int id = 0;
        if (npc != null) {
            final int index = npc.getName().indexOf("元神");
            int npc_lvl = 0;
            if (index == -1) {
                npc_lvl = level;
            }
            if (npc.getSort() == 4 || npc.getSort() == 3) {
                npc_lvl = 0;
            }
            int pointV = npc_lvl * 8;
            int hp_p = 0;
            int ap_p = 0;
            int sp_p = 0;
            int mp_p = 0;
            int hp_ini = 0;
            int ap_ini = 0;
            int sp_ini = 0;
            int mp_ini = 0;
            int hp = 0;
            int mp = 0;
            final int ap = 0;
            final int sp = 0;
            float czl = 0.0f;
            while (pointV-- > 0) {
                switch (CortegeLogic.rd.nextInt(4)) {
                    default: {
                        continue;
                    }
                    case 0: {
                        ++hp_p;
                        continue;
                    }
                    case 1: {
                        ++ap_p;
                        continue;
                    }
                    case 2: {
                        ++sp_p;
                        continue;
                    }
                    case 3: {
                        ++mp_p;
                        continue;
                    }
                }
            }
            if (npc.getCzl_ini_max() - npc.getCzl_ini_min() > 0.0f) {
                final int temp = CortegeLogic.rd.nextInt(SanGuoUtil.floatToint((npc.getCzl_ini_max() - npc.getCzl_ini_min()) * 100.0f));
                czl = npc.getCzl_ini_min() + temp / 100.0f;
            }
            hp_ini = CortegeLogic.rd.nextInt(npc.getHp_ini_max() - npc.getHp_ini_min() + 1) + npc.getHp_ini_min();
            ap_ini = CortegeLogic.rd.nextInt(npc.getAp_ini_max() - npc.getAp_ini_min() + 1) + npc.getAp_ini_min();
            sp_ini = CortegeLogic.rd.nextInt(npc.getSp_ini_max() - npc.getSp_ini_min() + 1) + npc.getSp_ini_min();
            mp_ini = CortegeLogic.rd.nextInt(npc.getMp_ini_max() - npc.getMp_ini_min() + 1) + npc.getMp_ini_min();
            hp = Formulary.calcNpcMaxHp(0, npc_lvl, hp_p, czl, hp_ini);
            mp = Formulary.calcNpcMaxMp(npc_lvl, mp_p, czl, mp_ini);
            if (getPlayerCortegeNum(role_id) == 0) {
                ChatLogic.addSystemMessage(role_id, "恭喜您获得第一个仙宠,仙宠是您在西游中忠诚的助手,协助您勇猛作战,您可以点击“仙宠”菜单设置仙宠参战.");
            }
            npc.setName(npc.getName().replaceAll("元神", ""));
            final int followCortege = getPlayerFollowCortegeNum(role_id);
            id = CortegeDAO.insertCortege(role_id, npc_id, npc.getRoletype(), npc.getName(), npc_lvl, SanGuoLogic.getCurLvlNeedExpCount(npc_lvl), 100, 0, 0, hp_ini, mp_ini, ap_ini, sp_ini, hp_p, mp_p, ap_p, sp_p, hp, mp, czl, (followCortege < 10) ? 0 : 2);
            if (followCortege >= 10) {
                final HouseBean hb = InnLogic.getUserHouse(role_id);
                String str = "";
                if (hb == null) {
                    str = "童子";
                }
                else {
                    str = hb.getName();
                }
                ChatLogic.addSystemMessage(role_id, "由于你随行仙宠数量已达到10个,你招降的仙宠已被放到" + str + "处.");
            }
            int npcid = 0;
            if (npc.getBase_npc_id() == 0) {
                npcid = npc.getNpcid();
            }
            else {
                npcid = npc.getBase_npc_id();
            }
            addNPCTalent(npcid, id);
            GoodsDAO.saveLog_FJ(role_id, id, type);
            terminateCortegeList(role_id);
        }
        return id;
    }
    
    public static CortegeBean getCortege(final int cortegeid) {
        return CortegeDAO.getCortege(cortegeid);
    }
    
    public static CortegeBean getMyCortege(final int roleid, final int cortegeid) {
        return CortegeDAO.getMyCortege(roleid, cortegeid);
    }
    
    public static CortegeBean getCortegeByID(final int cortegeid) {
        return CortegeDAO.getCortegeByID(cortegeid);
    }
    
    public static TalentBean getTalent(final int npc_id, final int cid) {
        return CortegeDAO.getTalent(npc_id, cid);
    }
    
    public static boolean addTalent(final int cid, final int talentid) {
        return CortegeDAO.addTalent(cid, talentid);
    }
    
    public static int updateTalentEXP(final int roleid, final int cid, final int add_exp) {
        int rtn = -1;
        final CortegeBean bean = getMyCortege(roleid, cid);
        if (bean != null) {
            final TalentBean talent = getTalent(bean.getUpgrade_npc_id(), cid);
            if (talent != null) {
                if (talent.getTalent_lvl() < SanGuoLogic.getCortegeTalentLvlLimit(bean.getRoletype(), bean.getLvl())) {
                    CortegeDAO.addTalentExp(add_exp, cid);
                    rtn = 0;
                    int lvl = SanGuoLogic.getLvlByTalentExp(talent.getTalent_exp() + 1);
                    if (lvl > talent.getTalent_lvl()) {
                        if (lvl >= SanGuoLogic.getCortegeTalentLvlLimit(bean.getRoletype(), bean.getLvl())) {
                            lvl = SanGuoLogic.getCortegeTalentLvlLimit(bean.getRoletype(), bean.getLvl());
                        }
                        updateTalentLvl(cid, lvl);
                        return 1;
                    }
                }
                else {
                    rtn = -2;
                }
            }
        }
        return rtn;
    }
    
    public static CortegeBean getCortegeByID_Buf(final int cortegeid) {
        CortegeBean bcb = null;
        final String key = "getCortegeByID_Buf|" + cortegeid;
        if ((bcb = (CortegeBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            bcb = CortegeDAO.getCortege(cortegeid);
            FluctuantCache.getInstance().putCacheObject(key, (Object)bcb);
        }
        return bcb;
    }
    
    public static CortegeBean getBestCortegeInfo(final int base_npc_id) {
        CortegeBean bcb = null;
        final String key = "SGgetBestCortegeInfo|" + base_npc_id;
        if ((bcb = (CortegeBean)PermanentCache.getInstance().getCacheObject(key)) == null) {
            bcb = CortegeDAO.getBestCortegeInfo(base_npc_id);
            PermanentCache.getInstance().putCacheObject(key, (Object)bcb);
        }
        return bcb;
    }
    
    public static boolean updateCortegeAtt(final int cortegeid, final int mp, final int hp, final int exp, final int mqd) {
        return CortegeDAO.updateCortegeAtt(cortegeid, mp, hp, exp, mqd);
    }
    
    public static boolean updateCortegePic(final int cortegeid, final int base_cortegeid, final int lvl) {
        return CortegeDAO.updateCortegePic(cortegeid, base_cortegeid, lvl);
    }
    
    public static boolean updateCortegeRoleIDforGM(final int froleid, final int toroleid, final int cortegeid, final int managerid) {
        if (CortegeDAO.updateCortegeRoleIDALL(toroleid, cortegeid)) {
            if (toroleid != 1000) {
                final int followCortege = getPlayerFollowCortegeNum(toroleid);
                if (followCortege > 10 && InnLogic.updateCortegeState(cortegeid, 2, toroleid) == 1) {
                    ChatLogic.addSystemMessage(toroleid, "由于你随行副将数量已达到10个,你的副将已被放到马童处.");
                }
            }
            CortegeDAO.addCortegeZS_Log(froleid, toroleid, cortegeid, 1);
            terminateCortegeList(toroleid);
            terminateCortegeList(froleid);
            return true;
        }
        return false;
    }
    
    public static boolean updateTalentLvl(final int cortegeid, final int lvl) {
        return CortegeDAO.updateTalentLvl(cortegeid, lvl);
    }
    
    public static boolean cortegeTalentUpgrade(final FightAtt cortege) {
        final TalentBean talent = getTalent(cortege.getUpgrade_npc_id(), cortege.getRoleid());
        if (cortege != null && talent != null) {
            final int lvl = SanGuoLogic.getLvlByTalentExp(talent.getTalent_exp());
            if (lvl > talent.getTalent_lvl() && lvl <= SanGuoLogic.getCortegeTalentLvlLimit(cortege.getRoletype(), cortege.getLvl())) {
                updateTalentLvl(cortege.getRoleid(), lvl);
                return true;
            }
        }
        return false;
    }
    
    public static boolean cortegeTalentUpgrade(final int cid, final int npc_id) {
        final TalentBean talent = getTalent(0, cid);
        if (cid != 0 && talent != null) {
            final int lvl = SanGuoLogic.getLvlByTalentExp(talent.getTalent_exp());
            if (lvl > talent.getTalent_lvl()) {
                updateTalentLvl(cid, lvl);
                return true;
            }
        }
        return false;
    }
    
    public static boolean cortegeUpgrade(final FightAtt cortege) {
        if (!cortege.isPlayerCortege()) {
            return false;
        }
        final CortegeBean cortegebean = getMyCortege(cortege.getMasterId(), cortege.getRoleid());
        if (cortege != null && cortegebean != null) {
            final int lvl = SanGuoLogic.getLvlByCurExp(cortege.getExp());
            if (cortege.getLvl() == User.getFJLvlLimit(cortegebean.getRoletype())) {
                final int exp_for_limie_lvl = SanGuoLogic.getNextLvlNeedExpCount(cortege.getLvl() - 1) + 50;
                cortege.setExp(exp_for_limie_lvl);
            }
            else {
                if (lvl > cortege.getLvl()) {
                    final int newLvlpoint = lvl * 8;
                    if (cortegebean.getSort() == 5 && (cortegebean.getLvl() == 20 || cortegebean.getLvl() == 50)) {
                        cortegebean.setCzl(cortegebean.getCzl() + 0.1f);
                    }
                    final int curpoint = cortegebean.getHp_p() + cortegebean.getMp_p() + cortegebean.getAp_p() + cortegebean.getSp_p() + cortegebean.getAttpoint();
                    if (newLvlpoint > curpoint) {
                        int hp = 0;
                        int mp = 0;
                        float czl = 0.0f;
                        if (cortegebean.getLvl() < 20) {
                            czl = cortegebean.getCzl() - 0.2f;
                        }
                        else if (cortegebean.getLvl() >= 20 && cortegebean.getLvl() < 50) {
                            czl = cortegebean.getCzl() - 0.1f;
                        }
                        hp = Formulary.calcNpcMaxHp(cortegebean.getId(), cortege.getLvl() + 1, cortegebean.getHp_p() + 1, czl, cortegebean.getHp_ini());
                        mp = Formulary.calcNpcMaxMp(cortege.getLvl() + 1, cortegebean.getMp_p() + 1, czl, cortegebean.getMp_ini());
                        cortege.increateMqd(100);
                        cortegeUpLvl(cortegebean.getId(), cortegebean.getAttpoint() + 4, mp, hp, cortegebean.getAp_p() + 1, cortegebean.getSp_p() + 1, cortegebean.getHp_p() + 1, cortegebean.getMp_p() + 1, cortege.getLvl() + 1, cortege.getExp(), cortege.getMqd());
                    }
                    else {
                        int hp = 0;
                        int mp = 0;
                        int a = curpoint - newLvlpoint;
                        if (cortegebean.getAttpoint() > 0) {
                            a -= cortegebean.getAttpoint();
                            cortegebean.setAttpoint(0);
                        }
                        if (a > 0 && cortegebean.getHp_p() > 0) {
                            a -= cortegebean.getHp_p();
                            cortegebean.setHp_p(0);
                        }
                        if (a > 0 && cortegebean.getMp_p() > 0) {
                            a -= cortegebean.getMp_p();
                            cortegebean.setMp_p(0);
                        }
                        if (a > 0 && cortegebean.getSp_p() > 0) {
                            a -= cortegebean.getSp_p();
                            cortegebean.setSp_p(0);
                        }
                        if (a > 0 && cortegebean.getAp_p() > 0) {
                            a -= cortegebean.getAp_p();
                            cortegebean.setAp_p(0);
                        }
                        float czl2 = 0.0f;
                        if (cortegebean.getLvl() < 20) {
                            czl2 = cortegebean.getCzl() - 0.2f;
                        }
                        else if (cortegebean.getLvl() >= 20 && cortegebean.getLvl() < 50) {
                            czl2 = cortegebean.getCzl() - 0.1f;
                        }
                        hp = Formulary.calcNpcMaxHp(cortegebean.getId(), cortege.getLvl(), cortegebean.getHp_p(), czl2, cortegebean.getHp_ini());
                        mp = Formulary.calcNpcMaxMp(cortege.getLvl(), cortegebean.getMp_p(), czl2, cortegebean.getMp_ini());
                        cortegeUpLvl(cortegebean.getId(), cortegebean.getAttpoint(), mp, hp, cortegebean.getAp_p(), cortegebean.getSp_p(), cortegebean.getHp_p(), cortegebean.getMp_p(), cortege.getLvl() + 1, cortege.getExp(), cortege.getMqd());
                    }
                    insertUpgradeLogs(cortegebean.getId(), cortegebean.getLvl(), cortegebean.getExp(), lvl, cortege.getExp(), 2);
                    return true;
                }
                if (lvl < cortege.getLvl()) {
                    CortegeDAO.updateCortegeLvl(cortegebean.getId(), lvl);
                }
            }
        }
        return false;
    }
    
    public static boolean updateCortegeDefaultAttackType(final int cid, final int type) {
        return CortegeDAO.updateCortegeDefaultAttackType(cid, type);
    }
    
    public static int addSHJroleCortege(final int roleid, final int npcid, final int sort) {
        return CortegeDAO.addSHJroleCortege(roleid, npcid, sort);
    }
    
    public static String isAllreadyAdd(final int roleid, final int npcid) {
        String ff = "false";
        final String key = "isAllreadyAdd|" + roleid + "|" + npcid;
        if ((ff = (String)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            ff = CortegeDAO.isAllreadyAdd(roleid, npcid);
            FluctuantCache.getInstance().putCacheObject(key, (Object)ff);
        }
        return ff;
    }
    
    public static ArrayList<CortegeBean> getPlayerAllCortege(final int roleid) {
        ArrayList<CortegeBean> list = null;
        final String key = "getPlayerAllCortege|" + roleid;
        if ((list = (ArrayList<CortegeBean>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<CortegeBean>)CortegeDAO.getPlayerAllCortege(roleid);
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static ArrayList<CortegeBean> getPlayerCortegeBynpcid(final int roleid, final int npcid) {
        ArrayList<CortegeBean> list = null;
        final String key = "getPlayerCortegeBynpcid|" + roleid + "|" + npcid;
        if ((list = (ArrayList<CortegeBean>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<CortegeBean>)CortegeDAO.getPlayerCortegeBynpcid(roleid, npcid);
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static ArrayList<CortegeBean> getPlayerFightCortege(final int roleid) {
        ArrayList<CortegeBean> list = null;
        final String key = "getPlayerFightCortege|" + roleid;
        if ((list = (ArrayList<CortegeBean>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<CortegeBean>)CortegeDAO.getPlayerFightCortege(roleid);
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static int getPlayerFightCortegeID(final int roleid) {
        int count = 0;
        count = CortegeDAO.getPlayerFightCortegeID(roleid);
        return count;
    }
    
    public static int getPrizeType(final int roleid, final int type) {
        int count = 0;
        count = CortegeDAO.getPrizeType(roleid, type);
        return count;
    }
    
    public static boolean updateCortegePos(final int cortegeid, final int roleid, final int pos) {
        terminateCortegeList(roleid);
        return CortegeDAO.updateCortegePos(cortegeid, roleid, pos);
    }
    
    public static boolean isCortegeFight(final int cortegeid, final int roleid) {
        boolean a = false;
        final ArrayList<CortegeBean> fightlist = getPlayerFightCortege(roleid);
        for (final CortegeBean bean : fightlist) {
            if (bean.getId() == cortegeid) {
                a = true;
                break;
            }
        }
        return a;
    }
    
    public static void checkPlayerFightCortege(final int roleid, final int lvl) {
        final ArrayList<CortegeBean> fightlist = getPlayerFightCortege(roleid);
        int pos = getUserMaxFightCortege(lvl);
        final VipRoleInfo vip = VipLogic.getUserVipInfo(roleid);
        if (vip != null) {
            if (vip.getLevel() >= 2 && pos < 2) {
                pos = 2;
            }
            if (vip.getLevel() >= 3 && pos < 3) {
                pos = 3;
            }
        }
        if (fightlist.size() > 0 && fightlist.size() > pos) {
            setCortegeRest(fightlist.get(0).getId(), roleid);
        }
    }
    
    public static void setCortegeRest(final int cortegeid, final int roleid) {
        updateCortegePos(cortegeid, roleid, 0);
        User.updateRolePower(Session.getSession(roleid));
    }
    
    public static void preCortegePos(final int cortegeid, final int roleid) {
        final ArrayList<CortegeBean> fightlist = getPlayerFightCortege(roleid);
        int prePos = 0;
        int preCortege = 0;
        for (final CortegeBean bean : fightlist) {
            if (bean.getId() == cortegeid) {
                if (prePos > 0 && preCortege > 0) {
                    updateCortegePos(preCortege, roleid, bean.getPos());
                    updateCortegePos(bean.getId(), roleid, prePos);
                    break;
                }
                break;
            }
            else {
                prePos = bean.getPos();
                preCortege = bean.getId();
            }
        }
    }
    
    public static int getUserMaxFightCortege(final int lvl) {
        if (lvl < 20) {
            return 1;
        }
        if (lvl < 40) {
            return 2;
        }
        return 3;
    }
    
    public static void nextCortegePos(final int cortegeid, final int roleid) {
        final ArrayList<CortegeBean> fightlist = getPlayerFightCortege(roleid);
        int nextPos = 0;
        int nextCortege = 0;
        int i = fightlist.size() - 1;
        while (i >= 0) {
            final CortegeBean bean = fightlist.get(i);
            if (bean.getId() == cortegeid) {
                if (nextPos > 0 && nextCortege > 0) {
                    updateCortegePos(nextCortege, roleid, bean.getPos());
                    updateCortegePos(bean.getId(), roleid, nextPos);
                    break;
                }
                break;
            }
            else {
                nextPos = bean.getPos();
                nextCortege = bean.getId();
                --i;
            }
        }
    }
    
    public static ArrayList<CortegeBean> getPlayerAllCortegeBySort(final int roleid, final int sort) {
        ArrayList<CortegeBean> list = null;
        final String key = "getPlayerAllCortegeBySort|" + roleid + "|" + sort;
        if ((list = (ArrayList<CortegeBean>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<CortegeBean>)CortegeDAO.getPlayerAllCortegeBySort(roleid, sort);
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static ArrayList<CortegeBean> getPlayerFollowCortegeBySort(final int roleid, final int sort) {
        ArrayList<CortegeBean> list = null;
        final String key = "getPlayerFollowCortegeBySort|" + roleid + "|" + sort;
        if ((list = (ArrayList<CortegeBean>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<CortegeBean>)CortegeDAO.getPlayerFollowCortegeBySort(roleid, sort);
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static ArrayList<CortegeBean> getshanhaijing(final int roleid, final int sort, final int order_type) {
        ArrayList<CortegeBean> list = null;
        final String key = "getshanhaijing|" + roleid + "|" + sort + "|" + order_type;
        if ((list = (ArrayList<CortegeBean>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<CortegeBean>)CortegeDAO.getshanhaijing(roleid, sort, order_type);
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static ArrayList<CortegeBean> getshanhaijing(final int roleid, final int sort) {
        ArrayList<CortegeBean> list = null;
        final String key = "getshanhaijing|" + roleid + "|" + sort;
        if ((list = (ArrayList<CortegeBean>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<CortegeBean>)CortegeDAO.getshanhaijing(roleid, sort);
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static ArrayList<CortegeBean> getNPCinfo(final int npcid, final int lvl, final int sort) {
        ArrayList<CortegeBean> list = null;
        final String key = "getNPCinfo|" + npcid + "|" + lvl + "|" + sort;
        if ((list = (ArrayList<CortegeBean>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<CortegeBean>)CortegeDAO.getNPCinfo(npcid, lvl, sort);
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static int getBestCortegeID(final int npc_id) {
        Integer b_id = new Integer(0);
        final String key = "getBestCortegeID|" + npc_id;
        if ((b_id = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            final int b_id_int = CortegeDAO.getBestCortegeID(npc_id);
            if (b_id_int > 0) {
                b_id = new Integer(b_id_int);
                FluctuantCache.getInstance().putCacheObject(key, (Object)b_id);
            }
            return b_id_int;
        }
        return b_id;
    }
    
    public static void clearBF_BestCortegeID(final int npc_id) {
        String key = "getBestCortegeID|" + npc_id;
        FluctuantCache.getInstance().terminateCacheObject(key);
        key = "SGgetBestCortegeInfo|" + npc_id;
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static int getPlayerCortegeNum(final int roleid) {
        return CortegeDAO.getPlayerCortegeNum(roleid);
    }
    
    public static int getPlayerFollowCortegeNum(final int roleid) {
        return CortegeDAO.getPlayerFollowCortegeNum(roleid);
    }
    
    public static float getUpdateEfficiency(final int roleid) {
        float mul = 1.0f;
        final int expmul = Goods_Logic.getCortegeJydExpMul(roleid);
        if (expmul > 0) {
            mul += expmul;
        }
        return mul;
    }
    
    public static JydBean getCortegeJydExpHour(final int roleid) {
        return GoodsDAO.getCortegeJydExpHour(roleid);
    }
    
    public static ArrayList<int[]> getNPCmodeInfo() {
        ArrayList<int[]> list = null;
        final String key = "getNPCmodeInfo|";
        if ((list = (ArrayList<int[]>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<int[]>)CortegeDAO.getNPCmodeInfo();
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static ArrayList<CortegeBean> getUserCortegeSort3(final int roleid) {
        ArrayList<CortegeBean> list = null;
        final String key = "getUserCortegeSort3|" + roleid;
        if ((list = (ArrayList<CortegeBean>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<CortegeBean>)CortegeDAO.getUserCortegeSort3(roleid);
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static CortegeBean getCortegeByID2(final int cortegeid) {
        return CortegeDAO.getCortegeByID2(cortegeid);
    }
    
    public static int getAllSort4Cortege() {
        int count = 0;
        final String key = "getAllSort4Cortege|1";
        if (PermanentCache.getInstance().getCacheObject(key) != null) {
            if ((count = (int)PermanentCache.getInstance().getCacheObject(key)) == 0) {
                count = CortegeDAO.getAllSort4Cortege();
                PermanentCache.getInstance().putCacheObject(key, (Object)count);
            }
        }
        else {
            count = CortegeDAO.getAllSort4Cortege();
            PermanentCache.getInstance().putCacheObject(key, (Object)count);
        }
        return count;
    }
    
    public static void day_cortegesort4clear() {
        PermanentCache.getInstance().terminateCacheObject("getAllSort4Cortege|1");
    }
    
    public static boolean increateCortegeMpHp(final int cortegeid, final int incmp, final int inchp) {
        return CortegeDAO.increateCortegeMpHp(cortegeid, incmp, inchp);
    }
    
    public static int checkCortegeArmingAndBook(final int roleid, final int cortegeId, final int lvl, final int roletype) {
        int count = 0;
        int size = 0;
        if (lvl < 30) {
            count = 0;
        }
        else if (lvl >= 30 && lvl < 60) {
            count = 1;
        }
        else if (lvl >= 60 && lvl < 90) {
            count = 2;
        }
        else if (lvl >= 90) {
            count = 3;
        }
        if (User.getTransformTimes(roletype) > 0) {
            count = 3;
        }
        final int rtn = 1;
        final int armingCount = CortegeArmingDAO.getCortegeArmingCount(cortegeId);
        if (armingCount == -1) {
            return -2;
        }
        final int bookCount = CortegeDAO.getCortegeBooksCount(cortegeId);
        if (bookCount == -1) {
            return -2;
        }
        size = armingCount + bookCount;
        if (size < count) {
            return rtn;
        }
        final List<Arming_Bean> arminglist = (List<Arming_Bean>)CortegeArmingLogic.getCortegeArmingList(cortegeId);
        final ArrayList<CortegeCimelia> booklist = getCortegeBooks(cortegeId, 0);
        if (booklist != null && arminglist != null) {
            if (arminglist.size() > 0) {
                for (final Arming_Bean bean : arminglist) {
                    CortegeArmingLogic.remove(roleid, cortegeId, bean.getId());
                }
            }
            if (booklist.size() > 0) {
                for (final CortegeCimelia bean2 : booklist) {
                    RemoveBook(bean2.getLoc_id(), cortegeId, roleid);
                }
            }
            ChatLogic.addSystemMessage(roleid, "由于您副将身上的装备数量大于副将等级可以装备的数量,为了给玩家提供一个更加公平的游戏平台,所以系统自动解除了您身上的所有装备,为此,给您带来的不便,敬请谅解!");
            return -1;
        }
        return -2;
    }
    
    public static ArrayList<CortegeBean> getAllCortegeByNpcBaseId(final int roleid, final int base_npc_id) {
        return (ArrayList<CortegeBean>)CortegeDAO.getAllCortegeByNpcBaseId(roleid, base_npc_id);
    }
    
    public static int setCortegeFight(final int cortegeid, final String sid) {
        final Session ses = Session.getSessionBySid(sid);
        if (ses == null) {
            return 5;
        }
        final VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
        final CortegeBean cortegeBean = getMyCortege(ses.getRoleid(), cortegeid);
        if (cortegeBean == null) {
            return 1;
        }
        final ArrayList<CortegeBean> list = getPlayerFightCortege(ses.getRoleid());
        if (cortegeBean.getSort() == 3 && list != null && list.size() > 0) {
            for (int i = 0; i < list.size(); ++i) {
                final CortegeBean bean = list.get(i);
                if (cortegeBean != null) {
                    if (bean.getNpc_base_id() == 0) {
                        if (cortegeBean.getNpc_base_id() == bean.getNpc_id()) {
                            return 6;
                        }
                    }
                    else if (cortegeBean.getNpc_base_id() == bean.getNpc_base_id()) {
                        return 6;
                    }
                }
            }
        }
        if (User.getTransformTimes(User.getRoleType(sid)) == 0 && cortegeBean.getLvl() - User.getLvl(sid) > 10) {
            if (vip == null || vip.getLevel() < 1) {
                return 2;
            }
            if ((cortegeBean.getLvl() > 30 || vip.getLevel() < 1) && (cortegeBean.getLvl() > 40 || vip.getLevel() < 4) && (cortegeBean.getLvl() > 50 || vip.getLevel() < 6) && (cortegeBean.getLvl() > 60 || vip.getLevel() < 7) && (cortegeBean.getLvl() > 70 || vip.getLevel() < 8)) {
                return 2;
            }
        }
        if (User.getTransformTimes(cortegeBean.getRoletype()) == 1 && User.getTransformTimes(User.getRoleType(sid)) == 0) {
            return 3;
        }
        if (User.getTransformTimes(cortegeBean.getRoletype()) == 2 && User.getTransformTimes(User.getRoleType(sid)) != 2) {
            return 7;
        }
        final ArrayList<CortegeBean> fightlist = getPlayerFightCortege(ses.getRoleid());
        int wrCount = 0;
        if (User.getBaseRoleType(sid) == 2) {
            ++wrCount;
        }
        for (final CortegeBean bean2 : fightlist) {
            if (bean2.getBaseRoletype() == 2) {
                ++wrCount;
            }
        }
        if (cortegeBean.getBaseRoletype() == 2 && wrCount >= 2) {
            return 4;
        }
        final NPCBean cortegeNpc = NPCLogic.getNpcInfo(cortegeBean.getNpc_id());
        if (cortegeNpc.getOpen_lvl() >= 3) {
            for (final CortegeBean bean3 : fightlist) {
                if (bean3.getNpc_id() == cortegeBean.getNpc_id()) {
                    return 6;
                }
            }
        }
        int pos = getUserMaxFightCortege(User.getLvl(sid));
        if (User.getTransformTimes(User.getRoleType(sid)) > 0) {
            pos = 3;
        }
        if (vip != null) {
            if (vip.getLevel() >= 2 && pos < 2) {
                pos = 2;
            }
            if (vip.getLevel() >= 3 && pos < 3) {
                pos = 3;
            }
        }
        for (final CortegeBean bean4 : fightlist) {
            if (pos > 0) {
                bean4.setPos(pos);
            }
            else {
                bean4.setPos(0);
            }
            if (pos == 1) {
                updateCortegePos(bean4.getId(), ses.getRoleid(), 0);
            }
            else {
                updateCortegePos(bean4.getId(), ses.getRoleid(), bean4.getPos());
            }
            --pos;
        }
        if (pos <= 0) {
            updateCortegePos(cortegeid, ses.getRoleid(), 1);
        }
        else {
            updateCortegePos(cortegeid, ses.getRoleid(), pos);
        }
        User.updateRolePower(ses);
        return 0;
    }
    
    public static ArrayList<Integer> getAllHDhasSendCortegeRoleForMonth() {
        ArrayList<Integer> list = null;
        final String key = "getAllHDhasSendCortegeRoleForMonth|1";
        if ((list = (ArrayList<Integer>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<Integer>)CortegeDAO.getAllHDhasSendCortegeRoleForMonth();
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static Date getHDhasSendCortegeRoleForLast() {
        Date date = null;
        final String key = "getHDhasSendCortegeRoleForLast|1";
        if ((date = (Date)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            date = CortegeDAO.getHDhasSendCortegeRoleForLast();
            FluctuantCache.getInstance().putCacheObject(key, (Object)date);
        }
        return date;
    }
    
    public static boolean checkUserCanGetCortege(final int roleid) {
        final ArrayList<Integer> list = getAllHDhasSendCortegeRoleForMonth();
        if (list != null) {
            for (int i = 0; i < list.size(); ++i) {
                final int id = list.get(i);
                if (roleid == id) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public static void pridictCortegeAttPoint(final String sid, final String act, final int type, final NPCBean cortege, int point) {
        final Session ses = Session.getSession(sid);
        if (cortege != null && act != null && ses != null && !User.isFight(sid)) {
            PriPointTemp temp = null;
            temp = (PriPointTemp)ses.getAttribute("cortegepripointtemp");
            final NPCBean npc = NPCLogic.getNpcInfo(cortege.getNpcid());
            int top_lvl = 100;
            float top_czl = npc.getCzl_ini_max();
            if (User.getTransformTimes(cortege.getRoletype()) > 0) {
                top_lvl = 120;
                top_czl += 0.1f;
            }
            float czl = 0.0f;
            if (point == 11) {
                if (cortege.getCzl() > top_czl) {
                    czl = 0.05f + (cortege.getCzl() - top_czl);
                    top_czl += 0.05f;
                }
                else {
                    czl = 0.05f + (top_czl - cortege.getCzl());
                    top_czl += 0.05f;
                }
            }
            if (point == 12) {
                if (cortege.getCzl() > top_czl) {
                    czl = cortege.getCzl() - top_czl;
                }
                else {
                    czl = top_czl - cortege.getCzl();
                }
            }
            if (act.equals("doinit") && temp == null) {
                temp = new PriPointTemp(cortege.getLvl(), cortege.getLvl(), cortege.getLvl(), cortege.getLvl(), cortege.getLvl() * 4, 0, cortege.getLvl(), 0.0f, cortege.getCzl());
                ses.setAttribute("cortegepripointtemp", (Object)temp);
            }
            if (act.equals("init")) {
                if (temp == null) {
                    temp = new PriPointTemp(cortege.getAp_p(), cortege.getSp_p(), cortege.getHp_p(), cortege.getMp_p(), cortege.getAttpoint(), 0, cortege.getLvl(), 0.0f, cortege.getCzl());
                    ses.setAttribute("cortegepripointtemp", (Object)temp);
                }
            }
            else if (act.equals("add")) {
                switch (type) {
                    case 1: {
                        temp.addHp_p(point);
                        break;
                    }
                    case 2: {
                        temp.addMp_p(point);
                        break;
                    }
                    case 3: {
                        temp.addAp_p(point);
                        break;
                    }
                    case 4: {
                        temp.addSp_p(point);
                        break;
                    }
                    case 5: {
                        if (temp.getChangeLvlP() + cortege.getLvl() + point > top_lvl) {
                            point = top_lvl - cortege.getLvl() - temp.getChangeLvlP();
                        }
                        temp.addlvl_p(point);
                        break;
                    }
                    case 6: {
                        if (temp.getChange_czl() + cortege.getCzl() + czl > top_czl) {
                            czl = top_czl - cortege.getCzl() - temp.getChange_czl();
                        }
                        temp.addczl_p(czl);
                        break;
                    }
                }
            }
            else if (act.equals("desc")) {
                switch (type) {
                    case 1: {
                        temp.descHp_p(point);
                        break;
                    }
                    case 2: {
                        temp.descMp_p(point);
                        break;
                    }
                    case 3: {
                        temp.descAp_p(point);
                        break;
                    }
                    case 4: {
                        temp.descSp_p(point);
                        break;
                    }
                    case 5: {
                        if (cortege.getLvl() + temp.getChangeLvlP() - point < cortege.getLvl()) {
                            point = 0;
                        }
                        temp.desclvl_p(point);
                        break;
                    }
                }
            }
            else if (act.equals("clear")) {
                ses.removeAttribute("cortegepripointtemp");
            }
        }
    }
    
    public static void lingpai_npc_auto_fight(final int side, final ReqListBean req) {
        req.setP1(0);
        req.setP3(0);
        req.setP2(1);
        req.setP4(0);
    }
    
    public static boolean insertUpgradeLogs(final int cortegeid, final int curgrade, final int curexp, final int upgrade, final int upexp, final int uptype) {
        return CortegeDAO.insertUpgradeLogs(cortegeid, curgrade, curexp, upgrade, upexp, uptype);
    }
    
    public static void addNPCTalent(final int npcid, final int id) {
        if (npcid == 364) {
            addTalent(id, 1);
        }
        else if (npcid == 640) {
            addTalent(id, 4);
        }
        else if (npcid == 642) {
            addTalent(id, 6);
        }
        else if (npcid == 639) {
            addTalent(id, 3);
        }
        else if (npcid == 638) {
            addTalent(id, 2);
        }
        else if (npcid == 366) {
            addTalent(id, 5);
        }
        else if (npcid == 1291) {
            addTalent(id, 7);
        }
        else if (npcid == 1292) {
            addTalent(id, 8);
        }
        else if (npcid == 1293) {
            addTalent(id, 9);
        }
        else if (npcid == 1294) {
            addTalent(id, 10);
        }
        else if (npcid == 1295) {
            addTalent(id, 11);
        }
        else if (npcid == 1296) {
            addTalent(id, 12);
        }
        else if (npcid == 1816) {
            addTalent(id, 17);
        }
        else if (npcid == 1818) {
            addTalent(id, 16);
        }
        else if (npcid == 1820) {
            addTalent(id, 15);
        }
        else if (npcid == 1822) {
            addTalent(id, 14);
        }
        else if (npcid == 1824) {
            addTalent(id, 13);
        }
        else if (npcid == 362) {
            addTalent(id, 18);
        }
        else if (npcid == 1873) {
            addTalent(id, 19);
        }
        else if (npcid == 1875) {
            addTalent(id, 20);
        }
        else if (npcid == 1867) {
            addTalent(id, 21);
        }
        else if (npcid == 1869) {
            addTalent(id, 22);
        }
        else if (npcid == 1871) {
            addTalent(id, 23);
        }
        else if (npcid == 1877) {
            addTalent(id, 24);
        }
        else if (npcid == 1879) {
            addTalent(id, 25);
        }
        else if (npcid == 1881) {
            addTalent(id, 26);
        }
        else if (npcid == 1883) {
            addTalent(id, 27);
        }
        else if (npcid == 1885) {
            addTalent(id, 28);
        }
        else if (npcid == 1887) {
            addTalent(id, 29);
        }
        else if (npcid == 1889) {
            addTalent(id, 30);
        }
        else if (npcid == 1891) {
            addTalent(id, 6);
        }
        else if (npcid == 1893) {
            addTalent(id, 31);
        }
        else if (npcid == 1895) {
            addTalent(id, 32);
        }
        else if (npcid == 1897) {
            addTalent(id, 33);
        }
        else if (npcid == 1899) {
            addTalent(id, 34);
        }
        else if (npcid == 1901) {
            addTalent(id, 20);
        }
        else if (npcid == 1903) {
            addTalent(id, 35);
        }
        else if (npcid == 1949||npcid == 1954) {
            addTalent(id, 33);
        }
        else if (npcid == 1951) {
            addTalent(id, 4);
        }
        else if (npcid == 1952) {
            addTalent(id, 26);
        }
    }
}
