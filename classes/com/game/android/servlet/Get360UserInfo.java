 package com.game.android.servlet;
 
 import com.game.android.domian.AccessCode360Hd;
 import com.game.android.domian.UserInfo360Hd;
 import com.game.xiyou.HttpUtils;
 import com.game.xiyou.MD5;
 import com.google.gson.Gson;
 import java.io.IOException;
 import java.io.PrintStream;
 import java.io.PrintWriter;
 import java.util.HashMap;
 import java.util.Iterator;
 import java.util.List;
 import java.util.Map;
 import java.util.Set;
 import javax.servlet.ServletException;
 import javax.servlet.http.HttpServlet;
 import javax.servlet.http.HttpServletRequest;
 import javax.servlet.http.HttpServletResponse;
 import net.sf.json.JSONObject;
 import org.dom4j.Document;
 import org.dom4j.DocumentHelper;
 import org.dom4j.Element;
 
 public class Get360UserInfo extends HttpServlet
 {
   static final String appkey = "0fcfadb2ca79213a3929dc548370b8fd";
   static final String appsecret = "54bc0b218a60de0223eb673caeae8349";
   static final String newappkey = "ec08b9317c7e6403cac4498594a9774b";
   static final String newappsecret = "46fb7086e1ba231f03280fa4fe474d0b";
 
   public void doGet(HttpServletRequest request, HttpServletResponse response)
     throws ServletException, IOException
   {
     request.setCharacterEncoding("UTF-8");
 
     Map map = null;
     map = getValue(request);
     if (map == null) {
       return;
     }
     String resultinfo = "";
     String responseStr1 = "";
     try
     {
       String authorizationCode = (String)map.get("code");
       String recid = (String)map.get("cid");
 
       int cid = 0;
       try {
         cid = Integer.valueOf(recid).intValue();
       } catch (Exception localException1) {
       }
       String key = "0fcfadb2ca79213a3929dc548370b8fd";
       String secret = "54bc0b218a60de0223eb673caeae8349";
       if (cid == 366) {
         key = "ec08b9317c7e6403cac4498594a9774b";
         secret = "46fb7086e1ba231f03280fa4fe474d0b";
       }
       if (cid == 951) {
         System.out.println("   authorizationCode  =  " + authorizationCode);
         String realm = "10000521.realm.lenovoidapps.com";
         String url = "http://passport.lenovo.com/interserver/authen/1.2/getaccountid?lpsust=" + authorizationCode + "&realm=" + realm;
         responseStr1 = HttpUtils.URLGet(url).get(0).toString();
 
         System.out.println("lenovo login:" + responseStr1);
 
         Document doc = null;
         Element rootElement = null;
         doc = DocumentHelper.parseText(responseStr1);
 
         rootElement = doc.getRootElement();
         String userid = "";
 
         if (rootElement.getName().equals("IdentityInfo"))
         {
           userid = rootElement.elementText("AccountID");
         }
         else if (rootElement.getName().equals("Error"))
         {
           System.out.println("Android Lenovo Login Error: " + responseStr1);
         }
 
         System.out.println("   userid  =  " + userid);
         UserInfo360Hd userinfo = new UserInfo360Hd();
         userinfo.setId(userid);
         userinfo.setAvatar("");
         userinfo.setName("");
         Gson resultload = new Gson();
         resultinfo = resultload.toJson(userinfo);
       }
       else if ((cid <= 950) && (cid >= 947)) {
         System.out.println("   authorizationCode  =  " + authorizationCode);
         String app_key = "714fd615e2446c0326d2f120ae8e38d5";
         String md5 = MD5.MD5Encode(app_key + authorizationCode);
         String appid = "A166";
         if (cid == 949)
           appid = "A151";
         else if (cid == 948)
           appid = "A152";
         else if (cid == 947) {
           appid = "A153";
         }
         String url = "http://app.8849game.com:9000/user/info.php?sign=" + md5 + "token=" + authorizationCode + "&appid=" + appid;
         responseStr1 = HttpUtils.URLGet(url).get(0).toString();
 
         System.out.println("8849game login:" + responseStr1);
 
         Document doc = null;
         JSONObject json = JSONObject.fromObject(responseStr1);
         String userid = "";
 
         if ((json != null) && (json.getInt("state") == 1)) {
           JSONObject data = json.getJSONObject("data");
           if (data != null)
             userid = data.getString("userid");
           else
             System.out.println("Android 8849 Login Error data is null ");
         }
         else {
           System.out.println("Android 8849 Login Error: " + responseStr1);
         }
         System.out.println("   userid  =  " + userid);
         UserInfo360Hd userinfo = new UserInfo360Hd();
         userinfo.setId(userid);
         userinfo.setAvatar("");
         userinfo.setName("");
         Gson resultload = new Gson();
         resultinfo = resultload.toJson(userinfo);
       }
       else
       {
         String getAccessCodeUrl = "https://openapi.360.cn/oauth2/access_token?grant_type=authorization_code&code=" + authorizationCode + 
           "&client_id=" + key + "&client_secret=" + secret + "&redirect_uri=oob";
 
         String responseStr = new String(HttpUtils.getHttpsMethod(getAccessCodeUrl));
 
         Gson accesscodegson = new Gson();
         AccessCode360Hd accesscode = (AccessCode360Hd)accesscodegson.fromJson(responseStr, AccessCode360Hd.class);
 
         String getUserInfoUrl = "https://openapi.360.cn/user/me.json";
 
         responseStr1 = new String(HttpUtils.getHttpsMethod(getUserInfoUrl + "?access_token=" + accesscode.getAccess_token()));
 
         Gson userinfogson = new Gson();
         UserInfo360Hd userinfo = (UserInfo360Hd)userinfogson.fromJson(responseStr1, UserInfo360Hd.class);
 
         userinfo.setAvatar(accesscode.getAccess_token());
 
         Gson resultload = new Gson();
         resultinfo = resultload.toJson(userinfo);
       }
 
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
 
     response.setContentType("application/json");
     response.setCharacterEncoding("UTF-8");
 
     PrintWriter out = response.getWriter();
     out.print(resultinfo);
     out.close();
   }
 
   public void doPost(HttpServletRequest request, HttpServletResponse response)
     throws ServletException, IOException
   {
     request.setCharacterEncoding("UTF-8");
 
     Map map = null;
     map = getValue(request);
     if (map == null) {
       return;
     }
     String resultinfo = "";
     try
     {
       System.out.println("360 Get360UserInfo begin");
       String authorizationCode = (String)map.get("code");
       System.out.println("360 Get360UserInfo authorizationCode=" + authorizationCode);
 
       String getAccessCodeUrl = "https://openapi.360.cn/oauth2/access_token?grant_type=authorization_code&code=" + authorizationCode + 
         "&client_id=f5378f03cce977b3a531bd4316869c5d&client_secret=6c7ba604a93741180277846f6fe6d83f&redirect_uri=oob";
 
       System.out.println("360 Get360UserInfo getAccessCodeUrl=" + getAccessCodeUrl);
       String responseStr = new String(HttpUtils.getHttpsMethod(getAccessCodeUrl));
       System.out.println("360 getAccessCodeUrl responseStr=" + responseStr);
       Gson accesscodegson = new Gson();
       AccessCode360Hd accesscode = (AccessCode360Hd)accesscodegson.fromJson(responseStr, AccessCode360Hd.class);
 
       String getUserInfoUrl = "https://openapi.360.cn/user/me.json";
 
       String responseStr1 = new String(HttpUtils.getHttpsMethod(getUserInfoUrl + "?access_token=" + accesscode.getAccess_token()));
       System.out.println("360 getUserInfoUrl responseStr1=" + responseStr1);
       Gson userinfogson = new Gson();
       UserInfo360Hd userinfo = (UserInfo360Hd)userinfogson.fromJson(responseStr1, UserInfo360Hd.class);
 
       userinfo.setAvatar(accesscode.getAccess_token());
 
       Gson resultload = new Gson();
       resultinfo = resultload.toJson(userinfo);
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
 
     response.setContentType("application/json");
     response.setCharacterEncoding("UTF-8");
 
     PrintWriter out = response.getWriter();
     out.print(resultinfo);
     out.close();
   }
 
   public Map<String, Object> getValue(HttpServletRequest request)
   {
     Map map = new HashMap();
     try
     {
       String key = "";
       String value = "";
       Iterator it = request.getParameterMap().keySet().iterator();
       while (it.hasNext()) {
         key = (String)it.next();
         value = ((Object[])request.getParameterMap().get(key))[0]
           .toString();
 
         map.put(key, value);
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return null;
     }
 
     return map;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.android.servlet.Get360UserInfo
 * JD-Core Version:    0.6.2
 */