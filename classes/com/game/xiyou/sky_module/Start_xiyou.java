 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.mtk.bean.ReqListBean;
 import com.skymobi.buffer.Charset;
 import com.skymobi.buffer.SkymobiBuffer;
 import com.skymobi.handler.SkymobiHandler;
 import java.io.ByteArrayOutputStream;
 import java.io.DataInputStream;
 import java.io.IOException;
 import java.io.InputStream;
 import java.io.PrintStream;
 import java.util.ArrayList;
 import java.util.Date;
 import javax.servlet.ServletException;
 import javax.servlet.ServletOutputStream;
 import javax.servlet.http.HttpServlet;
 import javax.servlet.http.HttpServletRequest;
 import javax.servlet.http.HttpServletResponse;
 
 public class Start_xiyou extends HttpServlet
 {
   static byte[] base_keys = { 83, 74, 69, 57, 101, 105, 46, 111, 79, 48, 49, 108, 75, 112, 118, 105 };
   public static Aes REP_aes = new Aes(Aes.KeySize.Bits192, base_keys);
 
   static byte[] new_keys = { 83, 74, 69, 57, 101, 105, 46, 111, 79, 48, 49, 108, 75, 112, 118, 105 };
   public static Aes REP_new_aes = new Aes(Aes.KeySize.Bits192, new_keys);
   public static String aes_key = "SJE9ei.oO01lKpvi";
   private static final long serialVersionUID = 1L;
   public static String net_log_user = "99";
   static int cc = 0;
 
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
 
         if (SanGuoUtil.IS_DEBUG) System.out.println("actid=" + request.getHeader("act_id"));
         if (SanGuoUtil.IS_DEBUG) System.out.println("sg_userid=" + request.getHeader("sg_userid"));
         if (SanGuoUtil.IS_DEBUG) System.out.println("sid=" + request.getHeader("https-session"));
 
         req.setTd(1);
         String ps1 = "";
         String ps2 = "";
         String ps3 = "";
 
         if ((request.getHeader("act_id") == null) && 
           (request.getHeader("sg_userid") == null) && 
           (request.getHeader("https-session") == null))
         {
           System.out.println(new Date().toLocaleString() + " null request ! ip ：" + request.getRemoteAddr() + "  user-agent=" + request.getHeader("user-agent"));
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
           String rKey = RequestDebug.getKey();
 
           String ver = request.getHeader("cln_ver");
           req.setCln_ver(ver);
 
           String passw = request.getHeader("Content-Size");
 
           String cln_type = request.getHeader("cln_type");
           if (cln_type == null) cln_type = "0"; try
           {
             req.setCln_type(Integer.parseInt(cln_type));
           }
           catch (Exception localException2)
           {
           }
 
           try
           {
             req.setUser_ip(request.getRemoteAddr());
           }
           catch (Exception localException3)
           {
           }
           try {
             if (request.getHeader("encrypt_userid") != null) {
               req.setStr_userid(request.getHeader("encrypt_userid"));
             }
           }
           catch (Exception localException4)
           {
           }
 
           String cln_cid = request.getHeader("cid");
           try
           {
             int cid = Integer.parseInt(cln_cid);
             req.setCid(cid);
           }
           catch (Exception localException5)
           {
           }
 
           String cln_imei = request.getHeader("IMEI");
           try {
             req.setIMEI(cln_imei);
           }
           catch (Exception localException6)
           {
           }
           int user_id = 0;
           String sid = "";
           int act_id = 0;
 
           user_id = Integer.parseInt(request.getHeader("user_id"));
           int type = 0;
 
           type = Integer.parseInt(request.getHeader("type"));
           if (type == 0)
           {
             String c1_size_s = request.getHeader("Content-Sizes");
 
             int c1_size = Integer.parseInt(c1_size_s);
 
             inputS = request.getInputStream();
 
             byte[] reponseBytes_c = getByteByDataInputStream(new DataInputStream(
               inputS));
 
             long timesp = 0L;
 
             if ((passw != null) && (reponseBytes_c != null))
             {
               byte[] pas = new byte[passw.length()];
               byte[] keys = (byte[])new_keys.clone();
               if (Integer.parseInt(request.getHeader("act_id")) == 98) {
                 keys = (byte[])base_keys.clone();
               }
 
               for (int i = 0; i < pas.length; i++) {
                 pas[i] = Byte.parseByte(passw.substring(i, i + 1));
                 pas[i] = ((byte)(9 - pas[i]));
               }
 
               for (int i = 0; i + 1 < keys.length; i += 2)
               {
                 byte temp1 = (byte)(255 - keys[i]);
                 keys[i] = ((byte)(255 - keys[(i + 1)]));
                 keys[(i + 1)] = temp1;
               }
 
               for (int j = 0; j + 10 < keys.length; j += 10)
               {
                 for (int c = 0; c < pas.length; c++)
                 {
                   if (pas[c] != 0)
                   {
                     byte temp1 = keys[j];
                     keys[j] = keys[(j + pas[c])];
                     keys[(j + pas[c])] = temp1;
                   }
 
                 }
 
               }
 
               Aes aes = new Aes(Aes.KeySize.Bits192, keys);
               byte[] reponseBytes = aes.invCipher(reponseBytes_c);
 
               String con_str = new String(reponseBytes, "utf-8");
 
               req.setSpec_para(passw + "=====解密后串=" + con_str);
 
               if (SanGuoUtil.IS_DEBUG)
               {
                 System.out.println("=========NN_USER==========================================");
                 System.out.println(" ip ：" + request.getRemoteAddr());
                 System.out.println(new Date().toLocaleString() + "user-agent=" + request.getHeader("user-agent"));
                 System.out.println(" actid=" + request.getHeader("act_id"));
                 System.out.println(" sg_userid=" + request.getHeader("sg_userid"));
                 System.out.println(" " + req.getSpec_para());
                 System.out.println("=====<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<");
               }
 
               String[] str_s = con_str.split(",");
 
               if (str_s.length >= 11)
               {
                 timesp = Long.parseLong(str_s[0]);
                 if (System.currentTimeMillis() - timesp > 3600000L)
                 {
                   try
                   {
                     if (inputS != null) inputS.close();
                   }
                   catch (Exception localException7)
                   {
                   }
                   return;
                 }
                 user_id = Integer.parseInt(str_s[1]);
                 sid = str_s[2];
                 act_id = Integer.parseInt(str_s[3]);
 
                 boolean user_chk = false;
                 if ((str_s[3].equals(request.getHeader("act_id"))) && (
                   (str_s[2].equals("")) || (str_s[2].equals(request.getHeader("https-session")))))
                 {
                   req.setSg_userid(user_id);
                   req.setSid(sid);
                   req.setAct_id(act_id);
                   req.setP1(Integer.parseInt(str_s[4]));
                   req.setP2(Integer.parseInt(str_s[5]));
                   req.setP3(Integer.parseInt(str_s[6]));
                   req.setP4(Integer.parseInt(str_s[7]));
                   req.setP5(Integer.parseInt(str_s[8]));
 
                   int ps1_l = Integer.parseInt(str_s[9]);
                   int ps2_l = Integer.parseInt(str_s[10]);
                   int ps3_l = Integer.parseInt(str_s[11]);
 
                   if (SanGuoUtil.IS_DEBUG)
                   {
                     System.out.println(" setSg_userid  =   " + user_id);
                     System.out.println(" sid  =   " + sid);
                     System.out.println(" act_id  =   " + act_id);
                     System.out.println("  p1   =   " + Integer.parseInt(str_s[3]));
                     System.out.println("  p2   =   " + Integer.parseInt(str_s[4]));
                     System.out.println("  p3   =   " + Integer.parseInt(str_s[5]));
                     System.out.println("  p4   =   " + Integer.parseInt(str_s[6]));
                     System.out.println("  p5   =   " + Integer.parseInt(str_s[7]));
                   }
 
                   ps1 = con_str.substring(c1_size, c1_size + ps1_l);
                   ps2 = con_str.substring(c1_size + ps1_l, c1_size + ps1_l + ps2_l);
                   ps3 = con_str.substring(c1_size + ps1_l + ps2_l, c1_size + ps1_l + ps2_l + ps3_l);
 
                   req.setIs_Cipher(1);
                 }
 
               }
 
             }
 
             req.setP_str1(ps1);
             req.setP_str2(ps2);
             req.setP_str3(ps3);
 
             req.setIntefaceID(1);
 
             RequestDebug.startRequest(rKey, req.getAct_id(), "ps1=" + req.getP_str1() + " ps1=" + req.getP_str1() + " ps2=" + req.getP_str2() + 
               " ps3=" + req.getP_str3() + " p1=" + req.getP1() + " p2=" + req.getP2() + " p3=" + req.getP3() + " p4=" + req.getP4() + " p5=" + req.getP5() + " sid=" + req.getSid());
           } else {
             ArrayList list = new ArrayList();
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
 SkymobiHandler handler = null;
 
           SkymobiBuffer buf = SkymobiBuffer.allocate(256);
           int i;
           try { SanguoResponse rtn_response = new SanguoResponse();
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
 
           }
           catch (Exception e)
           {
             i = 0; } for (; i < buf.array().length; i++) {
             response.getOutputStream().write(0);
           }
 
           byte[] r_array = REP_new_aes.cipher(buf.array());
           if (act_id == 98) {
             r_array = REP_aes.cipher(buf.array());
           }
 
           for (int i = 0; i < r_array.length; i++) {
             response.getOutputStream().write(r_array[i]);
           }
 
           if (SanGuoUtil.IS_DEBUG) System.out.println("=====r_array.length=" + r_array.length);
           if (SanGuoUtil.IS_DEBUG) System.out.println("==================send Response................");
 
           RequestDebug.endRequest(rKey);
         }
 
       }
       catch (Exception localException8)
       {
         try
         {
           if (inputS != null) inputS.close();  } catch (Exception localException9) {  } } finally { try { if (inputS != null) inputS.close();
         }
         catch (Exception localException10)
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
       catch (Exception localException5) {
       }
       try { if (datainputstream != null) datainputstream.close();  } catch (Exception localException6)
       {
       }
     }
   }
 
   public static void main(String[] args) {
     System.out.println(System.currentTimeMillis());
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.Start_xiyou
 * JD-Core Version:    0.6.2
 */