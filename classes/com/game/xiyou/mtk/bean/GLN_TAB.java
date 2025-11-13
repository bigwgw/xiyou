 package com.game.xiyou.mtk.bean;
 
 import java.util.ArrayList;
 
 public class GLN_TAB
 {
   private int page_id;
   private int page_type;
   private String title = "";
   private int page_style;
   private int act_id;
   private int p1;
   private int p2;
   private int p3;
   private int p4;
   private int p5;
   public ArrayList<GLN_Page_Item_Bean> list = new ArrayList();
 
   public int getPage_id() { return this.page_id; }
 
   public void setPage_id(int page_id) {
     this.page_id = page_id;
   }
   public int getPage_style() {
     return this.page_style;
   }
   public void setPage_style(int page_style) {
     this.page_style = page_style;
   }
   public int getPage_type() {
     return this.page_type;
   }
   public void setPage_type(int page_type) {
     this.page_type = page_type;
   }
   public String getTitle() {
     return this.title;
   }
   public void setTitle(String title) {
     this.title = title;
   }
   public ArrayList<GLN_Page_Item_Bean> getList() {
     return this.list;
   }
   public void setList(ArrayList<GLN_Page_Item_Bean> list) {
     this.list = list;
   }
   public int getAct_id() {
     return this.act_id;
   }
   public void setAct_id(int act_id) {
     this.act_id = act_id;
   }
   public int getP1() {
     return this.p1;
   }
   public void setP1(int p1) {
     this.p1 = p1;
   }
   public int getP2() {
     return this.p2;
   }
   public void setP2(int p2) {
     this.p2 = p2;
   }
   public int getP3() {
     return this.p3;
   }
   public void setP3(int p3) {
     this.p3 = p3;
   }
   public int getP4() {
     return this.p4;
   }
   public void setP4(int p4) {
     this.p4 = p4;
   }
   public int getP5() {
     return this.p5;
   }
   public void setP5(int p5) {
     this.p5 = p5;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.mtk.bean.GLN_TAB
 * JD-Core Version:    0.6.2
 */