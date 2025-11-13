 package com.game.xiyou;
 
 import com.game.xiyou.mtk.bean.Subarea_Info;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import java.io.BufferedReader;
 import java.io.BufferedWriter;
 import java.io.ByteArrayOutputStream;
 import java.io.DataInputStream;
 import java.io.DataOutputStream;
 import java.io.IOException;
 import java.io.InputStream;
 import java.io.InputStreamReader;
 import java.io.OutputStream;
 import java.io.OutputStreamWriter;
 import java.io.PrintStream;
 import java.net.HttpURLConnection;
 import java.net.MalformedURLException;
 import java.net.URL;
 import java.net.URLConnection;
 import java.security.SecureRandom;
 import java.util.ArrayList;
 import java.util.Enumeration;
 import java.util.HashMap;
 import java.util.Iterator;
 import java.util.List;
 import java.util.Map;
 import java.util.Map.Entry;
 import java.util.Set;
 import javax.net.ssl.HostnameVerifier;
 import javax.net.ssl.HttpsURLConnection;
 import javax.net.ssl.SSLContext;
 import javax.net.ssl.SSLSocketFactory;
 import javax.net.ssl.TrustManager;
 import javax.servlet.http.HttpServletRequest;
 import net.sf.json.JSONObject;
 
 public class HttpUtils
 {
   private static final String URL_PARAM_CONNECT_FLAG = "&";
   private static HostnameVerifier ignoreHostnameVerifier = new HttpUtils.1();
 
   private static TrustManager ignoreCertificationTrustManger = new HttpUtils.2();
 
   public static List URLGet(String strtTotalURL)
     throws IOException
   {
     List result = new ArrayList();
     URL url = new URL(strtTotalURL);
     HttpURLConnection con = (HttpURLConnection)url.openConnection();
     con.setUseCaches(false);
     HttpURLConnection.setFollowRedirects(true);
     BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
     while (true) {
       String line = in.readLine();
       if (line == null) {
         break;
       }
       result.add(line);
     }
 
     in.close();
     return result;
   }
 
   public static Map getParameters(List a) {
     Map m = new HashMap();
     if (a != null) {
       String[] t = (String[])null;
       for (int i = 0; i < a.size(); i++) {
         t = ((String)a.get(i)).split(":");
         if (t != null)
           try {
             m.put(t[0].toLowerCase(), t[1]);
           } catch (ArrayIndexOutOfBoundsException localArrayIndexOutOfBoundsException) {
           }
       }
     }
     return m;
   }
 
   public static List URLGet(String strUrl, Map map)
     throws IOException
   {
     String strtTotalURL = "";
     List result = new ArrayList();
     if (strtTotalURL.indexOf("?") == -1)
       strtTotalURL = strUrl + "?" + getUrl(map);
     else {
       strtTotalURL = strUrl + "&" + getUrl(map);
     }
     URL url = new URL(strtTotalURL);
     HttpURLConnection con = (HttpURLConnection)url.openConnection();
     con.setUseCaches(false);
     HttpURLConnection.setFollowRedirects(true);
     BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
     while (true) {
       String line = in.readLine();
       if (line == null) {
         break;
       }
       result.add(line);
     }
 
     in.close();
     return result; } 
   // ERROR //
   public static String URLPost(String strUrl, String para) throws IOException { // Byte code:
     //   0: new 169	java/lang/StringBuffer
     //   3: dup
     //   4: invokespecial 171	java/lang/StringBuffer:<init>	()V
     //   7: astore_2
     //   8: aconst_null
     //   9: astore_3
     //   10: aconst_null
     //   11: astore 4
     //   13: aconst_null
     //   14: astore 5
     //   16: aconst_null
     //   17: astore 6
     //   19: aload_0
     //   20: ldc 141
     //   22: invokevirtual 143	java/lang/String:indexOf	(Ljava/lang/String;)I
     //   25: iconst_m1
     //   26: if_icmpne +30 -> 56
     //   29: new 147	java/lang/StringBuilder
     //   32: dup
     //   33: aload_0
     //   34: invokestatic 149	java/lang/String:valueOf	(Ljava/lang/Object;)Ljava/lang/String;
     //   37: invokespecial 153	java/lang/StringBuilder:<init>	(Ljava/lang/String;)V
     //   40: ldc 141
     //   42: invokevirtual 154	java/lang/StringBuilder:append	(Ljava/lang/String;)Ljava/lang/StringBuilder;
     //   45: aload_1
     //   46: invokevirtual 154	java/lang/StringBuilder:append	(Ljava/lang/String;)Ljava/lang/StringBuilder;
     //   49: invokevirtual 162	java/lang/StringBuilder:toString	()Ljava/lang/String;
     //   52: astore_3
     //   53: goto +27 -> 80
     //   56: new 147	java/lang/StringBuilder
     //   59: dup
     //   60: aload_0
     //   61: invokestatic 149	java/lang/String:valueOf	(Ljava/lang/Object;)Ljava/lang/String;
     //   64: invokespecial 153	java/lang/StringBuilder:<init>	(Ljava/lang/String;)V
     //   67: ldc 8
     //   69: invokevirtual 154	java/lang/StringBuilder:append	(Ljava/lang/String;)Ljava/lang/StringBuilder;
     //   72: aload_1
     //   73: invokevirtual 154	java/lang/StringBuilder:append	(Ljava/lang/String;)Ljava/lang/StringBuilder;
     //   76: invokevirtual 162	java/lang/StringBuilder:toString	()Ljava/lang/String;
     //   79: astore_3
     //   80: new 42	java/net/URL
     //   83: dup
     //   84: aload_3
     //   85: invokespecial 44	java/net/URL:<init>	(Ljava/lang/String;)V
     //   88: astore 7
     //   90: aload 7
     //   92: invokevirtual 47	java/net/URL:openConnection	()Ljava/net/URLConnection;
     //   95: checkcast 51	java/net/HttpURLConnection
     //   98: astore 4
     //   100: aload 4
     //   102: iconst_1
     //   103: invokevirtual 172	java/net/HttpURLConnection:setDoInput	(Z)V
     //   106: aload 4
     //   108: iconst_1
     //   109: invokevirtual 175	java/net/HttpURLConnection:setDoOutput	(Z)V
     //   112: aload 4
     //   114: iconst_0
     //   115: invokevirtual 178	java/net/HttpURLConnection:setAllowUserInteraction	(Z)V
     //   118: aload 4
     //   120: iconst_0
     //   121: invokevirtual 53	java/net/HttpURLConnection:setUseCaches	(Z)V
     //   124: aload 4
     //   126: sipush 30000
     //   129: invokevirtual 181	java/net/HttpURLConnection:setConnectTimeout	(I)V
     //   132: aload 4
     //   134: ldc 185
     //   136: invokevirtual 187	java/net/HttpURLConnection:setRequestMethod	(Ljava/lang/String;)V
     //   139: aload 4
     //   141: ldc 190
     //   143: ldc 192
     //   145: invokevirtual 194	java/net/HttpURLConnection:setRequestProperty	(Ljava/lang/String;Ljava/lang/String;)V
     //   148: new 198	java/io/BufferedWriter
     //   151: dup
     //   152: new 200	java/io/OutputStreamWriter
     //   155: dup
     //   156: aload 4
     //   158: invokevirtual 202	java/net/HttpURLConnection:getOutputStream	()Ljava/io/OutputStream;
     //   161: invokespecial 206	java/io/OutputStreamWriter:<init>	(Ljava/io/OutputStream;)V
     //   164: invokespecial 209	java/io/BufferedWriter:<init>	(Ljava/io/Writer;)V
     //   167: astore 6
     //   169: aload 6
     //   171: aload_1
     //   172: invokevirtual 212	java/io/BufferedWriter:write	(Ljava/lang/String;)V
     //   175: aload 6
     //   177: invokevirtual 215	java/io/BufferedWriter:flush	()V
     //   180: aload 6
     //   182: invokevirtual 218	java/io/BufferedWriter:close	()V
     //   185: new 60	java/io/BufferedReader
     //   188: dup
     //   189: new 62	java/io/InputStreamReader
     //   192: dup
     //   193: aload 4
     //   195: invokevirtual 64	java/net/HttpURLConnection:getInputStream	()Ljava/io/InputStream;
     //   198: invokespecial 68	java/io/InputStreamReader:<init>	(Ljava/io/InputStream;)V
     //   201: invokespecial 71	java/io/BufferedReader:<init>	(Ljava/io/Reader;)V
     //   204: astore 5
     //   206: aload 5
     //   208: invokevirtual 74	java/io/BufferedReader:readLine	()Ljava/lang/String;
     //   211: astore 8
     //   213: aload 8
     //   215: ifnonnull +6 -> 221
     //   218: goto +87 -> 305
     //   221: aload_2
     //   222: aload 8
     //   224: invokevirtual 219	java/lang/StringBuffer:append	(Ljava/lang/String;)Ljava/lang/StringBuffer;
     //   227: pop
     //   228: goto -22 -> 206
     //   231: astore 7
     //   233: aload 7
     //   235: invokevirtual 222	java/lang/Exception:printStackTrace	()V
     //   238: aload 6
     //   240: invokevirtual 218	java/io/BufferedWriter:close	()V
     //   243: goto +5 -> 248
     //   246: astore 10
     //   248: aload 5
     //   250: invokevirtual 84	java/io/BufferedReader:close	()V
     //   253: goto +5 -> 258
     //   256: astore 10
     //   258: aload 4
     //   260: invokevirtual 227	java/net/HttpURLConnection:disconnect	()V
     //   263: goto +5 -> 268
     //   266: astore 10
     //   268: aconst_null
     //   269: areturn
     //   270: astore 9
     //   272: aload 6
     //   274: invokevirtual 218	java/io/BufferedWriter:close	()V
     //   277: goto +5 -> 282
     //   280: astore 10
     //   282: aload 5
     //   284: invokevirtual 84	java/io/BufferedReader:close	()V
     //   287: goto +5 -> 292
     //   290: astore 10
     //   292: aload 4
     //   294: invokevirtual 227	java/net/HttpURLConnection:disconnect	()V
     //   297: goto +5 -> 302
     //   300: astore 10
     //   302: aload 9
     //   304: athrow
     //   305: aload 6
     //   307: invokevirtual 218	java/io/BufferedWriter:close	()V
     //   310: goto +5 -> 315
     //   313: astore 10
     //   315: aload 5
     //   317: invokevirtual 84	java/io/BufferedReader:close	()V
     //   320: goto +5 -> 325
     //   323: astore 10
     //   325: aload 4
     //   327: invokevirtual 227	java/net/HttpURLConnection:disconnect	()V
     //   330: goto +5 -> 335
     //   333: astore 10
     //   335: aload_2
     //   336: invokevirtual 230	java/lang/StringBuffer:toString	()Ljava/lang/String;
     //   339: areturn
     //
     // Exception table:
     //   from	to	target	type
     //   80	231	231	java/lang/Exception
     //   238	243	246	java/lang/Exception
     //   248	253	256	java/lang/Exception
     //   258	263	266	java/lang/Exception
     //   80	238	270	finally
     //   272	277	280	java/lang/Exception
     //   282	287	290	java/lang/Exception
     //   292	297	300	java/lang/Exception
     //   305	310	313	java/lang/Exception
     //   315	320	323	java/lang/Exception
     //   325	330	333	java/lang/Exception } 
   // ERROR //
   public static String URLPost1(String strUrl, String para) throws Exception { // Byte code:
     //   0: new 169	java/lang/StringBuffer
     //   3: dup
     //   4: invokespecial 171	java/lang/StringBuffer:<init>	()V
     //   7: astore_2
     //   8: aconst_null
     //   9: astore_3
     //   10: aconst_null
     //   11: astore 4
     //   13: aconst_null
     //   14: astore 5
     //   16: aconst_null
     //   17: astore 6
     //   19: aload_0
     //   20: astore_3
     //   21: new 42	java/net/URL
     //   24: dup
     //   25: aload_3
     //   26: invokespecial 44	java/net/URL:<init>	(Ljava/lang/String;)V
     //   29: astore 7
     //   31: aload 7
     //   33: invokevirtual 47	java/net/URL:openConnection	()Ljava/net/URLConnection;
     //   36: checkcast 51	java/net/HttpURLConnection
     //   39: astore 4
     //   41: aload 4
     //   43: iconst_1
     //   44: invokevirtual 172	java/net/HttpURLConnection:setDoInput	(Z)V
     //   47: aload 4
     //   49: iconst_1
     //   50: invokevirtual 175	java/net/HttpURLConnection:setDoOutput	(Z)V
     //   53: aload 4
     //   55: iconst_0
     //   56: invokevirtual 178	java/net/HttpURLConnection:setAllowUserInteraction	(Z)V
     //   59: aload 4
     //   61: iconst_0
     //   62: invokevirtual 53	java/net/HttpURLConnection:setUseCaches	(Z)V
     //   65: aload 4
     //   67: sipush 5000
     //   70: invokevirtual 181	java/net/HttpURLConnection:setConnectTimeout	(I)V
     //   73: aload 4
     //   75: ldc 185
     //   77: invokevirtual 187	java/net/HttpURLConnection:setRequestMethod	(Ljava/lang/String;)V
     //   80: aload 4
     //   82: ldc 190
     //   84: ldc 192
     //   86: invokevirtual 194	java/net/HttpURLConnection:setRequestProperty	(Ljava/lang/String;Ljava/lang/String;)V
     //   89: new 198	java/io/BufferedWriter
     //   92: dup
     //   93: new 200	java/io/OutputStreamWriter
     //   96: dup
     //   97: aload 4
     //   99: invokevirtual 202	java/net/HttpURLConnection:getOutputStream	()Ljava/io/OutputStream;
     //   102: invokespecial 206	java/io/OutputStreamWriter:<init>	(Ljava/io/OutputStream;)V
     //   105: invokespecial 209	java/io/BufferedWriter:<init>	(Ljava/io/Writer;)V
     //   108: astore 6
     //   110: aload 6
     //   112: aload_1
     //   113: invokevirtual 212	java/io/BufferedWriter:write	(Ljava/lang/String;)V
     //   116: aload 6
     //   118: invokevirtual 215	java/io/BufferedWriter:flush	()V
     //   121: aload 6
     //   123: invokevirtual 218	java/io/BufferedWriter:close	()V
     //   126: new 60	java/io/BufferedReader
     //   129: dup
     //   130: new 62	java/io/InputStreamReader
     //   133: dup
     //   134: aload 4
     //   136: invokevirtual 64	java/net/HttpURLConnection:getInputStream	()Ljava/io/InputStream;
     //   139: invokespecial 68	java/io/InputStreamReader:<init>	(Ljava/io/InputStream;)V
     //   142: invokespecial 71	java/io/BufferedReader:<init>	(Ljava/io/Reader;)V
     //   145: astore 5
     //   147: aload 5
     //   149: invokevirtual 74	java/io/BufferedReader:readLine	()Ljava/lang/String;
     //   152: astore 8
     //   154: aload 8
     //   156: ifnonnull +6 -> 162
     //   159: goto +53 -> 212
     //   162: aload_2
     //   163: aload 8
     //   165: invokevirtual 219	java/lang/StringBuffer:append	(Ljava/lang/String;)Ljava/lang/StringBuffer;
     //   168: pop
     //   169: goto -22 -> 147
     //   172: astore 7
     //   174: aload 7
     //   176: athrow
     //   177: astore 9
     //   179: aload 6
     //   181: invokevirtual 218	java/io/BufferedWriter:close	()V
     //   184: goto +5 -> 189
     //   187: astore 10
     //   189: aload 5
     //   191: invokevirtual 84	java/io/BufferedReader:close	()V
     //   194: goto +5 -> 199
     //   197: astore 10
     //   199: aload 4
     //   201: invokevirtual 227	java/net/HttpURLConnection:disconnect	()V
     //   204: goto +5 -> 209
     //   207: astore 10
     //   209: aload 9
     //   211: athrow
     //   212: aload 6
     //   214: invokevirtual 218	java/io/BufferedWriter:close	()V
     //   217: goto +5 -> 222
     //   220: astore 10
     //   222: aload 5
     //   224: invokevirtual 84	java/io/BufferedReader:close	()V
     //   227: goto +5 -> 232
     //   230: astore 10
     //   232: aload 4
     //   234: invokevirtual 227	java/net/HttpURLConnection:disconnect	()V
     //   237: goto +5 -> 242
     //   240: astore 10
     //   242: aload_2
     //   243: invokevirtual 230	java/lang/StringBuffer:toString	()Ljava/lang/String;
     //   246: areturn
     //
     // Exception table:
     //   from	to	target	type
     //   21	172	172	java/lang/Exception
     //   21	177	177	finally
     //   179	184	187	java/lang/Exception
     //   189	194	197	java/lang/Exception
     //   199	204	207	java/lang/Exception
     //   212	217	220	java/lang/Exception
     //   222	227	230	java/lang/Exception
     //   232	237	240	java/lang/Exception } 
   public static List yeeURLPost(String strUrl, Map map) throws IOException { StringBuffer sb = new StringBuffer();
     String content = "";
     content = getUrl(map);
     String totalURL = null;
     if (strUrl.indexOf("?") == -1)
       totalURL = strUrl + "?" + content;
     else {
       totalURL = strUrl + "&" + content;
     }
 
     URL url = new URL(totalURL);
     HttpURLConnection con = (HttpURLConnection)url.openConnection();
     con.setDoInput(true);
     con.setDoOutput(true);
     con.setAllowUserInteraction(false);
     con.setUseCaches(false);
     con.setRequestMethod("POST");
     con.setRequestProperty("Content-Type", "application/x-www-form-urlencoded;charset=GBK");
     BufferedWriter bout = new BufferedWriter(new OutputStreamWriter(con.getOutputStream()));
     bout.write(content);
     bout.flush();
     bout.close();
     BufferedReader bin = new BufferedReader(new InputStreamReader(con.getInputStream()));
 
     List result = new ArrayList();
     while (true) {
       String line = bin.readLine();
       if (line == null)
       {
         break;
       }
       result.add(line);
     }
 
     return result;
   }
 
   public static String PostData(String remoteurl, String content)
   {
     StringBuffer sb = new StringBuffer();
     try {
       URL url = new URL(remoteurl);
       URLConnection conn = url.openConnection();
 
       conn.setDoOutput(true);
 
       OutputStreamWriter out = new OutputStreamWriter(conn.getOutputStream());
 
       out.write(content);
       out.flush();
       out.close();
       BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
       String line = null;
       while ((line = reader.readLine()) != null)
         sb.append(line);
     }
     catch (Exception localException)
     {
     }
     return sb.toString();
   }
 
   public static String getUrl(Map map)
   {
     if ((map == null) || (map.keySet().size() == 0)) {
       return "";
     }
     StringBuffer url = new StringBuffer();
     Set keys = map.keySet();
     for (Iterator i = keys.iterator(); i.hasNext(); ) {
       String key = String.valueOf(i.next());
       if (map.containsKey(key)) {
         url.append(key).append("=").append(String.valueOf(map.get(key))).append("&");
       }
     }
     String strURL = "";
     strURL = url.toString();
     if ("&".equals(strURL.charAt(strURL.length() - 1))) {
       strURL = strURL.substring(0, strURL.length() - 1);
     }
     return strURL;
   }
 
   public static Map getParameters(String str, String split) {
     Map m = new HashMap();
     if (str != null) {
       String[] s = str.split("|");
       if (s != null) {
         String[] t = (String[])null;
         for (int i = 0; i < s.length; i++) {
           t = s[i].split("=");
           if (t != null) {
             m.put(t[0], t[1]);
             t = (String[])null;
           }
         }
       }
     }
     return m;
   }
 
   private static void debugRequestParams(HttpServletRequest request)
   {
     String uri = request.getRequestURI();
     Enumeration e = request.getParameterNames();
     StringBuffer logBf = new StringBuffer();
     while (e.hasMoreElements()) {
       String paramName = (String)e.nextElement();
       logBf.append(paramName)
         .append("=").append(request.getParameter(paramName))
         .append("&");
     }
     uri = uri + "?" + logBf.toString();
   }
 
   public static void main(String[] args) {
     String url = "";
     Map params = new HashMap();
 
     List res = null;
     try {
       for (int i = 0; i <= 100; i++)
         res = URLGet(url, params);
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
   }
 
   public static String getUserList(int userid, int areaid)
   {
     ArrayList list = MTK_Logic.common_getSubareaInfo();
     for (int i = 0; i < list.size(); i++) {
       Subarea_Info info = (Subarea_Info)list.get(i);
       if (info.getId() == areaid) {
         String url = info.getUrl();
         url = url.substring(0, url.indexOf("Start_java"));
         url = url + "jsp/porta/page_pay/userlist.jsp";
         try
         {
           return URLPost(url, "userid=" + userid);
         }
         catch (IOException e) {
           e.printStackTrace();
         }
       }
     }
     return "";
   }
 
   public static String insertPagePay(int areaid, int roleid, int rmb, String ip) {
     ArrayList list = MTK_Logic.common_getSubareaInfo();
     for (int i = 0; i < list.size(); i++) {
       Subarea_Info info = (Subarea_Info)list.get(i);
       if (info.getId() == areaid) {
         String url = info.getUrl();
         url = url.substring(0, url.indexOf("Start_java"));
         url = url + "jsp/porta/page_pay/insertPay.jsp";
         try
         {
           return URLPost(url, "areaid=" + areaid + "&roleid=" + roleid + "&rmb=" + rmb + "&ip=" + ip);
         }
         catch (IOException e) {
           e.printStackTrace();
         }
       }
     }
     return "";
   }
 
   public static String getHttpsMethod(String urlString)
   {
     ByteArrayOutputStream buffer = new ByteArrayOutputStream(512);
     try
     {
       URL url = new URL(urlString);
 
       HttpsURLConnection.setDefaultHostnameVerifier(ignoreHostnameVerifier);
 
       HttpsURLConnection connection = (HttpsURLConnection)url.openConnection();
 
       connection.setConnectTimeout(30000);
 
       TrustManager[] tm = { ignoreCertificationTrustManger };
       SSLContext sslContext = SSLContext.getInstance("SSL", "SunJSSE");
       sslContext.init(null, tm, new SecureRandom());
 
       SSLSocketFactory ssf = sslContext.getSocketFactory();
       connection.setSSLSocketFactory(ssf);
 
       InputStream reader = connection.getInputStream();
       byte[] bytes = new byte[512];
       int length = reader.read(bytes);
       do
       {
         buffer.write(bytes, 0, length);
         length = reader.read(bytes);
       }while (length > 0);
 
       reader.close();
 
       connection.disconnect();
     } catch (Exception ex) {
       ex.printStackTrace();
     }
 
     String repString = new String(buffer.toByteArray());
 
     return repString;
   }
 
   public static byte[] getByteByDataInputStream(DataInputStream datainputstream) throws IOException {
     try {
       ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
       int i1 = 0;
       int j1 = 0;
       byte[] abyte0 = new byte[256];
       while ((i1 = datainputstream.read(abyte0)) != -1) {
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
 
   public static byte[] URLGet(String strUrl, Map<String, String> paras, Map<String, String> headers)
   {
     String strtTotalURL = "";
     BufferedReader in = null;
     InputStream inputS = null;
     HttpURLConnection con = null;
     byte[] reponseBytes = (byte[])null;
     if (strtTotalURL.indexOf("?") == -1)
       strtTotalURL = strUrl + "?" + getUrl(paras);
     else
       strtTotalURL = strUrl + "&" + getUrl(paras);
     try
     {
       URL url = new URL(strtTotalURL);
       con = (HttpURLConnection)url.openConnection();
       con.setUseCaches(false);
       con.setConnectTimeout(30000);
       Set keys = headers.keySet();
       for (Iterator i = keys.iterator(); i.hasNext(); ) {
         String key = (String)i.next();
         if (headers.containsKey(key)) {
           con.setRequestProperty(key, (String)headers.get(key));
         }
       }
 
       inputS = con.getInputStream();
       reponseBytes = getInputStream(new DataInputStream(inputS));
     }
     catch (Exception e)
     {
       System.out.println("strUrl=" + strUrl);
       e.printStackTrace();
       return null;
     } finally {
       try {
         inputS.close();
       } catch (Exception localException4) {
       }
       try {
         in.close();
       } catch (Exception localException5) {
       }
       try {
         con.disconnect();
       } catch (Exception localException6) {
       }
     }
     return reponseBytes;
   }
 
   public static byte[] getInputStream(InputStream inStream) throws Exception
   {
     ByteArrayOutputStream baos = new ByteArrayOutputStream();
 
     byte[] buffer = new byte[1024];
 
     int len = 0;
     while ((len = inStream.read(buffer)) != -1) {
       baos.write(buffer, 0, len);
     }
 
     inStream.close();
 
     return baos.toByteArray();
   }
 
   public static String sendHttpPost4(String URL, Map<String, Object> map)
   {
     try
     {
       URL url = new URL(URL);
       HttpURLConnection connection = (HttpURLConnection)url
         .openConnection();
       connection.setDoOutput(true);
       connection.setDoInput(true);
       connection.setRequestMethod("POST");
       connection.setUseCaches(false);
       connection.setInstanceFollowRedirects(true);
       connection.setRequestProperty("connection", "Keep-Alive");
 
       connection.connect();
 
       DataOutputStream out = new DataOutputStream(
         connection.getOutputStream());
       JSONObject obj = new JSONObject();
       for (Map.Entry entry : map.entrySet())
       {
         obj.element((String)entry.getKey(), entry.getValue());
       }
 
       System.out.println("pay json is " + obj.toString());
       out.writeBytes(obj.toString());
       out.flush();
       out.close();
 
       BufferedReader reader = new BufferedReader(new InputStreamReader(
         connection.getInputStream()));
 
       StringBuffer sb = new StringBuffer("");
       String lines;
       while ((lines = reader.readLine()) != null) {
         String lines = new String(lines.getBytes(), "utf-8");
         sb.append(lines);
       }
 
       reader.close();
       connection.disconnect();
       return sb.toString();
     } catch (Exception e) {
       e.printStackTrace();
     }return "";
   }
 
   public static String sendJsonPost(String jsonStr, String path)
   {
     byte[] data = jsonStr.getBytes();
 
     String msg = "";
     try {
       URL url = new URL(path);
       HttpURLConnection conn = (HttpURLConnection)url.openConnection();
       conn.setRequestMethod("POST");
       conn.setConnectTimeout(5000);
       conn.setReadTimeout(20000);
 
       conn.setDoOutput(true);
 
       conn.setRequestProperty("Content-Type", "text/xml;charset=UTF-8");
 
       conn.setRequestProperty("Content-Length", String.valueOf(data.length));
       OutputStream outStream = conn.getOutputStream();
       outStream.write(data);
       outStream.close();
 
       if (conn.getResponseCode() == 200)
       {
         BufferedReader in = new BufferedReader(new InputStreamReader(
           conn.getInputStream(), "UTF-8"));
         msg = in.readLine();
         in.close();
       }
       conn.disconnect();
     }
     catch (MalformedURLException e) {
       e.printStackTrace();
     }
     catch (IOException e) {
       e.printStackTrace();
     }
 
     return msg;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.HttpUtils
 * JD-Core Version:    0.6.2
 */