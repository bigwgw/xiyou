 package com.game.xiyou;
 
 import java.io.PrintStream;
 
 class SanGuoUtil$SendTaoJin extends Thread
 {
   private String urlpara;
 
   SanGuoUtil$SendTaoJin(String _urlpara)
   {
     this.urlpara = _urlpara;
   }
 
   public void run() {
     try {
       System.out.print("Android 91taojin resStr=" + HttpUtils.URLGet(new StringBuilder().append("http://www.91taojin.com.cn/91taojin").append(this.urlpara).toString()).toString() + "  urlpara=" + this.urlpara);
     }
     catch (Exception localException)
     {
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.SanGuoUtil.SendTaoJin
 * JD-Core Version:    0.6.2
 */