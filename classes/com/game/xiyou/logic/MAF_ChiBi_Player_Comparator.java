 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.MAF_Player;
 import java.util.Comparator;
 
 public class MAF_ChiBi_Player_Comparator
   implements Comparator<MAF_Player>
 {
   public int compare(MAF_Player player1, MAF_Player player2)
   {
     if (player1.getSum_point() == player2.getSum_point()) {
       try {
         return (int)(player1.getLastUpdateTime() - player2.getLastUpdateTime());
       } catch (Exception e) {
         return -1;
       }
     }
     return player2.getSum_point() - player1.getSum_point();
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.MAF_ChiBi_Player_Comparator
 * JD-Core Version:    0.6.2
 */