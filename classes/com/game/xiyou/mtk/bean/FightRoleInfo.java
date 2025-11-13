 package com.game.xiyou.mtk.bean;
 
 public class FightRoleInfo
 {
   int indexID;
   int id;
   int roletype;
   String name;
   int maxHp = 0;
   int maxMp = 0;
   int hp = 0;
   int mp = 0;
   int sex = 1;
   int state = 0;
 
   int exp = 0;
   String mor_exp = "";
   int wood = 5;
   int lvl;
   String img_h = "";
   String img_b = "";
   String img_f = "";
   int modeid;
   int arm_id;
   int header = 0;
 
   int skill_1 = 0;
   int skill_2 = 0;
   int skill_3 = 0;
   int skill_4 = 0;
 
   int role_id = 0;
   int obj_type = 0;
 
   String speedStr = "";
   int speed = 0;
   int hasupdate;
   int sp = 0;
 
   public int getSp() { return this.sp; }
 
   public void setSp(int sp) {
     this.sp = sp;
   }
 
   public int getHasupdate() {
     return this.hasupdate;
   }
   public void setHasupdate(int hasupdate) {
     this.hasupdate = hasupdate;
   }
   public int getSpeed() {
     return this.speed;
   }
   public void setSpeed(int speed) {
     this.speed = speed;
   }
   public String getSpeedStr() {
     return this.speedStr;
   }
   public void setSpeedStr(String speedStr) {
     this.speedStr = speedStr;
   }
   public int getHp() {
     if (this.hp > 99999) {
       this.hp = 99999;
     }
     return this.hp;
   }
   public void setHp(int hp) {
     this.hp = hp;
   }
   public int getId() {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
 
   public String getImg_b() {
     return this.img_b;
   }
   public void setImg_b(String img_b) {
     this.img_b = img_b;
   }
   public String getImg_f() {
     return this.img_f;
   }
   public void setImg_f(String img_f) {
     this.img_f = img_f;
   }
   public String getImg_h() {
     return this.img_h;
   }
   public void setImg_h(String img_h) {
     this.img_h = img_h;
   }
   public int getIndexID() {
     return this.indexID;
   }
   public void setIndexID(int indexID) {
     this.indexID = indexID;
   }
   public int getMaxHp() {
     if (this.maxHp > 99999) {
       this.maxHp = 99999;
     }
     return this.maxHp;
   }
   public void setMaxHp(int maxHp) {
     this.maxHp = maxHp;
   }
   public int getMaxMp() {
     if (this.maxMp > 99999) {
       this.maxMp = 99999;
     }
     return this.maxMp;
   }
   public void setMaxMp(int maxMp) {
     this.maxMp = maxMp;
   }
   public int getMp() {
     if (this.mp > 99999) {
       this.mp = 99999;
     }
     return this.mp;
   }
   public void setMp(int mp) {
     this.mp = mp;
   }
   public String getName() {
     return this.name;
   }
   public void setName(String name) {
     this.name = name;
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
   public int getState() {
     return this.state;
   }
   public void setState(int state) {
     this.state = state;
   }
   public int getExp() {
     return this.exp;
   }
   public void setExp(int exp) {
     this.exp = exp;
   }
   public int getSkill_1() {
     return this.skill_1;
   }
   public void setSkill_1(int skill_1) {
     this.skill_1 = skill_1;
   }
   public int getSkill_2() {
     return this.skill_2;
   }
   public void setSkill_2(int skill_2) {
     this.skill_2 = skill_2;
   }
   public int getSkill_3() {
     return this.skill_3;
   }
   public void setSkill_3(int skill_3) {
     this.skill_3 = skill_3;
   }
   public int getSkill_4() {
     return this.skill_4;
   }
   public void setSkill_4(int skill_4) {
     this.skill_4 = skill_4;
   }
   public int getObj_type() {
     return this.obj_type;
   }
   public void setObj_type(int obj_type) {
     this.obj_type = obj_type;
   }
   public int getRole_id() {
     return this.role_id;
   }
   public void setRole_id(int role_id) {
     this.role_id = role_id;
   }
   public int getModeid() {
     return this.modeid;
   }
   public void setModeid(int modeid) {
     this.modeid = modeid;
   }
   public int getArm_id() {
     return this.arm_id;
   }
   public void setArm_id(int arm_id) {
     this.arm_id = arm_id;
   }
   public int getLvl() {
     return this.lvl;
   }
   public void setLvl(int lvl) {
     this.lvl = lvl;
   }
   public int getWood() {
     return this.wood;
   }
   public void setWood(int wood) {
     this.wood = wood;
   }
   public int getHeader() {
     return this.header;
   }
 
   public void setHeader(int header) {
     this.header = header;
   }
   public String getMor_exp() {
     return this.mor_exp;
   }
   public void setMor_exp(String morExp) {
     this.mor_exp = morExp;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.mtk.bean.FightRoleInfo
 * JD-Core Version:    0.6.2
 */