 package com.game.xiyou.bean;
 
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.logic.ReligionLogic;
 import com.mag8.cache.engine.PermanentCache;
 
 public class MyReligion_Bean extends Religion_Bean
 {
   int status = 0;
 
   int present = 0;
 
   int sex = 0;
   int user_id = 0;
   String user_name = "";
   int user_level = 1;
 
   int hyd = 0;
 
   int r_money = 0;
 
   int district = 1;
   int distinction = 0;
 
   public int getDistinction() {
     String key = "getDistinctionStandard";
     Integer standard = Integer.valueOf(0);
     if ((standard = (Integer)PermanentCache.getInstance().getCacheObject(
       key)) == null) {
       standard = Integer.valueOf(RoleDAO.getDistinctionStandardDAO());
       PermanentCache.getInstance().putCacheObject(key, standard);
     }
     int temp = standard.intValue() - getUser_level();
     if (temp <= 10)
       this.distinction = 1;
     else if ((temp > 10) && (temp <= 20))
       this.distinction = 2;
     else if ((temp > 20) && (temp <= 30)) {
       this.distinction = 3;
     }
     return this.distinction;
   }
 
   public void setDistinction(int distinction) {
     this.distinction = distinction;
   }
 
   public int getPresent() {
     return this.present / 100;
   }
 
   public void setPresent(int present) {
     this.present = present;
   }
 
   public int getStatus() {
     return this.status;
   }
 
   public void setStatus(int status) {
     this.status = status;
   }
 
   public int getKang1_Point()
   {
     int r = getPresent() * ReligionLogic.KANG_1[this.level] / 10000;
     if (r > 20) r = 20;
 
     return r;
   }
 
   public int getKang2_Point()
   {
     int r = getPresent() * ReligionLogic.KANG_2[this.level] / 10000;
     if (r > 10) r = 10;
 
     return r;
   }
 
   public int getUser_id() {
     return this.user_id;
   }
 
   public void setUser_id(int user_id) {
     this.user_id = user_id;
   }
 
   public String getUser_name() {
     return this.user_name;
   }
 
   public void setUser_name(String user_name) {
     this.user_name = user_name;
   }
 
   public int getSex() {
     return this.sex;
   }
 
   public void setSex(int sex) {
     this.sex = sex;
   }
 
   public int getDistrict() {
     return this.district;
   }
 
   public void setDistrict(int district) {
     this.district = district;
   }
 
   public String getStatus_name()
   {
     String rtn = "教众";
     switch (this.status) {
     case 0:
       rtn = "";
       break;
     case 1:
       rtn = "教众";
       break;
     case 2:
       rtn = getLeadTit();
       break;
     case 3:
       rtn = "左护法";
       break;
     case 4:
       rtn = "右护法";
       break;
     case 5:
       rtn = ReligionLogic.getDisName(this.district) + "舵主";
     }
 
     return rtn;
   }
 
   public int getUser_level() {
     return this.user_level;
   }
 
   public void setUser_level(int user_level) {
     this.user_level = user_level;
   }
 
   public int getR_money() {
     return this.r_money;
   }
 
   public void setR_money(int r_money) {
     this.r_money = r_money;
   }
 
   public int getHyd() {
     return this.hyd;
   }
 
   public void setHyd(int hyd) {
     this.hyd = hyd;
   }
 
   public String getMem_Kang_Str()
   {
     String rtn = "";
     if (this.kang1 > 0) rtn = rtn + ReligionLogic.KANG_NAMES[this.kang1] + ReligionLogic.KANG_1[this.level] + "%";
 
     if ((this.kang2 > 0) && (rtn.length() > 2)) rtn = rtn + ",";
     if (this.kang2 > 0) rtn = rtn + ReligionLogic.KANG_NAMES[this.kang2] + ReligionLogic.KANG_2[this.level] + "%";
 
     return rtn;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.MyReligion_Bean
 * JD-Core Version:    0.6.2
 */