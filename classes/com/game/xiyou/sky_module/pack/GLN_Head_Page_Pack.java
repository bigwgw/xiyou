 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.mtk.bean.GLN_List_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_TAB;
 import com.game.xiyou.mtk.bean.GLN_Tab_Info_Page;
 import com.game.xiyou.mtk.bean.GLN_Tab_List_Page;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class GLN_Head_Page_Pack extends BasePack
 {
   int page_id;
   int page_type;
   int page_action;
   int page_style = 8;
 
   int page_tab = 0;
 
   String title = "";
 
   String imgPath = "";
   int rtn_act_id;
   int rtn_p1;
   int rtn_p2;
   int rtn_p3;
   int rtn_p4;
   int rtn_p5;
   public ArrayList<GLN_TAB> list = new ArrayList();
 
   public ArrayList<GLN_List_Page_Item_Bean> button = new ArrayList();
 
   public ArrayList<GLN_List_Page_Item_Bean> getButton() {
     return this.button;
   }
 
   public void setButton(ArrayList<GLN_List_Page_Item_Bean> button)
   {
     this.button = button;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsignedShort(getPage_id());
 
     out.putPrefixedString(getTitle(), 1, getChar(isutf8));
 
     out.putUnsigned((short)getPage_action());
 
     out.putUnsigned((short)getPage_tab());
 
     out.putUnsignedShort(getRtn_act_id());
     out.putInt(getRtn_p1());
     out.putInt(getRtn_p2());
     out.putInt(getRtn_p3());
     out.putInt(getRtn_p4());
     out.putInt(getRtn_p5());
 
     int count = 0;
 
     if (this.list.size() == 1) {
       out.putUnsigned((short)0);
       for (int i = 0; i < this.list.size(); i++)
       {
         if (count > 280) break;
         GLN_TAB tab = new GLN_TAB();
         tab = (GLN_TAB)this.list.get(i);
         out.putUnsigned((short)0);
         out.putUnsigned((short)tab.getPage_type());
 
         out.putPrefixedString("", 1, getChar(isutf8));
         out.putUnsigned((short)tab.getPage_style());
 
         if (tab.getPage_type() == 1) {
           GLN_Tab_Info_Page tabinfo = new GLN_Tab_Info_Page();
           tabinfo.list = tab.getList();
           tabinfo.encode(out, isutf8);
         } else {
           GLN_Tab_List_Page tablist = new GLN_Tab_List_Page();
           tablist.list = tab.getList();
           tablist.encode(out, isutf8);
         }
 
         count++;
       }
     }
     else {
       out.putUnsigned((short)this.list.size());
 
       for (int i = 0; i < this.list.size(); i++)
       {
         if (count > 280) break;
         GLN_TAB tab = new GLN_TAB();
         tab = (GLN_TAB)this.list.get(i);
         out.putUnsigned((short)tab.getPage_id());
 
         out.putUnsigned((short)tab.getPage_type());
 
         out.putPrefixedString(tab.getTitle(), 1, getChar(isutf8));
 
         out.putUnsigned((short)tab.getPage_style());
 
         if (tab.getPage_type() == 1) {
           GLN_Tab_Info_Page tabinfo = new GLN_Tab_Info_Page();
           tabinfo.list = tab.getList();
           tabinfo.encode(out, isutf8);
         }
         else if ((tab.getPage_type() == 2) || (tab.getPage_type() == 5)) {
           GLN_Tab_List_Page tablist = new GLN_Tab_List_Page();
           tablist.list = tab.getList();
           tablist.encode(out, isutf8);
         } else {
           out.putUnsignedShort(tab.getAct_id());
           out.putInt(tab.getP1());
           out.putInt(tab.getP2());
           out.putInt(tab.getP3());
           out.putInt(tab.getP4());
           out.putInt(tab.getP5());
         }
         count++;
       }
 
     }
 
     return out.position() - encode_pos;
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
 
   public ArrayList<GLN_TAB> getList()
   {
     return this.list;
   }
 
   public void setList(ArrayList<GLN_TAB> list)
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
 
   public int getPage_action()
   {
     return this.page_action;
   }
 
   public void setPage_action(int page_action)
   {
     this.page_action = page_action;
   }
 
   public int getPage_tab()
   {
     return this.page_tab;
   }
 
   public void setPage_tab(int page_tab)
   {
     this.page_tab = page_tab;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack
 * JD-Core Version:    0.6.2
 */