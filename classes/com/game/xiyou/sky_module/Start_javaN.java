 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.mtk.bean.ReqListBean;
 import com.skymobi.buffer.SkymobiBuffer;
 import com.skymobi.handler.SkymobiHandler;
 import java.io.ByteArrayOutputStream;
 import java.io.DataInputStream;
 import java.io.IOException;
 import java.io.PrintStream;
 import java.util.ArrayList;
 import java.util.Date;
 import javax.servlet.ServletException;
 import javax.servlet.ServletOutputStream;
 import javax.servlet.http.HttpServlet;
 import javax.servlet.http.HttpServletRequest;
 import javax.servlet.http.HttpServletResponse;
 
 public class Start_javaN extends HttpServlet
 {
   static byte[] new_keys = { 72, 45, 99, 50, 41, 97, 88, 33, 57, 118, 69, 64, 79, 42, 50, 99 };
   static byte[] base_keys = { 83, 74, 69, 57, 101, 105, 46, 111, 79, 48, 49, 108, 75, 112, 118, 105 };
   public static Aes REP_aes = new Aes(Aes.KeySize.Bits192, base_keys);
   public static Aes REP_new_aes = new Aes(Aes.KeySize.Bits192, new_keys);
   public static String aes_key = "H-c2)aX!9vE@O*2c";
 
   static int f333cc = 0;
   public static String net_log_user = "99";
   private static final long serialVersionUID = 1L;
 
   protected void doGet(HttpServletRequest req, HttpServletResponse resp)
     throws ServletException, IOException
   {
     try
     {
       SanguoRequest request = new SanguoRequest();
       request.setTd(1);
       request.setCln_ver(req.getHeader("cln_ver"));
       String passw = req.getHeader("Content-Size");
       String cln_type = req.getHeader("cln_type");
       if (cln_type == null) {
         cln_type = "0";
       }
       request.setCln_type(Integer.parseInt(cln_type));
       request.setUser_ip(req.getRemoteAddr());
       request.setCid(Integer.parseInt(req.getHeader("cid")));
       request.setIMEI(req.getHeader("IMEI"));
       int act_id = Integer.parseInt(req.getHeader("act_id"));
       int user_id = Integer.parseInt(req.getHeader("user_id"));
       int type = Integer.parseInt(req.getHeader("type"));
 
       if (type == 0) {
         int c1_size = Integer.parseInt(req.getHeader("Content-Sizes"));
         byte[] reponseBytes_c = getByteByDataInputStream(new DataInputStream(req.getInputStream()));
 
         String ps1 = ""; String ps2 = ""; String ps3 = "";
 
         if ((passw != null) && (reponseBytes_c != null)) {
           byte[] pas = new byte[passw.length()];
           byte[] keys = (byte[])new_keys.clone();
           if (Integer.parseInt(req.getHeader("act_id")) == 98) {
             keys = (byte[])base_keys.clone();
           }
           for (int i2 = 0; i2 < pas.length; i2++) {
             pas[i2] = Byte.parseByte(passw.substring(i2, i2 + 1));
             pas[i2] = ((byte)(9 - pas[i2]));
           }
           byte temp1;
           for (int i3 = 0; i3 + 1 < keys.length; i3 += 2) {
             temp1 = (byte)(255 - keys[i3]);
             keys[i3] = ((byte)(255 - keys[(i3 + 1)]));
             keys[(i3 + 1)] = temp1;
           }
           for (int j = 0; j + 10 < keys.length; j += 10) {
             for (byte pa : pas) {
               if (pa != 0) {
                 byte temp12 = keys[j];
                 keys[j] = keys[(pa + j)];
                 keys[(pa + j)] = temp12;
               }
             }
           }
           String con_str = new String(new Aes(Aes.KeySize.Bits192, keys).invCipher(reponseBytes_c), "utf-8");
           request.setSpec_para(passw + "=====解密后串=" + con_str);
           if (SanGuoUtil.IS_DEBUG) {
             System.out.println("=========NN_USER==========================================");
             System.out.println(" ip ：" + req.getRemoteAddr());
             System.out.println(String.valueOf(new Date().toLocaleString()) + "user-agent=" + req.getHeader("user-agent"));
             System.out.println(" actid=" + req.getHeader("act_id"));
             System.out.println(" sg_userid=" + req.getHeader("sg_userid"));
             System.out.println(" " + request.getSpec_para());
             System.out.println("=====<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<");
           }
           String[] str_s = con_str.split(",");
           if (str_s.length >= 11) {
             if (System.currentTimeMillis() - Long.parseLong(str_s[0]) > 3600000L)
             {
               return;
             }
             int user_id2 = Integer.parseInt(str_s[1]);
             String sid = str_s[2];
             act_id = Integer.parseInt(str_s[3]);
             if (str_s[3].equals(req.getHeader("act_id"))) {
               if (!str_s[2].equals(""));
               request.setSg_userid(user_id2);
               request.setSid(sid);
               request.setAct_id(act_id);
               request.setP1(Integer.parseInt(str_s[4]));
               request.setP2(Integer.parseInt(str_s[5]));
               request.setP3(Integer.parseInt(str_s[6]));
               request.setP4(Integer.parseInt(str_s[7]));
               request.setP5(Integer.parseInt(str_s[8]));
               int ps1_l = Integer.parseInt(str_s[9]);
               int ps2_l = Integer.parseInt(str_s[10]);
               int ps3_l = Integer.parseInt(str_s[11]);
               if (SanGuoUtil.IS_DEBUG) {
                 System.out.println(" setSg_userid  =   " + user_id2);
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
               request.setIs_Cipher(1);
             }
           }
         }
         request.setP_str1(ps1);
         request.setP_str2(ps2);
         request.setP_str3(ps3);
         request.setIntefaceID(1);
       }
       else {
         ArrayList list = new ArrayList();
         int count = Integer.parseInt(req.getHeader("count"));
         act_id = Integer.parseInt(req.getHeader("act_id"));
         ReqListBean re1 = new ReqListBean();
         ReqListBean re2 = new ReqListBean();
         ReqListBean re3 = new ReqListBean();
         ReqListBean re4 = new ReqListBean();
         re1.setP1(Integer.parseInt(req.getHeader("FD1_p1")));
         re1.setP2(Integer.parseInt(req.getHeader("FD1_p2")));
         re1.setP3(Integer.parseInt(req.getHeader("FD1_p3")));
         re1.setP4(Integer.parseInt(req.getHeader("FD1_p4")));
         re1.setP5(Integer.parseInt(req.getHeader("FD1_p5")));
         re2.setP1(Integer.parseInt(req.getHeader("FD2_p1")));
         re2.setP2(Integer.parseInt(req.getHeader("FD2_p2")));
         re2.setP3(Integer.parseInt(req.getHeader("FD2_p3")));
         re2.setP4(Integer.parseInt(req.getHeader("FD2_p4")));
         re2.setP5(Integer.parseInt(req.getHeader("FD2_p5")));
         re3.setP1(Integer.parseInt(req.getHeader("FD3_p1")));
         re3.setP2(Integer.parseInt(req.getHeader("FD3_p2")));
         re3.setP3(Integer.parseInt(req.getHeader("FD3_p3")));
         re3.setP4(Integer.parseInt(req.getHeader("FD3_p4")));
         re3.setP5(Integer.parseInt(req.getHeader("FD3_p5")));
         re4.setP1(Integer.parseInt(req.getHeader("FD4_p1")));
         re4.setP2(Integer.parseInt(req.getHeader("FD4_p2")));
         re4.setP3(Integer.parseInt(req.getHeader("FD4_p3")));
         re4.setP4(Integer.parseInt(req.getHeader("FD4_p4")));
         re4.setP5(Integer.parseInt(req.getHeader("FD4_p5")));
         list.add(re1);
         list.add(re2);
         list.add(re3);
         list.add(re4);
         String sid2 = req.getHeader("sid");
         request.setAct_id(act_id);
         request.setCount(count);
         request.setList(list);
         request.setSid(sid2);
         request.setSg_userid(user_id);
       }
       SkymobiBuffer buf = SkymobiBuffer.allocate(256);
       SanguoResponse rtn_response = new SanguoResponse();
       rtn_response.setHallState(1);
       RequestProcess.process(request, rtn_response, (SkymobiHandler)null);
 
       if ((request.getCid() <= 979) || (request.getCid() >= 990))
       {
         rtn_response.encodeBody(buf, false);
         byte[] r_array = REP_new_aes.cipher(buf.array());
         if (act_id == 98) {
           r_array = REP_aes.cipher(buf.array());
         }
 
         resp.getOutputStream().write(r_array);
         return;
       }
 
       rtn_response.encodeBody(buf, true);
       byte[] r_array = REP_new_aes.cipher(buf.array());
 
       resp.getOutputStream().write(r_array);
     } catch (Throwable e) {
       ByteArrayOutputStream bos = new ByteArrayOutputStream();
       PrintStream ps = new PrintStream(bos);
       e.printStackTrace(ps);
       resp.getOutputStream().write(bos.toByteArray());
       ps.close();
     }
   }
 
   protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
   {
     doGet(req, resp);
   }
 
   public byte[] getByteByDataInputStream(DataInputStream datainputstream) throws Throwable {
     byte[] abyte1 = new byte[0];
     ByteArrayOutputStream bytearrayoutputstream = null;
     try {
       ByteArrayOutputStream bytearrayoutputstream2 = new ByteArrayOutputStream();
       int j1 = 0;
       try {
         byte[] abyte0 = new byte[256];
         while (true) {
           int i1 = datainputstream.read(abyte0);
           if (i1 == -1) {
             break;
           }
           j1 += i1;
           bytearrayoutputstream2.write(abyte0, 0, i1);
         }
         abyte1 = bytearrayoutputstream2.toByteArray();
         if (bytearrayoutputstream2 != null)
           try {
             bytearrayoutputstream2.close();
           }
           catch (Exception localException1) {
           }
         if (datainputstream != null)
           try {
             datainputstream.close();
           }
           catch (Exception localException2) {
           }
         localException2 = bytearrayoutputstream2;
       } catch (Exception e3) {
         bytearrayoutputstream = bytearrayoutputstream2;
       } catch (Throwable th) {
         th = th;
         bytearrayoutputstream = bytearrayoutputstream2;
         if (bytearrayoutputstream != null)
           try {
             bytearrayoutputstream.close();
           }
           catch (Exception localException3) {
           }
         if (datainputstream != null)
           try {
             datainputstream.close();
           }
           catch (Exception localException4) {
           }
         throw th;
       }
     } catch (Exception e6) {
       try {
         abyte1 = new byte[256];
         if (bytearrayoutputstream != null)
           try {
             bytearrayoutputstream.close();
           }
           catch (Exception localException5) {
           }
         if (datainputstream != null)
           try {
             datainputstream.close();
           }
           catch (Exception localException6) {
           }
         return abyte1;
       } catch (Throwable th2) {
         Throwable th = th2;
         if ((bytearrayoutputstream == null) || 
           (datainputstream != null));
         throw th;
       }
     }
     return abyte1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.Start_javaN
 * JD-Core Version:    0.6.2
 */