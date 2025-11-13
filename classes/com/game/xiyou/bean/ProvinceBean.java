 package com.game.xiyou.bean;
 
 import java.util.ArrayList;
 
 public class ProvinceBean
 {
   private int provid;
   private String provName;
   private int type;
   private int state;
   private ArrayList<CityBean> list = null;
 
   public int getProvid() {
     return this.provid;
   }
   public void setProvid(int provid) {
     this.provid = provid;
   }
   public String getProvName() {
     return this.provName;
   }
   public void setProvName(String provName) {
     this.provName = provName;
   }
   public int getType() {
     return this.type;
   }
   public void setType(int type) {
     this.type = type;
   }
   public int getState() {
     return this.state;
   }
   public void setState(int state) {
     this.state = state;
   }
   public ArrayList<CityBean> getList() {
     return this.list;
   }
   public void setList(ArrayList<CityBean> list) {
     this.list = list;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.ProvinceBean
 * JD-Core Version:    0.6.2
 */