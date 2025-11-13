 package com.game.xiyou.bean;
 
 public class MAF_Religion_Bean extends Religion_Bean
 {
   private int game_times;
   private int type;
   private int order;
   private int point;
   private int fight_times;
   private int type_drew_flag;
 
   public int getGameTimes()
   {
     return this.game_times;
   }
 
   public void setGameTimes(int times)
   {
     this.game_times = times;
   }
 
   public String getTypeName()
   {
     if (1 == this.type)
     {
       return "甲级";
     }
     if (2 == this.type)
     {
       return "乙级";
     }
     if (3 == this.type)
     {
       return "丙级";
     }
 
     return null;
   }
 
   public int getType()
   {
     return this.type;
   }
 
   public void setType(int type)
   {
     this.type = type;
   }
 
   public int getOrder()
   {
     return this.order;
   }
 
   public void setOrder(int order)
   {
     this.order = order;
   }
 
   public int getPoint()
   {
     return this.point;
   }
 
   public void setPoint(int point)
   {
     this.point = point;
   }
 
   public int getFightTimes()
   {
     return this.fight_times;
   }
 
   public void setFightTimes(int fight_times)
   {
     this.fight_times = fight_times;
   }
 
   public int getType_drew_flag()
   {
     return this.type_drew_flag;
   }
 
   public void setType_drew_flag(int typeDrewFlag)
   {
     this.type_drew_flag = typeDrewFlag;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.MAF_Religion_Bean
 * JD-Core Version:    0.6.2
 */