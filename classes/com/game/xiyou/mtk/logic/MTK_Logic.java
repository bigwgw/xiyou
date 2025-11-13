package com.game.xiyou.mtk.logic;

import com.game.xiyou.mtk.db.*;
import com.mag8.cache.engine.*;
import com.game.xiyou.manager.*;
import com.sjgo5.forum.Util;
import com.sjgo5.forum.bean.*;
import java.text.*;
import com.sjgo5.wapportal.util.*;
import com.game.xiyou.*;
import com.game.xiyou.hd.*;
import com.game.xiyou.fight.*;
import com.game.xiyou.sky_module.*;
import com.game.xiyou.db.*;
import com.game.xiyou.sky_module.pack.*;
import com.game.xiyou.pay.*;
import com.game.xiyou.logic.*;
import com.game.xiyou.mtk.bean.*;
import java.util.*;
import com.game.xiyou.bean.*;

public class MTK_Logic
{
    private static ArrayList<Subarea_Info> subArea_list;
    private static Hashtable<Integer, Integer> subArea_OC_HT;
    private static long last_olc_time;
    private static int sub_minOL_id;
    private static Random rd;
    private static int need_update_lottery_count;
    private static long last_update_lottery_time;
    private static int master_lottery_count;
    public static boolean today_has_auto_kj;
    public static ArrayList<Integer> buy_role_buf_list;
    private static Random rnd;
    public static int gameBeginTime;
    public static int gameEndTime;
    public static String znq_send_message;
    private static Hashtable<Integer, int[]> card_infos;
    private static Object bug_lottery;
    
    static {
        MTK_Logic.subArea_list = null;
        MTK_Logic.subArea_OC_HT = null;
        MTK_Logic.last_olc_time = 0L;
        MTK_Logic.sub_minOL_id = 0;
        MTK_Logic.rd = new Random();
        MTK_Logic.need_update_lottery_count = 0;
        MTK_Logic.last_update_lottery_time = 0L;
        MTK_Logic.master_lottery_count = 0;
        MTK_Logic.today_has_auto_kj = false;
        MTK_Logic.buy_role_buf_list = new ArrayList<Integer>();
        MTK_Logic.rnd = new Random();
        MTK_Logic.gameBeginTime = 20;
        MTK_Logic.gameEndTime = 22;
        MTK_Logic.znq_send_message = "";
        MTK_Logic.card_infos = null;
        MTK_Logic.bug_lottery = new Object();
    }
    
    public static boolean check_is_51() {
        return TaskThread.now_date != null && TaskThread.now_date.getMonth() == 4 && TaskThread.now_date.getDate() >= 1 && TaskThread.now_date.getDate() <= 3;
    }
    
    public static boolean check_is_54() {
        return TaskThread.now_date != null && TaskThread.now_date.getMonth() == 4 && TaskThread.now_date.getDate() == 4;
    }
    
    public static boolean get_User_Feast_log_buf(final int role, final int feast_id, final int type) {
        Boolean bool = null;
        int day = 0;
        if (TaskThread.now_date != null) {
            day = SanGuoUtil.DAY_OF_MONTH;
        }
        final String key = "MTK_get_User_Feast_log_buf|" + role + "|" + feast_id + "|" + type;
        if ((bool = (Boolean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            bool = new Boolean(MTK_DAO.get_User_Feast_log(role, feast_id, day, type));
            FluctuantCache.getInstance().putCacheObject(key, (Object)bool);
        }
        return bool;
    }
    
    public static void clearFeast_log_buf(final int role, final int feast_id, final int type) {
        final String key = "MTK_get_User_Feast_log_buf|" + role + "|" + feast_id + "|" + type;
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static void clearDayPayCountBuf(final int role_id) {
        int day = 0;
        if (TaskThread.now_date != null) {
            day = TaskThread.now_date.getDate();
        }
        final String key = "MTK_getDayPayCount|" + day + "|" + role_id;
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static int getDayPayCount(final int role_id) {
        Integer count = null;
        int day = 0;
        if (TaskThread.now_date != null) {
            day = TaskThread.now_date.getDate();
        }
        final String key = "MTK_getDayPayCount|" + day + "|" + role_id;
        if ((count = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            count = MTK_DAO.getDayPayCount(role_id);
            FluctuantCache.getInstance().putCacheObject(key, (Object)count);
        }
        return count;
    }
    
    public static int getAftDayPayCount(final int role_id) {
        Integer count = null;
        int day = 0;
        if (TaskThread.now_date != null) {
            day = TaskThread.now_date.getDate();
        }
        final String key = "MTK_getAftDayPayCount|" + day + "|" + role_id;
        if ((count = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            count = MTK_DAO.getAftDayPayCount(role_id);
            FluctuantCache.getInstance().putCacheObject(key, (Object)count);
        }
        return count;
    }
    
    public static int add_User_Feast_log(final int role, final int feast_id, final int day, final int type) {
        return MTK_DAO.add_User_Feast_log(role, feast_id, day, type);
    }
    
    public static boolean get_User_Feast_log(final int role, final int feast_id, final int day, final int type) {
        return MTK_DAO.get_User_Feast_log(role, feast_id, day, type);
    }
    
    public static Hashtable<Integer, int[]> getCard_list() {
        if (MTK_Logic.card_infos == null) {
            MTK_Logic.card_infos = (Hashtable<Integer, int[]>)MTK_DAO.getCard_list_from_DB();
        }
        return MTK_Logic.card_infos;
    }
    
    public static int[] getCard_info(final int card_type, final int amount) {
        getCard_list();
        final Integer key = card_type * 100000 + amount;
        int[] val = null;
        if (MTK_Logic.card_infos != null && MTK_Logic.card_infos.containsKey(key)) {
            val = MTK_Logic.card_infos.get(key);
        }
        else {
            val = new int[] { amount, amount };
        }
        return val;
    }
    
    public static ArrayList<Gonggao_Info> getGonggaoList() {
        ArrayList<Gonggao_Info> list = null;
        final String key = "MTK_getGonggaoList";
        if ((list = (ArrayList<Gonggao_Info>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<Gonggao_Info>)MTK_DAO.getGonggaoList();
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static ArrayList<Gonggao_Info> getGonggaoList_Master() {
        ArrayList<Gonggao_Info> list = null;
        final String key = "MTK_getGonggaoList_Master";
        if ((list = (ArrayList<Gonggao_Info>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<Gonggao_Info>)MTK_DAO.getGonggaoList_Master();
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static Gonggao_Info getGonggaoInfo(final int id) {
        final ArrayList<Gonggao_Info> list = getGonggaoList();
        for (final Gonggao_Info bean : list) {
            if (bean.getId() == id) {
                return bean;
            }
        }
        return null;
    }
    
    public static Gonggao_Info getGonggaoInfo_Master(final int id) {
        final ArrayList<Gonggao_Info> list = getGonggaoList_Master();
        for (final Gonggao_Info bean : list) {
            if (bean.getId() == id) {
                return bean;
            }
        }
        return null;
    }
    
    public static ArrayList<Gonggao_Info> getGonglueList() {
        ArrayList<Gonggao_Info> list = null;
        final String key = "MTK_getGonglueList";
        if ((list = (ArrayList<Gonggao_Info>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<Gonggao_Info>)MTK_DAO.getGonglueList();
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static Gonggao_Info getGonglueInfo(final int id) {
        final ArrayList<Gonggao_Info> list = getGonglueList();
        for (final Gonggao_Info bean : list) {
            if (bean.getId() == id) {
                return bean;
            }
        }
        return null;
    }
    
    public static SiteBean getPlunderSiteByLvl(final int lvl) {
        final ArrayList<SitePlunder> list = (ArrayList<SitePlunder>)SanGuoLogic.getAllSitePlunder();
        for (final SitePlunder bean : list) {
            final SiteBean sitebean = SiteLogic.getSiteInfo(bean.getSiteid());
            if (lvl == bean.getPlunderGrade()) {
                return sitebean;
            }
        }
        return null;
    }
    
    public static int getPlunderSiteIDByLvl(final int lvl) {
        int lvlg = (lvl - 1) / 10 + 1;
        if (lvlg < 1) {
            lvlg = 1;
        }
        if (lvlg > 10) {
            lvlg = 10;
        }
        SiteBean site = null;
        final String key = "MTK_getPlunderSiteByLvl|" + lvlg;
        if ((site = (SiteBean)PermanentCache.getInstance().getCacheObject(key)) == null) {
            site = getPlunderSiteByLvl(lvlg);
            PermanentCache.getInstance().putCacheObject(key, (Object)site);
        }
        if (site != null) {
            return site.getId();
        }
        return 0;
    }
    
    public static int getUserLastSub(final long sky_id) {
        Integer sub_id = null;
        final String key = "MTK_UserLast_Subarea|" + sky_id;
        if ((sub_id = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            sub_id = MTK_DAO.getUserLastSub(sky_id);
            FluctuantCache.getInstance().putCacheObject(key, (Object)sub_id);
        }
        return sub_id;
    }
    
    public static ArrayList<Subarea_Info> getSubareaInfo() {
        ArrayList<Subarea_Info> list = null;
        final String key = "MTK_Subarea_list";
        if ((list = (ArrayList<Subarea_Info>)PermanentCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<Subarea_Info>)MTK_DAO.getSubareaInfo();
            PermanentCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static ArrayList<Subarea_Info> getSubareaAllInfo() {
        ArrayList<Subarea_Info> list = null;
        final String key = "MTK_Subarea_list";
        if ((list = (ArrayList<Subarea_Info>)PermanentCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<Subarea_Info>)MTK_DAO.getSubareaAllInfo();
            PermanentCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static ArrayList<Subarea_Info> common_getSubareaInfo() {
        ArrayList<Subarea_Info> list = null;
        final String key = "MTK_common_Subarea_list";
        if ((list = (ArrayList<Subarea_Info>)PermanentCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<Subarea_Info>)MTK_DAO.common_getSubareaInfo();
            PermanentCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static Subarea_Info getSubareaInfobyID(final int sub_id) {
        ArrayList<Subarea_Info> list = null;
        if (SanGuoUtil.getAppname() != null && SanGuoUtil.getAppname().equals("HYTC")) {
            list = common_getSubareaInfo();
        }
        else {
            list = getSubareaInfo();
        }
        for (final Subarea_Info sinfo : list) {
            if (sinfo.getId() == sub_id) {
                return sinfo;
            }
        }
        return null;
    }
    
    public static synchronized Hashtable<Integer, Integer> getSubareaOnlineInfo() {
        if (System.currentTimeMillis() - MTK_Logic.last_olc_time > 300000L) {
            MTK_Logic.last_olc_time = System.currentTimeMillis();
            MTK_Logic.subArea_OC_HT = (Hashtable<Integer, Integer>)MTK_DAO.getSubareaOnlineCountHT();
            MTK_Logic.sub_minOL_id = 0;
            int tmp_min_c = 1000;
            final Enumeration<Integer> keys = MTK_Logic.subArea_OC_HT.keys();
            while (keys.hasMoreElements()) {
                final Integer id = keys.nextElement();
                final Integer count = MTK_Logic.subArea_OC_HT.get(id);
                final Subarea_Info sinfo = getSubareaInfobyID(id);
                int ol_limit = 1000;
                if (sinfo != null) {
                    ol_limit = sinfo.getOl_limit();
                }
                final int ol_r = count * 1000 / ol_limit;
                if (ol_r < 980 && ol_r < tmp_min_c) {
                    MTK_Logic.sub_minOL_id = id;
                    tmp_min_c = ol_r;
                }
            }
            ArrayList<Subarea_Info> list = null;
            if (SanGuoUtil.getAppname() != null && SanGuoUtil.getAppname().equals("HYTC")) {
                list = common_getSubareaInfo();
            }
            else {
                list = getSubareaInfo();
            }
            MTK_Logic.subArea_list = new ArrayList<Subarea_Info>();
            Subarea_Info tmp_jian = null;
            final Iterator<Subarea_Info> iterator = list.iterator();
            while (iterator.hasNext()) {
                final Subarea_Info sinfo = iterator.next();
                if (sinfo.getId() == MTK_Logic.sub_minOL_id) {
                    if (MTK_Logic.subArea_OC_HT.get(new Integer(sinfo.getId())) != null) {
                        sinfo.setOl_count((int)MTK_Logic.subArea_OC_HT.get(new Integer(sinfo.getId())));
                    }
                    if (sinfo.getOl_count() < sinfo.getOl_limit() - 200) {
                        if (sinfo.getOrder_lvl() == 1) {
                            sinfo.setFull_name(String.valueOf(sinfo.getName()) + "(荐)");
                            sinfo.setR(255);
                            sinfo.setG(255);
                            sinfo.setB(100);
                        }
                        else {
                            sinfo.setFull_name(sinfo.getName());
                            sinfo.setR(255);
                            sinfo.setG(255);
                            sinfo.setB(255);
                        }
                    }
                    else {
                        sinfo.setFull_name(String.valueOf(sinfo.getName()) + " (爆满)");
                        sinfo.setR(255);
                        sinfo.setG(50);
                        sinfo.setB(50);
                    }
                    MTK_Logic.subArea_list.add(sinfo);
                    break;
                }
            }
            final Iterator<Subarea_Info> iterator2 = list.iterator();
            while (iterator2.hasNext()) {
                final Subarea_Info sinfo = iterator2.next();
                if (!MTK_Logic.subArea_list.contains(sinfo) && MTK_Logic.subArea_list.size() < 31) {
                    if (MTK_Logic.subArea_OC_HT.get(new Integer(sinfo.getId())) != null) {
                        sinfo.setOl_count((int)MTK_Logic.subArea_OC_HT.get(new Integer(sinfo.getId())));
                    }
                    if (sinfo.getOl_count() < sinfo.getOl_limit() - 100) {
                        if (sinfo.getOrder_lvl() == 1) {
                            sinfo.setFull_name(String.valueOf(sinfo.getName()) + " (荐)");
                            sinfo.setR(255);
                            sinfo.setG(255);
                            sinfo.setB(100);
                            MTK_Logic.subArea_list.add(sinfo);
                        }
                        else {
                            sinfo.setFull_name(sinfo.getName());
                            sinfo.setR(255);
                            sinfo.setG(255);
                            sinfo.setB(255);
                            MTK_Logic.subArea_list.add(sinfo);
                        }
                    }
                    else if (sinfo.getOrder_lvl() == 1 && tmp_jian == null) {
                        sinfo.setFull_name(String.valueOf(sinfo.getName()) + " (爆满)");
                        sinfo.setR(255);
                        sinfo.setG(255);
                        sinfo.setB(100);
                        tmp_jian = sinfo;
                    }
                    else {
                        sinfo.setFull_name(String.valueOf(sinfo.getName()) + " (爆满)");
                        sinfo.setR(255);
                        sinfo.setG(50);
                        sinfo.setB(50);
                        MTK_Logic.subArea_list.add(sinfo);
                    }
                }
            }
            if (tmp_jian != null) {
                MTK_Logic.subArea_list.add(tmp_jian);
            }
        }
        return MTK_Logic.subArea_OC_HT;
    }
    
    public static int getSubareaMinOnlineInfo() {
        return MTK_Logic.sub_minOL_id;
    }
    
    public static int getSiteImgType(final int siteid) {
        Integer img_type = null;
        final String key = "MTKgetSiteImgType|" + siteid;
        if ((img_type = (Integer)PermanentCache.getInstance().getCacheObject(key)) == null) {
            img_type = MTK_DAO.getSiteImgType(siteid);
            PermanentCache.getInstance().putCacheObject(key, (Object)img_type);
        }
        return img_type;
    }
    
    public static int getSiteFightBGType(final int siteid) {
        int r = 2;
        try {
            r = getSiteImgType(siteid);
        }
        catch (Exception e) {
            r = 2;
        }
        return r;
    }
    
    public static int getNpcSex(final int npcid) {
        Integer sex = null;
        final String key = "MTKgetNpcSex|" + npcid;
        if ((sex = (Integer)PermanentCache.getInstance().getCacheObject(key)) == null) {
            sex = new Integer(MTK_DAO.getNPC_sex(npcid));
            PermanentCache.getInstance().putCacheObject(key, (Object)sex);
        }
        return sex;
    }
    
    public static void send_SubareaList(final SanguoRequest req, final SanguoResponse rps) {
        getSubareaOnlineInfo();
        final int last_id = getUserLastSub(req.getAccount_id());
        if (MTK_Logic.subArea_list != null && MTK_Logic.subArea_list.size() >= 1) {
            final ArrayList<Subarea_Info> tmp_list = new ArrayList<Subarea_Info>();
            for (final Subarea_Info sinfo : MTK_Logic.subArea_list) {
                if (sinfo.getId() == last_id) {
                    tmp_list.add(sinfo);
                    break;
                }
            }
            for (final Subarea_Info sinfo : MTK_Logic.subArea_list) {
                if (!tmp_list.contains(sinfo) && tmp_list.size() < 50) {
                    tmp_list.add(sinfo);
                }
            }
            if (SanGuoUtil.getAppname() != null && SanGuoUtil.getAppname().equals("HYTC")) {
                final Common_Subarea_Pack com_pack = new Common_Subarea_Pack();
                com_pack.setCid(req.getCid());
                com_pack.list = tmp_list;
                rps.bufHT.put(1, com_pack);
            }
            else {
                final Subarea_Pack pack = new Subarea_Pack();
                pack.list = tmp_list;
                rps.bufHT.put(1, pack);
            }
        }
        else if (SanGuoUtil.getAppname() != null && SanGuoUtil.getAppname().equals("HYTC")) {
            if (SanGuoUtil.SUBAREA_ID != 51) {
                process_Login(req, rps);
            }
        }
        else if (SanGuoUtil.SUBAREA_ID != 26 && SanGuoUtil.SUBAREA_ID != 50 && SanGuoUtil.SUBAREA_ID != 100) {
            process_Login(req, rps);
        }
    }
    
    public static void send_quickreg_SubareaList(final SanguoRequest req, final SanguoResponse rps, final int userid) {
        getSubareaOnlineInfo();
        final int last_id = getUserLastSub(userid);
        if (MTK_Logic.subArea_list != null && MTK_Logic.subArea_list.size() >= 1) {
            final ArrayList<Subarea_Info> tmp_list = new ArrayList<Subarea_Info>();
            for (final Subarea_Info sinfo : MTK_Logic.subArea_list) {
                if (sinfo.getId() == last_id) {
                    tmp_list.add(sinfo);
                    break;
                }
            }
            for (final Subarea_Info sinfo : MTK_Logic.subArea_list) {
                if (!tmp_list.contains(sinfo) && tmp_list.size() < 50) {
                    tmp_list.add(sinfo);
                }
            }
            if (SanGuoUtil.getAppname() != null && SanGuoUtil.getAppname().equals("HYTC")) {
                final Common_Subarea_Pack com_pack = new Common_Subarea_Pack();
                com_pack.setId(userid);
                com_pack.setIs_quickreg(1);
                com_pack.setCid(req.getCid());
                com_pack.list = tmp_list;
                rps.bufHT.put(1, com_pack);
            }
            else {
                final Subarea_Pack pack = new Subarea_Pack();
                pack.list = tmp_list;
                rps.bufHT.put(1, pack);
            }
        }
        else if (SanGuoUtil.SUBAREA_ID != 26 && SanGuoUtil.SUBAREA_ID != 50 && SanGuoUtil.SUBAREA_ID != 100) {
            process_Login(req, rps);
        }
    }
    
    public static void send_SubareaList(final SanguoRequest req, final SanguoResponse rps, final int userid) {
        getSubareaOnlineInfo();
        final int last_id = getUserLastSub(userid);
        if (SanGuoUtil.IS_DEBUG) {
            System.out.println("最后登录的分区id" + last_id);
        }
        if (MTK_Logic.subArea_list != null && MTK_Logic.subArea_list.size() > 0) {
            final ArrayList<Subarea_Info> tmp_list = new ArrayList<Subarea_Info>();
            for (final Subarea_Info sinfo : MTK_Logic.subArea_list) {
                if (sinfo.getId() == last_id) {
                    tmp_list.add(sinfo);
                    if ((req.getCid() == 988 || req.getCid() == 989) && (sinfo.getId() == 60 || sinfo.getId() == 62 || sinfo.getId() == 126 || sinfo.getId() == 132 || sinfo.getId() == 141)) {
                        tmp_list.remove(sinfo);
                        break;
                    }
                    break;
                }
            }
            for (final Subarea_Info sinfo : MTK_Logic.subArea_list) {
                if (!tmp_list.contains(sinfo) && tmp_list.size() < 51) {
                    tmp_list.add(sinfo);
                }
                if (req.getCid() > 979 && req.getCid() < 990 && (sinfo.getId() == 60 || sinfo.getId() == 62 || sinfo.getId() == 67 || sinfo.getId() == 126 || sinfo.getId() == 132 || sinfo.getId() == 141 || sinfo.getId() == 56 || sinfo.getId() == 138 || sinfo.getId() == 140)) {
                    tmp_list.remove(sinfo);
                }
            }
            final Common_Subarea_Pack pack = new Common_Subarea_Pack();
            pack.list = tmp_list;
            pack.setCid(req.getCid());
            pack.setId(userid);
            rps.bufHT.put(1, pack);
        }
    }
    
    public static int quickreg_process_Login(final SanguoRequest req, final SanguoResponse rps) {
        final long skyid = req.getAccount_id();
        final Login_Pack login_pack = new Login_Pack();
        login_pack.setSid("");
        login_pack.setRoleCount(0);
        if (SanGuoUtil.SUBAREA_NAME != null && !SanGuoUtil.SUBAREA_NAME.equals("")) {
            login_pack.setOnline_User_Str("<" + SanGuoUtil.SUBAREA_NAME + ">");
        }
        else {
            login_pack.setOnline_User_Str("西游OL");
        }
        login_pack.rolelist = new ArrayList();
        rps.bufHT.put(3, login_pack);
        return 1;
    }
    
    public static int process_Login(final SanguoRequest req, final SanguoResponse rps) {
        if (SanGuoUtil.getAppname() != null && SanGuoUtil.getAppname().equals("HYTC")) {
            if (SanGuoUtil.SUBAREA_ID == 51 || SanGuoUtil.SUBAREA_ID == 2000) {
                send_SubareaList(req, rps);
                return 1;
            }
        }
        else if (SanGuoUtil.SUBAREA_ID == 26 || SanGuoUtil.SUBAREA_ID == 50 || SanGuoUtil.SUBAREA_ID == 100 || SanGuoUtil.SUBAREA_ID == 2000) {
            send_SubareaList(req, rps);
            return 1;
        }
        final int newid = req.getP1();
        try {
            if (SanGuoUtil.getAppname() != null && SanGuoUtil.getAppname().equals("HYTC") && req.getCid() >= 100 && newid == 1) {
                SanGuoDAO.userDownloadCountByCid(req.getAccount_id(), req.getCid());
            }
        }
        catch (Exception ex) {}
        final long skyid = req.getAccount_id();
        final int mem = req.getP4();
        if (skyid == 0L) {
            RequestProcess.sendMsgBox(rps, "登录失败,请退出重新登录.111");
            return 1;
        }
        /*if (SanGuoUtil.getAppname().equals("HYTC")) {
            final MainServerLogon msl = RoleDAO.getUserIdFromMainServerTempForLogon(skyid);
            try {
                if (msl == null) {
                    RequestProcess.sendMsgBox(rps, "登录失败,请退出重新登录.222");
                    return 1;
                }
                final long time = msl.getLast_loggon().getTime();
                if (System.currentTimeMillis() - time > 1350000L) {
                    if (req.getCln_ver() != null && Integer.valueOf(req.getCln_ver()) >= 200 && SanGuoUtil.getAppname() != null && SanGuoUtil.getAppname().equals("HYTC")) {
                        final ArrayList<Msg_New_Type> tylist = new ArrayList<Msg_New_Type>();
                        final Msg_New_Type ty = new Msg_New_Type();
                        ty.setAct_id(809);
                        ty.setButton_name("退出");
                        ty.setP1(0);
                        ty.setP2(0);
                        ty.setP3(0);
                        ty.setP4(0);
                        ty.setP5(0);
                        tylist.add(ty);
                        RequestProcess.sendMsgBox_type20_Sel(rps, "登录"+System.currentTimeMillis()+"超时,请退"+time+"出重新登录.", (ArrayList)tylist);
                    }
                    else {
                        RequestProcess.sendMsgBox_Sel_Type3(rps, "登录超时,请退出重新登录.", "确定", 809, 0, 0, 0, 0, 0, "好的", 809, 0, 0, 0, 0, 0);
                    }
                    return 1;
                }
            }
            catch (Exception ex2) {}
        }*/
        UserBean ub = RoleLogic.merchantUserLogic(String.valueOf(skyid), 1);
        String sid;
        String str = null;
        long s_time=1711944000000L;
       
        if(System.currentTimeMillis()<1711944000000L) {
        	 str=SanGuoUtil.getLeavingTime(Util.formatTime(s_time, "yyyy-MM-dd HH:mm:ss"));
       	 RequestProcess.sendMsgBox(rps, "距离新区开放还有："+str);
            return 1;
       }
        if (ub == null) {
            if (!SanGuoUtil.CAN_CREATE_ROLE) {
                RequestProcess.sendMsgBox(rps, "本区暂停注册,欢迎登陆其他区进行游戏");
                return 1;
            }
           
            if (SanGuoUtil.getAppname() != null && SanGuoUtil.getAppname().equals("HYTC")) {
                String ip = req.getUser_ip();
                if (ip == null) {
                    ip = "error";
                }
                RoleLogic.insertMerchantUserForJava(String.valueOf(skyid), req.getCid(), 0, ip);
                ub = RoleLogic.merchantUserLogicByCid(String.valueOf(skyid), req.getCid());
                final Session ses = new Session(ub);
            }
            else {
                RoleLogic.insertMerchantUser(String.valueOf(skyid), 1, mem);
                ub = RoleLogic.merchantUserLogic(String.valueOf(skyid), 1);
            }
            final Session ses = new Session(ub);
            sid = ses.getSid();
            ses.setMem(mem);
        }
        else {
            if (ub.getId() == -9) {
                RequestProcess.sendMsgBox(rps, "服务器无响应,请稍后再试.");
                return -1;
            }
            sid = RoleDAO.getSidByUserId(ub.getId());
            final Session ses = new Session(ub, sid);
            if (req.getCid() != ub.getV2() && ub.getV2() == 10) {
                ub.setV2(12);
            }
            sid = ses.getSid();
            req.setSid(sid);
            ses.setMem(mem);
        }
        if (sid == null) {
            RequestProcess.sendMsgBox(rps, "服务器无响应,请稍后再试.");
            return -1;
        }
        if (mem != 0) {
            RoleDAO.updateMerchantUserMem(mem, ub.getId());
        }
        final Login_Pack login_pack = new Login_Pack();
        login_pack.setSid(sid);
        final ArrayList<UserRole> rolelist = (ArrayList<UserRole>)RoleLogic.getUserAllRole(ub.getId());
        int c = 0;
        for (final UserRole bean : rolelist) {
            if (!RoleLogic.isDelete(bean.getId())) {
                final String site = RoleLogic.getUserSite(bean.getId());
                if (site != null && site.length() > 0) {
                    bean.setSitename(site);
                }
                else {
                    bean.setSitename("瑶池");
                }
                ++c;
            }
        }
        login_pack.setRoleCount(c);
        if (SanGuoUtil.SUBAREA_NAME != null && !SanGuoUtil.SUBAREA_NAME.equals("")) {
            login_pack.setOnline_User_Str("<" + SanGuoUtil.SUBAREA_NAME + ">");
        }
        else {
            login_pack.setOnline_User_Str("西游OL");
        }
        login_pack.rolelist = rolelist;
        rps.bufHT.put(3, login_pack);
        return 1;
    }
    
    public static int process_Login_change_sid(final SanguoRequest req, final SanguoResponse rps) {
        if (SanGuoUtil.SUBAREA_ID == 26 || SanGuoUtil.SUBAREA_ID == 50 || SanGuoUtil.SUBAREA_ID == 100) {
            send_SubareaList(req, rps);
            return 1;
        }
        final long skyid = req.getAccount_id();
        UserBean ub = RoleLogic.merchantUserLogic(String.valueOf(skyid), 1);
        String sid;
        String str = null;
        long s_time=1697299200000L;
        if(System.currentTimeMillis()<1697299200000L) {
        	str=SanGuoUtil.getLeavingTime(Util.formatTime(s_time, "yyyy-MM-dd HH:mm:ss"));
       	 RequestProcess.sendMsgBox(rps, "距离新区开放还有："+str);
            return 1;
       }
        if (ub == null) {
            if (!SanGuoUtil.CAN_CREATE_ROLE) {
                RequestProcess.sendMsgBox(rps, "本区暂停注册,欢迎登陆其他区进行游戏");
                return 1;
            }
           
            RoleLogic.insertMerchantUser(String.valueOf(skyid), 1);
            ub = RoleLogic.merchantUserLogic(String.valueOf(skyid), 1);
            if (ub != null && ub.getId() == -9) {
                RequestProcess.sendMsgBox(rps, "服务器无响应,请稍后再试.");
                return -1;
            }
            final Session ses = new Session(ub);
            sid = ses.getSid();
        }
        else {
            if (ub.getId() == -9) {
                RequestProcess.sendMsgBox(rps, "服务器无响应,请稍后再试.");
                return -1;
            }
            sid = RoleDAO.getSidByUserId(ub.getId());
            if (sid == null) {
                final Session ses = new Session(ub);
                sid = ses.getSid();
            }
            else if (Session.getSession(sid) != null) {
                final Hashtable aAttribute = Session.getSession(sid).getAllAttribute();
                final Session ses = new Session(ub, sid);
                sid = ses.getSid();
                if (aAttribute != null) {
                    ses.setAllAttribute(aAttribute);
                }
            }
        }
        if (sid == null) {
            RequestProcess.sendMsgBox(rps, "服务器无响应,请稍后再试.");
            return -1;
        }
        final Login_Pack login_pack = new Login_Pack();
        login_pack.setSid(sid);
        final ArrayList<UserRole> rolelist = (ArrayList<UserRole>)RoleLogic.getUserAllRole(ub.getId());
        int c = 0;
        for (final UserRole bean : rolelist) {
            if (!RoleLogic.isDelete(bean.getId())) {
                ++c;
            }
        }
        login_pack.setRoleCount(c);
        if (SanGuoUtil.SUBAREA_NAME != null && !SanGuoUtil.SUBAREA_NAME.equals("")) {
            login_pack.setOnline_User_Str("<" + SanGuoUtil.SUBAREA_NAME + ">");
        }
        else {
            login_pack.setOnline_User_Str("西游");
        }
        login_pack.rolelist = rolelist;
        rps.bufHT.put(3, login_pack);
        return 1;
    }
    
    public static int process_EnterGame(final SanguoRequest req, final SanguoResponse rps, final Session ses, SiteBean site) {
        final int roleid = req.getP1();
        final int version = req.getP5();
        final int wide = req.getP3();
        if (SanGuoUtil.IS_DEBUG) {
            System.out.println("logon_roleid=" + roleid);
        }
        try {
            final LockRoleBean bean = RoleLogic.getLockLogonInfo(roleid);
            if (bean != null && bean.getTime() == -1) {
                RequestProcess.sendMsgBox(rps, "您因违反游戏规则被永久封号!");
                return 1;
            }
            if (bean != null && System.currentTimeMillis() - bean.getLockdate().getTime() < bean.getTime() * 60 * 1000) {
                RequestProcess.sendMsgBox(rps, "您因违反游戏规则被禁止登录" + bean.getTime() / 60 + "小时,现剩余" + RoleLogic.getLockEndTime(bean.getLockdate(), bean.getTime()) + "即可登陆游戏,请稍后访问.");
                return 1;
            }
            if (bean != null) {
                RoleLogic.updateLockState(1000, bean.getId(), roleid, "系统解禁");
            }
            boolean check_pass = false;
            if (SanGuoUtil.IS_DEBUG) {
                System.out.println("logon_ses.getUserId()=" + ses.getUserId());
            }
            final ArrayList<UserRole> rolelist = (ArrayList<UserRole>)RoleLogic.getUserAllRole(ses.getUserId());
            final int c = 0;
            for (final UserRole urbean : rolelist) {
                if (!RoleLogic.isDelete(urbean.getId()) && urbean.getId() == roleid) {
                    check_pass = true;
                    break;
                }
            }
            if (!check_pass) {
                RequestProcess.sendMsgBox(rps, "登陆失败,请稍后再试.");
                System.out.println(" logon Fail!-1  dh  userid == " + ses.getUserId());
                return 1;
            }
            for (final UserRole ur : rolelist) {
                final FightBase fight = FightSessionManager.getBoutFight(FightSessionManager.getPlayerFightKey(ur.getId()));
                if (fight != null && ur.getId() != roleid) {
                    RequestProcess.sendMsgBox(rps, "您的角色\"" + User.reloadUserRole(ur.getId()).getName() + "\"正处于战斗中,不能切换角色!");
                    return 1;
                }
            }
            for (final UserRole ur : rolelist) {
                final boolean a = TreasureSessionManager.isRobTreasure(ur.getId());
                if (a && ur.getId() != roleid) {
                    RequestProcess.sendMsgBox(rps, "您的角色\"" + User.reloadUserRole(ur.getId()).getName() + "\"正在抢宝,不能切换角色!");
                    return 1;
                }
            }
            boolean has_chang_role = false;
            if (ses.getRoleid() != roleid) {
                has_chang_role = true;
            }
            if (roleid > 0 && User.getUserManagerCache(ses.getSid(), roleid) != null) {
                if (has_chang_role) {
                    ses.setLogicActive();
                }
                if (SanGuoUtil.getAppname() != null && SanGuoUtil.getAppname().equals("HYTC")) {
                    RoleDAO.updateUserLastLoggonTime((int)Integer.valueOf(ses.getUserBean().getMerchant_user()));
                }
                ses.setVersion(version);
                ses.setWide(wide);
                ses.removeAttribute("dialogpass");
                ses.removeAttribute("send17");
                site = User.getUserCurSite(req.getSid());
                AccomplishmentLogic.updateAccomplishment(ses.getRoleid(), 12, Tools.getInt(new SimpleDateFormat("yyyyMMdd").format(new Date())), 1);
                AccomplishmentLogic.updateAccomplishment(ses.getRoleid(), 13, 0, User.getHyd(ses.getSid()));
                AccomplishmentLogic.updateAccomplishment(ses.getRoleid(), 14, 0, User.getHyd(ses.getSid()));
                if (User.getUserManagerCache(ses.getSid(), roleid).getUserRole().getPower() == 0) {
                    User.updateRolePower(ses);
                }
                if (req.getIMEI() != null && req.getIMEI().length() > 0) {
                    final String ph = RoleLogic.selectUserIMEI(ses.getUserId(), req.getCid(), req.getIMEI());
                    if (ph == null) {
                        RoleDAO.insertUserIMEI(ses.getUserId(), req.getIMEI(), req.getPhone(), req.getCid());
                        if (req.getCid() == 350) {
                            ses.setIMEI(req.getIMEI());
                        }
                    }
                }
                RequestProcess.send_enter_Game(req, rps, ses, site);
                if (SanGuoUtil.SAVE_ROLE_LOGON_LOG == 1) {
                    MTK_DAO.setUser_Sub_Logon(req.getAccount_id(), SanGuoUtil.SUBAREA_ID, ses.getRoleid());
                }
            }
            else {
                RequestProcess.sendMsgBox(rps, "登陆失败,请稍后再试.");
                System.out.println(" logon Fail!-2  roleid null");
            }
        }
        catch (Exception e) {
            e.printStackTrace();
            RequestProcess.sendMsgBox(rps, "登陆失败,请稍后再试.");
            System.out.println(" logon Fail!-9");
        }
        return 1;
    }
    
    public static int process_Create_Role(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final int p5 = req.getP5();
        String name = "西游新手";
        final int roletype = req.getP1();
        int headIndex = req.getP2();
        if (headIndex < 1 || headIndex > 6) {
            headIndex = new Random().nextInt(6) + 1;
        }
        if (roletype < 1 || roletype > 3) {
            RequestProcess.sendMsgBox(rps, "创建角色失败");
            return 1;
        }
        name = MTK_Util.toSimple(name);
        boolean contain = false;
        if (RequestProcess.filter != null) {
            contain = RequestProcess.filter.containKeyword(name);
            contain = SanGuoUtil.checkFilter(name);
        }
        final ArrayList<UserRole> rolelist = (ArrayList<UserRole>)RoleLogic.getUserAllRole(ses.getUserId());
        for (final UserRole ur : rolelist) {
            final FightBase fight = FightSessionManager.getBoutFight(FightSessionManager.getPlayerFightKey(ur.getId()));
            if (fight != null) {
                RequestProcess.sendMsgBox(rps, "您的角色\"" + User.reloadUserRole(ur.getId()).getName() + "\"正处于战斗中,不能创建角色!");
                return 1;
            }
        }
        int sex = 0;
        int r = 0;
        if (contain) {
            r = -2;
        }
        else {
            r = HelpDAO.creation_role(name, req.getSid());
        }
        if (r > 0) {
            HelpDAO.updateNew_Role_ID(ses.getUserId(), r);
            HelpDAO.update_Role_Type(r, roletype);
            if (p5 > 0) {
                HelpDAO.update_Role_Ver(r, p5);
            }
            User.reloadUserRole(r);
            HospitalLogic.cure_do(r, req.getSid());
            int modeid = 0;
            int header = 0;
            int armid = 0;
            Label_0745: {
                switch (roletype) {
                    case 1: {
                        switch (headIndex) {
                            case 1: {
                                modeid = 1;
                                header = 1;
                                armid = 1;
                                sex = 1;
                                break;
                            }
                            case 2: {
                                modeid = 2;
                                header = 2;
                                armid = 1;
                                sex = 1;
                                break;
                            }
                            case 3: {
                                modeid = 3;
                                header = 3;
                                armid = 1;
                                sex = 1;
                                break;
                            }
                            case 4: {
                                modeid = 4;
                                header = 4;
                                armid = 1;
                                sex = 0;
                                break;
                            }
                            case 5: {
                                modeid = 5;
                                header = 5;
                                armid = 1;
                                sex = 0;
                                break;
                            }
                            case 6: {
                                modeid = 6;
                                header = 6;
                                armid = 1;
                                sex = 0;
                                break;
                            }
                        }
                        break;
                    }
                    case 3: {
                        switch (headIndex) {
                            case 1: {
                                modeid = 7;
                                header = 7;
                                armid = 6;
                                sex = 1;
                                break;
                            }
                            case 2: {
                                modeid = 8;
                                header = 8;
                                armid = 6;
                                sex = 1;
                                break;
                            }
                            case 3: {
                                modeid = 9;
                                header = 9;
                                armid = 6;
                                sex = 1;
                                break;
                            }
                            case 4: {
                                modeid = 10;
                                header = 10;
                                armid = 6;
                                sex = 0;
                                break;
                            }
                            case 5: {
                                modeid = 11;
                                header = 11;
                                armid = 6;
                                sex = 0;
                                break;
                            }
                            case 6: {
                                modeid = 12;
                                header = 12;
                                armid = 6;
                                sex = 0;
                                break;
                            }
                        }
                        break;
                    }
                    case 2: {
                        switch (headIndex) {
                            case 1: {
                                modeid = 13;
                                header = 13;
                                armid = 11;
                                sex = 1;
                                break Label_0745;
                            }
                            case 2: {
                                modeid = 14;
                                header = 14;
                                armid = 11;
                                sex = 1;
                                break Label_0745;
                            }
                            case 3: {
                                modeid = 15;
                                header = 15;
                                armid = 11;
                                sex = 1;
                                break Label_0745;
                            }
                            case 4: {
                                modeid = 16;
                                header = 16;
                                armid = 11;
                                sex = 0;
                                break Label_0745;
                            }
                            case 5: {
                                modeid = 17;
                                header = 17;
                                armid = 11;
                                sex = 0;
                                break Label_0745;
                            }
                            case 6: {
                                modeid = 18;
                                header = 18;
                                armid = 11;
                                sex = 0;
                                break Label_0745;
                            }
                        }
                        break;
                    }
                }
            }
            AccomplishmentLogic.getUserAccPointBean(r);
            HelpDAO.update_Role_Icon2(r, modeid, header, armid);
            if (sex == 0) {
                HelpDAO.update_Role_Sex(r, sex);
            }
            int titleid = 0;
            switch (roletype) {
                case 1: {
                    titleid = 1;
                    break;
                }
                case 2: {
                    titleid = 14;
                    break;
                }
                case 3: {
                    titleid = 27;
                    break;
                }
            }
            if (titleid > 0) {
                TitleLogic.increateUserTitle(r, titleid);
                TitleDAO.createUserYear(r);
                TitleLogic.increateUserHistory(r, 1, "进入西游游戏");
            }
            User.reloadUserRole(req.getSid());
            ses.setRoleid(r);
            if (User.getUserCurSite(req.getSid()).getId() != 4) {
                SiteLogic.setUserCurSite(req.getSid(), 4, 5);
            }
            final SiteBean site = SiteLogic.getSiteInfo(4);
            SiteLogic.setSiteUser(1, site.getId(), User.getRoleId(req.getSid()), User.getRoleName(req.getSid()), User.getLvl(req.getSid()), User.getSex(req.getSid()), User.getRoleType(req.getSid()));
            if (!SanGuoUtil.getAppname().equals("HYTC") && req.getAct_id() != 392) {
                rps.bufHT.remove(3);
            }
            if (SanGuoUtil.getAppname() != null && SanGuoUtil.getAppname().equals("HYTC")) {
                try {
                    HelpDAO.update_ff_state0for2(ses.getUserId());
                    RoleLogic.update186UserffState0for2((int)Integer.valueOf(ses.getUserBean().getMerchant_user()));
                }
                catch (Exception ex) {}
            }
            if (p5 > 0) {
                ses.setAttribute("cln_ver", (Object)new Integer(p5));
            }
            ses.setLogicActive();
            ses.removeAttribute("send17");
            ses.removeAttribute("dialogpass");
            ses.removeAttribute("pathhelp");
            ses.removeAttribute("fightfinishmission");
            ses.removeAttribute("pathhelp");
            RequestProcess.need_Path_Help(req, rps, ses, site);
            SiteLogic.routeEnterSiteUser(ses.getSid(), ses.getRoleid(), User.getUserCurSiteId(ses.getSid()));
            req.setP5(0);
            RequestProcess.send_Site_Npc_List(req, rps, ses, site);
            RequestProcess.sendGN_Item_Info(req, rps, ses);
            RequestProcess.sendSiteInfo(req, rps, ses);
            RequestProcess.sendUserInfo(req, rps, ses);
            RequestProcess.sendChat_Short(req, rps, ses, site);
            RequestProcess.sendUserStateInfo(req, rps, ses);
            RequestProcess.send_Site_user_List(req, rps, ses, site);
            RequestProcess.send_SHOW(req, rps, ses);
            RequestProcess.send_shortcut_menu(req, rps, ses);
            RequestProcess.sendChat_ALL(req, rps, ses, site);
            ses.removeAttribute("savename");
            ses.removeAttribute("sect");
            req.setP1(6);
            req.setP2(0);
            req.setP3(0);
            req.setP4(0);
            req.setP5(0);
            RequestProcess.automatic_Routing_NPC(req, rps, ses, site);
            if (SanGuoUtil.SAVE_ROLE_LOGON_LOG == 1) {
                MTK_DAO.setUser_Sub_Logon(req.getAccount_id(), SanGuoUtil.SUBAREA_ID, ses.getRoleid());
            }
            if (req.getIMEI() != null && req.getIMEI().length() > 0) {
                final String ph = RoleLogic.selectUserIMEI(ses.getUserId(), req.getCid(), req.getIMEI());
                if (ph == null) {
                    RoleDAO.insertUserIMEI(ses.getUserId(), req.getIMEI(), req.getPhone(), req.getCid());
                    if (req.getCid() == 350) {
                        ses.setIMEI(req.getIMEI());
                    }
                    SanGuoUtil.playerUpgrade_spec_oper(ses, 2);
                }
            }
            if (SanGuoUtil.getAppname() != null && SanGuoUtil.getAppname().equals("HYTC")) {
                RoleDAO.updateUserLastLoggonTime((int)Integer.valueOf(ses.getUserBean().getMerchant_user()));
            }
        }
        else {
            switch (r) {
                case -1: {
                    RequestProcess.sendMsgBox(rps, "请填写名称,不能为空或大于5个字符!");
                    break;
                }
                case -2: {
                    RequestProcess.sendMsgBox(rps, "不允许使用该名称!");
                    break;
                }
                case -3: {
                    RequestProcess.sendMsgBox(rps, "该角色名称已被使用,请用其它名称!");
                    break;
                }
                case -5: {
                    RequestProcess.sendMsgBox(rps, "你已经创建过3个角色,不能再创建了!");
                    break;
                }
                case -9: {
                    RequestProcess.sendMsgBox(rps, "新建角色出错,请重新操作!");
                    break;
                }
            }
            final ChangeState_Pack pack = new ChangeState_Pack();
            pack.setNew_State(1);
            rps.bufHT.put(391, pack);
        }
        return 1;
    }
    
    public static int process_mission_NPC(final SanguoRequest req, final SanguoResponse rps, final Session ses, SiteBean site) {
        final int npcid = req.getP1();
        int reply = req.getP2();
        final int base_id;
        final int state;
        int missionid = state = (base_id = req.getP3());
        boolean go = true;
        int id = 0;
        int diaid = 0;
        try {
            diaid = (int)ses.getAttribute("savename");
        }
        catch (Exception e2) {
            diaid = 0;
        }
        try {
            HDUtil.loadHdInfo();
        }
        catch (Exception ex) {}
        int misstate = 0;
        if (npcid == 171) {
            final UserMission mis = Mission.getUserMission(ses.getRoleid(), 171, 1);
            try {
                misstate = mis.getMissionstate();
            }
            catch (Exception e3) {
                misstate = 0;
            }
        }
        final String username = User.getUserName(ses.getSid());
        if (diaid == 701) {
            RequestUserInfo.save_user_name(req, rps, ses);
        }
        else if (npcid == 171 && username.equals("西游新手") && misstate == 2) {
            RequestUserInfo.save_user_name(req, rps, ses);
        }
        else {
            boolean rtn_site = true;
            if (npcid < 0) {
                return 1;
            }
            try {
                if (npcid == 2400) {
                    final NpcDialog_Pack ndPack = new NpcDialog_Pack();
                    ndPack.setNpcid(2400);
                    final ArrayList<String[]> conlist = new ArrayList<String[]>();
                    final String tmpS = "又到三月三日王母寿诞,瑶池之中挤满了前来贺寿的各路神仙.###卷帘大将正在瑶池迎客,先去找他打个招呼吧";
                    final int idx = tmpS.indexOf("###");
                    String[] cc = new String[2];
                    String tmpCS = "";
                    String tmpPS = "";
                    String[] aa = new String[2];
                    if (idx > 0) {
                        cc = tmpS.split("###");
                        if (tmpCS != null) {
                            for (int i = 0; i < cc.length; ++i) {
                                aa = new String[2];
                                String[] tmp = new String[2];
                                tmpCS = cc[i];
                                if (i == cc.length - 1) {
                                    final int a = tmpCS.indexOf("!@#");
                                    if (a < 0) {
                                        tmpPS = null;
                                        aa[0] = "1";
                                        tmpCS = tmpCS.replace("///", "");
                                        tmpCS = tmpCS.replace("username", User.getUserName(ses.getSid()));
                                        aa[1] = tmpCS;
                                        conlist.add(aa);
                                    }
                                    else {
                                        tmp = tmpCS.split("!@#");
                                        if (tmp.length > 0) {
                                            aa[0] = "1";
                                            tmpCS = tmp[0];
                                            tmpCS = tmpCS.replace("///", "");
                                            tmpCS = tmpCS.replace("username", User.getUserName(ses.getSid()));
                                            aa[1] = tmpCS;
                                            conlist.add(aa);
                                            aa = new String[] { "2", null };
                                            tmpPS = tmp[1];
                                            tmpPS = tmpPS.replace("<br/>", "");
                                            tmpPS = tmpPS.replace("username", User.getUserName(ses.getSid()));
                                            aa[1] = tmpPS;
                                            conlist.add(aa);
                                        }
                                    }
                                }
                                else {
                                    aa[0] = "1";
                                    if (i > 0) {
                                        tmpCS = tmpCS.substring(2, tmpCS.length() - 1);
                                    }
                                    tmpCS = tmpCS.replace("///", "");
                                    tmpCS = tmpCS.replace("username", User.getUserName(ses.getSid()));
                                    aa[1] = tmpCS;
                                    conlist.add(aa);
                                }
                            }
                        }
                    }
                    ndPack.setConlist((ArrayList)conlist);
                    ndPack.setNoheader(1);
                    ndPack.setType((short)0);
                    ndPack.setConlist((ArrayList)conlist);
                    ndPack.setType((short)0);
                    ndPack.setHeader(0);
                    rps.bufHT.put(205, ndPack);
                    rtn_site = false;
                    ses.removeAttribute("logo");
                }
                else if (site.getId() == 34 && npcid == 555 && Mission.getUserMissionForNPC555(ses.getRoleid(), 3, 61) == null) {
                    final SiteBean sb = SiteLogic.getSiteInfo(User.getUserFromSiteId(req.getSid()));
                    final SiteBean sb2 = SiteLogic.getSiteInfo(User.getUserHomePlace(ses.getSid()));
                    final NpcDialog_Pack ndPack2 = new NpcDialog_Pack();
                    ndPack2.setUsername(User.getUserName(req.getSid()));
                    ndPack2.setNpcid(555);
                    ndPack2.setNpcName("判官");
                    ndPack2.setHeader(64);
                    final int homeplace = User.getUserHomePlace(req.getSid());
                    final ArrayList<DialogReply> list = new ArrayList<DialogReply>();
                    final DialogReply reply_1 = new DialogReply();
                    final DialogReply reply_2 = new DialogReply();
                    if (!User.isFight(req.getSid())) {
                        User.setRoleHp(ses.getRoleid(), User.getMaxHp(req.getSid()));
                        User.setCacheHp(req.getSid(), User.getMaxHp(req.getSid()));
                    }
                    reply_1.setContent(String.valueOf(sb.getName()) + "(战败地)");
                    reply_1.setAct_id(1437);
                    reply_1.setP1(sb.getId());
                    reply_2.setContent(String.valueOf(sb2.getName()) + "(定居地)");
                    reply_2.setAct_id(1437);
                    reply_2.setP1(sb2.getId());
                    list.add(reply_1);
                    list.add(reply_2);
                    ndPack2.setList((ArrayList)list);
                    ndPack2.setContent("你气数未尽,可速回阳间");
                    ndPack2.setPrizemessage("");
                    ndPack2.setType((short)3);
                    rps.bufHT.put(205, ndPack2);
                    rtn_site = false;
                }
                else if (npcid == 1002) {
                    final NpcDialog_Pack ndPack = new NpcDialog_Pack();
                    ndPack.setUsername(User.getUserName(req.getSid()));
                    ndPack.setNpcid(1002);
                    ndPack.setNpcName("充值使者");
                    ndPack.setHeader(99);
                    final ArrayList<DialogReply> list2 = new ArrayList<DialogReply>();
                    final DialogReply reply_3 = new DialogReply();
                    final DialogReply reply_4 = new DialogReply();
                    reply_3.setContent("充值金砖");
                    reply_3.setAct_id(1198);
                    reply_4.setContent("充值奖励说明");
                    reply_4.setAct_id(11980);
                    list2.add(reply_3);
                    list2.add(reply_4);
                    ndPack.setList((ArrayList)list2);
                    ndPack.setContent("充值使者");
                    ndPack.setPrizemessage("");
                    ndPack.setType((short)3);
                    rps.bufHT.put(205, ndPack);
                    rtn_site = false;
                }
                else if (npcid == 1322) {
                    final NpcDialog_Pack ndPack = new NpcDialog_Pack();
                    ndPack.setUsername(User.getUserName(req.getSid()));
                    ndPack.setNpcid(1322);
                    ndPack.setNpcName("千里眼");
                    ndPack.setHeader(202);
                    final ArrayList<DialogReply> list2 = new ArrayList<DialogReply>();
                    final DialogReply reply_3 = new DialogReply();
                    reply_3.setContent("千里追踪");
                    reply_3.setAct_id(1345);
                    list2.add(reply_3);
                    ndPack.setList((ArrayList)list2);
                    ndPack.setContent("想找谁?我来帮你追踪!!");
                    ndPack.setPrizemessage("");
                    ndPack.setType((short)3);
                    rps.bufHT.put(205, ndPack);
                    rtn_site = false;
                }
                else {
                    if (npcid == 6058 && site.existMedicineshop()) {
                        req.setP1(0);
                        return RequestHD.send_hd_phone_cj_npc_page(req, rps, ses);
                    }
                    if (npcid == 6062 && site.existMedicineshop()) {
                        req.setP1(0);
                        return RequestHD.send_hd_phone_kj_npc_page(req, rps, ses);
                    }
                    if (npcid == 6623) {
                        req.setP1(0);
                        return RequestActivity.NewAreaCJPrizePage(req, rps, ses);
                    }
                    if (npcid == 12610) {
                        final NpcDialog_Pack ndPack = new NpcDialog_Pack();
                        NPCBean npc = null;
                        npc = NPCLogic.getNpcInfo(1261);
                        ndPack.setUsername(User.getUserName(req.getSid()));
                        ndPack.setNpcid(1261);
                        ndPack.setNpcName("猪八戒");
                        ndPack.setHeader(npc.getHeader());
                        final ArrayList<DialogReply> list3 = new ArrayList<DialogReply>();
                        final DialogReply reply_5 = new DialogReply();
                        final DialogReply reply_6 = new DialogReply();
                        reply_5.setContent("兑换诛仙剑(伪)");
                        reply_5.setAct_id(4003);
                        list3.add(reply_5);
                        reply_6.setContent("主要活动说明");
                        reply_6.setAct_id(4001);
                        list3.add(reply_6);
                        ndPack.setList((ArrayList)list3);
                        ndPack.setContent("");
                        ndPack.setPrizemessage("");
                        ndPack.setType((short)3);
                        rps.bufHT.put(205, ndPack);
                        rtn_site = false;
                    }
                    else if (HD.npcList.contains(npcid)) {
                        final HDNpcInfoBean bean = HDLogic.getHDNpcInfoByNpcSiteid(npcid, site.getId());
                        if (bean != null) {
                            final NpcDialog_Pack ndPack3 = new NpcDialog_Pack();
                            ndPack3.setUsername(User.getUserName(req.getSid()));
                            ndPack3.setNpcid(bean.getPic());
                            ndPack3.setNpcName(bean.getName());
                            ndPack3.setHeader(bean.getHeader());
                            final ArrayList<DialogReply> list3 = new ArrayList<DialogReply>();
                            final DialogReply reply_4 = new DialogReply();
                            reply_4.setContent("走着,进去瞧瞧");
                            reply_4.setAct_id(npcid);
                            if (npcid == 6032) {
                                reply_4.setP1(146);
                            }
                            list3.add(reply_4);
                            ndPack3.setList((ArrayList)list3);
                            ndPack3.setContent(bean.getName());
                            ndPack3.setPrizemessage("");
                            ndPack3.setType((short)3);
                            rps.bufHT.put(205, ndPack3);
                            rtn_site = false;
                        }
                    }
                    else if (npcid == 1568) {
                        final NpcDialog_Pack ndPack = new NpcDialog_Pack();
                        final GLN_Page_Pack gpPack = new GLN_Page_Pack();
                        ndPack.setUsername(User.getUserName(req.getSid()));
                        ndPack.setNpcid(1568);
                        ndPack.setNpcName("齐天大圣");
                        ndPack.setHeader(120);
                        final ArrayList<DialogReply> list3 = new ArrayList<DialogReply>();
                        final DialogReply reply_5 = new DialogReply();
                        reply_5.setAct_id(1999);
                        reply_5.setContent("传送乾坤点将台");
                        reply_5.setP1(94);
                        reply_5.setP2(50);
                        reply_5.setP3(50);
                        list3.add(reply_5);
                        final DialogReply reply_6 = new DialogReply();
                        reply_6.setAct_id(7500);
                        reply_6.setContent("乾坤斗法大会");
                        list3.add(reply_6);
                        ndPack.setList((ArrayList)list3);
                        ndPack.setContent("找吾何事？");
                        ndPack.setPrizemessage("");
                        ndPack.setType((short)3);
                        rps.bufHT.put(205, ndPack);
                        rtn_site = false;
                    }
                    else if (npcid == 6003) {
                        final NpcDialog_Pack ndPack = new NpcDialog_Pack();
                        ndPack.setUsername(User.getUserName(req.getSid()));
                        ndPack.setNpcid(6003);
                        ndPack.setNpcName("观音菩萨");
                        ndPack.setHeader(79);
                        final ArrayList<DialogReply> list2 = new ArrayList<DialogReply>();
                        final DialogReply reply_3 = new DialogReply();
                        reply_3.setContent("洗点");
                        reply_3.setAct_id(1602);
                        list2.add(reply_3);
                        ndPack.setList((ArrayList)list2);
                        ndPack.setContent("洗点使者");
                        ndPack.setPrizemessage("");
                        ndPack.setType((short)3);
                        rps.bufHT.put(205, ndPack);
                        rtn_site = false;
                    }
                    else {
                        if (npcid == 9000) {
                            req.setP1(1001);
                            req.setP2(0);
                            req.setP4(0);
                            return RequestChat.send_chat_private(req, rps, ses);
                        }
                        if (npcid == 9999) {
                            final NpcDialog_Pack ndPack = new NpcDialog_Pack();
                            ndPack.setNoheader(1);
                            ArrayList<SiteMissionDialog> dialoglist = new ArrayList<SiteMissionDialog>();
                            dialoglist = (ArrayList<SiteMissionDialog>)Mission.getSiteMissionDialog(site.getId());
                            ArrayList<UserMission> userMission = new ArrayList<UserMission>();
                            Mission.terminateCacheUnDoneMission1(ses.getRoleid(), 1);
                            userMission = (ArrayList<UserMission>)Mission.getUserAllUnDoneMission1(ses.getRoleid(), 1);
                            for (final SiteMissionDialog bean2 : dialoglist) {
                                final ArrayList<String[]> conlist2 = new ArrayList<String[]>();
                                if (userMission != null) {
                                    for (int k = 0; k < userMission.size(); ++k) {
                                        UserMission mission = new UserMission();
                                        mission = userMission.get(k);
                                        if (mission.getMissionid() == bean2.getMission_id() && mission.getMissionstate() >= bean2.getStart_state() && mission.getMissionstate() <= bean2.getEnd_state()) {
                                            String tmpS2 = bean2.getDialog();
                                            final int idx2 = tmpS2.indexOf("###");
                                            String[] cc2 = new String[2];
                                            String tmpCS2 = "";
                                            String tmpPS2 = "";
                                            String[] aa2 = new String[2];
                                            if (idx2 > 0) {
                                                cc2 = tmpS2.split("###");
                                                if (tmpCS2 != null) {
                                                    for (int j = 0; j < cc2.length; ++j) {
                                                        aa2 = new String[2];
                                                        String[] tmp2 = new String[2];
                                                        tmpCS2 = cc2[j];
                                                        if (j == cc2.length - 1) {
                                                            final int a2 = tmpCS2.indexOf("!@#");
                                                            if (a2 < 0) {
                                                                tmpPS2 = null;
                                                                aa2[0] = "1";
                                                                tmpCS2 = tmpCS2.replace("///", "");
                                                                tmpCS2 = tmpCS2.replace("username", User.getUserName(ses.getSid()));
                                                                aa2[1] = tmpCS2;
                                                                conlist2.add(aa2);
                                                            }
                                                            else {
                                                                tmpCS2 = tmpCS2.replace("///", "");
                                                                tmp2 = tmpCS2.split("!@#");
                                                                if (tmp2.length > 0) {
                                                                    aa2[0] = "1";
                                                                    tmpCS2 = tmp2[0];
                                                                    tmpCS2 = tmpCS2.replace("///", "");
                                                                    tmpCS2 = tmpCS2.replace("username", User.getUserName(ses.getSid()));
                                                                    aa2[1] = tmpCS2;
                                                                    conlist2.add(aa2);
                                                                    aa2 = new String[] { "2", null };
                                                                    tmpPS2 = tmp2[1];
                                                                    tmpPS2 = tmpPS2.replace("<br/>", "");
                                                                    tmpPS2 = tmpPS2.replace("username", User.getUserName(ses.getSid()));
                                                                    aa2[1] = tmpPS2;
                                                                    conlist2.add(aa2);
                                                                }
                                                            }
                                                        }
                                                        else {
                                                            aa2[0] = "1";
                                                            tmpCS2 = tmpCS2.replace("///", "");
                                                            tmpCS2 = tmpCS2.replace("username", User.getUserName(ses.getSid()));
                                                            aa2[1] = tmpCS2;
                                                            conlist2.add(aa2);
                                                        }
                                                    }
                                                }
                                            }
                                            else if (tmpS2 != null) {
                                                String[] tmp3 = new String[2];
                                                final int a3 = tmpS2.indexOf("!@#");
                                                if (a3 < 0) {
                                                    tmpPS2 = null;
                                                    aa2[0] = "1";
                                                    tmpS2 = tmpS2.replace("///", "");
                                                    tmpS2 = tmpS2.replace("username", User.getUserName(ses.getSid()));
                                                    aa2[1] = tmpS2;
                                                    conlist2.add(aa2);
                                                }
                                                else {
                                                    tmp3 = tmpS2.split("!@#");
                                                    if (tmp3.length > 0) {
                                                        aa2[0] = "1";
                                                        tmpCS2 = tmp3[0];
                                                        tmpCS2 = tmpCS2.replace("///", "");
                                                        tmpCS2 = tmpCS2.replace("username", User.getUserName(ses.getSid()));
                                                        aa2[1] = tmpCS2;
                                                        conlist2.add(aa2);
                                                        aa2 = new String[] { "2", null };
                                                        tmpPS2 = tmp3[1];
                                                        tmpPS2 = tmpPS2.replace("<br/>", "");
                                                        tmpPS2 = tmpPS2.replace("username", User.getUserName(ses.getSid()));
                                                        aa2[1] = tmpPS2;
                                                        conlist2.add(aa2);
                                                    }
                                                }
                                            }
                                            ndPack.setConlist((ArrayList)conlist2);
                                            ndPack.setType((short)0);
                                            ndPack.setHeader(880000 + bean2.getType());
                                            rps.bufHT.put(205, ndPack);
                                            rtn_site = false;
                                        }
                                    }
                                }
                            }
                        }
                        else {
                            SiteNPC npcinfo = NPCLogic.getSiteNpcInfo(site.getId(), npcid);
                            if (npcid == 1906) {
                                final NPCBean npc = NPCLogic.getNpcInfo(1906);
                                npcinfo = new SiteNPC();
                                npcinfo.setSiteid(site.getId());
                                npcinfo.setNpcid(npcid);
                                npcinfo.setHp(npc.getHp());
                                npcinfo.setRoletype(npc.getRoletype());
                                npcinfo.setName(npc.getName());
                                npcinfo.setDescr(npc.getDescr());
                                npcinfo.setPic(npc.getPic());
                                npcinfo.setLvl(npc.getLvl());
                                npcinfo.setHeader(npc.getHeader());
                                npcinfo.setResourceid(npc.getResourceid());
                                npcinfo.setType_id(npc.getType_id());
                            }
                            if (HDUtil.isActStart(86, 0) && npcid == 1935) {
                                final NPCBean npc = NPCLogic.getNpcInfo(1935);
                                npcinfo = new SiteNPC();
                                npcinfo.setSiteid(site.getId());
                                npcinfo.setNpcid(npcid);
                                npcinfo.setHp(npc.getHp());
                                npcinfo.setRoletype(npc.getRoletype());
                                npcinfo.setName(npc.getName());
                                npcinfo.setDescr(npc.getDescr());
                                npcinfo.setPic(npc.getPic());
                                npcinfo.setLvl(npc.getLvl());
                                npcinfo.setHeader(npc.getHeader());
                                npcinfo.setResourceid(npc.getResourceid());
                                npcinfo.setType_id(npc.getType_id());
                            }
                            if (SanGuoUtil.has_UPGAME && HDUtil.isActStart(87, 0) && npcid == 1936 && HDLogic.selectUpGame() < 2000) {
                                final NPCBean npc = NPCLogic.getNpcInfo(1936);
                                npcinfo = new SiteNPC();
                                npcinfo.setSiteid(site.getId());
                                npcinfo.setNpcid(npcid);
                                npcinfo.setHp(npc.getHp());
                                npcinfo.setRoletype(npc.getRoletype());
                                npcinfo.setName(npc.getName());
                                npcinfo.setDescr(npc.getDescr());
                                npcinfo.setPic(npc.getPic());
                                npcinfo.setLvl(npc.getLvl());
                                npcinfo.setHeader(npc.getHeader());
                                npcinfo.setResourceid(npc.getResourceid());
                                npcinfo.setType_id(npc.getType_id());
                            }
                            int count1 = 0;
                            ArrayList<MissionBean> mission2 = new ArrayList<MissionBean>();
                            if (npcinfo != null) {
                                NpcDialog dialog = null;
                                if (ses != null && npcinfo != null) {
                                    boolean has_TJ = false;
                                    mission2 = (ArrayList<MissionBean>)Mission.getNpcMission(npcinfo.getNpcid());
                                    for (int l = 0; l < mission2.size(); ++l) {
                                        final MissionBean bean3 = mission2.get(l);
                                        if (bean3.getId() == 34) {
                                            FluctuantCache.getInstance().terminateCacheObject("SGgetNpcMission|" + npcid);
                                            mission2 = (ArrayList<MissionBean>)Mission.getNpcMission(npcid);
                                            break;
                                        }
                                    }
                                    for (int l = 0; l < mission2.size(); ++l) {
                                        MissionBean mbean = new MissionBean();
                                        mbean = mission2.get(l);
                                        final UserMission usermission = Mission.getUserMission(ses.getRoleid(), npcid, mbean.getId());
                                        int missionstate = 0;
                                        if (usermission != null) {
                                            missionstate = usermission.getMissionstate();
                                        }
                                        ArrayList<NpcDialog> dialist = (ArrayList<NpcDialog>)Mission.getNpcAllDialogByRoleid(ses.getRoleid(), npcid, mbean.getId());
                                        for (int m = 0; m < dialist.size(); ++m) {
                                            final NpcDialog bean4 = dialist.get(m);
                                            final MissionBean misbean = Mission.getMissionInfo(bean4.getMissionId());
                                            if (misbean.getType() == 2) {
                                                FluctuantCache.getInstance().terminateCacheObject("getNpcAllDialogByRoleid|" + npcid + "|" + bean4.getMissionId() + "|" + ses.getRoleid());
                                                dialist = (ArrayList<NpcDialog>)Mission.getNpcAllDialogByRoleid(ses.getRoleid(), npcid, mbean.getId());
                                                break;
                                            }
                                        }
                                        if (dialist != null && dialist.size() > 0) {
                                            for (final NpcDialog bean5 : dialist) {
                                                if (missionstate >= bean5.getStart_state() && missionstate <= bean5.getEnd_state() && missionstate > 0) {
                                                    DialogAction dialogAction = null;
                                                    boolean add = false;
                                                    final MissionBean misbean2 = Mission.getMissionInfo(bean5.getMissionId());
                                                    if (misbean2.getType() == 2) {
                                                        dialogAction = Mission.getDialogAction1(bean5.getId(), ses.getRoleid());
                                                    }
                                                    else {
                                                        dialogAction = Mission.getDialogAction(bean5.getId());
                                                    }
                                                    if (dialogAction != null) {
                                                        add = (dialogAction.getNextState() != 0);
                                                    }
                                                    if (!add) {
                                                        continue;
                                                    }
                                                    missionid = bean5.getMissionId();
                                                    ++count1;
                                                }
                                            }
                                        }
                                    }
                                    if (reply >= 0 && base_id > 0) {
                                        final ArrayList<DialogReply> dialogReply = (ArrayList<DialogReply>)ses.getAttribute("dialogreply");
                                        int dialog_mission = 0;
                                        try {
                                            dialog_mission = (int)ses.getAttribute("missionid");
                                        }
                                        catch (NullPointerException ex2) {}
                                        if (reply > 0) {
                                            --reply;
                                        }
                                        ses.removeAttribute("dialogreply");
                                        ses.removeAttribute("missionid");
                                        if (dialogReply != null && dialogReply.size() > 0 && reply >= 0 && reply < dialogReply.size() && dialog_mission > 0) {
                                            final DialogReply bean6 = dialogReply.get(reply);
                                            if (bean6.getNpc_id() == npcid) {
                                                if (bean6.getNextState() != 0) {
                                                    if (base_id != 0 && base_id != missionid) {
                                                        missionid = base_id;
                                                    }
                                                    Mission.updateUserMissionState(ses.getRoleid(), dialog_mission, bean6.getNextState(), (npcinfo == null) ? 0 : npcinfo.getNpcid());
                                                    int dia_id = 0;
                                                    try {
                                                        dia_id = (int)ses.getAttribute("dialogid");
                                                    }
                                                    catch (Exception ex3) {}
                                                    final NpcDialogPass pass = Mission.getNPCDialogPass(dia_id);
                                                    if (pass != null) {
                                                        ses.setAttribute("dialogpass", (Object)pass);
                                                        go = false;
                                                        final SiteBean si = User.getUserCurSite(ses.getSid());
                                                        if (Mission.getMissionInfo(dialog_mission).getType() == 4) {
                                                            pass.setNeedFight(1);
                                                        }
                                                        RequestProcess.npd_dialog_pass(req, rps, ses, si, pass);
                                                    }
                                                    if (bean6.getNextState() < 0) {
                                                        final MissionBean mb = Mission.getMissionInfo(dialog_mission);
                                                        if (mb != null && !mb.getName().equals("")) {
                                                            ses.setAttribute("mis_end_name", (Object)mb.getName());
                                                        }
                                                    }
                                                    has_TJ = true;
                                                }
                                                else {
                                                    go = false;
                                                }
                                            }
                                        }
                                    }
                                    if (state == 0 && npcinfo.getType_id() == 10) {
                                        count1 = 2;
                                    }
                                    dialog = Mission.getNpcDialog(ses.getSid(), site.getId(), npcinfo.getNpcid(), missionid, count1, base_id);
                                    if (dialog != null && dialog.getId() > 0) {
                                        if (dialog.getId() == 701) {
                                            id = 701;
                                            ses.setAttribute("savename", (Object)id);
                                        }
                                        if (dialog.isFightNpc()) {
                                            if (FbManager.usermap.containsKey(ses.getRoleid())) {
                                                final int cid = FbManager.usermap.get(ses.getRoleid()).getCid();
                                                if (FbManager.fightboss.get(String.valueOf(cid) + "|" + npcinfo.getNpcid()) != null) {
                                                    final int rid = FbManager.fightboss.get(String.valueOf(cid) + "|" + npcinfo.getNpcid());
                                                    final Session s = Session.getSession(rid);
                                                    if (s != null) {
                                                        final SiteBean si2 = User.getUserCurSite(s.getSid());
                                                        if (!User.isFight(s.getSid()) || si2.getArea_id() != 9) {
                                                            FbManager.fightboss.remove(String.valueOf(cid) + "|" + npcinfo.getNpcid());
                                                        }
                                                    }
                                                    else {
                                                        FbManager.fightboss.remove(String.valueOf(cid) + "|" + npcinfo.getNpcid());
                                                    }
                                                    if (FbManager.usermap.containsKey(rid)) {
                                                        RequestProcess.sendChangeState(rps, 1);
                                                        RequestProcess.sendMsgBox(rps, "boss正在被队友挑战中，请稍后再试!");
                                                        return 1;
                                                    }
                                                    FbManager.fightboss.put(String.valueOf(cid) + "|" + npcid, ses.getRoleid());
                                                }
                                                else {
                                                    FbManager.fightboss.put(String.valueOf(cid) + "|" + npcid, ses.getRoleid());
                                                }
                                            }
                                            final NPCBean bean7 = NPCLogic.getSiteMissionNpcById(site.getId(), npcid);
                                            FightBase fight = null;
                                            if (FbManager.usermap.containsKey(ses.getRoleid())) {
                                                if (FbLogic.selectFbCaseByCid(FbManager.usermap.get(ses.getRoleid()).getCid(), 2) != null) {
                                                    final int siteid = FbLogic.selectPlayerCaseSite(ses.getRoleid(), FbManager.usermap.get(ses.getRoleid()).getCid());
                                                    req.setP1(siteid);
                                                    SanGuoDAO.updateRoleSite(ses.getRoleid(), siteid, siteid, 0);
                                                    RequestProcess.mission_transfer(req, rps, ses);
                                                    User.setCacheHp(ses.getSid(), User.getMaxHp(ses.getSid()));
                                                    User.setCacheMp(ses.getSid(), User.getMaxMp(ses.getSid()));
                                                    User.setRoleHp(ses.getRoleid(), User.getMaxHp(req.getSid()));
                                                    User.setRoleMp(ses.getRoleid(), User.getMaxMp(req.getSid()));
                                                    User.setUserRole(ses.getSid(), User.getUserRole(ses.getSid()), ses.getRoleid());
                                                    RequestFb.send_fb_success(req, rps, ses);
                                                    return 1;
                                                }
                                                if (ses.getAttribute("fbd") != null && new StringBuilder().append(ses.getAttribute("fbd")).toString().split("/").length == 2) {
                                                    final int cid2 = FbManager.usermap.get(ses.getRoleid()).getCid();
                                                    if (cid2 != Integer.parseInt(new StringBuilder().append(ses.getAttribute("fbd")).toString().split("/")[1])) {
                                                        ses.removeAttribute("fbd");
                                                        return 1;
                                                    }
                                                    final int siteid2 = FbLogic.selectPlayerCaseSite(ses.getRoleid(), cid2);
                                                    req.setP1(siteid2);
                                                    SanGuoDAO.updateRoleSite(ses.getRoleid(), siteid2, siteid2, 0);
                                                    RequestProcess.mission_transfer(req, rps, ses);
                                                    User.setCacheHp(ses.getSid(), User.getMaxHp(ses.getSid()));
                                                    User.setCacheMp(ses.getSid(), User.getMaxMp(ses.getSid()));
                                                    User.setRoleHp(ses.getRoleid(), User.getMaxHp(req.getSid()));
                                                    User.setRoleMp(ses.getRoleid(), User.getMaxMp(req.getSid()));
                                                    User.setUserRole(ses.getSid(), User.getUserRole(ses.getSid()), ses.getRoleid());
                                                    RequestProcess.sendMsgBox(rps, "副本时间已结束，挑战失败!");
                                                    FbManager.fightcase.remove(FbManager.usermap.get(ses.getRoleid()).getCid());
                                                    FbManager.fightboss.remove(FbManager.usermap.get(ses.getRoleid()).getCid());
                                                    FbManager.usermap.remove(ses.getRoleid());
                                                    RequestFb.send_fb_index(req, rps, ses);
                                                    ses.removeAttribute("fbd");
                                                    return 1;
                                                }
                                                else {
                                                    fight = (FightBase)FightLogic.initPlayerPlunderBOSSAIPK(ses.getSid(), FbManager.getFBAINpcList(npcid, User.getLvl(ses.getRoleid())));
                                                    fight.setLeadPlayer2(npcid);
                                                }
                                            }
                                            else {
                                                fight = (FightBase)FightLogic.initPlayerVsMissionNpcBoutFight(req.getSid(), site.getId(), bean7);
                                            }
                                            if (fight != null) {
                                                ses.setAttribute("MTK_Fight_Name", (Object)bean7.getName());
                                                send_init_fight_info(req, rps, ses, site, fight);
                                                return 1;
                                            }
                                            if (User.getHp(req.getSid()) != 0) {
                                                fight = FightSessionManager.getBoutFight(User.getFightKey(req.getSid()));
                                                if (fight != null) {
                                                    send_init_fight_info(req, rps, ses, site, fight);
                                                }
                                                return 1;
                                            }
                                            RequestProcess.sendChangeState(rps, 1);
                                            RequestProcess.sendMsgBox(rps, "你没有气血值，不能参加战斗！");
                                        }
                                        else {
                                            final NpcDialog_Pack ndPack4 = new NpcDialog_Pack();
                                            boolean flag = false;
                                            ndPack4.setUsername(User.getUserName(req.getSid()));
                                            ndPack4.setNpcid(npcinfo.getNpcid());
                                            ndPack4.setNpcName(npcinfo.getName());
                                            ndPack4.setHeader(npcinfo.getHeader());
                                            ArrayList<DialogReply> dialogReply2 = new ArrayList<DialogReply>();
                                            int count2 = 0;
                                            boolean ff = false;
                                            if (state == 0) {
                                                if (mission2.size() > 1 && npcinfo.getType_id() != 10) {
                                                    flag = true;
                                                    for (int i2 = 0; i2 < mission2.size(); ++i2) {
                                                        MissionBean mbean2 = new MissionBean();
                                                        mbean2 = mission2.get(i2);
                                                        final DialogReply dia = new DialogReply();
                                                        final UserMission usermission2 = Mission.getUserMission(ses.getRoleid(), npcid, mbean2.getId());
                                                        int missionstate2 = 0;
                                                        if (usermission2 != null) {
                                                            missionstate2 = usermission2.getMissionstate();
                                                        }
                                                        final ArrayList<NpcDialog> dialist2 = (ArrayList<NpcDialog>)Mission.getNpcAllDialogByRoleid(ses.getRoleid(), npcid, mbean2.getId());
                                                        if (dialist2 != null && dialist2.size() > 0) {
                                                            for (final NpcDialog bean8 : dialist2) {
                                                                if (missionstate2 >= bean8.getStart_state() && missionstate2 <= bean8.getEnd_state() && missionstate2 > 0) {
                                                                    DialogAction dialogAction2 = null;
                                                                    boolean add2 = false;
                                                                    final MissionBean misbean3 = Mission.getMissionInfo(bean8.getMissionId());
                                                                    if (misbean3.getType() == 2) {
                                                                        dialogAction2 = Mission.getDialogAction1(bean8.getId(), ses.getRoleid());
                                                                    }
                                                                    else {
                                                                        dialogAction2 = Mission.getDialogAction(bean8.getId());
                                                                    }
                                                                    if (dialogAction2 != null) {
                                                                        add2 = (dialogAction2.getNextState() != 0);
                                                                    }
                                                                    dia.setReplyid(i2 + 1);
                                                                    dia.setContent(mbean2.getName());
                                                                    dia.setMissionid(bean8.getMissionId());
                                                                    if (mbean2.getType() != 2) {
                                                                        dia.setState(2);
                                                                    }
                                                                    if (!add2) {
                                                                        continue;
                                                                    }
                                                                    dialogReply2.add(dia);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                if (npcinfo.getType_id() == 10 && mission2.size() > 0) {
                                                    DialogReply dia2 = new DialogReply();
                                                    for (final MissionBean mbean2 : mission2) {
                                                        final UserMission usermission2 = Mission.getUserMission(ses.getRoleid(), npcid, mbean2.getId());
                                                        int missionstate2 = 0;
                                                        if (usermission2 != null) {
                                                            missionstate2 = usermission2.getMissionstate();
                                                        }
                                                        final ArrayList<NpcDialog> dialist2 = (ArrayList<NpcDialog>)Mission.getNpcAllDialogByRoleid(ses.getRoleid(), npcid, mbean2.getId());
                                                        if (dialist2 != null && dialist2.size() > 0) {
                                                            for (final NpcDialog bean8 : dialist2) {
                                                                if (missionstate2 >= bean8.getStart_state() && missionstate2 <= bean8.getEnd_state() && missionstate2 >= 0) {
                                                                    DialogAction dialogAction2 = null;
                                                                    boolean add2 = false;
                                                                    final MissionBean misbean3 = Mission.getMissionInfo(bean8.getMissionId());
                                                                    if (misbean3.getType() == 2) {
                                                                        dialogAction2 = Mission.getDialogAction1(bean8.getId(), ses.getRoleid());
                                                                    }
                                                                    else {
                                                                        dialogAction2 = Mission.getDialogAction(bean8.getId());
                                                                    }
                                                                    if (dialogAction2 != null) {
                                                                        add2 = (dialogAction2.getNextState() != 0);
                                                                    }
                                                                    dia2 = new DialogReply();
                                                                    dia2.setReplyid(count2++);
                                                                    dia2.setContent(mbean2.getName());
                                                                    dia2.setMissionid(mbean2.getId());
                                                                    if (mbean2.getType() != 2) {
                                                                        dia2.setState(2);
                                                                    }
                                                                    if (!add2) {
                                                                        continue;
                                                                    }
                                                                    dialogReply2.add(dia2);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    if (npcinfo.getNpcid() == 572 || npcinfo.getNpcid() == 732) {
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1272);
                                                        dia2.setContent("打造装备");
                                                        dialogReply2.add(dia2);
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1275);
                                                        dia2.setContent("矿石操作");
                                                        dialogReply2.add(dia2);
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1273);
                                                        dia2.setContent("宝石操作");
                                                        dialogReply2.add(dia2);
                                                    }
                                                    else if (npcinfo.getNpcid() == 571 || npcinfo.getNpcid() == 731) {
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1455);
                                                        dia2.setContent("金砖交易");
                                                        dialogReply2.add(dia2);
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1451);
                                                        dia2.setContent("银两存取");
                                                        dialogReply2.add(dia2);
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1453);
                                                        dia2.setContent("金砖存取");
                                                        dialogReply2.add(dia2);
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1198);
                                                        dia2.setContent("购买金砖");
                                                        dialogReply2.add(dia2);
                                                    }
                                                    else if (npcinfo.getNpcid() == 672 || npcinfo.getNpcid() == 733) {
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1265);
                                                        dia2.setP1(4);
                                                        dia2.setContent("购买物品");
                                                        dialogReply2.add(dia2);
                                                    }
                                                    else if (npcinfo.getNpcid() == 1048) {
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1437);
                                                        dia2.setP1(59);
                                                        dia2.setContent("阴阳界");
                                                        dialogReply2.add(dia2);
                                                    }
                                                    else if (npcinfo.getNpcid() == 1049) {
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1437);
                                                        dia2.setP1(18);
                                                        dia2.setContent("乌鸡国");
                                                        dialogReply2.add(dia2);
                                                    }
                                                    else if (npcid == 1002) {
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1198);
                                                        dia2.setContent("充值金砖");
                                                        dialogReply2.add(dia2);
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1198);
                                                        dia2.setContent("充值奖励说明");
                                                        dialogReply2.add(dia2);
                                                    }
                                                    else if (npcinfo.getNpcid() == 244 || npcinfo.getNpcid() == 667 || npcinfo.getNpcid() == 916) {
                                                        if (npcinfo.getNpcid() == 244) {
                                                            final MateMemBean mmb = MateLogic.getMateMemBeanByUserID(ses.getRoleid());
                                                            if (mmb == null) {
                                                                dia2 = new DialogReply();
                                                                dia2.setReplyid(count2++);
                                                                dia2.setAct_id(1346);
                                                                dia2.setContent("义结金兰");
                                                                dialogReply2.add(dia2);
                                                            }
                                                            else if (mmb.getCreateUser() == ses.getRoleid() && mmb.getSite() == site.getId() && mmb.getState() == 0) {
                                                                final int mate_id = MateLogic.getMateMemBeanByUserID(ses.getRoleid()).getMate_id();
                                                                dia2 = new DialogReply();
                                                                dia2.setReplyid(count2++);
                                                                dia2.setContent("继续结拜");
                                                                dia2.setAct_id(1342);
                                                                dia2.setP1(mate_id);
                                                                dia2.setP2(5);
                                                                dialogReply2.add(dia2);
                                                            }
                                                            final ArrayList<MateBean> list4 = (ArrayList<MateBean>)MateLogic.getMatesByFrd(ses.getRoleid(), site.getId());
                                                            if (list4 != null && list4.size() > 0) {
                                                                for (int i3 = 0; i3 < list4.size(); ++i3) {
                                                                    dia2 = new DialogReply();
                                                                    dia2.setReplyid(count2++);
                                                                    dia2.setContent("加入与" + list4.get(i3).getCreateUser_Name() + "的结拜");
                                                                    dia2.setAct_id(1342);
                                                                    dia2.setP1(list4.get(i3).getMate_id());
                                                                    dia2.setP2(3);
                                                                    dialogReply2.add(dia2);
                                                                }
                                                            }
                                                        }
                                                        site = User.getUserCurSite(ses.getSid());
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(7110);
                                                        dia2.setP1(site.getId());
                                                        dia2.setContent("定居本城");
                                                        dialogReply2.add(dia2);
                                                    }
                                                    else if (npcinfo.getNpcid() == 556) {
                                                        final RoleLastLog sitelog = SanGuoDAO.getRoleLastLogs(ses.getRoleid());
                                                        String site_name = "";
                                                        if (sitelog.getFromside2() == 0) {
                                                            sitelog.setFromside2(User.getUserRole(ses.getSid()).getHomeplace());
                                                        }
                                                        if (sitelog.getFromside2() != 0) {
                                                            site_name = SiteLogic.getSiteInfo(sitelog.getFromside2()).getName();
                                                            dia2 = new DialogReply();
                                                            dia2.setReplyid(count2++);
                                                            dia2.setAct_id(1437);
                                                            dia2.setP1(sitelog.getFromside2());
                                                            if (User.getLvl(ses.getSid()) < 16) {
                                                                dia2.setP4(1);
                                                            }
                                                            dia2.setContent("返回" + site_name);
                                                            dialogReply2.add(dia2);
                                                        }
                                                        else {
                                                            site_name = SiteLogic.getSiteInfo(30).getName();
                                                            dia2 = new DialogReply();
                                                            dia2.setReplyid(count2++);
                                                            dia2.setAct_id(1437);
                                                            dia2.setP1(30);
                                                            if (User.getLvl(ses.getSid()) < 16) {
                                                                dia2.setP4(1);
                                                            }
                                                            dia2.setContent("返回" + site_name);
                                                            dialogReply2.add(dia2);
                                                        }
                                                        if (User.getUserHomePlace(ses.getSid()) != 4) {
                                                            dia2 = new DialogReply();
                                                            dia2.setReplyid(count2++);
                                                            dia2.setAct_id(1437);
                                                            dia2.setP1(User.getUserHomePlace(ses.getSid()));
                                                            dia2.setContent("返回居住地");
                                                            dialogReply2.add(dia2);
                                                        }
                                                    }
                                                    else if (npcinfo.getNpcid() == 570 || npcinfo.getNpcid() == 730) {
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1299);
                                                        dia2.setContent("购买装备");
                                                        dialogReply2.add(dia2);
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1300);
                                                        dia2.setContent("装备回收");
                                                        dialogReply2.add(dia2);
                                                    }
                                                    else if (npcinfo.getNpcid() == 563 || npcinfo.getNpcid() == 726) {
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(2076);
                                                        dia2.setContent("寄售贵重品");
                                                        dialogReply2.add(dia2);
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(2077);
                                                        dia2.setContent("购买寄售品");
                                                        dialogReply2.add(dia2);
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(2078);
                                                        dia2.setContent("金砖借用");
                                                        dialogReply2.add(dia2);
                                                        final LoanAccBean laBean = LoanLogic.getUserLoanInfo(ses.getRoleid());
                                                        if (laBean != null && laBean.getLoan_gold() > 0) {
                                                            dia2 = new DialogReply();
                                                            dia2.setReplyid(count2++);
                                                            dia2.setAct_id(2079);
                                                            dia2.setContent("金砖还款");
                                                            dialogReply2.add(dia2);
                                                        }
                                                    }
                                                    else if (npcinfo.getNpcid() == 565 || npcinfo.getNpcid() == 728) {
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(count2++);
                                                        if (User.getLvl(ses.getSid()) > 10) {
                                                            dia2.setContent("全员治疗");
                                                            dia2.setAct_id(1241);
                                                            dia2.setP1(99);
                                                        }
                                                        else {
                                                            dia2.setContent("免费治疗");
                                                            dia2.setAct_id(1241);
                                                        }
                                                        dialogReply2.add(dia2);
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1244);
                                                        dia2.setContent("购买药品");
                                                        dialogReply2.add(dia2);
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1244);
                                                        dia2.setP1(3);
                                                        dia2.setContent("药品回收");
                                                        dialogReply2.add(dia2);
                                                    }
                                                    else if (npcinfo.getNpcid() == 569 || npcinfo.getNpcid() == 729) {
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1331);
                                                        dia2.setContent("领取体力");
                                                        dialogReply2.add(dia2);
                                                        if (!SanGuoUtil.getAppname().equals("sky")) {
                                                            dia2 = new DialogReply();
                                                            dia2.setReplyid(count2++);
                                                            dia2.setAct_id(6632);
                                                            dia2.setContent("战斗助手");
                                                            dialogReply2.add(dia2);
                                                        }
                                                    }
                                                    else if (npcinfo.getNpcid() == 502 || npcinfo.getNpcid() == 725) {
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1334);
                                                        dia2.setP1(2);
                                                        dia2.setContent("拜师学艺");
                                                        dialogReply2.add(dia2);
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1334);
                                                        dia2.setP1(3);
                                                        dia2.setContent("广招门徒");
                                                        dialogReply2.add(dia2);
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1334);
                                                        dia2.setP1(1);
                                                        dia2.setContent("师徒信息");
                                                        dialogReply2.add(dia2);
                                                    }
                                                    else if (npcinfo.getNpcid() == 608 || npcinfo.getNpcid() == 734) {
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1437);
                                                        dia2.setP1(45);
                                                        dia2.setContent("传送到离恨天修仙");
                                                        dialogReply2.add(dia2);
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1437);
                                                        dia2.setP1(43);
                                                        dia2.setContent("传送到蟠桃园偷桃");
                                                        dialogReply2.add(dia2);
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1437);
                                                        dia2.setP1(44);
                                                        dia2.setP3(npcinfo.getNpcid());
                                                        dia2.setContent("传送到花果山挖宝");
                                                        dialogReply2.add(dia2);
                                                    }
                                                    else if (npcinfo.getNpcid() == 727) {
                                                        final RoleLastLog sitelog = SanGuoDAO.getRoleLastLogs(ses.getRoleid());
                                                        String site_name = "";
                                                        if (sitelog.getFromside2() == 0) {
                                                            sitelog.setFromside2(User.getUserRole(ses.getSid()).getHomeplace());
                                                        }
                                                        site_name = SiteLogic.getSiteInfo(sitelog.getFromside2()).getName();
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1437);
                                                        dia2.setP1(sitelog.getFromside2());
                                                        dia2.setContent("返回" + site_name);
                                                        dialogReply2.add(dia2);
                                                        if (User.getUserHomePlace(ses.getSid()) != 4) {
                                                            dia2 = new DialogReply();
                                                            dia2.setReplyid(count2++);
                                                            dia2.setAct_id(1437);
                                                            dia2.setP1(User.getUserHomePlace(ses.getSid()));
                                                            dia2.setContent("返回居住地");
                                                            dialogReply2.add(dia2);
                                                        }
                                                    }
                                                    else if (npcinfo.getNpcid() == 795) {
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(8004);
                                                        dia2.setP1(1);
                                                        dia2.setContent("攻打城门");
                                                        dialogReply2.add(dia2);
                                                    }
                                                    else if (npcinfo.getNpcid() == 75) {
                                                        final MarryBean mb2 = MarryLogic.getMarryInfoByUser(ses.getRoleid());
                                                        if (mb2 == null) {
                                                            if (User.getRoleSpouse(ses.getSid()) == 0) {
                                                                final ArrayList<MarryBean> qhList = (ArrayList<MarryBean>)MarryLogic.getMarryInfoByQH(ses.getRoleid());
                                                                if (qhList != null && qhList.size() > 0 && User.getRoleSpouse(ses.getSid()) == 0) {
                                                                    dia2 = new DialogReply();
                                                                    dia2.setReplyid(count2++);
                                                                    dia2.setAct_id(1364);
                                                                    dia2.setContent("与求婚者完婚");
                                                                    dialogReply2.add(dia2);
                                                                }
                                                                dia2 = new DialogReply();
                                                                dia2.setReplyid(count2++);
                                                                dia2.setAct_id(1365);
                                                                dia2.setContent("我要结婚");
                                                                dialogReply2.add(dia2);
                                                            }
                                                            else {
                                                                dia2 = new DialogReply();
                                                                dia2.setReplyid(count2++);
                                                                dia2.setAct_id(1366);
                                                                dia2.setContent("我要离婚");
                                                                dialogReply2.add(dia2);
                                                            }
                                                        }
                                                        else {
                                                            final ArrayList<MarryBean> qhList = (ArrayList<MarryBean>)MarryLogic.getMarryInfoByQH(ses.getRoleid());
                                                            if (qhList != null && qhList.size() > 0 && User.getRoleSpouse(ses.getSid()) == 0) {
                                                                dia2 = new DialogReply();
                                                                dia2.setReplyid(count2++);
                                                                dia2.setAct_id(1364);
                                                                dia2.setContent("与求婚者完婚");
                                                                dialogReply2.add(dia2);
                                                            }
                                                            dia2 = new DialogReply();
                                                            dia2.setReplyid(count2++);
                                                            dia2.setAct_id(1367);
                                                            dia2.setContent("取消求婚");
                                                            dialogReply2.add(dia2);
                                                        }
                                                    }
                                                    else if (npcinfo.getNpcid() == 736) {
                                                        final RoleLastLog sitelog = SanGuoDAO.getRoleLastLogs(ses.getRoleid());
                                                        String site_name = "";
                                                        if (sitelog.getFromside2() == 0) {
                                                            sitelog.setFromside2(User.getUserRole(ses.getSid()).getHomeplace());
                                                        }
                                                        site_name = SiteLogic.getSiteInfo(sitelog.getFromside2()).getName();
                                                        if (User.getLvl(ses.getSid()) < 9) {
                                                            dia2 = new DialogReply();
                                                            dia2.setReplyid(count2++);
                                                            dia2.setAct_id(1437);
                                                            dia2.setP1(sitelog.getFromside());
                                                            dia2.setContent("返回" + site_name);
                                                            dialogReply2.add(dia2);
                                                        }
                                                        else {
                                                            dia2 = new DialogReply();
                                                            dia2.setReplyid(count2++);
                                                            dia2.setAct_id(1437);
                                                            dia2.setP1(sitelog.getFromside2());
                                                            dia2.setContent("返回" + site_name);
                                                            dialogReply2.add(dia2);
                                                        }
                                                        if (User.getUserHomePlace(ses.getSid()) != 4) {
                                                            dia2 = new DialogReply();
                                                            dia2.setReplyid(count2++);
                                                            dia2.setAct_id(1437);
                                                            dia2.setP1(User.getUserHomePlace(ses.getSid()));
                                                            dia2.setContent("返回居住地");
                                                            dialogReply2.add(dia2);
                                                        }
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1412);
                                                        dia2.setContent("购买铲子");
                                                        dialogReply2.add(dia2);
                                                    }
                                                    else if ((npcinfo.getNpcid() >= 1255 && npcinfo.getNpcid() <= 1266) || npcinfo.getNpcid() == 1403 || npcinfo.getNpcid() == 1411 || (npcinfo.getNpcid() >= 1420 && npcinfo.getNpcid() <= 1425) || (npcinfo.getNpcid() >= 1427 && npcinfo.getNpcid() <= 1428) || (npcinfo.getNpcid() >= 1430 && npcinfo.getNpcid() <= 1431)) {
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(1);
                                                        dia2.setAct_id(5518);
                                                        dia2.setContent("成长属性");
                                                        dia2.setP1(npcinfo.getBase_npc_id());
                                                        dia2.setP4(1);
                                                        dialogReply2.add(dia2);
                                                        final int[] aa3 = RequestGoverment.get_jinxianguan_cortege_info(npcinfo.getBase_npc_id());
                                                        if (aa3 != null && aa3[0] != 0 && aa3[1] != 0) {
                                                            dia2 = new DialogReply();
                                                            dia2.setReplyid(2);
                                                            dia2.setContent("仙宠天赋");
                                                            dia2.setAct_id(5519);
                                                            dia2.setP1(aa3[1]);
                                                            dia2.setP2(aa3[0]);
                                                            dia2.setP3(npcinfo.getBase_npc_id());
                                                            dia2.setP4(2);
                                                            dialogReply2.add(dia2);
                                                        }
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(3);
                                                        dia2.setContent("仙宠介绍");
                                                        dia2.setAct_id(5520);
                                                        dia2.setP1(npcinfo.getBase_npc_id());
                                                        dia2.setP3(2);
                                                        dialogReply2.add(dia2);
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(4);
                                                        dia2.setContent("模拟加点");
                                                        dia2.setAct_id(5521);
                                                        dia2.setP2(npcinfo.getBase_npc_id());
                                                        dia2.setP3(2);
                                                        dialogReply2.add(dia2);
                                                        if (aa3 != null && aa3[0] != 0 && aa3[1] != 0) {
                                                            final VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
                                                            if (vip != null && vip.getLevel() >= 5) {
                                                                int choose = 1;
                                                                if (vip.getLevel() >= 5 && vip.getLevel() < 7) {
                                                                    choose = 1;
                                                                }
                                                                else if (vip.getLevel() >= 7 && vip.getLevel() < 9) {
                                                                    choose = 2;
                                                                }
                                                                else if (vip.getLevel() >= 9 && vip.getLevel() <= 10) {
                                                                    choose = FunctionSettingLogic.getSetting(17);
                                                                }
                                                                final VipRoleGetCortege info = VipDAO.getUserVIPGetCortege(ses.getRoleid(), choose, npcinfo.getOpen_lvl());
                                                                if (info != null && info.getViplvl() >= 5 && info.getChoose() == 1 && info.getCortegeid() == 0) {
                                                                    dia2 = new DialogReply();
                                                                    dia2.setReplyid(5);
                                                                    dia2.setContent("领取VIP奖励金仙");
                                                                    dia2.setAct_id(5527);
                                                                    dia2.setP1(npcinfo.getBase_npc_id());
                                                                    dia2.setP3(choose);
                                                                    dia2.setP4(npcinfo.getOpen_lvl());
                                                                    dia2.setP5(info.getViplvl());
                                                                    dialogReply2.add(dia2);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    else if (npcinfo.getNpcid() == 739) {
                                                        final RoleLastLog sitelog = SanGuoDAO.getRoleLastLogs(ses.getRoleid());
                                                        String site_name = "";
                                                        if (sitelog.getFromside2() == 0) {
                                                            sitelog.setFromside2(User.getUserRole(ses.getSid()).getHomeplace());
                                                        }
                                                        site_name = SiteLogic.getSiteInfo(sitelog.getFromside2()).getName();
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1437);
                                                        dia2.setP1(sitelog.getFromside2());
                                                        dia2.setContent("返回" + site_name);
                                                        dialogReply2.add(dia2);
                                                        if (User.getUserHomePlace(ses.getSid()) != 4) {
                                                            dia2 = new DialogReply();
                                                            dia2.setReplyid(count2++);
                                                            dia2.setAct_id(1437);
                                                            dia2.setP1(User.getUserHomePlace(ses.getSid()));
                                                            dia2.setContent("返回居住地");
                                                            dialogReply2.add(dia2);
                                                        }
                                                    }
                                                    else if (npcinfo.getNpcid() == 771) {
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1483);
                                                        dia2.setP1(1);
                                                        dia2.setContent("寄存物品");
                                                        dialogReply2.add(dia2);
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1484);
                                                        dia2.setP1(1);
                                                        dia2.setContent("提取物品");
                                                        dialogReply2.add(dia2);
                                                        dia2 = new DialogReply();
                                                        dia2.setReplyid(count2++);
                                                        dia2.setAct_id(1480);
                                                        dia2.setP1(1);
                                                        dia2.setContent("存取仙宠");
                                                        dialogReply2.add(dia2);
                                                        final HouseBean hb = InnLogic.getUserHouse(ses.getRoleid());
                                                        if (hb == null) {
                                                            dia2 = new DialogReply();
                                                            dia2.setReplyid(count2++);
                                                            dia2.setAct_id(1385);
                                                            dia2.setContent("雇佣童子");
                                                            dialogReply2.add(dia2);
                                                        }
                                                        else {
                                                            dia2 = new DialogReply();
                                                            dia2.setReplyid(count2++);
                                                            dia2.setAct_id(1479);
                                                            dia2.setP1(1);
                                                            dia2.setContent("休息");
                                                            dialogReply2.add(dia2);
                                                            dia2 = new DialogReply();
                                                            dia2.setReplyid(count2++);
                                                            dia2.setAct_id(1488);
                                                            dia2.setP1(1);
                                                            dia2.setContent("修炼金丹");
                                                            dialogReply2.add(dia2);
                                                            dia2 = new DialogReply();
                                                            dia2.setReplyid(count2++);
                                                            dia2.setAct_id(1487);
                                                            dia2.setP1(1);
                                                            dia2.setContent("修炼灵珠");
                                                            dialogReply2.add(dia2);
                                                            if (hb.getLevel() < 5) {
                                                                dia2 = new DialogReply();
                                                                dia2.setReplyid(count2++);
                                                                dia2.setAct_id(1386);
                                                                dia2.setContent("雇佣" + InnDAO.getHouseName(hb.getLevel() + 1));
                                                                dia2.setP1(2);
                                                                dialogReply2.add(dia2);
                                                            }
                                                        }
                                                    }
                                                    ff = true;
                                                }
                                            }
                                            ndPack4.setId(reply);
                                            if (dialog.getMissionId() != 0) {
                                                ndPack4.setMissionid(dialog.getMissionId());
                                            }
                                            else {
                                                ndPack4.setMissionid(missionid);
                                            }
                                            ArrayList<String[]> content = new ArrayList<String[]>();
                                            String tmpS3 = dialog.getContent();
                                            int idx3 = 0;
                                            if (tmpS3 != null) {
                                                idx3 = tmpS3.indexOf("###");
                                            }
                                            String[] cc3 = new String[2];
                                            String tmpCS3 = "";
                                            String tmpPS3 = "";
                                            String[] aa4 = new String[2];
                                            if (idx3 > 0) {
                                                cc3 = tmpS3.split("###");
                                                if (tmpCS3 != null) {
                                                    for (int i4 = 0; i4 < cc3.length; ++i4) {
                                                        aa4 = new String[2];
                                                        String[] tmp4 = new String[2];
                                                        tmpCS3 = cc3[i4];
                                                        if (i4 == cc3.length - 1) {
                                                            final int a4 = tmpCS3.indexOf("!@#");
                                                            if (a4 < 0) {
                                                                tmpPS3 = null;
                                                                aa4[0] = "1";
                                                                if (i4 > 0) {
                                                                    tmpCS3 = tmpCS3.substring(2, tmpCS3.length());
                                                                }
                                                                tmpCS3 = tmpCS3.replace("///", "");
                                                                tmpCS3 = tmpCS3.replace("username", User.getUserName(ses.getSid()));
                                                                aa4[1] = tmpCS3;
                                                                content.add(aa4);
                                                            }
                                                            else {
                                                                if (i4 > 0) {
                                                                    tmpCS3 = tmpCS3.substring(2, tmpCS3.length());
                                                                }
                                                                tmpCS3 = tmpCS3.replace("///", "");
                                                                tmp4 = tmpCS3.split("!@#");
                                                                if (tmp4.length > 0) {
                                                                    aa4[0] = "1";
                                                                    tmpCS3 = tmp4[0];
                                                                    tmpCS3 = tmpCS3.replace("///", "");
                                                                    tmpCS3 = tmpCS3.replace("username", User.getUserName(ses.getSid()));
                                                                    aa4[1] = tmpCS3;
                                                                    content.add(aa4);
                                                                    aa4 = new String[] { "2", null };
                                                                    tmpPS3 = tmp4[1];
                                                                    tmpPS3 = tmpPS3.replace("<br/>", "");
                                                                    tmpPS3 = tmpPS3.replace("username", User.getUserName(ses.getSid()));
                                                                    aa4[1] = tmpPS3;
                                                                    content.add(aa4);
                                                                }
                                                            }
                                                        }
                                                        else {
                                                            aa4[0] = "1";
                                                            if (i4 > 0) {
                                                                tmpCS3 = tmpCS3.substring(2, tmpCS3.length());
                                                            }
                                                            tmpCS3 = tmpCS3.replace("///", "");
                                                            tmpCS3 = tmpCS3.replace("username", User.getUserName(ses.getSid()));
                                                            aa4[1] = tmpCS3;
                                                            content.add(aa4);
                                                        }
                                                    }
                                                }
                                            }
                                            else if (tmpS3 != null) {
                                                String[] tmp5 = new String[2];
                                                final int a5 = tmpS3.indexOf("!@#");
                                                if (a5 < 0) {
                                                    tmpPS3 = null;
                                                    aa4[0] = "1";
                                                    tmpS3 = tmpS3.replace("///", "");
                                                    tmpS3 = tmpS3.replace("username", User.getUserName(ses.getSid()));
                                                    aa4[1] = tmpS3;
                                                    content.add(aa4);
                                                }
                                                else {
                                                    tmp5 = tmpS3.split("!@#");
                                                    if (tmp5.length > 0) {
                                                        aa4[0] = "1";
                                                        tmpCS3 = tmp5[0];
                                                        tmpCS3 = tmpCS3.replace("///", "");
                                                        tmpCS3 = tmpCS3.replace("username", User.getUserName(ses.getSid()));
                                                        aa4[1] = tmpCS3;
                                                        content.add(aa4);
                                                        aa4 = new String[] { "2", null };
                                                        tmpPS3 = tmp5[1];
                                                        tmpPS3 = tmpPS3.replace("<br/>", "");
                                                        tmpPS3 = tmpPS3.replace("username", User.getUserName(ses.getSid()));
                                                        aa4[1] = tmpPS3;
                                                        content.add(aa4);
                                                    }
                                                }
                                            }
                                            ndPack4.setConlist((ArrayList)content);
                                            if (dialogReply2.size() > 1 && flag) {
                                                ndPack4.setList((ArrayList)dialogReply2);
                                                ndPack4.setType((short)3);
                                                content = new ArrayList<String[]>();
                                                final String[] str = { "1", npcinfo.getDescr() };
                                                content.add(str);
                                                ndPack4.setConlist((ArrayList)content);
                                            }
                                            else if (ff) {
                                                ndPack4.setList((ArrayList)dialogReply2);
                                                ndPack4.setType((short)3);
                                                content = new ArrayList<String[]>();
                                                final String[] str = { "1", npcinfo.getDescr() };
                                                content.add(str);
                                                ndPack4.setConlist((ArrayList)content);
                                            }
                                            else {
                                                ndPack4.setList(dialog.getDialogReply());
                                                dialogReply2 = null;
                                            }
                                            if (dialog.getDialogReply() != null && (dialogReply2 == null || dialogReply2.size() < 1)) {
                                                for (final DialogReply bean9 : dialog.getDialogReply()) {
                                                    bean9.setNpc_id(npcid);
                                                }
                                                ses.setAttribute("missionid", (Object)dialog.getMissionId());
                                                ses.setAttribute("dialogreply", (Object)dialog.getDialogReply());
                                                ses.setAttribute("dialogid", (Object)dialog.getId());
                                            }
                                            if (ndPack4.getType() == 0) {
                                                if (ndPack4.getList() == null || ndPack4.getList().size() <= 0) {
                                                    ndPack4.setType((short)0);
                                                }
                                                else if (ndPack4.getList().size() == 1) {
                                                    ndPack4.setType((short)2);
                                                }
                                                else {
                                                    ndPack4.setType((short)2);
                                                }
                                            }
                                            RequestProcess.send_Site_Npc_List(req, rps, ses, site);
                                            if (!go) {
                                                ndPack4.setType((short)9);
                                            }
                                            if (dialog.getContent() == null || ndPack4.getConlist().size() < 1 || ndPack4.getConlist() == null) {
                                                ndPack4.setType((short)9);
                                            }
                                            rps.bufHT.put(205, ndPack4);
                                            rtn_site = false;
                                        }
                                        RequestProcess.sendUserStateInfo(req, rps, ses);
                                        final UserMission usermission3 = Mission.getUserMission(ses.getRoleid(), npcinfo.getNpcid(), dialog.getMissionId());
                                        if (usermission3 != null) {
                                            RequestProcess.find_mission_npc(req, rps, ses, site, usermission3.getMissionid(), usermission3.getMissionstate());
                                        }
                                        if (User.getMisMode(ses.getSid()) != 0) {
                                            if (User.getMisMode(ses.getSid()) < 0) {
                                                User.getUserRole(ses.getSid()).setMis_mode(0);
                                            }
                                            RequestProcess.sendUserInfo(req, rps, ses);
                                        }
                                    }
                                    else if (npcinfo.getType_id() == 10) {
                                        final NpcDialog_Pack ndPack4 = new NpcDialog_Pack();
                                        ndPack4.setUsername(User.getUserName(req.getSid()));
                                        ndPack4.setNpcid(npcinfo.getNpcid());
                                        ndPack4.setNpcName(npcinfo.getName());
                                        ndPack4.setHeader(npcinfo.getHeader());
                                        final ArrayList<DialogReply> dialogReply3 = new ArrayList<DialogReply>();
                                        DialogReply dia3 = new DialogReply();
                                        if (npcinfo.getNpcid() == 572 || npcinfo.getNpcid() == 732) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1272);
                                            dia3.setContent("打造装备");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(2);
                                            dia3.setAct_id(1275);
                                            dia3.setContent("矿石操作");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(3);
                                            dia3.setAct_id(1273);
                                            dia3.setContent("宝石操作");
                                            dialogReply3.add(dia3);
                                        }
                                        else if (npcinfo.getNpcid() == 597) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(7000);
                                            dia3.setContent("获取五环任务");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(7001);
                                            dia3.setContent("获取十环任务");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(7002);
                                            dia3.setContent("获取三十环任务");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(7009);
                                            dia3.setContent("放弃当前跑环任务");
                                            dialogReply3.add(dia3);
                                        }
                                        else if (npcinfo.getNpcid() == 244 || npcinfo.getNpcid() == 667 || npcinfo.getNpcid() == 916) {
                                            if (npcinfo.getNpcid() == 244) {
                                                final MateMemBean mmb2 = MateLogic.getMateMemBeanByUserID(ses.getRoleid());
                                                if (mmb2 == null) {
                                                    dia3 = new DialogReply();
                                                    dia3.setReplyid(1);
                                                    dia3.setAct_id(1346);
                                                    dia3.setContent("义结金兰");
                                                    dialogReply3.add(dia3);
                                                }
                                                else if (mmb2.getCreateUser() == ses.getRoleid() && mmb2.getSite() == site.getId() && mmb2.getState() == 0) {
                                                    final int mate_id2 = mmb2.getMate_id();
                                                    dia3 = new DialogReply();
                                                    dia3.setReplyid(2);
                                                    dia3.setContent("继续结拜");
                                                    dia3.setAct_id(1342);
                                                    dia3.setP1(mate_id2);
                                                    dia3.setP2(5);
                                                    dialogReply3.add(dia3);
                                                }
                                                final ArrayList<MateBean> list5 = (ArrayList<MateBean>)MateLogic.getMatesByFrd(ses.getRoleid(), site.getId());
                                                if (list5 != null && list5.size() > 0) {
                                                    for (int i2 = 0; i2 < list5.size(); ++i2) {
                                                        dia3 = new DialogReply();
                                                        dia3.setReplyid(3);
                                                        dia3.setContent("加入与" + list5.get(i2).getCreateUser_Name() + "的结拜");
                                                        dia3.setAct_id(1342);
                                                        dia3.setP1(list5.get(i2).getMate_id());
                                                        dia3.setP2(3);
                                                        dialogReply3.add(dia3);
                                                    }
                                                }
                                            }
                                            site = User.getUserCurSite(ses.getSid());
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(7110);
                                            dia3.setP1(site.getId());
                                            dia3.setContent("定居本城");
                                            dialogReply3.add(dia3);
                                        }
                                        else if (npcinfo.getNpcid() == 75) {
                                            final MarryBean mb3 = MarryLogic.getMarryInfoByUser(ses.getRoleid());
                                            if (mb3 == null) {
                                                if (User.getRoleSpouse(ses.getSid()) == 0) {
                                                    final ArrayList<MarryBean> qhList2 = (ArrayList<MarryBean>)MarryLogic.getMarryInfoByQH(ses.getRoleid());
                                                    if (qhList2 != null && qhList2.size() > 0 && User.getRoleSpouse(ses.getSid()) == 0) {
                                                        dia3 = new DialogReply();
                                                        dia3.setReplyid(1);
                                                        dia3.setAct_id(1364);
                                                        dia3.setContent("与求婚者完婚");
                                                        dialogReply3.add(dia3);
                                                    }
                                                    dia3 = new DialogReply();
                                                    dia3.setReplyid(2);
                                                    dia3.setAct_id(1365);
                                                    dia3.setContent("我要结婚");
                                                    dialogReply3.add(dia3);
                                                }
                                                else {
                                                    dia3 = new DialogReply();
                                                    dia3.setReplyid(1);
                                                    dia3.setAct_id(1366);
                                                    dia3.setContent("我要离婚");
                                                    dialogReply3.add(dia3);
                                                }
                                            }
                                            else {
                                                final ArrayList<MarryBean> qhList2 = (ArrayList<MarryBean>)MarryLogic.getMarryInfoByQH(ses.getRoleid());
                                                if (qhList2 != null && qhList2.size() > 0 && User.getRoleSpouse(ses.getSid()) == 0) {
                                                    dia3 = new DialogReply();
                                                    dia3.setReplyid(1);
                                                    dia3.setAct_id(1364);
                                                    dia3.setContent("与求婚者完婚");
                                                    dialogReply3.add(dia3);
                                                }
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(2);
                                                dia3.setAct_id(1367);
                                                dia3.setContent("取消求婚");
                                                dialogReply3.add(dia3);
                                            }
                                        }
                                        else if (npcinfo.getNpcid() == 556) {
                                            final RoleLastLog sitelog2 = SanGuoDAO.getRoleLastLogs(ses.getRoleid());
                                            String site_name2 = "";
                                            if (sitelog2.getFromside2() == 0) {
                                                sitelog2.setFromside2(User.getUserRole(ses.getSid()).getHomeplace());
                                            }
                                            if (sitelog2.getFromside2() == 0) {
                                                site_name2 = SiteLogic.getSiteInfo(30).getName();
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(2);
                                                dia3.setAct_id(1437);
                                                dia3.setP1(30);
                                                if (User.getLvl(ses.getSid()) < 16) {
                                                    dia3.setP4(1);
                                                }
                                                dia3.setContent("返回" + site_name2);
                                                dialogReply3.add(dia3);
                                                if (User.getUserHomePlace(ses.getSid()) != 4) {
                                                    dia3 = new DialogReply();
                                                    dia3.setReplyid(3);
                                                    dia3.setAct_id(1437);
                                                    dia3.setP1(User.getUserHomePlace(ses.getSid()));
                                                    dia3.setContent("返回居住地");
                                                    dialogReply3.add(dia3);
                                                }
                                            }
                                            else {
                                                site_name2 = SiteLogic.getSiteInfo(sitelog2.getFromside2()).getName();
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(1);
                                                dia3.setAct_id(1437);
                                                dia3.setP1(sitelog2.getFromside2());
                                                if (User.getLvl(ses.getSid()) < 16) {
                                                    dia3.setP4(1);
                                                }
                                                dia3.setContent("返回" + site_name2);
                                                dialogReply3.add(dia3);
                                                if (User.getUserHomePlace(ses.getSid()) != 4) {
                                                    dia3 = new DialogReply();
                                                    dia3.setReplyid(2);
                                                    dia3.setAct_id(1437);
                                                    dia3.setP1(User.getUserHomePlace(ses.getSid()));
                                                    dia3.setContent("返回居住地");
                                                    dialogReply3.add(dia3);
                                                }
                                            }
                                        }
                                        else if (npcinfo.getNpcid() == 672 || npcinfo.getNpcid() == 733) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1265);
                                            dia3.setP1(4);
                                            dia3.setContent("购买物品");
                                            dialogReply3.add(dia3);
                                        }
                                        else if (npcid == 1002) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1198);
                                            dia3.setContent("充值金砖");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(2);
                                            dia3.setAct_id(11980);
                                            dia3.setContent("充值奖励说明");
                                            dialogReply3.add(dia3);
                                        }
                                        else if (npcinfo.getNpcid() == 571 || npcinfo.getNpcid() == 731) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1455);
                                            dia3.setContent("金砖交易");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1451);
                                            dia3.setContent("银两存取");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1453);
                                            dia3.setContent("金砖存取");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(4);
                                            dia3.setAct_id(1198);
                                            dia3.setContent("购买金砖");
                                            dialogReply3.add(dia3);
                                            if ((SanGuoUtil.JINQUAN || FunctionSettingLogic.getHDStateFromMaster(SanGuoUtil.BANK_JINQUAN)) && (User.getLvl(ses.getSid()) >= 30 || User.getRoleType(ses.getSid()) > 10)) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(5);
                                                dia3.setAct_id(6036);
                                                dia3.setContent("汉风金券");
                                                dialogReply3.add(dia3);
                                            }
                                        }
                                        else if (npcinfo.getNpcid() == 570 || npcinfo.getNpcid() == 730) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1299);
                                            dia3.setContent("购买装备");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1300);
                                            dia3.setContent("装备回收");
                                            dialogReply3.add(dia3);
                                        }
                                        else if (npcinfo.getNpcid() == 563 || npcinfo.getNpcid() == 726) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(2076);
                                            dia3.setContent("寄售贵重品");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(2);
                                            dia3.setAct_id(2077);
                                            dia3.setContent("购买寄售品");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(3);
                                            dia3.setAct_id(2078);
                                            dia3.setContent("金砖借用");
                                            dialogReply3.add(dia3);
                                            final LoanAccBean laBean2 = LoanLogic.getUserLoanInfo(ses.getRoleid());
                                            if (laBean2 != null && laBean2.getLoan_gold() > 0) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(4);
                                                dia3.setAct_id(2079);
                                                dia3.setContent("金砖还款");
                                                dialogReply3.add(dia3);
                                            }
                                        }
                                        else if (npcinfo.getNpcid() == 565 || npcinfo.getNpcid() == 728) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            if (User.getLvl(ses.getSid()) > 10) {
                                                dia3.setContent("全员治疗");
                                                dia3.setAct_id(1241);
                                                dia3.setP1(99);
                                            }
                                            else {
                                                dia3.setContent("免费治疗");
                                                dia3.setAct_id(1241);
                                            }
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(2);
                                            dia3.setAct_id(1244);
                                            dia3.setP2(99);
                                            dia3.setContent("购买药品");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(3);
                                            dia3.setAct_id(1244);
                                            dia3.setP1(3);
                                            dia3.setContent("药品回收");
                                            dialogReply3.add(dia3);
                                            if (SanGuoUtil.playerCanUseBinDingSilver(ses)) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(2);
                                                dia3.setAct_id(1244);
                                                dia3.setP3(99);
                                                dia3.setContent("绑银购药");
                                                dialogReply3.add(dia3);
                                            }
                                        }
                                        else if (npcinfo.getNpcid() == 569 || npcinfo.getNpcid() == 729) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1331);
                                            dia3.setContent("领取体力");
                                            dialogReply3.add(dia3);
                                            if (!SanGuoUtil.getAppname().equals("sky")) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(2);
                                                dia3.setAct_id(6632);
                                                dia3.setContent("战斗助手");
                                                dialogReply3.add(dia3);
                                            }
                                        }
                                        else if (npcinfo.getNpcid() == 502 || npcinfo.getNpcid() == 725) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1334);
                                            dia3.setP1(2);
                                            dia3.setContent("拜师学艺");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(2);
                                            dia3.setAct_id(1334);
                                            dia3.setP1(3);
                                            dia3.setContent("广招门徒");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(3);
                                            dia3.setAct_id(1334);
                                            dia3.setP1(1);
                                            dia3.setContent("师徒信息");
                                            dialogReply3.add(dia3);
                                        }
                                        else if (npcinfo.getNpcid() == 1023) {
                                            if (User.getLvl(ses.getSid()) < 40) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(1);
                                                dia3.setAct_id(4480);
                                                dia3.setContent("神兵天降");
                                                dialogReply3.add(dia3);
                                            }
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(4482);
                                            dia3.setContent("神兵介绍");
                                            dialogReply3.add(dia3);
                                        }
                                        else if (npcinfo.getNpcid() == 695) {
                                            if (site.getId() == 13) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(1);
                                                dia3.setAct_id(1999);
                                                dia3.setP1(35);
                                                dia3.setContent("落珈山");
                                                dialogReply3.add(dia3);
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(2);
                                                dia3.setAct_id(1999);
                                                dia3.setP1(36);
                                                dia3.setContent("方寸山");
                                                dialogReply3.add(dia3);
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(3);
                                                dia3.setAct_id(1999);
                                                dia3.setP1(30);
                                                dia3.setContent("长安");
                                                dialogReply3.add(dia3);
                                            }
                                            else if (site.getId() == 35) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(1);
                                                dia3.setAct_id(1999);
                                                dia3.setP1(13);
                                                dia3.setContent("五庄观");
                                                dialogReply3.add(dia3);
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(2);
                                                dia3.setAct_id(1999);
                                                dia3.setP1(36);
                                                dia3.setContent("方寸山");
                                                dialogReply3.add(dia3);
                                            }
                                            else if (site.getId() == 36) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(1);
                                                dia3.setAct_id(1999);
                                                dia3.setP1(13);
                                                dia3.setContent("五庄观");
                                                dialogReply3.add(dia3);
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(2);
                                                dia3.setAct_id(1999);
                                                dia3.setP1(35);
                                                dia3.setContent("落珈山");
                                                dialogReply3.add(dia3);
                                            }
                                            else if (site.getId() == 16) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(1);
                                                dia3.setAct_id(1999);
                                                dia3.setP1(30);
                                                dia3.setContent("长安");
                                                dialogReply3.add(dia3);
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(2);
                                                dia3.setAct_id(1999);
                                                dia3.setP1(18);
                                                dia3.setContent("乌鸡国");
                                                dialogReply3.add(dia3);
                                            }
                                            else if (site.getId() == 30) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(1);
                                                dia3.setAct_id(1999);
                                                dia3.setP1(16);
                                                dia3.setContent("宝象国");
                                                dialogReply3.add(dia3);
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(2);
                                                dia3.setAct_id(1999);
                                                dia3.setP1(13);
                                                dia3.setContent("五庄观");
                                                dialogReply3.add(dia3);
                                            }
                                            else if (site.getId() == 18) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(1);
                                                dia3.setAct_id(1999);
                                                dia3.setP1(16);
                                                dia3.setContent("宝象国");
                                                dialogReply3.add(dia3);
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(2);
                                                dia3.setAct_id(1999);
                                                dia3.setP1(69);
                                                dia3.setContent("女儿国");
                                                dialogReply3.add(dia3);
                                            }
                                            else if (site.getId() == 69) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(1);
                                                dia3.setAct_id(1999);
                                                dia3.setP1(18);
                                                dia3.setContent("乌鸡国");
                                                dialogReply3.add(dia3);
                                            }
                                        }
                                        else if (npcinfo.getNpcid() == 859) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1437);
                                            dia3.setP1(44);
                                            dia3.setP2(1);
                                            dia3.setP3(npcinfo.getNpcid());
                                            dia3.setContent("花果山后山");
                                            dialogReply3.add(dia3);
                                        }
                                        else if (npcinfo.getNpcid() == 1079) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1558);
                                            dia3.setContent("赌神大赛");
                                            dialogReply3.add(dia3);
                                            final RoleLastLog sitelog2 = SanGuoDAO.getRoleLastLogs(ses.getRoleid());
                                            String site_name2 = "";
                                            if (sitelog2.getFromside2() == 0) {
                                                sitelog2.setFromside2(User.getUserRole(ses.getSid()).getHomeplace());
                                            }
                                            site_name2 = SiteLogic.getSiteInfo(sitelog2.getFromside2()).getName();
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1437);
                                            dia3.setP1(sitelog2.getFromside2());
                                            dia3.setContent("返回" + site_name2);
                                            dialogReply3.add(dia3);
                                            if (User.getUserHomePlace(ses.getSid()) != 4) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(2);
                                                dia3.setAct_id(1437);
                                                dia3.setP1(User.getUserHomePlace(ses.getSid()));
                                                dia3.setContent("返回居住地");
                                                dialogReply3.add(dia3);
                                            }
                                        }
                                        else if (npcinfo.getNpcid() == 858) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1437);
                                            dia3.setP1(23);
                                            dia3.setP2(1);
                                            dia3.setP3(npcinfo.getNpcid());
                                            dia3.setContent("花果山");
                                            dialogReply3.add(dia3);
                                        }
                                        else if (npcinfo.getNpcid() == 562) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1382);
                                            dia3.setContent("学习技能");
                                            dialogReply3.add(dia3);
                                            if (SanGuoUtil.has_gsds || FunctionSettingLogic.getHDStateFromMaster(114)) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(2);
                                                dia3.setAct_id(4120);
                                                dia3.setContent("传授仙法");
                                                dialogReply3.add(dia3);
                                            }
                                            if (SanGuoUtil.hasZhuan || SanGuoUtil.CAN_ZZ_ROLE) {
                                                final int user_lvl = User.getLvl(ses.getSid());
                                                final int user_roletype = User.getRoleType(ses.getSid());
                                                if (user_lvl >= User.getPlayerLvlLimit(ses.getRoleid(), user_roletype) - 10) {
                                                    if ((User.getLvl(ses.getSid()) >= 100 && User.getTransformTimes(User.getRoleType(ses.getSid())) == 0) || (User.getLvl(ses.getSid()) >= 120 && User.getTransformTimes(User.getRoleType(ses.getSid())) == 1)) {
                                                        dia3 = new DialogReply();
                                                        dia3.setReplyid(3);
                                                        dia3.setAct_id(1002);
                                                        dia3.setContent("主将转职");
                                                        dialogReply3.add(dia3);
                                                    }
                                                    else if (SanGuoUtil.TRANSFORM_TQ && ((user_lvl >= 90 && user_roletype < 10) || (user_lvl >= 110 && user_roletype < 100))) {
                                                        dia3 = new DialogReply();
                                                        dia3.setReplyid(3);
                                                        dia3.setAct_id(6410);
                                                        dia3.setContent("提前转职");
                                                        dia3.setP5(1);
                                                        dialogReply3.add(dia3);
                                                    }
                                                }
                                                if (User.getTransformTimes(User.getRoleType(ses.getSid())) >= 1) {
                                                    dia3 = new DialogReply();
                                                    dia3.setReplyid(3);
                                                    dia3.setAct_id(10000);
                                                    dia3.setContent("仙宠转职");
                                                    dialogReply3.add(dia3);
                                                }
                                                if (User.getTransformTimes(User.getRoleType(ses.getSid())) >= 1) {
                                                    dia3 = new DialogReply();
                                                    dia3.setReplyid(3);
                                                    dia3.setAct_id(4534);
                                                    dia3.setContent("抗性修补");
                                                    dialogReply3.add(dia3);
                                                }
                                            }
                                        }
                                        else if (npcinfo.getNpcid() == 608 || npcinfo.getNpcid() == 734) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1437);
                                            dia3.setP1(45);
                                            dia3.setContent("传送到离恨天修仙");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(2);
                                            dia3.setAct_id(1437);
                                            dia3.setP1(43);
                                            dia3.setContent("传送到蟠桃园偷桃");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(3);
                                            dia3.setAct_id(1437);
                                            dia3.setP1(44);
                                            dia3.setP3(npcinfo.getNpcid());
                                            dia3.setContent("传送到花果山挖宝");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(4);
                                            dia3.setAct_id(8650);
                                            dia3.setP1(1);
                                            dia3.setContent("修仙玩法介绍");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(5);
                                            dia3.setAct_id(8650);
                                            dia3.setP1(2);
                                            dia3.setContent("吃蟠桃玩法介绍");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(6);
                                            dia3.setAct_id(8650);
                                            dia3.setP1(3);
                                            dia3.setContent("挖宝藏玩法介绍");
                                            dialogReply3.add(dia3);
                                        }
                                        else if (npcinfo.getNpcid() == 727) {
                                            final RoleLastLog sitelog2 = SanGuoDAO.getRoleLastLogs(ses.getRoleid());
                                            String site_name2 = "";
                                            if (sitelog2.getFromside2() == 0) {
                                                sitelog2.setFromside2(User.getUserRole(ses.getSid()).getHomeplace());
                                            }
                                            site_name2 = SiteLogic.getSiteInfo(sitelog2.getFromside2()).getName();
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1437);
                                            dia3.setP1(sitelog2.getFromside2());
                                            dia3.setContent("返回" + site_name2);
                                            dialogReply3.add(dia3);
                                            if (User.getUserHomePlace(ses.getSid()) != 4) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(2);
                                                dia3.setAct_id(1437);
                                                dia3.setP1(User.getUserHomePlace(ses.getSid()));
                                                dia3.setContent("返回居住地");
                                                dialogReply3.add(dia3);
                                            }
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(3);
                                            dia3.setAct_id(8650);
                                            dia3.setP1(1);
                                            dia3.setContent("修仙玩法介绍");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(4);
                                            dia3.setAct_id(8650);
                                            dia3.setP1(2);
                                            dia3.setContent("吃蟠桃玩法介绍");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(5);
                                            dia3.setAct_id(8650);
                                            dia3.setP1(3);
                                            dia3.setContent("挖宝藏玩法介绍");
                                            dialogReply3.add(dia3);
                                        }
                                        else if (npcinfo.getNpcid() == 795) {
                                            final SectPkUser mySectPk = SectFightManager.getSectPkUser(ses.getRoleid());
                                            if (mySectPk != null) {
                                                if (SectFightManager.getSectCm(mySectPk.getSectid()) == 795) {
                                                    dia3 = new DialogReply();
                                                    dia3.setReplyid(1);
                                                    dia3.setAct_id(8005);
                                                    dia3.setContent("敌对玩家");
                                                    dialogReply3.add(dia3);
                                                    dia3 = new DialogReply();
                                                    dia3.setReplyid(2);
                                                    dia3.setAct_id(6069);
                                                    dia3.setContent("己方玩家");
                                                    dialogReply3.add(dia3);
                                                    if (mySectPk.getPosition() == 0) {
                                                        dia3 = new DialogReply();
                                                        dia3.setReplyid(3);
                                                        dia3.setAct_id(6065);
                                                        dia3.setP1(2);
                                                        dia3.setContent("回到城池");
                                                        dialogReply3.add(dia3);
                                                    }
                                                    else {
                                                        dia3 = new DialogReply();
                                                        dia3.setReplyid(3);
                                                        dia3.setAct_id(6065);
                                                        dia3.setP1(1);
                                                        dia3.setContent("出城迎战");
                                                        dialogReply3.add(dia3);
                                                    }
                                                }
                                                else {
                                                    final int fightSectid = SectFightManager.getFightSectid(mySectPk.getSectid());
                                                    final SectFightDurability durability = SectFightManager.getSectDurability(fightSectid);
                                                    if (durability.getCm() < 1) {
                                                        if (mySectPk.getPosition() == 0) {
                                                            dia3 = new DialogReply();
                                                            dia3.setReplyid(1);
                                                            dia3.setAct_id(6065);
                                                            dia3.setP1(3);
                                                            dia3.setContent("攻进敌城");
                                                            dialogReply3.add(dia3);
                                                        }
                                                        else {
                                                            dia3 = new DialogReply();
                                                            dia3.setReplyid(1);
                                                            dia3.setAct_id(6065);
                                                            dia3.setP1(4);
                                                            dia3.setContent("回城防守");
                                                            dialogReply3.add(dia3);
                                                        }
                                                        dia3 = new DialogReply();
                                                        dia3.setReplyid(2);
                                                        dia3.setAct_id(6069);
                                                        dia3.setContent("己方玩家");
                                                        dialogReply3.add(dia3);
                                                        ndPack4.setNpcName("破损的城门");
                                                        ndPack4.setHeader(245);
                                                    }
                                                    else {
                                                        dia3 = new DialogReply();
                                                        dia3.setReplyid(1);
                                                        dia3.setAct_id(8004);
                                                        dia3.setP1(1);
                                                        dia3.setContent("攻打城门");
                                                        dialogReply3.add(dia3);
                                                        dia3 = new DialogReply();
                                                        dia3.setReplyid(2);
                                                        dia3.setAct_id(6069);
                                                        dia3.setContent("己方玩家");
                                                        dialogReply3.add(dia3);
                                                    }
                                                }
                                            }
                                            else {
                                                String site_name2 = "";
                                                site_name2 = SiteLogic.getSiteInfo(49).getName();
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(1);
                                                dia3.setAct_id(1437);
                                                dia3.setP1(49);
                                                dia3.setContent("返回" + site_name2);
                                                dialogReply3.add(dia3);
                                                if (User.getUserHomePlace(ses.getSid()) != 4) {
                                                    dia3 = new DialogReply();
                                                    dia3.setReplyid(2);
                                                    dia3.setAct_id(1437);
                                                    dia3.setP1(User.getUserHomePlace(ses.getSid()));
                                                    dia3.setContent("返回居住地");
                                                    dialogReply3.add(dia3);
                                                }
                                            }
                                        }
                                        else if (npcinfo.getNpcid() == 797) {
                                            final SectPkUser mySectPk = SectFightManager.getSectPkUser(ses.getRoleid());
                                            if (mySectPk != null) {
                                                final int my = SectFightManager.sectPos.get(mySectPk.getSectid());
                                                if (SectFightManager.getSectCm(mySectPk.getSectid()) == 797) {
                                                    dia3 = new DialogReply();
                                                    dia3.setReplyid(1);
                                                    dia3.setAct_id(8005);
                                                    dia3.setContent("敌对玩家");
                                                    dialogReply3.add(dia3);
                                                    dia3 = new DialogReply();
                                                    dia3.setReplyid(2);
                                                    dia3.setAct_id(6069);
                                                    dia3.setContent("己方玩家");
                                                    dialogReply3.add(dia3);
                                                    if (mySectPk.getPosition() == 0) {
                                                        dia3 = new DialogReply();
                                                        dia3.setReplyid(3);
                                                        dia3.setAct_id(6065);
                                                        dia3.setP1(2);
                                                        dia3.setContent("回到城池");
                                                        dialogReply3.add(dia3);
                                                    }
                                                    else {
                                                        dia3 = new DialogReply();
                                                        dia3.setReplyid(3);
                                                        dia3.setAct_id(6065);
                                                        dia3.setP1(1);
                                                        dia3.setContent("出城迎战");
                                                        dialogReply3.add(dia3);
                                                    }
                                                }
                                                else {
                                                    final int fightSectid2 = SectFightManager.getFightSectid(mySectPk.getSectid());
                                                    final SectFightDurability durability2 = SectFightManager.getSectDurability(fightSectid2);
                                                    if (durability2.getCm() < 1) {
                                                        if (mySectPk.getPosition() == 0) {
                                                            dia3 = new DialogReply();
                                                            dia3.setReplyid(1);
                                                            dia3.setAct_id(6065);
                                                            dia3.setP1(3);
                                                            dia3.setContent("攻进敌城");
                                                            dialogReply3.add(dia3);
                                                        }
                                                        else {
                                                            dia3 = new DialogReply();
                                                            dia3.setReplyid(1);
                                                            dia3.setAct_id(6065);
                                                            dia3.setP1(4);
                                                            dia3.setContent("回城防守");
                                                            dialogReply3.add(dia3);
                                                        }
                                                        dia3 = new DialogReply();
                                                        dia3.setReplyid(2);
                                                        dia3.setAct_id(6069);
                                                        dia3.setContent("己方玩家");
                                                        dialogReply3.add(dia3);
                                                        ndPack4.setNpcName("破损的城门");
                                                        ndPack4.setHeader(245);
                                                    }
                                                    else {
                                                        dia3 = new DialogReply();
                                                        dia3.setReplyid(1);
                                                        dia3.setAct_id(8004);
                                                        dia3.setP1(1);
                                                        dia3.setContent("攻打城门");
                                                        dialogReply3.add(dia3);
                                                        dia3 = new DialogReply();
                                                        dia3.setReplyid(2);
                                                        dia3.setAct_id(6069);
                                                        dia3.setContent("己方玩家");
                                                        dialogReply3.add(dia3);
                                                    }
                                                }
                                            }
                                            else {
                                                String site_name2 = "";
                                                site_name2 = SiteLogic.getSiteInfo(49).getName();
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(1);
                                                dia3.setAct_id(1437);
                                                dia3.setP1(49);
                                                dia3.setContent("返回" + site_name2);
                                                dialogReply3.add(dia3);
                                                if (User.getUserHomePlace(ses.getSid()) != 4) {
                                                    dia3 = new DialogReply();
                                                    dia3.setReplyid(2);
                                                    dia3.setAct_id(1437);
                                                    dia3.setP1(User.getUserHomePlace(ses.getSid()));
                                                    dia3.setContent("返回居住地");
                                                    dialogReply3.add(dia3);
                                                }
                                            }
                                        }
                                        else if (npcinfo.getNpcid() == 718) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1437);
                                            dia3.setP1(41);
                                            dia3.setContent("传送东海教派战");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(6060);
                                            dia3.setP1(46);
                                            dia3.setP2(site.getId());
                                            dia3.setContent("周末教派大战");
                                            dialogReply3.add(dia3);
                                            if (GoodsDAO.check_religion_token() && GoodsDAO.check_religion_token_by_user(ses.getRoleid())) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(1);
                                                dia3.setAct_id(1238);
                                                dia3.setContent("领取教派令");
                                                dialogReply3.add(dia3);
                                            }
                                            final MyReligion_Bean myreligion_chat = ReligionLogic.getUserReligion(ses.getRoleid());
                                            if (myreligion_chat == null) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(2);
                                                dia3.setAct_id(1379);
                                                dia3.setContent("成立教派");
                                                dialogReply3.add(dia3);
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(3);
                                                dia3.setAct_id(1210);
                                                dia3.setContent("加入教派");
                                                dialogReply3.add(dia3);
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(4);
                                                dia3.setAct_id(1522);
                                                dia3.setContent("教派大战");
                                                dialogReply3.add(dia3);
                                            }
                                            else if (myreligion_chat.getStatus() < 1) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(2);
                                                dia3.setAct_id(1379);
                                                dia3.setContent("成立教派");
                                                dialogReply3.add(dia3);
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(3);
                                                dia3.setAct_id(1210);
                                                dia3.setContent("加入教派");
                                                dialogReply3.add(dia3);
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(4);
                                                dia3.setAct_id(1524);
                                                dia3.setContent("教派大战");
                                                dialogReply3.add(dia3);
                                            }
                                            else if (myreligion_chat != null) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(2);
                                                dia3.setAct_id(1227);
                                                dia3.setContent("我的教派");
                                                dialogReply3.add(dia3);
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(3);
                                                dia3.setAct_id(1193);
                                                dia3.setContent("教派排行");
                                                dialogReply3.add(dia3);
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(4);
                                                dia3.setAct_id(1524);
                                                dia3.setContent("教派大战");
                                                dialogReply3.add(dia3);
                                            }
                                        }
                                        else if (npcinfo.getNpcid() == 796) {
                                            final SectPkUser mySectPk = SectFightManager.getSectPkUser(ses.getRoleid());
                                            if (mySectPk != null) {
                                                final int my = SectFightManager.sectPos.get(mySectPk.getSectid());
                                                if (SectFightManager.getSectQz(mySectPk.getSectid()) == 796) {
                                                    String site_name3 = "";
                                                    site_name3 = SiteLogic.getSiteInfo(49).getName();
                                                    dia3 = new DialogReply();
                                                    dia3.setReplyid(1);
                                                    dia3.setAct_id(1437);
                                                    dia3.setP1(49);
                                                    dia3.setContent("返回" + site_name3);
                                                    dialogReply3.add(dia3);
                                                    if (User.getUserHomePlace(ses.getSid()) != 4) {
                                                        dia3 = new DialogReply();
                                                        dia3.setReplyid(2);
                                                        dia3.setAct_id(1437);
                                                        dia3.setP1(User.getUserHomePlace(ses.getSid()));
                                                        dia3.setContent("返回居住地");
                                                        dialogReply3.add(dia3);
                                                    }
                                                }
                                                else {
                                                    dia3 = new DialogReply();
                                                    dia3.setReplyid(1);
                                                    dia3.setAct_id(8006);
                                                    dia3.setP1(2);
                                                    dia3.setContent("攻打守护");
                                                    dialogReply3.add(dia3);
                                                }
                                            }
                                            else {
                                                String site_name2 = "";
                                                site_name2 = SiteLogic.getSiteInfo(49).getName();
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(1);
                                                dia3.setAct_id(1437);
                                                dia3.setP1(49);
                                                dia3.setContent("返回" + site_name2);
                                                dialogReply3.add(dia3);
                                                if (User.getUserHomePlace(ses.getSid()) != 4) {
                                                    dia3 = new DialogReply();
                                                    dia3.setReplyid(2);
                                                    dia3.setAct_id(1437);
                                                    dia3.setP1(User.getUserHomePlace(ses.getSid()));
                                                    dia3.setContent("返回居住地");
                                                    dialogReply3.add(dia3);
                                                }
                                            }
                                        }
                                        else if (npcinfo.getNpcid() == 1048) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1437);
                                            dia3.setP1(59);
                                            dia3.setContent("阴阳界");
                                            dialogReply3.add(dia3);
                                        }
                                        else if (npcinfo.getNpcid() == 1049) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1437);
                                            dia3.setP1(18);
                                            dia3.setContent("乌鸡国");
                                            dialogReply3.add(dia3);
                                        }
                                        else if (npcinfo.getNpcid() == 829) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(8005);
                                            dia3.setContent("敌对玩家");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(2);
                                            dia3.setAct_id(6069);
                                            dia3.setContent("己方玩家");
                                            dialogReply3.add(dia3);
                                        }
                                        else if (npcinfo.getNpcid() >= 898 && npcinfo.getNpcid() <= 901) {
                                            final RoleLastLog sitelog2 = SanGuoDAO.getRoleLastLogs(ses.getRoleid());
                                            String site_name2 = "";
                                            if (sitelog2.getFromside2() == 0) {
                                                sitelog2.setFromside2(User.getUserRole(ses.getSid()).getHomeplace());
                                            }
                                            site_name2 = SiteLogic.getSiteInfo(sitelog2.getFromside2()).getName();
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1525);
                                            dia3.setContent("开始战斗");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(2);
                                            dia3.setAct_id(1437);
                                            dia3.setP1(sitelog2.getFromside2());
                                            dia3.setContent("返回" + site_name2);
                                            dialogReply3.add(dia3);
                                            if (User.getUserHomePlace(ses.getSid()) != 4) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(2);
                                                dia3.setAct_id(1437);
                                                dia3.setP1(User.getUserHomePlace(ses.getSid()));
                                                dia3.setContent("返回居住地");
                                                dialogReply3.add(dia3);
                                            }
                                        }
                                        else if (npcinfo.getNpcid() == 830) {
                                            final SectPkUser mySectPk = SectFightManager.getSectPkUser(ses.getRoleid());
                                            if (mySectPk != null) {
                                                final int my = SectFightManager.sectPos.get(mySectPk.getSectid());
                                                if (SectFightManager.getSectQz(mySectPk.getSectid()) == 830) {
                                                    String site_name3 = "";
                                                    site_name3 = SiteLogic.getSiteInfo(49).getName();
                                                    dia3 = new DialogReply();
                                                    dia3.setReplyid(1);
                                                    dia3.setAct_id(1437);
                                                    dia3.setP1(49);
                                                    dia3.setContent("返回" + site_name3);
                                                    dialogReply3.add(dia3);
                                                    if (User.getUserHomePlace(ses.getSid()) != 4) {
                                                        dia3 = new DialogReply();
                                                        dia3.setReplyid(2);
                                                        dia3.setAct_id(1437);
                                                        dia3.setP1(User.getUserHomePlace(ses.getSid()));
                                                        dia3.setContent("返回居住地");
                                                        dialogReply3.add(dia3);
                                                    }
                                                }
                                                else {
                                                    dia3 = new DialogReply();
                                                    dia3.setReplyid(1);
                                                    dia3.setAct_id(8006);
                                                    dia3.setP1(2);
                                                    dia3.setContent("攻打守护");
                                                    dialogReply3.add(dia3);
                                                }
                                            }
                                            else {
                                                String site_name2 = "";
                                                site_name2 = SiteLogic.getSiteInfo(49).getName();
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(1);
                                                dia3.setAct_id(1437);
                                                dia3.setP1(49);
                                                dia3.setContent("返回" + site_name2);
                                                dialogReply3.add(dia3);
                                                if (User.getUserHomePlace(ses.getSid()) != 4) {
                                                    dia3 = new DialogReply();
                                                    dia3.setReplyid(2);
                                                    dia3.setAct_id(1437);
                                                    dia3.setP1(User.getUserHomePlace(ses.getSid()));
                                                    dia3.setContent("返回居住地");
                                                    dialogReply3.add(dia3);
                                                }
                                            }
                                        }
                                        else if (npcinfo.getNpcid() == 747 || npcinfo.getNpcid() == 748 || npcinfo.getNpcid() == 749 || npcinfo.getNpcid() == 750) {
                                            final RoleLastLog sitelog2 = SanGuoDAO.getRoleLastLogs(ses.getRoleid());
                                            String site_name2 = "";
                                            site_name2 = SiteLogic.getSiteInfo(sitelog2.getFromside2()).getName();
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1522);
                                            dia3.setP2(site.getId());
                                            dia3.setContent("教派预选赛");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(2);
                                            dia3.setAct_id(1437);
                                            dia3.setP1(sitelog2.getFromside2());
                                            dia3.setContent("返回" + site_name2);
                                            dialogReply3.add(dia3);
                                            if (User.getUserHomePlace(ses.getSid()) != 4) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(3);
                                                dia3.setAct_id(1437);
                                                dia3.setP1(User.getUserHomePlace(ses.getSid()));
                                                dia3.setContent("返回居住地");
                                                dialogReply3.add(dia3);
                                            }
                                        }
                                        else if (npcinfo.getNpcid() == 736) {
                                            final RoleLastLog sitelog2 = SanGuoDAO.getRoleLastLogs(ses.getRoleid());
                                            String site_name2 = "";
                                            if (sitelog2.getFromside2() == 0) {
                                                sitelog2.setFromside2(User.getUserManagerCache(req.getSid()).getUserRole().getHomeplace());
                                            }
                                            site_name2 = SiteLogic.getSiteInfo(sitelog2.getFromside2()).getName();
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1412);
                                            dia3.setContent("购买铲子");
                                            dialogReply3.add(dia3);
                                            if (User.getLvl(ses.getSid()) < 9) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(2);
                                                dia3.setAct_id(1437);
                                                dia3.setP1(sitelog2.getFromside());
                                                dia3.setContent("返回" + SiteLogic.getSiteInfo(sitelog2.getFromside()).getName());
                                                dialogReply3.add(dia3);
                                            }
                                            else {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(2);
                                                dia3.setAct_id(1437);
                                                dia3.setP1(sitelog2.getFromside2());
                                                dia3.setContent("返回" + site_name2);
                                                dialogReply3.add(dia3);
                                            }
                                            if (User.getUserHomePlace(ses.getSid()) != 4) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(3);
                                                dia3.setAct_id(1437);
                                                dia3.setP1(User.getUserHomePlace(ses.getSid()));
                                                dia3.setContent("返回居住地");
                                                dialogReply3.add(dia3);
                                            }
                                        }
                                        else if (npcinfo.getNpcid() == 1905) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(6621);
                                            dia3.setContent("连续挖宝");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1412);
                                            dia3.setContent("购买铲子");
                                            dialogReply3.add(dia3);
                                        }
                                        else if (npcinfo.getNpcid() == 1906) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(6624);
                                            dia3.setContent("进去看看");
                                            dialogReply3.add(dia3);
                                        }
                                        else if (HDUtil.isActStart(86, 0) && npcinfo.getNpcid() == 1935) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(6626);
                                            dia3.setContent("投票");
                                            dialogReply3.add(dia3);
                                        }
                                        else if (HDUtil.isActStart(87, 0) && npcinfo.getNpcid() == 1936) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(6635);
                                            dia3.setContent("领取礼包");
                                            dialogReply3.add(dia3);
                                        }
                                        else if (npcinfo.getNpcid() == 739) {
                                            final RoleLastLog sitelog2 = SanGuoDAO.getRoleLastLogs(ses.getRoleid());
                                            String site_name2 = "";
                                            if (sitelog2.getFromside2() == 0) {
                                                sitelog2.setFromside2(User.getUserRole(ses.getSid()).getHomeplace());
                                            }
                                            site_name2 = SiteLogic.getSiteInfo(sitelog2.getFromside2()).getName();
                                            final int count3 = Goods_Logic.getUserGoodsCount(ses.getRoleid(), 384);
                                            if (count3 > 0) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(0);
                                                dia3.setAct_id(1208);
                                                dia3.setP1(User.getLvl(ses.getSid()));
                                                dia3.setP2(1);
                                                dia3.setContent("免费修炼一颗金丹");
                                                dialogReply3.add(dia3);
                                            }
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1204);
                                            dia3.setP1(1);
                                            dia3.setContent("开始炼制金丹");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1204);
                                            dia3.setP1(4);
                                            dia3.setContent("炼丹修仙说明");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(3);
                                            dia3.setAct_id(1437);
                                            dia3.setP1(sitelog2.getFromside2());
                                            dia3.setContent("返回" + site_name2);
                                            dialogReply3.add(dia3);
                                            if (User.getUserHomePlace(ses.getSid()) != 4) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(3);
                                                dia3.setAct_id(1437);
                                                dia3.setP1(User.getUserHomePlace(ses.getSid()));
                                                dia3.setContent("返回居住地");
                                                dialogReply3.add(dia3);
                                            }
                                        }
                                        else if (npcinfo.getNpcid() == 721 || npcinfo.getNpcid() == 722 || npcinfo.getNpcid() == 723 || npcinfo.getNpcid() == 1056 || npcinfo.getNpcid() == 1057 || npcinfo.getNpcid() == 1058 || npcinfo.getNpcid() == 1337 || npcinfo.getNpcid() == 1763 || npcinfo.getNpcid() == 1814) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(22);
                                            dia3.setP1(npcinfo.getNpcid());
                                            dia3.setContent("抢宝");
                                            dialogReply3.add(dia3);
                                        }
                                        else if (npcinfo.getNpcid() == 771) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1483);
                                            dia3.setP1(1);
                                            dia3.setContent("寄存物品");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(2);
                                            dia3.setAct_id(1484);
                                            dia3.setP1(1);
                                            dia3.setContent("提取物品");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(3);
                                            dia3.setAct_id(1480);
                                            dia3.setP1(1);
                                            dia3.setContent("存取仙宠");
                                            dialogReply3.add(dia3);
                                            final HouseBean hb2 = InnLogic.getUserHouse(ses.getRoleid());
                                            String ss = "";
                                            if (hb2 != null) {
                                                if (hb2.getLevel() == 1 || hb2.getLevel() == 0) {
                                                    ss = "童子";
                                                    ndPack4.setNpcName("童子");
                                                    ndPack4.setHeader(234);
                                                }
                                                else if (hb2.getLevel() == 2) {
                                                    ss = "道童";
                                                    ndPack4.setNpcName("道童");
                                                    ndPack4.setHeader(235);
                                                }
                                                else if (hb2.getLevel() == 3) {
                                                    ss = "金童";
                                                    ndPack4.setNpcName("金童");
                                                    ndPack4.setHeader(236);
                                                }
                                                else if (hb2.getLevel() == 4) {
                                                    ss = "灵童";
                                                    ndPack4.setNpcName("灵童");
                                                    ndPack4.setHeader(237);
                                                }
                                                else if (hb2.getLevel() == 5) {
                                                    ss = "仙童";
                                                    ndPack4.setNpcName("仙童");
                                                    ndPack4.setHeader(238);
                                                }
                                            }
                                            if (hb2 == null) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(4);
                                                dia3.setAct_id(1385);
                                                dia3.setContent("雇佣童子");
                                                dialogReply3.add(dia3);
                                            }
                                            else {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(3);
                                                dia3.setAct_id(1479);
                                                dia3.setP1(1);
                                                dia3.setContent("休息");
                                                dialogReply3.add(dia3);
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(4);
                                                dia3.setAct_id(1488);
                                                dia3.setP1(1);
                                                dia3.setContent("修炼金丹");
                                                dialogReply3.add(dia3);
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(5);
                                                dia3.setAct_id(1487);
                                                dia3.setP1(1);
                                                dia3.setContent("修炼灵珠");
                                                dialogReply3.add(dia3);
                                                if (hb2.getLevel() < 5) {
                                                    dia3 = new DialogReply();
                                                    dia3.setReplyid(6);
                                                    dia3.setAct_id(1386);
                                                    dia3.setP1(2);
                                                    dia3.setContent("升级为" + InnDAO.getHouseName(hb2.getLevel() + 1));
                                                    dialogReply3.add(dia3);
                                                }
                                            }
                                        }
                                        else if (npcinfo.getNpcid() == 943) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(2103);
                                            dia3.setContent("猜拳");
                                            dialogReply3.add(dia3);
                                        }
                                        else if (npcinfo.getNpcid() == 944) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(1332);
                                            dia3.setContent("大小");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(4430);
                                            dia3.setContent("三界斗");
                                            dialogReply3.add(dia3);
                                        }
                                        else if (npcinfo.getNpcid() == 1432) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(5522);
                                            dia3.setContent("购买神兵套装");
                                            dialogReply3.add(dia3);
                                        }
                                        else if (npcinfo.getNpcid() == 957) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(8008);
                                            dia3.setContent("敌对势力");
                                            dialogReply3.add(dia3);
                                            final RoleLastLog sitelog2 = SanGuoDAO.getRoleLastLogs(ses.getRoleid());
                                            String site_name2 = "";
                                            if (sitelog2.getFromside2() == 0) {
                                                sitelog2.setFromside2(User.getUserRole(ses.getSid()).getHomeplace());
                                            }
                                            site_name2 = SiteLogic.getSiteInfo(sitelog2.getFromside2()).getName();
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(2);
                                            dia3.setAct_id(1437);
                                            dia3.setP5(1);
                                            dia3.setP1(sitelog2.getFromside2());
                                            dia3.setContent("返回" + site_name2);
                                            dialogReply3.add(dia3);
                                            if (User.getUserHomePlace(ses.getSid()) != 4) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(3);
                                                dia3.setAct_id(1437);
                                                dia3.setP1(User.getUserHomePlace(ses.getSid()));
                                                dia3.setContent("返回居住地");
                                                dialogReply3.add(dia3);
                                            }
                                        }
                                        else if (npcinfo.getNpcid() == 1178 && User.getUserCurSiteId(ses.getSid()) == 87) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(8009);
                                            dia3.setContent("开始决斗");
                                            dialogReply3.add(dia3);
                                            final RoleLastLog sitelog2 = SanGuoDAO.getRoleLastLogs(ses.getRoleid());
                                            String site_name2 = "";
                                            if (sitelog2.getFromside2() == 0) {
                                                sitelog2.setFromside2(User.getUserRole(ses.getSid()).getHomeplace());
                                            }
                                            site_name2 = SiteLogic.getSiteInfo(sitelog2.getFromside2()).getName();
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(2);
                                            dia3.setAct_id(1437);
                                            dia3.setP5(1);
                                            dia3.setP1(sitelog2.getFromside2());
                                            dia3.setContent("返回" + site_name2);
                                            dialogReply3.add(dia3);
                                            if (User.getUserHomePlace(ses.getSid()) != 4) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(3);
                                                dia3.setAct_id(1437);
                                                dia3.setP1(User.getUserHomePlace(ses.getSid()));
                                                dia3.setContent("返回居住地");
                                                dialogReply3.add(dia3);
                                            }
                                        }
                                        else if ((npcinfo.getNpcid() >= 1255 && npcinfo.getNpcid() <= 1266) || npcinfo.getNpcid() == 1403 || npcinfo.getNpcid() == 1411 || (npcinfo.getNpcid() >= 1420 && npcinfo.getNpcid() <= 1425) || (npcinfo.getNpcid() >= 1427 && npcinfo.getNpcid() <= 1428) || (npcinfo.getNpcid() >= 1430 && npcinfo.getNpcid() <= 1431)) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(5518);
                                            dia3.setContent("成长属性");
                                            dia3.setP1(npcinfo.getBase_npc_id());
                                            dia3.setP4(1);
                                            dialogReply3.add(dia3);
                                            final int[] aa5 = RequestGoverment.get_jinxianguan_cortege_info(npcinfo.getBase_npc_id());
                                            if (aa5 != null && aa5[0] != 0 && aa5[1] != 0) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(2);
                                                dia3.setContent("仙宠天赋");
                                                dia3.setAct_id(5519);
                                                dia3.setP1(aa5[1]);
                                                dia3.setP2(aa5[0]);
                                                dia3.setP3(npcinfo.getBase_npc_id());
                                                dia3.setP4(2);
                                                dialogReply3.add(dia3);
                                            }
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(3);
                                            dia3.setContent("仙宠介绍");
                                            dia3.setAct_id(5520);
                                            dia3.setP1(npcinfo.getBase_npc_id());
                                            dia3.setP3(2);
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(4);
                                            dia3.setContent("模拟加点");
                                            dia3.setAct_id(5521);
                                            dia3.setP2(npcinfo.getBase_npc_id());
                                            dia3.setP3(2);
                                            dialogReply3.add(dia3);
                                        }
                                        else if (npcinfo.getNpcid() == 1569) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(7500);
                                            dia3.setContent("乾坤斗法");
                                            dialogReply3.add(dia3);
                                            final RoleLastLog sitelog2 = SanGuoDAO.getRoleLastLogs(ses.getRoleid());
                                            String site_name2 = "";
                                            if (sitelog2.getFromside2() == 0 || User.getUserCurSiteId(ses.getSid()) == sitelog2.getFromside2()) {
                                                sitelog2.setFromside2(User.getUserRole(ses.getSid()).getHomeplace());
                                            }
                                            site_name2 = SiteLogic.getSiteInfo(sitelog2.getFromside2()).getName();
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(2);
                                            dia3.setAct_id(1437);
                                            dia3.setP5(1);
                                            dia3.setP1(sitelog2.getFromside2());
                                            dia3.setContent("返回" + site_name2);
                                            dialogReply3.add(dia3);
                                            if (User.getUserHomePlace(ses.getSid()) != 4) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(3);
                                                dia3.setAct_id(1437);
                                                dia3.setP1(User.getUserHomePlace(ses.getSid()));
                                                dia3.setContent("返回居住地");
                                                dialogReply3.add(dia3);
                                            }
                                        }
                                        else if (npcinfo.getNpcid() == 1599) {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(4424);
                                            dia3.setP1(1);
                                            dia3.setContent("领取免费坐骑");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(4424);
                                            dia3.setP1(2);
                                            dia3.setContent("领取VIP坐骑");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(4423);
                                            dia3.setP1(3);
                                            dia3.setP5(1000);
                                            dia3.setContent("升级神兽坐骑");
                                            dialogReply3.add(dia3);
                                            if (SanGuoUtil.hasZhuan) {
                                                dia3 = new DialogReply();
                                                dia3.setReplyid(1);
                                                dia3.setAct_id(4427);
                                                dia3.setContent("购买转职坐骑");
                                                dialogReply3.add(dia3);
                                            }
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(4420);
                                            dia3.setContent("培养说明");
                                            dialogReply3.add(dia3);
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(4426);
                                            dia3.setContent("坐骑介绍");
                                            dialogReply3.add(dia3);
                                        }
                                        else {
                                            dia3 = new DialogReply();
                                            dia3.setReplyid(1);
                                            dia3.setAct_id(100000);
                                            dia3.setContent("暂不开放");
                                            dialogReply3.add(dia3);
                                        }
                                        ndPack4.setList((ArrayList)dialogReply3);
                                        ndPack4.setType((short)3);
                                        final ArrayList<String[]> content2 = new ArrayList<String[]>();
                                        final String[] str2 = { "1", npcinfo.getDescr() };
                                        content2.add(str2);
                                        ndPack4.setConlist((ArrayList)content2);
                                        RequestProcess.send_Site_Npc_List(req, rps, ses, site);
                                        if (!go || missionid != 0) {
                                            ndPack4.setType((short)9);
                                        }
                                        rps.bufHT.put(205, ndPack4);
                                    }
                                    else {
                                        final NpcDialog_Pack ndPack4 = new NpcDialog_Pack();
                                        ndPack4.setUsername(User.getUserName(req.getSid()));
                                        ndPack4.setNpcid(npcinfo.getNpcid());
                                        ndPack4.setNpcName(npcinfo.getName());
                                        ndPack4.setType((short)0);
                                        RequestProcess.send_Site_Npc_List(req, rps, ses, site);
                                        final UserMission usermission4 = Mission.getUserMission(ses.getRoleid(), 0, missionid);
                                        if (usermission4 != null) {
                                            RequestProcess.find_mission_npc(req, rps, ses, site, usermission4.getMissionid(), usermission4.getMissionstate());
                                        }
                                        if (!go || missionid != 0) {
                                            ndPack4.setType((short)9);
                                        }
                                        rps.bufHT.put(205, ndPack4);
                                    }
                                }
                            }
                        }
                    }
                }
                int sendornot = 0;
                try {
                    sendornot = (int)ses.getAttribute("sendHelpTxt");
                }
                catch (Exception e4) {
                    sendornot = 0;
                }
                if (sendornot == 1) {
                    RequestProcess.getMissionHelpTXT(req, rps, ses);
                    ses.removeAttribute("sendHelpTxt");
                }
                else if (sendornot == 100) {
                    req.setP1(110120);
                    RequestProcess.getMissionHelpTXT(req, rps, ses);
                    ses.removeAttribute("sendHelpTxt");
                }
                return 1;
            }
            catch (Exception e) {
                e.printStackTrace();
                return -1;
            }
        }
        return -1;
    }
    
    public static int process_user_NPC_Fight_ACT(final SanguoRequest req, final SanguoResponse rps, final Session ses, final SiteBean site) {
        SiteNPC bean = null;
        try {
            bean = NPCLogic.getFightNpcInfo(req.getP1());
            if (!HDUtil.isActivitysNpc(bean.getNpcid()) && bean.getSiteid() != site.getId()) {
                RequestProcess.sendMsgBox(rps, "战斗数据异常！");
                return 1;
            }
            if (bean != null && bean.getNpcid() >= 1433 && bean.getNpcid() <= 1453 && !FunctionSettingLogic.getHDStateFromMaster(13)) {
                RequestProcess.sendMsgBox(rps, "战斗数据异常！");
                return 1;
            }
            if (bean != null && bean.getNpcid() >= 1611 && bean.getNpcid() <= 1629 && !FunctionSettingLogic.getHDStateFromMaster(26)) {
                RequestProcess.sendMsgBox(rps, "战斗数据异常！");
                return 1;
            }
            if (bean != null && bean.getNpcid() >= 1670 && bean.getNpcid() <= 1708 && !FunctionSettingLogic.getHDStateFromMaster(33)) {
                RequestProcess.sendMsgBox(rps, "战斗数据异常！");
                return 1;
            }
            if (bean != null && bean.getNpcid() >= 1744 && bean.getNpcid() <= 1762 && !FunctionSettingLogic.getHDStateFromMaster(41)) {
                RequestProcess.sendMsgBox(rps, "战斗数据异常！");
                return 1;
            }
            if (bean != null && bean.getNpcid() >= 1765 && bean.getNpcid() <= 1788 && !FunctionSettingLogic.getHDStateFromMaster(43)) {
                RequestProcess.sendMsgBox(rps, "战斗数据异常！");
                return 1;
            }
            if (bean != null && bean.getNpcid() >= 1907 && bean.getNpcid() <= 1932 && !FunctionSettingLogic.getHDStateFromMaster(145)) {
                RequestProcess.sendMsgBox(rps, "战斗数据异常！");
                return 1;
            }
            if (bean != null && bean.getNpcid() != 0 && (bean.getType_id() == 4 || bean.getType_id() == 1)) {
                if (ses.getAttribute("fbd") != null && ses.getAttribute("fbd").equals("5") && FbManager.isDoingFb(ses.getRoleid())) {
                    final int siteid = FbLogic.selectPlayerCaseSite(ses.getRoleid(), FbManager.usermap.get(ses.getRoleid()).getCid());
                    SanGuoDAO.updateRoleSite(ses.getRoleid(), siteid, siteid, 0);
                    SiteLogic.setUserCurSite(ses.getSid(), siteid);
                    req.setP1(0);
                    req.setP2(0);
                    req.setP3(0);
                    req.setP4(0);
                    req.setP5(0);
                    RequestProcess.send_to_site(req, rps, ses, new SiteBean());
                    User.setCacheHp(ses.getSid(), User.getMaxHp(ses.getSid()));
                    User.setCacheMp(ses.getSid(), User.getMaxMp(ses.getSid()));
                    User.setRoleHp(ses.getRoleid(), User.getMaxHp(req.getSid()));
                    User.setRoleMp(ses.getRoleid(), User.getMaxMp(req.getSid()));
                    User.setUserRole(ses.getSid(), User.getUserRole(ses.getSid()), ses.getRoleid());
                    if (ses.getAttribute("fbd").equals("5")) {
                        RequestProcess.sendMsgBox(rps, "恭喜您完成了副本!");
                        RequestFb.send_fb_success(req, rps, ses);
                    }
                    ses.removeAttribute("fbd");
                    return 1;
                }
                NPCLogic.clearRemoveFightNpc(ses.getRoleid());
                NPCLogic.addRemoveFightNpc(ses.getRoleid(), req.getP1());
                FightBase fight = null;
                fight = (FightBase)FightLogic.initPlayerVsTeamNpcBoutFight(req.getSid(), site.getId(), bean.getNpcid(), req.getP1());
                if (fight != null) {
                    ses.setAttribute("LAST_FIGHT_TIME", (Object)System.currentTimeMillis());
                    ses.setAttribute("MTK_Fight_Name", (Object)bean.getName());
                    if (fight.getAppearYuanshen() == 1) {
                        RequestProcess.sendMsgBox(rps, "恭喜您遇到仙宠元神，可用收妖银葫或收仙金葫将其收降！");
                    }
                    send_init_fight_info(req, rps, ses, site, fight);
                }
                else if (ses.getAttribute("LAST_FIGHT_TIME") != null) {
                    final long time = (long)ses.getAttribute("LAST_FIGHT_TIME");
                    if (System.currentTimeMillis() - time < 5000L) {
                        RequestProcess.sendMsgBox100(rps, String.valueOf(5L - (System.currentTimeMillis() - time) / 1000L) + "秒后才可继续战斗!");
                        RequestProcess.send_to_site(req, rps, ses, site);
                    }
                }
                else if (User.getHp(req.getSid()) == 0) {
                    RequestProcess.sendChangeState(rps, 1);
                    RequestProcess.sendMsgBox(rps, "你没有气血值，不能参加战斗！");
                }
                else {
                    fight = FightSessionManager.getBoutFight(User.getFightKey(req.getSid()));
                    if (fight == null || fight.isFigthboutOver()) {
                        FightSessionManager.clearPlayerKey(ses.getRoleid());
                        ses.setAttribute("MTK_Fight_Name", (Object)bean.getName());
                        fight = (FightBase)FightLogic.initPlayerVsTeamNpcBoutFight(req.getSid(), site.getId(), bean.getNpcid(), req.getP1());
                        if (fight.getAppearYuanshen() == 1) {
                            RequestProcess.sendMsgBox(rps, "恭喜您遇到仙宠元神，可用收妖银葫或收仙金葫将其收降！");
                        }
                    }
                    send_init_fight_info(req, rps, ses, site, fight);
                }
            }
            else {
                RequestProcess.sendChangeState(rps, 1);
                RequestProcess.sendMsgBox200(rps, "没有该NPC群.");
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return 1;
    }
    
    public static int FightAutomatic(final SanguoRequest req, final SanguoResponse rps, final Session ses, final SiteBean site) {
        final Fight_With_NPC_Automatic pack = new Fight_With_NPC_Automatic();
        try {
            final ArrayList<ReqListBean> list = new ArrayList<ReqListBean>();
            final FightBase fight = FightSessionManager.getBoutFight(User.getFightKey(req.getSid()));
            if (fight != null) {
                int count = 1;
                int roleid = 0;
                final Hashtable players = fight.getPlayers();
                final Enumeration e = players.elements();
                while (e.hasMoreElements()) {
                    final FightAtt playerAtt = (FightAtt) e.nextElement();
                    if (playerAtt.getRoleid() != ses.getRoleid()) {
                        roleid = playerAtt.getRoleid();
                        break;
                    }
                }
                final Hashtable corteges = fight.getCorteges();
                final Enumeration e2 = corteges.elements();
                while (e2.hasMoreElements()) {
                    final FightAtt cortegeAtt = (FightAtt) e2.nextElement();
                    if (cortegeAtt.getMasterId() == ses.getRoleid() && cortegeAtt.isAlive()) {
                        ++count;
                    }
                }
                ReqListBean bean = new ReqListBean();
                for (int i = 0; i < 4; ++i) {
                    bean = new ReqListBean();
                    if (i <= count - 1) {
                        if (fight.getFightMode() == 0 || fight.getFightMode() == 1 || fight.getFightMode() == 10) {
                            if (i == 0) {
                                bean.setP1(0);
                                bean.setP2(1);
                                bean.setP3(0);
                                bean.setP4(0);
                                bean.setP5(0);
                            }
                            else {
                                bean.setP1(0);
                                bean.setP2(1);
                                bean.setP3(0);
                                bean.setP4(0);
                                bean.setP5(0);
                            }
                        }
                        else if (i == 0) {
                            bean.setP1(roleid);
                            bean.setP2(1);
                            bean.setP3(1);
                            bean.setP4(0);
                            bean.setP5(0);
                        }
                        else {
                            bean.setP1(roleid);
                            bean.setP2(1);
                            bean.setP3(1);
                            bean.setP4(0);
                            bean.setP5(0);
                        }
                    }
                    else {
                        bean.setP1(0);
                        bean.setP2(0);
                        bean.setP3(0);
                        bean.setP4(0);
                        bean.setP5(0);
                    }
                    list.add(bean);
                }
                req.setCln_ver(req.getCln_ver());
                req.setList((ArrayList)list);
                return process_user_Fight_Act(req, rps, ses, site);
            }
        }
        catch (Exception e3) {
            e3.printStackTrace();
        }
        return 1;
    }
    
    public static int process_user_Fight_con(final SanguoRequest req, final SanguoResponse rps, final Session ses, final SiteBean site) {
        final FightBase fight = FightSessionManager.getBoutFight(User.getFightKey(ses.getSid()));
        try {
            if (fight != null) {
                int rtn_act = 0;
                try {
                    rtn_act = (int)ses.getAttribute("sect");
                }
                catch (Exception e2) {
                    rtn_act = 0;
                }
                fight.setRtn_act(rtn_act);
                System.out.println("rtn_act+"+rtn_act);
                send_init_fight_info(req, rps, ses, site, fight);
            }
            else {
                if (User.getFightKey(ses.getSid()) != null) {
                    FightSessionManager.clearPlayerKey(ses.getRoleid());
                }
                RequestProcess.sendMsgBox100(rps, "战斗已结束");
                setUserFightstate(ses);
                RequestProcess.send_to_site(req, rps, ses, site);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return 1;
    }
    
    public static int process_user_Fight_con2(final SanguoRequest req, final SanguoResponse rps, final Session ses, final SiteBean site) {
        final FightBase fight = FightSessionManager.getBoutFight(User.getFightKey(req.getSid()));
        try {
            if (fight != null) {
                int rtn_act = 0;
                try {
                    rtn_act = (int)ses.getAttribute("sect");
                }
                catch (Exception e2) {
                    rtn_act = 0;
                }
                fight.setRtn_act(rtn_act);
                send_init_fight_info(req, rps, ses, site, fight);
            }
            else {
                if (User.getFightKey(ses.getSid()) != null) {
                    FightSessionManager.clearPlayerKey(ses.getRoleid());
                }
                RequestProcess.sendMsgBox100(rps, "战斗已结束");
                setUserFightstate(ses);
                RequestProcess.send_to_site(req, rps, ses, site);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return 1;
    }
    
    public static int process_user_Fight_con_is_end(final SanguoRequest req, final SanguoResponse rps, final Session ses, final SiteBean site) {
        final FightBase fight = FightSessionManager.getBoutFight(User.getFightKey(req.getSid()));
        if (fight != null) {
            send_fight_Round_Act(req, rps, ses, site, fight);
        }
        return 1;
    }
    
    public static int process_user_Fight_Act(final SanguoRequest req, final SanguoResponse rps, final Session ses, final SiteBean site) {
        final FightBase fight = FightSessionManager.getBoutFight(User.getFightKey(req.getSid()));
        final FightBoutLogs logs = (FightBoutLogs)ses.getAttribute("fightlogs");
        if (fight != null) {
            final ArrayList<ReqListBean> list = (ArrayList<ReqListBean>)req.getList();
            boolean startFighting = false;
            int count = 1;
            int roleid = 0;
            final Hashtable players = fight.getPlayers();
            final Enumeration e = players.elements();
            while (e.hasMoreElements()) {
                final FightAtt playerAtt = (FightAtt) e.nextElement();
                if (playerAtt.getRoleid() != ses.getRoleid()) {
                    roleid = playerAtt.getRoleid();
                    break;
                }
            }
            final Hashtable corteges = fight.getCorteges();
            final Enumeration e2 = corteges.elements();
            while (e2.hasMoreElements()) {
                final FightAtt cortegeAtt = (FightAtt) e2.nextElement();
                if (cortegeAtt.getMasterId() == ses.getRoleid() && cortegeAtt.isAlive()) {
                    ++count;
                }
            }
            if (count > list.size()) {
                final ReqListBean bean = new ReqListBean();
                for (int i = 0; i < count - list.size(); ++i) {
                    if (fight.getFightMode() == 0 || fight.getFightMode() == 1 || fight.getFightMode() == 10) {
                        bean.setP1(0);
                        bean.setP2(1);
                        bean.setP3(0);
                        bean.setP4(0);
                        bean.setP5(0);
                        list.add(bean);
                    }
                    else {
                        bean.setP1(roleid);
                        bean.setP2(1);
                        bean.setP3(1);
                        bean.setP4(0);
                        bean.setP5(0);
                        list.add(bean);
                    }
                    if (list.size() > 4) {
                        break;
                    }
                }
            }
            for (final ReqListBean re : list) {
                if (re.getP2() == 6) {
                    if (re.getP4() == 1) {
                        int gcount = Goods_Logic.getUserGoodsCount(ses.getRoleid(), 153);
                        if (gcount == 0) {
                            gcount = Goods_Logic.getUserGoodsCount(ses.getRoleid(), 68);
                            if (gcount == 0) {
                                RequestProcess.sendMsgBox(rps, "您没有收妖银葫了！");
                                re.setP4(0);
                            }
                        }
                    }
                    if (re.getP4() == 2) {
                        final int gcount = Goods_Logic.getUserGoodsCount(ses.getRoleid(), 69);
                        if (gcount == 0) {
                            RequestProcess.sendMsgBox(rps, "您没有收仙金葫了！");
                            re.setP4(0);
                        }
                    }
                    final ArrayList<FightAtt> npcs = (ArrayList<FightAtt>)fight.getNpcs();
                    for (int j = 0; j < npcs.size(); ++j) {
                        final FightAtt npc = npcs.get(j);
                        if (npc.isAlive()) {
                            if (npc.getNpcsort() == 4) {
                                if (re.getP4() == 0) {
                                    RequestProcess.sendMsgBox(rps, "普通收服无法收服散仙，只能用收妖银葫或收仙金葫来收服散仙");
                                }
                            }
                            else if (npc.getNpcsort() == 3) {
                                if (re.getP4() == 0) {
                                    RequestProcess.sendMsgBox(rps, "普通收服无法收服金仙，只能用收仙金葫来收服金仙");
                                }
                                else if (re.getP4() == 1) {
                                    re.setP4(0);
                                    RequestProcess.sendMsgBox(rps, "收妖银葫无法收服金仙，只能用收仙金葫来收服金仙");
                                }
                            }
                            else if (npc.getNpcsort() == 5) {}
                        }
                    }
                }
                fight.setChange_corteges(new Hashtable());
                req.getAct_id();
                FightAtt turnCortege = fight.getTurnCortege(ses.getRoleid());
                if (fight.isMyTurn(ses.getRoleid())) {
                    if (!fight.isFigthboutOver()) {
                        if (SanGuoUtil.IS_DEBUG) {
                            System.out.println(".......### Player.....process_user_Fight_Act setPlayerAttack" + ses.getRoleid());
                        }
                        startFighting = fight.setPlayerAttack(ses.getRoleid(), re.getP1(), re.getP3(), re.getP2(), re.getP4());
                    }
                }
                else if (turnCortege != null) {
                    if (SanGuoUtil.IS_DEBUG) {
                        System.out.println("  is turn  cortege");
                    }
                    if (!fight.isFigthboutOver()) {
                        if (turnCortege.isMercenary()) {
                            Mercenary_Logic.proc_fight_act(turnCortege.getObjectSide(), turnCortege.getRoleid(), re, fight);
                        }
                        if (turnCortege.isLingpai()) {
                            CortegeLogic.lingpai_npc_auto_fight(turnCortege.getObjectSide(), re);
                        }
                        if (SanGuoUtil.IS_DEBUG) {
                            System.out.println(".......### Cortege.....process_user_Fight_Act setPlayerAttack" + ses.getRoleid());
                        }
                        startFighting = fight.setCortegeAttack(ses.getRoleid(), re.getP1(), re.getP3(), re.getP2(), re.getP4());
                        if (SanGuoUtil.IS_DEBUG) {
                            System.out.println(" startFighting   =    " + startFighting);
                        }
                        turnCortege = fight.getTurnCortege(ses.getRoleid());
                        if (SanGuoUtil.IS_DEBUG) {
                            System.out.println(" turnCortege   =    " + turnCortege);
                        }
                    }
                }
                if (SanGuoUtil.IS_DEBUG) {
                    System.out.println(".......#############>>>>>>>>>>>_NORM__>>>>>>>>>.....process_user_Fight_Act" + ses.getRoleid());
                }
                send_fight_Round_Act(req, rps, ses, site, fight);
                if (startFighting) {
                    break;
                }
            }
        }
        else if (logs != null) {
            if (SanGuoUtil.IS_DEBUG) {
                System.out.println(".......#############>>>>>>>>>>>_TIMEOUT__>>>>>>>>>.....process_user_Fight_Act" + ses.getRoleid());
            }
            send_fight_Round_Act(req, rps, ses, site, fight);
        }
        else {
            if (SanGuoUtil.IS_DEBUG) {
                System.out.println(" 508  战斗操作  战斗结束");
            }
            if (User.getFightKey(ses.getSid()) != null) {
                FightSessionManager.clearPlayerKey(ses.getRoleid());
            }
            setUserFightstate(ses);
            RequestProcess.sendMsgBox100(rps, "战斗已结束");
            if (FightSessionManager.checkPkMe(req.getSid())) {
                RequestProcess.sendMsgBox500(rps, "您遭遇到其他玩家PK");
                process_user_Fight_con2(req, rps, ses, site);
                return 1;
            }
            RequestProcess.send_to_site(req, rps, ses, site);
            if (SanGuoUtil.IS_DEBUG) {
                System.out.println(" 508  战斗操作  战斗结束");
            }
        }
        return 1;
    }
    
    public static String[] getPlayerFightImg(final int role_id) {
        final String[] rtn = { "", "", "" };
        return rtn;
    }
    
    public static String[] getNPCFightImg(final int npc_id) {
        String[] rtn = null;
        final String key = "MTKgetNPCFightImg|" + npc_id;
        if ((rtn = (String[])PermanentCache.getInstance().getCacheObject(key)) == null) {
            rtn = MTK_DAO.getNPC_FTG_IMG(npc_id);
            PermanentCache.getInstance().putCacheObject(key, (Object)rtn);
        }
        return rtn;
    }
    
    public static void send_init_fight_info(final SanguoRequest req, final SanguoResponse rps, final Session ses, SiteBean site, final FightBase fight) {
        try {
            site = User.getUserCurSite(ses.getSid());
            boolean havechange = false;
            final int site_type = 0;
            final int[] fight_site = RequestProcess.sendFightSite(site.getId());
            final int fight_mode = fight.getFightMode();
            int indexID = 0;
            int indexID2 = 4;
            final FightInitInfo_Pack fiiP = new FightInitInfo_Pack();
            fiiP.setFight_site(fight_site);
            fiiP.setSite_type(site_type);
            fiiP.setFight_mode(fight_mode);
            final String team_name = (String)ses.getAttribute("MTK_Fight_Name");
            fiiP.setEnemyName(team_name);
            fiiP.setOwnSideName(User.getUserName(ses.getSid()));
            boolean is_pk = false;
            if (fight_mode == 0 || fight_mode == 1 || fight_mode == 10) {
                int i = 0;
                final ArrayList<FightAtt> npcs = (ArrayList<FightAtt>)fight.getNpcs();
                for (final FightAtt npcFBean : npcs) {
                    final FightRoleInfo frInfo = new FightRoleInfo();
                    frInfo.setIndexID(indexID);
                    npcFBean.setIndexID(indexID);
                    frInfo.setId(npcFBean.getRoleid());
                    frInfo.setRoletype(npcFBean.getRoletype());
                    frInfo.setName(npcFBean.getName());
                    frInfo.setMaxHp(npcFBean.getMaxHp());
                    frInfo.setMaxMp(npcFBean.getMaxMp());
                    frInfo.setHp(npcFBean.getHp());
                    frInfo.setMp(npcFBean.getMp());
                    frInfo.setSex(npcFBean.getSex());
                    frInfo.setLvl(npcFBean.getLvl());
                    frInfo.setWood(npcFBean.getWood());
                    frInfo.setRole_id(i);
                    frInfo.setObj_type(0);
                    frInfo.setArm_id(0);
                    int state = 0;
                    if (npcFBean.isAlive() && !npcFBean.isFlee()) {
                        if (npcFBean.isSmcgLock()) {
                            state |= 0x1;
                        }
                        if (npcFBean.isLock()) {
                            state |= 0x2;
                        }
                        if (npcFBean.isUseSkill7()) {
                            state |= 0x4;
                        }
                        if (npcFBean.isLuan()) {
                            state |= 0x8;
                        }
                        if (npcFBean.isWgjd()) {
                            state |= 0x10;
                        }
                        if (npcFBean.isLbwb()) {
                            state |= 0x20;
                        }
                        if (npcFBean.isAdccskill()) {
                            state |= 0x40;
                        }
                        if (npcFBean.isGrjtskill()) {
                            state |= 0x80;
                        }
                        if (npcFBean.isHtmd_main_subject()) {
                            state |= 0x4;
                        }
                    }
                    frInfo.setState(state);
                    frInfo.setModeid(npcFBean.getResourceid());
                    if (indexID < 6) {
                        fiiP.fRInfos.add(frInfo);
                    }
                    ++indexID;
                    ++i;
                }
                indexID = 4;
                final FightRoleInfo frUserInfo = new FightRoleInfo();
                frUserInfo.setIndexID(indexID);
                final FightAtt playerAtt = fight.getPlayer(ses.getRoleid());
                playerAtt.setIndexID(indexID);
                frUserInfo.setId(playerAtt.getRoleid());
                frUserInfo.setRoletype(playerAtt.getRoletype());
                frUserInfo.setName(playerAtt.getName());
                frUserInfo.setMaxHp(playerAtt.getMaxHp());
                frUserInfo.setMaxMp(playerAtt.getMaxMp());
                frUserInfo.setHp(playerAtt.getHp());
                frUserInfo.setMp(playerAtt.getMp());
                frUserInfo.setSex(playerAtt.getSex());
                frUserInfo.setWood(playerAtt.getWood());
                frUserInfo.setRole_id(playerAtt.getRoleid());
                frUserInfo.setObj_type(1);
                frUserInfo.setLvl(playerAtt.getLvl());
                frUserInfo.setHeader(playerAtt.getHeader());
                int state2 = 0;
                if (playerAtt.isAlive() && !playerAtt.isFlee()) {
                    if (playerAtt.isSmcgLock()) {
                        state2 |= 0x1;
                    }
                    if (playerAtt.isLock()) {
                        state2 |= 0x2;
                    }
                    if (playerAtt.isUseSkill7()) {
                        state2 |= 0x4;
                    }
                    if (playerAtt.isLuan()) {
                        state2 |= 0x8;
                    }
                    if (playerAtt.isWgjd()) {
                        state2 |= 0x10;
                    }
                    if (playerAtt.isLbwb()) {
                        state2 |= 0x20;
                    }
                    if (playerAtt.isAdccskill()) {
                        state2 |= 0x40;
                    }
                    if (playerAtt.isGrjtskill()) {
                        state2 |= 0x80;
                    }
                    if (playerAtt.isHtmd_main_subject()) {
                        state2 |= 0x4;
                    }
                }
                frUserInfo.setState(state2);
                if (playerAtt.getHasupdate() == 1) {
                    frUserInfo.setHasupdate(1);
                }
                else if (HDLogic.showActivityPic(ses.getRoleid()) > 0) {
                    frUserInfo.setHasupdate(HDLogic.showActivityPic(ses.getRoleid()));
                }
                frUserInfo.setModeid(playerAtt.getModeid());
                frUserInfo.setArm_id(playerAtt.getArm_id());
                final ArrayList<UserSkill> skill_list = (ArrayList<UserSkill>)SkillLogic.getRoleSkill(playerAtt.getRoleid(), 0, 5);
                for (final UserSkill uskill : skill_list) {
                    if (frUserInfo.getSkill_1() == 0) {
                        frUserInfo.setSkill_1(uskill.getSkillid());
                    }
                    else if (frUserInfo.getSkill_2() == 0) {
                        frUserInfo.setSkill_2(uskill.getSkillid());
                    }
                    else if (frUserInfo.getSkill_3() == 0) {
                        frUserInfo.setSkill_3(uskill.getSkillid());
                    }
                    else {
                        if (frUserInfo.getSkill_4() != 0) {
                            continue;
                        }
                        frUserInfo.setSkill_4(uskill.getSkillid());
                    }
                }
                fiiP.fRInfos.add(frUserInfo);
                indexID = 5;
                ArrayList<Integer> cortegeid = null;
                Hashtable corteges = null;
                if (fight.getCortegeid_base() != null) {
                    if (fight.getCortegeid_base().size() > fight.getCortegeID().size()) {
                        cortegeid = (ArrayList<Integer>)fight.getCortegeid_base();
                    }
                    else {
                        cortegeid = (ArrayList<Integer>)fight.getCortegeID();
                    }
                }
                else {
                    cortegeid = (ArrayList<Integer>)fight.getCortegeID();
                }
                if (fight.getCorteges_base() != null) {
                    if (fight.getCorteges_base().size() > fight.getCorteges().size()) {
                        corteges = fight.getCorteges_base();
                    }
                    else {
                        corteges = fight.getCorteges();
                    }
                }
                else {
                    corteges = fight.getCorteges();
                }
                for (int ci = 0; ci < cortegeid.size(); ++ci) {
                    final int id = cortegeid.get(ci);
                    final FightAtt cFAtt = (FightAtt) corteges.get(id);
                    final FightRoleInfo frInfo2 = new FightRoleInfo();
                    frInfo2.setIndexID(indexID);
                    cFAtt.setIndexID(indexID);
                    frInfo2.setId(cFAtt.getRoleid());
                    frInfo2.setRoletype(cFAtt.getRoletype());
                    frInfo2.setName(cFAtt.getName());
                    frInfo2.setMaxHp(cFAtt.getMaxHp());
                    frInfo2.setMaxMp(cFAtt.getMaxMp());
                    frInfo2.setHp(cFAtt.getHp());
                    frInfo2.setMp(cFAtt.getMp());
                    frInfo2.setSex(cFAtt.getSex());
                    frInfo2.setWood(cFAtt.getWood());
                    frInfo2.setLvl(cFAtt.getLvl());
                    frInfo2.setRole_id(cFAtt.getRoleid());
                    frInfo2.setObj_type(2);
                    frInfo2.setArm_id(0);
                    frInfo2.setHeader(cFAtt.getHeader());
                    state2 = 0;
                    if (cFAtt.isAlive() && !cFAtt.isFlee()) {
                        if (cFAtt.isSmcgLock()) {
                            state2 |= 0x1;
                        }
                        if (cFAtt.isLock()) {
                            state2 |= 0x2;
                        }
                        if (cFAtt.isUseSkill7()) {
                            state2 |= 0x4;
                        }
                        if (cFAtt.isLuan()) {
                            state2 |= 0x8;
                        }
                        if (cFAtt.isWgjd()) {
                            state2 |= 0x10;
                        }
                        if (cFAtt.isLbwb()) {
                            state2 |= 0x20;
                        }
                        if (cFAtt.isAdccskill()) {
                            state2 |= 0x40;
                        }
                        if (cFAtt.isGrjtskill()) {
                            state2 |= 0x80;
                        }
                        if (cFAtt.isHtmd_main_subject()) {
                            state2 |= 0x4;
                        }
                    }
                    frInfo2.setState(state2);
                    frInfo2.setModeid(cFAtt.getResourceid());
                    ArrayList<UserSkill> cortegeSkillList = (ArrayList<UserSkill>)SkillLogic.getCortegeAllSkill(cFAtt.getRoleid());
                    boolean helpmissionnpc = true;
                    if (CortegeLogic.getMyCortege(ses.getRoleid(), cFAtt.getRoleid()) != null) {
                        helpmissionnpc = false;
                    }
                    if (cFAtt.getSort() == 5 || (fight.isFirstMissionNpcFight && helpmissionnpc)) {
                        cortegeSkillList = new ArrayList<UserSkill>();
                    }
                    for (final UserSkill uskill2 : cortegeSkillList) {
                        if (frInfo2.getSkill_1() == 0) {
                            frInfo2.setSkill_1(uskill2.getSkillid());
                        }
                        else if (frInfo2.getSkill_2() == 0) {
                            frInfo2.setSkill_2(uskill2.getSkillid());
                        }
                        else if (frInfo2.getSkill_3() == 0) {
                            frInfo2.setSkill_3(uskill2.getSkillid());
                        }
                        else {
                            if (frInfo2.getSkill_4() != 0) {
                                continue;
                            }
                            frInfo2.setSkill_4(uskill2.getSkillid());
                        }
                    }
                    if (indexID < 10) {
                        fiiP.fRInfos.add(frInfo2);
                    }
                    ++indexID;
                }
            }
            else {
                is_pk = true;
                SiteLogic.updateSiteUserXyState(ses.getRoleid(), User.getX(ses.getSid()), User.getY(ses.getSid()), 4);
                final int myside = 0;
                final Hashtable players = fight.getPlayers();
                final Enumeration e = players.elements();
                while (e.hasMoreElements()) {
                    final FightAtt playerAtt = (FightAtt) e.nextElement();
                    final FightRoleInfo frUserInfo2 = new FightRoleInfo();
                    if (playerAtt.getObjectSide() != myside) {
                        playerAtt.setIndexID(indexID);
                        ++indexID;
                    }
                    else {
                        playerAtt.setIndexID(indexID2);
                        ++indexID2;
                    }
                    frUserInfo2.setId(playerAtt.getRoleid());
                    frUserInfo2.setRoletype(playerAtt.getRoletype());
                    frUserInfo2.setName(playerAtt.getName());
                    frUserInfo2.setMaxHp(playerAtt.getMaxHp());
                    frUserInfo2.setMaxMp(playerAtt.getMaxMp());
                    frUserInfo2.setHp(playerAtt.getHp());
                    frUserInfo2.setMp(playerAtt.getMp());
                    frUserInfo2.setSex(playerAtt.getSex());
                    frUserInfo2.setWood(playerAtt.getWood());
                    frUserInfo2.setLvl(playerAtt.getLvl());
                    frUserInfo2.setRole_id(playerAtt.getRoleid());
                    frUserInfo2.setObj_type(1);
                    frUserInfo2.setIndexID(playerAtt.getIndexID());
                    frUserInfo2.setHeader(playerAtt.getHeader());
                    int state = 0;
                    if (playerAtt.isAlive() && !playerAtt.isFlee()) {
                        if (playerAtt.isSmcgLock()) {
                            state |= 0x1;
                        }
                        if (playerAtt.isLock()) {
                            state |= 0x2;
                        }
                        if (playerAtt.isUseSkill7()) {
                            state |= 0x4;
                        }
                        if (playerAtt.isLuan()) {
                            state |= 0x8;
                        }
                        if (playerAtt.isWgjd()) {
                            state |= 0x10;
                        }
                        if (playerAtt.isLbwb()) {
                            state |= 0x20;
                        }
                        if (playerAtt.isAdccskill()) {
                            state |= 0x40;
                        }
                        if (playerAtt.isGrjtskill()) {
                            state |= 0x80;
                        }
                        if (playerAtt.isHtmd_main_subject()) {
                            state |= 0x4;
                        }
                    }
                    frUserInfo2.setState(state);
                    if (playerAtt.getHasupdate() == 1) {
                        frUserInfo2.setHasupdate(1);
                    }
                    frUserInfo2.setModeid(playerAtt.getModeid());
                    frUserInfo2.setArm_id(playerAtt.getArm_id());
                    final ArrayList<UserSkill> skill_list2 = (ArrayList<UserSkill>)SkillLogic.getRoleSkill(playerAtt.getRoleid(), 0, 5);
                    for (final UserSkill uskill3 : skill_list2) {
                        if (frUserInfo2.getSkill_1() == 0) {
                            frUserInfo2.setSkill_1(uskill3.getSkillid());
                        }
                        else if (frUserInfo2.getSkill_2() == 0) {
                            frUserInfo2.setSkill_2(uskill3.getSkillid());
                        }
                        else if (frUserInfo2.getSkill_3() == 0) {
                            frUserInfo2.setSkill_3(uskill3.getSkillid());
                        }
                        else {
                            if (frUserInfo2.getSkill_4() != 0) {
                                continue;
                            }
                            frUserInfo2.setSkill_4(uskill3.getSkillid());
                        }
                    }
                    fiiP.fRInfos.add(frUserInfo2);
                }
                ArrayList<Integer> cortegeid2 = null;
                Hashtable corteges2 = null;
                if (fight.getCortegeid_base() != null) {
                    if (fight.getCortegeid_base().size() > fight.getCortegeID().size()) {
                        cortegeid2 = (ArrayList<Integer>)fight.getCortegeid_base();
                    }
                    else {
                        cortegeid2 = (ArrayList<Integer>)fight.getCortegeID();
                    }
                }
                else {
                    cortegeid2 = (ArrayList<Integer>)fight.getCortegeID();
                }
                if (fight.getCorteges_base() != null) {
                    if (fight.getCorteges_base().size() > fight.getCorteges().size()) {
                        corteges2 = fight.getCorteges_base();
                    }
                    else {
                        corteges2 = fight.getCorteges();
                    }
                }
                else {
                    corteges2 = fight.getCorteges();
                }
                for (int j = 0; j < cortegeid2.size(); ++j) {
                    final int id2 = cortegeid2.get(j);
                    final FightAtt cFAtt2 = (FightAtt) corteges2.get(id2);
                    final FightRoleInfo frInfo3 = new FightRoleInfo();
                    if (cFAtt2.getObjectSide() != myside) {
                        cFAtt2.setIndexID(indexID);
                        ++indexID;
                    }
                    else {
                        cFAtt2.setIndexID(indexID2);
                        ++indexID2;
                    }
                    frInfo3.setIndexID(indexID);
                    frInfo3.setId(cFAtt2.getRoleid());
                    frInfo3.setRoletype(cFAtt2.getRoletype());
                    frInfo3.setName(cFAtt2.getName());
                    frInfo3.setMaxHp(cFAtt2.getMaxHp());
                    frInfo3.setMaxMp(cFAtt2.getMaxMp());
                    frInfo3.setHp(cFAtt2.getHp());
                    frInfo3.setMp(cFAtt2.getMp());
                    frInfo3.setSex(cFAtt2.getSex());
                    frInfo3.setLvl(cFAtt2.getLvl());
                    frInfo3.setRole_id(cFAtt2.getRoleid());
                    frInfo3.setObj_type(2);
                    frInfo3.setHeader(cFAtt2.getHeader());
                    frInfo3.setIndexID(cFAtt2.getIndexID());
                    frInfo3.setWood(cFAtt2.getWood());
                    int state3 = 0;
                    if (cFAtt2.isAlive() && !cFAtt2.isFlee()) {
                        if (cFAtt2.isSmcgLock()) {
                            state3 |= 0x1;
                        }
                        if (cFAtt2.isLock()) {
                            state3 |= 0x2;
                        }
                        if (cFAtt2.isUseSkill7()) {
                            state3 |= 0x4;
                        }
                        if (cFAtt2.isLuan()) {
                            state3 |= 0x8;
                        }
                        if (cFAtt2.isWgjd()) {
                            state3 |= 0x10;
                        }
                        if (cFAtt2.isLbwb()) {
                            state3 |= 0x20;
                        }
                        if (cFAtt2.isAdccskill()) {
                            state3 |= 0x40;
                        }
                        if (cFAtt2.isGrjtskill()) {
                            state3 |= 0x80;
                        }
                        if (cFAtt2.isHtmd_main_subject()) {
                            state3 |= 0x4;
                        }
                    }
                    frInfo3.setState(state3);
                    frInfo3.setModeid(cFAtt2.getResourceid());
                    frInfo3.setArm_id(0);
                    ArrayList<UserSkill> cortegeSkillList2 = (ArrayList<UserSkill>)SkillLogic.getCortegeAllSkill(cFAtt2.getRoleid());
                    if (cFAtt2.getSort() == 5) {
                        cortegeSkillList2 = new ArrayList<UserSkill>();
                    }
                    for (final UserSkill uskill4 : cortegeSkillList2) {
                        if (frInfo3.getSkill_1() == 0) {
                            frInfo3.setSkill_1(uskill4.getSkillid());
                        }
                        else if (frInfo3.getSkill_2() == 0) {
                            frInfo3.setSkill_2(uskill4.getSkillid());
                        }
                        else if (frInfo3.getSkill_3() == 0) {
                            frInfo3.setSkill_3(uskill4.getSkillid());
                        }
                        else {
                            if (frInfo3.getSkill_4() != 0) {
                                continue;
                            }
                            frInfo3.setSkill_4(uskill4.getSkillid());
                        }
                    }
                    if (frInfo3.getIndexID() < 10) {
                        fiiP.fRInfos.add(frInfo3);
                    }
                }
            }
            for (final FightRoleInfo ri : fiiP.fRInfos) {
                boolean ff = false;
                if ((fight_mode == 0 || fight_mode == 1 || fight_mode == 10) && ri.getObj_type() == 0) {
                    ff = true;
                }
                if (!ff) {
                    for (int k = 0; k < fight.getCortegeID().size(); ++k) {
                        if (ri.getRole_id() == fight.getCortegeID().get(k)) {
                            ff = true;
                            break;
                        }
                    }
                }
                if (!ff) {
                    final Hashtable players2 = fight.getPlayers();
                    final Enumeration e2 = players2.elements();
                    while (e2.hasMoreElements()) {
                        final FightAtt playerAtt2 = (FightAtt) e2.nextElement();
                        if (ri.getRole_id() == playerAtt2.getRoleid()) {
                            ff = true;
                            break;
                        }
                    }
                }
                if (ff) {
                    final int s_i = fight.getQueuePos(ri.getObj_type(), ri.getRole_id());
                    ri.setSpeed(s_i);
                }
            }
            final Hashtable cortege = fight.getCorteges();
            fight.setCortegeid_base(fight.getCortegeID());
            fight.setCorteges_base(cortege);
            if (fight.getPlayerSide(ses.getRoleid()) != 0) {
                fiiP.need_ch_ID = true;
            }
            if (fight.getHaschange() == 1) {
                havechange = true;
            }
            ses.setFight_time(System.currentTimeMillis());
            rps.bufHT.put(500, fiiP);
            if (fight.getChoose_mode() > 0) {
                final Fight_Choose_MenuMode_Pack cpack = new Fight_Choose_MenuMode_Pack();
                if (req.getCln_ver() != null && Integer.valueOf(req.getCln_ver()) >= 210) {
                    cpack.newpack = true;
                    cpack.setChoose_mode_0(fight.getChoose_mode());
                }
                else {
                    cpack.setType(fight.getChoose_mode());
                }
                rps.bufHT.put(501, cpack);
            }
            if (havechange) {
                send_fight_Round_Act(req, rps, ses, site, fight);
            }
            sendFightShouyaohuCount(rps, ses);
            final int version = (req.getCln_ver() == null) ? 0 : Integer.parseInt(req.getCln_ver());
            if (version >= 200) {
                sendFightGoodsList(rps, ses);
                sendFightCanChangeCortegeList(rps, ses);
            }
            final int fightvideo_is_opne = FightVideoTapeLogic.SELECT_FightVideo_IS_Opne(ses.getRoleid());
            if (fightvideo_is_opne == 1 && is_pk) {
                final FightIsRecord_Pack fipack = new FightIsRecord_Pack();
                fipack.setFight_record_state(1);
                rps.bufHT.put(535, fipack);
            }
            else {
                final FightIsRecord_Pack fipack = new FightIsRecord_Pack();
                fipack.setFight_record_state(0);
                rps.bufHT.put(535, fipack);
            }
            int horse_1 = 0;
            int horse_2 = 0;
            final HorseBean playerHorse = HorseLogic.getMyRideHorse(ses.getRoleid());
            if (playerHorse != null && playerHorse.getHorse_type() < 10) {
                horse_1 = playerHorse.getHorse_type();
            }
            if (fight_mode != 0 && fight_mode != 1 && fight_mode != 10) {
                final Hashtable players3 = fight.getPlayers();
                final Enumeration e3 = players3.elements();
                while (e3.hasMoreElements()) {
                    final FightAtt playerAtt3 = (FightAtt) e3.nextElement();
                    if (playerAtt3.getRoleid() != ses.getRoleid()) {
                        final HorseBean atkHorse = HorseLogic.getMyRideHorse(playerAtt3.getRoleid());
                        if (atkHorse != null && atkHorse.getHorse_type() < 10) {
                            horse_2 = atkHorse.getHorse_type();
                            playerAtt3.setHorse(horse_2);
                            break;
                        }
                        break;
                    }
                    else {
                        playerAtt3.setHorse(horse_1);
                    }
                }
            }
            if (horse_1 + horse_2 > 0) {
                final FightHorse_Pack fhorse_pack = new FightHorse_Pack();
                fhorse_pack.setHorse_1(horse_1);
                fhorse_pack.setHorse_2(horse_2);
                rps.bufHT.put(502, fhorse_pack);
            }
        }
        catch (Exception e4) {
            e4.printStackTrace();
            setUserFightstate(ses);
            RequestProcess.sendMsgBox200(rps, "系统忙,请稍后再试.");
            FightSessionManager.clearPlayerKey(ses.getRoleid());
        }
    }
    
    public static void send_fight_changRole(final SanguoRequest req, final SanguoResponse rps, final Session ses, final SiteBean site, final FightBase fight, final FightBoutLogs logs) {
        try {
            final int fight_mode = fight.getFightMode();
            boolean canbase = false;
            int indexID = 0;
            int indexID2 = 4;
            final FightChaneRole_Pack fiiP = new FightChaneRole_Pack();
            if (fight_mode == 0 || fight_mode == 1 || fight_mode == 10) {
                int i = 0;
                final ArrayList<FightAtt> npcs = (ArrayList<FightAtt>)fight.getNpcs();
                for (final FightAtt npcFBean : npcs) {
                    final FightRoleInfo frInfo = new FightRoleInfo();
                    frInfo.setIndexID(indexID);
                    npcFBean.setIndexID(indexID);
                    frInfo.setId(npcFBean.getRoleid());
                    frInfo.setRoletype(npcFBean.getRoletype());
                    frInfo.setName(npcFBean.getName());
                    frInfo.setMaxHp(npcFBean.getMaxHp());
                    frInfo.setMaxMp(npcFBean.getMaxMp());
                    frInfo.setHp(npcFBean.getHp());
                    frInfo.setMp(npcFBean.getMp());
                    frInfo.setSex(npcFBean.getSex());
                    frInfo.setWood(npcFBean.getWood());
                    frInfo.setLvl(npcFBean.getLvl());
                    frInfo.setRole_id(i);
                    frInfo.setObj_type(0);
                    int state = 0;
                    if (npcFBean.isAlive() && !npcFBean.isFlee()) {
                        if (npcFBean.isSmcgLock()) {
                            state |= 0x1;
                        }
                        if (npcFBean.isLock()) {
                            state |= 0x2;
                        }
                        if (npcFBean.isUseSkill7()) {
                            state |= 0x4;
                        }
                        if (npcFBean.isLuan()) {
                            state |= 0x8;
                        }
                        if (npcFBean.isWgjd()) {
                            state |= 0x10;
                        }
                        if (npcFBean.isLbwb()) {
                            state |= 0x20;
                        }
                        if (npcFBean.isAdccskill()) {
                            state |= 0x40;
                        }
                        if (npcFBean.isGrjtskill()) {
                            state |= 0x80;
                        }
                        if (npcFBean.isHtmd_main_subject()) {
                            state |= 0x4;
                        }
                    }
                    frInfo.setState(state);
                    frInfo.setModeid(npcFBean.getResourceid());
                    frInfo.setArm_id(0);
                    if (indexID < 4) {
                        fiiP.fRInfos.add(frInfo);
                    }
                    ++indexID;
                    ++i;
                }
                indexID = 4;
                final FightRoleInfo frUserInfo = new FightRoleInfo();
                frUserInfo.setIndexID(indexID);
                final FightAtt playerAtt = fight.getPlayer(ses.getRoleid());
                playerAtt.setIndexID(indexID);
                frUserInfo.setId(playerAtt.getRoleid());
                frUserInfo.setRoletype(playerAtt.getRoletype());
                frUserInfo.setName(playerAtt.getName());
                frUserInfo.setMaxHp(playerAtt.getMaxHp());
                frUserInfo.setMaxMp(playerAtt.getMaxMp());
                frUserInfo.setHp(playerAtt.getHp());
                frUserInfo.setMp(playerAtt.getMp());
                frUserInfo.setSex(playerAtt.getSex());
                frUserInfo.setLvl(playerAtt.getLvl());
                frUserInfo.setWood(playerAtt.getWood());
                frUserInfo.setRole_id(playerAtt.getRoleid());
                frUserInfo.setObj_type(1);
                frUserInfo.setHeader(playerAtt.getHeader());
                int state2 = 0;
                if (playerAtt.isAlive() && !playerAtt.isFlee()) {
                    if (playerAtt.isSmcgLock()) {
                        state2 |= 0x1;
                    }
                    if (playerAtt.isLock()) {
                        state2 |= 0x2;
                    }
                    if (playerAtt.isUseSkill7()) {
                        state2 |= 0x4;
                    }
                    if (playerAtt.isLuan()) {
                        state2 |= 0x8;
                    }
                    if (playerAtt.isWgjd()) {
                        state2 |= 0x10;
                    }
                    if (playerAtt.isLbwb()) {
                        state2 |= 0x20;
                    }
                    if (playerAtt.isAdccskill()) {
                        state2 |= 0x40;
                    }
                    if (playerAtt.isGrjtskill()) {
                        state2 |= 0x80;
                    }
                    if (playerAtt.isHtmd_main_subject()) {
                        state2 |= 0x4;
                    }
                }
                frUserInfo.setState(state2);
                if (playerAtt.getHasupdate() == 1) {
                    frUserInfo.setHasupdate(1);
                }
                frUserInfo.setModeid(playerAtt.getModeid());
                frUserInfo.setArm_id(playerAtt.getArm_id());
                final ArrayList<UserSkill> skill_list = (ArrayList<UserSkill>)SkillLogic.getRoleSkill(playerAtt.getRoleid(), 0, 5);
                for (final UserSkill uskill : skill_list) {
                    if (frUserInfo.getSkill_1() == 0) {
                        frUserInfo.setSkill_1(uskill.getSkillid());
                    }
                    else if (frUserInfo.getSkill_2() == 0) {
                        frUserInfo.setSkill_2(uskill.getSkillid());
                    }
                    else if (frUserInfo.getSkill_3() == 0) {
                        frUserInfo.setSkill_3(uskill.getSkillid());
                    }
                    else {
                        if (frUserInfo.getSkill_4() != 0) {
                            continue;
                        }
                        frUserInfo.setSkill_4(uskill.getSkillid());
                    }
                }
                fiiP.fRInfos.add(frUserInfo);
                boolean callCortege = false;
                if (logs != null) {
                    List<BoutLogs> logsContent = (List<BoutLogs>) logs.getContent(); 
                    for (final BoutLogs log : logsContent) {
                        if (log.getAct_type() == 7) {
                            callCortege = true;
                            canbase = true;
                            break;
                        }
                    }
                }
                final Hashtable corteges = fight.getCorteges();
                final Hashtable change_corteges = fight.getChange_corteges();
                final Hashtable newcorteges = fight.getChange_oldcids();
                final Hashtable corteges_base = new Hashtable(corteges);
                if (newcorteges != null && newcorteges.size() > 0) {
                    final Enumeration e = newcorteges.elements();
                    while (e.hasMoreElements()) {
                        final int newid = (int) e.nextElement();
                        if (newid != 0) {
                            FightAtt changeCFFatt = null;
                            if (corteges_base != null && corteges_base.size() > 0) {
                                changeCFFatt = (FightAtt) corteges_base.get(newid);
                            }
                            if (changeCFFatt != null) {
                                continue;
                            }
                            final FightAtt changeDeath = (FightAtt) change_corteges.get(newid);
                            if (changeDeath == null) {
                                continue;
                            }
                            corteges_base.put(changeDeath.getRoleid(), changeDeath);
                            canbase = true;
                        }
                    }
                }
                final Enumeration e = corteges_base.elements();
                while (e.hasMoreElements()) {
                    final FightAtt cFAtt = (FightAtt) e.nextElement();
                    final FightRoleInfo frInfo2 = new FightRoleInfo();
                    frInfo2.setIndexID(cFAtt.getIndexID());
                    frInfo2.setId(cFAtt.getRoleid());
                    frInfo2.setRoletype(cFAtt.getRoletype());
                    frInfo2.setHp(cFAtt.getHp());
                    frInfo2.setMp(cFAtt.getMp());
                    frInfo2.setName(cFAtt.getName());
                    frInfo2.setMaxHp(cFAtt.getMaxHp());
                    frInfo2.setMaxMp(cFAtt.getMaxMp());
                    frInfo2.setSex(cFAtt.getSex());
                    frInfo2.setWood(cFAtt.getWood());
                    frInfo2.setLvl(cFAtt.getLvl());
                    frInfo2.setRole_id(cFAtt.getRoleid());
                    frInfo2.setObj_type(2);
                    frInfo2.setHeader(cFAtt.getHeader());
                    state2 = 0;
                    if (cFAtt.isAlive() && !cFAtt.isFlee()) {
                        if (cFAtt.isSmcgLock()) {
                            state2 |= 0x1;
                        }
                        if (cFAtt.isLock()) {
                            state2 |= 0x2;
                        }
                        if (cFAtt.isUseSkill7()) {
                            state2 |= 0x4;
                        }
                        if (cFAtt.isLuan()) {
                            state2 |= 0x8;
                        }
                        if (cFAtt.isWgjd()) {
                            state2 |= 0x10;
                        }
                        if (cFAtt.isLbwb()) {
                            state2 |= 0x20;
                        }
                        if (cFAtt.isAdccskill()) {
                            state2 |= 0x40;
                        }
                        if (cFAtt.isGrjtskill()) {
                            state2 |= 0x80;
                        }
                        if (cFAtt.isHtmd_main_subject()) {
                            state2 |= 0x4;
                        }
                    }
                    frInfo2.setState(state2);
                    frInfo2.setModeid(cFAtt.getResourceid());
                    frInfo2.setArm_id(0);
                    ArrayList<UserSkill> cortegeSkillList = (ArrayList<UserSkill>)SkillLogic.getCortegeAllSkill(cFAtt.getRoleid());
                    boolean helpmissionnpc = true;
                    if (CortegeLogic.getMyCortege(ses.getRoleid(), cFAtt.getRoleid()) != null) {
                        helpmissionnpc = false;
                    }
                    if (cFAtt.getSort() == 5 || (fight.isFirstMissionNpcFight && helpmissionnpc)) {
                        cortegeSkillList = new ArrayList<UserSkill>();
                    }
                    for (final UserSkill uskill2 : cortegeSkillList) {
                        if (frInfo2.getSkill_1() == 0) {
                            frInfo2.setSkill_1(uskill2.getSkillid());
                        }
                        else if (frInfo2.getSkill_2() == 0) {
                            frInfo2.setSkill_2(uskill2.getSkillid());
                        }
                        else if (frInfo2.getSkill_3() == 0) {
                            frInfo2.setSkill_3(uskill2.getSkillid());
                        }
                        else {
                            if (frInfo2.getSkill_4() != 0) {
                                continue;
                            }
                            frInfo2.setSkill_4(uskill2.getSkillid());
                        }
                    }
                    if (indexID < 10) {
                        fiiP.fRInfos.add(frInfo2);
                    }
                    ++indexID;
                }
            }
            else {
                final int myside = 0;
                final Hashtable players = fight.getPlayers();
                final Enumeration e2 = players.elements();
                while (e2.hasMoreElements()) {
                    final FightAtt playerAtt = (FightAtt) e2.nextElement();
                    final FightRoleInfo frUserInfo2 = new FightRoleInfo();
                    if (playerAtt.getObjectSide() != myside) {
                        playerAtt.setIndexID(indexID);
                        ++indexID;
                    }
                    else {
                        playerAtt.setIndexID(indexID2);
                        ++indexID2;
                    }
                    frUserInfo2.setId(playerAtt.getRoleid());
                    frUserInfo2.setRoletype(playerAtt.getRoletype());
                    frUserInfo2.setHp(playerAtt.getHp());
                    frUserInfo2.setMp(playerAtt.getMp());
                    frUserInfo2.setName(playerAtt.getName());
                    frUserInfo2.setMaxHp(playerAtt.getMaxHp());
                    frUserInfo2.setMaxMp(playerAtt.getMaxMp());
                    frUserInfo2.setSex(playerAtt.getSex());
                    frUserInfo2.setLvl(playerAtt.getLvl());
                    frUserInfo2.setWood(playerAtt.getWood());
                    frUserInfo2.setRole_id(playerAtt.getRoleid());
                    frUserInfo2.setObj_type(1);
                    frUserInfo2.setHeader(playerAtt.getHeader());
                    frUserInfo2.setIndexID(playerAtt.getIndexID());
                    int state = 0;
                    if (playerAtt.isAlive() && !playerAtt.isFlee()) {
                        if (playerAtt.isSmcgLock()) {
                            state |= 0x1;
                        }
                        if (playerAtt.isLock()) {
                            state |= 0x2;
                        }
                        if (playerAtt.isUseSkill7()) {
                            state |= 0x4;
                        }
                        if (playerAtt.isLuan()) {
                            state |= 0x8;
                        }
                        if (playerAtt.isWgjd()) {
                            state |= 0x10;
                        }
                        if (playerAtt.isLbwb()) {
                            state |= 0x20;
                        }
                        if (playerAtt.isAdccskill()) {
                            state |= 0x40;
                        }
                        if (playerAtt.isGrjtskill()) {
                            state |= 0x80;
                        }
                        if (playerAtt.isHtmd_main_subject()) {
                            state |= 0x4;
                        }
                    }
                    frUserInfo2.setState(state);
                    if (playerAtt.getHasupdate() == 1) {
                        frUserInfo2.setHasupdate(1);
                    }
                    frUserInfo2.setModeid(playerAtt.getModeid());
                    frUserInfo2.setArm_id(playerAtt.getArm_id());
                    final ArrayList<UserSkill> skill_list2 = (ArrayList<UserSkill>)SkillLogic.getRoleSkill(playerAtt.getRoleid(), 0, 5);
                    for (final UserSkill uskill3 : skill_list2) {
                        if (frUserInfo2.getSkill_1() == 0) {
                            frUserInfo2.setSkill_1(uskill3.getSkillid());
                        }
                        else if (frUserInfo2.getSkill_2() == 0) {
                            frUserInfo2.setSkill_2(uskill3.getSkillid());
                        }
                        else if (frUserInfo2.getSkill_3() == 0) {
                            frUserInfo2.setSkill_3(uskill3.getSkillid());
                        }
                        else {
                            if (frUserInfo2.getSkill_4() != 0) {
                                continue;
                            }
                            frUserInfo2.setSkill_4(uskill3.getSkillid());
                        }
                    }
                    fiiP.fRInfos.add(frUserInfo2);
                }
                int state3 = 0;
                boolean callCortege2 = false;
                if (logs != null) {
                	 List<BoutLogs> logsContent = (List<BoutLogs>) logs.getContent(); 
                	    for (final BoutLogs log2 : logsContent) {
                	        if (log2.getAct_type() == 7) {
                	            callCortege2 = true;
                	            canbase = true;
                	            break;
                	        }
                	    }
                }
                final Hashtable corteges2 = fight.getCorteges();
                final Hashtable change_corteges2 = fight.getChange_corteges();
                final Hashtable newcorteges2 = fight.getChange_oldcids();
                final Hashtable corteges_base2 = new Hashtable(corteges2);
                if (newcorteges2 != null && newcorteges2.size() > 0) {
                    final Enumeration e3 = newcorteges2.elements();
                    while (e3.hasMoreElements()) {
                        final int newid2 = (int) e3.nextElement();
                        if (newid2 != 0) {
                            FightAtt changeCFFatt2 = null;
                            if (corteges_base2 != null && corteges_base2.size() > 0) {
                                changeCFFatt2 = (FightAtt) corteges_base2.get(newid2);
                            }
                            if (changeCFFatt2 != null) {
                                continue;
                            }
                            final FightAtt changeDeath2 = (FightAtt) change_corteges2.get(newid2);
                            if (changeDeath2 == null) {
                                continue;
                            }
                            corteges_base2.put(changeDeath2.getRoleid(), changeDeath2);
                            canbase = true;
                        }
                    }
                }
                final Enumeration e3 = corteges_base2.elements();
                while (e3.hasMoreElements()) {
                    final FightAtt cFAtt2 = (FightAtt) e3.nextElement();
                    final FightRoleInfo frInfo3 = new FightRoleInfo();
                    frInfo3.setIndexID(cFAtt2.getIndexID());
                    frInfo3.setId(cFAtt2.getRoleid());
                    frInfo3.setRoletype(cFAtt2.getRoletype());
                    frInfo3.setHp(cFAtt2.getHp());
                    frInfo3.setMp(cFAtt2.getMp());
                    frInfo3.setName(cFAtt2.getName());
                    frInfo3.setMaxHp(cFAtt2.getMaxHp());
                    frInfo3.setMaxMp(cFAtt2.getMaxMp());
                    frInfo3.setSex(cFAtt2.getSex());
                    frInfo3.setWood(cFAtt2.getWood());
                    frInfo3.setLvl(cFAtt2.getLvl());
                    frInfo3.setRole_id(cFAtt2.getRoleid());
                    frInfo3.setObj_type(2);
                    frInfo3.setHeader(cFAtt2.getHeader());
                    state3 = 0;
                    if (cFAtt2.isAlive() && !cFAtt2.isFlee()) {
                        if (cFAtt2.isSmcgLock()) {
                            state3 |= 0x1;
                        }
                        if (cFAtt2.isLock()) {
                            state3 |= 0x2;
                        }
                        if (cFAtt2.isUseSkill7()) {
                            state3 |= 0x4;
                        }
                        if (cFAtt2.isLuan()) {
                            state3 |= 0x8;
                        }
                        if (cFAtt2.isWgjd()) {
                            state3 |= 0x10;
                        }
                        if (cFAtt2.isLbwb()) {
                            state3 |= 0x20;
                        }
                        if (cFAtt2.isAdccskill()) {
                            state3 |= 0x40;
                        }
                        if (cFAtt2.isGrjtskill()) {
                            state3 |= 0x80;
                        }
                        if (cFAtt2.isHtmd_main_subject()) {
                            state3 |= 0x4;
                        }
                    }
                    frInfo3.setState(state3);
                    frInfo3.setModeid(cFAtt2.getResourceid());
                    frInfo3.setArm_id(0);
                    ArrayList<UserSkill> cortegeSkillList2 = (ArrayList<UserSkill>)SkillLogic.getCortegeAllSkill(cFAtt2.getRoleid());
                    boolean helpmissionnpc2 = true;
                    if (CortegeLogic.getMyCortege(ses.getRoleid(), cFAtt2.getRoleid()) != null) {
                        helpmissionnpc2 = false;
                    }
                    if (cFAtt2.getSort() == 5 || (fight.isFirstMissionNpcFight && helpmissionnpc2)) {
                        cortegeSkillList2 = new ArrayList<UserSkill>();
                    }
                    for (final UserSkill uskill4 : cortegeSkillList2) {
                        if (frInfo3.getSkill_1() == 0) {
                            frInfo3.setSkill_1(uskill4.getSkillid());
                        }
                        else if (frInfo3.getSkill_2() == 0) {
                            frInfo3.setSkill_2(uskill4.getSkillid());
                        }
                        else if (frInfo3.getSkill_3() == 0) {
                            frInfo3.setSkill_3(uskill4.getSkillid());
                        }
                        else {
                            if (frInfo3.getSkill_4() != 0) {
                                continue;
                            }
                            frInfo3.setSkill_4(uskill4.getSkillid());
                        }
                    }
                    if (indexID < 10) {
                        fiiP.fRInfos.add(frInfo3);
                    }
                    ++indexID;
                }
            }
            for (final FightRoleInfo ri : fiiP.fRInfos) {
                final int s_i = fight.getQueuePos(ri.getObj_type(), ri.getRole_id());
                ri.setSpeed(s_i);
                switch (s_i) {
                    default: {
                        continue;
                    }
                    case 1: {
                        ri.setSpeedStr("一");
                        continue;
                    }
                    case 2: {
                        ri.setSpeedStr("二");
                        continue;
                    }
                    case 3: {
                        ri.setSpeedStr("三");
                        continue;
                    }
                    case 4: {
                        ri.setSpeedStr("四");
                        continue;
                    }
                    case 5: {
                        ri.setSpeedStr("五");
                        continue;
                    }
                    case 6: {
                        ri.setSpeedStr("六");
                        continue;
                    }
                    case 7: {
                        ri.setSpeedStr("七");
                        continue;
                    }
                    case 8: {
                        ri.setSpeedStr("八");
                        continue;
                    }
                    case 9: {
                        ri.setSpeedStr("九");
                        continue;
                    }
                    case 10: {
                        ri.setSpeedStr("十");
                        continue;
                    }
                }
            }
            if (fight.getPlayerSide(ses.getRoleid()) != 0) {
                fiiP.need_ch_ID = true;
            }
            if (canbase) {
                fight.setCortegeid_base(fight.getCortegeID());
                fight.setCorteges_base(fight.getCorteges());
            }
            rps.bufHT.put(520, fiiP);
        }
        catch (Exception e4) {
            e4.printStackTrace();
            RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
        }
    }
    
    private static ArrayList<String> getFightLogs(final String sid, final FightBoutLogs logs) {
        final ArrayList<String> msgList = new ArrayList<String>();
        final Session ses = Session.getSessionBySid(sid);
        if (ses != null) {
            final ArrayList<BoutLogs> list = (ArrayList<BoutLogs>)logs.getContent();
            for (final BoutLogs bout : list) {
                if (bout.getAct_type() == 31) {
                    String temp = null;
                    if (bout.getType() == 1) {
                        temp = bout.getContent();
                        if (bout.getAttObjectType() == 1 && bout.getAttId() == ses.getRoleid()) {
                            temp = temp.replaceAll("attobject", "您");
                        }
                        else if (bout.getAttObjectType() == 2) {
                            if (bout.getAttMasterId() == ses.getRoleid()) {
                                temp = temp.replaceAll("attobject", "您(仙宠)" + bout.getAttName());
                            }
                            else {
                                temp = temp.replaceAll("attobject", String.valueOf(bout.getAttMasterName()) + "(仙宠)" + bout.getAttName());
                            }
                        }
                        else {
                            try {
                                temp = temp.replaceAll("attobject", bout.getAttName());
                            }
                            catch (Exception e) {
                                temp = temp.replaceAll("attobject", "***");
                            }
                        }
                        if (bout.getRecObjectType() == 1 && bout.getRecId() == ses.getRoleid()) {
                            temp = temp.replaceAll("recobject", "您");
                        }
                        else if (bout.getRecObjectType() == 2) {
                            if (bout.getRecMasterId() == ses.getRoleid()) {
                                temp = temp.replaceAll("recobject", "您(仙宠)" + bout.getRecName());
                            }
                            else {
                                temp = temp.replaceAll("recobject", String.valueOf(bout.getRecMasterName()) + "(仙宠)" + bout.getRecName());
                            }
                        }
                        else {
                            try {
                                temp = temp.replaceAll("recobject", bout.getRecName());
                            }
                            catch (Exception e) {
                                temp = temp.replaceAll("attobject", "***");
                            }
                        }
                    }
                    else if (bout.getAttId() == ses.getRoleid()) {
                        temp = bout.getContent();
                        temp = temp.replaceAll("attobject", "您");
                    }
                    if (temp == null) {
                        continue;
                    }
                    msgList.add(temp);
                }
            }
        }
        return msgList;
    }
    
    private static ArrayList<FightRoleInfo> getFightExpLogs(final String sid, final FightBoutLogs logs, final boolean needCh) {
        final ArrayList<FightRoleInfo> expList = new ArrayList<FightRoleInfo>();
        final Session ses = Session.getSessionBySid(sid);
        if (ses != null) {
            final int roleid = ses.getRoleid();
            final ArrayList<BoutLogs> list = (ArrayList<BoutLogs>)logs.getContent();
            for (final BoutLogs bout : list) {
                if (bout.getAct_type() == 32 && (bout.getAttId() == roleid || bout.getAttMasterId() == roleid)) {
                    int index_id = bout.getAttIndexID();
                    if (needCh) {
                        if (index_id > 3) {
                            index_id -= 4;
                        }
                        else {
                            index_id += 4;
                        }
                    }
                    final FightRoleInfo info = new FightRoleInfo();
                    info.setIndexID(index_id);
                    info.setExp(bout.getAct_att());
                    info.setMor_exp(bout.getContent());
                    expList.add(info);
                }
            }
        }
        return expList;
    }
    
    public static void send_fight_Round_Act(final SanguoRequest req, final SanguoResponse rps, final Session ses, final SiteBean site, final FightBase fight) {
        try {
            boolean need_chID = false;
            boolean hasRoleChange = false;
            final FightBoutLogs logs = (FightBoutLogs)ses.getAttribute("fightlogs");
            if (fight == null || fight.isFigthboutOver()) {
                SiteLogic.updateSiteUserXyState(ses.getRoleid(), User.getX(ses.getSid()), User.getY(ses.getSid()), 0);
                FightSessionManager.clearPlayerKey(ses.getRoleid());
                final FightRoundInfo_Pack pack = new FightRoundInfo_Pack();
                if (logs != null) {
                    pack.need_ch_ID = need_chID;
                    final ArrayList<BoutLogs> list = new ArrayList<BoutLogs>();
                    if (logs != null) {
                        List<BoutLogs> logsContent = (List<BoutLogs>) logs.getContent(); 
                        for (final BoutLogs log : logsContent) {
                            if (log.getAct_type() != 7 && log.getAct_type() != 8) {
                                list.add(log);
                            }
                        }
                    }
                    if (fight != null && fight.getPlayerSide(ses.getRoleid()) == 1) {
                        pack.need_ch_ID = true;
                    }
                    else if (fight == null) {
                        final Integer nC = (Integer)ses.getAttribute("mtkFightNeedCh");
                        if (nC != null && nC == 1) {
                            pack.need_ch_ID = true;
                        }
                    }
                    pack.setList((ArrayList)list);
                    if (req.getCln_ver() != null && Integer.valueOf(req.getCln_ver()) >= 210) {
                        pack.up_state = true;
                    }
                }
                rps.bufHT.put(510, pack);
                boolean needSend100 = false;
                final FightResult_Pack frpack = new FightResult_Pack();
                if (fight != null) {
                    if (fight.getPlayerSide(ses.getRoleid()) == 1) {
                        need_chID = true;
                    }
                    int act_id = 0;
                    if (fight.getRtn_act() == 0) {
                        try {
                            act_id = fight.rolertn.get(ses.getRoleid());
                        }
                        catch (Exception e8) {
                            act_id = 0;
                        }
                    }
                    frpack.setAct_id(act_id);
                    int rtn_act = 0;
                    try {
                        rtn_act = (int)ses.getAttribute("sect");
                    }
                    catch (Exception e9) {
                        rtn_act = 0;
                    }
                    if (rtn_act != 0) {
                        frpack.setAct_id(rtn_act);
                        ses.removeAttribute("sect");
                    }
                    int withnpcrtn = 0;
                    try {
                        withnpcrtn = (int)ses.getAttribute("sendto34");
                    }
                    catch (Exception e10) {
                        withnpcrtn = 0;
                    }
                    if (withnpcrtn != 0) {
                        frpack.setAct_id(withnpcrtn);
                        ses.removeAttribute("sendto34");
                    }
                    int rtn = 0;
                    try {
                        rtn = (int)ses.getAttribute("outsect");
                    }
                    catch (Exception e11) {
                        rtn = 0;
                    }
                    if (rtn != 0) {
                        frpack.setAct_id(rtn);
                        ses.removeAttribute("outsect");
                    }
                    if (fight.getFightMode() == 0 || fight.getFightMode() == 1 || fight.getFightMode() == 10) {
                        int isWin = 1;
                        final ArrayList<FightAtt> npcs = (ArrayList<FightAtt>)fight.getNpcs();
                        for (final FightAtt npcFBean : npcs) {
                            if (npcFBean.isAlive()) {
                                isWin = 0;
                                break;
                            }
                        }
                        int teamid = 0;
                        NpcDropGoods drop = new NpcDropGoods();
                        if (isWin == 1) {
                            teamid = fight.getTeamid();
                            drop = NPCDAO.getDropGoods(teamid);
                            if (drop != null && drop.getDrop_rand() >= MTK_Logic.rd.nextInt(100) && drop.getDrop_id() != 0) {
                                Goods_Logic.userAddGoods(ses.getRoleid(), drop.getDrop_id(), 1, drop.getDrop_type());
                                final String str = GoodsDAO.getGoodsName(drop.getDrop_id());
                                frpack.setStr("获得" + str);
                            }
                        }
                        if (isWin == 0) {
                            needSend100 = true;
                        }
                        frpack.setIsWin(isWin);
                    }
                    else {
                        if (fight.getPkWiner() == ses.getRoleid()) {
                            frpack.setIsWin(1);
                            final Hashtable players = fight.getPlayers();
                            final Enumeration e = players.elements();
                            while (e.hasMoreElements()) {
                                final FightAtt playerAtt = (FightAtt) e.nextElement();
                                if (playerAtt.getRoleid() != ses.getRoleid()) {
                                    final Session ses2 = Session.getSessionBySid(playerAtt.getSid());
                                    if (ses2 == null) {
                                        continue;
                                    }
                                    ses2.setAttribute("mtkFightIsWin", (Object)new Integer(0));
                                    if (fight.getPlayerSide(ses2.getRoleid()) == 1) {
                                        ses2.setAttribute("mtkFightNeedCh", (Object)new Integer(1));
                                    }
                                    else {
                                        ses2.setAttribute("mtkFightNeedCh", (Object)new Integer(0));
                                    }
                                }
                            }
                        }
                        else {
                            frpack.setIsWin(0);
                            needSend100 = true;
                            final Hashtable players = fight.getPlayers();
                            final Enumeration e = players.elements();
                            while (e.hasMoreElements()) {
                                final FightAtt playerAtt = (FightAtt) e.nextElement();
                                if (playerAtt.getRoleid() != ses.getRoleid()) {
                                    final Session ses2 = Session.getSessionBySid(playerAtt.getSid());
                                    if (ses2 == null) {
                                        continue;
                                    }
                                    ses2.setAttribute("mtkFightIsWin", (Object)new Integer(1));
                                    if (fight.getPlayerSide(ses2.getRoleid()) == 1) {
                                        ses2.setAttribute("mtkFightNeedCh", (Object)new Integer(1));
                                    }
                                    else {
                                        ses2.setAttribute("mtkFightNeedCh", (Object)new Integer(0));
                                    }
                                }
                            }
                        }
                        final SectPkUser a = SectFightManager.getSectPkUser(ses.getRoleid());
                        if (a != null) {
                            a.setFight(false);
                        }
                        final SectPkUser b = Sect_qualification.getSectPkUser(ses.getRoleid());
                        if (b != null) {
                            b.setFight(false);
                        }
                        final PlunderUser c = TreasureSessionManager.getPlunderUser(ses.getRoleid());
                        if (c != null) {
                            c.setFight(false);
                        }
                        final ChiBiUser d = ChiBiFightManager.getChiBiPkUser(ses.getRoleid());
                        if (d != null) {
                            d.setFight(false);
                        }
                        final SectPkUser e2 = DuelFightManager.getSectPkUser(ses.getRoleid());
                        if (e2 != null) {
                            e2.setFight(false);
                        }
                        final ArenaUser f = ArenaSessionManager.getArenaPkUser(ses.getRoleid());
                        if (f != null) {
                            f.setFight(false);
                        }
                    }
                }
                else {
                    final Integer isWin2 = (Integer)ses.getAttribute("mtkFightIsWin");
                    if (isWin2 != null) {
                        frpack.setIsWin((int)isWin2);
                    }
                    int rtn_act = 0;
                    try {
                        rtn_act = (int)ses.getAttribute("sect");
                    }
                    catch (Exception e9) {
                        rtn_act = 0;
                    }
                    if (rtn_act != 0) {
                        frpack.setAct_id(rtn_act);
                        ses.removeAttribute("sect");
                    }
                    int withnpcrtn = 0;
                    try {
                        withnpcrtn = (int)ses.getAttribute("sendto34");
                    }
                    catch (Exception e10) {
                        withnpcrtn = 0;
                    }
                    if (withnpcrtn != 0) {
                        frpack.setAct_id(withnpcrtn);
                        ses.removeAttribute("sendto34");
                    }
                    int rtn = 0;
                    try {
                        rtn = (int)ses.getAttribute("outsect");
                    }
                    catch (Exception e11) {
                        rtn = 0;
                    }
                    if (rtn != 0) {
                        frpack.setAct_id(rtn);
                        ses.removeAttribute("outsect");
                    }
                    final SectPkUser a = SectFightManager.getSectPkUser(ses.getRoleid());
                    if (a != null) {
                        a.setFight(false);
                    }
                    final SectPkUser b = Sect_qualification.getSectPkUser(ses.getRoleid());
                    if (b != null) {
                        b.setFight(false);
                    }
                    final PlunderUser c = TreasureSessionManager.getPlunderUser(ses.getRoleid());
                    if (c != null) {
                        c.setFight(false);
                    }
                    final ChiBiUser d = ChiBiFightManager.getChiBiPkUser(ses.getRoleid());
                    if (d != null) {
                        d.setFight(false);
                    }
                    final SectPkUser e2 = DuelFightManager.getSectPkUser(ses.getRoleid());
                    if (e2 != null) {
                        e2.setFight(false);
                    }
                    final ArenaUser f = ArenaSessionManager.getArenaPkUser(ses.getRoleid());
                    if (f != null) {
                        f.setFight(false);
                    }
                }
                if (logs != null) {
                    frpack.setMsgList((ArrayList)getFightLogs(req.getSid(), logs));
                    frpack.setFRInfos((ArrayList)getFightExpLogs(req.getSid(), logs, pack.need_ch_ID));
                }
                if (!User.isFight(ses.getSid())) {
                    final Integer fightPowerResult = (Integer)ses.getAttribute("XY_FIGHT_POWER_RESULT");
                    if (fightPowerResult != null) {
                        if (fightPowerResult == 1) {
                            frpack.setStr("恭喜您战力挑战胜利。");
                        }
                        else if (fightPowerResult == 2) {
                            frpack.setStr("很遗憾，您战力挑战失败，请再接再厉。");
                        }
                        ses.removeAttribute("XY_FIGHT_POWER_RESULT");
                    }
                }
                rps.bufHT.put(590, frpack);
                if (User.getHp(ses.getSid()) <= 1) {
                    User.setCacheHp(ses.getSid(), 5);
                }
                final ArrayList<CortegeBean> fightcortegelist = (ArrayList<CortegeBean>)CortegeLogic.getPlayerFightCortege(ses.getRoleid());
                if (fightcortegelist.size() > 0) {
                    for (final CortegeBean cortege : fightcortegelist) {
                        final int max_hp = Formulary.calcNpcMaxHp(cortege.getId(), cortege.getLvl(), cortege.getHp_p(), cortege.getCzl(), cortege.getHp_ini());
                        if (cortege.getHp() > max_hp) {
                            cortege.setHp(max_hp);
                        }
                        final int max_mp = Formulary.calcNpcMaxMp(cortege.getLvl(), cortege.getMp_p(), cortege.getCzl(), cortege.getMp_ini());
                        if (cortege.getMp() > max_mp) {
                            cortege.setMp(max_mp);
                        }
                    }
                }
                RequestProcess.sendUserInfo(req, rps, ses);
                RequestProcess.send_Site_Npc_List(req, rps, ses, site);
                int sectfailplayer = 0;
                try {
                    sectfailplayer = (int)ses.getAttribute("sectfailplayer");
                }
                catch (Exception e9) {
                    sectfailplayer = 0;
                }
                if (sectfailplayer > 0) {
                    RequestArena.sect_sect_PK_failplayer(req, rps, ses, sectfailplayer);
                }
                if (User.getLvl(ses.getSid()) < 15) {
                    User.setRoleHp(ses.getRoleid(), User.getMaxHp(ses.getSid()));
                    User.setCacheHp(ses.getSid(), User.getMaxHp(ses.getSid()));
                    final ArrayList<CortegeBean> list2 = (ArrayList<CortegeBean>)CortegeLogic.getPlayerFightCortege(ses.getRoleid());
                    for (final CortegeBean cbean : list2) {
                        final int max_hp2 = Formulary.calcNpcMaxHp(cbean.getId(), cbean.getLvl(), cbean.getHp_p(), cbean.getCzl(), cbean.getHp_ini());
                        final int max_mp2 = Formulary.calcNpcMaxMp(cbean.getLvl(), cbean.getMp_p(), cbean.getCzl(), cbean.getMp_ini());
                        CortegeLogic.updateCortegeAtt(cbean.getId(), max_mp2, max_hp2, cbean.getExp(), cbean.getMqd());
                    }
                }
            }
            else {
                if (fight.getPlayerSide(ses.getRoleid()) != 0) {
                    need_chID = true;
                }
                if (logs != null) {
                    final FightRoundInfo_Pack pack = new FightRoundInfo_Pack();
                    final Fight_Choose_MenuMode_Pack cpack = new Fight_Choose_MenuMode_Pack();
                    final int fight_mode = fight.getFightMode();
                    pack.need_ch_ID = need_chID;
                    if (logs != null) {
                    	  List<BoutLogs> logsContent = (List<BoutLogs>) logs.getContent(); 
                        boolean callCortege2 = false;
                        for (final BoutLogs log2 : logsContent) {
                            if (log2.getAct_type() == 7) {
                                callCortege2 = true;
                                if (fight.getCorteges().size() == fight.getCorteges_base().size()) {
                                    final Hashtable corteges = fight.getCorteges_base();
                                    boolean find = false;
                                    for (final Integer baseid : fight.getCortegeid_base()) {
                                        find = false;
                                        final FightAtt cFAtt = (FightAtt) fight.getCorteges_base().get(baseid);
                                        for (final Integer id : fight.getCortegeID()) {
                                            if (id == cFAtt.getRoleid()) {
                                                find = true;
                                                break;
                                            }
                                        }
                                        if (!find) {
                                            int cortegeid = fight.getCortegeID().get(fight.getCortegeID().size() - 1);
                                            FightAtt cFAtt2 = (FightAtt) fight.getCorteges().get(cortegeid);
                                            int indexid = cFAtt.getIndexID();
                                            if (cFAtt.getObjectSide() == cFAtt2.getObjectSide() && log2.getAttobjectside() == cFAtt.getObjectSide()) {
                                                log2.setRecIndexID(indexid);
                                                cFAtt2.setIndexID(indexid);
                                                break;
                                            }
                                            if (fight.getCortegeID().size() <= 1) {
                                                continue;
                                            }
                                            cortegeid = fight.getCortegeID().get(fight.getCortegeID().size() - 2);
                                            cFAtt2 = (FightAtt) fight.getCorteges().get(cortegeid);
                                            indexid = cFAtt.getIndexID();
                                            if (cFAtt.getObjectSide() == cFAtt2.getObjectSide() && log2.getAttobjectside() == cFAtt.getObjectSide()) {
                                                log2.setRecIndexID(indexid);
                                                cFAtt2.setIndexID(indexid);
                                                break;
                                            }
                                            continue;
                                        }
                                    }
                                    if (!find) {
                                        final int myside = 0;
                                        int mycortege = 0;
                                        int orthercortege = 0;
                                        final Enumeration e3 = corteges.elements();
                                        while (e3.hasMoreElements()) {
                                            final FightAtt cFAtt3 = (FightAtt) e3.nextElement();
                                            if (cFAtt3.getObjectSide() != myside) {
                                                ++orthercortege;
                                            }
                                            else {
                                                ++mycortege;
                                            }
                                        }
                                        final int cortegeid = fight.getCortegeID().get(fight.getCortegeID().size() - 1);
                                        final FightAtt cFAtt3 = (FightAtt) fight.getCorteges().get(cortegeid);
                                        if (cFAtt3.getObjectSide() != myside) {
                                            if (cFAtt3.getIndexID() == 0 && log2.getAttobjectside() == cFAtt3.getObjectSide()) {
                                                log2.setRecIndexID(orthercortege + 1);
                                                cFAtt3.setIndexID(orthercortege + 1);
                                            }
                                        }
                                        else if (cFAtt3.getIndexID() == 0 && log2.getAttobjectside() == cFAtt3.getObjectSide()) {
                                            log2.setRecIndexID(mycortege + 5);
                                            cFAtt3.setIndexID(mycortege + 5);
                                        }
                                    }
                                }
                                else if (fight.getCorteges().size() > fight.getCorteges_base().size()) {
                                    final int myside2 = 0;
                                    Hashtable corteges2 = fight.getCorteges_base();
                                    int mycortege2 = 0;
                                    int orthercortege2 = 0;
                                    boolean death = false;
                                    FightAtt deathNpc = null;
                                    if (fight.getCortegeid_base().size() > 0) {
                                        for (final Integer baseid2 : fight.getCortegeid_base()) {
                                            death = true;
                                            final FightAtt cFAtt4 = (FightAtt) fight.getCorteges_base().get(baseid2);
                                            for (final Integer id2 : fight.getCortegeID()) {
                                                if (id2 == cFAtt4.getRoleid() && log2.getAttobjectside() == cFAtt4.getObjectSide()) {
                                                    death = true;
                                                    break;
                                                }
                                            }
                                            if (!death && log2.getAttobjectside() == cFAtt4.getObjectSide()) {
                                                deathNpc = cFAtt4;
                                                death = false;
                                                break;
                                            }
                                        }
                                    }
                                    else {
                                        for (final Integer id3 : fight.getCortegeID()) {
                                            final FightAtt cFAtt4 = (FightAtt) fight.getCorteges().get(id3);
                                            if (log2.getAttobjectside() == cFAtt4.getObjectSide()) {
                                                death = true;
                                                break;
                                            }
                                        }
                                    }
                                    Enumeration e4 = corteges2.elements();
                                    while (e4.hasMoreElements()) {
                                        final FightAtt cFAtt5 = (FightAtt) e4.nextElement();
                                        if (cFAtt5.getObjectSide() != myside2) {
                                            if (cFAtt5.getHp() == 0) {
                                                break;
                                            }
                                            ++orthercortege2;
                                        }
                                        else {
                                            if (cFAtt5.getHp() == 0) {
                                                break;
                                            }
                                            ++mycortege2;
                                        }
                                    }
                                    if (death) {
                                        corteges2 = fight.getCorteges();
                                        e4 = corteges2.elements();
                                        while (e4.hasMoreElements()) {
                                            final FightAtt cFAtt5 = (FightAtt) e4.nextElement();
                                            if (cFAtt5.getObjectSide() != myside2) {
                                                if (cFAtt5.getIndexID() != 0 || log2.getAttobjectside() != cFAtt5.getObjectSide()) {
                                                    continue;
                                                }
                                                log2.setRecIndexID(orthercortege2 + 1);
                                                cFAtt5.setIndexID(orthercortege2 + 1);
                                            }
                                            else {
                                                if (cFAtt5.getIndexID() != 0 || log2.getAttobjectside() != cFAtt5.getObjectSide()) {
                                                    continue;
                                                }
                                                log2.setRecIndexID(mycortege2 + 5);
                                                cFAtt5.setIndexID(mycortege2 + 5);
                                            }
                                        }
                                    }
                                    else if (deathNpc != null) {
                                        int cortegeid2 = fight.getCortegeID().get(fight.getCortegeID().size() - 1);
                                        FightAtt cFAtt6 = (FightAtt) fight.getCorteges().get(cortegeid2);
                                        int indexid2 = deathNpc.getIndexID();
                                        if (deathNpc.getObjectSide() == cFAtt6.getObjectSide()) {
                                            log2.setRecIndexID(indexid2);
                                            cFAtt6.setIndexID(indexid2);
                                        }
                                        else if (fight.getCortegeID().size() > 0) {
                                            cortegeid2 = fight.getCortegeID().get(fight.getCortegeID().size() - 2);
                                            cFAtt6 = (FightAtt) fight.getCorteges().get(cortegeid2);
                                            indexid2 = deathNpc.getIndexID();
                                            if (deathNpc.getObjectSide() == cFAtt6.getObjectSide()) {
                                                log2.setRecIndexID(indexid2);
                                                cFAtt6.setIndexID(indexid2);
                                            }
                                        }
                                    }
                                }
                                else {
                                    int newcortege = 0;
                                    final Hashtable corteges2 = fight.getCorteges();
                                    final Enumeration e = corteges2.elements();
                                    while (e.hasMoreElements()) {
                                        final FightAtt cor = (FightAtt) e.nextElement();
                                        if (cor.getIndexID() == 0) {
                                            ++newcortege;
                                        }
                                    }
                                    for (final Integer baseid : fight.getCortegeid_base()) {
                                        boolean find2 = false;
                                        final FightAtt cFAtt7 = (FightAtt) fight.getCorteges_base().get(baseid);
                                        for (final Integer id3 : fight.getCortegeID()) {
                                            if (id3 == cFAtt7.getRoleid()) {
                                                find2 = true;
                                                break;
                                            }
                                        }
                                        if (!find2) {
                                            if (newcortege > 1) {
                                                int cortegeid2 = fight.getCortegeID().get(fight.getCortegeID().size() - 1);
                                                FightAtt cFAtt6 = (FightAtt) fight.getCorteges().get(cortegeid2);
                                                if (cFAtt7.getObjectSide() == cFAtt6.getObjectSide() && log2.getAttobjectside() == cFAtt7.getObjectSide()) {
                                                    final int indexid2 = cFAtt7.getIndexID();
                                                    if (cFAtt6.getIndexID() == 0) {
                                                        log2.setRecIndexID(indexid2);
                                                        cFAtt6.setIndexID(indexid2);
                                                        break;
                                                    }
                                                    continue;
                                                }
                                                else {
                                                    cortegeid2 = fight.getCortegeID().get(fight.getCortegeID().size() - 2);
                                                    cFAtt6 = (FightAtt) fight.getCorteges().get(cortegeid2);
                                                    final int indexid2 = cFAtt7.getIndexID();
                                                    if (cFAtt7.getObjectSide() == cFAtt6.getObjectSide() && log2.getAttobjectside() == cFAtt7.getObjectSide() && cFAtt6.getIndexID() == 0) {
                                                        log2.setRecIndexID(indexid2);
                                                        cFAtt6.setIndexID(indexid2);
                                                        break;
                                                    }
                                                    continue;
                                                }
                                            }
                                            else {
                                                final int cortegeid2 = fight.getCortegeID().get(fight.getCortegeID().size() - 1);
                                                final FightAtt cFAtt6 = (FightAtt) fight.getCorteges().get(cortegeid2);
                                                if (cFAtt7.getObjectSide() != cFAtt6.getObjectSide() || log2.getAttobjectside() != cFAtt7.getObjectSide()) {
                                                    continue;
                                                }
                                                final int indexid2 = cFAtt7.getIndexID();
                                                if (cFAtt6.getIndexID() == 0) {
                                                    log2.setRecIndexID(indexid2);
                                                    cFAtt6.setIndexID(indexid2);
                                                    break;
                                                }
                                                continue;
                                            }
                                        }
                                    }
                                }
                                if (fight.getCortegeID() != null) {
                                    final ArrayList<Integer> myids = new ArrayList<Integer>();
                                    final ArrayList<Integer> otherids = new ArrayList<Integer>();
                                    int myidx = 1;
                                    int otheridx = 5;
                                    for (int k = 0; k < fight.getCortegeID().size(); ++k) {
                                        for (int i = 0; i < fight.getCortegeID().size(); ++i) {
                                            final int id4 = fight.getCortegeID().get(i);
                                            final FightAtt cortege2 = (FightAtt) fight.getCorteges().get(id4);
                                            if (cortege2 != null && cortege2.isFight() && cortege2.isAlive() && !cortege2.isFlee()) {
                                                if (cortege2.getMasterId() == ses.getRoleid()) {
                                                    if (cortege2.getIndexID() == myidx) {
                                                        myids.add(cortege2.getRoleid());
                                                        ++myidx;
                                                        break;
                                                    }
                                                }
                                                else if (cortege2.getIndexID() == otheridx) {
                                                    otherids.add(cortege2.getRoleid());
                                                    ++otheridx;
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    int idx = 0;
                                    int idx2 = 0;
                                    for (int j = 0; j < fight.getCortegeID().size(); ++j) {
                                        final int id5 = fight.getCortegeID().get(j);
                                        final FightAtt cortege3 = (FightAtt) fight.getCorteges().get(id5);
                                        if (cortege3 != null && cortege3.isFight() && cortege3.isAlive() && !cortege3.isFlee()) {
                                            if (cortege3.getMasterId() == ses.getRoleid()) {
                                                if (myids.size() > 0 && idx < myids.size() && cortege3.getRoleid() != myids.get(idx)) {
                                                    fight.getCortegeID().set(j, myids.get(idx));
                                                }
                                                ++idx;
                                            }
                                            else {
                                                if (otherids.size() > 0 && idx2 < otherids.size() && cortege3.getRoleid() != otherids.get(idx2)) {
                                                    fight.getCortegeID().set(j, otherids.get(idx2));
                                                }
                                                ++idx2;
                                            }
                                        }
                                    }
                                }
                            }
                            if (log2.getAct_type() == 8) {
                                log2.setRecIndexID(log2.getAct_att());
                            }
                            if (log2.getAct_type() == 10) {
                                final int version = (req.getCln_ver() == null) ? 0 : Integer.parseInt(req.getCln_ver());
                                if (version >= 2.0 || (req.getCid() >= 100 && req.getCid() < 1000)) {
                                    log2.setAct_type(10);
                                }
                                else {
                                    log2.setAct_type(9);
                                }
                            }
                        }
                    }
                    pack.setList((ArrayList)logs.getContent().clone());
                    final ArrayList<FightRoleInfo> fRInfos = new ArrayList<FightRoleInfo>();
                    Hashtable players2 = fight.getPlayers();
                    final Enumeration e5 = players2.elements();
                    while (e5.hasMoreElements()) {
                        final FightAtt playerAtt2 = (FightAtt) e5.nextElement();
                        final FightRoleInfo frUserInfo = new FightRoleInfo();
                        frUserInfo.setHp(playerAtt2.getHp());
                        frUserInfo.setMp(playerAtt2.getMp());
                        playerAtt2.setStop_one_bout_xuanmu(false);
                        playerAtt2.setStop_one_bout_xuanyun(false);
                        int state = 0;
                        if (playerAtt2.isAlive() && !playerAtt2.isFlee()) {
                            if (playerAtt2.isSmcgLock()) {
                                state |= 0x1;
                            }
                            if (playerAtt2.isLock()) {
                                state |= 0x2;
                            }
                            if (playerAtt2.isUseSkill7()) {
                                state |= 0x4;
                            }
                            if (playerAtt2.isLuan()) {
                                state |= 0x8;
                            }
                            if (playerAtt2.isWgjd()) {
                                state |= 0x10;
                            }
                            if (playerAtt2.isLbwb()) {
                                state |= 0x20;
                            }
                            if (playerAtt2.isAdccskill()) {
                                state |= 0x40;
                            }
                            if (playerAtt2.isGrjtskill()) {
                                state |= 0x80;
                            }
                            if (playerAtt2.isHtmd_main_subject()) {
                                state |= 0x4;
                            }
                            if (playerAtt2.isNo_caster()) {
                                state |= 0x100;
                            }
                            if (playerAtt2.isStop_one_bout_xuanmu()) {
                                state |= 0x200;
                            }
                            if (playerAtt2.isStop_one_bout_xuanyun()) {
                                state |= 0x400;
                            }
                        }
                        frUserInfo.setState(state);
                        frUserInfo.setIndexID(playerAtt2.getIndexID());
                        fRInfos.add(frUserInfo);
                        int index_id = frUserInfo.getIndexID();
                        if (need_chID) {
                            if (index_id > 3) {
                                index_id -= 4;
                            }
                            else {
                                index_id += 4;
                            }
                        }
                        if (index_id == 4) {
                            if (playerAtt2.getChoose_mode() != 0) {
                                if (fight.getChoose_mode() != playerAtt2.getChoose_mode()) {
                                    cpack.setChoose_mode_0(playerAtt2.getChoose_mode());
                                }
                                else {
                                    cpack.setChoose_mode_0(fight.getChoose_mode());
                                }
                            }
                            else {
                                cpack.setChoose_mode_0(fight.getChoose_mode());
                            }
                        }
                    }
                    final Hashtable corteges3 = fight.getCorteges();
                    final Enumeration e6 = corteges3.elements();
                    while (e6.hasMoreElements()) {
                        final FightAtt cFAtt8 = (FightAtt) e6.nextElement();
                        if (cFAtt8.getWill_change() == 1) {
                            cFAtt8.setHas_change(true);
                            if (cFAtt8.getChange_bout() == 1) {
                                hasRoleChange = true;
                            }
                            final BoutLogs log3 = new BoutLogs("金仙变身", 1);
                            log3.setAttIndexID(cFAtt8.getIndexID());
                            log3.setRecIndexID(cFAtt8.getIndexID());
                            log3.setAct_type(8);
                            log3.setAct_att(cFAtt8.getIndexID());
                            log3.setAct_att_name(String.valueOf(cFAtt8.getAtt().getName()) + "变身");
                            log3.setRoleAttChang((ArrayList)null);
                            log3.setAttName(cFAtt8.getName());
                            pack.getList().add(log3);
                        }
                        final FightRoleInfo frInfo = new FightRoleInfo();
                        frInfo.setIndexID(cFAtt8.getIndexID());
                        frInfo.setHp(cFAtt8.getHp());
                        frInfo.setMp(cFAtt8.getMp());
                        if (cFAtt8.isOver_change()) {
                            final BoutLogs log4 = new BoutLogs("金仙变身", 1);
                            log4.setAttIndexID(cFAtt8.getIndexID());
                            log4.setRecIndexID(cFAtt8.getIndexID());
                            log4.setAct_type(8);
                            log4.setAct_att(cFAtt8.getIndexID());
                            log4.setAct_att_name(String.valueOf(cFAtt8.getAtt().getUp_name()) + "解除变身");
                            log4.setRoleAttChang((ArrayList)null);
                            log4.setAttName(cFAtt8.getName());
                            pack.getList().add(log4);
                            hasRoleChange = true;
                        }
                        cFAtt8.setStop_one_bout_xuanmu(false);
                        cFAtt8.setStop_one_bout_xuanyun(false);
                        int state2 = 0;
                        if (cFAtt8.isAlive() && !cFAtt8.isFlee()) {
                            if (cFAtt8.isSmcgLock()) {
                                state2 |= 0x1;
                            }
                            if (cFAtt8.isLock()) {
                                state2 |= 0x2;
                            }
                            if (cFAtt8.isUseSkill7()) {
                                state2 |= 0x4;
                            }
                            if (cFAtt8.isLuan()) {
                                state2 |= 0x8;
                            }
                            if (cFAtt8.isWgjd()) {
                                state2 |= 0x10;
                            }
                            if (cFAtt8.isLbwb()) {
                                state2 |= 0x20;
                            }
                            if (cFAtt8.isAdccskill()) {
                                state2 |= 0x40;
                            }
                            if (cFAtt8.isGrjtskill()) {
                                state2 |= 0x80;
                            }
                            if (cFAtt8.isHtmd_main_subject()) {
                                state2 |= 0x4;
                            }
                            if (cFAtt8.isNo_caster()) {
                                state2 |= 0x100;
                            }
                            if (cFAtt8.isStop_one_bout_xuanmu()) {
                                state2 |= 0x200;
                            }
                            if (cFAtt8.isStop_one_bout_xuanyun()) {
                                state2 |= 0x400;
                            }
                        }
                        frInfo.setState(state2);
                        fRInfos.add(frInfo);
                        int index_id2 = frInfo.getIndexID();
                        if (need_chID) {
                            if (index_id2 > 3) {
                                index_id2 -= 4;
                            }
                            else {
                                index_id2 += 4;
                            }
                        }
                        if (index_id2 == 5 || index_id2 == 6 || index_id2 == 7) {
                            if (index_id2 == 5) {
                                if (cFAtt8.getChoose_mode() != 0) {
                                    if (fight.getChoose_mode() != cFAtt8.getChoose_mode()) {
                                        cpack.setChoose_mode_1(cFAtt8.getChoose_mode());
                                    }
                                    else {
                                        cpack.setChoose_mode_1(fight.getChoose_mode());
                                    }
                                }
                                else {
                                    cpack.setChoose_mode_1(fight.getChoose_mode());
                                }
                            }
                            else if (index_id2 == 6) {
                                if (cFAtt8.getChoose_mode() != 0) {
                                    if (fight.getChoose_mode() != cFAtt8.getChoose_mode()) {
                                        cpack.setChoose_mode_2(cFAtt8.getChoose_mode());
                                    }
                                    else {
                                        cpack.setChoose_mode_2(fight.getChoose_mode());
                                    }
                                }
                                else {
                                    cpack.setChoose_mode_1(fight.getChoose_mode());
                                }
                            }
                            else {
                                if (index_id2 != 7) {
                                    continue;
                                }
                                if (cFAtt8.getChoose_mode() != 0) {
                                    if (fight.getChoose_mode() != cFAtt8.getChoose_mode()) {
                                        cpack.setChoose_mode_3(cFAtt8.getChoose_mode());
                                    }
                                    else {
                                        cpack.setChoose_mode_3(fight.getChoose_mode());
                                    }
                                }
                                else {
                                    cpack.setChoose_mode_1(fight.getChoose_mode());
                                }
                            }
                        }
                    }
                    if (fight.getFightMode() == 0 || fight.getFightMode() == 1 || fight.getFightMode() == 10) {
                        final ArrayList<FightAtt> npcs2 = (ArrayList<FightAtt>)fight.getNpcs();
                        for (final FightAtt npcFBean2 : npcs2) {
                            final FightRoleInfo frInfo2 = new FightRoleInfo();
                            frInfo2.setIndexID(npcFBean2.getIndexID());
                            int state3 = 0;
                            npcFBean2.setStop_one_bout_xuanmu(false);
                            npcFBean2.setStop_one_bout_xuanyun(false);
                            if (npcFBean2.isAlive() && !npcFBean2.isFlee()) {
                                if (npcFBean2.isSmcgLock()) {
                                    state3 |= 0x1;
                                }
                                if (npcFBean2.isLock()) {
                                    state3 |= 0x2;
                                }
                                if (npcFBean2.isUseSkill7()) {
                                    state3 |= 0x4;
                                }
                                if (npcFBean2.isLuan()) {
                                    state3 |= 0x8;
                                }
                                if (npcFBean2.isWgjd()) {
                                    state3 |= 0x10;
                                }
                                if (npcFBean2.isLbwb()) {
                                    state3 |= 0x20;
                                }
                                if (npcFBean2.isAdccskill()) {
                                    state3 |= 0x40;
                                }
                                if (npcFBean2.isGrjtskill()) {
                                    state3 |= 0x80;
                                }
                                if (npcFBean2.isHtmd_main_subject()) {
                                    state3 |= 0x4;
                                }
                                if (npcFBean2.isNo_caster()) {
                                    state3 |= 0x100;
                                }
                                if (npcFBean2.isStop_one_bout_xuanmu()) {
                                    state3 |= 0x200;
                                }
                                if (npcFBean2.isStop_one_bout_xuanyun()) {
                                    state3 |= 0x400;
                                }
                            }
                            frInfo2.setState(state3);
                            frInfo2.setHp(npcFBean2.getHp());
                            frInfo2.setMp(npcFBean2.getMp());
                            fRInfos.add(frInfo2);
                        }
                    }
                    pack.fRInfos = fRInfos;
                    if (req.getCln_ver() != null && Integer.valueOf(req.getCln_ver()) >= 210) {
                        pack.up_state = true;
                    }
                    final ArrayList<BoutLogs> logacc = new ArrayList<BoutLogs>(pack.getList());
                    rps.bufHT.put(510, pack);
                    fight.setLastFightTime();
                    if (req.getCln_ver() != null && Integer.valueOf(req.getCln_ver()) >= 210) {
                        cpack.newpack = true;
                        rps.bufHT.put(501, cpack);
                    }
                    ses.removeAttribute("fightlogs");
                    int count = 0;

                   if (logs != null) {
                    List<BoutLogs> logsContent = (List<BoutLogs>) logs.getContent(); 
                      for (final BoutLogs log3 : logsContent) {
                         if (log3.getAct_type() == 7 || log3.getAct_type() == 8) {
                           hasRoleChange = true;
                             ++count;
                                }
                                }
                             }
                    if (hasRoleChange) {
                        send_fight_changRole(req, rps, ses, site, fight, logs);
                    }
                    sendFightShouyaohuCount(rps, ses);
                    final int version2 = (req.getCln_ver() == null) ? 0 : Integer.parseInt(req.getCln_ver());
                    if (version2 >= 200) {
                        sendFightGoodsList(rps, ses);
                        sendFightCanChangeCortegeList(rps, ses);
                    }
                    if (ses.getRoleid() == fight.getLeadPlayer1()) {
                        players2 = fight.getPlayers();
                        int fightid = 0;
                        int isinsert = 0;
                        boolean isActivity = false;
                        isActivity = willVideotape(fight);
                        try {
                            isinsert = fight.getIsinsert();
                        }
                        catch (Exception ex) {}
                        if (isActivity) {
                            isinsert = 1;
                        }
                        try {
                            fightid = fight.getFightid();
                        }
                        catch (Exception ex2) {}
                        if (SanGuoUtil.set_lx_button && fightid != 0 && isinsert == 1 && logs != null) {
                            int state4 = FightVideoTapeLogic.SELECT_FightVideo_IS_Opne(fight.getLeadPlayer1());
                            int state5 = FightVideoTapeLogic.SELECT_FightVideo_IS_Opne(fight.getLeadPlayer2());
                            if (willVideotape(fight)) {
                                state4 = 1;
                                state5 = 1;
                            }
                            if (state4 == 1 || state5 == 1) {
                                if (hasRoleChange) {
                                    FightDAO.insertIntoFight(logs, fightid, (ArrayList)logacc);
                                }
                                else {
                                    FightDAO.insertIntoFight(logs, fightid, logs.getContent());
                                }
                                FightDAO.insertBoutFightInfo(fight, logs, fightid);
                                fight.setIsinsert(0);
                            }
                        }
                    }
                }
                else {
                    if (SanGuoUtil.IS_DEBUG) {
                        System.out.println(" --------------- 出招没结束 ");
                    }
                    final FightAtt turnCortege = fight.getTurnCortege(ses.getRoleid());
                    if (SanGuoUtil.IS_DEBUG) {
                        System.out.println(" Fight --------------- rid:" + ses.getRoleid() + " fight.isMyTurn: " + fight.isMyTurn(ses.getRoleid()) + "   turnCortege: " + (turnCortege != null) + "   fight.getMarginTime():" + fight.getMarginTime());
                    }
                    if (!fight.isMyTurn(ses.getRoleid()) && turnCortege == null) {
                        sendFightState(rps, 2, (int)(fight.getMarginTime() / 20L + 1L));
                    }
                }
                RequestProcess.sendChat_Short(req, rps, ses, site);
            }
        }
        catch (Exception e7) {
            e7.printStackTrace();
        }
    }
    
    public static int sendFightShouyaohuCount(final SanguoResponse rps, final Session ses) {
        final Send_Shouyaohu_Count pack = new Send_Shouyaohu_Count();
        int[] aa = null;
        aa = GoodsDAO.getMyShouyaohuCount(ses.getRoleid());
        if (aa == null) {
            pack.setCount1(0);
            pack.setCount2(0);
        }
        else {
            if (aa[0] > 99) {
                aa[0] = 99;
            }
            if (aa[1] > 99) {
                aa[1] = 99;
            }
            pack.setCount1(aa[0]);
            pack.setCount2(aa[1]);
        }
        rps.bufHT.put(515, pack);
        return 1;
    }
    
    public static int sendFightGoodsList(final SanguoResponse rps, final Session ses) {
        final Send_FightGoodsList_Pack pack = new Send_FightGoodsList_Pack();
        final ArrayList<MyGoodsBean> list = (ArrayList<MyGoodsBean>)Goods_Logic.getUserGoodsList(ses.getRoleid(), 1);
        pack.setList((ArrayList)list);
        rps.bufHT.put(516, pack);
        return 1;
    }
    
    public static int sendFightCanChangeCortegeList(final SanguoResponse rps, final Session ses) {
        final Send_FightCanChangeCortegeList_Pack pack = new Send_FightCanChangeCortegeList_Pack();
        final FightBase fight = FightSessionManager.getBoutFight(User.getFightKey(ses.getSid()));
        final ArrayList<CortegeBean> list = (ArrayList<CortegeBean>)CortegeLogic.getPlayerAllCortege(ses.getRoleid());
        final ArrayList<CortegeBean> list2 = new ArrayList<CortegeBean>();
        if (fight != null && list.size() > 0) {
            for (final CortegeBean bean : list) {
                if (bean.getPos() == 0 && bean.getHp() > 1 && !fight.isFightCortege(bean.getId())) {
                    list2.add(bean);
                }
            }
        }
        pack.setList((ArrayList)list2);
        rps.bufHT.put(517, pack);
        return 1;
    }
    
    public static int sendFightState(final SanguoResponse rps, final int type, final int time_sec) {
        final FightState_Pack pack = new FightState_Pack();
        pack.setType(type);
        pack.setSec(time_sec);
        rps.bufHT.put(505, pack);
        return 1;
    }
    
    public static String strFilter(String nr, final String name) {
        nr = MTK_Util.formatAll(nr, name);
        return nr;
    }
    
    public static int do_get_guaguaka(final SanguoRequest req, final Session ses) {
        GuaGuaKaLog ggk_bean = get_guaguaka_log(req.getAccount_id());
        if (ggk_bean != null) {
            return -2;
        }
        final long skid = req.getAccount_id();
        final int r = MTK_DAO.add_guaguaka_log(skid, ses);
        if (r == -9) {
            return -9;
        }
        clearggkLog(skid);
        ggk_bean = get_guaguaka_log(skid);
        if (ggk_bean != null) {
            clearggk_info(ses.getRoleid());
            return ggk_bean.getCard_type();
        }
        return -9;
    }
    
    public static GuaGuaKaLog get_guaguaka_log(final long sky_id) {
        GuaGuaKaLog ggk_bean = null;
        final String key = "MTK_getggk|" + sky_id;
        if ((ggk_bean = (GuaGuaKaLog)PermanentCache.getInstance().getCacheObject(key)) == null) {
            ggk_bean = MTK_DAO.get_guaguaka_log(sky_id);
            PermanentCache.getInstance().putCacheObject(key, (Object)ggk_bean);
        }
        return ggk_bean;
    }
    
    public static void clearggkLog(final long sky_id) {
        final String key = "MTK_getggk|" + sky_id;
        PermanentCache.getInstance().terminateCacheObject(key);
    }
    
    public static GuaGuaKa_Info get_guaguaka_info(final int role_id) {
        GuaGuaKa_Info ggk_bean = null;
        final String key = "MTK_get_guaguaka_info|" + role_id;
        if ((ggk_bean = (GuaGuaKa_Info)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            ggk_bean = MTK_DAO.get_guaguaka_info(role_id);
            FluctuantCache.getInstance().putCacheObject(key, (Object)ggk_bean);
        }
        return ggk_bean;
    }
    
    public static void clearggk_info(final int role_id) {
        final String key = "MTK_get_guaguaka_info|" + role_id;
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static int do_jh_ggk(final int role_id) {
        final GuaGuaKa_Info ggk_info = get_guaguaka_info(role_id);
        if (ggk_info.getState() == 0) {
            ggk_info.setState(1);
            final int r = MTK_DAO.update_ggk_state(role_id, 1);
            clear_ggk_list();
            return r;
        }
        return -2;
    }
    
    public static int do_lj_100_ggk(final int role_id) {
        final int r = MTK_DAO.update_ggk_state(role_id, 2);
        clearggk_info(role_id);
        return r;
    }
    
    public static ArrayList<GuaGuaKa_Info> get_ggk_list() {
        ArrayList<GuaGuaKa_Info> list = null;
        final String key = "MTK_ggk_list";
        if ((list = (ArrayList<GuaGuaKa_Info>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<GuaGuaKa_Info>)MTK_DAO.get_ggk_list();
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static void clear_ggk_list() {
        final String key = "MTK_ggk_list";
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static int do_ggk_kj() {
        return 1;
    }
    
    public static int get_role_Pay_card(final int role_id) {
        Integer rtn = null;
        final String key = "MTK_get_role_Pay_card|" + role_id;
        if ((rtn = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            rtn = new Integer(PayDAO.getPayCARD_CountAfter20090710(role_id));
            FluctuantCache.getInstance().putCacheObject(key, (Object)rtn);
        }
        return rtn;
    }
    
    public static int get_zqhd_bm_type_ByRoleid(final int role_id) {
        Integer rtn = null;
        final String key = "MTK_zqhd_bm_type|" + role_id;
        if ((rtn = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            rtn = new Integer(MTK_DAO.get_zqhd_bm_type_ByRoleid(role_id));
            FluctuantCache.getInstance().putCacheObject(key, (Object)rtn);
        }
        if (rtn != null) {
            return rtn;
        }
        return -1;
    }
    
    public static int add_zqhd_bm(final int roleid, final int type) {
        final String key = "MTK_zqhd_bm_type|" + roleid;
        FluctuantCache.getInstance().terminateCacheObject(key);
        return MTK_DAO.add_zqhd_bm(roleid, type);
    }
    
    public static ArrayList<GuaGuaKaLog> get_zqhd_cardGetList() {
        ArrayList<GuaGuaKaLog> list = null;
        final String key = "MTK__zqhd_cardGetList";
        if ((list = (ArrayList<GuaGuaKaLog>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<GuaGuaKaLog>)MTK_DAO.get_zqhd_cardGetList();
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static void clear_zqhd_cardGetList() {
        final String key = "MTK__zqhd_cardGetList";
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static boolean check_has_getCard_by_SKYID(final long skyid) {
        return MTK_DAO.check_has_getCard_by_SKYID(skyid);
    }
    
    public static int do_getKCard(final long skyid, final int roleid, final String name) {
        if (check_has_getCard_by_SKYID(skyid)) {
            return -5;
        }
        final int type = get_zqhd_bm_type_ByRoleid(roleid);
        if (type < 1 || type > 5) {
            return -9;
        }
        if (!MTK_DAO.check_zqCard_count_By_type(type)) {
            return -6;
        }
        MTK_DAO.add_ZQ_Card(skyid, roleid, name, type);
        Goods_Logic.userAddGoods(roleid, 290, 1, 90);
        clear_zqhd_cardGetList();
        ChatLogic.sendWordChat("恭喜" + name + "(ID" + roleid + "),成功领取奖品2000K兑换卡!");
        return 1;
    }
    
    public static int getZQCARD_COUNT() {
        Integer rtn = null;
        final String key = "MTK_getZQCARD_COUNT";
        if ((rtn = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            rtn = new Integer(MTK_DAO.getZQCARD_COUNT());
            FluctuantCache.getInstance().putCacheObject(key, (Object)rtn);
        }
        if (rtn != null) {
            return rtn;
        }
        return 0;
    }
    
    public static void clear_ZQCARD_COUNT() {
        final String key = "MTK_getZQCARD_COUNT";
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static int[] getZQCARD_COUNT_Type() {
        final int[] rtn = MTK_DAO.getZQCARD_COUNT_Type();
        int c = 0;
        for (int i = 0; i < rtn.length; ++i) {
            c += rtn[i];
        }
        if (c != getZQCARD_COUNT()) {
            clear_ZQCARD_COUNT();
        }
        return rtn;
    }
    
    public static YDCard_Info getZQCard_info(final long skyid, final int roleid) {
        return MTK_DAO.getZQCard_info(skyid, roleid);
    }
    
    public static int update_ZQCard_state(final long skyid, final int roleid, final int state) {
        return MTK_DAO.update_ZQCard_state(skyid, roleid, state);
    }
    
    public static void check_ZQHD_msg() {
        MTK_DAO.check_ZQHD_msg();
    }
    
    public static GuaGuaKaLog getZQ_info_By_Skyid(final long skyid) {
        GuaGuaKaLog info = null;
        final String key = "MTK_getZQ_info_By_Skyid|" + skyid;
        if ((info = (GuaGuaKaLog)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            info = MTK_DAO.getZQ_info_By_Skyid(skyid);
            FluctuantCache.getInstance().putCacheObject(key, (Object)info);
        }
        return info;
    }
    
    public static int update_CZCard_state(final long skyid, final int roleid, final int state) {
        return MTK_DAO.update_CZ_Card_state(skyid, roleid, state);
    }
    
    public static YDCard_Info getCZCard_info(final long skyid, final int roleid) {
        return MTK_DAO.getCZCard_info(skyid, roleid);
    }
    
    public static boolean check_has_getCZCard_by_SKYID(final long skyid) {
        return MTK_DAO.check_has_getCard_by_SKYID(skyid);
    }
    
    public static int add_User_CZCard(final long skyid, final int roleid, final String name, final int type) {
        final int r = MTK_DAO.add_CZ_Card(skyid, roleid, name, type);
        if (r == 1) {
            Goods_Logic.userAddGoods(roleid, 288, 1, 90);
        }
        return r;
    }
    
    public static void process_site_goods(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final UserRole ur = ses.getUserRole();
        if (ur != null && ur.getToday_goods() < 20 && System.currentTimeMillis() - ur.getLast_goods_time() > 300000L) {
            final int rnd_int = MTK_Logic.rnd.nextInt(100);
            boolean hasGoods = false;
            switch (ur.getLvl() / 10) {
                case 0: {
                    if (rnd_int < 20) {
                        hasGoods = true;
                        break;
                    }
                    break;
                }
                case 1: {
                    if (rnd_int < 15) {
                        hasGoods = true;
                        break;
                    }
                    break;
                }
                case 2:
                case 3: {
                    if (rnd_int < 10) {
                        hasGoods = true;
                        break;
                    }
                    break;
                }
                default: {
                    if (rnd_int < 5) {
                        hasGoods = true;
                        break;
                    }
                    break;
                }
            }
            if (hasGoods) {
                RequestProcess.sendMsgBox_Sel(rps, "幸运眷顾,您拾到1个包裹,请打开获取物品.", "打开", 4200, 0, 0, 0, 0, 0);
            }
        }
    }
    
    public static void process_site_get_goods(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
        final UserRole ur = ses.getUserRole();
        if (ur != null && ur.getToday_goods() < 20 && System.currentTimeMillis() - ur.getLast_goods_time() > 300000L) {
            final int rnd_g = MTK_Logic.rnd.nextInt(100);
            String goods_name = "";
            ur.setLast_goods_time(System.currentTimeMillis());
            ur.setToday_goods(ur.getToday_goods() + 1);
            RoleDAO.addRole_today_goods(ses.getRoleid());
            switch (ur.getLvl() / 10) {
                case 0: {
                    if (rnd_g < 70) {
                        Goods_Logic.userAddGoods(ses.getRoleid(), 280, 1, 75);
                        goods_name = "跌打药(绑)";
                        break;
                    }
                    Goods_Logic.userAddGoods(ses.getRoleid(), 281, 1, 75);
                    goods_name = "止血药(绑)";
                    break;
                }
                case 1: {
                    if (rnd_g < 20) {
                        Goods_Logic.userAddGoods(ses.getRoleid(), 280, 1, 75);
                        goods_name = "跌打药(绑)";
                        break;
                    }
                    if (rnd_g < 60) {
                        Goods_Logic.userAddGoods(ses.getRoleid(), 281, 1, 75);
                        goods_name = "止血药(绑)";
                        break;
                    }
                    if (rnd_g < 90) {
                        TempLogic.userAddMoney(ses.getRoleid(), 50, 75, 0, 0);
                        goods_name = "50银两";
                        break;
                    }
                    TempLogic.userAddMoney(ses.getRoleid(), 100, 75, 0, 0);
                    goods_name = "100银两";
                    break;
                }
                case 2:
                case 3: {
                    if (rnd_g < 10) {
                        Goods_Logic.userAddGoods(ses.getRoleid(), 281, 1, 75);
                        goods_name = "止血药(绑)";
                        break;
                    }
                    if (rnd_g < 40) {
                        Goods_Logic.userAddGoods(ses.getRoleid(), 282, 1, 75);
                        goods_name = "金创药(绑)";
                        break;
                    }
                    if (rnd_g < 50) {
                        TempLogic.userAddMoney(ses.getRoleid(), 50, 75, 0, 0);
                        goods_name = "50银两";
                        break;
                    }
                    if (rnd_g < 80) {
                        TempLogic.userAddMoney(ses.getRoleid(), 100, 75, 0, 0);
                        goods_name = "100银两";
                        break;
                    }
                    TempLogic.userAddMoney(ses.getRoleid(), 200, 75, 0, 0);
                    goods_name = "200银两";
                    break;
                }
                default: {
                    if (rnd_g < 10) {
                        TempLogic.userAddMoney(ses.getRoleid(), 50, 75, 0, 0);
                        goods_name = "50银两";
                        break;
                    }
                    if (rnd_g < 40) {
                        TempLogic.userAddMoney(ses.getRoleid(), 100, 75, 0, 0);
                        goods_name = "100银两";
                        break;
                    }
                    if (rnd_g < 80) {
                        TempLogic.userAddMoney(ses.getRoleid(), 200, 75, 0, 0);
                        goods_name = "200银两";
                        break;
                    }
                    if (rnd_g < 95) {
                        TempLogic.userAddMoney(ses.getRoleid(), 500, 75, 0, 0);
                        goods_name = "500银两";
                        break;
                    }
                    TempLogic.userAddMoney(ses.getRoleid(), 1000, 75, 0, 0);
                    goods_name = "1000银两";
                    break;
                }
            }
            RequestProcess.sendMsgBox(rps, "恭喜您获得" + goods_name + ",祝幸运常伴您!");
        }
    }
    
    public static String checkCanEnter(final SanguoRequest req) {
        String rtn = null;
        final long skyid = req.getAccount_id();
        if (!SanGuoUtil.CAN_ENTER) {
            long[] manager_id;
            for (int length = (manager_id = SanGuoUtil.manager_id).length, i = 0; i < length; ++i) {
                final long tmp_id = manager_id[i];
                if (tmp_id == skyid) {
                    return null;
                }
            }
            rtn = "服务器忙,请稍后再试.";
        }
        return rtn;
    }
    
    public static boolean isManager(final long skyid) {
        long[] manager_id;
        for (int length = (manager_id = SanGuoUtil.manager_id).length, i = 0; i < length; ++i) {
            final long tmp_id = manager_id[i];
            if (tmp_id == skyid) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean has_Get_Free_Lottery(final long skyid) {
        Boolean bool = null;
        final String key = "MTK_has_Get_Free_Lottery|" + skyid;
        if ((bool = (Boolean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            bool = MTK_DAO.has_Get_Free_Lottery(skyid);
            FluctuantCache.getInstance().putCacheObject(key, (Object)bool);
        }
        return bool;
    }
    
    public static int get_Free_Lottery(final long skyid, final Session ses) {
        int r = -5;
        r = MTK_DAO.add_User_Lottery_Free(skyid);
        if (r == 1) {
            r = add_User_Lottery(ses.getRoleid(), -1, 1212);
        }
        final String key = "MTK_has_Get_Free_Lottery|" + skyid;
        FluctuantCache.getInstance().terminateCacheObject(key);
        return r;
    }
    
    public static int add_User_Lottery(final int roleid, final int state, int type) {
        type = (SanGuoUtil.MONTH + 1) * 100 + SanGuoUtil.DAY_OF_MONTH;
        if (state > -1) {
            update_master_lottery_count(1);
        }
        clear_UserLotteryList_Buf(roleid, type);
        return MTK_DAO.add_User_Lottery(roleid, state, type);
    }
    
    public static int add_User_Lottery_By_jl(final int roleid, final int state, int type) {
        type = (SanGuoUtil.MONTH + 1) * 100 + SanGuoUtil.DAY_OF_MONTH;
        clear_UserLotteryList_Buf(roleid, type);
        return MTK_DAO.add_User_Lottery(roleid, state, type);
    }
    
    public static void update_master_lottery_count(final int count) {
        MTK_Logic.need_update_lottery_count += count;
    }
    
    public static int get_master_lottery_count() {
        if (System.currentTimeMillis() - MTK_Logic.last_update_lottery_time > 10000L) {
            MTK_DAO.update_master_lottery_count(MTK_Logic.need_update_lottery_count, (SanGuoUtil.MONTH + 1) * 100 + SanGuoUtil.DAY_OF_MONTH);
            MTK_Logic.last_update_lottery_time = System.currentTimeMillis();
            MTK_Logic.need_update_lottery_count = 0;
            MTK_Logic.master_lottery_count = MTK_DAO.get_master_lottery_count((SanGuoUtil.MONTH + 1) * 100 + SanGuoUtil.DAY_OF_MONTH);
        }
        int r = MTK_Logic.master_lottery_count - MTK_Logic.need_update_lottery_count;
        if (r < 0) {
            r = 0;
        }
        return r;
    }
    
    public static ArrayList<LotteryMTKBean> getUserLotteryList(final int roleid, final int type) {
        ArrayList<LotteryMTKBean> list = null;
        final String key = "MTKgetUserLotteryList|" + roleid + "|" + type;
        if ((list = (ArrayList<LotteryMTKBean>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<LotteryMTKBean>)MTK_DAO.getUserLotteryList(roleid, type);
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static void clear_UserLotteryList_Buf(final int roleid, final int type) {
        final String key = "MTKgetUserLotteryList|" + roleid + "|" + type;
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static void update_25Lottery(final int roleid) {
        final int type = (SanGuoUtil.MONTH + 1) * 100 + SanGuoUtil.DAY_OF_MONTH;
        MTK_DAO.update_25lottery(roleid, type);
        clear_UserLotteryList_Buf(roleid, type);
    }
    
    public static int do_buy_Lottery(final int roleid) {
        int r = 0;
        synchronized (MTK_Logic.bug_lottery) {
            if (TempLogic.getUserGold(roleid) < 100) {
                // monitorexit(MTK_Logic.bug_lottery)
                return -5;
            }
            TempLogic.userAddGold(roleid, -100, 51, 0, 0);
            r = add_User_Lottery(roleid, 0, 1101);
            MTK_Logic.buy_role_buf_list.add(new Integer(roleid));
        }
        // monitorexit(MTK_Logic.bug_lottery)
        return r;
    }
    
    public static LotteryMTKBean getLotteryInfo(final int role_id, final int id) {
        LotteryMTKBean info = null;
        final String key = "MTKgetLotteryInfo|" + role_id + "|" + id;
        if ((info = (LotteryMTKBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            info = MTK_DAO.getLotteryInfo(role_id, id);
            FluctuantCache.getInstance().putCacheObject(key, (Object)info);
        }
        return info;
    }
    
    public static ArrayList<String[]> getMasterLotteryMsgs() {
        ArrayList<String[]> list = null;
        final String key = "MTKgetMasterLotteryMsgs";
        if ((list = (ArrayList<String[]>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            int type;
            if (TaskThread.now_date.getHours() <= RequestHD.lottery_time_c) {
                type = (SanGuoUtil.MONTH + 1) * 100 + SanGuoUtil.DAY_OF_MONTH - 1;
            }
            else {
                type = (SanGuoUtil.MONTH + 1) * 100 + SanGuoUtil.DAY_OF_MONTH;
            }
            list = (ArrayList<String[]>)MTK_DAO.getMasterLotteryMsgs(type);
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static void clear_MasterLotteryMsgs_Buf() {
        final String key = "MTKgetMasterLotteryMsgs";
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static int do_kj_Lottery(final int id, final int roleid, final int type, final Session ses, String name) {
        int r = 0;
        final int rnd_int = MTK_Logic.rnd.nextInt(100000);
        int user_id = 0;
        int lvl = 0;
        if (ses == null) {
            final UserRole ur = TempLogic.getUserRoleBuf(roleid);
            if (ur == null) {
                return -9;
            }
            name = ur.getName();
            lvl = ur.getLvl();
            user_id = ur.getUserid();
        }
        else {
            lvl = User.getLvl(ses.getSid());
            user_id = ses.getUserId();
        }
        final LotteryMTKBean lBean = MTK_DAO.getLotteryInfo(roleid, id);
        if (lBean == null || lBean.getState() > 0) {
            return -9;
        }
        int i;
        for (i = 0, i = 0; i < LotteryMTKBean.nr_rnd.length && rnd_int >= LotteryMTKBean.nr_rnd[i]; ++i) {}
        r = MTK_DAO.update_lottery_state_and_NR(id, 1, i);
        if (r < 0) {
            return r;
        }
        int standarExp = 0;
        int gid = 0;
        switch (i) {
            case 1: {
                TempLogic.userAddMoney(roleid, 20000, 61, 0, 0);
                break;
            }
            case 2: {
                TempLogic.userAddMoney(roleid, 30000, 61, 0, 0);
                break;
            }
            case 3: {
                TempLogic.userAddMoney(roleid, 40000, 61, 0, 0);
                break;
            }
            case 4: {
                TempLogic.userAddMoney(roleid, 60000, 61, 0, 0);
                break;
            }
            case 5: {
                TempLogic.userAddMoney(roleid, 80000, 61, 0, 0);
                break;
            }
            case 6: {
                TempLogic.userAddMoney(roleid, 100000, 61, 0, 0);
                break;
            }
            case 7: {
                TempLogic.userAddMoney(roleid, 500000, 61, 0, 0);
                ChatLogic.sendWordChat(String.valueOf(name) + "打开号码" + (SanGuoUtil.SUBAREA_ID * 10000 + id) + "奖券，获得" + LotteryMTKBean.nr_name[i]);
                MTK_DAO.add_master_lottery_msg(id, i, roleid, name, type);
                break;
            }
            case 8: {
                TempLogic.userAddMoney(roleid, 1000000, 61, 0, 0);
                ChatLogic.sendWordChat(String.valueOf(name) + "打开号码" + (SanGuoUtil.SUBAREA_ID * 10000 + id) + "奖券，获得" + LotteryMTKBean.nr_name[i]);
                MTK_DAO.add_master_lottery_msg(id, i, roleid, name, type);
                break;
            }
            case 9: {
                TempLogic.userAddGold(roleid, 100, 51, 0, 0);
                break;
            }
            case 10: {
                TempLogic.userAddGold(roleid, 150, 51, 0, 0);
                break;
            }
            case 11: {
                TempLogic.userAddGold(roleid, 200, 51, 0, 0);
                break;
            }
            case 12: {
                TempLogic.userAddGold(roleid, 300, 51, 0, 0);
                break;
            }
            case 13: {
                TempLogic.userAddGold(roleid, 500, 51, 0, 0);
                break;
            }
            case 14: {
                TempLogic.userAddGold(roleid, 1000, 51, 0, 0);
                ChatLogic.sendWordChat(String.valueOf(name) + "打开号码" + (SanGuoUtil.SUBAREA_ID * 10000 + id) + "奖券，获得" + LotteryMTKBean.nr_name[i]);
                break;
            }
            case 15: {
                TempLogic.userAddGold(roleid, 1888, 51, 0, 0);
                ChatLogic.sendWordChat(String.valueOf(name) + "打开号码" + (SanGuoUtil.SUBAREA_ID * 10000 + id) + "奖券，获得" + LotteryMTKBean.nr_name[i]);
                break;
            }
            case 16: {
                TempLogic.userAddGold(roleid, 3888, 51, 0, 0);
                ChatLogic.sendWordChat(String.valueOf(name) + "打开号码" + (SanGuoUtil.SUBAREA_ID * 10000 + id) + "奖券，获得" + LotteryMTKBean.nr_name[i]);
                break;
            }
            case 17: {
                TempLogic.userAddGold(roleid, 5888, 51, 0, 0);
                ChatLogic.sendWordChat(String.valueOf(name) + "打开号码" + (SanGuoUtil.SUBAREA_ID * 10000 + id) + "奖券，获得" + LotteryMTKBean.nr_name[i]);
                break;
            }
            case 18: {
                TempLogic.userAddGold(roleid, 8888, 51, 0, 0);
                ChatLogic.sendWordChat(String.valueOf(name) + "打开号码" + (SanGuoUtil.SUBAREA_ID * 10000 + id) + "奖券，获得" + LotteryMTKBean.nr_name[i]);
                MTK_DAO.add_master_lottery_msg(id, i, roleid, name, type);
                break;
            }
            case 19: {
                TempLogic.userAddGold(roleid, 18888, 51, 0, 0);
                ChatLogic.sendWordChat(String.valueOf(name) + "打开号码" + (SanGuoUtil.SUBAREA_ID * 10000 + id) + "奖券，获得" + LotteryMTKBean.nr_name[i]);
                MTK_DAO.add_master_lottery_msg(id, i, roleid, name, type);
                break;
            }
            case 20: {
                standarExp = SanGuoLogic.getStandarExp(lvl) * 100;
                User.increateRoleExp(roleid, standarExp);
                if (ses != null) {
                    User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
                    break;
                }
                break;
            }
            case 21: {
                standarExp = SanGuoLogic.getStandarExp(lvl) * 200;
                User.increateRoleExp(roleid, standarExp);
                if (ses != null) {
                    User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
                    break;
                }
                break;
            }
            case 22: {
                standarExp = SanGuoLogic.getStandarExp(lvl) * 300;
                User.increateRoleExp(roleid, standarExp);
                if (ses != null) {
                    User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
                    break;
                }
                break;
            }
            case 23: {
                standarExp = SanGuoLogic.getStandarExp(lvl) * 400;
                User.increateRoleExp(roleid, standarExp);
                if (ses != null) {
                    User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
                    break;
                }
                break;
            }
            case 24: {
                standarExp = SanGuoLogic.getStandarExp(lvl) * 500;
                User.increateRoleExp(roleid, standarExp);
                if (ses != null) {
                    User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
                    break;
                }
                break;
            }
            case 25: {
                standarExp = SanGuoLogic.getStandarExp(lvl) * 600;
                User.increateRoleExp(roleid, standarExp);
                if (ses != null) {
                    User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
                    break;
                }
                break;
            }
            case 26: {
                standarExp = SanGuoLogic.getStandarExp(lvl) * 700;
                User.increateRoleExp(roleid, standarExp);
                if (ses != null) {
                    User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
                    break;
                }
                break;
            }
            case 27: {
                standarExp = SanGuoLogic.getStandarExp(lvl) * 800;
                User.increateRoleExp(roleid, standarExp);
                if (ses != null) {
                    User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
                    break;
                }
                break;
            }
            case 28: {
                standarExp = SanGuoLogic.getStandarExp(lvl) * 900;
                User.increateRoleExp(roleid, standarExp);
                if (ses != null) {
                    User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
                }
                ChatLogic.sendWordChat(String.valueOf(name) + "打开号码" + (SanGuoUtil.SUBAREA_ID * 10000 + id) + "奖券，获得" + LotteryMTKBean.nr_name[i]);
                break;
            }
            case 29: {
                standarExp = SanGuoLogic.getStandarExp(lvl) * 1000;
                User.increateRoleExp(roleid, standarExp);
                if (ses != null) {
                    User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
                }
                ChatLogic.sendWordChat(String.valueOf(name) + "打开号码" + (SanGuoUtil.SUBAREA_ID * 10000 + id) + "奖券，获得" + LotteryMTKBean.nr_name[i]);
                break;
            }
            case 30: {
                gid = 68;
                Goods_Logic.userAddGoods(roleid, gid, 1, 90);
                break;
            }
            case 31: {
                gid = 69;
                Goods_Logic.userAddGoods(roleid, gid, 1, 90);
                break;
            }
            case 32: {
                gid = 79;
                Goods_Logic.userAddGoods(roleid, gid, 1, 90);
                break;
            }
            case 33: {
                gid = 80;
                Goods_Logic.userAddGoods(roleid, gid, 1, 90);
                break;
            }
            case 34: {
                gid = 81;
                Goods_Logic.userAddGoods(roleid, gid, 1, 90);
                break;
            }
            case 35: {
                gid = 157;
                Goods_Logic.userAddGoods(roleid, gid, 1, 90);
                break;
            }
            case 36: {
                gid = 158;
                Goods_Logic.userAddGoods(roleid, gid, 1, 90);
                break;
            }
            case 37: {
                gid = 159;
                Goods_Logic.userAddGoods(roleid, gid, 1, 90);
                break;
            }
            case 38: {
                gid = 78;
                Goods_Logic.userAddGoods(roleid, gid, 1, 90);
                break;
            }
            case 39: {
                gid = 242;
                Goods_Logic.userAddGoods(roleid, gid, 1, 90);
                break;
            }
            case 40: {
                gid = 243;
                Goods_Logic.userAddGoods(roleid, gid, 1, 90);
                break;
            }
            case 41: {
                gid = 244;
                Goods_Logic.userAddGoods(roleid, gid, 1, 90);
                break;
            }
            case 42: {
                gid = 245;
                Goods_Logic.userAddGoods(roleid, gid, 1, 90);
                break;
            }
            case 43: {
                gid = 420;
                Goods_Logic.userAddGoods(roleid, gid, 1, 90);
                break;
            }
            case 44: {
                gid = 257;
                Goods_Logic.userAddGoods(roleid, gid, 1, 90);
                ChatLogic.sendWordChat(String.valueOf(name) + "打开号码" + (SanGuoUtil.SUBAREA_ID * 10000 + id) + "奖券，获得" + LotteryMTKBean.nr_name[i]);
                break;
            }
            case 45: {
                gid = 154;
                Goods_Logic.userAddGoods(roleid, gid, 1, 90);
                break;
            }
            case 46: {
                gid = 155;
                Goods_Logic.userAddGoods(roleid, gid, 1, 90);
                break;
            }
            case 47: {
                gid = 156;
                Goods_Logic.userAddGoods(roleid, gid, 1, 90);
                break;
            }
            case 48: {
                ArmingLogic.create_Rnd_stone_for_user(roleid, 5, 7);
                break;
            }
            case 49: {
                ArmingLogic.create_Rnd_stone_for_user(roleid, 6, 7);
                break;
            }
            case 50: {
                ArmingLogic.create_Rnd_stone_for_user(roleid, 7, 7);
                break;
            }
            case 51: {
                ArmingLogic.create_Rnd_stone_for_user(roleid, 8, 7);
                break;
            }
            case 52: {
                ArmingLogic.create_Rnd_stone_for_user(roleid, 9, 7);
                break;
            }
            case 53: {
                ArmingLogic.create_Rnd_stone_for_user(roleid, 10, 7);
                ChatLogic.sendWordChat(String.valueOf(name) + "打开号码" + (SanGuoUtil.SUBAREA_ID * 10000 + id) + "奖券，获得" + LotteryMTKBean.nr_name[i]);
                MTK_DAO.add_master_lottery_msg(id, i, roleid, name, type);
                break;
            }
            case 54: {
                if (MTK_DAO.getMasterCard_count(type) < 50) {
                    final String skys = RoleDAO.getMerchantUserByRoleid(roleid);
                    try {
                        final long skyid = Long.parseLong(skys);
                        final int cdr = add_User_CZCard(skyid, roleid, name, type);
                        if (cdr == 1) {
                            ChatLogic.sendWordChat(String.valueOf(name) + "打开号码" + (SanGuoUtil.SUBAREA_ID * 10000 + id) + "奖券，获得" + LotteryMTKBean.nr_name[i]);
                            MTK_DAO.add_master_lottery_msg(id, i, roleid, name, type);
                        }
                        else {
                            i = 49;
                            ArmingLogic.create_Rnd_stone_for_user(roleid, 6, 7);
                            MTK_DAO.update_lottery_state_and_NR(id, 1, i);
                        }
                    }
                    catch (Exception e) {
                        e.printStackTrace();
                    }
                    break;
                }
                i = 49;
                ArmingLogic.create_Rnd_stone_for_user(roleid, 6, 7);
                MTK_DAO.update_lottery_state_and_NR(id, 1, i);
                break;
            }
            case 55: {
                if (MTK_DAO.getMasterSJ_count(type) < 2) {
                    gid = 289;
                    MTK_DAO.add_master_lottery_sj(roleid, name, type);
                    Goods_Logic.userAddGoods(roleid, gid, 1, 90);
                    ChatLogic.sendWordChat(String.valueOf(name) + "打开号码" + (SanGuoUtil.SUBAREA_ID * 10000 + id) + "奖券，获得" + LotteryMTKBean.nr_name[i]);
                    MTK_DAO.add_master_lottery_msg(id, i, roleid, name, type);
                    break;
                }
                i = 53;
                ArmingLogic.create_Rnd_stone_for_user(roleid, 10, 7);
                ChatLogic.sendWordChat(String.valueOf(name) + "打开号码" + (SanGuoUtil.SUBAREA_ID * 10000 + id) + "奖券，获得" + LotteryMTKBean.nr_name[i]);
                MTK_DAO.add_master_lottery_msg(id, i, roleid, name, type);
                MTK_DAO.update_lottery_state_and_NR(id, 1, i);
                break;
            }
        }
        r = i;
        clear_UserLotteryList_Buf(roleid, type);
        return r;
    }
    
    public static void auto_Lottery_kj() {
        final ArrayList<LotteryMTKBean> list = (ArrayList<LotteryMTKBean>)MTK_DAO.get_State0_LotteryList();
        for (final LotteryMTKBean bean : list) {
            try {
                do_kj_Lottery(bean.getId(), bean.getRoleid(), (SanGuoUtil.MONTH + 1) * 100 + SanGuoUtil.DAY_OF_MONTH, null, null);
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    public static int get_online2H_days(final int roleid) {
        Integer c = null;
        final String key = "MTK_get_online2H_days|" + roleid;
        if ((c = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            c = new Integer(MTK_DAO.get_online2H_days(roleid));
            FluctuantCache.getInstance().putCacheObject(key, (Object)c);
        }
        return c;
    }
    
    public static Vector<Integer> get_online2H_list(final int roleid) {
        Vector<Integer> list = null;
        final String key = "MTK_get_online2H_list|" + roleid;
        if ((list = (Vector<Integer>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (Vector<Integer>)MTK_DAO.get_online2H_list(roleid);
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static void clear_online2H_days_buf(final int roleid) {
        final String key = "MTK_get_online2H_days|" + roleid;
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static int get_online1H_days(final int roleid) {
        Integer c = null;
        final String key = "MTK_get_online1H_days|" + roleid;
        if ((c = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            c = new Integer(MTK_DAO.get_online1H_days(roleid));
            FluctuantCache.getInstance().putCacheObject(key, (Object)c);
        }
        return c;
    }
    
    public static Vector<Integer> get_online1H_list(final int roleid) {
        Vector<Integer> list = null;
        final String key = "MTK_get_online1H_list|" + roleid;
        if ((list = (Vector<Integer>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (Vector<Integer>)MTK_DAO.get_online1H_list(roleid);
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static void clear_online1H_days_buf(final int roleid) {
        final String key = "MTK_get_online1H_days|" + roleid;
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static boolean exHD_PresentByRoleid(final int roleid, final int type) {
        Boolean b = null;
        final String key = "MTK_exHD_PresentByRoleid|" + roleid + "|" + type;
        if ((b = (Boolean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            b = new Boolean(MTK_DAO.exHD_PresentByRoleid(roleid, type));
            FluctuantCache.getInstance().putCacheObject(key, (Object)b);
        }
        return b;
    }
    
    public static void add_HD_Present_logs(final int roleid, final int type, final int state) {
        MTK_DAO.add_HD_Present_logs(roleid, type, state);
        clear_exHD_PresentByRoleid(roleid, type);
    }
    
    public static void clear_exHD_PresentByRoleid(final int roleid, final int type) {
        final String key = "MTK_exHD_PresentByRoleid|" + roleid + "|" + type;
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static YXHD_Bean get_yxhd_bm_state_BySKYID(final long skyid) {
        YXHD_Bean rtn = null;
        final String key = "MTK_get_yxhd_bm_state_BySKYID|" + skyid;
        if ((rtn = (YXHD_Bean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            rtn = MTK_DAO.get_yxhd_bm_state_BySKYID(skyid);
            FluctuantCache.getInstance().putCacheObject(key, (Object)rtn);
        }
        return rtn;
    }
    
    public static int add_yxhd_bm_info(final int roleid, final String name, final long skyid) {
        final int r = MTK_DAO.add_yxhd_bm_info(roleid, name, skyid);
        clear_yxhd_info(skyid);
        return r;
    }
    
    public static void clear_yxhd_info(final long skyid) {
        final String key = "MTK_get_yxhd_bm_state_BySKYID|" + skyid;
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static int get_yxhd_card(final int roleid, final long skyid, final String phone) {
        int r = 0;
        r = MTK_DAO.has_yxhd_card(skyid);
        if (r == 1) {
            r = MTK_DAO.get_yxhd_card(roleid, skyid, phone);
            if (r == 1) {
                Goods_Logic.userAddGoods(roleid, 307, 1, 90);
                MTK_DAO.update_yxhd_bm_state(skyid, 9);
                clear_yxhd_info(skyid);
            }
        }
        return r;
    }
    
    public static int get_yxhd_last_card() {
        Integer rtn = new Integer(0);
        final String key = "MTK_get_yxhd_last_card";
        if ((rtn = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            rtn = new Integer(MTK_DAO.get_yxhd_last_card());
            FluctuantCache.getInstance().putCacheObject(key, (Object)rtn);
        }
        return rtn;
    }
    
    public static YDCard_Info getYXHD_Card_info(final long skyid, final int roleid) {
        YDCard_Info bean = null;
        final String key = "MTK_getYXHD_Card_info|" + skyid + "|" + roleid;
        if ((bean = (YDCard_Info)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            bean = MTK_DAO.getYXHD_Card_info(skyid, roleid);
            FluctuantCache.getInstance().putCacheObject(key, (Object)bean);
        }
        return bean;
    }
    
    public static void clear_yxhd_card_info(final long skyid, final int roleid) {
        final String key = "MTK_getYXHD_Card_info|" + skyid + "|" + roleid;
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static int update_yxhd_card_state(final long skyid, final int roleid, final int state) {
        final int r = MTK_DAO.update_yxhd_card_state(skyid, roleid, state);
        clear_yxhd_card_info(skyid, roleid);
        return r;
    }
    
    public static YDCard_Info getSKY_Card_info(final long skyid, final int roleid, final int money) {
        YDCard_Info bean = null;
        final String key = "MTK_getSKY_Card_info|" + skyid + "|" + roleid + "|" + money;
        if ((bean = (YDCard_Info)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            bean = MTK_DAO.getSKY_Card_info(skyid, roleid, money);
            FluctuantCache.getInstance().putCacheObject(key, (Object)bean);
        }
        return bean;
    }
    
    public static int update_SKY_card_state_phone(final long skyid, final int roleid, final int money, final int state, final String phone_nums) {
        final int r = MTK_DAO.update_SKY_card_state_phone(skyid, roleid, money, state, phone_nums);
        clear_SKY_card_info(skyid, roleid, money);
        return r;
    }
    
    public static void clear_SKY_card_info(final long skyid, final int roleid, final int money) {
        final String key = "MTK_getSKY_Card_info|" + skyid + "|" + roleid + "|" + money;
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static int add_SKY_card(final int roleid, final long skyid, final int gid, final String name) {
        int money = 0;
        switch (gid) {
            case 322: {
                money = 30;
                break;
            }
            case 321: {
                money = 50;
                break;
            }
            case 320: {
                money = 100;
                break;
            }
        }
        if (money <= 0) {
            return -5;
        }
        final int r = MTK_DAO.add_SKY_card(roleid, skyid, money, name);
        if (r == 1) {
            Goods_Logic.userAddGoods(roleid, gid, 1, 90);
            return 1;
        }
        return -9;
    }
    
    public static ArrayList<ZNQ_JQBean> getznq_award(final int roleid) {
        ArrayList<ZNQ_JQBean> list = null;
        final String key = "getznq_award | " + roleid;
        if ((list = (ArrayList<ZNQ_JQBean>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<ZNQ_JQBean>)MTK_DAO.getznq_award(roleid);
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static void clear_award_by_roleid(final int roleid) {
        final String key = "getznq_award | " + roleid;
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static synchronized int send_award(final int subid, final String subname, final int roleid, final String rolename, final long skyid, final int jqid) {
        final int state = MTK_DAO.getStateByjqid(jqid);
        if (state == 1) {
            return -1;
        }
        int ry_num = 50000;
        ry_num = MTK_DAO.get_mainarea_jqnum();
        if (ry_num > 50000) {
            ry_num = 50000;
        }
        int awardid = 73;
        awardid = getawardid(ry_num);
        if (check_good_is_award(awardid)) {
            awardid = 73;
        }
        if (check_role_is_award(subid, roleid, awardid)) {
            awardid = 73;
        }
        if (awardid == 317 || awardid == 318 || awardid == 319 || awardid == 289 || awardid == 73) {
            Goods_Logic.userAddGoods(roleid, awardid, 1, 90);
        }
        else if (awardid == 320 || awardid == 321 || awardid == 322) {
            add_SKY_card(roleid, skyid, awardid, User.loadUserRole(roleid).getName());
        }
        MTK_DAO.update_subarea_award(roleid, jqid, awardid);
        if (awardid != 73) {
            insert_mainarea_award(skyid, subid, subname, roleid, rolename, awardid);
            clear_awardid_num(awardid);
        }
        ChatLogic.addPrivateChat(1000, "系统", roleid, "", "恭喜您抽中周年庆奖品'" + get_awardname_by_id(awardid) + "'");
        clear_award_by_roleid(roleid);
        return awardid;
    }
    
    public static boolean check_role_is_award(final int subid, final int roleid, final int awardid) {
        final int rtn = MTK_DAO.check_role_is_award(subid, roleid, awardid);
        return rtn > 0;
    }
    
    public static int get_awardid_num(final int gid) {
        Integer gid_num = 0;
        final String key = "get_awardid_num|" + gid;
        if ((gid_num = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            gid_num = MTK_DAO.check_good_is_award(gid);
            FluctuantCache.getInstance().putCacheObject(key, (Object)gid_num);
        }
        return gid_num;
    }
    
    public static void clear_awardid_num(final int gid) {
        final String key = "get_awardid_num|" + gid;
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static boolean check_good_is_award(final int gid) {
        final int rtn = MTK_DAO.check_good_is_award(gid);
        if (gid == 317) {
            if (rtn >= 1) {
                return true;
            }
        }
        else if (gid == 318) {
            if (rtn >= 2) {
                return true;
            }
        }
        else if (gid == 319) {
            if (rtn >= 5) {
                return true;
            }
        }
        else if (gid == 289) {
            if (rtn >= 10) {
                return true;
            }
        }
        else if (gid == 320) {
            if (rtn >= 150) {
                return true;
            }
        }
        else if (gid == 321) {
            if (rtn >= 500) {
                return true;
            }
        }
        else if (gid == 322 && rtn >= 2000) {
            return true;
        }
        return false;
    }
    
    public static int add_jq(final int roleid, final int gid, final int num, final int type) {
        final int sy_num = get_mainarea_jqnum();
        if (sy_num < 50000) {
            MTK_DAO.add_jq(roleid);
            clear_jqnum();
            clear_award_by_roleid(roleid);
            Goods_Logic.userAddGoods(roleid, gid, num, type);
        }
        return 1;
    }
    
    public static int getawardid(final int sy_num) {
        int gid = 0;
        if (sy_num > 45000) {
            final int rnd_int1 = MTK_Logic.rnd.nextInt(500);
            if (rnd_int1 < 10) {
                gid = 317;
            }
            else if (rnd_int1 < 20) {
                gid = 318;
            }
            else if (rnd_int1 < 30) {
                gid = 319;
            }
            else if (rnd_int1 < 80) {
                gid = 289;
            }
            else if (rnd_int1 < 180) {
                gid = 320;
            }
            else if (rnd_int1 < 300) {
                gid = 321;
            }
            else if (rnd_int1 < 500) {
                gid = 322;
            }
            else {
                gid = 73;
            }
        }
        else if (sy_num > 40000) {
            final int rnd_int1 = MTK_Logic.rnd.nextInt(10000);
            if (rnd_int1 < 2) {
                gid = 318;
            }
            else if (rnd_int1 < 3) {
                gid = 319;
            }
            else if (rnd_int1 < 13) {
                gid = 289;
            }
            else if (rnd_int1 < 113) {
                gid = 320;
            }
            else if (rnd_int1 < 213) {
                gid = 321;
            }
            else if (rnd_int1 < 613) {
                gid = 322;
            }
            else {
                gid = 73;
            }
        }
        else if (sy_num > 35000) {
            final int rnd_int1 = MTK_Logic.rnd.nextInt(15000);
            if (rnd_int1 < 150) {
                gid = 320;
            }
            else if (rnd_int1 < 151) {
                gid = 319;
            }
            else if (rnd_int1 < 301) {
                gid = 321;
            }
            else if (rnd_int1 < 901) {
                gid = 322;
            }
            else {
                gid = 73;
            }
        }
        else {
            final int rnd_int2 = MTK_Logic.rnd.nextInt(50000);
            if (rnd_int2 < 2000) {
                gid = 322;
            }
            else if (rnd_int2 < 2500) {
                gid = 321;
            }
            else if (rnd_int2 < 2505) {
                gid = 319;
            }
            else {
                gid = 73;
            }
        }
        if (sy_num < 35000 && (gid == 317 || gid == 318 || gid == 320 || gid == 289)) {
            gid = 73;
        }
        if (sy_num < 40000 && (gid == 317 || gid == 318 || gid == 289)) {
            gid = 73;
        }
        if (sy_num < 45000 && gid == 317) {
            gid = 73;
        }
        return gid;
    }
    
    public static void updat_mainarea_jq_num() {
        final int jqnum = MTK_DAO.select_jqnum();
        if (jqnum > 0) {
            MTK_DAO.update_mainarea_jq(SanGuoUtil.getSubAreaId(), jqnum);
        }
        clear_jqnum();
    }
    
    public static void insert_mainarea_award(final long skyid, final int subid, final String subname, final int roleid, final String rolename, final int awardid) {
        MTK_DAO.insert_mainarea_award(skyid, subid, subname, roleid, rolename, awardid);
        clear_mainarea_award();
        clear_mainarea_award_orderby_awardid();
    }
    
    public static int get_mainarea_jqnum() {
        Integer jqnum = 0;
        final String key = "get_sy_jqnum";
        if ((jqnum = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            jqnum = MTK_DAO.get_mainarea_jqnum();
            FluctuantCache.getInstance().putCacheObject(key, (Object)jqnum);
        }
        return jqnum;
    }
    
    public static void clear_jqnum() {
        final String key = "get_sy_jqnum";
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static boolean znqjq_isOpen() {
        if (MTK_Logic.gameBeginTime > MTK_Logic.gameEndTime) {
            if (Calendar.getInstance().get(11) >= MTK_Logic.gameBeginTime || Calendar.getInstance().get(11) < MTK_Logic.gameEndTime) {
                return true;
            }
        }
        else if (Calendar.getInstance().get(11) >= MTK_Logic.gameBeginTime && Calendar.getInstance().get(11) < MTK_Logic.gameEndTime) {
            return true;
        }
        return false;
    }
    
    public static ArrayList<ZNQ_JQBean> select_mainarea_award() {
        ArrayList<ZNQ_JQBean> list = null;
        final String key = "select_mainarea_award";
        if ((list = (ArrayList<ZNQ_JQBean>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<ZNQ_JQBean>)MTK_DAO.select_mainarea_award();
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static void clear_mainarea_award() {
        final String key = "select_mainarea_award";
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static ArrayList<ZNQ_JQBean> select_mainarea_award_orderby_awardid() {
        ArrayList<ZNQ_JQBean> list = null;
        final String key = "select_mainarea_award_orderby_awardid";
        if ((list = (ArrayList<ZNQ_JQBean>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<ZNQ_JQBean>)MTK_DAO.select_mainarea_award_orderby_awardid();
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static void clear_mainarea_award_orderby_awardid() {
        final String key = "select_mainarea_award_orderby_awardid";
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static String get_awardname_by_id(final int gid) {
        String str = "";
        if (gid == 317) {
            str = "现金1000元";
        }
        else if (gid == 318) {
            str = "现金500元";
        }
        else if (gid == 319) {
            str = "现金200元";
        }
        else if (gid == 289) {
            str = "精美国产手机";
        }
        else if (gid == 320) {
            str = "100元充值卡";
        }
        else if (gid == 321) {
            str = "50元充值卡";
        }
        else if (gid == 322) {
            str = "30元充值卡";
        }
        else {
            str = "周年庆礼盒";
        }
        return str;
    }
    
    public static void send_znqSysMessage() {
        ArrayList<ZNQ_JQBean> list = null;
        String key = "send_mainarea_message" + MTK_Logic.znq_send_message;
        if ((list = (ArrayList<ZNQ_JQBean>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<ZNQ_JQBean>)MTK_DAO.get_main_area_awardinfo(MTK_Logic.znq_send_message);
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        if (list.size() > 0) {
            for (int i = 0; i < list.size(); ++i) {
                final ZNQ_JQBean bean = list.get(i);
                if (i == 0) {
                    MTK_Logic.znq_send_message = bean.getCreate_date();
                    key = "send_mainarea_message" + bean.getCreate_date();
                }
                if (bean != null) {
                    ChatLogic.sendWordChat("恭喜" + bean.getSubname() + bean.getRolename() + "玩家，抽中周年庆的奖品" + get_awardname_by_id(bean.getAwardid()));
                }
            }
        }
        else {
            final SimpleDateFormat footformatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            MTK_Logic.znq_send_message = footformatter.format(Calendar.getInstance().getTime());
            key = "send_mainarea_message" + MTK_Logic.znq_send_message;
        }
    }
    
    public static void qmj_setrolehp(final String sid) {
        if (SanGuoUtil.is_qmj()) {
            final UserRole ur = User.getUserManagerCache(sid).getUserRole();
            if (ur.getSinew() > 0) {
                User.setRoleHp(ur.getId(), User.getMaxHp(sid));
                User.setCacheHp(sid, User.getMaxHp(sid));
            }
        }
    }
    
    public static void qmj_setrolehp(final FightAtt fightatt) {
        if (SanGuoUtil.is_qmj()) {
            if (fightatt.getObjectType() == 1) {
                fightatt.setHp(User.getMaxHp(fightatt.getSid()));
            }
            else {
                final CortegeBean cortegebean = CortegeLogic.getMyCortege(fightatt.getMasterId(), fightatt.getRoleid());
                if (cortegebean != null) {
                    final int MaxHp = Formulary.calcNpcMaxHp(0, fightatt.getLvl(), cortegebean.getHp_p(), cortegebean.getCzl(), cortegebean.getHp_ini());
                    fightatt.setHp(MaxHp);
                }
            }
        }
    }
    
    public static Integer get_hd_state(final long skyid) {
        Integer state = 0;
        final String key = "get_hd_state |" + skyid;
        if ((state = (Integer)PermanentCache.getInstance().getCacheObject(key)) == null) {
            state = MTK_DAO.get_hd_state(skyid);
            PermanentCache.getInstance().putCacheObject(key, (Object)state);
        }
        return state;
    }
    
    public static void clear_hd_state(final long skyid) {
        final String key = "get_hd_state |" + skyid;
        PermanentCache.getInstance().terminateCacheObject(key);
    }
    
    public static void update_hd_state(final long skyid, final int roleid, final int subid) {
        final int state = get_hd_state(skyid);
        if (state == 0) {
            final int r = MTK_DAO.update_hd_state(skyid, roleid, subid, 1);
            if (r == 1) {
                Goods_Logic.userAddGoods(roleid, 151, 5, 90);
            }
        }
    }
    
    public static ArrayList<VoteCountBean> getVoteCount() {
        ArrayList<VoteCountBean> list = null;
        final String key = "getvotecount";
        if ((list = (ArrayList<VoteCountBean>)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            list = (ArrayList<VoteCountBean>)MTK_DAO.getVoteCount();
            FluctuantCache.getInstance().putCacheObject(key, (Object)list);
        }
        return list;
    }
    
    public static int updateVoteCount(final int roleid, final int id) {
        final int rtn = MTK_DAO.updateVoteCount(id);
        MTK_DAO.insertVote(roleid);
        final String key = "getvotecount";
        FluctuantCache.getInstance().terminateCacheObject(key);
        return rtn;
    }
    
    public static Integer GetFeastPresentCount(final int roleid, final int month, final int day, final int gid) {
        Integer rtn = 0;
        final String key = "GetFeastPresentCount |" + roleid + "|" + month + "|" + day + "|" + gid;
        if ((rtn = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            rtn = MTK_DAO.GetFeastPresentCount(roleid, month, day, gid);
            FluctuantCache.getInstance().putCacheObject(key, (Object)rtn);
        }
        return rtn;
    }
    
    public static void ClearFeastPresentCount(final int roleid, final int month, final int day, final int gid) {
        final String key = "GetFeastPresentCount |" + roleid + "|" + month + "|" + day + "|" + gid;
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static int insertFeastPresentLogs(final int roleid, final int month, final int day, final int gid) {
        ClearFeastPresentCount(roleid, month, day, gid);
        final int rtn = MTK_DAO.insertFeastPresentLogs(roleid, month, day, gid);
        return rtn;
    }
    
    public static int GetFeastPresentUseCount(final int roleid, final int month, final int day, final int gid) {
        Integer rtn = 0;
        final String key = "GetFeastPresentUseCount |" + roleid + "|" + month + "|" + day + "|" + gid;
        if ((rtn = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
            rtn = MTK_DAO.GetFeastPresentUseCount(roleid, month, day, gid);
            FluctuantCache.getInstance().putCacheObject(key, (Object)rtn);
        }
        return rtn;
    }
    
    public static void ClearFeastPresentUseCount(final int roleid, final int month, final int day, final int gid) {
        final String key = "GetFeastPresentUseCount |" + roleid + "|" + month + "|" + day + "|" + gid;
        FluctuantCache.getInstance().terminateCacheObject(key);
    }
    
    public static int UpdateFeastPresentUseCount(final int roleid, final int month, final int day, final int gid) {
        ClearFeastPresentUseCount(roleid, month, day, gid);
        final int rtn = MTK_DAO.UpdateFeastPresentUseCount(roleid, month, day, gid);
        return rtn;
    }
    
    public static void setUserFightstate(final Session ses) {
        final SectPkUser a = SectFightManager.getSectPkUser(ses.getRoleid());
        if (a != null) {
            a.setFight(false);
        }
        final SectPkUser b = Sect_qualification.getSectPkUser(ses.getRoleid());
        if (b != null) {
            b.setFight(false);
        }
        final PlunderUser c = TreasureSessionManager.getPlunderUser(ses.getRoleid());
        if (c != null) {
            c.setFight(false);
        }
        final ChiBiUser d = ChiBiFightManager.getChiBiPkUser(ses.getRoleid());
        if (d != null) {
            d.setFight(false);
        }
        final SectPkUser e = DuelFightManager.getSectPkUser(ses.getRoleid());
        if (e != null) {
            e.setFight(false);
        }
        final ArenaUser f = ArenaSessionManager.getArenaPkUser(ses.getRoleid());
        if (f != null) {
            f.setFight(false);
        }
    }
    
    public static boolean willVideotape(final FightBase fight) {
        return fight.isChiBi() || fight.isArenaPk() || fight.isSectPk() || fight.isSectQualifyPk() || fight.isPlunder() || fight.isSectPk();
    }
}
