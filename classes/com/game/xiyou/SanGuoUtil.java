 package com.game.xiyou;
 
 import com.game.xiyou.bean.Role;
 import com.game.xiyou.bean.SubAreaBean;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.LockDAO;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.VipLogic;
 import com.game.xiyou.manager.Janitor;
 import com.game.xiyou.manager.NPCThread;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.manager.TaskThread;
 import com.game.xiyou.sky_module.SanguoRequest;
 import com.sanguo.Constant;
 import com.sjgo5.wapportal.util.JSPUtils;
 import com.sjgo5.wapportal.util.Tools;
 import java.io.BufferedReader;
 import java.io.IOException;
 import java.io.InputStream;
 import java.io.InputStreamReader;
 import java.io.OutputStreamWriter;
 import java.io.UnsupportedEncodingException;
 import java.net.URL;
 import java.net.URLConnection;
 import java.net.URLDecoder;
 import java.net.URLEncoder;
 import java.text.ParseException;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.Date;
 import java.util.Enumeration;
 import java.util.HashMap;
 import java.util.Hashtable;
 import java.util.Iterator;
 import java.util.Map;
 import java.util.Properties;
 import java.util.Random;
 import java.util.concurrent.ExecutorService;
 import java.util.concurrent.Executors;
 import java.util.regex.Matcher;
 import java.util.regex.Pattern;
 import javax.servlet.http.HttpServletRequest;
 import javax.servlet.http.HttpServletResponse;
 
 public class SanGuoUtil
 {

   public static String APP_NAME = null;
   public static String AREA_THREAD_ID = getAreaTheadID();
   public static boolean AppClose = false;
   public static String AppMessage = "";
   public static int BANK_JINQUAN = 56;
   public static int CAN_AREA_CHAT = 5;
   public static boolean CAN_CREATE_ROLE = true;
   public static boolean CAN_ENTER = true;
   public static boolean CAN_ZZ_ROLE = false;
   public static boolean CARD_PAY_MPK = true;
   public static String[] CHAT_CHANNEL = { "世", "近", "军", "私", "派", "商", "队" };
   public static int CHECK_VIP_UPDATE_TIME = 7;
   public static boolean CLN_CARD_PAY = getCln_Card_pay();
   public static boolean CLN_DX_PAY = getCln_dx_pay();
   public static int City_House_Count = 70;
   public static int DAY_OF_MONTH = 0;
   public static String DB_NAME = Configuration.getInstance().getValue("db_name");
   public static String DB_SKY_MASTER = "jdbc/sky_master";
   public static String DB_XIYOU_186 = "jdbc/xiyou_main";
   public static String DOMAIN_NAME = Configuration.getInstance().getValue("domainname");
   public static boolean DUB_tlz = false;
   public static String[] FIGHT_MODE = { "回合模式", "结果模式" };
   public static String FILE_HTTP_PATH = Configuration.getInstance().getValue("filehttppath");
   public static String FILE_REAL_PATH = Configuration.getInstance().getValue("filerealpath");
   public static String[] FORGE_ARMING_TYPE = { "锻造", "锻造头盔", "锻造项链", "锻造盔甲", "锻造武器", "锻造战靴", "锻造戒指" };
   public static String FORUM_DB_NAME = Configuration.getInstance().getValue("db_name");
   public static String FU_JIA_DB_NAME = "jdbc/fj";
   public static boolean GAME_PENGYOU = false;
   public static boolean GAME_URL_MES = false;
   public static boolean GAME_YOUXIQUAN = false;
   public static final int GHOST_HD_SWITCH_ID = 31;
   public static final int HF_YXQ = 107;
   public static final int HF_YXQ_FUNCTION = 108;
   public static int[] HOMEPLACE_SITEID = null;
   public static int HOUR = 0;
   public static String HTTPACCESS = Configuration.getInstance().getValue("httpaccess");
   public static String IMAGES_URL = Configuration.getInstance().getValue("imagesurl");
   public static boolean IMPROVE_SX_JL_SWITCH = false;
   public static String IP = Configuration.getInstance().getValue("ip");
   public static boolean IS_DEBUG = false;
   public static boolean JINQUAN = false;
   private static String LEASE_PAYCODE100 = "30000287752901";
   private static String LEASE_PAYCODE1000 = "30000287752904";
   private static String LEASE_PAYCODE2000 = "30000287752905";
   private static String LEASE_PAYCODE300 = "30000287752902";
   private static String LEASE_PAYCODE3000 = "30000287752906";
   private static String LEASE_PAYCODE500 = "30000287752903";
   public static String LOVER2_KEY = "iqlsdf2kio4mnbi57ewdhey";
   public static String MAINSERVER = Configuration.getInstance().getValue("mainserver");
   public static int MINUTE = 0;
   public static boolean MONEY_CHECK = false;
   public static boolean MONEY_CONTROL = false;
   public static int MONTH = 0;
   public static boolean NEW_AREA_CZ_PRIZE = true;
   public static boolean NEW_PLAYER_GIFTBAG = true;
   public static int ONLINE_LOG_TIME = getOnline_Log_Time();
   public static final int PHONE_CJ_NPC = 98;
   public static final int PHONE_KJ_NPC = 97;
   public static String REGISTER_PHONE = Configuration.getInstance().getValue("register_phone");
   public static String RELOAD_SITE_NPC = Configuration.getInstance().getValue("reloadsitenpc");
   public static int ROLE_LVL_LIMIT = 40;
   public static int ROLE_SET_LVL_LIMIT = 40;
   public static int SAMPLE_DST_ID = getSAMPLE_MODULE_ID();
   public static int SAVE_ROLE_LOGON_LOG = 1;
   public static String[] SHOWIMG = { "开", "关" };
   public static int SKY_CZ_CARD_HD_ID = 1;
   public static boolean SKY_ZNQ_KJED = false;
   public static boolean SKY_ZNQ_KJING = true;
   public static int SUBAREA_ID = getSubAreaId();
   public static String SUBAREA_NAME = getSubarea_Name();
   public static final int SUBAREA_TP = 86;
   public static int SUB_AREA_ONLINE_LIMIT = getOnline_Limit();
   public static boolean SYS_IS_BUSY = false;
   public static boolean Sns_push_newrole = true;
   public static String TEAMPIDWORD = Configuration.getInstance().getValue("tempidword");
   public static final int TRAINING_FREE_SWITCH_ID = 30;
   public static boolean TRANSFORM_TQ = false;
   public static final int UPGAME = 87;
   public static int USER_DOWNLINE = 0;
   public static String USER_MANAGER = "UserManager";
   public static int USER_ONLINE = 1;
   public static int VIP_LVL_LIMIT = 3;
   public static String WAPNAME = Configuration.getInstance().getValue("wapname");
   public static boolean WBZS = true;
   private static String XIYOU_DOMAIN = Configuration.getInstance().getValue("domain");
   public static int YEAR = 0;
   public static Date YXHD_MIN_DATE = new Date(111, 0, 28);
   public static long YXHD_MIN_SKYID = 162869600L;
   public static String callback_domain_name = "hfxy.17hf.cn";
   public static String alipay_callback_url2 = "http://" + callback_domain_name + "/xiyou_main/jsp/porta/alipay/callback2.jsp";
   public static String alipay_callback_url2_new = "http://" + callback_domain_name + "/xiyou_main/jsp/porta/alipay/callbak1w.jsp";
   public static String alipay_callback_url_YDMM = "http://" + callback_domain_name + "/xiyou_main/jsp/porta/alipay/callback2.jsp";
   public static String alipay_callback_url_YDMM_new = "http://" + callback_domain_name + "/xiyou_main/jsp/porta/alipay/callback2new.jsp";
   public static String alipay_callback_url_ydjd = "http://" + callback_domain_name + "/xiyou_main/jsp/porta/alipay/callback2.jsp";
   public static boolean bingingPhone = true;
   public static ArrayList<Integer> bsList = new ArrayList();
   public static ExecutorService cachedThreadPool = Executors.newCachedThreadPool();
   public static boolean can_fightpower = true;
   public static int client_ver = 100;
   public static HashMap<String, Integer> errCount = new HashMap();
   public static int fight_video_cln_ver = 200;
   public static int fjxfs_count_limit = 20;
   public static boolean hasZhuan = false;
   public static final boolean has_AES = true;
   public static boolean has_MAF_ChiBi = false;
   public static boolean has_MAF_Religion = false;
   public static boolean has_MAF_Single = false;
   public static boolean has_MAF_Single_test = false;
   public static boolean has_NEWPLAYER_ATTENTION = false;
   public static boolean has_NEWPLAYER_HELP = true;
   public static boolean has_SEND_FEED = false;
   public static boolean has_UPGAME = true;
   public static boolean has_Validate_Lock = false;
   public static boolean has_bank_999 = false;
   public static boolean has_chibidou = true;
   public static boolean has_gsds = false;
   public static boolean has_horse = false;
   public static boolean has_horse_train_half_price = true;
   public static boolean has_mercenary = true;
   public static boolean has_pay_szf = true;
   public static boolean has_question = true;
   public static boolean has_shaizi = false;
   public static boolean has_suipian = false;
   public static boolean has_xidianshizhe = false;
   public static boolean has_xiyoukill = false;
   public static boolean has_yj = true;
   public static int hd_exp_ed = 24;
   public static boolean hd_exp_enb = false;
   public static int hd_exp_rnd = 10;
   public static int hd_exp_st = 20;
   public static int hd_exp_timeout = 300000;
   private static Janitor janitor;
   public static Thread janitor_Thread;
   public static int[] lingpai_id = { 412, 413, 414, 415 };
   public static int[][] lingpai_npcid = { { 1476 }, { 1477 }, { 1479, 1480, 1481, 1482, 1483, 1484, 1485, 1486, 1487, 1488, 1489, 1490 }, { 1494, 1495, 1496, 1497, 1498, 1499 } };
   private static Object lock = new Object();
   public static HashMap<String, Long> lockTime = new HashMap();
   public static long[] manager_id = { 118970973L, 122504961L };
   public static String motong_gamecode = "2201";
   public static String motong_gameid = "10102";
   private static NPCThread npcthread;
   public static Thread npcthread_Thread;
   public static boolean online_1hr_jl = false;
   public static String page_app_id = "wx9c16a7ec28d7f1ea";
   public static String page_app_key = "Manlewangluo20210226longningzi66";
   public static String page_callback_url = "https://" + callback_domain_name + "/jsp/porta/page_pay/";
   public static String page_mch_id = "1606772656";
   public static String page_pay_url = "https://api.mch.weixin.qq.com/pay/unifiedorder";
   private static Pattern pattern = null;
   private static Random f3rd = new Random();
   public static boolean religion_invite = false;
   public static boolean save_user_ip = true;
   public static int[] sdk_channel = { 10, 11, 12, 119, 291, 350, 354, 355, 356, 358, 359, 366, 357, 358, 907, 194, 904, 905, 946, 947, 948, 949, 950, 951, 953, 954, 955, 956, 362, 182, 183, 296, 360 };
   public static Hashtable<String, Integer> sendPhone = new Hashtable();
   public static int ser_ver = 225;
   public static boolean set_lx_button = true;
   public static boolean set_sjzc = true;
   private static TaskThread taskthread;
   public static Thread taskthread_Thread;
   public static boolean temple_zc = false;
   public static boolean tlz_add2 = false;
   public static Hashtable<String, Long[]> userid_login_fail_info = new Hashtable();
   static String[] weekDays = { "周日", "周一", "周二", "周三", "周四", "周五", "周六" };
   public static String weixin_callback_url = "http:///xiyou_main/jsp/porta/weixin/callback.jsp";
   public static String weixin_callback_url_YDMM = "http://" + callback_domain_name + "/xiyou_main/jsp/porta/weixin/callback.jsp";
   public static String weixin_callback_url_YDMM231 = "http://" + callback_domain_name + "/xiyou_main/jsp/porta/weixin/callback231.jsp";
   public static String weixin_callback_url_zy = "http://" + callback_domain_name + "/xiyou_main/jsp/porta/weixin/";
   public static String wx_zy_appid = "wx9c16a7ec28d7f1ea";
   public static String wx_zy_key = "Manlewangluo20210226longningzi66";
   public static String wx_zy_mchid = "1606772656";
   public static String wxsgame_app_key = "Manlewangluo20210226longningzi66";
   public static String wxsgame_appid = "wx9c16a7ec28d7f1ea";
   public static int wxsgame_isSandbox = 0;
   public static String wxsgame_offer_id = "1450021448";
   public static String wxsgame_org_loc = "&org_loc=/cgi-bin/midas/";
   public static String wxsgame_secret = "981d507a5b91bf7774b02a5293e6ae4d";
   public static String wxsgame_url = "https://api.weixin.qq.com/cgi-bin/midas/pay?access_token=";
   public static boolean xin_nian_song_lihe = false;
   public static boolean ydmm_huafei = false;
   public static boolean ydmm_zhifubao = true;
   public static String zf_90OL_key = "san8913a35gm";
   public static boolean zh_qly = false;
   public static Date zq28hd_date = new Date(110, 7, 28);
 
   public static void initDay()
   {
     Calendar calendar = Calendar.getInstance();
     DAY_OF_MONTH = calendar.get(5);
     MONTH = calendar.get(2);
     YEAR = calendar.get(1);
     HOUR = calendar.get(11);
     MINUTE = calendar.get(12);
   }
 
   public static boolean is_fhj() {
     return false;
   }
 
   public static boolean is_yrj() {
     if ((DAY_OF_MONTH < 1) || (DAY_OF_MONTH > 3) || (MONTH != 3)) {
       return false;
     }
     return true;
   }
 
   public static boolean is_qmj() {
     if ((DAY_OF_MONTH < 5) || (DAY_OF_MONTH > 8) || (MONTH != 3)) {
       return false;
     }
     return true;
   }
 
   public static boolean is_61() {
     if ((DAY_OF_MONTH == 1) && (MONTH == 5)) {
       return true;
     }
     return false;
   }
 
   public static boolean is_61_63() {
     return false;
   }
 
   public static boolean is_dwj() {
     if ((DAY_OF_MONTH < 6) || (DAY_OF_MONTH > 8) || (MONTH != 5)) {
       return false;
     }
     return true;
   }
 
   public static boolean is_yd() {
     return false;
   }
 
   public static boolean is_sgznq() {
     if ((DAY_OF_MONTH < 18) || (DAY_OF_MONTH > 28) || (MONTH != 2)) {
       return false;
     }
     return true;
   }
 
   public static boolean is_sgznq2() {
     if ((DAY_OF_MONTH < 21) || (DAY_OF_MONTH > 28) || (MONTH != 2)) {
       return false;
     }
     return true;
   }
 
   public static boolean is_sgznq3() {
     return false;
   }
 
   public static boolean is_cj_skb() {
     return false;
   }
 
   public static boolean is_318() {
     if ((DAY_OF_MONTH == 18) && (MONTH == 2)) {
       return true;
     }
     return false;
   }
 
   public static boolean is_sky_ggk() {
     if ((DAY_OF_MONTH < 4) || (DAY_OF_MONTH > 20) || (MONTH != 3)) {
       return false;
     }
     return true;
   }
 
   public static boolean is_sky_ggk_sz() {
     if ((DAY_OF_MONTH < 4) || (DAY_OF_MONTH > 23) || (MONTH != 3)) {
       return false;
     }
     return true;
   }
 
   public static boolean is_sky_ggk_kj() {
     if ((DAY_OF_MONTH < 24) || (DAY_OF_MONTH > 26) || (MONTH != 3)) {
       return false;
     }
     return true;
   }
 
   public static boolean is_cj_smp_card() {
     return false;
   }
 
   public static boolean is_smsz() {
     if ((DAY_OF_MONTH < 23) || (DAY_OF_MONTH > 29) || (MONTH != 4)) {
       return false;
     }
     return true;
   }
 
   public static int getDay() {
     return DAY_OF_MONTH;
   }
 
   public static String getMainAreaDbName() {
     String rtn = DB_NAME;
     try {
       return Configuration.getInstance().getValue("mainareadbname"); } catch (Exception e) {
     }
     return rtn;
   }
 
   public static String getMigrationXmlPath()
   {
     try {
       return Configuration.getInstance().getValue("migration"); } catch (Exception e) {
     }
     return "";
   }
 
   public static String getMultiarea_url()
   {
     try {
       return Configuration.getInstance().getValue("multiarea_url"); } catch (Exception e) {
     }
     return "";
   }
 
   public static boolean isTK()
   {
     return true;
   }
 
   public static String getAreaTheadID() {
     try {
       return Configuration.getInstance().getValue("subarea_thread"); } catch (Exception e) {
     }
     return "1";
   }
 
   public static int getSubAreaId()
   {
     String rtn = "0";
     try {
       rtn = Configuration.getInstance().getValue("subarea_id");
     } catch (Exception localException) {
     }
     return Tools.getInt(rtn);
   }
 
   public static String getSubAreaKey() {
     try {
       return Configuration.getInstance().getValue("subarea_key"); } catch (Exception e) {
     }
     return "0";
   }
 
   public static int getHomePlace()
   {
     String rtn = "4";
     try {
       rtn = Configuration.getInstance().getValue("homeplace");
     } catch (Exception localException) {
     }
     return Tools.getInt(rtn);
   }
 
   public static String getSubAreaAppUrl() {
     try {
       return Configuration.getInstance().getValue("subarea_appurl"); } catch (Exception e) {
     }
     return "/subarea";
   }
 
   public static String getSkyReturnUrl()
   {
     try {
       return Configuration.getInstance().getValue("skyreturnurl"); } catch (Exception e) {
     }
     return "";
   }
 
   public static String getOkReturnUrl()
   {
     try {
       return Configuration.getInstance().getValue("okreturnurl"); } catch (Exception e) {
     }
     return "";
   }
 
   public static boolean isBookMarkUsable()
   {
     String str = "true";
     try {
       str = Configuration.getInstance().getValue("bookmarkusable");
     } catch (Exception localException) {
     }
     return str.equals("true");
   }
 
   public static boolean isMainServer() {
     if (MAINSERVER.equals("true")) {
       return true;
     }
     return false;
   }
 
   public static String getSGDomain() {
     return XIYOU_DOMAIN;
   }
 
   public static boolean isNumericWord(String str) {
     if (!Pattern.compile("[a-zA-Z0-9]*").matcher(str).matches()) {
       return false;
     }
     return true;
   }
 
   public static boolean isNumer(String str) {
     try {
       if (!Pattern.compile("[0-9]*").matcher(str).matches()) {
         return false;
       }
       return true; } catch (Exception e) {
     }
     return false;
   }
 
   public static boolean isPhoneNum(String str)
   {
     boolean flag = false;
     try {
       if ((str.startsWith("1")) && (isNumer(str)) && (str.trim().length() < 15) && (str.trim().length() > 10)) {
         flag = true;
       }
       boolean z = flag;
       return flag; } catch (Exception e) {
     }
     return false;
   }
 
   public static String getWeekOfDate(Date dt)
   {
     Calendar cal = Calendar.getInstance();
     cal.setTime(dt);
     int w = cal.get(7) - 1;
     if (w < 0) {
       w = 0;
     }
     return weekDays[w];
   }
 
   public static int getChatShowLineMode(HttpServletRequest request) {
     return Tools.getInt(JSPUtils.getCookie(request, "ChatShowLineMode"));
   }
 
   public static void setChatShowLineMode(HttpServletResponse response, int mode) {
     JSPUtils.addCookie(response, "ChatShowLineMode", String.valueOf(mode), 315360000);
   }
 
   public static String getSubAreaMD5String(String user_id, String timestamp, int merchant_id, String subarea_key, String game_id, String subarea_id) {
     return MD5.MD5Encode("subarea.enter?user-id=" + user_id + "&timestamp=" + timestamp + "&merchant-id=" + merchant_id + "&subarea-key=" + subarea_key + "&game_id=" + game_id + "&subarea_id=" + subarea_id).toLowerCase();
   }
 
   public static void initThread(String serverName) {
     synchronized (lock) {
       if ((!Constant.isThreadInit(AREA_THREAD_ID)) && (HTTPACCESS.indexOf(serverName) >= 0)) {
         Constant.setThreadInit(AREA_THREAD_ID);
         if (janitor == null) {
           janitor = new Janitor();
           janitor_Thread = new Thread(janitor);
           janitor_Thread.start();
         }
         if (taskthread == null) {
           taskthread = new TaskThread();
           taskthread_Thread = new Thread(taskthread);
           taskthread_Thread.start();
         }
         if (npcthread == null) {
           npcthread = new NPCThread();
           npcthread_Thread = new Thread(npcthread);
           npcthread_Thread.start();
         }
       }
     }
   }
 
   public static String getLeavingTime(String str) {
     String showtimestr = "";
     try {
       String foottime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Calendar.getInstance().getTime());
       SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
       long l = df.parse(str).getTime() - df.parse(foottime).getTime();
       long day = l / 86400000L;
       long hour = l / 3600000L - 24L * day;
       long min = l / 60000L - 24L * day * 60L - 60L * hour;
       long s = l / 1000L - 24L * day * 60L * 60L - 60L * hour * 60L - 60L * min;
       if (day > 0L) {
         showtimestr = String.valueOf(showtimestr) + day + "天";
       }
       if (hour > 0L) {
         showtimestr = String.valueOf(showtimestr) + hour + "小时";
       }
       if (min > 0L) {
         showtimestr = String.valueOf(showtimestr) + min + "分";
       }
       if (s > 0L) {
         return String.valueOf(showtimestr) + s + "秒";
       }
       return showtimestr; } catch (Exception e) {
     }
     return showtimestr;
   }
 
   public static String replaceChatFace(String str)
   {
     for (int i = 30; i > 0; i--) {
       str = Pattern.compile(String.valueOf("#") + String.valueOf(i)).matcher(str).replaceAll("<img src='" + IMAGES_URL + "/chatface/0" + String.valueOf(i) + ".gif' alt='[表情]'/>");
     }
     return str;
   }
 
   public static String replaceParaValue(String content, String para) {
     if (content != null) {
       return content.replaceAll("paravalue", para);
     }
     return content;
   }
 
   public static String getRandStr(int len) {
     Random rand = new Random();
     String str = new String();
     for (int i = 0; i < len; i++) {
       str = String.valueOf(str) + "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-_".charAt(rand.nextInt("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-_".length()));
     }
     return str;
   }
 
   public static void setChatType(HttpServletResponse response, int type) {
     JSPUtils.addCookie(response, "setChatType", String.valueOf(type), 315360000);
   }
 
   public static int getChatType(HttpServletRequest request) {
     int num = Tools.getInt(JSPUtils.getCookie(request, "setChatType"));
     if (num <= 0) {
       return 1;
     }
     return num;
   }
 
   public static int getRan(int n) {
     return f3rd.nextInt(n);
   }
 
   public static String getContentUrl(String title, String url) {
     return "[url=" + getSGDomain() + "/" + url + "]" + title + "[/url]";
   }
 
   public static String formatAll(String str, String name, String para) {
     return replaceIp(formatBr(formatUbbUrl(formatName(formatImg(str), name), para)), XIYOU_DOMAIN);
   }
 
   public static String formatName(String str, String name) {
     if ((name == null) || (name.length() <= 0)) {
       return str;
     }
     return str.replaceAll("\\[username\\]", name);
   }
 
   public static String replaceIp(String str, String ip) {
     if ((str == null) || (str.length() <= 0)) {
       return str;
     }
     return str.replaceAll("%ip", ip);
   }
 
   public static String formatBr(String str) {
     if (str != null) {
       return Pattern.compile("///").matcher(str).replaceAll("<br/>");
     }
     return str;
   }
 
   public static String formatUbbUrl(String str, String sid)
   {
     if ((str != null) && (str.length() > 0)) {
       while (true) {
         int begin = str.indexOf("[url=");
         int end;
         if ((begin < 0) || ((end = str.indexOf("[/url]")) <= begin)) {
           break;
         }
         String temp = Pattern.compile("\\]").matcher(Pattern.compile("\\[/url\\]").matcher(Pattern.compile("\\[url=").matcher(str.substring(begin, end + 6)).replaceAll("<a href='")).replaceAll("</a>")).replaceFirst("'>");
         if ((sid != null) && (!sid.equals("null"))) {
           temp = Pattern.compile("para=").matcher(temp).replaceAll("para=" + sid);
         }
         str = String.valueOf(str.substring(0, begin)) + temp + str.substring(end + 6);
       }
     }
     return str;
   }
 
   public static String formatUrl(String str, String para) {
     if ((str == null) || (str.indexOf("[url=") < 0)) {
       return str;
     }
     int index = str.indexOf("[url=");
     int end = str.indexOf("]", index);
     int end_1 = str.indexOf("[/url]", end);
     if ((index < 0) || (end <= index) || (end_1 <= end)) {
       return str;
     }
     String str2 = Pattern.compile("\\]").matcher(Pattern.compile("\\[/url\\]").matcher(Pattern.compile("\\[url=").matcher(str).replaceAll("<a href='")).replaceAll("</a>")).replaceAll("'>");
     if ((para == null) || (para.equals("null"))) {
       return str2;
     }
     return Pattern.compile("para=").matcher(str2).replaceAll("para=" + para);
   }
 
   public static String formatUrlForFremdness(String str) {
     String rtn = str;
     if ((str == null) || (str.indexOf("[url=") < 0)) {
       return rtn;
     }
     int index = str.indexOf("[url=");
     int end = str.indexOf("]", index);
     int end_1 = str.indexOf("[/url]", end);
     if ((index < 0) || (end <= index) || (end_1 <= end)) {
       return rtn;
     }
     return String.valueOf(str.substring(0, index)) + str.substring(end + 1, end_1) + str.substring(end_1 + 6);
   }
 
   public static String formatImg(String str) {
     if ((str == null) || (str.indexOf("&lt;img=") < 0)) {
       return str;
     }
     int index = str.indexOf("&lt;img=");
     int end = str.indexOf("&gt;", index);
     if ((index < 0) || (end <= index)) {
       return str;
     }
     return Pattern.compile("&gt;").matcher(Pattern.compile("&gt;").matcher(Pattern.compile("&lt;img=").matcher(str).replaceAll("<img src='")).replaceAll("' alt='.'/>")).replaceAll("'");
   }
 
   public static long formatStrDate(String strdate) {
     try {
       return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(strdate).getTime(); } catch (Exception e) {
     }
     return 0L;
   }
 
   public static int floatToint(float a)
   {
     return Math.round(a);
   }
 
   public static boolean isPcAccess(String ip) {
     if (ip == null) {
       return false;
     }
     long ipaddr = Tools.getLong(ip.replace(".", "").substring(0, 6));
     if (((ipaddr == 211103L) || (ipaddr == 211131L) || (ipaddr == 211132L) || (ipaddr == 211133L) || (ipaddr == 211134L) || (ipaddr == 211135L) || (ipaddr >= 211136L)) && ((ipaddr <= 211143L) || (ipaddr >= 218200L)) && ((ipaddr <= 218207L) || (ipaddr >= 221130L)) && ((ipaddr <= 221131L) || (ipaddr >= 221176L)) && (ipaddr <= 221183L)) {
       return false;
     }
     return true;
   }
 
   public static boolean isPcAccess(HttpServletRequest request) {
     return isPcAccess(request.getRemoteAddr());
   }
 
   public static String getRandDigit(int len) {
     Random rand = new Random();
     String str = new String();
     for (int i = 0; i < len; i++) {
       str = String.valueOf(str) + "1234567890".charAt(rand.nextInt("1234567890".length()));
     }
     return str;
   }
 
   public static String PostData(String remoteurl, String content) {
     StringBuffer sb = new StringBuffer();
     try {
       URLConnection conn = new URL(remoteurl).openConnection();
       conn.setDoOutput(true);
       OutputStreamWriter out = new OutputStreamWriter(conn.getOutputStream());
       out.write(content);
       out.flush();
       out.close();
       BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
       while (true) {
         String line = reader.readLine();
         if (line == null) {
           break;
         }
         sb.append(line);
       }
     } catch (Exception localException) {
     }
     return sb.toString();
   }
 
   static String formatString(String str) {
     if (str == null) {
       return "";
     }
     return str;
   }
 
   public static String getSubAreaUrl(int subarea_id, int game_id, int user_id, String timestamp, int cid, String active) {
     SubAreaBean bean = SanGuoLogic.getSubAreaById(subarea_id);
     if (bean == null) {
       return "";
     }
     if (subarea_id == 1)
       return "http://" + bean.getIp() + "/subarea/subarea.enter?verify-string=" + getSubAreaMD5String(String.valueOf(user_id), timestamp, cid, bean.getKey(), String.valueOf(game_id), String.valueOf(subarea_id)) + "&amp;subarea-id=" + subarea_id + "&amp;game-id=" + game_id + "&amp;user-id=" + user_id + "&amp;timestamp=" + timestamp + "&amp;merchant-id=" + cid + "&amp;active=" + active;
     if (subarea_id == 3)
       return "http://" + bean.getIp() + "/xiyou_wu/subarea.enter?verify-string=" + getSubAreaMD5String(String.valueOf(user_id), timestamp, cid, bean.getKey(), String.valueOf(game_id), String.valueOf(subarea_id)) + "&amp;subarea-id=" + subarea_id + "&amp;game-id=" + game_id + "&amp;user-id=" + user_id + "&amp;timestamp=" + timestamp + "&amp;merchant-id=" + cid + "&amp;active=" + active;
     if (subarea_id == 7)
       return "http://" + bean.getIp() + "/xiyou_wu/subarea.enter?verify-string=" + getSubAreaMD5String(String.valueOf(user_id), timestamp, cid, bean.getKey(), String.valueOf(game_id), String.valueOf(subarea_id)) + "&amp;subarea-id=" + subarea_id + "&amp;game-id=" + game_id + "&amp;user-id=" + user_id + "&amp;timestamp=" + timestamp + "&amp;merchant-id=" + cid + "&amp;active=" + active;
     if (subarea_id != 6) {
       return "";
     }
     return "http://" + bean.getIp() + "/subarea_3zy/subarea.enter?verify-string=" + getSubAreaMD5String(String.valueOf(user_id), timestamp, cid, bean.getKey(), String.valueOf(game_id), String.valueOf(subarea_id)) + "&amp;subarea-id=" + subarea_id + "&amp;game-id=" + game_id + "&amp;user-id=" + user_id + "&amp;timestamp=" + timestamp + "&amp;merchant-id=" + cid + "&amp;active=" + active;
   }
 
   public static String getSubAreaForward(int subarea_id, int game_id, int user_id, String timestamp, int cid, String active)
   {
     SubAreaBean bean = SanGuoLogic.getSubAreaById(subarea_id);
     if (bean == null) {
       return "";
     }
     return String.valueOf(bean.getSubareaurl()) + "/subarea.enter?verify-string=" + getSubAreaMD5String(String.valueOf(user_id), timestamp, cid, bean.getKey(), String.valueOf(game_id), String.valueOf(subarea_id)) + "&subarea-id=" + subarea_id + "&game-id=" + game_id + "&user-id=" + user_id + "&timestamp=" + timestamp + "&merchant-id=" + cid + "&active=" + active;
   }
 
   public static Session getSessionFromSubareaVerify(HttpServletRequest request)
   {
     String user_id = formatString(request.getParameter("user-id"));
     String verify_string = formatString(request.getParameter("verify-string"));
     String timestamp = formatString(request.getParameter("timestamp"));
     String merchant_id = formatString(request.getParameter("merchant-id"));
     String game_id = formatString(request.getParameter("game-id"));
     String subarea_id = formatString(request.getParameter("subarea-id"));
     SubAreaBean bean;
     if ((Tools.getInt(subarea_id) <= 0) || ((bean = SanGuoLogic.getSubAreaById(Tools.getInt(subarea_id))) == null) || (user_id.length() <= 0) || (verify_string.length() <= 0) || (!verify_string.equals(getSubAreaMD5String(user_id, timestamp, Tools.getInt(merchant_id), bean.getKey(), game_id, subarea_id))))
       return null;
     
     return Session.getSessionBySid(RoleDAO.getSidByUserId(Tools.getInt(user_id)));
   }
 
   public static void post90olRegister(String userid, int rtcode) {
     try {
       String str = HttpUtils.URLPost("http://90ol.com/gameplaf/autoreg/back.asp", "userid=" + userid + "&rtcode=" + rtcode + "&verifycode=" + MD5.MD5Encode(new StringBuilder().append(String.valueOf(userid)).append(zf_90OL_key).append(String.valueOf(rtcode)).toString()).toUpperCase());
     } catch (IOException localIOException1) {
     }
   }
 
   public static String URLEncode(String url) {
     try {
       return URLEncoder.encode(url, "utf-8"); } catch (UnsupportedEncodingException e) {
     }
     return url;
   }
 
   public static String URLDecoder(String url)
   {
     try {
       return URLDecoder.decode(url, "utf-8"); } catch (UnsupportedEncodingException e) {
     }
     return url;
   }
 
   public static int getOnlineCount()
   {
     return Constant.getOlineCount(AREA_THREAD_ID);
   }
 
   public static int getSAMPLE_MODULE_ID() {
     try {
       String tmp = Configuration.getInstance().getValue("s_dst_id");
       if (tmp.indexOf("x") > 0) {
         tmp = tmp.replaceAll("0x", "");
       }
       return Integer.valueOf(tmp, 16).intValue(); } catch (Exception e) {
     }
     return 24913;
   }
 
   public static int getOnline_Limit()
   {
     try {
       return Integer.valueOf(Configuration.getInstance().getValue("online_limit")).intValue(); } catch (Exception e) {
     }
     return 2000;
   }
 
   public static int getOnline_Log_Time()
   {
     try {
       return Integer.valueOf(Configuration.getInstance().getValue("online_log_time")).intValue() * 1000; } catch (Exception e) {
     }
     return 120000;
   }
 
   public static boolean getCln_dx_pay()
   {
     try {
       return Integer.valueOf(Configuration.getInstance().getValue("cln_dx_pay")).intValue() > 0; } catch (Exception e) {
     }
     return false;
   }
 
   public static boolean getCln_Card_pay()
   {
     try {
       return Integer.valueOf(Configuration.getInstance().getValue("cln_card_pay")).intValue() > 0; } catch (Exception e) {
     }
     return false;
   }
 
   public static String getSubarea_Name()
   {
     String rtn = "";
     try {
       rtn = Configuration.getInstance().getValue("subarea_name");
       return new String(rtn.getBytes("iso-8859-1"), "GBK"); } catch (Exception e) {
     }
     return rtn;
   }
 
   public static int getOpenGame()
   {
     if (has_chibidou);
     return 4430;
   }
 
   public static String convertTime(int second)
   {
     if (second < 10) {
       Object obj = "";
       return "不足10秒";
     }
     int day = second / 60 / 60 / 24;
     int hour = second / 60 / 60;
     int min = second / 60;
     String showtimestr;
    
     if (day > 1) {
       showtimestr = String.valueOf(day) + "天" + second % 86400 / 3600 + "小时";
     }
     else
     {
       
       if (hour > 1) {
         showtimestr = String.valueOf(hour) + "小时";
       }
       else
       {
        
         if (min > 1)
           showtimestr = String.valueOf(min) + "分钟";
         else
           showtimestr = String.valueOf(second) + "秒"; 
       }
     }
     String str = showtimestr;
     return showtimestr;
   }
 
   public static int HYTC_Cid(int cid) {
     if ((cid >= 1) && (cid < 100)) {
       return 1;
     }
     if ((cid >= 100) && (cid < 1000)) {
       return 2;
     }
     if ((cid < 1000) || (cid >= 2000)) {
       return 1;
     }
     return 3;
   }
 
   public static String getAppname() {
     try {
       APP_NAME = Configuration.getInstance().getValue("app_name");
       return APP_NAME;
     } catch (Exception e) {
       e.printStackTrace();
     }return null;
   }
 
   public static boolean isNoEntry()
   {
     try {
       return Integer.valueOf(Configuration.getInstance().getValue("noEntry")).intValue() > 0; } catch (Exception e) {
     }
     return false;
   }
 
   public static String getNoEntryNotice()
   {
     String rtn = "";
     try {
       rtn = Configuration.getInstance().getValue("noEntryNotice");
       return new String(rtn.getBytes("iso-8859-1"), "GBK"); } catch (Exception e) {
     }
     return rtn;
   }
 
   public static boolean is_wsj()
   {
     if (((DAY_OF_MONTH == 31) && (MONTH == 9)) || ((DAY_OF_MONTH == 30) && (MONTH == 9)) || ((DAY_OF_MONTH == 29) && (MONTH == 9))) {
       return true;
     }
     return false;
   }
 
   public static long stringToLong(String str) {
     try {
       return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(str).getTime();
     } catch (ParseException e) {
       e.printStackTrace();
     }return 0L;
   }
 
   public static String longToString(long l)
   {
     return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(l));
   }
 
   public static boolean isBetweenMonthDay(int year, int month, int[] day) {
     Calendar calendar = Calendar.getInstance();
     if ((year != 0) && (calendar.get(1) != year)) {
       return false;
     }
     if ((month != 0) && (calendar.get(2) + 1 != month)) {
       return false;
     }
     int curDay = calendar.get(5);
     if ((day == null) || (day.length <= 0)) {
       return true;
     }
     for (int i : day) {
       if (i == curDay) {
         return true;
       }
     }
     return false;
   }
 
   public static int maxday_of_month(String date) {
     String todayStr = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
     Calendar calendar = Calendar.getInstance();
     calendar.set(Integer.parseInt(todayStr.substring(0, 4)), Integer.parseInt(date.substring(0, 2)) - 1, 1);
     return calendar.getActualMaximum(5);
   }
 
   public static Date getChangedBirthday(String creationDate, String birthday) {
     String birth = creationDate.substring(0, 4);
     int month = Integer.parseInt(birthday.substring(0, 2));
     int day = Integer.parseInt(birthday.substring(2, 4));
     Calendar calendar = Calendar.getInstance();
     calendar.set(Integer.parseInt(birth), month - 1, day);
     return calendar.getTime();
   }
 
   public static String ChangeContentWithoutPassword(String content, int roleid) {
     Role lock_bean = LockDAO.getRolePasswordDAO(roleid);
     if ((lock_bean == null) || (lock_bean.getPassword() == null) || (lock_bean.getPassword().equals("")) || (content.indexOf(lock_bean.getPassword()) == -1)) {
       return content;
     }
     return content.replaceAll(lock_bean.getPassword(), "******");
   }
 
   public static int online_role_count(int userId) {
     int count = 0;
     Iterator it = RoleLogic.getUserAllRole(userId).iterator();
     while (it.hasNext()) {
       if (Session.getSession(((UserRole)it.next()).getId()) != null) {
         count++;
       }
     }
     return count;
   }
 
   public static String getCallBack(String para, String callback) {
     String[] callbackStr = callback.split("&");
     Map result = new HashMap();
     for (String split : callbackStr) {
       String[] r = split.split("=");
       if (r.length == 2) {
         result.put(r[0], r[1]);
       }
     }
     return (String)result.get(para);
   }
 
   public static int getMerId() {
     if ((getAppname() == null) || (!getAppname().equals("HYTC"))) {
       return 6;
     }
     return 7;
   }
 
   public static String getPengYouServletUrl() {
     if ((getAppname() == null) || (!getAppname().equals("HYTC"))) {
       return "http://192.168.166.81:8080/game_pengyou/pengyouServlet";
     }
     return "http://kuaqu.17hf.cn/game_pengyou/pengyouServlet";
   }
 
   public static String getHdPengYouServletUrl() {
     if ((getAppname() == null) || (!getAppname().equals("HYTC"))) {
       return "http://192.168.166.81:8080/game_pengyou/pengyouServlet";
     }
     return "http://106.14.242.72:28082/game_pengyou/pengyouServlet";
   }
 
   public static String getDZReqUrl() {
     if ((getAppname() == null) || (!getAppname().equals("HYTC"))) {
       return "http://192.168.166.81:8080/goldcard/dazCard";
     }
     return "http://106.14.242.72:28082/goldcard/dazCard";
   }
 
   public static String getDHReqUrl() {
     if ((getAppname() == null) || (!getAppname().equals("HYTC"))) {
       return "http://192.168.166.81:8080/goldcard/duihCard";
     }
     return "http://106.14.242.72:28082/goldcard/duihCard";
   }
 
   public static boolean checkStringIsChinaese(String str) {
     for (int i = 0; i < str.length(); i++) {
       if (Pattern.matches("[一-龥]", str.substring(i, i + 1))) {
         return true;
       }
     }
     return false;
   }
 
   public static void playerUpgrade_spec_oper(Session ses, int taskid)
   {
     String imei = null;
     try {
       imei = ses.getIMEI();
     } catch (Exception localException) {
     }
     if (imei != null)
       try {
         if ((ses.getCid() == 350) && (imei.length() > 1))
           new SanGuoUtil$SendTaoJin("?adID=64&IMEI=" + imei + "&taskID=" + taskid + "&code=" + MD5.MD5Encode(new StringBuilder().append(String.valueOf("64")).append(",").append(imei).append(",").append(taskid).append(",JAbZa96xi8").toString())).start();
       }
       catch (Exception localException1)
       {
       }
   }
 
   public static void playerUpgrade_spec_oper2(SanguoRequest req, int taskid) {
     try {
       if ((req.getIMEI() != null) && (req.getCid() == 350) && (req.getIMEI().length() > 1)) {
         String imei = req.getIMEI();
         new SanGuoUtil$SendTaoJin("?adID=64&IMEI=" + imei + "&taskID=" + taskid + "&code=" + MD5.MD5Encode(new StringBuilder().append(String.valueOf("64")).append(",").append(imei).append(",").append(taskid).append(",JAbZa96xi8").toString())).start();
       }
     } catch (Exception localException) {
     }
   }
 
   public static boolean playerCanUseBinDingSilver(Session ses) {
     int r = 0;
     UserManager cache = User.getUserManagerCache(ses.getSid());
     if (cache != null) {
       r = cache.getUserRole().getBs_switch();
     }
     if (r == 1) {
       return true;
     }
     if ((User.getLvl(ses.getRoleid()) < 20) || (User.getLvl(ses.getRoleid()) >= 50) || (User.getRoleType(ses.getSid()) >= 10)) {
       return false;
     }
     return true;
   }
 
   public static boolean ifPlayerCanGetBinDingSilver(int role_id) {
     UserRole ur = RoleDAO.getUserRole(role_id);
     if ((ur == null) || (ur.getLvl() >= 50) || (ur.getRoletype() >= 10)) {
       return false;
     }
     return true;
   }
 
   public static boolean canForgingStone(Session ses) {
     if (((User.getTransformTimes(User.getRoleType(ses.getSid())) <= 0) || (User.getLvl(ses.getSid()) < 70)) && (VipLogic.getRoleVipLvlByRoleid(ses.getRoleid()) < 6)) {
       return false;
     }
     return true;
   }
 
   private static void initPattern() {
     StringBuffer patternBuffer = new StringBuffer();
     try {
       InputStream in = SanGuoUtil.class.getClassLoader().getResourceAsStream("key_words.properties");
       if (in != null) {
         Properties property = new Properties();
         property.load(in);
         Enumeration enu = property.propertyNames();
         patternBuffer.append("(");
         while (enu.hasMoreElements()) {
           patternBuffer.append(String.valueOf((String)enu.nextElement()) + "|");
         }
         patternBuffer.deleteCharAt(patternBuffer.length() - 1);
         patternBuffer.append(")");
         pattern = Pattern.compile(patternBuffer.toString());
       }
     } catch (IOException ioEx) {
       ioEx.printStackTrace();
     }
   }
 
   public static boolean checkFilter(String str) {
     initPattern();
     if ((pattern == null) || (!pattern.matcher(str).find())) {
       return false;
     }
     return true;
   }
 
   public static String doFilter(String str) {
     initPattern();
     if (pattern != null) {
       return pattern.matcher(str).replaceAll("***");
     }
     return str;
   }
 
   public static boolean isHFCid(int cid) {
     if ((cid == 100) || (cid == 1000) || (cid == 901)) {
       return true;
     }
     return false;
   }
 
   public static boolean isSDK_channel(int cid) {
     for (int i : sdk_channel) {
       if (cid == i) {
         return true;
       }
     }
     return false;
   }
 
   public static int getYDMMrmb(String paycode) {
     if (paycode.equals(LEASE_PAYCODE100)) {
       return 1;
     }
     if (paycode.equals(LEASE_PAYCODE300)) {
       return 3;
     }
     if (paycode.equals(LEASE_PAYCODE500)) {
       return 5;
     }
     if (paycode.equals(LEASE_PAYCODE1000)) {
       return 10;
     }
     if (paycode.equals(LEASE_PAYCODE2000)) {
       return 20;
     }
     if (paycode.equals(LEASE_PAYCODE3000)) {
       return 30;
     }
     return 1;
   }
 
   public static boolean showPay(String merid, int lvl) {
     int main_userid = 0;
     try {
       main_userid = Integer.valueOf(merid).intValue();
     } catch (Exception localException) {
     }
     if ((!FunctionSettingLogic.getHDStateFromMaster(135)) || (main_userid <= 3309818) || (lvl > 10)) {
       return true;
     }
     return false;
   }
 
   public static String getRealIP(HttpServletRequest request) {
     String ip = request.getHeader("cdn-src-ip");
     if ((ip == null) || (ip.length() == 0) || ("unknown".equalsIgnoreCase(ip))) {
       ip = request.getHeader("x-forwarded-for");
     }
     if ((ip == null) || (ip.length() == 0) || ("unknown".equalsIgnoreCase(ip))) {
       ip = request.getHeader("Proxy-Client-IP");
     }
     if ((ip == null) || (ip.length() == 0) || ("unknown".equalsIgnoreCase(ip))) {
       ip = request.getHeader("WL-Proxy-Client-IP");
     }
     if ((ip == null) || (ip.length() == 0) || ("unknown".equalsIgnoreCase(ip))) {
       ip = request.getHeader("HTTP_CLIENT_IP");
     }
     if ((ip == null) || (ip.length() == 0) || ("unknown".equalsIgnoreCase(ip))) {
       ip = request.getHeader("HTTP_X_FORWARDED_FOR");
     }
     if ((ip == null) || (ip.length() == 0) || ("unknown".equalsIgnoreCase(ip))) {
       return request.getRemoteAddr();
     }
     return ip;
   }
 
   public static int getZFBKey() {
     if ((YEAR != 2021) || (MONTH != 0) || (DAY_OF_MONTH < 8) || (DAY_OF_MONTH >= 11)) {
       return 1;
     }
     return 0;
   }
 
   static
   {
     int[] arrayOfInt = new int[4];
     arrayOfInt[1] = 1;
     arrayOfInt[2] = 2;
     arrayOfInt[3] = 3;
     HOMEPLACE_SITEID = arrayOfInt;
     initDay();
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.SanGuoUtil
 * JD-Core Version:    0.6.2
 */