 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.NPCBean;
 import com.game.xiyou.bean.NPCMercenary;
 import com.game.xiyou.bean.NpcSkill;
 import com.game.xiyou.bean.PlayerMercenary;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.Mercenary_DAO;
 import com.game.xiyou.fight.FightAtt;
 import com.game.xiyou.fight.FightBase;
 import com.game.xiyou.mtk.bean.ReqListBean;
 import com.mag8.cache.engine.FluctuantCache;
 import com.mag8.cache.engine.PermanentCache;
 import java.io.PrintStream;
 import java.util.ArrayList;
 import java.util.Random;
 
 public class Mercenary_Logic
 {
   public static final int MERCENARY_STATE_REST = 1;
   public static final int MERCENARY_STATE_FIGHT = 2;
 
   public static String employ(int role_id, int npc_id)
   {
     if (getPlayerMercenaryByNpcId(role_id, npc_id) != null)
     {
       return "您目前已经雇佣该神兵，不需要再次雇佣";
     }
 
     NPCMercenary bean = getNpcMercenaryByNpcId(npc_id);
     if (bean == null)
     {
       return "对不起，没有该神兵可以雇佣";
     }
 
     if (TempLogic.getUserRoleBuf(role_id).getLvl() < bean.getNeed_lvl())
     {
       return "对不起，雇佣该神兵需要达到" + bean.getNeed_lvl() + "级";
     }
 
     if (TempLogic.getUserGold(role_id) < bean.getGold())
     {
       return "对不起，雇佣该神兵需要" + bean.getGold() + "金砖，你目前金砖数量不够";
     }
 
     insertPlayerMercenary(role_id, npc_id);
     TempLogic.userAddGold(role_id, -bean.getGold(), 6, 0, 0);
     return "您已成功花费" + bean.getGold() + "金砖雇佣" + bean.getName();
   }
 
   public static ArrayList<NPCMercenary> getNpcMercenaryByLvl(int need_lvl)
   {
     ArrayList list = null;
     String key = "getNpcMercenaryByLvl|" + need_lvl;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null)
     {
       list = Mercenary_DAO.getNpcMercenaryByLvl(need_lvl);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static NPCMercenary getNpcMercenaryByNpcId(int npcid)
   {
     NPCMercenary bean = null;
     String key = "getNpcMercenaryByNpcId|" + npcid;
     if ((bean = (NPCMercenary)PermanentCache.getInstance().getCacheObject(key)) == null)
     {
       bean = Mercenary_DAO.getNpcMercenaryByNpcId(npcid);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static ArrayList<PlayerMercenary> getPlayerMercenaryNpcList(int roleid)
   {
     ArrayList list = null;
     String key = "getPlayerMercenaryNpcList|" + roleid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = Mercenary_DAO.getPlayerMercenaryNpcInfo(roleid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static PlayerMercenary getPlayerMercenaryFightingNpcInfo(int roleid)
   {
     PlayerMercenary bean = null;
     String key = "getPlayerMercenaryFightingNpcInfo|" + roleid;
     if ((bean = (PlayerMercenary)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       bean = Mercenary_DAO.getPlayerMercenaryFightingNpcInfo(roleid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static void updatePlayerMercenaryState(int roleid, int npcid, int state)
   {
     Mercenary_DAO.updatePlayerMercenaryState(roleid, npcid, state);
     FluctuantCache.getInstance().terminateCacheObject("getPlayerMercenaryNpcList|" + roleid);
     FluctuantCache.getInstance().terminateCacheObject("getPlayerMercenaryFightingNpcInfo|" + roleid);
   }
 
   public static void deleteExpireMercenary()
   {
     ArrayList list = Mercenary_DAO.getExpireMercenary();
     for (PlayerMercenary bean : list)
     {
       NPCBean npc = NPCLogic.getNpcInfo(bean.getNpcid());
       if (npc != null)
       {
         ChatLogic.addSystemMessage(bean.getRoleid(), "您雇佣的" + npc.getName() + "神兵期限已经到了，您可以找二郎神继续雇佣哦！");
       }
 
       FluctuantCache.getInstance().terminateCacheObject("getPlayerMercenaryNpcList|" + bean.getRoleid());
       FluctuantCache.getInstance().terminateCacheObject("getPlayerMercenaryFightingNpcInfo|" + bean.getRoleid());
     }
     Mercenary_DAO.deleteExpireMercenary();
   }
 
   public static boolean insertPlayerMercenary(int roleid, int npcid)
   {
     FluctuantCache.getInstance().terminateCacheObject("getPlayerMercenaryNpcList|" + roleid);
     FluctuantCache.getInstance().terminateCacheObject("getPlayerMercenaryFightingNpcInfo|" + roleid);
     return Mercenary_DAO.insertPlayerMercenary(roleid, npcid);
   }
 
   public static PlayerMercenary getPlayerMercenaryByNpcId(int roleid, int npcid)
   {
     return Mercenary_DAO.getPlayerMercenaryByNpcId(roleid, npcid);
   }
 
   public static void proc_fight_act(int side, int npc_id, ReqListBean req, FightBase fight)
   {
     NPCMercenary mercenary = getNpcMercenaryByNpcId(npc_id);
     if (mercenary == null)
     {
       System.out.println("MERCENARY DEBUG:Mercenary_Logic.proc_fight_act failed. npc id = " + npc_id);
       return;
     }
 
     Random rnd = new Random();
     int r = rnd.nextInt(100);
 
     int attackType = 1;
     if ((r > mercenary.getSkill_b()) && (r <= mercenary.getSkill_e()))
     {
       attackType = 1;
     }
     else if ((r > mercenary.getAttack_b()) && (r <= mercenary.getAttack_e()))
     {
       attackType = 2;
     }
     else if ((r > mercenary.getGoods_b()) && (r <= mercenary.getGoods_e()))
     {
       attackType = 3;
     }
 
     FightAtt rand_opp = fight.getRandOppSide(side);
     if (rand_opp == null)
     {
       System.out.println("MERCENARY DEBUG:Mercenary_Logic.proc_fight_act:get random opponent failed.");
       return;
     }
     if (attackType == 1)
     {
       ArrayList skill_list = NPCLogic.getMissionNpcSkillId(npc_id);
       if (skill_list != null)
       {
         for (NpcSkill skill : skill_list)
         {
           if ((r > skill.getBran()) && (r <= skill.getEran()))
           {
             req.setP1(rand_opp.getIndexID());
             req.setP3(rand_opp.getObjectType());
             req.setP2(2);
             req.setP4(skill.getSkillid());
             break;
           }
         }
       }
       else
       {
         req.setP1(rand_opp.getRoleid());
         req.setP3(rand_opp.getObjectType());
         req.setP2(1);
         req.setP4(0);
       }
     }
     else if (attackType == 2)
     {
       req.setP1(rand_opp.getIndexID());
       req.setP3(rand_opp.getObjectType());
       req.setP2(1);
       req.setP4(0);
     }
     else if (attackType == 3)
     {
       FightAtt fa = null;
       if (mercenary.getNpcid() == 1014)
       {
         fa = fight.getMySideMaxHurt(side);
         if (fa == null)
         {
           System.out.println("MERCENARY DEBUG:Mercenary_Logic.proc_fight_act:getMySideMaxHurt failed.");
           return;
         }
         req.setP1(fa.getRoleid());
         req.setP3(fa.getObjectType());
         req.setP2(3);
         req.setP4(14);
       }
       else
       {
         fa = fight.getRandMySide(side);
         if (fa == null)
         {
           System.out.println("MERCENARY DEBUG:Mercenary_Logic.proc_fight_act:getRandMySide failed.");
           return;
         }
         req.setP1(fa.getRoleid());
         req.setP3(fa.getObjectType());
         req.setP2(3);
         req.setP4(14);
       }
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.Mercenary_Logic
 * JD-Core Version:    0.6.2
 */