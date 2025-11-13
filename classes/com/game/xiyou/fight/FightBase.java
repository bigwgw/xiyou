 package com.game.xiyou.fight;
 
 import com.game.xiyou.bean.FightQueue;
import com.game.xiyou.bean.SiteBean;
import com.game.xiyou.bean.UserRole;
import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.logic.SanGuoLogic;
import com.game.xiyou.logic.TempLogic;
import com.game.xiyou.logic.User;
import com.game.xiyou.manager.Session;
import com.game.xiyou.mtk.logic.MTK_Logic;
import com.game.xiyou.sky_module.SanguoRequest;
import com.game.xiyou.sky_module.SanguoResponse;

import java.io.PrintStream;
 import java.util.ArrayList;
 import java.util.Enumeration;
 import java.util.Hashtable;
 import java.util.List;
 import java.util.Random;
 
 public abstract class FightBase
 {
   protected int leadPlayer1;
   protected int leadPlayer2;
   protected int bet;
   protected int fightid;
   protected int isinsert;
   protected static Random rd = new Random();
   protected static long intervalTime = 80000L;
   protected Hashtable players;
   protected Hashtable corteges;
   protected Hashtable corteges_base;
   protected Hashtable change_corteges;
   protected ArrayList<Integer> cortegeid_base;
   protected Hashtable<Integer, Integer> change_oldcid;
   protected long lastfighttime;
   protected Hashtable playerAttack;
   protected Hashtable cortegeAttack;
   protected Hashtable teamKey;
   protected ArrayList<Integer> playerid;
   protected ArrayList<Integer> cortegeid;
   protected ArrayList<Integer> playerside;
   protected ArrayList<Integer> cortegeside;
   protected ArrayList<Integer> fightcortegedi;
   protected String key;
   protected int site;
   protected int bout;
   protected boolean fighting;
   private boolean forceOver;
   protected ArrayList<FightQueue> fightqueue;
   protected int[] fightqueueindex;
   protected Hashtable userShowInfo;
   protected int fightMode = 0;
   public static final int SINGLE_MODE = 0;
   public static final int TEAM_MODE = 1;
   public static final int PLAYER_PK_MODE = 2;
   public static final int TEAM_PK_MODE = 3;
   public static final int CORTEGES_PK = 6;
   public static final int CORTEGES_TEAM_PK = 7;
   public static final int MISSION_NPC = 10;
   private int pk_type = 0;
   public static final int QC = 11;
   public static final int ARENAPK = 12;
   public static final int PLUNDER = 16;
   public static final int SECT_PK = 17;
   public static final int SECT_QUALIFY_PK = 18;
   public static final int DUEL = 19;
   public static final int CHIBI = 20;
   public static final int JGDY_ZD = 21;
   public static final int JGDY_ZB = 22;
   public static final int JGDY_TY = 23;
   public static final int ACT11_TY = 23;
   public static final int ZL = 28;
   public int appearYuanshen = 0;
   public int alsoAlive = 0;
 
   public int setNewCortegesCount = 0;
 
   public int choose_mode = 0;
 
   public int haschange = 0;
 
   public boolean aiUsedHDWL = false;
   public Hashtable<String, String> aiBoutUseGoodsObject = new Hashtable();
   public Hashtable<String, String> aiBoutSmcgObject = new Hashtable();
   public Hashtable<String, String> aiBoutChdjObject = new Hashtable();
 
   public Hashtable<Integer, Integer> rolertn = new Hashtable();
   protected int teamid;
   public boolean isFirstMissionNpcFight;
   protected int rtn_act;
 
   public void setRolertn(int roleid, int rtnact)
   {
     this.rolertn.put(Integer.valueOf(roleid), Integer.valueOf(rtnact));
   }
 
   public int getRtn_act()
   {
     return this.rtn_act;
   }
 
   public void setRtn_act(int rtn_act) {
     this.rtn_act = rtn_act;
   }
 
   public int getTeamid() {
     return this.teamid;
   }
 
   public void setTeamid(int teamid) {
     this.teamid = teamid;
   }
 
   public FightBase(int site, int fightMode) {
     this.site = site;
     this.key = FightSessionManager.putBoutFight(this);
     this.players = new Hashtable();
     this.corteges = new Hashtable();
     this.userShowInfo = new Hashtable();
     this.playerAttack = new Hashtable();
     this.cortegeAttack = new Hashtable();
     this.playerid = new ArrayList();
     this.playerside = new ArrayList();
     this.cortegeid = new ArrayList();
     this.cortegeside = new ArrayList();
     this.fightcortegedi = new ArrayList();
     this.fightMode = fightMode;
     setLastFightTime();
   }
 
   public void setTeamKey(String key, int side) {
     if (this.teamKey == null) {
       this.teamKey = new Hashtable();
     }
     this.teamKey.put(key, Integer.valueOf(side));
   }
 
   public void addFightCortegeID(int cortegeid) {
     this.fightcortegedi.add(Integer.valueOf(cortegeid));
   }
 
   public boolean isFightCortege(int cortegeid)
   {
     for (Integer id : this.fightcortegedi) {
       if (id.intValue() == cortegeid) {
         return true;
       }
     }
     return false;
   }
 
   public void addPlayer(FightAtt player, int side) {
     if (player != null) {
       this.players.put(Integer.valueOf(player.getRoleid()), player);
       this.playerid.add(Integer.valueOf(player.getRoleid()));
       this.playerside.add(Integer.valueOf(side));
       player.setObjectSide(side);
       this.playerAttack.put(Integer.valueOf(player.getRoleid()), Boolean.valueOf(false));
       player.setFightManager(this);
 
       if (player.getSid() != null)
         User.setFightKey(player.getSid(), this.key);
     }
   }
 
   public void addCortege(FightAtt cortege, int side)
   {
     if (cortege != null) {
       addFightCortegeID(cortege.getRoleid());
       this.corteges.put(Integer.valueOf(cortege.getRoleid()), cortege);
       this.cortegeid.add(Integer.valueOf(cortege.getRoleid()));
       this.cortegeside.add(Integer.valueOf(side));
       cortege.setObjectSide(side);
       this.cortegeAttack.put(Integer.valueOf(cortege.getRoleid()), Boolean.valueOf(false));
       cortege.setFightManager(this);
     }
   }
 
   public void updateCortege(FightAtt newcortege, int replacer, FightAtt newcortege_base) {
     if (newcortege != null)
       for (int i = 0; i < this.cortegeid.size(); i++) {
         int id = ((Integer)this.cortegeid.get(i)).intValue();
         if (id == replacer) {
           this.corteges.remove(Integer.valueOf(id));
           this.corteges_base.remove(Integer.valueOf(id));
           this.cortegeAttack.remove(Integer.valueOf(id));
           this.cortegeid.set(i, Integer.valueOf(newcortege.getRoleid()));
           this.cortegeid_base.set(i, Integer.valueOf(newcortege.getRoleid()));
           this.corteges.put(Integer.valueOf(newcortege.getRoleid()), newcortege);
           this.corteges_base.put(Integer.valueOf(newcortege.getRoleid()), newcortege);
           this.cortegeAttack.put(Integer.valueOf(newcortege.getRoleid()), Boolean.valueOf(true));
           newcortege.setFightManager(this);
           newcortege.setObjectSide(((Integer)this.cortegeside.get(i)).intValue());
           addFightCortegeID(newcortege.getRoleid());
           addChange_corteges(newcortege_base);
           int oldid = getChange_oldcid(replacer);
           if (oldid != 0) {
             if (this.change_oldcid == null) break;
             this.change_oldcid.remove(Integer.valueOf(replacer));
             addChange_oldcid(replacer, newcortege.getRoleid()); break;
           }
 
           addChange_oldcid(replacer, newcortege.getRoleid());
 
           break;
         }
       }
   }
 
   public boolean setPlayerAttack(int roleid, int attObject, int attObjectType, int atttype, int attid)
   {
     if ((!this.fighting) && (!isFightend())) {
       if ((atttype == 2) && (attid == 0)) {
         atttype = 1;
       }
       FightAtt player = (FightAtt)this.players.get(Integer.valueOf(roleid));
       if (player != null) {
         player.setAttObjectType(attObjectType);
         player.setAttObject(attObject);
         player.setAttType(atttype);
         player.setAttId(attid);
         this.playerAttack.put(Integer.valueOf(roleid), Boolean.valueOf(true));
       }
 
       return startFighting();
     }
     return false;
   }
 
   public boolean setCortegeAttack(int roleid, int attObject, int attObjectType, int atttype, int attid)
   {
     if ((!this.fighting) && (!isFightend())) {
       FightAtt cortege = getMyTurnCortege(roleid);
       if (cortege != null) {
         cortege.setAttObjectType(attObjectType);
         cortege.setAttObject(attObject);
         if ((atttype == 4) || (atttype == 7)) {
           atttype = 1;
         }
         cortege.setAttType(atttype);
         cortege.setAttId(attid);
         this.cortegeAttack.put(Integer.valueOf(cortege.getRoleid()), Boolean.valueOf(true));
       }
 
       return startFighting();
     }
     return false;
   }
 
   public boolean isCortegeAttack(int cortegeid) {
     if (this.cortegeAttack.get(Integer.valueOf(cortegeid)) == null) {
       return false;
     }
     return ((Boolean)this.cortegeAttack.get(Integer.valueOf(cortegeid))).booleanValue();
   }
 
   public boolean isPlayerAttack(int userid)
   {
     if (this.playerAttack.get(Integer.valueOf(userid)) == null) {
       return false;
     }
     return ((Boolean)this.playerAttack.get(Integer.valueOf(userid))).booleanValue();
   }
 
   public void sort(ArrayList<FightQueue> queue)
   {
     this.fightqueueindex = new int[queue.size()];
     int[] spTeamp = new int[queue.size()];
     for (int i = 0; i < queue.size(); i++) {
       this.fightqueueindex[i] = i;
       spTeamp[i] = ((FightQueue)queue.get(i)).getSp();
     }
 
     for (int i = 0; i < queue.size(); i++)
       for (int j = 0; j < queue.size() - i - 1; j++)
         if (spTeamp[j] > spTeamp[(j + 1)]) {
           int temp = this.fightqueueindex[j];
           this.fightqueueindex[j] = this.fightqueueindex[(j + 1)];
           this.fightqueueindex[(j + 1)] = temp;
           temp = spTeamp[j];
           spTeamp[j] = spTeamp[(j + 1)];
           spTeamp[(j + 1)] = temp;
         }
   }
 
   public void changeQueueSp(int type, int id, int sp)
   {
     for (int i = this.fightqueueindex.length - 1; i >= 0; i--) {
       FightQueue queue = (FightQueue)this.fightqueue.get(this.fightqueueindex[i]);
       if ((queue != null) && 
         (queue.getType() == type) && (queue.getKey() == id))
       {
         queue.setSp(sp + rd.nextInt(10));
       }
     }
   }
 
   public void queueReSort()
   {
     int queueSize = this.fightqueueindex.length;
     int[] spTeamp = new int[queueSize];
     for (int i = 0; i < queueSize; i++) {
       spTeamp[i] = ((FightQueue)this.fightqueue.get(this.fightqueueindex[i])).getSp();
     }
     for (int i = 0; i < queueSize; i++) {
       for (int j = 0; j < queueSize - i - 1; j++) {
         if ((((FightQueue)this.fightqueue.get(this.fightqueueindex[j])).isDone()) || (((FightQueue)this.fightqueue.get(this.fightqueueindex[(j + 1)])).isDone())) {
           break;
         }
         if (spTeamp[j] > spTeamp[(j + 1)]) {
           int temp = this.fightqueueindex[j];
           this.fightqueueindex[j] = this.fightqueueindex[(j + 1)];
           this.fightqueueindex[(j + 1)] = temp;
           temp = spTeamp[j];
           spTeamp[j] = spTeamp[(j + 1)];
           spTeamp[(j + 1)] = temp;
         }
       }
     }
 
     systemQuesIndex();
   }
 
   public void systemQuesIndex()
   {
   }
 
   public int getQueuePos(int type, int id)
   {
     try {
       if (this.fightqueueindex != null) {
         for (int i = this.fightqueueindex.length - 1; i >= 0; i--) {
           FightQueue queue = (FightQueue)this.fightqueue.get(this.fightqueueindex[i]);
           if ((queue != null) && 
             (queue.getType() == type) && (queue.getKey() == id))
             return this.fightqueueindex.length - i;
         }
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     return 0;
   }
 
   public boolean isFightend() {
     return (!isPlayerAlive()) && (!isCortegeAlive());
   }
 
   public void setLastFightTime() {
     this.lastfighttime = System.currentTimeMillis();
   }
 
   public long getMarginTime()
   {
     return (intervalTime - (System.currentTimeMillis() - this.lastfighttime)) / 1000L;
   }
 
   public boolean isPlayerFlee()
   {
     boolean a = true;
     for (Integer userid : this.playerid) {
       FightAtt att = (FightAtt)this.players.get(userid);
       if ((att != null) && (!att.isFlee())) {
         a = false;
         break;
       }
     }
     return a;
   }
 
   public boolean isPlayerAlive()
   {
     boolean a = false;
     for (Integer userid : this.playerid) {
       FightAtt att = (FightAtt)this.players.get(userid);
       if ((att != null) && (att.isAlive())) {
         a = true;
         break;
       }
     }
     return a;
   }
 
   public boolean isCortegeAlive()
   {
     boolean a = false;
     for (Integer cortege : this.cortegeid) {
       FightAtt att = (FightAtt)this.corteges.get(cortege);
 
       if ((att != null) && 
         (!att.isMercenary()))
       {
         if ((att != null) && (att.isAlive())) {
           a = true;
           break;
         }
       }
     }
     return a;
   }
 
   public boolean isMyTurn(int userid)
   {
     if ((!isFightend()) && (!this.fighting))
     {
       FightAtt att = (FightAtt)this.players.get(Integer.valueOf(userid));
       if ((att != null) && (att.isFight()) && (!att.isFlee()) && 
         (!isPlayerAttack(userid))) {
         return true;
       }
     }
 
     return false;
   }
 
   public boolean isLock(int userid) {
     if ((!isFightend()) && (!this.fighting)) {
       checkTimeOut();
       FightAtt att = (FightAtt)this.players.get(Integer.valueOf(userid));
       if ((att != null) && (att.isFight()) && (!att.isFlee())) {
         return att.isLock();
       }
     }
     return true;
   }
 
   public Hashtable getPlayers()
   {
     return this.players;
   }
 
   public Hashtable getCorteges() {
     return this.corteges;
   }
 
   public ArrayList<Integer> getCortegeID() {
     return this.cortegeid;
   }
 
   public Hashtable getTeamKey() {
     return this.teamKey;
   }
 
   public int getBout() {
     return this.bout;
   }
 
   public int[] getFightqueueindex() {
     return this.fightqueueindex;
   }
 
   public ArrayList getFightqueue() {
     return this.fightqueue;
   }
 
   public int getFightMode() {
     return this.fightMode;
   }
 
   public void nextBout() {
     this.bout += 1;
   }
 
   public String getKey()
   {
     return this.key;
   }
 
   public void setSite(int site) {
     this.site = site;
   }
 
   public void setForceOver(boolean forceOver) {
     this.forceOver = forceOver;
   }
 
   public int getSite() {
     return this.site;
   }
 
   public boolean isForceOver() {
     return this.forceOver;
   }
 
   public FightAtt getPlayer(int roleid)
   {
     return (FightAtt)this.players.get(Integer.valueOf(roleid));
   }
 
   public int getPlayerSide(int roleid) {
     FightAtt player = (FightAtt)this.players.get(Integer.valueOf(roleid));
     if (player != null) {
       return player.getObjectSide();
     }
     return -1;
   }
 
   public String getMyShowInfo(int roleid) {
     String str = null;
     if (this.userShowInfo.containsKey(Integer.valueOf(roleid))) {
       str = (String)this.userShowInfo.get(Integer.valueOf(roleid));
       clearMyShowInfo(roleid);
     }
     return str;
   }
 
   public void clearMyShowInfo(int roleid) {
     this.userShowInfo.remove(Integer.valueOf(roleid));
   }
 
   public void addUserShowInfo(String content, int roleid) {
     for (Integer userid : this.playerid) {
       FightAtt att = (FightAtt)this.players.get(userid);
       if ((att != null) && (att.getRoleid() == roleid)) {
         this.userShowInfo.put(Integer.valueOf(att.getRoleid()), content);
         break;
       }
     }
   }
 
   public void addUserShowInfo(String content, int objectSide, int roleid) {
     for (Integer userid : this.playerid) {
       FightAtt att = (FightAtt)this.players.get(userid);
       if ((att != null) && (att.getRoleid() != roleid) && (att.getObjectSide() == objectSide))
         this.userShowInfo.put(Integer.valueOf(att.getRoleid()), content);
     }
   }
 
   public boolean isQc()
   {
     return this.pk_type == 11;
   }
 
   public void init()
   {
     for (int i = 0; i < this.playerid.size(); i++) {
       int userid = ((Integer)this.playerid.get(i)).intValue();
       FightAtt player = (FightAtt)this.players.get(Integer.valueOf(userid));
       if (player == null) {
         this.playerid.remove(i);
         this.playerside.remove(i);
         i--;
       } else if (player.isFlee())
       {
         User.setFightKey(player.getSid(), "");
       } else {
         player.setMulDf(0);
         if (!player.isAlive()) {
           player.clearAllSkillType();
         }
 
       }
 
     }
 
     for (int i = 0; i < this.cortegeid.size(); i++) {
       int id = ((Integer)this.cortegeid.get(i)).intValue();
       FightAtt cortege = (FightAtt)this.corteges.get(Integer.valueOf(id));
       if (cortege == null) {
         this.cortegeid.remove(i);
         this.cortegeside.remove(i);
 
         i--;
       } else if ((cortege != null) && (!cortege.isAlive())) {
         if (cortege != null) {
           cortege.clearAllSkillType();
         }
         this.cortegeAttack.remove(Integer.valueOf(id));
         this.cortegeid.remove(i);
         this.cortegeside.remove(i);
         this.corteges.remove(Integer.valueOf(id));
 
         FightAtt player = (FightAtt)this.players.get(Integer.valueOf(cortege.getMasterId()));
         if ((player != null) && 
           (!player.isFight())) {
           this.playerAttack.remove(Integer.valueOf(cortege.getMasterId()));
           this.players.remove(Integer.valueOf(cortege.getMasterId()));
 
           User.setFightKey(player.getSid(), "");
         }
 
         i--;
       } else if ((cortege != null) && (cortege.isDelete())) {
         cortege.clearAllSkillType();
         this.cortegeAttack.remove(Integer.valueOf(id));
         this.cortegeid.remove(i);
         this.cortegeside.remove(i);
         this.corteges.remove(Integer.valueOf(id));
         i--;
       }
 
     }
 
     this.playerAttack.clear();
     this.cortegeAttack.clear();
     this.fightqueue = null;
     this.fightqueueindex = null;
     this.fighting = false;
     setLastFightTime();
 
     addSortQueue();
 
     addlogs();
   }
 
   public void addlogs() {
     if (isFigthboutOver()) {
       FightAtt att = getPlayer(this.leadPlayer1);
       switch (this.fightMode) {
       case 0:
       case 1:
         SanGuoLogic.insertFightLogs(this.leadPlayer1, this.leadPlayer2, 5, (att != null) && (att.isAlive()) && (!att.isFlee()) ? 1 : 0, this.bet);
         break;
       case 2:
       case 3:
         if (isQc())
           SanGuoLogic.insertFightLogs(this.leadPlayer1, this.leadPlayer2, 3, (att != null) && (att.isAlive()) && (!att.isFlee()) ? 1 : 0, this.bet);
         else if (!isArenaPk())
         {
           if (!isPlunder())
           {
             if (!isSectPk())
             {
               if (!isSectQualifyPk())
               {
                 if (!isDuel())
                 {
                   if (!isChiBi())
                   {
                     if (!isJgdyZd())
                     {
                       if (!isJgdyTy())
                       {
                         if (!isAct11())
                         {
                           if (!isJgdyZb())
                           {
                             SanGuoLogic.insertFightLogs(this.leadPlayer1, this.leadPlayer2, 1, (att != null) && (att.isAlive()) && (!att.isFlee()) ? 1 : 0, this.bet);
                           }
                         }
                       }
                     }
                   }
                 }
               }
             }
           }
         }
         break;
       case 6:
       case 7:
         SanGuoLogic.insertFightLogs(this.leadPlayer1, this.leadPlayer2, 2, (att != null) && (att.isAlive()) && (!att.isFlee()) ? 1 : 0, this.bet);
       case 4:
       case 5:
       }
     }
   }
 
   public int getLeadPlayer1() { return this.leadPlayer1; }
 
   public int getLeadPlayer2()
   {
     return this.leadPlayer2;
   }
 
   public void setLeadPlayer1(int leadPlayer1) {
     this.leadPlayer1 = leadPlayer1;
   }
 
   public void setLeadPlayer2(int leadPlayer2) {
     this.leadPlayer2 = leadPlayer2;
   }
 
   public void setBet(int bet) {
     this.bet = bet;
   }
 
   public void setPk_type(int pk_type)
   {
     this.pk_type = pk_type;
   }
 
   public int getBet()
   {
     return this.bet;
   }
 
   public boolean isPkMissionNpc() {
     return this.pk_type == 10;
   }
 
   public boolean isChiBi() {
     return this.pk_type == 20;
   }
 
   public boolean isJgdyZd() {
     return this.pk_type == 21;
   }
 
   public boolean isJgdyZb() {
     return this.pk_type == 22;
   }
 
   public boolean isJgdyTy() {
     return this.pk_type == 23;
   }
 
   public boolean isAct11() {
     return this.pk_type == 23;
   }
 
   public boolean isDuel() {
     return this.pk_type == 19;
   }
 
   public boolean isArenaPk() {
     return this.pk_type == 12;
   }
 
   public boolean isSectPk() {
     return this.pk_type == 17;
   }
 
   public boolean isSectQualifyPk() {
     return this.pk_type == 18;
   }
 
   public boolean isPlunder() {
     return this.pk_type == 16;
   }
 
   public int getRandCortegeAttObject() {
     for (Integer id : this.cortegeid) {
       FightAtt cortege = (FightAtt)this.corteges.get(id);
       if (cortege.isAlive()) {
         return id.intValue();
       }
     }
     return -1;
   }
 
   public int getRandOtherSideCortegeAttObject(int myside) {
     for (Integer id : this.cortegeid) {
       FightAtt cortege = (FightAtt)this.corteges.get(id);
       if ((cortege.getObjectSide() != myside) && (cortege.isAlive())) {
         return id.intValue();
       }
     }
     return -1;
   }
 
   public int getRandOtherSidePlayerAttObject(int myside) {
     for (int i = 0; i < this.playerid.size(); i++) {
       int userid = ((Integer)this.playerid.get(i)).intValue();
       FightAtt player = (FightAtt)this.players.get(Integer.valueOf(userid));
       if ((player.getObjectSide() != myside) && (player.isAlive())) {
         return userid;
       }
     }
     return -1;
   }
 
   public int getRandPlayerAttObject() {
     for (int i = 0; i < this.playerid.size(); i++) {
       int userid = ((Integer)this.playerid.get(i)).intValue();
       FightAtt player = (FightAtt)this.players.get(Integer.valueOf(userid));
       if (player.isAlive()) {
         return userid;
       }
     }
     return -1;
   }
 
   public abstract int gerRandAliveNpcIndex();
 
   public abstract void addNpc(FightAtt paramFightAtt);
 
   public abstract boolean isNpcFail();
 
   public abstract boolean startFighting();
 
   public abstract boolean isFigthboutOver();
 
   public abstract void addSortQueue();
 
   public abstract void checkTimeOut();
 
   public abstract ArrayList getNpcs();
 
   public abstract void setFastFightAttack(int paramInt);
 
   public abstract boolean allowCatch();
 
   public abstract FightAtt getNpc(int paramInt);
 
   public int getMissionNpcId() {
     return 0;
   }
 
   public String getMissionNpcName() {
     return "";
   }
 
   public int getPkWiner() {
     FightAtt att = getPlayer(this.leadPlayer1);
     FightAtt att2 = getPlayer(this.leadPlayer2);
     int winer = 0;
     Session ses = Session.getSession(att.getSid());
     Session ses2 = Session.getSession(att2.getSid());
     if(ses!=null&&ses.getAttribute("zhandou_chaoshi_time")!=null) {
    	 winer=this.leadPlayer2;
    	 return winer;
     }else if(ses2!=null&&ses2.getAttribute("zhandou_chaoshi_time")!=null) {
    	 winer=this.leadPlayer1;
    	 return winer;
     }
     if ((att != null) && (att.isAlive()) && (!att.isFlee()))
       winer = this.leadPlayer1;
     else {
       for (int i = 0; i < this.cortegeid.size(); i++) {
         int id = ((Integer)this.cortegeid.get(i)).intValue();
         FightAtt cortege = (FightAtt)this.corteges.get(Integer.valueOf(id));
         if ((cortege != null) && (cortege.getMasterId() == this.leadPlayer1) && 
           (cortege.isFight()) && (cortege.isAlive()) && (!cortege.isFlee())) {
           winer = this.leadPlayer1;
           break;
         }
       }
     }
     if (winer == 0) {
       winer = this.leadPlayer2;
     }
     return winer;
   }
 
   public FightAtt getTurnCortege(int roleid) {
     if ((!isFightend()) && (!this.fighting))
     {
       return getMyTurnCortege(roleid);
     }
     return null;
   }
 
   public FightAtt getMyTurnCortege(int roleid) {
     if ((!isFightend()) && (!this.fighting)) {
       for (int i = 0; i < this.cortegeid.size(); i++) {
         int id = ((Integer)this.cortegeid.get(i)).intValue();
         FightAtt cortege = (FightAtt)this.corteges.get(Integer.valueOf(id));
         if ((cortege != null) && (cortege.getMasterId() == roleid) && 
           (cortege.isFight()) && (cortege.isAlive()) && (!cortege.isFlee()) && 
           (!isCortegeAttack(id))) {
           return cortege;
         }
       }
     }
 
     return null;
   }
 
   public int getMyFightCortegeCount(int roleid)
   {
     int count = 0;
     for (int i = 0; i < this.cortegeid.size(); i++) {
       int id = ((Integer)this.cortegeid.get(i)).intValue();
       FightAtt cortege = (FightAtt)this.corteges.get(Integer.valueOf(id));
       if ((cortege != null) && (cortege.getMasterId() == roleid) && (cortege.isFight()) && (cortege.isAlive()) && (!cortege.isFlee())) {
         count++;
       }
     }
     return count;
   }
 
   public int getFightid() {
     return this.fightid;
   }
 
   public void setFightid(int fightid) {
     this.fightid = fightid;
   }
 
   public int getIsinsert() {
     return this.isinsert;
   }
 
   public void setIsinsert(int isinsert) {
     this.isinsert = isinsert;
   }
 
   public Hashtable getCorteges_base() {
     return this.corteges_base;
   }
 
   public void setCorteges_base(Hashtable corteges_base)
   {
     this.corteges_base = new Hashtable(corteges_base);
   }
 
   public int getAppearYuanshen()
   {
     return this.appearYuanshen;
   }
 
   public void setAppearYuanshen(int appearYuanshen) {
     this.appearYuanshen = appearYuanshen;
   }
 
   public int getAlsoAlive() {
     return this.alsoAlive;
   }
 
   public void setAlsoAlive(int alsoAlive) {
     this.alsoAlive = alsoAlive;
   }
 
   public int getSetNewCortegesCount() {
     return this.setNewCortegesCount;
   }
 
   public void setSetNewCortegesCount(int setNewCortegesCount) {
     this.setNewCortegesCount = setNewCortegesCount;
   }
 
   public ArrayList<Integer> getCortegeid_base() {
     return this.cortegeid_base;
   }
 
   public void setCortegeid_base(ArrayList<Integer> cortegeidBase) {
     this.cortegeid_base = new ArrayList(cortegeidBase);
   }
 
   public int getChoose_mode() {
     return this.choose_mode;
   }
 
   public void setChoose_mode(int chooseMode) {
     this.choose_mode = chooseMode;
   }
 
   public int getHaschange() {
     return this.haschange;
   }
 
   public void setHaschange(int haschange) {
     this.haschange = haschange;
   }
 
   public FightAtt getRandOppSide(int my_side)
   {
     return null;
   }
 
   public FightAtt getMySideMaxHurt(int my_side)
   {
     FightAtt fa = null;
     int max_hurt = 0;
     int cur_hurt = 0;
 
     if ((isFightend()) || (this.fighting))
     {
       return null;
     }
 
     for (Enumeration e = this.players.elements(); e.hasMoreElements(); )
     {
       FightAtt player = (FightAtt)e.nextElement();
       if (player == null)
       {
         System.out.println("FIGHT DEBUG:FightBase.getMySideMaxHur:walk players failed.");
       }
       else if (player.getObjectSide() == my_side)
       {
         if (player.isAlive())
         {
           cur_hurt = player.getMaxHp() - player.getHp();
           if (cur_hurt >= max_hurt)
           {
             max_hurt = cur_hurt;
             fa = player;
           }
         }
       }
     }
     for (Enumeration e = this.corteges.elements(); e.hasMoreElements(); )
     {
       FightAtt cortege = (FightAtt)e.nextElement();
       if (cortege == null)
       {
         System.out.println("FIGHT DEBUG:FightBase.getMySideMaxHur:walk players failed.");
       }
       else if (cortege.getObjectSide() == my_side)
       {
         if (cortege.isAlive())
         {
           cur_hurt = cortege.getMaxHp() - cortege.getHp();
           if (cur_hurt >= max_hurt)
           {
             max_hurt = cur_hurt;
             fa = cortege;
           }
         }
       }
     }
     return fa;
   }
 
   public FightAtt getRandMySide(int my_side)
   {
     if ((isFightend()) || (this.fighting))
     {
       return null;
     }
 
     List fa_list = new ArrayList();
     for (Enumeration e = this.players.elements(); e.hasMoreElements(); )
     {
       FightAtt player = (FightAtt)e.nextElement();
       if (player == null)
       {
         System.out.println("FIGHT DEBUG:FightBase.getRandMySide:walk players failed.");
       }
       else if (player.getObjectSide() == my_side)
       {
         fa_list.add(player);
       }
     }
     for (Enumeration e = this.corteges.elements(); e.hasMoreElements(); )
     {
       FightAtt cortege = (FightAtt)e.nextElement();
       if (cortege == null)
       {
         System.out.println("FIGHT DEBUG:FightBase.getRandMySide:walk players failed.");
       }
       else if (cortege.getObjectSide() == my_side)
       {
         if (cortege.isAlive())
         {
           fa_list.add(cortege);
         }
       }
     }
     Random rnd = new Random();
     int r = rnd.nextInt(fa_list.size());
 
     return (FightAtt)fa_list.get(r);
   }
 
   public int getWrCount(int roleid) {
     int count = 0;
     FightAtt temp = (FightAtt)this.players.get(Integer.valueOf(roleid));
     if ((temp != null) && (temp.getBaseRoletype() == 2)) {
       count++;
     }
     for (int i = 0; i < this.cortegeid.size(); i++) {
       int id = ((Integer)this.cortegeid.get(i)).intValue();
       temp = (FightAtt)this.corteges.get(Integer.valueOf(id));
       if ((temp != null) && (temp.getMasterId() == roleid) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && (temp.getBaseRoletype() == 2)) {
         count++;
       }
     }
     return count;
   }
 
   public int getChange_oldcid(int cid) {
     int id = 0;
     if ((this.change_oldcid != null) && 
       (this.change_oldcid.get(Integer.valueOf(cid)) != null)) {
       id = ((Integer)this.change_oldcid.get(Integer.valueOf(cid))).intValue();
     }
 
     return id;
   }
 
   public Hashtable getChange_oldcids() {
     return this.change_oldcid;
   }
 
   public void addChange_oldcid(int oldcid, int newcid) {
     if (this.change_oldcid == null) {
       this.change_oldcid = new Hashtable();
       this.change_oldcid.put(Integer.valueOf(oldcid), Integer.valueOf(newcid));
     } else {
       this.change_oldcid.put(Integer.valueOf(oldcid), Integer.valueOf(newcid));
     }
   }
 
   public void addChange_corteges(FightAtt cFatt) {
     if (this.change_corteges == null) {
       this.change_corteges = new Hashtable();
       this.change_corteges.put(Integer.valueOf(cFatt.getRoleid()), cFatt);
     } else {
       if (this.change_corteges.get(Integer.valueOf(cFatt.getRoleid())) != null) {
         this.change_corteges.remove(Integer.valueOf(cFatt.getRoleid()));
       }
       this.change_corteges.put(Integer.valueOf(cFatt.getRoleid()), cFatt);
     }
   }
 
   public Hashtable getChange_corteges() {
     return this.change_corteges;
   }
 
   public void setChange_corteges(Hashtable changeCorteges) {
     this.change_corteges = changeCorteges;
   }
 
   public boolean isZLFight()
   {
     return this.pk_type == 28;
   }
 
   public void savePowerFightInfo() {
     RoleDAO.savePowerFightInfo(this.fightMode, this.site, this.bout, this.fightid);
   }
 
   public void checkZLAttack() {
     if ((!this.fighting) && (!isFightend())) {
       for (Integer userid : this.playerid) {
         FightAtt att = (FightAtt)this.players.get(userid);
         if ((att != null) && (!isPlayerAttack(att.getRoleid())) && 
           (att.isZLRole())) {
           int[] a = FightLogic.attackZLFight(att, this.players, this.corteges);
           att.setAttObjectType(a[1]);
           att.setAttObject(a[0]);
           att.setAttType(a[2]);
           att.setAttId(a[3]);
           this.playerAttack.put(Integer.valueOf(att.getRoleid()), Boolean.valueOf(true));
         }
       }
       for (int i = 0; i < this.cortegeid.size(); i++) {
         FightAtt cortege = (FightAtt)this.corteges.get(this.cortegeid.get(i));
         if ((cortege != null) && (!isCortegeAttack(cortege.getRoleid())) && 
           (cortege.isZLRole())) {
           int[] a = FightLogic.attackZLFight(cortege, this.players, this.corteges);
           cortege.setAttObjectType(a[1]);
           cortege.setAttObject(a[0]);
           cortege.setAttType(a[2]);
           cortege.setAttId(a[3]);
           this.cortegeAttack.put(Integer.valueOf(cortege.getRoleid()), Boolean.valueOf(true));
         }
       }
     }
   }
   public void checkCSAttack() {
	     if ((!this.fighting) && (!isFightend())) {
	       for (Integer userid : this.playerid) {
	         FightAtt att = (FightAtt)this.players.get(userid);
	         String sid = Session.getSession(userid).getSid();
             final Session ses = Session.getSessionBySid(sid);
	         if ((att != null) && (!isPlayerAttack(att.getRoleid())) && (((Integer) ses.getAttribute("zhandou_chaoshi_time")).longValue()>0)) {
	                     Session session = null;
	                     boolean a = false;
	                     session = Session.getSessionBySid(att.getSid());
	                     if (session != null) {
	                         session.removeAttribute("fightlogs");
	                     }
	                     int id = this.getRandOtherSidePlayerAttObject(att.getObjectSide());
	                     if (id > 0) {
	                         this.setPlayerAttack(userid, id, 1, 1, 0);
	                     }
	                     else {
	                         id = this.getRandOtherSideCortegeAttObject(att.getObjectSide());
	                         if (id > 0) {
	                            this.setPlayerAttack(userid, id, 2, 1, 0);
	                         }
	                     }
	                     for (int i = 0; i < this.cortegeid.size(); ++i) {
	                         final int cortege = this.cortegeid.get(i);
	                         final FightAtt att1 = (FightAtt) this.corteges.get(cortege);
	                         if (att1.isAlive() && !this.isCortegeAttack(att1.getRoleid())) {
	                             int id2 = this.getRandOtherSidePlayerAttObject(att1.getObjectSide());
	                             if (id2 > 0) {
	                                 a = this.setCortegeAttack(att1.getMasterId(), id2, 1, 1, 0);
	                             }
	                             else {
	                                 id2 = this.getRandOtherSideCortegeAttObject(att1.getObjectSide());
	                                 if (id2 > 0) {
	                                     a = this.setCortegeAttack(att1.getMasterId(), id2, 2, 1, 0);
	                                 }
	                             }
	                             if (a) {
	                                 break;
	                             }
	                         }
	                     } 
	         }
	       }
	     }
	   }
   
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.fight.FightBase
 * JD-Core Version:    0.6.2
 */