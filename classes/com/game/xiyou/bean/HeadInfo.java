 package com.game.xiyou.bean;
 
 public class HeadInfo
 {
   private int act_c_id;
   private int act_id;
   private String content;
   private int type;
   private String but_name;
   private String but_c_name;
   private int c_p1;
   private int c_p2;
   private int c_p3;
   private int c_p4;
   private int c_p5;
   private int p1;
   private int p2;
   private int p3;
   private int p4;
   private int p5;
   private long starttime;
   private long exptime;
 
   public HeadInfo(String content, long starttime, long exptime, int type, String but_c_name, int act_c_id, int c_p1, int c_p2, int c_p3, int c_p4, int c_p5, String but_name, int act_id, int p1, int p2, int p3, int p4, int p5)
   {
     this.starttime = starttime;
     this.exptime = exptime;
 
     this.content = content;
     this.type = type;
 
     this.but_name = but_name;
     this.but_c_name = but_c_name;
 
     this.act_c_id = act_c_id;
     this.act_id = act_id;
 
     this.p1 = p1;
     this.p2 = p2;
     this.p3 = p3;
     this.p4 = p4;
     this.p5 = p5;
 
     this.c_p1 = c_p1;
     this.c_p2 = c_p2;
     this.c_p3 = c_p3;
     this.c_p4 = c_p4;
     this.c_p5 = c_p5;
   }
 
   public long getStarttime()
   {
     return this.starttime;
   }
 
   public long getExptime() {
     return this.exptime;
   }
 
   public int getAct_c_id()
   {
     return this.act_c_id;
   }
 
   public void setAct_c_id(int act_c_id)
   {
     this.act_c_id = act_c_id;
   }
 
   public int getAct_id()
   {
     return this.act_id;
   }
 
   public void setAct_id(int act_id)
   {
     this.act_id = act_id;
   }
 
   public String getBut_c_name()
   {
     return this.but_c_name;
   }
 
   public void setBut_c_name(String but_c_name)
   {
     this.but_c_name = but_c_name;
   }
 
   public String getBut_name()
   {
     return this.but_name;
   }
 
   public void setBut_name(String but_name)
   {
     this.but_name = but_name;
   }
 
   public int getC_p1()
   {
     return this.c_p1;
   }
 
   public void setC_p1(int c_p1)
   {
     this.c_p1 = c_p1;
   }
 
   public int getC_p2()
   {
     return this.c_p2;
   }
 
   public void setC_p2(int c_p2)
   {
     this.c_p2 = c_p2;
   }
 
   public int getC_p3()
   {
     return this.c_p3;
   }
 
   public void setC_p3(int c_p3)
   {
     this.c_p3 = c_p3;
   }
 
   public int getC_p4()
   {
     return this.c_p4;
   }
 
   public void setC_p4(int c_p4)
   {
     this.c_p4 = c_p4;
   }
 
   public int getC_p5()
   {
     return this.c_p5;
   }
 
   public void setC_p5(int c_p5)
   {
     this.c_p5 = c_p5;
   }
 
   public String getContent()
   {
     return this.content;
   }
 
   public void setContent(String content)
   {
     this.content = content;
   }
 
   public int getP1()
   {
     return this.p1;
   }
 
   public void setP1(int p1)
   {
     this.p1 = p1;
   }
 
   public int getP2()
   {
     return this.p2;
   }
 
   public void setP2(int p2)
   {
     this.p2 = p2;
   }
 
   public int getP3()
   {
     return this.p3;
   }
 
   public void setP3(int p3)
   {
     this.p3 = p3;
   }
 
   public int getP4()
   {
     return this.p4;
   }
 
   public void setP4(int p4)
   {
     this.p4 = p4;
   }
 
   public int getP5()
   {
     return this.p5;
   }
 
   public void setP5(int p5)
   {
     this.p5 = p5;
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
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.HeadInfo
 * JD-Core Version:    0.6.2
 */