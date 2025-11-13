 package com.game.xiyou.bean;
 
 public class MAF_Player_Brief
 {
   private int areaid;
   private int roleid;
   private String name;
   private String lvl;
   private String type;
   private String header;
   private int player_transform;
   private String fight_style;
   private MAF_Cortege_Brief[] corteges = new MAF_Cortege_Brief[3];
   private String horse_name;
   private String horse_lvl;
   private int horse_transform;
 
   public int getAreaId()
   {
     return this.areaid;
   }
 
   public void setAreaId(int areaid)
   {
     this.areaid = areaid;
   }
 
   public int getRoleId()
   {
     return this.roleid;
   }
 
   public void setRoleId(int roleid)
   {
     this.roleid = roleid;
   }
 
   public String getName()
   {
     return this.name;
   }
 
   public void setName(String n)
   {
     this.name = n;
   }
 
   public String getLvl()
   {
     return this.lvl;
   }
 
   public void setLvl(String l)
   {
     this.lvl = l;
   }
 
   public String getType()
   {
     return this.type;
   }
 
   public void setType(String t)
   {
     this.type = t;
   }
 
   public String getHeader()
   {
     return this.header;
   }
 
   public void setHeader(String header)
   {
     this.header = header;
   }
 
   public int getPlayer_transform()
   {
     return this.player_transform;
   }
 
   public void setPlayer_transform(int playerTransform)
   {
     this.player_transform = playerTransform;
   }
 
   public String getFightStyle()
   {
     return this.fight_style;
   }
 
   public void setFightStyle(String s)
   {
     this.fight_style = s;
   }
 
   public String getHorseName()
   {
     return this.horse_name;
   }
 
   public void setHorseName(String n)
   {
     this.horse_name = n;
   }
 
   public String getHorseLvl()
   {
     return this.horse_lvl;
   }
 
   public void setHorseLvl(String l)
   {
     this.horse_lvl = l;
   }
 
   public int getHorse_transform()
   {
     return this.horse_transform;
   }
 
   public void setHorse_transform(int horseTransform)
   {
     this.horse_transform = horseTransform;
   }
 
   public MAF_Cortege_Brief getCorteg(int num)
   {
     return this.corteges[num];
   }
 
   public void setCorteg(int num, MAF_Cortege_Brief c)
   {
     this.corteges[num] = c;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.MAF_Player_Brief
 * JD-Core Version:    0.6.2
 */