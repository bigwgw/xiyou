 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class MyBagBean
 {
   int role_id = 0;
   Date bag_big_Date = new Date(7, 1, 1);
   Date bag_lvxing_Date = new Date(7, 1, 1);
   Date bag_Date = new Date(7, 1, 1);
 
   public Date getBag_big_Date() {
     return this.bag_big_Date;
   }
   public void setBag_big_Date(Date bag_big_Date) {
     this.bag_big_Date = bag_big_Date;
   }
   public Date getBag_lvxing_Date() {
	     return this.bag_lvxing_Date;
	   }
	   public void setBag_lvxing_Date(Date bag_lvxing_Date) {
	     this.bag_lvxing_Date = bag_lvxing_Date;
	   }
   public Date getBag_Date() {
     return this.bag_Date;
   }
   public void setBag_Date(Date bag_Date) {
     this.bag_Date = bag_Date;
   }
   public int getRole_id() {
     return this.role_id;
   }
   public void setRole_id(int role_id) {
     this.role_id = role_id;
   }
 
   public int get_Wei_Bag_Big()
   {
     if (new Date().getTime() - this.bag_big_Date.getTime() < 864000000L)
     {
       return 100;
     }
     return 0;
   }
   public int get_Wei_Lvxing_Big()
   {
	   if (new Date().getTime() - this.bag_lvxing_Date.getTime() < 864000000L)
	     {
	       return 500;
	     }
     return 0;
   }
 
   public int get_Wei_Bag()
   {
     if (new Date().getTime() - this.bag_Date.getTime() < 864000000L)
     {
       return 50;
     }
     return 0;
   }
 
   public int get_Wei()
   {
     return get_Wei_Bag() + get_Wei_Bag_Big()+get_Wei_Lvxing_Big();
   }
 
   public String getBagTime()
   {
     long t = (864000000L - (new Date().getTime() - this.bag_Date.getTime())) / 1000L / 60L;
 
     if (t > 0L)
     {
       int d = (int)t / 1440;
       int h = (int)t % 1440 / 60;
       int m = (int)t % 60;
 
       String rtn = d + "天" + h + "小时" + m + "分钟";
       return rtn;
     }
 
     return "-";
   }
 
   public String getBigBagTime()
   {
     long t = (864000000L - (new Date().getTime() - this.bag_big_Date.getTime())) / 1000L / 60L;
 
     if (t > 0L)
     {
       int d = (int)t / 1440;
       int h = (int)t % 1440 / 60;
       int m = (int)t % 60;
 
       String rtn = d + "天" + h + "小时" + m + "分钟";
       return rtn;
     }
 
     return "-";
   }
public String getLvXingBagTime() {
	long t = (864000000L - (new Date().getTime() - this.bag_lvxing_Date.getTime())) / 1000L / 60L;
	 
    if (t > 0L)
    {
      int d = (int)t / 1440;
      int h = (int)t % 1440 / 60;
      int m = (int)t % 60;

      String rtn = d + "天" + h + "小时" + m + "分钟";
      return rtn;
    }

    return "-";
}
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.MyBagBean
 * JD-Core Version:    0.6.2
 */