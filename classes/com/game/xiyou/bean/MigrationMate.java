 package com.game.xiyou.bean;
 
 public class MigrationMate
 {
   private int id = 0;
   private int creator_id = 0;
   private int site = 0;
   private int state = 0;
   private String name = null;
   private long creation_date = 0L;
   private int use_goods_type;
 
   public int getId()
   {
     return this.id;
   }
 
   public void setId(int id)
   {
     this.id = id;
   }
 
   public int getCreator_id()
   {
     return this.creator_id;
   }
 
   public void setCreator_id(int creatorId)
   {
     this.creator_id = creatorId;
   }
 
   public int getSite()
   {
     return this.site;
   }
 
   public void setSite(int site)
   {
     this.site = site;
   }
 
   public int getState()
   {
     return this.state;
   }
 
   public void setState(int state)
   {
     this.state = state;
   }
 
   public String getName()
   {
     return this.name;
   }
 
   public void setName(String name)
   {
     this.name = name;
   }
 
   public long getCreation_date()
   {
     return this.creation_date;
   }
 
   public void setCreation_date(long creationDate)
   {
     this.creation_date = creationDate;
   }
 
   public void setUse_goods_type(int use_goods_type) {
     this.use_goods_type = use_goods_type;
   }
 
   public int getUse_goods_type() {
     return this.use_goods_type;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.MigrationMate
 * JD-Core Version:    0.6.2
 */