 package com.game.xiyou.bean;
 
 public class HorseType
 {
   private static int effectflag = -1000;
   private int id;
   private int typeid;
   private String name;
   private String descr;
   private float czl_ini;
   private int hp_ini;
   private int ap_ini;
   private int sp_ini;
   private int mp_ini;
   private String img;
   private int role_type;
 
   public boolean isHpEffect()
   {
     return this.hp_ini != effectflag;
   }
 
   public boolean isMpEffect() {
     return this.mp_ini != effectflag;
   }
 
   public boolean isApEffect() {
     return this.ap_ini != effectflag;
   }
 
   public boolean isSpEffect() {
     return this.sp_ini != effectflag;
   }
 
   public int getId()
   {
     return this.id;
   }
 
   public int getTypeid() {
     return this.typeid;
   }
 
   public String getName() {
     return this.name;
   }
 
   public String getDescr() {
     return this.descr;
   }
 
   public float getCzl_ini()
   {
     return this.czl_ini;
   }
 
   public int getHp_ini()
   {
     return this.hp_ini;
   }
 
   public int getAp_ini()
   {
     return this.ap_ini;
   }
 
   public int getSp_ini()
   {
     return this.sp_ini;
   }
 
   public int getMp_ini()
   {
     return this.mp_ini;
   }
 
   public String getImg() {
     return this.img;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public void setTypeid(int typeid) {
     this.typeid = typeid;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public void setDescr(String descr) {
     this.descr = descr;
   }
 
   public void setCzl_ini(float czl_ini)
   {
     this.czl_ini = czl_ini;
   }
 
   public void setHp_ini(int hp_ini)
   {
     this.hp_ini = hp_ini;
   }
 
   public void setAp_ini(int ap_ini)
   {
     this.ap_ini = ap_ini;
   }
 
   public void setSp_ini(int sp_ini)
   {
     this.sp_ini = sp_ini;
   }
 
   public void setMp_ini(int mp_ini)
   {
     this.mp_ini = mp_ini;
   }
 
   public void setImg(String img) {
     this.img = img;
   }
 
   public int getRole_type() {
     return this.role_type;
   }
 
   public void setRole_type(int roleType) {
     this.role_type = roleType;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.HorseType
 * JD-Core Version:    0.6.2
 */