 package com.game.xiyou.bean;
 
 public class MigrationTSRelation
 {
   private int student_id;
   private int teacher_id;
   private int state = 0;
   private long creation_date;
 
   public int getStudent_id()
   {
     return this.student_id;
   }
 
   public void setStudent_id(int studentId)
   {
     this.student_id = studentId;
   }
 
   public int getTeacher_id()
   {
     return this.teacher_id;
   }
 
   public void setTeacher_id(int teacherId)
   {
     this.teacher_id = teacherId;
   }
 
   public int getState()
   {
     return this.state;
   }
 
   public void setState(int state)
   {
     this.state = state;
   }
 
   public long getCreation_date()
   {
     return this.creation_date;
   }
 
   public void setCreation_date(long creationDate)
   {
     this.creation_date = creationDate;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.MigrationTSRelation
 * JD-Core Version:    0.6.2
 */