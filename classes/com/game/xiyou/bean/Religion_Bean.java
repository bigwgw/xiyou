 package com.game.xiyou.bean;
 
 import com.game.xiyou.logic.ReligionLogic;
 
 public class Religion_Bean
 {
   int areaid = 0;
   int id = 0;
   int user_id = 0;
   int credit = 0;
   int state = 0;
   int level = 0;
   int kang1 = 0;
   int kang2 = 0;
   String name = "";
   String descr = "";
   int money = 0;
   int mem_count = 1;
 
   int set_kang1 = 0;
   int set_kang2 = 0;
 
   int forum_id = 0;
 
   int r_hyd = 0;
 
   int min_lvl = 0;
 
   int master_id = 0;
   String master_name = "";
 
   public int getSubAreaId()
   {
     return this.areaid;
   }
 
   public void setSubAreaId(int areaid)
   {
     this.areaid = areaid;
   }
 
   public int getMaster_id()
   {
     return this.master_id;
   }
   public void setMaster_id(int master_id) {
     this.master_id = master_id;
   }
   public String getMaster_name() {
     return this.master_name;
   }
   public void setMaster_name(String master_name) {
     this.master_name = master_name;
   }
   public int getMin_lvl() {
     return this.min_lvl;
   }
   public void setMin_lvl(int min_lvl) {
     this.min_lvl = min_lvl;
   }
   public int getCredit() {
     return this.credit;
   }
   public void setCredit(int credit) {
     this.credit = credit;
   }
   public String getDescr() {
     return this.descr;
   }
   public void setDescr(String descr) {
     this.descr = descr;
   }
   public int getId() {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
   public int getKang1() {
     return this.kang1;
   }
   public void setKang1(int kang1) {
     this.kang1 = kang1;
   }
   public int getKang2() {
     return this.kang2;
   }
   public void setKang2(int kang2) {
     this.kang2 = kang2;
   }
   public int getLevel() {
     return this.level;
   }
   public void setLevel(int level) {
     this.level = level;
   }
   public int getMoney() {
     return this.money;
   }
   public void setMoney(int money) {
     this.money = money;
   }
   public int getState() {
     return this.state;
   }
   public void setState(int state) {
     this.state = state;
   }
   public int getUser_id() {
     return this.user_id;
   }
   public void setUser_id(int user_id) {
     this.user_id = user_id;
   }
   public int getMem_count() {
     return this.mem_count;
   }
   public void setMem_count(int mem_count) {
     this.mem_count = mem_count;
   }
   public String getName() {
     return this.name;
   }
   public void setName(String name) {
     this.name = name;
   }
 
   public String getKang_Str()
   {
     String rtn = "";
     if (this.kang1 > 0) rtn = rtn + ReligionLogic.KANG_NAMES[this.kang1] + ReligionLogic.KANG_1[this.level] + "%";
 
     if ((this.kang2 > 0) && (rtn.length() > 2)) rtn = rtn + ",";
     if (this.kang2 > 0) rtn = rtn + ReligionLogic.KANG_NAMES[this.kang2] + ReligionLogic.KANG_2[this.level] + "%";
 
     return rtn;
   }
 
   public String getLeadTit()
   {
     return ReligionLogic.getLeadByName(this.name);
   }
 
   public int getSet_kang1() {
     return this.set_kang1;
   }
   public void setSet_kang1(int set_kang1) {
     this.set_kang1 = set_kang1;
   }
   public int getSet_kang2() {
     return this.set_kang2;
   }
   public void setSet_kang2(int set_kang2) {
     this.set_kang2 = set_kang2;
   }
   public int getForum_id() {
     return this.forum_id;
   }
   public void setForum_id(int forum_id) {
     this.forum_id = forum_id;
   }
   public int getR_hyd() {
     return this.r_hyd;
   }
   public void setR_hyd(int r_hyd) {
     this.r_hyd = r_hyd;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.Religion_Bean
 * JD-Core Version:    0.6.2
 */