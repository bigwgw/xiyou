 package com.game.xiyou.mtk.bean;
 
 import com.skymobi.buffer.Charset;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class GLN_Tab_Info_Page extends GLN_Tab_Page
 {
   public ArrayList<GLN_Page_Item_Bean> list = new ArrayList();
 
   public ArrayList<GLN_TAB> tab = new ArrayList();
 
   public void encode(SkymobiBuffer out, boolean isutf8)
   {
     int a = 0;
     int count = 0;
 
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
         if (isutf8) {
           out.putPrefixedString(bean.getContent(), 2, getChar(isutf8));
         }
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.mtk.bean.GLN_Tab_Info_Page
 * JD-Core Version:    0.6.2
 */