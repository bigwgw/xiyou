 package com.game.xiyou.bean;
 
 public class MAF_FightResult
 {
   private int match_id;
   private int game_times;
   private int turn_id;
   private int area_id1;
   private int area_id2;
   private int religion1;
   private int religion2;
   private int p1;
   private int p2;
   private String name1;
   private String name2;
   private int winner;
   private int point;
   private String creation_date;
 
   public int getMatch_id()
   {
     return this.match_id;
   }
 
   public void setMatch_id(int matchId)
   {
     this.match_id = matchId;
   }
 
   public int getGame_times()
   {
     return this.game_times;
   }
 
   public void setGame_times(int gameTimes)
   {
     this.game_times = gameTimes;
   }
 
   public int getTurn_id()
   {
     return this.turn_id;
   }
 
   public void setTurn_id(int turnId)
   {
     this.turn_id = turnId;
   }
 
   public int getArea_id1()
   {
     return this.area_id1;
   }
 
   public void setArea_id1(int areaId1)
   {
     this.area_id1 = areaId1;
   }
 
   public int getArea_id2()
   {
     return this.area_id2;
   }
 
   public void setArea_id2(int areaId2)
   {
     this.area_id2 = areaId2;
   }
 
   public int getReligion1()
   {
     return this.religion1;
   }
 
   public void setReligion1(int religion1)
   {
     this.religion1 = religion1;
   }
 
   public int getReligion2()
   {
     return this.religion2;
   }
 
   public void setReligion2(int religion2)
   {
     this.religion2 = religion2;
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
 
   public String getName1()
   {
     return this.name1;
   }
 
   public void setName1(String name1)
   {
     this.name1 = name1;
   }
 
   public String getName2()
   {
     return this.name2;
   }
 
   public void setName2(String name2)
   {
     this.name2 = name2;
   }
 
   public int getWinnerAreaId()
   {
     int winner_area_id = 0;
     if (1 == this.winner)
     {
       winner_area_id = this.area_id1;
     }
     else if (2 == this.winner)
     {
       winner_area_id = this.area_id2;
     }
     else
     {
       winner_area_id = 0;
     }
 
     return winner_area_id;
   }
 
   public int getWinnerReligionId()
   {
     int winner_religion_id = 0;
     if (1 == this.winner)
     {
       winner_religion_id = this.religion1;
     }
     else if (2 == this.winner)
     {
       winner_religion_id = this.religion2;
     }
     else
     {
       winner_religion_id = 0;
     }
 
     return winner_religion_id;
   }
 
   public int getWinnerId()
   {
     int winner_id = 0;
     if (1 == this.winner)
     {
       winner_id = this.p1;
     }
     else if (2 == this.winner)
     {
       winner_id = this.p2;
     }
     else
     {
       winner_id = 0;
     }
 
     return winner_id;
   }
 
   public int getWinner()
   {
     return this.winner;
   }
 
   public void setWinner(int winner)
   {
     this.winner = winner;
   }
 
   public int getPoint()
   {
     return this.point;
   }
 
   public void setPoint(int point)
   {
     this.point = point;
   }
 
   public String getCreation_date()
   {
     return this.creation_date;
   }
 
   public void setCreation_date(String creationDate)
   {
     this.creation_date = creationDate;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.MAF_FightResult
 * JD-Core Version:    0.6.2
 */