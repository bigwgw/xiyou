 package com.game.xiyou.mtk.bean;
 
 import com.game.xiyou.SanGuoUtil;
 import com.skymobi.buffer.Charset;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public abstract class GLN_Tab_Page
 {
   int page_id;
   int page_type;
   String title;
   int page_style;
   public ArrayList<GLN_Page_Item_Bean> list = new ArrayList();
 
   public Charset getChar(boolean isutf8)
   {
     Charset DEFAULT_CHARSET = Charset.GBK;
     if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC"))) {
       if (isutf8)
         DEFAULT_CHARSET = Charset.UTF_8;
       else
         DEFAULT_CHARSET = Charset.GBK;
     }
     else {
       DEFAULT_CHARSET = Charset.UTF_16BE;
     }
     return DEFAULT_CHARSET;
   }
 
   public abstract void encode(SkymobiBuffer paramSkymobiBuffer, boolean paramBoolean);
 
   public int getPage_id()
   {
     return this.page_id;
   }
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.mtk.bean.GLN_Tab_Page
 * JD-Core Version:    0.6.2
 */