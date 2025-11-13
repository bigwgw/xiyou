 package com.game.xiyou.bean;
 
 import java.util.Hashtable;
 
 public class FightAICortegeBean extends CortegeBean
 {
   private int sex;
   private int open_lvl;
   private int master_id;
   private FightAIBean aiBean;
   private Hashtable<Integer, UserSkill> aiNpcSkill = new Hashtable();
 
   public int getSex()
   {
     return this.sex;
   }
 
   public void setSex(int sex)
   {
     this.sex = sex;
   }
 
   public int getOpen_lvl()
   {
     return this.open_lvl;
   }
 
   public void setOpen_lvl(int openLvl)
   {
     this.open_lvl = openLvl;
   }
 
   public int getMaster_id()
   {
     return this.master_id;
   }
 
   public void setMaster_id(int masterId)
   {
     this.master_id = masterId;
   }
 
   public FightAIBean getAiBean()
   {
     return this.aiBean;
   }
 
   public void setAiBean(FightAIBean aiBean)
   {
     this.aiBean = aiBean;
   }
 
   public void addAiNpcSkill(UserSkill skill)
   {
     if ((skill != null) && (!this.aiNpcSkill.containsKey(Integer.valueOf(skill.getSkillid()))))
     {
       this.aiNpcSkill.put(Integer.valueOf(skill.getSkillid()), skill);
     }
   }
 
   public Hashtable<Integer, UserSkill> getAiNpcSkill()
   {
     return this.aiNpcSkill;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.FightAICortegeBean
 * JD-Core Version:    0.6.2
 */