 package com.game.xiyou.sky_module;
 
 import com.downjoy.common.ui.DownjoyOpenAPIManager;
 import com.game.xiyou.DLMD5;
 import com.game.xiyou.HttpUtils;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.IOSBean;
 import com.game.xiyou.bean.PP_PayBeam;
 import com.game.xiyou.bean.UC_date;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.ht.HTDao;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.db.MTK_DAO;
 import com.game.xiyou.pay.PayDAO;
 import com.game.xiyou.pay.PayUtil;
 import com.game.xiyou.pay.bean.PayDetail;
 import com.game.xiyou.util.Base64;
 import com.game.xiyou.util.Base64_Lenovo;
 import com.game.xiyou.util.DLDES;
 import com.game.xiyou.util.DLPAYMD5;
 import com.game.xiyou.util.JacksonJsonUtil;
 import com.game.xiyou.util.MD5;
 import com.game.xiyou.util.MD5_Lenovo;
 import com.game.xiyou.util.RSAUtil;
 import com.sjgo5.forum.Util;
 import com.sjgo5.forum.bean.UserBean;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import java.io.BufferedInputStream;
 import java.io.BufferedReader;
 import java.io.ByteArrayOutputStream;
 import java.io.DataInputStream;
 import java.io.IOException;
 import java.io.InputStream;
 import java.io.InputStreamReader;
 import java.io.OutputStream;
 import java.io.OutputStreamWriter;
 import java.io.PrintStream;
 import java.io.PrintWriter;
 import java.io.Reader;
 import java.io.StringWriter;
 import java.io.UnsupportedEncodingException;
 import java.io.Writer;
 import java.math.BigInteger;
 import java.net.HttpURLConnection;
 import java.net.URL;
 import java.net.URLEncoder;
 import java.security.InvalidKeyException;
 import java.security.KeyFactory;
 import java.security.NoSuchAlgorithmException;
 import java.security.interfaces.RSAPrivateKey;
 import java.security.interfaces.RSAPublicKey;
 import java.security.spec.InvalidKeySpecException;
 import java.security.spec.X509EncodedKeySpec;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.HashMap;
 import java.util.List;
 import java.util.Map;
 import javax.crypto.Cipher;
 import javax.crypto.IllegalBlockSizeException;
 import javax.crypto.NoSuchPaddingException;
 import net.sf.json.JSONObject;
 import sun.misc.BASE64Decoder;
 import sun.misc.BASE64Encoder;
 
 public class ChannelPassport
 {
   static final String PP_LOGON_STR = "xml_content=<?xml version=\"1.0\" encoding=\"UTF-8\"?><message><request><appid>10087</appid><ppuserid>uuu</ppuserid><password>ppp</password><timestamp>ttt</timestamp><digest>ddd</digest></request></message>";
   static final String PP_LOGON_URL = "http://opi.wappp.com/openapi/openapi_client_login.php";
   static final String PP_LOGON_SUCCESS = "tatus>8000</sta";
   static final String PP_CARD_PAY_STR = "xml_content=<?xml version=\"1.0\" encoding=\"UTF-8\"?><message><request><appid>10087</appid><ppuserid>uuu</ppuserid><money>mmm</money><paytype>ccc</paytype><card_no>nnn</card_no><card_ps>ppp</card_ps><timestamp>ttt</timestamp><digest>ddd</digest><paytransid>ooo</paytransid></request></message>";
   static final String PP_CARD_PAY_URL = "http://opi.wappp.com/openapi/openapi_client_card_recharge.php";
   static final String PP_CARD_PAY_SUCCESS = "tatus>8000</sta";
   static final String PP_CARD_PAY_ORDERID = "<orderid>";
   static final String PP_CARD_PAY_ORDERID2 = "</orderid>";
   static final String PP_CARD_CHECK_STR = "xml_content=<?xml version=\"1.0\" encoding=\"UTF-8\"?><message><request><appid>10087</appid><ppuserid>uuu</ppuserid><orderid>ooo</orderid><ppdou>ppp</ppdou><appmoney>ama</appmoney><timestamp>ttt</timestamp><digest>ddd</digest><paytransid>sgo</paytransid></request></message>";
   static final String PP_CARD_CHECK_URL = "http://opi.wappp.com/openapi/openapi_client_card_pay.php";
   static final String PP_CARD_CHECK_SUCCESS = "tatus>8000</sta";
   static final String PP_CARD_CHECK_WAIT = "tatus>9012</sta";
   static final String PP_CARD_CHECK_ORDERID = "<orderid>";
   static final String PP_CARD_CHECK_ORDERID2 = "</orderid>";
   static final String PP_CARD_CB_STR = "xml_content=<?xml version=\"1.0\" encoding=\"UTF-8\"?><message><request><appid>10087</appid><ppuserid>uuu</ppuserid><orderid>ooo</orderid><ppdou>ppp</ppdou><appmoney>sgm</appmoney><timestamp>ttt</timestamp><digest>ddd</digest><paytransid>sgo</paytransid></request><status>sss</status><result>rrr</result></message>";
   static final String PP_CARD_CB_URL = "http://opi.wappp.com/openapi/openapi_client_card_pay.php";
   static final String PP_CARD_CB_SUCCESS = "<appmoney>mmm</appmoney>";
   static final String PP_CARD_CB_ERROR = "<error>添加失败</error>";
   static final String PP_APP_ID = "10087";
   static final String PP_APP_KEY = "339a4d491738682d5d1289647ec9414e";
   public static final String baoruan_key = "ff770cd0e6bc320da6";
   static final String SUOLE_PAY_CALLBACK_URL = "http://mtk.hanfenggame.com/sanguo_main/jsp/porta/android_suole/paycallback.jsp";
   static final String SUOLE_PAY_SEND_STR = "<?xml version=\"1.0\" encoding=\"GBK\"?><order><usercode>aaaa</usercode><gamecode>1330659835707</gamecode><tradnum>bbbb</tradnum><account>cccc</account><servername>HXSG_ANDROID</servername><pamt>dddd</pamt><checking>eeee</checking></order>";
   static final String SUOLE_PAY_SEND_URL = "http://playpluspay.socogame.com/gameserver/order";
   static final String SUOLE_PAY_SEND_CHECK_SUCCESS = "tatus>1</sta";
   static final String SUOLE_PAY_CONFIRM_STR = "<?xml version=\"1.0\" encoding=\"GBK\"?><order><tradnum>aaaa</tradnum><status>bbbb</status><checking>cccc</checking></order>";
   static final String SUOLE_PAY_CONFIRM_URL = "http://playpluspay.socogame.com/gameserver/confirmOrder";
   static final String SUOLE_PAY_CONFIRM_CHECK_SUCCESS = "result>success</result";
   static final String SUOLE_APP_ID = "1330659835707";
   static final String SUOLE_APP_KEY = "RjUX85CMv32Vr9Jn1ohBGxM1i4pn8PqB";
   static final String SUOLE_SERVERNAME = "HXSG_ANDROID";
   static final String SUOLE_PAY_SEND_STR2 = "<?xml version=\"1.0\" encoding=\"GBK\"?><order><usercode>aaaa</usercode><gamecode>1341823696761</gamecode><tradnum>bbbb</tradnum><account>cccc</account><servername>HXSG_ANDROID</servername><pamt>dddd</pamt><checking>eeee</checking></order>";
   static final String SUOLE_PAY_SEND_URL2 = "http://gamercg.hicloud.com:8090/gameserver/order";
   static final String SUOLE_PAY_CONFIRM_URL2 = "http://gamercg.hicloud.com:8090/gameserver/confirmOrder";
   static final String SUOLE_APP_ID2 = "1341823696761";
   static final String SUOLE_APP_KEY2 = "h56Q2E6gCZ3atsSTJHxdBzj7fRvBFpCE";
   static final String BDDK_LOGON_URL = "http://duokoo.baidu.com/openapi/client/login?";
   static final String BDDK_LOGON_URL_STR = "client_id=ccid&game_id=ggid&user_name=uunn&user_pwd=uupp&client_secret=ccss&Aid=";
   static final String ad_BDDK_LOGON_URL = "http://sdk.m.duoku.com/openapi/sdk/checksession";
   static final String ad_BDDK_LOGON_URL_STR = "appid=ccid&appkey=ggid&uid=uunn&sessionid=uupp&clientsecret=ccss";
   static final String DL189_LOGON_URL = "http://connect.d.cn/open/login.html?";
   static final String DL189_LOGON_URL_STR = "app_id=YOUR_APP_ID&redirect_uri=YOUR_REDIRECT_URI&state=STATE";
   static final String DL189_CID356_LOGON_URL = "http://connect.d.cn/open/member/info?";
   static final String DL189_CID356_APPID = "661";
   static final String DL189_CID356_MERCHANT_ID = "403";
   static final String DL189_CID356_APP_KEY = "fD22FRs7";
   static final String DL189_CID356_PAYMENT_KEY = "OtIie9EghHd2";
   private static DownjoyOpenAPIManager manager = null;
 
   private static com.downjoy.common.crypto.MessageDigest md = null;
 
   private static String djtk = null;
   private static final String ONLINE_ADDRESS = "connect.d.cn";
   private static final int APP_ID = 245;
   private static final String SECRET_KEY = "6mvYGAlR";
   private static final int TIMEOUTMILLS = 100000000;
   static final String BDDK_LOGON_SUCCESS = "\"uid\":\"";
   public static final String BDDK_LOGON_T_UID = "\"uid\":\"";
   public static final String BDDK_LOGON_T_AT = "\"access_token\":\"";
   static final String BDDK_REG_URL = "http://duokoo.baidu.com/openapi/client/register?";
   static final String BDDK_REG_URL_STR = "client_id=ccid&game_id=ggid&user_name=uunn&user_pwd=uupp&client_secret=ccss&Aid=";
   static final String BDDK_CARDPAY_URL = "http://duokoo.baidu.com/openapi/client/duokoo_card_recharge?";
   static final String BDDK_CARDPAY_URL_STR = "client_id=ccid&game_id=ggid&access_token=aatt&card_num=ccnn&card_pwd=ccpp&card_type=cctt&pay_num=ppnn&client_secret=ccss&Aid=";
   static final String BDDK_CARD_PAY_SUCCESS = "\"order_id\":\"";
   static final String BDDK_CARDPAY_R_URL = "http://duokoo.baidu.com/openapi/client/duokoo_card_result?";
   static final String BDDK_CARDPAY_R_URL_STR = "client_id=ccid&game_id=ggid&order_id=ooid&client_secret=ccss&Aid=";
   static final String BDDK_CARD_PAY_R_SUCCESS = "{\"Result\":\"1\"";
   static final String BDDK_CARD_PAY_R_WAIT = "{\"Result\":\"0\"";
   static final String BDDK_CARD_PAY_R_ERROR = "{\"Result\":\"2\"";
   static final String BDDK_KB_R_URL = "http://duokoo.baidu.com/openapi/client/user_account?";
   static final String BDDK_KB_R_URL_STR = "client_id=ccid&game_id=ggid&access_token=aatt&client_secret=ccss&Aid=";
   static final String BDDK_KB_R_SUCCESS = "\"rem_bala\":\"";
   static final String BDDK_KB_R_ERROR = "error_code";
   static final String BDDK_KB_PAY_URL = "http://duokoo.baidu.com/openapi/client/duokoo_user_pay?";
   static final String BDDK_KB_PAY_URL_STR = "client_id=ccid&game_id=ggid&access_token=aatt&price=ppcc&pay_type=2&timestamp=ttmm&client_secret=ccss&Aid=";
   static final String BDDK_KB_PAY_SUCCESS = "\"money\":\"";
   static final String BDDK_KB_PAY_ERROR = "error_code";
   static final String BDDK_APP_CLIENT_ID = "374e6fc0bb85d9884b284f54976f0c8a";
   static final String BDDK_APP_ID = "117";
   static final String BDDK_APP_KEY = "70ebf42c1789829ef2824cf088c258ae";
   static final String BDDK_APP_LOGON_KEY = "zssghfwldk";
   static final String YDMM_ORDER_QUERY_STR = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><Trusted2ServQueryReq><MsgType>Trusted2ServQueryReq</MsgType><Version>1.0.0</Version><AppID>300002877529</AppID><TradeID>aaa</TradeID><OrderType>1</OrderType></Trusted2ServQueryReq>";
   static final String YDMM_ORDER_QUERY_URL = "http://ospd.mmarket.com:8089/trust";
   static final String YDMM_ORDER_PAY_SUCCESS1 = "ReturnCode>0</ReturnCode";
   static final String YDMM_ORDER_PAY_SUCCESS2 = "ReturnCode>5</ReturnCode";
   static final String YDMM_ORDER_PAY_FAIL = "ReturnCode>2</ReturnCode";
   static final String IOS_PP_PAY_URL = "http://platform.25pp.com/index.php?act=pay.send&paytype=9&gameid=ggid&amount=mmm&account=rrr&billno=ooo&cardtype=ttt&cardmoney=mmm&cardnum=nnn&cardpwd=ppp";
   static final String IOS_PP_APP_ID = "81";
   static final String IOS_PP_APP_SUCCESS = "success";
   static final String DL189_CARD_PAY_URL = "http://189hi.cn/189pay2/cutjsp?";
   static final String DL189_CARD_PAY_URL_STR = "mid=254&gid=3&sid=1&uif=uuif%&utp=uutp&uip=uuip&eif=HYTC&cardno=ccardno&cardpwd=ccardpwd&amount=mmm";
   static final String DL189_merchantkey = "!?Nzu||Q";
   static final int UC_gameId = 500169;
   static final int UC_cpId = 583;
   static final String UC_channelId = "2";
   static final int UC_serverId = 1384;
   static final String UC_signKey = "";
   static final String UC_req_URL = "http://sdk.g.uc.cn/ss/ucid";
   static final String UC_NEW_req_URL = "http://sdk.g.uc.cn/ss/";
   static final String UC_apikey = "9ad6aaed513b73148b7d49f70afcfb32";
   static final String UC_BACK_PAY_URL = "http://sdk.g.uc.cn/ss/ucid";
   static final String UC_pay_URL = "http://sdk.g.uc.cn/ss/pay";
   static final String IOS_PP_APP_DEFAULT_PUBLIC_KEY = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAx/cbdQeE1I/c1zGeq7Urux6f4t1P8qrJ8V7VilUlaVd+n8qc6tz1V1MB7SQHl6Y+vxyBlmpUa7Z7gyVkyhE/RcCEIlFFE6Kn7q+3e8Vwd5GBr2tzbwWbKr9FewG8Hm6WHwibQdIhGpqSS08RqLuI4FMjThDxLI6lgEqkRcG2O5xl//6Kh3EcNTABAtWIjgwGNRpjMk2gbXXlcAqHSh3wkrRldHEX++LaClac8yhuPlSUvnJrmaFS3c6yTv9NMKWMkyomMDCHnkVM72iOXdugw0cVreKcrl8Qt/uaY9i7ffL2y3h5KNhNPtmlXjiXbPMWjr73JOq3miTfUuRCVkt8IQIDAQAB";
   static final String ad_BDDK_appid = "291";
   static final String ad_BDDK_appKey = "aca4fb28060998d353913f99fceaccbf";
   static final String ad_BDDK_app_secret = "3fcc82fc11178817190a3c9c7cc6098f";
   private static final String[] hexDigits = { "0", "1", "2", "3", "4", "5", 
     "6", "7", "8", "9", "a", "b", "c", 
     "d", "e", "f" };
   static final String encodingChar = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/ ";
   private static RSAPublicKey publicKey;
   private static RSAPrivateKey privateKey;
   private static final char[] HEX_CHAR = { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f' };
   private static final String IOS_Store_InAppPurchurse_UR_test = "https://sandbox.itunes.apple.com/verifyReceipt";
   private static final String IOS_Store_InAppPurchurse_URL = "https://buy.itunes.apple.com/verifyReceipt";
   private static final String IOS_Store_InAppPurchurse_SUCCESS = "\"status\":0";
   private static final String APPLE_BUNDLE_ID = "com.hytc.xyol-ios";
 
   public static void check_PP_pay()
   {
     try
     {
       ArrayList list = PayDAO.getPP_Pay_list_BDDK1002();
 
       for (PP_PayBeam v : list)
       {
         process_CardPay_Back_1002(v);
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     }
   }
 
   private static void send_PayCard_CallBack_1001(int status, int amount, long pp_orderid, long pp_userid, String sg_orderid)
   {
     String c = "xml_content=<?xml version=\"1.0\" encoding=\"UTF-8\"?><message><request><appid>10087</appid><ppuserid>uuu</ppuserid><orderid>ooo</orderid><ppdou>ppp</ppdou><appmoney>sgm</appmoney><timestamp>ttt</timestamp><digest>ddd</digest><paytransid>sgo</paytransid></request><status>sss</status><result>rrr</result></message>";
 
     String time = System.currentTimeMillis() / 1000L;
     try
     {
       String digest = MD5Encode("10087" + pp_userid + time + "339a4d491738682d5d1289647ec9414e");
 
       c = c.replaceAll("ttt", time);
       c = c.replaceAll("ddd", digest);
       c = c.replaceAll("uuu", pp_userid);
       c = c.replaceAll("ooo", pp_orderid);
       c = c.replaceAll("sss", status);
 
       c = c.replaceAll("ppp", amount / 10);
       c = c.replaceAll("sgm", amount);
       c = c.replaceAll("sgo", sg_orderid);
 
       if (status == 8000)
       {
         String ts = "<appmoney>mmm</appmoney>".replaceAll("mmm", amount);
         c = c.replaceAll("rrr", ts);
       }
       else
       {
         c = c.replaceAll("rrr", "<error>添加失败</error>");
       }
 
       getPageContentFromUrl("http://opi.wappp.com/openapi/openapi_client_card_pay.php", c);
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
   }
 
   public static int process_Login_1001(SanguoRequest req)
   {
     String user = req.getP_str1();
     String password = req.getP_str2();
 
     String sha256Pwd = new com.downjoy.common.crypto.MessageDigest().getDigest(password);
 
     String c = "xml_content=<?xml version=\"1.0\" encoding=\"UTF-8\"?><message><request><appid>10087</appid><ppuserid>uuu</ppuserid><password>ppp</password><timestamp>ttt</timestamp><digest>ddd</digest></request></message>";
 
     String time = System.currentTimeMillis() / 1000L;
 
     return -1;
   }
 
   public static int process_payCard_1001(SanguoRequest req, int card_type, int amount, Session ses, String cardnum, String cardPsw, String orderid, long billid, int roleid)
   {
     int money = amount;
 
     String[] ss = HTDao.getPhone_Pwd_By_Uid_main(Integer.parseInt(ses.getUserBean().getMerchant_user()));
 
     String ppids = ss[3];
     int ppid = 0;
     try {
       ppid = Integer.parseInt(ppids);
     }
     catch (Exception e) {
       e.printStackTrace();
       return -1;
     }
     int paytype = 0;
 
     if (card_type == 10)
     {
       paytype = 0;
     }
     else if (card_type == 16)
     {
       paytype = 1;
     }
 
     try
     {
       String time = System.currentTimeMillis() / 1000L;
       String digest = MD5Encode("10087" + ppid + time + "339a4d491738682d5d1289647ec9414e");
 
       String c = "xml_content=<?xml version=\"1.0\" encoding=\"UTF-8\"?><message><request><appid>10087</appid><ppuserid>uuu</ppuserid><money>mmm</money><paytype>ccc</paytype><card_no>nnn</card_no><card_ps>ppp</card_ps><timestamp>ttt</timestamp><digest>ddd</digest><paytransid>ooo</paytransid></request></message>";
 
       c = c.replaceAll("uuu", ppids);
       c = c.replaceAll("mmm", money);
       c = c.replaceAll("ccc", paytype);
       c = c.replaceAll("nnn", cardnum);
       c = c.replaceAll("ppp", cardPsw);
       c = c.replaceAll("ttt", time);
       c = c.replaceAll("ddd", digest);
       c = c.replaceAll("ooo", orderid);
 
       String r = getPageContentFromUrl("http://opi.wappp.com/openapi/openapi_client_card_recharge.php", c);
 
       if ((r != null) && (r.indexOf("tatus>8000</sta") > -1))
       {
         if (r.indexOf("<orderid>") > -1)
         {
           int i1 = r.indexOf("<orderid>");
           int i2 = r.indexOf("</orderid>");
           String pp_orderStr = r.substring(i1 + "<orderid>".length(), i2);
 
           PayDAO.updateOrder_Userphone(billid, pp_orderStr);
 
           PayDAO.insertPP_Pay(Long.parseLong(pp_orderStr), orderid, money * 100, ppid, 1001, paytype);
 
           return 1;
         }
 
       }
 
     }
     catch (Exception e)
     {
       e.printStackTrace();
 
       String content = "您提交的尾号为:'" + cardnum + "'的充值卡充值失败,请确认充值卡类型和卡号密码.";
       PayDAO.updateOrder_saveCid(billid, -1, "失败", 0, 0, "", money);
 
       ChatLogic.addSystemMessage(roleid, content);
       System.out.println(".....PP......." + orderid + " 订单失败! role_id+" + roleid);
     }
 
     return -1;
   }
 
   public static void process_CardPay_Back_1002(PP_PayBeam v)
   {
     String order_id = v.getS_pp_orderid();
 
     String c = "client_id=ccid&game_id=ggid&order_id=ooid&client_secret=ccss&Aid=";
     try
     {
       String client_secret = MD5("374e6fc0bb85d9884b284f54976f0c8a117" + order_id + "70ebf42c1789829ef2824cf088c258ae");
 
       c = c.replaceAll("ccid", "374e6fc0bb85d9884b284f54976f0c8a");
       c = c.replaceAll("ggid", "117");
       c = c.replaceAll("ooid", order_id);
       c = c.replaceAll("ccss", client_secret);
 
       String r = getPageContentFromUrl("http://duokoo.baidu.com/openapi/client/duokoo_card_result?" + c, "");
 
       if ((r != null) && (r.indexOf("{\"Result\":\"1\"") > -1))
       {
         PayDAO.updatePP_Pay_State_BDDK1002(v.getId(), 1);
 
         String strUrl = "http://hfxy.17hf.cn/xiyou_main/jsp/porta/bddk/paycallback.jsp?result=1&order=" + v.getSg_orderid() + "&money=" + v.getAmount() / 100;
         List responseStr = HttpUtils.URLGet(strUrl);
 
         if (responseStr.size() > 0) responseStr.get(0).toString().indexOf("OK");
 
       }
       else if ((r != null) && (r.indexOf("{\"Result\":\"2\"") > -1))
       {
         PayDAO.updatePP_Pay_State_BDDK1002(v.getId(), -1);
 
         String strUrl = "http://hfxy.17hf.cn/xiyou_main/jsp/porta/bddk/paycallback.jsp?result=9&order=" + v.getSg_orderid() + "&money=" + v.getAmount() / 100;
         HttpUtils.URLGet(strUrl);
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
   }
 
   public static String process_Login_1002(SanguoRequest req)
   {
     String user = req.getP_str1();
     String password = req.getP_str2();
 
     String c = "client_id=ccid&game_id=ggid&user_name=uunn&user_pwd=uupp&client_secret=ccss&Aid=";
     try
     {
       String password_s = dk_Encode(password, "zssghfwldk");
 
       String client_secret = MD5("374e6fc0bb85d9884b284f54976f0c8a117" + user + password_s + "70ebf42c1789829ef2824cf088c258ae");
 
       c = c.replaceAll("ccid", "374e6fc0bb85d9884b284f54976f0c8a");
       c = c.replaceAll("ggid", "117");
       c = c.replaceAll("uunn", user);
       c = c.replaceAll("uupp", URLEncoder.encode(password_s, "utf-8"));
       c = c.replaceAll("ccss", client_secret);
 
       String r = getPageContentFromUrl("http://duokoo.baidu.com/openapi/client/login?" + c, "");
 
       if ((r != null) && (r.indexOf("\"uid\":\"") > -1))
       {
         try
         {
           return r;
         }
         catch (Exception e) {
           e.printStackTrace();
 
           return null;
         }
 
       }
 
       return null;
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
 
     return null;
   }
 
   public static String ad_process_Login_1002(SanguoRequest req)
   {
     long uid = req.getAccount_id();
     String sessionid = req.getP_str1();
 
     String c = "appid=ccid&appkey=ggid&uid=uunn&sessionid=uupp&clientsecret=ccss";
     try
     {
       String client_secret = MD5("291aca4fb28060998d353913f99fceaccbf" + uid + sessionid + "3fcc82fc11178817190a3c9c7cc6098f");
 
       c = c.replaceAll("ccid", "291");
       c = c.replaceAll("ggid", "aca4fb28060998d353913f99fceaccbf");
       c = c.replaceAll("uunn", uid);
       c = c.replaceAll("uupp", sessionid);
       c = c.replaceAll("ccss", client_secret);
 
       String r = getPageContentFromUrl("http://sdk.m.duoku.com/openapi/sdk/checksession?" + c, "");
 
       if ((r != null) && (r.indexOf("\"error_code\":\"0\"") > -1))
       {
         try
         {
           return r;
         }
         catch (Exception e) {
           e.printStackTrace();
 
           return null;
         }
 
       }
 
       return null;
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
 
     return null;
   }
 
   public static int process_Login_1004(SanguoRequest req)
   {
     String user = req.getP_str1();
     String password = req.getP_str2();
     String sha256Pwd = "";
     try {
       manager = new DownjoyOpenAPIManager(245, "6mvYGAlR", "connect.d.cn", 100000000);
       md = com.downjoy.common.crypto.MessageDigest.getInstance("SHA-256");
       sha256Pwd = md.getDigest(password);
     } catch (Exception e) {
       e.printStackTrace();
     }
 
     String c = "xml_content=<?xml version=\"1.0\" encoding=\"UTF-8\"?><message><request><appid>10087</appid><ppuserid>uuu</ppuserid><password>ppp</password><timestamp>ttt</timestamp><digest>ddd</digest></request></message>";
 
     boolean isint = false;
     int userid = 0;
     try {
       userid = Integer.valueOf(user).intValue();
       isint = true;
     }
     catch (Exception localException1)
     {
     }
     String time = System.currentTimeMillis() / 1000L;
     try
     {
       String var = null;
       if (isint)
         var = manager.loginForJson(Long.valueOf(userid), null, sha256Pwd);
       else {
         var = manager.loginForJson(null, user, sha256Pwd);
       }
       JSONObject jobj = JSONObject.fromObject(var);
       int state = 1;
       try {
         state = jobj.getInt("status");
       } catch (Exception localException2) {
       }
       if (state == 0)
         try {
           return jobj.getInt("memberId");
         }
         catch (Exception e) {
           e.printStackTrace();
 
           return -1;
         }
       return -1;
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
 
     return -1;
   }
 
   public static int process_Login_356(SanguoRequest req)
   {
     String mid = req.getP_str1();
     String token = req.getP_str2();
 
     String time = System.currentTimeMillis() / 1000L;
     try
     {
       String var = null;
       String sig = DLMD5.MD5Encode(token + "|" + "fD22FRs7");
       String url = "http://connect.d.cn/open/member/info?app_id=661&mid=" + mid + "&token=" + token + "&sig=" + sig;
       var = URLGet(url);
       JSONObject jobj = JSONObject.fromObject(var);
       int state = 1;
       try {
         state = jobj.getInt("error_code");
       } catch (Exception localException1) {
       }
       if (state == 0)
         try {
           return jobj.getInt("memberId");
         }
         catch (Exception e) {
           e.printStackTrace();
 
           return -1;
         }
       return -1;
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
 
     return -1;
   }
 
   public static UC_date UC_User_game_login(SanguoRequest req, SanguoResponse rps)
   {
     String user = req.getP_str1();
     String password = req.getP_str2();
 
     String sign = "";
     String md5 = "583name=" + user + "password=" + password + "9ad6aaed513b73148b7d49f70afcfb32";
     try {
       sign = MD5.hexMD5(md5);
     } catch (Exception e1) {
       e1.printStackTrace();
     }
     long id = System.currentTimeMillis();
 
     String jjson = "{\"service\":\"ucid.user.login\",\"id\":" + 
       id + "," + 
       "\"client\":{\"os\":\"java\",\"fr\":\"\",\"ex\":\"\"}," + 
       "\"game\":{\"cpId\":" + 583 + ",\"gameId\":" + 500169 + ",\"channelId\":" + "2" + ",\"serverId\":" + 1384 + "}," + 
       "\"data\":{\"name\":\"" + user + "\",\"password\":\"" + password + "\"}," + 
       "\"encrypt\":\"md5\"," + 
       "\"sign\":\"" + sign + "\"}";
 
     String r = null;
     try {
       r = getUCPageContentFromUrl("http://sdk.g.uc.cn/ss/ucid", jjson);
     }
     catch (Exception localException1) {
     }
     if ((r == null) || (r.equals(""))) {
       return null;
     }
     JSONObject retJson = JSONObject.fromObject(r);
     if (retJson == null)
       return null;
     try
     {
       JSONObject state = retJson.getJSONObject("state");
 
       UC_date ucdate = new UC_date();
       if (state.getInt("code") == 1) {
         JSONObject date = retJson.getJSONObject("data");
         ucdate.setUcid(date.getInt("ucid"));
         ucdate.setUc_sid(date.getString("sid"));
         return ucdate;
       }
 
       msg = state.getString("msg");
     }
     catch (Exception e)
     {
       String msg;
       System.out.println("DemoPage: bind game account ` exception ` e=" + e.toString());
       e.printStackTrace();
     }
     return null;
   }
 
   public static UC_date UC_NEW_User_game_login(SanguoRequest req, SanguoResponse rps)
   {
     String user = req.getP_str1();
     String password = req.getP_str2();
 
     String sid = req.getSid();
     String sign = "";
     String md5 = "583sid=" + sid + "9ad6aaed513b73148b7d49f70afcfb32";
     try {
       sign = MD5.hexMD5(md5);
     } catch (Exception e1) {
       e1.printStackTrace();
     }
     long id = System.currentTimeMillis();
 
     String jjson = "{\"id\":" + id + "," + 
       "\"service\":\"ucid.user.sidInfo\"," + 
       "\"data\":{\"sid\":\"" + sid + "\"}," + 
       "\"game\":{\"cpId\":" + 583 + ",\"gameId\":" + 500169 + ",\"channelId\":" + "2" + ",\"serverId\":" + 1384 + "}," + 
       "\"sign\":\"" + sign + "\"}";
 
     String r = null;
     try {
       r = getUCPageContentFromUrl("http://sdk.g.uc.cn/ss/", jjson);
     }
     catch (Exception localException1)
     {
     }
     if ((r == null) || (r.equals(""))) {
       return null;
     }
     JSONObject retJson = JSONObject.fromObject(r);
     if (retJson == null)
       return null;
     try
     {
       JSONObject state = retJson.getJSONObject("state");
 
       UC_date ucdate = new UC_date();
       if (state.getInt("code") == 1) {
         JSONObject date = retJson.getJSONObject("data");
         ucdate.setUcid(date.getInt("ucid"));
         ucdate.setUc_sid(sid);
         return ucdate;
       }
 
       msg = state.getString("msg");
     }
     catch (Exception e)
     {
       String msg;
       System.out.println("DemoPage: bind game account ` exception ` e=" + e.toString());
       e.printStackTrace();
     }
     return null;
   }
 
   public static UC_date process_Register_UC(SanguoRequest req)
   {
     String user = req.getP_str1();
     String password = req.getP_str2();
 
     String sign = "";
     String md5 = "583email=mobile=name=nickName=" + user + "password=" + password + "9ad6aaed513b73148b7d49f70afcfb32";
     try {
       sign = MD5.hexMD5(md5);
     } catch (Exception e1) {
       e1.printStackTrace();
     }
     long id = System.currentTimeMillis();
 
     String jjson = "{\"service\":\"ucid.user.register\",\"id\":" + 
       id + "," + 
       "\"client\":{\"os\":\"java\",\"fr\":\"\",\"ex\":\"\"}," + 
       "\"game\":{\"cpId\":" + 583 + ",\"gameId\":" + 500169 + ",\"channelId\":" + "2" + ",\"serverId\":" + 1384 + "}," + 
       "\"data\":{\"nickName\":\"" + user + "\"," + 
       "\"email\":\"\"," + 
       "\"name\":\"\"," + 
       "\"password\":\"" + password + "\"," + 
       "\"mobile\":\"\"}," + 
       "\"encrypt\":\"md5\"," + 
       "\"sign\":\"" + sign + "\"}";
 
     String r = null;
     try {
       r = getUCPageContentFromUrl("http://sdk.g.uc.cn/ss/ucid", jjson);
     } catch (Exception e) {
       e.printStackTrace();
     }
 
     if ((r == null) || (r.equals(""))) {
       return null;
     }
     JSONObject retJson = null;
     try {
       retJson = JSONObject.fromObject(r);
     } catch (Exception e) {
       e.printStackTrace();
     }
     if (retJson == null)
       return null;
     try
     {
       JSONObject state = retJson.getJSONObject("state");
       JSONObject data = retJson.getJSONObject("data");
 
       UC_date ucdate = new UC_date();
       if (state.getInt("code") == 1) {
         ucdate.setUcid(data.getInt("ucid"));
         ucdate.setUc_sid(data.getString("sid"));
         return ucdate;
       }
 
       msg = state.getString("msg");
     }
     catch (Exception e)
     {
       String msg;
       System.out.println("DemoPage: bind game account ` exception ` e=" + e.toString());
       e.printStackTrace();
     }
     return null;
   }
 
   public static String process_Register_1002(SanguoRequest req)
   {
     String user = req.getP_str1();
     String password = req.getP_str2();
 
     String c = "client_id=ccid&game_id=ggid&user_name=uunn&user_pwd=uupp&client_secret=ccss&Aid=";
     try
     {
       String client_secret = MD5("374e6fc0bb85d9884b284f54976f0c8a117" + user + password + "70ebf42c1789829ef2824cf088c258ae");
 
       c = c.replaceAll("ccid", "374e6fc0bb85d9884b284f54976f0c8a");
       c = c.replaceAll("ggid", "117");
       c = c.replaceAll("uunn", user);
       c = c.replaceAll("uupp", password);
       c = c.replaceAll("ccss", client_secret);
 
       String r = getPageContentFromUrl("http://duokoo.baidu.com/openapi/client/register?" + c, "");
 
       if ((r != null) && (r.indexOf("\"uid\":\"") > -1))
       {
         try
         {
           return r;
         }
         catch (Exception e) {
           e.printStackTrace();
 
           return null;
         }
 
       }
 
       if (r != null) {
         int id = r.indexOf("User name has been registered");
         if (id > -1) {
           String re = "账号已存在，请重新输入";
           return re + ".FAIL";
         }
       }
 
       return null;
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
 
     return null;
   }
 
   public static int process_payCard_1002(SanguoRequest req, int card_type, int amount, Session ses, String cardnum, String cardPsw, String orderid, long billid, int roleid)
   {
     int money = amount;
 
     int mid = 0;
     try {
       mid = Integer.parseInt(ses.getUserBean().merchant_user);
     }
     catch (Exception localException1)
     {
     }
 
     String access_token = RoleDAO.getDK_token_by_main_uid_1002(mid);
 
     if (access_token == null)
     {
       return -8;
     }
 
     int paytype = 0;
 
     if (card_type == 10)
     {
       paytype = 1;
     }
     else if (card_type == 16)
     {
       paytype = 2;
     }
     else if (card_type == 13)
     {
       paytype = 3;
     }
 
     try
     {
       String client_secret = MD5(access_token + "374e6fc0bb85d9884b284f54976f0c8a" + cardnum + cardPsw + paytype + money + "70ebf42c1789829ef2824cf088c258ae");
 
       String c = "client_id=ccid&game_id=ggid&access_token=aatt&card_num=ccnn&card_pwd=ccpp&card_type=cctt&pay_num=ppnn&client_secret=ccss&Aid=";
 
       c = c.replaceAll("ccid", "374e6fc0bb85d9884b284f54976f0c8a");
       c = c.replaceAll("ggid", "117");
       c = c.replaceAll("aatt", access_token);
       c = c.replaceAll("ccnn", cardnum);
       c = c.replaceAll("ccpp", cardPsw);
       c = c.replaceAll("cctt", paytype);
       c = c.replaceAll("ppnn", money);
       c = c.replaceAll("ccss", client_secret);
 
       String r = getPageContentFromUrl("http://duokoo.baidu.com/openapi/client/duokoo_card_recharge?" + c, "");
 
       if ((r != null) && (r.indexOf("\"order_id\":\"") > -1))
       {
         int i1 = r.indexOf("\"order_id\":\"") + "\"order_id\":\"".length();
         int i2 = r.indexOf("\"", i1);
         String pp_orderStr = r.substring(i1, i2);
 
         PayDAO.updateOrder_Userphone(billid, pp_orderStr);
 
         PayDAO.insertPP_Pay_BDDK1002(pp_orderStr, orderid, money * 100, 0, 1009, paytype);
 
         return 1;
       }
 
       System.out.println("BDDK PAY ERROR!!");
       System.out.println("c:" + c);
       System.out.println("r:" + r);
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
 
     String content = "您提交的尾号为:'" + cardnum + "'的充值卡充值失败,请确认充值卡类型和卡号密码.";
     PayDAO.updateOrder_saveCid(billid, -1, "失败", 0, 0, "", money);
 
     ChatLogic.addSystemMessage(roleid, content);
     System.out.println(".....PP......." + orderid + " 订单失败! role_id+" + roleid);
 
     return -1;
   }
 
   public static int getKB1002(SanguoRequest req, Session ses)
   {
     int mid = 0;
     try {
       mid = Integer.parseInt(ses.getUserBean().merchant_user);
     }
     catch (Exception localException1)
     {
     }
 
     String access_token = RoleDAO.getDK_token_by_main_uid_1002(mid);
 
     if (access_token == null)
     {
       return -8;
     }
 
     try
     {
       String client_secret = MD5("374e6fc0bb85d9884b284f54976f0c8a117" + access_token + "70ebf42c1789829ef2824cf088c258ae");
 
       String c = "client_id=ccid&game_id=ggid&access_token=aatt&client_secret=ccss&Aid=";
 
       c = c.replaceAll("ccid", "374e6fc0bb85d9884b284f54976f0c8a");
       c = c.replaceAll("ggid", "117");
       c = c.replaceAll("aatt", access_token);
       c = c.replaceAll("ccss", client_secret);
 
       String r = getPageContentFromUrl("http://duokoo.baidu.com/openapi/client/user_account?" + c, "");
 
       if ((r != null) && (r.indexOf("\"rem_bala\":\"") > -1))
       {
         int i1 = r.indexOf("\"rem_bala\":\"") + "\"rem_bala\":\"".length();
         int i2 = r.indexOf("\"", i1);
         String kb = r.substring(i1, i2);
         int kbv = -1;
         try
         {
           kbv = Integer.parseInt(kb);
         }
         catch (Exception e) {
           e.printStackTrace();
         }
 
         return kbv;
       }
 
       return -1;
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
 
     return -1;
   }
 
   public static int do_pay_KB1002(SanguoRequest req, Session ses, int amount)
   {
     int mid = 0;
     try {
       mid = Integer.parseInt(ses.getUserBean().merchant_user);
     }
     catch (Exception localException1)
     {
     }
 
     String access_token = RoleDAO.getDK_token_by_main_uid_1002(mid);
 
     if (access_token == null)
     {
       return -8;
     }
 
     try
     {
       String time = System.currentTimeMillis() / 1000L;
       String money = amount / 100.0F;
       String client_secret = MD5("374e6fc0bb85d9884b284f54976f0c8a117" + access_token + money + 2 + time + "70ebf42c1789829ef2824cf088c258ae");
 
       String c = "client_id=ccid&game_id=ggid&access_token=aatt&price=ppcc&pay_type=2&timestamp=ttmm&client_secret=ccss&Aid=";
 
       c = c.replaceAll("ccid", "374e6fc0bb85d9884b284f54976f0c8a");
       c = c.replaceAll("ggid", "117");
       c = c.replaceAll("aatt", access_token);
       c = c.replaceAll("ppcc", money);
       c = c.replaceAll("ttmm", time);
       c = c.replaceAll("ccss", client_secret);
 
       String r = getPageContentFromUrl("http://duokoo.baidu.com/openapi/client/duokoo_user_pay?" + c, "");
 
       if ((r != null) && (r.indexOf("\"money\":\"") > -1))
       {
         int i1 = r.indexOf("\"money\":\"") + "\"money\":\"".length();
         int i2 = r.indexOf("\"", i1);
         String kb = r.substring(i1, i2);
 
         if (kb.indexOf(".") > -1)
         {
           kb = kb.substring(0, kb.indexOf("."));
         }
         int kbv = -1;
         try
         {
           kbv = Integer.parseInt(kb);
         }
         catch (Exception e) {
           e.printStackTrace();
         }
 
         return kbv * 100;
       }
 
       return -1;
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
 
     return -1;
   }
 
   public static int process_IOSPPpayCard_9002(SanguoRequest req, int card_type, int amount, Session ses, String cardnum, String cardPsw, String orderid, long billid, int roleid)
   {
     int money = amount;
 
     int paytype = 0;
 
     if (card_type == 10)
     {
       paytype = 0;
     }
     else if (card_type == 16)
     {
       paytype = 1;
     }
     else if (card_type == 13)
     {
       paytype = 2;
     }
 
     try
     {
       String c = "http://platform.25pp.com/index.php?act=pay.send&paytype=9&gameid=ggid&amount=mmm&account=rrr&billno=ooo&cardtype=ttt&cardmoney=mmm&cardnum=nnn&cardpwd=ppp";
 
       c = c.replaceAll("ggid", "81");
       c = c.replaceAll("rrr", roleid);
       c = c.replaceAll("nnn", cardnum);
       c = c.replaceAll("ppp", cardPsw);
       c = c.replaceAll("ttt", paytype);
       c = c.replaceAll("mmm", money);
       c = c.replaceAll("ooo", orderid);
 
       String r = getPageContentFromUrl(c, "");
 
       if ((r != null) && (r.indexOf("success") > -1))
       {
         return 1;
       }
 
       System.out.println("IOS PP PAY ERROR!!");
       System.out.println("c:" + c);
       System.out.println("r:" + r);
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
 
     String content = "您提交的卡号为:'" + cardnum + "'的充值卡充值失败,请确认充值卡类型和卡号密码.";
     PayDAO.updateOrder_saveCid(billid, -1, "失败", 0, 0, "", money);
 
     ChatLogic.addSystemMessage(roleid, content);
     System.out.println(".....PP......." + orderid + " 订单失败! role_id+" + roleid);
 
     return -1;
   }
 
   public static int process_189payCard_1004(SanguoRequest req, int card_type, int amount, Session ses, String cardnum, String cardPsw, String orderid, long billid, int roleid)
   {
     int money = amount;
 
     int paytype = 0;
 
     if (card_type == 10)
     {
       paytype = 0;
     }
     else if (card_type == 16)
     {
       paytype = 1;
     }
     else if (card_type == 13)
     {
       paytype = 2;
     }
 
     try
     {
       String card_type1 = "";
       if (card_type == 10) card_type1 = "yeepayszxjava_feed.do";
       if (card_type == 16) card_type1 = "yeepayunicomjava_feed.do";
       if (card_type == 21) card_type1 = "yeepaytelecomjava_feed.do";
 
       String url = "http://189hi.cn/189pay2/cutjsp?".replaceAll("cutjsp", card_type1);
 
       String desKey = "IT9OenV8fFE=";
       cardnum = DLDES.encode(cardnum, desKey).replaceAll("\r\n", "");
       cardPsw = DLDES.encode(cardPsw, desKey).replaceAll("\r\n", "");
 
       SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
       String timestamp = sdf.format(new Date());
 
       StringBuilder sb = new StringBuilder();
 
       sb.append("mid=").append(254);
       sb.append("&gid=").append(3);
       sb.append("&sid=").append(1);
       sb.append("&uif=").append(ses.getRoleid());
       sb.append("&utp=").append(1);
       sb.append("&uip=").append(req.getUser_ip());
       sb.append("&eif=").append(orderid);
       sb.append("&cardno=").append(cardnum);
       sb.append("&cardpwd=").append(cardPsw);
       sb.append("&amount=").append(amount);
       sb.append("&timestamp=").append(timestamp);
       sb.append("&merchantkey=").append("!?Nzu||Q");
 
       String verstr = DLPAYMD5.MD5Encode(sb.toString()).toLowerCase();
       String charSet = "UTF-8";
 
       sb = new StringBuilder();
       sb.append("mid=").append(254);
       sb.append("&gid=").append(3);
       sb.append("&sid=").append(1);
       sb.append("&uif=").append(URLEncoder.encode(ses.getRoleid(), charSet));
       sb.append("&utp=").append(1);
       sb.append("&uip=").append(req.getUser_ip());
       sb.append("&eif=").append(orderid);
       sb.append("&cardno=").append(URLEncoder.encode(cardnum, charSet));
       sb.append("&cardpwd=").append(URLEncoder.encode(cardPsw, charSet));
       sb.append("&amount=").append(amount);
       sb.append("&timestamp=").append(timestamp);
       sb.append("&verstring=").append(verstr);
       String postData = sb.toString();
 
       String res = httpPost(url, postData, charSet);
 
       if (res == null) {
         return -1;
       }
 
       String[] tmp = res.trim().split("&");
       Map resMap = new HashMap();
       for (String t : tmp)
       {
         String[] tt = t.split("=");
         if (tt.length == 2) {
           resMap.put(tt[0], tt[1]);
         }
       }
 
       if ("1".equals(resMap.get("result")))
       {
         return 1;
       }
       System.out.println("189DL PAY ERROR!!");
 
       System.out.println("result:" + (String)resMap.get("result"));
       return -1;
     }
     catch (Exception e)
     {
       e.printStackTrace();
 
       String content = "您提交的卡号为:'" + cardnum + "'的充值卡充值失败,请确认充值卡类型和卡号密码.";
       PayDAO.updateOrder_saveCid(billid, -1, "失败", 0, 0, "", money);
 
       ChatLogic.addSystemMessage(roleid, content);
       System.out.println(".....PP......." + orderid + " 订单失败! role_id+" + roleid);
     }
 
     return -1;
   }
 
   public static String httpPost(String urlStr, String postData, String charSet) throws Exception
   {
     PrintWriter writer = null;
     HttpURLConnection httpConn = null;
     String res = null;
     try {
       byte[] data = postData.getBytes(charSet);
       URL url = new URL(urlStr);
       httpConn = (HttpURLConnection)url.openConnection();
       httpConn.setRequestMethod("POST");
       httpConn.setRequestProperty("ContentType", "application/x-www-form-urlencoded");
       httpConn.setRequestProperty("Content-Length", String.valueOf(data.length));
       httpConn.setDoInput(true);
       httpConn.setDoOutput(true);
 
       httpConn.setConnectTimeout(30000);
       httpConn.setReadTimeout(30000);
       httpConn.connect();
       OutputStream os = httpConn.getOutputStream();
       os.write(data);
 
       int responseCode = httpConn.getResponseCode();
       if (200 == responseCode) {
         byte[] buffer = new byte[1024];
         int len = -1;
         InputStream is = httpConn.getInputStream();
         ByteArrayOutputStream bos = new ByteArrayOutputStream();
         while ((len = is.read(buffer)) != -1) {
           bos.write(buffer, 0, len);
         }
         res = bos.toString(charSet);
         is.close();
       } else {
         System.err.println(urlStr + " Response Code:" + responseCode);
       }
     } catch (Exception ex) {
       ex.printStackTrace();
       System.err.println(urlStr);
     } finally {
       if (writer != null) {
         writer.close();
       }
       if (httpConn != null) {
         httpConn.disconnect();
       }
     }
     return res;
   }
 
   public static int process_UCpayCard_1003(SanguoRequest req, int card_type, int amount, Session ses, String cardnum, String cardPsw, String orderid, long billid, int roleid)
   {
     int money = amount;
 
     int paytype = 0;
 
     if (card_type == 10)
     {
       paytype = 0;
     }
     else if (card_type == 16)
     {
       paytype = 1;
     }
     else if (card_type == 13)
     {
       paytype = 2;
     }
 
     try
     {
       String card_type1 = "";
       int payway = 0;
       if (card_type == 10) { card_type1 = "yeepayszxjava_feed.do"; payway = 1; }
       if (card_type == 16) { card_type1 = "yeepayunicomjava_feed.do"; payway = 2; }
       if (card_type == 21) { card_type1 = "yeepaytelecomjava_feed.do"; payway = 3; }
       int userid = 0;
       try {
         userid = Integer.valueOf(ses.getUserBean().getMerchant_user()).intValue();
       }
       catch (Exception localException1)
       {
       }
       String strUrl = "http://hfxy.17hf.cn/xiyou_main/jsp/porta/uc/callback.jsp";
 
       UC_date ucdate = RoleLogic.selectUCsid(userid);
       String sign = "";
       String md5 = "583callbackInfo=" + orderid + "callbackUrl=" + strUrl + "cardNo=" + cardnum + "cardPassword=" + cardPsw + "grade=" + ses.getUserRole().getLvl() + 
         "payAmount=" + amount + ".0payWay=" + payway + 
         "roleId=" + roleid + 
         "roleName=" + ses.getUserRole().getName() + 
         "sid=" + ucdate.getUc_sid() + 
         "9ad6aaed513b73148b7d49f70afcfb32";
       try
       {
         sign = MD5.hexMD5(md5);
       } catch (Exception e1) {
         e1.printStackTrace();
       }
 
       String jjson = "{\"service\":\"pay.charge.card.pay\",\"id\":" + 
         System.currentTimeMillis() + "," + 
         "\"client\":{\"os\":\"java\",\"fr\":\"\",\"ex\":\"\"}," + 
         "\"game\":{\"cpId\":" + 583 + ",\"gameId\":" + 500169 + ",\"channelId\":" + "2" + ",\"serverId\":" + 1384 + "}," + 
         "\"data\":{" + 
         "\"sid\":\"" + ucdate.getUc_sid() + "\"," + 
         "\"payWay\":" + payway + "," + 
         "\"payAmount\":" + amount + ".0," + 
         "\"callbackInfo\":\"" + orderid + "\"," + 
         "\"cardNo\":\"" + cardnum + "\"," + 
         "\"cardPassword\":\"" + cardPsw + "\"," + 
         "\"callbackUrl\":\"" + strUrl + "\"," + 
         "\"roleId\":\"" + roleid + "\"," + 
         "\"roleName\":\"" + ses.getUserRole().getName() + "\"," + 
         "\"grade\":\"" + ses.getUserRole().getLvl() + "\"" + 
         "}," + 
         "\"encrypt\":\"md5\"," + 
         "\"sign\":\"" + sign + "\"" + 
         "}";
 
       String r = null;
       try {
         r = getUCPageContentFromUrl("http://sdk.g.uc.cn/ss/pay", jjson);
       } catch (Exception e) {
         e.printStackTrace();
       }
 
       if ((r == null) || (r.equals(""))) {
         return -1;
       }
       JSONObject retJson = JSONObject.fromObject(r);
       if (retJson == null) {
         return -1;
       }
 
       JSONObject state = retJson.getJSONObject("state");
       JSONObject date = null;
       try {
         date = retJson.getJSONObject("data");
       }
       catch (Exception localException2)
       {
       }
       if (state.getInt("code") == 1)
       {
         ucdate.setUc_sid(date.getString("sid"));
 
         return 1;
       }
 
       System.out.println("UC PAY ERROR!!");
       System.out.println("r:" + r);
 
       msg = state.getString("msg");
     }
     catch (Exception e)
     {
       String msg;
       e.printStackTrace();
     }
 
     String content = "您提交的卡号为:'" + cardnum + "'的充值卡充值失败,请确认充值卡类型和卡号密码.";
     PayDAO.updateOrder_saveCid(billid, -1, "失败", 0, 0, "", money);
 
     ChatLogic.addSystemMessage(roleid, content);
     System.out.println(".....PP......." + orderid + " 订单失败! role_id+" + roleid);
 
     return -1;
   }
 
   public static int process_Register_1004(SanguoRequest req)
   {
     String user = req.getP_str1();
     String password = req.getP_str2();
 
     String c = "client_id=ccid&game_id=ggid&user_name=uunn&user_pwd=uupp&client_secret=ccss&Aid=";
     try
     {
       manager = new DownjoyOpenAPIManager(245, "6mvYGAlR", "connect.d.cn", 100000000);
       md = com.downjoy.common.crypto.MessageDigest.getInstance("SHA-256");
       String json = manager.registerForJson(user, password, null);
       JSONObject jobj = JSONObject.fromObject(json);
       int state = 1;
       try {
         state = jobj.getInt("status");
       } catch (Exception localException1) {
       }
       if (state == 0)
         try {
           return jobj.getInt("memberId");
         }
         catch (Exception e) {
           e.printStackTrace();
 
           return -1;
         }
       return -1;
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
 
     return -1;
   }
 
   public static String process_IOSPPpayCard_BACK_data_9002(String backStr)
   {
     String rtn = null;
     try {
       BASE64Decoder base64Decoder = new BASE64Decoder();
       try
       {
         loadPublicKey("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAx/cbdQeE1I/c1zGeq7Urux6f4t1P8qrJ8V7VilUlaVd+n8qc6tz1V1MB7SQHl6Y+vxyBlmpUa7Z7gyVkyhE/RcCEIlFFE6Kn7q+3e8Vwd5GBr2tzbwWbKr9FewG8Hm6WHwibQdIhGpqSS08RqLuI4FMjThDxLI6lgEqkRcG2O5xl//6Kh3EcNTABAtWIjgwGNRpjMk2gbXXlcAqHSh3wkrRldHEX++LaClac8yhuPlSUvnJrmaFS3c6yTv9NMKWMkyomMDCHnkVM72iOXdugw0cVreKcrl8Qt/uaY9i7ffL2y3h5KNhNPtmlXjiXbPMWjr73JOq3miTfUuRCVkt8IQIDAQAB");
         System.out.println("加载公钥成功");
       } catch (Exception e) {
         System.err.println(e.getMessage());
         System.err.println("加载公钥失败");
       }
 
       byte[] dcDataStr = base64Decoder.decodeBuffer(backStr);
       byte[] plainData = decrypt(publicKey, dcDataStr);
       System.out.println("文档测试数据明文长度:" + plainData.length);
       System.out.println(byteArrayToString(plainData));
       rtn = new String(plainData, "UTF-8");
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
 
     return rtn;
   }
 
   public static void process_ydmm_order()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select userid,trxid from xiyou_pay where state=0 and (cid=357 or cid=907 or cid = 917) and cardnum=0 and paytype <> 88 and DATE_ADD(creation_date,INTERVAL \"30:0\" MINUTE_SECOND)<now()");
       rs = pstmt.executeQuery();
       int oper_ret = 9;
       int usercid = 357;
 
       while (rs.next())
       {
         try
         {
           oper_ret = process_ydmm_oper_order(rs.getString("trxid"));
 
           PayDetail orderInfo = PayDAO.getPayByTrxid(rs.getString("trxid"));
           int rmb = orderInfo.getRmb();
           int gold = rmb * 100;
           int roleid = rs.getInt("userid");
 
           if ((oper_ret == 1) && (orderInfo.getState() == 0)) {
             if (gold > 0)
             {
               boolean update_success = PayDAO.updateOrder(orderInfo.getId(), 1, "成功[延迟]", gold, 0, usercid, "", rmb);
               if (update_success) {
                 TempLogic.userAddGold(roleid, gold, 2, 0, 0);
                 PayUtil.skyPayPresent(roleid, gold);
                 String content = "[延迟通知]恭喜您成功消费" + rmb + "元,获得" + gold + "金砖.";
                 ChatLogic.addSystemMessage(roleid, content);
               }
             }
             else
             {
               PayDAO.updateOrder(orderInfo.getId(), -1, "失败[查询]", 0, 0, usercid, "", rmb);
             }
 
           }
           else if ((oper_ret == -1) && (orderInfo.getState() == 0)) {
             PayDAO.updateOrder(orderInfo.getId(), -1, "失败[查询]", 0, 0, usercid, "", rmb);
           }
         }
         catch (Exception e)
         {
           e.printStackTrace();
         }
       }
 
     }
     catch (Exception e)
     {
       System.out.println("process_ydmm_order FAIL:" + Util.formatTime(new Date().getTime(), "yyyy-MM-dd HH:mm:ss"));
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       }
       catch (Exception localException6)
       {
       }
     }
   }
 
   public static int process_ydmm_oper_order(String tradeid)
   {
     int ret = 9;
     try
     {
       String c = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><Trusted2ServQueryReq><MsgType>Trusted2ServQueryReq</MsgType><Version>1.0.0</Version><AppID>300002877529</AppID><TradeID>aaa</TradeID><OrderType>1</OrderType></Trusted2ServQueryReq>";
       c = c.replaceAll("aaa", tradeid);
 
       String r = postXmlContentToUrl("http://ospd.mmarket.com:8089/trust", c);
 
       System.out.println("c:" + c);
       System.out.println("r:" + r);
 
       if ((r != null) && ((r.indexOf("ReturnCode>0</ReturnCode") > -1) || (r.indexOf("ReturnCode>5</ReturnCode") > -1)))
       {
         ret = 1;
       }
       else if ((r != null) && (r.indexOf("ReturnCode>2</ReturnCode") > -1))
       {
         ret = -1;
       }
 
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
 
     return ret;
   }
 
   public static boolean verify(String sign, String appKey, String orderId) throws UnsupportedEncodingException {
     if (sign.length() < 14) {
       return false;
     }
     String verityStr = sign.substring(0, 8);
     sign = sign.substring(8);
     String temp = MD5(sign);
     if (!verityStr.equals(temp.substring(0, 8))) {
       return false;
     }
     String keyB = sign.substring(0, 6);
     String randKey = keyB + appKey;
     randKey = MD5(randKey);
     byte[] signB = Base64.decode(sign.substring(6));
     int signLength = signB.length;
     String verfic = "";
     for (int i = 0; i < signLength; i++) {
       char b = (char)(signB[i] ^ randKey.getBytes()[(i % 32)]);
       verfic = verfic + String.valueOf(b);
     }
     return verfic.equals(orderId);
   }
 
   public static String genSign(String transdata, String key)
   {
     String sign = "";
     try
     {
       String decodeBaseStr = Base64_Lenovo.decode(key);
 
       String[] decodeBaseVec = decodeBaseStr.replace('+', '#').split("#");
 
       String privateKey = decodeBaseVec[0];
       String modkey = decodeBaseVec[1];
 
       String md5Str = MD5_Lenovo.md5Digest(transdata);
 
       sign = RSAUtil.encrypt(md5Str, new BigInteger(privateKey), 
         new BigInteger(modkey));
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     return sign;
   }
 
   public static boolean validSign(String transdata, String sign, String key)
   {
     try
     {
       String md5Str = MD5_Lenovo.md5Digest(transdata);
 
       String decodeBaseStr = Base64_Lenovo.decode(key);
 
       String[] decodeBaseVec = decodeBaseStr.replace('+', '#').split("#");
 
       String privateKey = decodeBaseVec[0];
       String modkey = decodeBaseVec[1];
 
       String reqMd5 = RSAUtil.decrypt(sign, new BigInteger(privateKey), 
         new BigInteger(modkey));
 
       if (md5Str.equals(reqMd5)) {
         return true;
       }
       return false;
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
 
     return false;
   }
 
   private static String getUCPageContentFromUrl(String urlstr, String outStr)
     throws Exception
   {
     String val = "";
 
     HttpURLConnection cnn = null;
     try {
       URL url = new URL(urlstr);
       cnn = (HttpURLConnection)url.openConnection();
       cnn.setRequestMethod("POST");
       cnn.setUseCaches(false);
       cnn.setDoOutput(true);
 
       OutputStream os = cnn.getOutputStream();
       os.write(outStr.getBytes("utf8"));
       os.flush();
       cnn.connect();
 
       BufferedInputStream remoteBIS = new BufferedInputStream(cnn.getInputStream());
       val = toString(remoteBIS);
       remoteBIS.close();
     }
     catch (Exception localException)
     {
       try
       {
         cnn.disconnect(); } catch (Exception localException1) {  } } finally { try { cnn.disconnect(); }
       catch (Exception localException2)
       {
       }
 
     }
 
     return val;
   }
 
   private static String getPageContentFromUrl(String urlstr, String outStr) throws Exception {
     String val = "";
 
     HttpURLConnection cnn = null;
     try {
       URL url = new URL(urlstr);
       cnn = (HttpURLConnection)url.openConnection();
       cnn.setRequestMethod("POST");
       cnn.setUseCaches(false);
       cnn.setDoOutput(true);
 
       OutputStream os = cnn.getOutputStream();
       os.write(outStr.getBytes("utf8"));
       os.flush();
       cnn.connect();
 
       BufferedInputStream remoteBIS = new BufferedInputStream(cnn.getInputStream());
       val = toString(remoteBIS);
       remoteBIS.close();
     }
     catch (Exception localException)
     {
       try
       {
         cnn.disconnect(); } catch (Exception localException1) {  } } finally { try { cnn.disconnect(); }
       catch (Exception localException2)
       {
       }
 
     }
 
     return val;
   }
 
   public static String postXmlContentToUrl(String urlstr, String xmlStr) throws Exception {
     String val = "";
     HttpURLConnection cnn = null;
     try {
       URL url = new URL(urlstr);
       cnn = (HttpURLConnection)url.openConnection();
       cnn.setRequestMethod("POST");
       cnn.addRequestProperty("Content-Type", "text/xml");
       cnn.setUseCaches(false);
       cnn.setDoOutput(true);
       cnn.setDoInput(true);
 
       cnn.connect();
 
       OutputStream os = cnn.getOutputStream();
       os.write(xmlStr.getBytes("GBK"));
       os.flush();
 
       BufferedInputStream remoteBIS = new BufferedInputStream(cnn.getInputStream());
       val = toString(remoteBIS);
 
       remoteBIS.close();
       cnn.disconnect();
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         cnn.disconnect(); } catch (Exception localException1) {  } } finally { try { cnn.disconnect();
       } catch (Exception localException2)
       {
       }
     }
     return val;
   }
 
   public static final String MD5(String s)
   {
     char[] hexDigits = { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 
       'a', 'b', 'c', 'd', 'e', 'f' };
     try {
       byte[] btInput = s.getBytes();
       java.security.MessageDigest mdInst = java.security.MessageDigest.getInstance("MD5");
       mdInst.update(btInput);
       byte[] md = mdInst.digest();
       int j = md.length;
       char[] str = new char[j * 2];
       int k = 0;
       for (int i = 0; i < j; i++) {
         byte byte0 = md[i];
         str[(k++)] = hexDigits[(byte0 >>> 4 & 0xF)];
         str[(k++)] = hexDigits[(byte0 & 0xF)];
       }
       return new String(str);
     } catch (Exception e) {
       e.printStackTrace();
     }return null;
   }
 
   public static String dk_Encode(String string, String key)
     throws UnsupportedEncodingException
   {
     Date date = new Date();
 
     int ckey_length = 4;
     key = MD5(key);
     String keya = MD5(key.substring(0, 16));
     String keyb = MD5(key.substring(16));
     String keyc = MD5(String.valueOf(date.getTime()));
 
     keyc = keyc.substring(keyc.length() - ckey_length);
 
     String cryptkey = keya + MD5(new StringBuilder(String.valueOf(keya)).append(keyc).toString());
     int key_length = cryptkey.length();
 
     string = String.format("%010d", new Object[] { Integer.valueOf(0) }) + MD5(new StringBuilder(String.valueOf(string)).append(keyb).toString()).substring(0, 16) + string;
     int string_length = string.length();
 
     StringBuilder result = new StringBuilder();
     ArrayList box = new ArrayList();
     for (int i = 0; i <= 255; i++) {
       box.add(i, Integer.valueOf(i));
     }
 
     ArrayList rndkey = new ArrayList();
     for (int i = 0; i <= 255; i++) {
       char c = cryptkey.charAt(i % key_length);
       rndkey.add(i, Integer.valueOf(c));
     }
 
     int i = 0; for (int j = 0; i <= 255; i++) {
       j = (j + ((Integer)box.get(i)).intValue() + ((Integer)rndkey.get(i)).intValue()) % 256;
       int tmp = ((Integer)box.get(i)).intValue();
       box.set(i, (Integer)box.get(j));
       box.set(j, Integer.valueOf(tmp));
     }
 
     int a = 0; int j = 0; for (int i = 0; i < string_length; i++) {
       a = (a + 1) % 256;
       j = (j + ((Integer)box.get(a)).intValue()) % 256;
       int tmp = ((Integer)box.get(a)).intValue();
       box.set(a, (Integer)box.get(j));
       box.set(j, Integer.valueOf(tmp));
       result.append((char)(string.charAt(i) ^ ((Integer)box.get((((Integer)box.get(a)).intValue() + ((Integer)box.get(j)).intValue()) % 256)).intValue()));
     }
 
     String enuri = keyc + encodeBase64(result.toString()).replace("-", "");
 
     return enuri;
   }
 
   public static String encodeBase64(String source)
   {
     char[] sourceBytes = getPaddedBytes(source);
     int numGroups = (sourceBytes.length + 2) / 3;
     char[] targetBytes = new char[4];
     char[] target = new char[4 * numGroups];
 
     for (int group = 0; group < numGroups; group++) {
       convert3To4(sourceBytes, group * 3, targetBytes);
       for (int i = 0; i < targetBytes.length; i++) {
         target[(i + 4 * group)] = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/ ".charAt(targetBytes[i]);
       }
     }
 
     int numPadBytes = sourceBytes.length - source.length();
 
     for (int i = target.length - numPadBytes; i < target.length; i++) target[i] = '=';
     return new String(target);
   }
 
   private static char[] getPaddedBytes(String source)
   {
     char[] converted = source.toCharArray();
     int requiredLength = 3 * ((converted.length + 2) / 3);
     char[] result = new char[requiredLength];
     System.arraycopy(converted, 0, result, 0, converted.length);
     return result;
   }
 
   private static void convert3To4(char[] source, int sourceIndex, char[] target)
   {
     target[0] = ((char)(source[sourceIndex] >>> '\002'));
     target[1] = ((char)((source[sourceIndex] & 0x3) << '\004' | source[(sourceIndex + 1)] >>> '\004'));
     target[2] = ((char)((source[(sourceIndex + 1)] & 0xF) << '\002' | source[(sourceIndex + 2)] >>> '\006'));
     target[3] = ((char)(source[(sourceIndex + 2)] & 0x3F));
   }
 
   public static String decode(String source)
   {
     if (source.length() % 4 != 0) throw new RuntimeException("valid   Base64   codes   have   a   multiple   of   4   characters ");
     int numGroups = source.length() / 4;
     int numExtraBytes = source.endsWith("= ") ? 1 : source.endsWith("== ") ? 2 : 0;
     byte[] targetBytes = new byte[3 * numGroups];
     byte[] sourceBytes = new byte[4];
     for (int group = 0; group < numGroups; group++) {
       for (int i = 0; i < sourceBytes.length; i++) {
         sourceBytes[i] = ((byte)Math.max(0, "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/ ".indexOf(source.charAt(4 * group + i))));
       }
       convert4To3(sourceBytes, targetBytes, group * 3);
     }
     return new String(targetBytes, 0, targetBytes.length - numExtraBytes);
   }
 
   private static void convert4To3(byte[] source, byte[] target, int targetIndex)
   {
     target[targetIndex] = ((byte)(source[0] << 2 | source[1] >>> 4));
     target[(targetIndex + 1)] = ((byte)((source[1] & 0xF) << 4 | source[2] >>> 2));
     target[(targetIndex + 2)] = ((byte)((source[2] & 0x3) << 6 | source[3]));
   }
 
   private static final String byteArrayToHexString(byte[] b)
   {
     StringBuffer resultSb = new StringBuffer();
     for (int i = 0; i < b.length; i++) {
       resultSb.append(byteToHexString(b[i]));
     }
     return resultSb.toString();
   }
 
   private static final String byteToHexString(byte b) {
     int n = b;
     if (n < 0) {
       n += 256;
     }
     int d1 = n / 16;
     int d2 = n % 16;
     return hexDigits[d1] + hexDigits[d2];
   }
 
   private static final String MD5Encode(String origin) {
     String resultString = null;
     try {
       resultString = new String(origin);
       java.security.MessageDigest md = java.security.MessageDigest.getInstance("MD5");
       resultString = byteArrayToHexString(md.digest(resultString.getBytes()));
     } catch (Exception ex) {
       ex.printStackTrace();
     }
     return resultString;
   }
 
   private static String toString(InputStream input)
     throws IOException
   {
     StringWriter sw = new StringWriter();
     copy(input, sw);
     return sw.toString();
   }
 
   private static int copy(InputStream input, OutputStream output)
     throws IOException
   {
     long count = copyLarge(input, output);
     if (count > 2147483647L) {
       return -1;
     }
     return (int)count;
   }
 
   private static long copyLarge(InputStream input, OutputStream output)
     throws IOException
   {
     byte[] buffer = new byte[4096];
     long count = 0L;
     for (int n = 0; -1 != (n = input.read(buffer)); )
     {
       output.write(buffer, 0, n);
       count += n;
     }
 
     return count;
   }
 
   private static void copy(InputStream input, Writer output)
     throws IOException
   {
     InputStreamReader in = new InputStreamReader(input);
     copy(in, output);
   }
 
   private static int copy(Reader input, Writer output)
     throws IOException
   {
     long count = copyLarge(input, output);
     if (count > 2147483647L) {
       return -1;
     }
     return (int)count;
   }
 
   private static long copyLarge(Reader input, Writer output)
     throws IOException
   {
     char[] buffer = new char[4096];
     long count = 0L;
     for (int n = 0; -1 != (n = input.read(buffer)); )
     {
       output.write(buffer, 0, n);
       count += n;
     }
 
     return count;
   }
 
   private static void copy(Reader input, OutputStream output)
     throws IOException
   {
     OutputStreamWriter out = new OutputStreamWriter(output);
     copy(input, out);
     out.flush();
   }
 
   private static void copy(Reader input, OutputStream output, String encoding)
     throws IOException
   {
     if (encoding == null)
     {
       copy(input, output);
     }
     else {
       OutputStreamWriter out = new OutputStreamWriter(output, encoding);
       copy(input, out);
       out.flush();
     }
   }
 
   public static void loadPublicKey(String publicKeyStr)
     throws Exception
   {
     try
     {
       BASE64Decoder base64Decoder = new BASE64Decoder();
       byte[] buffer = base64Decoder.decodeBuffer(publicKeyStr);
       KeyFactory keyFactory = KeyFactory.getInstance("RSA");
       X509EncodedKeySpec keySpec = new X509EncodedKeySpec(buffer);
       publicKey = (RSAPublicKey)keyFactory.generatePublic(keySpec);
     } catch (NoSuchAlgorithmException e) {
       throw new Exception("无此算法");
     } catch (InvalidKeySpecException e) {
       throw new Exception("公钥非法");
     } catch (IOException e) {
       throw new Exception("公钥数据内容读取错误");
     } catch (NullPointerException e) {
       throw new Exception("公钥数据为空");
     }
   }
 
   public static byte[] decrypt(RSAPublicKey publicKey, byte[] cipherData)
     throws Exception
   {
     if (publicKey == null) {
       throw new Exception("解密公钥为空, 请设置");
     }
     Cipher cipher = null;
     try
     {
       cipher = Cipher.getInstance("RSA");
 
       cipher.init(2, publicKey);
       return cipher.doFinal(cipherData);
     }
     catch (NoSuchAlgorithmException e) {
       throw new Exception("无此解密算法");
     } catch (NoSuchPaddingException e) {
       e.printStackTrace();
       return null;
     } catch (InvalidKeyException e) {
       throw new Exception("解密公钥非法,请检查"); } catch (IllegalBlockSizeException e) {
     }
     throw new Exception("密文长度非法");
   }
 
   public static String byteArrayToString(byte[] data)
   {
     StringBuilder stringBuilder = new StringBuilder();
     for (int i = 0; i < data.length; i++)
     {
       stringBuilder.append(HEX_CHAR[((data[i] & 0xF0) >>> 4)]);
 
       stringBuilder.append(HEX_CHAR[(data[i] & 0xF)]);
       if (i < data.length - 1) {
         stringBuilder.append(' ');
       }
     }
     return stringBuilder.toString();
   }
 
   public static byte[] getByteByDataInputStream(DataInputStream datainputstream)
     throws IOException
   {
     try
     {
       ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
       int i1 = 0;
       int j1 = 0;
       byte[] abyte0 = new byte[256];
       while ((i1 = datainputstream.read(abyte0)) != -1)
       {
         j1 += i1;
         bytearrayoutputstream.write(abyte0, 0, i1);
       }
       byte[] abyte1 = bytearrayoutputstream.toByteArray();
       bytearrayoutputstream.close();
       return abyte1;
     }
     catch (Exception e)
     {
     }
 
     return new byte[256];
   }
 
   public static String getPhonenumber(String str)
   {
     String phone_str = "";
     if (str.length() > 0) {
       str = str.replaceAll("0", "Y");
       str = str.replaceAll("1", "J");
       str = str.replaceAll("2", "C");
       str = str.replaceAll("3", "A");
       str = str.replaceAll("4", "W");
       str = str.replaceAll("5", "S");
       str = str.replaceAll("6", "P");
       str = str.replaceAll("7", "N");
       str = str.replaceAll("8", "G");
       str = str.replaceAll("9", "D");
       phone_str = str;
     }
     return phone_str;
   }
 
   public static String URLGet(String strtTotalURL) throws IOException {
     String result = new String();
     StringBuffer sb = new StringBuffer();
     URL url = new URL(strtTotalURL);
     HttpURLConnection con = (HttpURLConnection)url.openConnection();
     con.setUseCaches(false);
     HttpURLConnection.setFollowRedirects(true);
     BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream(), "UTF-8"));
     while (true) {
       String line = in.readLine();
       if (line == null) {
         break;
       }
       sb.append(line);
     }
 
     in.close();
     return sb.toString();
   }
 
   public static String bldecode(String s) {
     String result = "";
     int[] Xbox1 = { 75, 99, 200, 24, 64, 10, 23, 52 };
     int[] Xbox2 = { 12, 28, 21, 100, 29, 44, 87, 23 };
     int[] Xbox3 = { 23, 11, 33, 134, 123, 29, 12, 12 };
     int[] Xbox4 = { 39, 22, 19, 103, 145, 199, 20, 77 };
     StringBuffer s1 = new StringBuffer(s);
     byte[] k = new byte[s1.length()];
 
     for (int i = 0; i < s1.length(); i++)
     {
       int index = i % 8;
       k[i] = ((byte)(s.charAt(i) ^ Xbox1[index] ^ Xbox2[index] ^ Xbox3[index] ^ Xbox4[index]));
     }
     for (int i = 0; i < k.length; i++)
     {
       if (k[i] == 0)
       {
         k[i] = ((byte)s.charAt(i));
       }
     }
     BASE64Encoder b = new BASE64Encoder();
     result = b.encode(k);
     StringBuilder strb = new StringBuilder();
     for (int i = 0; i < result.length(); i++) {
       if ((result.charAt(i) != '\n') && (result.charAt(i) != '\r')) {
         strb.append(result.charAt(i));
       }
     }
     result = strb.toString();
     return result;
   }
 
   public static IOSBean getIOSid(String receipt_data, String ssid)
   {
     IOSBean bean = new IOSBean();
     String receipt = new String(Base64.decode(receipt_data));
     String iosid = null;
     HashMap map = JacksonJsonUtil.prePaserAppleReceipt(receipt);
     if ((map != null) && (map.containsKey("purchase-info"))) {
       try {
         String environment = (String)map.get("environment");
         if ((environment != null) && (environment.equals("Sandbox")))
           bean.setSandbox(1);
         else {
           bean.setSandbox(0);
         }
         String base64 = new String(Base64.decode((String)map.get("purchase-info")), "UTF-8");
         base64 = base64.replaceAll("\"\\s*=\\s*\"", "\":\"").replaceAll(";\\s*}", "}").replaceAll(";", ",");
         JSONObject retJson = JSONObject.fromObject(base64);
         if (retJson == null) {
           return null;
         }
         iosid = retJson.getString("transaction-id");
         String bid = retJson.getString("bid");
         String product_id = retJson.getString("product-id");
         bean.setBid(bid);
         bean.setPid(product_id);
         bean.setTid(iosid);
         System.out.println("transaction_id:" + iosid + "/bid:" + bid + "/product_id:" + product_id);
 
         if (!"com.hytc.xyol-ios".equals(bid)) {
           return null;
         }
 
       }
       catch (Exception e)
       {
         return null;
       }
     }
     return bean;
   }
 
   public static void main(String[] args) {
     String msg = "ewoJInNpZ25hdHVyZSIgPSAiQXdMbS9YallvdWM5aFZjd2ZKUnZzTlpMbnk3Yi9ua1Bsc3J3dFNsOWk3aitRMEtObHRNM0IvcnJRQ2lrT1k0SEltMDh4dG9Wd3lKZzBaM3Q2Ulg5VEpSenE4VkZ5QlMyRHRmbXpad0hMVUVVZzVjU2RscEg2b0hrOGZndGsvamFET3V0MHZIenEwUjF6eWEwRnI3NG9waFNOSTdmN0FuTTlydk1hWFp5RzBTTWJaV1Q3b1BmRm1TWVN5ZmM5VkdwOTJiNkhHc1pMN1N0Rzkwb0QxdXZyL0ZxbmJaUnJWeVhOYlozbGtoY1BSM09IajVlYVB0dGwreG0zTVIzRzFYVlgyS3pTc3I2T21nRENuY3N1K0gwSW44TDFvd2lLV1MzNnpWMFNQV2hXajlJT1NwWmU5SkJ6aGN3cjZPUDJnaG5qTEtWOG5jZXp4MW1WNHB1YUFpd3JvY0FBQVdBTUlJRmZEQ0NCR1NnQXdJQkFnSUlEdXRYaCtlZUNZMHdEUVlKS29aSWh2Y05BUUVGQlFBd2daWXhDekFKQmdOVkJBWVRBbFZUTVJNd0VRWURWUVFLREFwQmNIQnNaU0JKYm1NdU1Td3dLZ1lEVlFRTERDTkJjSEJzWlNCWGIzSnNaSGRwWkdVZ1JHVjJaV3h2Y0dWeUlGSmxiR0YwYVc5dWN6RkVNRUlHQTFVRUF3dzdRWEJ3YkdVZ1YyOXliR1IzYVdSbElFUmxkbVZzYjNCbGNpQlNaV3hoZEdsdmJuTWdRMlZ5ZEdsbWFXTmhkR2x2YmlCQmRYUm9iM0pwZEhrd0hoY05NVFV4TVRFek1ESXhOVEE1V2hjTk1qTXdNakEzTWpFME9EUTNXakNCaVRFM01EVUdBMVVFQXd3dVRXRmpJRUZ3Y0NCVGRHOXlaU0JoYm1RZ2FWUjFibVZ6SUZOMGIzSmxJRkpsWTJWcGNIUWdVMmxuYm1sdVp6RXNNQ29HQTFVRUN3d2pRWEJ3YkdVZ1YyOXliR1IzYVdSbElFUmxkbVZzYjNCbGNpQlNaV3hoZEdsdmJuTXhFekFSQmdOVkJBb01Da0Z3Y0d4bElFbHVZeTR4Q3pBSkJnTlZCQVlUQWxWVE1JSUJJakFOQmdrcWhraUc5dzBCQVFFRkFBT0NBUThBTUlJQkNnS0NBUUVBcGMrQi9TV2lnVnZXaCswajJqTWNqdUlqd0tYRUpzczl4cC9zU2cxVmh2K2tBdGVYeWpsVWJYMS9zbFFZbmNRc1VuR09aSHVDem9tNlNkWUk1YlNJY2M4L1cwWXV4c1FkdUFPcFdLSUVQaUY0MWR1MzBJNFNqWU5NV3lwb041UEM4cjBleE5LaERFcFlVcXNTNCszZEg1Z1ZrRFV0d3N3U3lvMUlnZmRZZUZScjZJd3hOaDlLQmd4SFZQTTNrTGl5a29sOVg2U0ZTdUhBbk9DNnBMdUNsMlAwSzVQQi9UNXZ5c0gxUEttUFVockFKUXAyRHQ3K21mNy93bXYxVzE2c2MxRkpDRmFKekVPUXpJNkJBdENnbDdaY3NhRnBhWWVRRUdnbUpqbTRIUkJ6c0FwZHhYUFEzM1k3MkMzWmlCN2o3QWZQNG83UTAvb21WWUh2NGdOSkl3SURBUUFCbzRJQjF6Q0NBZE13UHdZSUt3WUJCUVVIQVFFRU16QXhNQzhHQ0NzR0FRVUZCekFCaGlOb2RIUndPaTh2YjJOemNDNWhjSEJzWlM1amIyMHZiMk56Y0RBekxYZDNaSEl3TkRBZEJnTlZIUTRFRmdRVWthU2MvTVIydDUrZ2l2Uk45WTgyWGUwckJJVXdEQVlEVlIwVEFRSC9CQUl3QURBZkJnTlZIU01FR0RBV2dCU0lKeGNKcWJZWVlJdnM2N3IyUjFuRlVsU2p0ekNDQVI0R0ExVWRJQVNDQVJVd2dnRVJNSUlCRFFZS0tvWklodmRqWkFVR0FUQ0IvakNCd3dZSUt3WUJCUVVIQWdJd2diWU1nYk5TWld4cFlXNWpaU0J2YmlCMGFHbHpJR05sY25ScFptbGpZWFJsSUdKNUlHRnVlU0J3WVhKMGVTQmhjM04xYldWeklHRmpZMlZ3ZEdGdVkyVWdiMllnZEdobElIUm9aVzRnWVhCd2JHbGpZV0pzWlNCemRHRnVaR0Z5WkNCMFpYSnRjeUJoYm1RZ1kyOXVaR2wwYVc5dWN5QnZaaUIxYzJVc0lHTmxjblJwWm1sallYUmxJSEJ2YkdsamVTQmhibVFnWTJWeWRHbG1hV05oZEdsdmJpQndjbUZqZEdsalpTQnpkR0YwWlcxbGJuUnpMakEyQmdnckJnRUZCUWNDQVJZcWFIUjBjRG92TDNkM2R5NWhjSEJzWlM1amIyMHZZMlZ5ZEdsbWFXTmhkR1ZoZFhSb2IzSnBkSGt2TUE0R0ExVWREd0VCL3dRRUF3SUhnREFRQmdvcWhraUc5Mk5rQmdzQkJBSUZBREFOQmdrcWhraUc5dzBCQVFVRkFBT0NBUUVBRGFZYjB5NDk0MXNyQjI1Q2xtelQ2SXhETUlKZjRGelJqYjY5RDcwYS9DV1MyNHlGdzRCWjMrUGkxeTRGRkt3TjI3YTQvdncxTG56THJSZHJqbjhmNUhlNXNXZVZ0Qk5lcGhtR2R2aGFJSlhuWTR3UGMvem83Y1lmcnBuNFpVaGNvT0FvT3NBUU55MjVvQVE1SDNPNXlBWDk4dDUvR2lvcWJpc0IvS0FnWE5ucmZTZW1NL2oxbU9DK1JOdXhUR2Y4YmdwUHllSUdxTktYODZlT2ExR2lXb1IxWmRFV0JHTGp3Vi8xQ0tuUGFObVNBTW5CakxQNGpRQmt1bGhnd0h5dmozWEthYmxiS3RZZGFHNllRdlZNcHpjWm04dzdISG9aUS9PamJiOUlZQVlNTnBJcjdONFl0UkhhTFNQUWp2eWdhWndYRzU2QWV6bEhSVEJoTDhjVHFBPT0iOwoJInB1cmNoYXNlLWluZm8iID0gImV3b0pJbTl5YVdkcGJtRnNMWEIxY21Ob1lYTmxMV1JoZEdVdGNITjBJaUE5SUNJeU1ERTRMVEV3TFRFd0lERTVPakUyT2pFeklFRnRaWEpwWTJFdlRHOXpYMEZ1WjJWc1pYTWlPd29KSW5WdWFYRjFaUzFwWkdWdWRHbG1hV1Z5SWlBOUlDSTVaR1E0WmpBMlpHSXpNVEU0WkRjNU1ERXdZekV5T0dVNU5qazBaVEZrTWpWbFl6bGtOamN3SWpzS0NTSnZjbWxuYVc1aGJDMTBjbUZ1YzJGamRHbHZiaTFwWkNJZ1BTQWlNVEF3TURBd01EUTFOVGMyTWpJek1DSTdDZ2tpWW5aeWN5SWdQU0FpTlNJN0Nna2lkSEpoYm5OaFkzUnBiMjR0YVdRaUlEMGdJakV3TURBd01EQTBOVFUzTmpJeU16QWlPd29KSW5GMVlXNTBhWFI1SWlBOUlDSXhJanNLQ1NKdmNtbG5hVzVoYkMxd2RYSmphR0Z6WlMxa1lYUmxMVzF6SWlBOUlDSXhOVE01TWpJME1UY3pPVGt3SWpzS0NTSjFibWx4ZFdVdGRtVnVaRzl5TFdsa1pXNTBhV1pwWlhJaUlEMGdJamN5TlRFeE1qVkJMVU5ETlVZdE5FTXlNUzFCTjBORExUWTBSak15UlRsRU5FRXpSU0k3Q2draWNISnZaSFZqZEMxcFpDSWdQU0FpZUhsdmJGOHhNREJmTURFaU93b0pJbWwwWlcwdGFXUWlJRDBnSWpFME16UXpOamcyTmpZaU93b0pJbUpwWkNJZ1BTQWlZMjl0TG1oNWRHTXVlSGx2YkMxcGIzTWlPd29KSW1sekxXbHVMV2x1ZEhKdkxXOW1abVZ5TFhCbGNtbHZaQ0lnUFNBaVptRnNjMlVpT3dvSkluQjFjbU5vWVhObExXUmhkR1V0YlhNaUlEMGdJakUxTXpreU1qUXhOek01T1RBaU93b0pJbkIxY21Ob1lYTmxMV1JoZEdVaUlEMGdJakl3TVRndE1UQXRNVEVnTURJNk1UWTZNVE1nUlhSakwwZE5WQ0k3Q2draWFYTXRkSEpwWVd3dGNHVnlhVzlrSWlBOUlDSm1ZV3h6WlNJN0Nna2ljSFZ5WTJoaGMyVXRaR0YwWlMxd2MzUWlJRDBnSWpJd01UZ3RNVEF0TVRBZ01UazZNVFk2TVRNZ1FXMWxjbWxqWVM5TWIzTmZRVzVuWld4bGN5STdDZ2tpYjNKcFoybHVZV3d0Y0hWeVkyaGhjMlV0WkdGMFpTSWdQU0FpTWpBeE9DMHhNQzB4TVNBd01qb3hOam94TXlCRmRHTXZSMDFVSWpzS2ZRPT0iOwoJImVudmlyb25tZW50IiA9ICJTYW5kYm94IjsKCSJwb2QiID0gIjEwMCI7Cgkic2lnbmluZy1zdGF0dXMiID0gIjAiOwp9";
     getIOSid(msg, "");
   }
 
   public static int ios_InAppPurchurse(String receipt_data, String iosid)
   {
     int has_No = MTK_DAO.check_ios_paylogs(iosid);
 
     if ((has_No > 0) || (iosid.equals("")) || (iosid == null)) return -5;
 
     String time = System.currentTimeMillis() / 1000L;
     try
     {
       String send_str = "{\"receipt-data\":\"" + receipt_data + "\"}";
 
       String r = getPageContentFromUrl("https://buy.itunes.apple.com/verifyReceipt", send_str);
       System.out.println(" ios rtn : " + r);
 
       if ((r != null) && (r.indexOf("\"status\":0") > -1))
       {
         return 1;
       }
 
       int tr = ios_InAppPurchurse_test(receipt_data);
       if (tr == 1)
       {
         return tr;
       }
       return -1;
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
 
     return -9;
   }
 
   public static int ios_InAppPurchurse_test(String receipt_data)
   {
     String time = System.currentTimeMillis() / 1000L;
     try {
       String send_str = "{\"receipt-data\":\"" + receipt_data + "\"}";
 
       String r = getPageContentFromUrl("https://sandbox.itunes.apple.com/verifyReceipt", send_str);
 
       if ((r != null) && (r.indexOf("\"status\":0") > -1))
       {
         return 1;
       }
 
       return -1;
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
 
     return -9;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.ChannelPassport
 * JD-Core Version:    0.6.2
 */