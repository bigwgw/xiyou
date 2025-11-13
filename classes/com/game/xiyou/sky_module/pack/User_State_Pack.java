 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class User_State_Pack extends BasePack
 {
   private int id;
   private int userid;
   private String name;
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
   private int arm_id;
   private int modeid;
   private int exp2;
   private int attpoint;
   private String creation_date;
   private String header;
   private int pk_flag;
   private int spouse;
   private int exploit;
   private String officialname;
   private int hyd;
   private int p_role_id;
   private int p_pay_count;
   private int default_skill_1;
   private int skillnum;
   private int act_time_min;
   private int wb_count;
   private int killnum;
   private String last_logon;
   private int max_hp;
   private int max_mp;
 
   public int getSize()
   {
     int r = 35;
     try
     {
       byte[] abyte0 = this.name.getBytes("UTF-16BE");
       r += abyte0.length;
     } catch (Exception e) {
       e.printStackTrace();
       r++;
     }
 
     return r;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putInt(this.hp);
 
     out.putInt(this.mp);
 
     out.putInt(this.max_hp);
 
     out.putInt(this.max_mp);
 
     if (this.exp < 0) this.exp = 1;
 
     out.putInt(this.exp);
 
     out.putUnsignedShort(this.lvl);
 
     out.putInt(this.gold);
 
     out.putInt(this.silver);
 
     if (this.exp2 == 0) {
       out.putUnsignedShort(500);
     } else {
       long e = this.exp * 500L;
       out.putUnsignedShort(500 - (int)(e / this.exp2));
     }
     out.putUnsigned((short)6);
 
     return out.position() - encode_pos;
   }
 
   public int getAct_time_min()
   {
     return this.act_time_min;
   }
   public void setAct_time_min(int act_time_min) {
     this.act_time_min = act_time_min;
   }
   public int getAp_p() {
     return this.ap_p;
   }
   public void setAp_p(int ap_p) {
     this.ap_p = ap_p;
   }
   public int getAttpoint() {
     return this.attpoint;
   }
   public void setAttpoint(int attpoint) {
     this.attpoint = attpoint;
   }
 
   public String getCreation_date() {
     return this.creation_date;
   }
   public void setCreation_date(String creation_date) {
     this.creation_date = creation_date;
   }
 
   public int getDefault_skill_1() {
     return this.default_skill_1;
   }
   public void setDefault_skill_1(int default_skill_1) {
     this.default_skill_1 = default_skill_1;
   }
 
   public int getExp()
   {
     return this.exp;
   }
   public void setExp(int exp) {
     this.exp = exp;
   }
   public int getExploit() {
     return this.exploit;
   }
   public void setExploit(int exploit) {
     this.exploit = exploit;
   }
   public int getGold() {
     return this.gold;
   }
   public void setGold(int gold) {
     this.gold = gold;
   }
   public String getHeader() {
     return this.header;
   }
   public void setHeader(String header) {
     this.header = header;
   }
   public int getHomeplace() {
     return this.homeplace;
   }
   public void setHomeplace(int homeplace) {
     this.homeplace = homeplace;
   }
 
   public int getHp() {
     return this.hp;
   }
   public void setHp(int hp) {
     this.hp = hp;
   }
   public int getHp_p() {
     return this.hp_p;
   }
   public void setHp_p(int hp_p) {
     this.hp_p = hp_p;
   }
   public int getHyd() {
     return this.hyd;
   }
   public void setHyd(int hyd) {
     this.hyd = hyd;
   }
   public int getId() {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
 
   public int getKillnum() {
     return this.killnum;
   }
   public void setKillnum(int killnum) {
     this.killnum = killnum;
   }
   public String getLast_logon() {
     return this.last_logon;
   }
   public void setLast_logon(String last_logon) {
     this.last_logon = last_logon;
   }
   public int getLvl() {
     return this.lvl;
   }
   public void setLvl(int lvl) {
     this.lvl = lvl;
   }
   public int getMp() {
     return this.mp;
   }
   public void setMp(int mp) {
     this.mp = mp;
   }
   public int getMp_p() {
     return this.mp_p;
   }
   public void setMp_p(int mp_p) {
     this.mp_p = mp_p;
   }
   public String getName() {
     return this.name;
   }
   public void setName(String name) {
     this.name = name;
   }
   public String getOfficialname() {
     return this.officialname;
   }
   public void setOfficialname(String officialname) {
     this.officialname = officialname;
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
 
   public int getPk_flag() {
     return this.pk_flag;
   }
   public void setPk_flag(int pk_flag) {
     this.pk_flag = pk_flag;
   }
 
   public int getRoletype() {
     return this.roletype;
   }
   public void setRoletype(int roletype) {
     this.roletype = roletype;
   }
   public int getSex() {
     return this.sex;
   }
   public void setSex(int sex) {
     this.sex = sex;
   }
 
   public int getSilver() {
     return this.silver;
   }
   public void setSilver(int silver) {
     this.silver = silver;
   }
   public int getSkillnum() {
     return this.skillnum;
   }
   public void setSkillnum(int skillnum) {
     this.skillnum = skillnum;
   }
   public int getSp_p() {
     return this.sp_p;
   }
   public void setSp_p(int sp_p) {
     this.sp_p = sp_p;
   }
   public int getSpouse() {
     return this.spouse;
   }
   public void setSpouse(int spouse) {
     this.spouse = spouse;
   }
 
   public int getTitle() {
     return this.title;
   }
   public void setTitle(int title) {
     this.title = title;
   }
 
   public int getUserid()
   {
     return this.userid;
   }
   public void setUserid(int userid) {
     this.userid = userid;
   }
   public int getWb_count() {
     return this.wb_count;
   }
   public void setWb_count(int wb_count) {
     this.wb_count = wb_count;
   }
 
   public int getMax_hp()
   {
     return this.max_hp;
   }
 
   public void setMax_hp(int max_hp)
   {
     this.max_hp = max_hp;
   }
 
   public int getMax_mp()
   {
     return this.max_mp;
   }
 
   public void setMax_mp(int max_mp)
   {
     this.max_mp = max_mp;
   }
 
   public int getArm_id()
   {
     return this.arm_id;
   }
 
   public void setArm_id(int arm_id)
   {
     this.arm_id = arm_id;
   }
 
   public int getModeid()
   {
     return this.modeid;
   }
 
   public void setModeid(int modeid)
   {
     this.modeid = modeid;
   }
 
   public int getExp2()
   {
     return this.exp2;
   }
 
   public void setExp2(int exp2)
   {
     this.exp2 = exp2;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.User_State_Pack
 * JD-Core Version:    0.6.2
 */