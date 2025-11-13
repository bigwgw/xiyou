 package com.game.xiyou.bean;
 
 public class Factory_Bean
 {
   int id = 0;
   int site = 0;
   String name = "";
   int type = 0;
   int level = 0;
   int user_id = 0;
 
   int point = 0;
 
   int sell_site = 0;
 
   String f_name = "农场";
   String g_name = "药品";
   String m_name = "种植";
 
   public int getLevel()
   {
     return this.level;
   }
   public void setLevel(int level) {
     this.level = level;
   }
   public String getName() {
     return this.name;
   }
   public void setName(String name) {
     this.name = name;
   }
   public int getSite() {
     return this.site;
   }
   public void setSite(int site) {
     this.site = site;
   }
   public int getType() {
     return this.type;
   }
   public void setType(int type) {
     this.type = type;
 
     switch (type)
     {
     case 1:
       this.f_name = "农场";
       this.g_name = "药品";
       this.m_name = "种植";
       break;
     case 2:
       this.f_name = "矿场";
       this.g_name = "矿石";
       this.m_name = "挖掘";
       break;
     case 3:
       this.f_name = "牧场";
       this.g_name = "产品";
       this.m_name = "生产";
       break;
     case 4:
       this.f_name = "作坊";
       this.g_name = "产品";
       this.m_name = "生产";
     }
   }
 
   public int getUser_id()
   {
     return this.user_id;
   }
   public void setUser_id(int user_id) {
     this.user_id = user_id;
   }
   public int getId() {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
   public int getPoint() {
     return this.point;
   }
   public void setPoint(int point) {
     this.point = point;
   }
   public int getSell_site() {
     return this.sell_site;
   }
   public void setSell_site(int sell_site) {
     this.sell_site = sell_site;
   }
   public String getF_name() {
     return this.f_name;
   }
   public String getG_name() {
     return this.g_name;
   }
   public String getM_name() {
     return this.m_name;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.Factory_Bean
 * JD-Core Version:    0.6.2
 */