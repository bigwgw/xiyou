 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.FbCacheBean;
 import com.game.xiyou.bean.FbCaseBean;
 import com.game.xiyou.bean.FbCaseMission;
 import com.game.xiyou.bean.FbCasePlayerBean;
 import com.game.xiyou.bean.FbFinishBean;
 import com.game.xiyou.bean.FbJoinConBean;
 import com.game.xiyou.bean.FbLostBloodBean;
 import com.game.xiyou.bean.FbMainBean;
 import com.game.xiyou.bean.FbMissionBean;
 import com.game.xiyou.bean.FbMissionPrizeBean;
 import com.game.xiyou.bean.FbStealBean;
 import com.game.xiyou.bean.FightAIAttackDetail;
 import com.game.xiyou.bean.FightAIAttackTactics;
 import com.game.xiyou.bean.FightAIBean;
 import com.game.xiyou.bean.NPCBean;
 import com.game.xiyou.bean.TeamNpc;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.db.FbDAO;
 import com.game.xiyou.db.FightAIDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class FbLogic
 {
   public static HashMap<String, Object> selectBuff(int area_id)
   {
     HashMap map = null;
     String key = "fbbuff|" + area_id;
     if ((map = (HashMap)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       map = FbDAO.selectBuff(area_id);
       FluctuantCache.getInstance().putCacheObject(key, map);
     }
     return map;
   }
 
   public static ArrayList<HashMap<String, Object>> selectSite(int id, int random_num)
   {
     if (random_num == 0)
     {
       random_num = 3;
       ArrayList list = null;
       String key = "hjbuff|" + id;
       if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
         list = FbDAO.selectSite(id, random_num);
         FluctuantCache.getInstance().putCacheObject(key, list);
       }
       return list;
     }
 
     return FbDAO.selectSite(id, random_num);
   }
 
   public static HashMap<String, Object> selectSkill(int area_id, int skillid)
   {
     HashMap map = null;
     String key = "jnbuff|" + area_id + "|" + skillid;
     if ((map = (HashMap)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       map = FbDAO.selectSkill(area_id, skillid);
       FluctuantCache.getInstance().putCacheObject(key, map);
     }
     return map;
   }
 
   public static NPCBean getAI(int bossid)
   {
     String key = "fbai" + bossid;
     NPCBean npc = (NPCBean)FluctuantCache.getInstance().getCacheObject(key);
     if (npc == null) {
       npc = FbDAO.getAI(bossid);
       FluctuantCache.getInstance().putCacheObject(key, npc);
     }
     return npc;
   }
 
   public static FightAIBean getBossKx(int bossid)
   {
     String key = "fbbosskx" + bossid;
     FightAIBean npc = (FightAIBean)FluctuantCache.getInstance().getCacheObject(key);
     if (npc == null) {
       npc = FbDAO.getBossKx(bossid);
       FluctuantCache.getInstance().putCacheObject(key, npc);
     }
     return npc;
   }
 
   public static FightAIBean getAIKx(int aiId)
   {
     String key = "fbaikx" + aiId;
     FightAIBean npc = (FightAIBean)FluctuantCache.getInstance().getCacheObject(key);
     if (npc == null) {
       npc = FbDAO.getAIKx(aiId);
       FluctuantCache.getInstance().putCacheObject(key, npc);
     }
     return npc;
   }
 
   public static FightAIBean getAIKxRand(int roletype)
   {
     return FbDAO.getAIKxRand(roletype);
   }
 
   public static ArrayList<FightAIAttackTactics> getAIAttackTactics(int ai_id)
   {
     ArrayList list = null;
     String key = "getAIAttackTactics|" + ai_id;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = FightAIDAO.getAIAttackTactics(ai_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<FightAIAttackDetail> getAIAttackDetail(int attack_id)
   {
     ArrayList list = null;
     String key = "getAIAttackDetail|" + attack_id;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = FightAIDAO.getAIAttackDetail(attack_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static UserSkill getFightAISkillInfo(int skillid)
   {
     UserSkill laBean = null;
     String key = "getFightAISkillInfo|" + skillid;
     if ((laBean = (UserSkill)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       laBean = FightAIDAO.getSkillInfo(skillid);
       FluctuantCache.getInstance().putCacheObject(key, laBean);
     }
     return laBean;
   }
 
   public static ArrayList<TeamNpc> getSoldiersList(int bossid)
   {
     ArrayList list = null;
     String key = "getSoldiersList|" + bossid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = FbDAO.getSoldiersList(bossid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<UserSkill> getNpcSkillBySkillid(int npcid)
   {
     ArrayList list = null;
     String key = "getNpcSkillBySkillid|" + npcid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = FbDAO.getNpcSkillBySkillid(npcid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<Integer> getDifficulty(int bossid)
   {
     ArrayList list = null;
     String key = "getDifficulty|" + bossid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = FbDAO.getDifficulty(bossid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<FbMainBean> selectFbMainRand3()
   {
     String key = "selectFbMain";
     ArrayList list = FbDAO.selectFbMainRand3();
     if (list != null) {
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<FbMainBean> selectFbMain()
   {
     ArrayList list = null;
     String key = "selectFbMain";
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = FbDAO.selectFbMain();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<Integer> selectAllFbMainSiteId()
   {
     ArrayList list = null;
     String key = "selectAllFbMainSiteId";
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = FbDAO.selectAllFbMainSiteId();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<FbCaseBean> selectFbCase(int fbid)
   {
     ArrayList list = null;
     String key = "selectFbCase|" + fbid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = FbDAO.selectFbCase(fbid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static FbCaseBean selectFbCaseGoon(int rid, int fbid)
   {
     FbCaseBean fb = null;
     if (fbid == -1) {
       fb = FbDAO.selectFbCaseGoon(rid, fbid);
     } else {
       String key = "selectFbCaseGoon|" + rid + "|" + fbid;
       if ((fb = (FbCaseBean)FluctuantCache.getInstance().getCacheObject(key)) == null)
       {
         fb = FbDAO.selectFbCaseGoon(rid, fbid);
         FluctuantCache.getInstance().putCacheObject(key, fb);
       }
     }
     return fb;
   }
 
   public static FbCaseBean selectFbCaseByCid(int cid, int status)
   {
     FbCaseBean fb = null;
     String key = "selectFbCaseByCid|" + cid;
     if ((fb = (FbCaseBean)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       fb = FbDAO.selectFbCaseByCid(cid, status);
       FluctuantCache.getInstance().putCacheObject(key, fb);
     }
     return fb;
   }
 
   public static FbMainBean selectFbMainByFbid(int fbid)
   {
     FbMainBean fb = null;
     String key = "selectFbMainByFbid|" + fbid;
     if ((fb = (FbMainBean)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       fb = FbDAO.selectFbMainByFbid(fbid);
       FluctuantCache.getInstance().putCacheObject(key, fb);
     }
     return fb;
   }
 
   public static int ResetFbStatu()
   {
     return FbDAO.ResetFbStatu();
   }
 
   public static int UpdateFbStatu(ArrayList<FbMainBean> list)
   {
     return FbDAO.UpdateFbStatu(list);
   }
 
   public static int insertFbCase(FbCaseBean fb)
   {
     FluctuantCache.getInstance().terminateCacheObject("selectFbCaseByCid|" + fb.getCid());
     FluctuantCache.getInstance().terminateCacheObject("selectFbCase|" + fb.getFbid());
     return FbDAO.insertFbCase(fb);
   }
 
   public static int updateFbCase(String end, int cid, int fid)
   {
     FluctuantCache.getInstance().terminateCacheObject("selectFbCaseByCid|" + cid);
     FluctuantCache.getInstance().terminateCacheObject("selectFbCase|" + fid);
     return FbDAO.updateFbCase(end, cid);
   }
 
   public static int updateFbCasePlayerGoon(int cid, int rid, int status, int fbid) {
     FluctuantCache.getInstance().terminateCacheObject("FbCasePlayerBean|" + cid);
     FluctuantCache.getInstance().terminateCacheObject("selectFbCaseGoon|" + rid + "|" + fbid);
     FluctuantCache.getInstance().terminateCacheObject("selectRuningFb|" + rid);
     FluctuantCache.getInstance().terminateCacheObject("selectFbCPList|" + cid);
     return FbDAO.updateFbCasePlayerGoon(cid, rid, status);
   }
 
   public static int updateFbCasePlayerCloseCase(int rid, int fid)
   {
     FluctuantCache.getInstance().terminateCacheObject("selectFbCase|" + fid);
     FluctuantCache.getInstance().terminateCacheObject("selectFbCaseGoon|" + rid + "|" + fid);
     FluctuantCache.getInstance().terminateCacheObject("selectRuningFb|" + rid);
     return FbDAO.updateFbCasePlayerCloseCase(rid);
   }
 
   public static int insertFbCasePlayer(FbCasePlayerBean fb)
   {
     return FbDAO.insertFbCasePlayer(fb);
   }
 
   public static int deleteFbCasePlayer(int cid, int rid)
   {
     return FbDAO.deleteFbCasePlayer(cid, rid);
   }
 
   public static int deleteFbCase(int cid, int fid)
   {
     FluctuantCache.getInstance().terminateCacheObject("selectFbCase|" + fid);
     return FbDAO.deleteFbCase(cid);
   }
 
   public static ArrayList<Integer> selectFbCasePlayer(int cid)
   {
     ArrayList list = null;
     String key = "FbCasePlayerBean|" + cid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = FbDAO.selectFbCasePlayer(cid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static int fbIsopen(int cid)
   {
     return FbDAO.fbIsopen(cid);
   }
 
   public static int leftFbCasePlayer(int cid, int roleid)
   {
     return FbDAO.leftFbCasePlayer(cid, roleid);
   }
 
   public static FbJoinConBean selectFbJoinCon(int fbid)
   {
     FbJoinConBean fb = null;
     String key = "selectFbJoinCon|" + fbid;
     if ((fb = (FbJoinConBean)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       fb = FbDAO.selectFbJoinCon(fbid);
       FluctuantCache.getInstance().putCacheObject(key, fb);
     }
     return fb;
   }
 
   public static int updateFbPrize(int rid, int cid, int k)
   {
     FluctuantCache.getInstance().terminateCacheObject("selectFbPrize|" + rid);
     FluctuantCache.getInstance().terminateCacheObject("selectFbPrizeNumToday|" + rid);
     return FbDAO.updateFbPrize(rid, cid, k);
   }
   public static int updateFbPrize(int rid) {
     FluctuantCache.getInstance().terminateCacheObject("selectFbPrize|" + rid);
     FluctuantCache.getInstance().terminateCacheObject("selectFbPrizeNumToday|" + rid);
     return FbDAO.updateFbPrize(rid);
   }
 
   public static int updateFbPrize2(int rid, int cid)
   {
     FluctuantCache.getInstance().terminateCacheObject("selectFbPrize|" + rid);
     return FbDAO.updateFbPrize2(rid, cid);
   }
 
   public static FbFinishBean selectFbBossList(int fbid)
   {
     FbFinishBean fb = null;
     String key = "selectFbBossList|" + fbid;
     if ((fb = (FbFinishBean)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       fb = FbDAO.selectFbBossList(fbid);
       FluctuantCache.getInstance().putCacheObject(key, fb);
     }
     return fb;
   }
 
   public static int selectRuningFb(int rid)
   {
     int fbid = 0;
     String key = "selectRuningFb|" + rid;
     if (FluctuantCache.getInstance().getCacheObject(key) == null) {
       fbid = Integer.parseInt(FbDAO.selectRuningFb(rid));
       FluctuantCache.getInstance().putCacheObject(key, Integer.valueOf(fbid));
     } else {
       fbid = ((Integer)FluctuantCache.getInstance().getCacheObject(key)).intValue();
     }
     return fbid;
   }
 
   public static String selectFbType(int typeid)
   {
     String name = "";
     String key = "selectFbType|" + typeid;
     if (FluctuantCache.getInstance().getCacheObject(key) == null) {
       name = FbDAO.selectFbType(typeid);
       FluctuantCache.getInstance().putCacheObject(key, name);
     } else {
       name = (String)FluctuantCache.getInstance().getCacheObject(key);
     }
     return name;
   }
 
   public static int selectFbJoinNumToday(int rid)
   {
     int num = 0;
     String key = "selectFbJoinNumToday|" + rid;
     if (FluctuantCache.getInstance().getCacheObject(key) == null) {
       num = FbDAO.selectFbJoinNumToday(rid);
       FluctuantCache.getInstance().putCacheObject(key, Integer.valueOf(num));
     } else {
       num = ((Integer)FluctuantCache.getInstance().getCacheObject(key)).intValue();
     }
     return num;
   }
 
   public static int selectFbPrizeNumToday(int rid)
   {
     int num = 0;
     String key = "selectFbPrizeNumToday|" + rid;
     if (FluctuantCache.getInstance().getCacheObject(key) == null) {
       num = FbDAO.selectFbPrizeNumToday(rid);
       FluctuantCache.getInstance().putCacheObject(key, Integer.valueOf(num));
     } else {
       num = ((Integer)FluctuantCache.getInstance().getCacheObject(key)).intValue();
     }
     return num;
   }
 
   public static ArrayList<Integer> selectSiteList()
   {
     ArrayList list = null;
     String key = "selectSiteList";
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = FbDAO.selectSiteList();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<Integer> selectUserByRid(int rid)
   {
     ArrayList list = null;
     String key = "selectUserByRid|" + rid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = FbDAO.selectUserByRid(rid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static int selectCidByRid(int rid)
   {
     int cid = 0;
     String key = "selectCidByRid|" + rid;
     if (FluctuantCache.getInstance().getCacheObject(key) == null) {
       cid = FbDAO.selectCidByRid(rid);
       FluctuantCache.getInstance().putCacheObject(key, Integer.valueOf(cid));
     } else {
       cid = ((Integer)FluctuantCache.getInstance().getCacheObject(key)).intValue();
     }
     return cid;
   }
 
   public static int insertSorce(int cid, int rid, int npcid, int num, int score)
   {
     return FbDAO.insertSorce(cid, rid, npcid, num, score);
   }
 
   public static int updatePlayCaseScore(int cid, int rid, int score)
   {
     return FbDAO.updatePlayCaseScore(cid, rid, score);
   }
 
   public static ArrayList<Integer> selectSorceByNpcid(int npcid, int fbid)
   {
     ArrayList list = null;
     String key = "selectSorceByNpcid|" + npcid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = FbDAO.selectSorceByNpcid(npcid, fbid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static FbCasePlayerBean selectFbCasePlayerByRid(int rid, int status)
   {
     return FbDAO.selectFbCasePlayerByRid(rid, status);
   }
 
   public static int updatePlayerCase(int rid, int status, int fbid)
   {
     FluctuantCache.getInstance().terminateCacheObject("selectFbCaseGoon|" + rid + "|" + fbid);
     FluctuantCache.getInstance().terminateCacheObject("selectFbJoinNumToday|" + rid);
     FluctuantCache.getInstance().terminateCacheObject("selectRuningFb|" + rid);
     return FbDAO.updatePlayerCase(rid, status);
   }
 
   public static int selectPlayerCaseLose(int rid)
   {
     int num = 0;
     String key = "selectPlayerCaseLose|" + rid;
     if (FluctuantCache.getInstance().getCacheObject(key) == null) {
       num = FbDAO.selectPlayerCaseLose(rid);
       FluctuantCache.getInstance().putCacheObject(key, Integer.valueOf(num));
     } else {
       num = ((Integer)FluctuantCache.getInstance().getCacheObject(key)).intValue();
     }
     return num;
   }
 
   public static HashMap<Integer, FbCacheBean> selectAllGoonFb()
   {
     String key = "selectAllGoonFb";
     HashMap map = null;
     if ((map = (HashMap)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       map = FbDAO.selectAllGoonFb();
       FluctuantCache.getInstance().putCacheObject(key, map);
     }
     return map;
   }
 
   public static int selectPlayerCaseSite(int rid)
   {
     return FbDAO.selectPlayerCaseSite(rid);
   }
   public static int selectPlayerCaseSite(int rid, int cid) {
     return FbDAO.selectPlayerCaseSite(rid, cid);
   }
 
   public static int updateCaseEnd()
   {
     return FbDAO.updateCaseEnd();
   }
 
   public static int updateCasePlayerEnd()
   {
     return FbDAO.updateCasePlayerEnd();
   }
 
   public static HashMap<Integer, FbCaseBean> selectAllFbCase(int status)
   {
     return FbDAO.selectAllFbCase(status);
   }
 
   public static int updateFbCaseEnd(int cid, int status, String time, int fid)
   {
     FluctuantCache.getInstance().terminateCacheObject("selectFbCaseByCid|" + cid);
     FluctuantCache.getInstance().terminateCacheObject("selectFbCase|" + fid);
     return FbDAO.updateFbCaseEnd(cid, status, time);
   }
 
   public static int updateFbCasePlayerEnd(int cid)
   {
     return FbDAO.updateFbCasePlayerEnd(cid);
   }
 
   public static ArrayList<Integer> selectFbCasePlayerByCid(int cid)
   {
     return FbDAO.selectFbCasePlayerByCid(cid);
   }
 
   public static ArrayList<FbCasePlayerBean> selectFbCasePlayerByCid2(int cid)
   {
     ArrayList list = null;
     String key = "selectFbCPList|" + cid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = FbDAO.selectFbCasePlayerByCid2(cid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<FbCasePlayerBean> selectFbCasePlayerByCid3(int cid)
   {
     ArrayList list = null;
     String key = "selectFbSuccessList|" + cid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = FbDAO.selectFbCasePlayerByCid3(cid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static HashMap<Integer, FbMissionBean> selectFbMission(int fbid)
   {
     HashMap map = null;
     String key = "selectFbMission|" + fbid;
     if ((map = (HashMap)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       map = FbDAO.selectFbMission(fbid);
       FluctuantCache.getInstance().putCacheObject(key, map);
     }
     return map;
   }
 
   public static ArrayList<Integer> selectFbMissionIdFrist(int fbid)
   {
     ArrayList list = null;
     String key = "selectFbMissionIdFrist|" + fbid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = FbDAO.selectFbMissionIdFrist(fbid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<Integer> selectFbMissionIdSecond(int fbid)
   {
     ArrayList list = null;
     String key = "selectFbMissionIdSecond|" + fbid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = FbDAO.selectFbMissionIdSecond(fbid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<Integer> selectFbMissionId(int fbid)
   {
     ArrayList list = null;
     String key = "selectFbMissionId|" + fbid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = FbDAO.selectFbMissionId(fbid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static HashMap<Integer, FbMissionBean> selectFbMissionState(int cid)
   {
     return FbDAO.selectFbMissionState(cid);
   }
 
   public static int selectKillNum(int cid, int npcid)
   {
     int num = 0;
     String key = "selectKillNum|" + cid + "|" + npcid;
     if (FluctuantCache.getInstance().getCacheObject(key) == null)
     {
       num = FbDAO.selectKillNum(cid, npcid);
       FluctuantCache.getInstance().putCacheObject(key, Integer.valueOf(num));
     } else {
       num = Integer.parseInt(FluctuantCache.getInstance().getCacheObject(key));
     }
     return num;
   }
 
   public static ArrayList<FbFinishBean> selectFbPrizeType(int fbid, int lvl)
   {
     ArrayList list = null;
     String key = "selectFbPrizeType|" + fbid + "|" + lvl;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = FbDAO.selectFbPrizeType(fbid, lvl);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<FbFinishBean> selectAllFbPrizeType(int fbid)
   {
     ArrayList list = null;
     String key = "selectAllFbPrizeType|" + fbid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = FbDAO.selectAllFbPrizeType(fbid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<FbCasePlayerBean> selectFbPrize(int rid)
   {
     ArrayList list = null;
     String key = "selectFbPrize|" + rid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = FbDAO.selectFbPrize(rid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<Integer> selectSortByScore(int cid)
   {
     ArrayList list = null;
     String key = "selectSortByScore|" + cid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = FbDAO.selectSortByScore(cid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static int selectOpenSite(int cid, int siteid)
   {
     int re = 0;
     String key = "selectOpenSite|" + cid + "|" + siteid;
     if (FluctuantCache.getInstance().getCacheObject(key) == null)
     {
       re = FbDAO.selectOpenSite(cid, siteid);
       FluctuantCache.getInstance().putCacheObject(key, Integer.valueOf(re));
     } else {
       re = Integer.parseInt(FluctuantCache.getInstance().getCacheObject(key));
     }
     return re;
   }
 
   public static int insertOpenSite(int cid, int siteid)
   {
     FluctuantCache.getInstance().terminateCacheObject("selectOpenSite|" + cid + "|" + siteid);
     return FbDAO.insertOpenSite(cid, siteid);
   }
 
   public static int updatePlayerOrder(int order, int rid, int cid)
   {
     return FbDAO.updatePlayerOrder(order, rid, cid);
   }
 
   public static int selectKillNpcLog(int cid, int npcid)
   {
     return FbDAO.selectKillNpcLog(cid, npcid);
   }
 
   public static int insertKillNpcLog(int cid, int npcid)
   {
     return FbDAO.insertKillNpcLog(cid, npcid);
   }
 
   public static int updateKillNpcLog(int cid, int npcid)
   {
     return FbDAO.updateKillNpcLog(cid, npcid);
   }
 
   public static long saveFinishTime(int rid, int fbid, long time)
   {
     return FbDAO.saveFinishTime(rid, fbid, time);
   }
 
   public static ArrayList<Integer> selectAchievement(int rid, int fbid)
   {
     ArrayList list = null;
     String key = "selectAchievement|" + rid + "|" + fbid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = FbDAO.selectAchievement(rid, fbid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static int insertAchievement(int rid, int type, int fbid)
   {
     FluctuantCache.getInstance().terminateCacheObject("selectAchievement|" + rid + "|" + fbid);
     return FbDAO.insertAchievement(rid, type, fbid);
   }
 
   public static HashMap<Integer, FbMissionPrizeBean> selectMissionPrize(int fbid, int mid)
   {
     HashMap map = null;
     String key = "selectMissionPrize|" + fbid + "|" + mid;
     if ((map = (HashMap)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       map = FbDAO.selectMissionPrize(fbid, mid);
       FluctuantCache.getInstance().putCacheObject(key, map);
     }
     return map;
   }
 
   public static HashMap<Integer, FbLostBloodBean> selectLostBloodSite(int fbid)
   {
     HashMap map = null;
     String key = "selectLostBloodSite|" + fbid;
     if ((map = (HashMap)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       map = FbDAO.selectLostBloodSite(fbid);
       FluctuantCache.getInstance().putCacheObject(key, map);
     }
     return map;
   }
 
   public static ArrayList<FbLostBloodBean> selectLostBloodSiteList(int fbid) {
     ArrayList list = null;
     String key = "selectLostBloodSiteList|" + fbid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = FbDAO.selectLostBloodSiteList(fbid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static HashMap<Integer, String> selectSiteMsg(int fbid, int type)
   {
     HashMap map = null;
     String key = "selectSiteMsg|" + fbid + "|" + type;
     if ((map = (HashMap)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       map = FbDAO.selectSiteMsg(fbid, type);
       FluctuantCache.getInstance().putCacheObject(key, map);
     }
     return map;
   }
 
   public static FbCaseMission selectFbCaseMission(int c_id, int mid) {
     FbCaseMission fb = null;
     String key = "selectFbCaseMission|" + c_id + "|" + mid;
     if ((fb = (FbCaseMission)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       fb = FbDAO.selectFbCaseMission(c_id, mid);
       FluctuantCache.getInstance().putCacheObject(key, fb);
     }
     return fb;
   }
 
   public static HashMap<Integer, FightAIBean> selectFbNpcPointUp(int fbid, int npcid)
   {
     HashMap map = new HashMap();
     String key = "selectFbNpcPointUp|" + fbid + "|" + npcid;
     if ((map = (HashMap)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       map = FbDAO.selectFbNpcPointUp(fbid, npcid);
       FluctuantCache.getInstance().putCacheObject(key, map);
     }
     return map;
   }
 
   public static int selectFightNumByFbid(int fbid, int rid)
   {
     return FbDAO.selectFightNumByFbid(fbid, rid);
   }
 
   public static FbStealBean selectFbSteal(int fbid, int siteid)
   {
     FbStealBean fs = null;
     String key = "selectFbSteal|" + fbid + "|" + siteid;
     if ((fs = (FbStealBean)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       fs = FbDAO.selectFbSteal(fbid, siteid);
       FluctuantCache.getInstance().putCacheObject(key, fs);
     }
     return fs;
   }
 
   public static int getFBIDByMission(int mission_id)
   {
     Integer fb_id = null;
     String key = "getFBIDByMission" + mission_id;
     if ((fb_id = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       fb_id = Integer.valueOf(FbDAO.getFBIDByMission(mission_id));
       FluctuantCache.getInstance().putCacheObject(key, fb_id);
     }
     return fb_id.intValue();
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.FbLogic
 * JD-Core Version:    0.6.2
 */