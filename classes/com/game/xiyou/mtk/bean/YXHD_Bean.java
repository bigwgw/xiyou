 package com.game.xiyou.mtk.bean;
 
 public class YXHD_Bean
 {
   long skyid;
   int sub_id;
   int roleid;
   String sub_name = "";
   String name = "";
   int state = 0;
 
   public String getName()
   {
     return this.name;
   }
   public void setName(String name) {
     this.name = name;
   }
   public int getRoleid() {
     return this.roleid;
   }
   public void setRoleid(int roleid) {
     this.roleid = roleid;
   }
   public long getSkyid() {
     return this.skyid;
   }
   public void setSkyid(long skyid) {
     this.skyid = skyid;
   }
   public int getState() {
     return this.state;
   }
   public void setState(int state) {
     this.state = state;
   }
   public int getSub_id() {
     return this.sub_id;
   }
   public void setSub_id(int sub_id) {
     this.sub_id = sub_id;
   }
   public String getSub_name() {
     return this.sub_name;
   }
   public void setSub_name(String sub_name) {
     this.sub_name = sub_name;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.mtk.bean.YXHD_Bean
 * JD-Core Version:    0.6.2
 */