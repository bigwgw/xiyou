 package com.huawei.pay.callback.servlet;
 
 import com.game.xiyou.HttpUtils;
 import com.game.xiyou.pay.PayDAO;
 import com.google.gson.Gson;
 import com.huawei.pay.callback.domain.ResultDomain;
 import com.huawei.pay.callback.util.CommonUtil;
 import com.sjgo5.wapportal.util.Tools;
 import java.io.IOException;
 import java.io.PrintStream;
 import java.io.PrintWriter;
 import java.io.StringWriter;
 import java.io.Writer;
 import java.util.ArrayList;
 import java.util.HashMap;
 import java.util.Iterator;
 import java.util.List;
 import java.util.Map;
 import java.util.Set;
 import javax.servlet.ServletException;
 import javax.servlet.http.HttpServlet;
 import javax.servlet.http.HttpServletRequest;
 import javax.servlet.http.HttpServletResponse;
 import org.codehaus.jackson.map.ObjectMapper;
 
 public class HW_Callback extends HttpServlet
 {
   public static final String devPubKey = "MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAJNR4UrQbUpHXI3re4DLiml+iDSVAgPXNtNNn5snzh9FMe2N6dmGIRr7jJtC+kmqfwAJR2xrtHN5jEbnmqUqKisCAwEAAQ==";
 
   public void doGet(HttpServletRequest request, HttpServletResponse response)
     throws ServletException, IOException
   {
   }
 
   public void doPost(HttpServletRequest request, HttpServletResponse response)
     throws ServletException, IOException
   {
     request.setCharacterEncoding("UTF-8");
 
     Map map = null;
     map = getValue(request);
     if (map == null) {
       System.out.println("  map == null");
       return;
     }
 
     ResultDomain result = new ResultDomain();
     result.setResult(1);
     try
     {
       String sign = (String)map.get("sign");
       String r1_Code = (String)map.get("result");
       String r6_Order = (String)map.get("requestId");
       String r2_TrxId = (String)map.get("orderId");
       String r3_Amt = (String)map.get("amount");
       int r3_Amt_int = 0;
       if (Tools.getInt(r1_Code) == 0) {
         if (r3_Amt.split("[.]").length > 1)
           r3_Amt_int = Integer.parseInt(r3_Amt.split("[.]")[0]);
         else {
           r3_Amt_int = Integer.parseInt(r3_Amt);
         }
         r1_Code = "1";
       } else {
         r3_Amt_int = 0;
         r1_Code = "0";
       }
 
       String tmpkey = "MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAJNR4UrQbUpHXI3re4DLiml+iDSVAgPXNtNNn5snzh9FMe2N6dmGIRr7jJtC+kmqfwAJR2xrtHN5jEbnmqUqKisCAwEAAQ==";
 
       if (CommonUtil.rsaDoCheck(map, sign, tmpkey))
       {
         String strUrl = "http://hfxy.17hf.cn/xiyou_main/jsp/porta/android_huawei/paycallback.jsp?result=" + Tools.getInt(r1_Code) + "&order=" + r6_Order + "&money=" + r3_Amt_int;
 
         List responseStr = HttpUtils.URLGet(strUrl);
 
         if ((responseStr.size() > 0) && (responseStr.get(0).toString().indexOf("OK") > 0)) {
           PayDAO.addOrderCode(r6_Order, 2L, r2_TrxId, Tools.getInt(r1_Code));
           result.setResult(0);
         } else {
           PayDAO.addOrderCode(r6_Order, 0L, responseStr.get(0).toString(), Tools.getInt(r1_Code));
         }
       }
     } catch (Exception e) {
       e.printStackTrace();
     }
 
     Gson resultload = new Gson();
     String resultinfo = resultload.toJson(result);
 
     response.setContentType("application/json");
     response.setCharacterEncoding("UTF-8");
 
     System.out.println("Response string : " + resultinfo);
 
     PrintWriter out = response.getWriter();
     out.print(resultinfo);
     out.close();
   }
 
   public Map<String, Object> getValue(HttpServletRequest request)
   {
     Map map = new HashMap();
 
     List longcodeArray = new ArrayList();
     List messageArray = new ArrayList();
     try
     {
       String keyandValue = "";
       String key = "";
       String value = "";
       Iterator it = request.getParameterMap().keySet().iterator();
       while (it.hasNext()) {
         key = (String)it.next();
         value = ((Object[])request.getParameterMap().get(key))[0]
           .toString();
 
         keyandValue = key + "=" + value;
         map.put(key, value);
         System.out.println(key + "= " + value);
       }
     }
     catch (Exception e) {
       return null;
     }
 
     return map;
   }
 
   private String convertJsonStyle(Object resultMessage)
   {
     ObjectMapper mapper = new ObjectMapper();
     Writer writer = new StringWriter();
     try
     {
       if (resultMessage != null)
       {
         mapper.writeValue(writer, resultMessage);
       }
     }
     catch (Exception localException)
     {
     }
     return writer.toString();
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.huawei.pay.callback.servlet.HW_Callback
 * JD-Core Version:    0.6.2
 */