 package com.game.xiyou.mtk.bean;
 
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class GLN_Tab_List_Page extends GLN_Tab_Page
 {
   int page_id;
   int page_type;
   int page_style = 8;
   String title;
   String imgPath = "";
   int src_id;
   int type;
   String name;
   String descr;
   int rtn_act_id;
   int rtn_p1;
   int rtn_p2;
   int rtn_p3;
   int rtn_p4;
   int rtn_p5;
   public ArrayList<GLN_Page_Item_Bean> list = new ArrayList();
 
   public ArrayList<GLN_TAB> tab = new ArrayList();
 
   public ArrayList<GLN_List_Page_Item_Bean> button = new ArrayList();
 
   public ArrayList<GLN_Page_Item_Bean> itemlist = new ArrayList();
 
   public void encode(SkymobiBuffer out, boolean isutf8)
   {
     int line = 0;
 
     int count = 0;
 
     if (this.list.size() >= 200)
       out.putUnsignedShort(200);
     else {
       out.putUnsignedShort(this.list.size());
     }
 
     for (GLN_Page_Item_Bean bean : this.list)
     {
       if (count >= 200)
         break;
       if (bean.getContent() == null) bean.setContent("");
 
       this.itemlist = bean.getItem();
       out.putUnsigned((short)this.itemlist.size());
       GLN_Page_Item_Bean item;
       for (int i = 0; i < this.itemlist.size(); i++) {
         item = new GLN_Page_Item_Bean();
         item = (GLN_Page_Item_Bean)this.itemlist.get(i);
         out.putUnsigned((short)item.getType());
 
         if ((bean == this.itemlist.get(0)) && ((item.getIs_NewLine() == 2) || (item.getIs_NewLine() == 0)))
           out.putUnsigned((short)1);
         else {
           out.putUnsigned((short)item.getIs_NewLine());
         }
         out.putPrefixedString(item.getContent(), 2, getChar(isutf8));
       }
 
       this.button = bean.getButton();
       out.putUnsigned((short)this.button.size());
 
       for (GLN_List_Page_Item_Bean act : this.button) {
         out.putPrefixedString(act.getName(), 1, getChar(isutf8));
 
         out.putUnsignedShort(act.getAct_id());
 
         out.putInt(act.getP1());
         out.putInt(act.getP2());
         out.putInt(act.getP3());
         out.putInt(act.getP4());
         out.putInt(act.getP5());
       }
       if (bean.getShow() == 1) {
         out.putInt(bean.getSrc_id());
         out.putInt(bean.getRoletype());
         out.putPrefixedString(bean.getName(), 1, getChar(isutf8));
         out.putPrefixedString(bean.getDescr(), 1, getChar(isutf8));
         out.putUnsigned((short)bean.getR());
         out.putUnsigned((short)bean.getG());
         out.putUnsigned((short)bean.getB());
       }
 
       count++;
     }
   }
 
   public String getImgPath()
   {
     return this.imgPath;
   }
 
   public void setImgPath(String imgPath)
   {
     this.imgPath = imgPath;
   }
 
   public void setImgId(int id)
   {
   }
 
   public ArrayList<GLN_Page_Item_Bean> getList()
   {
     return this.list;
   }
 
   public void setList(ArrayList<GLN_Page_Item_Bean> list)
   {
     this.list = list;
   }
 
   public int getPage_id()
   {
     return this.page_id;
   }
 
   public void setPage_id(int page_id)
   {
     this.page_id = page_id;
   }
 
   public int getPage_type()
   {
     return this.page_type;
   }
 
   public void setPage_type(int page_type)
   {
     this.page_type = page_type;
   }
 
   public int getRtn_act_id()
   {
     return this.rtn_act_id;
   }
 
   public void setRtn_act_id(int rtn_act_id)
   {
     this.rtn_act_id = rtn_act_id;
   }
 
   public int getRtn_p1()
   {
     return this.rtn_p1;
   }
 
   public void setRtn_p1(int rtn_p1)
   {
     this.rtn_p1 = rtn_p1;
   }
 
   public int getRtn_p2()
   {
     return this.rtn_p2;
   }
 
   public void setRtn_p2(int rtn_p2)
   {
     this.rtn_p2 = rtn_p2;
   }
 
   public int getRtn_p3()
   {
     return this.rtn_p3;
   }
 
   public void setRtn_p3(int rtn_p3)
   {
     this.rtn_p3 = rtn_p3;
   }
 
   public int getRtn_p4()
   {
     return this.rtn_p4;
   }
 
   public void setRtn_p4(int rtn_p4)
   {
     this.rtn_p4 = rtn_p4;
   }
 
   public int getRtn_p5()
   {
     return this.rtn_p5;
   }
 
   public void setRtn_p5(int rtn_p5)
   {
     this.rtn_p5 = rtn_p5;
   }
 
   public String getTitle()
   {
     return this.title;
   }
 
   public void setTitle(String title)
   {
     this.title = title;
   }
 
   public int getPage_style()
   {
     return this.page_style;
   }
 
   public void setPage_style(int page_style)
   {
     this.page_style = page_style;
   }
 
   public ArrayList<GLN_List_Page_Item_Bean> getButton()
   {
     return this.button;
   }
 
   public void setButton(ArrayList<GLN_List_Page_Item_Bean> button)
   {
     this.button = button;
   }
 
   public String getDescr()
   {
     return this.descr;
   }
 
   public void setDescr(String descr)
   {
     this.descr = descr;
   }
 
   public String getName()
   {
     return this.name;
   }
 
   public void setName(String name)
   {
     this.name = name;
   }
 
   public int getSrc_id()
   {
     return this.src_id;
   }
 
   public void setSrc_id(int src_id)
   {
     this.src_id = src_id;
   }
 
   public int getType()
   {
     return this.type;
   }
 
   public void setType(int type)
   {
     this.type = type;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.mtk.bean.GLN_Tab_List_Page
 * JD-Core Version:    0.6.2
 */