 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class CortegeJxBean extends CortegeBean
 {
   int gid = 0;
   Date jx_date = new Date();
 
   public Date getJx_date()
   {
     return this.jx_date;
   }
 
   public void setJx_date(Date jx_date) {
     this.jx_date = jx_date;
   }
 
   public int getGid() {
     return this.gid;
   }
 
   public void setGid(int gid) {
     this.gid = gid;
   }
 
   public boolean getJx_end()
   {
     if (new Date().getTime() - this.jx_date.getTime() > 86400000L)
     {
       return true;
     }
 
     return false;
   }
 
   public String getJx_Time()
   {
     long time = 86400000L - (new Date().getTime() - this.jx_date.getTime());
 
     time /= 60000L;
 
     int hor = (int)(time / 60L);
     int min = (int)(time % 60L);
 
     return hor + "时" + min + "分";
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.CortegeJxBean
 * JD-Core Version:    0.6.2
 */