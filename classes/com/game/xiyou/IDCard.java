 package com.game.xiyou;
 
 import java.io.UnsupportedEncodingException;
 import java.net.URLEncoder;
 import java.security.KeyManagementException;
 import java.security.NoSuchAlgorithmException;
 import java.text.ParseException;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.GregorianCalendar;
 import java.util.Hashtable;
 import java.util.List;
 import java.util.Map;
 import java.util.Map.Entry;
 import java.util.regex.Matcher;
 import java.util.regex.Pattern;
 import javax.net.ssl.SSLContext;
 import javax.net.ssl.TrustManager;
 import javax.net.ssl.X509TrustManager;
 import org.apache.commons.lang.StringUtils;
 import org.apache.http.HttpResponse;
 import org.apache.http.client.HttpClient;
 import org.apache.http.client.entity.UrlEncodedFormEntity;
 import org.apache.http.client.methods.HttpDelete;
 import org.apache.http.client.methods.HttpGet;
 import org.apache.http.client.methods.HttpPost;
 import org.apache.http.client.methods.HttpPut;
 import org.apache.http.conn.ClientConnectionManager;
 import org.apache.http.conn.scheme.Scheme;
 import org.apache.http.conn.scheme.SchemeRegistry;
 import org.apache.http.conn.ssl.SSLSocketFactory;
 import org.apache.http.entity.ByteArrayEntity;
 import org.apache.http.entity.StringEntity;
 import org.apache.http.impl.client.DefaultHttpClient;
 import org.apache.http.message.BasicNameValuePair;
 
 public class IDCard
 {
   public static Hashtable<Integer, Integer> errCount = new Hashtable();
 
   public static Hashtable<Integer, Long> stopCheck = new Hashtable();
 
   public static void addErrCount(int userid)
   {
     if (errCount.containsKey(Integer.valueOf(userid))) {
       int count = ((Integer)errCount.get(Integer.valueOf(userid))).intValue();
       if (count >= 2) {
         stopCheck.put(Integer.valueOf(userid), 
           Long.valueOf(3600000L + System.currentTimeMillis()));
         errCount.remove(Integer.valueOf(userid));
       } else {
         errCount.put(Integer.valueOf(userid), Integer.valueOf(2));
       }
     } else {
       errCount.put(Integer.valueOf(userid), Integer.valueOf(1));
     }
   }
 
   public static boolean isStopCheck(int userid)
   {
     boolean re = false;
     if (stopCheck.containsKey(Integer.valueOf(userid))) {
       long time = ((Long)stopCheck.get(Integer.valueOf(userid))).longValue();
       if (System.currentTimeMillis() < time)
         re = true;
       else {
         stopCheck.remove(Integer.valueOf(userid));
       }
     }
     return re;
   }
 
   public static String IDCardValidate(String IDStr)
     throws Exception
   {
     String[] ValCodeArr = { "1", "0", "X", "9", "8", "7", "6", "5", "4", 
       "3", "2" };
     String[] Wi = { "7", "9", "10", "5", "8", "4", "2", "1", "6", "3", "7", 
       "9", "10", "5", "8", "4", "2" };
     String Ai = "";
 
     if (IDStr.length() != 18) {
       return "身份证无效，不是合法的身份证号码";
     }
 
     if (IDStr.length() == 18) {
       Ai = IDStr.substring(0, 17);
     }
     if (!isNumeric(Ai))
     {
       return "身份证无效，不是合法的身份证号码";
     }
 
     String strYear = Ai.substring(6, 10);
     String strMonth = Ai.substring(10, 12);
     String strDay = Ai.substring(12, 14);
     if (!isDate(strYear + "-" + strMonth + "-" + strDay))
     {
       return "身份证无效，不是合法的身份证号码";
     }
     int age = SanGuoUtil.YEAR - Integer.valueOf(strYear).intValue();
     if (age < 18) {
       return "您未满18周岁，不能申请认证";
     }
     GregorianCalendar gc = new GregorianCalendar();
     SimpleDateFormat s = new SimpleDateFormat("yyyy-MM-dd");
     try {
       if ((gc.get(1) - Integer.parseInt(strYear) > 150) || 
         (gc.getTime().getTime() - s.parse(
         strYear + "-" + strMonth + "-" + strDay).getTime() < 0L))
       {
         return "身份证生日不在有效范围";
       }
     } catch (NumberFormatException e) {
       e.printStackTrace();
     } catch (ParseException e) {
       e.printStackTrace();
     }
     if ((Integer.parseInt(strMonth) > 12) || (Integer.parseInt(strMonth) == 0))
     {
       return "身份证无效，不是合法的身份证号码";
     }
     if ((Integer.parseInt(strDay) > 31) || (Integer.parseInt(strDay) == 0))
     {
       return "身份证无效，不是合法的身份证号码";
     }
 
     Hashtable h = GetAreaCode();
     if (h.get(Ai.substring(0, 2)) == null)
     {
       return "身份证无效，不是合法的身份证号码";
     }
 
     int TotalmulAiWi = 0;
     for (int i = 0; i < 17; i++)
     {
       TotalmulAiWi = TotalmulAiWi + 
         Integer.parseInt(String.valueOf(Ai.charAt(i))) * 
         Integer.parseInt(Wi[i]);
     }
 
     int modValue = TotalmulAiWi % 11;
     String strVerifyCode = ValCodeArr[modValue];
     Ai = Ai + strVerifyCode;
 
     if (IDStr.length() == 18) {
       if (!Ai.equals(IDStr))
       {
         return "身份证无效，不是合法的身份证号码";
       }
     }
     else return "";
 
     return "";
   }
 
   private static Hashtable GetAreaCode()
   {
     Hashtable hashtable = new Hashtable();
     hashtable.put("11", "北京");
     hashtable.put("12", "天津");
     hashtable.put("13", "河北");
     hashtable.put("14", "山西");
     hashtable.put("15", "内蒙古");
     hashtable.put("21", "辽宁");
     hashtable.put("22", "吉林");
     hashtable.put("23", "黑龙江");
     hashtable.put("31", "上海");
     hashtable.put("32", "江苏");
     hashtable.put("33", "浙江");
     hashtable.put("34", "安徽");
     hashtable.put("35", "福建");
     hashtable.put("36", "江西");
     hashtable.put("37", "山东");
     hashtable.put("41", "河南");
     hashtable.put("42", "湖北");
     hashtable.put("43", "湖南");
     hashtable.put("44", "广东");
     hashtable.put("45", "广西");
     hashtable.put("46", "海南");
     hashtable.put("50", "重庆");
     hashtable.put("51", "四川");
     hashtable.put("52", "贵州");
     hashtable.put("53", "云南");
     hashtable.put("54", "西藏");
     hashtable.put("61", "陕西");
     hashtable.put("62", "甘肃");
     hashtable.put("63", "青海");
     hashtable.put("64", "宁夏");
     hashtable.put("65", "新疆");
     hashtable.put("71", "台湾");
     hashtable.put("81", "香港");
     hashtable.put("82", "澳门");
 
     return hashtable;
   }
 
   private static boolean isNumeric(String str)
   {
     Pattern pattern = Pattern.compile("[0-9]*");
     Matcher isNum = pattern.matcher(str);
     if (isNum.matches()) {
       return true;
     }
     return false;
   }
 
   public static boolean isDate(String strDate)
   {
     Pattern pattern = 
       Pattern.compile("^((\\d{2}(([02468][048])|([13579][26]))[\\-\\/\\s]?((((0?[13578])|(1[02]))[\\-\\/\\s]?((0?[1-9])|([1-2][0-9])|(3[01])))|(((0?[469])|(11))[\\-\\/\\s]?((0?[1-9])|([1-2][0-9])|(30)))|(0?2[\\-\\/\\s]?((0?[1-9])|([1-2][0-9])))))|(\\d{2}(([02468][1235679])|([13579][01345789]))[\\-\\/\\s]?((((0?[13578])|(1[02]))[\\-\\/\\s]?((0?[1-9])|([1-2][0-9])|(3[01])))|(((0?[469])|(11))[\\-\\/\\s]?((0?[1-9])|([1-2][0-9])|(30)))|(0?2[\\-\\/\\s]?((0?[1-9])|(1[0-9])|(2[0-8]))))))(\\s(((0?[0-9])|([1-2][0-3]))\\:([0-5]?[0-9])((\\s)|(\\:([0-5]?[0-9])))))?$");
     Matcher m = pattern.matcher(strDate);
     if (m.matches()) {
       return true;
     }
     return false;
   }
 
   public static boolean checkStringIsChinaese(String str)
   {
     boolean ff = false;
     for (int i = 0; i < str.length(); i++) {
       String bb = str.substring(i, i + 1);
       boolean cc = Pattern.matches("[一-龥]", bb);
       if (cc) {
         ff = true;
         break;
       }
     }
     return ff;
   }
 
   public static HttpResponse doGet(String host, String path, String method, Map<String, String> headers, Map<String, String> querys)
     throws Exception
   {
     HttpClient httpClient = wrapClient(host);
 
     HttpGet request = new HttpGet(buildUrl(host, path, querys));
     for (Map.Entry e : headers.entrySet()) {
       request.addHeader((String)e.getKey(), (String)e.getValue());
     }
 
     return httpClient.execute(request);
   }
 
   public static HttpResponse doPost(String host, String path, String method, Map<String, String> headers, Map<String, String> querys, Map<String, String> bodys)
     throws Exception
   {
     HttpClient httpClient = wrapClient(host);
 
     HttpPost request = new HttpPost(buildUrl(host, path, querys));
     for (Map.Entry e : headers.entrySet()) {
       request.addHeader((String)e.getKey(), (String)e.getValue());
     }
 
     if (bodys != null) {
       List nameValuePairList = new ArrayList();
 
       for (String key : bodys.keySet()) {
         nameValuePairList.add(new BasicNameValuePair(key, 
           (String)bodys
           .get(key)));
       }
       UrlEncodedFormEntity formEntity = new UrlEncodedFormEntity(
         nameValuePairList, "utf-8");
       formEntity
         .setContentType("application/x-www-form-urlencoded; charset=UTF-8");
       request.setEntity(formEntity);
     }
 
     return httpClient.execute(request);
   }
 
   public static HttpResponse doPost(String host, String path, String method, Map<String, String> headers, Map<String, String> querys, String body)
     throws Exception
   {
     HttpClient httpClient = wrapClient(host);
 
     HttpPost request = new HttpPost(buildUrl(host, path, querys));
     for (Map.Entry e : headers.entrySet()) {
       request.addHeader((String)e.getKey(), (String)e.getValue());
     }
 
     if (StringUtils.isNotBlank(body)) {
       request.setEntity(new StringEntity(body, "utf-8"));
     }
 
     return httpClient.execute(request);
   }
 
   public static HttpResponse doPost(String host, String path, String method, Map<String, String> headers, Map<String, String> querys, byte[] body)
     throws Exception
   {
     HttpClient httpClient = wrapClient(host);
 
     HttpPost request = new HttpPost(buildUrl(host, path, querys));
     for (Map.Entry e : headers.entrySet()) {
       request.addHeader((String)e.getKey(), (String)e.getValue());
     }
 
     if (body != null) {
       request.setEntity(new ByteArrayEntity(body));
     }
 
     return httpClient.execute(request);
   }
 
   public static HttpResponse doPut(String host, String path, String method, Map<String, String> headers, Map<String, String> querys, String body)
     throws Exception
   {
     HttpClient httpClient = wrapClient(host);
 
     HttpPut request = new HttpPut(buildUrl(host, path, querys));
     for (Map.Entry e : headers.entrySet()) {
       request.addHeader((String)e.getKey(), (String)e.getValue());
     }
 
     if (StringUtils.isNotBlank(body)) {
       request.setEntity(new StringEntity(body, "utf-8"));
     }
 
     return httpClient.execute(request);
   }
 
   public static HttpResponse doPut(String host, String path, String method, Map<String, String> headers, Map<String, String> querys, byte[] body)
     throws Exception
   {
     HttpClient httpClient = wrapClient(host);
 
     HttpPut request = new HttpPut(buildUrl(host, path, querys));
     for (Map.Entry e : headers.entrySet()) {
       request.addHeader((String)e.getKey(), (String)e.getValue());
     }
 
     if (body != null) {
       request.setEntity(new ByteArrayEntity(body));
     }
 
     return httpClient.execute(request);
   }
 
   public static HttpResponse doDelete(String host, String path, String method, Map<String, String> headers, Map<String, String> querys)
     throws Exception
   {
     HttpClient httpClient = wrapClient(host);
 
     HttpDelete request = new HttpDelete(buildUrl(host, path, querys));
     for (Map.Entry e : headers.entrySet()) {
       request.addHeader((String)e.getKey(), (String)e.getValue());
     }
 
     return httpClient.execute(request);
   }
 
   private static String buildUrl(String host, String path, Map<String, String> querys) throws UnsupportedEncodingException
   {
     StringBuilder sbUrl = new StringBuilder();
     sbUrl.append(host);
     if (!StringUtils.isBlank(path)) {
       sbUrl.append(path);
     }
     if (querys != null) {
       StringBuilder sbQuery = new StringBuilder();
       for (Map.Entry query : querys.entrySet()) {
         if (sbQuery.length() > 0) {
           sbQuery.append("&");
         }
         if ((StringUtils.isBlank((String)query.getKey())) && 
           (!StringUtils.isBlank((String)query.getValue()))) {
           sbQuery.append((String)query.getValue());
         }
         if (!StringUtils.isBlank((String)query.getKey())) {
           sbQuery.append((String)query.getKey());
           if (!StringUtils.isBlank((String)query.getValue())) {
             sbQuery.append("=");
             sbQuery.append(URLEncoder.encode((String)query.getValue(), 
               "utf-8"));
           }
         }
       }
       if (sbQuery.length() > 0) {
         sbUrl.append("?").append(sbQuery);
       }
     }
 
     return sbUrl.toString();
   }
 
   private static HttpClient wrapClient(String host) {
     HttpClient httpClient = new DefaultHttpClient();
     if (host.startsWith("https://")) {
       sslClient(httpClient);
     }
 
     return httpClient;
   }
 
   private static void sslClient(HttpClient httpClient) {
     try {
       SSLContext ctx = SSLContext.getInstance("TLS");
       X509TrustManager tm = new IDCard.1();
 
       ctx.init(null, new TrustManager[] { tm }, null);
       SSLSocketFactory ssf = new SSLSocketFactory(ctx);
       ssf.setHostnameVerifier(SSLSocketFactory.ALLOW_ALL_HOSTNAME_VERIFIER);
       ClientConnectionManager ccm = httpClient.getConnectionManager();
       SchemeRegistry registry = ccm.getSchemeRegistry();
       registry.register(new Scheme("https", ssf, 443));
     } catch (KeyManagementException ex) {
       throw new RuntimeException(ex);
     } catch (NoSuchAlgorithmException ex) {
       throw new RuntimeException(ex);
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.IDCard
 * JD-Core Version:    0.6.2
 */