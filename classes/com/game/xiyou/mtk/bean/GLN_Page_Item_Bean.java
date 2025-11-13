 package com.game.xiyou.mtk.bean;
 
 import java.util.ArrayList;
 
 public class GLN_Page_Item_Bean
 {
   int type;
   int is_NewLine;
   String content;
   int act_id;
   int p1;
   int p2;
   int p3;
   int p4;
   int p5;
   int page_id;
   int row_id;
   int action_types;
   int src_id = 0;
   int roletype = 0;
   String name = "";
   String descr = "";
   int r;
   int g;
   int b;
   int show = 0;
 
   public ArrayList<GLN_Page_Item_Bean> item = new ArrayList();
 
   public ArrayList<GLN_List_Page_Item_Bean> button = new ArrayList();
 
   public ArrayList<GLN_List_Page_Item_Bean> getButton() {
     return this.button;
   }
 
   public void setButton(ArrayList<GLN_List_Page_Item_Bean> button) {
     this.button = button;
   }
 
   public ArrayList<GLN_Page_Item_Bean> getItem() {
     return this.item;
   }
 
   public void setItem(ArrayList<GLN_Page_Item_Bean> item) {
     this.item = item;
   }
 
   public int getAction_types() {
     return this.action_types;
   }
 
   public void setAction_types(int action_types) {
     this.action_types = action_types;
   }
 
   public int getRow_id() {
     return this.row_id;
   }
 
   public void setRow_id(int row_id) {
     this.row_id = row_id;
   }
 
   public int getPage_id() {
     return this.page_id;
   }
 
   public void setPage_id(int page_id) {
     this.page_id = page_id;
   }
 
   public int getAct_id() {
     return this.act_id;
   }
 
   public void setAct_id(int act_id) {
     this.act_id = act_id;
   }
 
   public String getContent() {
     return this.content;
   }
 
   public void setContent(String content) {
     this.content = content;
   }
 
   public int getIs_NewLine() {
     return this.is_NewLine;
   }
 
   public void setIs_NewLine(int is_NewLine) {
     this.is_NewLine = is_NewLine;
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
 
   public int getType() {
     return this.type;
   }
 
   public void setType(int type) {
     this.type = type;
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
 
   public String getDescr() {
     return this.descr;
   }
 
   public void setDescr(String descr) {
     this.descr = descr;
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
 
   public int getSrc_id() {
     return this.src_id;
   }
 
   public void setSrc_id(int src_id) {
     this.src_id = src_id;
   }
 
   public int getShow() {
     return this.show;
   }
 
   public void setShow(int show) {
     this.show = show;
   }
 
   public int getB() {
     return this.b;
   }
 
   public void setB(int b) {
     this.b = b;
   }
 
   public int getG() {
     return this.g;
   }
 
   public void setG(int g) {
     this.g = g;
   }
 
   public int getR() {
     return this.r;
   }
 
   public void setR(int r) {
     this.r = r;
   }

public void setContent(int size) {
	// TODO Auto-generated method stub
	
}
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.mtk.bean.GLN_Page_Item_Bean
 * JD-Core Version:    0.6.2
 */