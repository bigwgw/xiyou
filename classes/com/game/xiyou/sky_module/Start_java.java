 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.mtk.bean.ReqListBean;
 import com.skymobi.buffer.SkymobiBuffer;
 import com.skymobi.handler.SkymobiHandler;
 import java.io.ByteArrayOutputStream;
 import java.io.DataInputStream;
 import java.io.IOException;
 import java.io.InputStream;
 import java.util.ArrayList;
 import javax.servlet.ServletException;
 import javax.servlet.http.HttpServlet;
 import javax.servlet.http.HttpServletRequest;
 import javax.servlet.http.HttpServletResponse;
 
 public class Start_java extends HttpServlet
 {
   public void destroy()
   {
   }
 
   public void doGet(HttpServletRequest request, HttpServletResponse response)
     throws ServletException, IOException
   {
     InputStream inputS = null;
     String ip = SanGuoUtil.getRealIP(request);
 
     synchronized (("IP" + ip).intern())
     {
       try
       {
         SanguoRequest req = new SanguoRequest();
         SkymobiHandler handler = null;
 
         if ((!request.getHeader("cid").equals("989")) || (!request.getHeader("hts").equals("j1")))
         {
           try
           {
             if (inputS != null) inputS.close();
           }
           catch (Exception localException1)
           {
           }
         }
         else
         {
           String ps1 = "";
           String ps2 = "";
           String ps3 = "";
           req.setTd(0);
 
           String cid = request.getHeader("cid");
 
           String ver = request.getHeader("cln_ver");
           req.setCln_ver(ver);
           if (cid != null) {
             req.setCid(Integer.parseInt(cid));
           }
           else {
             req.setCid(1000);
           }
 
           String IMEI = request.getHeader("IMEI");
           if (IMEI == null) {
             IMEI = "";
           }
           try
           {
             req.setIMEI(IMEI);
           }
           catch (Exception localException2) {
           }
           String phone = request.getHeader("phone");
           if (phone == null)
             phone = "";
           try
           {
             req.setPhone(phone);
           }
           catch (Exception localException3)
           {
           }
           String passw = request.getHeader("Content-Size");
 
           String cln_type = request.getHeader("cln_type");
           if (cln_type == null) cln_type = "0";
           try
           {
             req.setCln_type(Integer.parseInt(cln_type));
           }
           catch (Exception localException4)
           {
           }
           try {
             req.setUser_ip(request.getRemoteAddr());
           }
           catch (Exception localException5)
           {
           }
           try {
             if (request.getHeader("encrypt_userid") != null) {
               req.setStr_userid(request.getHeader("encrypt_userid"));
             }
           }
           catch (Exception localException6)
           {
           }
 
           int type = 0;
 
           type = Integer.parseInt(request.getHeader("type"));
 
           inputS = request.getInputStream();
 
           byte[] reponseBytes = getByteByDataInputStream(new DataInputStream(
             inputS));
 
           ArrayList list = new ArrayList();
 
           int user_id = 0;
           String sid = "";
           int act_id = 0;
 
           user_id = Integer.parseInt(request.getHeader("user_id"));
 
           if (type == 0)
           {
             String c1_size_s = request.getHeader("Content-Sizes");
 
             int c1_size = Integer.parseInt(c1_size_s);
 
             if ((passw != null) && (reponseBytes != null))
             {
               byte[] pas = new byte[passw.length()];
 
               for (int i = 0; i < pas.length; i++) {
                 pas[i] = Byte.parseByte(passw.substring(i, i + 1));
               }
 
               for (int j = 0; j + 10 < reponseBytes.length; j += 10)
               {
                 for (int c = pas.length - 1; c >= 0; c--)
                 {
                   if (pas[c] != 0)
                   {
                     byte temp = reponseBytes[j];
                     reponseBytes[j] = reponseBytes[(j + pas[c])];
                     reponseBytes[(j + pas[c])] = temp;
                   }
                 }
 
               }
 
               for (int i = 0; i + 1 < reponseBytes.length; i += 2)
               {
                 byte temp = (byte)(255 - reponseBytes[i]);
                 reponseBytes[i] = ((byte)(255 - reponseBytes[(i + 1)]));
                 reponseBytes[(i + 1)] = temp;
               }
 
               String con_str = new String(reponseBytes, "utf-8");
 
               String[] str_s = con_str.split(",");
               if (str_s.length >= 11)
               {
                 user_id = Integer.parseInt(str_s[0]);
                 sid = str_s[1];
                 act_id = Integer.parseInt(str_s[2]);
 
                 String hsid = request.getHeader("https-session");
                 if (hsid == null) {
                   hsid = "";
                 }
 
                 if ((str_s[2].equals(request.getHeader("act_id"))) && (str_s[1].equals(hsid)))
                 {
                   req.setSg_userid(user_id);
                   req.setSid(sid);
                   req.setAct_id(act_id);
                   req.setP1(Integer.parseInt(str_s[3]));
                   req.setP2(Integer.parseInt(str_s[4]));
                   req.setP3(Integer.parseInt(str_s[5]));
                   req.setP4(Integer.parseInt(str_s[6]));
                   req.setP5(Integer.parseInt(str_s[7]));
 
                   int ps1_l = Integer.parseInt(str_s[8]);
                   int ps2_l = Integer.parseInt(str_s[9]);
                   int ps3_l = Integer.parseInt(str_s[10]);
 
                   ps1 = con_str.substring(c1_size, c1_size + ps1_l);
                   ps2 = con_str.substring(c1_size + ps1_l, c1_size + ps1_l + ps2_l);
                   ps3 = con_str.substring(c1_size + ps1_l + ps2_l, c1_size + ps1_l + ps2_l + ps3_l);
                 }
 
               }
 
               req.setP_str1(ps1);
               req.setP_str2(ps2);
               req.setP_str3(ps3);
             }
           }
           else
           {
             int count = Integer.parseInt(request.getHeader("count"));
 
             act_id = Integer.parseInt(request.getHeader("act_id"));
 
             ReqListBean re1 = new ReqListBean();
             ReqListBean re2 = new ReqListBean();
             ReqListBean re3 = new ReqListBean();
             ReqListBean re4 = new ReqListBean();
 
             re1.setP1(Integer.parseInt(request.getHeader("FD1_p1")));
             re1.setP2(Integer.parseInt(request.getHeader("FD1_p2")));
             re1.setP3(Integer.parseInt(request.getHeader("FD1_p3")));
             re1.setP4(Integer.parseInt(request.getHeader("FD1_p4")));
             re1.setP5(Integer.parseInt(request.getHeader("FD1_p5")));
 
             re2.setP1(Integer.parseInt(request.getHeader("FD2_p1")));
             re2.setP2(Integer.parseInt(request.getHeader("FD2_p2")));
             re2.setP3(Integer.parseInt(request.getHeader("FD2_p3")));
             re2.setP4(Integer.parseInt(request.getHeader("FD2_p4")));
             re2.setP5(Integer.parseInt(request.getHeader("FD2_p5")));
 
             re3.setP1(Integer.parseInt(request.getHeader("FD3_p1")));
             re3.setP2(Integer.parseInt(request.getHeader("FD3_p2")));
             re3.setP3(Integer.parseInt(request.getHeader("FD3_p3")));
             re3.setP4(Integer.parseInt(request.getHeader("FD3_p4")));
             re3.setP5(Integer.parseInt(request.getHeader("FD3_p5")));
 
             re4.setP1(Integer.parseInt(request.getHeader("FD4_p1")));
             re4.setP2(Integer.parseInt(request.getHeader("FD4_p2")));
             re4.setP3(Integer.parseInt(request.getHeader("FD4_p3")));
             re4.setP4(Integer.parseInt(request.getHeader("FD4_p4")));
             re4.setP5(Integer.parseInt(request.getHeader("FD4_p5")));
 
             list.add(re1);
             list.add(re2);
             list.add(re3);
             list.add(re4);
 
             sid = request.getHeader("sid");
 
             req.setAct_id(act_id);
             req.setCount(count);
             req.setList(list);
             req.setSid(sid);
             req.setSg_userid(user_id);
           }
 
           SkymobiBuffer buf = SkymobiBuffer.allocate(256);
           try {
             SanguoResponse rtn_response = new SanguoResponse();
             rtn_response.setHallState(1);
             RequestProcess sss = new RequestProcess();
             RequestProcess.process(req, rtn_response, handler);
             if ((req.getCid() > 979) && (req.getCid() < 990)) {
               SkymobiBuffer.DEFAULT_CHARSET = Charset.UTF_8;
 
               rtn_response.encodeBody(buf, true);
             } else {
               SkymobiBuffer.DEFAULT_CHARSET = Charset.GBK;
 
               rtn_response.encodeBody(buf, false);
             }
 
             for (int i = 0; i < buf.array().length; i++) {
               response.getOutputStream().write(buf.array()[i]);
             }
           }
           catch (Exception e)
           {
             for (int i = 0; i < buf.array().length; i++) {
               response.getOutputStream().write(0);
             }
 
           }
 
         }
 
       }
       catch (Exception localException7)
       {
         try
         {
           if (inputS != null) inputS.close();  } catch (Exception localException8) {  } } finally { try { if (inputS != null) inputS.close();
         }
         catch (Exception localException9)
         {
         }
       }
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
 
   public byte[] getByteByDataInputStream(DataInputStream datainputstream)
     throws IOException
   {
     ByteArrayOutputStream bytearrayoutputstream = null;
     try {
       bytearrayoutputstream = new ByteArrayOutputStream();
       int i1 = 0;
       int j1 = 0;
       byte[] abyte0 = new byte[256];
       while ((i1 = datainputstream.read(abyte0)) != -1) {
         j1 += i1;
         bytearrayoutputstream.write(abyte0, 0, i1);
       }
       byte[] abyte1 = bytearrayoutputstream.toByteArray();
 
       return abyte1;
     }
     catch (Exception e)
     {
       byte[] arrayOfByte1;
       return new byte[256];
     }
     finally {
       try {
         if (bytearrayoutputstream != null) bytearrayoutputstream.close();
       }
       catch (Exception localException3)
       {
       }
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.Start_java
 * JD-Core Version:    0.6.2
 */