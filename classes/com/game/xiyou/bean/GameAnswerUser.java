 package com.game.xiyou.bean;
 
 import java.util.ArrayList;
 
 public class GameAnswerUser
 {
   private int role_id;
   private int answeredCount;
   private int point;
   private int state;
   private Object questionListLock = new Object();
   private ArrayList<GameAnswerQuestion> questionList = new ArrayList();
 
   public int getRoleId()
   {
     return this.role_id;
   }
 
   public void setRoleId(int role_id)
   {
     this.role_id = role_id;
   }
 
   public int getPoint()
   {
     return this.point;
   }
 
   public void setPoint(int point)
   {
     this.point = point;
   }
 
   public void addUserPoint(int point)
   {
     this.point += point;
   }
 
   public void decreaseUserPoint(int point)
   {
     if (this.point < point)
     {
       return;
     }
 
     this.point -= point;
   }
 
   public int getAnsweredCount()
   {
     return this.answeredCount;
   }
 
   public void setAnsweredCount(int answeredCount)
   {
     this.answeredCount = answeredCount;
   }
 
   public void addAnsweredCount()
   {
     this.answeredCount += 1;
   }
 
   public int getUserState()
   {
     return this.state;
   }
 
   public void setUserState(int state)
   {
     this.state = state;
   }
 
   public long getTimeByPoint(int point)
   {
     long lTime = 0L;
     synchronized (this.questionListLock)
     {
       for (GameAnswerQuestion question : this.questionList)
       {
         if (question.getQuestionCurPoint() == point)
         {
           lTime = question.getEndTime();
         }
       }
     }
 
     return lTime;
   }
 
   public void initUserQuestionList()
   {
     ArrayList tmpList = new ArrayList();
 
     tmpList.addAll(GameAnswer.getEasyQuestions(23));
     tmpList.addAll(GameAnswer.getMidQuestions(17));
     tmpList.addAll(GameAnswer.getHardQuestions(10));
 
     for (int i = 0; i < 50; i++)
     {
       int rand = (int)(Math.random() * (50 - i));
       GameAnswerQuestion orgQuestion = (GameAnswerQuestion)tmpList.get(rand);
       GameAnswerQuestion question = new GameAnswerQuestion();
 
       question.setQuestionId(orgQuestion.getQuestionId());
       question.setQuestionNum(i + 1);
       question.setTitle(orgQuestion.getTitle());
       question.setAnswer(0, orgQuestion.getAnswer(0));
       question.setAnswer(1, orgQuestion.getAnswer(1));
       question.setAnswer(2, orgQuestion.getAnswer(2));
       question.setAnswer(3, orgQuestion.getAnswer(3));
       question.setDiffculty(orgQuestion.getDifficulty());
       question.setQuestionState(0);
       question.setQuestionCurPoint(0);
       question.setStartTime(0L);
       question.setEndTime(0L);
       question.setRight(0);
 
       synchronized (this.questionListLock)
       {
         this.questionList.add(question);
       }
 
       tmpList.remove(rand);
     }
   }
 
   public GameAnswerQuestion getUserQuestion()
   {
     GameAnswerQuestion question = null;
     if (this.answeredCount < 1)
     {
       return null;
     }
     synchronized (this.questionListLock)
     {
       question = (GameAnswerQuestion)this.questionList.get(this.answeredCount - 1);
     }
 
     return question;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.GameAnswerUser
 * JD-Core Version:    0.6.2
 */