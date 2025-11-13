 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.MissionNpc;
 import com.game.xiyou.bean.NPCBean;
 import com.game.xiyou.bean.NpcSkill;
 import com.game.xiyou.bean.NpcSort;
 import com.game.xiyou.bean.PickNpc;
 import com.game.xiyou.bean.Role;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.SiteNPC;
 import com.game.xiyou.bean.TeamNpc;
 import com.game.xiyou.db.MissionDAO;
 import com.game.xiyou.db.NPCDAO;
 import com.game.xiyou.manager.Session;
 import com.mag8.cache.engine.FluctuantCache;
 import com.mag8.cache.engine.PermanentCache;
 import java.io.PrintStream;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.Enumeration;
 import java.util.Hashtable;
 import java.util.Random;
 
 public class NPCLogic
 {
   public static Random rd = new Random();
 
   public static Hashtable siteMissionNpc = new Hashtable();
 
   public static Hashtable liveTimes = new Hashtable();
 
   public static Hashtable<Integer, ArrayList<Integer>> removFightNpc = new Hashtable();
 
   public static Hashtable<Integer, ArrayList<Integer>> removNpc = new Hashtable();
 
   public static Hashtable<Integer, ArrayList<Integer>> removFlyNpc = new Hashtable();
 
   public static void initMissionNpc() {
     ArrayList<MissionNpc> list = getAllMissionNpc();
     NPCBean bean = null;
     int randSite = 0;
     for (MissionNpc missionNpcBean : list) {
       bean = loadSiteNpcAtt(missionNpcBean.getNpcid());
       if (bean != null) {
         bean.setX(missionNpcBean.getX());
         bean.setY(missionNpcBean.getY());
         bean.setFx(missionNpcBean.getFx());
         bean.setMission_npc_live_type(missionNpcBean.getType());
         if (missionNpcBean.getType() == 0) {
           if (missionNpcBean.getSceneid() > 0) {
             bean.setSceneid(missionNpcBean.getSceneid());
             addSiteMissionNpc(bean.getSceneid(), bean);
           } else if (missionNpcBean.getAreaid() > 0)
           {
             randSite = getMissionNpcReLiveRandSite(missionNpcBean.getAreaid());
             if (randSite > 0) {
               bean.setAreaid(missionNpcBean.getAreaid());
               addSiteMissionNpc(randSite, bean);
             }
           }
         } else if (missionNpcBean.getType() == 1) {
           bean.setFail(true);
           if (missionNpcBean.getSceneid() > 0) {
             bean.setSceneid(missionNpcBean.getSceneid());
             addSiteMissionNpc(bean.getSceneid(), bean);
           } else if (missionNpcBean.getAreaid() > 0)
           {
             randSite = getMissionNpcReLiveRandSite(missionNpcBean.getAreaid());
             if (randSite > 0) {
               bean.setAreaid(missionNpcBean.getAreaid());
               addSiteMissionNpc(randSite, bean);
             }
           }
         }
       }
     }
     initMissionLiveTime();
   }
 
   public static void reLiveMissionNpc()
   {
     int reLivesite = 0;
     boolean relive = false;
     NPCBean npcbean = null;
     if (siteMissionNpc != null)
     {
       Enumeration ee;
       for (Enumeration e = siteMissionNpc.elements(); e.hasMoreElements(); 
         ee.hasMoreElements())
       {
         Hashtable aa = (Hashtable)e.nextElement();
         ee = aa.elements(); continue;
         NPCBean npc = (NPCBean)ee.nextElement();
         relive = false;
         if ((npc != null) && (npc.isFail())) {
           if (npc.getMission_npc_live_type() == 0) {
             if (System.currentTimeMillis() - npc.getFailtime() > npc.getRe_alive_time() * 1000)
               relive = true;
           }
           else if (npc.getMission_npc_live_type() == 1)
           {
             if (isMissionLive(npc))
             {
               ArrayList user = null;
               if (npc.getNpcid() == 2317)
                 user = MissionDAO.getUserByMissionState(307, 2);
               else if (npc.getNpcid() == 2318)
                 user = MissionDAO.getUserByMissionState(307, 9);
               else if (npc.getNpcid() == 2319)
                 user = MissionDAO.getUserByMissionState(307, 13);
               else if (npc.getNpcid() == 2325)
                 user = MissionDAO.getUserByMissionState(308, 3);
               else if (npc.getNpcid() == 2327)
                 user = MissionDAO.getUserByMissionState(308, 10);
               else if (npc.getNpcid() == 2328)
                 user = MissionDAO.getUserByMissionState(308, 16);
               else if (npc.getNpcid() == 2321)
                 user = MissionDAO.getUserByMissionState(309, 5);
               else if (npc.getNpcid() == 2322)
                 user = MissionDAO.getUserByMissionState(309, 11);
               else if (npc.getNpcid() == 2323)
                 user = MissionDAO.getUserByMissionState(309, 14);
               else if (npc.getNpcid() == 2340)
                 user = MissionDAO.getUserByMissionState(310, 3);
               else if (npc.getNpcid() == 2341)
                 user = MissionDAO.getUserByMissionState(310, 7);
               else if (npc.getNpcid() == 2342) {
                 user = MissionDAO.getUserByMissionState(310, 12);
               }
               if (user != null) {
                 String siteName = "";
                 if ((npc.getNpcid() == 2317) || (npc.getNpcid() == 2318) || (npc.getNpcid() == 2319))
                   siteName = "徐州区";
                 else if ((npc.getNpcid() == 2325) || (npc.getNpcid() == 2327) || (npc.getNpcid() == 2328))
                   siteName = "寿春区";
                 else if ((npc.getNpcid() == 2321) || (npc.getNpcid() == 2322) || (npc.getNpcid() == 2323))
                   siteName = "豫州区";
                 else if ((npc.getNpcid() == 2340) || (npc.getNpcid() == 2341) || (npc.getNpcid() == 2342)) {
                   siteName = "司隶区";
                 }
                 ChatLogic.broadcastOnlinePlayer(user, npc.getName() + "已经在" + siteName + "出现,敬请各位玩家留意,最先消灭" + npc.getName() + "的前五名玩家将得到奖励.");
               }
               relive = true;
             }
           }
           if (relive) {
             npcbean = loadSiteNpcAtt(npc.getNpcid());
             if (npcbean != null) {
               if (npc.getSceneid() > 0)
                 reLivesite = npc.getSceneid();
               else if (npc.getAreaid() > 0) {
                 reLivesite = getMissionNpcReLiveRandSite(npc.getAreaid());
               }
               if (reLivesite > 0) {
                 npc.setFail(false);
                 npc.setFight(false);
                 npc.setHp(npcbean.getHp());
                 npc.setMp(npcbean.getMp());
                 addSiteMissionNpc(reLivesite, npc);
               }
             }
           }
         }
       }
     }
   }
 
   public static boolean isMissionLive(NPCBean npc)
   {
     Calendar calendar = Calendar.getInstance();
     int hour = calendar.get(11);
     int minute = calendar.get(12);
 
     ArrayList a = (ArrayList)liveTimes.get(Integer.valueOf(npc.getNpcid()));
     if (a != null) {
       for (Integer[] time : a) {
         if ((time[2].intValue() == 0) && (time[0].intValue() == hour) && (time[1].intValue() == minute)) {
           time[2] = Integer.valueOf(1);
 
           updateMissionNpcLive(npc.getNpcid(), 1);
           return true;
         }
       }
     }
     return false;
   }
 
   public static void initMissionLiveTime()
   {
     liveTimes.clear();
     if (siteMissionNpc != null)
     {
       Enumeration ee;
       for (Enumeration e = siteMissionNpc.elements(); e.hasMoreElements(); 
         ee.hasMoreElements())
       {
         Hashtable aa = (Hashtable)e.nextElement();
         ee = aa.elements(); continue;
         NPCBean npc = (NPCBean)ee.nextElement();
         int live_times = 0;
         if ((npc != null) && (npc.getMission_npc_live_type() == 1) && ((live_times = npc.getRe_alive_time()) > 0))
         {
           ArrayList a = (ArrayList)liveTimes.get(Integer.valueOf(npc.getNpcid()));
           if (a == null) {
             a = new ArrayList();
             liveTimes.put(Integer.valueOf(npc.getNpcid()), a);
           }
 
           for (int i = 0; i < live_times; i++) {
             int h = rd.nextInt(12) + 8;
             int m = rd.nextInt(60);
 
             Integer[] times = { Integer.valueOf(h), Integer.valueOf(m), Integer.valueOf(0) };
             a.add(times);
           }
         }
       }
     }
   }
 
   public static ArrayList<SiteNPC> getSiteNpc_ForTeam_New(int site_id, int lvl)
   {
     ArrayList list = new ArrayList();
 
     ArrayList temp = null;
     int limitlvl = 1;
     if (lvl < 30)
       limitlvl = 1;
     if ((lvl >= 30) && (lvl < 40))
       limitlvl = 2;
     if ((lvl >= 40) && (lvl < 50))
       limitlvl = 3;
     if ((lvl >= 50) && (lvl < 60))
       limitlvl = 4;
     if ((lvl >= 60) && (lvl < 70))
       limitlvl = 5;
     if ((lvl >= 70) && (lvl < 80))
       limitlvl = 6;
     if ((lvl >= 80) && (lvl < 90))
       limitlvl = 7;
     if ((lvl >= 90) && (lvl < 100))
       limitlvl = 8;
     if (lvl >= 100) {
       limitlvl = 9;
     }
     temp = getSiteNPCInitList_ForTeam(site_id, limitlvl);
     for (SiteNPC bean : temp)
     {
       int repeat = 0;
       bean.getXy().clear();
       bean.getTeamnpc().clear();
 
       for (int i = 0; i < list.size(); i++) {
         if (((SiteNPC)list.get(i)).getNpcid() == bean.getNpcid())
         {
           repeat = 1;
           NPCBean xy = new NPCBean();
           xy.setX(bean.getX());
           xy.setY(bean.getY());
 
           ((SiteNPC)list.get(i)).getXy().add(xy);
         }
       }
       if (repeat == 0)
       {
         NPCBean xy = new NPCBean();
         xy.setX(bean.getX());
         xy.setY(bean.getY());
         bean.getXy().add(xy);
 
         list.add(bean);
       }
 
     }
 
     return list;
   }
 
   public static void updateMissionNpcLive(int npcid, int live)
   {
     NPCDAO.updateMissionNpcLive(npcid, live);
   }
 
   public static String[] findRoundNPCmode() {
     String[] str = (String[])null;
     try {
       str = NPCDAO.selectRoundNpc();
     } catch (Exception e) {
       str = (String[])null;
     }
     return str;
   }
 
   public static NPCBean getSiteMissionNpcById(int site, int npcid) {
     NPCBean npc = null;
     if ((siteMissionNpc.containsKey(Integer.valueOf(site))) && 
       (((Hashtable)siteMissionNpc.get(Integer.valueOf(site))).containsKey(Integer.valueOf(npcid)))) {
       npc = (NPCBean)((Hashtable)siteMissionNpc.get(Integer.valueOf(site))).get(Integer.valueOf(npcid));
     }
 
     return npc;
   }
 
   public static Enumeration getSiteBossMissionNpc(int site) {
     if (siteMissionNpc.containsKey(Integer.valueOf(site))) {
       return ((Hashtable)siteMissionNpc.get(Integer.valueOf(site))).elements();
     }
     return null;
   }
 
   public static ArrayList<SiteNPC> getSiteNpcBuildList(int siteid) {
     ArrayList list = null;
     String key = "getSiteNpcBuildList|" + siteid;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = NPCDAO.getSiteNpcBuildList(siteid);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static SiteNPC getSiteNpcBuildById(int siteid, int npcid) {
     SiteNPC bean = null;
     String key = "getSiteNpcBuildById|" + siteid;
     if ((bean = (SiteNPC)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = NPCDAO.getSiteNpcBuildById(siteid, npcid);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static void addSiteMissionNpc(int site, NPCBean bean) {
     Hashtable npc = null;
 
     if ((bean.getLastsite() > 0) && 
       (siteMissionNpc.containsKey(Integer.valueOf(bean.getLastsite())))) {
       ((Hashtable)siteMissionNpc.get(Integer.valueOf(bean.getLastsite()))).remove(Integer.valueOf(bean.getNpcid()));
     }
 
     bean.setLastsite(site);
 
     if (siteMissionNpc.containsKey(Integer.valueOf(site))) {
       npc = (Hashtable)siteMissionNpc.get(Integer.valueOf(site));
     } else {
       npc = new Hashtable();
       siteMissionNpc.put(Integer.valueOf(site), npc);
     }
     npc.put(Integer.valueOf(bean.getNpcid()), bean);
   }
 
   public static int getMissionNpcReLiveRandSite(int areaid) {
     ArrayList siteList = SiteLogic.getSiteListByArea(areaid);
     if ((siteList != null) && (siteList.size() > 0)) {
       int rand = rd.nextInt(siteList.size());
       SiteBean siteBean = (SiteBean)siteList.get(rand);
       if (siteBean != null) {
         return siteBean.getId();
       }
     }
     return 0;
   }
 
   public static Role getNpcRoleType(int role) {
     Role bean = null;
     String key = "getNpcRoleType|" + role;
     if ((bean = (Role)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = NPCDAO.getNpcRoleType(role);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static Role getMissionNpcAtt(int npc_id) {
     Role bean = null;
     String key = "getMissionNpcAtt|" + npc_id;
     if ((bean = (Role)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = NPCDAO.getMissionNpcAtt(npc_id);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static SiteNPC getFightNpcInfo(int npc_id) {
     SiteNPC bean = null;
     String key = "getFightNpcInfo|" + npc_id;
     if ((bean = (SiteNPC)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = NPCDAO.getFightNPCInfo(npc_id);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static NpcSort getNpcSort(int id) {
     NpcSort bean = null;
     String key = "getNpcSort|" + id;
     if ((bean = (NpcSort)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = NPCDAO.getNpcSort(id);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static ArrayList<NPCBean> getNpcinfo(int sort) {
     NPCBean bean = null;
     ArrayList list = null;
     String key = "getNpcinfo|" + sort;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = NPCDAO.getNpcinfo(sort);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return list;
   }
 
   public static ArrayList<NPCBean> getSHJnpcid(int sort) {
     NPCBean bean = null;
     ArrayList list = null;
     String key = "getSHJnpcid|" + sort;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = NPCDAO.getSHJnpcid(sort);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return list;
   }
 
   public static ArrayList<NPCBean> getVIPnpcid(int sort, int openlvl) {
     NPCBean bean = null;
     ArrayList list = null;
     String key = "getVIPnpcid|" + sort;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = NPCDAO.getVIPnpcid(sort, openlvl);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return list;
   }
 
   public static ArrayList<Integer> getRoleSHJnpcidForSort(int sort, int roleid) {
     NPCBean bean = null;
 
     ArrayList list = null;
     String key = "getRoleSHJnpcidForSort|" + roleid + "|" + sort;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = NPCDAO.getRoleSHJnpcidForSort(sort, roleid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return list;
   }
 
   public static ArrayList<NPCBean> getTeamNpc(int team_id, boolean mul, Session ses) {
     ArrayList list = new ArrayList();
     ArrayList temp = getTeamNpcList(team_id);
     int rand = 0;
     NPCBean npctemp = null;
     for (TeamNpc bean : temp) {
       rand = rd.nextInt(100);
       if (rand >= bean.getShow_b_rand()) if (rand <= bean.getShow_e_rand() * (mul ? 2 : 1)) {
           for (int i = 0; i < bean.getNum(); i++) {
             npctemp = loadSiteNpcAtt(bean.getNpcid());
             if (npctemp != null) {
               list.add(npctemp);
             }
           }
         }
     }
     return list;
   }
 
   public static int getHoubingNpc(int lvl)
   {
     if ((lvl >= 20) && (lvl < 30))
       return 879;
     if ((lvl >= 30) && (lvl < 40))
       return 880;
     if ((lvl >= 40) && (lvl < 50))
       return 881;
     if ((lvl >= 50) && (lvl < 60))
       return 882;
     if ((lvl >= 60) && (lvl < 70))
       return 883;
     if ((lvl >= 70) && (lvl < 80))
       return 884;
     if ((lvl >= 80) && (lvl < 90))
       return 885;
     if ((lvl >= 90) && (lvl < 100))
       return 886;
     if (lvl >= 100) {
       return 887;
     }
     return 879;
   }
 
   public static int getNSNpc(int lvl)
   {
     if ((lvl >= 20) && (lvl < 30))
       return 1444;
     if ((lvl >= 30) && (lvl < 40))
       return 1445;
     if ((lvl >= 40) && (lvl < 50))
       return 1446;
     if ((lvl >= 50) && (lvl < 60))
       return 1447;
     if ((lvl >= 60) && (lvl < 70))
       return 1448;
     if ((lvl >= 70) && (lvl < 80))
       return 1449;
     if ((lvl >= 80) && (lvl < 90))
       return 1450;
     if ((lvl >= 90) && (lvl < 100))
       return 1451;
     if (lvl >= 100) {
       return 1452;
     }
     return 1444;
   }
 
   public static int getWKNpc(int lvl)
   {
     if ((lvl >= 20) && (lvl < 30))
       return 1621;
     if ((lvl >= 30) && (lvl < 40))
       return 1622;
     if ((lvl >= 40) && (lvl < 50))
       return 1623;
     if ((lvl >= 50) && (lvl < 60))
       return 1624;
     if ((lvl >= 60) && (lvl < 70))
       return 1625;
     if ((lvl >= 70) && (lvl < 80))
       return 1626;
     if ((lvl >= 80) && (lvl < 90))
       return 1627;
     if ((lvl >= 90) && (lvl < 100))
       return 1628;
     if (lvl >= 100) {
       return 1629;
     }
     return 1621;
   }
 
   public static int getHSSNpc(int lvl)
   {
     if ((lvl >= 20) && (lvl < 30))
       return 1690;
     if ((lvl >= 30) && (lvl < 40))
       return 1691;
     if ((lvl >= 40) && (lvl < 50))
       return 1692;
     if ((lvl >= 50) && (lvl < 60))
       return 1693;
     if ((lvl >= 60) && (lvl < 70))
       return 1694;
     if ((lvl >= 70) && (lvl < 80))
       return 1695;
     if ((lvl >= 80) && (lvl < 90))
       return 1696;
     if ((lvl >= 90) && (lvl < 100))
       return 1697;
     if (lvl >= 100) {
       return 1698;
     }
     return 1690;
   }
 
   public static int getSBXNpc(int lvl)
   {
     if ((lvl >= 20) && (lvl < 30))
       return 1699;
     if ((lvl >= 30) && (lvl < 40))
       return 1700;
     if ((lvl >= 40) && (lvl < 50))
       return 1701;
     if ((lvl >= 50) && (lvl < 60))
       return 1702;
     if ((lvl >= 60) && (lvl < 70))
       return 1703;
     if ((lvl >= 70) && (lvl < 80))
       return 1704;
     if ((lvl >= 80) && (lvl < 90))
       return 1706;
     if ((lvl >= 90) && (lvl < 100))
       return 1707;
     if (lvl >= 100) {
       return 1708;
     }
     return 1699;
   }
 
   public static int getNGGNpc(int lvl)
   {
     if ((lvl >= 20) && (lvl < 30))
       return 1746;
     if ((lvl >= 30) && (lvl < 40))
       return 1748;
     if ((lvl >= 40) && (lvl < 50))
       return 1750;
     if ((lvl >= 50) && (lvl < 60))
       return 1752;
     if ((lvl >= 60) && (lvl < 70))
       return 1754;
     if ((lvl >= 70) && (lvl < 80))
       return 1756;
     if ((lvl >= 80) && (lvl < 90))
       return 1758;
     if ((lvl >= 90) && (lvl < 100))
       return 1760;
     if (lvl >= 100) {
       return 1762;
     }
     return 1746;
   }
 
   public static int getTurkeyNpc(int lvl)
   {
     if ((lvl >= 10) && (lvl < 20))
       return 1786;
     if ((lvl >= 20) && (lvl < 30))
       return 1776;
     if ((lvl >= 30) && (lvl < 40))
       return 1777;
     if ((lvl >= 40) && (lvl < 50))
       return 1778;
     if ((lvl >= 50) && (lvl < 60))
       return 1779;
     if ((lvl >= 60) && (lvl < 70))
       return 1780;
     if ((lvl >= 70) && (lvl < 80))
       return 1781;
     if ((lvl >= 80) && (lvl < 90))
       return 1782;
     if ((lvl >= 90) && (lvl < 100))
       return 1783;
     if ((lvl >= 100) && (lvl < 110))
       return 1787;
     if (lvl >= 110) {
       return 1788;
     }
     return 1776;
   }
 
   public static int getWygNpc(int lvl)
   {
     if (lvl < 25)
       return 1922;
     if (lvl < 35)
       return 1923;
     if (lvl < 45)
       return 1924;
     if (lvl < 55)
       return 1925;
     if (lvl < 65)
       return 1926;
     if (lvl < 75)
       return 1927;
     if (lvl < 85)
       return 1928;
     if (lvl < 95)
       return 1929;
     if (lvl < 105)
       return 1930;
     if (lvl < 115)
       return 1931;
     if (lvl < 125)
       return 1932;
     if (lvl < 135)
       return 1933;
     if (lvl <= 140) {
       return 1934;
     }
     return 1922;
   }
 
   public static ArrayList<NPCBean> getYuanShenNpc(int sort, int id) {
     ArrayList list = new ArrayList();
     ArrayList temp = getYuanShenNpc(sort);
     int rand = 0;
     NPCBean npctemp = null;
     for (NPCBean bean : temp)
     {
       npctemp = loadYuanshenNpcAtt(bean.getNpcid());
       if ((npctemp != null) && (npctemp.getName().indexOf("元神") > 0))
         list.add(npctemp);
       else {
         System.out.println("bean.getnpcid  =  " + bean.getNpcid() + "   npctemp.getnpcid  =  " + npctemp.getNpcid() + "  npctemp.getname  =  " + npctemp.getName() + " temp.size   =  " + temp.size() + "   sort  =  " + sort);
       }
     }
 
     return list;
   }
 
   public static NPCBean loadSiteNpcAtt(int npcid)
   {
     NPCBean npctemp = getNpcInfo(npcid);
     NPCBean npc = null;
     if (npctemp != null) {
       npc = new NPCBean();
       npc.setLvl(npctemp.getLvl());
       npc.setNpcid(npctemp.getNpcid());
       npc.setBase_npc_id(npctemp.getBase_npc_id());
       npc.setType_id(npctemp.getType_id());
       npc.setRoletype(npctemp.getRoletype());
       npc.setSort(npctemp.getSort());
       npc.setName(npctemp.getName());
       npc.setDescr(npctemp.getDescr());
       npc.setAttackType(npctemp.getAttackType());
       npc.setRe_alive_time(npctemp.getRe_alive_time());
       npc.setSex(npctemp.getSex());
       npc.setHeader(npctemp.getHeader());
 
       npc.setAp(npctemp.getAp());
       npc.setSp(npctemp.getSp());
       npc.setMaxHp(npctemp.getHp());
       npc.setMaxMp(npctemp.getMp());
 
       npc.setAp_p(npctemp.getAp_p());
       npc.setSp_p(npctemp.getSp_p());
       npc.setHp_p(npctemp.getHp_p());
       npc.setMp_p(npctemp.getMp_p());
 
       npc.setCzl(npctemp.getCzl());
       npc.setHp(npctemp.getHp());
       npc.setMp(npctemp.getMp());
 
       npc.setAp_ini_max(npctemp.getAp_ini_max());
       npc.setAp_ini_min(npctemp.getAp_ini_min());
       npc.setHp_ini_max(npctemp.getHp_ini_max());
       npc.setHp_ini_min(npctemp.getHp_ini_min());
       npc.setSp_ini_max(npctemp.getSp_ini_max());
       npc.setSp_ini_min(npctemp.getSp_ini_min());
       npc.setAI(npctemp.getAI());
       npc.setResourceid(npctemp.getResourceid());
       npc.setHeader(npctemp.getHeader());
       npc.setWood(npctemp.getWood());
     }
 
     return npc;
   }
 
   public static NPCBean loadYuanshenNpcAtt(int npcid) {
     NPCBean npctemp = getNpcInfo1(npcid);
     NPCBean npc = null;
     if (npctemp != null) {
       npc = new NPCBean();
       npc.setLvl(npctemp.getLvl());
       npc.setNpcid(npctemp.getNpcid());
       npc.setType_id(npctemp.getType_id());
       npc.setRoletype(npctemp.getRoletype());
       npc.setSort(npctemp.getSort());
       npc.setName(npctemp.getName());
       npc.setDescr(npctemp.getDescr());
       npc.setAttackType(npctemp.getAttackType());
       npc.setRe_alive_time(npctemp.getRe_alive_time());
       npc.setSex(npctemp.getSex());
       npc.setHeader(npctemp.getHeader());
 
       npc.setAp(npctemp.getAp());
       npc.setSp(npctemp.getSp());
       npc.setMaxHp(npctemp.getHp());
       npc.setMaxMp(npctemp.getMp());
 
       npc.setAp_p(npctemp.getAp_p());
       npc.setSp_p(npctemp.getSp_p());
       npc.setHp_p(npctemp.getHp_p());
       npc.setMp_p(npctemp.getMp_p());
 
       npc.setCzl(npctemp.getCzl());
       npc.setHp(npctemp.getHp());
       npc.setMp(npctemp.getMp());
 
       npc.setAp_ini_max(npctemp.getAp_ini_max());
       npc.setAp_ini_min(npctemp.getAp_ini_min());
       npc.setHp_ini_max(npctemp.getHp_ini_max());
       npc.setHp_ini_min(npctemp.getHp_ini_min());
       npc.setSp_ini_max(npctemp.getSp_ini_max());
       npc.setSp_ini_min(npctemp.getSp_ini_min());
       npc.setAI(npctemp.getAI());
       npc.setResourceid(npctemp.getResourceid());
       npc.setHeader(npctemp.getHeader());
       npc.setWood(npctemp.getWood());
     }
     return npc;
   }
 
   public static ArrayList<SiteNPC> getSiteNpc(int site_id, int roleid) {
     ArrayList list = new ArrayList();
     ArrayList temp = getSiteNPCInitList(site_id);
     ArrayList remove = (ArrayList)removNpc.get(Integer.valueOf(roleid));
     ArrayList removeFight = (ArrayList)removFightNpc.get(Integer.valueOf(roleid));
     ArrayList alsopick = getUserAlsoPick(roleid);
     int id = 0;
     int rand = rd.nextInt(100);
     for (SiteNPC bean : temp) {
       boolean flag = true;
       if (remove != null) {
         for (int i = 0; i < remove.size(); i++) {
           id = ((Integer)remove.get(i)).intValue();
           if (id == bean.getId()) {
             flag = false;
           }
         }
       }
       if (removeFight != null) {
         for (int i = 0; i < removeFight.size(); i++) {
           id = ((Integer)removeFight.get(i)).intValue();
           if (id == bean.getId()) {
             flag = false;
           }
         }
       }
       if (alsopick != null) {
         for (int i = 0; i < alsopick.size(); i++) {
           id = ((Integer)alsopick.get(i)).intValue();
           if (id == bean.getId()) {
             flag = false;
           }
         }
       }
       if ((rand < bean.getRand()) && (flag)) {
         list.add(bean);
       }
     }
     return list;
   }
 
   public static boolean checkNpcCanShow(int npc_id, int roleid) {
     ArrayList removeFight = (ArrayList)removFightNpc.get(Integer.valueOf(roleid));
     boolean flag = true;
     if (removeFight != null) {
       for (int i = 0; i < removeFight.size(); i++) {
         int id = ((Integer)removeFight.get(i)).intValue();
         if (id == npc_id) {
           flag = false;
           break;
         }
       }
     }
     return flag;
   }
 
   public static ArrayList<SiteNPC> getSiteMissionNpc(int site_id, int roleid) {
     ArrayList list = new ArrayList();
     ArrayList temp = getSiteMissionNPCInitList(site_id);
     ArrayList remove = (ArrayList)removNpc.get(Integer.valueOf(roleid));
     ArrayList alsopick = getUserAlsoPick(roleid);
     int id = 0;
     int rand = rd.nextInt(100);
     for (SiteNPC bean : temp) {
       boolean flag = true;
       if (remove != null) {
         for (int i = 0; i < remove.size(); i++) {
           id = ((Integer)remove.get(i)).intValue();
           if (id == bean.getId()) {
             flag = false;
           }
         }
       }
       if (alsopick != null) {
         for (int i = 0; i < alsopick.size(); i++) {
           id = ((Integer)alsopick.get(i)).intValue();
           if (id == bean.getId()) {
             flag = false;
           }
         }
       }
       if (bean.getType_id() == 10) {
         list.add(bean);
       }
       else if ((rand >= bean.getB_rand()) && (rand <= bean.getE_rand()) && (flag)) {
         list.add(bean);
       }
     }
 
     return list;
   }
 
   public static Enumeration getSiteMissionNpc(int site) {
     if (siteMissionNpc.containsKey(Integer.valueOf(site))) {
       return ((Hashtable)siteMissionNpc.get(Integer.valueOf(site))).elements();
     }
     return null;
   }
 
   public static Enumeration getSiteAllMissionNpc(int site) {
     if (siteMissionNpc.containsKey(Integer.valueOf(site))) {
       return ((Hashtable)siteMissionNpc.get(Integer.valueOf(site))).elements();
     }
     return null;
   }
 
   public static ArrayList<NPCBean> getYuanShenNpc(int sort) {
     ArrayList list = null;
     String key = "getYuanShenNpc|" + sort;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = NPCDAO.getYuanShenNpc(sort);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<NPCBean> getJinXianGuanNpc(int sort, int state) {
     ArrayList list = null;
     String key = "getYuanShenNpc|" + sort + "|" + state;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = NPCDAO.getJinXianGuanNpc(sort, state);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<NPCBean> getJinXianGuanNpc2(int sort, int state) {
     ArrayList list = null;
     String key = "getYuanShenNpc2|" + sort + "|" + state;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = NPCDAO.getJinXianGuanNpc2(sort, state);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<TeamNpc> getTeamNpcList(int teamid) {
     ArrayList list = null;
     String key = "getTeamNpcList|" + teamid;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = NPCDAO.getTeamNpcList(teamid);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static SiteNPC getMissionNpcInfo(int npc_id) {
     SiteNPC bean = null;
     String key = "getMissionNpcInfo|" + npc_id;
     if ((bean = (SiteNPC)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = NPCDAO.getMissionNpcInfo(npc_id);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static SiteNPC getMissionNpcInfo2(int npc_id) {
     SiteNPC bean = null;
     String key = "getMissionNpcInfo|" + npc_id;
     if ((bean = (SiteNPC)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = NPCDAO.getMissionNpcInfo2(npc_id);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static SiteNPC getMissionNpcInfo3(int npc_id) {
     SiteNPC bean = null;
     String key = "getMissionNpcInfo|" + npc_id;
     if ((bean = (SiteNPC)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = NPCDAO.getMissionNpcInfo3(npc_id);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static SiteNPC getSiteNpcInfoById(int npc_id, int siteid) {
     SiteNPC bean = null;
     String key = "getSiteNpcInfoById|" + npc_id + "|" + siteid;
     if ((bean = (SiteNPC)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = NPCDAO.getSiteNpcInfoById(npc_id, siteid);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static SiteNPC getSiteNpcInfoById2(int npc_id, int siteid) {
     SiteNPC bean = null;
     String key = "getSiteNpcInfoById|" + npc_id + "|" + siteid;
     if ((bean = (SiteNPC)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = NPCDAO.getSiteNpcInfoById2(npc_id, siteid);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static SiteNPC getSiteNpcInfoById3(int npc_id) {
     SiteNPC bean = null;
     String key = "getSiteNpcInfoById|" + npc_id;
     if ((bean = (SiteNPC)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = NPCDAO.getMissionNpcInfo3(npc_id);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   private static ArrayList<SiteNPC> getSiteNPCInitList(int site_id) {
     ArrayList list = null;
     String key = "getSiteNPCInitList|" + site_id;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = NPCDAO.getSiteNPCInitList(site_id);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   private static ArrayList<SiteNPC> getSiteMissionNPCInitList(int site_id) {
     ArrayList list = null;
     String key = "getSiteMissionNPCInitList|" + site_id;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = NPCDAO.getSiteMissionNPCInitList(site_id);
 
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   private static ArrayList<MissionNpc> getAllMissionNpc() {
     ArrayList list = null;
     String key = "getAllMissionNpc";
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = NPCDAO.getAllMissionNpc();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static SiteNPC getSiteNpcInfo(int site_id, int npc_id) {
     SiteNPC bean = getSiteNpcInfo1(site_id, npc_id);
     if ((bean == null) || (bean.getNpcid() == 0)) {
       NPCBean abean = getSiteMissionNpcById(site_id, npc_id);
       if (abean != null) {
         bean = new SiteNPC();
         bean.setSiteid(site_id);
         bean.setNpcid(npc_id);
         bean.setHp(abean.getHp());
         bean.setRoletype(abean.getRoletype());
         bean.setName(abean.getName());
         bean.setDescr(abean.getDescr());
         bean.setPic(abean.getPic());
         bean.setLvl(abean.getLvl());
         bean.setHeader(abean.getHeader());
         bean.setResourceid(abean.getResourceid());
       }
     }
     return bean;
   }
 
   public static SiteNPC get1002NpcInfo(int site_id, int npc_id) {
     SiteNPC bean = getSiteNpcInfo1(site_id, npc_id);
     if ((bean == null) || (bean.getNpcid() == 0)) {
       NPCBean abean = getNpcInfo(npc_id);
       if (abean != null) {
         bean = new SiteNPC();
         bean.setSiteid(site_id);
         bean.setNpcid(npc_id);
         bean.setHp(abean.getHp());
         bean.setRoletype(abean.getRoletype());
         bean.setName(abean.getName());
         bean.setDescr(abean.getDescr());
         bean.setPic(abean.getPic());
         bean.setLvl(abean.getLvl());
         bean.setHeader(abean.getHeader());
         bean.setResourceid(abean.getResourceid());
       }
     }
     return bean;
   }
 
   public static SiteNPC getSiteNpcInfo1(int site_id, int npc_id)
   {
     SiteNPC bean = null;
     String key = "getSiteNpcInfo|" + site_id + "|" + npc_id;
     if ((bean = (SiteNPC)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = NPCDAO.getSiteNPCInfo(site_id, npc_id);
       if (bean == null) {
         bean = new SiteNPC();
       }
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static ArrayList<TeamNpc> getMissionNpcSoldiers(int npcid) {
     ArrayList list = null;
     String key = "getMissionNpcSoldiers|" + npcid;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = NPCDAO.getMissionNpcSoldiers(npcid);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<NpcSkill> getMissionNpcSkillId(int npcid) {
     ArrayList list = null;
     String key = "getMissionNpcSkillId|" + npcid;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = NPCDAO.getMissionNpcSkillId(npcid);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<SiteNPC> getSiteNPCInitList_ForTeam(int site_id, int lvl) {
     ArrayList list = null;
     String key = "getSiteNPCInitList_ForTeam|" + site_id;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = NPCDAO.getSiteNPCInitList_ForTeam(site_id, lvl);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static NPCBean getNpcInfo(int id) {
     NPCBean bean = null;
     String key = "getNpcInfo|" + id;
     if ((bean = (NPCBean)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = NPCDAO.getNpcInfo(id);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static NPCBean getNpcInfo1(int id) {
     NPCBean bean = null;
     String key = "getNpcInfo1|" + id;
     if ((bean = (NPCBean)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = NPCDAO.getNpcInfo(id);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static NPCBean getJinXianGuanNpcInfo(int id) {
     NPCBean bean = null;
     String key = "getJinXianGuanNpcInfo|" + id;
     if ((bean = (NPCBean)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = NPCDAO.getJinXianGuanNpcInfo(id);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static NPCBean getNpcInfoByBase(int id) {
     NPCBean bean = null;
     String key = "getNpcInfoByBase|" + id;
     if ((bean = (NPCBean)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = NPCDAO.getNpcInfoByBase(id);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static ArrayList<PickNpc> getNpcPickGoods(int id) {
     ArrayList list = null;
     String key = "getNpcPickGoods|" + id;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = NPCDAO.getPickNpc(id);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void clearRemoveNpc(int roleid) {
     if (removNpc.get(Integer.valueOf(roleid)) != null)
       removNpc.remove(Integer.valueOf(roleid));
   }
 
   public static void clearRemoveFightNpc(int roleid)
   {
     if (removFightNpc.get(Integer.valueOf(roleid)) != null)
       removFightNpc.remove(Integer.valueOf(roleid));
   }
 
   public static void clearRemoveFlyNpc(int roleid)
   {
     if (removFlyNpc.get(Integer.valueOf(roleid)) != null)
       removFlyNpc.remove(Integer.valueOf(roleid));
   }
 
   public static void addRemoveNpc(int roleid, int npcid)
   {
     if (removNpc.get(Integer.valueOf(roleid)) != null) {
       ArrayList list = (ArrayList)removNpc.get(Integer.valueOf(roleid));
       if (list == null) {
         list = new ArrayList();
       }
       list.add(Integer.valueOf(npcid));
       removNpc.put(Integer.valueOf(roleid), list);
     } else {
       ArrayList list = new ArrayList();
       list.add(Integer.valueOf(npcid));
       removNpc.put(Integer.valueOf(roleid), list);
     }
   }
 
   public static void addRemoveFightNpc(int roleid, int npcid)
   {
     if (removFightNpc.get(Integer.valueOf(roleid)) != null) {
       ArrayList list = (ArrayList)removFightNpc.get(Integer.valueOf(roleid));
       if (list == null) {
         list = new ArrayList();
       }
       list.add(Integer.valueOf(npcid));
       removFightNpc.put(Integer.valueOf(roleid), list);
     } else {
       ArrayList list = new ArrayList();
       list.add(Integer.valueOf(npcid));
       removFightNpc.put(Integer.valueOf(roleid), list);
     }
   }
 
   public static void addRemoveFlyNpc(int roleid, int npcid) {
     if (removFlyNpc.get(Integer.valueOf(roleid)) != null) {
       ArrayList list = (ArrayList)removFlyNpc.get(Integer.valueOf(roleid));
       if (list == null) {
         list = new ArrayList();
       }
       list.add(Integer.valueOf(npcid));
       removFlyNpc.put(Integer.valueOf(roleid), list);
     } else {
       ArrayList list = new ArrayList();
       list.add(Integer.valueOf(npcid));
       removFlyNpc.put(Integer.valueOf(roleid), list);
     }
   }
 
   public static boolean npcCanFly(int roleid, int npcid) {
     boolean flag = true;
     if (removFlyNpc.get(Integer.valueOf(roleid)) != null) {
       ArrayList list = (ArrayList)removFlyNpc.get(Integer.valueOf(roleid));
       if (list != null) {
         for (Integer id : list) {
           if (id.intValue() == npcid) {
             flag = false;
             break;
           }
         }
       }
     }
     return flag;
   }
 
   public static ArrayList<Integer> getUserAlsoPick(int roleid) {
     ArrayList list = null;
     String key = "getUserAlsoPick|" + roleid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = NPCDAO.getUserAlsoPick(roleid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static boolean insertUserAlsoPick(int roleid, int npcid) {
     String key = "getUserAlsoPick|" + roleid;
     FluctuantCache.getInstance().terminateCacheObject(key);
     return NPCDAO.insertUserAlsoPick(roleid, npcid);
   }
 
   public static boolean deleteUserAlsoPick(int roleid) {
     String key = "getUserAlsoPick|" + roleid;
     FluctuantCache.getInstance().terminateCacheObject(key);
     return NPCDAO.deleteUserAlsoPick(roleid);
   }
 
   public static int useIdGetNpcid(int id) {
     int npcid = 0;
     npcid = NPCDAO.useIdGetNpcid(id);
     return npcid;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.NPCLogic
 * JD-Core Version:    0.6.2
 */