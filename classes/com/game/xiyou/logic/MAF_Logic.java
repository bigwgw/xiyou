 package com.game.xiyou.logic;
 
 import com.game.xiyou.HttpUtils;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.HorseBean;
 import com.game.xiyou.bean.MAF_Cortege_Brief;
 import com.game.xiyou.bean.MAF_FightResult;
 import com.game.xiyou.bean.MAF_Player;
 import com.game.xiyou.bean.MAF_Player_Brief;
 import com.game.xiyou.bean.MatchSchedule;
 import com.game.xiyou.bean.Role;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.MAF_DAO;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.sky_module.Aes;
 import com.game.xiyou.sky_module.SanguoRequest;
 import com.game.xiyou.sky_module.SocketResponse;
 import com.game.xiyou.sky_module.Start_xiyou;
 import com.mag8.Base64;
 import com.mag8.cache.engine.FluctuantCache;
 import java.io.IOException;
 import java.io.PrintStream;
 import java.net.URLEncoder;
 import java.util.ArrayList;
 import java.util.Hashtable;
 import java.util.List;
 import javax.servlet.ServletOutputStream;
 import javax.servlet.http.HttpServletResponse;
 
 public class MAF_Logic
 {
   static String url = null;
 
   public static MatchSchedule getArenaSchedule(int match_id)
   {
     return MAF_DAO.getArenaSchedule(match_id);
   }
 
   public static String getFightStyle(int hp_p, int mp_p, int ap_p, int sp_p, int lvl)
   {
     int[] ppa = { hp_p, mp_p, ap_p, sp_p };
     int[] ppa_t = { 0, 1, 2, 3 };
     String strFightStyle = null;
 
     for (int j = 0; j < ppa.length; j++)
     {
       for (int i = 0; i < ppa.length; i++)
       {
         if ((j != i) && (ppa[j] > ppa[i]))
         {
           int t = ppa[i];
           ppa[i] = ppa[j];
           ppa[j] = t;
 
           t = ppa_t[i];
           ppa_t[i] = ppa_t[j];
           ppa_t[j] = t;
         }
       }
 
     }
 
     if (ppa[0] == lvl * 4)
     {
       switch (ppa_t[0])
       {
       case 0:
         strFightStyle = "气血型";
         break;
       case 1:
         strFightStyle = "精力型";
         break;
       case 2:
         strFightStyle = "攻击型";
         break;
       case 3:
         strFightStyle = "速度型";
       default:
         break;
       }
     }
     else
     {
       String[] t_name = { "血", "精", "攻", "速" };
       strFightStyle = t_name[ppa_t[0]] + t_name[ppa_t[1]] + "型";
     }
 
     return strFightStyle;
   }
 
   public static MAF_Player_Brief ConstructPlayerBrief(int roleid)
   {
     MAF_Player_Brief playerBrief = new MAF_Player_Brief();
 
     UserRole user = User.loadUserRole(roleid);
     if (user == null)
     {
       return null;
     }
 
     playerBrief.setAreaId(SanGuoUtil.getSubAreaId());
     playerBrief.setRoleId(user.getId());
     playerBrief.setName(user.getName());
     playerBrief.setLvl(user.getLvl() + "级");
     playerBrief.setHeader(user.getHeader());
     playerBrief.setPlayer_transform(User.getTransformTimes(user.getRoletype()));
     playerBrief.setType(RoleLogic.getRoleType(user.getRoletype()).getName());
     String strStyle = getFightStyle(user.getHp_p(), user.getMp_p(), user.getAp_p(), user.getSp_p(), user.getLvl());
     playerBrief.setFightStyle(strStyle);
 
     HorseBean horse = HorseLogic.getMyRideHorse(roleid);
     if (horse != null)
     {
       playerBrief.setHorseName(horse.getName());
       playerBrief.setHorseLvl(horse.getLvl() + "级");
       playerBrief.setHorse_transform(horse.getTransform());
     }
 
     ArrayList cortegList = CortegeLogic.getPlayerFightCortege(roleid);
     if ((cortegList != null) && (cortegList.size() > 0))
     {
       int iCnt = 0;
       for (CortegeBean cortege : cortegList)
       {
         MAF_Cortege_Brief cortegeBrief = new MAF_Cortege_Brief();
         cortegeBrief.setName(cortege.getName());
         cortegeBrief.setLvl(cortege.getLvl() + "级");
         cortegeBrief.setTransform(User.getTransformTimes(cortege.getRoletype()));
         strStyle = getFightStyle(cortege.getHp_p(), cortege.getMp_p(), cortege.getAp_p(), cortege.getSp_p(), 
           cortege.getLvl());
         cortegeBrief.setFightStyle(strStyle);
 
         playerBrief.setCorteg(iCnt, cortegeBrief);
         iCnt++;
       }
     }
 
     return playerBrief;
   }
 
   public static void updateMasterPlayerBrief(int role_id)
   {
     MAF_Player_Brief brief = ConstructPlayerBrief(role_id);
     if (brief == null)
     {
       System.out.println("MAF CLIENT DEBUG:MAF_Logic.updateMasterPlayerBrief:constructPlayerBrief failed.");
       return;
     }
 
     MAF_Player_Brief master_brief = getMasterPlayerBrief(SanGuoUtil.getSubAreaId(), role_id);
     if (master_brief == null)
     {
       MAF_DAO.intsertMasterPlayerBrief(brief);
       return;
     }
 
     MAF_DAO.updateMasterPlayerBrief(brief);
   }
 
   public static void updateMasterPlayerBriefList(List<MAF_Player> player_list)
   {
     List brief_list = new ArrayList();
 
     for (MAF_Player player : player_list)
     {
       MAF_Player_Brief brief = ConstructPlayerBrief(player.getId());
       brief_list.add(brief);
     }
 
     if (brief_list.size() <= 0)
     {
       return;
     }
 
     MAF_DAO.intsertMasterPlayerBriefList(brief_list);
     System.out.println("MAF CLIENT INFO:update master player brief list complete.");
   }
 
   public static MAF_Player_Brief getMasterPlayerBrief(int areaid, int roleid)
   {
     String key = "MAF_PlayerBrief|" + areaid + "|" + roleid;
     MAF_Player_Brief pbUser = (MAF_Player_Brief)FluctuantCache.getInstance().getCacheObject(key);
     if (pbUser == null)
     {
       pbUser = MAF_DAO.getMasterPlayerBrief(areaid, roleid);
     }
 
     FluctuantCache.getInstance().putCacheObject(key, pbUser);
     return pbUser;
   }
 
   public static ArrayList<MAF_FightResult> getMasterFightLog(int match_id, int gameTimes, int game_mode)
   {
     String key = "MAF_FightLog|" + match_id + "|" + gameTimes;
     ArrayList list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key);
     if (list == null)
     {
       list = MAF_DAO.getMasterFightLog(match_id, gameTimes, game_mode);
     }
 
     FluctuantCache.getInstance().putCacheObject(key, list);
     return list;
   }
 
   public static ArrayList<MAF_FightResult> getMasterPlayerFightLog(int areaid, int roleid, int match_id, int gameTimes, int game_mode)
   {
     ArrayList tmpList = getMasterFightLog(match_id, gameTimes, game_mode);
     if ((tmpList == null) || (tmpList.size() == 0))
     {
       return null;
     }
 
     ArrayList rtnList = new ArrayList();
     for (MAF_FightResult fr : tmpList)
     {
       if (((fr.getP1() == roleid) && (fr.getArea_id1() == areaid)) || ((fr.getP2() == roleid) && (fr.getArea_id2() == areaid)))
       {
         rtnList.add(fr);
       }
     }
 
     return rtnList;
   }
 
   public static void updateMasterPlayerAwarded(int match_id, int game_times, int game_mode, int role_id)
   {
     MAF_DAO.updateMasterAwarded(match_id, game_times, game_mode, SanGuoUtil.SUBAREA_ID, role_id);
   }
 
   public static boolean MAFRequest(SanguoRequest req, HttpServletResponse response, String sid)
     throws IOException
   {
     if ((1 == req.getAct_id()) || (req.getAct_id() == 3)) {
       Session ses = Session.getSessionBySid(sid);
       if (ses != null) {
         ses.removeAttribute("MAFRedirect");
       }
       return false;
     }
     if (isMAFEnter(sid, req)) {
       Session ses = Session.getSessionBySid(sid);
       Hashtable paras = new Hashtable();
       paras.put("sid", req.getSid());
       paras.put("sg_userid", String.valueOf(req.getSg_userid()));
       paras.put("act_id", String.valueOf(3));
       paras.put("p1", String.valueOf(SanGuoUtil.SUBAREA_ID));
       paras.put("p2", String.valueOf(ses.getRoleid()));
       paras.put("p3", String.valueOf(0));
       paras.put("p4", String.valueOf(0));
       paras.put("p5", String.valueOf(0));
       paras.put("reReq", "true");
       paras.put("subareaId", String.valueOf(SanGuoUtil.SUBAREA_ID));
       paras.put("sgcid", String.valueOf(req.getCid()));
 
       Hashtable headers = new Hashtable();
       headers.put("sid", req.getSid());
       headers.put("sg_userid", String.valueOf(req.getSg_userid()));
       headers.put("act_id", String.valueOf(3));
       headers.put("p1", String.valueOf(SanGuoUtil.SUBAREA_ID));
       headers.put("p2", String.valueOf(ses.getRoleid()));
       headers.put("p3", String.valueOf(0));
       headers.put("p4", String.valueOf(0));
       headers.put("p5", String.valueOf(0));
       headers.put("reReq", "true");
       headers.put("subareaId", String.valueOf(SanGuoUtil.SUBAREA_ID));
       headers.put("sgcid", String.valueOf(req.getCid()));
 
       byte[] mulResp = HttpUtils.URLGet(getMAFServerUrl(), paras, headers);
       if (mulResp != null)
       {
         if (isEnterSuccess(mulResp)) {
           ses.setAttribute("MAFRedirect", "");
         }
 
         if (response.getOutputStream() != null)
         {
           if (req.getIs_Cipher() == 1)
           {
             mulResp = Start_xiyou.REP_aes.cipher(mulResp);
           }
 
           for (int i = 0; i < mulResp.length; i++) {
             response.getOutputStream().write(mulResp[i]);
           }
         }
         else if ((response instanceof SocketResponse)) {
           ((SocketResponse)response).c = mulResp;
         }
       }
 
       return true;
     }if (isMAFRedirect(sid, req)) {
       Hashtable paras = new Hashtable();
       String ps1 = req.getP_str1();
       if (((ps1 != null ? 1 : 0) & (ps1.length() > 0 ? 1 : 0)) != 0) {
         ps1 = URLEncoder.encode(ps1, "GB2312");
         ps1 = new String(Base64.encodeBase64(ps1.getBytes()).getBytes(), "utf-8");
       }
       String ps2 = req.getP_str2();
       if (((ps2 != null ? 1 : 0) & (ps2.length() > 0 ? 1 : 0)) != 0) {
         ps2 = URLEncoder.encode(ps2, "GB2312");
         ps2 = new String(Base64.encodeBase64(ps2.getBytes()).getBytes(), "utf-8");
       }
       String ps3 = req.getP_str3();
       if (((ps3 != null ? 1 : 0) & (ps3.length() > 0 ? 1 : 0)) != 0) {
         ps3 = URLEncoder.encode(ps3, "GB23128");
         ps3 = new String(Base64.encodeBase64(ps3.getBytes()).getBytes(), "utf-8");
       }
 
       paras.put("ps1", ps1);
       paras.put("ps2", ps2);
       paras.put("ps3", ps3);
 
       paras.put("sg_userid", String.valueOf(req.getSg_userid()));
       paras.put("sid", req.getSid());
       paras.put("act_id", String.valueOf(req.getAct_id()));
       paras.put("p1", String.valueOf(req.getP1()));
       paras.put("p2", String.valueOf(req.getP2()));
       paras.put("p3", String.valueOf(req.getP3()));
       paras.put("p4", String.valueOf(req.getP4()));
       paras.put("p5", String.valueOf(req.getP5()));
       paras.put("reReq", "true");
       paras.put("subareaId", String.valueOf(SanGuoUtil.SUBAREA_ID));
       paras.put("sgcid", String.valueOf(req.getCid()));
 
       Hashtable headers = new Hashtable();
       headers.put("ps1", ps1);
       headers.put("ps2", ps2);
       headers.put("ps3", ps3);
       headers.put("sg_userid", String.valueOf(req.getSg_userid()));
       headers.put("sid", req.getSid());
       headers.put("act_id", String.valueOf(req.getAct_id()));
       headers.put("p1", String.valueOf(req.getP1()));
       headers.put("p2", String.valueOf(req.getP2()));
       headers.put("p3", String.valueOf(req.getP3()));
       headers.put("p4", String.valueOf(req.getP4()));
       headers.put("p5", String.valueOf(req.getP5()));
       headers.put("reReq", "true");
       headers.put("subareaId", String.valueOf(SanGuoUtil.SUBAREA_ID));
       headers.put("sgcid", String.valueOf(req.getCid()));
 
       byte[] mulResp = HttpUtils.URLGet(getMAFServerUrl(), paras, headers);
 
       if (mulResp != null)
       {
         if (response.getOutputStream() != null) {
           if (req.getIs_Cipher() == 1)
           {
             mulResp = Start_xiyou.REP_aes.cipher(mulResp);
           }
 
           for (int i = 0; i < mulResp.length; i++) {
             response.getOutputStream().write(mulResp[i]);
           }
         }
         else if ((response instanceof SocketResponse)) {
           ((SocketResponse)response).c = mulResp;
         }
       }
 
       return true;
     }
     return false;
   }
 
   public static boolean MAFRequest_SXH_Android(SanguoRequest req, HttpServletResponse response, String sid) throws IOException
   {
     if ((1 == req.getAct_id()) || (req.getAct_id() == 3)) {
       Session ses = Session.getSessionBySid(sid);
       if (ses != null) {
         ses.removeAttribute("MAFRedirect");
       }
       return false;
     }
     if (isMAFEnter_SXH_Android(sid, req.getAct_id(), req.getP1())) {
       Session ses = Session.getSessionBySid(sid);
       Hashtable paras = new Hashtable();
       paras.put("sid", req.getSid());
       paras.put("sg_userid", String.valueOf(req.getSg_userid()));
       paras.put("act_id", String.valueOf(3));
       paras.put("p1", String.valueOf(SanGuoUtil.SUBAREA_ID));
       paras.put("p2", String.valueOf(ses.getRoleid()));
       paras.put("p3", String.valueOf(0));
       paras.put("p4", String.valueOf(0));
       paras.put("p5", String.valueOf(0));
       paras.put("reReq", "true");
       paras.put("subareaId", String.valueOf(SanGuoUtil.SUBAREA_ID));
       paras.put("is_sxh_android", "1");
       paras.put("cln_type", String.valueOf(req.getCln_type()));
 
       Hashtable headers = new Hashtable();
       headers.put("sid", req.getSid());
       headers.put("sg_userid", String.valueOf(req.getSg_userid()));
       headers.put("act_id", String.valueOf(3));
       headers.put("p1", String.valueOf(SanGuoUtil.SUBAREA_ID));
       headers.put("p2", String.valueOf(ses.getRoleid()));
       headers.put("p3", String.valueOf(0));
       headers.put("p4", String.valueOf(0));
       headers.put("p5", String.valueOf(0));
       headers.put("reReq", "true");
       headers.put("subareaId", String.valueOf(SanGuoUtil.SUBAREA_ID));
       headers.put("is_sxh_android", "1");
       headers.put("cln_type", String.valueOf(req.getCln_type()));
 
       byte[] mulResp = HttpUtils.URLGet(getMAFServerUrl(), paras, headers);
       if (mulResp != null) {
         if (isEnterSuccess(mulResp)) {
           ses.setAttribute("MAFRedirect", "");
         }
         for (int i = 0; i < mulResp.length; i++) {
           response.getOutputStream().write(mulResp[i]);
         }
       }
       return true;
     }if (isMAFRedirect_SXH_Android(sid)) {
       Hashtable paras = new Hashtable();
       String ps1 = req.getP_str1();
       if (((ps1 != null ? 1 : 0) & (ps1.length() > 0 ? 1 : 0)) != 0) {
         ps1 = URLEncoder.encode(ps1, "GB2312");
         ps1 = new String(Base64.encodeBase64(ps1.getBytes()).getBytes(), "utf-8");
       }
       String ps2 = req.getP_str2();
       if (((ps2 != null ? 1 : 0) & (ps2.length() > 0 ? 1 : 0)) != 0) {
         ps2 = URLEncoder.encode(ps2, "GB2312");
         ps2 = new String(Base64.encodeBase64(ps2.getBytes()).getBytes(), "utf-8");
       }
       String ps3 = req.getP_str3();
       if (((ps3 != null ? 1 : 0) & (ps3.length() > 0 ? 1 : 0)) != 0) {
         ps3 = URLEncoder.encode(ps3, "GB23128");
         ps3 = new String(Base64.encodeBase64(ps3.getBytes()).getBytes(), "utf-8");
       }
 
       paras.put("ps1", ps1);
       paras.put("ps2", ps2);
       paras.put("ps3", ps3);
 
       paras.put("sg_userid", String.valueOf(req.getSg_userid()));
       paras.put("sid", req.getSid());
       paras.put("act_id", String.valueOf(req.getAct_id()));
       paras.put("p1", String.valueOf(req.getP1()));
       paras.put("p2", String.valueOf(req.getP2()));
       paras.put("p3", String.valueOf(req.getP3()));
       paras.put("p4", String.valueOf(req.getP4()));
       paras.put("p5", String.valueOf(req.getP5()));
       paras.put("reReq", "true");
       paras.put("subareaId", String.valueOf(SanGuoUtil.SUBAREA_ID));
       paras.put("is_sxh_android", "1");
       paras.put("cln_type", String.valueOf(req.getCln_type()));
 
       Hashtable headers = new Hashtable();
       headers.put("ps1", ps1);
       headers.put("ps2", ps2);
       headers.put("ps3", ps3);
       headers.put("sg_userid", String.valueOf(req.getSg_userid()));
       headers.put("sid", req.getSid());
       headers.put("act_id", String.valueOf(req.getAct_id()));
       headers.put("p1", String.valueOf(req.getP1()));
       headers.put("p2", String.valueOf(req.getP2()));
       headers.put("p3", String.valueOf(req.getP3()));
       headers.put("p4", String.valueOf(req.getP4()));
       headers.put("p5", String.valueOf(req.getP5()));
       headers.put("reReq", "true");
       headers.put("subareaId", String.valueOf(SanGuoUtil.SUBAREA_ID));
       headers.put("is_sxh_android", "1");
       headers.put("cln_type", String.valueOf(req.getCln_type()));
 
       byte[] mulResp = HttpUtils.URLGet(getMAFServerUrl(), paras, headers);
       if (mulResp != null)
       {
         if (req.getIs_Cipher() == 1)
         {
           mulResp = Start_xiyou.REP_aes.cipher(mulResp);
         }
 
         for (int i = 0; i < mulResp.length; i++) {
           response.getOutputStream().write(mulResp[i]);
         }
       }
       return true;
     }
     return false;
   }
 
   public static String getMAFServerUrl()
   {
     if (url == null) {
       MatchSchedule schedule = getArenaSchedule(1);
       if (schedule != null) {
         url = schedule.getServerurl();
       }
     }
     return url;
   }
 
   public static boolean isMAFRedirect(String sid, SanguoRequest req) {
     Session ses = Session.getSessionBySid(sid);
     if ((!SanGuoUtil.APP_NAME.equals("SXH")) && (ses != null) && (ses.getAttribute("MAFRedirect") != null)) {
       if ((req.getUser_ip() != null) && (!req.getUser_ip().equals("null"))) {
         if (ses.getIp() != null) {
           if (!ses.getIp().equals(req.getUser_ip()))
             ses.setIp(req.getUser_ip());
         }
         else {
           ses.setIp(req.getUser_ip());
         }
       }
       return true;
     }
     return false;
   }
 
   public static boolean isMAFEnter(String sid, SanguoRequest req) {
     Session ses = Session.getSessionBySid(sid);
     int act_id = req.getAct_id();
     int p1 = req.getP1();
     if ((!SanGuoUtil.APP_NAME.equals("SXH")) && (
       ((act_id == 4440) && (p1 == 1)) || (
       (act_id == 4460) && (p1 == 1) && 
       (ses != null)))) {
       if ((req.getUser_ip() != null) && (!req.getUser_ip().equals("null"))) {
         if (ses.getIp() != null) {
           if (!ses.getIp().equals(req.getUser_ip()))
             ses.setIp(req.getUser_ip());
         }
         else {
           ses.setIp(req.getUser_ip());
         }
       }
       return true;
     }
     return false;
   }
 
   public static boolean isMAFRedirect_SXH_Android(String sid) {
     Session ses = Session.getSessionBySid(sid);
     if ((ses != null) && (ses.getAttribute("MAFRedirect") != null)) {
       return true;
     }
     return false;
   }
 
   public static boolean isMAFEnter_SXH_Android(String sid, int act_id, int p1) {
     Session ses = Session.getSessionBySid(sid);
     if (((act_id == 4440) && (p1 == 1)) || (
       (act_id == 4460) && (p1 == 1) && 
       (ses != null))) {
       return true;
     }
     return false;
   }
 
   public static boolean isEnterSuccess(byte[] data)
   {
     int r_act_id = 0;
     int act_len = 0;
     byte[] pSanguo = (byte[])null;
     try {
       int pos = 0;
       int count = 0;
       do
       {
         count++;
         r_act_id = unpack_H(data, pos);
         pos += 2;
         if (r_act_id != 0) {
           act_len = unpack_i(data, pos);
           pos += 4;
           if (act_len > data.length - pos) {
             return false;
           }
           pSanguo = new byte[act_len];
           System.arraycopy(data, pos, pSanguo, 0, act_len);
           pos += act_len;
           switch (r_act_id)
           {
           case 200:
             return true;
           }
         }
         if (
           data.length - pos <= 2) break;  } while (count < 50);
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     return false;
   }
 
   public static int unpack_H(byte[] data, int pos)
   {
     int temp;
     int temp;
     if (data[pos] < 0)
       temp = (256 + data[pos]) * 256;
     else {
       temp = data[pos] * 256;
     }
     pos++;
     if (data[pos] < 0)
       temp = 256 + data[pos] + temp;
     else {
       temp = data[pos] + temp;
     }
     return temp;
   }
 
   static int unpack_i(byte[] data, int pos)
   {
     int temp;
     int temp;
     if (data[pos] < 0)
       temp = (256 + data[pos]) * 256 * 256 * 256;
     else {
       temp = data[pos] * 256 * 256 * 256;
     }
     pos++;
 
     if (data[pos] < 0)
       temp = (256 + data[pos]) * 256 * 256 + temp;
     else {
       temp = data[pos] * 256 * 256 + temp;
     }
     pos++;
 
     if (data[pos] < 0)
       temp = (256 + data[pos]) * 256 + temp;
     else {
       temp = data[pos] * 256 + temp;
     }
     pos++;
     if (data[pos] < 0)
       temp = 256 + data[pos] + temp;
     else {
       temp = data[pos] + temp;
     }
     return temp;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.MAF_Logic
 * JD-Core Version:    0.6.2
 */