 package com.game.xiyou.mtk.logic;
 
 import com.game.xiyou.HttpUtils;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.BindPhoneRole;
 import com.game.xiyou.bean.UC_date;
 import com.game.xiyou.bean.VersionInfo;
 import com.game.xiyou.db.HDDAO;
 import com.game.xiyou.db.InnDAO;
 import com.game.xiyou.db.PhoneLogonDAO;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.db.SanGuoDAO;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.InnLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.db.xyLogin_DAO;
 import com.game.xiyou.pay.PayDAO;
 import com.game.xiyou.sky_module.ChannelPassport;
import com.game.xiyou.sky_module.RequestLogin;
import com.game.xiyou.sky_module.RequestProcess;
import com.game.xiyou.sky_module.RequestZhucema;
import com.game.xiyou.sky_module.SanguoRequest;
 import com.game.xiyou.sky_module.SanguoResponse;
 import com.game.xiyou.sky_module.pack.Login_Pack;
 import com.game.xiyou.sky_module.pack.USER_Pack;
 import com.mag8.cache.engine.FluctuantCache;
import com.sjgo5.forum.Util;
import com.sjgo5.forum.bean.UserBean;
 import java.io.PrintStream;
 import java.util.ArrayList;
 import java.util.HashMap;
 import java.util.Hashtable;
 import java.util.Random;
 import net.sf.json.JSONObject;
 
 public class xyLogin_Logic
 {
   public static int Interval_time = 10800000;
   static final String ad_BDDK_appKey = "aca4fb28060998d353913f99fceaccbf";
   static final String ad_BDDK_app_secret = "3fcc82fc11178817190a3c9c7cc6098f";
   static final int ad_BDDK_appid = 291;
   public static Hashtable<String, String> ip_register_user = new Hashtable();
   public static int max_quick_register_count = 5;
   public static int max_register_count = 10;
   public static int max_register_roles_count = 10;
   public static Hashtable<String, String> yzmLog = new Hashtable();
   public static Hashtable<String, String> yzmSend = new Hashtable();
   public static Hashtable<String, Long> zcNum = new Hashtable();
 
   public static void User_register(SanguoRequest req, SanguoResponse rps)
   {
     if (((req.getCln_ver() == null ? 0 : Integer.parseInt(req.getCln_ver())) < 300) || (!SanGuoUtil.set_sjzc)) {
       int mem = req.getP4();
       String intro = "";
       String phonenumber = "";
       if (req.getCid() == 194) {
         String info = req.getP_str3();
         if ((info.length() > 0) && (info.indexOf("!") > 0)) {
           String[] str = info.split("!");
           intro = str[1];
           phonenumber = str[0];
         }
       } else {
         intro = req.getP_str3();
       }
       String id = "";
       String pass = "";
       try {
         id = req.getP_str1();
       } catch (Exception localException) {
       }
       try {
         pass = req.getP_str2();
       } catch (Exception localException1) {
       }
       if (SanGuoUtil.IS_DEBUG) {
         System.out.println("User_register=id" + id);
       }
       if (SanGuoUtil.IS_DEBUG) {
         System.out.println("User_register=pass" + pass);
       }
       int cid = req.getCid();
       if (cid != 1011)
         intro = "";
       boolean logon;
       if ((id.length() <= 0) || (pass.length() <= 0)) {
         RequestProcess.sendMsgBox(rps, "帐号和密码必须为数字或英文字母，请重新输入.");
         logon = false;
       } else {
         logon = false;
         if (id.length() > 15) {
           RequestProcess.sendMsgBox(rps, "帐号不能超过15位数,请重新输入.");
         } else if (pass.length() > 15) {
           RequestProcess.sendMsgBox(rps, "密码不能超过15位,请重新输入");
         } else if (SanGuoDAO.getUidByPhone(id) > 0) {
           RequestProcess.sendMsgBox(rps, "该帐户已存在,请重新输入.");
         } else if (!SanGuoUtil.isNumericWord(id)) {
           RequestProcess.sendMsgBox(rps, "请输入数字或英文字母.");
         } else if (SanGuoUtil.checkStringIsChinaese(pass)) {
           RequestProcess.sendMsgBox(rps, "密码不支持中文,请输入数字或者字母.");
         } else {
           if (SanGuoUtil.getAppname().equals("HYTC")) {
             if (SanGuoUtil.HYTC_Cid(req.getCid()) == 3) {
               String ip = req.getUser_ip();
               if (ip == null) {
                 ip = "error";
               }
               SanGuoLogic.insertUser_For_Java(id, pass, ip, cid, 2, mem, intro);
             } else {
               SanGuoLogic.insertUser_For_Else(id, pass, "", cid, 2);
             }
           }
           logon = true;
         }
       }
       if (SanGuoUtil.IS_DEBUG) {
         System.out.println("logon true?  and false =" + logon);
       }
       if (logon) {
         if ((id.length() != 0) && (pass.length() != 0)) {
           if (SanGuoDAO.getUidByPhone(id) > 0) {
             UserBean ub = RoleDAO.userLogic(id, pass);
             if (ub != null) {
               if (SanGuoUtil.IS_DEBUG)
                 System.out.println("User_register=ub != null");
               try
               {
                 if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC"))) {
                   int newid = req.getP1();
                   if ((req.getCid() >= 100) && (newid == 1))
                     SanGuoDAO.userDownloadCountByCid(ub.getId(), req.getCid());
                 }
               }
               catch (Exception localException2) {
               }
               if ((req.getCid() == 194) && (phonenumber != null) && (phonenumber.length() > 0)) {
                 String phone_str = ChannelPassport.getPhonenumber(phonenumber);
                 if (!RoleDAO.insertuserYDRolePhone(phone_str, phonenumber, Integer.valueOf(id).intValue())) {
                   RoleDAO.updateuserYDRolePhone(phone_str, phonenumber, Integer.valueOf(id).intValue());
                 }
               }
               if ((req.getIMEI() != null) && (req.getIMEI().length() > 0)) {
                 if (RoleLogic.selectUserIMEI(ub.getId(), req.getCid(), req.getIMEI()) == null) {
                   RoleDAO.insertUserIMEI(ub.getId(), req.getIMEI(), req.getPhone(), req.getCid());
                 }
                 SanGuoUtil.playerUpgrade_spec_oper2(req, 1);
               }
               USER_Pack user_pack = new USER_Pack();
               user_pack.setPhone(id);
               user_pack.setPassword(pass);
               rps.bufHT.put(Integer.valueOf(4), user_pack);
               RoleDAO.addUserTemp(ub.getId(), req.getUser_ip());
               MTK_Logic.send_SubareaList(req, rps, ub.getId());
               if (SanGuoUtil.IS_DEBUG) {
                 System.out.println("User_register=send_SubareaList");
                 return;
               }
               return;
             }
             RequestProcess.sendMsgBox(rps, "用户名和密码不正确.");
             return;
           }
           RequestProcess.sendMsgBox(rps, "注册失败.");
         }
       } else if (SanGuoUtil.IS_DEBUG)
         System.out.println("User_register=logon false");
     }
     else {
       User_registerVer3(req, rps);
     }
   }
 
   public static void User_registerVer3(SanguoRequest req, SanguoResponse rps) {
     String str1 = req.getP_str1(); int i = req.getP2(); yzmLog.put(str1, String.valueOf(i)); String phone = req.getP_str1();
     String pass = req.getP_str2();
     String intro = req.getP_str3();
     int yzm = req.getP2();
     int yz;
     boolean logon = false;
     int mem = req.getP4();
     if (SanGuoUtil.IS_DEBUG) {
       System.out.println("Phone User_register=phone" + phone);
     }
     if (SanGuoUtil.IS_DEBUG) {
       System.out.println("Phone User_register=pass" + pass);
     }
     if (SanGuoUtil.IS_DEBUG) {
       System.out.println("Phone User_register=yzm" + yzm);
     }
     int cid = req.getCid();
     if ((phone.length() <= 0) || (pass.length() <= 0)) {
       RequestProcess.sendMsgBox(rps, "帐号和密码必须为数字或英文字母，请重新输入.");
     } else if (phone.length() > 11||phone.length()<9) {
       RequestProcess.sendMsgBox(rps, "账号不能小于9位或超过11位,请重新输入.");
     } else if (pass.length() > 15||pass.length()<6) {
       RequestProcess.sendMsgBox(rps, "密码不能小于6位或超过15位,请重新输入");
     } else if (SanGuoDAO.getUidByPhone(phone) > 0) {
       RequestProcess.sendMsgBox(rps, "该账号已经被注册");
     } else if (!SanGuoUtil.isNumericWord(phone)) {
       RequestProcess.sendMsgBox(rps, "请输入数字或英文字母.");
     } else if (SanGuoUtil.checkStringIsChinaese(pass)) {
       RequestProcess.sendMsgBox(rps, "密码不支持中文,请输入数字或者字母.");
     } else if(String.valueOf(yzm).length()<9){
    	 RequestProcess.sendMsgBox(rps, "注册码是九位数且不能为空.");
     }else {
    	 yz=RequestZhucema.yanzheng(yzm);
       if (yz==-1) {
    	   RequestProcess.sendMsgBox(rps, "注册码不存在.");
    	   return;
       } else if (yz==1) {
    	   RequestProcess.sendMsgBox(rps, "注册码已被使用.");
    	   return;
       }
       yzmLog.remove(phone);
       yzmSend.remove(phone);
       if (SanGuoUtil.getAppname().equals("HYTC")) {
         if (SanGuoUtil.HYTC_Cid(req.getCid()) == 3) {
           String ip = req.getUser_ip();
           if (ip == null) {
             ip = "error";
           }
           SanGuoLogic.insertUser_For_Java(phone, pass, ip, cid, 2, mem, intro);
         } else {
           SanGuoLogic.insertUser_For_Else(phone, pass, "", cid, 2);
         }
         logon = true;
       }
     }
     if (SanGuoUtil.IS_DEBUG) {
       System.out.println("logon true?  and false =" + logon);
     }
     if (logon) {
       if ((phone.length() != 0) && (pass.length() != 0)) {
         if (SanGuoDAO.getUidByPhone(phone) > 0) {
           UserBean ub = RoleDAO.userLogic(phone, pass);
           if (ub != null) {
             if (InnLogic.insertRolePhone(ub.getId(), phone, String.valueOf(yzm), 0, 1) == 1) {
               InnLogic.updatephonelog(ub.getId(), phone, 2);
               PayDAO.insertPresentLogsBySkyID(ub.getId(), "", 11);
             }
             if (SanGuoUtil.IS_DEBUG)
               System.out.println("User_register=ub != null");
             try
             {
               if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC"))) {
                 int newid = req.getP1();
                 if ((req.getCid() >= 100) && (newid == 1))
                   SanGuoDAO.userDownloadCountByCid(ub.getId(), req.getCid());
               }
             }
             catch (Exception localException) {
             }
             if ((req.getIMEI() != null) && (req.getIMEI().length() > 0)) {
               if (RoleLogic.selectUserIMEI(ub.getId(), req.getCid(), req.getIMEI()) == null) {
                 RoleDAO.insertUserIMEI(ub.getId(), req.getIMEI(), req.getPhone(), req.getCid());
               }
               SanGuoUtil.playerUpgrade_spec_oper2(req, 1);
             }
             USER_Pack user_pack = new USER_Pack();
             user_pack.setPhone(phone);
             user_pack.setPassword(pass);
             rps.bufHT.put(Integer.valueOf(4), user_pack);
             RoleDAO.addUserTemp(ub.getId(), req.getUser_ip());
             MTK_Logic.send_SubareaList(req, rps, ub.getId());
             if (SanGuoUtil.IS_DEBUG) {
               System.out.println("User_register=send_SubareaList");
               return;
             }
             return;
           }
           RequestProcess.sendMsgBox(rps, "用户名和密码不正确.");
           return;
         }
         RequestProcess.sendMsgBox(rps, "注册失败.");
       }
     } else if (SanGuoUtil.IS_DEBUG)
       System.out.println("User_register=logon false");
   }
 
   public static int User_quickregister(SanguoRequest req, SanguoResponse rps)
   {
     RequestProcess.sendMsgBox(rps, "没有账号，请点击注册开始游戏");
     return 1;
   }
 
   public static void User_REQ_Logon(SanguoRequest req, SanguoResponse rps) {
     if (!SanGuoUtil.MAINSERVER.equals("true")) {
       RequestProcess.sendMsgBox(rps, "用户名或密码输入不正确[0]");
       return;
     }
     
     String phone = String.valueOf(req.getP_str1());
     String pass = String.valueOf(req.getP_str2());
     String phonenumber = "";
     String info;
     if (req.getCid() == 194) {
       info = req.getP_str3();
       if ((info.length() > 0) && (info.indexOf("!") > 0)) {
         String[] str = info.split("!");
         String intro = str[1];
         phonenumber = str[0];
       }
     } else {
       info = req.getP_str3();
     }
     if (phone.length() == 0) {
       RequestProcess.sendMsgBox(rps, "请输入用户名.");
     } else if (pass.length() == 0) {
       RequestProcess.sendMsgBox(rps, "请输入密码.");
     } else {
       UserBean ub = RoleDAO.userLogic(phone, pass);
       if (ub != null) {
    	 if(RequestLogin.Login_YZ(phone)!=1) {
    		 RequestProcess.sendMsgBox(rps, "服务器无响应,请稍后再试.");
             return;
    	 }
         if (ub.getId() == -999) {
           RequestProcess.sendMsgBox(rps, "您的密码存在安全隐患，请修改后重新登录");
           return;
         }
         if ((req.getCid() == 194) && (phonenumber != null) && (phonenumber.length() > 0)) {
           String phone_str = ChannelPassport.getPhonenumber(phonenumber);
           if (!RoleDAO.insertuserYDRolePhone(phone_str, phonenumber, ub.getId())) {
             RoleDAO.updateuserYDRolePhone(phone_str, phonenumber, ub.getId());
           }
         }
         if ((req.getIMEI() != null) && (req.getIMEI().length() > 0) && (RoleLogic.selectUserIMEI(ub.getId(), req.getCid(), req.getIMEI()) == null)) {
           RoleDAO.insertUserIMEI(ub.getId(), req.getIMEI(), req.getPhone(), req.getCid());
         }
         if (SanGuoUtil.getAppname().equals("HYTC")) {
           RoleDAO.addUserTemp(ub.getId(), req.getUser_ip());
         }
         USER_Pack user_pack = new USER_Pack();
         user_pack.setPhone(phone);
         user_pack.setPassword(pass);
         rps.bufHT.put(Integer.valueOf(4), user_pack);
         MTK_Logic.send_SubareaList(req, rps, ub.getId());
       } else if (!SanGuoUtil.bingingPhone) {
         RequestProcess.sendMsgBox(rps, "用户名或密码输入不正确[4]");
       } else if (FunctionSettingLogic.getHDStateFromMaster(129)) {
         if (SanGuoUtil.isPhoneNum(phone)) {
           int userid = PhoneLogonDAO.ifPhonePassCanLogon(phone, pass);
           UserBean ub2 = RoleDAO.getUserBeanByIdFrom186(userid);
           if (ub2 != null) {
             if (ub2.getId() == -999) {
               RequestProcess.sendMsgBox(rps, "您的密码存在安全隐患，请修改后重新登录");
             } else if (ub2.getId() == -1000) {
               RequestProcess.sendMsgBox(rps, "服务器无响应");
             } else {
               PhoneLogonDAO.updatePhoneLogonLastLogon(phone, pass);
               if (FunctionSettingLogic.getHDStateFromMaster(131)) {
                 HDDAO.insertPhoneLogonPrize(userid, phone, req.getCid());
               }
               if (SanGuoUtil.getAppname().equals("HYTC")) {
                 RoleDAO.addUserTemp(ub2.getId(), req.getUser_ip());
               }
               USER_Pack user_pack2 = new USER_Pack();
               user_pack2.setPhone(phone);
               user_pack2.setPassword(pass);
               rps.bufHT.put(Integer.valueOf(4), user_pack2);
               MTK_Logic.send_SubareaList(req, rps, ub2.getId());
             }
           } else if ((SanGuoUtil.getMerId() != 7) || (!FunctionSettingLogic.getHDStateFromMaster(143)))
             RequestProcess.sendMsgBox(rps, "用户名或密码输入不正确[1]");
           else
             RequestProcess.sendMsgBox_Sel(rps, "用户名或密码输入不正确[1]", "找回密码", 6143, 0, 0, 0, 0, 0);
         }
         else if ((SanGuoUtil.getMerId() != 7) || (!FunctionSettingLogic.getHDStateFromMaster(143))) {
           RequestProcess.sendMsgBox(rps, "用户名或密码输入不正确[2]");
         } else {
           RequestProcess.sendMsgBox_Sel(rps, "用户名或密码输入不正确[2]", "找回密码", 6143, 0, 0, 0, 0, 0);
         }
       } else if ((SanGuoUtil.getMerId() != 7) || (!FunctionSettingLogic.getHDStateFromMaster(143))) {
         RequestProcess.sendMsgBox(rps, "用户名或密码输入不正确[3]");
       } else {
         RequestProcess.sendMsgBox_Sel(rps, "用户名或密码输入不正确[3]", "找回密码", 6143, 0, 0, 0, 0, 0);
       }
     }
   }
 
   public static int User_Change_Password(SanguoRequest req, SanguoResponse rps) {
     String userphone = req.getP_str1();
     String curpass = req.getP_str2();
     String newpass = req.getP_str3();
     if ((userphone.length() == 0) || (userphone == null) || (userphone.length() > 15)) {
       RequestProcess.sendMsgBox(rps, "请输入当前用户名.");
       return 1;
     }if ((curpass == null) || (curpass.length() == 0) || (curpass.length() > 15)) {
       RequestProcess.sendMsgBox(rps, "请输入当前密码.");
       return 1;
     }if ((newpass == null) || (newpass.length() == 0) || (newpass.length() > 15)) {
       RequestProcess.sendMsgBox(rps, "请输入新的密码.");
       return 1;
     }if (!SanGuoUtil.isNumericWord(newpass)) {
       RequestProcess.sendMsgBox(rps, "新的密码只能为数字或英文字母.");
       return 1;
     }if (curpass.equals(newpass)) {
       RequestProcess.sendMsgBox(rps, "新旧密码不能相同,请重新输入.");
       return 1;
     }
     int userid = SanGuoDAO.getUidByPhoneAndPass(userphone, curpass);
     if (userid <= 0) {
       RequestProcess.sendMsgBox(rps, "用户名或密码不正确,请重新输入.");
       return 1;
     }if (xyLogin_DAO.updateUserPassword_by_phone(userphone, curpass, newpass, req.getCid())) {
       USER_Pack user_pack = new USER_Pack();
       user_pack.setPhone(String.valueOf(userphone));
       user_pack.setPassword(newpass);
       rps.bufHT.put(Integer.valueOf(9), user_pack);
       RequestProcess.sendMsgBox_UpdatePassword(rps, "修改密码成功！");
       RoleDAO.clearUserTempById(userid);
       return 1;
     }
     RequestProcess.sendMsgBox(rps, "用户名或密码不正确！");
     return 1;
   }
 
   public static String getRandCharacter(int len)
   {
     Random rand = new Random();
     String str = new String();
     for (int i = 0; i < len; i++) {
       str = String.valueOf(str) + "abcdefghijklmnopkrstyuwxyz".charAt(rand.nextInt("abcdefghijklmnopkrstyuwxyz".length()));
     }
     return str;
   }
 
   public static String getRandDigit(int len) {
     Random rand = new Random();
     String str = new String();
     for (int i = 0; i < len; i++) {
       str = String.valueOf(str) + "0123456789".charAt(rand.nextInt("0123456789".length()));
     }
     return str;
   }
 
   public static String getRandDigit_Character(int len) {
     Random rand = new Random();
     String str = new String();
     for (int i = 0; i < len; i++) {
       str = String.valueOf(str) + "0123456789abcdefghijklmnopkrstyuwxyz".charAt(rand.nextInt("0123456789abcdefghijklmnopkrstyuwxyz".length()));
     }
     return str;
   }
 
   public static int quickregCreatRole(SanguoRequest req, SanguoResponse rps)
   {
     long skyid = req.getAccount_id();
     UserBean ub = RoleLogic.merchantUserLogic(String.valueOf(skyid), 1);
     String sid;
     if (ub == null) {
       if (!SanGuoUtil.CAN_CREATE_ROLE) {
         RequestProcess.sendMsgBox(rps, "本区暂停注册,欢迎登陆其他区进行游戏");
         return 1;
       }
       RoleLogic.insertMerchantUserForJava(String.valueOf(skyid), req.getCid(), 0, req.getUser_ip());
       sid = new Session(RoleLogic.merchantUserLogicByCid(String.valueOf(skyid), req.getCid())).getSid(); 
       } 
      else {
       if (ub.getId() == -9) {
         RequestProcess.sendMsgBox(rps, "服务器无响应,请稍后再试.");
         return -1;
       }
       sid = RoleDAO.getSidByUserId(ub.getId());
       if (sid == null) {
         sid = new Session(ub).getSid();
       }
     }
     if (sid == null) {
       RequestProcess.sendMsgBox(rps, "服务器无响应,请稍后再试.");
       return -1;
     }
     Login_Pack login_pack = new Login_Pack();
     login_pack.setSid(sid);
     login_pack.setRoleCount(0);
     if ((SanGuoUtil.SUBAREA_NAME == null) || (SanGuoUtil.SUBAREA_NAME.equals("")))
       login_pack.setOnline_User_Str("西游OL");
     else {
       login_pack.setOnline_User_Str("<" + SanGuoUtil.SUBAREA_NAME + ">");
     }
     login_pack.rolelist = new ArrayList();
     req.setSid(sid);
     rps.bufHT.put(Integer.valueOf(3), login_pack);
     return 1;
   }
 
   public static int BDDK_process_Login(SanguoRequest req, SanguoResponse rps)
   {
     int mem = req.getP4();
     String user = req.getP_str1();
     String password = req.getP_str2();
     String rStr = ChannelPassport.process_Login_1002(req);
     if (rStr == null) {
       RequestProcess.sendMsgBox(rps, "登录失败,请确定您的多酷帐号和密码是否输入正确!");
       return 1;
     }
     try {
       int u1 = rStr.indexOf("\"uid\":\"") + "\"uid\":\"".length();
       String uid = rStr.substring(u1, rStr.indexOf("\"", u1));
       int t1 = rStr.indexOf("\"access_token\":\"") + "\"access_token\":\"".length();
       String access_token = rStr.substring(t1, rStr.indexOf("\"", t1));
       String muserid = String.valueOf(uid);
       UserBean ub = RoleLogic.merchantUserLogicByCid(muserid, req.getCid());
       String sid;
       Session ses1;
       if (ub == null) {
         RoleLogic.insertMerchantUserForJava(muserid, req.getCid(), mem, req.getUser_ip());
         ub = RoleLogic.merchantUserLogicByCid(muserid, req.getCid());
          ses1 = new Session(ub);
         sid = ses1.getSid();
       } else {
         ses1 = new Session(ub, "1000");
         sid = ses1.getSid();
         req.setSid(sid);
       }
       if (sid == null) {
         RequestProcess.sendMsgBox(rps, "服务器无响应,请稍后再试.");
         return -1;
       }
       ses1.setAttribute("DK_access_token", access_token);
       try {
         int sg_mid = Integer.parseInt(uid);
         RoleDAO.updateDK_token_1002(ub.getId(), sg_mid, access_token, req.getP_str1(), req.getP_str2());
       } catch (Exception localException1) {
       }
       RoleDAO.addUserTemp(ub.getId(), req.getUser_ip());
       USER_Pack user_pack = new USER_Pack();
       user_pack.setPhone(user);
       user_pack.setPassword(password);
       rps.bufHT.put(Integer.valueOf(4), user_pack);
       MTK_Logic.send_SubareaList(req, rps, ub.getId());
       return 1;
     } catch (Exception e2) {
       e2.printStackTrace();
       RequestProcess.sendMsgBox(rps, "登录失败!请确定您的多酷帐号和密码是否输入正确!");
     }return 1;
   }
 
   public static int ad_BDDK_process_Login(SanguoRequest req, SanguoResponse rps)
   {
     int p1 = req.getP1();
     int mem = req.getP4();
     String p_str1 = req.getP_str1();
     if (ChannelPassport.ad_process_Login_1002(req) == null) {
       RequestProcess.sendMsgBox(rps, "登录失败,请确定您的多酷帐号和密码是否输入正确!");
       return 1;
     }
     String muserid = String.valueOf(req.getAccount_id());
     UserBean ub = RoleLogic.merchantUserLogicByCid(muserid, req.getCid());
     String sid;
     if (ub == null) {
       RoleLogic.insertMerchantUserForJava(muserid, req.getCid(), mem, req.getUser_ip());
       ub = RoleLogic.merchantUserLogicByCid(muserid, req.getCid());
       sid = new Session(ub).getSid();
     } else {
       sid = new Session(ub, "1000").getSid();
       req.setSid(sid);
     }
     if (sid == null) {
       RequestProcess.sendMsgBox(rps, "服务器无响应,请稍后再试.");
       return -1;
     }
     RoleDAO.addUserTemp(ub.getId(), req.getUser_ip());
     MTK_Logic.send_SubareaList(req, rps, ub.getId());
     return 1;
   }
 
   public static void BDDK_User_register(SanguoRequest req, SanguoResponse rps)
   {
     int mem = req.getP4();
     String id = req.getP_str1();
     String pass = req.getP_str2();
     String muserid = null;
     String access_token = "";
     int cid = req.getCid();
     boolean logon;
     if ((id.length() <= 0) || (pass.length() <= 0)) {
       RequestProcess.sendMsgBox(rps, "帐号和密码必须为数字或英文字母，请重新输入.");
       logon = false;
     } else {
       logon = false;
       if (id.length() < 4) {
         RequestProcess.sendMsgBox(rps, "账号长度为4-10位,您输入的帐号长度为" + id.length() + "位长度过短,请重新输入.");
       } else if (id.length() > 10) {
         RequestProcess.sendMsgBox(rps, "账号长度为4-10位,您输入的帐号长度为" + id.length() + "位长度过长,请重新输入.");
       } else if (pass.length() < 6) {
         RequestProcess.sendMsgBox(rps, "密码长度为6-16位,您输入的密码长度为" + pass.length() + "位长度过短,请重新输入");
       } else if (pass.length() > 16) {
         RequestProcess.sendMsgBox(rps, "密码长度为6-16位,您输入的密码长度为" + pass.length() + "位长度过短,请重新输入");
       } else {
         String rStr = ChannelPassport.process_Register_1002(req);
         if (rStr == null) {
           RequestProcess.sendMsgBox(rps, "注册失败,请确认输入信息!");
           return;
         }if (rStr.indexOf(".FAIL") > -1) {
           RequestProcess.sendMsgBox(rps, rStr.substring(0, rStr.indexOf(".FAIL")));
           return;
         }
         try {
           int u1 = rStr.indexOf("\"uid\":\"") + "\"uid\":\"".length();
           String uid = rStr.substring(u1, rStr.indexOf("\"", u1));
           int t1 = rStr.indexOf("\"access_token\":\"") + "\"access_token\":\"".length();
           access_token = rStr.substring(t1, rStr.indexOf("\"", t1));
           muserid = uid;
           RoleLogic.insertMerchantUserForJava(uid, req.getCid(), mem, req.getUser_ip());
           UserBean ub = RoleDAO.merchantUserLogicByCid(uid, req.getCid());
           if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC")) && (req.getP1() == 1)) {
             SanGuoDAO.userDownloadCountByCid(ub.getId(), req.getCid());
           }
           logon = true;
         } catch (Exception e) {
           e.printStackTrace();
           RequestProcess.sendMsgBox(rps, "注册失败,请确认输入信息!");
           return;
         }
       }
     }
 
     if ((logon) && (muserid != null)) {
       UserBean ub2 = RoleLogic.merchantUserLogicByCid(muserid, req.getCid());
       if (ub2 != null) {
         Session session = new Session(ub2);
         String sid = session.getSid();
         session.setAttribute("DK_access_token", access_token);
         try {
           RoleDAO.updateDK_token_1002(ub2.getId(), Integer.parseInt(muserid), access_token, id, pass);
         } catch (Exception localException1) {
         }
         USER_Pack user_pack = new USER_Pack();
         user_pack.setPhone(id);
         user_pack.setPassword(pass);
         rps.bufHT.put(Integer.valueOf(4), user_pack);
         MTK_Logic.send_SubareaList(req, rps, ub2.getId());
         return;
       }
       RequestProcess.sendMsgBox(rps, "注册失败,请稍候再试.");
     }
   }
 
   public static int BDDK_User_quickregister(SanguoRequest req, SanguoResponse rps) {
     int mem = req.getP4();
     boolean reg = false;
     String id = "xy_" + getRandCharacter(3) + SanGuoUtil.getRandDigit(3);
     String password = getRandDigit(6);
     req.setP_str1(id);
     req.setP_str2(password);
     String rStr = ChannelPassport.process_Register_1002(req);
     if (rStr == null) {
       RequestProcess.sendMsgBox(rps, "注册失败,请稍候重试!");
       return 1;
     }
     String uid = "";
     try {
       int u1 = rStr.indexOf("\"uid\":\"") + "\"uid\":\"".length();
       uid = rStr.substring(u1, rStr.indexOf("\"", u1));
       int t1 = rStr.indexOf("\"access_token\":\"") + "\"access_token\":\"".length();
       String access_token = rStr.substring(t1, rStr.indexOf("\"", t1));
       reg = RoleLogic.insertMerchantUserForJava(uid, req.getCid(), mem, req.getUser_ip());
     } catch (Exception e) {
       e.printStackTrace();
       RequestProcess.sendMsgBox(rps, "注册失败,请稍候重试");
     }
     if (reg) {
       UserBean ub = RoleDAO.merchantUserLogicByCid(uid, req.getCid());
       if (ub != null) {
         if (SanGuoUtil.IS_DEBUG)
           System.out.println("User_register=ub != null");
         try
         {
           if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC")) && (req.getP1() == 1))
             SanGuoDAO.userDownloadCountByCid(ub.getId(), req.getCid());
         }
         catch (Exception localException1) {
         }
         USER_Pack user_pack = new USER_Pack();
         user_pack.setPhone(id);
         user_pack.setPassword(password);
         rps.bufHT.put(Integer.valueOf(4), user_pack);
         MTK_Logic.send_SubareaList(req, rps, ub.getId());
         if (SanGuoUtil.IS_DEBUG)
           System.out.println("User_register=send_SubareaList");
       }
       else {
         RequestProcess.sendMsgBox(rps, "用户名和密码不正确.");
       }
     } else {
       RequestProcess.sendMsgBox(rps, "快速注册失败.");
     }
     return 1;
   }
 
   public static int DL189_process_Login(SanguoRequest req, SanguoResponse rps)
   {
     int mem = req.getP4();
     String user = req.getP_str1();
     String password = req.getP_str2();
     int userid;
     if (req.getCid() == 1004)
       userid = ChannelPassport.process_Login_1004(req);
     else {
       userid = ChannelPassport.process_Login_356(req);
     }
     if (userid <= 0) {
       RequestProcess.sendMsgBox(rps, "登录失败,请确定您的当乐帐号和密码是否输入正确!");
       return 1;
     }
     UserBean ub = RoleLogic.merchantUserLogicByCid(String.valueOf(userid), req.getCid());
     String sid;
     if (ub == null) {
       RoleLogic.insertMerchantUserForJava(String.valueOf(userid), req.getCid(), mem, req.getUser_ip());
       ub = RoleLogic.merchantUserLogicByCid(String.valueOf(userid), req.getCid());
       sid = new Session(ub).getSid();
     } else {
       sid = new Session(ub, "1000").getSid();
       req.setSid(sid);
     }
     if (sid == null) {
       RequestProcess.sendMsgBox(rps, "服务器无响应,请稍后再试.");
       return -1;
     }
     RoleDAO.addUserTemp(ub.getId(), req.getUser_ip());
     USER_Pack user_pack = new USER_Pack();
     user_pack.setPhone(user);
     user_pack.setPassword(password);
     rps.bufHT.put(Integer.valueOf(4), user_pack);
     MTK_Logic.send_SubareaList(req, rps, ub.getId());
     return 1;
   }
 
   public static void DL189_User_register(SanguoRequest req, SanguoResponse rps)
   {
     int mem = req.getP4();
     String id = req.getP_str1();
     String pass = req.getP_str2();
     String muserid = null;
     int cid = req.getCid();
     boolean logon;
     UserBean ub = null;
     if ((id.length() <= 0) || (pass.length() <= 0)) {
       RequestProcess.sendMsgBox(rps, "帐号和密码必须为数字或英文字母，请重新输入.");
       logon = false;
     } else {
       logon = false;
       if (id.length() < 4) {
         RequestProcess.sendMsgBox(rps, "帐号长度过短,请重新输入.");
       } else if (id.length() > 11) {
         RequestProcess.sendMsgBox(rps, "帐号长度过长,请重新输入.");
       } else if (pass.length() < 6) {
         RequestProcess.sendMsgBox(rps, "密码长度过短,请重新输入");
       } else if (pass.length() > 16) {
         RequestProcess.sendMsgBox(rps, "密码长度过长,请重新输入");
       } else {
         int userid = ChannelPassport.process_Register_1004(req);
         if (userid <= 0) {
           RequestProcess.sendMsgBox(rps, "注册失败,请确认输入信息!");
           return;
         }
         try {
           muserid = String.valueOf(userid);
           String ip = req.getUser_ip();
           RoleLogic.insertMerchantUserForJava(String.valueOf(userid), req.getCid(), mem, ip);
           ub = RoleDAO.merchantUserLogicByCid(String.valueOf(userid), req.getCid());
           if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC")) && (req.getP1() == 1)) {
             SanGuoDAO.userDownloadCountByCid(ub.getId(), req.getCid());
           }
           logon = true;
         } catch (Exception e) {
           e.printStackTrace();
           RequestProcess.sendMsgBox(rps, "注册失败,请确认输入信息!");
           return;
         }
       }
     }
     if ((logon) && (muserid != null)) {
       UserBean ub2 = RoleLogic.merchantUserLogicByCid(muserid, req.getCid());
       if (ub2 != null) {
         String sid = new Session(ub2).getSid();
         try {
        	 ub.setId(Integer.parseInt(muserid));
         } catch (Exception localException1) {
         }
         USER_Pack user_pack = new USER_Pack();
         user_pack.setPhone(id);
         user_pack.setPassword(pass);
         rps.bufHT.put(Integer.valueOf(4), user_pack);
         MTK_Logic.send_SubareaList(req, rps, ub2.getId());
         return;
       }
       RequestProcess.sendMsgBox(rps, "注册失败,请稍候再试.");
     }
   }
 
   public static int DL189_User_quickregister(SanguoRequest req, SanguoResponse rps) {
     int mem = req.getP4();
     boolean reg = false;
     String id = "xy_" + getRandCharacter(3) + SanGuoUtil.getRandDigit(3);
     String password = getRandDigit(6);
     req.setP_str1(id);
     req.setP_str2(password);
     int userid = ChannelPassport.process_Register_1004(req);
     if (userid <= 0) {
       RequestProcess.sendMsgBox(rps, "注册失败,请稍候重试!");
     } else {
       try {
         reg = RoleLogic.insertMerchantUserForJava(String.valueOf(userid), req.getCid(), mem, req.getUser_ip());
       } catch (Exception e) {
         e.printStackTrace();
         RequestProcess.sendMsgBox(rps, "注册失败,请稍候重试");
       }
       if (reg) {
         UserBean ub = RoleDAO.merchantUserLogicByCid(String.valueOf(userid), req.getCid());
         if (ub != null) {
           if (SanGuoUtil.IS_DEBUG)
             System.out.println("User_register=ub != null");
           try
           {
             if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC")) && (req.getP1() == 1))
               SanGuoDAO.userDownloadCountByCid(ub.getId(), req.getCid());
           }
           catch (Exception localException1) {
           }
           USER_Pack user_pack = new USER_Pack();
           user_pack.setPhone(id);
           user_pack.setPassword(password);
           rps.bufHT.put(Integer.valueOf(4), user_pack);
           MTK_Logic.send_SubareaList(req, rps, ub.getId());
           if (SanGuoUtil.IS_DEBUG)
             System.out.println("User_register=send_SubareaList");
         }
         else {
           RequestProcess.sendMsgBox(rps, "用户名和密码不正确.");
         }
       } else {
         RequestProcess.sendMsgBox(rps, "快速注册失败.");
       }
     }
     return 1;
   }
 
   public static int UC_process_Login(SanguoRequest req, SanguoResponse rps)
   {
     int mem = req.getP4();
     String user = req.getP_str1();
     String password = req.getP_str2();
     UC_date userid = ChannelPassport.UC_User_game_login(req, rps);
     if (userid == null) {
       RequestProcess.sendMsgBox(rps, "登录失败,请确定您的UC帐号和密码是否输入正确!");
       return 1;
     }
     UserBean ub = RoleLogic.merchantUserLogicByCid(String.valueOf(userid.getUcid()), req.getCid());
     String sid;
     if (ub == null) {
       RoleLogic.insertMerchantUserForJava(String.valueOf(userid.getUcid()), req.getCid(), mem, req.getUser_ip());
       ub = RoleLogic.merchantUserLogicByCid(String.valueOf(userid.getUcid()), req.getCid());
       RoleLogic.insertuserUCsid(userid, ub.getId());
       sid = new Session(ub).getSid();
     } else {
       if (RoleLogic.selectUCsid(ub.getId()) == null)
         RoleLogic.insertuserUCsid(userid, ub.getId());
       else {
         RoleLogic.updateuserUCsid(userid, ub.getId());
       }
       sid = new Session(ub, "1000").getSid();
       req.setSid(sid);
     }
     if (sid == null) {
       RequestProcess.sendMsgBox(rps, "服务器无响应,请稍后再试.");
       return -1;
     }
     RoleDAO.addUserTemp(ub.getId(), req.getUser_ip());
     USER_Pack user_pack = new USER_Pack();
     user_pack.setPhone(user);
     user_pack.setPassword(password);
     rps.bufHT.put(Integer.valueOf(4), user_pack);
     MTK_Logic.send_SubareaList(req, rps, ub.getId());
     return 1;
   }
 
   public static int UC_NEW_process_Login(SanguoRequest req, SanguoResponse rps)
   {
     int mem = req.getP4();
     String p_str1 = req.getP_str1();
     String p_str2 = req.getP_str2();
     UC_date userid = ChannelPassport.UC_NEW_User_game_login(req, rps);
     if (userid == null) {
       RequestProcess.sendMsgBox(rps, "登录失败,请确定您的UC帐号和密码是否输入正确!");
       return 1;
     }
     UserBean ub = RoleLogic.merchantUserLogicByCid(String.valueOf(userid.getUcid()), req.getCid());
     String sid;
     if (ub == null) {
       RoleLogic.insertMerchantUserForJava(String.valueOf(userid.getUcid()), req.getCid(), mem, req.getUser_ip());
       ub = RoleLogic.merchantUserLogicByCid(String.valueOf(userid.getUcid()), req.getCid());
       RoleLogic.insertuserUCsid(userid, ub.getId());
       sid = new Session(ub).getSid();
     } else {
       if (RoleLogic.selectUCsid(ub.getId()) == null)
         RoleLogic.insertuserUCsid(userid, ub.getId());
       else {
         RoleLogic.updateuserUCsid(userid, ub.getId());
       }
       sid = new Session(ub, "1000").getSid();
       req.setSid(sid);
     }
     if (sid == null) {
       RequestProcess.sendMsgBox(rps, "服务器无响应,请稍后再试.");
       return -1;
     }
     MTK_Logic.send_SubareaList(req, rps, ub.getId());
     return 1;
   }
 
   public static void UC_User_register(SanguoRequest req, SanguoResponse rps)
   {
     int mem = req.getP4();
     String id = req.getP_str1();
     String pass = req.getP_str2();
     String muserid = null;
     int cid = req.getCid();
     boolean logon;

     UserBean ub = null;
     if ((id.length() <= 0) || (pass.length() <= 0)) {
       RequestProcess.sendMsgBox(rps, "帐号和密码必须为数字或英文字母，请重新输入.");
       logon = false;
     } else {
       logon = false;
       if (id.length() < 4) {
         RequestProcess.sendMsgBox(rps, "帐号长度过短,请重新输入.");
       } else if (id.length() > 11) {
         RequestProcess.sendMsgBox(rps, "帐号长度过长,请重新输入.");
       } else if (pass.length() < 6) {
         RequestProcess.sendMsgBox(rps, "密码长度过短,请重新输入");
       } else if (pass.length() > 16) {
         RequestProcess.sendMsgBox(rps, "密码长度过长,请重新输入");
       } else {
         UC_date userid = ChannelPassport.process_Register_UC(req);
         if (userid == null) {
           RequestProcess.sendMsgBox(rps, "注册失败,请确认输入信息!");
           return;
         }
         id = String.valueOf(userid.getUcid());
         try {
           muserid = String.valueOf(userid.getUcid());
           String ip = req.getUser_ip();
           RoleLogic.insertMerchantUserForJava(String.valueOf(userid.getUcid()), req.getCid(), mem, ip);
           ub = RoleDAO.merchantUserLogicByCid(String.valueOf(userid.getUcid()), req.getCid());
           RoleLogic.insertuserUCsid(userid, ub.getId());
           if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC")) && (req.getP1() == 1)) {
             SanGuoDAO.userDownloadCountByCid(ub.getId(), req.getCid());
           }
           logon = true;
         } catch (Exception e) {
           e.printStackTrace();
           RequestProcess.sendMsgBox(rps, "注册失败,请确认输入信息!");
           return;
         }
       }
     }
     if ((logon) && (muserid != null)) {
       UserBean ub2 = RoleLogic.merchantUserLogicByCid(muserid, req.getCid());
       if (ub2 != null) {
         String sid = new Session(ub2).getSid();
         try {
           ub.setId(Integer.parseInt(muserid));
         } catch (Exception localException1) {
         }
         RequestProcess.sendMsgBox(rps, "恭喜您账号注册成功,请您牢记这个ID" + id + ",此ID会作为您的账号，您可以在选择登录查看账号密码");
         USER_Pack user_pack = new USER_Pack();
         user_pack.setPhone(id);
         user_pack.setPassword(pass);
         rps.bufHT.put(Integer.valueOf(4), user_pack);
         MTK_Logic.send_SubareaList(req, rps, ub2.getId());
         return;
       }
       RequestProcess.sendMsgBox(rps, "注册失败,请稍候再试.");
     }
   }
 
   public static int UC_User_quickregister(SanguoRequest req, SanguoResponse rps) {
     int mem = req.getP4();
     boolean reg = false;
     String password = getRandDigit(6);
     req.setP_str1("xy_" + getRandCharacter(3) + SanGuoUtil.getRandDigit(3));
     req.setP_str2(password);
     UC_date userid = ChannelPassport.process_Register_UC(req);
     if (userid == null) {
       RequestProcess.sendMsgBox(rps, "注册失败,请稍候重试!");
     } else {
       String id = String.valueOf(userid.getUcid());
       try {
         reg = RoleLogic.insertMerchantUserForJava(String.valueOf(userid.getUcid()), req.getCid(), mem, req.getUser_ip());
       } catch (Exception e) {
         e.printStackTrace();
         RequestProcess.sendMsgBox(rps, "注册失败,请稍候重试");
       }
       if (reg) {
         UserBean ub = RoleDAO.merchantUserLogicByCid(String.valueOf(userid.getUcid()), req.getCid());
         if (ub != null) {
           if (SanGuoUtil.IS_DEBUG) {
             System.out.println("User_register=ub != null");
           }
           RoleLogic.insertuserUCsid(userid, ub.getId());
           try {
             if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC")) && (req.getP1() == 1))
               SanGuoDAO.userDownloadCountByCid(ub.getId(), req.getCid());
           }
           catch (Exception localException1) {
           }
           USER_Pack user_pack = new USER_Pack();
           user_pack.setPhone(id);
           user_pack.setPassword(password);
           rps.bufHT.put(Integer.valueOf(4), user_pack);
           MTK_Logic.send_SubareaList(req, rps, ub.getId());
           if (SanGuoUtil.IS_DEBUG)
             System.out.println("User_register=send_SubareaList");
         }
         else {
           RequestProcess.sendMsgBox(rps, "用户名和密码不正确.");
         }
       } else {
         RequestProcess.sendMsgBox(rps, "快速注册失败.");
       }
     }
     return 1;
   }
 
   public static VersionInfo terminateVersionInfo(String user_id) {
     FluctuantCache.getInstance().terminateCacheObject("getVersionInfo|" + user_id);
     return null;
   }
 
   public static int getVersion() {
     return SanGuoUtil.client_ver;
   }
 
   public static VersionInfo getVersionInfo(String user_id) {
     String key = "getVersionInfo|" + user_id;
     VersionInfo bean = (VersionInfo)FluctuantCache.getInstance().getCacheObject(key);
     if (bean != null) {
       return bean;
     }
     VersionInfo bean2 = xyLogin_DAO.getVersionInfo(user_id);
     FluctuantCache.getInstance().putCacheObject(key, bean2);
     return bean2;
   }
 
   public static int CheckVersion(SanguoRequest req, SanguoResponse rps) {
     String userid = String.valueOf(req.getSg_userid());
     int width = req.getP3();
     int height = req.getP4();
     int VersionNum = req.getP5();
     VersionInfo bean = getVersionInfo(userid);
     if ((bean == null) || (VersionNum != bean.getVersionNum()) || (width != bean.getWidth()) || (height != bean.getHeight())) {
       xyLogin_DAO.UpdateVersionInfo(userid, VersionNum, width, height, "", req.getCid());
       terminateVersionInfo(userid);
     }
     if ((req.getCid() == 10) && (getVersion() > VersionNum)) {
       if (getVersion() / 100 > VersionNum / 100) {
         if (req.getCid() == 10)
           RequestProcess.sendMsgBox_Sel(rps, "游戏有新的版本，请您立即下载更新，体验更多的游戏乐趣。", "立即更新", 999, 0, 0, 0, 0, 0);
         else {
           RequestProcess.sendMsgBox(rps, "游戏有新的版本，请您重新下载并安装，体验更多的游戏乐趣。");
         }
         return 2;
       }if (req.getCid() == 10)
         RequestProcess.sendMsgBox_Sel(rps, "游戏有新的版本，请您选择是否立即更新，您也可以下次更新。", "立即更新", 999, 0, 0, 0, 0, 0);
       else {
         RequestProcess.sendMsgBox(rps, "游戏有新的版本，建议您重新下载并安装，体验更多的游戏乐趣。");
       }
     }
     return 1;
   }
 
   public static void saveUserOtherInfo(String user_id, String type, String typeval, int cid) {
     String key = "saveUserOtherInfo|" + user_id + "|" + type;
     if ((String)FluctuantCache.getInstance().getCacheObject(key) == null) {
       xyLogin_DAO.SaveUserOtherInfo(user_id, type, typeval, cid);
       FluctuantCache.getInstance().putCacheObject(key, typeval);
     }
   }
 
   public static int TXZ_process_Login(SanguoRequest req, SanguoResponse rps, int usercid)
   {
	   
     int mem = req.getP4();
     String muserid;
     if ((req.getCid() == 951) || ((req.getCid() <= 950) && (req.getCid() >= 947)) || (req.getCid() == 954) || (req.getCid() == 955) || (req.getCid() == 908))
       muserid = req.getStr_userid();
     else {
       muserid = String.valueOf(req.getAccount_id());
     }
     if (SanGuoUtil.IS_DEBUG) {
       System.out.println("req.getStr_userid()=" + req.getAccount_id());
     }
     int cid = usercid;
     if ((muserid == null) || (muserid.equals(""))) {
       RequestProcess.sendMsgBox(rps, "登录游戏未成功,请重新登录!");
       return -1;
     }
     UserBean ub;
     if ((muserid.indexOf("AD_8849") == -1) && (muserid.indexOf("AD_HW") == -1) && (muserid.indexOf("AD_XM") == -1) && (muserid.indexOf("AD_MZ") == -1)) {
        ub = RoleLogic.merchantUserLogicByCid(muserid, cid);
       if (ub == null)
         if (cid == 366)
           ub = RoleLogic.merchantUserLogicByCid(muserid, 360);
         else if (cid == 951)
           ub = RoleLogic.merchantUserLogicByCid(muserid, 951);
         else if (cid == 950)
           ub = RoleLogic.merchantUserLogicByCid(muserid, 950);
         else if (cid == 946)
           ub = RoleLogic.merchantUserLogicByCid(muserid, 946);
         else
           ub = RoleLogic.merchantUserLogicByCid(muserid, 366);
     }
     else
     {
       ub = RoleLogic.merchantUserLogic(muserid, cid);
     }
     if (SanGuoUtil.IS_DEBUG) {
       System.out.println("muserid=" + muserid);
     }
     if (SanGuoUtil.IS_DEBUG)
       System.out.println("muserid=" + cid);
     String sid;
     if (ub == null) {
       RoleLogic.insertMerchantUserForJava(muserid, req.getCid(), mem, req.getUser_ip());
       ub = RoleLogic.merchantUserLogicByCid(muserid, req.getCid());
       sid = new Session(ub).getSid(); } else {
       if (ub.getId() == -9) {
         RequestProcess.sendMsgBox(rps, "服务器无响应,请稍后再试.");
         return -1;
       }
       if (SanGuoUtil.IS_DEBUG) {
         System.out.println("muserid=" + muserid);
       }
       sid = new Session(ub, "1000").getSid();
       req.setSid(sid);
       if (SanGuoUtil.IS_DEBUG) {
         System.out.println("sid=" + sid);
       }
     }
     if (sid == null) {
       RequestProcess.sendMsgBox(rps, "服务器无响应,请稍后再试.");
       return -1;
     }
     RoleDAO.addUserTemp(ub.getId(), req.getUser_ip());
     MTK_Logic.send_SubareaList(req, rps, ub.getId());
     return 1;
   }
 
   public static int TXZ_process_Login_QQ(SanguoRequest req, SanguoResponse rps, int usercid)
   {
     int mem = req.getP4();
     String muserid = String.valueOf(req.getP_str1());
     if (SanGuoUtil.IS_DEBUG) {
       System.out.println("req.getStr_userid()=" + req.getAccount_id());
     }
     int cid = usercid;
     if ((muserid == null) || (muserid.equals(""))) {
       RequestProcess.sendMsgBox(rps, "登录游戏未成功,请重新登录!");
       return -1;
     }
     UserBean ub = RoleLogic.merchantUserLogicByCid(muserid, cid);
     if (SanGuoUtil.IS_DEBUG) {
       System.out.println("muserid=" + muserid);
     }
     if (SanGuoUtil.IS_DEBUG)
       System.out.println("muserid=" + cid);
     String sid;
     if (ub == null) {
       RoleLogic.insertMerchantUserForJava(muserid, req.getCid(), mem, req.getUser_ip());
       ub = RoleLogic.merchantUserLogicByCid(muserid, req.getCid());
       sid = new Session(ub).getSid();
     } else {
       if (SanGuoUtil.IS_DEBUG) {
         System.out.println("muserid=" + muserid);
       }
       sid = new Session(ub, "1000").getSid();
       req.setSid(sid);
       if (SanGuoUtil.IS_DEBUG) {
         System.out.println("sid=" + sid);
       }
     }
     if (sid == null) {
       RequestProcess.sendMsgBox(rps, "服务器无响应,请稍后再试.");
       return -1;
     }
     RoleDAO.addUserTemp(ub.getId(), req.getUser_ip());
     MTK_Logic.send_SubareaList(req, rps, ub.getId());
     return 1;
   }
 
   public static int TXZ_process_Login_2324(SanguoRequest req, SanguoResponse rps, int usercid)
   {
     int mem = req.getP4();
     String muserid = String.valueOf(req.getP_str1());
     if (SanGuoUtil.IS_DEBUG) {
       System.out.println("req.getStr_userid()=" + req.getAccount_id());
     }
     int cid = usercid;
     if ((muserid == null) || (muserid.equals(""))) {
       RequestProcess.sendMsgBox(rps, "登录游戏未成功,请重新登录!");
       return -1;
     }
     UserBean ub = RoleLogic.merchantUserLogicByCid(muserid, cid);
     if (SanGuoUtil.IS_DEBUG) {
       System.out.println("muserid=" + muserid);
     }
     if (SanGuoUtil.IS_DEBUG)
       System.out.println("muserid=" + cid);
     String sid;
     if (ub == null) {
       RoleLogic.insertMerchantUserForJava(muserid, req.getCid(), mem, req.getUser_ip());
       ub = RoleLogic.merchantUserLogicByCid(muserid, req.getCid());
       sid = new Session(ub).getSid();
     } else {
       if (SanGuoUtil.IS_DEBUG) {
         System.out.println("muserid=" + muserid);
       }
       sid = new Session(ub, "1000").getSid();
       req.setSid(sid);
       if (SanGuoUtil.IS_DEBUG) {
         System.out.println("sid=" + sid);
       }
     }
     if (sid == null) {
       RequestProcess.sendMsgBox(rps, "服务器无响应,请稍后再试.");
       return -1;
     }
     RoleDAO.addUserTemp(ub.getId(), req.getUser_ip());
     MTK_Logic.send_SubareaList(req, rps, ub.getId());
     return 1;
   }
 
   public static void getYZM(SanguoRequest req, SanguoResponse rps) {
     String phone = req.getP_str1();
     if ((phone == null) || (phone.equals(""))) {
       RequestProcess.sendMsgBox(rps, "请输入手机号码");
     } else if (phone.length() != 11) {
       RequestProcess.sendMsgBox(rps, "不是11位的手机号码");
     } else if (InnLogic.isBdPhone(phone)) {
       RequestProcess.sendMsgBox(rps, "该手机号码已经被绑定");
     } else if (SanGuoDAO.getUidByPhone(phone) > 0) {
       RequestProcess.sendMsgBox(rps, "该手机号码已经被注册");
     } else if (!SanGuoUtil.isPhoneNum(phone)) {
       RequestProcess.sendMsgBox(rps, "请输入正确的手机号码");
     } else {
       if ((yzmSend.get(phone) != null) && 
         (System.currentTimeMillis() - Long.parseLong((String)yzmSend.get(phone)) < 180000L)) {
         RequestProcess.sendMsgBox(rps, "验证码已发送，请留意查看手机短信");
         return;
       }
 
       String validation = InnLogic.getValidation();
       int rtn = InnLogic.insertSendSms("您好！您的验证码是" + validation + "，请到游戏里输入验证码继续完成注册", phone);
       if (rtn == 1) {
         yzmSend.put(phone, String.valueOf(System.currentTimeMillis()));
         yzmLog.put(phone, validation);
         if ((ip_register_user.size() == 200) || (ip_register_user.size() == 500) || (ip_register_user.size() == 1000)) {
           String msg = "X当前玩家注册量" + ip_register_user.size();
           InnDAO.insertSendSms(msg, "13718237003");
           InnDAO.insertSendSms(msg, "17600383419");
           InnDAO.insertSendSms(msg, "13552088130");
         }
         if (((zcNum.get("time") == null) || (System.currentTimeMillis() - ((Long)zcNum.get("time")).longValue() <= 3600000L)) && (zcNum.get("time") != null)) {
           zcNum.put("time", Long.valueOf(System.currentTimeMillis()));
           zcNum.put("num", Long.valueOf(((Long)zcNum.get("num")).longValue() + 1L));
           if ((((Long)zcNum.get("num")).longValue() == 200L) || (((Long)zcNum.get("num")).longValue() == 500L) || (((Long)zcNum.get("num")).longValue() == 1000L)) {
             String msg2 = "X当前验证码发送量" + zcNum.get("num");
             InnDAO.insertSendSms(msg2, "13718237003");
             InnDAO.insertSendSms(msg2, "17600383419");
             InnDAO.insertSendSms(msg2, "13552088130");
           }
         } else {
           zcNum.put("time", Long.valueOf(System.currentTimeMillis()));
           zcNum.put("num", Long.valueOf(1L));
         }
         RequestProcess.sendMsgBox(rps, "验证码将在两分钟内发送到您的手机上，请留意查看");
       } else if (rtn == -99) {
         RequestProcess.sendMsgBox(rps, "超过每日发送上限");
       } else {
         RequestProcess.sendMsgBox(rps, "绑定手机号码失败");
       }
     }
   }
 
   public static int wxRegisterAndLogin(SanguoRequest req, SanguoResponse rps)
   {
     int cid = req.getP1();
     String code = req.getP_str1();
     String url;
     if (cid == 989) {
       url = "https://api.weixin.qq.com/sns/jscode2session?appid=wx00bcbee524df7ebf&secret=981d507a5b91bf7774b02a5293e6ae4d&js_code=" + code + "&grant_type=authorization_code"; } else {
       if ((cid != 100) && (cid != 998)) {
         return 1;
       }
       url = "https://api.weixin.qq.com/sns/oauth2/access_token?appid=wx00bcbee524df7ebf&secret=981d507a5b91bf7774b02a5293e6ae4d&code=" + code + "&grant_type=authorization_code";
     }
     try {
       String result = HttpUtils.URLPost1(url, "");
       if ((result == null) || (result.equals(""))) {
         RequestProcess.sendMsgBox(rps, "登录信息异常，请退出重试");
         return 0;
       }
       JSONObject jsonObject = JSONObject.fromObject(result);
       if (jsonObject.get("errcode") == null) {
         String openid = jsonObject.get("openid").toString();
         if (SanGuoDAO.getUidByPhone(openid) == 0) {
           SanGuoLogic.insertUser_For_Java(openid, "w" + openid + "x", req.getUser_ip(), cid, 2, req.getP4(), req.getP_str3());
         }
         UserBean ub = RoleDAO.userLogic(openid, "w" + openid + "x");
         if (ub != null) {
           if (cid == 989) {
             String session_key = jsonObject.get("session_key").toString();
             if (RoleDAO.getWeiXinUserInfo(String.valueOf(ub.getId())) == null)
               RoleDAO.addWeiXinUserInfo(ub.getId(), openid, session_key);
             else {
               RoleDAO.updateWeiXinUserInfo(ub.getId(), session_key);
             }
           }
           if (SanGuoUtil.IS_DEBUG)
             System.out.println("User_register=ub != null");
           try
           {
             if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC"))) {
               int newid = req.getP1();
               if ((req.getCid() >= 100) && (newid == 1))
                 SanGuoDAO.userDownloadCountByCid(ub.getId(), req.getCid());
             }
           }
           catch (Exception localException1) {
           }
           if ((req.getIMEI() != null) && (req.getIMEI().length() > 0)) {
             if (RoleLogic.selectUserIMEI(ub.getId(), req.getCid(), req.getIMEI()) == null) {
               RoleDAO.insertUserIMEI(ub.getId(), req.getIMEI(), req.getPhone(), req.getCid());
             }
             SanGuoUtil.playerUpgrade_spec_oper2(req, 1);
           }
           RoleDAO.addUserTemp(ub.getId(), req.getUser_ip());
           MTK_Logic.send_SubareaList(req, rps, ub.getId());
           if (SanGuoUtil.IS_DEBUG)
             System.out.println("User_register=send_SubareaList");
         }
         else {
           RequestProcess.sendMsgBox(rps, "用户名和密码不正确.");
         }
       } else {
         RequestProcess.sendMsgBox(rps, "登录信息异常，请退出重试" + jsonObject.get("errcode"));
       }
       return 1;
     } catch (Exception e2) {
       e2.printStackTrace();
     }
     return -1;
   }
 
   public static int updatePwd(SanguoRequest req, SanguoResponse rps) {
     int yzm = req.getP2();
     String name = req.getP_str1();
     String pwd = req.getP_str2();
     int userId = SanGuoDAO.getUidByPhone(name);
     if (userId == 0) {
       RequestProcess.sendMsgBox(rps, "账户不存在");
       return 0;
     }
     BindPhoneRole bp = InnLogic.getBingingPhoneInfo(userId);
     if (bp == null) {
       RequestProcess.sendMsgBox(rps, "账户输入错误或没有绑定手机号");
       return 0;
     }
     if (SanGuoUtil.lockTime.containsKey(bp.getPhone())) {
       long time = ((Long)SanGuoUtil.lockTime.get(bp.getPhone())).longValue();
       if (System.currentTimeMillis() < time) {
         RequestProcess.sendMsgBox(rps, "错误次数过多，请在" + ((time - System.currentTimeMillis()) / 60000L + 1L) + "分钟后进行尝试");
         return 0;
       }
       SanGuoUtil.lockTime.remove(bp.getPhone());
     }
     if ((yzmLog.get(bp.getPhone()) == null) || (!((String)yzmLog.get(bp.getPhone())).equals(String.valueOf(yzm)))) {
       if (SanGuoUtil.errCount.containsKey(bp.getPhone())) {
         int count = ((Integer)SanGuoUtil.errCount.get(bp.getPhone())).intValue();
         if (count < 2) {
           SanGuoUtil.errCount.put(bp.getPhone(), Integer.valueOf(count + 1));
         } else {
           SanGuoUtil.errCount.remove(bp.getPhone());
           SanGuoUtil.lockTime.put(bp.getPhone(), Long.valueOf(System.currentTimeMillis() + 600000L));
         }
       } else {
         SanGuoUtil.errCount.put(bp.getPhone(), Integer.valueOf(1));
       }
       RequestProcess.sendMsgBox(rps, "验证码异常，请在十分钟后重新获取");
       return 0;
     }
     yzmLog.remove(bp.getPhone());
     yzmSend.remove(bp.getPhone());
     if (pwd.length() > 15) {
       RequestProcess.sendMsgBox(rps, "密码不能超过15位,请重新输入");
       return 0;
     }if (SanGuoUtil.checkStringIsChinaese(pwd)) {
       RequestProcess.sendMsgBox(rps, "密码不支持中文,请输入数字或者字母.");
       return 0;
     }
     xyLogin_DAO.updateUserPassword_by_Skyid(userId, pwd);
     if (PhoneLogonDAO.updatePhoneLogonPass(userId, pwd) != 1) {
       PhoneLogonDAO.insertPhoneLogonInfo(userId, bp.getPhone(), SanGuoUtil.getSubAreaId(), 0, 0, "", 1, 0, pwd, "2018-01-01 00:00:00");
     }
     USER_Pack user_pack = new USER_Pack();
     user_pack.setPhone(name);
     user_pack.setPassword(pwd);
     rps.bufHT.put(Integer.valueOf(4), user_pack);
     RequestProcess.sendMsgBox_UpdatePassword(rps, "密码修改成功");
     return 1;
   }
 
   public static void updatePwdYZM(SanguoRequest req, SanguoResponse rps)
   {
     int userId = SanGuoDAO.getUidByPhone(req.getP_str1());
     if (userId == 0) {
       RequestProcess.sendMsgBox(rps, "账户不存在");
       return;
     }
     BindPhoneRole bp = InnLogic.getBingingPhoneInfo(userId);
     if (bp == null) {
       RequestProcess.sendMsgBox(rps, "账户输入错误或没有绑定手机号");
       return;
     }
     if ((yzmSend.get(bp.getPhone()) != null) && 
       (System.currentTimeMillis() - Long.parseLong((String)yzmSend.get(bp.getPhone())) < 600000L)) {
       RequestProcess.sendMsgBox(rps, "验证码已发送，请留意查看手机短信");
       return;
     }
 
     String validation = InnLogic.getValidation2();
     int rtn = InnLogic.insertSendSms("您好！您的验证码是" + validation + "，请到游戏里输入验证码继续完成修改", bp.getPhone());
     if (rtn == 1) {
       yzmSend.put(bp.getPhone(), String.valueOf(System.currentTimeMillis()));
       yzmLog.put(bp.getPhone(), validation);
       RequestProcess.sendMsgBox(rps, "验证码将在十分钟内发送到您的手机上，请留意查看");
     } else if (rtn == -99) {
       RequestProcess.sendMsgBox(rps, "超过每日发送上限");
     } else {
       RequestProcess.sendMsgBox(rps, "修改密码失败");
     }
   }

public static VersionInfo getVersionInfo(long sg_userid) {
	// TODO Auto-generated method stub
	return null;
}
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.mtk.logic.xyLogin_Logic
 * JD-Core Version:    0.6.2
 */