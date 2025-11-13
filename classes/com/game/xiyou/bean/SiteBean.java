 package com.game.xiyou.bean;
 
 public class SiteBean
 {
   private int id;
   private String name;
   private int type_id;
   private String descr;
   private int time_con;
   private int honour_con;
   private int east;
   private int west;
   private int south;
   private int north;
   private int goods_con;
   private int mission_con;
   private int pass_npcover_con;
   private int relive_site;
   private int arm;
   private int forge;
   private int skill;
   private int medicineshop;
   private int inn;
   private int pub;
   private int mine;
   private int area_id;
   private int bank;
   private int shop;
   private int yamen;
   private int factory;
   private int district;
   private int ty;
   private int school;
   private int resource;
   private int level;
   private int e_lvl;
   private int e_pos_id;
   private int x;
   private int y;
   private int child_level;
 
   public int getChild_level()
   {
     return this.child_level;
   }
 
   public void setChild_level(int child_level) {
     this.child_level = child_level;
   }
 
   public int getId() {
     return this.id;
   }
 
   public String getName() {
     return this.name;
   }
 
   public int getType_id() {
     return this.type_id;
   }
 
   public String getDescr() {
     return this.descr;
   }
 
   public int getTime_con()
   {
     return this.time_con;
   }
 
   public int getHonour_con()
   {
     return this.honour_con;
   }
 
   public int getEast() {
     return this.east;
   }
 
   public int getWest() {
     return this.west;
   }
 
   public int getSouth() {
     return this.south;
   }
 
   public int getNorth() {
     return this.north;
   }
 
   public int getGoods_con() {
     return this.goods_con;
   }
 
   public int getMission_con() {
     return this.mission_con;
   }
 
   public int getPass_npcover_con() {
     return this.pass_npcover_con;
   }
 
   public int getRelive_site() {
     return this.relive_site;
   }
 
   public int getArea_id() {
     return this.area_id;
   }
 
   public int getBank() {
     return this.bank;
   }
 
   public int getShop() {
     return this.shop;
   }
 
   public int getYamen() {
     return this.yamen;
   }
 
   public int getFactory() {
     return this.factory;
   }
 
   public int getDistrict() {
     return this.district;
   }
 
   public int getTy() {
     return this.ty;
   }
 
   public int getSchool() {
     return this.school;
   }
 
   public boolean existFactory() {
     if (this.factory == 1) {
       return true;
     }
     return false;
   }
 
   public boolean existYaMen()
   {
     if (this.yamen == 1) {
       return true;
     }
     return false;
   }
 
   public boolean existShop()
   {
     if (this.shop == 1) {
       return true;
     }
     return false;
   }
 
   public boolean existArm()
   {
     if (this.arm == 1) {
       return true;
     }
     return false;
   }
 
   public boolean existSchool()
   {
     if (this.school == 1) {
       return true;
     }
     return false;
   }
 
   public boolean existForge()
   {
     if (this.forge == 1) {
       return true;
     }
     return false;
   }
 
   public boolean existSkill()
   {
     if (this.skill == 1) {
       return true;
     }
     return false;
   }
 
   public boolean existBank()
   {
     if (this.bank == 1) {
       return true;
     }
     return false;
   }
 
   public boolean existMedicineshop()
   {
     if (this.medicineshop == 1) {
       return true;
     }
     return false;
   }
 
   public boolean existInn()
   {
     if (this.inn == 1) {
       return true;
     }
     return false;
   }
 
   public boolean existTaoyuan()
   {
     if (this.ty == 1) {
       return true;
     }
     return false;
   }
 
   public boolean existPub()
   {
     if (this.pub == 1) {
       return true;
     }
     return false;
   }
 
   public boolean existMine()
   {
     if (this.mine == 1) {
       return true;
     }
     return false;
   }
 
   public void setId(int id)
   {
     this.id = id;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public void setType_id(int type_id) {
     this.type_id = type_id;
   }
 
   public void setDescr(String descr) {
     this.descr = descr;
   }
 
   public void setTime_con(int time_con)
   {
     this.time_con = time_con;
   }
 
   public void setHonour_con(int honour_con)
   {
     this.honour_con = honour_con;
   }
 
   public void setEast(int east) {
     this.east = east;
   }
 
   public void setWest(int west) {
     this.west = west;
   }
 
   public void setSouth(int south) {
     this.south = south;
   }
 
   public void setNorth(int north) {
     this.north = north;
   }
 
   public void setGoods_con(int goods_con) {
     this.goods_con = goods_con;
   }
 
   public void setMission_con(int mission_con) {
     this.mission_con = mission_con;
   }
 
   public void setPass_npcover_con(int pass_npcover_con) {
     this.pass_npcover_con = pass_npcover_con;
   }
 
   public void setRelive_site(int relive_site) {
     this.relive_site = relive_site;
   }
 
   public void setArm(int arm) {
     this.arm = arm;
   }
 
   public void setForge(int forge) {
     this.forge = forge;
   }
 
   public void setSkill(int skill) {
     this.skill = skill;
   }
 
   public void setMedicineshop(int medicineshop) {
     this.medicineshop = medicineshop;
   }
 
   public void setInn(int inn) {
     this.inn = inn;
   }
 
   public void setPub(int pub) {
     this.pub = pub;
   }
 
   public void setMine(int mine) {
     this.mine = mine;
   }
 
   public void setArea_id(int area_id) {
     this.area_id = area_id;
   }
 
   public void setBank(int bank) {
     this.bank = bank;
   }
 
   public void setShop(int shop) {
     this.shop = shop;
   }
 
   public void setYamen(int yamen) {
     this.yamen = yamen;
   }
 
   public void setFactory(int factory) {
     this.factory = factory;
   }
 
   public void setDistrict(int district) {
     this.district = district;
   }
 
   public void setTy(int ty) {
     this.ty = ty;
   }
 
   public void setSchool(int school) {
     this.school = school;
   }
 
   public int getLevel() {
     return this.level;
   }
 
   public void setLevel(int level) {
     this.level = level;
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
 
   public int getResource() {
     return this.resource;
   }
 
   public void setResource(int resource) {
     this.resource = resource;
   }
 
   public int getE_lvl() {
     return this.e_lvl;
   }
 
   public void setE_lvl(int e_lvl) {
     this.e_lvl = e_lvl;
   }
 
   public int getE_pos_id() {
     return this.e_pos_id;
   }
 
   public void setE_pos_id(int e_pos_id) {
     this.e_pos_id = e_pos_id;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.SiteBean
 * JD-Core Version:    0.6.2
 */