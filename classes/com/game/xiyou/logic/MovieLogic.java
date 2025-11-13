 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.BoutLogs;
 import com.game.xiyou.bean.FightBoutLog;
 import com.game.xiyou.bean.FightBoutPlayerInfo;
 import com.game.xiyou.bean.FightPlayerPK;
 import com.game.xiyou.bean.FightVideoTapeBean;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.FightDAO;
 import com.game.xiyou.db.FightVideoTapeDAO;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.FightRoleInfo;
 import com.game.xiyou.sky_module.RequestFightVideotape;
 import com.game.xiyou.sky_module.RequestMovie;
 import com.game.xiyou.sky_module.RequestProcess;
 import com.game.xiyou.sky_module.SanguoRequest;
 import com.game.xiyou.sky_module.SanguoResponse;
 import com.game.xiyou.sky_module.pack.FightChaneRole_Pack;
 import com.game.xiyou.sky_module.pack.FightHorse_Pack;
 import com.game.xiyou.sky_module.pack.FightInitInfo_Pack;
 import com.game.xiyou.sky_module.pack.FightReplayState_Pack;
 import com.game.xiyou.sky_module.pack.FightRoundInfo_Pack;
 import com.game.xiyou.sky_module.pack.User_Buf_Pack;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 import java.util.Collections;
 import java.util.Comparator;
 import java.util.HashMap;
 
 public class MovieLogic
 {
   public static final int ColNum20 = 20;
   public static final int ColNum30 = 30;
 
   public static void send_init_fight_info(SanguoRequest req, SanguoResponse rps, Session ses, int fightid)
   {
     try
     {
       String name = "";
       FightInitInfo_Pack fiiP = new FightInitInfo_Pack();
       ArrayList list = selectPlayerPK(fightid);
       for (int i = 0; i < list.size(); i++) {
         FightPlayerPK fight = new FightPlayerPK();
         fight = (FightPlayerPK)list.get(i);
 
         int fight_mode = fight.getFight_mode();
 
         fiiP.setSite_type(fight.getSite_type());
         fiiP.setFight_mode(fight_mode);
         FightRoleInfo frUserInfo = new FightRoleInfo();
         if (fight.getIndex_id() == 0) {
           fiiP.setEnemyName(fight.getName());
         }
         if (fight.getIndex_id() == 4) {
           name = fight.getName();
         }
         fiiP.setOwnSideName(name);
         frUserInfo.setId(fight.getId());
         frUserInfo.setRoletype(fight.getRoletype());
 
         frUserInfo.setName(fight.getName());
         frUserInfo.setMaxHp(fight.getMaxhp());
         frUserInfo.setMaxMp(fight.getMaxmp());
         frUserInfo.setHp(fight.getHp());
         frUserInfo.setMp(fight.getMp());
         frUserInfo.setSex(fight.getSex());
         frUserInfo.setRole_id(fight.getId());
         frUserInfo.setObj_type(fight.getObj_type());
 
         frUserInfo.setWood(fight.getWood());
         frUserInfo.setHeader(fight.getHeader());
         if (fight.getHasupdate() == 1) {
           frUserInfo.setHasupdate(1);
         }
         frUserInfo.setModeid(fight.getModeid());
         frUserInfo.setArm_id(fight.getArm_id());
         frUserInfo.setLvl(fight.getLvl());
 
         frUserInfo.setIndexID(fight.getIndex_id());
 
         frUserInfo.setState(fight.getState());
 
         frUserInfo.setSkill_1(fight.getSkill_1());
 
         frUserInfo.setSkill_2(fight.getSkill_2());
 
         frUserInfo.setSkill_3(fight.getSkill_3());
 
         frUserInfo.setSkill_4(fight.getSkill_4());
 
         frUserInfo.setSpeedStr(fight.getSp_str());
         frUserInfo.setSpeed(Integer.valueOf(fight.getSp_str()).intValue());
         fiiP.fRInfos.add(frUserInfo);
 
         if (fight.getNeed_ch_ID() == 0)
         {
           fiiP.need_ch_ID = true;
         }
         if (ses.getAttribute("fightid") != null) {
           ses.removeAttribute("fightid");
         }
         ses.setAttribute("fightid", Integer.valueOf(fightid));
       }
 
       int islook = 1;
       FightReplayState_Pack frsp = new FightReplayState_Pack();
       for (int i = 0; i < list.size(); i++) {
         FightPlayerPK fight = new FightPlayerPK();
         fight = (FightPlayerPK)list.get(i);
 
         FightRoleInfo frUserInfo = new FightRoleInfo();
         frUserInfo.setIndexID(fight.getIndex_id());
         frUserInfo.setSp(fight.getSp());
         if (fight.getNeed_ch_ID() == 0)
         {
           frsp.need_ch_ID = true;
         }
         frsp.listsp.add(frUserInfo);
       }
       frsp.setReplay_state(1);
       int bout_count = FightDAO.selectMaxBout(fightid);
       frsp.setBout_count(bout_count);
       frsp.setBout_index(1);
       frsp.setFightid(fightid);
       ses.setAttribute("islook", Integer.valueOf(islook));
       sendUser(req, rps, ses, name);
       rps.bufHT.put(Integer.valueOf(500), fiiP);
       rps.bufHT.put(Integer.valueOf(530), frsp);
 
       int horse1 = 0;
       int horse2 = 0;
       for (int i = 0; i < list.size(); i++) {
         FightPlayerPK playerAtt = (FightPlayerPK)list.get(i);
         if (playerAtt.getIndex_id() == 4) {
           horse1 = playerAtt.getHorse();
         }
         else if (playerAtt.getIndex_id() == 0) {
           horse2 = playerAtt.getHorse();
         }
       }
 
       if (horse1 + horse2 > 0)
       {
         FightHorse_Pack fhorse_pack = new FightHorse_Pack();
         fhorse_pack.setHorse_1(horse1);
         fhorse_pack.setHorse_2(horse2);
 
         rps.bufHT.put(Integer.valueOf(502), fhorse_pack);
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
     }
   }
 
   public static int sendUser(SanguoRequest req, SanguoResponse rps, Session ses, String name)
   {
     try
     {
       if (ses != null)
       {
         User_Buf_Pack userInfoBean = new User_Buf_Pack();
         userInfoBean.setId(ses.getRoleid());
         userInfoBean.setRoletype(User.getRoleType(req.getSid()));
         userInfoBean.setSex(User.getSex(req.getSid()));
         userInfoBean.setName(name);
         userInfoBean.setSilver(TempLogic.getUserMoneyForSite(ses.getRoleid()));
         userInfoBean.setGold(TempLogic.getUserGoldForSite(ses.getRoleid()));
 
         if (User.getLvl(req.getSid()) == User.getPlayerLvlLimit(ses.getRoleid(), User.getRoleType(req.getSid())))
         {
           userInfoBean.setExp(0);
         }
         else
         {
           userInfoBean.setExp(SanGuoLogic.getNextLvlNeedExpCount(User.getLvl(req.getSid())) - User.getExp(req.getSid()));
         }
 
         userInfoBean.setLvl(User.getLvl(req.getSid()));
         userInfoBean.setHp(User.getHp(req.getSid()));
         userInfoBean.setMp(User.getMp(req.getSid()));
         userInfoBean.setMax_hp(User.getMaxHp(req.getSid()));
         userInfoBean.setMax_mp(User.getMaxMp(req.getSid()));
 
         rps.bufHT.put(Integer.valueOf(300), userInfoBean);
       }
       else
       {
         return -1;
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
 
     return 1;
   }
 
   public static void send_video_fast_or_speed(SanguoRequest req, SanguoResponse rps, Session ses, SiteBean site)
   {
     int fightid = req.getP2();
     int maxbout = FightDAO.selectMaxBout(fightid);
     int button = req.getP1();
     boolean flag = false;
     int bout = 0;
     ArrayList list = new ArrayList();
     if (button > maxbout) {
       button = maxbout;
       bout = maxbout;
     } else {
       if (button < 1) {
         button = 1;
       }
       bout = button;
     }
     if (bout == 1) {
       send_movie_fight_changRole_bout1(req, rps, ses, site, fightid);
 
       req.setP1(fightid);
       req.setP2(bout);
       send_fight_Round_Act(req, rps, ses, site);
     } else {
       list = selectFightcount(req, rps, ses, site, fightid, bout - 1);
       send_movie_fight_changRole(req, rps, ses, site, fightid, bout - 1, list);
 
       req.setP1(fightid);
       req.setP2(bout);
       send_fight_Round_Act(req, rps, ses, site);
     }
   }
 
   public static ArrayList<FightBoutPlayerInfo> selectFightcount(SanguoRequest req, SanguoResponse rps, Session ses, SiteBean site, int fightid, int bout)
   {
     ArrayList list = new ArrayList();
     ArrayList list2 = new ArrayList();
     ArrayList newlist = new ArrayList();
     ArrayList flist = new ArrayList();
     FightBoutPlayerInfo bean = null;
 
     list = FightDAO.selectFightCount(fightid);
     list2 = FightDAO.selectChangeBoutCount(fightid, bout);
 
     int[] aa = new int[2];
     int[] bb = new int[2];
 
     if (list.size() != list2.size()) {
       for (int i = 0; i < list.size(); i++) {
         int state = 0;
         aa = new int[2];
         aa = (int[])list.get(i);
         for (int k = 0; k < list2.size(); k++) {
           bb = new int[2];
           bb = (int[])list2.get(k);
           if (aa[1] == bb[1]) {
             state = 1;
             break;
           }
         }
         if (state == 0) {
           newlist.add(Integer.valueOf(aa[1]));
         }
       }
 
     }
 
     for (int i = 0; i < newlist.size(); i++) {
       int index_id = ((Integer)newlist.get(i)).intValue();
       bean = selectLostFJ(fightid, bout, index_id);
       bean.setState(0);
       bean.setHp(0);
       flist.add(bean);
     }
 
     return flist;
   }
 
   public static void selectLostFJ(SanguoRequest req, SanguoResponse rps, Session ses, SiteBean site, int fightid)
   {
     String name = "";
     FightChaneRole_Pack fiiP = new FightChaneRole_Pack();
     ArrayList list = selectPlayerPK(fightid);
     for (int i = 0; i < list.size(); i++) {
       FightPlayerPK fight = new FightPlayerPK();
       fight = (FightPlayerPK)list.get(i);
 
       int fight_mode = fight.getFight_mode();
 
       FightRoleInfo frUserInfo = new FightRoleInfo();
 
       frUserInfo.setId(fight.getId());
       frUserInfo.setRoletype(fight.getRoletype());
 
       frUserInfo.setName(fight.getName());
       frUserInfo.setMaxHp(fight.getMaxhp());
       frUserInfo.setMaxMp(fight.getMaxmp());
       frUserInfo.setHp(fight.getHp());
       frUserInfo.setMp(fight.getMp());
       frUserInfo.setSex(fight.getSex());
 
       frUserInfo.setRole_id(fight.getId());
       frUserInfo.setObj_type(fight.getObj_type());
 
       frUserInfo.setIndexID(fight.getIndex_id());
 
       frUserInfo.setState(fight.getState());
 
       if (fight.getImg_h() == null)
         frUserInfo.setImg_h("");
       else {
         frUserInfo.setImg_h(fight.getImg_h());
       }
       if (fight.getImg_b() == null)
         frUserInfo.setImg_b("");
       else {
         frUserInfo.setImg_b(fight.getImg_b());
       }
       if (fight.getImg_f() == null)
         frUserInfo.setImg_f("");
       else {
         frUserInfo.setImg_f(fight.getImg_f());
       }
       frUserInfo.setSkill_1(fight.getSkill_1());
 
       frUserInfo.setSkill_2(fight.getSkill_2());
 
       frUserInfo.setSkill_3(fight.getSkill_3());
 
       frUserInfo.setSkill_4(fight.getSkill_4());
       frUserInfo.setSpeedStr(fight.getSp_str());
       frUserInfo.setSpeed(Integer.valueOf(fight.getSp_str()).intValue());
       frUserInfo.setWood(fight.getWood());
       frUserInfo.setHeader(fight.getHeader());
       if (fight.getHasupdate() == 1) {
         frUserInfo.setHasupdate(1);
       }
       frUserInfo.setModeid(fight.getModeid());
       frUserInfo.setArm_id(fight.getArm_id());
       frUserInfo.setLvl(fight.getLvl());
 
       fiiP.fRInfos.add(frUserInfo);
     }
 
     rps.bufHT.put(Integer.valueOf(520), fiiP);
   }
 
   public static void send_movie_fight_changRole_bout1(SanguoRequest req, SanguoResponse rps, Session ses, SiteBean site, int fightid)
   {
     String name = "";
     FightChaneRole_Pack fiiP = new FightChaneRole_Pack();
     ArrayList list = selectPlayerPK(fightid);
     for (int i = 0; i < list.size(); i++) {
       FightPlayerPK fight = new FightPlayerPK();
       fight = (FightPlayerPK)list.get(i);
 
       int fight_mode = fight.getFight_mode();
 
       FightRoleInfo frUserInfo = new FightRoleInfo();
 
       frUserInfo.setId(fight.getId());
       frUserInfo.setRoletype(fight.getRoletype());
 
       frUserInfo.setName(fight.getName());
       frUserInfo.setMaxHp(fight.getMaxhp());
       frUserInfo.setMaxMp(fight.getMaxmp());
       frUserInfo.setHp(fight.getHp());
       frUserInfo.setMp(fight.getMp());
       frUserInfo.setSex(fight.getSex());
 
       frUserInfo.setRole_id(fight.getId());
       frUserInfo.setObj_type(fight.getObj_type());
 
       frUserInfo.setIndexID(fight.getIndex_id());
 
       frUserInfo.setState(fight.getState());
 
       frUserInfo.setSkill_1(fight.getSkill_1());
 
       frUserInfo.setSkill_2(fight.getSkill_2());
 
       frUserInfo.setSkill_3(fight.getSkill_3());
 
       frUserInfo.setSkill_4(fight.getSkill_4());
       frUserInfo.setSpeedStr(fight.getSp_str());
       frUserInfo.setSpeed(Integer.valueOf(fight.getSp_str()).intValue());
       frUserInfo.setWood(fight.getWood());
       frUserInfo.setHeader(fight.getHeader());
       if (fight.getHasupdate() == 1) {
         frUserInfo.setHasupdate(1);
       }
       frUserInfo.setModeid(fight.getModeid());
       frUserInfo.setArm_id(fight.getArm_id());
       frUserInfo.setLvl(fight.getLvl());
 
       fiiP.fRInfos.add(frUserInfo);
     }
 
     rps.bufHT.put(Integer.valueOf(520), fiiP);
   }
 
   public static void send_fight_Round_Act(SanguoRequest req, SanguoResponse rps, Session ses, SiteBean site)
   {
     int bout = 0;
     int fightid = req.getP1();
     bout = req.getP2();
     boolean need_chID = false;
     int maxbout = FightDAO.selectMaxBout(fightid);
     if (ses.getAttribute("nextbout") != null) {
       bout = ((Integer)ses.getAttribute("nextbout")).intValue();
     }
 
     ArrayList boutlist = new ArrayList();
     ArrayList list = new ArrayList();
     ArrayList list_base = new ArrayList();
     ArrayList newlist = new ArrayList();
     try
     {
       for (int i = 0; (i < bout) && (i <= maxbout); i++) {
         boutlist = selectFightBoutInfo(fightid, bout);
         if (boutlist.size() != 0) break;
         bout++;
       }
 
       list = selectFightBoutPlayerInfo(fightid, bout);
       if (bout == 1)
         list_base = selectFightrec_player_info(fightid);
       else
         list_base = selectFightBoutPlayerInfo(fightid, bout - 1);
     }
     catch (Exception localException1) {
     }
     ses.removeAttribute("nextbout");
     if ((list.size() == 0) && (list_base.size() != 0)) {
       ses.setAttribute("nextbout", Integer.valueOf(bout + 1));
       req.setP1(fightid);
       send_fight_Round_Act(req, rps, ses, site);
       return;
     }
 
     FightRoundInfo_Pack pack = new FightRoundInfo_Pack();
     if (list.size() >= 1) {
       if (boutlist.size() >= 1) {
         ArrayList bl = new ArrayList();
         for (int j = 0; j < boutlist.size(); j++) {
           FightBoutLog log = new FightBoutLog();
           log = (FightBoutLog)boutlist.get(j);
           BoutLogs logs = new BoutLogs(null, log.getType());
 
           String[] str = log.getChangatt().split(",");
           int length = 0;
           int size = 3;
           if ((log.getAct_type() == 2) || (log.getAct_type() == 102) || (log.getAct_type() == 20)) {
             length = str.length / 4;
             size = 4;
           } else {
             length = str.length / 3;
           }
           ArrayList aalist = new ArrayList();
           for (int k = 0; k < length; k++) {
             int[] aa = new int[size];
             for (int i = 0; i < size; i++) {
               aa[i] = Integer.parseInt(str[(k * size + i)]);
             }
             aalist.add(aa);
           }
 
           logs.setAct_att(log.getAct_att());
           logs.setAct_att_name(log.getAct_att_name());
           logs.setAct_type(log.getAct_type());
           logs.setAttId(log.getAtt_id());
           logs.setAttIndexID(log.getAtt_indexid());
           logs.setAttMasterId(log.getAtt_masterid());
           logs.setAttObjectType(log.getAtt_obj());
           logs.setAttName(log.getAtt_name());
           logs.setAttMasterName(log.getAtt_mastername());
           logs.setRecId(log.getRec_id());
           logs.setRecIndexID(log.getRec_indexid());
           logs.setRecMasterId(log.getRec_masterid());
           logs.setRecMasterName(log.getRec_mastername());
           logs.setRecName(log.getRec_name());
           logs.setRecObjectType(log.getRec_obj());
           logs.setType(log.getType());
           logs.setRoleAttChang(aalist);
           bl.add(logs);
         }
 
         pack.setList(bl);
       }
 
       boolean haschange = false;
 
       if ((list != null) && (list_base != null) && (bout > 0) && 
         (list_base.size() > 0)) {
         for (int i = 0; i < list.size(); i++) {
           int change = 0;
           for (int j = 0; j < list_base.size(); j++)
           {
             if ((((FightBoutPlayerInfo)list.get(i)).getId() == ((FightBoutPlayerInfo)list_base.get(j)).getId()) && 
               (((FightBoutPlayerInfo)list.get(i)).getModeid() == ((FightBoutPlayerInfo)list_base.get(j)).getModeid())) {
               newlist.add((FightBoutPlayerInfo)list_base.get(j));
               change = 1;
               break;
             }
           }
           if (change == 0) {
             haschange = true;
             newlist.add((FightBoutPlayerInfo)list.get(i));
           }
         }
         if (haschange) {
           Comparator comp = new Mycomparator();
           Collections.sort(newlist, comp);
           for (int i = 0; i < newlist.size(); i++) {
             FightBoutPlayerInfo p = (FightBoutPlayerInfo)newlist.get(i);
             p.setSp_str(String.valueOf(i + 1));
           }
 
         }
 
       }
 
       ArrayList fRInfos = new ArrayList();
 
       for (int i = 0; i < list.size(); i++) {
         FightBoutPlayerInfo info = new FightBoutPlayerInfo();
 
         FightRoleInfo frUserInfo = new FightRoleInfo();
         info = (FightBoutPlayerInfo)list.get(i);
 
         frUserInfo.setId(info.getId());
         frUserInfo.setRoletype(info.getRole_type());
 
         frUserInfo.setName(info.getName());
         frUserInfo.setMaxHp(info.getMaxhp());
         frUserInfo.setMaxMp(info.getMaxmp());
         frUserInfo.setHp(info.getHp());
         frUserInfo.setMp(info.getMp());
         frUserInfo.setSex(info.getSex());
         frUserInfo.setRole_id(info.getId());
         frUserInfo.setObj_type(info.getObj_type());
 
         frUserInfo.setIndexID(info.getIndex_id());
 
         frUserInfo.setState(info.getState());
 
         frUserInfo.setSkill_1(info.getSkill_1());
 
         frUserInfo.setSkill_2(info.getSkill_2());
 
         frUserInfo.setSkill_3(info.getSkill_3());
 
         frUserInfo.setSkill_4(info.getSkill_4());
         fRInfos.add(frUserInfo);
       }
       pack.fRInfos = fRInfos;
       FightReplayState_Pack frpack = new FightReplayState_Pack();
       frpack.setReplay_state(1);
       frpack.setBout_index(bout);
       frpack.setFightid(fightid);
       frpack.setBout_count(maxbout);
       if ((req.getCln_ver() != null) && (Integer.valueOf(req.getCln_ver()).intValue() >= 210)) {
         pack.up_state = true;
       }
       if (haschange)
       {
         for (int i = 0; i < newlist.size(); i++) {
           FightRoleInfo frUserInfo = new FightRoleInfo();
           frUserInfo.setIndexID(((FightBoutPlayerInfo)newlist.get(i)).getIndex_id());
           frUserInfo.setSp(((FightBoutPlayerInfo)newlist.get(i)).getSp());
           frpack.need_ch_ID = false;
           frpack.listsp.add(frUserInfo);
         }
 
         send_movie_fight_changRole(req, rps, ses, newlist);
       }
       rps.bufHT.put(Integer.valueOf(530), frpack);
 
       rps.bufHT.put(Integer.valueOf(510), pack);
     }
     else
     {
       RequestProcess.sendUserInfo(req, rps, ses);
 
       int reback = 0;
       try {
         reback = ((Integer)ses.getAttribute("reback")).intValue();
       } catch (Exception e) {
         reback = 0;
       }
       if (reback == 11111) {
         int role_id = ((Integer)ses.getAttribute("reroleid")).intValue();
         int site_type = ((Integer)ses.getAttribute("site_type")).intValue();
         int fight_index_id = ((Integer)ses.getAttribute("MOV_FIT_IND_ID")).intValue();
         req.setP1(role_id);
         req.setP2(site_type);
         req.setP3(fight_index_id);
         RequestMovie.send_movie_index(req, rps, ses);
       }
       else if (reback == 4650)
       {
         int button = ((Integer)ses.getAttribute("replay_parm2")).intValue();
         req.setP1(button);
         RequestFightVideotape.send_FightVideotape_User(req, rps, ses);
       } else if (reback == 4652)
       {
         int button = ((Integer)ses.getAttribute("replay_parm2")).intValue();
         int roleid = ((Integer)ses.getAttribute("replay_parm3")).intValue();
         req.setP1(button);
         req.setP2(roleid);
         RequestFightVideotape.send_FightVideotape_playerinfo(req, rps, ses);
       } else {
         RequestFightVideotape.send_FightVideotape_User(req, rps, ses);
       }
     }
   }
 
   public static void send_movie_fight_changRole(SanguoRequest req, SanguoResponse rps, Session ses, ArrayList<FightBoutPlayerInfo> flist)
   {
     FightChaneRole_Pack pack = new FightChaneRole_Pack();
     ArrayList fRInfos = new ArrayList();
 
     for (int i = 0; i < flist.size(); i++) {
       FightBoutPlayerInfo info = new FightBoutPlayerInfo();
 
       FightRoleInfo frUserInfo = new FightRoleInfo();
       info = (FightBoutPlayerInfo)flist.get(i);
 
       frUserInfo.setId(info.getId());
       frUserInfo.setRoletype(info.getRole_type());
 
       frUserInfo.setName(info.getName());
       frUserInfo.setMaxHp(info.getMaxhp());
       frUserInfo.setMaxMp(info.getMaxmp());
       frUserInfo.setHp(info.getHp());
       frUserInfo.setMp(info.getMp());
       frUserInfo.setSex(info.getSex());
       frUserInfo.setRole_id(info.getId());
       frUserInfo.setObj_type(info.getObj_type());
 
       frUserInfo.setIndexID(info.getIndex_id());
 
       frUserInfo.setState(info.getState());
 
       frUserInfo.setWood(info.getWood());
       frUserInfo.setHeader(info.getHeader());
       if (info.getHasupdate() == 1) {
         frUserInfo.setHasupdate(1);
       }
       frUserInfo.setModeid(info.getModeid());
       frUserInfo.setArm_id(info.getArm_id());
       frUserInfo.setLvl(info.getLvl());
 
       frUserInfo.setSkill_1(info.getSkill_1());
 
       frUserInfo.setSkill_2(info.getSkill_2());
 
       frUserInfo.setSkill_3(info.getSkill_3());
 
       frUserInfo.setSkill_4(info.getSkill_4());
 
       frUserInfo.setSpeedStr(info.getSp_str());
       frUserInfo.setSpeed(Integer.valueOf(info.getSp_str()).intValue());
       fRInfos.add(frUserInfo);
     }
     pack.fRInfos = fRInfos;
     rps.bufHT.put(Integer.valueOf(520), pack);
   }
 
   public static void send_movie_fight_changRole(SanguoRequest req, SanguoResponse rps, Session ses, SiteBean site, int fightid, int bout, ArrayList<FightBoutPlayerInfo> flist) {
     ArrayList list = new ArrayList();
     try {
       list = selectFightBoutPlayerInfo(fightid, bout);
     }
     catch (Exception localException) {
     }
     ArrayList newlist = new ArrayList();
     if (list.size() > 0) {
       for (int i = 0; i < list.size(); i++) {
         FightBoutPlayerInfo fpi = new FightBoutPlayerInfo();
         fpi = (FightBoutPlayerInfo)list.get(i);
         newlist.add(fpi);
       }
       for (int i = 0; i < flist.size(); i++) {
         FightBoutPlayerInfo fpi = new FightBoutPlayerInfo();
         fpi = (FightBoutPlayerInfo)flist.get(i);
         newlist.add(fpi);
       }
     } else {
       for (int i = 0; i < list.size(); i++) {
         FightBoutPlayerInfo fpi = new FightBoutPlayerInfo();
         fpi = (FightBoutPlayerInfo)list.get(i);
         newlist.add(fpi);
       }
 
     }
 
     FightChaneRole_Pack pack = new FightChaneRole_Pack();
     ArrayList fRInfos = new ArrayList();
 
     for (int i = 0; i < newlist.size(); i++) {
       FightBoutPlayerInfo info = new FightBoutPlayerInfo();
 
       FightRoleInfo frUserInfo = new FightRoleInfo();
       info = (FightBoutPlayerInfo)newlist.get(i);
 
       frUserInfo.setId(info.getId());
       frUserInfo.setRoletype(info.getRole_type());
 
       frUserInfo.setName(info.getName());
       frUserInfo.setMaxHp(info.getMaxhp());
       frUserInfo.setMaxMp(info.getMaxmp());
       frUserInfo.setHp(info.getHp());
       frUserInfo.setMp(info.getMp());
       frUserInfo.setSex(info.getSex());
       frUserInfo.setRole_id(info.getId());
       frUserInfo.setObj_type(info.getObj_type());
 
       frUserInfo.setIndexID(info.getIndex_id());
 
       frUserInfo.setState(info.getState());
 
       frUserInfo.setWood(info.getWood());
       frUserInfo.setHeader(info.getHeader());
       if (info.getHasupdate() == 1) {
         frUserInfo.setHasupdate(1);
       }
       frUserInfo.setModeid(info.getModeid());
       frUserInfo.setArm_id(info.getArm_id());
       frUserInfo.setLvl(info.getLvl());
 
       frUserInfo.setSkill_1(info.getSkill_1());
 
       frUserInfo.setSkill_2(info.getSkill_2());
 
       frUserInfo.setSkill_3(info.getSkill_3());
 
       frUserInfo.setSkill_4(info.getSkill_4());
 
       frUserInfo.setSpeed(Integer.valueOf(info.getSp_str()).intValue());
       fRInfos.add(frUserInfo);
     }
     pack.fRInfos = fRInfos;
     rps.bufHT.put(Integer.valueOf(520), pack);
   }
 
   public static ArrayList<FightPlayerPK> selectPlayerPK(int fightid) {
     ArrayList list = null;
     String key = "selectPlayerPK|" + fightid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = FightDAO.selectPlayerPK(fightid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
   public static ArrayList<FightBoutLog> selectFightBoutInfo(int fightid, int bout) {
     ArrayList list = null;
     String key = "selectFightBoutInfo|" + fightid + "|" + bout;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = FightDAO.selectFightBoutInfo(fightid, bout);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<FightBoutPlayerInfo> selectFightBoutPlayerInfo(int fightid, int bout) {
     ArrayList list = null;
     String key = "selectFightBoutPlayerInfo|" + fightid + "|" + bout;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = FightDAO.selectFightBoutPlayerInfo(fightid, bout);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<FightBoutPlayerInfo> selectFightrec_player_info(int fightid) {
     ArrayList list = null;
     String key = "selectFightrec_player_info |" + fightid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = FightDAO.selectFightrec_player_info(fightid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static FightBoutPlayerInfo selectLostFJ(int fightid, int bout, int index_id) {
     FightBoutPlayerInfo bean = null;
     String key = "selectLostFJ|" + fightid + "|" + bout + "|" + index_id;
     if ((bean = (FightBoutPlayerInfo)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = FightDAO.selectLostFJ(fightid, bout, index_id);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static int selectUserFavNum(int roleid)
   {
     Integer count = Integer.valueOf(0);
     String key = "selectUserFav|" + roleid;
     if ((count = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       count = Integer.valueOf(FightDAO.selectUserFavNum(roleid, 1));
       FluctuantCache.getInstance().putCacheObject(key, count);
     }
     return count.intValue();
   }
 
   public static void clearUserFavNum(int roleid)
   {
     String key = "selectUserFav|" + roleid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int selectUserColNum(int roleid) {
     Integer count = Integer.valueOf(0);
     String key = "selectUserColNum|" + roleid;
     if ((count = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       count = Integer.valueOf(FightDAO.selectUserFavNum(roleid, 0));
       FluctuantCache.getInstance().putCacheObject(key, count);
     }
     return count.intValue();
   }
 
   public static void clearUserColNum(int roleid) {
     String key = "selectUserColNum|" + roleid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int DelUserCol(int roleid, int num)
   {
     String time = FightDAO.selectCreation_time(roleid, num);
     if (time != null)
     {
       FightDAO.DeleteUserCol(roleid, time);
       clearUserColNum(roleid);
       clearUserFavNum(roleid);
     }
     return 1;
   }
 
   public static int insertUserMovie(int roleid, int fightid, int type, int from_roleid) {
     int b = 0;
     int num = 20;
     int favnum = selectUserFavNum(roleid);
     if ((User.getLvl(roleid) > 50) || (User.loadUserRole(roleid).getRoletype() > 10)) {
       num = 30;
     }
     if (favnum >= num) {
       return 2;
     }
     int colnum = selectUserColNum(roleid);
     if (favnum + colnum >= num) {
       DelUserCol(roleid, num);
     }
     b = FightDAO.insertUserMovie(roleid, fightid, type, from_roleid);
     clearUserColNum(roleid);
     clearUserFavNum(roleid);
     clearUserCollist(roleid);
 
     return b;
   }
 
   public static ArrayList<FightVideoTapeBean> selectUserCollist(int roleid)
   {
     ArrayList list = null;
     String key = "selectUserCollist|" + roleid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = FightDAO.selectUserCollist(roleid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void clearUserCollist(int roleid) {
     String key = "selectUserCollist|" + roleid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static FightVideoTapeBean SelectUserColByRoleidFightid(int fightid, int roleid) {
     FightVideoTapeBean bean = null;
     String key = "SelectUserColByRoleidFightid|" + roleid + "|" + fightid;
     if ((bean = (FightVideoTapeBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = FightDAO.SelectUserColByRoleidFightid(fightid, roleid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static void clearUserColByRoleidFightid(int roleid, int fightid) {
     String key = "SelectUserColByRoleidFightid|" + roleid + "|" + fightid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int DeleteUserCol(int roleid, int fightid)
   {
     int a = FightVideoTapeDAO.DeleteUserCol(roleid, fightid);
     clearUserCollist(roleid);
     return a;
   }
 
   public static int DeleteUserColList(int roleid) {
     int a = FightVideoTapeDAO.DeleteUserColList(roleid);
     clearUserCollist(roleid);
     return a;
   }
   public static void updateChangeRoleIndex(int fightid, int bout, int id, int indexid) {
     FightDAO.updateChangeRoleIndex(fightid, bout, id, indexid);
   }
 
   public static void send_movie_fight_changRole_syn_data(SanguoRequest req, SanguoResponse rps, Session ses, SiteBean site, int bout, ArrayList<FightBoutPlayerInfo> list, ArrayList<FightBoutPlayerInfo> list_base, ArrayList<FightBoutPlayerInfo> newlist)
   {
     boolean haschange = false;
 
     if ((list != null) && (list_base != null) && (bout > 1))
     {
       int j;
       for (int i = 0; i < list.size(); i++) {
         int change = 0;
         for (j = 0; j < list_base.size(); j++) {
           if (((FightBoutPlayerInfo)list.get(i)).getId() == ((FightBoutPlayerInfo)list_base.get(j)).getId()) {
             newlist.add((FightBoutPlayerInfo)list_base.get(j));
             change = 1;
             break;
           }
         }
         if (change == 0) {
           haschange = true;
           newlist.add((FightBoutPlayerInfo)list.get(i));
         }
       }
       if (haschange) {
         Comparator comp = new Mycomparator();
         Collections.sort(newlist, comp);
         for (int i = 0; i < newlist.size(); i++) {
           j = (FightBoutPlayerInfo)newlist.get(i);
         }
       }
 
     }
 
     send_movie_fight_changRole(req, rps, ses, newlist);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.MovieLogic
 * JD-Core Version:    0.6.2
 */