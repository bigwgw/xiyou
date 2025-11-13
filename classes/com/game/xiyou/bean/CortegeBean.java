 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class CortegeBean
 {
   private int id;
   private int roleid;
   private String name;
   private String cname;
   private int roletype;
   private int exp;
   private int lvl;
   private int hp;
   private int hp_p;
   private int mp;
   private int mp_p;
   private int ap_p;
   private int sp_p;
   private String point_type;
   private int attpoint;
   private String creation_date;
   private Date creation_date_time = new Date();
   private float czl;
   private float max_czl;
   private float min_czl;
   private int max_hp;
   private int min_hp;
   private int max_mp;
   private int min_mp;
   private int max_ap;
   private int min_ap;
   private int max_sp;
   private int min_sp;
   private int zcd;
   private int mqd;
   private int npc_id;
   private String descr;
   private String pic;
   private int sp_ini;
   private int hp_ini;
   private int mp_ini;
   private int ap_ini;
   private int sort;
   private int baseRoletype;
   private int state;
   private int modeid;
   private boolean isZhen = false;
   private int pos;
   private int default_attack_type;
   private int npc_base_id;
   private int header;
   private int sex;
   private String headerpic;
   private int isbest;
   private int resourceid;
   private int wood;
   private int upgrade_npc_id;
   private int untake;
 
   public int getMax_hp()
   {
     return this.max_hp;
   }
 
   public void setMax_hp(int maxHp) {
     this.max_hp = maxHp;
   }
 
   public int getMin_hp() {
     return this.min_hp;
   }
 
   public void setMin_hp(int minHp) {
     this.min_hp = minHp;
   }
 
   public int getMax_mp() {
     return this.max_mp;
   }
 
   public void setMax_mp(int maxMp) {
     this.max_mp = maxMp;
   }
 
   public int getMin_mp() {
     return this.min_mp;
   }
 
   public void setMin_mp(int minMp) {
     this.min_mp = minMp;
   }
 
   public int getMax_ap() {
     return this.max_ap;
   }
 
   public void setMax_ap(int maxAp) {
     this.max_ap = maxAp;
   }
 
   public int getMin_ap() {
     return this.min_ap;
   }
 
   public void setMin_ap(int minAp) {
     this.min_ap = minAp;
   }
 
   public int getMax_sp() {
     return this.max_sp;
   }
 
   public void setMax_sp(int maxSp) {
     this.max_sp = maxSp;
   }
 
   public int getMin_sp() {
     return this.min_sp;
   }
 
   public void setMin_sp(int minSp) {
     this.min_sp = minSp;
   }
 
   public int getUntake() {
     return this.untake;
   }
 
   public void setUntake(int untake) {
     this.untake = untake;
   }
 
   public float getMax_czl() {
     return this.max_czl;
   }
 
   public void setMax_czl(float maxCzl) {
     this.max_czl = maxCzl;
   }
 
   public float getMin_czl() {
     return this.min_czl;
   }
 
   public void setMin_czl(float minCzl) {
     this.min_czl = minCzl;
   }
 
   public int getUpgrade_npc_id() {
     return this.upgrade_npc_id;
   }
 
   public void setUpgrade_npc_id(int upgrade_npc_id) {
     this.upgrade_npc_id = upgrade_npc_id;
   }
 
   public int getWood() {
     return this.wood;
   }
 
   public void setWood(int wood) {
     this.wood = wood;
   }
 
   public int getResourceid() {
     return this.resourceid;
   }
 
   public void setResourceid(int resourceid) {
     this.resourceid = resourceid;
   }
 
   public int getId() {
     return this.id;
   }
 
   public int getRoleid()
   {
     return this.roleid;
   }
 
   public String getName() {
     return this.name;
   }
 
   public int getRoletype()
   {
     return this.roletype;
   }
 
   public int getExp() {
     return this.exp;
   }
 
   public int getLvl() {
     return this.lvl;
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
 
   public int getAp_p()
   {
     return this.ap_p;
   }
 
   public int getSp_p()
   {
     return this.sp_p;
   }
 
   public int getDf() {
     return this.hp_p * 2;
   }
 
   public int getAttpoint() {
     return this.attpoint;
   }
 
   public String getCreation_date() {
     return this.creation_date;
   }
 
   public float getCzl()
   {
     return this.czl;
   }
 
   public int getZcd()
   {
     return this.zcd;
   }
 
   public int getMqd() {
     return this.mqd;
   }
 
   public int getNpc_id() {
     return this.npc_id;
   }
 
   public String getDescr() {
     return this.descr;
   }
 
   public String getPic() {
     return this.pic;
   }
 
   public int getSp_ini() {
     return this.sp_ini;
   }
 
   public int getHp_ini() {
     return this.hp_ini;
   }
 
   public int getMp_ini() {
     return this.mp_ini;
   }
 
   public int getAp_ini() {
     return this.ap_ini;
   }
 
   public int getSort() {
     return this.sort;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public void setRoleid(int roleid)
   {
     this.roleid = roleid;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public void setRoletype(int roletype)
   {
     this.roletype = roletype;
   }
 
   public void setExp(int exp) {
     this.exp = exp;
   }
 
   public void setLvl(int lvl) {
     this.lvl = lvl;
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
 
   public void setAp_p(int ap_p)
   {
     this.ap_p = ap_p;
   }
 
   public void setSp_p(int sp_p) {
     this.sp_p = sp_p;
   }
 
   public void setAttpoint(int attpoint)
   {
     this.attpoint = attpoint;
   }
 
   public void setCreation_date(String creation_date) {
     this.creation_date = creation_date;
   }
 
   public void setCzl(float czl) {
     this.czl = czl;
   }
 
   public void setZcd(int zcd) {
     this.zcd = zcd;
   }
 
   public void setMqd(int mqd) {
     this.mqd = mqd;
   }
 
   public void setNpc_id(int npc_id) {
     this.npc_id = npc_id;
   }
 
   public void setDescr(String descr) {
     this.descr = descr;
   }
 
   public void setPic(String pic) {
     this.pic = pic;
   }
 
   public void setSp_ini(int sp_ini) {
     this.sp_ini = sp_ini;
   }
 
   public void setHp_ini(int hp_ini) {
     this.hp_ini = hp_ini;
   }
 
   public void setMp_ini(int mp_ini) {
     this.mp_ini = mp_ini;
   }
 
   public void setAp_ini(int ap_ini) {
     this.ap_ini = ap_ini;
   }
 
   public void setSort(int sort) {
     this.sort = sort;
   }
 
   public int getState() {
     return this.state;
   }
 
   public int getPos() {
     return this.pos;
   }
 
   public int getDefault_attack_type() {
     return this.default_attack_type;
   }
 
   public void setState(int state) {
     this.state = state;
   }
 
   public void setPos(int pos) {
     this.pos = pos;
   }
 
   public void setDefault_attack_type(int default_attack_type) {
     this.default_attack_type = default_attack_type;
   }
 
   public boolean isZhen() {
     return this.isZhen;
   }
 
   public void setZhen(boolean isZhen) {
     this.isZhen = isZhen;
   }
 
   public int getNpc_base_id() {
     return this.npc_base_id;
   }
 
   public void setNpc_base_id(int npc_base_id) {
     this.npc_base_id = npc_base_id;
   }
 
   public Date getCreation_date_time() {
     return this.creation_date_time;
   }
 
   public int getSex() {
     return this.sex;
   }
 
   public int getHeader() {
     return this.header;
   }
 
   public void setHeader(int header)
   {
     this.header = header;
   }
 
   public String getHeaderpic() {
     return this.headerpic;
   }
 
   public int getIsbest() {
     return this.isbest;
   }
 
   public void setCreation_date_time(Date creation_date_time) {
     this.creation_date_time = creation_date_time;
   }
 
   public void setSex(int sex) {
     this.sex = sex;
   }
 
   public void setHeaderpic(String headerpic) {
     this.headerpic = headerpic;
   }
 
   public void setIsbest(int isbest) {
     this.isbest = isbest;
   }
 
   public int get_lost_time()
   {
     if (this.npc_id == 1166)
     {
       int lt = 0;
       Date now = new Date();
       Date lost_D = new Date(this.creation_date_time.getYear(), this.creation_date_time.getMonth(), this.creation_date_time.getDate() + 2);
 
       long all_t = lost_D.getTime() - this.creation_date_time.getTime();
       long now_t = now.getTime() - this.creation_date_time.getTime();
 
       lt = (int)((all_t - now_t) / 3600000L);
 
       if (lt < 1) return 1;
 
       return lt;
     }
 
     return -99;
   }
 
   public String getCname()
   {
     return this.cname;
   }
 
   public void setCname(String cname) {
     this.cname = cname;
   }
 
   public int getBaseRoletype() {
     return this.roletype % 10;
   }
 
   public void setBaseRoletype(int baseRoletype) {
     this.baseRoletype = baseRoletype;
   }
 
   public int getModeid() {
     return this.modeid;
   }
 
   public void setModeid(int modeid) {
     this.modeid = modeid;
   }
 
   public String getPoint_type() {
     return this.point_type;
   }
 
   public void setPoint_type(String point_type) {
     this.point_type = point_type;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.CortegeBean
 * JD-Core Version:    0.6.2
 */