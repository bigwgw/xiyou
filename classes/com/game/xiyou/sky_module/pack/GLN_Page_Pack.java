 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.skymobi.buffer.Charset;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class GLN_Page_Pack extends BasePack
 {
   int page_id;
   int page_action;
   int page_tab;
   int page_type;
   int page_style = 8;
 
   String title = "";
 
   String imgPath = "";
   int rtn_act_id;
   int rtn_p1;
   int rtn_p2;
   int rtn_p3;
   int rtn_p4;
   int rtn_p5;
   public ArrayList<GLN_Page_Item_Bean> list = new ArrayList();
 
   public int getPage_tab()
   {
     return this.page_tab;
   }
 
   public void setPage_tab(int page_tab)
   {
     this.page_tab = page_tab;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsignedShort(getPage_id());
     out.putPrefixedString(getTitle(), 1, getChar(isutf8));
     out.putUnsigned((short)1);
     out.putUnsigned((short)0);
 
     out.putUnsignedShort(getRtn_act_id());
     out.putInt(getRtn_p1());
     out.putInt(getRtn_p2());
     out.putInt(getRtn_p3());
     out.putInt(getRtn_p4());
     out.putInt(getRtn_p5());
 
     int count = 0;
 
     out.putUnsigned((short)0);
     out.putUnsigned((short)0);
     out.putUnsigned((short)1);
     out.putPrefixedString("", 1, getChar(isutf8));
     out.putUnsigned((short)3);
 
     int a = 0;
     if (this.list.size() >= 200)
       out.putUnsignedShort(200);
     else {
       out.putUnsignedShort(this.list.size());
     }
     for (int i = 0; i < this.list.size(); i++)
     {
       if (count >= 200) break;
       GLN_Page_Item_Bean bean = (GLN_Page_Item_Bean)this.list.get(i);
 
       if (bean.getContent() == null) bean.setContent("");
 
       out.putUnsigned((short)bean.getType());
 
       if ((bean.getIs_NewLine() == 1) || (bean.getIs_NewLine() == 3)) {
         a++;
         if (a % 2 == 1)
           out.putUnsigned((short)1);
         else if (a % 2 == 0)
           out.putUnsigned((short)3);
       }
       else {
         out.putUnsigned((short)bean.getIs_NewLine());
       }
       if ((bean.getType() == 80) || (bean.getType() == 82)) {
         if (isutf8)
           out.putPrefixedString(bean.getContent(), 2, getChar(isutf8));
         else {
           out.putPrefixedString(bean.getContent(), 2, Charset.US_ASCII);
         }
       }
       else {
         out.putPrefixedString(bean.getContent(), 2, getChar(isutf8));
       }
 
       if (((bean.getType() < 10) || (bean.getType() > 20)) && (bean.getType() != 80))
       {
         out.putUnsignedShort(bean.getAct_id());
         out.putInt(bean.getP1());
         out.putInt(bean.getP2());
         out.putInt(bean.getP3());
         out.putInt(bean.getP4());
         out.putInt(bean.getP5());
       }
       count++;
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
 
   public int getPage_action()
   {
     return this.page_action;
   }
 
   public void setPage_action(int page_action)
   {
     this.page_action = page_action;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.GLN_Page_Pack
 * JD-Core Version:    0.6.2
 */