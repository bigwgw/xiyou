 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.mtk.bean.Subarea_Info;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.io.PrintStream;
 import java.util.ArrayList;
 
 public class Common_Subarea_Pack extends BasePack
 {
   private int id;
   private int cid;
   private int is_quickreg = 0;
   public ArrayList<Subarea_Info> list = new ArrayList();
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putInt(getId());
     out.putUnsigned((short)getIs_quickreg());
 
     for (Subarea_Info si : this.list)
     {
       out.putUnsigned((short)si.getId());
       out.putPrefixedString(si.getFull_name(), 1, getChar(isutf8));
       out.putUnsigned((short)si.getStyle());
       out.putUnsigned((short)si.getState());
 
       String url = si.getUrl();
       if ((SanGuoUtil.getAppname().equals("HYTC")) && (getCid() > 0)) {
         int len1 = si.getUrl().length();
         int len = si.getUrl().substring(si.getUrl().lastIndexOf('/') + 1, si.getUrl().length()).length();
         StringBuffer sggg = new StringBuffer(si.getUrl().substring(0, len1 - len));
         if (getCid() == 10)
           url = "Send_RequestEntry";
         else if (getCid() == 1000)
           url = "Start_java";
         else if (getCid() == 11)
           url = "Start_sohu";
         else if (getCid() >= 2000) {
           url = "send_RequestGQ";
         }
 
         if (SanGuoUtil.IS_DEBUG) System.out.println("si.geturl=" + si.getMod_dstid());
         if (SanGuoUtil.IS_DEBUG) System.out.println("si.urlmodi=" + url);
         out.putPrefixedString(url, 1, getChar(isutf8));
       }
 
       out.putUnsigned((short)si.getR());
       out.putUnsigned((short)si.getG());
       out.putUnsigned((short)si.getB());
 
       out.putPrefixedString(si.getDescr(), 1, getChar(isutf8));
     }
 
     return out.position() - encode_pos;
   }
 
   public int getId()
   {
     return this.id;
   }
 
   public void setId(int id)
   {
     this.id = id;
   }
 
   public ArrayList<Subarea_Info> getList()
   {
     return this.list;
   }
 
   public void setList(ArrayList<Subarea_Info> list)
   {
     this.list = list;
   }
 
   public int getCid()
   {
     return this.cid;
   }
 
   public void setCid(int cid)
   {
     this.cid = cid;
   }
 
   public int getIs_quickreg()
   {
     return this.is_quickreg;
   }
 
   public void setIs_quickreg(int isQuickreg)
   {
     this.is_quickreg = isQuickreg;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Common_Subarea_Pack
 * JD-Core Version:    0.6.2
 */