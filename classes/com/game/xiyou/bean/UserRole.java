 package com.game.xiyou.bean;
 
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.db.SanGuoDAO;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.User;
 import com.mag8.cache.engine.PermanentCache;
 import java.util.ArrayList;
 import java.util.Date;
 
 public class UserRole
 {
   private int npc_id;
   private int sort;
   private int id;
   private int userid;
   private String name;
   private String up_name;
   private int silver;
   private int gold;
   private int roletype;
   private int sex;
   private int homeplace;
   private int exp;
   private int lvl;
   private int title;
   private int hp;
   private int hp_p;
   private int mp;
   private int mp_p;
   private int ap_p;
   private int sp_p;
   private String point_type;
   private int weight;
   private int cortege;
   private int honour;
   private int corps;
   private int house;
   private int showimg;
   private int showdilog;
   private int showhelp;
   private int attpoint;
   private int bag_grid;
   private String creation_date;
   private int housesite;
   private int relive_site;
   private int default_skill;
   private int header;
   private String titleName;
   private int pk_flag;
   private int spouse;
   private int exploit;
   private String officialname;
   private int danaotiangong_mode;
   private int day_last_act_time = 0;
   private int jl_times = 0;
   private int arm_id;
   private int modeid;
   private int default_attack_type;
   private int default_hp_goods;
   private int default_mp_goods;
   private int distinction;
   private int hyd;
   private int p_role_id;
   private int p_pay_count;
   private int x = 100;
   private int y = 100;
   private int default_skill_1;
   private int skillnum;
   private int act_time_min;
   private int wb_count;
   private String password;
   private String temppassword;
   private String password_verify;
   private String password_verify_title;
   private int killnum;
   private String last_logon;
   private String password_time;
   private int resourceid;
   private String sitename;
   private int max_hp;
   private int max_mp;
   private int ap;
   private int sp;
   private int df;
   private int max_weight;
   private int mymode;
   private String basename = "";
   private int mis_mode;
   private int sinew;
   private int sub_sinew;
   private int today_fight_c;
   private int today_use_tld;
   private int today_use_swtld;
   private int today_get_sinew;
   Date creation_date_t = new Date();
 
   private int today_goods = 0;
 
   private long last_goods_time = 0L;
   private int scene_show_num;
   private int wood;
   private int mr_t_rid = 0;
 
   private int charm = 0;
 
   private ArrayList<Contacts> recent_contacts_list = null;
 
   private int new_online_jl = 0;
   private float czl;
   private int hp_ini;
   private int base_npc_id;
   private int pos;
   private int power;
   private int sq_type;
   private int bd_silver;
   private int bs_switch;
   private boolean need_updata_Weight = false;
   private int upgrade_npc_id;
   private int show_player_horse;
   private String upgrade_date;
   private int sinew_button = 0;
 
   private int data_button = 0;
 
   public int getPower()
   {
     return this.power;
   }
 
   public void setPower(int power) {
     this.power = power;
   }
 
   public String getUpgrade_date()
   {
     return this.upgrade_date;
   }
 
   public void setUpgrade_date(String upgrade_date) {
     this.upgrade_date = upgrade_date;
   }
 
   public int getShow_player_horse() {
     return this.show_player_horse;
   }
 
   public void setShow_player_horse(int showPlayerHorse) {
     this.show_player_horse = showPlayerHorse;
   }
 
   public int getSinew_button() {
     return this.sinew_button;
   }
 
   public void setSinew_button(int sinewButton) {
     this.sinew_button = sinewButton;
   }
 
   public int getData_button()
   {
     return this.data_button;
   }
 
   public void setData_button(int dataButton) {
     this.data_button = dataButton;
   }
 
   public int getUpgrade_npc_id() {
     return this.upgrade_npc_id;
   }
 
   public void setUpgrade_npc_id(int upgradeNpcId) {
     this.upgrade_npc_id = upgradeNpcId;
   }
 
   public boolean isNeed_updata_Weight() {
     return this.need_updata_Weight;
   }
 
   public void setNeed_updata_Weight(boolean need_updata_Weight) {
     this.need_updata_Weight = need_updata_Weight;
   }
 
   public int getMr_t_rid() {
     return this.mr_t_rid;
   }
 
   public void setMr_t_rid(int mr_t_rid) {
     this.mr_t_rid = mr_t_rid;
   }
 
   public long getLast_goods_time() {
     return this.last_goods_time;
   }
 
   public void setLast_goods_time(long last_goods_time) {
     this.last_goods_time = last_goods_time;
   }
 
   public int getId() {
     return this.id;
   }
 
   public int getP_pay_count() {
     return this.p_pay_count;
   }
 
   public void setP_pay_count(int p_pay_count) {
     this.p_pay_count = p_pay_count;
   }
 
   public int getP_role_id() {
     return this.p_role_id;
   }
 
   public void setP_role_id(int p_role_id) {
     this.p_role_id = p_role_id;
   }
 
   public int getUserid()
   {
     return this.userid;
   }
 
   public String getName() {
     return this.name;
   }
 
   public int getSilver() {
     return this.silver;
   }
 
   public int getGold() {
     return this.gold;
   }
 
   public int getRoletype()
   {
     return this.roletype;
   }
 
   public int getBaseRoletype()
   {
     return this.roletype % 10;
   }
 
   public boolean isBoy() {
     if (this.sex == 1) {
       return true;
     }
     return false;
   }
 
   public int getSex() {
     return this.sex;
   }
 
   public int getHomeplace() {
     return this.homeplace;
   }
 
   public int getExp() {
     return this.exp;
   }
 
   public int getLvl() {
     return this.lvl;
   }
 
   public int getTitle() {
     return this.title;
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
 
   public int getMaxWeight() {
     int bag_w = 0;
     bag_w = Goods_Logic.getMyBag_Wei(this.id);
 
     return (this.ap_p + User.getRoleArmingAp_p(this.id)) * 2 + 50 + bag_w;
   }
 
   public int getWeight() {
     return this.weight;
   }
 
   public int getCortege() {
     return this.cortege;
   }
 
   public int getHonour() {
     return this.honour;
   }
 
   public int getCorps() {
     return this.corps;
   }
 
   public int getHouse() {
     return this.house;
   }
 
   public int getShowimg() {
     return this.showimg;
   }
 
   public int getShowdilog() {
     return this.showdilog;
   }
 
   public int getAttpoint()
   {
     return this.attpoint;
   }
 
   public int getBag_grid() {
     return this.bag_grid;
   }
 
   public String getCreation_date() {
     return this.creation_date;
   }
 
   public int getHousesite() {
     return this.housesite;
   }
 
   public int getRelive_site() {
     return this.relive_site;
   }
 
   public int getDefault_skill() {
     return this.default_skill;
   }
 
   public String getTitleName() {
     return this.titleName;
   }
 
   public int getPk_flag() {
     return this.pk_flag;
   }
 
   public int getSpouse() {
     return this.spouse;
   }
 
   public int getExploit() {
     return this.exploit;
   }
 
   public String getOfficialname() {
     return this.officialname;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public void setUserid(int userid)
   {
     this.userid = userid;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public void setSilver(int silver) {
     this.silver = silver;
   }
 
   public void setGold(int gold) {
     this.gold = gold;
   }
 
   public void setRoletype(int roletype) {
     this.roletype = roletype;
   }
 
   public void setSex(int sex) {
     this.sex = sex;
   }
 
   public void setHomeplace(int homeplace) {
     this.homeplace = homeplace;
   }
 
   public void setExp(int exp) {
     this.exp = exp;
   }
 
   public void setLvl(int lvl) {
     this.lvl = lvl;
   }
 
   public void setTitle(int title) {
     this.title = title;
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
 
   public void setSp_p(int sp_p)
   {
     this.sp_p = sp_p;
   }
 
   public void setWeight(int weight)
   {
     this.weight = weight;
   }
 
   public void setCortege(int cortege) {
     this.cortege = cortege;
   }
 
   public void setHonour(int honour) {
     this.honour = honour;
   }
 
   public void setCorps(int corps) {
     this.corps = corps;
   }
 
   public void setHouse(int house) {
     this.house = house;
   }
 
   public void setShowimg(int showimg) {
     this.showimg = showimg;
   }
 
   public void setShowdilog(int showdilog) {
     this.showdilog = showdilog;
   }
 
   public void setAttpoint(int attpoint)
   {
     this.attpoint = attpoint;
   }
 
   public void setBag_grid(int bag_grid) {
     this.bag_grid = bag_grid;
   }
 
   public void setCreation_date(String creation_date) {
     this.creation_date = creation_date;
   }
 
   public void setHousesite(int housesite) {
     this.housesite = housesite;
   }
 
   public void setRelive_site(int relive_site) {
     this.relive_site = relive_site;
   }
 
   public void setDefault_skill(int default_skill) {
     this.default_skill = default_skill;
   }
 
   public void setTitleName(String titleName)
   {
     this.titleName = titleName;
   }
 
   public void setPk_flag(int pk_flag) {
     this.pk_flag = pk_flag;
   }
 
   public void setSpouse(int spouse) {
     this.spouse = spouse;
   }
 
   public void setExploit(int exploit) {
     this.exploit = exploit;
   }
 
   public void setOfficialname(String officialname) {
     this.officialname = officialname;
   }
 
   public int getDay_last_act_time() {
     return this.day_last_act_time;
   }
 
   public void setDay_last_act_time(int day_act_time) {
     this.day_last_act_time = day_act_time;
   }
 
   public int getJl_times() {
     return this.jl_times;
   }
 
   public int getDefault_attack_type() {
     return this.default_attack_type;
   }
 
   public int getDefault_hp_goods() {
     return this.default_hp_goods;
   }
 
   public int getDefault_mp_goods() {
     return this.default_mp_goods;
   }
 
   public void setJl_times(int jl_times) {
     this.jl_times = jl_times;
   }
 
   public void setDefault_attack_type(int default_attack_type) {
     this.default_attack_type = default_attack_type;
   }
 
   public void setDefault_hp_goods(int default_hp_goods) {
     this.default_hp_goods = default_hp_goods;
   }
 
   public void setDefault_mp_goods(int default_mp_goods) {
     this.default_mp_goods = default_mp_goods;
   }
 
   public int getHyd() {
     return this.hyd;
   }
 
   public void setHyd(int hyd) {
     this.hyd = hyd;
   }
 
   public int getDistinction() {
     this.distinction = 0;
     String key = "getDistinctionStandard";
     Integer standard = Integer.valueOf(0);
     if ((standard = (Integer)PermanentCache.getInstance().getCacheObject(
       key)) == null) {
       standard = Integer.valueOf(RoleDAO.getDistinctionStandardDAO());
       PermanentCache.getInstance().putCacheObject(key, standard);
     }
     int temp = standard.intValue() - getLvl();
     if (temp <= 10)
       this.distinction = 1;
     else if ((temp > 10) && (temp <= 20))
       this.distinction = 2;
     else if ((temp > 20) && (temp <= 30)) {
       this.distinction = 3;
     }
     return this.distinction;
   }
 
   public int getDefault_skill_1() {
     return this.default_skill_1;
   }
 
   public int getSkillnum() {
     return this.skillnum;
   }
 
   public int getAct_time_min() {
     return this.act_time_min;
   }
 
   public int getWb_count() {
     return this.wb_count;
   }
 
   public String getPassword() {
     return this.password;
   }
 
   public String getTemppassword() {
     return this.temppassword;
   }
 
   public String getPassword_verify() {
     return this.password_verify;
   }
 
   public void setPassword_verify(String password_verify) {
     this.password_verify = password_verify;
   }
 
   public String getPassword_verify_title() {
     return this.password_verify_title;
   }
 
   public void setPassword_verify_title(String password_verify_title) {
     this.password_verify_title = password_verify_title;
   }
 
   public int getKillnum() {
     return this.killnum;
   }
 
   public String getLast_logon() {
     return this.last_logon;
   }
 
   public String getPassword_time() {
     return this.password_time;
   }
 
   public void setDistinction(int distinction) {
     this.distinction = distinction;
   }
 
   public void setDefault_skill_1(int default_skill_1) {
     this.default_skill_1 = default_skill_1;
   }
 
   public void setSkillnum(int skillnum) {
     this.skillnum = skillnum;
   }
 
   public void setAct_time_min(int act_time_min) {
     this.act_time_min = act_time_min;
   }
 
   public void setWb_count(int wb_count) {
     this.wb_count = wb_count;
   }
 
   public void setPassword(String password) {
     this.password = password;
   }
 
   public void setTemppassword(String temppassword) {
     this.temppassword = temppassword;
   }
 
   public void setKillnum(int killnum) {
     this.killnum = killnum;
   }
 
   public void setLast_logon(String last_logon) {
     this.last_logon = last_logon;
   }
 
   public void setPassword_time(String password_time) {
     this.password_time = password_time;
   }
 
   public int getSinew() {
     return this.sinew;
   }
 
   public void setSinew(int sinew) {
     this.sinew = sinew;
   }
 
   public int getSub_sinew() {
     return this.sub_sinew;
   }
 
   public void setSub_sinew(int sub_sinew) {
     this.sub_sinew = sub_sinew;
   }
 
   public int getToday_fight_c() {
     return this.today_fight_c;
   }
 
   public void setToday_fight_c(int today_fight_c) {
     this.today_fight_c = today_fight_c;
   }
 
   public int getToday_get_sinew() {
     return this.today_get_sinew;
   }
 
   public void setToday_get_sinew(int today_get_sinew) {
     this.today_get_sinew = today_get_sinew;
   }
 
   public int getToday_use_tld() {
     return this.today_use_tld;
   }
 
   public void setToday_use_tld(int today_use_tld) {
     this.today_use_tld = today_use_tld;
   }
   
   public int getToday_use_swtld() {
	     return this.today_use_swtld;
	   }
	 
	   public void setToday_use_swtld(int today_use_swtld) {
	     this.today_use_swtld = today_use_swtld;
	   }
 
   public Date getCreation_date_t() {
     return this.creation_date_t;
   }
 
   public void setCreation_date_t(Date creation_date_t) {
     this.creation_date_t = creation_date_t;
   }
 
   public int getToday_goods() {
     return this.today_goods;
   }
 
   public void setToday_goods(int today_get_goods) {
     this.today_goods = today_get_goods;
   }
 
   public int getCharm() {
     return this.charm;
   }
 
   public void setCharm(int charm) {
     this.charm = charm;
   }
 
   public ArrayList<Contacts> getRecent()
   {
     return this.recent_contacts_list;
   }
 
   public void loadRecent() {
     this.recent_contacts_list = SanGuoDAO.getRecentContacts(this.userid);
   }
 
   public int getNew_online_jl()
   {
     return this.new_online_jl;
   }
 
   public void setNew_online_jl(int new_online_jl) {
     this.new_online_jl = new_online_jl;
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
 
   public int getScene_show_num() {
     return this.scene_show_num;
   }
 
   public void setScene_show_num(int scene_show_num) {
     this.scene_show_num = scene_show_num;
   }
 
   public int getArm_id() {
     return this.arm_id;
   }
 
   public void setArm_id(int arm_id) {
     this.arm_id = arm_id;
   }
 
   public int getModeid() {
     return this.modeid;
   }
 
   public void setModeid(int modeid) {
     this.modeid = modeid;
   }
 
   public int getResourceid() {
     return this.resourceid;
   }
 
   public void setResourceid(int resourceid) {
     this.resourceid = resourceid;
   }
 
   public int getHeader() {
     return this.header;
   }
 
   public void setHeader(int header) {
     this.header = header;
   }
 
   public ArrayList<Contacts> getRecent_contacts_list() {
     return this.recent_contacts_list;
   }
 
   public void setRecent_contacts_list(ArrayList<Contacts> recent_contacts_list) {
     this.recent_contacts_list = recent_contacts_list;
   }
 
   public int getShowhelp() {
     return this.showhelp;
   }
 
   public void setShowhelp(int showhelp) {
     this.showhelp = showhelp;
   }
 
   public String getPoint_type() {
     return this.point_type;
   }
 
   public void setPoint_type(String point_type) {
     this.point_type = point_type;
   }
 
   public int getAp() {
     return this.ap;
   }
 
   public void setAp(int ap) {
     this.ap = ap;
   }
 
   public int getDf() {
     return this.df;
   }
 
   public void setDf(int df) {
     this.df = df;
   }
 
   public int getMax_hp() {
     return this.max_hp;
   }
 
   public void setMax_hp(int max_hp) {
     this.max_hp = max_hp;
   }
 
   public int getMax_mp() {
     return this.max_mp;
   }
 
   public void setMax_mp(int max_mp) {
     this.max_mp = max_mp;
   }
 
   public int getSp() {
     return this.sp;
   }
 
   public void setSp(int sp) {
     this.sp = sp;
   }
 
   public int getMax_weight() {
     return this.max_weight;
   }
 
   public void setMax_weight(int max_weight) {
     this.max_weight = max_weight;
   }
 
   public int getWood() {
     return this.wood;
   }
 
   public void setWood(int wood) {
     this.wood = wood;
   }
 
   public void setSitename(String sitename) {
     this.sitename = sitename;
   }
 
   public String getSitename() {
     return this.sitename;
   }
 
   public float getCzl() {
     return this.czl;
   }
 
   public void setCzl(float czl) {
     this.czl = czl;
   }
 
   public int getHp_ini() {
     return this.hp_ini;
   }
 
   public void setHp_ini(int hp_ini) {
     this.hp_ini = hp_ini;
   }
 
   public int getNpc_id() {
     return this.npc_id;
   }
 
   public void setNpc_id(int npc_id) {
     this.npc_id = npc_id;
   }
 
   public String getUp_name() {
     return this.up_name;
   }
 
   public void setUp_name(String up_name) {
     this.up_name = up_name;
   }
 
   public int getSort() {
     return this.sort;
   }
 
   public void setSort(int sort) {
     this.sort = sort;
   }
 
   public int getMymode() {
     return this.mymode;
   }
 
   public void setMymode(int mymode) {
     this.mymode = mymode;
   }
 
   public int getMis_mode() {
     return this.mis_mode;
   }
 
   public void setMis_mode(int misMode) {
     this.mis_mode = misMode;
   }
 
   public int getDanaotiangong_mode() {
     return this.danaotiangong_mode;
   }
 
   public void setDanaotiangong_mode(int danaotiangongMode) {
     this.danaotiangong_mode = danaotiangongMode;
   }
 
   public String getBasename() {
     return this.basename;
   }
 
   public void setBasename(String basename) {
     this.basename = basename;
   }
 
   public int getPos() {
     return this.pos;
   }
 
   public void setPos(int pos) {
     this.pos = pos;
   }
 
   public int getBase_npc_id() {
     return this.base_npc_id;
   }
 
   public void setBase_npc_id(int baseNpcId) {
     this.base_npc_id = baseNpcId;
   }
 
   public void setSq_type(int sq_type) {
     this.sq_type = sq_type;
   }
 
   public int getSq_type() {
     return this.sq_type;
   }
 
   public void setBd_silver(int bd_silver) {
     this.bd_silver = bd_silver;
   }
 
   public int getBd_silver() {
     return this.bd_silver;
   }
 
   public void setBs_switch(int bs_switch) {
     this.bs_switch = bs_switch;
   }
 
   public int getBs_switch() {
     return this.bs_switch;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.UserRole
 * JD-Core Version:    0.6.2
 */