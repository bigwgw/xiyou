 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.bean.SiteBean;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class Site_Buf_Pack extends BasePack
 {
   public static final int CODE_ARM = 1;
   public static final int CODE_FORGE = 2;
   public static final int CODE_SKILL = 4;
   public static final int CODE_MEDICNE = 8;
   public static final int CODE_INN = 16;
   public static final int CODE_PUB = 32;
   public static final int CODE_MINE = 64;
   public static final int CODE_BANK = 128;
   public static final int CODE_SHOP = 256;
   public static final int CODE_YAMEN = 512;
   public static final int CODE_TY = 1024;
   public static final int CODE_SCHOOL = 2048;
   public static final int CODE_HOME = 4096;
   public static final int CODE_PLUNDER = 8192;
   private ArrayList<SiteBean> list = new ArrayList();
   private int id;
   private String name;
   private int type_id;
   private String descr;
   private int time_con;
   private int honour_con;
   private boolean vip = false;
   private int viplvl = 0;
   private int user_lvl;
   private int user_x;
   private int user_y;
   private int east = 0;
   private int west = 0;
   private int south = 0;
   private int north = 0;
   private int qm = 0;
 
   private int east_type = 0;
   private int west_type = 0;
   private int south_type = 0;
   private int north_type = 0;
   private int qm_type = 0;
 
   private String east_name = "";
   private String west_name = "";
   private String south_name = "";
   private String north_name = "";
   private String qm_name = "";
 
   private int east_x = 0;
   private int west_x = 0;
   private int south_x = 0;
   private int north_x = 0;
   private int qm_x = 0;
   private int east_y = 0;
   private int west_y = 0;
   private int south_y = 0;
   private int north_y = 0;
   private int qm_y = 0;
   private int arm;
   private int forge;
   private int skill;
   private int medicineshop;
   private int inn;
   private int pub;
   private int mine;
   private int bank;
   private int shop;
   private int yamen;
   private int factory;
   private int ty;
   private int school;
   private int resource;
   private int home;
   private int plunder;
   private int area_id;
   private int district;
   private int b_site;
   private int x;
   private int y;
   private int have_site_type;
   private int[] child_site;
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
     int mapid = 0;
     if (this.id > 0) {
       if (this.child_site != null) {
         this.id = this.child_site[0];
       }
       mapid = 1000000 + this.id;
     }
     if (this.id == 36)
       mapid = 1002036;
     else if (this.id == 16) {
       mapid = 1002016;
     }
 
     out.putInt(mapid);
 
     out.putUnsigned((short)1);
     if (this.child_site != null) {
       out.putUnsigned((short)this.child_site[1]);
       out.putUnsigned((short)this.child_site[2]);
       out.putUnsigned((short)this.child_site[3]);
       out.putUnsigned((short)this.child_site[4]);
     } else {
       out.putUnsigned((short)0);
       out.putUnsigned((short)0);
       out.putUnsigned((short)0);
       out.putUnsigned((short)0);
     }
     out.putPrefixedString(this.name, 1, getChar(isutf8));
 
     out.putUnsigned((short)0);
     out.putUnsignedShort(getUser_x());
 
     out.putUnsignedShort(getUser_y());
 
     out.putUnsigned((short)this.list.size());
 
     for (int i = 0; i < this.list.size(); i++) {
       SiteBean pos = new SiteBean();
       pos = (SiteBean)this.list.get(i);
       int newmapid = 0;
       out.putUnsignedShort(pos.getE_pos_id());
 
       if ((this.id == 47) || (this.id == 48) || (this.id == 49) || (this.id == 30)) {
         if ((pos.getId() == 47) || (pos.getId() == 48) || (pos.getId() == 49) || (pos.getId() == 30))
           out.putUnsigned((short)1);
         else
           out.putUnsigned((short)0);
       }
       else {
         out.putUnsigned((short)0);
       }
       out.putPrefixedString(pos.getName(), 1, getChar(isutf8));
 
       if (getUser_lvl() < pos.getLevel()) {
         out.putUnsigned((short)1);
         String str = "您的等级暂时不能进入下一场景，请您加油升级到" + pos.getLevel() + "级";
         if (this.vip)
           str = "您的vip等级还不足解锁下一场景，请提升您的vip等级";
         else {
           str = "您的等级暂时不能进入下一场景，请您加油升级到" + pos.getLevel() + "级.您也可以选择成为vip用户解锁相应场景";
         }
         out.putPrefixedString(str, 2, getChar(isutf8));
       } else {
         out.putUnsigned((short)2);
         String str = "不用提示";
         out.putPrefixedString(str, 2, getChar(isutf8));
       }
       if (pos.getId() > 0) {
         newmapid = 1000000 + pos.getId();
       }
       out.putUnsignedShort(pos.getX());
 
       out.putUnsignedShort(pos.getY());
 
       out.putInt(newmapid);
 
       out.putUnsignedShort(pos.getLevel());
     }
 
     return out.position() - encode_pos;
   }
 
   public int[] getChild_site()
   {
     return this.child_site;
   }
   public void setChild_site(int[] child_site) {
     this.child_site = child_site;
   }
   public int getArea_id() {
     return this.area_id;
   }
   public void setArea_id(int area_id) {
     this.area_id = area_id;
   }
   public int getArm() {
     return this.arm;
   }
   public void setArm(int arm) {
     this.arm = arm;
   }
   public int getBank() {
     return this.bank;
   }
   public void setBank(int bank) {
     this.bank = bank;
   }
   public String getDescr() {
     return this.descr;
   }
   public void setDescr(String descr) {
     this.descr = descr;
   }
   public int getDistrict() {
     return this.district;
   }
   public void setDistrict(int district) {
     this.district = district;
   }
   public int getEast() {
     return this.east;
   }
   public void setEast(int east) {
     this.east = east;
   }
   public int getFactory() {
     return this.factory;
   }
   public void setFactory(int factory) {
     this.factory = factory;
   }
   public int getForge() {
     return this.forge;
   }
   public void setForge(int forge) {
     this.forge = forge;
   }
 
   public int getHonour_con() {
     return this.honour_con;
   }
   public void setHonour_con(int honour_con) {
     this.honour_con = honour_con;
   }
   public int getId() {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
   public int getInn() {
     return this.inn;
   }
   public void setInn(int inn) {
     this.inn = inn;
   }
   public int getMedicineshop() {
     return this.medicineshop;
   }
   public void setMedicineshop(int medicineshop) {
     this.medicineshop = medicineshop;
   }
   public int getMine() {
     return this.mine;
   }
   public void setMine(int mine) {
     this.mine = mine;
   }
 
   public String getName() {
     return this.name;
   }
   public void setName(String name) {
     this.name = name;
   }
   public int getNorth() {
     return this.north;
   }
   public void setNorth(int north) {
     this.north = north;
   }
 
   public int getPub() {
     return this.pub;
   }
   public void setPub(int pub) {
     this.pub = pub;
   }
 
   public int getSchool() {
     return this.school;
   }
   public void setSchool(int school) {
     this.school = school;
   }
   public int getShop() {
     return this.shop;
   }
   public void setShop(int shop) {
     this.shop = shop;
   }
   public int getSkill() {
     return this.skill;
   }
   public void setSkill(int skill) {
     this.skill = skill;
   }
   public int getSouth() {
     return this.south;
   }
   public void setSouth(int south) {
     this.south = south;
   }
   public int getTime_con() {
     return this.time_con;
   }
   public void setTime_con(int time_con) {
     this.time_con = time_con;
   }
   public int getTy() {
     return this.ty;
   }
   public void setTy(int ty) {
     this.ty = ty;
   }
   public int getType_id() {
     return this.type_id;
   }
   public void setType_id(int type_id) {
     this.type_id = type_id;
   }
   public int getWest() {
     return this.west;
   }
   public void setWest(int west) {
     this.west = west;
   }
   public int getYamen() {
     return this.yamen;
   }
   public void setYamen(int yamen) {
     this.yamen = yamen;
   }
 
   public String getEast_name()
   {
     return this.east_name;
   }
 
   public void setEast_name(String east_name)
   {
     this.east_name = east_name;
   }
 
   public int getEast_type()
   {
     return this.east_type;
   }
 
   public void setEast_type(int east_type)
   {
     this.east_type = east_type;
   }
 
   public String getNorth_name()
   {
     return this.north_name;
   }
 
   public void setNorth_name(String north_name)
   {
     this.north_name = north_name;
   }
 
   public int getNorth_type()
   {
     return this.north_type;
   }
 
   public void setNorth_type(int north_type)
   {
     this.north_type = north_type;
   }
 
   public String getSouth_name()
   {
     return this.south_name;
   }
 
   public void setSouth_name(String south_name)
   {
     this.south_name = south_name;
   }
 
   public int getSouth_type()
   {
     return this.south_type;
   }
 
   public void setSouth_type(int south_type)
   {
     this.south_type = south_type;
   }
 
   public String getWest_name()
   {
     return this.west_name;
   }
 
   public void setWest_name(String west_name)
   {
     this.west_name = west_name;
   }
 
   public int getWest_type()
   {
     return this.west_type;
   }
 
   public void setWest_type(int west_type)
   {
     this.west_type = west_type;
   }
 
   public int getHome()
   {
     return this.home;
   }
 
   public void setHome(int home)
   {
     this.home = home;
   }
 
   public int getQm()
   {
     return this.qm;
   }
 
   public void setQm(int qm)
   {
     this.qm = qm;
   }
 
   public String getQm_name()
   {
     return this.qm_name;
   }
 
   public void setQm_name(String qm_name)
   {
     this.qm_name = qm_name;
   }
 
   public int getQm_type()
   {
     return this.qm_type;
   }
 
   public void setQm_type(int qm_type)
   {
     this.qm_type = qm_type;
   }
 
   public int getX()
   {
     return this.x;
   }
 
   public void setX(int x)
   {
     this.x = x;
   }
 
   public int getY()
   {
     return this.y;
   }
 
   public void setY(int y)
   {
     this.y = y;
   }
 
   public int getEast_x()
   {
     return this.east_x;
   }
 
   public void setEast_x(int east_x)
   {
     this.east_x = east_x;
   }
 
   public int getEast_y()
   {
     return this.east_y;
   }
 
   public void setEast_y(int east_y)
   {
     this.east_y = east_y;
   }
 
   public int getNorth_x()
   {
     return this.north_x;
   }
 
   public void setNorth_x(int north_x)
   {
     this.north_x = north_x;
   }
 
   public int getNorth_y()
   {
     return this.north_y;
   }
 
   public void setNorth_y(int north_y)
   {
     this.north_y = north_y;
   }
 
   public int getQm_x()
   {
     return this.qm_x;
   }
 
   public void setQm_x(int qm_x)
   {
     this.qm_x = qm_x;
   }
 
   public int getQm_y()
   {
     return this.qm_y;
   }
 
   public void setQm_y(int qm_y)
   {
     this.qm_y = qm_y;
   }
 
   public int getSouth_x()
   {
     return this.south_x;
   }
 
   public void setSouth_x(int south_x)
   {
     this.south_x = south_x;
   }
 
   public int getSouth_y()
   {
     return this.south_y;
   }
 
   public void setSouth_y(int south_y)
   {
     this.south_y = south_y;
   }
 
   public int getWest_x()
   {
     return this.west_x;
   }
 
   public void setWest_x(int west_x)
   {
     this.west_x = west_x;
   }
 
   public int getWest_y()
   {
     return this.west_y;
   }
 
   public void setWest_y(int west_y)
   {
     this.west_y = west_y;
   }
 
   public int getPlunder()
   {
     return this.plunder;
   }
 
   public void setPlunder(int plunder)
   {
     this.plunder = plunder;
   }
 
   public int getResource()
   {
     return this.resource;
   }
 
   public void setResource(int resource)
   {
     this.resource = resource;
   }
 
   public int getUser_x()
   {
     return this.user_x;
   }
 
   public void setUser_x(int user_x)
   {
     this.user_x = user_x;
   }
 
   public int getUser_y()
   {
     return this.user_y;
   }
 
   public void setUser_y(int user_y)
   {
     this.user_y = user_y;
   }
 
   public int getB_site()
   {
     return this.b_site;
   }
 
   public void setB_site(int b_site)
   {
     this.b_site = b_site;
   }
 
   public ArrayList<SiteBean> getList()
   {
     return this.list;
   }
 
   public void setList(ArrayList<SiteBean> list)
   {
     this.list = list;
   }
 
   public int getUser_lvl()
   {
     return this.user_lvl;
   }
 
   public void setUser_lvl(int user_lvl)
   {
     this.user_lvl = user_lvl;
   }
 
   public int getHave_site_type()
   {
     return this.have_site_type;
   }
 
   public void setHave_site_type(int have_site_type)
   {
     this.have_site_type = have_site_type;
   }
 
   public boolean isVip()
   {
     return this.vip;
   }
 
   public void setVip(boolean vip)
   {
     this.vip = vip;
   }
 
   public int getViplvl()
   {
     return this.viplvl;
   }
 
   public void setViplvl(int viplvl)
   {
     this.viplvl = viplvl;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Site_Buf_Pack
 * JD-Core Version:    0.6.2
 */