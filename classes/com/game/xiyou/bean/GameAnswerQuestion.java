 package com.game.xiyou.bean;
 
 import java.util.ArrayList;
 
 public class GameAnswerQuestion
 {
   private int id;
   private int num;
   private String title;
   private String answer;
   private String error1;
   private String error2;
   private String error3;
   private int difficulty;
   private int state;
   private int curPoint;
   private long startTime;
   private long endTime;
   private int right;
   private Object rndAnswerListLock = new Object();
   private ArrayList<String> rndAnswerList = new ArrayList();
 
   public int getQuestionId()
   {
     return this.id;
   }
 
   public void setQuestionId(int id)
   {
     this.id = id;
   }
 
   public int getQuestionNum()
   {
     return this.num;
   }
 
   public void setQuestionNum(int num)
   {
     this.num = num;
   }
 
   public String getTitle()
   {
     return this.title;
   }
 
   public void setTitle(String title)
   {
     this.title = title;
   }
 
   public String getAnswer(int id)
   {
     switch (id)
     {
     case 0:
       return this.answer;
     case 1:
       return this.error1;
     case 2:
       return this.error2;
     case 3:
       return this.error3;
     }
     return null;
   }
 
   public void setAnswer(int id, String answer)
   {
     switch (id)
     {
     case 0:
       this.answer = answer;
       break;
     case 1:
       this.error1 = answer;
       break;
     case 2:
       this.error2 = answer;
       break;
     case 3:
       this.error3 = answer;
       break;
     }
   }
 
   public int getDifficulty()
   {
     return this.difficulty;
   }
 
   public void setDiffculty(int diff)
   {
     this.difficulty = diff;
   }
 
   public int getQuestionState()
   {
     return this.state;
   }
 
   public void setQuestionState(int state)
   {
     this.state = state;
   }
 
   public int getQuestionCurPoint()
   {
     return this.curPoint;
   }
 
   public void setQuestionCurPoint(int point)
   {
     this.curPoint = point;
   }
 
   public long getStartTime()
   {
     return this.startTime;
   }
 
   public void setStartTime(long lTime)
   {
     if (this.startTime != 0L)
     {
       return;
     }
 
     this.startTime = lTime;
   }
 
   public long getEndTime()
   {
     return this.endTime;
   }
 
   public void setEndTime(long lTime)
   {
     this.endTime = lTime;
   }
 
   public int getRight()
   {
     return this.right;
   }
 
   public void setRight(int right)
   {
     this.right = right;
   }
 
   public ArrayList<String> getAnswerList()
   {
     ArrayList list = new ArrayList();
 
     list.add(this.answer);
     list.add(this.error1);
     list.add(this.error2);
     list.add(this.error3);
 
     return list;
   }
 
   public long getQuestionleftTime()
   {
     if (System.currentTimeMillis() - this.startTime > 30000L)
     {
       return 0L;
     }
 
     return 30000L - (System.currentTimeMillis() - this.startTime);
   }
 
   public void insertRndAnser(int pos, String value)
   {
     synchronized (this.rndAnswerListLock)
     {
       this.rndAnswerList.add(pos, value);
     }
   }
 
   public String getRndAnswer(int pos)
   {
     String rtnStr = null;
 
     synchronized (this.rndAnswerListLock)
     {
       rtnStr = (String)this.rndAnswerList.get(pos);
     }
 
     return rtnStr;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.GameAnswerQuestion
 * JD-Core Version:    0.6.2
 */