 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.Base64;
 import com.game.xiyou.mtk.bean.ReqListBean;
 import com.skymobi.buffer.Charset;
 import com.skymobi.buffer.SkymobiBuffer;
 import com.skymobi.handler.SkymobiHandler;
 import java.io.IOException;
 import java.net.URLDecoder;
 import java.util.ArrayList;
 import javax.servlet.ServletException;
 import javax.servlet.ServletOutputStream;
 import javax.servlet.http.HttpServlet;
 import javax.servlet.http.HttpServletRequest;
 import javax.servlet.http.HttpServletResponse;
 
 public class Start_sohu extends HttpServlet
 {
   public void destroy()
   {
   }
 
   public void doGet(HttpServletRequest request, HttpServletResponse response)
     throws ServletException, IOException
   {
     try
     {
       SanguoRequest req = new SanguoRequest();
       SkymobiHandler handler = null;
 
       String ps1 = "";
       String ps2 = "";
       String ps3 = "";
 
       if (request.getParameter("cln_ver") != null) {
         req.setCln_ver(request.getParameter("cln_ver"));
       }
       try
       {
         req.setUser_ip(request.getRemoteAddr());
       }
       catch (Exception localException)
       {
       }
 
       SanguoResponse rtn_response = new SanguoResponse();
       rtn_response.setHallState(1);
 
       int user_id = 0;
 
       int act_id = 0;
       int type = 0;
 
       String p_str1 = "";
       String p_str2 = "";
       String p_str3 = "";
       try
       {
         req.setUser_ip(request.getRemoteAddr());
       }
       catch (Exception localException1)
       {
       }
       ArrayList list = new ArrayList();
       try
       {
         int hallState = 1;
         act_id = Integer.parseInt(request.getParameter("act_id"));
         String sid = request.getParameter("sid");
 
         type = Integer.parseInt(request.getParameter("type"));
         user_id = Integer.parseInt(request.getParameter("sg_userid"));
         String cid = request.getParameter("cid");
 
         req.setHallState(hallState);
         req.setAct_id(act_id);
         req.setSid(sid);
         req.setType(type);
 
         req.setSg_userid(user_id);
         req.setCid(Integer.parseInt(cid));
 
         if (type == 0)
         {
           int p1 = Integer.parseInt(request.getParameter("p1"));
           int p2 = Integer.parseInt(request.getParameter("p2"));
           int p3 = Integer.parseInt(request.getParameter("p3"));
           int p4 = Integer.parseInt(request.getParameter("p4"));
           int p5 = Integer.parseInt(request.getParameter("p5"));
 
           if (request.getParameter("ps1") != null) {
             try {
               p_str1 = new String(Base64.decodeBase64(request.getParameter("ps1").getBytes()), "UTF-8").trim();
               p_str1 = URLDecoder.decode(p_str1, "GB2312");
             }
             catch (Exception localException2)
             {
             }
 
           }
 
           if (request.getParameter("ps2") != null) {
             try {
               p_str2 = new String(Base64.decodeBase64(request.getParameter("ps2").getBytes()), "UTF-8").trim();
               p_str2 = URLDecoder.decode(p_str2, "GB2312");
             }
             catch (Exception localException3)
             {
             }
 
           }
 
           if (request.getParameter("ps3") != null) {
             try
             {
               p_str3 = new String(Base64.decodeBase64(request.getParameter("ps3").getBytes()), "UTF-8").trim();
               p_str3 = URLDecoder.decode(p_str3, "GB2312");
             }
             catch (Exception localException4)
             {
             }
 
           }
 
           req.setP1(p1);
           req.setP2(p2);
           req.setP3(p3);
           req.setP4(p4);
           req.setP5(p5);
           req.setP_str1(p_str1);
           req.setP_str2(p_str2);
           req.setP_str3(p_str3);
         }
         else if (type == 1)
         {
           int count = Integer.parseInt(request.getParameter("count"));
 
           ReqListBean re1 = new ReqListBean();
           ReqListBean re2 = new ReqListBean();
           ReqListBean re3 = new ReqListBean();
           ReqListBean re4 = new ReqListBean();
 
           re1.setP1(Integer.parseInt(request.getParameter("FD1_p1")));
           re1.setP2(Integer.parseInt(request.getParameter("FD1_p2")));
           re1.setP3(Integer.parseInt(request.getParameter("FD1_p3")));
           re1.setP4(Integer.parseInt(request.getParameter("FD1_p4")));
           re1.setP5(Integer.parseInt(request.getParameter("FD1_p5")));
 
           re2.setP1(Integer.parseInt(request.getParameter("FD2_p1")));
           re2.setP2(Integer.parseInt(request.getParameter("FD2_p2")));
           re2.setP3(Integer.parseInt(request.getParameter("FD2_p3")));
           re2.setP4(Integer.parseInt(request.getParameter("FD2_p4")));
           re2.setP5(Integer.parseInt(request.getParameter("FD2_p5")));
 
           re3.setP1(Integer.parseInt(request.getParameter("FD3_p1")));
           re3.setP2(Integer.parseInt(request.getParameter("FD3_p2")));
           re3.setP3(Integer.parseInt(request.getParameter("FD3_p3")));
           re3.setP4(Integer.parseInt(request.getParameter("FD3_p4")));
           re3.setP5(Integer.parseInt(request.getParameter("FD3_p5")));
 
           re4.setP1(Integer.parseInt(request.getParameter("FD4_p1")));
           re4.setP2(Integer.parseInt(request.getParameter("FD4_p2")));
           re4.setP3(Integer.parseInt(request.getParameter("FD4_p3")));
           re4.setP4(Integer.parseInt(request.getParameter("FD4_p4")));
           re4.setP5(Integer.parseInt(request.getParameter("FD4_p5")));
 
           list.add(re1);
           list.add(re2);
           list.add(re3);
           list.add(re4);
 
           req.setCount(count);
           req.setList(list);
         }
 
       }
       catch (Exception localException5)
       {
       }
 
       RequestProcess sss = new RequestProcess();
       RequestProcess.process(req, rtn_response, handler);
 
       SkymobiBuffer buf = SkymobiBuffer.allocate(256);
 
       SkymobiBuffer.DEFAULT_CHARSET = Charset.GBK;
 
       rtn_response.encodeBody(buf, false);
 
       for (int i = 0; i < buf.array().length; i++)
         response.getOutputStream().write(buf.array()[i]);
     }
     catch (Exception localException6)
     {
     }
   }
 
   public void doPost(HttpServletRequest request, HttpServletResponse response)
     throws ServletException, IOException
   {
     doGet(request, response);
   }
 
   public void init()
     throws ServletException
   {
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.Start_sohu
 * JD-Core Version:    0.6.2
 */