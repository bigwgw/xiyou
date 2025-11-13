 package com.game.xiyou.bean;
 
 public class NPCBean
 {
   private int npcid;
   private int type_id;
   private String name;
   private String descr;
   private String pic;
   private int lvl;
   private int re_alive_time;
   private int hp;
   private int hp_p;
   private int mp;
   private int mp_p;
   private int ap_p;
   private int sp_p;
   private int roletype;
   private int maxMp;
   private int sp;
   private int maxHp;
   private int ap_ini_min;
   private int sp_ini_min;
   private int mp_ini_min;
   private int hp_ini_min;
   private float czl;
   private float czl_ini_min;
   private int ap;
   private int ap_ini_max;
   private int sp_ini_max;
   private int mp_ini_max;
   private int hp_ini_max;
   private float czl_ini_max;
   private int resourceid;
   private int sort;
   private int base_npc_id = 0;
   private int best_id;
   private String content;
   private int x;
   private int y;
   private int fx;
   private int lastsite;
   private boolean fight;
   private long failtime;
   private int areaid;
   private int sceneid;
   private boolean fail;
   private int open_lvl;
   private int mission_npc_live_type;
   private int attackType;
   private int sex;
   private int header;
   private int AI;
   private int prompt;
   private int num;
   private int wood;
   private int xulie;
   private int fly_type = 0;
 
   private int attpoint = 0;
 
   public int getAttpoint() {
     return this.attpoint;
   }
 
   public void setAttpoint(int attpoint) {
     this.attpoint = attpoint;
   }
 
   public int getFly_type() {
     return this.fly_type;
   }
 
   public void setFly_type(int fly_type) {
     this.fly_type = fly_type;
   }
 
   public int getWood() {
     return this.wood;
   }
 
   public void setWood(int wood) {
     this.wood = wood;
   }
 
   public int getNum() {
     return this.num;
   }
 
   public void setNum(int num) {
     this.num = num;
   }
 
   public int getPrompt() {
     return this.prompt;
   }
 
   public void setPrompt(int prompt) {
     this.prompt = prompt;
   }
 
   public int getAI() {
     return this.AI;
   }
 
   public void setAI(int ai) {
     this.AI = ai;
   }
 
   public int getAttackType() {
     return this.attackType;
   }
 
   public void setAttackType(int attackType) {
     this.attackType = attackType;
   }
 
   public int getHeader()
   {
     return this.header;
   }
 
   public void setHeader(int header) {
     this.header = header;
   }
 
   public void setFailtime(long failtime) {
     this.failtime = failtime;
   }
 
   public int getSex() {
     return this.sex;
   }
 
   public void setSex(int sex) {
     this.sex = sex;
   }
 
   public int getNpcid()
   {
     return this.npcid;
   }
 
   public int getType_id() {
     return this.type_id;
   }
 
   public String getName() {
     return this.name;
   }
 
   public String getDescr() {
     return this.descr;
   }
 
   public String getPic() {
     return this.pic;
   }
 
   public int getLvl() {
     return this.lvl;
   }
 
   public int getRe_alive_time() {
     return this.re_alive_time;
   }
 
   public int getHp() {
     return this.hp;
   }
 
   public int getHp_p() {
     return this.hp_p;
   }
 
   public int getMp() {
     return this.mp;
   }
 
   public int getMp_p() {
     return this.mp_p;
   }
 
   public int getAp_p() {
     return this.ap_p;
   }
 
   public int getSp_p() {
     return this.sp_p;
   }
 
   public int getDf() {
     return this.hp_p * 2;
   }
 
   public int getRoletype()
   {
     return this.roletype;
   }
 
   public int getSp()
   {
     return this.sp;
   }
 
   public int getMaxMp() {
     return this.maxMp;
   }
 
   public int getMaxHp() {
     return this.maxHp;
   }
 
   public int getAp_ini_min()
   {
     return this.ap_ini_min;
   }
 
   public int getSp_ini_min()
   {
     return this.sp_ini_min;
   }
 
   public int getMp_ini_min()
   {
     return this.mp_ini_min;
   }
 
   public int getHp_ini_min()
   {
     return this.hp_ini_min;
   }
 
   public float getCzl() {
     return this.czl;
   }
 
   public float getCzl_ini_min()
   {
     return this.czl_ini_min;
   }
 
   public int getAp()
   {
     return this.ap;
   }
 
   public int getAp_ini_max()
   {
     return this.ap_ini_max;
   }
 
   public int getSp_ini_max()
   {
     return this.sp_ini_max;
   }
 
   public int getMp_ini_max()
   {
     return this.mp_ini_max;
   }
 
   public int getHp_ini_max()
   {
     return this.hp_ini_max;
   }
 
   public float getCzl_ini_max()
   {
     return this.czl_ini_max;
   }
 
   public int getSort() {
     return this.sort;
   }
 
   public void setNpcid(int npcid)
   {
     this.npcid = npcid;
   }
 
   public void setType_id(int type_id) {
     this.type_id = type_id;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public void setDescr(String descr) {
     this.descr = descr;
   }
 
   public void setPic(String pic) {
     this.pic = pic;
   }
 
   public void setLvl(int lvl) {
     this.lvl = lvl;
   }
 
   public void setRe_alive_time(int re_alive_time) {
     this.re_alive_time = re_alive_time;
   }
 
   public void setHp(int hp) {
     this.hp = hp;
   }
 
   public void setHp_p(int hp_p) {
     this.hp_p = hp_p;
   }
 
   public void setMp(int mp) {
     this.mp = mp;
   }
 
   public void setMp_p(int mp_p) {
     this.mp_p = mp_p;
   }
 
   public void setAp_p(int ap_p) {
     this.ap_p = ap_p;
   }
 
   public void setSp_p(int sp_p) {
     this.sp_p = sp_p;
   }
 
   public void setRoletype(int roletype)
   {
     this.roletype = roletype;
   }
 
   public void setMaxHp(int maxHp) {
     this.maxHp = maxHp;
   }
 
   public void setMaxMp(int maxMp) {
     this.maxMp = maxMp;
   }
 
   public void setSp(int sp)
   {
     this.sp = sp;
   }
 
   public void setAp_ini_min(int ap_ini_min)
   {
     this.ap_ini_min = ap_ini_min;
   }
 
   public void setSp_ini_min(int sp_ini_min)
   {
     this.sp_ini_min = sp_ini_min;
   }
 
   public void setMp_ini_min(int mp_ini_min)
   {
     this.mp_ini_min = mp_ini_min;
   }
 
   public void setHp_ini_min(int hp_ini_min)
   {
     this.hp_ini_min = hp_ini_min;
   }
 
   public void setCzl(float czl) {
     this.czl = czl;
   }
 
   public void setCzl_ini_min(float czl_ini_min)
   {
     this.czl_ini_min = czl_ini_min;
   }
 
   public void setAp(int ap)
   {
     this.ap = ap;
   }
 
   public void setAp_ini_max(int ap_ini_max)
   {
     this.ap_ini_max = ap_ini_max;
   }
 
   public void setSp_ini_max(int sp_ini_max)
   {
     this.sp_ini_max = sp_ini_max;
   }
 
   public void setMp_ini_max(int mp_ini_max)
   {
     this.mp_ini_max = mp_ini_max;
   }
 
   public void setHp_ini_max(int hp_ini_max)
   {
     this.hp_ini_max = hp_ini_max;
   }
 
   public void setCzl_ini_max(float czl_ini_max)
   {
     this.czl_ini_max = czl_ini_max;
   }
 
   public void setSort(int sort) {
     this.sort = sort;
   }
 
   public int getBest_id() {
     return this.best_id;
   }
 
   public void setBest_id(int best_id) {
     this.best_id = best_id;
   }
 
   public int getBase_npc_id() {
     return this.base_npc_id;
   }
 
   public int getLastsite() {
     return this.lastsite;
   }
 
   public boolean isFight()
   {
     return this.fight;
   }
 
   public long getFailtime() {
     return this.failtime;
   }
 
   public int getAreaid() {
     return this.areaid;
   }
 
   public int getSceneid() {
     return this.sceneid;
   }
 
   public void setBase_npc_id(int base_npc_id) {
     this.base_npc_id = base_npc_id;
   }
 
   public void setLastsite(int lastsite) {
     this.lastsite = lastsite;
   }
 
   public void setFight(boolean fight)
   {
     this.fight = fight;
   }
 
   public void setFailtime() {
     this.failtime = System.currentTimeMillis();
   }
 
   public void setAreaid(int areaid) {
     this.areaid = areaid;
   }
 
   public void setSceneid(int sceneid) {
     this.sceneid = sceneid;
   }
 
   public void setFail(boolean fail) {
     this.fail = fail;
   }
 
   public boolean isFail() {
     return this.fail;
   }
 
   public int getOpen_lvl() {
     return this.open_lvl;
   }
 
   public int getMission_npc_live_type() {
     return this.mission_npc_live_type;
   }
 
   public void setOpen_lvl(int open_lvl) {
     this.open_lvl = open_lvl;
   }
 
   public void setMission_npc_live_type(int mission_npc_live_type) {
     this.mission_npc_live_type = mission_npc_live_type;
   }
 
   public int getX() {
     return this.x;
   }
 
   public void setX(int x) {
     this.x = x;
   }
 
   public int getY() {
     return this.y;
   }
 
   public void setY(int y) {
     this.y = y;
   }
 
   public int getResourceid() {
     return this.resourceid;
   }
 
   public void setResourceid(int resourceid) {
     this.resourceid = resourceid;
   }
 
   public String getContent() {
     return this.content;
   }
 
   public void setContent(String content) {
     this.content = content;
   }
 
   public int getFx() {
     return this.fx;
   }
 
   public void setFx(int fx) {
     this.fx = fx;
   }
 
   public int getXulie() {
     return this.xulie;
   }
 
   public void setXulie(int xulie) {
     this.xulie = xulie;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.NPCBean
 * JD-Core Version:    0.6.2
 */