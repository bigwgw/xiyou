 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.mtk.bean.ReqListBean;
 import com.skymobi.buffer.Charset;
 import com.skymobi.buffer.SkymobiBuffer;
 import com.skymobi.handler.SkymobiHandler;
 import java.io.BufferedReader;
 import java.io.IOException;
 import java.io.InputStreamReader;
 import java.io.PrintStream;
 import java.util.ArrayList;
 import javax.servlet.ServletException;
 import javax.servlet.ServletOutputStream;
 import javax.servlet.http.HttpServlet;
 import javax.servlet.http.HttpServletRequest;
 import javax.servlet.http.HttpServletResponse;
 import net.sf.json.JSONObject;
 
 public class send_RequestGQ extends HttpServlet
 {
   public void destroy()
   {
   }
 
   public void doGet(HttpServletRequest request, HttpServletResponse response)
     throws ServletException, IOException
   {
     SanguoRequest req = new SanguoRequest();
     SkymobiHandler handler = null;
     try
     {
       BufferedReader br = new BufferedReader(new InputStreamReader(request.getInputStream()));
 
       String line = null;
       StringBuilder sb = new StringBuilder();
       while ((line = br.readLine()) != null) {
         sb.append(line);
       }
       System.out.println("  sb  =  " + sb.toString());
       String st = sb.toString();
       JSONObject json = JSONObject.fromObject(sb.toString());
       if (json == null) {
         throw new Exception("json数据为空");
       }
 
       String sg_userid = "";
       String sid = "";
 
       String p_str1 = "";
       String p_str2 = "";
       String p_str3 = "";
 
       String cid = "";
       String cln_ver = "";
 
       int act_id = 0;
       int type = 0;
 
       int p1 = 0;
       int p2 = 0;
       int p3 = 0;
       int p4 = 0;
       int p5 = 0;
 
       sg_userid = json.getString("sg_userid");
 
       sid = json.getString("sid");
 
       act_id = Integer.parseInt(json.getString("act_id"));
 
       p1 = Integer.parseInt(json.getString("p1"));
 
       p2 = Integer.parseInt(json.getString("p2"));
 
       p3 = Integer.parseInt(json.getString("p3"));
 
       p4 = Integer.parseInt(json.getString("p4"));
 
       p5 = Integer.parseInt(json.getString("p5"));
 
       p_str1 = json.getString("p_str1");
 
       p_str2 = json.getString("p_str2");
 
       p_str3 = json.getString("p_str3");
 
       type = Integer.parseInt(json.getString("type"));
 
       cid = json.getString("cid");
       if (st.indexOf("cln_ver") != -1) {
         cln_ver = json.getString("cln_ver");
       }
 
       SanGuoUtil.IS_DEBUG = true;
       if (SanGuoUtil.IS_DEBUG) System.out.println("actid=" + act_id);
       if (SanGuoUtil.IS_DEBUG) System.out.println("sg_userid=" + sg_userid);
       if (SanGuoUtil.IS_DEBUG) System.out.println("sid=" + sid);
       if (SanGuoUtil.IS_DEBUG) System.out.println("p1=" + p1);
       if (SanGuoUtil.IS_DEBUG) System.out.println("p2=" + p2);
       if (SanGuoUtil.IS_DEBUG) System.out.println("p3=" + p3);
       if (SanGuoUtil.IS_DEBUG) System.out.println("p4=" + p4);
       if (SanGuoUtil.IS_DEBUG) System.out.println("p5=" + p5);
       if (SanGuoUtil.IS_DEBUG) System.out.println("ps1=" + p_str1);
       if (SanGuoUtil.IS_DEBUG) System.out.println("ps2=" + p_str2);
       if (SanGuoUtil.IS_DEBUG) System.out.println("ps3=" + p_str3);
       if (SanGuoUtil.IS_DEBUG) System.out.println("type=" + type);
       if (SanGuoUtil.IS_DEBUG) System.out.println("cid=" + cid);
       SanGuoUtil.IS_DEBUG = false;
 
       SanguoResponse rtn_response = new SanguoResponse();
 
       rtn_response.setHallState(1);
 
       int user_id = 0;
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
 
         user_id = Integer.parseInt(sg_userid);
 
         req.setHallState(hallState);
         req.setAct_id(act_id);
         req.setSid(sid);
         req.setType(type);
 
         req.setSg_userid(user_id);
         req.setCid(Integer.parseInt(cid));
         req.setCln_ver(cln_ver);
 
         if (type == 0)
         {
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
           System.out.println("  count  =  " + json.getString("count"));
           System.out.println("  FD1_p2  =  " + json.getString("FD1_p2"));
           int count = Integer.parseInt(json.getString("count"));
 
           ReqListBean re1 = new ReqListBean();
           ReqListBean re2 = new ReqListBean();
           ReqListBean re3 = new ReqListBean();
           ReqListBean re4 = new ReqListBean();
 
           re1.setP1(Integer.parseInt(json.getString("FD1_p1")));
           re1.setP2(Integer.parseInt(json.getString("FD1_p2")));
           re1.setP3(Integer.parseInt(json.getString("FD1_p3")));
           re1.setP4(Integer.parseInt(json.getString("FD1_p4")));
           re1.setP5(Integer.parseInt(json.getString("FD1_p5")));
 
           re2.setP1(Integer.parseInt(json.getString("FD2_p1")));
           re2.setP2(Integer.parseInt(json.getString("FD2_p2")));
           re2.setP3(Integer.parseInt(json.getString("FD2_p3")));
           re2.setP4(Integer.parseInt(json.getString("FD2_p4")));
           re2.setP5(Integer.parseInt(json.getString("FD2_p5")));
 
           re3.setP1(Integer.parseInt(json.getString("FD3_p1")));
           re3.setP2(Integer.parseInt(json.getString("FD3_p2")));
           re3.setP3(Integer.parseInt(json.getString("FD3_p3")));
           re3.setP4(Integer.parseInt(json.getString("FD3_p4")));
           re3.setP5(Integer.parseInt(json.getString("FD3_p5")));
 
           re4.setP1(Integer.parseInt(json.getString("FD4_p1")));
           re4.setP2(Integer.parseInt(json.getString("FD4_p2")));
           re4.setP3(Integer.parseInt(json.getString("FD4_p3")));
           re4.setP4(Integer.parseInt(json.getString("FD4_p4")));
           re4.setP5(Integer.parseInt(json.getString("FD4_p5")));
 
           list.add(re1);
           list.add(re2);
           list.add(re3);
           list.add(re4);
 
           req.setCount(count);
           req.setList(list);
         }
 
       }
       catch (Exception e)
       {
         System.out.println(request.getParameter("user-agent"));
         System.out.println(request.getRemoteAddr());
         e.printStackTrace();
       }
 
       RequestProcess sss = new RequestProcess();
       RequestProcess.process(req, rtn_response, handler);
 
       SkymobiBuffer buf = SkymobiBuffer.allocate(256);
 
       SkymobiBuffer.DEFAULT_CHARSET = Charset.GBK;
 
       rtn_response.encodeBody(buf, true);
 
       for (int i = 0; i < buf.array().length; i++) {
         response.getOutputStream().write(buf.array()[i]);
       }
 
       if (SanGuoUtil.IS_DEBUG) System.out.println("-------------------------------------------------");
 
     }
     catch (Exception e)
     {
       System.out.println(request.getParameter("user-agent"));
       System.out.println(request.getRemoteAddr());
       e.printStackTrace();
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
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.send_RequestGQ
 * JD-Core Version:    0.6.2
 */